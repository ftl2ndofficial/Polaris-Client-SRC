package polaris.utils.repository.way;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import polaris.api.config.ConfigManager;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.DrawEvent;
import polaris.api.module.impl.visual.esp.EspGeometry;
import polaris.utils.repository.RepositoryStorage;
import polaris.utils.repository.way.Way;
import polaris.utils.repository.way.WayRenderer;

public final class WayRepository {
    private static final WayRepository INSTANCE = new WayRepository();
    private final List<Way> wayList = new ArrayList<Way>();
    private final MinecraftClient mc = MinecraftClient.getInstance();
    private final WayRenderer renderer = new WayRenderer();

    private WayRepository() {
    }

    public static WayRepository getInstance() {
        return INSTANCE;
    }

    public WayRenderer renderer() {
        return this.renderer;
    }

    public void load() {
        this.wayList.clear();
        JsonArray array = this.readWayArray();
        for (JsonElement element : array) {
            int z;
            if (!element.isJsonObject()) continue;
            JsonObject object = element.getAsJsonObject();
            String name = object.has("name") ? object.get("name").getAsString() : "";
            String server = object.has("server") ? object.get("server").getAsString() : "";
            int x = object.has("x") ? object.get("x").getAsInt() : 0;
            int y = object.has("y") ? object.get("y").getAsInt() : 0;
            int n = z = object.has("z") ? object.get("z").getAsInt() : 0;
            if (name.isBlank()) continue;
            this.wayList.add(new Way(name, new BlockPos(x, y, z), WayRepository.normalizeServer(server)));
        }
    }

    public void save() {
        JsonObject root = new JsonObject();
        JsonArray array = new JsonArray();
        for (Way way : this.wayList) {
            JsonObject object = new JsonObject();
            object.addProperty("name", way.name());
            object.addProperty("server", way.server());
            object.addProperty("x", (Number)way.pos().getX());
            object.addProperty("y", (Number)way.pos().getY());
            object.addProperty("z", (Number)way.pos().getZ());
            array.add((JsonElement)object);
        }
        root.add("ways", (JsonElement)array);
        RepositoryStorage.write("ways.polaris", root);
    }

    private JsonArray readWayArray() {
        JsonObject root = RepositoryStorage.readObject("ways.polaris");
        if (root.has("ways") && root.get("ways").isJsonArray()) {
            return root.getAsJsonArray("ways");
        }
        JsonArray legacy = this.readLegacyWayArray();
        return legacy == null ? new JsonArray() : legacy;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private JsonArray readLegacyWayArray() {
        Iterator<Path> iterator = this.legacyWayFiles().iterator();
        while (iterator.hasNext()) {
            Path file = iterator.next();
            if (file == null || !Files.exists(file, new LinkOption[0])) continue;
            try {
                BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8);
                try {
                    JsonObject object;
                    JsonElement element = JsonParser.parseReader((Reader)reader);
                    if (element != null && element.isJsonArray()) {
                        JsonArray jsonArray = element.getAsJsonArray();
                        return jsonArray;
                    }
                    if (element == null || !element.isJsonObject() || !(object = element.getAsJsonObject()).has("ways") || !object.get("ways").isJsonArray()) continue;
                    JsonArray jsonArray = object.getAsJsonArray("ways");
                    return jsonArray;
                }
                finally {
                    if (reader == null) continue;
                    ((Reader)reader).close();
                }
            }
            catch (Exception exception) {}
        }
        return null;
    }

    private List<Path> legacyWayFiles() {
        ArrayList<Path> files = new ArrayList<Path>();
        files.add(RepositoryStorage.root().resolve("waypoints.cataclysm"));
        files.add(RepositoryStorage.root().resolve("ways.cataclysm"));
        files.add(ConfigManager.legacyDirectory().resolve("waypoints.cataclysm"));
        Path gameDir = ConfigManager.rootDirectory().getParent();
        if (gameDir != null) {
            files.add(gameDir.resolve("cataclysm").resolve("configs").resolve("defaults").resolve("waypoints.cataclysm"));
        }
        return files;
    }

    public boolean isEmpty() {
        return this.wayList.isEmpty();
    }

    public void addWay(String name, BlockPos pos, String server) {
        this.wayList.add(new Way(name, pos, WayRepository.normalizeServer(server)));
    }

    public void addWayAndSave(String name, BlockPos pos, String server) {
        this.addWay(name, pos, server);
        this.save();
    }

    public boolean hasWay(String name) {
        return this.hasWay(name, this.getCurrentServer());
    }

