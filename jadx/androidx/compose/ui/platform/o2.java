package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: InspectableValue.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B \u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bR%\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/platform/o2;", "Landroidx/compose/ui/platform/k2;", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/n2;", "", "Lkotlin/ExtensionFunctionType;", "info", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "a", "Lkotlin/jvm/functions/Function1;", "b", "Landroidx/compose/ui/platform/n2;", "_values", "c", "()Landroidx/compose/ui/platform/n2;", "values", "", "l0", "()Ljava/lang/String;", "nameFallback", "", "o", "()Ljava/lang/Object;", "valueOverride", "Lkotlin/sequences/Sequence;", "Landroidx/compose/ui/platform/f5;", "O", "()Lkotlin/sequences/Sequence;", "inspectableElements", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public abstract class o2 implements k2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f35573c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<n2, Unit> f35574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private n2 f35575b;

    /* JADX WARN: Multi-variable type inference failed */
    public o2(@qd.l Function1<? super n2, Unit> function1) {
        this.f35574a = function1;
    }

    private final n2 c() {
        n2 n2Var = this.f35575b;
        if (n2Var == null) {
            n2Var = new n2();
            this.f35574a.invoke(n2Var);
        }
        this.f35575b = n2Var;
        return n2Var;
    }

    @Override // androidx.compose.ui.platform.k2
    @qd.l
    public Sequence<f5> O() {
        return c().b();
    }

    @Override // androidx.compose.ui.platform.k2
    @qd.m
    public String l0() {
        return c().a();
    }

    @Override // androidx.compose.ui.platform.k2
    @qd.m
    public Object o() {
        return c().c();
    }
}