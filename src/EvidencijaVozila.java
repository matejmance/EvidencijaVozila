import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class EvidencijaVozila {
    private List<Vozilo> vozila = new ArrayList<>();

    public void dodajVozilo(Vozilo vozilo){
        if(vozilo != null){
            vozila.add(vozilo);
        }
    }

    public List<Vozilo> getVozila() {
        return vozila;
    }

    public void prikaziVozila(){
        for (Vozilo v : vozila){
            v.prikaziPodatke();
            System.out.println("------");
        }
    }

    public void spremiUdatoteku(String datoteka) throws IOException {
        try(PrintWriter pw = new PrintWriter(new FileWriter(datoteka))){
            for(Vozilo v : vozila){
                pw.println(v.zaDatoteku());
            }
        }
    }

}
