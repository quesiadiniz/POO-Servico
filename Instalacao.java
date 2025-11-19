public class Instalacao extends Servico {
    private String equipamento;
    private boolean instalado = false; // estado alterado pela ação


    public Instalacao(int numSolicitacao, String cliente, String dados, String equipamento) {
        super(numSolicitacao, cliente, dados, "Instalação");
        this.equipamento = equipamento;
    }


    @Override
    public void executar() {
        validarCliente(); 
        if (equipamento == null || equipamento.trim().isEmpty()) {
        throw new IllegalStateException("Instalação recusada: equipamento não informado ou não existe (serviçonumSolicitacao:" + numSolicitacao + ")");
        }
        // se passou da condição, entao será instalado 
        instalado = true;
        System.out.println("[Instalação] Serviço numero: " +numSolicitacao + ": equipamento '" + equipamento + "' cadastrado para o cliente '" + cliente + "'.");
    }


    public boolean isInstalado() {
        return instalado;
    }
}