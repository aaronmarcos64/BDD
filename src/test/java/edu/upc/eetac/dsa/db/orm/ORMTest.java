package edu.upc.eetac.dsa.db.orm;
import edu.upc.eetac.dsa.db.orm.model.User;
import edu.upc.eetac.dsa.db.orm.model.Item;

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

    @Test
    public void createItemTest() {

        Session session = FactorySession.openSession();

        // Recordamos el constructor: Item(int id, String tipo, String nombre, double precio)
        Item nuevoItem = new Item(1, "Arma", "Espada Larga", 150.50);
        session.save(nuevoItem);

        ///
        // POST ==> hi ha un nou item a la taula ITEM
        //
    }

    @Test
    public void getItemTest() {

        Session session = FactorySession.openSession();

        // Prueba 1: Recuperar usando el ID
        Item itemRecuperado = (Item) session.get(Item.class, 1);
        System.out.println("Item recuperado por ID: " + itemRecuperado.getNombre() + " - Precio: " + itemRecuperado.getPrecio());

        // Prueba 2: Recuperar usando un campo y su valor (el nombre)
        Item itemRecuperado2 = (Item) session.get(Item.class, "nombre", "Espada Larga");
        System.out.println("Item recuperado por nombre: " + itemRecuperado2.getNombre() + " - Tipo: " + itemRecuperado2.getTipo());

    }
}
