package org.apache.commons.io.output;

import java.io.Serializable;
import java.io.Writer;

/* JADX INFO: compiled from: StringBuilderWriter.java */
/* JADX INFO: loaded from: classes7.dex */
public class n extends Writer implements Serializable, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f116314a;

    public n() {
        this.f116314a = new StringBuilder();
    }

    public StringBuilder a() {
        return this.f116314a;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    public String toString() {
        return this.f116314a.toString();
    }

    @Override // java.io.Writer
    public void write(String str) {
        if (str != null) {
            this.f116314a.append(str);
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        if (cArr != null) {
            this.f116314a.append(cArr, i10, i11);
        }
    }

    public n(int i10) {
        this.f116314a = new StringBuilder(i10);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c10) {
        this.f116314a.append(c10);
        return this;
    }

    public n(StringBuilder sb2) {
        this.f116314a = sb2 == null ? new StringBuilder() : sb2;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) {
        this.f116314a.append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i10, int i11) {
        this.f116314a.append(charSequence, i10, i11);
        return this;
    }
}