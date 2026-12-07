package m0;

import android.os.Bundle;
import androidx.compose.runtime.saveable.d0;
import androidx.compose.runtime.saveable.g0;
import androidx.compose.runtime.saveable.h0;
import androidx.savedstate.serialization.h;
import androidx.savedstate.serialization.k;
import androidx.savedstate.serialization.n;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.j;
import qd.l;

/* JADX INFO: compiled from: SerializableSaver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a6\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00028\u0000\u0012\b\u0012\u00060\u0005j\u0002`\u00060\u0004\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b\u0007\u0010\b\u001aA\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00028\u0000\u0012\b\u0012\u00060\u0005j\u0002`\u00060\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "Serializable", "Landroidx/savedstate/serialization/h;", "configuration", "Landroidx/compose/runtime/saveable/d0;", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "c", "(Landroidx/savedstate/serialization/h;)Landroidx/compose/runtime/saveable/d0;", "Lkotlinx/serialization/j;", "serializer", "d", "(Lkotlinx/serialization/j;Landroidx/savedstate/serialization/h;)Landroidx/compose/runtime/saveable/d0;", "runtime-saveable"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c {
    public static Object a(j jVar, h hVar, Bundle bundle) {
        return k.c(jVar, bundle, hVar);
    }

    public static Bundle b(j jVar, h hVar, h0 h0Var, Object obj) {
        return n.c(jVar, obj, hVar);
    }

    public static final <Serializable> d0<Serializable, Bundle> c(h hVar) {
        hVar.c();
        Intrinsics.P();
        throw null;
    }

    @l
    public static final <Serializable> d0<Serializable, Bundle> d(@l final j<Serializable> jVar, @l final h hVar) {
        return g0.e(new Function2() { // from class: m0.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return n.c(jVar, obj2, hVar);
            }
        }, new Function1() { // from class: m0.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Bundle bundle = (Bundle) obj;
                return k.c(jVar, bundle, hVar);
            }
        });
    }

    public static d0 e(h hVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hVar = h.f63094e;
        }
        hVar.c();
        Intrinsics.P();
        throw null;
    }

    public static /* synthetic */ d0 f(j jVar, h hVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            hVar = h.f63094e;
        }
        return d(jVar, hVar);
    }

    private static final Bundle g(j jVar, h hVar, h0 h0Var, Object obj) {
        return n.c(jVar, obj, hVar);
    }

    private static final Object h(j jVar, h hVar, Bundle bundle) {
        return k.c(jVar, bundle, hVar);
    }
}