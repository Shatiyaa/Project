import java.util.logging.Logger;
public class GadgetFactory {
private static final Logger logger = Logger.getLogger(GadgetFactory.class.getName());
public EcoGadget createGadget(String type) {
if (type == null) {
throw new IllegalArgumentException("Type cannot be null");
}
switch (type.toLowerCase()) {
case "portable":
return new SolarCharger();
case "home":
return new SmartBulb();
default:
logger.warning("Unknown gadget type: " + type);
throw new IllegalArgumentException("Unknown type: " + type);
}
}
}