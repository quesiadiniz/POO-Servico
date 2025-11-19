public abstract class Servico {

    protected int numSolicitacao;
    protected String cliente;
    protected String dados;
    protected String tipoServico;

    public Servico(int numSolicitacao, String cliente, String dados, String tipoServico) {
        this.numSolicitacao = numSolicitacao;
        this.cliente = cliente;
        this.dados = dados;
        this.tipoServico = tipoServico;
    }
    
    public void validarCliente(){
        if (cliente == null || cliente.trim().isEmpty()) {
            throw new IllegalStateException("Validação falha: cliente não informado (serviço numero:" + numSolicitacao + ")");
        }
    }

    public abstract void executar(); // metodo abstrat para implementação de cada tipo de serviço

    public void resumo() {
        System.out.println("--- Resumo do Serviço ---");
        System.out.println("Número: " + numSolicitacao);
        System.out.println("Cliente: " + cliente);
        System.out.println("Tipo: " + tipoServico);
        System.out.println();
    }
    
}
