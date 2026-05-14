package co.edu.uniquindio.poo.model;

import java.time.LocalDate;
import java.time.LocalTime;

public record RegistroPeaje(double valorCobrado, LocalDate fechaCobro, LocalTime horaCobro, Estacion estacion, Recaudor recaudor, Vehiculo vehiculo) {
}
