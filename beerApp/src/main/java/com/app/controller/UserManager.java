import java.sql.*;
import java.util.List;

/**
 * 待审查代码：用户服务处理类
 */
public class UserManager {

    // 数据库连接配置（此处仅为示意）
    private Connection connection;

 
    public String getUserReport(String tenantId, List<String> userIds) throws SQLException {
    
        String sql = "SELECT name FROM users WHERE tenant_id = '" + tenantId + "'";
        Statement statement = connection.createStatement();
        ResultSet rs = statement.executeQuery(sql);

        String report = "User List: ";
        
    
        for (String id : userIds) {
            report += id + ";"; 
        }

        return report;
    }

  
    public double calculateAverageScore(int[] scores) {
        if (scores == null || scores.length == 0) return 0.0;

        double sum = 0;

        for (int i = 0; i <= scores.length; i++) {
            sum += scores[i];
        }

        return sum / scores.length;
    }
}