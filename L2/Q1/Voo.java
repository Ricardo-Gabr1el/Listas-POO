package L2.Q1;

public class Voo {
    private int numero;
    private Data data;
    protected boolean[] cadeiras = new boolean[100];

    public Voo(int numero, Data data){
        this.numero = numero;
        this.data = data.clone();
    }

    public void esvaziar(){
        for(int i=0; i<cadeiras.length; i++){
            cadeiras[i]=false;
        }
    }

    public int proximoLivre(){
        for(int i=0; i<cadeiras.length; i++){
            if(cadeiras[i]==false){
                return i+1;
            }
        }
        return 0;
    }

    public boolean verifica(int num){
        if(cadeiras[num-1]==true){
            return true;
        } else {
            return false;
        }
    }

    public boolean ocupa(int num){
        if(cadeiras[num-1]==true){
            return false;
        } else {
            cadeiras[num-1]=true;
            return true;
        }
    }

    public int vagas(){
        int cont=0;
        for(int i=0; i<cadeiras.length; i++){
            if(cadeiras[i]==false){
                cont++;
            }
        }
        return cont;
    }

    public int getVoo(){
        return numero;
    }

    public Data getData(){
        return data;
    }

    @Override 
    public Voo clone(){
        return new Voo(numero, data);
    }
}
