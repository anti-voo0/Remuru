package org.objectweb.asm;

/* JADX INFO: compiled from: Frame.java */
/* JADX INFO: loaded from: classes7.dex */
class o {
    private static final int A = 9;
    private static final int B = 10;
    private static final int C = 11;
    private static final int D = 12;
    private static final int E = 6;
    private static final int F = 4;
    private static final int G = 2;
    private static final int H = 20;
    private static final int I = 26;
    private static final int J = 22;
    private static final int K = 20;
    private static final int L = -67108864;
    private static final int M = 62914560;
    private static final int N = 1048575;
    private static final int O = 67108864;
    private static final int P = -67108864;
    private static final int Q = 4194304;
    private static final int R = 8388608;
    private static final int S = 12582912;
    private static final int T = 16777216;
    private static final int U = 20971520;
    private static final int V = 1048576;
    private static final int W = 4194304;
    private static final int X = 4194313;
    private static final int Y = 4194314;
    private static final int Z = 4194315;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final int f117503a0 = 4194316;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final int f117504b0 = 4194305;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final int f117505c0 = 4194306;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final int f117506d0 = 4194308;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final int f117507e0 = 4194307;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final int f117508f0 = 4194309;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final int f117509g0 = 4194310;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f117510j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f117511k = 64;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f117512l = 128;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f117513m = 247;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f117514n = 248;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f117515o = 251;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final int f117516p = 252;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final int f117517q = 255;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final int f117518r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final int f117519s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final int f117520t = 2;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final int f117521u = 3;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final int f117522v = 4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final int f117523w = 5;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final int f117524x = 6;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final int f117525y = 7;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final int f117526z = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    r f117527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f117528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f117529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f117530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f117531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private short f117532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private short f117533g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f117534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f117535i;

    o(r rVar) {
        this.f117527a = rVar;
    }

    private void b(int i10) {
        if (this.f117535i == null) {
            this.f117535i = new int[2];
        }
        int length = this.f117535i.length;
        int i11 = this.f117534h;
        if (i11 >= length) {
            int[] iArr = new int[Math.max(i11 + 1, length * 2)];
            System.arraycopy(this.f117535i, 0, iArr, 0, length);
            this.f117535i = iArr;
        }
        int[] iArr2 = this.f117535i;
        int i12 = this.f117534h;
        this.f117534h = i12 + 1;
        iArr2[i12] = i10;
    }

    static int e(a0 a0Var, Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() | 4194304 : obj instanceof String ? f(a0Var, b0.t((String) obj).j(), 0) : a0Var.K("", ((r) obj).f117563e) | S;
    }

    private static int f(a0 a0Var, String str, int i10) {
        int I2;
        char cCharAt = str.charAt(i10);
        if (cCharAt == 'F') {
            return f117505c0;
        }
        if (cCharAt == 'L') {
            return a0Var.I(androidx.core.content.g.a(str, 1, i10 + 1)) | 8388608;
        }
        if (cCharAt != 'S') {
            if (cCharAt == 'V') {
                return 0;
            }
            if (cCharAt != 'I') {
                if (cCharAt == 'J') {
                    return f117506d0;
                }
                if (cCharAt != 'Z') {
                    if (cCharAt == '[') {
                        int i11 = i10 + 1;
                        while (str.charAt(i11) == '[') {
                            i11++;
                        }
                        char cCharAt2 = str.charAt(i11);
                        if (cCharAt2 == 'F') {
                            I2 = f117505c0;
                        } else if (cCharAt2 == 'L') {
                            I2 = a0Var.I(androidx.core.content.g.a(str, 1, i11 + 1)) | 8388608;
                        } else if (cCharAt2 == 'S') {
                            I2 = f117503a0;
                        } else if (cCharAt2 == 'Z') {
                            I2 = X;
                        } else if (cCharAt2 == 'I') {
                            I2 = f117504b0;
                        } else if (cCharAt2 != 'J') {
                            switch (cCharAt2) {
                                case 'B':
                                    I2 = Y;
                                    break;
                                case 'C':
                                    I2 = Z;
                                    break;
                                case 'D':
                                    I2 = f117507e0;
                                    break;
                                default:
                                    throw new IllegalArgumentException();
                            }
                        } else {
                            I2 = f117506d0;
                        }
                        return ((i11 - i10) << 26) | I2;
                    }
                    switch (cCharAt) {
                        case 'B':
                        case 'C':
                            break;
                        case 'D':
                            return f117507e0;
                        default:
                            throw new IllegalArgumentException();
                    }
                }
            }
        }
        return f117504b0;
    }

