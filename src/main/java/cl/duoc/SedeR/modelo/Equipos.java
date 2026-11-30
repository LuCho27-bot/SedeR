package cl.duoc.SedeR.modelo;

import java.io.Serializable;

public class Equipos extends Producto implements IReparable {
    private int codigoEquipo;
    private String modelo;
    private int ram;
    private int discoDuro;
    private String tipoDisco;
    private String cpu;
    private String gpu;
    private String falla;
    private boolean estado;

    public Equipos(String nombre, String marca, String modelo,
                   int codigoEquipo, int ram, String tipoDisco, int discoDuro,
                   String cpu, String gpu, String falla, boolean estado) {
        super(nombre, marca);
        this.modelo = modelo;
        this.codigoEquipo = codigoEquipo;
        this.ram = ram;
        this.tipoDisco = tipoDisco;
        this.discoDuro = discoDuro;
        this.cpu = cpu;
        this.gpu = gpu;
        this.falla = falla;
        this.estado = estado;
    }

    public String getTipoDisco() {
        return tipoDisco;
    }

    public void setTipoDisco(String tipoDisco) {
        this.tipoDisco = tipoDisco;
    }

    public int getCodigoEquipo() {
        return codigoEquipo;
    }

    public void setCodigoEquipo(int codigoEquipo) {
        this.codigoEquipo = codigoEquipo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public int getDiscoDuro() {
        return discoDuro;
    }

    public void setDiscoDuro(int discoDuro) {
        this.discoDuro = discoDuro;
    }

    public String getGpu() {
        return gpu;
    }

    public void setGpu(String gpu) {
        this.gpu = gpu;
    }

    public String getCpu() {
        return cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    public String getFalla() {
        return falla;
    }

    public void setFalla(String falla) {
        this.falla = falla;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }


    @Override
    public String toString() {
        return "Equipos{" +
                "codigoEquipo=" + codigoEquipo +
                ", modelo='" + modelo + '\'' +
                ", ram=" + ram +
                ", discoDuro=" + discoDuro +
                ", tipoDisco='" + tipoDisco + '\'' +
                ", cpu='" + cpu + '\'' +
                ", gpu='" + gpu + '\'' +
                ", falla='" + falla + '\'' +
                ", estado=" + estado +
                '}';
    }

    @Override
    public void diagnosticar(String diagnostico) {
        setFalla(diagnostico);


    }

    @Override
    public void reparar() {
        setEstado(true);

    }
}
