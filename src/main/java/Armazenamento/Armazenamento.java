package Armazenamento;

import Model.Tarefa;

import java.io.*;
import java.util.ArrayList;

public class Armazenamento {
    private static final String CAMINHO_TAREFA = "tarefas.dat";

    public static void gravarTarefa(ArrayList<Tarefa> lista){
        File arq = new File(CAMINHO_TAREFA);

        try {
            //arq.delete();
            //arq.createNewFile();

            ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(arq));

            output.writeObject(lista);
            output.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static ArrayList<Tarefa> lerTarefa(){
        ArrayList<Tarefa> lista = new ArrayList<>();
        try{
            File arq = new File(CAMINHO_TAREFA);
            if (arq.exists()){
                ObjectInputStream input = new ObjectInputStream(new FileInputStream(arq));
                lista = (ArrayList<Tarefa>)input.readObject();
                input.close();
            }
        }catch (IOException | ClassNotFoundException e){
            throw new RuntimeException(e);
        }
        return lista;
    }
}
