package androidx.compose.animation;

import androidx.compose.ui.graphics.i3;
import androidx.compose.ui.graphics.j3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: SkipToLookaheadSizeNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a)\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/animation/q1;", "scaleToBounds", "Lkotlin/Function0;", "", "isEnabled", "b", "(Landroidx/compose/ui/g0;Landroidx/compose/animation/q1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "a", "Lkotlin/jvm/functions/Function0;", "DefaultEnabled", "animation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Function0<Boolean> f7562a = a.f7563b;

    /* JADX INFO: compiled from: SkipToLookaheadSizeNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f7563b = new a(0);

        a() {
            super(0);
        }

        public final Boolean d() {
            return Boolean.TRUE;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: SkipToLookaheadSizeNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/j3;", "", "d", "(Landroidx/compose/ui/graphics/j3;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<j3, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Boolean> f7564b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function0<Boolean> function0) {
            super(1);
            this.f7564b = function0;
        }

        public final void d(j3 j3Var) {
            j3Var.Q(this.f7564b.invoke().booleanValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(j3 j3Var) {
            d(j3Var);
            return Unit.f107790a;
        }
    }

    @qd.l
    public static final androidx.compose.ui.g0 b(@qd.l androidx.compose.ui.g0 g0Var, @qd.l q1 q1Var, @qd.l Function0<Boolean> function0) {
        return g0Var.w3(Intrinsics.g(q1Var.b(), androidx.compose.ui.layout.n.f34236a.a()) ? i3.c(androidx.compose.ui.g0.O, new b(function0)) : androidx.compose.ui.g0.O).w3(new n2(q1Var, function0));
    }
}