<%@page import="logica.Horario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="components/header.jsp"%>
<%@include file="components/bodyprimeraparte.jsp"%>

<%
    Horario hor = (Horario) request.getSession().getAttribute("horEditar");
%>

<h1>Edición de Horario</h1>
<p>Modifique los datos del horario y guarde los cambios.</p>

<form class="user" action="SvEditHorario" method="POST">
    <div class="form-group col">

        <div class="col-sm-6 mb-3">
            <input type="text" class="form-control form-control-user" id="hora_inicio" name="hora_inicio"
                   placeholder="Hora inicio" value="<%=hor.getHora_inicio()%>">
        </div>

        <div class="col-sm-6 mb-3">
            <input type="text" class="form-control form-control-user" id="horario_fin" name="horario_fin"
                   placeholder="Hora fin" value="<%=hor.getHorario_fin()%>">
        </div>

    </div>

    <button class="btn btn-primary btn-user btn-block" type="submit">
        Guardar Modificación
    </button>

</form>

<%@include file="components/bodyfinal.jsp"%>