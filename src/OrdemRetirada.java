import java.util.Calendar;
import java.util.Date;

public class OrdemRetirada {


    Calendar dataRetirada = Calendar.getInstance();
    private boolean confirmacaoRetirada;

    public Calendar getDataRetirada() {
        return dataRetirada;
    }

    public void setDataRetirada(Calendar dataRetirada) {
        this.dataRetirada = dataRetirada;
    }


}
