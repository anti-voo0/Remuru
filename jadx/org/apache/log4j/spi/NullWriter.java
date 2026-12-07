package org.apache.log4j.spi;

import java.io.Writer;

/* JADX INFO: loaded from: classes7.dex */
class NullWriter extends Writer implements AutoCloseable {
    NullWriter() {
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
    }
}