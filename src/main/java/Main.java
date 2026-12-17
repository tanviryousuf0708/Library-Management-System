import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            new LibraryGUI();
        });

     /* Library library = new Library();
        Console console=new Console(library);
        console.start();*/
    }
}