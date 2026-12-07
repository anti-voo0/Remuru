package androidx.media3.exoplayer.upstream;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.upstream.b;
import com.google.common.base.j0;
import java.util.Arrays;

/* JADX INFO: compiled from: DefaultAllocator.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class i implements b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f54368h = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f54369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f54370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private final byte[] f54371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f54372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f54373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f54374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a[] f54375g;

    public i(boolean z10, int i10) {
        this(z10, i10, 0);
    }

    @Override // androidx.media3.exoplayer.upstream.b
    public synchronized int a() {
        return this.f54373e * this.f54370b;
    }

    @Override // androidx.media3.exoplayer.upstream.b
    public synchronized void b(@q0 b.a aVar) {
        while (aVar != null) {
            a[] aVarArr = this.f54375g;
            int i10 = this.f54374f;
            this.f54374f = i10 + 1;
            aVarArr[i10] = aVar.a();
            this.f54373e--;
            aVar = aVar.next();
        }
    }

    @Override // androidx.media3.exoplayer.upstream.b
    public synchronized a c() {
        a aVar;
        try {
            int i10 = this.f54373e + 1;
            this.f54373e = i10;
            int i11 = this.f54374f;
            if (i11 > 0) {
                a[] aVarArr = this.f54375g;
                int i12 = i11 - 1;
                this.f54374f = i12;
                aVar = aVarArr[i12];
                aVar.getClass();
                this.f54375g[this.f54374f] = null;
            } else {
                a aVar2 = new a(new byte[this.f54370b], 0);
                a[] aVarArr2 = this.f54375g;
                if (i10 > aVarArr2.length) {
                    this.f54375g = (a[]) Arrays.copyOf(aVarArr2, aVarArr2.length * 2);
                }
                aVar = aVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVar;
    }

    @Override // androidx.media3.exoplayer.upstream.b
    public synchronized void d(a aVar) {
        a[] aVarArr = this.f54375g;
        int i10 = this.f54374f;
        this.f54374f = i10 + 1;
        aVarArr[i10] = aVar;
        this.f54373e--;
    }

    @Override // androidx.media3.exoplayer.upstream.b
    public int f() {
        return this.f54370b;
    }

    public synchronized void g() {
        if (this.f54369a) {
            h(0);
        }
    }

    public synchronized void h(int i10) {
        boolean z10 = i10 < this.f54372d;
        this.f54372d = i10;
        if (z10) {
            trim();
        }
    }

    @Override // androidx.media3.exoplayer.upstream.b
    public synchronized void trim() {
        try {
            int i10 = 0;
            int iMax = Math.max(0, r1.q(this.f54372d, this.f54370b) - this.f54373e);
            int i11 = this.f54374f;
            if (iMax >= i11) {
                return;
            }
            if (this.f54371c != null) {
                int i12 = i11 - 1;
                while (i10 <= i12) {
                    a aVar = this.f54375g[i10];
                    aVar.getClass();
                    if (aVar.f54102a == this.f54371c) {
                        i10++;
                    } else {
                        a aVar2 = this.f54375g[i12];
                        aVar2.getClass();
                        if (aVar2.f54102a != this.f54371c) {
                            i12--;
                        } else {
                            a[] aVarArr = this.f54375g;
                            aVarArr[i10] = aVar2;
                            aVarArr[i12] = aVar;
                            i12--;
                            i10++;
                        }
                    }
                }
                iMax = Math.max(iMax, i10);
                if (iMax >= this.f54374f) {
                    return;
                }
            }
            Arrays.fill(this.f54375g, iMax, this.f54374f, (Object) null);
            this.f54374f = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }

    public i(boolean z10, int i10, int i11) {
        j0.d(i10 > 0);
        j0.d(i11 >= 0);
        this.f54369a = z10;
        this.f54370b = i10;
        this.f54374f = i11;
        this.f54375g = new a[i11 + 100];
        if (i11 <= 0) {
            this.f54371c = null;
            return;
        }
        this.f54371c = new byte[i11 * i10];
        for (int i12 = 0; i12 < i11; i12++) {
            this.f54375g[i12] = new a(this.f54371c, i12 * i10);
        }
    }
}