package servlet;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import logica.Controladora;
import logica.Horario;
import logica.Odontologo;
import logica.Usuario;

@WebServlet(name = "SvEditOdontologo", urlPatterns = {"/SvEditOdontologo"})
public class SvEditOdontologo extends HttpServlet {

    Controladora control = new Controladora();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Odontologo odo = control.traerOdontologo(id);

        HttpSession misession = request.getSession();
        misession.setAttribute("odoEditar", odo);

        response.sendRedirect("editarOdontologo.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession misession = request.getSession();
        Odontologo odo = (Odontologo) misession.getAttribute("odoEditar");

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

        odo.setDni(dni);
        odo.setNombre(nombre);
        odo.setApellido(apellido);
        odo.setTelefono(telefono);
        odo.setDireccion(direccion);

        try {
            Date fechaNac = new SimpleDateFormat("yyyy-MM-dd").parse(fechaStr);
            odo.setFecha_nac(fechaNac);
        } catch (ParseException ex) {
            ex.printStackTrace();
        }

        odo.setEspecialidad(especialidad);

        Usuario usu = control.traerUsuario(idUsuario);
        odo.setUnUsuario(usu);

        Horario hor = control.traerHorario(idHorario);
        odo.setUnHorario(hor);

        control.editarOdontologo(odo);

        response.sendRedirect("SvOdontologo");
    }

    @Override
    public String getServletInfo() {
        return "Servlet para edición de odontólogos";
    }

}