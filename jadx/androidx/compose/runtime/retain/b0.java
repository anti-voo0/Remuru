package androidx.compose.runtime.retain;

import androidx.collection.r2;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.media3.exoplayer.i5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RetainedValuesStoreRegistry.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\f\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0015\u001a\u00020\t2#\u0010\u0014\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00130\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0003R\u0016\u0010\u001a\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/runtime/retain/b0;", "", "<init>", "()V", "key", "Landroidx/compose/runtime/retain/z;", "i", "(Ljava/lang/Object;)Landroidx/compose/runtime/retain/z;", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "c", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "e", "(Ljava/lang/Object;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "", "predicate", "f", "(Lkotlin/jvm/functions/Function1;)V", "g", "a", "Z", "isDisposed", "Landroidx/collection/r2;", "Landroidx/compose/runtime/retain/f;", "b", "Landroidx/collection/r2;", "childStores", "runtime-retain"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nRetainedValuesStoreRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RetainedValuesStoreRegistry.kt\nandroidx/compose/runtime/retain/RetainedValuesStoreRegistry\n+ 2 Preconditions.kt\nandroidx/compose/runtime/retain/impl/PreconditionsKt\n+ 3 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,167:1\n49#2,4:168\n683#3:172\n842#3:174\n844#3:188\n845#3,3:190\n848#3:199\n1#4:173\n1#4:189\n329#5,6:175\n339#5,3:182\n342#5,2:186\n345#5,6:193\n1399#6:181\n1270#6:185\n*S KotlinDebug\n*F\n+ 1 RetainedValuesStoreRegistry.kt\nandroidx/compose/runtime/retain/RetainedValuesStoreRegistry\n*L\n79#1:168,4\n83#1:172\n118#1:174\n118#1:188\n118#1:190,3\n118#1:199\n83#1:173\n118#1:175,6\n118#1:182,3\n118#1:186,2\n118#1:193,6\n118#1:181\n118#1:185\n*E\n"})
public final class b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f31052c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f31053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final r2<Object, f> f31054b = new r2<>(0, 1, null);

    public static /* synthetic */ boolean a(Object obj) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(b0 b0Var, Object obj, Function2 function2, int i10, h0 h0Var, int i11) {
        b0Var.c(obj, function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final boolean h(Object obj) {
        return true;
    }

    private final z i(Object obj) {
        if (this.f31053a) {
            l0.a.e("Cannot get a RetainedValuesStore after a RetainedValuesStoreRegistry has been disposed.");
        }
        r2<Object, f> r2Var = this.f31054b;
        Object objP = r2Var.p(obj);
        if (objP == null) {
            objP = new f();
            r2Var.q0(obj, objP);
        }
        return (z) objP;
    }

    @k0(endOffset = 3975, key = -1626630244, startOffset = 3739)
    @androidx.compose.runtime.q
    public final void c(@qd.m final Object obj, @qd.l final Function2<? super h0, ? super Integer, Unit> function2, @qd.m h0 h0Var, final int i10) {
        int i11;
        h0 h0VarA0 = h0Var.a0(-1626630244);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(obj) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i11 |= h0VarA0.t0(this) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (j0.G()) {
                j0.Q(-1626630244, i11, -1, "androidx.compose.runtime.retain.RetainedValuesStoreRegistry.LocalRetainedValuesStoreProvider (RetainedValuesStoreRegistry.kt:70)");
            }
            e.d(i(obj), function2, h0VarA0, i11 & org.objectweb.asm.w.Y1);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.runtime.retain.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return b0.d(this.f31046a, obj, function2, i10, (h0) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public final void e(@qd.m Object obj) {
        f fVar = (f) this.f31054b.l0(obj);
        if (fVar != null) {
            fVar.f();
        }
    }

    public final void f(@qd.l Function1<Object, Boolean> function1) {
        r2<Object, f> r2Var = this.f31054b;
        long[] jArr = r2Var.f6000a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj = r2Var.f6001b[i13];
                        f fVar = (f) r2Var.f6002c[i13];
                        Boolean boolInvoke = function1.invoke(obj);
                        if (boolInvoke.booleanValue()) {
                            fVar.f();
                        }
                        if (boolInvoke.booleanValue()) {
                            r2Var.o0(i13);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void g() {
        this.f31053a = true;
        f(new androidx.compose.foundation.gestures.p());
    }
}