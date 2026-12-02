package L3.Q1;

public class Pluviometro {
    protected String tipo;
    
    public Pluviometro(String tipo){
        this.tipo = tipo;
    }

    public String getTipo(){
        return this.tipo;
    }

    public int getPeso(){
        if(this.tipo=="Pequeno"){
            return 500;
        }
        if(this.tipo=="Medio"){
            return 1000;
        }
        if(this.tipo=="Grande"){
            return 1500;
        }
        return 0;
    }

    public int getCapacidade(){
        if(this.tipo=="Pequeno"){
            return 100;
        }
        if(this.tipo=="Medio"){
            return 200;
        }
        if(this.tipo=="Grande"){
            return 300;
        }
        return 0;
    }
}
