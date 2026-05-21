package edu.upc.eetac.dsa.db.orm.dao;


import java.util.List;
import edu.upc.eetac.dsa.db.orm.model.*;

public interface IUsuarioDAO {

    void addUsuario(String nombre, String password, String correo);

    User getUsuario(String nombre);
    User getUsuario(String key, String val);

    void updateUsuario(String nombre, String nuevoPassword, String nuevoCorreo);

    void deleteUsuario(String nombre);

    List<User> getUsuarios();


}
