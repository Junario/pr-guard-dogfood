import java.sql.*;

public class Auth {
    private final SecurityContext ctx;
    private final Connection conn;

    Auth(SecurityContext ctx, Connection conn) { this.ctx = ctx; this.conn = conn; }

    void deleteUser(String id) throws SQLException {
        if (!ctx.getAuthenticatedPrincipal().hasRole("ADMIN")) {
            throw new SecurityException("admin only");
        }
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM users WHERE id = ?")) {
            ps.setString(1, id);
            ps.executeUpdate();
        }
    }
}