    static int g(a0 a0Var, String str) {
        return a0Var.I(str) | 8388608;
    }

    private int h(int i10, int i11) {
        int i12 = (-67108864) & i10;
        int i13 = M & i10;
        if (i13 == 16777216) {
            int i14 = i12 + this.f117528b[i10 & N];
            if ((i10 & 1048576) == 0 || !(i14 == f117506d0 || i14 == f117507e0)) {
                return i14;
            }
            return 4194304;
        }
        if (i13 != U) {
            return i10;
        }
        int i15 = i12 + this.f117529c[i11 - (i10 & N)];
        if ((i10 & 1048576) == 0 || !(i15 == f117506d0 || i15 == f117507e0)) {
            return i15;
        }
        return 4194304;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051 A[LOOP:0: B:7:0x000d->B:23:0x0051, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0037 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int i(a0 a0Var, int i10) {
        int i11;
        if (i10 == f117509g0 || ((-4194304) & i10) == S) {
            for (int i12 = 0; i12 < this.f117534h; i12++) {
                int i13 = this.f117535i[i12];
                int i14 = (-67108864) & i13;
                int i15 = M & i13;
                int i16 = i13 & N;
                if (i15 == 16777216) {
                    i11 = this.f117528b[i16];
                } else {
                    if (i15 == U) {
                        int[] iArr = this.f117529c;
                        i11 = iArr[iArr.length - i16];
                    }
                    if (i10 != i13) {
                        return (i10 == f117509g0 ? a0Var.I(a0Var.O()) : a0Var.I(a0Var.T(i10 & N).f117801e)) | 8388608;
                    }
                }
                i13 = i11 + i14;
                if (i10 != i13) {
                }
            }
        }
        return i10;
    }

    private int k(int i10) {
        int[] iArr = this.f117530d;
        if (iArr == null || i10 >= iArr.length) {
            return i10 | 16777216;
        }
        int i11 = iArr[i10];
        if (i11 != 0) {
            return i11;
        }
        int i12 = 16777216 | i10;
        iArr[i10] = i12;
        return i12;
    }

    private static boolean l(a0 a0Var, int i10, int[] iArr, int i11) {
        int iMin;
        int I2;
        int i12 = iArr[i11];
        if (i12 == i10) {
            return false;
        }
        if ((67108863 & i10) == f117508f0) {
            if (i12 == f117508f0) {
                return false;
            }
            i10 = f117508f0;
        }
        if (i12 == 0) {
            iArr[i11] = i10;
            return true;
        }
        int i13 = i12 & (-67108864);
        int iH = 4194304;
        if (i13 != 0 || (i12 & M) == 8388608) {
            if (i10 == f117508f0) {
                return false;
            }
            if ((i10 & (-4194304)) != ((-4194304) & i12)) {
                int i14 = i10 & (-67108864);
                if (i14 != 0 || (i10 & M) == 8388608) {
                    if (i14 != 0 && (i10 & M) != 8388608) {
                        i14 -= 67108864;
                    }
                    if (i13 != 0 && (i12 & M) != 8388608) {
                        i13 -= 67108864;
                    }
                    iMin = Math.min(i14, i13) | 8388608;
                    I2 = a0Var.I("java/lang/Object");
                    iH = iMin | I2;
                }
            } else if ((i12 & M) == 8388608) {
                iH = (i10 & (-67108864)) | 8388608 | a0Var.H(i10 & N, N & i12);
            } else {
                iMin = ((i10 & (-67108864)) - 67108864) | 8388608;
                I2 = a0Var.I("java/lang/Object");
                iH = iMin | I2;
            }
        } else if (i12 == f117508f0) {
            if ((i10 & (-67108864)) == 0 && (i10 & M) != 8388608) {
                i10 = 4194304;
            }
            iH = i10;
        }
        if (iH == i12) {
            return false;
        }
        iArr[i11] = iH;
        return true;
    }

    private int n() {
        short s10 = this.f117533g;
        if (s10 <= 0) {
            short s11 = (short) (this.f117532f - 1);
            this.f117532f = s11;
            return (-s11) | U;
        }
        int[] iArr = this.f117531e;
        short s12 = (short) (s10 - 1);
        this.f117533g = s12;
        return iArr[s12];
    }

    private void o(int i10) {
        short s10 = this.f117533g;
        if (s10 >= i10) {
            this.f117533g = (short) (s10 - i10);
        } else {
            this.f117532f = (short) (this.f117532f - (i10 - s10));
            this.f117533g = (short) 0;
        }
    }

    private void p(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt == '(') {
            o((b0.g(str) >> 2) - 1);
        } else if (cCharAt == 'J' || cCharAt == 'D') {
            o(2);
        } else {
            o(1);
        }
    }

    private void q(int i10) {
        if (this.f117531e == null) {
            this.f117531e = new int[10];
        }
        int length = this.f117531e.length;
        short s10 = this.f117533g;
        if (s10 >= length) {
            int[] iArr = new int[Math.max(s10 + 1, length * 2)];
            System.arraycopy(this.f117531e, 0, iArr, 0, length);
            this.f117531e = iArr;
        }
        int[] iArr2 = this.f117531e;
        short s11 = this.f117533g;
        short s12 = (short) (s11 + 1);
        this.f117533g = s12;
        iArr2[s11] = i10;
        short s13 = (short) (this.f117532f + s12);
        r rVar = this.f117527a;
        if (s13 > rVar.f117567i) {
            rVar.f117567i = s13;
        }
    }

    private void r(a0 a0Var, String str) {
        int iF = f(a0Var, str, str.charAt(0) == '(' ? b0.y(str) : 0);
        if (iF != 0) {
            q(iF);
            if (iF == f117506d0 || iF == f117507e0) {
                q(4194304);
            }
        }
    }

    static void s(a0 a0Var, int i10, d dVar) {
        int i11 = ((-67108864) & i10) >> 26;
        if (i11 == 0) {
            int i12 = i10 & N;
            int i13 = i10 & M;
            if (i13 == 4194304) {
                dVar.g(i12);
                return;
            } else if (i13 == 8388608) {
                dVar.g(7).k(a0Var.e(a0Var.T(i12).f117801e).f117797a);
                return;
            } else {
                if (i13 != S) {
                    throw new AssertionError();
                }
                dVar.g(8).k((int) a0Var.T(i12).f117802f);
                return;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int i14 = i11 - 1;
            if (i11 <= 0) {
                break;
            }
            sb2.append('[');
            i11 = i14;
        }
        if ((i10 & M) == 8388608) {
            sb2.append('L');
            sb2.append(a0Var.T(i10 & N).f117801e);
            sb2.append(';');
        } else {
            int i15 = i10 & N;
            if (i15 == 1) {
                sb2.append('I');
            } else if (i15 == 2) {
                sb2.append('F');
            } else if (i15 == 3) {
                sb2.append('D');
            } else if (i15 != 4) {
                switch (i15) {
                    case 9:
                        sb2.append('Z');
                        break;
                    case 10:
                        sb2.append('B');
                        break;
                    case 11:
                        sb2.append('C');
                        break;
                    case 12:
                        sb2.append('S');
                        break;
                    default:
                        throw new AssertionError();
                }
            } else {
                sb2.append('J');
            }
        }
        dVar.g(7).k(a0Var.e(sb2.toString()).f117797a);
    }

    private void v(int i10, int i11) {
        if (this.f117530d == null) {
            this.f117530d = new int[10];
        }
        int length = this.f117530d.length;
        if (i10 >= length) {
            int[] iArr = new int[Math.max(i10 + 1, length * 2)];
            System.arraycopy(this.f117530d, 0, iArr, 0, length);
            this.f117530d = iArr;
        }
        this.f117530d[i10] = i11;
    }

    final void a(t tVar) {
        int[] iArr = this.f117528b;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int i14 = 2;
            if (i11 >= iArr.length) {
                break;
            }
            int i15 = iArr[i11];
            if (i15 != f117506d0 && i15 != f117507e0) {
                i14 = 1;
            }
            i11 += i14;
            if (i15 == 4194304) {
                i13++;
            } else {
                i12 += i13 + 1;
                i13 = 0;
            }
        }
        int[] iArr2 = this.f117529c;
        int i16 = 0;
        int i17 = 0;
        while (i16 < iArr2.length) {
            int i18 = iArr2[i16];
            i16 += (i18 == f117506d0 || i18 == f117507e0) ? 2 : 1;
            i17++;
        }
        tVar.W(this.f117527a.f117563e, i12, i17);
        int i19 = 3;
        int i20 = 0;
        while (true) {
            int i21 = i12 - 1;
            if (i12 <= 0) {
                break;
            }
            int i22 = iArr[i20];
            i20 += (i22 == f117506d0 || i22 == f117507e0) ? 2 : 1;
            tVar.U(i19, i22);
            i12 = i21;
            i19++;
        }
        while (true) {
            int i23 = i17 - 1;
            if (i17 <= 0) {
                tVar.V();
                return;
            }
            int i24 = iArr2[i10];
            i10 += (i24 == f117506d0 || i24 == f117507e0) ? 2 : 1;
            tVar.U(i19, i24);
            i19++;
            i17 = i23;
        }
    }

    final void c(o oVar) {
        this.f117528b = oVar.f117528b;
        this.f117529c = oVar.f117529c;
        this.f117532f = (short) 0;
        this.f117530d = oVar.f117530d;
        this.f117531e = oVar.f117531e;
        this.f117533g = oVar.f117533g;
        this.f117534h = oVar.f117534h;
        this.f117535i = oVar.f117535i;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0316  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void d(int i10, int i11, z zVar, a0 a0Var) {
        switch (i10) {
            case 0:
                return;
            case 1:
                q(f117508f0);
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 16:
            case 17:
                q(f117504b0);
                return;
            case 9:
            case 10:
                q(f117506d0);
                q(4194304);
                return;
            case 11:
            case 12:
            case 13:
                q(f117505c0);
                return;
            case 14:
            case 15:
                q(f117507e0);
                q(4194304);
                return;
            case 18:
                int i12 = zVar.f117798b;
                switch (i12) {
                    case 3:
                        q(f117504b0);
                        return;
                    case 4:
                        q(f117505c0);
                        return;
                    case 5:
                        q(f117506d0);
                        q(4194304);
                        return;
                    case 6:
                        q(f117507e0);
                        q(4194304);
                        return;
                    case 7:
                        q(a0Var.I("java/lang/Class") | 8388608);
                        return;
                    case 8:
                        q(a0Var.I("java/lang/String") | 8388608);
                        return;
                    default:
                        switch (i12) {
                            case 15:
                                q(a0Var.I("java/lang/invoke/MethodHandle") | 8388608);
                                return;
                            case 16:
                                q(a0Var.I("java/lang/invoke/MethodType") | 8388608);
                                return;
                            case 17:
                                r(a0Var, zVar.f117801e);
                                return;
                            default:
                                throw new AssertionError();
                        }
                }
            default:
                switch (i10) {
                    case 21:
                        break;
                    case 22:
                        break;
                    case 23:
                        break;
                    case 24:
                        break;
                    case 25:
                        q(k(i11));
                        return;
                    default:
                        switch (i10) {
                            case 46:
                            case 51:
                            case 52:
                            case 53:
                                o(2);
                                q(f117504b0);
                                return;
                            case 47:
                                o(2);
                                q(f117506d0);
                                q(4194304);
                                return;
                            case 48:
                                o(2);
                                q(f117505c0);
                                return;
                            case 49:
                                o(2);
                                q(f117507e0);
                                q(4194304);
                                return;
                            case 50:
                                o(1);
                                int iN = n();
                                if (iN != f117508f0) {
                                    iN -= 67108864;
                                }
                                q(iN);
                                return;
                            case 54:
                            case 56:
                            case 58:
                                v(i11, n());
                                if (i11 > 0) {
                                    int i13 = i11 - 1;
                                    int iK = k(i13);
                                    if (iK == f117506d0 || iK == f117507e0) {
                                        v(i13, 4194304);
                                        return;
                                    }
                                    int i14 = iK & M;
                                    if (i14 == 16777216 || i14 == U) {
                                        v(i13, iK | 1048576);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 55:
                            case 57:
                                o(1);
                                v(i11, n());
                                v(i11 + 1, 4194304);
                                if (i11 > 0) {
                                    int i15 = i11 - 1;
                                    int iK2 = k(i15);
                                    if (iK2 == f117506d0 || iK2 == f117507e0) {
                                        v(i15, 4194304);
                                        return;
                                    }
                                    int i16 = iK2 & M;
                                    if (i16 == 16777216 || i16 == U) {
                                        v(i15, iK2 | 1048576);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                switch (i10) {
                                    case w.f117724r1 /* 79 */:
                                    case w.f117734t1 /* 81 */:
                                    case w.f117744v1 /* 83 */:
                                    case w.f117749w1 /* 84 */:
                                    case w.f117754x1 /* 85 */:
                                    case w.f117759y1 /* 86 */:
                                        o(3);
                                        return;
                                    case 80:
                                    case w.f117739u1 /* 82 */:
                                        o(4);
                                        return;
                                    case w.f117764z1 /* 87 */:
                                    case 153:
                                    case w.O2 /* 154 */:
                                    case w.P2 /* 155 */:
                                    case w.Q2 /* 156 */:
                                    case w.R2 /* 157 */:
                                    case w.S2 /* 158 */:
                                    case w.f117661e3 /* 170 */:
                                    case w.f117666f3 /* 171 */:
                                    case 172:
                                    case w.f117681i3 /* 174 */:
                                    case 176:
                                    case w.f117766z3 /* 191 */:
                                    case w.C3 /* 194 */:
                                    case w.D3 /* 195 */:
                                        break;
                                    case 88:
                                    case w.T2 /* 159 */:
                                    case 160:
                                    case w.V2 /* 161 */:
                                    case w.W2 /* 162 */:
                                    case w.X2 /* 163 */:
                                    case w.Y2 /* 164 */:
                                    case w.Z2 /* 165 */:
                                    case w.f117641a3 /* 166 */:
                                    case w.f117676h3 /* 173 */:
                                    case w.f117686j3 /* 175 */:
                                        o(2);
                                        return;
                                    case 89:
                                        int iN2 = n();
                                        q(iN2);
                                        q(iN2);
                                        return;
                                    case 90:
                                        int iN3 = n();
                                        int iN4 = n();
                                        q(iN3);
                                        q(iN4);
                                        q(iN3);
                                        return;
                                    case w.D1 /* 91 */:
                                        int iN5 = n();
                                        int iN6 = n();
                                        int iN7 = n();
                                        q(iN5);
                                        q(iN7);
                                        q(iN6);
                                        q(iN5);
                                        return;
                                    case w.E1 /* 92 */:
                                        int iN8 = n();
                                        int iN9 = n();
                                        q(iN9);
                                        q(iN8);
                                        q(iN9);
                                        q(iN8);
                                        return;
                                    case w.F1 /* 93 */:
                                        int iN10 = n();
                                        int iN11 = n();
                                        int iN12 = n();
                                        q(iN11);
                                        q(iN10);
                                        q(iN12);
                                        q(iN11);
                                        q(iN10);
                                        return;
                                    case w.G1 /* 94 */:
                                        int iN13 = n();
                                        int iN14 = n();
                                        int iN15 = n();
                                        int iN16 = n();
                                        q(iN14);
                                        q(iN13);
                                        q(iN16);
                                        q(iN15);
                                        q(iN14);
                                        q(iN13);
                                        return;
                                    case w.H1 /* 95 */:
                                        int iN17 = n();
                                        int iN18 = n();
                                        q(iN17);
                                        q(iN18);
                                        return;
                                    case 96:
                                    case 100:
                                    case 104:
                                    case 108:
                                    case w.Y1 /* 112 */:
                                    case 120:
                                    case 122:
                                    case w.f117690k2 /* 124 */:
                                    case 126:
                                    case 128:
                                    case 130:
                                    case 136:
                                    case w.C2 /* 142 */:
                                    case w.J2 /* 149 */:
                                    case 150:
                                        break;
                                    case w.J1 /* 97 */:
                                    case 101:
                                    case 105:
                                    case 109:
                                    case w.Z1 /* 113 */:
                                    case 127:
                                    case 129:
                                    case 131:
                                        o(4);
                                        q(f117506d0);
                                        q(4194304);
                                        return;
                                    case w.K1 /* 98 */:
                                    case 102:
                                    case w.S1 /* 106 */:
                                    case w.W1 /* 110 */:
                                    case w.f117640a2 /* 114 */:
                                    case w.f117755x2 /* 137 */:
                                    case 144:
                                        break;
                                    case w.L1 /* 99 */:
                                    case w.P1 /* 103 */:
                                    case w.T1 /* 107 */:
                                    case w.X1 /* 111 */:
                                    case w.f117645b2 /* 115 */:
                                        o(4);
                                        q(f117507e0);
                                        q(4194304);
                                        return;
                                    case 116:
                                    case w.f117655d2 /* 117 */:
                                    case w.f117660e2 /* 118 */:
                                    case w.f117665f2 /* 119 */:
                                    case w.F2 /* 145 */:
                                    case w.G2 /* 146 */:
                                    case w.H2 /* 147 */:
                                    case w.f117646b3 /* 167 */:
                                    case w.f117696l3 /* 177 */:
                                        return;
                                    case w.f117675h2 /* 121 */:
                                    case w.f117685j2 /* 123 */:
                                    case 125:
                                        o(3);
                                        q(f117506d0);
                                        q(4194304);
                                        return;
                                    case 132:
                                        v(i11, f117504b0);
                                        return;
                                    case 133:
                                    case 140:
                                        o(1);
                                        q(f117506d0);
                                        q(4194304);
                                        return;
                                    case 134:
                                        o(1);
                                        q(f117505c0);
                                        return;
                                    case 135:
                                    case w.B2 /* 141 */:
                                        o(1);
                                        q(f117507e0);
                                        q(4194304);
                                        return;
                                    case 138:
                                        break;
                                    case 139:
                                    case w.f117761y3 /* 190 */:
                                    case w.B3 /* 193 */:
                                        o(1);
                                        q(f117504b0);
                                        return;
                                    case w.D2 /* 143 */:
                                        break;
                                    case w.I2 /* 148 */:
                                    case w.L2 /* 151 */:
                                    case 152:
                                        o(4);
                                        q(f117504b0);
                                        return;
                                    case 168:
                                    case w.f117656d3 /* 169 */:
                                        throw new IllegalArgumentException("JSR/RET are not supported with computeFrames option");
                                    case w.f117701m3 /* 178 */:
                                        r(a0Var, zVar.f117801e);
                                        return;
                                    case w.f117706n3 /* 179 */:
                                        p(zVar.f117801e);
                                        return;
                                    case w.f117711o3 /* 180 */:
                                        o(1);
                                        r(a0Var, zVar.f117801e);
                                        return;
                                    case w.f117716p3 /* 181 */:
                                        p(zVar.f117801e);
                                        n();
                                        return;
                                    case w.f117721q3 /* 182 */:
                                    case w.f117726r3 /* 183 */:
                                    case 184:
                                    case w.f117736t3 /* 185 */:
                                        p(zVar.f117801e);
                                        if (i10 != 184) {
                                            int iN19 = n();
                                            if (i10 == 183 && zVar.f117800d.charAt(0) == '<') {
                                                b(iN19);
                                            }
                                        }
                                        r(a0Var, zVar.f117801e);
                                        return;
                                    case w.f117741u3 /* 186 */:
                                        p(zVar.f117801e);
                                        r(a0Var, zVar.f117801e);
                                        return;
                                    case w.f117746v3 /* 187 */:
                                        q(a0Var.K(zVar.f117801e, i11) | S);
                                        return;
                                    case 188:
                                        n();
                                        switch (i11) {
                                            case 4:
                                                q(71303177);
                                                return;
                                            case 5:
                                                q(71303179);
                                                return;
                                            case 6:
                                                q(71303170);
                                                return;
                                            case 7:
                                                q(71303171);
                                                return;
                                            case 8:
                                                q(71303178);
                                                return;
                                            case 9:
                                                q(71303180);
                                                return;
                                            case 10:
                                                q(71303169);
                                                return;
                                            case 11:
                                                q(71303172);
                                                return;
                                            default:
                                                throw new IllegalArgumentException();
                                        }
                                    case 189:
                                        String str = zVar.f117801e;
                                        n();
                                        if (str.charAt(0) == '[') {
                                            r(a0Var, "[".concat(str));
                                            return;
                                        } else {
                                            q(a0Var.I(str) | 75497472);
                                            return;
                                        }
                                    case 192:
                                        String str2 = zVar.f117801e;
                                        n();
                                        if (str2.charAt(0) == '[') {
                                            r(a0Var, str2);
                                            return;
                                        } else {
                                            q(a0Var.I(str2) | 8388608);
                                            return;
                                        }
                                    default:
                                        switch (i10) {
                                            case w.E3 /* 197 */:
                                                o(i11);
                                                r(a0Var, zVar.f117801e);
                                                return;
                                            case w.F3 /* 198 */:
                                            case 199:
                                                break;
                                            default:
                                                throw new IllegalArgumentException();
                                        }
                                        break;
                                }
                                o(1);
                                return;
                        }
                }
                break;
        }
    }

    final int j() {
        return this.f117529c.length;
    }

    final boolean m(a0 a0Var, o oVar, int i10) {
        boolean zL;
        int i11;
        int length = this.f117528b.length;
        int length2 = this.f117529c.length;
        boolean zL2 = true;
        if (oVar.f117528b == null) {
            oVar.f117528b = new int[length];
            zL = true;
        } else {
            zL = false;
        }
        int i12 = 0;
        while (i12 < length) {
            int[] iArr = this.f117530d;
            int i13 = (iArr == null || i12 >= iArr.length || (i11 = iArr[i12]) == 0) ? this.f117528b[i12] : h(i11, length2);
            if (this.f117535i != null) {
                i13 = i(a0Var, i13);
            }
            zL |= l(a0Var, i13, oVar.f117528b, i12);
            i12++;
        }
        if (i10 > 0) {
            for (int i14 = 0; i14 < length; i14++) {
                zL |= l(a0Var, this.f117528b[i14], oVar.f117528b, i14);
            }
            if (oVar.f117529c == null) {
                oVar.f117529c = new int[1];
            } else {
                zL2 = zL;
            }
            return l(a0Var, i10, oVar.f117529c, 0) | zL2;
        }
        int length3 = this.f117529c.length + this.f117532f;
        if (oVar.f117529c == null) {
            oVar.f117529c = new int[this.f117533g + length3];
        } else {
            zL2 = zL;
        }
        for (int i15 = 0; i15 < length3; i15++) {
            int i16 = this.f117529c[i15];
            if (this.f117535i != null) {
                i16 = i(a0Var, i16);
            }
            zL2 |= l(a0Var, i16, oVar.f117529c, i15);
        }
        for (int i17 = 0; i17 < this.f117533g; i17++) {
            int iH = h(this.f117531e[i17], length2);
            if (this.f117535i != null) {
                iH = i(a0Var, iH);
            }
            zL2 |= l(a0Var, iH, oVar.f117529c, length3 + i17);
        }
        return zL2;
    }

    final void t(a0 a0Var, int i10, Object[] objArr, int i11, Object[] objArr2) {
        int i12 = 0;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = i12 + 1;
            this.f117528b[i12] = e(a0Var, objArr[i13]);
            Object obj = objArr[i13];
            if (obj == w.D0 || obj == w.C0) {
                i12 += 2;
                this.f117528b[i14] = 4194304;
            } else {
                i12 = i14;
            }
        }
        while (true) {
            int[] iArr = this.f117528b;
            if (i12 >= iArr.length) {
                break;
            }
            iArr[i12] = 4194304;
            i12++;
        }
        int i15 = 0;
        for (int i16 = 0; i16 < i11; i16++) {
            Object obj2 = objArr2[i16];
            if (obj2 == w.D0 || obj2 == w.C0) {
                i15++;
            }
        }
        this.f117529c = new int[i15 + i11];
        int i17 = 0;
        for (int i18 = 0; i18 < i11; i18++) {
            int i19 = i17 + 1;
            this.f117529c[i17] = e(a0Var, objArr2[i18]);
            Object obj3 = objArr2[i18];
            if (obj3 == w.D0 || obj3 == w.C0) {
                i17 += 2;
                this.f117529c[i19] = 4194304;
            } else {
                i17 = i19;
            }
        }
        this.f117533g = (short) 0;
        this.f117534h = 0;
    }

    final void u(a0 a0Var, int i10, String str, int i11) {
        int i12;
        int[] iArr = new int[i11];
        this.f117528b = iArr;
        this.f117529c = new int[0];
        if ((i10 & 8) == 0) {
            i12 = 1;
            if ((i10 & 262144) == 0) {
                iArr[0] = a0Var.I(a0Var.O()) | 8388608;
            } else {
                iArr[0] = f117509g0;
            }
        } else {
            i12 = 0;
        }
        for (b0 b0Var : b0.d(str)) {
            int iF = f(a0Var, b0Var.j(), 0);
            int[] iArr2 = this.f117528b;
            int i13 = i12 + 1;
            iArr2[i12] = iF;
            if (iF == f117506d0 || iF == f117507e0) {
                i12 += 2;
                iArr2[i13] = 4194304;
            } else {
                i12 = i13;
            }
        }
        while (i12 < i11) {
            this.f117528b[i12] = 4194304;
            i12++;
        }
    }
}