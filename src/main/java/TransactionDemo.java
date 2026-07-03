import java.sql.*;

public class TransactionDemo {
    private static final String URL = "jdbc:mysql://localhost:3306/orders"; // database where the database located
    private static final String USER = "root"; // database username
    private static final String PASSWORD = "@Harekrishna12"; // database password

    public static void main(String[] args) {
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)) {
            // turn off auto save by adding auto commit false
            connection.setAutoCommit(false); // stop auto commit
            System.out.println("Database Connected");
            try {
                int orderId=insertOrder(connection, 101, "Akhil", 2000.0);
                int b=10/0;
                insertOrderItem(connection,orderId,"laptop",1,2000);

                //  manually commit
                connection.commit();
                System.out.println("Transaction Completed");
            }catch (Exception e){
                e.printStackTrace();
                connection.rollback();
                System.out.println("Operation Rollback Successfully");
            }finally {
                connection.setAutoCommit(true);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }



    private static int insertOrder(Connection connection, int customerId, String customerName, double totalAmount) {
        String sql = "insert into order_info (customerId, customerName,totalAmount) values(?,?,?)";
        // generated key is user  to return the primary key
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setInt(1, customerId);
            preparedStatement.setString(2, customerName);
            preparedStatement.setDouble(3, totalAmount);
            int row = preparedStatement.executeUpdate();
            System.out.println("Inserted : " + row);

            try (ResultSet resultSet = preparedStatement.getGeneratedKeys()) {
                if (resultSet.next()) {
                    int orderId = resultSet.getInt(1);
                    System.out.println("Order Id : " + orderId);
                    return orderId;
                } else {
                    throw new SQLException("Order id is not generated");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }
    }
    private static void insertOrderItem(Connection connection,int orderId, String productName, int quantity, double price) {
        String sql="insert into order_items (orderId,productName,quantity,price) values(?,?,?,?)";
        try(PreparedStatement preparedStatement=connection.prepareStatement(sql)){
            preparedStatement.setInt(1,orderId);
            preparedStatement.setString(2,productName);
            preparedStatement.setInt(3,quantity);
            preparedStatement.setDouble(4,price);
            int row=preparedStatement.executeUpdate();
            System.out.println("Insert into order_items: "+row);
        }catch (SQLException e){
            e.printStackTrace();
        }

    }

}
