<%@page import="logica.Horario"%>
<%@page import="logica.Usuario"%>
<%@page import="java.util.List"%>
<%@page import="logica.Controladora"%>
<%@page import="logica.Odontologo"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="components/header.jsp"%>
<%@include file="components/bodyprimeraparte.jsp"%>

<%
    Odontologo odo = (Odontologo) request.getSession().getAttribute("odoEditar");
    Controladora control = new Controladora();
    List<Usuario> listaUsuarios = control.getUsuarios();
    List<Horario> listaHorarios = control.getHorarios();
%>

<h1>Edición de Odontólogo</h1>
<p>Modifique los datos del odontólogo y guarde los cambios.</p>

<form class="odo" action="SvEditOdontologo" method="POST">
    <div class="form-group col">

        <div class="col-sm-6 mb-3">
            <input type="text" class="form-control form-control-user" id="dni" name="dni"
                   placeholder="DNI" value="<%=odo.getDni()%>">
        </div>

        <div class="col-sm-6 mb-3">
            <input type="text" class="form-control form-control-user" id="nombre" name="nombre"
                   placeholder="Nombre" value="<%=odo.getNombre()%>">
        </div>

        <div class="col-sm-6 mb-3">
            <input type="text" class="form-control form-control-user" id="apellido" name="apellido"
                   placeholder="Apellido" value="<%=odo.getApellido()%>">
        </div>

        <div class="col-sm-6 mb-3">
            <input type="text" class="form-control form-control-user" id="telefono" name="telefono"
                   placeholder="Teléfono" value="<%=odo.getTelefono()%>">
        </div>

        <div class="col-sm-6 mb-3">
            <input type="text" class="form-control form-control-user" id="direccion" name="direccion"
                   placeholder="Dirección" value="<%=odo.getDireccion()%>">
        </div>

        <div class="col-sm-6 mb-3">
            <label>Fecha de Nacimiento</label>
            <input type="date" class="form-control form-control-user" id="fecha_nac" name="fecha_nac"
                   value="<%= new java.text.SimpleDateFormat("yyyy-MM-dd").format(odo.getFecha_nac()) %>">
        </div>

        <div class="col-sm-6 mb-3">
            <input type="text" class="form-control form-control-user" id="especialidad" name="especialidad"
                   placeholder="Especialidad" value="<%=odo.getEspecialidad()%>">
        </div>

        <div class="col-sm-6 mb-3">
            <label>Usuario asociado</label>
            <select class="form-control" id="id_usuario" name="id_usuario">
                <% for (Usuario u : listaUsuarios) { %>
                    <option value="<%=u.getId_usuario()%>"
                        <%= (odo.getUnUsuario() != null && odo.getUnUsuario().getId_usuario() == u.getId_usuario()) ? "selected" : "" %>>
                        <%=u.getNombreUsuario()%> (<%=u.getRol()%>)
                    </option>
                <% } %>
            </select>
        </div>

        <div class="col-sm-6 mb-3">
            <label>Horario</label>
            <select class="form-control" id="id_horario" name="id_horario">
                <% for (Horario h : listaHorarios) { %>
                <option value="<%=h.getId_horario()%>"
                        <%= (odo.getUnHorario() != null
            && odo.getUnHorario().getId_horario() == h.getId_horario()) ? "selected" : ""%>>
                    <%=h.getHora_inicio()%> - <%=h.getHorario_fin()%>
                </option>
                <% } %>
            </select>
        </div>

    </div>

    <button class="btn btn-primary btn-user btn-block" type="submit">
        Guardar Modificación
    </button>

</form>

<%@include file="components/bodyfinal.jsp"%>