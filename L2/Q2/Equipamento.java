package L2.Q2;

public class Equipamento {
    private int[] valores;

    public Equipamento(int numeroEquipamentos){
        this.valores = new int[numeroEquipamentos];
    }

    public int getNumeroEquipamentos(){
        return valores.length;
    }

    public int getValor(int num){
        return valores[num-1];
    }

    public void setValor(int num, int valor){
        this.valores[num-1]=valor;
    }
}
