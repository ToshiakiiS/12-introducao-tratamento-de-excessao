import java.util.ArrayList;
import java.util.List;

public class Sensor {
    private String id;
    private List<Double> leitura;

    public Sensor(String id) {
        this.id = id;
        this.leitura = new ArrayList<>();
    }
    public List<Double> getLeitura() {
        return leitura;
    }

    public void registrarLeitura(List<Double> leitura) throws LeituraInvalidaException {
        if (leitura.size() != 100) {
            throw new IllegalArgumentException("O total de leituras deve ser 100");
        }
        for (int i = 0; i < leitura.size(); i++) {
            double temp = leitura.get(i);
            if (temp < -60 || temp > 60) {
                throw new LeituraInvalidaException(i, temp);
            }
        }
        this.leitura = leitura;
    }

    public String getId() {
        return id;
    }
}
