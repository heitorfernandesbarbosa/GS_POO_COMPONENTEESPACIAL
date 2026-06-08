import java.util.Scanner;

public class SistemaMonitoramento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // instanciando os objetos 
        ModuloSuporteVida suporteVida = new ModuloSuporteVida("MSV-01", "Suporte de Vida Alpha");
        DadosMissao missao = new DadosMissao("05° 23' S, 46° 12' W", "Órbita de Marte", 6);
        
        SensorTemperatura sensorTemp = new SensorTemperatura();
        SensorPressao sensorPressao = new SensorPressao();
        SensorRadiacao sensorRad = new SensorRadiacao();
        
        PropulsaoQuimica propQuimica = new PropulsaoQuimica("Oxigênio/Querosene");

        boolean rodando = true;

        System.out.println("=================================================");
        System.out.println("   PLATAFORMA DE MONITORAMENTO ESPACIAL   ");
        System.out.println("=================================================");

        while (rodando) {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. Verificar Sensores e Alertas");
            System.out.println("2. Controlar Sistema de Propulsão");
            System.out.println("3. Gerenciar Dados da Missão");
            System.out.println("4. Exibir Status Completo dos Componentes");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.println("\n--- LENDO DADOS DOS SENSORES ---");
                    double t = sensorTemp.lerValor();
                    double p = sensorPressao.lerValor();
                    double r = sensorRad.lerValor();

                    System.out.printf("Sensor de Temperatura: %.2f °C\n", t);
                    System.out.printf("Sensor de Pressão: %.2f kPa\n", p);
                    System.out.printf("Sensor de Radiação: %.2f mSv\n", r);

                    System.out.println("\n--- PROCESSANDO ALERTAS ---");
                    // Validação de Alertas em níveis (Requisito 5)
                    if (t > sensorTemp.getLimiteMaximo()) {
                        System.out.printf("[ALERTA CRÍTICO] Temperatura perigosa: %.2f °C! Resfriamento emergencial necessário.\n", t);
                    } else if (t > (sensorTemp.getLimiteMaximo() - 15)) {
                        System.out.printf("[ATENÇÃO] Temperatura acima do normal: %.2f °C.\n", t);
                    }

                    if (r > sensorRad.getLimiteMaximo()) {
                        System.out.printf("[ALERTA] Níveis de radiação elevados: %.2f mSv. Ativar blindagem.\n", r);
                    }
                    
                    if (p < 85.0 || p > 115.0) {
                        System.out.printf("[ALERTA CRÍTICO] Pressão fora dos limites seguros: %.2f kPa!\n", p);
                    } else {
                        System.out.println("Sistemas de Sensores dentro da normalidade operacional.");
                    }
                    break;

                case 2:
                    System.out.println("\n--- CONTROLE DE PROPULSÃO ---");
                    System.out.println("1. Ligar Motores");
                    System.out.println("2. Desligar Motores");
                    System.out.println("3. Ajustar Potência (Acelerar)");
                    System.out.print("Opção: ");
                    int opProp = scanner.nextInt();
                    
                    if (opProp == 1) {
                        propQuimica.ligar();
                    } else if (opProp == 2) {
                        propQuimica.desligar();
                    } else if (opProp == 3) {
                        System.out.print("Digite a potência de aceleração (0-100): ");
                        int pot = scanner.nextInt();
                        propQuimica.acelerar(pot);
                        System.out.println("Empuxo atual gerado: " + propQuimica.calcularEmpuxo() + " kN");
                    }
                    break;

                case 3:
                    System.out.println("\n--- DADOS DA MISSÃO ---");
                    System.out.println("Trajetória: " + missao.getTrajetoria());
                    System.out.println("Tripulantes ativos: " + missao.getNumeroTripulantes());
                    System.out.println("Combustível Restante: " + missao.getNivelCombustivel() + "%");
                    
                    // LOOP DE VALIDAÇÃO DA SENHA 
                    while (true) {
                        System.out.print("Deseja ver as coordenadas criptografadas? Digite a senha: ");
                        String senhaDigitada = scanner.nextLine();
                        
                        String resultadoCoordenadas = missao.getCoordenadas(senhaDigitada);
                        
                        // se o retorno não contiver a mensagem de erro, significa que a senha está certa
                        if (!resultadoCoordenadas.equals("[ACESSO NEGADO: Senha Incorreta]")) {
                            System.out.println("Coordenadas: " + resultadoCoordenadas);
                            break; 
                        } else {
                            System.out.println("Senha incorreta! Tente novamente.\n");
                        }
                    }

                        //alterar combustível (só executa após acertar a senha acima)
                        System.out.print("\n[Simulação] Deseja atualizar o nível de combustível? (Digite o valor): ");
                        double novoCombustivel = scanner.nextDouble();
                        missao.setNivelCombustivel(novoCombustivel);
                        break;

                case 4:
                    System.out.println("\n--- STATUS COMPLETO DO COMPONENTE ABSTRATO ---");
                    suporteVida.executarAutodiagnostico();
                    break;

                case 5:
                    System.out.println("Desconectando da estação espacial... Até logo!");
                    rodando = false;
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }
}