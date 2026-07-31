package polaris.utils.repository.staff;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import polaris.utils.repository.RepositoryStorage;
import polaris.utils.repository.staff.Staff;

public final class StaffUtils {
    private static final List<Staff> STAFF = new ArrayList<Staff>();

    private StaffUtils() {
    }

    public static void load() {
        StaffUtils.setStaff(RepositoryStorage.loadStringList("staff.cataclysm", "staff"));
    }

    public static void save() {
        RepositoryStorage.saveStringList("staff.cataclysm", "staff", StaffUtils.getStaffNames());
    }

    public static void addStaff(String name) {
        String normalized = StaffUtils.normalizeName(name);
        if (!normalized.isEmpty() && !StaffUtils.isStaff(normalized)) {
            STAFF.add(new Staff(normalized));
        }
    }

    public static void addStaffAndSave(String name) {
        StaffUtils.addStaff(name);
        StaffUtils.save();
    }

    public static void removeStaff(String name) {
        String normalized = StaffUtils.normalizeName(name);
        STAFF.removeIf(staff -> staff.getName().equalsIgnoreCase(normalized));
    }

    public static void removeStaffAndSave(String name) {
        StaffUtils.removeStaff(name);
        StaffUtils.save();
    }

    public static boolean isStaff(Entity entity) {
        PlayerEntity player;
        return entity instanceof PlayerEntity && StaffUtils.isStaff((player = (PlayerEntity)entity).getName().getString());
    }

    public static boolean isStaff(String name) {
        String normalized = StaffUtils.normalizeName(name);
        return !normalized.isEmpty() && STAFF.stream().anyMatch(staff -> staff.getName().equalsIgnoreCase(normalized));
    }

    public static void clear() {
        STAFF.clear();
    }

    public static void clearAndSave() {
        StaffUtils.clear();
        StaffUtils.save();
    }

    public static List<Staff> getStaffList() {
        return STAFF;
    }

    public static List<String> getStaffNames() {
        return STAFF.stream().map(Staff::getName).collect(Collectors.toList());
    }

    public static int size() {
        return STAFF.size();
    }

    public static void setStaff(List<String> names) {
        STAFF.clear();
        LinkedHashSet<String> unique = new LinkedHashSet<String>();
        if (names != null) {
            for (String name : names) {
                String normalized = StaffUtils.normalizeName(name);
                if (normalized.isEmpty()) continue;
                unique.add(normalized);
            }
        }
        for (String name : unique) {
            STAFF.add(new Staff(name));
        }
    }

    public static String normalizeName(String value) {
        if (value == null) {
            return "";
        }
        String cleaned = value.replaceAll("\\p{Cf}", "").trim();
        return cleaned.replaceAll("\\s+", "");
    }
}

