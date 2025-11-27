<%@page import="logica.Horario"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="components/header.jsp"%>
<%@include file="components/bodyprimeraparte.jsp"%>

<div class="container-fluid">

    <h1 class="h3 mb-2 text-gray-800">Ver Horarios</h1>
    <p class="mb-4">A continuación podrá visualizar la lista completa de horarios.</p>

    <div class="card shadow mb-4">
        <div class="card-header py-3">
            <h6 class="m-0 font-weight-bold text-primary">Horarios</h6>
        </div>
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                    <thead>
                        <tr>
                            <th>Id</th>
                            <th>Hora inicio</th>
                            <th>Hora fin</th>
                            <th style="width: 210px">Acción</th>
                        </tr>
                    </thead>
                    <tfoot>
                        <tr>
                            <th>Id</th>
                            <th>Hora inicio</th>
                            <th>Hora fin</th>
                            <th style="width: 210px">Acción</th>
                        </tr>
                    </tfoot>
                    <%
                        List<Horario> listaHorarios = (List) request.getSession().getAttribute("listaHorarios");
                    %>
                    <tbody>
                        <% if (listaHorarios != null) {
                               for (Horario hor : listaHorarios) { %>
                        <tr>
                            <td><%=hor.getId_horario()%></td>
                            <td><%=hor.getHora_inicio()%></td>
                            <td><%=hor.getHorario_fin()%></td>

                            <td style="display: flex; width: 230px;">

                                <form name="eliminar" action="SvElimHorario" method="POST">
                                    <button type="submit" class="btn btn-primary btn-user btn-block"
                                            style="background-color:red; margin-right: 5px;">
                                        <i class="fas fa-trash-alt"></i> Eliminar
                                    </button>
                                    <input type="hidden" name="id" value="<%= hor.getId_horario()%>">
                                </form>

                                <form name="editar" action="SvEditHorario" method="GET">
                                    <button type="submit" class="btn btn-primary btn-user btn-block"
                                            style="margin-left: 5px;">
                                        <i class="fas fa-pencil-alt"></i> Editar
                                    </button>
                                    <input type="hidden" name="id" value="<%= hor.getId_horario()%>">
                                </form>

                            </td>
                        </tr>
                        <%   }
                           } %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

</div>

</div>

<%@include file="components/bodyfinal.jsp"%>