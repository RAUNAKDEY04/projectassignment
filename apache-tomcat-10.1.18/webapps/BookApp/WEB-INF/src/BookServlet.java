// import java.io.IOException; // its used to handel input output error 
// import java.io.PrintWriter; // its used to send the output to the browser 
// import java.sql.Connection; // connect to the database
// import java.sql.DriverManager; // load JDBC driver into memory
// import java.sql.PreparedStatement; // to avoid SQL injection 
// import java.sql.ResultSet; //its used to stroes data return from the select query
// import jakarta.servlet.http.HttpServlet; // its a base class,its used for creating the http servlet
// import jakarta.servlet.http.HttpServletRequest; // get the data from the client
// import jakarta.servlet.http.HttpServletResponse; // send the data to the client 


// public class BookServlet extends HttpServlet{

//     // Handles GET request
//     @Override
//     protected void doGet(HttpServletRequest req, HttpServletResponse res) // GET- its handel the get method from the browser 
//         throws IOException{ //Handel the error 

//             // Set response type
//             res.setContentType("text/html"); // its tell the browser the response is HTML 
//             PrintWriter out = res.getWriter(); // create the output stream to write the HTML to the browser 

//             // Get search keyword from HTML form
//             String key = req.getParameter("key"); // its read to search keyword send from the HTML from input name key

//             try{
//                 Class.forName("org.postgresql.Driver");

//                 Connection con = DriverManager.getConnection(
//                     "jdbc:postgresql://aws-1-ap-south-1.pooler.supabase.com:5432/postgres?sslmode=require&connectTimeout=10",
//                     "postgres.yinugzcyghnuakdxpmyb",
//                     "Riju505@0404"


//                 );

//                 String sql = "SELECT*FROM public.books WHERE title ILIKE ? OR author ILIKE ?"; // its select the all recoeds from the books table // ILIKE - its uesd to do the case insensititive search 

//                 PreparedStatement ps = con.prepareStatement(sql); // ITS USED FOR THE PARTIAL MATCHING 
//                 ps.setString(1, "%" + key + "%");
//                 ps.setString(2, "%" + key + "%");

//                 // Execute query
//                 ResultSet rs = ps.executeQuery();
                
//                 // Display result in HTML table
//                 out.println("<h2> Book List</h2>"); // 
//                 out.println("<table border = '1'>");
//                 out.println("<tr><th>Title</th><th>Author</th><th>Price</th></tr>");

//                 while(rs.next()){
                
//                 out.println("<tr>");
//                 out.print("<td>" + rs.getString("title") + "</td>");
//                 out.print("<td>" + rs.getString("author") + "</td>");
//                 out.print("<td>" + rs.getInt("price") + "</td>");
//                 out.println("</tr>");
                
//                 }

//                 out.println("</table>");

//                 // Close connection
//                 con.close();
//             }

//             catch(Exception e){
//                 out.println("<p> Error:" + e + "</p>");
//             }
//         }
// }






import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class BookServlet extends HttpServlet {

    // Handles GET request
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        // Set response type
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        // Get search keyword from HTML form
        String key = req.getParameter("key");

        try {
      Class.forName("org.postgresql.Driver");

Connection con = DriverManager.getConnection(
    "jdbc:postgresql://aws-1-ap-south-1.pooler.supabase.com:5432/postgres?sslmode=require&connectTimeout=10",
                    "postgres.yinugzcyghnuakdxpmyb",
                    "Riju505@0404"
);


      String sql = "SELECT * FROM public.books WHERE title ILIKE ? OR author ILIKE ?";

           PreparedStatement ps = con.prepareStatement(sql);
                 ps.setString(1, "%" + key + "%");
          ps.setString(2, "%" + key + "%");

            // Execute query
            ResultSet rs = ps.executeQuery();

            // Display result in HTML table
            out.println("<h2>Book List</h2>");
            out.println("<table border='1'>");
            out.println("<tr><th>Title</th><th>Author</th><th>Price</th></tr>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getString("title") + "</td>");
                out.println("<td>" + rs.getString("author") + "</td>");
                out.println("<td>" + rs.getInt("price") + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");

            // Close connection
            con.close();

        } catch (Exception e) {
            out.println("<p>Error: " + e + "</p>");
        }
    }
}
