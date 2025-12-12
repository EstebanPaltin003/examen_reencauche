package com.Reencauche.model;

import jakarta.persistence.*;

@Entity
@Table(name = "rin")

public class Rin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_rin")
    private int idRin;

    @Column(name = "medida")
    private int medida;

    public Rin(int idRin, int medida) {
        this.idRin = idRin;
        this.medida = medida;
    }

    public int getIdRin() {
        return idRin;
    }

    public void setIdRin(int idRin) {
        this.idRin = idRin;
    }

    public int getMedida() {
        return medida;
    }

    public void setMedida(int medida) {
        this.medida = medida;
    }

    @Override
    public String toString() {
        return "Rin{" +
                "idRin=" + idRin +
                ", medida=" + medida +
                '}';
    }
}
