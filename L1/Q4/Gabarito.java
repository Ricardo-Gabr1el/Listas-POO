package Prof;

public class Gabarito {
    private char[] respostas;

    public Gabarito(char[] respostas){
        this.respostas = respostas;
    }

    public char respostaQuestao(int num){
        if(num>0 && num<16){
            return Character.toUpperCase(respostas[num-1]);
        }
        return 'X';
    }
}
