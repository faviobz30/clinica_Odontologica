package logica;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import persistencia.ControladoraPersistencia;


public class Controladora {
    
    ControladoraPersistencia controlPersis = new ControladoraPersistencia();
    
    public void crearUsuario(String nombreUsuario, String contrasenia, String rol) {
    
        Usuario usu = new Usuario();
        usu.setNombreUsuario(nombreUsuario);
        usu.setContrasenia(contrasenia);
        usu.setRol(rol);
        
        controlPersis.crearUsuario(usu);
        
        }

    public List<Usuario> getUsuarios() {

        return controlPersis.getUsuarios();
        
    }

    public void borrarUsuario(int id) {
        controlPersis.borrarUsuario(id);
    }



    public Usuario traerUsuario(int id) {
        return controlPersis.traerUsuario(id);    }

    public void editarUsuario(Usuario usu) {

        controlPersis.editarUsuario(usu);
    }
    
    //Odontólogo
    
    public void crearOdontologo(String dni, String nombre, String apellido,
                            String telefono, String direccion, Date fechaNac,
                            String especialidad, int idUsuario, int idHorario) {
    
        //CREA EL ODONTOLOGO SETEANDO SUS RESPECTIVOS CAMPOS
        // Campos de Persona (superclase)
        Odontologo odo = new Odontologo();
        odo.setDni(dni);
        odo.setNombre(nombre);
        odo.setApellido(apellido);
        odo.setTelefono(telefono);
        odo.setDireccion(direccion);
        odo.setFecha_nac(fechaNac);
        
        // Campo propio
        odo.setEspecialidad(especialidad);

        // Relaciones
        Usuario usu = controlPersis.traerUsuario(idUsuario);
        odo.setUnUsuario(usu);

        Horario hor = controlPersis.traerHorario(idHorario);
        odo.setUnHorario(hor);
        
        controlPersis.crearOdontologo (odo);

        
        }

    public List<Odontologo> getOdontologos() {
        return controlPersis.getOdontologos();
    }
    public Odontologo traerOdontologo(int id) {
    return controlPersis.traerOdontologo(id);
}

    public void borrarOdontologo(int id) {
        controlPersis.borrarOdontologo(id);
    }

    public void editarOdontologo(Odontologo odo) {
        controlPersis.editarOdontologo(odo);
    }

// Para llenar selects:
    

    public List<Horario> getHorarios() {
        return controlPersis.getHorarios();
    }

    

    public Horario traerHorario(int id) {
        return controlPersis.traerHorario(id);
    }

    // ================== HORARIO ==================

    public void crearHorario(String horaInicio, String horarioFin) {
        Horario hor = new Horario();
        hor.setHora_inicio(horaInicio);
        hor.setHorario_fin(horarioFin);

        controlPersis.crearHorario(hor);
    }


    public void borrarHorario(int id) {
        controlPersis.borrarHorario(id);
    }

    public void editarHorario(Horario hor) {
        controlPersis.editarHorario(hor);
    }

    public boolean comprobarIngreso(String usuario, String contrasenia) {

        boolean ingreso = false;

        List<Usuario> listaUsuarios = new ArrayList<Usuario>();
        listaUsuarios = controlPersis.getUsuarios();
        

        for (Usuario usu : listaUsuarios) {
            if (usu.getNombreUsuario().equals(usuario)) {
                if (usu.getContrasenia().equals(contrasenia)) {
                    ingreso = true;

                } else {
                    ingreso = false;
                }

            }
        }
        return ingreso;
    }
   
     
    }