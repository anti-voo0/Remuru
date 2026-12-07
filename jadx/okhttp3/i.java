package okhttp3;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CipherSuite.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\n\u0010\u0007¨\u0006\f"}, d2 = {"Lokhttp3/i;", "", "", "javaName", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "toString", "Ljava/lang/String;", "e", "b", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class i {

    @qd.l
    @JvmField
    public static final i A;

    @qd.l
    @JvmField
    public static final i A0;

    @qd.l
    @JvmField
    public static final i B;

    @qd.l
    @JvmField
    public static final i B0;

    @qd.l
    @JvmField
    public static final i C;

    @qd.l
    @JvmField
    public static final i C0;

    @qd.l
    @JvmField
    public static final i D;

    @qd.l
    @JvmField
    public static final i D0;

    @qd.l
    @JvmField
    public static final i E;

    @qd.l
    @JvmField
    public static final i E0;

    @qd.l
    @JvmField
    public static final i F;

    @qd.l
    @JvmField
    public static final i F0;

    @qd.l
    @JvmField
    public static final i G;

    @qd.l
    @JvmField
    public static final i G0;

    @qd.l
    @JvmField
    public static final i H;

    @qd.l
    @JvmField
    public static final i H0;

    @qd.l
    @JvmField
    public static final i I;

    @qd.l
    @JvmField
    public static final i I0;

    @qd.l
    @JvmField
    public static final i J;

    @qd.l
    @JvmField
    public static final i J0;

    @qd.l
    @JvmField
    public static final i K;

    @qd.l
    @JvmField
    public static final i K0;

    @qd.l
    @JvmField
    public static final i L;

    @qd.l
    @JvmField
    public static final i L0;

    @qd.l
    @JvmField
    public static final i M;

    @qd.l
    @JvmField
    public static final i M0;

    @qd.l
    @JvmField
    public static final i N;

    @qd.l
    @JvmField
    public static final i N0;

    @qd.l
    @JvmField
    public static final i O;

    @qd.l
    @JvmField
    public static final i O0;

    @qd.l
    @JvmField
    public static final i P;

    @qd.l
    @JvmField
    public static final i P0;

    @qd.l
    @JvmField
    public static final i Q;

    @qd.l
    @JvmField
    public static final i Q0;

    @qd.l
    @JvmField
    public static final i R;

    @qd.l
    @JvmField
    public static final i R0;

    @qd.l
    @JvmField
    public static final i S;

    @qd.l
    @JvmField
    public static final i S0;

    @qd.l
    @JvmField
    public static final i T;

    @qd.l
    @JvmField
    public static final i T0;

    @qd.l
    @JvmField
    public static final i U;

    @qd.l
    @JvmField
    public static final i U0;

    @qd.l
    @JvmField
    public static final i V;

    @qd.l
    @JvmField
    public static final i V0;

    @qd.l
    @JvmField
    public static final i W;

    @qd.l
    @JvmField
    public static final i W0;

    @qd.l
    @JvmField
    public static final i X;

    @qd.l
    @JvmField
    public static final i X0;

    @qd.l
    @JvmField
    public static final i Y;

    @qd.l
    @JvmField
    public static final i Y0;

    @qd.l
    @JvmField
    public static final i Z;

    @qd.l
    @JvmField
    public static final i Z0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114768a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114769a1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final b f114770b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114771b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114772b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final Comparator<String> f114773c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114774c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114775c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final Map<String, i> f114776d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114777d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114778d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114779e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114780e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114781e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114782f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114783f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114784f1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114785g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114786g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114787g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114788h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114789h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114790h1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114791i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114792i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114793i1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114794j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114795j0;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114796j1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114797k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114798k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114799k1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114800l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114801l0;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114802l1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114803m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114804m0;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114805m1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114806n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114807n0;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114808n1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114809o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114810o0;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114811o1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114812p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114813p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114814p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114815q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114816q0;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114817q1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114818r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114819r0;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114820r1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114821s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114822s0;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114823s1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114824t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114825t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114826u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114827u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114828v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114829v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114830w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114831w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114832x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114833x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114834y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114835y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114836z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f114837z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f114838a;

    /* JADX INFO: compiled from: CipherSuite.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003J\u001f\u0010\u0004\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0007¨\u0006\b"}, d2 = {"okhttp3/i$a", "Ljava/util/Comparator;", "", "Lkotlin/Comparator;", "a", "b", "", "(Ljava/lang/String;Ljava/lang/String;)I", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a implements Comparator<String> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(@qd.l String a10, @qd.l String b10) {
            Intrinsics.p(a10, "a");
            Intrinsics.p(b10, "b");
            int iMin = Math.min(a10.length(), b10.length());
            for (int i10 = 4; i10 < iMin; i10++) {
                char cCharAt = a10.charAt(i10);
                char cCharAt2 = b10.charAt(i10);
                if (cCharAt != cCharAt2) {
                    return Intrinsics.t(cCharAt, cCharAt2) < 0 ? -1 : 1;
                }
            }
            int length = a10.length();
            int length2 = b10.length();
            if (length != length2) {
                return length < length2 ? -1 : 1;
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: CipherSuite.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b{\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eR*\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u000fj\b\u0012\u0004\u0012\u00020\u0004`\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R\u0014\u0010\u001f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019R\u0014\u0010 \u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\u0019R\u0014\u0010!\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0019R\u0014\u0010\"\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0019R\u0014\u0010#\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0019R\u0014\u0010$\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0019R\u0014\u0010%\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0019R\u0014\u0010&\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0019R\u0014\u0010'\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0019R\u0014\u0010(\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010\u0019R\u0014\u0010)\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0019R\u0014\u0010*\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b*\u0010\u0019R\u0014\u0010+\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0019R\u0014\u0010,\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b,\u0010\u0019R\u0014\u0010-\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0019R\u0014\u0010.\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010\u0019R\u0014\u0010/\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0019R\u0014\u00100\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b0\u0010\u0019R\u0014\u00101\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0019R\u0014\u00102\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b2\u0010\u0019R\u0014\u00103\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0019R\u0014\u00104\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b4\u0010\u0019R\u0014\u00105\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0019R\u0014\u00106\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b6\u0010\u0019R\u0014\u00107\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0019R\u0014\u00108\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u0010\u0019R\u0014\u00109\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0019R\u0014\u0010:\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b:\u0010\u0019R\u0014\u0010;\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0019R\u0014\u0010<\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u0010\u0019R\u0014\u0010=\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b=\u0010\u0019R\u0014\u0010>\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b>\u0010\u0019R\u0014\u0010?\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0019R\u0014\u0010@\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b@\u0010\u0019R\u0014\u0010A\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bA\u0010\u0019R\u0014\u0010B\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bB\u0010\u0019R\u0014\u0010C\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bC\u0010\u0019R\u0014\u0010D\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bD\u0010\u0019R\u0014\u0010E\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bE\u0010\u0019R\u0014\u0010F\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bF\u0010\u0019R\u0014\u0010G\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bG\u0010\u0019R\u0014\u0010H\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bH\u0010\u0019R\u0014\u0010I\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bI\u0010\u0019R\u0014\u0010J\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bJ\u0010\u0019R\u0014\u0010K\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bK\u0010\u0019R\u0014\u0010L\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bL\u0010\u0019R\u0014\u0010M\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bM\u0010\u0019R\u0014\u0010N\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bN\u0010\u0019R\u0014\u0010O\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bO\u0010\u0019R\u0014\u0010P\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bP\u0010\u0019R\u0014\u0010Q\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bQ\u0010\u0019R\u0014\u0010R\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bR\u0010\u0019R\u0014\u0010S\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bS\u0010\u0019R\u0014\u0010T\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bT\u0010\u0019R\u0014\u0010U\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bU\u0010\u0019R\u0014\u0010V\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bV\u0010\u0019R\u0014\u0010W\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bW\u0010\u0019R\u0014\u0010X\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bX\u0010\u0019R\u0014\u0010Y\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bY\u0010\u0019R\u0014\u0010Z\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bZ\u0010\u0019R\u0014\u0010[\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b[\u0010\u0019R\u0014\u0010\\\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\\\u0010\u0019R\u0014\u0010]\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b]\u0010\u0019R\u0014\u0010^\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b^\u0010\u0019R\u0014\u0010_\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b_\u0010\u0019R\u0014\u0010`\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b`\u0010\u0019R\u0014\u0010a\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\ba\u0010\u0019R\u0014\u0010b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bb\u0010\u0019R\u0014\u0010c\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bc\u0010\u0019R\u0014\u0010d\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bd\u0010\u0019R\u0014\u0010e\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\be\u0010\u0019R\u0014\u0010f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bf\u0010\u0019R\u0014\u0010g\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bg\u0010\u0019R\u0014\u0010h\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bh\u0010\u0019R\u0014\u0010i\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bi\u0010\u0019R\u0014\u0010j\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bj\u0010\u0019R\u0014\u0010k\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bk\u0010\u0019R\u0014\u0010l\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bl\u0010\u0019R\u0014\u0010m\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bm\u0010\u0019R\u0014\u0010n\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bn\u0010\u0019R\u0014\u0010o\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bo\u0010\u0019R\u0014\u0010p\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bp\u0010\u0019R\u0014\u0010q\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bq\u0010\u0019R\u0014\u0010r\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\br\u0010\u0019R\u0014\u0010s\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bs\u0010\u0019R\u0014\u0010t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bt\u0010\u0019R\u0014\u0010u\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bu\u0010\u0019R\u0014\u0010v\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bv\u0010\u0019R\u0014\u0010w\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bw\u0010\u0019R\u0014\u0010x\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bx\u0010\u0019R\u0014\u0010y\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\by\u0010\u0019R\u0014\u0010z\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bz\u0010\u0019R\u0014\u0010{\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b{\u0010\u0019R\u0014\u0010|\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b|\u0010\u0019R\u0014\u0010}\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b}\u0010\u0019R\u0014\u0010~\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b~\u0010\u0019R\u0014\u0010\u007f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010\u0019R\u0016\u0010\u0080\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010\u0019R\u0016\u0010\u0081\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u0019R\u0016\u0010\u0082\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010\u0019R\u0016\u0010\u0083\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010\u0019R\u0016\u0010\u0084\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010\u0019R\u0016\u0010\u0085\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010\u0019R\u0016\u0010\u0086\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010\u0019R\u0016\u0010\u0087\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010\u0019R\u0016\u0010\u0088\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010\u0019R\u0016\u0010\u0089\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010\u0019R\u0016\u0010\u008a\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010\u0019R\u0016\u0010\u008b\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010\u0019R\u0016\u0010\u008c\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010\u0019R\u0016\u0010\u008d\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010\u0019R\u0016\u0010\u008e\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010\u0019R\u0016\u0010\u008f\u0001\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010\u0019¨\u0006\u0090\u0001"}, d2 = {"Lokhttp3/i$b;", "", "<init>", "()V", "", "javaName", "e", "(Ljava/lang/String;)Ljava/lang/String;", "", "value", "Lokhttp3/i;", "d", "(Ljava/lang/String;I)Lokhttp3/i;", "b", "(Ljava/lang/String;)Lokhttp3/i;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "ORDER_BY_NAME", "Ljava/util/Comparator;", "c", "()Ljava/util/Comparator;", "", "INSTANCES", "Ljava/util/Map;", "TLS_AES_128_CCM_8_SHA256", "Lokhttp3/i;", "TLS_AES_128_CCM_SHA256", "TLS_AES_128_GCM_SHA256", "TLS_AES_256_GCM_SHA384", "TLS_CHACHA20_POLY1305_SHA256", "TLS_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", "TLS_DHE_DSS_WITH_3DES_EDE_CBC_SHA", "TLS_DHE_DSS_WITH_AES_128_CBC_SHA", "TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", "TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", "TLS_DHE_DSS_WITH_AES_256_CBC_SHA", "TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", "TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", "TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", "TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", "TLS_DHE_DSS_WITH_DES_CBC_SHA", "TLS_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", "TLS_DHE_RSA_WITH_3DES_EDE_CBC_SHA", "TLS_DHE_RSA_WITH_AES_128_CBC_SHA", "TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", "TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", "TLS_DHE_RSA_WITH_AES_256_CBC_SHA", "TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", "TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", "TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", "TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", "TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", "TLS_DHE_RSA_WITH_DES_CBC_SHA", "TLS_DH_anon_EXPORT_WITH_DES40_CBC_SHA", "TLS_DH_anon_EXPORT_WITH_RC4_40_MD5", "TLS_DH_anon_WITH_3DES_EDE_CBC_SHA", "TLS_DH_anon_WITH_AES_128_CBC_SHA", "TLS_DH_anon_WITH_AES_128_CBC_SHA256", "TLS_DH_anon_WITH_AES_128_GCM_SHA256", "TLS_DH_anon_WITH_AES_256_CBC_SHA", "TLS_DH_anon_WITH_AES_256_CBC_SHA256", "TLS_DH_anon_WITH_AES_256_GCM_SHA384", "TLS_DH_anon_WITH_DES_CBC_SHA", "TLS_DH_anon_WITH_RC4_128_MD5", "TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", "TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", "TLS_ECDHE_ECDSA_WITH_NULL_SHA", "TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", "TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", "TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", "TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", "TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", "TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", "TLS_ECDHE_RSA_WITH_NULL_SHA", "TLS_ECDHE_RSA_WITH_RC4_128_SHA", "TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", "TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", "TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", "TLS_ECDH_ECDSA_WITH_NULL_SHA", "TLS_ECDH_ECDSA_WITH_RC4_128_SHA", "TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", "TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", "TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", "TLS_ECDH_RSA_WITH_NULL_SHA", "TLS_ECDH_RSA_WITH_RC4_128_SHA", "TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", "TLS_ECDH_anon_WITH_AES_128_CBC_SHA", "TLS_ECDH_anon_WITH_AES_256_CBC_SHA", "TLS_ECDH_anon_WITH_NULL_SHA", "TLS_ECDH_anon_WITH_RC4_128_SHA", "TLS_EMPTY_RENEGOTIATION_INFO_SCSV", "TLS_FALLBACK_SCSV", "TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", "TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", "TLS_KRB5_EXPORT_WITH_RC4_40_MD5", "TLS_KRB5_EXPORT_WITH_RC4_40_SHA", "TLS_KRB5_WITH_3DES_EDE_CBC_MD5", "TLS_KRB5_WITH_3DES_EDE_CBC_SHA", "TLS_KRB5_WITH_DES_CBC_MD5", "TLS_KRB5_WITH_DES_CBC_SHA", "TLS_KRB5_WITH_RC4_128_MD5", "TLS_KRB5_WITH_RC4_128_SHA", "TLS_PSK_WITH_3DES_EDE_CBC_SHA", "TLS_PSK_WITH_AES_128_CBC_SHA", "TLS_PSK_WITH_AES_256_CBC_SHA", "TLS_PSK_WITH_RC4_128_SHA", "TLS_RSA_EXPORT_WITH_DES40_CBC_SHA", "TLS_RSA_EXPORT_WITH_RC4_40_MD5", "TLS_RSA_WITH_3DES_EDE_CBC_SHA", "TLS_RSA_WITH_AES_128_CBC_SHA", "TLS_RSA_WITH_AES_128_CBC_SHA256", "TLS_RSA_WITH_AES_128_GCM_SHA256", "TLS_RSA_WITH_AES_256_CBC_SHA", "TLS_RSA_WITH_AES_256_CBC_SHA256", "TLS_RSA_WITH_AES_256_GCM_SHA384", "TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", "TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", "TLS_RSA_WITH_DES_CBC_SHA", "TLS_RSA_WITH_NULL_MD5", "TLS_RSA_WITH_NULL_SHA", "TLS_RSA_WITH_NULL_SHA256", "TLS_RSA_WITH_RC4_128_MD5", "TLS_RSA_WITH_RC4_128_SHA", "TLS_RSA_WITH_SEED_CBC_SHA", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final i d(String str, int i10) {
            i iVar = new i(str, null);
            i.f114776d.put(str, iVar);
            return iVar;
        }

        private final String e(String str) {
            if (StringsKt.J2(str, "TLS_", false, 2, null)) {
                String strSubstring = str.substring(4);
                Intrinsics.o(strSubstring, "this as java.lang.String).substring(startIndex)");
                return "SSL_".concat(strSubstring);
            }
            if (!StringsKt.J2(str, "SSL_", false, 2, null)) {
                return str;
            }
            String strSubstring2 = str.substring(4);
            Intrinsics.o(strSubstring2, "this as java.lang.String).substring(startIndex)");
            return "TLS_".concat(strSubstring2);
        }

        @JvmStatic
        @qd.l
        public final synchronized i b(@qd.l String javaName) {
            i iVar;
            try {
                Intrinsics.p(javaName, "javaName");
                iVar = (i) i.f114776d.get(javaName);
                if (iVar == null) {
                    iVar = (i) i.f114776d.get(e(javaName));
                    if (iVar == null) {
                        iVar = new i(javaName, null);
                    }
                    i.f114776d.put(javaName, iVar);
                }
            } catch (Throwable th) {
                throw th;
            }
            return iVar;
        }

        @qd.l
        public final Comparator<String> c() {
            return i.f114773c;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        b bVar = new b();
        f114770b = bVar;
        f114773c = new a();
        f114776d = new LinkedHashMap();
        f114779e = bVar.d("SSL_RSA_WITH_NULL_MD5", 1);
        f114782f = bVar.d("SSL_RSA_WITH_NULL_SHA", 2);
        f114785g = bVar.d("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);
        f114788h = bVar.d("SSL_RSA_WITH_RC4_128_MD5", 4);
        f114791i = bVar.d("SSL_RSA_WITH_RC4_128_SHA", 5);
        f114794j = bVar.d("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);
        f114797k = bVar.d("SSL_RSA_WITH_DES_CBC_SHA", 9);
        f114800l = bVar.d("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);
        f114803m = bVar.d("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);
        f114806n = bVar.d("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);
        f114809o = bVar.d("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);
        f114812p = bVar.d("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);
        f114815q = bVar.d("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);
        f114818r = bVar.d("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);
        f114821s = bVar.d("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);
        f114824t = bVar.d("SSL_DH_anon_WITH_RC4_128_MD5", 24);
        f114826u = bVar.d("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);
        f114828v = bVar.d("SSL_DH_anon_WITH_DES_CBC_SHA", 26);
        f114830w = bVar.d("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);
        f114832x = bVar.d("TLS_KRB5_WITH_DES_CBC_SHA", 30);
        f114834y = bVar.d("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);
        f114836z = bVar.d("TLS_KRB5_WITH_RC4_128_SHA", 32);
        A = bVar.d("TLS_KRB5_WITH_DES_CBC_MD5", 34);
        B = bVar.d("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);
        C = bVar.d("TLS_KRB5_WITH_RC4_128_MD5", 36);
        D = bVar.d("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);
        E = bVar.d("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);
        F = bVar.d("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);
        G = bVar.d("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);
        H = bVar.d("TLS_RSA_WITH_AES_128_CBC_SHA", 47);
        I = bVar.d("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);
        J = bVar.d("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);
        K = bVar.d("TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);
        L = bVar.d("TLS_RSA_WITH_AES_256_CBC_SHA", 53);
        M = bVar.d("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);
        N = bVar.d("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);
        O = bVar.d("TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);
        P = bVar.d("TLS_RSA_WITH_NULL_SHA256", 59);
        Q = bVar.d("TLS_RSA_WITH_AES_128_CBC_SHA256", 60);
        R = bVar.d("TLS_RSA_WITH_AES_256_CBC_SHA256", 61);
        S = bVar.d("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);
        T = bVar.d("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);
        U = bVar.d("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);
        V = bVar.d("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);
        W = bVar.d("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", org.objectweb.asm.w.P1);
        X = bVar.d("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", org.objectweb.asm.w.S1);
        Y = bVar.d("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", org.objectweb.asm.w.T1);
        Z = bVar.d("TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);
        f114768a0 = bVar.d("TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);
        f114771b0 = bVar.d("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", 132);
        f114774c0 = bVar.d("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", 135);
        f114777d0 = bVar.d("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 136);
        f114780e0 = bVar.d("TLS_PSK_WITH_RC4_128_SHA", 138);
        f114783f0 = bVar.d("TLS_PSK_WITH_3DES_EDE_CBC_SHA", 139);
        f114786g0 = bVar.d("TLS_PSK_WITH_AES_128_CBC_SHA", 140);
        f114789h0 = bVar.d("TLS_PSK_WITH_AES_256_CBC_SHA", org.objectweb.asm.w.B2);
        f114792i0 = bVar.d("TLS_RSA_WITH_SEED_CBC_SHA", 150);
        f114795j0 = bVar.d("TLS_RSA_WITH_AES_128_GCM_SHA256", org.objectweb.asm.w.Q2);
        f114798k0 = bVar.d("TLS_RSA_WITH_AES_256_GCM_SHA384", org.objectweb.asm.w.R2);
        f114801l0 = bVar.d("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", org.objectweb.asm.w.S2);
        f114804m0 = bVar.d("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", org.objectweb.asm.w.T2);
        f114807n0 = bVar.d("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", org.objectweb.asm.w.W2);
        f114810o0 = bVar.d("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", org.objectweb.asm.w.X2);
        f114813p0 = bVar.d("TLS_DH_anon_WITH_AES_128_GCM_SHA256", org.objectweb.asm.w.f117641a3);
        f114816q0 = bVar.d("TLS_DH_anon_WITH_AES_256_GCM_SHA384", org.objectweb.asm.w.f117646b3);
        f114819r0 = bVar.d("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);
        f114822s0 = bVar.d("TLS_FALLBACK_SCSV", 22016);
        f114825t0 = bVar.d("TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);
        f114827u0 = bVar.d("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);
        f114829v0 = bVar.d("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);
        f114831w0 = bVar.d("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);
        f114833x0 = bVar.d("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);
        f114835y0 = bVar.d("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);
        f114837z0 = bVar.d("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);
        A0 = bVar.d("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);
        B0 = bVar.d("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);
        C0 = bVar.d("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);
        D0 = bVar.d("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);
        E0 = bVar.d("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);
        F0 = bVar.d("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);
        G0 = bVar.d("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);
        H0 = bVar.d("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);
        I0 = bVar.d("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);
        J0 = bVar.d("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);
        K0 = bVar.d("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);
        L0 = bVar.d("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);
        M0 = bVar.d("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);
        N0 = bVar.d("TLS_ECDH_anon_WITH_NULL_SHA", 49173);
        O0 = bVar.d("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);
        P0 = bVar.d("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);
        Q0 = bVar.d("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);
        R0 = bVar.d("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);
        S0 = bVar.d("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);
        T0 = bVar.d("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);
        U0 = bVar.d("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);
        V0 = bVar.d("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);
        W0 = bVar.d("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);
        X0 = bVar.d("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);
        Y0 = bVar.d("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);
        Z0 = bVar.d("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);
        f114769a1 = bVar.d("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);
        f114772b1 = bVar.d("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);
        f114775c1 = bVar.d("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);
        f114778d1 = bVar.d("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);
        f114781e1 = bVar.d("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);
        f114784f1 = bVar.d("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);
        f114787g1 = bVar.d("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);
        f114790h1 = bVar.d("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);
        f114793i1 = bVar.d("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);
        f114796j1 = bVar.d("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);
        f114799k1 = bVar.d("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);
        f114802l1 = bVar.d("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);
        f114805m1 = bVar.d("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52394);
        f114808n1 = bVar.d("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);
        f114811o1 = bVar.d("TLS_AES_128_GCM_SHA256", 4865);
        f114814p1 = bVar.d("TLS_AES_256_GCM_SHA384", 4866);
        f114817q1 = bVar.d("TLS_CHACHA20_POLY1305_SHA256", 4867);
        f114820r1 = bVar.d("TLS_AES_128_CCM_SHA256", 4868);
        f114823s1 = bVar.d("TLS_AES_128_CCM_8_SHA256", 4869);
    }

    public /* synthetic */ i(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @JvmStatic
    @qd.l
    public static final synchronized i d(@qd.l String str) {
        return f114770b.b(str);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "javaName", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_javaName")
    public final String a() {
        return this.f114838a;
    }

    @qd.l
    @JvmName(name = "javaName")
    public final String e() {
        return this.f114838a;
    }

    @qd.l
    public String toString() {
        return this.f114838a;
    }

    private i(String str) {
        this.f114838a = str;
    }
}