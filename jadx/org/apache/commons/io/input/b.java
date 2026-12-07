package org.apache.commons.io.input;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: BOMInputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class b extends n {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Comparator<org.apache.commons.io.a> f116145i = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f116146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<org.apache.commons.io.a> f116147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private org.apache.commons.io.a f116148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f116149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f116150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f116151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f116152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f116153h;

    /* JADX INFO: compiled from: BOMInputStream.java */
    static class a implements Comparator<org.apache.commons.io.a> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(org.apache.commons.io.a aVar, org.apache.commons.io.a aVar2) {
            int iD = aVar.d();
            int iD2 = aVar2.d();
            if (iD > iD2) {
                return -1;
            }
            return iD2 > iD ? 1 : 0;
        }
    }

    public b(InputStream inputStream, boolean z10, org.apache.commons.io.a... aVarArr) {
        super(inputStream);
        if (aVarArr == null || aVarArr.length == 0) {
            throw new IllegalArgumentException("No BOMs specified");
        }
        this.f116146a = z10;
        Arrays.sort(aVarArr, f116145i);
        this.f116147b = Arrays.asList(aVarArr);
    }

    private org.apache.commons.io.a d() {
        for (org.apache.commons.io.a aVar : this.f116147b) {
            if (i(aVar)) {
                return aVar;
            }
        }
        return null;
    }

    private boolean i(org.apache.commons.io.a aVar) {
        for (int i10 = 0; i10 < aVar.d(); i10++) {
            if (aVar.a(i10) != this.f116149d[i10]) {
                return false;
            }
        }
        return true;
    }

    private int k() throws IOException {
        e();
        int i10 = this.f116151f;
        if (i10 >= this.f116150e) {
            return -1;
        }
        int[] iArr = this.f116149d;
        this.f116151f = i10 + 1;
        return iArr[i10];
    }

    public org.apache.commons.io.a e() throws IOException {
        if (this.f116149d == null) {
            this.f116150e = 0;
            this.f116149d = new int[this.f116147b.get(0).d()];
            int i10 = 0;
            while (true) {
                int[] iArr = this.f116149d;
                if (i10 >= iArr.length) {
                    break;
                }
                iArr[i10] = ((FilterInputStream) this).in.read();
                this.f116150e++;
                if (this.f116149d[i10] < 0) {
                    break;
                }
                i10++;
            }
            org.apache.commons.io.a aVarD = d();
            this.f116148c = aVarD;
            if (aVarD != null && !this.f116146a) {
                if (aVarD.d() < this.f116149d.length) {
                    this.f116151f = this.f116148c.d();
                } else {
                    this.f116150e = 0;
                }
            }
        }
        return this.f116148c;
    }

    public String f() throws IOException {
        e();
        org.apache.commons.io.a aVar = this.f116148c;
        if (aVar == null) {
            return null;
        }
        return aVar.c();
    }

    public boolean g() throws IOException {
        return e() != null;
    }

    public boolean h(org.apache.commons.io.a aVar) throws IOException {
        if (this.f116147b.contains(aVar)) {
            return this.f116148c != null && e().equals(aVar);
        }
        throw new IllegalArgumentException("Stream not configure to detect " + aVar);
    }

    @Override // org.apache.commons.io.input.n, java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i10) {
        this.f116152g = this.f116151f;
        this.f116153h = this.f116149d == null;
        ((FilterInputStream) this).in.mark(i10);
    }

    @Override // org.apache.commons.io.input.n, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int iK = k();
        return iK >= 0 ? iK : ((FilterInputStream) this).in.read();
    }

    @Override // org.apache.commons.io.input.n, java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        try {
            this.f116151f = this.f116152g;
            if (this.f116153h) {
                this.f116149d = null;
            }
            ((FilterInputStream) this).in.reset();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // org.apache.commons.io.input.n, java.io.FilterInputStream, java.io.InputStream
    public long skip(long j10) throws IOException {
        while (j10 > 0 && k() >= 0) {
            j10--;
        }
        return ((FilterInputStream) this).in.skip(j10);
    }

    @Override // org.apache.commons.io.input.n, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int iK = 0;
        int i12 = 0;
        while (i11 > 0 && iK >= 0) {
            iK = k();
            if (iK >= 0) {
                bArr[i10] = (byte) (iK & 255);
                i11--;
                i12++;
                i10++;
            }
        }
        int i13 = ((FilterInputStream) this).in.read(bArr, i10, i11);
        if (i13 >= 0) {
            return i12 + i13;
        }
        if (i12 > 0) {
            return i12;
        }
        return -1;
    }

    @Override // org.apache.commons.io.input.n, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public b(InputStream inputStream) {
        this(inputStream, false, org.apache.commons.io.a.f116013d);
    }

    public b(InputStream inputStream, boolean z10) {
        this(inputStream, z10, org.apache.commons.io.a.f116013d);
    }

    public b(InputStream inputStream, org.apache.commons.io.a... aVarArr) {
        this(inputStream, false, aVarArr);
    }
}