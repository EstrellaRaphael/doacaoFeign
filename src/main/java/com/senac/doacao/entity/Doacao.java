package com.senac.doacao.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "doacao")
public class Doacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "doacao_id", nullable = false)
    private int doacaoId;

    @Column(name = "doacao_data", nullable = false)
    private Date data;

    @Column(name = "doacao_valor", nullable = false)
    private int valor;

    @Column(name = "doacao_status", nullable = false)
    private int status;

    @Column(name = "doador_id", nullable = false)
    private int doadorId;

    // Getters e Setters
    public int getDoacaoId() {
        return doacaoId;
    }

    public void setDoacaoId(int doacaoId) {
        this.doacaoId = doacaoId;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getDoadorId() {
        return doadorId;
    }

    public void setDoadorId(int doadorId) {
        this.doadorId = doadorId;
    }
}
