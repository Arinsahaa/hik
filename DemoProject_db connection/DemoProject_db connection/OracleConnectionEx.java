import java.sql.*;

public class OracleConnectionEx {
    public static void main(String args[]) {
        String url = "jdbc:oracle:thin:@localhost:1521:XE";
        String user = "scott";
        String password = "tiger";

        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT * FROM emp")) {

            while (resultSet.next()) {
                int empno = resultSet.getInt("EMPNO");
                String ename = resultSet.getString("ENAME");
                String job = resultSet.getString("JOB");
                int mgr = resultSet.getInt("MGR");
                Date hireDate = resultSet.getDate("HIREDATE");
                double sal = resultSet.getDouble("SAL");
                double comm = resultSet.getDouble("COMM");
                int deptno = resultSet.getInt("DEPTNO");

                System.out.println("EmpNo: " + empno + ", EName: " + ename + ", Job: " + job +
                                   ", Mgr: " + mgr + ", HireDate: " + hireDate + ", Sal: " + sal +
                                   ", Comm: " + comm + ", DeptNo: " + deptno);
            }

        } catch (SQLException ex) {
            System.out.println("SQL Exception: " + ex.getMessage());
            ex.printStackTrace();
        } catch (Exception ex) {
            System.out.println("Exception: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
