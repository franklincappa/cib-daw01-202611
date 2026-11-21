package com.cibertec.clientes.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name="cliente")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_cliente")
    private Integer idCliente;

    @ManyToOne
    @JoinColumn(name="id_tipo_documento")
    private TipoDocumento tipoDocumento;

    @Column(name="numero_documento")
    private String numeroDocumento;
    private String nombres;
    private String apellidos;
    private String email;
    private String telefono;
    private String direccion;

    @ManyToOne
    @JoinColumn(name="id_departamento")
    private Departamento departamento;

    @Column(name="fecha_registro", insertable = false, updatable = false)
    private LocalDate fechaRegistro;
}
