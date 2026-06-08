public class DadosMissao {
    private String coordenadas;
    private String codigoAcesso;
    private double nivelCombustivel; // 0 a 100%
    private String trajetoria;
    private int numeroTripulantes;

    public DadosMissao(String coordenadas, String trajetoria, int numeroTripulantes) {
        this.coordenadas = coordenadas;
        this.trajetoria = trajetoria;
        this.numeroTripulantes = numeroTripulantes;
        this.nivelCombustivel = 100.0; // comeca cheia
        this.codigoAcesso = "HeitoreGaby"; // Senha padrao do sistema
    }

    // getter por senha
    public String getCoordenadas(String senha) {
        if (this.codigoAcesso.equals(senha)) {
            return coordenadas;
        } else {
            return "[ACESSO NEGADO: Senha Incorreta]";
        }
    }

    public void setCoordenadas(String coordenadas, String senha) {
        if (this.codigoAcesso.equals(senha)) {
            this.coordenadas = coordenadas;
            System.out.println("Coordenadas atualizadas com sucesso.");
        } else {
            System.out.println("Erro: Senha incorreta. Alteração negada.");
        }
    }

    public double getNivelCombustivel() {
        return nivelCombustivel;
    }

    public void setNivelCombustivel(double nivelCombustivel) {
        if (nivelCombustivel < 0) {
            System.out.println("Erro: O combustível não pode ser negativo!");
            return;
        }
        this.nivelCombustivel = nivelCombustivel;
        
        // Alerta automatico
        if (this.nivelCombustivel < 20.0) {
            System.out.println("\n[ALERTA CRÍTICO] Nível de combustível abaixo de 20%! (" + this.nivelCombustivel + "%)");
        }
    }

    // Getters e Setters normais
    public String getTrajetoria() { return trajetoria; }
    public void setTrajetoria(String trajetoria) { this.trajetoria = trajetoria; }
    public int getNumeroTripulantes() { return numeroTripulantes; }
    public void setNumeroTripulantes(int numeroTripulantes) { this.numeroTripulantes = numeroTripulantes; }
}