package servlet;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import logica.Controladora;
import logica.Odontologo;

@WebServlet(name = "SvOdontologo", urlPatterns = {"/SvOdontologo"})
public class SvOdontologo extends HttpServlet {

    Controladora control = new Controladora();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Odontologo> listaOdontologos = new ArrayList<>();
        listaOdontologos = control.getOdontologos();

        HttpSession misession = request.getSession();
        misession.setAttribute("listaOdontologos", listaOdontologos);

        response.sendRedirect("verOdontologo.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Datos de persona
        String dni = request.getParameter("dni");
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");
        String fechaStr = request.getParameter("fecha_nac");

        // Datos propios
        String especialidad = request.getParameter("especialidad");

        // Relaciones
        int idUsuario = Integer.parseInt(request.getParameter("id_usuario"));
        int idHorario = Integer.parseInt(request.getParameter("id_horario"));

        Date fechaNac = null;
        try {
            fechaNac = new SimpleDateFormat("yyyy-MM-dd").parse(fechaStr);
        } catch (ParseException ex) {
            ex.printStackTrace();
        }

        control.crearOdontologo(dni, nombre, apellido, telefono, direccion, fechaNac,
                                especialidad, idUsuario, idHorario);

        response.sendRedirect("SvOdontologo");
    }

    @Override
    public String getServletInfo() {
        return "Servlet para alta y listado de odontólogos";
    }

}