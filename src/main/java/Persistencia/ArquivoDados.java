package Persistencia;

import java.io.*;

public class ArquivoDados {

    private final String caminho = "dados.dat";

    public void salvar(DadosSistema dados) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(caminho))) {
            out.writeObject(dados);
        } catch (IOException ex) {
            System.out.println("Erro ao salvar os dados: " + ex.getMessage());
        }
    }

    public DadosSistema carregar() {
        File arquivo = new File(caminho);
        if (!arquivo.exists()) {
            return new DadosSistema();
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(arquivo))) {
            return (DadosSistema) in.readObject();
        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao carregar os dados: " + ex.getMessage());
            return new DadosSistema();
        }
    }
}
