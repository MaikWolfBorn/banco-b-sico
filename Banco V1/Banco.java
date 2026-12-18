public class Banco{
    private int codigo;
    private String  titular;
    private double saldo;

    public Banco(int codigo,String titular,double saldo){
        this.codigo = codigo;
        this.titular = titular;
        this.saldo = saldo;
    }

    public double agregarMonto(double agrega){
        System.out.println("Agrega el dinero a la cuenta");
        
        if(agrega>0){
        saldo = saldo + agrega;
        return saldo;
    }
            else return -1;
    }

    public double retirarMonto(double retirar){
        if(saldo<=0){
            System.out.println("No se puede retirar saldo insuficiente");
            return -1;
        }
        if(saldo<retirar){
            System.out.println("Saldo insuficiente");
            return -1;
        }

        saldo = saldo - retirar;
        return saldo;
}

    public double getSaldo(){
        return saldo;
    }

    public String getTitular(){
        return titular;
    }

    public int getCodigo(){
        return codigo;
    }

    public void mostrarResumen(){
        System.out.println("codigo: "+ codigo + "\t" + "titular: "+ titular + "\t"+ "saldo: "+ saldo);
    }

}