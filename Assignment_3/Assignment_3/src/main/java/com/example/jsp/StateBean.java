import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.inject.Named;
import java.io.Serializable;

@Named
@SessionScoped
public class StateBean implements Serializable {
    private String state;
    private String language;

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getLanguage() { return language; }

    public void stateChanged(ValueChangeEvent e) {
        state = e.getNewValue().toString();
        switch (state) {
            case "Maharashtra": language = "Marathi"; break;
            case "West Bengal": language = "Bengali"; break;
            case "Punjab": language = "Punjabi"; break;
            default: language = "Unknown";
        }
    }
}
