package model;

import java.time.LocalDate;

public interface Servico {
    int getCodigo();
    LocalDate getData();
    double getPreco();
    String getDescricao();
}