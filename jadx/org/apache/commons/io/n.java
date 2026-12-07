package org.apache.commons.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: LineIterator.java */
/* JADX INFO: loaded from: classes7.dex */
public class n implements Iterator<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BufferedReader f116286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f116287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f116288c = false;

    public n(Reader reader) throws IllegalArgumentException {
        if (reader == null) {
            throw new IllegalArgumentException("Reader must not be null");
        }
        if (reader instanceof BufferedReader) {
            this.f116286a = (BufferedReader) reader;
        } else {
            this.f116286a = new BufferedReader(reader);
        }
    }

    public static void b(n nVar) {
        if (nVar != null) {
            nVar.a();
        }
    }

    public void a() {
        this.f116288c = true;
        m.e(this.f116286a);
        this.f116287b = null;
    }

    protected boolean c(String str) {
        return true;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public String next() {
        return e();
    }

    public String e() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more lines");
        }
        String str = this.f116287b;
        this.f116287b = null;
        return str;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f116287b != null) {
            return true;
        }
        if (this.f116288c) {
            return false;
        }
        try {
            String line = this.f116286a.readLine();
            if (line == null) {
                this.f116288c = true;
                return false;
            }
            this.f116287b = line;
            return true;
        } catch (IOException e10) {
            a();
            throw new IllegalStateException(e10);
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Remove unsupported on LineIterator");
    }
}