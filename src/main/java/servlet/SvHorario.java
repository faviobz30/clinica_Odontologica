package servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import logica.Controladora;
import logica.Horario;

@WebServlet(name = "SvHorario", urlPatterns = {"/SvHorario"})
public class SvHorario extends HttpServlet {

    Controladora control = new Controladora();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Horario> listaHorarios = new ArrayList<>();
        listaHorarios = control.getHorarios();

        HttpSession misession = request.getSession();
        misession.setAttribute("listaHorarios", listaHorarios);

        response.sendRedirect("verHorarios.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String horaInicio = request.getParameter("hora_inicio");
        String horarioFin = request.getParameter("horario_fin");

        control.crearHorario(horaInicio, horarioFin);

        response.sendRedirect("SvHorario");
    }

    @Override
    public String getServletInfo() {
        return "Servlet para alta y listado de horarios";
    }

}