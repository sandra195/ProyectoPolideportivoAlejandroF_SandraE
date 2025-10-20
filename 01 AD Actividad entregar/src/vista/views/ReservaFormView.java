package vista.views;

import modelo.*;
import servicio.ClubDeportivo;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.time.LocalDate;
import java.time.LocalTime;


public class ReservaFormView extends GridPane {
    public ReservaFormView(ClubDeportivo club) {

        setPadding(new Insets(12));
        setHgap(8); setVgap(8);

        TextField id = new TextField();
        ComboBox<Socio> idSocio = new ComboBox();
        idSocio.getItems().addAll(club.getSocios());
        idSocio.setConverter(new javafx.util.StringConverter<>() {
            @Override
            public String toString(Socio socio) {
                return (socio == null) ? "" : socio.getIdSocio() + " - " + socio.getNombre();
            }

            @Override
            public Socio fromString(String string) {
                return null; // No es necesario para este caso
            }
        });
        ComboBox<Pista> idPista = new ComboBox();

        idPista.getItems().addAll(club.getPistas());
        idPista.setConverter(new javafx.util.StringConverter<>() {
            @Override
            public String toString(Pista pista) {
                return (pista == null) ? "" : pista.getIdPista() + " - " + pista.getDeporte();
            }

            @Override
            public Pista fromString(String string) {
                return null;
            }
        });

        DatePicker fecha = new DatePicker(LocalDate.now());
        TextField hora = new TextField("10:00");
        Spinner<Integer> duracion = new Spinner<>(30, 300, 60, 30);
        TextField precio = new TextField("10.0");
        Button crear = new Button("Reservar");

        addRow(0, new Label("idReserva*"), id);
        addRow(1, new Label("Socio*"), idSocio);
        addRow(2, new Label("Pista*"), idPista);
        addRow(3, new Label("Fecha*"), fecha);
        addRow(4, new Label("Hora inicio* (HH:mm)"), hora);
        addRow(5, new Label("Duración (min)"), duracion);
        addRow(6, new Label("Precio (€)"), precio);
        add(crear, 1, 7);

        crear.setOnAction(e -> {
            try {
                LocalTime t = LocalTime.parse(hora.getText());
                Reserva r = new Reserva(id.getText(), idSocio.getValue().getIdSocio(), idPista.getValue().getIdPista(),
                        fecha.getValue(), t, duracion.getValue(), Double.parseDouble(precio.getText()));
                boolean ok = club.crearReserva(r);
            } catch (Exception ex) {
                showError(ex.getMessage());
            }
        });
    }
    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        a.setHeaderText("Error");
        a.showAndWait();
    }
    private void showInfo(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        a.setHeaderText(null);
        a.showAndWait();
    }
}
