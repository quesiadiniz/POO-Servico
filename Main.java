import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        List<Servico> lista = new ArrayList<>();

        lista.add(new Instalacao(001, "Empresa A", "impressora antiga", "Impressora XYZ"));
        lista.add(new Manutencao(002, "Empresa B", "equipamento novo", "Não liga"));
        lista.add(new Vistoria(003, "Empresa C", "vistoria de rotina", "Relatório: OK"));

        Processador processador = new Processador();
        processador.processar(lista);
    }
}