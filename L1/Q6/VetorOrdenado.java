package Prof;

public class VetorOrdenado extends Vetor {

    public VetorOrdenado(int tamanho) {
        super(tamanho);
    }

    @Override
    public void insert(String info) {
        if (atual >= tamanho) {
            tamanho++;
            String[] novo = new String[tamanho];
            for (int i = 0; i < vector.length; i++) {
                novo[i] = vector[i];
            }
            vector = novo;
        }

        int i = atual - 1;
        while (i >= 0 && vector[i].compareToIgnoreCase(info) > 0) {
            vector[i + 1] = vector[i];
            i--;
        }

        vector[i + 1] = info;
        atual++;
    }

    public VetorOrdenado merge(VetorOrdenado outro) {
        VetorOrdenado resultado = new VetorOrdenado(this.size() + outro.size());

        for (int i = 0; i < this.atual; i++) {
            resultado.insert(this.vector[i]);
        }

        for (int i = 0; i < outro.atual; i++) {
            resultado.insert(outro.vector[i]);
        }

        return resultado;
    }
}