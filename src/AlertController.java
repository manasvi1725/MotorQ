import java.util.ArrayList;
import java.util.List;

public class AlertController {

    private List<Alert> alerts;

    public AlertController() {
        this.alerts = new ArrayList<>();
    }


    public List<Alert> getAlerts() {
        return alerts;
    }

    public void clearAlerts() {
        alerts.clear();
    }
}

