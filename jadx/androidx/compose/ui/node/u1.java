package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ObserverModifierNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/node/u1;", "Landroidx/compose/ui/node/a2;", "Landroidx/compose/ui/node/s1;", "observerNode", "<init>", "(Landroidx/compose/ui/node/s1;)V", "a", "Landroidx/compose/ui/node/s1;", "b", "()Landroidx/compose/ui/node/s1;", "", "E3", "()Z", "isValidOwnerScope", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class u1 implements a2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f34829c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final s1 f34831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final b f34828b = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final Function1<u1, Unit> f34830d = a.f34832b;

    /* JADX INFO: compiled from: ObserverModifierNode.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/u1;", "it", "", "d", "(Landroidx/compose/ui/node/u1;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<u1, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f34832b = new a(1);

        a() {
            super(1);
        }

        public final void d(u1 u1Var) {
            if (u1Var.E3()) {
                u1Var.b().X7();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(u1 u1Var) {
            d(u1Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ObserverModifierNode.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/node/u1$b;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/ui/node/u1;", "", "OnObserveReadsChanged", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @qd.l
        public final Function1<u1, Unit> a() {
            return u1.f34830d;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public u1(@qd.l s1 s1Var) {
        this.f34831a = s1Var;
    }

    @Override // androidx.compose.ui.node.a2
    public boolean E3() {
        return this.f34831a.z().Lb();
    }

    @qd.l
    public final s1 b() {
        return this.f34831a;
    }
}