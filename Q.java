import java.sql.*;
public class Q {
  ResultSet f(Connection c, String u) throws Exception {
    return c.createStatement().executeQuery("SELECT * FROM users WHERE name = '" + u + "'");
  }
}
