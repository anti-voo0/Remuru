package androidx.savedstate.serialization;

import android.os.IBinder;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.savedstate.serialization.serializers.s;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.b0;

/* JADX INFO: compiled from: SavedStateEncoder.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a/\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"T", "Landroidx/savedstate/serialization/m;", "Lkotlinx/serialization/b0;", "strategy", "value", "", "a", "(Landroidx/savedstate/serialization/m;Lkotlinx/serialization/b0;Ljava/lang/Object;)Z", "savedstate_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class o {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> boolean a(@qd.l m mVar, @qd.l b0<? super T> strategy, T t10) {
        Intrinsics.p(mVar, "<this>");
        Intrinsics.p(strategy, "strategy");
        kotlinx.serialization.descriptors.f fVarA = strategy.a();
        if (Intrinsics.g(fVarA, e.j())) {
            androidx.savedstate.serialization.serializers.d dVar = androidx.savedstate.serialization.serializers.d.f63122a;
            Intrinsics.n(t10, "null cannot be cast to non-null type kotlin.CharSequence");
            dVar.b(mVar, (CharSequence) t10);
            return true;
        }
        if (Intrinsics.g(fVarA, e.p())) {
            androidx.savedstate.serialization.serializers.f fVar = androidx.savedstate.serialization.serializers.f.f63125b;
            Intrinsics.n(t10, "null cannot be cast to non-null type android.os.Parcelable");
            fVar.b(mVar, (Parcelable) t10);
            return true;
        }
        if (Intrinsics.g(fVarA, e.m())) {
            androidx.savedstate.serialization.serializers.e eVar = androidx.savedstate.serialization.serializers.e.f63124b;
            Intrinsics.n(t10, "null cannot be cast to non-null type java.io.Serializable");
            eVar.b(mVar, (Serializable) t10);
            return true;
        }
        if (Intrinsics.g(fVarA, e.l())) {
            androidx.savedstate.serialization.serializers.g gVar = androidx.savedstate.serialization.serializers.g.f63126a;
            Intrinsics.n(t10, "null cannot be cast to non-null type android.os.IBinder");
            gVar.b(mVar, (IBinder) t10);
            return true;
        }
        if (Intrinsics.g(fVarA, e.a()) || Intrinsics.g(fVarA, e.h())) {
            androidx.savedstate.serialization.serializers.b bVar = androidx.savedstate.serialization.serializers.b.f63118a;
            Intrinsics.n(t10, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
            bVar.b(mVar, (CharSequence[]) t10);
            return true;
        }
        if (Intrinsics.g(fVarA, e.c()) || Intrinsics.g(fVarA, e.k())) {
            androidx.savedstate.serialization.serializers.c cVar = androidx.savedstate.serialization.serializers.c.f63120a;
            Intrinsics.n(t10, "null cannot be cast to non-null type kotlin.collections.List<kotlin.CharSequence>");
            cVar.b(mVar, (List) t10);
            return true;
        }
        if (Intrinsics.g(fVarA, e.e()) || Intrinsics.g(fVarA, e.n())) {
            androidx.savedstate.serialization.serializers.k kVar = androidx.savedstate.serialization.serializers.k.f63131a;
            Intrinsics.n(t10, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
            kVar.b(mVar, (Parcelable[]) t10);
            return true;
        }
        if (Intrinsics.g(fVarA, e.g()) || Intrinsics.g(fVarA, e.q())) {
            androidx.savedstate.serialization.serializers.l lVar = androidx.savedstate.serialization.serializers.l.f63133a;
            Intrinsics.n(t10, "null cannot be cast to non-null type kotlin.collections.List<android.os.Parcelable>");
            lVar.b(mVar, (List) t10);
            return true;
        }
        if (!Intrinsics.g(fVarA, e.s()) && !Intrinsics.g(fVarA, e.r()) && !Intrinsics.g(fVarA, e.d())) {
            return false;
        }
        s sVar = s.f63149a;
        Intrinsics.n(t10, "null cannot be cast to non-null type android.util.SparseArray<android.os.Parcelable>");
        sVar.b(mVar, (SparseArray) t10);
        return true;
    }
}