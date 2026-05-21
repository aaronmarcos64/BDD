package edu.upc.eetac.dsa.db.orm.dao;
import edu.upc.eetac.dsa.db.orm.FactorySession;
import edu.upc.eetac.dsa.db.orm.Session;
import edu.upc.eetac.dsa.db.orm.model.User;
import org.junit.Test;

public class UserDAOTest {


    @Test
    public void registerTest() {
        IUsuarioDAO usuarioDAO = new UsuarioDAOImpl();
        usuarioDAO.addUsuario("hugo", "1234", "hugo@gmail.com");
        ///
        // POST ==> hi ha un nou usuari a la taula POU
        //
    }
    @Test
    public void loginTest() {
            IUsuarioDAO usuarioDAO = new UsuarioDAOImpl();
            usuarioDAO.getUsuario("nombre", "izan2");
            IUsuarioDAO usuarioDAO2 = new UsuarioDAOImpl();
            usuarioDAO2.getUsuario("izan2");
    }

}
