import java.util.Scanner;

public class golpe {

    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String CYAN = "\u001B[36m";
    public static final String BOLD = "\u001B[1m";

    public static void main(String[] args) throws InterruptedException {
        Scanner input = new Scanner(System.in);

        System.out.println(CYAN + "╔╗╔┌─┐┌─┐  ┌─┐┌─┐ ┬┌─┐  ╦═╗┌─┐┬ ┬┌┐ ┌─┐┌┬┐┌─┐" + RESET);
        System.out.println(CYAN + "║║║├─┤│ │  └─┐├┤  │├─┤  ╠╦╝│ ││ │├┴┐├─┤ │││ │" + RESET);
        System.out.println(CYAN + "╝╚╝┴ ┴└─┘  └─┘└─┘└┘┴ ┴  ╩╚═└─┘└─┘└─┘┴ ┴─┴┘└─┘" + RESET);

        String[] itens = {
            "1. Atuação do Banco Central na prevenção de golpes e fraudes",
            "2. Dicas gerais para evitar golpes",
            "3. Vítima fez um Pix e caiu em um golpe",
            "4. Vítima do golpe do \"presente\"",
            "5. Vítima fez uma TED e caiu em um golpe",
            "6. Vítima fez compra com cartão e caiu em golpe",
            "7. Vítima pagou um boleto e caiu em um golpe",
            "8. Banco do golpista detecta que não há dinheiro na conta dele",
            "9. Vítima não reconhece uma compra com seu cartão",
            "10. Vítima não reconhece uma compra em maquininha de cartão",
            "11. Vítima caiu no golpe do falso entregador/motoboy",
            "12. Cuidado com ligações de falsas centrais de atendimento",
            "13. Golpes envolvendo Valores a Receber",
            "14. Medidas para evitar golpes envolvendo empréstimo",
            "15. Golpes envolvendo o nome do Banco Central",
            "16. Golpes envolvendo mensagem Swift ou títulos do Tesouro",
            "17. Golpes contra prefeituras",
            "18. Golpes envolvendo o Meu BC",
            "19. DINHEIRO FÁCIL E RÁPIDO",
            "999. SAIR"
        };

        int opcao = 0;
        while (opcao != 999) {
            System.out.println("\n" + BOLD + YELLOW + "18 Tipos de Golpes do Sistema Financeiro Alertados Pelo Banco Central" + RESET);
            System.out.println(BLUE + "------------------------------------------------------------------------------" + RESET);

            for (String item : itens) {
                System.out.println(CYAN + item + RESET);
            }

            System.out.print(GREEN + "\nDigite um número de 1 a 18 para saber o que é o golpe conforme o BC: " + RESET);
            opcao = input.nextInt();
            System.out.println();

            switch (opcao) {
                case 1 -> System.out.println(RED + "Atuação do Banco Central: regulações, alertas e fiscalizações para prevenir fraudes financeiras." + RESET);
                case 2 -> System.out.println(RED + "Dicas gerais: o BC nunca pedirá seus dados pessoais ou valores para retorno de valores — desconfie de mensagens suspeitas." + RESET);
                case 3 -> System.out.println(RED + "Pix fraudulento: alguém pode fingir urgência ou confiança para induzir você a fazer a transferência." + RESET);
                case 4 -> System.out.println(RED + "Golpe do “presente”: promessa de algo gratuito ou premiação, mas primeiro cobram taxas inexistentes." + RESET);
                case 5 -> System.out.println(RED + "TED com golpe: anunciam falsa necessidade de transferência para regularizar algo, enganando com urgência." + RESET);
                case 6 -> System.out.println(RED + "Compras com cartão: sites ou vendedores falsos que capturam dados bancários ou cobram sem enviar o produto." + RESET);
                case 7 -> System.out.println(RED + "Boleto falso: equivalente a um Pix disfarçado — código QR ou boleto adulterado direciona pagamento ao golpista." + RESET);
                case 8 -> System.out.println(RED + "Quando banco do golpista percebe falta de saldo: sinal clássico de conta usada para fraudes." + RESET);
                case 9 -> System.out.println(RED + "Compra não reconhecida: uso não autorizado do cartão ou clonagem de informações." + RESET);
                case 10 -> System.out.println(RED + "Maquininha de cartão falsa ou adulterada: ferramenta que rouba dados ou cobra a mais." + RESET);
                case 11 -> System.out.println(RED + "Falso entregador / motoboy: disfarce usado para enganar e roubar algo pessoalmente ou coletar dados." + RESET);
                case 12 -> System.out.println(RED + "Ligação de falsa central: alguém finge trabalhar para banco ou serviço oficial pedindo dados confidenciais. O BC alerta: não confirme dados por ligações não solicitadas." + RESET);
                case 13 -> System.out.println(RED + "Valores a receber: promessa de quantia que supostamente é sua, mas exigem pagamento antecipado para liberar — golpe comum." + RESET);
                case 14 -> System.out.println(RED + "Empréstimo fácil: oferta de crédito rápido ou consolidação, mas cobram taxas antes de liberar e desaparecem." + RESET);
                case 15 -> System.out.println(RED + "Golpes usando nome do Banco Central: usam o nome do BC para induzir confiança e enganar solicitando informações ou dinheiro." + RESET);
                case 16 -> System.out.println(RED + "Mensagens Swift ou títulos do Tesouro falsos: alegam rendimentos ou benefícios que não existem para capturar dados." + RESET);
                case 17 -> System.out.println(RED + "Golpes contra prefeituras: boletos falsos ou cobranças inventadas relacionadas a serviços municipais." + RESET);
                case 18 -> System.out.println(RED + "Golpes envolvendo o Meu BC: sites ou apps falsos que imitam o Meu BC para capturar credenciais ou enganar usuários." + RESET);
                case 19 -> System.out.println(YELLOW + "Você não aprendeu nada? " + RESET);
                case 999 -> System.out.println(GREEN + "PROGRAMA ENCERRADO " + RESET);
                default -> System.out.println(RED + "Opção inválida! Insira um número entre 1 e 18." + RESET);
            }

            if (opcao != 999) {
                Thread.sleep(2500); 
            }
            else {
                 System.out.println(BLUE +
                "███████╗ ██████╗ ██████╗ ████████╗███╗   ██╗██╗████████╗███████╗\n" +
                "██╔════╝██╔═══██╗██╔══██╗╚══██╔══╝████╗  ██║██║╚══██╔══╝██╔════╝\n" +
                "█████╗  ██║   ██║██████╔╝   ██║   ██╔██╗ ██║██║   ██║   █████╗  \n" +
                "██╔══╝  ██║   ██║██╔══██╗   ██║   ██║╚██╗██║██║   ██║   ██╔══╝  \n" +
                "██║     ╚██████╔╝██║  ██║   ██║   ██║ ╚████║██║   ██║   ███████╗\n" +
                "╚═╝      ╚═════╝ ╚═╝  ╚═╝   ╚═╝   ╚═╝  ╚═══╝╚═╝   ╚═╝   ╚══════╝\n" + RESET);
            }
        }

        input.close();
    }
}
