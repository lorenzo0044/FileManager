import java.io.*;

public class Documento implements Serializable {

    private static final long serialVersionUID = 1L;

    private String titolo;
    private String autore;
    private String contenuto;

    public Documento (String titolo, String autore, String contenuto){
        this.autore= autore; this.titolo = titolo; this.contenuto = contenuto;
    }


    public void salvaSuFile(String nomeFile){

        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomeFile))){
           oos.writeObject(this);
           System.out.println("Oggetto salvato correttamente sul File");

       } catch (Exception e) {
           System.out.println("Impossibile salvare sul file");
       }
    }
    @SuppressWarnings("unchecked")
    public static Documento caricaDaFile(String nomeFile){
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomeFile))){
            Documento doc = (Documento)ois.readObject();
            System.out.println ("Il documento è stato caricato!");
            return doc;

        }catch (Exception e){
            System.out.println("Impossibile caricare il file");
            return null;
        }

        }
        public void stampaInfo(){
            System.out.println("Titolo del documento: " + titolo);
            System.out.println("Autore del documento: " + autore);
            System.out.println("Contenuto del documento: " + contenuto);

        }


    }

