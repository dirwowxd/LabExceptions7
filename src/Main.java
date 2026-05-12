import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SismoInvalidoException {
        Scanner sc = new Scanner(System.in);
        ArrayList<ControlSismos> controlSismos = new ArrayList<>();
            controlSismos.add(new ControlSismos("Bio Bio", "Concepcion", 7.8f));
            controlSismos.add(new ControlSismos("Ñuble ", "Chillan", 6.7f));

        System.out.println(controlSismos.toString());

        System.out.println("Cambiando datos....");
        try {
            System.out.print("Ingrese nueva region : ");
            String region = sc.nextLine();
            controlSismos.getFirst().setRegion(region);

            System.out.print("Ingrese nuevo epicentro : ");
            String epicentro = sc.next();
            controlSismos.getFirst().setEpicentro(epicentro);
            sc.nextLine();
            System.out.print("ingrese nueva magnitud : ");
            String magnitud = sc.nextLine();
            controlSismos.getFirst().setMagnitud(magnitud);

            System.out.println(controlSismos.toString());
        } catch (SismoInvalidoException e){
            System.out.println("Error : " +e.getMessage());
        }




    }
}
