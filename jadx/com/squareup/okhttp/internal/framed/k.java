package com.squareup.okhttp.internal.framed;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import okio.c1;
import okio.e0;
import okio.m0;
import okio.y;

/* JADX INFO: compiled from: NameValueBlockReader.java */
/* JADX INFO: loaded from: classes7.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f94953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f94954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final okio.n f94955c;

    /* JADX INFO: compiled from: NameValueBlockReader.java */
    class a extends y {
        a(c1 c1Var) {
            super(c1Var);
        }

        @Override // okio.y, okio.c1
        public long D4(okio.l lVar, long j10) throws IOException {
            if (k.this.f94954b == 0) {
                return -1L;
            }
            long jD4 = super.D4(lVar, Math.min(j10, k.this.f94954b));
            if (jD4 == -1) {
                return -1L;
            }
            k kVar = k.this;
            kVar.f94954b = (int) (((long) kVar.f94954b) - jD4);
            return jD4;
        }
    }

    /* JADX INFO: compiled from: NameValueBlockReader.java */
    class b extends Inflater {
        b() {
        }

        @Override // java.util.zip.Inflater
        public int inflate(byte[] bArr, int i10, int i11) throws DataFormatException {
            int iInflate = super.inflate(bArr, i10, i11);
            if (iInflate != 0 || !needsDictionary()) {
                return iInflate;
            }
            setDictionary(o.f94997m);
            return super.inflate(bArr, i10, i11);
        }
    }

    public k(okio.n nVar) {
        e0 e0Var = new e0(new a(nVar), new b());
        this.f94953a = e0Var;
        this.f94955c = m0.e(e0Var);
    }

    private void d() throws IOException {
        if (this.f94954b > 0) {
            this.f94953a.b();
            if (this.f94954b == 0) {
                return;
            }
            throw new IOException("compressedLimit > 0: " + this.f94954b);
        }
    }

    private okio.o e() throws IOException {
        return this.f94955c.C1(this.f94955c.readInt());
    }

    public void c() throws IOException {
        this.f94955c.close();
    }

    public List<f> f(int i10) throws IOException {
        this.f94954b += i10;
        int i11 = this.f94955c.readInt();
        if (i11 < 0) {
            throw new IOException(android.support.v4.media.a.a("numberOfPairs < 0: ", i11));
        }
        if (i11 > 1024) {
            throw new IOException(android.support.v4.media.a.a("numberOfPairs > 1024: ", i11));
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            okio.o oVarK0 = e().k0();
            okio.o oVarE = e();
            if (oVarK0.s() == 0) {
                throw new IOException("name.size == 0");
            }
            arrayList.add(new f(oVarK0, oVarE));
        }
        d();
        return arrayList;
    }
}