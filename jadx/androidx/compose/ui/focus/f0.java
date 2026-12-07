package androidx.compose.ui.focus;

import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: FocusProperties.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0000¢\u0006\u0002\b\u0005*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a*\u0010\u000b\u001a\u00020\b*\u00020\b2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u0000¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/ui/focus/h;", "Landroidx/compose/ui/focus/k0;", "Landroidx/compose/ui/focus/i;", "", "Lkotlin/ExtensionFunctionType;", "c", "(Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/g0;", "Landroidx/compose/ui/focus/c0;", "scope", "b", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class f0 {

    /* JADX INFO: compiled from: FocusProperties.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements j0, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function1 f32063a;

        a(Function1 function1) {
            this.f32063a = function1;
        }

        @Override // androidx.compose.ui.focus.j0
        public final /* synthetic */ void a(c0 c0Var) {
            this.f32063a.invoke(c0Var);
        }

        public final boolean equals(@qd.m Object obj) {
            if ((obj instanceof j0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @qd.l
        public final Function<?> getFunctionDelegate() {
            return this.f32063a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* JADX INFO: compiled from: FocusProperties.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/focus/i;", "", "d", "(Landroidx/compose/ui/focus/i;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<i, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<h, k0> f32064b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super h, k0> function1) {
            super(1);
            this.f32064b = function1;
        }

        public final void d(i iVar) {
            k0 k0VarInvoke = this.f32064b.invoke(h.i(iVar.c()));
            k0.f32096b.getClass();
            if (k0VarInvoke == k0.f32099e) {
                iVar.a();
            } else if (k0VarInvoke != k0.f32098d) {
                k0.j(k0VarInvoke, 0, 1, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(i iVar) {
            d(iVar);
            return Unit.f107790a;
        }
    }

    public static final Function1 a(Function1 function1) {
        return new b(function1);
    }

    @qd.l
    public static final androidx.compose.ui.g0 b(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function1<? super c0, Unit> function1) {
        return g0Var.w3(new d0(new a(function1)));
    }

    private static final Function1<i, Unit> c(Function1<? super h, k0> function1) {
        return new b(function1);
    }
}