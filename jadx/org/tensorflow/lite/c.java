package org.tensorflow.lite;

import java.io.Closeable;

/* JADX INFO: compiled from: Delegate.java */
/* JADX INFO: loaded from: classes7.dex */
public interface c extends Closeable, AutoCloseable {
    long M1();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    default void close() {
    }
}