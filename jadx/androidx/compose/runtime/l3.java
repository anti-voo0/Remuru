package androidx.compose.runtime;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: ValueHolders.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0013\u001a\u00028\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/runtime/l3;", "T", "Landroidx/compose/runtime/r9;", "Lkotlin/Function0;", "valueProducer", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/runtime/y5;", "map", "b", "(Landroidx/compose/runtime/y5;)Ljava/lang/Object;", "Landroidx/compose/runtime/r0;", "local", "Landroidx/compose/runtime/h6;", "a", "(Landroidx/compose/runtime/r0;)Landroidx/compose/runtime/h6;", "Lkotlin/Lazy;", "c", "()Ljava/lang/Object;", "current", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class l3<T> implements r9<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f30843b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Lazy f30844a;

    public l3(@qd.l Function0<? extends T> function0) {
        this.f30844a = LazyKt.c(function0);
    }

    private final T c() {
        return (T) this.f30844a.getValue();
    }

    @Override // androidx.compose.runtime.r9
    @qd.l
    public h6<T> a(@qd.l r0<T> r0Var) {
        throw o0.a("Cannot produce a provider from a lazy value holder");
    }

    @Override // androidx.compose.runtime.r9
    public T b(@qd.l y5 y5Var) {
        return (T) this.f30844a.getValue();
    }
}