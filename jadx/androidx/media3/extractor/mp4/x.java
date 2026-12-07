package androidx.media3.extractor.mp4;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.w0;
import java.io.IOException;

/* JADX INFO: compiled from: Sniffer.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f56287b = 1751476579;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f56288c = 4096;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f56286a = 1903435808;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f56289d = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, f56286a, 1297305174, 1684175153, 1769172332, 1885955686};

    private x() {
    }

    private static boolean a(int i10, boolean z10) {
        if ((i10 >>> 8) == 3368816) {
            return true;
        }
        if (i10 == 1751476579 && z10) {
            return true;
        }
        for (int i11 : f56289d) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    @q0
    public static w0 b(androidx.media3.extractor.t tVar) throws IOException {
        return c(tVar, true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    @q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static w0 c(androidx.media3.extractor.t tVar, boolean z10, boolean z11) throws IOException {
        w0 w0Var;
        int i10;
        long j10;
        int i11;
        int i12;
        int i13;
        long j11;
        int i14;
        int[] iArr;
        long length = tVar.getLength();
        long j12 = -1;
        int i15 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j13 = 4096;
        if (i15 != 0 && length <= 4096) {
            j13 = length;
        }
        int i16 = (int) j13;
        s0 s0Var = new s0(64);
        int i17 = 0;
        int i18 = 0;
        boolean z12 = false;
        while (i18 < i16) {
            s0Var.f0(8);
            if (!tVar.n(s0Var.f(), i17, 8, true)) {
                break;
            }
            long jW = s0Var.W();
            int iB = s0Var.B();
            if (jW == 1) {
                j10 = j12;
                tVar.j(s0Var.f(), 8, 8);
                i12 = 16;
                s0Var.i0(16);
                jW = s0Var.N();
                i11 = i18;
            } else {
                j10 = j12;
                if (jW == 0) {
                    long length2 = tVar.getLength();
                    if (length2 != j10) {
                        i11 = i18;
                        jW = (length2 - tVar.p()) + ((long) 8);
                    } else {
                        i11 = i18;
                    }
                    i12 = 8;
                }
            }
            long j14 = jW;
            long j15 = i12;
            if (j14 < j15) {
                w0Var = null;
                if (iB != 1718773093 || i12 != 8) {
                    return new a(iB, j14, i12);
                }
                j14 = j15;
            } else {
                w0Var = null;
            }
            int i19 = i11 + i12;
            if (iB == 1836019574 || iB == 1970628964) {
                i16 += (int) j14;
                i13 = i15;
                if (i15 != 0 && i16 > length) {
                    i16 = (int) length;
                }
                if (iB == 1836019574) {
                    i18 = i19;
                    i15 = i13;
                    j12 = j10;
                    i17 = 0;
                }
            } else {
                i13 = i15;
            }
            if (iB != 1953653099 && iB != 1835297121 && iB != 1835626086) {
                if (iB != 1836019558 && iB != 1836475768) {
                    if (iB == 1835295092) {
                        z12 = true;
                    }
                    if (iB != 1937007212 || j14 <= 1000000) {
                        j11 = length;
                        if ((((long) i19) + j14) - j15 < i16) {
                            int i20 = (int) (j14 - j15);
                            i18 = i19 + i20;
                            if (iB != 1718909296) {
                                i14 = 0;
                                if (i20 != 0) {
                                    tVar.q(i20);
                                }
                            } else {
                                if (i20 < 8) {
                                    return new a(iB, i20, 8);
                                }
                                s0Var.f0(i20);
                                i14 = 0;
                                tVar.j(s0Var.f(), 0, i20);
                                int iB2 = s0Var.B();
                                if (a(iB2, z11)) {
                                    z12 = true;
                                }
                                s0Var.l0(4);
                                int iA = s0Var.a() / 4;
                                if (!z12 && iA > 0) {
                                    iArr = new int[iA];
                                    int i21 = 0;
                                    while (true) {
                                        if (i21 >= iA) {
                                            break;
                                        }
                                        int iB3 = s0Var.B();
                                        iArr[i21] = iB3;
                                        if (a(iB3, z11)) {
                                            z12 = true;
                                            break;
                                        }
                                        i21++;
                                    }
                                } else {
                                    iArr = w0Var;
                                }
                                if (!z12) {
                                    return new c0(iB2, iArr);
                                }
                            }
                        }
                    }
                    i10 = 0;
                    break;
                }
                i10 = 1;
                break;
            }
            j11 = length;
            i14 = 0;
            i18 = i19;
            i17 = i14;
            i15 = i13;
            j12 = j10;
            length = j11;
        }
        w0Var = null;
        i10 = i17;
        return !z12 ? t.f56249a : z10 != i10 ? i10 != 0 ? j.f56183b : j.f56184c : w0Var;
    }

    @q0
    public static w0 d(androidx.media3.extractor.t tVar, boolean z10) throws IOException {
        return c(tVar, false, z10);
    }
}