package org.example.model;

import java.time.LocalDate;

public class Pedido {
    private int id;
    private int cliente_id;
    private LocalDate dataPedido;
    private double volume_m3;
    private double peso_kg;
    private Status status;

    public enum Status{
        PENDENTE,
        ENTREGUE,
        CANCELADO
    }

    public Pedido(){
        this.id = id;
        this.cliente_id = cliente_id;
        this.dataPedido = dataPedido;
        this.volume_m3 = volume_m3;
        this.peso_kg = peso_kg;
        this.status = status;
    }
    public Pedido(Cliente cliente_id, LocalDate dataPedido, double volume_m3, double peso_kg, Status status){
        this.cliente_id = cliente_id.getId();
        this.dataPedido = dataPedido;
        this.volume_m3 = volume_m3;
        this.peso_kg = peso_kg;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCliente_id() {
        return cliente_id;
    }

    public void setCliente_id(int cliente_id) {
        this.cliente_id = cliente_id;
    }

    public void setDataPedido(LocalDate dataPedido) {
        this.dataPedido = dataPedido;
    }
    public LocalDate getDataPedido(){
        this.dataPedido = dataPedido;
        return dataPedido;
    }

    public double getVolume_m3() {
        return volume_m3;
    }

    public void setVolume_m3(double volume_m3) {
        this.volume_m3 = volume_m3;
    }

    public double getPeso_kg() {
        return peso_kg;
    }

    public void setPeso_kg(double peso_kg) {
        this.peso_kg = peso_kg;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
