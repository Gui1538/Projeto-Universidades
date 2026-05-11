package universidade.prova;


public class ProvaFafifo extends ProvaUniversidade{

    public ProvaFafifo(
            double AV1, double AV2, double AV3, boolean indicador
    ){
        super(AV1, AV2, AV3, 1, 1, 3, 6.0 , indicador);
    }

    // Esté metódo retorna a nota da prova final, foi colocado a divisão do peso para que
    // se no futuro for alterado o peso não seja necessario alterar no metódo também.
    @Override
    public ProvaFinalFafifo getProvaFinalUniversidade() {
        return new ProvaFinalFafifo(this, AV3, PO3, indicador);
    }

    @Override
    public double calcularMedia(){
        return ((AV1 * PO1) + (AV2 * PO2)) / (PO1 + PO2);
    }
}
