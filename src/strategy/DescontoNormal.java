package strategy;

public class DescontoNormal implements DescontoStrategy{
    public double calcular(double valor){
        return valor;
    }
}
