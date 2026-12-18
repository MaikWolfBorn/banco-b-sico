import java.util.Scanner;
public class Main {
    static Scanner sc = new Scanner(System.in);
    static Banco cuentas[] = new Banco[10];
    public static void main(String []args){
        int opcion = 0;
        
        do{
            menu();
            opcion = rango(1, 5, "Escoje una opcion:");
            switch (opcion) {
                case 1:
                    agregarCuenta();
                    break;
            case 2:
                System.out.println("Agregar dinero a la cuenta: ");
                meterDinero();
                break;

                case 3:
                    retirar();
                    break;

                case 4:
                    System.out.println("Resumen de cuenta");
                    enseñar();
                    break;
                case 5:
                    System.out.println("Hasta luego....");
                    break;
            }

        }while(opcion != 5 );
        
        
    }

    public static void menu(){
        System.out.println("\n--------------------------------");
        System.out.println("---Banco interactivo---");
        System.out.println("|1.agregar cuenta nueva");
        System.out.println("|2.Agregar dinero a la cuenta");
        System.out.println("|3.Retirar dinero de la cuenta");
        System.out.println("|4.Mostrar resumen de la cuenta");
        System.out.println("|5.Salir"  );
        System.out.println("----------------------------------");
        
    }

    public static int leerEntero(String mensaje){
       int numero = 0;
       boolean valido = false;
       while(!valido){
        System.out.println(mensaje);
        if(sc.hasNextInt()){
            numero = sc.nextInt();
            valido = true;
        }
        else{
            sc.next();
            System.out.println("Invalido prueba denuevo");
        }
       }
       return numero;

    }

    public static int rango(int min,int max,String mensaje){
        int numero = leerEntero(mensaje);
        while(numero>max || numero<min){
            numero = leerEntero("Numero fuera del rango vuelve a intentar");
        }
        return numero;
    }

    public static int  contador(){
        int contador =0;
        for(int i=0; i<cuentas.length;i++){
            
            if(cuentas[i] != null){
                contador++;
            }
        }
        return contador;
    }

    public static boolean verificarCodigo(int codigo){
        boolean verificar = false;
        for(int i=0; i<cuentas.length;i++){
            if(cuentas[i] != null){
            if(cuentas[i].getCodigo() == codigo){
                verificar = true;
            }
        }

        }
        return verificar;
    }

    public static void agregarCuenta(){
        if(contador() > 10){
            System.out.println("Ya no se pueden agregar mas cuentas");
        }
        System.out.println("------Agrega una cuenta nueva----");
        int codigo = rango(1, 10, "Ingresa codigo de la cuenta del 1 al 10");

        while(verificarCodigo(codigo) == true){
            codigo = rango(1, 10, "Codigo ya en uso prueba otro");
        }

        System.out.println("Ingresa el dinero de la cuenta: ");
        double monto = sc.nextDouble();

        sc.nextLine();
        

        System.out.println("Ingresa nombre del titular de la cuenta");
        String titular = sc.nextLine();

        for(int i=0;i<cuentas.length;i++){
            
            if(cuentas[i] == null){
                cuentas[i] = new Banco(codigo, titular, monto);
                break;
            }
        } 
        
    }

    public static int  buscarCodigo(int codigo){
        for(int i=0;i<cuentas.length;i++){
            if(cuentas[i] != null){
                if(cuentas[i].getCodigo() == codigo){
                return i;
            }
         }
        }
        return -1;
    }

    public static void meterDinero(){
        if(contador()==0){
            System.out.println("Primero ingresa una cuenta");
            return;
        }
        
        int codigo = rango(1, 10, "Ingrese el codigo de la cuenta");
        int posicion = buscarCodigo(codigo);

        if(posicion == -1){
            System.out.println("La cuenta no encontrada retornando al menú....");
            return;
        }

        System.out.println("¿Cuanto dinero va a agregar a la cuenta?");
        System.out.println("Saldo actúal: "+ cuentas[posicion].getSaldo());
        double agrega = sc.nextDouble();
        while(cuentas[posicion].agregarMonto(agrega) == -1){
            System.out.println("Cifra invalida prueba denuevo: ");
            agrega = sc.nextDouble();
        }
        System.out.println("Nuevo saldo: "+ cuentas[posicion].getSaldo());
    }

    public static void enseñar(){
        if(contador() == 0){
            System.out.println("Primero agrega una cuenta");
            return;
        }

        int codigo = leerEntero("Ingres el codigo de la cuenta a consultar");
            int posicion = buscarCodigo(codigo);

            while(posicion == -1 ){
                codigo = leerEntero("Codigo no disponible intenta denuevo");
                posicion = buscarCodigo(codigo);
            }

                cuentas[posicion].mostrarResumen();

    }

    public static void retirar(){
        if(contador()==0){
            System.out.println("Primero ingresa una cuenta");
            return;
        }
            int codigo = rango(1, 10, "Ingrese cuenta");
            int posicion = buscarCodigo(codigo);
            while(posicion == -1){
                codigo = rango(1, 10, "Cuenta no encontrada intenta denuevo");
                posicion = buscarCodigo(codigo);
            }

            System.out.println("Ingresa total a retirar");
            double retina = sc.nextDouble();


           double retiro =  cuentas[posicion].retirarMonto(retina);

           if(retiro==-1){
            return;
           }
    }
}
