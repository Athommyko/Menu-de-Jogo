import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner menu = new Scanner(System.in);

        System.out.println("Digite a opção: "); 
        System.out.println("1 - Novo Jogo");
        System.out.println("2 - Continuar ");
        System.out.println("3 - Configurações ");
        System.out.println("4 - Customizar ");
        System.out.println("5 - Créditos ");
        System.out.println("6 - Sair ");
        int option = menu.nextInt();
        System.out.println(" ");

        switch (option) {
            case 1:
                System.out.println("1 - Singleplayer ");
                System.out.println("2 - Multiplayer ");
                option = menu.nextInt();
                System.out.println(" ");
                break;
            case 2:
                System.out.println(" Coloque a senha: ");
                option = menu.nextInt();
                System.out.println(" ");

                break;
            
            case 3:
                System.out.println("1 - Video ");
                System.out.println("2 - Audio ");
                option = menu.nextInt();
                System.out.println(" ");
                break;

            case 4:
                System.out.println("Digite o código de skin: ");
                option = menu.nextInt();
                System.out.println(" ");
                break;

            case 5:
                System.out.println("Programado por Athommyko. VERSÂO: 1.0.2 ");
                option = menu.nextInt();
                System.out.println(" ");
                break;

            case 6:
                System.out.println(" Saindo... ");
                option = menu.nextInt();
                System.out.println(" ");
        
            default:
                break;
        }
    }
}
