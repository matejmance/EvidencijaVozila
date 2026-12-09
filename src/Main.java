import java.io.IOException;

public class Main {
    public static void main(String[] args){

        EvidencijaVozila evidencijaVozila = new EvidencijaVozila();

        try{
            evidencijaVozila.dodajVozilo(new Automobil("ZG-1809-GG","SEAT", 2007, 5));
            evidencijaVozila.dodajVozilo(new Automobil("ZG-1000-HF","RENAULT", 2021, 5));

            evidencijaVozila.dodajVozilo(new Motocikl("BJ-1234-HL","TWINGO",2020,"Brzi"));
            evidencijaVozila.dodajVozilo(new Motocikl("ZG-2099-DS","CLIO",2023,"Spori"));

        } catch (NeispravniPodatciException e) {
            System.out.println(e.getMessage());
        }

        try{
            evidencijaVozila.dodajVozilo(new Automobil("ZG-12345-HF","RENAULT", 2021, 7));
        } catch (NeispravniPodatciException e) {
            System.out.println(e.getMessage());
        }

        try{
            evidencijaVozila.dodajVozilo(new Automobil("ZG-1010-HF","Renault", 2029, 5));
        } catch (NeispravniPodatciException | ArrayIndexOutOfBoundsException | NumberFormatException e) {
            System.out.println("Greška : " + e.getMessage());
        }

        try{
            evidencijaVozila.dodajVozilo(new Motocikl("ZG-2099-DS","CLIO",2023,"Spori"));
        } catch (NeispravniPodatciException e) {
            System.out.println("Greška : " + e.getMessage());
        }

        try{
            evidencijaVozila.spremiUdatoteku("Vozila.txt");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }


        EvidencijaVozila evidencija2 = new EvidencijaVozila();
        evidencija2.ucitajPodatkeIzDatoteke("Vozila.txt");
        evidencija2.prikaziVozila();





    }
}
