import java.io.*;

public class FileManager {

    public void scriviSuFile(String nome, String contenuto) {

        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(nome))) {
            bufferedWriter.write(contenuto);
            System.out.println("File scritto con successo!");

        } catch (IOException e) {
            System.out.println("Errore durante la scrittura del file" + e.getMessage());
        }
    }

    public void leggiDaFile(String nomeFile) {

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(nomeFile))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);}
            System.out.println("File letto con successo!");

        } catch (IOException e) {
            System.out.println("Errore durante la lettura del file!" + e.getMessage());
        }
    }

    public void copiaFile(String sorgente, String destinazione) {

        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(sorgente));
             BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(destinazione))) {
            int byteData;
            while ((byteData = bis.read()) != -1) {
                bos.write(byteData);
            }
            System.out.println("File copiato con successo!");
        } catch (Exception e) {
            System.out.println("Errore durante la copia" + e.getMessage());
        }
    }

    public void eliminaFile(String nomeFile) {

        try {
            File file = new File(nomeFile);
            if (file.exists()) {
                file.delete();
                System.out.println("File eliminato con successo!");
            } else {
                System.out.println("File non eliminato!");}
            } catch (Exception e) {
            System.out.println("Errore durante l'eliminazione del file" + e.getMessage());
        }
    }
    @Deprecated
    public void stampaFile(String nomeFile){
        leggiDaFile(nomeFile);

    }
}