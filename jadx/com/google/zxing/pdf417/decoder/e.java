package com.google.zxing.pdf417.decoder;

import com.google.zxing.FormatException;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: DecodedBitStreamParser.java */
/* JADX INFO: loaded from: classes5.dex */
final class e {
    private static final char[] A = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();
    private static final char[] B = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();
    private static final BigInteger[] C;
    private static final int D = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f91035a = 900;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f91036b = 901;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f91037c = 902;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f91038d = 924;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f91039e = 925;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f91040f = 926;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f91041g = 927;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f91042h = 928;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f91043i = 923;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f91044j = 922;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f91045k = 913;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f91046l = 15;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f91047m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f91048n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f91049o = 2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f91050p = 3;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f91051q = 4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f91052r = 5;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f91053s = 6;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f91054t = 25;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f91055u = 27;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f91056v = 27;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f91057w = 28;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f91058x = 28;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f91059y = 29;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f91060z = 29;

    /* JADX INFO: compiled from: DecodedBitStreamParser.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f91061a;

        static {
            int[] iArr = new int[b.values().length];
            f91061a = iArr;
            try {
                iArr[b.ALPHA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f91061a[b.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f91061a[b.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f91061a[b.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f91061a[b.ALPHA_SHIFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f91061a[b.PUNCT_SHIFT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: DecodedBitStreamParser.java */
    private enum b {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        C = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = bigIntegerValueOf;
        int i10 = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = C;
            if (i10 >= bigIntegerArr2.length) {
                return;
            }
            bigIntegerArr2[i10] = bigIntegerArr2[i10 - 1].multiply(bigIntegerValueOf);
            i10++;
        }
    }

    private e() {
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:36:0x0089. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0043 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:217)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:68)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:282)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:65)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:282)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:65)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int a(int r19, int[] r20, java.nio.charset.Charset r21, int r22, java.lang.StringBuilder r23) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.e.a(int, int[], java.nio.charset.Charset, int, java.lang.StringBuilder):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static com.google.zxing.common.e b(int[] iArr, String str) throws FormatException {
        int iG;
        StringBuilder sb2 = new StringBuilder(iArr.length << 1);
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        int i10 = iArr[1];
        l7.c cVar = new l7.c();
        int i11 = 2;
        while (i11 < iArr[0]) {
            if (i10 != f91045k) {
                switch (i10) {
                    case 900:
                        iG = g(iArr, i11, sb2);
                        break;
                    case 901:
                        iG = a(i10, iArr, charsetForName, i11, sb2);
                        break;
                    case 902:
                        iG = f(iArr, i11, sb2);
                        break;
                    default:
                        switch (i10) {
                            case f91044j /* 922 */:
                            case f91043i /* 923 */:
                                throw FormatException.a();
                            case f91038d /* 924 */:
                                break;
                            case f91039e /* 925 */:
                                iG = i11 + 1;
                                break;
                            case f91040f /* 926 */:
                                iG = i11 + 2;
                                break;
                            case f91041g /* 927 */:
                                iG = i11 + 1;
                                charsetForName = Charset.forName(com.google.zxing.common.d.b(iArr[i11]).name());
                                break;
                            case 928:
                                iG = d(iArr, i11, cVar);
                                break;
                            default:
                                iG = g(iArr, i11 - 1, sb2);
                                break;
                        }
                        break;
                }
            } else {
                iG = i11 + 1;
                sb2.append((char) iArr[i11]);
            }
            if (iG >= iArr.length) {
                throw FormatException.a();
            }
            i11 = iG + 1;
            i10 = iArr[iG];
        }
        if (sb2.length() == 0) {
            throw FormatException.a();
        }
        com.google.zxing.common.e eVar = new com.google.zxing.common.e(null, sb2.toString(), null, str);
        eVar.o(cVar);
        return eVar;
    }

    private static String c(int[] iArr, int i10) throws FormatException {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i11 = 0; i11 < i10; i11++) {
            bigIntegerAdd = bigIntegerAdd.add(C[(i10 - i11) - 1].multiply(BigInteger.valueOf(iArr[i11])));
        }
        String string = bigIntegerAdd.toString();
        if (string.charAt(0) == '1') {
            return string.substring(1);
        }
        throw FormatException.a();
    }

    static int d(int[] iArr, int i10, l7.c cVar) throws FormatException {
        if (i10 + 2 > iArr[0]) {
            throw FormatException.a();
        }
        int[] iArr2 = new int[2];
        int i11 = 0;
        while (i11 < 2) {
            iArr2[i11] = iArr[i10];
            i11++;
            i10++;
        }
        cVar.t(Integer.parseInt(c(iArr2, 2)));
        StringBuilder sb2 = new StringBuilder();
        int iG = g(iArr, i10, sb2);
        cVar.n(sb2.toString());
        int i12 = iArr[iG] == f91043i ? iG + 1 : -1;
        while (iG < iArr[0]) {
            int i13 = iArr[iG];
            if (i13 == f91044j) {
                iG++;
                cVar.q(true);
            } else {
                if (i13 != f91043i) {
                    throw FormatException.a();
                }
                switch (iArr[iG + 1]) {
                    case 0:
                        StringBuilder sb3 = new StringBuilder();
                        iG = g(iArr, iG + 2, sb3);
                        cVar.o(sb3.toString());
                        break;
                    case 1:
                        StringBuilder sb4 = new StringBuilder();
                        iG = f(iArr, iG + 2, sb4);
                        cVar.s(Integer.parseInt(sb4.toString()));
                        break;
                    case 2:
                        StringBuilder sb5 = new StringBuilder();
                        iG = f(iArr, iG + 2, sb5);
                        cVar.v(Long.parseLong(sb5.toString()));
                        break;
                    case 3:
                        StringBuilder sb6 = new StringBuilder();
                        iG = g(iArr, iG + 2, sb6);
                        cVar.u(sb6.toString());
                        break;
                    case 4:
                        StringBuilder sb7 = new StringBuilder();
                        iG = g(iArr, iG + 2, sb7);
                        cVar.l(sb7.toString());
                        break;
                    case 5:
                        StringBuilder sb8 = new StringBuilder();
                        iG = f(iArr, iG + 2, sb8);
                        cVar.p(Long.parseLong(sb8.toString()));
                        break;
                    case 6:
                        StringBuilder sb9 = new StringBuilder();
                        iG = f(iArr, iG + 2, sb9);
                        cVar.m(Integer.parseInt(sb9.toString()));
                        break;
                    default:
                        throw FormatException.a();
                }
            }
        }
        if (i12 != -1) {
            int i14 = iG - i12;
            if (cVar.k()) {
                i14--;
            }
            cVar.r(Arrays.copyOfRange(iArr, i12, i14 + i12));
        }
        return iG;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void e(int[] iArr, int[] iArr2, int i10, StringBuilder sb2) {
        b bVar;
        int i11;
        b bVar2 = b.ALPHA;
        b bVar3 = bVar2;
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = iArr[i12];
            int i14 = a.f91061a[bVar2.ordinal()];
            char c10 = StringUtil.SPACE;
            switch (i14) {
                case 1:
                    if (i13 < 26) {
                        i11 = i13 + 65;
                        c10 = (char) i11;
                    } else {
                        if (i13 == 900) {
                            bVar2 = b.ALPHA;
                        } else if (i13 != f91045k) {
                            switch (i13) {
                                case 27:
                                    bVar2 = b.LOWER;
                                    break;
                                case 28:
                                    bVar2 = b.MIXED;
                                    break;
                                case 29:
                                    bVar = b.PUNCT_SHIFT;
                                    b bVar4 = bVar;
                                    bVar3 = bVar2;
                                    bVar2 = bVar4;
                                    break;
                            }
                        } else {
                            sb2.append((char) iArr2[i12]);
                        }
                        c10 = 0;
                    }
                    break;
                case 2:
                    if (i13 < 26) {
                        i11 = i13 + 97;
                        c10 = (char) i11;
                    } else {
                        if (i13 == 900) {
                            bVar2 = b.ALPHA;
                        } else if (i13 != f91045k) {
                            switch (i13) {
                                case 27:
                                    bVar = b.ALPHA_SHIFT;
                                    b bVar42 = bVar;
                                    bVar3 = bVar2;
                                    bVar2 = bVar42;
                                    break;
                                case 28:
                                    bVar2 = b.MIXED;
                                    break;
                                case 29:
                                    bVar = b.PUNCT_SHIFT;
                                    b bVar422 = bVar;
                                    bVar3 = bVar2;
                                    bVar2 = bVar422;
                                    break;
                            }
                        } else {
                            sb2.append((char) iArr2[i12]);
                        }
                        c10 = 0;
                    }
                    break;
                case 3:
                    if (i13 < 25) {
                        c10 = B[i13];
                    } else if (i13 == 900) {
                        bVar2 = b.ALPHA;
                        c10 = 0;
                    } else {
                        if (i13 != f91045k) {
                            switch (i13) {
                                case 25:
                                    bVar2 = b.PUNCT;
                                    break;
                                case 27:
                                    bVar2 = b.LOWER;
                                    break;
                                case 29:
                                    bVar = b.PUNCT_SHIFT;
                                    b bVar4222 = bVar;
                                    bVar3 = bVar2;
                                    bVar2 = bVar4222;
                                    break;
                            }
                        } else {
                            sb2.append((char) iArr2[i12]);
                        }
                        c10 = 0;
                    }
                    break;
                case 4:
                    if (i13 < 29) {
                        c10 = A[i13];
                    } else {
                        if (i13 == 29 || i13 == 900) {
                            bVar2 = b.ALPHA;
                        } else if (i13 == f91045k) {
                            sb2.append((char) iArr2[i12]);
                        }
                        c10 = 0;
                    }
                    break;
                case 5:
                    if (i13 < 26) {
                        c10 = (char) (i13 + 65);
                    } else if (i13 != 26) {
                        bVar2 = i13 != 900 ? bVar3 : b.ALPHA;
                        c10 = 0;
                    }
                    bVar2 = bVar3;
                    break;
                case 6:
                    if (i13 < 29) {
                        c10 = A[i13];
                    } else if (i13 == 29 || i13 == 900) {
                        bVar2 = b.ALPHA;
                        c10 = 0;
                    } else {
                        if (i13 == f91045k) {
                            sb2.append((char) iArr2[i12]);
                        }
                        c10 = 0;
                    }
                    bVar2 = bVar3;
                    break;
                default:
                    c10 = 0;
                    break;
            }
            if (c10 != 0) {
                sb2.append(c10);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x003a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0007 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int f(int[] iArr, int i10, StringBuilder sb2) throws FormatException {
        int[] iArr2 = new int[15];
        boolean z10 = false;
        int i11 = 0;
        while (true) {
            int i12 = iArr[0];
            if (i10 < i12 && !z10) {
                int i13 = i10 + 1;
                int i14 = iArr[i10];
                if (i13 == i12) {
                    z10 = true;
                }
                if (i14 < 900) {
                    iArr2[i11] = i14;
                    i11++;
                } else {
                    if (i14 != 900 && i14 != 901 && i14 != 928) {
                        switch (i14) {
                            case f91044j /* 922 */:
                            case f91043i /* 923 */:
                            case f91038d /* 924 */:
                                z10 = true;
                                break;
                        }
                    } else {
                        z10 = true;
                    }
                    if (i11 % 15 != 0 || i14 == 902 || z10) {
                        if (i11 <= 0) {
                            sb2.append(c(iArr2, i11));
                            i11 = 0;
                        }
                    }
                }
                i10 = i13;
                if (i11 % 15 != 0) {
                }
                if (i11 <= 0) {
                }
            }
        }
        return i10;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0033. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0036. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Unknown Source)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    private static int g(int[] r10, int r11, java.lang.StringBuilder r12) {
        /*
            r0 = 0
            r1 = r10[r0]
            int r2 = r1 - r11
            r3 = 1
            int r2 = r2 << r3
            int[] r2 = new int[r2]
            int r1 = r1 - r11
            int r1 = r1 << r3
            int[] r1 = new int[r1]
            r4 = r0
            r5 = r4
        Lf:
            r6 = r10[r0]
            if (r11 >= r6) goto L4d
            if (r4 != 0) goto L4d
            int r6 = r11 + 1
            r7 = r10[r11]
            r8 = 900(0x384, float:1.261E-42)
            if (r7 >= r8) goto L2b
            int r11 = r7 / 30
            r2[r5] = r11
            int r11 = r5 + 1
            int r7 = r7 % 30
            r2[r11] = r7
            int r5 = r5 + 2
        L29:
            r11 = r6
            goto Lf
        L2b:
            r9 = 913(0x391, float:1.28E-42)
            if (r7 == r9) goto L42
            r9 = 928(0x3a0, float:1.3E-42)
            if (r7 == r9) goto L40
            switch(r7) {
                case 900: goto L3a;
                case 901: goto L40;
                case 902: goto L40;
                default: goto L36;
            }
        L36:
            switch(r7) {
                case 922: goto L40;
                case 923: goto L40;
                case 924: goto L40;
                default: goto L39;
            }
        L39:
            goto L29
        L3a:
            int r11 = r5 + 1
            r2[r5] = r8
            r5 = r11
            goto L29
        L40:
            r4 = r3
            goto Lf
        L42:
            r2[r5] = r9
            int r11 = r11 + 2
            r6 = r10[r6]
            r1[r5] = r6
            int r5 = r5 + 1
            goto Lf
        L4d:
            e(r2, r1, r5, r12)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.e.g(int[], int, java.lang.StringBuilder):int");
    }
}