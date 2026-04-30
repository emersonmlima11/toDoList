package Model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public class Tarefa implements Serializable {
    private String tipo, descricao;
    private LocalDate dataDeCriacao;
    private int id;
    private boolean status;

    public Tarefa(String tipo, String descricao){
        this.tipo = tipo;
        this.descricao = descricao;
        this.dataDeCriacao = LocalDate.now();
        this.status = false;
    }

    public Tarefa(String tipo, String descricao, LocalDate data){
        this.tipo = tipo;
        this.descricao = descricao;
        this.dataDeCriacao = data;
        this.status = false;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Tarefa tarefa = (Tarefa) o;
        return Objects.equals(tipo, tarefa.tipo) && Objects.equals(descricao, tarefa.descricao) && Objects.equals(dataDeCriacao, tarefa.dataDeCriacao);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tipo, descricao, dataDeCriacao);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDate getDataDeCriacao() {
        return dataDeCriacao;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setDataDeCriacao(LocalDate dataDeCriacao) {
        this.dataDeCriacao = dataDeCriacao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String status(){
        if(!this.status){
            return "Model.Tarefa não realizada";
        }else {
            return "Model.Tarefa realizada";
        }
    }

    @Override
    public String toString() {
        return "Id: "+this.id+" Model.Tarefa: "+this.tipo
                +", "+this.descricao
                +". Data: "+this.dataDeCriacao
                +" Status: "+this.status();
    }
}
