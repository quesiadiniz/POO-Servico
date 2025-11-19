import java.util.List;

public class Processador {

    //metodo que processa os serviços de uma vez
    public void processar(List<Servico> servicos) {
    //executar cada serviço
    for (Servico s : servicos) {
        s.executar();
    }
    //exibir resumo de cada serviço
    for (Servico s : servicos) {
        s.resumo();
    }
    }
}
