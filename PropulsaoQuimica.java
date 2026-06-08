public class PropulsaoQuimica extends SistemaPropulsao {
    private String tipoCombustivel; 

    public PropulsaoQuimica(String tipoCombustivel) {
        super();
        this.tipoCombustivel = tipoCombustivel;
    }

    @Override
    public void acelerar(int porcentagem) {
        super.acelerar(porcentagem); // Usa a validação classe mãe
        if (isLigado() && porcentagem >= 0 && porcentagem <= 100) {
            System.out.println("Propulsão Química queimando " + tipoCombustivel + " a " + porcentagem + "% de potência!");
        }
    }

    @Override
    public double calcularEmpuxo() {
        // cálculo simulado: Potência * fator de empuxo químico alto 
        return getPotencia() * 45.5;
    }
}