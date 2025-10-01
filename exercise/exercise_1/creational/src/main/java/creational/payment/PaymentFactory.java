package creational.payment;

import java.util.*;
import java.util.function.Predicate;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PaymentFactory {
    private static final Logger LOG = Logger.getLogger(PaymentFactory.class.getName());

    private static final class Selector {
        final String name;
        final Predicate<PaymentContext> predicate;
        final PaymentCreator creator;
        Selector(String name, Predicate<PaymentContext> predicate, PaymentCreator creator) {
            this.name = Objects.requireNonNull(name);
            this.predicate = Objects.requireNonNull(predicate);
            this.creator = Objects.requireNonNull(creator);
        }
    }

    private final List<Selector> selectors = new ArrayList<>();

    public void register(String name, Predicate<PaymentContext> predicate, PaymentCreator creator) {
        selectors.add(new Selector(name, predicate, creator));
        LOG.info(() -> "Registered payment creator: " + name);
    }

    public Optional<PaymentProcessor> createWithImmediateRetry(PaymentContext ctx, int maxAttempts) {
        Objects.requireNonNull(ctx, "ctx");
        if (maxAttempts < 1) throw new IllegalArgumentException("maxAttempts >= 1 required");
        Selector sel = findSelector(ctx).orElse(null);
        if (sel == null) {
            LOG.warning("No matching payment creator for context");
            return Optional.empty();
        }
        LOG.info(() -> "Selected payment creator: " + sel.name);
        int attempt = 0;
        while (attempt < maxAttempts) {
            attempt++;
            try {
                PaymentProcessor p = sel.creator.create(ctx);
                LOG.info(() -> "Payment processor created on attempt " + attempt + " by " + sel.name);
                return Optional.ofNullable(p);
            } catch (TransientCreationException tce) {
                LOG.log(Level.WARNING, "Transient error on attempt " + attempt + ": " + tce.getMessage());
            } catch (RuntimeException re) {
                LOG.log(Level.SEVERE, "Non-transient failure - aborting", re);
                return Optional.empty();
            }
        }
        LOG.severe("All attempts exhausted, payment processor creation failed");
        return Optional.empty();
    }

    private Optional<Selector> findSelector(PaymentContext ctx) {
        for (Selector s : selectors) if (s.predicate.test(ctx)) return Optional.of(s);
        return Optional.empty();
    }
}
