package androidx.media3.container;

import androidx.media3.common.util.h1;
import com.google.common.base.j0;

/* JADX INFO: compiled from: ParsableNalUnitBitArray.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f49745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f49746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f49747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f49748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f49749e;

    public k(byte[] bArr, int i10, int i11) {
        j(bArr, i10, i11);
    }

    private void a() {
        int i10;
        int i11 = this.f49748d;
        j0.g0(i11 >= 0 && (i11 < (i10 = this.f49746b) || (i11 == i10 && this.f49749e == 0)));
    }

    private int g() {
        int i10 = 0;
        while (!e()) {
            i10++;
        }
        return ((1 << i10) - 1) + (i10 > 0 ? f(i10) : 0);
    }

    private boolean k(int i10) {
        int i11 = i10 - 2;
        if (this.f49747c > i11 || i10 >= this.f49746b) {
            return false;
        }
        byte[] bArr = this.f49745a;
        return bArr[i10] == 3 && bArr[i11] == 0 && bArr[i10 - 1] == 0;
    }

    public void b() {
        int i10 = this.f49749e;
        if (i10 > 0) {
            m(8 - i10);
        }
    }

    public boolean c(int i10) {
        int i11 = this.f49748d;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        int i14 = (this.f49749e + i10) - (i12 * 8);
        if (i14 > 7) {
            i13++;
            i14 -= 8;
        }
        while (true) {
            i11++;
            if (i11 > i13 || i13 > this.f49746b) {
                break;
            }
            if (k(i11)) {
                i13++;
                i11 += 2;
            }
        }
        int i15 = this.f49746b;
        if (i13 >= i15) {
            return i13 == i15 && i14 == 0;
        }
        return true;
    }

    public boolean d() {
        int i10 = this.f49748d;
        int i11 = this.f49749e;
        int i12 = 0;
        while (this.f49748d < this.f49746b && !e()) {
            i12++;
        }
        boolean z10 = this.f49748d == this.f49746b;
        this.f49748d = i10;
        this.f49749e = i11;
        return !z10 && c((i12 * 2) + 1);
    }

    public boolean e() {
        boolean z10 = (this.f49745a[this.f49748d] & (128 >> this.f49749e)) != 0;
        l();
        return z10;
    }

    public int f(int i10) {
        int i11;
        this.f49749e += i10;
        int i12 = 0;
        while (true) {
            i11 = this.f49749e;
            if (i11 <= 8) {
                break;
            }
            int i13 = i11 - 8;
            this.f49749e = i13;
            byte[] bArr = this.f49745a;
            int i14 = this.f49748d;
            i12 |= (bArr[i14] & 255) << i13;
            if (!k(i14 + 1)) {
                i = 1;
            }
            this.f49748d = i14 + i;
        }
        byte[] bArr2 = this.f49745a;
        int i15 = this.f49748d;
        int i16 = ((-1) >>> (32 - i10)) & (i12 | ((bArr2[i15] & 255) >> (8 - i11)));
        if (i11 == 8) {
            this.f49749e = 0;
            this.f49748d = i15 + (k(i15 + 1) ? 2 : 1);
        }
        a();
        return i16;
    }

    public int h() {
        int iG = g();
        return ((iG + 1) / 2) * (iG % 2 == 0 ? -1 : 1);
    }

    public int i() {
        return g();
    }

    public void j(byte[] bArr, int i10, int i11) {
        this.f49745a = bArr;
        this.f49747c = i10;
        this.f49748d = i10;
        this.f49746b = i11;
        this.f49749e = 0;
        a();
    }

    public void l() {
        int i10 = this.f49749e + 1;
        this.f49749e = i10;
        if (i10 == 8) {
            this.f49749e = 0;
            int i11 = this.f49748d;
            this.f49748d = i11 + (k(i11 + 1) ? 2 : 1);
        }
        a();
    }

    public void m(int i10) {
        int i11 = this.f49748d;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        this.f49748d = i13;
        int i14 = (i10 - (i12 * 8)) + this.f49749e;
        this.f49749e = i14;
        if (i14 > 7) {
            this.f49748d = i13 + 1;
            this.f49749e = i14 - 8;
        }
        while (true) {
            i11++;
            if (i11 > this.f49748d) {
                a();
                return;
            } else if (k(i11)) {
                this.f49748d++;
                i11 += 2;
            }
        }
    }
}