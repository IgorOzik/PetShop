package model;

import java.time.LocalDate;

public class Hotelzinho extends ServicoAbstrato {
    private final int horas;

    public Hotelzinho(LocalDate data, TamanhoAnimal tamanhoAnimal, int horas) {
        super(data, tamanhoAnimal);
        this.horas = horas;
    }

    @Override
    protected double calcularPreco() {
        double valorHora = switch (tamanhoAnimal) {
            case PEQUENO -> 12.0;
            case MEDIO -> 18.0;
            case GRANDE -> 25.0;
        };
        return valorHora * horas;
    }

    @Override
    public String getDescricao() {
        return String.format("Hotelzinho [cod=%d, data=%s, animal=%s, horas=%d] - R$ %.2f",
                codigo, data, tamanhoAnimal, horas, getPreco());
    }
}