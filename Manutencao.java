public class Manutencao extends Servico {
    private String descricaoProblema;
    private boolean concluido = false;

    public Manutencao(int numSolicitacao, String cliente, String dados, String descricaoProblema) {
        super(numSolicitacao, cliente, dados, "Manutenção");
        this.descricaoProblema = descricaoProblema;
    }

    @Override
    public void executar() {
        validarCliente();
        if (descricaoProblema == null || descricaoProblema.trim().isEmpty()) {
            throw new IllegalStateException("Manutenção recusada: descrição do defeito não informada (serviço numero:" + numSolicitacao + ")");
        }
        // registra defeito
        System.out.println("[Manutenção] Serviço #" + numSolicitacao + ": defeito registrado: '" + descricaoProblema + "'.");
        concluido = true;
        // mensagem de confirmação
        System.out.println("[Manutenção] Serviço #" + numSolicitacao + ": manutenção concluída para o cliente '" + cliente + "'.");
    }

    public boolean manutencaoConcluido() {
        return concluido;
    }
}