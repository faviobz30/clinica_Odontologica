package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import logica.Controladora;
import logica.Horario;

@WebServlet(name = "SvEditHorario", urlPatterns = {"/SvEditHorario"})
public class SvEditHorario extends HttpServlet {

    Controladora control = new Controladora();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Horario hor = control.traerHorario(id);

        HttpSession misession = request.getSession();
        misession.setAttribute("horEditar", hor);

        response.sendRedirect("editarHorario.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession misession = request.getSession();
        Horario hor = (Horario) misession.getAttribute("horEditar");

        String horaInicio = request.getParameter("hora_inicio");
        String horarioFin = request.getParameter("horario_fin");

        hor.setHora_inicio(horaInicio);
        hor.setHorario_fin(horarioFin);

        control.editarHorario(hor);

        response.sendRedirect("SvHorario");
    }

    @Override
    public String getServletInfo() {
        return "Servlet para edición de horarios";
    }

}
