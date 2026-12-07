package androidx.media3.extractor;

import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: VorbisBitArray.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f55283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f55284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f55285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f55286d;

    public c1(byte[] bArr) {
        this.f55283a = bArr;
        this.f55284b = bArr.length;
    }

    private void a() {
        int i10;
        int i11 = this.f55285c;
        com.google.common.base.j0.g0(i11 >= 0 && (i11 < (i10 = this.f55284b) || (i11 == i10 && this.f55286d == 0)));
    }

    public int b() {
        return ((this.f55284b - this.f55285c) * 8) - this.f55286d;
    }

    public int c() {
        return (this.f55285c * 8) + this.f55286d;
    }

    public boolean d() {
        boolean z10 = (((this.f55283a[this.f55285c] & 255) >> this.f55286d) & 1) == 1;
        h(1);
        return z10;
    }

    public int e(int i10) {
        int i11 = this.f55285c;
        int iMin = Math.min(i10, 8 - this.f55286d);
        int i12 = i11 + 1;
        int i13 = ((this.f55283a[i11] & 255) >> this.f55286d) & (255 >> (8 - iMin));
        while (iMin < i10) {
            i13 |= (this.f55283a[i12] & 255) << iMin;
            iMin += 8;
            i12++;
        }
        int i14 = i13 & ((-1) >>> (32 - i10));
        h(i10);
        return i14;
    }

    public void f() {
        this.f55285c = 0;
        this.f55286d = 0;
    }

    public void g(int i10) {
        int i11 = i10 / 8;
        this.f55285c = i11;
        this.f55286d = i10 - (i11 * 8);
        a();
    }

    public void h(int i10) {
        int i11 = i10 / 8;
        int i12 = this.f55285c + i11;
        this.f55285c = i12;
        int i13 = (i10 - (i11 * 8)) + this.f55286d;
        this.f55286d = i13;
        if (i13 > 7) {
            this.f55285c = i12 + 1;
            this.f55286d = i13 - 8;
        }
        a();
    }
}