package pe.edu.demo.clientes.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cliente")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Integer idCliente;

    // Muchos clientes tienen UN tipo de documento.
    // @JoinColumn = nombre de la columna FK en la tabla cliente.
    @ManyToOne
    @JoinColumn(name = "id_tipo_documento")
    private TipoDocumento tipoDocumento;

    @Column(name = "numero_documento")
    private String numeroDocumento;
    private String nombres;
    private String apellidos;
    private String email;
    private String telefono;
    private String direccion;

    // Muchos clientes pertenecen a UN departamento
    @ManyToOne
    @JoinColumn(name = "id_departamento")
    private Departamento departamento;

    // Se asigna al crear (ver @PrePersist) y no cambia al editar
    @Column(name = "fecha_registro", updatable = false)
    private LocalDate fechaRegistro;

    @PrePersist   // Se ejecuta justo antes del INSERT
    void antesDeInsertar() {
        if (fechaRegistro == null) fechaRegistro = LocalDate.now();
    }

}
