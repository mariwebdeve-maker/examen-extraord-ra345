package org.lapaloma.examen.aaee.vo;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

public class Coche {

    private Integer id;

    @NotBlank(message = "Marca es obligatoria")
    private String marca;

    @NotBlank(message = "Modelo es obligatorio")
    private String modelo;

    @NotNull(message = "Cilindrada es obligatoria")
    @Positive(message = "Cilindrada debe ser mayor que 0")
    private Integer cilindrada;

    public Coche() {}

    public Coche(Integer id, String marca, String modelo, Integer cilindrada) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.cilindrada = cilindrada;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Integer getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(Integer cilindrada) {
        this.cilindrada = cilindrada;
    }

    @Override
    public String toString() {
        return "Coche [id=" + id + ", marca=" + marca + ", modelo=" + modelo + ", cilindrada=" + cilindrada + "]";
    }
}
