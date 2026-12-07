package androidx.media3.common.util;

import android.annotation.SuppressLint;
import android.util.Pair;
import com.google.common.collect.k6;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: CodecSpecificDataUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
@SuppressLint({"InlinedApi"})
public final class m {
    private static final int A = 2;
    private static final int B = 4;
    private static final int C = 8;
    private static final int D = 16;
    private static final int E = 32;
    private static final int F = 64;
    private static final int G = 128;
    private static final int H = 256;
    private static final int I = 512;
    private static final int J = 1024;
    private static final int K = 2048;
    private static final int L = 4096;
    private static final int M = 8192;
    private static final int N = 16384;
    private static final int O = 32768;
    private static final int P = 65536;
    private static final int Q = 131072;
    private static final int R = 262144;
    private static final int S = 524288;
    private static final int T = 1048576;
    private static final int U = 2097152;
    private static final int V = 4194304;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f48924c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f48925d = 32;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f48926e = 15;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f48927f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f48928g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f48929h = 31;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f48943v = 1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f48944w = 2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f48945x = 4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f48946y = 4096;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f48947z = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f48930i = "s263";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f48931j = "avc1";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f48932k = "avc2";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f48933l = "vp09";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f48934m = "hev1";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f48935n = "hvc1";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f48936o = "vvc1";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f48937p = "vvi1";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f48938q = "av01";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f48939r = "apv1";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f48940s = "mp4a";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f48941t = "ac-4";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f48942u = "iamf";
    private static final String X = "CodecSpecificDataUtil";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f48922a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f48923b = {"", "A", "B", "C"};
    private static final Pattern W = Pattern.compile("^\\D?(\\d+)$");

    private m() {
    }

    @androidx.annotation.q0
    public static String A(androidx.media3.common.m0 m0Var) {
        Pair<Integer, Integer> pairZ;
        if (!Objects.equals(m0Var.f48328p, "video/dolby-vision") || (pairZ = z(m0Var)) == null) {
            return null;
        }
        int iIntValue = ((Integer) pairZ.first).intValue();
        if (iIntValue == 16 || iIntValue == 32 || iIntValue == 256) {
            return "video/hevc";
        }
        if (iIntValue == 512) {
            return "video/avc";
        }
        if (iIntValue != 1024) {
            return null;
        }
        return "video/av01";
    }

