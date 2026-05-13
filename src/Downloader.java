public class Downloader extends Thread{

    @Override
    public void run (){
        String nome = getName();
        String newPercorso = "Cartella File Salvati/" + nome;
        System.out.println("Download completato: " + nome);

        FileManager fm = new FileManager();
        fm.scriviSuFile(newPercorso,  "Download completato!");





    }
}
