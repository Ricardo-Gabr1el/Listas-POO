package L2.Q2;

public class EquipamentoCorrigido extends Equipamento {
    private int mesCorrente;
    private int[] mesCompra;

    public EquipamentoCorrigido(int numeroEquipamentos, int mesCorrente){
        super(numeroEquipamentos);
        this.mesCompra = new int[numeroEquipamentos];
        if(mesCorrente>0 && mesCorrente<13){
            this.mesCorrente = mesCorrente;
        } else {
            this.mesCorrente = 1;
        }
    }

    public int getMesCompra(int num){
        if(num>0 && num<=getNumeroEquipamentos()){
            return this.mesCompra[num-1];
        }
        return 0;
    }

    public void setMesCompra(int mes, int num){
        if(mes>0 && mes<13){
            if(num>0 && num<=getNumeroEquipamentos()){
                this.mesCompra[num-1]=mes;
            }
        }
    }

    public void corrige(int percentual){
        int temp;
        for(int i=0; i<getNumeroEquipamentos(); i++){
            if(this.mesCompra[i] == mesCorrente){
                temp = getValor(i+1);
                temp += (temp*percentual)/100;
                setValor(i+1, temp);
            }
        }
        if(mesCorrente==12){
            mesCorrente=1;
        } else {
            mesCorrente++;
        }
    }

    public void substitui(EquipamentoCorrigido outro){
        if(this.getNumeroEquipamentos()==outro.getNumeroEquipamentos()){
            for(int i=0; i<getNumeroEquipamentos(); i++){
                this.mesCompra[i]=outro.mesCompra[i];
                this.setValor(i+1, outro.getValor(i+1));
            }
        }
    }
}