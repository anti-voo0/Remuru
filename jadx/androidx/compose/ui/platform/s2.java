package androidx.compose.ui.platform;

import androidx.compose.runtime.t8;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidWindowInfo.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086\b¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\tR\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R+\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010!R\u0014\u0010$\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010!¨\u0006%"}, d2 = {"Landroidx/compose/ui/platform/s2;", "Landroidx/compose/ui/platform/s5;", "<init>", "()V", "Lkotlin/Function0;", "Landroidx/compose/ui/platform/t1;", "calculateContainerSize", "", "i", "(Lkotlin/jvm/functions/Function0;)V", "onInitializeContainerSize", "g", "a", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/runtime/e5;", "b", "Landroidx/compose/runtime/e5;", "_containerSize", "", "<set-?>", "c", "d", "()Z", "h", "(Z)V", "isWindowFocused", "Landroidx/compose/ui/input/pointer/s0;", "value", "()I", "f", "(I)V", "keyboardModifiers", "Landroidx/compose/ui/unit/v;", "()J", "containerSize", "Landroidx/compose/ui/unit/m;", "containerDpSize", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nAndroidWindowInfo.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidWindowInfo.android.kt\nandroidx/compose/ui/platform/LazyWindowInfo\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n85#2:164\n117#2,2:165\n1#3:167\n*S KotlinDebug\n*F\n+ 1 AndroidWindowInfo.android.kt\nandroidx/compose/ui/platform/LazyWindowInfo\n*L\n47#1:164\n47#1:165,2\n*E\n"})
public final class s2 implements s5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f35671d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private Function0<t1> f35672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private androidx.compose.runtime.e5<t1> f35673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f35674c = t8.l(Boolean.FALSE, null, 2, null);

    @Override // androidx.compose.ui.platform.s5
    public long a() {
        t1 t1VarInvoke;
        if (this.f35673b == null) {
            Function0<t1> function0 = this.f35672a;
            if (function0 == null || (t1VarInvoke = function0.invoke()) == null) {
                t1.f35678c.getClass();
                t1VarInvoke = t1.f35680e;
            }
            this.f35673b = t8.l(t1VarInvoke, null, 2, null);
            this.f35672a = null;
        }
        androidx.compose.runtime.e5<t1> e5Var = this.f35673b;
        Intrinsics.m(e5Var);
        return ((t1) e5Var.getValue()).b();
    }

    @Override // androidx.compose.ui.platform.s5
    public int b() {
        t5.f35685d.getClass();
        return ((androidx.compose.ui.input.pointer.s0) t5.f35687f.getValue()).g();
    }

    @Override // androidx.compose.ui.platform.s5
    public long c() {
        t1 t1VarInvoke;
        if (this.f35673b == null) {
            Function0<t1> function0 = this.f35672a;
            if (function0 == null || (t1VarInvoke = function0.invoke()) == null) {
                t1.f35678c.getClass();
                t1VarInvoke = t1.f35680e;
            }
            this.f35673b = t8.l(t1VarInvoke, null, 2, null);
            this.f35672a = null;
        }
        androidx.compose.runtime.e5<t1> e5Var = this.f35673b;
        Intrinsics.m(e5Var);
        return ((t1) e5Var.getValue()).c();
    }

    @Override // androidx.compose.ui.platform.s5
    public boolean d() {
        return ((Boolean) this.f35674c.getValue()).booleanValue();
    }

    public void f(int i10) {
        t5.f35685d.getClass();
        t5.f35687f.setValue(androidx.compose.ui.input.pointer.s0.a(i10));
    }

    public final void g(@qd.m Function0<t1> function0) {
        if (this.f35673b == null) {
            this.f35672a = function0;
        }
    }

    public void h(boolean z10) {
        this.f35674c.setValue(Boolean.valueOf(z10));
    }

    public final void i(@qd.l Function0<t1> function0) {
        androidx.compose.runtime.e5<t1> e5Var = this.f35673b;
        if (e5Var != null) {
            e5Var.setValue(function0.invoke());
        }
    }
}