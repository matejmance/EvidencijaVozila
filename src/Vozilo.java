public class Vozilo {
    private String registracijskiBroj;
    private String marka;
    private int godinaProizvodnje;

    public Vozilo(String registracijskiBroj, String marka, int godinaProizvodnje) throws NeispravniPodatciException {
        setRegistracijskiBroj(registracijskiBroj);
        setGodinaProizvodnje(godinaProizvodnje);
        setMarka(marka);
    }

    public String getRegistracijskiBroj() {
        return registracijskiBroj;
    }

    public void setRegistracijskiBroj(String registracijskiBroj) throws NeispravniPodatciException {
        if(registracijskiBroj == null || registracijskiBroj.isBlank()){
            throw new NeispravniPodatciException("Registracijska oznaka ne može biti prazna");
        }
        this.registracijskiBroj = registracijskiBroj;
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) throws NeispravniPodatciException {
        if(marka == null || marka.isBlank()){
            throw new NeispravniPodatciException("Marka vozila ne može biti prazna");
        }
        this.marka = marka;
    }

    public int getGodinaProizvodnje() {
        return godinaProizvodnje;
    }

    public void setGodinaProizvodnje(int godinaProizvodnje) throws NeispravniPodatciException {
        if(godinaProizvodnje > 2026 || godinaProizvodnje < 1886){
            throw new NeispravniPodatciException("Neispravna godina proizvodnje");
        }
        this.godinaProizvodnje = godinaProizvodnje;
    }


    public void prikaziPodatke() {
        System.out.println("Vozilo : "+"\nMarka: "+marka+"\nRegistracijski broj : "+registracijskiBroj+"\nGodina Proizvodnje: "+godinaProizvodnje);
    }

    public String zaDatoteku(){
        return "VOZILO;"+registracijskiBroj+";"+marka+";"+godinaProizvodnje;
    }
}
