package Prof;

public class Vetor {
    protected String[] vector;
    protected int tamanho;
    protected int atual;

    public Vetor(int tamanho){
        this.tamanho = tamanho;
        vector = new String[this.tamanho];
    }

    public void insert(String info){
        if(atual<tamanho && atual>=0){
            vector[atual]=info;
            atual++;
        } else {
            int i=0;
            tamanho++;
            String[] novo = new String[tamanho];
            for(i=0; i<vector.length; i++){
                novo[i]=vector[i];
            };
            novo[i]=info;
            vector=novo;
            atual++;
        }
    }

    public String get(int num){
        if(num>tamanho || num<1 || vector[num-1]==null){
            return null;
        }
        return vector[num-1];
    }

    public int size(){
        return atual;
    }
}
