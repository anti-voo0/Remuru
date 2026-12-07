package androidx.compose.runtime.livedata;

import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.q;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y8;
import androidx.lifecycle.c1;
import androidx.lifecycle.compose.d0;
import androidx.lifecycle.o0;
import androidx.lifecycle.v0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: LiveDataAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a'\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a7\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0005\"\b\b\u0001\u0010\u0000*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00012\u0006\u0010\u0006\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"T", "Landroidx/lifecycle/v0;", "Landroidx/compose/runtime/d9;", "c", "(Landroidx/lifecycle/v0;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "R", "initial", "d", "(Landroidx/lifecycle/v0;Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "runtime-livedata"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLiveDataAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveDataAdapter.kt\nandroidx/compose/runtime/livedata/LiveDataAdapterKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,70:1\n75#2:71\n1047#3,6:72\n1047#3,6:78\n68#4,5:84\n*S KotlinDebug\n*F\n+ 1 LiveDataAdapter.kt\nandroidx/compose/runtime/livedata/LiveDataAdapterKt\n*L\n58#1:71\n59#1:72,6\n63#1:78,6\n66#1:84,5\n*E\n"})
public final class c {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LiveDataAdapter.kt\nandroidx/compose/runtime/livedata/LiveDataAdapterKt\n*L\n1#1,629:1\n66#2:630\n*E\n"})
    public static final class a implements r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v0 f30862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1 f30863b;

        public a(v0 v0Var, c1 c1Var) {
            this.f30862a = v0Var;
            this.f30863b = c1Var;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f30862a.p(this.f30863b);
        }
    }

    public static void a(e5 e5Var, Object obj) {
        e5Var.setValue(obj);
    }

    @k0(endOffset = 1650, key = -2027206144, startOffset = 1579)
    @l
    @q
    public static final <T> d9<T> c(@l v0<T> v0Var, @m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-2027206144, i10, -1, "androidx.compose.runtime.livedata.observeAsState (LiveDataAdapter.kt:39)");
        }
        d9<T> d9VarD = d(v0Var, v0Var.f(), h0Var, i10 & 14);
        if (j0.G()) {
            j0.P();
        }
        return d9VarD;
    }

    @k0(endOffset = 2928, key = 411178300, startOffset = 2405)
    @l
    @q
    public static final <R, T extends R> d9<R> d(@l final v0<T> v0Var, R r10, @m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(411178300, i10, -1, "androidx.compose.runtime.livedata.observeAsState (LiveDataAdapter.kt:56)");
        }
        final o0 o0Var = (o0) h0Var.f0(d0.c());
        Object objR0 = h0Var.r0();
        h0.a aVar = h0.f30440a;
        if (objR0 == aVar.a()) {
            if (v0Var.j()) {
                r10 = v0Var.f();
            }
            objR0 = y8.g(r10, null, 2, null);
            h0Var.h0(objR0);
        }
        final e5 e5Var = (e5) objR0;
        boolean zT0 = h0Var.t0(v0Var) | h0Var.t0(o0Var);
        Object objR02 = h0Var.r0();
        if (zT0 || objR02 == aVar.a()) {
            objR02 = new Function1() { // from class: androidx.compose.runtime.livedata.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return c.e(v0Var, o0Var, e5Var, (s1) obj);
                }
            };
            h0Var.h0(objR02);
        }
        y1.c(v0Var, o0Var, (Function1) objR02, h0Var, i10 & 14);
        if (j0.G()) {
            j0.P();
        }
        return e5Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r1 e(v0 v0Var, o0 o0Var, final e5 e5Var, s1 s1Var) {
        c1 c1Var = new c1() { // from class: androidx.compose.runtime.livedata.a
            @Override // androidx.lifecycle.c1
            public final void onChanged(Object obj) {
                e5Var.setValue(obj);
            }
        };
        v0Var.k(o0Var, c1Var);
        return new a(v0Var, c1Var);
    }

    private static final void f(e5 e5Var, Object obj) {
        e5Var.setValue(obj);
    }
}