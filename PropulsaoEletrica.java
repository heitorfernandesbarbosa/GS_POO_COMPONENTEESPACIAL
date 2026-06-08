public class PropulsaoEletrica extends SistemaPropulsao {
    private double consumoEnergiaKw;

    public PropulsaoEletrica(double consumoEnergiaKw) {
        super();
        this.consumoEnergiaKw = consumoEnergiaKw;
    }

    @Override
    public void acelerar(int porcentagem) {
        super.acelerar(porcentagem);
        if (isLigado() && porcentagem >= 0 && porcentagem <= 100) {
            System.out.println("Propulsão Elétrica (Íons) operando a " + porcentagem + "% com consumo de " + (consumoEnergiaKw * (porcentagem/100.0)) + " kW.");
        }
    }

    @Override
    public double calcularEmpuxo() {
        // motores elétricos tem empuxo menor, porém muito mais eficientes
        return getPotencia() * 2.3;
    }
}