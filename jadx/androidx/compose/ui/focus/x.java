package androidx.compose.ui.focus;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: FocusOrderModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B \u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR(\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/focus/x;", "Landroidx/compose/ui/focus/j0;", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/u;", "", "Lkotlin/ExtensionFunctionType;", "focusOrderReceiver", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/focus/c0;", "focusProperties", "a", "(Landroidx/compose/ui/focus/c0;)V", "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class x implements j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f32132b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<u, Unit> f32133a;

    /* JADX WARN: Multi-variable type inference failed */
    public x(@qd.l Function1<? super u, Unit> function1) {
        this.f32133a = function1;
    }

    @Override // androidx.compose.ui.focus.j0
    public void a(@qd.l c0 c0Var) {
        this.f32133a.invoke(new u(c0Var));
    }

    @qd.l
    public final Function1<u, Unit> b() {
        return this.f32133a;
    }
}