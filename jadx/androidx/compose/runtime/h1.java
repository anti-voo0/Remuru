package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: CompositionLocal.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B \u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\t\u001a\u00028\u0000H\u0010¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\r8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/runtime/h1;", "T", "Landroidx/compose/runtime/g6;", "Lkotlin/Function1;", "Landroidx/compose/runtime/s0;", "Lkotlin/ExtensionFunctionType;", "defaultComputation", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "value", "Landroidx/compose/runtime/h6;", "e", "(Ljava/lang/Object;)Landroidx/compose/runtime/h6;", "Landroidx/compose/runtime/i1;", "d", "Landroidx/compose/runtime/i1;", "l", "()Landroidx/compose/runtime/i1;", "defaultValueHolder", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 2)
public final class h1<T> extends g6<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f30443e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final i1<T> f30444d;

    public h1(@qd.l Function1<? super s0, ? extends T> function1) {
        super(new g1(), null);
        this.f30444d = new i1<>(function1);
    }

    public static /* synthetic */ Object j() {
        k();
        throw null;
    }

    private static final Object k() {
        throw o0.a("Unexpected call to default provider");
    }

    @Override // androidx.compose.runtime.r0
    public r9 c() {
        return this.f30444d;
    }

    @Override // androidx.compose.runtime.g6
    @qd.l
    public h6<T> e(T t10) {
        return new h6<>(this, t10, t10 == null, null, null, null, true);
    }

    @qd.l
    public i1<T> l() {
        return this.f30444d;
    }
}