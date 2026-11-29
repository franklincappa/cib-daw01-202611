package pe.edu.demo.clientes.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

// Lo que el front ENVÍA para crear o editar un cliente (JSON -> Java).
// Las relaciones llegan solo como ids: idTipoDocumento e idDepartamento.
@Schema(description = "Datos para registrar o actualizar un cliente")
public record ClienteRequest(

        @Schema(description = "Id del tipo de documento (1 = DNI)", example = "1")
        @NotNull(message = "El tipo de documento es obligatorio")
        Integer idTipoDocumento,

        @Schema(example = "73456789")
        @NotBlank(message = "El número de documento es obligatorio")
        String numeroDocumento,

        @Schema(example = "Rosa")
        @NotBlank(message = "Los nombres son obligatorios")
        String nombres,

        @Schema(example = "Medina Paz")
        @NotBlank(message = "Los apellidos son obligatorios")
        String apellidos,

        @Schema(example = "rmedina@gmail.com")
        @Email(message = "Formato de email no válido")
        String email,

        @Schema(example = "987111222")
        String telefono,

        @Schema(example = "Av. Ejército 1020")
        String direccion,

        @Schema(description = "Id del departamento (4 = Arequipa)", example = "4")
        @NotNull(message = "El departamento es obligatorio")
        Integer idDepartamento
) {
}
