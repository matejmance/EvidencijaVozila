public class Motocikl extends Vozilo{
    private String tipMotora;

    public Motocikl(String registracijskiBroj, int godinaProizvodnje, String marka, String tipMotora) throws NeispravniPodatciException {
        super(registracijskiBroj, godinaProizvodnje, marka);
        setTipMotora(tipMotora);
    }

    public String getTipMotora() throws NeispravniPodatciException {
        if(tipMotora.isBlank()){
            throw new NeispravniPodatciException("Tip motora ne može biti prazan");
        }
        return tipMotora;
    }

    public void setTipMotora(String tipMotora) {
        this.tipMotora = tipMotora;
    }

    @Override
    public void prikaziPodatke() {
        super.prikaziPodatke();
        System.out.println("Tip motora : "+tipMotora);
    }
}
