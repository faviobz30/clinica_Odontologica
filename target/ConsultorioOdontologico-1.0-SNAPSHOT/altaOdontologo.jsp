<%@page import="logica.Horario"%>
<%@page import="logica.Usuario"%>
<%@page import="java.util.List"%>
<%@page import="logica.Controladora"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="components/header.jsp"%>
<%@include file="components/bodyprimeraparte.jsp"%>

<%
    Controladora control = new Controladora();
    List<Usuario> listaUsuarios = control.getUsuarios();
    List<Horario> listaHorarios = control.getHorarios();
%>

<h1>Alta Odontólogos</h1>
<p>Complete los datos para crear un nuevo odontólogo.</p>

<form class="odo" action="SvOdontologo" method="POST">
    <div class="form-group col">

        <div class="col-sm-6 mb-3">
            <input type="text" class="form-control form-control-user" id="dni" name="dni"
                   placeholder="DNI">
        </div>

        <div class="col-sm-6 mb-3">
            <input type="text" class="form-control form-control-user" id="nombre" name="nombre"
                   placeholder="Nombre">
        </div>

        <div class="col-sm-6 mb-3">
            <input type="text" class="form-control form-control-user" id="apellido" name="apellido"
                   placeholder="Apellido">
        </div>

        <div class="col-sm-6 mb-3">
            <input type="text" class="form-control form-control-user" id="telefono" name="telefono"
                   placeholder="Teléfono">
        </div>

        <div class="col-sm-6 mb-3">
            <input type="text" class="form-control form-control-user" id="direccion" name="direccion"
                   placeholder="Dirección">
        </div>

        <div class="col-sm-6 mb-3">
            <label>Fecha de Nacimiento</label>
            <input type="date" class="form-control form-control-user" id="fecha_nac" name="fecha_nac">
        </div>

        <div class="col-sm-6 mb-3">
            <input type="text" class="form-control form-control-user" id="especialidad" name="especialidad"
                   placeholder="Especialidad">
        </div>

        <div class="col-sm-6 mb-3">
            <label>Usuario asociado</label>
            <select class="form-control" id="id_usuario" name="id_usuario">
                <% for (Usuario u : listaUsuarios) { %>
                    <option value="<%=u.getId_usuario()%>">
                        <%=u.getNombreUsuario()%> (<%=u.getRol()%>)
                    </option>
                <% } %>
            </select>
        </div>

        <div class="col-sm-6 mb-3">
            <label>Horario</label>
            <select class="form-control" id="id_horario" name="id_horario">
                <% for (Horario h : listaHorarios) { %>
                    <!-- Ajusta qué se muestra según tu clase Horario -->
                    <option value="<%=h.getId_horario()%>">
                        <%=h.getHora_inicio()%> - <%=h.getHorario_fin()%>
                    </option>
                <% } %>
            </select>
        </div>

    </div>

    <button class="btn btn-primary btn-user btn-block" type="submit">
        Crear Odontólogo
    </button>
    <hr>

</form>

<%@include file="components/bodyfinal.jsp"%>