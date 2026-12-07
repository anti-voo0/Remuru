package net.time4j.format.expert;

import androidx.camera.core.impl.r3;
import androidx.collection.n3;
import com.amap.api.services.core.AMapException;
import java.io.IOException;
import java.util.Set;

/* JADX INFO: compiled from: NumberProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
class u<V> implements i<V> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f113775o = {9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final /* synthetic */ boolean f113776p = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final net.time4j.engine.q<V> f113777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f113778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f113779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f113780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b0 f113781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f113782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f113783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final net.time4j.format.g f113784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f113785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final char f113786j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final net.time4j.format.j f113787k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f113788l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f113789m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f113790n;

    /* JADX INFO: compiled from: NumberProcessor.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113791a;

        static {
            int[] iArr = new int[b0.values().length];
            f113791a = iArr;
            try {
                iArr[b0.SHOW_ALWAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113791a[b0.SHOW_WHEN_BIG_NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    u(net.time4j.engine.q<V> qVar, boolean z10, int i10, int i11, b0 b0Var, boolean z11) {
        this(qVar, z10, i10, i11, b0Var, z11, 0, '0', net.time4j.format.j.ARABIC, net.time4j.format.g.SMART, 0, false);
    }

    private static void g(int i10, Appendable appendable, char c10) throws IOException {
        int i11 = (i10 * org.objectweb.asm.w.P1) >>> 10;
        appendable.append((char) (i11 + c10));
        appendable.append((char) ((i10 - ((i11 << 3) + (i11 << 1))) + c10));
    }

    private int h(net.time4j.format.j jVar) {
        if (!jVar.l()) {
            return 100;
        }
        Class type = this.f113777a.getType();
        if (type == Integer.class) {
            return 10;
        }
        return type == Long.class ? 18 : 9;
    }

    private static int i(int i10) {
        int i11 = 0;
        while (i10 > f113775o[i11]) {
            i11++;
        }
        return i11 + 1;
    }

    @Override // net.time4j.format.expert.i
    public net.time4j.engine.q<V> a() {
        return this.f113777a;
    }

    @Override // net.time4j.format.expert.i
    public i<V> b(net.time4j.engine.q<V> qVar) {
        return (this.f113782f || this.f113777a == qVar) ? this : new u(qVar, this.f113778b, this.f113779c, this.f113780d, this.f113781e, false);
    }

    @Override // net.time4j.format.expert.i
    public i<V> c(c<?> cVar, net.time4j.engine.d dVar, int i10) {
        char c10;
        char cCharAt;
        net.time4j.engine.c cVar2 = net.time4j.format.a.f113530l;
        net.time4j.format.j jVar = net.time4j.format.j.ARABIC;
        net.time4j.format.j jVar2 = (net.time4j.format.j) dVar.b(cVar2, jVar);
        net.time4j.engine.c cVar3 = net.time4j.format.a.f113531m;
        boolean z10 = false;
        if (dVar.c(cVar3)) {
            cCharAt = ((Character) dVar.a(cVar3)).charValue();
        } else {
            if (!jVar2.l()) {
                c10 = '0';
                int iIntValue = ((Integer) dVar.b(net.time4j.format.a.f113537s, 0)).intValue();
                if (jVar2 == jVar && c10 == '0' && this.f113778b && iIntValue == 0 && this.f113777a.getType() == Integer.class && !this.f113783g) {
                    z10 = true;
                }
                return new u(this.f113777a, this.f113778b, this.f113779c, this.f113780d, this.f113781e, this.f113782f, i10, c10, jVar2, (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART), iIntValue, z10);
            }
            cCharAt = jVar2.j().charAt(0);
        }
        c10 = cCharAt;
        int iIntValue2 = ((Integer) dVar.b(net.time4j.format.a.f113537s, 0)).intValue();
        if (jVar2 == jVar) {
            z10 = true;
        }
        return new u(this.f113777a, this.f113778b, this.f113779c, this.f113780d, this.f113781e, this.f113782f, i10, c10, jVar2, (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART), iIntValue2, z10);
    }

    @Override // net.time4j.format.expert.i
    public void d(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, x<?> xVar, boolean z10) {
        int i10;
        net.time4j.format.j jVar;
        char cCharAt;
        int i11;
        boolean z11;
        net.time4j.format.j jVar2;
        char c10;
        net.time4j.format.g gVar;
        boolean z12;
        int i12;
        int iMin;
        boolean z13;
        boolean z14;
        int i13;
        int i14;
        long jO;
        int i15;
        int length = charSequence.length();
        int iF = wVar.f();
        if (z10 && this.f113790n) {
            if (iF >= length) {
                wVar.l(iF, "Missing digits for: " + this.f113777a.name());
                wVar.o();
                return;
            }
            char cCharAt2 = charSequence.charAt(iF);
            if (cCharAt2 == '-' || cCharAt2 == '+') {
                wVar.l(iF, "Sign not allowed due to sign policy.");
                return;
            }
            int i16 = this.f113779c + iF;
            int iMin2 = Math.min(length, i16);
            int i17 = iF;
            long j10 = 0;
            while (i17 < iMin2) {
                int iCharAt = charSequence.charAt(i17) - '0';
                if (iCharAt < 0 || iCharAt > 9) {
                    break;
                }
                j10 = (j10 * 10) + ((long) iCharAt);
                i17++;
            }
            if (j10 > n3.f6103c) {
                wVar.l(iF, "Parsed number does not fit into an integer: " + j10);
                return;
            }
            if (i17 >= i16) {
                xVar.M(this.f113777a, (int) j10);
                wVar.m(i17);
                return;
            } else {
                if (i17 == iF) {
                    wVar.l(iF, "Digit expected.");
                    return;
                }
                wVar.l(iF, "Not enough digits found for: " + this.f113777a.name());
                return;
            }
        }
        int iIntValue = z10 ? this.f113788l : ((Integer) dVar.b(net.time4j.format.a.f113537s, 0)).intValue();
        if (iIntValue > 0) {
            length -= iIntValue;
        }
        if (iF >= length) {
            wVar.l(iF, "Missing digits for: " + this.f113777a.name());
            wVar.o();
            return;
        }
        if (this.f113783g) {
            net.time4j.engine.q<V> qVar = this.f113777a;
            if (qVar instanceof ec.a) {
                Integer numF = ((ec.a) ec.a.class.cast(qVar)).F(charSequence, wVar.e(), dVar, xVar);
                if (wVar.i()) {
                    wVar.l(wVar.c(), "Unparseable element: " + this.f113777a.name());
                    return;
                }
                if (numF == null) {
                    wVar.l(iF, "No interpretable value.");
                    return;
                } else {
                    xVar.N(this.f113777a, numF);
                    return;
                }
            }
        }
        if (z10) {
            net.time4j.format.j jVar3 = this.f113787k;
            boolean zL = jVar3.l();
            int i18 = this.f113789m;
            i10 = iIntValue;
            cCharAt = this.f113786j;
            i11 = i18;
            z11 = zL;
            jVar2 = jVar3;
        } else {
            i10 = iIntValue;
            net.time4j.format.j jVar4 = (net.time4j.format.j) dVar.b(net.time4j.format.a.f113530l, net.time4j.format.j.ARABIC);
            boolean zL2 = jVar4.l();
            int iH = h(jVar4);
            net.time4j.engine.c cVar = net.time4j.format.a.f113531m;
            if (dVar.c(cVar)) {
                cCharAt = ((Character) dVar.a(cVar)).charValue();
                jVar = jVar4;
            } else if (zL2) {
                jVar = jVar4;
                cCharAt = jVar4.j().charAt(0);
            } else {
                jVar = jVar4;
                cCharAt = '0';
            }
            i11 = iH;
            z11 = zL2;
            jVar2 = jVar;
        }
        if (z10) {
            gVar = this.f113784h;
            c10 = cCharAt;
        } else {
            c10 = cCharAt;
            gVar = (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART);
        }
        if (!z11 || (!this.f113778b && gVar.a())) {
            z12 = true;
            i12 = 1;
            iMin = i11;
        } else {
            int i19 = this.f113779c;
            z12 = true;
            iMin = this.f113780d;
            i12 = i19;
        }
        char cCharAt3 = charSequence.charAt(iF);
        boolean z15 = z11;
        if (cCharAt3 != '-' && cCharAt3 != '+') {
            if (this.f113781e == b0.SHOW_ALWAYS && gVar.c()) {
                wVar.l(iF, "Missing sign of number.");
                return;
            }
            z13 = false;
        } else if (this.f113781e == b0.SHOW_NEVER && (this.f113778b || gVar.c())) {
            wVar.l(iF, "Sign not allowed due to sign policy.");
            return;
        } else if (this.f113781e == b0.SHOW_WHEN_NEGATIVE && cCharAt3 == '+' && gVar.c()) {
            wVar.l(iF, "Positive sign not allowed due to sign policy.");
            return;
        } else {
            z13 = cCharAt3 == '-' ? z12 : false;
            iF++;
        }
        int i20 = iF;
        if (iF >= length) {
            wVar.l(i20, "Missing digits for: " + this.f113777a.name());
            return;
        }
        if (this.f113778b || this.f113785i <= 0 || i10 > 0) {
            z14 = z13;
            i13 = iF;
        } else {
            if (z15) {
                int i21 = iF;
                i15 = 0;
                while (true) {
                    if (i21 >= length) {
                        z14 = z13;
                        i13 = iF;
                        break;
                    }
                    z14 = z13;
                    int iCharAt2 = charSequence.charAt(i21) - c10;
                    i13 = iF;
                    if (iCharAt2 < 0 || iCharAt2 > 9) {
                        break;
                    }
                    i15++;
                    i21++;
                    iF = i13;
                    z13 = z14;
                }
            } else {
                z14 = z13;
                i13 = iF;
                i15 = 0;
                for (int i22 = i13; i22 < length && jVar2.h(charSequence.charAt(i22)); i22++) {
                    i15++;
                }
            }
            iMin = Math.min(iMin, i15 - this.f113785i);
        }
        int i23 = i13 + i12;
        int iMin3 = Math.min(length, i13 + iMin);
        if (z15) {
            jO = 0;
            i14 = i13;
            while (i14 < iMin3) {
                int iCharAt3 = charSequence.charAt(i14) - c10;
                if (iCharAt3 < 0 || iCharAt3 > 9) {
                    break;
                }
                jO = (jO * 10) + ((long) iCharAt3);
                i14++;
            }
        } else {
            i14 = i13;
            int i24 = 0;
            while (i14 < iMin3 && jVar2.h(charSequence.charAt(i14))) {
                i24++;
                i14++;
            }
            if (i24 > 0) {
                try {
                    jO = jVar2.o(charSequence.subSequence(i14 - i24, i14).toString(), gVar);
                } catch (NumberFormatException e10) {
                    wVar.l(i20, e10.getMessage());
                    return;
                }
            } else {
                jO = 0;
            }
        }
        Class type = this.f113777a.getType();
        if (jO > n3.f6103c && type == Integer.class) {
            wVar.l(i20, "Parsed number does not fit into an integer: " + jO);
            return;
        }
        if (i14 < i23) {
            if (i14 == i20) {
                wVar.l(i20, "Digit expected.");
                return;
            } else if (this.f113778b || !gVar.a()) {
                wVar.l(i20, "Not enough digits found for: " + this.f113777a.name());
                return;
            }
        }
        if (z14) {
            if (jO == 0 && gVar.c()) {
                wVar.l(i20 - 1, "Negative zero is not allowed.");
                return;
            }
            jO = -jO;
        } else if (this.f113781e == b0.SHOW_WHEN_BIG_NUMBER && gVar.c() && z15) {
            if (cCharAt3 == '+' && i14 <= i23) {
                wVar.l(i20 - 1, "Positive sign only allowed for big number.");
            } else if (cCharAt3 != '+' && i14 > i23) {
                wVar.l(i20, "Positive sign must be present for big number.");
            }
        }
        if (type == Integer.class) {
            xVar.M(this.f113777a, (int) jO);
        } else if (type == Long.class) {
            xVar.N(this.f113777a, Long.valueOf(jO));
        } else if (this.f113777a == net.time4j.l0.f114070t) {
            xVar.M(net.time4j.l0.f114071u, (int) jO);
        } else {
            if (!Enum.class.isAssignableFrom(type)) {
                throw new IllegalArgumentException("Not parseable: " + this.f113777a);
            }
            net.time4j.engine.q<V> qVar2 = this.f113777a;
            if (!(qVar2 instanceof net.time4j.format.l ? ((net.time4j.format.l) qVar2).L0(xVar, (int) jO) : false)) {
                if (cCharAt3 == '-' || cCharAt3 == '+') {
                    i20--;
                }
                wVar.l(i20, "[" + this.f113777a.name() + "] No enum found for value: " + jO);
                return;
            }
        }
        wVar.m(i14);
    }

    @Override // net.time4j.format.expert.i
    public boolean e() {
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (this.f113777a.equals(uVar.f113777a) && this.f113778b == uVar.f113778b && this.f113779c == uVar.f113779c && this.f113780d == uVar.f113780d && this.f113781e == uVar.f113781e && this.f113782f == uVar.f113782f) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02c9 A[ADDED_TO_REGION] */
    @Override // net.time4j.format.expert.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int f(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, Set<h> set, boolean z10) throws IOException {
        net.time4j.format.j jVar;
        char cCharValue;
        boolean z11;
        int iE;
        int iAbs;
        boolean z12;
        int i10;
        boolean z13;
        int i11;
        int length;
        int length2 = appendable instanceof CharSequence ? ((CharSequence) appendable).length() : -1;
        if (z10) {
            jVar = this.f113787k;
            cCharValue = this.f113786j;
        } else {
            jVar = (net.time4j.format.j) dVar.b(net.time4j.format.a.f113530l, net.time4j.format.j.ARABIC);
            net.time4j.engine.c cVar = net.time4j.format.a.f113531m;
            cCharValue = dVar.c(cVar) ? ((Character) dVar.a(cVar)).charValue() : jVar.l() ? jVar.j().charAt(0) : '0';
        }
        if (z10 && this.f113790n) {
            int iS = pVar.s(this.f113777a);
            if (iS < 0) {
                if (iS != Integer.MIN_VALUE) {
                    throw new IllegalArgumentException("Negative value not allowed according to sign policy.");
                }
                return -1;
            }
            int i12 = i(iS);
            if (i12 > this.f113780d) {
                StringBuilder sb2 = new StringBuilder("Element ");
                sb2.append(this.f113777a.name());
                sb2.append(" cannot be printed as the formatted value ");
                sb2.append(iS);
                sb2.append(" exceeds the maximum width of ");
                throw new IllegalArgumentException(android.support.v4.media.b.a(sb2, this.f113780d, "."));
            }
            int i13 = this.f113779c - i12;
            int i14 = 0;
            for (int i15 = 0; i15 < i13; i15++) {
                appendable.append('0');
                i14++;
            }
            if (i12 == 2) {
                g(iS, appendable, '0');
            } else if (i12 == 1) {
                appendable.append((char) (iS + 48));
            } else if (iS >= 2000 && iS < 2100) {
                appendable.append('2');
                appendable.append('0');
                g(iS - 2000, appendable, '0');
            } else if (iS < 1900 || iS >= 2000) {
                appendable.append(Integer.toString(iS));
            } else {
                appendable.append('1');
                appendable.append('9');
                g(iS - AMapException.f71899s3, appendable, '0');
            }
            length = i14 + i12;
            if (length2 != -1) {
            }
            return length;
        }
        if (this.f113783g) {
            net.time4j.engine.q<V> qVar = this.f113777a;
            if (qVar instanceof ec.a) {
                ec.a aVar = (ec.a) ec.a.class.cast(qVar);
                StringBuilder sb3 = new StringBuilder();
                aVar.D0(pVar, sb3, dVar, jVar, cCharValue, this.f113779c, this.f113780d);
                appendable.append(sb3.toString());
                length = sb3.length();
            }
            if (length2 != -1 && length > 0 && set != null) {
                set.add(new h(this.f113777a, length2, length2 + length));
            }
            return length;
        }
        char cCharAt = jVar.j().charAt(0);
        Class type = this.f113777a.getType();
        boolean zL = jVar.l();
        String string = null;
        if (type == Integer.class) {
            int iS2 = pVar.s(this.f113777a);
            if (iS2 != Integer.MIN_VALUE) {
                z12 = iS2 < 0;
                iAbs = Math.abs(iS2);
                i10 = i(iAbs);
            }
            return -1;
        }
        if (type == Long.class) {
            long jLongValue = ((Long) Long.class.cast(pVar.v(this.f113777a))).longValue();
            z12 = jLongValue < 0;
            string = jLongValue == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(jLongValue));
            i10 = string.length();
            cCharAt = '0';
            iAbs = Integer.MIN_VALUE;
        } else {
            if (!Enum.class.isAssignableFrom(type)) {
                throw new IllegalArgumentException("Not formattable: " + this.f113777a);
            }
            net.time4j.engine.q<V> qVar2 = this.f113777a;
            if (qVar2 instanceof net.time4j.format.l) {
                iE = ((net.time4j.format.l) this.f113777a).E(pVar.v(qVar2), pVar, dVar);
                z11 = iE < 0;
            } else {
                z11 = false;
                iE = Integer.MIN_VALUE;
            }
            if (iE == Integer.MIN_VALUE) {
                throw new IllegalArgumentException("Cannot print: " + this.f113777a);
            }
            iAbs = Math.abs(iE);
            z12 = z11;
            i10 = i(iAbs);
        }
        if (zL) {
            if (cCharValue != cCharAt) {
                int i16 = cCharValue - cCharAt;
                if (string == null) {
                    string = jVar.q(iAbs);
                }
                char[] charArray = string.toCharArray();
                z13 = z12;
                for (int i17 = 0; i17 < charArray.length; i17++) {
                    charArray[i17] = (char) (charArray[i17] + i16);
                }
                string = new String(charArray);
            } else {
                z13 = z12;
            }
            if (i10 > this.f113780d) {
                if (string == null) {
                    string = jVar.q(iAbs);
                }
                StringBuilder sb4 = new StringBuilder("Element ");
                sb4.append(this.f113777a.name());
                sb4.append(" cannot be printed as the formatted value ");
                sb4.append(string);
                sb4.append(" exceeds the maximum width of ");
                throw new IllegalArgumentException(android.support.v4.media.b.a(sb4, this.f113780d, "."));
            }
        } else {
            z13 = z12;
        }
        String str = string;
        if (!z13) {
            int i18 = a.f113791a[this.f113781e.ordinal()];
            if (i18 == 1) {
                appendable.append('+');
            } else {
                if (i18 != 2 || !zL || i10 <= this.f113779c) {
                    i11 = 0;
                    if (zL) {
                        int i19 = this.f113779c - i10;
                        int i20 = i11;
                        for (int i21 = 0; i21 < i19; i21++) {
                            appendable.append(cCharValue);
                            i20++;
                        }
                        i11 = i20;
                    }
                    if (str == null) {
                        appendable.append(str);
                        i10 = str.length();
                    } else if (!zL) {
                        i10 = jVar.p(iAbs, appendable);
                    } else if (i10 == 2) {
                        g(iAbs, appendable, cCharValue);
                    } else if (i10 == 1) {
                        appendable.append((char) (iAbs + cCharValue));
                    } else if (iAbs >= 2000 && iAbs < 2100) {
                        appendable.append((char) (cCharValue + 2));
                        appendable.append(cCharValue);
                        g(iAbs - 2000, appendable, cCharValue);
                    } else if (iAbs < 1900 || iAbs >= 2000) {
                        appendable.append(jVar.q(iAbs));
                    } else {
                        appendable.append((char) (cCharValue + 1));
                        appendable.append((char) (cCharValue + '\t'));
                        g(iAbs - AMapException.f71899s3, appendable, cCharValue);
                    }
                    length = i11 + i10;
                    if (length2 != -1) {
                        set.add(new h(this.f113777a, length2, length2 + length));
                    }
                    return length;
                }
                appendable.append('+');
            }
        } else {
            if (this.f113781e == b0.SHOW_NEVER) {
                throw new IllegalArgumentException("Negative value not allowed according to sign policy.");
            }
            appendable.append(org.objectweb.asm.signature.b.f117578c);
        }
        i11 = 1;
        if (zL) {
        }
        if (str == null) {
        }
        length = i11 + i10;
        if (length2 != -1) {
        }
        return length;
    }

    public int hashCode() {
        return (((this.f113780d * 10) + this.f113779c) * 31) + (this.f113777a.hashCode() * 7);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(getClass().getName());
        sb2.append("[element=");
        sb2.append(this.f113777a.name());
        sb2.append(", fixed-width-mode=");
        sb2.append(this.f113778b);
        sb2.append(", min-digits=");
        sb2.append(this.f113779c);
        sb2.append(", max-digits=");
        sb2.append(this.f113780d);
        sb2.append(", sign-policy=");
        sb2.append(this.f113781e);
        sb2.append(", protected-mode=");
        return r3.a(sb2, this.f113782f, ']');
    }

    private u(net.time4j.engine.q<V> qVar, boolean z10, int i10, int i11, b0 b0Var, boolean z11, int i12, char c10, net.time4j.format.j jVar, net.time4j.format.g gVar, int i13, boolean z12) {
        this.f113777a = qVar;
        this.f113778b = z10;
        this.f113779c = i10;
        this.f113780d = i11;
        this.f113781e = b0Var;
        this.f113782f = z11;
        this.f113790n = z12;
        if (qVar == null) {
            throw new NullPointerException("Missing element.");
        }
        if (b0Var == null) {
            throw new NullPointerException("Missing sign policy.");
        }
        if (i10 < 1) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Not positive: ", i10));
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Max smaller than min: ", i11, " < ", i10));
        }
        if (z10 && i10 != i11) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Variable width in fixed-width-mode: ", i11, " != ", i10));
        }
        if (z10 && b0Var != b0.SHOW_NEVER) {
            throw new IllegalArgumentException("Sign policy must be SHOW_NEVER in fixed-width-mode.");
        }
        int iH = h(jVar);
        if (jVar.l()) {
            if (i10 > iH) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Min digits out of range: ", i10));
            }
            if (i11 > iH) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Max digits out of range: ", i11));
            }
        }
        this.f113783g = qVar.name().equals("YEAR_OF_ERA");
        this.f113785i = i12;
        this.f113786j = c10;
        this.f113787k = jVar;
        this.f113784h = gVar;
        this.f113788l = i13;
        this.f113789m = iH;
    }
}