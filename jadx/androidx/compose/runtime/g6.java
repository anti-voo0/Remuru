package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompositionLocal.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00028\u0000H ¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0004¢\u0006\u0004\b\u000e\u0010\rJ\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0004¢\u0006\u0004\b\u000f\u0010\rJ/\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0002\b\u0012H\u0086\u0004¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\tH\u0010¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/g6;", "T", "Landroidx/compose/runtime/r0;", "Lkotlin/Function0;", "defaultFactory", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/runtime/h6;", "value", "Landroidx/compose/runtime/r9;", "i", "(Landroidx/compose/runtime/h6;)Landroidx/compose/runtime/r9;", "e", "(Ljava/lang/Object;)Landroidx/compose/runtime/h6;", "f", "h", "Lkotlin/Function1;", "Landroidx/compose/runtime/s0;", "Lkotlin/ExtensionFunctionType;", "compute", "g", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/h6;", "previous", "d", "(Landroidx/compose/runtime/h6;Landroidx/compose/runtime/r9;)Landroidx/compose/runtime/r9;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class g6<T> extends r0<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f30438c = 0;

    public g6(@qd.l Function0<? extends T> function0) {
        super(function0, null);
    }

    private final r9<T> i(h6<T> h6Var) {
        if (!h6Var.k()) {
            return h6Var.c() != null ? new i1(h6Var.c()) : h6Var.g() != null ? new w1(h6Var.g()) : new f9(h6Var.d());
        }
        e5<T> e5VarG = h6Var.g();
        if (e5VarG == null) {
            T tH = h6Var.h();
            r8<T> r8VarF = h6Var.f();
            if (r8VarF == null) {
                r8VarF = x8.c();
            }
            e5VarG = new ParcelableSnapshotMutableState(tH, r8VarF);
        }
        return new w1(e5VarG);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0034 A[PHI: r5
      0x0034: PHI (r5v2 java.lang.Object) = (r5v5 java.lang.Object), (r5v6 java.lang.Object) binds: [B:17:0x0044, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.compose.runtime.r0
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r9<T> d(@qd.l h6<T> h6Var, @qd.m r9<T> r9Var) {
        Object obj;
        w1 w1Var = null;
        if (r9Var instanceof w1) {
            if (h6Var.k()) {
                w1Var = (w1) r9Var;
                w1Var.f().setValue(h6Var.d());
            }
        } else if (r9Var instanceof f9) {
            if (h6Var.l()) {
                f9 f9Var = (f9) r9Var;
                boolean zG = Intrinsics.g(h6Var.d(), f9Var.f());
                obj = f9Var;
                if (zG) {
                    w1Var = (r9<T>) obj;
                }
            }
        } else if (r9Var instanceof i1) {
            Function1<s0, T> function1C = h6Var.c();
            i1 i1Var = (i1) r9Var;
            Function1<s0, T> function1F = i1Var.f();
            obj = i1Var;
            if (function1C == function1F) {
            }
        }
        return w1Var == null ? i(h6Var) : w1Var;
    }

    @qd.l
    public abstract h6<T> e(T t10);

    @qd.l
    public final h6<T> f(T t10) {
        return e(t10);
    }

    @qd.l
    public final h6<T> g(@qd.l Function1<? super s0, ? extends T> function1) {
        return new h6<>(this, null, false, null, null, function1, false);
    }

    @qd.l
    public final h6<T> h(T t10) {
        h6<T> h6VarE = e(t10);
        h6VarE.j();
        return h6VarE;
    }
}