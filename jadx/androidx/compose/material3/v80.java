package androidx.compose.material3;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Tooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00182\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001b\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u00182\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001c\u0010\u001aJ!\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010(\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010*\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\"\u0010%\u001a\u0004\b)\u0010'R\u001a\u0010-\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010\u0006R\u0011\u00100\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0011\u00103\u001a\u00020\u000f8G¢\u0006\u0006\u001a\u0004\b1\u00102R\u0011\u00105\u001a\u00020\u000f8G¢\u0006\u0006\u001a\u0004\b4\u00102R\u0011\u00107\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b6\u0010/R\u0018\u0010;\u001a\u00020\f*\u0002088@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006<"}, d2 = {"Landroidx/compose/material3/v80;", "", "<init>", "()V", "Landroidx/compose/material3/qc;", "a", "()Landroidx/compose/material3/qc;", "Landroidx/compose/ui/unit/m;", "caretSize", "Landroidx/compose/ui/graphics/j5;", "b", "(J)Landroidx/compose/ui/graphics/j5;", "Landroidx/compose/material3/dt;", "q", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/dt;", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "titleContentColor", "actionContentColor", "r", "(JJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/dt;", "Landroidx/compose/ui/unit/i;", "spacingBetweenTooltipAndAnchor", "Landroidx/compose/ui/window/v;", "m", "(FLandroidx/compose/runtime/h0;II)Landroidx/compose/ui/window/v;", "n", "p", "Landroidx/compose/material3/t80;", "positioning", "o", "(IFLandroidx/compose/runtime/h0;II)Landroidx/compose/ui/window/v;", "J", "d", "()J", "c", "F", "j", "()F", "plainTooltipMaxWidth", "l", "richTooltipMaxWidth", "e", "Landroidx/compose/material3/qc;", "DefaultCaretShape", "h", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "plainTooltipContainerShape", "g", "(Landroidx/compose/runtime/h0;I)J", "plainTooltipContainerColor", "i", "plainTooltipContentColor", "k", "richTooltipContainerShape", "Landroidx/compose/material3/o6;", "f", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/dt;", "defaultRichTooltipColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1654:1\n1#2:1655\n75#3:1656\n75#3:1663\n75#3:1670\n75#3:1677\n1282#4,6:1657\n1282#4,6:1664\n1282#4,6:1671\n1282#4,6:1678\n113#5:1684\n113#5:1685\n113#5:1686\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults\n*L\n710#1:1656\n749#1:1663\n802#1:1670\n852#1:1677\n711#1:1657,6\n750#1:1664,6\n803#1:1671,6\n853#1:1678,6\n638#1:1684\n641#1:1685\n644#1:1686\n*E\n"})
public final class v80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final v80 f28161a = new v80();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f28162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f28163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f28164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final qc f28165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f28166f = 0;

    /* JADX INFO: compiled from: Tooltip.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"androidx/compose/material3/v80$a", "Landroidx/compose/ui/window/v;", "Landroidx/compose/ui/unit/t;", "anchorBounds", "Landroidx/compose/ui/unit/v;", "windowSize", "Landroidx/compose/ui/unit/x;", "layoutDirection", "popupContentSize", "Landroidx/compose/ui/unit/r;", "a", "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults$rememberPlainTooltipPositionProvider$1$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1654:1\n54#2:1655\n59#2:1657\n85#3:1656\n90#3:1658\n80#3:1660\n32#4:1659\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults$rememberPlainTooltipPositionProvider$1$1\n*L\n719#1:1655\n724#1:1657\n719#1:1656\n724#1:1658\n726#1:1660\n726#1:1659\n*E\n"})
    public static final class a implements androidx.compose.ui.window.v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f28167a;

        a(int i10) {
            this.f28167a = i10;
        }

        @Override // androidx.compose.ui.window.v
        public long a(androidx.compose.ui.unit.t tVar, long j10, androidx.compose.ui.unit.x xVar, long j11) {
            int iA = androidx.appcompat.widget.a.a(tVar.G(), (int) (j11 >> 32), 2, tVar.t());
            int iB = (tVar.B() - ((int) (j11 & 4294967295L))) - this.f28167a;
            if (iB < 0) {
                iB = this.f28167a + tVar.j();
            }
            return (((long) iA) << 32) | (((long) iB) & 4294967295L);
        }
    }

    /* JADX INFO: compiled from: Tooltip.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"androidx/compose/material3/v80$b", "Landroidx/compose/ui/window/v;", "Landroidx/compose/ui/unit/t;", "anchorBounds", "Landroidx/compose/ui/unit/v;", "windowSize", "Landroidx/compose/ui/unit/x;", "layoutDirection", "popupContentSize", "Landroidx/compose/ui/unit/r;", "a", "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults$rememberRichTooltipPositionProvider$1$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1654:1\n54#2:1655\n54#2:1657\n54#2:1659\n59#2:1661\n85#3:1656\n85#3:1658\n85#3:1660\n90#3:1662\n80#3:1664\n32#4:1663\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults$rememberRichTooltipPositionProvider$1$1\n*L\n761#1:1655\n762#1:1657\n767#1:1659\n773#1:1661\n761#1:1656\n762#1:1658\n767#1:1660\n773#1:1662\n775#1:1664\n775#1:1663\n*E\n"})
    public static final class b implements androidx.compose.ui.window.v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f28168a;

        b(int i10) {
            this.f28168a = i10;
        }

        @Override // androidx.compose.ui.window.v
        public long a(androidx.compose.ui.unit.t tVar, long j10, androidx.compose.ui.unit.x xVar, long j11) {
            int iT = tVar.t();
            int i10 = (int) (j11 >> 32);
            if (iT + i10 > ((int) (j10 >> 32)) && (iT = tVar.x() - i10) < 0) {
                iT = ((tVar.G() - i10) / 2) + tVar.t();
            }
            int iB = (tVar.B() - ((int) (j11 & 4294967295L))) - this.f28168a;
            if (iB < 0) {
                iB = this.f28168a + tVar.j();
            }
            return (((long) iB) & 4294967295L) | (((long) iT) << 32);
        }
    }

    /* JADX INFO: compiled from: Tooltip.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"androidx/compose/material3/v80$c", "Landroidx/compose/ui/window/v;", "Landroidx/compose/ui/unit/t;", "anchorBounds", "Landroidx/compose/ui/unit/v;", "windowSize", "Landroidx/compose/ui/unit/x;", "layoutDirection", "popupContentSize", "Landroidx/compose/ui/unit/r;", "a", "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults$rememberTooltipPositionProvider$1$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1654:1\n54#2:1655\n54#2:1657\n54#2:1659\n59#2:1661\n85#3:1656\n85#3:1658\n85#3:1660\n90#3:1662\n80#3:1664\n32#4:1663\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults$rememberTooltipPositionProvider$1$1\n*L\n815#1:1655\n821#1:1657\n824#1:1659\n830#1:1661\n815#1:1656\n821#1:1658\n824#1:1660\n830#1:1662\n832#1:1664\n832#1:1663\n*E\n"})
    public static final class c implements androidx.compose.ui.window.v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f28169a;

        c(int i10) {
            this.f28169a = i10;
        }

        @Override // androidx.compose.ui.window.v
        public long a(androidx.compose.ui.unit.t tVar, long j10, androidx.compose.ui.unit.x xVar, long j11) {
            int i10 = (int) (j11 >> 32);
            int iA = androidx.appcompat.widget.a.a(tVar.G(), i10, 2, tVar.t());
            if (iA < 0) {
                iA = tVar.t();
            } else if (iA + i10 > ((int) (j10 >> 32))) {
                iA = tVar.x() - i10;
            }
            int iB = (tVar.B() - ((int) (j11 & 4294967295L))) - this.f28169a;
            if (iB < 0) {
                iB = this.f28169a + tVar.j();
            }
            return (((long) iB) & 4294967295L) | (((long) iA) << 32);
        }
    }

    static {
        long jB = androidx.compose.ui.unit.j.b(16, 8);
        f28162b = jB;
        f28163c = 200;
        f28164d = 320;
        f28165e = new qc(jB, null);
    }

    private v80() {
    }

    public static /* synthetic */ androidx.compose.ui.graphics.j5 c(v80 v80Var, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = f28162b;
        }
        return v80Var.b(j10);
    }

    @qd.l
    public final qc a() {
        return f28165e;
    }

    @qd.l
    public final androidx.compose.ui.graphics.j5 b(long j10) {
        return new qc(j10, null);
    }

    public final long d() {
        return f28162b;
    }

    @qd.l
    public final qc e() {
        return f28165e;
    }

    @qd.l
    public final dt f(@qd.l o6 o6Var) {
        dt dtVarP = o6Var.P();
        if (dtVarP != null) {
            return dtVarP;
        }
        c0.e2 e2Var = c0.e2.f67034a;
        dt dtVar = new dt(r6.o(o6Var, e2Var.f()), r6.o(o6Var, e2Var.k()), r6.o(o6Var, e2Var.i()), r6.o(o6Var, e2Var.c()), null);
        o6Var.H1(dtVar);
        return dtVar;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getPlainTooltipContainerColor")
    public final long g(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(102696215, i10, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContainerColor> (Tooltip.kt:626)");
        }
        long jR = r6.r(c0.a2.f66664a.a(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getPlainTooltipContainerShape")
    public final androidx.compose.ui.graphics.j5 h(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(49570325, i10, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContainerShape> (Tooltip.kt:622)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.a2.f66664a.b(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getPlainTooltipContentColor")
    public final long i(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1982928937, i10, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContentColor> (Tooltip.kt:630)");
        }
        long jR = r6.r(c0.a2.f66664a.c(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    public final float j() {
        return f28163c;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getRichTooltipContainerShape")
    public final androidx.compose.ui.graphics.j5 k(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1138709783, i10, -1, "androidx.compose.material3.TooltipDefaults.<get-richTooltipContainerShape> (Tooltip.kt:634)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.e2.f67034a.h(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    public final float l() {
        return f28164d;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Deprecated in favor of rememberTooltipPositionProvider API.", replaceWith = @ReplaceWith(expression = "rememberTooltipPositionProvider(spacingBetweenTooltipAndAnchor)", imports = {}))
    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.ui.window.v m(float f10, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = i90.M();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1047866909, i10, -1, "androidx.compose.material3.TooltipDefaults.rememberPlainTooltipPositionProvider (Tooltip.kt:707)");
        }
        int iF8 = ((androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m())).f8(f10);
        boolean zT = h0Var.T(iF8);
        Object objR0 = h0Var.r0();
        if (zT || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new a(iF8);
            h0Var.h0(objR0);
        }
        a aVar = (a) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return aVar;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Deprecated in favor of rememberTooltipPositionProvider API.", replaceWith = @ReplaceWith(expression = "rememberTooltipPositionProvider(spacingBetweenTooltipAndAnchor)", imports = {}))
    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.ui.window.v n(float f10, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = i90.M();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1538806795, i10, -1, "androidx.compose.material3.TooltipDefaults.rememberRichTooltipPositionProvider (Tooltip.kt:746)");
        }
        int iF8 = ((androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m())).f8(f10);
        boolean zT = h0Var.T(iF8);
        Object objR0 = h0Var.r0();
        if (zT || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new b(iF8);
            h0Var.h0(objR0);
        }
        b bVar = (b) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return bVar;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.ui.window.v o(int i10, float f10, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        if ((i12 & 2) != 0) {
            f10 = i90.M();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-573803578, i11, -1, "androidx.compose.material3.TooltipDefaults.rememberTooltipPositionProvider (Tooltip.kt:849)");
        }
        int iF8 = ((androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m())).f8(f10);
        boolean zT = ((((i11 & 14) ^ 6) > 4 && h0Var.T(i10)) || (i11 & 6) == 4) | h0Var.T(iF8);
        Object objR0 = h0Var.r0();
        if (zT || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new k90(i10, iF8, null);
            h0Var.h0(objR0);
        }
        k90 k90Var = (k90) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return k90Var;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Deprecated in favor of rememberTooltipPositionProvider API that takes a preferred positioning. Please use rememberTooltipPositionProvider with TooltipAnchorPosition.Above if this same behavior is desired.", replaceWith = @ReplaceWith(expression = "rememberTooltipPositionProvider(TooltipAnchorPosition.ABOVE, spacingBetweenTooltipAndAnchor)", imports = {}))
    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.ui.window.v p(float f10, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = i90.M();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1613894159, i10, -1, "androidx.compose.material3.TooltipDefaults.rememberTooltipPositionProvider (Tooltip.kt:799)");
        }
        int iF8 = ((androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m())).f8(f10);
        boolean zT = h0Var.T(iF8);
        Object objR0 = h0Var.r0();
        if (zT || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new c(iF8);
            h0Var.h0(objR0);
        }
        c cVar = (c) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return cVar;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final dt q(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1622312141, i10, -1, "androidx.compose.material3.TooltipDefaults.richTooltipColors (Tooltip.kt:660)");
        }
        dt dtVarF = f(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return dtVarF;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final dt r(long j10, long j11, long j12, long j13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j11 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j12 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j13 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1498555081, i10, -1, "androidx.compose.material3.TooltipDefaults.richTooltipColors (Tooltip.kt:673)");
        }
        long j14 = j10;
        dt dtVarA = f(qj.f26453a.a(h0Var, 6)).a(j14, j11, j12, j13);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return dtVarA;
    }
}