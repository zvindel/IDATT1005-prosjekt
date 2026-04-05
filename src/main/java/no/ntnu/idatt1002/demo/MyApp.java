package no.ntnu.idatt1002.demo;

import no.ntnu.idatt1002.demo.database.DBConnectionProvider;
import no.ntnu.idatt1002.demo.database.DBOperations;
import no.ntnu.idatt1002.demo.view.MyWindow;

/**
 * Use this class to start the application
 * @version 1.0, 25.04.2024
 * @author Josefine Arntsen, Jonas Moe Bjørnbom,
 * Bård Helge Hansen, Erlende Eide Zindel,
 * Elise Christina Gjestad
 */
public class MyApp {

    /**
     * Main method for my application
     * pipeline pls work
     */
    public static void main(String[] args) throws Exception {
      DBConnectionProvider.createDB();
      DBOperations.loadDataToHashMaps();
      MyWindow.main(args);
   }  
}
