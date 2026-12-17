import java.nio.file.*;
import java.sql.*;

/**
 * 达梦 dev 加列旁路：java -cp DmJdbcDriver18-*.jar AddColumn.java <passwordFile>
 * 密码文件首行 trimmed，勿 echo 到日志。
 * URL/用户按 DBX 连接或 Nacos 数据源修改。
 */
public class AddColumn {
    static final String OWNER = "ZHISHU_PRESALE";
    static final String TABLE = "T_LEASE_CONTRACT";
    static final String COLUMN = "SOURCE_LEASE_CONTRACT_ID";

    public static void main(String[] a) throws Exception {
        if (a.length < 1) {
            System.err.println("usage: AddColumn <passwordFile>");
            System.exit(2);
        }
        String pw = Files.readString(Path.of(a[0])).trim();
        // 示例 URL；替换为实际 jdbc:dm://host:port 或 jdbc:dm:/schema 形式
        String url = System.getenv().getOrDefault("DM_JDBC_URL",
                "jdbc:dm://dameng.example:5236");
        String user = System.getenv().getOrDefault("DM_JDBC_USER", "ZHISHU_PRESALE");

        try (Connection c = DriverManager.getConnection(url, user, pw)) {
            System.out.println("CONNECTED");
            int before = countColumn(c);
            System.out.println("BEFORE_COUNT=" + before);
            if (before == 0) {
                try (Statement st = c.createStatement()) {
                    st.execute("ALTER TABLE " + OWNER + "." + TABLE
                            + " ADD " + COLUMN + " BIGINT");
                    System.out.println("ALTER_OK");
                    st.execute("COMMENT ON COLUMN " + OWNER + "." + TABLE + "." + COLUMN
                            + " IS '延续登记来源合同ID'");
                    System.out.println("COMMENT_OK");
                }
            } else {
                System.out.println("SKIP_ALTER_COLUMN_EXISTS");
            }
            printAfter(c);
            System.out.println("AFTER_COUNT=" + countColumn(c));
        }
    }

    static int countColumn(Connection c) throws SQLException {
        String sql = "SELECT COUNT(*) FROM ALL_TAB_COLUMNS WHERE OWNER=? AND TABLE_NAME=? AND COLUMN_NAME=?";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, OWNER);
            ps.setString(2, TABLE);
            ps.setString(3, COLUMN);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }

    static void printAfter(Connection c) throws SQLException {
        String sql = "SELECT DATA_TYPE, DATA_LENGTH, NULLABLE FROM ALL_TAB_COLUMNS"
                + " WHERE OWNER=? AND TABLE_NAME=? AND COLUMN_NAME=?";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, OWNER);
            ps.setString(2, TABLE);
            ps.setString(3, COLUMN);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("AFTER type=" + rs.getString(1)
                            + " len=" + rs.getInt(2)
                            + " nullable=" + rs.getString(3));
                }
            }
        }
    }
}
