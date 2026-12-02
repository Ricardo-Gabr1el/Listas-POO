package L2.Q1;

public  class Cadeiras extends Voo {
    private int maxVagas;
    private int cadeirasFumantes;

    public Cadeiras(int numero, Data data, int maxVagas, int cadeirasFumantes){
        super(numero, data);
        this.maxVagas=maxVagas;
        this.cadeirasFumantes=cadeirasFumantes;
        this.cadeiras = new boolean[maxVagas];
    }

    public int maxVagas(){
        return maxVagas;
    }

    public int cadeirasFumantes(){
        return cadeirasFumantes;
    }

    public char tipo(int numero){
        if(numero>maxVagas || numero<1){
            return 'X';
        }
        if(numero>maxVagas-cadeirasFumantes){
            return 'F';
        } else {
            return 'N';
        }
    }
}