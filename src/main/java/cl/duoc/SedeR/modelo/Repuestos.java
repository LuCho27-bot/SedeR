package cl.duoc.SedeR.modelo;

import java.io.Serializable;

public class Repuestos extends Producto implements IGestionStock{
    private int codigo;
    private int stock;
    private int valor;

    public Repuestos(String nombre, String marca, int codigo, int stock, int valor) {
        super(nombre, marca);
        this.codigo = codigo;
        setValor(valor);
        setStock(stock);
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock >= 0){
            this.stock = stock;
        } else {
            System.out.println("El stock no puede ser menor a 0");
        }
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        if (valor >= 0) {
            this.valor = valor;
        } else {
            System.out.println("El valor no puede ser menor a 0");
        }
    }

    @Override
    public String toString() {
        return "Repuestos{" +
                "codigo=" + codigo +
                ", stock=" + stock +
                ", valor=" + valor +
                '}';
    }

    @Override
    public void agregarStock(int cantidad) {
        if (cantidad > 0) {
            this.stock += cantidad;
        } else {
            System.out.println("El stock no puede ser menor a 0");
        }
    }

    @Override
    public void descontarStock(int cantidad) {
            if (cantidad > 0 && cantidad <= stock) {
                this.stock -= cantidad;
            }else {
                System.out.println("El stock no puede ser menor a 0");
            }

        }


}
