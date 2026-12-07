package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LifecycleRetainedValuesStoreOwner.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\bJ$\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0096\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/platform/t2;", "Landroidx/compose/runtime/retain/z;", "Landroidx/compose/runtime/retain/f;", "delegate", "<init>", "(Landroidx/compose/runtime/retain/f;)V", "", "i", "()V", "f", "e", "b", "a", "", "key", "defaultValue", "c", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "value", "d", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Landroidx/compose/runtime/retain/f;", "g", "()Landroidx/compose/runtime/retain/f;", "", "h", "()Z", "isRetainingExitedValues", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class t2 implements androidx.compose.runtime.retain.z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f35683b = androidx.compose.runtime.retain.f.f31060e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.retain.f f35684a;

    /* JADX WARN: Multi-variable type inference failed */
    public t2() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // androidx.compose.runtime.retain.z
    public void a() {
    }

    @Override // androidx.compose.runtime.retain.z
    public void b() {
    }

    @Override // androidx.compose.runtime.retain.z
    @qd.m
    public Object c(@qd.l Object obj, @qd.m Object obj2) {
        return this.f35684a.c(obj, obj2);
    }

    @Override // androidx.compose.runtime.retain.z
    public void d(@qd.l Object obj, @qd.m Object obj2) {
        this.f35684a.d(obj, obj2);
    }

    public final void e() {
        this.f35684a.f();
    }

    public final void f() {
        this.f35684a.b();
    }

    @qd.l
    public final androidx.compose.runtime.retain.f g() {
        return this.f35684a;
    }

    public final boolean h() {
        return this.f35684a.h();
    }

    public final void i() {
        this.f35684a.a();
    }

    public t2(@qd.l androidx.compose.runtime.retain.f fVar) {
        this.f35684a = fVar;
        fVar.b();
    }

    public /* synthetic */ t2(androidx.compose.runtime.retain.f fVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new androidx.compose.runtime.retain.f() : fVar);
    }
}