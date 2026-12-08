public class Vozilo {
    private int registracijskiBroj;
    private String marka;
    private int godinaProizvodnje;

    public Vozilo(int registracijskiBroj, int godinaProizvodnje, String marka) throws NeispravniPodatciException {
        this.registracijskiBroj = registracijskiBroj;
        this.godinaProizvodnje = godinaProizvodnje;
        this.marka = marka;
    }

    public int getRegistracijskiBroj() {
        return registracijskiBroj;
    }

    public void setRegistracijskiBroj(int registracijskiBroj) {
        this.registracijskiBroj = registracijskiBroj;
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public int getGodinaProizvodnje() {
        return godinaProizvodnje;
    }

    public void setGodinaProizvodnje(int godinaProizvodnje) {
        if(godinaProizvodnje > 2026 || godinaProizvodnje < 1886){
            throw new NeispravniPodatciException("Neispravna godina proizvodnje");
        }
        this.godinaProizvodnje = godinaProizvodnje;
    }


    public String prikaziPodatke() {
        return "Vozilo : "+"\nMarka: "+marka+"\nRegistracijski broj : "+registracijskiBroj+"\nGodina Proizvodnje: "+godinaProizvodnje;
    }
}
