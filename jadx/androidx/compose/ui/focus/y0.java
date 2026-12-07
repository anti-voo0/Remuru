package androidx.compose.ui.focus;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: FocusTargetModifierNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001aU\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032:\b\u0002\u0010\f\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/focus/x0;", "a", "()Landroidx/compose/ui/focus/x0;", "Landroidx/compose/ui/focus/d1;", "focusability", "Lkotlin/Function2;", "Landroidx/compose/ui/focus/v0;", "Lkotlin/ParameterName;", "name", "previous", "current", "", "onFocusChange", "b", "(ILkotlin/jvm/functions/Function2;)Landroidx/compose/ui/focus/x0;", "Lo0/j;", "d", "(Landroidx/compose/ui/focus/x0;)Lo0/j;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class y0 {

    /* JADX INFO: compiled from: FocusTargetModifierNode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<z0, Unit> {
        a(Object obj) {
            super(1, obj, f1.class, "onDispatchEventsCompleted", "onDispatchEventsCompleted(Landroidx/compose/ui/focus/FocusTargetNode;)V", 0);
        }

        public final void i(z0 z0Var) {
            ((f1) this.receiver).a(z0Var);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(z0 z0Var) {
            i(z0Var);
            return Unit.f107790a;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the other overload with added parameters for focusability and onFocusChange")
    public static final /* synthetic */ x0 a() {
        return new z0(0, false, null, new a(f1.f32065a), 7, null);
    }

    @qd.l
    public static final x0 b(int i10, @qd.m Function2<? super v0, ? super v0, Unit> function2) {
        return new z0(i10, false, function2, null, 10, null);
    }

    public static x0 c(int i10, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            d1.f32041b.getClass();
            i10 = d1.f32042c;
        }
        if ((i11 & 2) != 0) {
            function2 = null;
        }
        return b(i10, function2);
    }

    @qd.m
    public static final o0.j d(@qd.l x0 x0Var) {
        if (x0Var.z().Lb()) {
            w0 w0Var = (w0) x0Var.K6();
            if (w0Var.c()) {
                if (w0Var.a()) {
                    return z0.sc((z0) x0Var, null, 1, null);
                }
                z0 z0VarM = androidx.compose.ui.node.k.A(x0Var).Y().m();
                if (z0VarM != null) {
                    return z0VarM.rc(androidx.compose.ui.node.k.x(x0Var));
                }
            }
        }
        return null;
    }
}