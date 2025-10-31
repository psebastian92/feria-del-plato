<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Nuevo Cliente</title>
    <!-- Vinculación con CSS externo -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos-cliente-crear.css">
</head>
<body>

<h2>Registrar nuevo cliente</h2>

<form action="${pageContext.request.contextPath}/SvClienteCrear" method="post" onsubmit="return validarFormulario()">
    
    <label>Nombre:</label>
    <input type="text" name="nombre" required>

    <label>Apellido:</label>
    <input type="text" name="apellido" required>
    
    <label>Teléfono:</label>
    <input type="text" id="telefono" name="telefono" maxlength="10" placeholder="Ej: 3512345678" required>
    <div id="errorTelefono" class="error"></div>

    <label>Rol:</label>
    <select id="rol" name="rol" required onchange="mostrarCursos()">
        <option value="">Seleccione...</option>
        <option value="Alumno">Alumno</option>
        <option value="Profesor">Profesor</option>
        <option value="Invitado">Invitado</option>
    </select>

    <!-- Campo dinámico: Detalle o Curso -->
    <div id="detalleContainer">
        <label>Detalle (curso alumno / área docente):</label>
        <input type="text" id="detalle" name="detalle">
    </div>

    <!-- Menú de cursos oculto por defecto -->
    <div id="cursoContainer" style="display:none;">
        <label>Curso:</label>
        <select id="cursoSelect" name="detalle">
            <option value="">Seleccione un curso...</option>
            <optgroup label="1° Año">
                <option value="1A">1A</option>
                <option value="1B">1B</option>
                <option value="1C">1C</option>
                <option value="1D">1D</option>
            </optgroup>
            <optgroup label="2° Año">
                <option value="2A">2A</option>
                <option value="2B">2B</option>
                <option value="2C">2C</option>
                <option value="2D">2D</option>
            </optgroup>
            <optgroup label="3° Año">
                <option value="3ro TGAO">3ro TGAO</option>
                <option value="3ro TC">3ro TC</option>
                <option value="3ro TME">3ro TME</option>
                <option value="3ro Bachiller">3ro Bachiller</option>
            </optgroup>
            <optgroup label="4° Año">
                <option value="4to TGAO">4to TGAO</option>
                <option value="4to TC">4to TC</option>
                <option value="4to TME">4to TME</option>
                <option value="4to Bachiller">4to Bachiller</option>
            </optgroup>
            <optgroup label="5° Año">
                <option value="5to TGAO">5to TGAO</option>
                <option value="5to TC">5to TC</option>
                <option value="5to TME">5to TME</option>
                <option value="5to Bachiller">5to Bachiller</option>
            </optgroup>
            <optgroup label="6° Año">
                <option value="6to TGAO">6to TGAO</option>
                <option value="6to TC">6to TC</option>
                <option value="6to TME">6to TME</option>
            </optgroup>
        </select>
    </div>

    <button type="submit">💾 Guardar</button>
</form>

<br>
<a href="${pageContext.request.contextPath}/SvClienteListar">← Volver a la lista</a>

<script>
// ==== VALIDACIÓN DE TELÉFONO ====
const inputTelefono = document.getElementById("telefono");
const errorDiv = document.getElementById("errorTelefono");
const regex = /^[0-9]{8,10}$/;

inputTelefono.addEventListener("input", function () {
    this.value = this.value.replace(/[^0-9]/g, "");
    validarTelefonoEnVivo();
});

function validarTelefonoEnVivo() {
    const telefono = inputTelefono.value.trim();
    if (!regex.test(telefono)) {
        errorDiv.textContent = "Debe tener entre 8 y 10 dígitos numéricos.";
        return false;
    } else {
        errorDiv.textContent = "";
        return true;
    }
}

// ==== MOSTRAR U OCULTAR CURSO SEGÚN ROL ====
function mostrarCursos() {
    const rol = document.getElementById("rol").value;
    const cursoContainer = document.getElementById("cursoContainer");
    const detalleContainer = document.getElementById("detalleContainer");

    if (rol === "Alumno") {
        cursoContainer.style.display = "block";
        detalleContainer.style.display = "none";
    } else {
        cursoContainer.style.display = "none";
        detalleContainer.style.display = "block";
    }
}

// ==== VALIDACIÓN FINAL ANTES DE ENVIAR ====
function validarFormulario() {
    const rol = document.getElementById("rol").value;
    const cursoSelect = document.getElementById("cursoSelect");
    const detalle = document.getElementById("detalle").value.trim();

    if (!validarTelefonoEnVivo()) return false;

    if (rol === "Alumno" && cursoSelect.value === "") {
        alert("Debe seleccionar un curso para el alumno.");
        return false;
    }

    if (rol !== "Alumno" && detalle === "") {
        alert("Debe indicar el área o detalle correspondiente.");
        return false;
    }

    return true;
}
</script>

</body>
</html>
