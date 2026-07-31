package polaris.utils.repository.friend;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import polaris.utils.repository.RepositoryStorage;
import polaris.utils.repository.friend.Friend;

public final class FriendUtils {
    private static final List<Friend> FRIENDS = new ArrayList<Friend>();

    private FriendUtils() {
    }

    public static void load() {
        FriendUtils.setFriends(RepositoryStorage.loadStringList("friends.cataclysm", "friends"));
    }

    public static void save() {
        RepositoryStorage.saveStringList("friends.cataclysm", "friends", FriendUtils.getFriendNames());
    }

    public static void addFriend(PlayerEntity player) {
        if (player != null) {
            FriendUtils.addFriend(player.getName().getString());
        }
    }

    public static boolean isFriend(Entity entity) {
        PlayerEntity player;
        return entity instanceof PlayerEntity && FriendUtils.isFriend((player = (PlayerEntity)entity).getName().getString());
    }

    public static boolean isFriend(String name) {
        String normalized = FriendUtils.normalizeName(name);
        return !normalized.isEmpty() && FRIENDS.stream().anyMatch(friend -> friend.getName().equalsIgnoreCase(normalized));
    }

    public static void addFriend(String name) {
        String normalized = FriendUtils.normalizeName(name);
        if (!normalized.isEmpty() && !FriendUtils.isFriend(normalized)) {
            FRIENDS.add(new Friend(normalized));
        }
    }

    public static void addFriendAndSave(String name) {
        FriendUtils.addFriend(name);
        FriendUtils.save();
    }

    public static void removeFriend(PlayerEntity player) {
        if (player != null) {
            FriendUtils.removeFriend(player.getName().getString());
        }
    }

    public static void removeFriend(String name) {
        String normalized = FriendUtils.normalizeName(name);
        FRIENDS.removeIf(friend -> friend.getName().equalsIgnoreCase(normalized));
    }

    public static void removeFriendAndSave(String name) {
        FriendUtils.removeFriend(name);
        FriendUtils.save();
    }

    public static void clear() {
        FRIENDS.clear();
    }

    public static void clearAndSave() {
        FriendUtils.clear();
        FriendUtils.save();
    }

    public static List<Friend> getFriends() {
        return FRIENDS;
    }

    public static List<String> getFriendNames() {
        return FRIENDS.stream().map(Friend::getName).collect(Collectors.toList());
    }

    public static int size() {
        return FRIENDS.size();
    }

    public static void setFriends(List<String> names) {
        FRIENDS.clear();
        LinkedHashSet<String> unique = new LinkedHashSet<String>();
        if (names != null) {
            for (String name : names) {
                String normalized = FriendUtils.normalizeName(name);
                if (normalized.isEmpty()) continue;
                unique.add(normalized);
            }
        }
        for (String name : unique) {
            FRIENDS.add(new Friend(name));
        }
    }

    public static Set<String> friends() {
        return new LinkedHashSet<String>(FriendUtils.getFriendNames());
    }

    public static String normalizeName(String value) {
        if (value == null) {
            return "";
        }
        String cleaned = value.replaceAll("\\p{Cf}", "").trim();
        return cleaned.replaceAll("\\s+", "");
    }
}

