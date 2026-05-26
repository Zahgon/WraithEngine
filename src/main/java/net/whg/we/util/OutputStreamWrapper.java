package net.whg.we.util;

import java.io.IOException;
import java.io.OutputStream;

/**
 * A simple utility class for streaming to the logger, via an output stream.
 * Intended as a replacement for using System.out and System.err, to make the
 * system more compatible with a logger.
 */
public class OutputStreamWrapper extends OutputStream {

    /**
     * A logging level is used to determine which channel to write the stream to.
     */
    public enum LogLevel {

        TRACE, DEBUG, INFO, WARN, ERROR
    }

    private final StringBuilder buffer = new StringBuilder();

    private final ILogger logger;

    private final LogLevel logLevel;

    /**
     * Creates a new output stream wrapper object.
     *
     * @param logLevel
     *     - The log level this wrapper uses when writing.
     * @param logger
     *     - The logger to write messages to.
     */
    public OutputStreamWrapper(LogLevel logLevel, ILogger logger) {
        this.logLevel = logLevel;
        this.logger = logger;
    }

    @Override
    public void write(int b) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void flush() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(byte[] b, int off, int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
