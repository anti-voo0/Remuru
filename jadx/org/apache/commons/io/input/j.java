package org.apache.commons.io.input;

import androidx.collection.n3;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: CountingInputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class j extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f116169a;

    public j(InputStream inputStream) {
        super(inputStream);
    }

    @Override // org.apache.commons.io.input.n
    protected synchronized void a(int i10) {
        if (i10 != -1) {
            this.f116169a += (long) i10;
        }
    }

    public synchronized long d() {
        return this.f116169a;
    }

    public synchronized long e() {
        long j10;
        j10 = this.f116169a;
        this.f116169a = 0L;
        return j10;
    }

    public int f() {
        long jE = e();
        if (jE <= n3.f6103c) {
            return (int) jE;
        }
        throw new ArithmeticException(androidx.compose.ui.input.pointer.v.a("The byte count ", jE, " is too large to be converted to an int"));
    }

    public int getCount() {
        long jD = d();
        if (jD <= n3.f6103c) {
            return (int) jD;
        }
        throw new ArithmeticException(androidx.compose.ui.input.pointer.v.a("The byte count ", jD, " is too large to be converted to an int"));
    }

    @Override // org.apache.commons.io.input.n, java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j10) throws IOException {
        long jSkip;
        jSkip = super.skip(j10);
        this.f116169a += jSkip;
        return jSkip;
    }
}