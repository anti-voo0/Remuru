package androidx.compose.ui.focus;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FocusRequesterModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/focus/r0;", "Landroidx/compose/ui/focus/p0;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/focus/k0;", "focusRequester", "<init>", "(Landroidx/compose/ui/focus/k0;)V", "", "Pb", "()V", "Qb", "p", "Landroidx/compose/ui/focus/k0;", "J1", "()Landroidx/compose/ui/focus/k0;", "gc", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusRequesterModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusRequesterModifier.kt\nandroidx/compose/ui/focus/FocusRequesterNode\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,79:1\n643#2,2:80\n648#2,2:82\n*S KotlinDebug\n*F\n+ 1 FocusRequesterModifier.kt\nandroidx/compose/ui/focus/FocusRequesterNode\n*L\n71#1:80,2\n75#1:82,2\n*E\n"})
final class r0 extends g0.d implements p0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private k0 f32117p;

    public r0(@qd.l k0 k0Var) {
        this.f32117p = k0Var;
    }

    @qd.l
    public final k0 J1() {
        return this.f32117p;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        this.f32117p.g().add(this);
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        this.f32117p.g().remove(this);
    }

    public final void gc(@qd.l k0 k0Var) {
        this.f32117p = k0Var;
    }
}