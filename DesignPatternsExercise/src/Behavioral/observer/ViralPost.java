import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
public class ViralPost implements Subject {
private List<Observer> observers = new ArrayList<>();
private String content;
private static final Logger logger = Logger.getLogger(ViralPost.class.getName());
public void setContent(String content) {
if (content == null || content.isEmpty()) {
throw new IllegalArgumentException("Content cannot be empty");
}
this.content = content;
notifyObservers();
logger.info("Post updated: " + content);
}
public String getContent() {
return content;
}
@Override
public void registerObserver(Observer o) {
if (o == null) {
throw new IllegalArgumentException("Observer cannot be null");
}
observers.add(o);
}
@Override
public void removeObserver(Observer o) {
observers.remove(o);
}
@Override
public void notifyObservers() {
for (Observer o : observers) {
o.update(content);
}
}
}