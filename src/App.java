import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception 
    {
        Scanner sc = new Scanner(System.in);

        Pessoa pessoa = new Pessoa();
        

        System.out.println("Informe seu nome :");
        pessoa.nome = sc.nextLine();

        System.out.println("Informe seu ano de nascimento :");
        pessoa.ano = sc.nextInt();

        System.out.println("Informe seu mes de nascimento :");
        pessoa.mes = sc.nextInt();

        System.out.println("Informe seu dia de nascimento :");
        pessoa.dia = sc.nextInt();
        
        sc.close();

        String mensagem =
         String.format("Ola, %s. Seja bem vindo! Sua idade é : %d", 
         pessoa.getNome(), 
         pessoa.getIdadeidade());
        System.out.println(mensagem);
    }
}