    @androidx.annotation.q0
    private static Pair<Integer, Integer> B(String str, String[] strArr) {
        if (strArr.length < 3) {
            l.a("Ignoring malformed Dolby Vision codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        Matcher matcher = W.matcher(strArr[1]);
        if (!matcher.matches()) {
            l.a("Ignoring malformed Dolby Vision codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numS = s(strGroup);
        if (numS == null) {
            l.a("Unknown Dolby Vision profile string: ", strGroup, "CodecSpecificDataUtil");
            return null;
        }
        String str2 = strArr[2];
        Integer numR = r(str2);
        if (numR != null) {
            return new Pair<>(numS, numR);
        }
        l.a("Unknown Dolby Vision level string: ", str2, "CodecSpecificDataUtil");
        return null;
    }

    private static Pair<Integer, Integer> C(String str, String[] strArr) {
        Pair<Integer, Integer> pair = new Pair<>(1, 1);
        if (strArr.length < 3) {
            l.a("Ignoring malformed H263 codec string: ", str, "CodecSpecificDataUtil");
            return pair;
        }
        try {
            return new Pair<>(Integer.valueOf(Integer.parseInt(strArr[1])), Integer.valueOf(Integer.parseInt(strArr[2])));
        } catch (NumberFormatException unused) {
            l.a("Ignoring malformed H263 codec string: ", str, "CodecSpecificDataUtil");
            return pair;
        }
    }

    @androidx.annotation.q0
    public static Pair<Integer, Integer> D(String str, String[] strArr, @androidx.annotation.q0 androidx.media3.common.a0 a0Var) {
        if (strArr.length < 4) {
            l.a("Ignoring malformed HEVC codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        int i10 = 1;
        Matcher matcher = W.matcher(strArr[1]);
        if (!matcher.matches()) {
            l.a("Ignoring malformed HEVC codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            i10 = 6;
            if ("2".equals(strGroup)) {
                i10 = (a0Var == null || a0Var.f47588c != 6) ? 2 : 4096;
            } else if (!"6".equals(strGroup)) {
                l.a("Unknown HEVC profile string: ", strGroup, "CodecSpecificDataUtil");
                return null;
            }
        }
        String str2 = strArr[3];
        Integer numK = K(str2);
        if (numK != null) {
            return new Pair<>(Integer.valueOf(i10), numK);
        }
        l.a("Unknown HEVC level string: ", str2, "CodecSpecificDataUtil");
        return null;
    }

    @androidx.annotation.q0
    private static Pair<Integer, Integer> E(String str, String[] strArr) {
        int i10 = 2;
        if (strArr.length < 4) {
            l.a("Ignoring malformed IAMF codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        try {
            int i11 = 1 << (Integer.parseInt(strArr[1]) + 16);
            String str2 = strArr[3];
            str2.getClass();
            switch (str2) {
                case "Opus":
                    i10 = 1;
                    break;
                case "fLaC":
                    i10 = 4;
                    break;
                case "ipcm":
                    i10 = 8;
                    break;
                case "mp4a":
                    break;
                default:
                    c0.n("CodecSpecificDataUtil", "Ignoring unknown codec identifier for IAMF auxiliary profile: " + strArr[3]);
                    return null;
            }
            return new Pair<>(Integer.valueOf(i11 | 16777216 | i10), 0);
        } catch (NumberFormatException e10) {
            c0.o("CodecSpecificDataUtil", "Ignoring malformed primary profile in IAMF codec string: " + strArr[1], e10);
            return null;
        }
    }

    public static byte[] F(androidx.media3.common.m0 m0Var) {
        com.google.common.base.j0.e(!m0Var.f48331s.isEmpty(), "csd-0 must be present for Opus.");
        int i10 = 0;
        byte[] bArr = (byte[]) m0Var.f48331s.get(0);
        com.google.common.base.j0.d(bArr.length >= 8);
        s0 s0Var = new s0(bArr);
        int length = bArr.length;
        String strS = s0Var.S(8, StandardCharsets.UTF_8);
        if (strS.equals("AOPUSHDR")) {
            com.google.common.base.j0.d(bArr.length >= 24);
            long jH = s0Var.H();
            com.google.common.base.j0.d(((long) 16) + jH <= ((long) bArr.length));
            length = (int) jH;
            i10 = 16;
        } else {
            com.google.common.base.j0.d(strS.equals("OpusHead"));
        }
        return Arrays.copyOfRange(bArr, i10, length + i10);
    }

    public static Pair<Integer, Integer> G(byte[] bArr) {
        boolean z10;
        s0 s0Var = new s0(bArr);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = i11 + 3;
            if (i12 >= bArr.length) {
                z10 = false;
                break;
            }
            if (s0Var.X() == 1 && (bArr[i12] & 240) == 32) {
                z10 = true;
                break;
            }
            s0Var.j0(s0Var.g() - 2);
            i11++;
        }
        com.google.common.base.j0.e(z10, "Invalid input: VOL not found.");
        r0 r0Var = new r0(bArr, bArr.length);
        r0Var.s((i11 + 4) * 8);
        r0Var.s(1);
        r0Var.s(8);
        if (r0Var.g()) {
            r0Var.s(4);
            r0Var.s(3);
        }
        if (r0Var.h(4) == 15) {
            r0Var.s(8);
            r0Var.s(8);
        }
        if (r0Var.g()) {
            r0Var.s(2);
            r0Var.s(1);
            if (r0Var.g()) {
                r0Var.s(79);
            }
        }
        com.google.common.base.j0.e(r0Var.h(2) == 0, "Only supports rectangular video object layer shape.");
        com.google.common.base.j0.d(r0Var.g());
        int iH = r0Var.h(16);
        com.google.common.base.j0.d(r0Var.g());
        if (r0Var.g()) {
            com.google.common.base.j0.d(iH > 0);
            for (int i13 = iH - 1; i13 > 0; i13 >>= 1) {
                i10++;
            }
            r0Var.s(i10);
        }
        com.google.common.base.j0.d(r0Var.g());
        int iH2 = r0Var.h(13);
        com.google.common.base.j0.d(r0Var.g());
        int iH3 = r0Var.h(13);
        com.google.common.base.j0.d(r0Var.g());
        r0Var.s(1);
        return Pair.create(Integer.valueOf(iH2), Integer.valueOf(iH3));
    }

    public static ByteBuffer H(androidx.media3.common.m0 m0Var) {
        com.google.common.base.j0.e(m0Var.f48331s.size() > 1, "csd-0 and csd-1 must be present for Vorbis.");
        byte[] bArr = (byte[]) m0Var.f48331s.get(0);
        byte[] bArr2 = (byte[]) m0Var.f48331s.get(1);
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArrT = T(length);
        byte[] bArrT2 = T(23);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArrT.length + 1 + bArrT2.length + length + 23 + length2);
        byteBufferAllocate.put((byte) 2);
        byteBufferAllocate.put(bArrT);
        byteBufferAllocate.put(bArrT2);
        byteBufferAllocate.put(bArr);
        byteBufferAllocate.put(new byte[]{3, 118, 111, 114, 98, 105, 115, 7, 0, 0, 0, 97, 110, 100, 114, 111, 105, 100, 0, 0, 0, 0, 1});
        byteBufferAllocate.put(bArr2);
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    @androidx.annotation.q0
    private static Pair<Integer, Integer> I(String str, String[] strArr) {
        if (strArr.length < 3) {
            l.a("Ignoring malformed VP9 codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        try {
            int i10 = Integer.parseInt(strArr[1]);
            int i11 = Integer.parseInt(strArr[2]);
            int iR = R(i10);
            if (iR == -1) {
                androidx.media3.common.audio.g.a("Unknown VP9 profile: ", i10, "CodecSpecificDataUtil");
                return null;
            }
            int iQ = Q(i11);
            if (iQ != -1) {
                return new Pair<>(Integer.valueOf(iR), Integer.valueOf(iQ));
            }
            androidx.media3.common.audio.g.a("Unknown VP9 level: ", i11, "CodecSpecificDataUtil");
            return null;
        } catch (NumberFormatException unused) {
            l.a("Ignoring malformed VP9 codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
    }

    @androidx.annotation.q0
    private static Pair<Integer, Integer> J(String str, String[] strArr, @androidx.annotation.q0 androidx.media3.common.a0 a0Var) {
        if (strArr.length < 3) {
            l.a("Ignoring malformed VVC codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        int i10 = 1;
        try {
            int i11 = Integer.parseInt(strArr[1]);
            if (i11 == 1) {
                if (a0Var != null && a0Var.f47588c == 6) {
                    i10 = 4096;
                } else if (a0Var == null || a0Var.f47590e != 8) {
                    i10 = 2;
                }
            } else {
                if (i11 != 65) {
                    c0.n("CodecSpecificDataUtil", "Unknown VVC profile IDC: " + strArr[1]);
                    return null;
                }
                i10 = 4;
            }
            String str2 = strArr[2];
            Integer numS = S(str2);
            if (numS != null) {
                return new Pair<>(Integer.valueOf(i10), numS);
            }
            l.a("Unknown VVC level string: ", str2, "CodecSpecificDataUtil");
            return null;
        } catch (NumberFormatException unused) {
            l.a("Ignoring malformed VVC codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @androidx.annotation.q0
    private static Integer K(@androidx.annotation.q0 String str) {
        if (str == null) {
            return null;
        }
        byte b10 = -1;
        switch (str.hashCode()) {
            case 70821:
                if (str.equals("H30")) {
                    b10 = 0;
                }
                break;
            case 70914:
                if (str.equals("H60")) {
                    b10 = 1;
                }
                break;
            case 70917:
                if (str.equals("H63")) {
                    b10 = 2;
                }
                break;
            case 71007:
                if (str.equals("H90")) {
                    b10 = 3;
                }
                break;
            case 71010:
                if (str.equals("H93")) {
                    b10 = 4;
                }
                break;
            case 74665:
                if (str.equals("L30")) {
                    b10 = 5;
                }
                break;
            case 74758:
                if (str.equals("L60")) {
                    b10 = 6;
                }
                break;
            case 74761:
                if (str.equals("L63")) {
                    b10 = 7;
                }
                break;
            case 74851:
                if (str.equals("L90")) {
                    b10 = 8;
                }
                break;
            case 74854:
                if (str.equals("L93")) {
                    b10 = 9;
                }
                break;
            case 2193639:
                if (str.equals("H120")) {
                    b10 = 10;
                }
                break;
            case 2193642:
                if (str.equals("H123")) {
                    b10 = com.google.common.base.c.f81822m;
                }
                break;
            case 2193732:
                if (str.equals("H150")) {
                    b10 = com.google.common.base.c.f81823n;
                }
                break;
            case 2193735:
                if (str.equals("H153")) {
                    b10 = 13;
                }
                break;
            case 2193738:
                if (str.equals("H156")) {
                    b10 = com.google.common.base.c.f81825p;
                }
                break;
            case 2193825:
                if (str.equals("H180")) {
                    b10 = com.google.common.base.c.f81826q;
                }
                break;
            case 2193828:
                if (str.equals("H183")) {
                    b10 = 16;
                }
                break;
            case 2193831:
                if (str.equals("H186")) {
                    b10 = 17;
                }
                break;
            case 2312803:
                if (str.equals("L120")) {
                    b10 = com.google.common.base.c.f81830u;
                }
                break;
            case 2312806:
                if (str.equals("L123")) {
                    b10 = 19;
                }
                break;
            case 2312896:
                if (str.equals("L150")) {
                    b10 = com.google.common.base.c.f81833x;
                }
                break;
            case 2312899:
                if (str.equals("L153")) {
                    b10 = com.google.common.base.c.f81834y;
                }
                break;
            case 2312902:
                if (str.equals("L156")) {
                    b10 = com.google.common.base.c.f81835z;
                }
                break;
            case 2312989:
                if (str.equals("L180")) {
                    b10 = com.google.common.base.c.A;
                }
                break;
            case 2312992:
                if (str.equals("L183")) {
                    b10 = com.google.common.base.c.B;
                }
                break;
            case 2312995:
                if (str.equals("L186")) {
                    b10 = com.google.common.base.c.C;
                }
                break;
        }
        switch (b10) {
        }
        return null;
    }

    private static boolean L(byte[] bArr, int i10) {
        if (bArr.length - i10 <= f48922a.length) {
            return false;
        }
        int i11 = 0;
        while (true) {
            byte[] bArr2 = f48922a;
            if (i11 >= bArr2.length) {
                return true;
            }
            if (bArr[i10 + i11] != bArr2[i11]) {
                return false;
            }
            i11++;
        }
    }

    private static int M(int i10) {
        int i11 = 17;
        if (i10 != 17) {
            i11 = 20;
            if (i10 != 20) {
                i11 = 23;
                if (i10 != 23) {
                    i11 = 29;
                    if (i10 != 29) {
                        i11 = 39;
                        if (i10 != 39) {
                            i11 = 42;
                            if (i10 != 42) {
                                switch (i10) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i11;
    }

    public static int[] N(byte[] bArr) {
        s0 s0Var = new s0(bArr);
        s0Var.j0(5);
        int iU = s0Var.U();
        s0Var.j0(9);
        int iU2 = s0Var.U();
        s0Var.j0(20);
        return new int[]{s0Var.Y(), iU2, iU};
    }

    public static boolean O(List<byte[]> list) {
        return list.size() == 1 && list.get(0).length == 1 && list.get(0)[0] == 1;
    }

    @androidx.annotation.q0
    public static byte[][] P(byte[] bArr) {
        if (!L(bArr, 0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iT = 0;
        do {
            arrayList.add(Integer.valueOf(iT));
            iT = t(bArr, iT + f48922a.length);
        } while (iT != -1);
        byte[][] bArr2 = new byte[arrayList.size()][];
        int i10 = 0;
        while (i10 < arrayList.size()) {
            int iIntValue = ((Integer) arrayList.get(i10)).intValue();
            int iIntValue2 = (i10 < arrayList.size() + (-1) ? ((Integer) arrayList.get(i10 + 1)).intValue() : bArr.length) - iIntValue;
            byte[] bArr3 = new byte[iIntValue2];
            System.arraycopy(bArr, iIntValue, bArr3, 0, iIntValue2);
            bArr2[i10] = bArr3;
            i10++;
        }
        return bArr2;
    }

    private static int Q(int i10) {
        if (i10 == 10) {
            return 1;
        }
        if (i10 == 11) {
            return 2;
        }
        if (i10 == 20) {
            return 4;
        }
        if (i10 == 21) {
            return 8;
        }
        if (i10 == 30) {
            return 16;
        }
        if (i10 == 31) {
            return 32;
        }
        if (i10 == 40) {
            return 64;
        }
        if (i10 == 41) {
            return 128;
        }
        if (i10 == 50) {
            return 256;
        }
        if (i10 == 51) {
            return 512;
        }
        switch (i10) {
            case 60:
                return 2048;
            case 61:
                return 4096;
            case 62:
                return 8192;
            default:
                return -1;
        }
    }

    private static int R(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? -1 : 8;
        }
        return 4;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @androidx.annotation.q0
    private static Integer S(@androidx.annotation.q0 String str) {
        if (str == null) {
            return null;
        }
        byte b10 = -1;
        switch (str.hashCode()) {
            case 70918:
                if (str.equals("H64")) {
                    b10 = 0;
                }
                break;
            case 70921:
                if (str.equals("H67")) {
                    b10 = 1;
                }
                break;
            case 70976:
                if (str.equals("H80")) {
                    b10 = 2;
                }
                break;
            case 70979:
                if (str.equals("H83")) {
                    b10 = 3;
                }
                break;
            case 70982:
                if (str.equals("H86")) {
                    b10 = 4;
                }
                break;
            case 71013:
                if (str.equals("H96")) {
                    b10 = 5;
                }
                break;
            case 74609:
                if (str.equals("L16")) {
                    b10 = 6;
                }
                break;
            case 74667:
                if (str.equals("L32")) {
                    b10 = 7;
                }
                break;
            case 74670:
                if (str.equals("L35")) {
                    b10 = 8;
                }
                break;
            case 74704:
                if (str.equals("L48")) {
                    b10 = 9;
                }
                break;
            case 74728:
                if (str.equals("L51")) {
                    b10 = 10;
                }
                break;
            case 74762:
                if (str.equals("L64")) {
                    b10 = com.google.common.base.c.f81822m;
                }
                break;
            case 74765:
                if (str.equals("L67")) {
                    b10 = com.google.common.base.c.f81823n;
                }
                break;
            case 74820:
                if (str.equals("L80")) {
                    b10 = 13;
                }
                break;
            case 74823:
                if (str.equals("L83")) {
                    b10 = com.google.common.base.c.f81825p;
                }
                break;
            case 74826:
                if (str.equals("L86")) {
                    b10 = com.google.common.base.c.f81826q;
                }
                break;
            case 74857:
                if (str.equals("L96")) {
                    b10 = 16;
                }
                break;
            case 2193610:
                if (str.equals("H112")) {
                    b10 = 17;
                }
                break;
            case 2193647:
                if (str.equals("H128")) {
                    b10 = com.google.common.base.c.f81830u;
                }
                break;
            case 2193705:
                if (str.equals("H144")) {
                    b10 = 19;
                }
                break;
            case 2312774:
                if (str.equals("L112")) {
                    b10 = com.google.common.base.c.f81833x;
                }
                break;
            case 2312811:
                if (str.equals("L128")) {
                    b10 = com.google.common.base.c.f81834y;
                }
                break;
            case 2312869:
                if (str.equals("L144")) {
                    b10 = com.google.common.base.c.f81835z;
                }
                break;
        }
        switch (b10) {
        }
        return null;
    }

    private static byte[] T(int i10) {
        int i11 = i10 / 255;
        byte[] bArr = new byte[i11 + 1];
        Arrays.fill(bArr, (byte) -1);
        bArr[i11] = (byte) (i10 % 255);
        return bArr;
    }

    private static int a(int i10, int i11) {
        if (i10 == 0) {
            return i11 == 0 ? 257 : -1;
        }
        if (i10 == 1) {
            if (i11 == 0) {
                return 513;
            }
            return i11 == 1 ? 514 : -1;
        }
        if (i10 != 2) {
            return -1;
        }
        if (i11 == 1) {
            return androidx.media3.exoplayer.analytics.b.f50379f0;
        }
        if (i11 == 2) {
            return androidx.media3.exoplayer.analytics.b.f50383h0;
        }
        return -1;
    }

    private static int b(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return 2;
        }
        if (i10 == 2) {
            return 4;
        }
        if (i10 != 3) {
            return i10 != 4 ? -1 : 16;
        }
        return 8;
    }

    private static int c(int i10) {
        switch (i10) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case 9:
                return 512;
            case 10:
                return 1024;
            case 11:
                return 2048;
            case 12:
                return 4096;
            case 13:
                return 8192;
            case 14:
                return 16384;
            case 15:
                return 32768;
            case 16:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case 19:
                return 524288;
            case 20:
                return 1048576;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    private static int d(int i10) {
        switch (i10) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i10) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i10) {
                            case 30:
                                return 256;
                            case 31:
                                return 512;
                            case 32:
                                return 1024;
                            default:
                                switch (i10) {
                                    case 40:
                                        return 2048;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return 8192;
                                    default:
                                        switch (i10) {
                                            case 50:
                                                return 16384;
                                            case 51:
                                                return 32768;
                                            case 52:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    private static int e(int i10) {
        if (i10 == 66) {
            return 1;
        }
        if (i10 == 77) {
            return 2;
        }
        if (i10 == 88) {
            return 4;
        }
        if (i10 == 100) {
            return 8;
        }
        if (i10 == 110) {
            return 16;
        }
        if (i10 != 122) {
            return i10 != 244 ? -1 : 64;
        }
        return 32;
    }

    public static String f(byte[] bArr) {
        com.google.common.base.j0.k(bArr.length >= 17, "Invalid APV CSD length: %s", bArr.length);
        byte b10 = bArr[0];
        com.google.common.base.j0.k(b10 == 1, "Invalid APV CSD version: %s", b10);
        return r1.V("apv1.apvf%d.apvl%d.apvb%d", Integer.valueOf(bArr[5] & 255), Integer.valueOf(bArr[6] & 255), Integer.valueOf(bArr[7] & 255));
    }

    public static String g(int i10, int i11, int i12) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
    }

    public static List<byte[]> h(boolean z10) {
        return Collections.singletonList(z10 ? new byte[]{1} : new byte[]{0});
    }

    public static String i(int i10, int i11) {
        return i10 > 9 ? r1.V("dvh1.%02d.%02d", Integer.valueOf(i10), Integer.valueOf(i11)) : i10 > 8 ? r1.V("dvav.%02d.%02d", Integer.valueOf(i10), Integer.valueOf(i11)) : r1.V("dvhe.%02d.%02d", Integer.valueOf(i10), Integer.valueOf(i11));
    }

    public static byte[] j(int i10, int i11) {
        int i12;
        int i13;
        byte[] bArr = new byte[24];
        if (i10 == 8) {
            i12 = 4;
            i13 = 0;
        } else if (i10 == 9) {
            i12 = 2;
            i13 = 1;
        } else {
            i12 = 0;
            i13 = 0;
        }
        bArr[0] = 1;
        bArr[1] = 0;
        byte b10 = (byte) ((i10 & 127) << 1);
        bArr[2] = b10;
        bArr[2] = (byte) ((b10 | ((i11 >> 5) & 1)) & 255);
        byte b11 = (byte) ((i11 & 31) << 3);
        bArr[3] = b11;
        byte b12 = (byte) (b11 | 4);
        bArr[3] = b12;
        byte b13 = b12;
        bArr[3] = b13;
        bArr[3] = (byte) (b13 | 1);
        byte b14 = (byte) (i12 << 4);
        bArr[4] = b14;
        bArr[4] = (byte) (b14 | (i13 << 2));
        return bArr;
    }

    public static String k(int i10, int i11) {
        return r1.V("s263.%d.%d", Integer.valueOf(i10), Integer.valueOf(i11));
    }

    public static String l(int i10, boolean z10, int i11, int i12, int[] iArr, int i13) {
        StringBuilder sb2 = new StringBuilder(r1.V("hvc1.%s%d.%X.%c%d", f48923b[i10], Integer.valueOf(i11), Integer.valueOf(i12), Character.valueOf(z10 ? 'H' : 'L'), Integer.valueOf(i13)));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i14 = 0; i14 < length; i14++) {
            sb2.append(String.format(".%02X", Integer.valueOf(iArr[i14])));
        }
        return sb2.toString();
    }

    @androidx.annotation.q0
    public static String m(byte[] bArr) {
        s0 s0Var = new s0(bArr);
        String strV = null;
        String strS = null;
        while (s0Var.a() > 0 && (strV == null || strS == null)) {
            int iU = s0Var.U();
            int i10 = iU >> 3;
            boolean z10 = (iU & 2) != 0;
            boolean z11 = (iU & 1) != 0;
            int iZ = s0Var.Z();
            if (i10 > 4 && i10 < 24 && z10) {
                s0Var.m0();
                s0Var.m0();
            }
            if (z11) {
                s0Var.l0(s0Var.Z());
            }
            int iG = s0Var.g() + iZ;
            if (i10 == 31) {
                s0Var.l0(4);
                strV = r1.V("iamf.%03X.%03X", Integer.valueOf(s0Var.U()), Integer.valueOf(s0Var.U()));
            } else if (i10 == 0) {
                s0Var.m0();
                strS = s0Var.S(4, StandardCharsets.UTF_8);
                if (strS.equals("mp4a")) {
                    s0Var.m0();
                    s0Var.l0(2);
                    r0 r0Var = new r0();
                    r0Var.n(s0Var);
                    int iH = r0Var.h(5);
                    if (iH == 31) {
                        iH = r0Var.h(6) + 32;
                    }
                    strS = strS + ".40." + iH;
                }
            }
            s0Var.j0(iG);
        }
        if (strV == null || strS == null) {
            return null;
        }
        return androidx.camera.core.impl.utils.i.a(strV, ".", strS);
    }

    public static byte[] n(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = f48922a;
        byte[] bArr3 = new byte[bArr2.length + i11];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i10, bArr3, bArr2.length, i11);
        return bArr3;
    }

    public static k6<byte[]> o(byte b10, byte b11, byte b12, byte b13) {
        return k6.J(new byte[]{1, 1, b10, 2, 1, b11, 3, 1, b12, 4, 1, b13});
    }

    public static int p(int i10) {
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                switch (i10) {
                    case 4:
                        return 3;
                    case 8:
                        return 4;
                    case 16:
                        return 5;
                    case 32:
                        return 6;
                    case 64:
                        return 7;
                    case 128:
                        return 8;
                    case 256:
                        return 9;
                    case 512:
                        return 10;
                    case 1024:
                        return 11;
                    case 2048:
                        return 12;
                    case 4096:
                        return 13;
                    default:
                        throw new IllegalArgumentException(android.support.v4.media.a.a("Unknown Dolby Vision level: ", i10));
                }
            }
        }
        return i11;
    }

    public static int q(int i10) {
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 4) {
            return 2;
        }
        if (i10 == 8) {
            return 3;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 == 32) {
            return 5;
        }
        if (i10 == 64) {
            return 6;
        }
        if (i10 == 128) {
            return 7;
        }
        if (i10 == 256) {
            return 8;
        }
        if (i10 == 512) {
            return 9;
        }
        if (i10 == 1024) {
            return 10;
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Unknown Dolby Vision profile: ", i10));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @androidx.annotation.q0
    private static Integer r(@androidx.annotation.q0 String str) {
        if (str == null) {
            return null;
        }
        byte b10 = -1;
        switch (str.hashCode()) {
            case 1537:
                if (str.equals("01")) {
                    b10 = 0;
                }
                break;
            case 1538:
                if (str.equals("02")) {
                    b10 = 1;
                }
                break;
            case 1539:
                if (str.equals("03")) {
                    b10 = 2;
                }
                break;
            case 1540:
                if (str.equals("04")) {
                    b10 = 3;
                }
                break;
            case 1541:
                if (str.equals("05")) {
                    b10 = 4;
                }
                break;
            case 1542:
                if (str.equals("06")) {
                    b10 = 5;
                }
                break;
            case 1543:
                if (str.equals("07")) {
                    b10 = 6;
                }
                break;
            case 1544:
                if (str.equals("08")) {
                    b10 = 7;
                }
                break;
            case 1545:
                if (str.equals("09")) {
                    b10 = 8;
                }
                break;
            case 1567:
                if (str.equals("10")) {
                    b10 = 9;
                }
                break;
            case 1568:
                if (str.equals("11")) {
                    b10 = 10;
                }
                break;
            case 1569:
                if (str.equals("12")) {
                    b10 = com.google.common.base.c.f81822m;
                }
                break;
            case 1570:
                if (str.equals("13")) {
                    b10 = com.google.common.base.c.f81823n;
                }
                break;
        }
        switch (b10) {
        }
        return null;
    }

    @androidx.annotation.q0
    private static Integer s(@androidx.annotation.q0 String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
        }
        return null;
    }

    private static int t(byte[] bArr, int i10) {
        int length = bArr.length - f48922a.length;
        while (i10 <= length) {
            if (L(bArr, i10)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    @androidx.annotation.q0
    private static Pair<Integer, Integer> u(String str, String[] strArr) {
        int iM;
        if (strArr.length != 3) {
            l.a("Ignoring malformed MP4A codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(androidx.media3.common.h1.i(Integer.parseInt(strArr[1], 16))) && (iM = M(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair<>(Integer.valueOf(iM), 0);
            }
        } catch (NumberFormatException unused) {
            l.a("Ignoring malformed MP4A codec string: ", str, "CodecSpecificDataUtil");
        }
        return null;
    }

    @androidx.annotation.q0
    private static Pair<Integer, Integer> v(String str, String[] strArr) {
        if (strArr.length != 4) {
            l.a("Ignoring malformed AC-4 codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        try {
            int i10 = Integer.parseInt(strArr[1]);
            int i11 = Integer.parseInt(strArr[2]);
            int i12 = Integer.parseInt(strArr[3]);
            int iA = a(i10, i11);
            if (iA != -1) {
                int iB = b(i12);
                if (iB != -1) {
                    return new Pair<>(Integer.valueOf(iA), Integer.valueOf(iB));
                }
                androidx.media3.common.audio.g.a("Unknown AC-4 level: ", i12, "CodecSpecificDataUtil");
                return null;
            }
            c0.n("CodecSpecificDataUtil", "Unknown AC-4 profile: " + i10 + "." + i11);
            return null;
        } catch (NumberFormatException unused) {
            l.a("Ignoring malformed AC-4 codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
    }

    @androidx.annotation.q0
    private static Pair<Integer, Integer> w(String str, String[] strArr) {
        int i10;
        if (strArr.length < 4) {
            l.a("Ignoring malformed APV codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        try {
            int i11 = Integer.parseInt(strArr[1].substring(4));
            int i12 = Integer.parseInt(strArr[2].substring(4));
            int i13 = Integer.parseInt(strArr[3].substring(4));
            if (i11 == 33) {
                i10 = 1;
            } else {
                if (i11 != 44) {
                    androidx.media3.common.audio.g.a("Ignoring invalid APV profile: ", i11, "CodecSpecificDataUtil");
                    return null;
                }
                i10 = 8192;
            }
            int i14 = (i12 / 30) * 2;
            if (i12 % 30 == 0) {
                i14--;
            }
            return new Pair<>(Integer.valueOf(i10), Integer.valueOf((1 << i13) | (256 << (i14 - 1))));
        } catch (NumberFormatException e10) {
            c0.o("CodecSpecificDataUtil", "Ignoring malformed APV codec string: " + str, e10);
            return null;
        }
    }

    @androidx.annotation.q0
    private static Pair<Integer, Integer> x(String str, String[] strArr, @androidx.annotation.q0 androidx.media3.common.a0 a0Var) {
        int i10;
        if (strArr.length < 4) {
            l.a("Ignoring malformed AV1 codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        try {
            int i11 = Integer.parseInt(strArr[1]);
            int i12 = Integer.parseInt(strArr[2].substring(0, 2));
            int i13 = Integer.parseInt(strArr[3]);
            if (i11 != 0) {
                androidx.media3.common.audio.g.a("Unknown AV1 profile: ", i11, "CodecSpecificDataUtil");
                return null;
            }
            if (i13 != 8 && i13 != 10) {
                androidx.media3.common.audio.g.a("Unknown AV1 bit depth: ", i13, "CodecSpecificDataUtil");
                return null;
            }
            int i14 = i13 != 8 ? (a0Var == null || !(a0Var.f47589d != null || (i10 = a0Var.f47588c) == 7 || i10 == 6)) ? 2 : 4096 : 1;
            int iC = c(i12);
            if (iC != -1) {
                return new Pair<>(Integer.valueOf(i14), Integer.valueOf(iC));
            }
            androidx.media3.common.audio.g.a("Unknown AV1 level: ", i12, "CodecSpecificDataUtil");
            return null;
        } catch (NumberFormatException unused) {
            l.a("Ignoring malformed AV1 codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
    }

    @androidx.annotation.q0
    private static Pair<Integer, Integer> y(String str, String[] strArr) {
        int i10;
        int i11;
        if (strArr.length < 2) {
            l.a("Ignoring malformed AVC codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i11 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i10 = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    c0.n("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str);
                    return null;
                }
                int i12 = Integer.parseInt(strArr[1]);
                i10 = Integer.parseInt(strArr[2]);
                i11 = i12;
            }
            int iE = e(i11);
            if (iE == -1) {
                androidx.media3.common.audio.g.a("Unknown AVC profile: ", i11, "CodecSpecificDataUtil");
                return null;
            }
            int iD = d(i10);
            if (iD != -1) {
                return new Pair<>(Integer.valueOf(iE), Integer.valueOf(iD));
            }
            androidx.media3.common.audio.g.a("Unknown AVC level: ", i10, "CodecSpecificDataUtil");
            return null;
        } catch (NumberFormatException unused) {
            l.a("Ignoring malformed AVC codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @androidx.annotation.q0
    public static Pair<Integer, Integer> z(androidx.media3.common.m0 m0Var) {
        byte b10 = 0;
        String str = m0Var.f48323k;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(m0Var.f48328p)) {
            return B(m0Var.f48323k, strArrSplit);
        }
        String str2 = strArrSplit[0];
        str2.getClass();
        switch (str2.hashCode()) {
            case 2986313:
                if (!str2.equals("ac-4")) {
                    b10 = -1;
                }
                break;
            case 3001066:
                b10 = !str2.equals("apv1") ? (byte) -1 : (byte) 1;
                break;
            case 3004662:
                b10 = !str2.equals("av01") ? (byte) -1 : (byte) 2;
                break;
            case 3006243:
                b10 = !str2.equals("avc1") ? (byte) -1 : (byte) 3;
                break;
            case 3006244:
                b10 = !str2.equals("avc2") ? (byte) -1 : (byte) 4;
                break;
            case 3199032:
                b10 = !str2.equals("hev1") ? (byte) -1 : (byte) 5;
                break;
            case 3214780:
                b10 = !str2.equals("hvc1") ? (byte) -1 : (byte) 6;
                break;
            case 3224753:
                b10 = !str2.equals("iamf") ? (byte) -1 : (byte) 7;
                break;
            case 3356560:
                b10 = !str2.equals("mp4a") ? (byte) -1 : (byte) 8;
                break;
            case 3475740:
                b10 = !str2.equals("s263") ? (byte) -1 : (byte) 9;
                break;
            case 3624515:
                b10 = !str2.equals("vp09") ? (byte) -1 : (byte) 10;
                break;
            case 3631854:
                b10 = !str2.equals("vvc1") ? (byte) -1 : com.google.common.base.c.f81822m;
                break;
            case 3632040:
                b10 = !str2.equals("vvi1") ? (byte) -1 : com.google.common.base.c.f81823n;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                return v(m0Var.f48323k, strArrSplit);
            case 1:
                return w(m0Var.f48323k, strArrSplit);
            case 2:
                return x(m0Var.f48323k, strArrSplit, m0Var.F);
            case 3:
            case 4:
                return y(m0Var.f48323k, strArrSplit);
            case 5:
            case 6:
                return D(m0Var.f48323k, strArrSplit, m0Var.F);
            case 7:
                return E(m0Var.f48323k, strArrSplit);
            case 8:
                return u(m0Var.f48323k, strArrSplit);
            case 9:
                return C(m0Var.f48323k, strArrSplit);
            case 10:
                return I(m0Var.f48323k, strArrSplit);
            case 11:
            case 12:
                return J(m0Var.f48323k, strArrSplit, m0Var.F);
            default:
                return null;
        }
    }
}