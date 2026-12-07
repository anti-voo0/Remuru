package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CompositionLocal.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\b\u0004\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\tH ¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\t8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0015\u001a\u00028\u00008Ç\u0002¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\r\u0010\u0012\u0082\u0001\u0001\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/runtime/r0;", "T", "", "Lkotlin/Function0;", "defaultFactory", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/runtime/h6;", "value", "Landroidx/compose/runtime/r9;", "previous", "d", "(Landroidx/compose/runtime/h6;Landroidx/compose/runtime/r9;)Landroidx/compose/runtime/r9;", "a", "Landroidx/compose/runtime/r9;", "c", "()Landroidx/compose/runtime/r9;", "defaultValueHolder", "(Landroidx/compose/runtime/h0;I)Ljava/lang/Object;", "b", "(Landroidx/compose/runtime/h0;I)V", "current", "Landroidx/compose/runtime/g6;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class r0<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f31030b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r9<T> f31031a;

    public /* synthetic */ r0(Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0);
    }

    public static /* synthetic */ void b(h0 h0Var, int i10) {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 3613, key = 2023513938, startOffset = 3544)
    @JvmName(name = "getCurrent")
    @j6
    @q
    public final T a(@qd.m h0 h0Var, int i10) {
        return (T) h0Var.f0(this);
    }

    @qd.l
    public r9<T> c() {
        return this.f31031a;
    }

    @qd.l
    public abstract r9<T> d(@qd.l h6<T> h6Var, @qd.m r9<T> r9Var);

    private r0(Function0<? extends T> function0) {
        this.f31031a = new l3(function0);
    }
}