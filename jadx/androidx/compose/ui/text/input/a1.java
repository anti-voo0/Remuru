package androidx.compose.ui.text.input;

import androidx.annotation.c1;
import androidx.compose.animation.core.a2;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TextInputService.kt */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use PlatformTextInputModifierNode instead.")
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JM\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\r0\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0019\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001b\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR(\u0010!\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001ej\n\u0012\u0006\u0012\u0004\u0018\u00010\u0011`\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010 R\u0016\u0010#\u001a\u0004\u0018\u00010\u00118@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/ui/text/input/a1;", "", "Landroidx/compose/ui/text/input/q0;", "platformTextInputService", "<init>", "(Landroidx/compose/ui/text/input/q0;)V", "Landroidx/compose/ui/text/input/y0;", "value", "Landroidx/compose/ui/text/input/u;", "imeOptions", "Lkotlin/Function1;", "", "Landroidx/compose/ui/text/input/j;", "", "onEditCommand", "Landroidx/compose/ui/text/input/t;", "onImeActionPerformed", "Landroidx/compose/ui/text/input/g1;", "d", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/text/input/g1;", "e", "()V", "session", "g", "(Landroidx/compose/ui/text/input/g1;)V", "f", "c", "b", "a", "Landroidx/compose/ui/text/input/q0;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/ui/text/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "_currentInputSession", "()Landroidx/compose/ui/text/input/g1;", "currentInputSession", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public class a1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36625c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final q0 f36626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final AtomicReference<g1> f36627b = new AtomicReference<>(null);

    public a1(@qd.l q0 q0Var) {
        this.f36626a = q0Var;
    }

    @qd.m
    public final g1 a() {
        return this.f36627b.get();
    }

    @Deprecated(message = "Use SoftwareKeyboardController.hide or TextInputSession.hideSoftwareKeyboard instead.", replaceWith = @ReplaceWith(expression = "textInputSession.hideSoftwareKeyboard()", imports = {}))
    public final void b() {
        this.f36626a.e();
    }

    @Deprecated(message = "Use SoftwareKeyboardController.show or TextInputSession.showSoftwareKeyboard instead.", replaceWith = @ReplaceWith(expression = "textInputSession.showSoftwareKeyboard()", imports = {}))
    public final void c() {
        if (a() != null) {
            this.f36626a.f();
        }
    }

    @qd.l
    public g1 d(@qd.l y0 y0Var, @qd.l u uVar, @qd.l Function1<? super List<? extends j>, Unit> function1, @qd.l Function1<? super t, Unit> function12) {
        this.f36626a.h(y0Var, uVar, function1, function12);
        g1 g1Var = new g1(this, this.f36626a);
        this.f36627b.set(g1Var);
        return g1Var;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.compose.ui.text.z
    public final void e() {
        this.f36626a.d();
        this.f36627b.set(new g1(this, this.f36626a));
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.compose.ui.text.z
    public final void f() {
        this.f36627b.set(null);
        this.f36626a.a();
    }

    public void g(@qd.l g1 g1Var) {
        if (a2.a(this.f36627b, g1Var, null)) {
            this.f36626a.a();
        }
    }
}