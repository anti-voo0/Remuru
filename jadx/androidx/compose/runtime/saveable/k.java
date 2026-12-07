package androidx.compose.runtime.saveable;

import androidx.compose.runtime.e5;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.media3.exoplayer.i5;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RememberSerializable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aN\u0010\b\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0087\b¢\u0006\u0004\b\b\u0010\t\u001aW\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001aZ\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\b\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\u0006H\u0087\b¢\u0006\u0004\b\u000f\u0010\u0010\u001ac\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"", "T", "", "inputs", "Landroidx/savedstate/serialization/h;", "configuration", "Lkotlin/Function0;", "init", "c", "([Ljava/lang/Object;Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Ljava/lang/Object;", "Lkotlinx/serialization/j;", "serializer", "d", "([Ljava/lang/Object;Lkotlinx/serialization/j;Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Ljava/lang/Object;", "Landroidx/compose/runtime/e5;", "a", "([Ljava/lang/Object;Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/e5;", "stateSerializer", "b", "([Ljava/lang/Object;Lkotlinx/serialization/j;Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/e5;", "runtime-saveable"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class k {
    @k0(endOffset = 6253, key = -2049958194, startOffset = 5867)
    @androidx.compose.runtime.q
    public static final <T> e5<T> a(Object[] objArr, androidx.savedstate.serialization.h hVar, Function0<? extends e5<T>> function0, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            hVar = androidx.savedstate.serialization.h.f63094e;
        }
        Arrays.copyOf(objArr, objArr.length);
        hVar.c();
        Intrinsics.P();
        throw null;
    }

    @k0(endOffset = 8051, key = 1248826527, startOffset = 7645)
    @qd.l
    @androidx.compose.runtime.q
    public static final <T> e5<T> b(@qd.l Object[] objArr, @qd.l kotlinx.serialization.j<T> jVar, @qd.m androidx.savedstate.serialization.h hVar, @qd.l Function0<? extends e5<T>> function0, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 4) != 0) {
            hVar = androidx.savedstate.serialization.h.f63094e;
        }
        if (j0.G()) {
            j0.Q(1248826527, i10, -1, "androidx.compose.runtime.saveable.rememberSerializable (RememberSerializable.kt:163)");
        }
        e5<T> e5Var = (e5) j.k(Arrays.copyOf(objArr, objArr.length), j.f(m0.c.d(jVar, hVar)), null, function0, h0Var, (i10 & 7168) | i5.R0, 0);
        if (j0.G()) {
            j0.P();
        }
        return e5Var;
    }

    @k0(endOffset = 2695, key = -438135255, startOffset = 2342)
    @androidx.compose.runtime.q
    public static final <T> T c(Object[] objArr, androidx.savedstate.serialization.h hVar, Function0<? extends T> function0, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            hVar = androidx.savedstate.serialization.h.f63094e;
        }
        Arrays.copyOf(objArr, objArr.length);
        hVar.c();
        Intrinsics.P();
        throw null;
    }

    @k0(endOffset = 4532, key = 1261607160, startOffset = 4191)
    @qd.l
    @androidx.compose.runtime.q
    public static final <T> T d(@qd.l Object[] objArr, @qd.l kotlinx.serialization.j<T> jVar, @qd.m androidx.savedstate.serialization.h hVar, @qd.l Function0<? extends T> function0, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 4) != 0) {
            hVar = androidx.savedstate.serialization.h.f63094e;
        }
        if (j0.G()) {
            j0.Q(1261607160, i10, -1, "androidx.compose.runtime.saveable.rememberSerializable (RememberSerializable.kt:93)");
        }
        T t10 = (T) j.k(Arrays.copyOf(objArr, objArr.length), m0.c.d(jVar, hVar), null, function0, h0Var, (i10 & 7168) | i5.R0, 0);
        if (j0.G()) {
            j0.P();
        }
        return t10;
    }
}