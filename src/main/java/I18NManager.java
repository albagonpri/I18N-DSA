import java.util.ResourceBundle;
import java.util.MissingResourceException;
import java.util.logging.Logger;

public class I18NManager {
    final static Logger logger = Logger.getLogger(I18NManager.class.getName());
    private static I18NManager manager;

    private I18NManager() {
    }

    public static I18NManager getInstance() {
        if (I18NManager.manager == null) {
            logger.info("New instance.");
            manager = new I18NManager();
        }
        return I18NManager.manager;
    }

    public String getText(String language, String key) {
        logger.info("language:" + language + " key:" + key);
        try {
            ResourceBundle bundle = ResourceBundle.getBundle(language);
            return bundle.getString(key);
        } catch (MissingResourceException e) {
            throw e;
        }
    }

    public void clear() {
        manager = null;
    }
}

