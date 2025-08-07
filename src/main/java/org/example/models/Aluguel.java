package org.example.models;

import java.time.LocalDate;
import java.util.Date;

public class Aluguel {

    private int id;
    private int clienteid;
    private int filmeid;
    private LocalDate aluguel;
    private LocalDate dataDevolucao;

    public Aluguel(int id, int clienteid, int filmeid, LocalDate aluguel, LocalDate dataDevolucao){
        this.id = id;
        this.clienteid = clienteid;
        this.filmeid = filmeid;
        this.aluguel = aluguel;
        this.dataDevolucao = dataDevolucao;
    }

    public Aluguel( int clienteid,int filmeid, LocalDate aluguel,LocalDate dataDevolucao){
        this.clienteid = clienteid;
        this.filmeid = filmeid;
        this.aluguel = aluguel;
        this.dataDevolucao = dataDevolucao;
    }
    public Aluguel (int id,LocalDate aluguel){
        this.id = id;
        this.aluguel = aluguel;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getClienteid() {
        return clienteid;
    }

    public void setClienteid(int clienteid) {
        this.clienteid = clienteid;
    }

    public int getFilmeid() {
        return filmeid;
    }

    public void setFilmeid(int filmeid) {
        this.filmeid = filmeid;
    }

    public LocalDate getAluguel() {
        return aluguel;
    }

    public void setAluguel(LocalDate aluguel) {
        this.aluguel = aluguel;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }
}
