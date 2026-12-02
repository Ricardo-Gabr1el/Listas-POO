package L2.Q1;

public class Data {
    private static final String meses[] = {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho", "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};
    private int ano;
    private int dia;
    private int mes;

    public Data(int dia, int mes, int ano){
        this.dia=dia;
        this.mes=mes;
        this.ano=ano;
        if(this.ano<1 || this.mes<1 || this.mes>12 || this.dia<1){
            this.dia=1; this.ano=1; this.mes=1;
            return;
        } else {
            if((this.mes==4 || this.mes==6 || this.mes==9 || this.mes==11) && this.dia>30){
                this.dia=1; this.ano=1; this.mes=1;
                return;
            } else if((this.mes==2 && isBissexto(this.ano) && this.dia>29) || (this.mes==2 && !isBissexto(this.ano) && this.dia>28)){
                this.dia=1; this.ano=1; this.mes=1;
                return;
            } else if(this.dia>31){
                this.dia=1; this.ano=1; this.mes=1;
                return;
            }
        }
    }

    public boolean isBissexto(int ano){
        if(ano<1){
            return false;
        }
        if(((ano % 400 == 0) || ((ano % 4 == 0) && (ano % 100 != 0)))){
            return true;
        } else {
            return false;
        }
    }

    public int getDia(){
        return dia;
    }

    public int getMes(){
        return mes;
    }

    public String getMesExtenso(){
        return meses[mes-1];
    }

    public int getAno(){
        return ano;
    }

    @Override 
    public Data clone(){
        return new Data(dia, mes, ano);
    }
}