package androidx.lifecycle.compose;

import androidx.compose.runtime.internal.y0;
import androidx.lifecycle.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: LifecycleEffect.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u000b\u001a\u00020\n2\u0019\b\u0004\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\b¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/lifecycle/compose/a0;", "Landroidx/lifecycle/o0;", "Landroidx/lifecycle/d0;", "lifecycle", "<init>", "(Landroidx/lifecycle/d0;)V", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "onStopOrDisposeEffect", "Landroidx/lifecycle/compose/b0;", "a", "(Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/compose/b0;", "Landroidx/lifecycle/d0;", "getLifecycle", "()Landroidx/lifecycle/d0;", "lifecycle-runtime-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@y0(parameters = 0)
public final class a0 implements o0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f46602b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.lifecycle.d0 f46603a;

    /* JADX INFO: compiled from: LifecycleEffect.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/lifecycle/compose/a0$a", "Landroidx/lifecycle/compose/b0;", "", "a", "()V", "lifecycle-runtime-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 176)
    public static final class a implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<o0, Unit> f46604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0 f46605b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super o0, Unit> function1, a0 a0Var) {
            this.f46604a = function1;
            this.f46605b = a0Var;
        }

        @Override // androidx.lifecycle.compose.b0
        public void a() {
            this.f46604a.invoke(this.f46605b);
        }
    }

    public a0(@qd.l androidx.lifecycle.d0 d0Var) {
        this.f46603a = d0Var;
    }

    @qd.l
    public final b0 a(@qd.l Function1<? super o0, Unit> function1) {
        return new a(function1, this);
    }

    @Override // androidx.lifecycle.o0
    @qd.l
    public androidx.lifecycle.d0 getLifecycle() {
        return this.f46603a;
    }
}