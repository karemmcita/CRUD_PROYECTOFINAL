/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.io.FileInputStream;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

/**
 *
 * @author almar
 */
public class Usuarios {

    public void mostrarSexoCombo(ComboBox<String> comboSexo) {
        clases.conexion objetoConexion = new clases.conexion();

        comboSexo.getItems().clear();

        comboSexo.setValue("Seleccionar Sexo");

        String sql = " select*from sexo;";

        try {
            Statement st = objetoConexion.estableceConexion().createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                int idSexo = rs.getInt("id");
                String nombreSexo = rs.getString("sexo");

                comboSexo.getItems().add(nombreSexo);
                comboSexo.getProperties().put(nombreSexo, idSexo);
            }
        } catch (Exception e) {
            showAlert("ERROR", "Error al mostrar sexos: " + e.toString());

        } finally {
            objetoConexion.cerrarConexion();
        }
    }

    //Conexion para el boton guardar(nombre, apellido sexo)
    //el id es auto incrementable, por lo tanto no requiere definirse
    public void agregarUsuario(TextField nombre_usuario, TextField apellido_usuario, ComboBox<String> combosexo) {
        clases.conexion objetoConexion = new clases.conexion();

        String consulta = "INSERT INTO usuarios(nombre, apellidos,fksexo) values (?,?,?);";

        try (CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta)) {

            cs.setString(1, nombre_usuario.getText());
            cs.setString(2, apellido_usuario.getText());

            String nombreSexoSeleccionado = combosexo.getSelectionModel().getSelectedItem();
            int idSexo = (int) combosexo.getProperties().get(nombreSexoSeleccionado);

            cs.setInt(3, idSexo);
            //para que se guarde el registro
            cs.execute();
            //si no existe ningun error mandara este mensaje
            showAlert("Informacion", "Se guardo correctamente");

        } catch (Exception e) {
            //si existe un error mandara este mensaje
            showAlert("Informacion", "error al guardar" + e.toString());
        } finally {
            //cerrar la conexion
            objetoConexion.cerrarConexion();
        }

    }

    public void mostrarUsuario(TableView<Object[]> tablaTotalUsuarios) {
        // Limpiar antes de agregar
        tablaTotalUsuarios.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tablaTotalUsuarios.setTableMenuButtonVisible(false);
        tablaTotalUsuarios.getColumns().clear();

        clases.conexion objetoConexion = new clases.conexion();

        // Crear columnas
        TableColumn<Object[], String> idColum = new TableColumn<>("Id");
        TableColumn<Object[], String> nombreColum = new TableColumn<>("Nombre");
        TableColumn<Object[], String> apellidoColum = new TableColumn<>("Apellido");
        TableColumn<Object[], String> sexoColum = new TableColumn<>("Sexo");

        // Configurar las celdas
        idColum.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue()[0].toString()));
        nombreColum.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue()[1].toString()));
        apellidoColum.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue()[2].toString()));
        sexoColum.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue()[3].toString()));

        // Agregar columnas a la tabla
        tablaTotalUsuarios.getColumns().addAll(idColum, nombreColum, apellidoColum, sexoColum);

        String sql = "SELECT usuarios.id, usuarios.nombre, usuarios.apellidos, sexo.sexo "
                + "FROM usuarios INNER JOIN sexo ON usuarios.fksexo = sexo.id;";

        try (Statement st = objetoConexion.estableceConexion().createStatement(); ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Object[] rowData = {
                    rs.getString("id"),
                    rs.getString("nombre"),
                    rs.getString("apellidos"),
                    rs.getString("sexo")
                };
                tablaTotalUsuarios.getItems().add(rowData);
            }

        } catch (Exception e) {
            showAlert("ERROR", "Error al cargar: " + e.toString());
        } finally {
            objetoConexion.cerrarConexion();
        }
    }

    //crear metodo para seleccionar usuario
    public void seleccionarUsuario(TableView<Object[]> TablaTotalUsuarios, TextField id_usuario, TextField nombre_usuario, TextField apellido_usuario, ComboBox<String> combosexo) {
        int fila = TablaTotalUsuarios.getSelectionModel().getSelectedIndex();

        if (fila >= 0) {

            Object[] filaSeleccionada = TablaTotalUsuarios.getItems().get(fila);

            id_usuario.setText(filaSeleccionada[0].toString());
            nombre_usuario.setText(filaSeleccionada[1].toString());
            apellido_usuario.setText(filaSeleccionada[2].toString());

            combosexo.getSelectionModel().select(filaSeleccionada[3].toString());

        }

    }

    //metodo para modificar la informacion de un usuario
    public void modificarUsuario(TextField id_usuario, TextField nombre_usuario, TextField apellido_usuario, ComboBox<String> combosexo) {
        conexion objetoConexion = new conexion();

        //variable tipo string que sera para el update de la db
        String consulta = "update usuarios set usuarios.nombre=?, usuarios.apellidos=?, usuarios.fksexo=? where usuarios.id=?;";

        try {
            CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);
            cs.setString(1, nombre_usuario.getText());
            cs.setString(2, apellido_usuario.getText());

            String nombreSexoSeleccionado = combosexo.getSelectionModel().getSelectedItem();
            int idSexo = (int) combosexo.getProperties().get(nombreSexoSeleccionado);
            cs.setInt(3, idSexo);
            cs.setInt(4, Integer.parseInt(id_usuario.getText()));
            cs.execute();

            showAlert("Informacion", "Modificada correctamente");
        } catch (Exception e) {
            showAlert("Error", "No se modifico" + e.toString());
        } finally {
            objetoConexion.cerrarConexion();
        }

    }//fin del metodo modificar la informacion

    //metodo para eliminar un registro de la base de datos
    public void eliminarUsuario(TextField id_usuario) {
        conexion objetoConexion = new conexion();
        String consulta = "DELETE FROM usuarios WHERE usuarios.id=?;";

        try {
            CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);
            cs.setInt(1, Integer.parseInt(id_usuario.getText()));
            cs.execute();

            showAlert("Informacion: ", "Se elimino correctamente el registro...");
        } catch (Exception e) {
            showAlert("Error: ", "No se elimino el Registro " + e.toString());
        } finally {
            objetoConexion.cerrarConexion();
        }
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
