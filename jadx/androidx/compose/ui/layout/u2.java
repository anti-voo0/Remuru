package androidx.compose.ui.layout;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Placeable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\"%\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/node/u0;", "lookaheadCapablePlaceable", "Landroidx/compose/ui/layout/t2$a;", "a", "(Landroidx/compose/ui/node/u0;)Landroidx/compose/ui/layout/t2$a;", "Landroidx/compose/ui/node/z1;", "owner", "b", "(Landroidx/compose/ui/node/z1;)Landroidx/compose/ui/layout/t2$a;", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/j3;", "", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function1;", "DefaultLayerBlock", "Landroidx/compose/ui/unit/c;", "J", "DefaultConstraints", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Function1<androidx.compose.ui.graphics.j3, Unit> f34320a = a.f34322b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f34321b = androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null);

    /* JADX INFO: compiled from: Placeable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/j3;", "", "d", "(Landroidx/compose/ui/graphics/j3;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<androidx.compose.ui.graphics.j3, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f34322b = new a(1);

        a() {
            super(1);
        }

        public final void d(androidx.compose.ui.graphics.j3 j3Var) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.j3 j3Var) {
            return Unit.f107790a;
        }
    }

    @qd.l
    public static final t2.a a(@qd.l androidx.compose.ui.node.u0 u0Var) {
        return new y0(u0Var);
    }

    @qd.l
    public static final t2.a b(@qd.l androidx.compose.ui.node.z1 z1Var) {
        return new n2(z1Var);
    }
}