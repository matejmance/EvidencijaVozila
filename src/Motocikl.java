public class Motocikl extends Vozilo{
    private String tipMotora;

    public Motocikl(String registracijskiBroj, String marka, int godinaProizvodnje, String tipMotora) throws NeispravniPodatciException {
        super(registracijskiBroj, marka, godinaProizvodnje);
        setTipMotora(tipMotora);
    }

    public String getTipMotora()  {

        return tipMotora;
    }

    public void setTipMotora(String tipMotora) throws NeispravniPodatciException {
        if(tipMotora == null || tipMotora.isBlank()){
            throw new NeispravniPodatciException("Tip motora ne može biti prazan");
        }
        this.tipMotora = tipMotora;
    }

    @Override
    public void prikaziPodatke() {
        super.prikaziPodatke();
        System.out.println("Tip motora : "+tipMotora);
    }

    public String zaDatoteku(){
        return "MOTOCIKL;"+getRegistracijskiBroj()+";"+getMarka()+";"+getGodinaProizvodnje()+";"+getTipMotora();
    }
}
