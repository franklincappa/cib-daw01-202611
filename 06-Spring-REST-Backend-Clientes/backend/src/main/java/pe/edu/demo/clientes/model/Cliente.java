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

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cliente")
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

    // UN cliente tiene MUCHOS contactos.
    // mappedBy = "cliente": la relación la controla el atributo "cliente" de ClienteContacto (lado dueño, tiene la FK).
    // cascade ALL + orphanRemoval: al eliminar el cliente se eliminan sus contactos.
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("nombreContacto ASC")
    private List<ClienteContacto> contactos = new ArrayList<>();

    @PrePersist   // Se ejecuta justo antes del INSERT
    void antesDeInsertar() {
        if (fechaRegistro == null) fechaRegistro = LocalDate.now();
    }

    // ---- Getters y Setters ----
    public Integer getIdCliente() { return idCliente; }
    public void setIdCliente(Integer idCliente) { this.idCliente = idCliente; }

    public TipoDocumento getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(TipoDocumento tipoDocumento) { this.tipoDocumento = tipoDocumento; }

    public String getNumeroDocumento() { return numeroDocumento; }
    public void setNumeroDocumento(String numeroDocumento) { this.numeroDocumento = numeroDocumento; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public Departamento getDepartamento() { return departamento; }
    public void setDepartamento(Departamento departamento) { this.departamento = departamento; }

    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public List<ClienteContacto> getContactos() { return contactos; }
    public void setContactos(List<ClienteContacto> contactos) { this.contactos = contactos; }
}
