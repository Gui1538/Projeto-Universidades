package universidade.prova;



public abstract class ProvaUniversidade {
    protected double AV1;   // Avaliação 1
    protected double AV2;   // Avaliação 2
    protected double AV3;   // Avaliação 3
    protected double PO1;   // Peso da avaliação 1
    protected double PO2;   // Peso da avaliação 2
    protected double PO3;   // Peso da avaliação 3
    protected double mediaMin;    // Média minima para aprovação
    protected boolean indicador;  // Indica se realizou a prova final

    public ProvaUniversidade(){
    }

    public ProvaUniversidade
            (
            double AV1, double AV2, double AV3,  double PO1, double PO2, double PO3, double mediaMin, boolean indicador
    ){
      this.mediaMin = mediaMin;
      this.AV1 = AV1;
      this.AV2 = AV2;
      this.AV3 = AV3;
      this.PO1 = PO1;
      this.PO2 = PO2;
      this.PO3 = PO3;
      this.indicador = indicador;
    }

    public double getAV1() {
        return AV1;
    }


    public double getAV2() {
        return AV2;
    }

    public double getAV3() {
        return AV3;
    }

    public void setAV3(double AV3) {
        this.AV3 = AV3;
    }

    public double getPO1() {
        return PO1;
    }

    public double getPO2() {
        return PO2;
    }

    public double getPO3() {
        return PO3;
    }

    public double getMediaMin() {
        return mediaMin;
    }

    public boolean getIndicador(boolean indicador){
        return indicador;
    }

    public void setIndicador(boolean indicador) {
        this.indicador = indicador;
    }

    public abstract double calcularMedia();

    public abstract ProvaFinalUniversidade getProvaFinalUniversidade();

    public boolean aprovado(){
        return calcularMedia() >= mediaMin;
    }


}
