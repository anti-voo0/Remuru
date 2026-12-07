package androidx.compose.foundation.text.input.internal;

import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import androidx.compose.ui.text.font.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextLayoutState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u001b¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001bH\u0000¢\u0006\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(RC\u00102\u001a#\u0012\u0004\u0012\u00020\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180+\u0012\u0004\u0012\u00020\r\u0018\u00010*¢\u0006\u0002\b,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001d\u00106\u001a\u0004\u0018\u00010\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010(\u001a\u0004\b4\u00105R/\u0010?\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u0001078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R/\u0010B\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u0001078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010:\u001a\u0004\b9\u0010<\"\u0004\bA\u0010>R/\u0010D\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u0001078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010:\u001a\u0004\b@\u0010<\"\u0004\bC\u0010>R+\u0010J\u001a\u00020E2\u0006\u00108\u001a\u00020E8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010:\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0017\u0010N\u001a\u00020K8\u0006¢\u0006\f\n\u0004\b\u001f\u0010L\u001a\u0004\b3\u0010M¨\u0006O"}, d2 = {"Landroidx/compose/foundation/text/input/internal/d7;", "", "<init>", "()V", "Landroidx/compose/foundation/text/input/internal/n7;", "textFieldState", "Landroidx/compose/ui/text/v4;", "textStyle", "", "singleLine", "softWrap", "Landroidx/compose/foundation/text/m5;", "keyboardOptions", "", "t", "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZZLandroidx/compose/foundation/text/m5;)V", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/text/m4;", "m", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/y$b;J)Landroidx/compose/ui/text/m4;", "Lo0/g;", "position", "coerceInVisibleBounds", "", "h", "(JZ)I", "offset", "l", "(J)Z", "b", "(J)J", "Landroidx/compose/foundation/text/input/internal/u6;", "a", "Landroidx/compose/foundation/text/input/internal/u6;", "layoutCache", "Lkotlin/Function2;", "Lkotlin/Function0;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function2;", "j", "()Lkotlin/jvm/functions/Function2;", "r", "(Lkotlin/jvm/functions/Function2;)V", "onTextLayout", "c", "f", "()Landroidx/compose/ui/text/m4;", "layoutResult", "Landroidx/compose/ui/layout/j0;", "<set-?>", "d", "Landroidx/compose/runtime/e5;", "k", "()Landroidx/compose/ui/layout/j0;", "s", "(Landroidx/compose/ui/layout/j0;)V", "textLayoutNodeCoordinates", "e", "o", "coreNodeCoordinates", "p", "decoratorNodeCoordinates", "Landroidx/compose/ui/unit/i;", "g", "()F", "q", "(F)V", "minHeightForSingleLineField", "Landroidx/compose/foundation/relocation/a;", "Landroidx/compose/foundation/relocation/a;", "()Landroidx/compose/foundation/relocation/a;", "bringIntoViewRequester", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextLayoutState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayoutState.kt\nandroidx/compose/foundation/text/input/internal/TextLayoutState\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,266:1\n118#2:267\n85#3:268\n85#3:269\n117#3,2:270\n85#3:272\n117#3,2:273\n85#3:275\n117#3,2:276\n85#3:278\n117#3,2:279\n69#4:281\n65#4:284\n65#4:287\n70#5:282\n60#5:285\n60#5:288\n23#6:283\n23#6:286\n23#6:289\n*S KotlinDebug\n*F\n+ 1 TextLayoutState.kt\nandroidx/compose/foundation/text/input/internal/TextLayoutState\n*L\n79#1:267\n45#1:268\n74#1:269\n74#1:270,2\n75#1:272\n75#1:273,2\n76#1:275\n76#1:276,2\n79#1:278\n79#1:279,2\n182#1:281\n183#1:284\n184#1:287\n182#1:282\n183#1:285\n184#1:288\n182#1:283\n183#1:286\n184#1:289\n*E\n"})
public final class d7 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f13854i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private u6 f13855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> f13856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final u6 f13857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f13858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f13859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f13860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f13861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.relocation.a f13862h;

    public d7() {
        u6 u6Var = new u6();
        this.f13855a = u6Var;
        this.f13857c = u6Var;
        this.f13858d = t8.k(null, t8.o());
        this.f13859e = t8.k(null, t8.o());
        this.f13860f = t8.k(null, t8.o());
        this.f13861g = y8.g(androidx.compose.ui.unit.i.d(0), null, 2, null);
        this.f13862h = androidx.compose.foundation.relocation.e.a();
    }

    public static androidx.compose.ui.text.m4 a(d7 d7Var) {
        return d7Var.f13855a.getValue();
    }

    public static /* synthetic */ int i(d7 d7Var, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return d7Var.h(j10, z10);
    }

    private static final androidx.compose.ui.text.m4 n(d7 d7Var) {
        return d7Var.f13855a.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long b(long j10) {
        o0.j jVarT;
        androidx.compose.ui.layout.j0 j0VarK = k();
        if (j0VarK == null) {
            o0.j.f114495e.getClass();
            jVarT = o0.j.f114497g;
        } else {
            if (j0VarK.z()) {
                androidx.compose.ui.layout.j0 j0VarE = e();
                jVarT = null;
                if (j0VarE != null) {
                    jVarT = androidx.compose.ui.layout.j0.T(j0VarE, j0VarK, false, 2, null);
                }
            } else {
                o0.j.f114495e.getClass();
                jVarT = o0.j.f114497g;
            }
            if (jVarT == null) {
            }
        }
        return e7.a(j10, jVarT);
    }

    @qd.l
    public final androidx.compose.foundation.relocation.a c() {
        return this.f13862h;
    }

    @qd.m
    public final androidx.compose.ui.layout.j0 d() {
        return (androidx.compose.ui.layout.j0) this.f13859e.getValue();
    }

    @qd.m
    public final androidx.compose.ui.layout.j0 e() {
        return (androidx.compose.ui.layout.j0) this.f13860f.getValue();
    }

    @qd.m
    public final androidx.compose.ui.text.m4 f() {
        return this.f13857c.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float g() {
        return ((androidx.compose.ui.unit.i) this.f13861g.getValue()).u();
    }

    public final int h(long j10, boolean z10) {
        androidx.compose.ui.text.m4 m4VarA0 = this.f13857c.getValue();
        if (m4VarA0 == null) {
            return -1;
        }
        if (z10) {
            j10 = b(j10);
        }
        return m4VarA0.y(e7.b(this, j10));
    }

    @qd.m
    public final Function2<androidx.compose.ui.unit.e, Function0<androidx.compose.ui.text.m4>, Unit> j() {
        return this.f13856b;
    }

    @qd.m
    public final androidx.compose.ui.layout.j0 k() {
        return (androidx.compose.ui.layout.j0) this.f13858d.getValue();
    }

    public final boolean l(long j10) {
        androidx.compose.ui.text.m4 m4VarA0 = this.f13857c.getValue();
        if (m4VarA0 == null) {
            return false;
        }
        long jB = e7.b(this, b(j10));
        int iS = m4VarA0.s(Float.intBitsToFloat((int) (4294967295L & jB)));
        int i10 = (int) (jB >> 32);
        return Float.intBitsToFloat(i10) >= m4VarA0.t(iS) && Float.intBitsToFloat(i10) <= m4VarA0.u(iS);
    }

    @qd.l
    public final androidx.compose.ui.text.m4 m(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar, @qd.l y.b bVar, long j10) {
        androidx.compose.ui.text.m4 m4VarB0 = this.f13855a.b0(eVar, xVar, bVar, j10);
        Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function2 = this.f13856b;
        if (function2 != null) {
            function2.invoke(eVar, new Function0() { // from class: androidx.compose.foundation.text.input.internal.c7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return d7.a(this.f13824a);
                }
            });
        }
        return m4VarB0;
    }

    public final void o(@qd.m androidx.compose.ui.layout.j0 j0Var) {
        this.f13859e.setValue(j0Var);
    }

    public final void p(@qd.m androidx.compose.ui.layout.j0 j0Var) {
        this.f13860f.setValue(j0Var);
    }

    public final void q(float f10) {
        this.f13861g.setValue(androidx.compose.ui.unit.i.d(f10));
    }

    public final void r(@qd.m Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function2) {
        this.f13856b = function2;
    }

    public final void s(@qd.m androidx.compose.ui.layout.j0 j0Var) {
        this.f13858d.setValue(j0Var);
    }

    public final void t(@qd.l n7 n7Var, @qd.l androidx.compose.ui.text.v4 v4Var, boolean z10, boolean z11, @qd.l androidx.compose.foundation.text.m5 m5Var) {
        this.f13855a.g0(n7Var, v4Var, z10, z11, m5Var);
    }
}