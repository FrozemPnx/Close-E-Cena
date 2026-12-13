package App;

import GUI.TelaInicial;
import Persistencia.ArquivoDados;
import Persistencia.DadosSistema;

public class Main {
    public static void main(String[] args) {
        ArquivoDados arquivo = new ArquivoDados();
        DadosSistema dados = arquivo.carregar();

        Runtime.getRuntime().addShutdownHook(new Thread(() -> arquivo.salvar(dados)));

        TelaInicial t = new TelaInicial(dados.getClientes(), dados.getEquipamentos(), dados.getLocacoes());
        t.setVisible(true);
    }
}