package pe.gob.ministeriopublico.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "sede")
public class Sede {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_sede")
    private Integer idSede;

    @ManyToOne
    @JoinColumn(name = "id_distrito_fiscal", nullable = false)
    private DistritoFiscal distritoFiscal;

    @Column(name = "nombre_sede", nullable = false, length = 150)
    private String nombreSede;

    @Column(name = "direccion", length = 300)
    private String direccion;

    public Sede() {
    }

    public Integer getIdSede() {
        return idSede;
    }

    public void setIdSede(Integer idSede) {
        this.idSede = idSede;
    }

    public DistritoFiscal getDistritoFiscal() {
        return distritoFiscal;
    }

    public void setDistritoFiscal(DistritoFiscal distritoFiscal) {
        this.distritoFiscal = distritoFiscal;
    }

    public String getNombreSede() {
        return nombreSede;
    }

    public void setNombreSede(String nombreSede) {
        this.nombreSede = nombreSede;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}