package Interface;

import Model.Tarefa;

import java.util.List;

public interface ToDo {
    public void criarTarefa(String nome, String descricao);
    public void addTarefa(Tarefa tarefa);
    public void removerTarefa(Tarefa tarefa);
    public void removerTarefaPeloID(int id);
    public List<Tarefa> listarTarefas();
    public void realizarTarefa(String tipo, String nome);
    public void realizarTarefaPeloID(int id);
}
