package androidx.savedstate.serialization;

import android.os.Parcelable;
import androidx.savedstate.serialization.serializers.s;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: SavedStateDecoder.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a)\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\n\u001a\u0012\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\t0\b0\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"T", "Landroidx/savedstate/serialization/j;", "Lkotlinx/serialization/e;", "strategy", "a", "(Landroidx/savedstate/serialization/j;Lkotlinx/serialization/e;)Ljava/lang/Object;", "referenceArraySerializer", "Lkotlin/reflect/KClass;", "", "", "b", "(Lkotlinx/serialization/e;)Lkotlin/reflect/KClass;", "savedstate_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class l {
    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public static final <T> T a(@qd.l j jVar, @qd.l kotlinx.serialization.e<? extends T> strategy) {
        Intrinsics.p(jVar, "<this>");
        Intrinsics.p(strategy, "strategy");
        kotlinx.serialization.descriptors.f fVarA = strategy.a();
        if (Intrinsics.g(fVarA, e.j())) {
            return (T) androidx.savedstate.serialization.serializers.d.f63122a.d(jVar);
        }
        if (Intrinsics.g(fVarA, e.p())) {
            return (T) androidx.savedstate.serialization.serializers.f.f63125b.d(jVar);
        }
        if (Intrinsics.g(fVarA, e.m())) {
            return (T) androidx.savedstate.serialization.serializers.e.f63124b.d(jVar);
        }
        if (Intrinsics.g(fVarA, e.l())) {
            return (T) androidx.savedstate.serialization.serializers.g.f63126a.d(jVar);
        }
        if (Intrinsics.g(fVarA, e.a()) || Intrinsics.g(fVarA, e.h())) {
            return (T) androidx.savedstate.serialization.serializers.b.f63118a.d(jVar);
        }
        if (Intrinsics.g(fVarA, e.c()) || Intrinsics.g(fVarA, e.k())) {
            return (T) androidx.savedstate.serialization.serializers.c.f63120a.d(jVar);
        }
        if (Intrinsics.g(fVarA, e.e())) {
            Parcelable[] parcelableArrF = androidx.savedstate.serialization.serializers.k.f63131a.d(jVar);
            return (T) Arrays.copyOf(parcelableArrF, parcelableArrF.length, JvmClassMappingKt.e(b(strategy)));
        }
        if (Intrinsics.g(fVarA, e.n())) {
            return (T) androidx.savedstate.serialization.serializers.k.f63131a.d(jVar);
        }
        if (Intrinsics.g(fVarA, e.g()) || Intrinsics.g(fVarA, e.q())) {
            return (T) androidx.savedstate.serialization.serializers.l.f63133a.d(jVar);
        }
        if (Intrinsics.g(fVarA, e.s()) || Intrinsics.g(fVarA, e.r()) || Intrinsics.g(fVarA, e.d())) {
            return (T) s.f63149a.d(jVar);
        }
        return null;
    }

    private static final KClass<Object[]> b(kotlinx.serialization.e<?> eVar) {
        Object objD = eVar.d(c.f63067d);
        Intrinsics.m(objD);
        return Reflection.d(objD.getClass());
    }
}