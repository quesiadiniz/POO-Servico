public class Vistoria extends Servico {
    private String relatorio;
    private boolean vistoriado = false;


    public Vistoria(int numSolicitacao, String cliente, String dados, String relatorio) {
        super(numSolicitacao, cliente, dados, "Vistoria");
        this.relatorio = relatorio;
    }


    @Override
    public void executar() {
        validarCliente();
        // verificar se relatório existe
        if (relatorio == null || relatorio.trim().isEmpty()) {
            throw new IllegalStateException("Vistoria recusada: relatório não fornecido (serviço numero:" + numSolicitacao + ")");
        }
        // registrar vistoria
        vistoriado = true;
        // mensagem de confirmação relatorio
        System.out.println("[Vistoria] Serviço #" + numSolicitacao + ": relatório gerado para o cliente '" + cliente + "'.");
    }


    public boolean isVistoriado() {
      return vistoriado;
    }
}