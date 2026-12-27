<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
<title>Formulario de cliente | Electra</title><link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css"></head>
<body><header><h1>Electra | Gestión de clientes</h1><p>Módulo Comercial</p></header>
<main class="formulario">
  <h2><c:choose><c:when test="${not empty cliente}">Editar cliente</c:when><c:otherwise>Registrar cliente</c:otherwise></c:choose></h2>
  <c:if test="${not empty error}"><p class="error"><c:out value="${error}"/></p></c:if>
  <form method="post" action="${pageContext.request.contextPath}/clientes">
    <c:choose><c:when test="${not empty cliente}"><input type="hidden" name="accion" value="actualizar"><input type="hidden" name="id" value="${cliente.idCliente}"></c:when>
    <c:otherwise><input type="hidden" name="accion" value="crear"></c:otherwise></c:choose>
    <label for="nit">NIT *</label><input id="nit" name="nit" maxlength="30" required value="<c:out value='${cliente.nit}'/>">
    <label for="razonSocial">Razón social *</label><input id="razonSocial" name="razonSocial" maxlength="150" required value="<c:out value='${cliente.razonSocial}'/>">
    <label for="direccion">Dirección</label><input id="direccion" name="direccion" maxlength="200" value="<c:out value='${cliente.direccion}'/>">
    <div class="acciones-form"><button type="submit">Guardar</button><a class="boton secundario" href="${pageContext.request.contextPath}/clientes">Cancelar</a></div>
  </form>
</main></body></html>
