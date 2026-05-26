package net.whg.we.external;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import net.whg.we.util.ILogger;

/**
 * The implementation of the logger api.
 */
public class LoggerAPI implements ILogger {

    private static final Logger logger = LoggerFactory.getLogger(LoggerAPI.class);

    @Override
    public void trace(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void debug(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void info(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void warn(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void error(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
