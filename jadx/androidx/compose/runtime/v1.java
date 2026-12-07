package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: CompositionLocal.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\t\u001a\u00028\u0000H\u0010¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/v1;", "T", "Landroidx/compose/runtime/g6;", "Landroidx/compose/runtime/r8;", "policy", "Lkotlin/Function0;", "defaultFactory", "<init>", "(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;)V", "value", "Landroidx/compose/runtime/h6;", "e", "(Ljava/lang/Object;)Landroidx/compose/runtime/h6;", "d", "Landroidx/compose/runtime/r8;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 2)
public final class v1<T> extends g6<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f31482e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final r8<T> f31483d;

    public v1(@qd.l r8<T> r8Var, @qd.l Function0<? extends T> function0) {
        super(function0, null);
        this.f31483d = r8Var;
    }

    @Override // androidx.compose.runtime.g6
    @qd.l
    public h6<T> e(T t10) {
        return new h6<>(this, t10, t10 == null, this.f31483d, null, null, true);
    }
}