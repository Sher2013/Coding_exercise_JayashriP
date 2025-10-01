package creational.image;

import java.util.UUID;

public class ImageComposer implements Prototype<ImageComposer> {
    private final String templateName;
    private String sessionId;
    private transient String composedData;

    public ImageComposer(String templateName) {
        this.templateName = templateName;
        this.sessionId = UUID.randomUUID().toString();
    }

    public void composeFor(String user) {
        // simulate expensive composition
        this.composedData = "IMAGE[" + templateName + "] for " + user + " sid=" + sessionId;
    }

    public String data() { return composedData; }

    @Override public ImageComposer copy() { return new ImageComposer(this.templateName); }

    @Override public void reset() {
        this.composedData = null;
        this.sessionId = UUID.randomUUID().toString();
    }
}
