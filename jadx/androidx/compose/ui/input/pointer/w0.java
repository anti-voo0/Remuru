package androidx.compose.ui.input.pointer;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: PointerInteropFilter.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/input/pointer/w0;", "Lkotlin/Function1;", "", "", "<init>", "()V", "disallowIntercept", "e", "(Z)V", "Landroidx/compose/ui/input/pointer/p0;", "a", "Landroidx/compose/ui/input/pointer/p0;", "d", "()Landroidx/compose/ui/input/pointer/p0;", "h", "(Landroidx/compose/ui/input/pointer/p0;)V", "pointerInteropFilter", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class w0 implements Function1<Boolean, Unit> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f33987b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private p0 f33988a;

    @qd.m
    public final p0 d() {
        return this.f33988a;
    }

    public void e(boolean z10) {
        p0 p0Var = this.f33988a;
        if (p0Var != null) {
            p0Var.e(z10);
        }
    }

    public final void h(@qd.m p0 p0Var) {
        this.f33988a = p0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        e(bool.booleanValue());
        return Unit.f107790a;
    }
}