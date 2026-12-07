package androidx.compose.ui.graphics.colorspace;

import androidx.annotation.e1;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ColorSpaces.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u0011\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0080\b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0015\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0017\u0010\u0013R\u001a\u0010\u001c\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u001a\u0010\"\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001bR\u001a\u0010'\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010$R\u001a\u0010,\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b+\u0010&R\u001a\u0010/\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b-\u0010$\u001a\u0004\b.\u0010&R\u0017\u00105\u001a\u0002008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u00108\u001a\u0002008\u0006¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b7\u00104R\u0017\u0010;\u001a\u0002008\u0006¢\u0006\f\n\u0004\b9\u00102\u001a\u0004\b:\u00104R\u0017\u0010>\u001a\u0002008\u0006¢\u0006\f\n\u0004\b<\u00102\u001a\u0004\b=\u00104R\u0017\u0010A\u001a\u0002008\u0006¢\u0006\f\n\u0004\b?\u00102\u001a\u0004\b@\u00104R\u0017\u0010D\u001a\u0002008\u0006¢\u0006\f\n\u0004\bB\u00102\u001a\u0004\bC\u00104R\u0017\u0010G\u001a\u0002008\u0006¢\u0006\f\n\u0004\bE\u00102\u001a\u0004\bF\u00104R\u0017\u0010I\u001a\u0002008\u0006¢\u0006\f\n\u0004\bC\u00102\u001a\u0004\bH\u00104R\u0017\u0010L\u001a\u0002008\u0006¢\u0006\f\n\u0004\bJ\u00102\u001a\u0004\bK\u00104R\u0017\u0010N\u001a\u0002008\u0006¢\u0006\f\n\u0004\b+\u00102\u001a\u0004\bM\u00104R\u0017\u0010P\u001a\u0002008\u0006¢\u0006\f\n\u0004\bO\u00102\u001a\u0004\bE\u00104R\u0017\u0010R\u001a\u0002008\u0006¢\u0006\f\n\u0004\b.\u00102\u001a\u0004\bQ\u00104R\u0017\u0010S\u001a\u0002008\u0006¢\u0006\f\n\u0004\b!\u00102\u001a\u0004\b?\u00104R\u0017\u0010T\u001a\u0002008\u0006¢\u0006\f\n\u0004\b@\u00102\u001a\u0004\bB\u00104R\u0017\u0010X\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\b\u0011\u0010WR\u0017\u0010Y\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010V\u001a\u0004\bU\u0010WR\u001a\u0010[\u001a\u0002008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u00102\u001a\u0004\bZ\u00104R\u0017\u0010]\u001a\u0002008\u0006¢\u0006\f\n\u0004\b\\\u00102\u001a\u0004\bJ\u00104R\u0017\u0010^\u001a\u0002008\u0006¢\u0006\f\n\u0004\bF\u00102\u001a\u0004\bO\u00104R\u0017\u0010`\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bH\u0010V\u001a\u0004\b_\u0010WR \u0010d\u001a\b\u0012\u0004\u0012\u00020\b0a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u0010b\u001a\u0004\b\\\u0010c¨\u0006e"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/k;", "", "<init>", "()V", "", "toXYZD50", "Landroidx/compose/ui/graphics/colorspace/m0;", "function", "Landroidx/compose/ui/graphics/colorspace/c;", "O", "([FLandroidx/compose/ui/graphics/colorspace/m0;)Landroidx/compose/ui/graphics/colorspace/c;", "", "id", "y", "(I)Landroidx/compose/ui/graphics/colorspace/c;", "params", "", "x", "Q", "(Landroidx/compose/ui/graphics/colorspace/m0;D)D", "P", "S", "pq", "R", "b", "[F", "L", "()[F", "SrgbPrimaries", "c", "G", "Ntsc1953Primaries", "d", "u", "Bt2020Primaries", "e", "Landroidx/compose/ui/graphics/colorspace/m0;", "M", "()Landroidx/compose/ui/graphics/colorspace/m0;", "SrgbTransferParameters", "f", "NoneTransferParameters", "g", "r", "Bt2020HlgTransferParameters", "h", "t", "Bt2020PqTransferParameters", "Landroidx/compose/ui/graphics/colorspace/j0;", "i", "Landroidx/compose/ui/graphics/colorspace/j0;", "K", "()Landroidx/compose/ui/graphics/colorspace/j0;", "Srgb", "j", "E", "LinearSrgb", "k", "C", "ExtendedSrgb", "l", "D", "LinearExtendedSrgb", "m", "v", "Bt709", "n", "p", "Bt2020", "o", "A", "DciP3", "B", "DisplayP3", "q", "F", "Ntsc1953", "J", "SmpteC", "s", "AdobeRgb", "I", "ProPhotoRgb", "Aces", "Acescg", "w", "Landroidx/compose/ui/graphics/colorspace/c;", "()Landroidx/compose/ui/graphics/colorspace/c;", "CieXyz", "CieLab", "N", "Unspecified", "z", "Bt2020Hlg", "Bt2020Pq", "H", "Oklab", "", "[Landroidx/compose/ui/graphics/colorspace/c;", "()[Landroidx/compose/ui/graphics/colorspace/c;", "ColorSpacesArray", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class k {

    @qd.l
    private static final j0 A;

    @qd.l
    private static final c B;

    @qd.l
    private static final c[] C;
    public static final int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final k f32281a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final float[] f32282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final float[] f32283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final float[] f32284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final m0 f32285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final m0 f32286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final m0 f32287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final m0 f32288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final j0 f32289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final j0 f32290j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final j0 f32291k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final j0 f32292l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final j0 f32293m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final j0 f32294n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final j0 f32295o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final j0 f32296p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final j0 f32297q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final j0 f32298r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private static final j0 f32299s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final j0 f32300t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private static final j0 f32301u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final j0 f32302v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private static final c f32303w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private static final c f32304x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private static final j0 f32305y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private static final j0 f32306z;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f32282b = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f32283c = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        f32284d = fArr3;
        int i10 = 96;
        DefaultConstructorMarker defaultConstructorMarker = null;
        double d10 = 0.9478672985781991d;
        double d11 = 0.05213270142180095d;
        double d12 = 0.07739938080495357d;
        double d13 = 0.04045d;
        double d14 = 0.0d;
        double d15 = 0.0d;
        m0 m0Var = new m0(2.4d, d10, d11, d12, d13, d14, d15, i10, defaultConstructorMarker);
        f32285e = m0Var;
        m0 m0Var2 = new m0(2.2d, d10, d11, d12, d13, d14, d15, i10, defaultConstructorMarker);
        f32286f = m0Var2;
        m0 m0Var3 = new m0(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        f32287g = m0Var3;
        m0 m0Var4 = new m0(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        f32288h = m0Var4;
        o oVar = o.f32330a;
        j0 j0Var = new j0("sRGB IEC61966-2.1", fArr, oVar.h(), m0Var, 0);
        f32289i = j0Var;
        j0 j0Var2 = new j0("sRGB IEC61966-2.1 (Linear)", fArr, oVar.h(), 1.0d, 0.0f, 1.0f, 1);
        f32290j = j0Var2;
        j0 j0Var3 = new j0("scRGB-nl IEC 61966-2-2:2003", fArr, oVar.h(), null, new e(), new f(), -0.799f, 2.399f, m0Var, 2);
        f32291k = j0Var3;
        j0 j0Var4 = new j0("scRGB IEC 61966-2-2:2003", fArr, oVar.h(), 1.0d, -0.5f, 7.499f, 3);
        f32292l = j0Var4;
        j0 j0Var5 = new j0("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, oVar.h(), new m0(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d, 96, null), 4);
        f32293m = j0Var5;
        j0 j0Var6 = new j0("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, oVar.h(), new m0(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d, 0.0d, 0.0d, 96, null), 5);
        f32294n = j0Var6;
        j0 j0Var7 = new j0("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new o0(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        f32295o = j0Var7;
        j0 j0Var8 = new j0("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, oVar.h(), m0Var, 7);
        f32296p = j0Var8;
        int i11 = 96;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        double d16 = 2.2222222222222223d;
        double d17 = 0.9099181073703367d;
        double d18 = 0.09008189262966333d;
        double d19 = 0.2222222222222222d;
        double d20 = 0.081d;
        double d21 = 0.0d;
        double d22 = 0.0d;
        j0 j0Var9 = new j0("NTSC (1953)", fArr2, oVar.c(), new m0(d16, d17, d18, d19, d20, d21, d22, i11, defaultConstructorMarker2), 8);
        f32297q = j0Var9;
        j0 j0Var10 = new j0("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, oVar.h(), new m0(d16, d17, d18, d19, d20, d21, d22, i11, defaultConstructorMarker2), 9);
        f32298r = j0Var10;
        j0 j0Var11 = new j0("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, oVar.h(), 2.2d, 0.0f, 1.0f, 10);
        f32299s = j0Var11;
        j0 j0Var12 = new j0("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, oVar.d(), new m0(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d, d22, 0.0d, 96, null), 11);
        f32300t = j0Var12;
        j0 j0Var13 = new j0("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, oVar.g(), 1.0d, -65504.0f, 65504.0f, 12);
        f32301u = j0Var13;
        j0 j0Var14 = new j0("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, oVar.g(), 1.0d, -65504.0f, 65504.0f, 13);
        f32302v = j0Var14;
        p0 p0Var = new p0("Generic XYZ", 14);
        f32303w = p0Var;
        p pVar = new p("Generic L*a*b*", 15);
        f32304x = pVar;
        j0 j0Var15 = new j0("None", fArr, oVar.h(), m0Var2, 16);
        f32305y = j0Var15;
        j0 j0Var16 = new j0("Hybrid Log Gamma encoding", fArr3, oVar.h(), null, new g(), new h(), 0.0f, 1.0f, m0Var3, 17);
        f32306z = j0Var16;
        j0 j0Var17 = new j0("Perceptual Quantizer encoding", fArr3, oVar.h(), null, new i(), new j(), 0.0f, 1.0f, m0Var4, 18);
        A = j0Var17;
        q qVar = new q("Oklab", 19);
        B = qVar;
        C = new c[]{j0Var, j0Var2, j0Var3, j0Var4, j0Var5, j0Var6, j0Var7, j0Var8, j0Var9, j0Var10, j0Var11, j0Var12, j0Var13, j0Var14, p0Var, pVar, j0Var15, j0Var16, j0Var17, qVar};
        D = 8;
    }

    private k() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double g(double d10) {
        return f32281a.Q(f32287g, d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double h(double d10) {
        return f32281a.P(f32287g, d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double i(double d10) {
        return f32281a.S(f32288h, d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double j(double d10) {
        return f32281a.R(f32288h, d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double k(double d10) {
        return d.a(d10, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 2.4d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double l(double d10) {
        return d.b(d10, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 2.4d);
    }

    @qd.l
    public final j0 A() {
        return f32295o;
    }

    @qd.l
    public final j0 B() {
        return f32296p;
    }

    @qd.l
    public final j0 C() {
        return f32291k;
    }

    @qd.l
    public final j0 D() {
        return f32292l;
    }

    @qd.l
    public final j0 E() {
        return f32290j;
    }

    @qd.l
    public final j0 F() {
        return f32297q;
    }

    @qd.l
    public final float[] G() {
        return f32283c;
    }

    @qd.l
    public final c H() {
        return B;
    }

    @qd.l
    public final j0 I() {
        return f32300t;
    }

    @qd.l
    public final j0 J() {
        return f32298r;
    }

    @qd.l
    public final j0 K() {
        return f32289i;
    }

    @qd.l
    public final float[] L() {
        return f32282b;
    }

    @qd.l
    public final m0 M() {
        return f32285e;
    }

    @qd.l
    public final j0 N() {
        return f32305y;
    }

    @qd.m
    public final c O(@e1(9) @qd.l float[] fArr, @qd.l m0 m0Var) {
        for (c cVar : C) {
            long jG = cVar.g();
            b.f32240b.getClass();
            if (b.h(jG, b.f32241c)) {
                j0 j0Var = (j0) d.e(cVar, o.f32330a.d(), null, 2, null);
                if (d.i(fArr, j0Var.Z()) && d.g(m0Var, j0Var.W())) {
                    return cVar;
                }
            }
        }
        return null;
    }

    public final double P(@qd.l m0 m0Var, double d10) {
        double d11 = d10 < 0.0d ? -1.0d : 1.0d;
        double d12 = d10 * d11;
        double dJ = m0Var.j();
        double dK = m0Var.k();
        double dL = m0Var.l();
        double dM = m0Var.m();
        double dN = m0Var.n();
        double d13 = dJ * d12;
        return (m0Var.o() + 1.0d) * d11 * (d13 <= 1.0d ? Math.pow(d13, dK) : Math.exp((d12 - dN) * dL) + dM);
    }

    public final double Q(@qd.l m0 m0Var, double d10) {
        double d11 = d10 < 0.0d ? -1.0d : 1.0d;
        double dJ = 1.0d / m0Var.j();
        double dK = 1.0d / m0Var.k();
        double dL = 1.0d / m0Var.l();
        double dM = m0Var.m();
        double dN = m0Var.n();
        double dO = (d10 * d11) / (m0Var.o() + 1.0d);
        return d11 * (dO <= 1.0d ? Math.pow(dO, dK) * dJ : (Math.log(dO - dM) * dL) + dN);
    }

    public final double R(@qd.l m0 m0Var, double d10) {
        double d11 = d10 < 0.0d ? -1.0d : 1.0d;
        double d12 = d10 * d11;
        double dPow = (Math.pow(d12, m0Var.l()) * m0Var.k()) + m0Var.j();
        return Math.pow((dPow >= 0.0d ? dPow : 0.0d) / ((Math.pow(d12, m0Var.l()) * m0Var.n()) + m0Var.m()), m0Var.o()) * d11;
    }

    public final double S(@qd.l m0 m0Var, double d10) {
        double d11 = d10 < 0.0d ? -1.0d : 1.0d;
        double d12 = d10 * d11;
        double d13 = -m0Var.j();
        double dM = m0Var.m();
        double dO = 1.0d / m0Var.o();
        return Math.pow(Math.max((Math.pow(d12, dO) * dM) + d13, 0.0d) / ((Math.pow(d12, dO) * (-m0Var.n())) + m0Var.k()), 1.0d / m0Var.l()) * d11;
    }

    @qd.l
    public final j0 m() {
        return f32301u;
    }

    @qd.l
    public final j0 n() {
        return f32302v;
    }

    @qd.l
    public final j0 o() {
        return f32299s;
    }

    @qd.l
    public final j0 p() {
        return f32294n;
    }

    @qd.l
    public final j0 q() {
        return f32306z;
    }

    @qd.l
    public final m0 r() {
        return f32287g;
    }

    @qd.l
    public final j0 s() {
        return A;
    }

    @qd.l
    public final m0 t() {
        return f32288h;
    }

    @qd.l
    public final float[] u() {
        return f32284d;
    }

    @qd.l
    public final j0 v() {
        return f32293m;
    }

    @qd.l
    public final c w() {
        return f32304x;
    }

    @qd.l
    public final c x() {
        return f32303w;
    }

    @qd.l
    public final c y(int i10) {
        return C[i10];
    }

    @qd.l
    public final c[] z() {
        return C;
    }
}