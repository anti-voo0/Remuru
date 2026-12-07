package androidx.compose.animation;

import androidx.compose.animation.core.l5;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimateBoundsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a7\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/ui/layout/b1;", "lookaheadScope", "modifier", "Landroidx/compose/animation/y;", "boundsTransform", "", "animateMotionFrameOfReference", "c", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/b1;Landroidx/compose/ui/g0;Landroidx/compose/animation/y;Z)Landroidx/compose/ui/g0;", "a", "Landroidx/compose/animation/y;", "DefaultBoundsTransform", "animation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final y f7187a = new g();

    /* JADX INFO: compiled from: AnimateBoundsModifier.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/unit/v;", "<unused var>", "Landroidx/compose/ui/unit/c;", "constraints", "d", "(JJ)J"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function2<androidx.compose.ui.unit.v, androidx.compose.ui.unit.c, androidx.compose.ui.unit.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f7188b = new a(2);

        a() {
            super(2);
        }

        public final long d(long j10, long j11) {
            return j11;
        }

        @Override // kotlin.jvm.functions.Function2
        public androidx.compose.ui.unit.c invoke(androidx.compose.ui.unit.v vVar, androidx.compose.ui.unit.c cVar) {
            vVar.q();
            return androidx.compose.ui.unit.c.a(cVar.x());
        }
    }

    /* JADX INFO: compiled from: AnimateBoundsModifier.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/unit/v;", "animatedSize", "Landroidx/compose/ui/unit/c;", "<unused var>", "d", "(JJ)J"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAnimateBoundsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/AnimateBoundsModifierKt$animateBounds$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,555:1\n54#2:556\n59#2:558\n85#3:557\n90#3:559\n*S KotlinDebug\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/AnimateBoundsModifierKt$animateBounds$2\n*L\n153#1:556\n153#1:558\n153#1:557\n153#1:559\n*E\n"})
    static final class b extends Lambda implements Function2<androidx.compose.ui.unit.v, androidx.compose.ui.unit.c, androidx.compose.ui.unit.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f7189b = new b(2);

        b() {
            super(2);
        }

        public final long d(long j10, long j11) {
            return androidx.compose.ui.unit.c.f37204b.c((int) (j10 >> 32), (int) (j10 & 4294967295L));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ androidx.compose.ui.unit.c invoke(androidx.compose.ui.unit.v vVar, androidx.compose.ui.unit.c cVar) {
            return androidx.compose.ui.unit.c.a(d(vVar.q(), cVar.x()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.core.z0 b(o0.j jVar, o0.j jVar2) {
        return new androidx.compose.animation.core.s2(1.0f, 400.0f, l5.h(o0.j.f114495e));
    }

    @qd.l
    public static final androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.ui.layout.b1 b1Var, @qd.l androidx.compose.ui.g0 g0Var2, @qd.l y yVar, boolean z10) {
        return g0Var.w3(new u(b1Var, yVar, a.f7188b, z10)).w3(g0Var2).w3(new u(b1Var, yVar, b.f7189b, z10));
    }

    public static /* synthetic */ androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.g0 g0Var2, y yVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            g0Var2 = androidx.compose.ui.g0.O;
        }
        if ((i10 & 4) != 0) {
            yVar = f7187a;
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return c(g0Var, b1Var, g0Var2, yVar, z10);
    }
}