package androidx.compose.ui.input.rotary;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: RotaryInputModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fR0\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R0\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/input/rotary/d;", "Landroidx/compose/ui/input/rotary/c;", "Landroidx/compose/ui/g0$d;", "Lkotlin/Function1;", "Landroidx/compose/ui/input/rotary/e;", "", "onEvent", "onPreEvent", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "event", "J9", "(Landroidx/compose/ui/input/rotary/e;)Z", "e7", "p", "Lkotlin/jvm/functions/Function1;", "gc", "()Lkotlin/jvm/functions/Function1;", "ic", "(Lkotlin/jvm/functions/Function1;)V", "q", "hc", "jc", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class d extends g0.d implements c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @m
    private Function1<? super e, Boolean> f34007p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @m
    private Function1<? super e, Boolean> f34008q;

    public d(@m Function1<? super e, Boolean> function1, @m Function1<? super e, Boolean> function12) {
        this.f34007p = function1;
        this.f34008q = function12;
    }

    @Override // androidx.compose.ui.input.rotary.c
    public boolean J9(@l e eVar) {
        Function1<? super e, Boolean> function1 = this.f34007p;
        if (function1 != null) {
            return function1.invoke(eVar).booleanValue();
        }
        return false;
    }

    @Override // androidx.compose.ui.input.rotary.c
    public boolean e7(@l e eVar) {
        Function1<? super e, Boolean> function1 = this.f34008q;
        if (function1 != null) {
            return function1.invoke(eVar).booleanValue();
        }
        return false;
    }

    @m
    public final Function1<e, Boolean> gc() {
        return this.f34007p;
    }

    @m
    public final Function1<e, Boolean> hc() {
        return this.f34008q;
    }

    public final void ic(@m Function1<? super e, Boolean> function1) {
        this.f34007p = function1;
    }

    public final void jc(@m Function1<? super e, Boolean> function1) {
        this.f34008q = function1;
    }
}