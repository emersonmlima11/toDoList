package Gerenciador;

import Model.Tarefa;
import Armazenamento.Armazenamento;
import Interface.ToDo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ToDoList implements ToDo, Serializable {
    private List<Tarefa> tarefas;

    public ToDoList(){
        this.tarefas = Armazenamento.lerTarefa();
    }

    private int getProximoId(){
        if(tarefas.isEmpty()){
            return 1;
        }else {
            return tarefas.getLast().getId() + 1; // captura o id da ultima tarefa armazenada
        }
    }

    @Override
    public void addTarefa(Tarefa t) {
        this.tarefas.add(t);
        Armazenamento.gravarTarefa((ArrayList<Tarefa>) tarefas);
    }

    @Override
    public void criarTarefa(String tipo, String descricao) {
        Tarefa t = new Tarefa(tipo, descricao);
        t.setId(getProximoId());
        this.tarefas.add(t);
        Armazenamento.gravarTarefa((ArrayList<Tarefa>) tarefas);
    }

    @Override
    public void removerTarefa(Tarefa tarefa) {
        this.tarefas.remove(tarefa);
        Armazenamento.gravarTarefa((ArrayList<Tarefa>) tarefas);
    }

    @Override
    public void removerTarefaPeloID(int id) {
        tarefas.removeIf(t -> t.getId() == id);
        Armazenamento.gravarTarefa((ArrayList<Tarefa>) tarefas);
    }

    @Override
    public List<Tarefa> listarTarefas() {
        return this.tarefas;
    }

    @Override
    public void realizarTarefa(String tipo, String descricao) {
        for(Tarefa t : this.tarefas){
            if(t.getTipo().equals(tipo) && t.getDescricao().equals(descricao)){
                t.setStatus(true);
            }
        }
        Armazenamento.gravarTarefa((ArrayList<Tarefa>) tarefas);
    }

    @Override
    public void realizarTarefaPeloID(int id) {
        for(Tarefa t : this.tarefas){
            if(t.getId() == id){
                t.setStatus(true);
            }
        }
        Armazenamento.gravarTarefa((ArrayList<Tarefa>) tarefas);
    }
}
