<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="components/header.jsp"%>
<%@include file="components/bodyprimeraparte.jsp"%>

<h1>Alta Horarios</h1>
<p>Complete los datos para crear un nuevo horario.</p>

<form class="user" action="SvHorario" method="POST">
    <div class="form-group col">

        <div class="col-sm-6 mb-3">
            <input type="text" class="form-control form-control-user" id="hora_inicio" name="hora_inicio"
                   placeholder="Hora inicio (ej: 08:00)">
        </div>

        <div class="col-sm-6 mb-3">
            <input type="text" class="form-control form-control-user" id="horario_fin" name="horario_fin"
                   placeholder="Hora fin (ej: 12:00)">
        </div>

    </div>

    <button class="btn btn-primary btn-user btn-block" type="submit">
        Crear Horario
    </button>

</form>

<%@include file="components/bodyfinal.jsp"%>