package com.bumptech.glide.gifdecoder;

import android.util.Log;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: GifHeaderParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f74815e = "GifHeaderParser";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f74816f = 255;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f74817g = 44;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f74818h = 33;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f74819i = 59;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f74820j = 249;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f74821k = 255;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f74822l = 254;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f74823m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f74824n = 28;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f74825o = 2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f74826p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f74827q = 128;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f74828r = 64;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f74829s = 7;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f74830t = 128;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f74831u = 7;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final int f74832v = 2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final int f74833w = 10;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f74834x = 256;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f74836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f74837c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f74835a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f74838d = 0;

    private boolean b() {
        return this.f74837c.f74803b != 0;
    }

    private int e() {
        try {
            return this.f74836b.get() & 255;
        } catch (Exception unused) {
            this.f74837c.f74803b = 1;
            return 0;
        }
    }

    private void f() {
        this.f74837c.f74805d.f74789a = this.f74836b.getShort();
        this.f74837c.f74805d.f74790b = this.f74836b.getShort();
        this.f74837c.f74805d.f74791c = this.f74836b.getShort();
        this.f74837c.f74805d.f74792d = this.f74836b.getShort();
        int iE = e();
        boolean z10 = (iE & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iE & 7) + 1);
        b bVar = this.f74837c.f74805d;
        bVar.f74793e = (iE & 64) != 0;
        if (z10) {
            bVar.f74799k = h(iPow);
        } else {
            bVar.f74799k = null;
        }
        this.f74837c.f74805d.f74798j = this.f74836b.position();
        t();
        if (b()) {
            return;
        }
        c cVar = this.f74837c;
        cVar.f74804c++;
        cVar.f74806e.add(cVar.f74805d);
    }

    private void g() {
        int iE = e();
        this.f74838d = iE;
        if (iE <= 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            try {
                int i11 = this.f74838d;
                if (i10 >= i11) {
                    return;
                }
                int i12 = i11 - i10;
                this.f74836b.get(this.f74835a, i10, i12);
                i10 += i12;
            } catch (Exception unused) {
                Log.isLoggable("GifHeaderParser", 3);
                this.f74837c.f74803b = 1;
                return;
            }
        }
    }

    @q0
    private int[] h(int i10) {
        byte[] bArr = new byte[i10 * 3];
        int[] iArr = null;
        try {
            this.f74836b.get(bArr);
            iArr = new int[256];
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = bArr[i12] & 255;
                int i14 = i12 + 2;
                int i15 = bArr[i12 + 1] & 255;
                i12 += 3;
                int i16 = i11 + 1;
                iArr[i11] = (i15 << 8) | (i13 << 16) | (-16777216) | (bArr[i14] & 255);
                i11 = i16;
            }
            return iArr;
        } catch (BufferUnderflowException unused) {
            Log.isLoggable("GifHeaderParser", 3);
            this.f74837c.f74803b = 1;
            return iArr;
        }
    }

    private void i() {
        j(Integer.MAX_VALUE);
    }

    private void j(int i10) {
        boolean z10 = false;
        while (!z10 && !b() && this.f74837c.f74804c <= i10) {
            int iE = e();
            if (iE == 33) {
                int iE2 = e();
                if (iE2 == 1) {
                    s();
                } else if (iE2 == f74820j) {
                    this.f74837c.f74805d = new b();
                    k();
                } else if (iE2 == f74822l) {
                    s();
                } else if (iE2 != 255) {
                    s();
                } else {
                    g();
                    StringBuilder sb2 = new StringBuilder();
                    for (int i11 = 0; i11 < 11; i11++) {
                        sb2.append((char) this.f74835a[i11]);
                    }
                    if (sb2.toString().equals("NETSCAPE2.0")) {
                        n();
                    } else {
                        s();
                    }
                }
            } else if (iE == 44) {
                c cVar = this.f74837c;
                if (cVar.f74805d == null) {
                    cVar.f74805d = new b();
                }
                f();
            } else if (iE != 59) {
                this.f74837c.f74803b = 1;
            } else {
                z10 = true;
            }
        }
    }

    private void k() {
        e();
        int iE = e();
        b bVar = this.f74837c.f74805d;
        int i10 = (iE & 28) >> 2;
        bVar.f74795g = i10;
        if (i10 == 0) {
            bVar.f74795g = 1;
        }
        bVar.f74794f = (iE & 1) != 0;
        short s10 = this.f74836b.getShort();
        if (s10 < 2) {
            s10 = 10;
        }
        b bVar2 = this.f74837c.f74805d;
        bVar2.f74797i = s10 * 10;
        bVar2.f74796h = e();
        e();
    }

    private void l() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 6; i10++) {
            sb2.append((char) e());
        }
        if (!sb2.toString().startsWith("GIF")) {
            this.f74837c.f74803b = 1;
            return;
        }
        m();
        if (!this.f74837c.f74809h || b()) {
            return;
        }
        c cVar = this.f74837c;
        cVar.f74802a = h(cVar.f74810i);
        c cVar2 = this.f74837c;
        cVar2.f74813l = cVar2.f74802a[cVar2.f74811j];
    }

    private void m() {
        this.f74837c.f74807f = this.f74836b.getShort();
        this.f74837c.f74808g = this.f74836b.getShort();
        int iE = e();
        c cVar = this.f74837c;
        cVar.f74809h = (iE & 128) != 0;
        cVar.f74810i = (int) Math.pow(2.0d, (iE & 7) + 1);
        this.f74837c.f74811j = e();
        this.f74837c.f74812k = e();
    }

    private void n() {
        do {
            g();
            byte[] bArr = this.f74835a;
            if (bArr[0] == 1) {
                this.f74837c.f74814m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f74838d <= 0) {
                return;
            }
        } while (!b());
    }

    private int o() {
        return this.f74836b.getShort();
    }

    private void p() {
        this.f74836b = null;
        Arrays.fill(this.f74835a, (byte) 0);
        this.f74837c = new c();
        this.f74838d = 0;
    }

    private void s() {
        int iE;
        do {
            iE = e();
            this.f74836b.position(Math.min(this.f74836b.position() + iE, this.f74836b.limit()));
        } while (iE > 0);
    }

    private void t() {
        e();
        s();
    }

    public void a() {
        this.f74836b = null;
        this.f74837c = null;
    }

    public boolean c() {
        l();
        if (!b()) {
            j(2);
        }
        return this.f74837c.f74804c > 1;
    }

    @o0
    public c d() {
        if (this.f74836b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (b()) {
            return this.f74837c;
        }
        l();
        if (!b()) {
            i();
            c cVar = this.f74837c;
            if (cVar.f74804c < 0) {
                cVar.f74803b = 1;
            }
        }
        return this.f74837c;
    }

    public d q(@o0 ByteBuffer byteBuffer) {
        p();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f74836b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f74836b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    public d r(@q0 byte[] bArr) {
        if (bArr != null) {
            q(ByteBuffer.wrap(bArr));
            return this;
        }
        this.f74836b = null;
        this.f74837c.f74803b = 2;
        return this;
    }
}