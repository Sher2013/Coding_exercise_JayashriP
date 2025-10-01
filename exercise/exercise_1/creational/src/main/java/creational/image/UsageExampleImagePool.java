package creational.image;

import java.util.logging.Logger;

public class UsageExampleImagePool {
    private static final Logger LOG = Logger.getLogger(UsageExampleImagePool.class.getName());

    public static void main(String[] args) {
        ImageComposer template = new ImageComposer("landscape-v2");
        PrototypePool<ImageComposer> pool = new PrototypePool<>(2, template, true);

        ImageComposer c = pool.borrow();
        if (c == null) { LOG.severe("No composer available and creation not allowed"); return; }
        try {
            c.composeFor("designer@studio.com");
            System.out.println("Composed: " + c.data());
        } finally {
            pool.release(c);
        }
        System.out.println("Pool available after release: " + pool.available());
    }
}
