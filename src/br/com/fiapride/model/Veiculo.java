package br.com.fiapride.model;

public class Veiculo {
    private String dono;
    private String placa;
    private double gasolina; //gasolina vira double pois, por mais que menos usual, da para coloca uma quantidade quebrada de litros

    public Veiculo(String dono, String placa, double gasolina){
        this.setDono(dono);
        this.setPlaca(placa);
        this.setGasolina(gasolina);
    }

    public String getDono() {
        return dono;
    }

    private void setDono(String dono) {
        this.dono = dono;
    }

    public String getPlaca() {
        return placa;
    }

    private void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getGasolina() {
        return gasolina;
    }

    private void setGasolina(double gasolina) {
        if(gasolina<0){
            System.out.println("Não da para ter gasolina negativa!");
            this.gasolina = 0;
            return;
        }
        this.gasolina = gasolina;
    }

    public void adicionaGasolina(double gasolinaAdicionada){
        if(gasolinaAdicionada<0){ //Não da para adicionar gasolina negativa nem 0, então ele retorna
            System.out.println("Não é possível adicionar gasolina negativa!");
            return;
        }
        if(gasolinaAdicionada==0){
            System.out.println("Não é possível adicionar 0 de gasolina!");
            return;
        }
        this.setGasolina(getGasolina()+gasolinaAdicionada);
    }

    public void gastaGasolina(double gasolinaGasta){
        if(gasolinaGasta<0){ //Não da para gastar 0 de gasolina.
            System.out.println("Não é possível gastar gasolina negativa!"); //se o gasolinaGasta for negativo, não gasta
            return;
        }
        if(gasolinaGasta==0){
            System.out.println("Não é possível gastar 0 de gasolina!");
            return;
        }
        if(getGasolina()<gasolinaGasta){
            System.out.println("Tem menos gasolina do que pode ser gasto!");
            setGasolina(0);//se o gasolinaGasta for maior quer dizer que ele gastou tudo (gasolina=0)
            return;
        }
        this.setGasolina(getGasolina()-gasolinaGasta);
    }
}
