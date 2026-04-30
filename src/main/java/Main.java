import Gerenciador.ToDoList;
import Model.Tarefa;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        ToDoList toDo = new ToDoList();
        while(true){
            System.out.println("1 - Criar tarefa\n" +
                    "2 - Remover tarefa\n" +
                    "3 - Realizar tarefa\n" +
                    "4 - Listar tarefas\n" +
                    "0 - Sair");
            System.out.print("Sua escolha: ");
            int escolha = Integer.parseInt(input.nextLine());
            if(escolha == 1){
                System.out.print("\nQual o tipo da Model.Tarefa: ");
                String tipo = input.nextLine();
                System.out.println("\nQual a Model.Tarefa: ");
                String descricao = input.nextLine();
                toDo.criarTarefa(tipo, descricao);
            } else if (escolha == 2) {
                System.out.print("\nQual o id da tarefa: ");
                int id = Integer.parseInt(input.nextLine());
                toDo.removerTarefaPeloID(id);
            } else if (escolha == 3) {
                System.out.print("\nQual o id da tarefa: ");
                int id = Integer.parseInt(input.nextLine());
                toDo.realizarTarefaPeloID(id);
            } else if (escolha == 4){
                List<Tarefa> tarefas = toDo.listarTarefas();
                for(Tarefa t : tarefas){
                    System.out.println(t);
                }
            } else if (escolha == 0) {
                break;
            }
        }
    }
}
