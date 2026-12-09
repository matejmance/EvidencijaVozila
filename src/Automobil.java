public class Automobil extends Vozilo{
    private int brojVrata;

    public Automobil(String registracijskiBroj, String marka, int godinaProizvodnje, int brojVrata) throws NeispravniPodatciException {
        super(registracijskiBroj, marka, godinaProizvodnje);
        setBrojVrata(brojVrata);
    }

    public int getBrojVrata() {
        return brojVrata;
    }

    public void setBrojVrata(int brojVrata) throws NeispravniPodatciException {
        if(brojVrata < 2 || brojVrata > 5){
            throw new NeispravniPodatciException("Neispravan broj vrata");
        }
        this.brojVrata = brojVrata;
    }

    @Override
    public void prikaziPodatke() {
        super.prikaziPodatke();
        System.out.println("Broj vrata : "+brojVrata);
    }

    public String zaDatoteku(){
        return "AUTOMOBIL;"+getRegistracijskiBroj()+";"+getMarka()+";"+getGodinaProizvodnje()+";"+getBrojVrata();
    }
}
