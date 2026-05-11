package universidade.prova;

// Nessa classe não seria viavel utilizar herança, por isso foi aplicado o polimorfismo
public abstract class  ProvaFinalUniversidade {
    // aqui foi utilizado um metódo de composição para reutilizar atributos da classe mãe ProvaUniversidade
    protected ProvaUniversidade prova;
    protected double AV3;
    protected double PO3;
    protected boolean indicador;

    public ProvaFinalUniversidade(ProvaUniversidade prova, double AV3, double PO3, boolean indicador){
        this.prova = prova;
        this.AV3 = AV3;
        this.PO3 = PO3;
        this.indicador = indicador;
    }


    public abstract boolean habilitadoRealizarProva();

    public abstract double calcularMedia();

}
