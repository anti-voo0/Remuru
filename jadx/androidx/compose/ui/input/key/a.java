package androidx.compose.ui.input.key;

import android.view.KeyEvent;
import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SoftwareKeyboardInterceptionModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fR0\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R0\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/input/key/a;", "Landroidx/compose/ui/input/key/l;", "Landroidx/compose/ui/g0$d;", "Lkotlin/Function1;", "Landroidx/compose/ui/input/key/c;", "", "onEvent", "onPreEvent", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "event", "g2", "(Landroid/view/KeyEvent;)Z", "L0", "p", "Lkotlin/jvm/functions/Function1;", "gc", "()Lkotlin/jvm/functions/Function1;", "ic", "(Lkotlin/jvm/functions/Function1;)V", "q", "hc", "jc", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class a extends g0.d implements l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private Function1<? super c, Boolean> f33559p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private Function1<? super c, Boolean> f33560q;

    public a(@qd.m Function1<? super c, Boolean> function1, @qd.m Function1<? super c, Boolean> function12) {
        this.f33559p = function1;
        this.f33560q = function12;
    }

    @Override // androidx.compose.ui.input.key.l
    public boolean L0(@qd.l KeyEvent keyEvent) {
        Function1<? super c, Boolean> function1 = this.f33560q;
        if (function1 != null) {
            return function1.invoke(c.a(keyEvent)).booleanValue();
        }
        return false;
    }

    @Override // androidx.compose.ui.input.key.l
    public boolean g2(@qd.l KeyEvent keyEvent) {
        Function1<? super c, Boolean> function1 = this.f33559p;
        if (function1 != null) {
            return function1.invoke(c.a(keyEvent)).booleanValue();
        }
        return false;
    }

    @qd.m
    public final Function1<c, Boolean> gc() {
        return this.f33559p;
    }

    @qd.m
    public final Function1<c, Boolean> hc() {
        return this.f33560q;
    }

    public final void ic(@qd.m Function1<? super c, Boolean> function1) {
        this.f33559p = function1;
    }

    public final void jc(@qd.m Function1<? super c, Boolean> function1) {
        this.f33560q = function1;
    }
}