package healer.org.generator;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.LongSupplier;

public class AtomicCounterHashGenerator implements HashGenerator {

    private static final AtomicLong DEFAULT_COUNTER = new AtomicLong();

    private final LongSupplier idSource;
    private final Base62Encoder encoder;

    public AtomicCounterHashGenerator() {
        this(DEFAULT_COUNTER::incrementAndGet, new Base62Encoder());
    }

    // idSource is pluggable on purpose. AtomicLong::incrementAndGet works for a
    // single instance, but in production a single JVM counter doesn't work
    // across multiple servers — this needs to be something that hands out
    // globally unique ids: Redis INCR, a DB sequence, or a "ticket server"
    // that allocates blocks of ids to each instance.
    public AtomicCounterHashGenerator(LongSupplier idSource) {
        this(idSource, new Base62Encoder());
    }

    public AtomicCounterHashGenerator(LongSupplier idSource, Base62Encoder encoder) {
        this.idSource = Objects.requireNonNull(idSource, "idSource must not be null");
        this.encoder = Objects.requireNonNull(encoder, "encoder must not be null");
    }

    @Override
    public String generate(String key) {
        return encoder.getBase62(idSource.getAsLong());
    }

}
