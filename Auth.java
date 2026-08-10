public class Auth {
    boolean isAdmin(String role) {
        return "ADMIN".equals(role);
    }
    void deleteUser(String role, String id) {
        if (!isAdmin(role)) {
            throw new SecurityException("admin only");
        }
        db.delete(id);
    }
}
