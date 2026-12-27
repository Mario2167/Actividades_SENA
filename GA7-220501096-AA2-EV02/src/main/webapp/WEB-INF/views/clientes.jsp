<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Gestión de clientes | Electra</title><link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<header><h1>Electra | Gestión de clientes</h1><p>Módulo Comercial</p></header>
<main class="contenedor">
  <div class="barra">
    <form method="get" action="${pageContext.request.contextPath}/clientes">
      <label for="filtro">Buscar por NIT, razón social o dirección</label>
      <input id="filtro" name="filtro" value="<c:out value='${param.filtro}'/>" placeholder="Ingrese un criterio">
      <button type="submit">Consultar</button>
    </form>
    <a class="boton" href="${pageContext.request.contextPath}/clientes?accion=nuevo">Registrar cliente</a>
  </div>
  <div class="tabla-contenedor">
  <table>
    <thead><tr><th>ID</th><th>NIT</th><th>Razón social</th><th>Dirección</th><th>Estado</th><th>Fecha modificación</th><th>Acciones</th></tr></thead>
    <tbody>
      <c:forEach var="cliente" items="${clientes}">
        <tr>
          <td><c:out value="${cliente.idCliente}"/></td><td><c:out value="${cliente.nit}"/></td>
          <td><c:out value="${cliente.razonSocial}"/></td><td><c:out value="${cliente.direccion}"/></td>
          <td><c:out value="${cliente.estado}"/></td><td><c:out value="${cliente.fechaModificacion}"/></td>
          <td class="acciones">
            <a href="${pageContext.request.contextPath}/clientes?accion=editar&id=${cliente.idCliente}">Editar</a>
            <c:if test="${cliente.estado ne 'Inactivo'}">
              <form method="post" action="${pageContext.request.contextPath}/clientes" onsubmit="return confirm('¿Inactivar este cliente?');">
                <input type="hidden" name="accion" value="inactivar"><input type="hidden" name="id" value="${cliente.idCliente}">
                <button class="secundario" type="submit">Inactivar</button>
              </form>
            </c:if>
          </td>
        </tr>
      </c:forEach>
      <c:if test="${empty clientes}"><tr><td colspan="7" class="vacio">No se encontraron clientes.</td></tr></c:if>
    </tbody>
  </table>
  </div>
</main>
</body></html>
