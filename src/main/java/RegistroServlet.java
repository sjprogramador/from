package controlador;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegistroServlet")
public class RegistroServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        String usuario = request.getParameter("usuario");
        String password = request.getParameter("password");

        out.println("<html>");
        out.println("<head><title>Resultado</title></head>");
        out.println("<body>");

        out.println("<h1>Datos recibidos</h1>");
        out.println("<p>Usuario: " + usuario + "</p>");
        out.println("<p>Password: " + password + "</p>");

        out.println("</body>");
        out.println("</html>");
    }
}