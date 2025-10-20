package servicio;

import java.io.*;
import java.util.ArrayList;

import modelo.*;

public class ClubDeportivo implements Serializable {
    private  ArrayList<Socio> socios ;
    private ArrayList<Pista> pistas ;
    private ArrayList<Reserva> reservas ;
    public final String FICHERO_DATOS_SOCIOS="";
    public final String FICHERO_DATOS_PISTA="";
    public final String FICHERO_DATOS_RESERVA="";

    public ClubDeportivo() {
         socios = new ArrayList<>();
         pistas = new ArrayList<>();
         reservas = new ArrayList<>();
    }

    public boolean altaSocio(Socio s) throws Exception {
        if (socios.contains(s)) {
            throw new Exception("El socio ya existe");
        }
        socios.add(s);
        return true;
    }

    public void bajaSocio(String dni) throws Exception {
        socios.removeIf(s -> s.getDni().equalsIgnoreCase(dni));
    }

    public void altaPista(Pista p) throws Exception {
        pistas.add(p);
    }

    public void cambiarDisponibilidadPista(String id, boolean nueva) {
        for (Pista p : pistas)
            if (p.getIdPista() == id) p.setDisponible(nueva);
    }

    public boolean crearReserva(Reserva r) {
        // 1. Buscar la pista por id
        Pista pistaEncontrada = null;
        for (Pista p : pistas) {
            if (p.getIdPista().equalsIgnoreCase(r.getIdPista())) {
                pistaEncontrada = p;
                break;
            }
        }
        if (pistaEncontrada == null) {
            System.out.println("Error: no existe la pista con id " + r.getIdPista());
            return false;
        }
        if (!pistaEncontrada.isDisponible()) {
            System.out.println("Error: la pista no está disponible");
            return false;
        }
        reservas.add(r);
        return true;
    }
    public void cancelarReserva(String idReserva) {
        reservas.removeIf(r -> r.getIdReserva().equals(idReserva));
    }

    public void guardarDatos() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("club.dat"))) {
            oos.writeObject(this);
        }
    }

    public void cargarDatos() throws IOException, ClassNotFoundException {
        File f = new File("club.dat");
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            ClubDeportivo cargado = (ClubDeportivo) ois.readObject();
            this.socios = cargado.socios;
            this.pistas = cargado.pistas;
            this.reservas = cargado.reservas;
        }
    }

    public ArrayList<Socio> getSocios() {
        return socios;
    }

    public ArrayList<Pista> getPistas() {
        return pistas;
    }

    public ArrayList<Reserva> getReservas() {
        return reservas;
    }

}
