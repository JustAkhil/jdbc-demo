import java.sql.*;

public class JdbcDemo {

    private static final String URL = "jdbc:mysql://localhost:3306/jdbc_demo"; // database where the database located
    private static final String USER = "root"; // database username
    private static final String PASSWORD = "@Harekrishna12"; // database password

    public static void main(String[] args) {
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("Database Connected");
//            insertStudentDetail(connection,"Akhil","sahuv3694@gmail.com");
//            insertStudentDetail(connection,"Neeraj","neeraj@gmail.com");
//            System.out.println("Before Update ");
//            fetchDataFromDatabase(connection);
//            updateDetails(connection,4,"Ashu","ashu@gmail.com");
//            System.out.println("After Update");
            System.out.println("Before Update");
            fetchDataFromDatabase(connection);
            System.out.println("After Update");
            updateDetails(connection,3,"Neeraj","neeraj@gmail.com");
            fetchDataFromDatabase(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void insertStudentDetail(
            Connection connection,
            String name,
            String email) {
        String sql = "Insert into student (name,email) values('" + name + "','" + email + "')";
        try (Statement statement = connection.createStatement()) {
            int rows = statement.executeUpdate(sql);
            System.out.println("Inserted:" + rows);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void fetchDataFromDatabase(Connection connection) {
        String sql = "select * from student";
        try (Statement statement = connection.createStatement()) {
            ResultSet resultSet = statement.executeQuery(sql);
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String email = resultSet.getString("email");
                System.out.println(id + " : " + name + " : " + email);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private  static  void updateDetails(Connection connection,int id,String name,String email){

        // using prepare statement to avoid sql injection
//        String sql="update student set name = '"+name+"',email='"+email+"' where id='"+id+"'";
        String sql="update student set name = ?,email=? where id=?";
        try (PreparedStatement preparedStatement=connection.prepareStatement(sql)){
            preparedStatement.setString(1,name);
            preparedStatement.setString(2,email);
            preparedStatement.setInt(3,id);
            int row=preparedStatement.executeUpdate();
            System.out.println("Updated : "+row);

        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    private  static  void delete(Connection connection,int id){
        String sql="delete from student where id='"+id+"'";
        try (Statement statement=connection.createStatement()){
            int row=statement.executeUpdate(sql);
            System.out.println("Deleted : "+row);
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

}

/*
Connection connection =null;
try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to Database");
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                connection.close();
                System.out.println("Connection Closed");
            }catch (SQLException e){
                throw new RuntimeException(e);
            }
        }
 */
