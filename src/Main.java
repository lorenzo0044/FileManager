import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        File cartella = new File("Cartella File Salvati");
        if (!cartella.exists()) {
            cartella.mkdir();
        }

        Downloader t1 = new Downloader();
        t1.setName("File1");
        t1.start();
        Downloader t2 = new Downloader();
        t2.setName("File2");
        t2.start();
        Downloader t3 = new Downloader();
        t3.setName("File3");
        t3.start();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Inserisci il titolo del file:");
        String titolo = scanner.nextLine();

        System.out.println("Inserisci il nome dell'autore del file:");
        String autore = scanner.nextLine();

        int nPagine = 0;
        while(true){
        System.out.println("Inserisci il numero delle pagine del file:");
        String numeroDellePagine = scanner.nextLine();
        try {
            nPagine= Integer.parseInt(numeroDellePagine);
            break;
        }catch (NumberFormatException e){
            System.out.println("Errore, il numero delle pagine deve essere un numero intero!");
        }
        }

        System.out.println("Inserisci una descrizione del contenuto del file:");
        String contenutoFile = scanner.nextLine();

        Documento documento = new Documento(titolo, autore, contenutoFile);
        documento.salvaSuFile(cartella.getName() + "/" + titolo);
        System.out.println("File salvato: " + titolo);

        System.out.println("Inserisci il titolo del documento da cercare:");
        String cercaPerTitolo = scanner.nextLine();
        File fileCercato = new File(cartella, cercaPerTitolo);
        if (fileCercato.exists()) {
            Documento trovato = Documento.caricaDaFile(fileCercato.getPath());
            if (trovato != null) {
                trovato.stampaInfo(); }
            } else {
                System.out.println("Errore il documento non esiste");
            }


            System.out.println("Lista dei file disponibili:");
            File[] lista = cartella.listFiles();
            if (lista != null) {
                for (File f : lista) {
                    System.out.println(f.getName());
                }
            }

            System.out.println("Inserisci il nome del file da eliminare:");
            String fileDaEliminare = scanner.nextLine();

            File fileSceltoDaEliminare = new File(cartella, fileDaEliminare);
            if (fileSceltoDaEliminare.exists()){
              if  (fileSceltoDaEliminare.delete()){
                  System.out.println("Il file "+ fileSceltoDaEliminare +" e' stato eliminato");
                }else{
                  System.out.println("Impossibile eliminare il file perche non esiste");
                }
            }

            System.out.println("Lista dei file disponibili AGGIORNATA:");
            File[] listaAggiornata = cartella.listFiles();
            if (listaAggiornata != null) {
                for (File f : listaAggiornata) {
                    System.out.println(f.getName());
                }
            }

            scanner.close();
            System.out.println("FINE!");


        }
    }


