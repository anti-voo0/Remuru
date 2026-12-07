package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00040\f\"\b\b\u0001\u0010\t*\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nH\u0000¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00028\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014\"\u0004\b\u0015\u0010\u0016\u0082\u0001\u0001\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/animation/core/q1;", "T", "", "value", "Landroidx/compose/animation/core/l0;", "easing", "<init>", "(Ljava/lang/Object;Landroidx/compose/animation/core/l0;)V", "Landroidx/compose/animation/core/v;", "V", "Lkotlin/Function1;", "convertToVector", "Lkotlin/Pair;", "d", "(Lkotlin/jvm/functions/Function1;)Lkotlin/Pair;", "a", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "Landroidx/compose/animation/core/l0;", "()Landroidx/compose/animation/core/l0;", "c", "(Landroidx/compose/animation/core/l0;)V", "Landroidx/compose/animation/core/s1$a;", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public abstract class q1<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f6890c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f6891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private l0 f6892b;

    public /* synthetic */ q1(Object obj, l0 l0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, l0Var);
    }

    @qd.l
    public final l0 a() {
        return this.f6892b;
    }

    public final T b() {
        return this.f6891a;
    }

    public final void c(@qd.l l0 l0Var) {
        this.f6892b = l0Var;
    }

    @qd.l
    public final <V extends v> Pair<V, l0> d(@qd.l Function1<? super T, ? extends V> function1) {
        return new Pair<>(function1.invoke(this.f6891a), this.f6892b);
    }

    private q1(T t10, l0 l0Var) {
        this.f6891a = t10;
        this.f6892b = l0Var;
    }
}