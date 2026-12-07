package androidx.compose.animation.core;

import androidx.compose.ui.unit.i;
import androidx.compose.ui.unit.k;
import androidx.compose.ui.unit.r;
import androidx.compose.ui.unit.v;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.g;
import o0.j;
import o0.n;

/* JADX INFO: compiled from: VectorConverters.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aQ\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a(\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0080\b¢\u0006\u0004\b\r\u0010\u000e\" \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\" \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011\" \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000f0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011\" \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0011\" \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001a0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0011\" \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001a0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0011\" \u0010%\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001a0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0011\" \u0010(\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u001a0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0011\" \u0010,\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0011\"!\u00100\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u0006*\u00020-8F¢\u0006\u0006\u001a\u0004\b.\u0010/\"!\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\u0006*\u0002018F¢\u0006\u0006\u001a\u0004\b2\u00103\"!\u00100\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*0\u0006*\u0002048F¢\u0006\u0006\u001a\u0004\b5\u00106\"!\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000f0\u0006*\u0002078F¢\u0006\u0006\u001a\u0004\b8\u00109\"!\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0006*\u00020:8F¢\u0006\u0006\u001a\u0004\b;\u0010<\"!\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001a0\u0006*\u00020=8F¢\u0006\u0006\u001a\u0004\b\u0000\u0010>\"!\u00100\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001a0\u0006*\u00020?8F¢\u0006\u0006\u001a\u0004\b@\u0010A\"!\u00100\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001a0\u0006*\u00020B8F¢\u0006\u0006\u001a\u0004\bC\u0010D\"!\u00100\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u001a0\u0006*\u00020E8F¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006H"}, d2 = {"T", "Landroidx/compose/animation/core/v;", "V", "Lkotlin/Function1;", "convertToVector", "convertFromVector", "Landroidx/compose/animation/core/b4;", "K", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/core/b4;", "", "start", "stop", "fraction", "U", "(FFF)F", "Landroidx/compose/animation/core/r;", "a", "Landroidx/compose/animation/core/b4;", "FloatToVector", "", "b", "IntToVector", "Landroidx/compose/ui/unit/i;", "c", "DpToVector", "Landroidx/compose/ui/unit/k;", "Landroidx/compose/animation/core/s;", "d", "DpOffsetToVector", "Lo0/n;", "e", "SizeToVector", "Lo0/g;", "f", "OffsetToVector", "Landroidx/compose/ui/unit/r;", "g", "IntOffsetToVector", "Landroidx/compose/ui/unit/v;", "h", "IntSizeToVector", "Lo0/j;", "Landroidx/compose/animation/core/u;", "i", "RectToVector", "Lkotlin/Float$Companion;", "P", "(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;", "VectorConverter", "Lkotlin/Int$Companion;", "Q", "(Lkotlin/jvm/internal/IntCompanionObject;)Landroidx/compose/animation/core/b4;", "Lo0/j$a;", "S", "(Lo0/j$a;)Landroidx/compose/animation/core/b4;", "Landroidx/compose/ui/unit/i$a;", "L", "(Landroidx/compose/ui/unit/i$a;)Landroidx/compose/animation/core/b4;", "Landroidx/compose/ui/unit/k$a;", "M", "(Landroidx/compose/ui/unit/k$a;)Landroidx/compose/animation/core/b4;", "Lo0/n$a;", "(Lo0/n$a;)Landroidx/compose/animation/core/b4;", "Lo0/g$a;", "R", "(Lo0/g$a;)Landroidx/compose/animation/core/b4;", "Landroidx/compose/ui/unit/r$a;", "N", "(Landroidx/compose/ui/unit/r$a;)Landroidx/compose/animation/core/b4;", "Landroidx/compose/ui/unit/v$a;", "O", "(Landroidx/compose/ui/unit/v$a;)Landroidx/compose/animation/core/b4;", "animation-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVectorConverters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 10 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 11 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,175:1\n132#2:176\n197#2:177\n53#3,3:178\n60#3:182\n70#3:185\n53#3,3:187\n60#3:191\n70#3:194\n53#3,3:196\n80#3:201\n85#3:203\n90#3:205\n80#3:211\n57#4:181\n61#4:184\n22#5:183\n22#5:192\n26#5:199\n26#5:206\n26#5:208\n33#6:186\n65#7:190\n69#7:193\n30#8:195\n32#9:200\n54#10:202\n59#10:204\n105#11:207\n105#11:209\n30#12:210\n*S KotlinDebug\n*F\n+ 1 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n*L\n129#1:176\n129#1:177\n129#1:178,3\n135#1:182\n135#1:185\n136#1:187,3\n142#1:191\n142#1:194\n143#1:196,3\n150#1:201\n160#1:203\n160#1:205\n162#1:211\n135#1:181\n135#1:184\n135#1:183\n142#1:192\n150#1:199\n163#1:206\n164#1:208\n136#1:186\n142#1:190\n142#1:193\n143#1:195\n150#1:200\n160#1:202\n160#1:204\n163#1:207\n164#1:209\n162#1:210\n*E\n"})
public final class v4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final b4<Float, r> f6983a = new c4(new d4(), new u4());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final b4<Integer, r> f6984b = new c4(new e4(), new f4());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final b4<androidx.compose.ui.unit.i, r> f6985c = new c4(new g4(), new h4());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final b4<androidx.compose.ui.unit.k, s> f6986d = new c4(new i4(), new j4());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final b4<o0.n, s> f6987e = new c4(new k4(), new l4());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final b4<o0.g, s> f6988f = new c4(new m4(), new n4());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final b4<androidx.compose.ui.unit.r, s> f6989g = new c4(new o4(), new p4());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final b4<androidx.compose.ui.unit.v, s> f6990h = new c4(new q4(), new r4());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final b4<o0.j, u> f6991i = new c4(new s4(), new t4());

    /* JADX INFO: Access modifiers changed from: private */
    public static final s A(androidx.compose.ui.unit.v vVar) {
        return new s((int) (vVar.q() >> 32), (int) (vVar.q() & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.v B(s sVar) {
        int iRound = Math.round(sVar.f());
        if (iRound < 0) {
            iRound = 0;
        }
        int iRound2 = Math.round(sVar.g());
        return androidx.compose.ui.unit.v.b((((long) (iRound2 >= 0 ? iRound2 : 0)) & 4294967295L) | (((long) iRound) << 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r C(int i10) {
        return new r(i10);
    }

    private static final int D(r rVar) {
        return (int) rVar.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s E(o0.g gVar) {
        return new s(Float.intBitsToFloat((int) (gVar.B() >> 32)), Float.intBitsToFloat((int) (gVar.B() & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.g F(s sVar) {
        float f10 = sVar.f();
        float fG = sVar.g();
        return o0.g.d((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fG)) & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u G(o0.j jVar) {
        return new u(jVar.t(), jVar.B(), jVar.x(), jVar.j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.j H(u uVar) {
        return new o0.j(uVar.f(), uVar.g(), uVar.h(), uVar.i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s I(o0.n nVar) {
        return new s(Float.intBitsToFloat((int) (nVar.y() >> 32)), Float.intBitsToFloat((int) (nVar.y() & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.n J(s sVar) {
        float f10 = sVar.f();
        float fG = sVar.g();
        return o0.n.c((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fG)) & 4294967295L));
    }

    @qd.l
    public static final <T, V extends v> b4<T, V> K(@qd.l Function1<? super T, ? extends V> function1, @qd.l Function1<? super V, ? extends T> function12) {
        return new c4(function1, function12);
    }

    @qd.l
    public static final b4<androidx.compose.ui.unit.i, r> L(@qd.l i.a aVar) {
        return f6985c;
    }

    @qd.l
    public static final b4<androidx.compose.ui.unit.k, s> M(@qd.l k.a aVar) {
        return f6986d;
    }

    @qd.l
    public static final b4<androidx.compose.ui.unit.r, s> N(@qd.l r.a aVar) {
        return f6989g;
    }

    @qd.l
    public static final b4<androidx.compose.ui.unit.v, s> O(@qd.l v.a aVar) {
        return f6990h;
    }

    @qd.l
    public static final b4<Float, r> P(@qd.l FloatCompanionObject floatCompanionObject) {
        return f6983a;
    }

    @qd.l
    public static final b4<Integer, r> Q(@qd.l IntCompanionObject intCompanionObject) {
        return f6984b;
    }

    @qd.l
    public static final b4<o0.g, s> R(@qd.l g.a aVar) {
        return f6988f;
    }

    @qd.l
    public static final b4<o0.j, u> S(@qd.l j.a aVar) {
        return f6991i;
    }

    @qd.l
    public static final b4<o0.n, s> T(@qd.l n.a aVar) {
        return f6987e;
    }

    public static final float U(float f10, float f11, float f12) {
        return (f11 * f12) + ((1 - f12) * f10);
    }

    public static r e(float f10) {
        return new r(f10);
    }

    public static int f(r rVar) {
        return (int) rVar.f();
    }

    public static float j(r rVar) {
        return rVar.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s s(androidx.compose.ui.unit.k kVar) {
        return new s(androidx.compose.ui.unit.k.j(kVar.r()), androidx.compose.ui.unit.k.l(kVar.r()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.k t(s sVar) {
        float f10 = sVar.f();
        float fG = sVar.g();
        return androidx.compose.ui.unit.k.c((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fG)) & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r u(androidx.compose.ui.unit.i iVar) {
        return new r(iVar.u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.i v(r rVar) {
        return androidx.compose.ui.unit.i.d(rVar.f());
    }

    private static final r w(float f10) {
        return new r(f10);
    }

    private static final float x(r rVar) {
        return rVar.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s y(androidx.compose.ui.unit.r rVar) {
        return new s((int) (rVar.x() >> 32), (int) (rVar.x() & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.r z(s sVar) {
        return androidx.compose.ui.unit.r.c((((long) Math.round(sVar.f())) << 32) | (((long) Math.round(sVar.g())) & 4294967295L));
    }
}