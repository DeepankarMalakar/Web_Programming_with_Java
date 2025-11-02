import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.event.ActionEvent;
import jakarta.inject.Named;
import java.io.Serializable;

@Named
@SessionScoped
public class CounterBean implements Serializable {
    private int likeCount = 0;
    private int dislikeCount = 0;

    public int getLikeCount() { return likeCount; }
    public int getDislikeCount() { return dislikeCount; }

    public void incrementLike(ActionEvent e) { likeCount++; }
    public void incrementDislike(ActionEvent e) { dislikeCount++; }
}
