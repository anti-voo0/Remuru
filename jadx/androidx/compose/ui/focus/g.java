package androidx.compose.ui.focus;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FocusChangedModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/focus/g;", "Landroidx/compose/ui/focus/m;", "Landroidx/compose/ui/g0$d;", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/v0;", "", "onFocusChanged", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "focusState", "e0", "(Landroidx/compose/ui/focus/v0;)V", "p", "Lkotlin/jvm/functions/Function1;", "gc", "()Lkotlin/jvm/functions/Function1;", "hc", "q", "Landroidx/compose/ui/focus/v0;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class g extends g0.d implements m {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private Function1<? super v0, Unit> f32066p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private v0 f32067q;

    public g(@qd.l Function1<? super v0, Unit> function1) {
        this.f32066p = function1;
    }

    @Override // androidx.compose.ui.focus.m
    public void e0(@qd.l v0 v0Var) {
        if (Intrinsics.g(this.f32067q, v0Var)) {
            return;
        }
        this.f32067q = v0Var;
        this.f32066p.invoke(v0Var);
    }

    @qd.l
    public final Function1<v0, Unit> gc() {
        return this.f32066p;
    }

    public final void hc(@qd.l Function1<? super v0, Unit> function1) {
        this.f32066p = function1;
    }
}