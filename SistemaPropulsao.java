public abstract class SistemaPropulsao {
    private boolean ligado;
    private int potencia; // 0 a 100

    public SistemaPropulsao() {
        this.ligado = false;
        this.potencia = 0;
    }

    public void ligar() {
        this.ligado = true;
        System.out.println("Motor de propulsão acionado e pronto.");
    }

    public void desligar() {
        this.ligado = false;
        this.potencia = 0;
        System.out.println("Motor de propulsão desligado.");
    }

    // Método que será sobrescrito (Polimorfismo)
    public void acelerar(int porcentagem) {
        if (!ligado) {
            System.out.println("Erro: Não é possível acelerar com o motor desligado!");
            return;
        }
        if (porcentagem < 0 || porcentagem > 100) {
            System.out.println("Erro: Potência deve ser entre 0 e 100%.");
            return;
        }
        this.potencia = porcentagem;
    }

    // Método cálculo específico de empuxo
    public abstract double calcularEmpuxo();

    // Getters
    public boolean isLigado() { return ligado; }
    public int getPotencia() { return potencia; }
}