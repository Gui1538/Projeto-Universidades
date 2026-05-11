package universidade.prova;

public class ProvaAV3UCB extends ProvaFinalUniversidade{

    public ProvaAV3UCB(ProvaUniversidade prova, double AV3, double PO3, boolean indicador){
        super(prova, AV3, PO3, indicador);
    }

    @Override
    public boolean habilitadoRealizarProva() {
         return true;
    }

    public void aplicarAV3(){
        if(prova.AV1 < prova.AV2){
            prova.AV1 = AV3;
        }else{
            prova.AV2 = AV3;
        }
    }

    @Override
    public double calcularMedia(){
        aplicarAV3();
        return ((prova.AV1 * prova.PO1) + (prova.AV2 * prova.PO2)) / (prova.PO1 + prova.PO2);
    }


}
