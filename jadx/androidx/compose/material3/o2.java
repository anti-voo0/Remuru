package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AlertDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001B>\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\r\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/material3/o2;", "", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/window/l;", "properties", "Landroidx/compose/runtime/q;", "content", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function2;)V", "a", "Lkotlin/jvm/functions/Function0;", "c", "()Lkotlin/jvm/functions/Function0;", "b", "Landroidx/compose/ui/g0;", "()Landroidx/compose/ui/g0;", "Landroidx/compose/ui/window/l;", "d", "()Landroidx/compose/ui/window/l;", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class o2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f25495e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f25496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.g0 f25497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.window.l f25498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.runtime.h0, Integer, Unit> f25499d;

    /* JADX WARN: Multi-variable type inference failed */
    public o2(@qd.l Function0<Unit> function0, @qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.ui.window.l lVar, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
        this.f25496a = function0;
        this.f25497b = g0Var;
        this.f25498c = lVar;
        this.f25499d = function2;
    }

    @qd.l
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> a() {
        return this.f25499d;
    }

    @qd.l
    public final androidx.compose.ui.g0 b() {
        return this.f25497b;
    }

    @qd.l
    public final Function0<Unit> c() {
        return this.f25496a;
    }

    @qd.l
    public final androidx.compose.ui.window.l d() {
        return this.f25498c;
    }

    public /* synthetic */ o2(Function0 function0, androidx.compose.ui.g0 g0Var, androidx.compose.ui.window.l lVar, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i10 & 2) != 0 ? androidx.compose.ui.g0.O : g0Var, (i10 & 4) != 0 ? new androidx.compose.ui.window.l(false, false, false, 7, (DefaultConstructorMarker) null) : lVar, function2);
    }
}