package edu.upc.eetac.dsa.db.orm;
import edu.upc.eetac.dsa.db.orm.model.User;
import org.junit.Test;

public class ORMTest {


    @Test
    public void registerTest() {

        Session session = FactorySession.openSession();
        User nuevoJugador = new User("hugo ", "1234", "hugo@gmail.com");
        session.save(nuevoJugador);

        ///
        // POST ==> hi ha un nou usuari a la taula POU
        //
    }

    @Test
    public void loginTest() {

        Session session = FactorySession.openSession();

        User jugadorRecuperado = (User) session.get(User.class, 7);
        System.out.println("Usuario recuperado:" +jugadorRecuperado.getNombre());


        User jugadorRecuperado2 = (User) session.get(User.class, "nombre", "aaron");

        System.out.println("Usuario recuperado:" +jugadorRecuperado2.getNombre());

    }
}
