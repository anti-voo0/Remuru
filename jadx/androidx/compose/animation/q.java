package androidx.compose.animation;

import androidx.compose.animation.core.n3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimatedVisibility.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0003"}, d2 = {"Landroidx/compose/animation/q;", "", "Landroidx/compose/ui/g0;", "Landroidx/compose/animation/n0;", "enter", "Landroidx/compose/animation/p0;", "exit", "", "label", "d", "(Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;)Landroidx/compose/ui/g0;", "Landroidx/compose/animation/core/n3;", "Landroidx/compose/animation/i0;", "b", "()Landroidx/compose/animation/core/n3;", "transition", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityScope\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,877:1\n110#2:878\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityScope\n*L\n649#1:878\n*E\n"})
public interface q {

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @qd.l
        @Deprecated
        public static androidx.compose.ui.g0 a(@qd.l q qVar, @qd.l androidx.compose.ui.g0 g0Var, @qd.l n0 n0Var, @qd.l p0 p0Var, @qd.l String str) {
            return q.super.d(g0Var, n0Var, p0Var, str);
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityScope\n*L\n1#1,156:1\n650#2,5:157\n*E\n"})
    public static final class b extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n0 f7565b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p0 f7566c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f7567d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(n0 n0Var, p0 p0Var, String str) {
            super(1);
            this.f7565b = n0Var;
            this.f7566c = p0Var;
            this.f7567d = str;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("animateEnterExit");
            n2Var.b().c("enter", this.f7565b);
            n2Var.b().c("exit", this.f7566c);
            n2Var.b().c("label", this.f7567d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/g0;", "d", "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function3<androidx.compose.ui.g0, androidx.compose.runtime.h0, Integer, androidx.compose.ui.g0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n0 f7569c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p0 f7570d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f7571e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(n0 n0Var, p0 p0Var, String str) {
            super(3);
            this.f7569c = n0Var;
            this.f7570d = p0Var;
            this.f7571e = str;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 37927, key = 1840112047, startOffset = 37839)
        @androidx.compose.runtime.q
        public final androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(1840112047);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1840112047, i10, -1, "androidx.compose.animation.AnimatedVisibilityScope.animateEnterExit.<anonymous> (AnimatedVisibility.kt:655)");
            }
            androidx.compose.ui.g0 g0VarW3 = g0Var.w3(l0.h(q.this.b(), this.f7569c, this.f7570d, false, null, this.f7571e, h0Var, 0, 12));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return g0VarW3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.ui.g0 r(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(g0Var, h0Var, num.intValue());
        }
    }

    static /* synthetic */ androidx.compose.ui.g0 c(q qVar, androidx.compose.ui.g0 g0Var, n0 n0Var, p0 p0Var, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateEnterExit");
        }
        if ((i10 & 1) != 0) {
            n0Var = l0.p(null, 0.0f, 3, null);
        }
        if ((i10 & 2) != 0) {
            p0Var = l0.r(null, 0.0f, 3, null);
        }
        if ((i10 & 4) != 0) {
            str = "animateEnterExit";
        }
        return qVar.d(g0Var, n0Var, p0Var, str);
    }

    @qd.l
    n3<i0> b();

    @qd.l
    default androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, @qd.l n0 n0Var, @qd.l p0 p0Var, @qd.l String str) {
        return androidx.compose.ui.n.f(g0Var, androidx.compose.ui.platform.l2.e() ? new b(n0Var, p0Var, str) : androidx.compose.ui.platform.l2.b(), new c(n0Var, p0Var, str));
    }
}