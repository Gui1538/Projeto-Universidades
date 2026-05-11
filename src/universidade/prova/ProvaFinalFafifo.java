package universidade.prova;

public class ProvaFinalFafifo extends ProvaFinalUniversidade{

    public ProvaFinalFafifo(ProvaUniversidade prova, double AV3, double PO3, boolean indicador){
        super(prova, AV3, PO3, indicador);
    }

    @Override
    public boolean habilitadoRealizarProva() {
        return !prova.aprovado();
    }

    @Override
    public double calcularMedia(){
        return ((prova.AV1 * prova.PO1) + (prova.AV2 * prova.PO2) + (AV3 * PO3)) / (prova.PO1 + prova.PO2 + PO3);
    }


}
