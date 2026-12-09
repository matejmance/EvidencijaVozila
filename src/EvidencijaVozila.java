import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class EvidencijaVozila {
    private List<Vozilo> vozila = new ArrayList<>();

    public void dodajVozilo(Vozilo vozilo) throws NeispravniPodatciException {
        if(vozilo == null){
            return;
        }
        for(Vozilo v : vozila){
            if(v.getRegistracijskiBroj().equals(vozilo.getRegistracijskiBroj())){
                throw new NeispravniPodatciException("Vozilo već postoji na listi");
            }
        }
        vozila.add(vozilo);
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

    public void ucitajPodatkeIzDatoteke(String datoteka){
        try(BufferedReader br = new BufferedReader(new FileReader(datoteka))) {
            String linija;
            while((linija = br.readLine()) != null){
                try{
                    String[] d = linija.split(";");
                    switch (d[0]){
                        case "MOTOCIKL" -> dodajVozilo(new Motocikl( d[1], d[2], Integer.parseInt(d[3]), d[4] ));
                        case "AUTOMOBIL" -> dodajVozilo(new Automobil( d[1], d[2] , Integer.parseInt(d[3]), Integer.parseInt(d[4])));
                        default -> System.out.println("Nepoznati tip");
                    }
                } catch (NeispravniPodatciException | NumberFormatException | ArrayIndexOutOfBoundsException e ) {
                    System.out.println("Preskacem neispravan redak: " + linija + "("+e.getMessage()+")");
                }
            }

        } catch (IOException e) {
            System.out.println("Greska sa datotekom : " + e.getMessage() );
        }
    }

}
