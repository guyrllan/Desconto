import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println( "preco do produto?");
        double preco = sc.nextDouble();

        System.out.println( "tem cupom?");
        boolean cupom = sc.nextBoolean();

        if (cupom){
            System.out.println("Desconto de 10%, valor final: " + (preco - preco*0.1));
        }else{
            System.out.println( "Preço nornal: " + preco);
        }


    }
}
