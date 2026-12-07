package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.compose.foundation.text.u4;
import com.bumptech.glide.gifdecoder.a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: StandardGifDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements a {
    private static final String A = "f";
    private static final int B = 4096;
    private static final int C = -1;
    private static final int D = -1;
    private static final int E = 4;
    private static final int F = 255;

    @l
    private static final int G = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private int[] f74839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final int[] f74840g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a.InterfaceC0782a f74841h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ByteBuffer f74842i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f74843j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private d f74844k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private short[] f74845l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f74846m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f74847n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte[] f74848o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @l
    private int[] f74849p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f74850q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private c f74851r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Bitmap f74852s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f74853t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f74854u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f74855v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f74856w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f74857x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @q0
    private Boolean f74858y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @o0
    private Bitmap.Config f74859z;

    public f(@o0 a.InterfaceC0782a interfaceC0782a, c cVar, ByteBuffer byteBuffer) {
        this(interfaceC0782a, cVar, byteBuffer, 1);
    }

    @l
    private int p(int i10, int i11, int i12) {
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = i10; i18 < this.f74855v + i10; i18++) {
            byte[] bArr = this.f74848o;
            if (i18 >= bArr.length || i18 >= i11) {
                break;
            }
            int i19 = this.f74839f[bArr[i18] & 255];
            if (i19 != 0) {
                i13 += (i19 >> 24) & 255;
                i14 += (i19 >> 16) & 255;
                i15 += (i19 >> 8) & 255;
                i16 += i19 & 255;
                i17++;
            }
        }
        int i20 = i10 + i12;
        for (int i21 = i20; i21 < this.f74855v + i20; i21++) {
            byte[] bArr2 = this.f74848o;
            if (i21 >= bArr2.length || i21 >= i11) {
                break;
            }
            int i22 = this.f74839f[bArr2[i21] & 255];
            if (i22 != 0) {
                i13 += (i22 >> 24) & 255;
                i14 += (i22 >> 16) & 255;
                i15 += (i22 >> 8) & 255;
                i16 += i22 & 255;
                i17++;
            }
        }
        if (i17 == 0) {
            return 0;
        }
        return ((i13 / i17) << 24) | ((i14 / i17) << 16) | ((i15 / i17) << 8) | (i16 / i17);
    }

    private void q(b bVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int[] iArr = this.f74849p;
        int i14 = bVar.f74792d;
        int i15 = this.f74855v;
        int i16 = i14 / i15;
        int i17 = bVar.f74790b / i15;
        int i18 = bVar.f74791c / i15;
        int i19 = bVar.f74789a / i15;
        boolean z10 = this.f74850q == 0;
        int i20 = this.f74857x;
        int i21 = this.f74856w;
        byte[] bArr = this.f74848o;
        int[] iArr2 = this.f74839f;
        Boolean bool = this.f74858y;
        int i22 = 8;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1;
        while (i24 < i16) {
            int[] iArr3 = iArr;
            if (bVar.f74793e) {
                if (i23 >= i16) {
                    int i26 = i25 + 1;
                    i10 = i16;
                    if (i26 == 2) {
                        i25 = i26;
                        i23 = 4;
                    } else if (i26 == 3) {
                        i25 = i26;
                        i22 = 4;
                        i23 = 2;
                    } else if (i26 != 4) {
                        i25 = i26;
                    } else {
                        i25 = i26;
                        i23 = 1;
                        i22 = 2;
                    }
                } else {
                    i10 = i16;
                }
                i11 = i23 + i22;
            } else {
                i10 = i16;
                i11 = i23;
                i23 = i24;
            }
            int i27 = i23 + i17;
            boolean z11 = i15 == 1;
            if (i27 < i21) {
                int i28 = i27 * i20;
                int i29 = i28 + i19;
                i12 = i11;
                int i30 = i29 + i18;
                int i31 = i28 + i20;
                if (i31 < i30) {
                    i30 = i31;
                }
                i13 = i17;
                int i32 = i24 * i15 * bVar.f74791c;
                if (z11) {
                    while (i29 < i30) {
                        int i33 = iArr2[bArr[i32] & 255];
                        if (i33 != 0) {
                            iArr3[i29] = i33;
                        } else if (z10 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i32 += i15;
                        i29++;
                    }
                } else {
                    int iA = u4.a(i30, i29, i15, i32);
                    while (i29 < i30) {
                        int i34 = i30;
                        int iP = p(i32, iA, bVar.f74791c);
                        if (iP != 0) {
                            iArr3[i29] = iP;
                        } else if (z10 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i32 += i15;
                        i29++;
                        i30 = i34;
                    }
                }
            } else {
                i12 = i11;
                i13 = i17;
            }
            i24++;
            iArr = iArr3;
            i16 = i10;
            i23 = i12;
            i17 = i13;
        }
        if (this.f74858y == null) {
            this.f74858y = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    private void r(b bVar) {
        b bVar2 = bVar;
        int[] iArr = this.f74849p;
        int i10 = bVar2.f74792d;
        int i11 = bVar2.f74790b;
        int i12 = bVar2.f74791c;
        int i13 = bVar2.f74789a;
        boolean z10 = this.f74850q == 0;
        int i14 = this.f74857x;
        byte[] bArr = this.f74848o;
        int[] iArr2 = this.f74839f;
        int i15 = 0;
        byte b10 = -1;
        while (i15 < i10) {
            int i16 = (i15 + i11) * i14;
            int i17 = i16 + i13;
            int i18 = i17 + i12;
            int i19 = i16 + i14;
            if (i19 < i18) {
                i18 = i19;
            }
            int i20 = bVar2.f74791c * i15;
            int i21 = i17;
            while (i21 < i18) {
                byte b11 = bArr[i20];
                int[] iArr3 = iArr;
                int i22 = b11 & 255;
                if (i22 != b10) {
                    int i23 = iArr2[i22];
                    if (i23 != 0) {
                        iArr3[i21] = i23;
                    } else {
                        b10 = b11;
                    }
                }
                i20++;
                i21++;
                iArr = iArr3;
            }
            i15++;
            bVar2 = bVar;
        }
        Boolean bool = this.f74858y;
        this.f74858y = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f74858y == null && z10 && b10 != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [short] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    private void s(b bVar) {
        int i10;
        int i11;
        byte[] bArr;
        short s10;
        f fVar = this;
        if (bVar != null) {
            fVar.f74842i.position(bVar.f74798j);
        }
        if (bVar == null) {
            c cVar = fVar.f74851r;
            i10 = cVar.f74807f;
            i11 = cVar.f74808g;
        } else {
            i10 = bVar.f74791c;
            i11 = bVar.f74792d;
        }
        int i12 = i10 * i11;
        byte[] bArr2 = fVar.f74848o;
        if (bArr2 == null || bArr2.length < i12) {
            fVar.f74848o = fVar.f74841h.a(i12);
        }
        byte[] bArr3 = fVar.f74848o;
        if (fVar.f74845l == null) {
            fVar.f74845l = new short[4096];
        }
        short[] sArr = fVar.f74845l;
        if (fVar.f74846m == null) {
            fVar.f74846m = new byte[4096];
        }
        byte[] bArr4 = fVar.f74846m;
        if (fVar.f74847n == null) {
            fVar.f74847n = new byte[4097];
        }
        byte[] bArr5 = fVar.f74847n;
        int iW = fVar.w();
        int i13 = 1 << iW;
        int i14 = i13 + 1;
        int i15 = i13 + 2;
        int i16 = iW + 1;
        int i17 = (1 << i16) - 1;
        byte b10 = 0;
        for (int i18 = 0; i18 < i13; i18++) {
            sArr[i18] = 0;
            bArr4[i18] = (byte) i18;
        }
        byte[] bArr6 = fVar.f74843j;
        int i19 = i16;
        int i20 = i15;
        int i21 = i17;
        int i22 = 0;
        int iV = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = -1;
        while (true) {
            if (i22 >= i12) {
                break;
            }
            if (iV == 0) {
                iV = fVar.v();
                if (iV <= 0) {
                    fVar.f74854u = 3;
                    break;
                }
                i23 = b10;
            }
            i25 += (bArr6[i23] & 255) << i24;
            i23++;
            iV--;
            int i30 = i24 + 8;
            int i31 = i20;
            int i32 = i19;
            int i33 = i29;
            short[] sArr2 = sArr;
            int i34 = i27;
            while (true) {
                bArr = bArr4;
                if (i30 < i32) {
                    i20 = i31;
                    i27 = i34;
                    break;
                }
                int i35 = i25 & i21;
                i25 >>= i32;
                i30 -= i32;
                if (i35 == i13) {
                    i32 = i16;
                    i31 = i15;
                    i21 = i17;
                    bArr4 = bArr;
                    i33 = -1;
                } else {
                    if (i35 == i14) {
                        i27 = i34;
                        i20 = i31;
                        break;
                    }
                    byte[] bArr7 = bArr5;
                    if (i33 == -1) {
                        bArr3[i26] = bArr[i35];
                        i26++;
                        i22++;
                        i33 = i35;
                        i34 = i33;
                        bArr4 = bArr;
                        bArr5 = bArr7;
                    } else {
                        if (i35 >= i31) {
                            bArr7[i28] = (byte) i34;
                            i28++;
                            s10 = i33;
                        } else {
                            s10 = i35;
                        }
                        while (s10 >= i13) {
                            bArr7[i28] = bArr[s10];
                            i28++;
                            s10 = sArr2[s10];
                        }
                        int i36 = bArr[s10] & 255;
                        byte b11 = (byte) i36;
                        bArr3[i26] = b11;
                        while (true) {
                            i26++;
                            i22++;
                            if (i28 <= 0) {
                                break;
                            }
                            i28--;
                            bArr3[i26] = bArr7[i28];
                        }
                        if (i31 < 4096) {
                            sArr2[i31] = (short) i33;
                            bArr[i31] = b11;
                            i31++;
                            if ((i31 & i21) == 0 && i31 < 4096) {
                                i32++;
                                i21 += i31;
                            }
                        }
                        i33 = i35;
                        bArr4 = bArr;
                        bArr5 = bArr7;
                        i34 = i36;
                    }
                }
            }
            i24 = i30;
            sArr = sArr2;
            bArr4 = bArr;
            b10 = 0;
            i29 = i33;
            i19 = i32;
            fVar = this;
        }
        Arrays.fill(bArr3, i26, i12, b10);
    }

    @o0
    private d t() {
        if (this.f74844k == null) {
            this.f74844k = new d();
        }
        return this.f74844k;
    }

    private Bitmap u() {
        Boolean bool = this.f74858y;
        Bitmap bitmapB = this.f74841h.b(this.f74857x, this.f74856w, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f74859z);
        bitmapB.setHasAlpha(true);
        return bitmapB;
    }

    private int v() {
        int iW = w();
        if (iW <= 0) {
            return iW;
        }
        ByteBuffer byteBuffer = this.f74842i;
        byteBuffer.get(this.f74843j, 0, Math.min(iW, byteBuffer.remaining()));
        return iW;
    }

    private int w() {
        return this.f74842i.get() & 255;
    }

    private Bitmap x(b bVar, b bVar2) {
        int i10;
        int i11;
        Bitmap bitmap;
        int[] iArr = this.f74849p;
        int i12 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.f74852s;
            if (bitmap2 != null) {
                this.f74841h.c(bitmap2);
            }
            this.f74852s = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.f74795g == 3 && this.f74852s == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i11 = bVar2.f74795g) > 0) {
            if (i11 == 2) {
                if (!bVar.f74794f) {
                    c cVar = this.f74851r;
                    int i13 = cVar.f74813l;
                    if (bVar.f74799k == null || cVar.f74811j != bVar.f74796h) {
                        i12 = i13;
                    }
                }
                int i14 = bVar2.f74792d;
                int i15 = this.f74855v;
                int i16 = i14 / i15;
                int i17 = bVar2.f74790b / i15;
                int i18 = bVar2.f74791c / i15;
                int i19 = bVar2.f74789a / i15;
                int i20 = this.f74857x;
                int i21 = (i17 * i20) + i19;
                int i22 = (i16 * i20) + i21;
                while (i21 < i22) {
                    int i23 = i21 + i18;
                    for (int i24 = i21; i24 < i23; i24++) {
                        iArr[i24] = i12;
                    }
                    i21 += this.f74857x;
                }
            } else if (i11 == 3 && (bitmap = this.f74852s) != null) {
                int i25 = this.f74857x;
                bitmap.getPixels(iArr, 0, i25, 0, 0, i25, this.f74856w);
            }
        }
        s(bVar);
        if (bVar.f74793e || this.f74855v != 1) {
            q(bVar);
        } else {
            r(bVar);
        }
        if (this.f74853t && ((i10 = bVar.f74795g) == 0 || i10 == 1)) {
            if (this.f74852s == null) {
                this.f74852s = u();
            }
            Bitmap bitmap3 = this.f74852s;
            int i26 = this.f74857x;
            bitmap3.setPixels(iArr, 0, i26, 0, 0, i26, this.f74856w);
        }
        Bitmap bitmapU = u();
        int i27 = this.f74857x;
        bitmapU.setPixels(iArr, 0, i27, 0, 0, i27, this.f74856w);
        return bitmapU;
    }

    @Override // com.bumptech.glide.gifdecoder.a
    public int a(@q0 InputStream inputStream, int i10) {
        if (inputStream != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i10 > 0 ? i10 + 4096 : 16384);
                byte[] bArr = new byte[16384];
                while (true) {
                    int i11 = inputStream.read(bArr, 0, 16384);
                    if (i11 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i11);
                }
                byteArrayOutputStream.flush();
                read(byteArrayOutputStream.toByteArray());
            } catch (IOException unused) {
            }
        } else {
            this.f74854u = 2;
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused2) {
            }
        }
        return this.f74854u;
    }

    @Override // com.bumptech.glide.gifdecoder.a
    public void b(@o0 Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f74859z = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    @Override // com.bumptech.glide.gifdecoder.a
    @Deprecated
    public int c() {
        int i10 = this.f74851r.f74814m;
        if (i10 == -1) {
            return 1;
        }
        return i10;
    }

    @Override // com.bumptech.glide.gifdecoder.a
    public void clear() {
        this.f74851r = null;
        byte[] bArr = this.f74848o;
        if (bArr != null) {
            this.f74841h.e(bArr);
        }
        int[] iArr = this.f74849p;
        if (iArr != null) {
            this.f74841h.f(iArr);
        }
        Bitmap bitmap = this.f74852s;
        if (bitmap != null) {
            this.f74841h.c(bitmap);
        }
        this.f74852s = null;
        this.f74842i = null;
        this.f74858y = null;
        byte[] bArr2 = this.f74843j;
        if (bArr2 != null) {
            this.f74841h.e(bArr2);
        }
    }

    @Override // com.bumptech.glide.gifdecoder.a
    public synchronized void d(@o0 c cVar, @o0 byte[] bArr) {
        m(cVar, ByteBuffer.wrap(bArr));
    }

    @Override // com.bumptech.glide.gifdecoder.a
    public void e() {
        this.f74850q = -1;
    }

    @Override // com.bumptech.glide.gifdecoder.a
    public int f() {
        return this.f74850q;
    }

    @Override // com.bumptech.glide.gifdecoder.a
    public int g() {
        return (this.f74849p.length * 4) + this.f74842i.limit() + this.f74848o.length;
    }

    @Override // com.bumptech.glide.gifdecoder.a
    @o0
    public ByteBuffer getData() {
        return this.f74842i;
    }

    @Override // com.bumptech.glide.gifdecoder.a
    public int getHeight() {
        return this.f74851r.f74808g;
    }

    @Override // com.bumptech.glide.gifdecoder.a
    @q0
    public synchronized Bitmap getNextFrame() {
        try {
            if (this.f74851r.f74804c <= 0 || this.f74850q < 0) {
                if (Log.isLoggable(A, 3)) {
                    int i10 = this.f74851r.f74804c;
                }
                this.f74854u = 1;
            }
            int i11 = this.f74854u;
            if (i11 != 1 && i11 != 2) {
                this.f74854u = 0;
                if (this.f74843j == null) {
                    this.f74843j = this.f74841h.a(255);
                }
                b bVar = (b) this.f74851r.f74806e.get(this.f74850q);
                int i12 = this.f74850q - 1;
                b bVar2 = i12 >= 0 ? (b) this.f74851r.f74806e.get(i12) : null;
                int[] iArr = bVar.f74799k;
                if (iArr == null) {
                    iArr = this.f74851r.f74802a;
                }
                this.f74839f = iArr;
                if (iArr == null) {
                    Log.isLoggable(A, 3);
                    this.f74854u = 1;
                    return null;
                }
                if (bVar.f74794f) {
                    System.arraycopy(iArr, 0, this.f74840g, 0, iArr.length);
                    int[] iArr2 = this.f74840g;
                    this.f74839f = iArr2;
                    iArr2[bVar.f74796h] = 0;
                    if (bVar.f74795g == 2 && this.f74850q == 0) {
                        this.f74858y = Boolean.TRUE;
                    }
                }
                return x(bVar, bVar2);
            }
            Log.isLoggable(A, 3);
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.gifdecoder.a
    public int getStatus() {
        return this.f74854u;
    }

    @Override // com.bumptech.glide.gifdecoder.a
    public int getWidth() {
        return this.f74851r.f74807f;
    }

    @Override // com.bumptech.glide.gifdecoder.a
    public void h() {
        this.f74850q = (this.f74850q + 1) % this.f74851r.f74804c;
    }

    @Override // com.bumptech.glide.gifdecoder.a
    public int i() {
        return this.f74851r.f74804c;
    }

    @Override // com.bumptech.glide.gifdecoder.a
    public int j(int i10) {
        if (i10 < 0) {
            return -1;
        }
        c cVar = this.f74851r;
        if (i10 < cVar.f74804c) {
            return ((b) cVar.f74806e.get(i10)).f74797i;
        }
        return -1;
    }

    @Override // com.bumptech.glide.gifdecoder.a
    public int k() {
        int i10 = this.f74851r.f74814m;
        if (i10 == -1) {
            return 1;
        }
        if (i10 == 0) {
            return 0;
        }
        return i10 + 1;
    }

    @Override // com.bumptech.glide.gifdecoder.a
    public int l() {
        int i10;
        if (this.f74851r.f74804c <= 0 || (i10 = this.f74850q) < 0) {
            return 0;
        }
        return j(i10);
    }

    @Override // com.bumptech.glide.gifdecoder.a
    public synchronized void m(@o0 c cVar, @o0 ByteBuffer byteBuffer) {
        n(cVar, byteBuffer, 1);
    }

    @Override // com.bumptech.glide.gifdecoder.a
    public synchronized void n(@o0 c cVar, @o0 ByteBuffer byteBuffer, int i10) {
        try {
            if (i10 <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
            }
            int iHighestOneBit = Integer.highestOneBit(i10);
            this.f74854u = 0;
            this.f74851r = cVar;
            this.f74850q = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f74842i = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f74842i.order(ByteOrder.LITTLE_ENDIAN);
            this.f74853t = false;
            Iterator it = cVar.f74806e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((b) it.next()).f74795g == 3) {
                    this.f74853t = true;
                    break;
                }
            }
            this.f74855v = iHighestOneBit;
            int i11 = cVar.f74807f;
            this.f74857x = i11 / iHighestOneBit;
            int i12 = cVar.f74808g;
            this.f74856w = i12 / iHighestOneBit;
            this.f74848o = this.f74841h.a(i11 * i12);
            this.f74849p = this.f74841h.d(this.f74857x * this.f74856w);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.gifdecoder.a
    public int o() {
        return this.f74851r.f74814m;
    }

    @Override // com.bumptech.glide.gifdecoder.a
    public synchronized int read(@q0 byte[] bArr) {
        try {
            c cVarD = t().r(bArr).d();
            this.f74851r = cVarD;
            if (bArr != null) {
                d(cVarD, bArr);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f74854u;
    }

    public f(@o0 a.InterfaceC0782a interfaceC0782a, c cVar, ByteBuffer byteBuffer, int i10) {
        this(interfaceC0782a);
        n(cVar, byteBuffer, i10);
    }

    public f(@o0 a.InterfaceC0782a interfaceC0782a) {
        this.f74840g = new int[256];
        this.f74859z = Bitmap.Config.ARGB_8888;
        this.f74841h = interfaceC0782a;
        this.f74851r = new c();
    }
}