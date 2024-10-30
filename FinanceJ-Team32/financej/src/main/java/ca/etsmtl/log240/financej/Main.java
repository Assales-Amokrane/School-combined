package ca.etsmtl.log240.financej;

/*
starter class that contains a main will start the whole program
 */
class Main {
    /*
    executable main of the class that will start the whole program
     */
    public static void main(final String[] args) {
        //code temporaire
        //System.out.println("Hello world!");
        java.awt.EventQueue.invokeLater(() -> new Login().initLogin());
    }
}
