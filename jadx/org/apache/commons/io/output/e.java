package org.apache.commons.io.output;

import androidx.collection.n3;
import androidx.compose.ui.input.pointer.v;
import java.io.OutputStream;

/* JADX INFO: compiled from: CountingOutputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class e extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f116299a;

    public e(OutputStream outputStream) {
        super(outputStream);
        this.f116299a = 0L;
    }

    @Override // org.apache.commons.io.output.l
    protected synchronized void b(int i10) {
        this.f116299a += (long) i10;
    }

    public synchronized long d() {
        return this.f116299a;
    }

    public synchronized long e() {
        long j10;
        j10 = this.f116299a;
        this.f116299a = 0L;
        return j10;
    }

    public int f() {
        long jE = e();
        if (jE <= n3.f6103c) {
            return (int) jE;
        }
        throw new ArithmeticException(v.a("The byte count ", jE, " is too large to be converted to an int"));
    }

    public int getCount() {
        long jD = d();
        if (jD <= n3.f6103c) {
            return (int) jD;
        }
        throw new ArithmeticException(v.a("The byte count ", jD, " is too large to be converted to an int"));
    }
}