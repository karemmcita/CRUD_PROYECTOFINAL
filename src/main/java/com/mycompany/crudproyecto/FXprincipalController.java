/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.crudproyecto;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

/**
 * FXML Controller class
 *
 * @author almar
 */
public class FXprincipalController implements Initializable {
@FXML

private ComboBox<String> cbsexo = new ComboBox<>();
@FXML
private TextField txtnombre;
@FXML
private TextField txtapellido;
@FXML
private TextField txtid;
@FXML
private TableView<Object[]>tbUsuarios;


@FXML
//guardar un usuario
private void guardarUsuario(ActionEvent event){
    clases.Usuarios objetoUsuarios=new clases.Usuarios();
    objetoUsuarios.agregarUsuario(txtnombre, txtapellido, cbsexo);
        tbUsuarios.getColumns().clear();
    tbUsuarios.getItems().clear();
    objetoUsuarios.mostrarUsuario(tbUsuarios);
}
@FXML
//realizar la seleccion de un usuario
private void seleccionarUsuario(MouseEvent event){
    clases.Usuarios objetoUsuarios=new clases.Usuarios();
    objetoUsuarios.seleccionarUsuario(tbUsuarios, txtid, txtnombre, txtapellido, cbsexo);

}
 @FXML
 private void modificarUsuario(ActionEvent event){
    clases.Usuarios objetoUsuarios=new clases.Usuarios();
    objetoUsuarios.modificarUsuario(txtid, txtnombre, txtapellido, cbsexo);
    tbUsuarios.getColumns().clear();
    tbUsuarios.getItems().clear();
    objetoUsuarios.mostrarUsuario(tbUsuarios);
}
  @FXML
 private void eliminarUsuario(ActionEvent event){
    clases.Usuarios objetoUsuarios=new clases.Usuarios();
    objetoUsuarios.eliminarUsuario(txtid);
    tbUsuarios.getColumns().clear();
    tbUsuarios.getItems().clear();
    objetoUsuarios.mostrarUsuario(tbUsuarios);
}
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
       // clases.conexion objetoConexion = new clases.conexion();
        //objetoConexion.estableceConexion();
        
        clases.Usuarios objetoUsuarios= new clases.Usuarios();
        objetoUsuarios.mostrarSexoCombo(cbsexo);
        objetoUsuarios.mostrarUsuario(tbUsuarios);
    }    
    
}
