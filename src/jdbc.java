import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class jdbc {
    public static void main(String[] args) throws Exception {

        String url = "jdbc:mysql://localhost:3306/jfsjd00002";
        String username = "root";
        String password = "Nihal@044124";

        String sql="DELETE from learners where id=?";
        Connection con= DriverManager.getConnection(url,username,password);//this and prepared common for all
        PreparedStatement st=con.prepareStatement(sql);

        st.setInt(1,2);
        int n=st.executeUpdate();
        System.out.println(n+"learners data deleeted successfully");
    }
}