    public boolean hasWay(String name, String server) {
        return this.wayList.stream().anyMatch(way -> this.isSameWay((Way)way, name, server));
    }

    public Optional<Way> getWay(String name) {
        return this.getWay(name, this.getCurrentServer());
    }

    public Optional<Way> getWay(String name, String server) {
        return this.wayList.stream().filter(way -> this.isSameWay((Way)way, name, server)).findFirst();
    }

    public void deleteWay(String name) {
        this.deleteWay(name, this.getCurrentServer());
    }

    public void deleteWay(String name, String server) {
        this.wayList.removeIf(way -> this.isSameWay((Way)way, name, server));
    }

    public void deleteWayAndSave(String name) {
        this.deleteWay(name);
        this.save();
    }

    public void deleteWayAndSave(String name, String server) {
        this.deleteWay(name, server);
        this.save();
    }

    public void clearList() {
        this.wayList.clear();
    }

    public void clearListAndSave() {
        this.clearList();
        this.save();
    }

    public int size() {
        return this.wayList.size();
    }

    public List<Way> getWayList() {
        return this.wayList;
    }

    public List<String> getWayNames() {
        return this.wayList.stream().map(Way::name).collect(Collectors.toList());
    }

    public List<String> getWayNamesForServer(String server) {
        return this.wayList.stream().filter(way -> this.isSameServer((Way)way, server)).map(Way::name).collect(Collectors.toList());
    }

    public List<Way> getWaysForServer(String server) {
        return this.wayList.stream().filter(way -> this.isSameServer((Way)way, server)).collect(Collectors.toList());
    }

    public int clearServer(String server) {
        int before = this.wayList.size();
        this.wayList.removeIf(way -> this.isSameServer((Way)way, server));
        return before - this.wayList.size();
    }

    public int clearServerAndSave(String server) {
        int removed = this.clearServer(server);
        this.save();
        return removed;
    }

    public void setWays(List<Way> ways) {
        this.wayList.clear();
        if (ways != null) {
            this.wayList.addAll(ways);
        }
    }

    public String getCurrentServer() {
        if (this.mc.getNetworkHandler() == null || this.mc.getNetworkHandler().getServerInfo() == null) {
            return "";
        }
        return WayRepository.normalizeServer(this.mc.getNetworkHandler().getServerInfo().address);
    }

    @SubscribeEvent
    private void onDraw(DrawEvent event) {
        if (this.mc.player == null || this.mc.world == null || this.mc.gameRenderer == null || this.mc.getWindow() == null) {
            return;
        }
        String server = this.getCurrentServer();
        if (server.isBlank() || this.wayList.isEmpty()) {
            return;
        }
        EspGeometry.ProjectionContext context = EspGeometry.createProjectionContext(this.mc, event.getPartialTicks());
        if (context == null) {
            return;
        }
        Vec3d playerPos = this.mc.player.getLerpedPos(event.getPartialTicks());
        this.renderer.beginFrame();
        for (Way way : this.getWaysForServer(server)) {
            EspGeometry.ScreenPoint screen;
            Vec3d worldPos = way.pos().toCenterPos();
            if (!this.isInFrontOfCamera(worldPos) || (screen = EspGeometry.projectWorldToScreenSpace(worldPos, context)) == null) continue;
            this.renderer.queue(this.mc, way, screen, playerPos.distanceTo(worldPos));
        }
        this.renderer.renderQueued(event.getGraphics());
    }

    private boolean isInFrontOfCamera(Vec3d worldPos) {
        Camera camera = this.mc.gameRenderer.getCamera();
        if (camera == null || !camera.isReady()) {
            return false;
        }
        Vec3d cameraPos = camera.getCameraPos();
        Vec3d toPoint = worldPos.subtract(cameraPos);
        double yaw = Math.toRadians(camera.getYaw());
        double pitch = Math.toRadians(camera.getPitch());
        double cosPitch = Math.cos(pitch);
        Vec3d look = new Vec3d(-Math.sin(yaw) * cosPitch, -Math.sin(pitch), Math.cos(yaw) * cosPitch);
        return look.dotProduct(toPoint) > 0.0;
    }

    private boolean isSameWay(Way way, String name, String server) {
        return way.name().equalsIgnoreCase(name) && this.isSameServer(way, server);
    }

    private boolean isSameServer(Way way, String server) {
        return WayRepository.normalizeServer(way.server()).equals(WayRepository.normalizeServer(server));
    }

    private static String normalizeServer(String server) {
        return server == null ? "" : server.trim().toLowerCase(Locale.ROOT);
    }
}

