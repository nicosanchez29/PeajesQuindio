package co.edu.uniquindio.poo.model;

public interface iCobrador {

    public RegistroPeaje cobrarPeaje(Vehiculo vehiculo);

    public void registrarCobro(RegistroPeaje registro);
}
