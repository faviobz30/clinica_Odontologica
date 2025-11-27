package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import logica.Controladora;

@WebServlet(name = "SvElimHorario", urlPatterns = {"/SvElimHorario"})
public class SvElimHorario extends HttpServlet {

    Controladora control = new Controladora();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        control.borrarHorario(id);

        response.sendRedirect("SvHorario");
    }

    @Override
    public String getServletInfo() {
        return "Servlet para eliminación de horarios";
    }

}