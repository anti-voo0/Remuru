package n0;

import androidx.collection.j3;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.external.kotlinx.collections.immutable.g;
import androidx.compose.runtime.snapshots.a0;
import androidx.compose.runtime.snapshots.c1;
import androidx.compose.runtime.snapshots.h;
import androidx.compose.runtime.snapshots.m;
import g0.o;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SnapshotObserver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a²\u0001\u0010\u0014\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0016\b\b\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0016\b\b\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u000e2T\b\u0004\u0010\u0013\u001aN\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\f\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00028\u00000\u0010H\u0081\b¢\u0006\u0004\b\u0014\u0010\u0015\u001aq\u0010\u001a\u001a\u001c\u0012\u0004\u0012\u00020\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00190\u0017*\b\u0012\u0004\u0012\u00020\u00010\u00162\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001aI\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001aA\u0010\"\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00010\u00162\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010 \u001a\u00020\u00062\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0019H\u0001¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u0006H\u0000¢\u0006\u0004\b%\u0010&\u001a'\u0010*\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u00062\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'H\u0000¢\u0006\u0004\b*\u0010+\"$\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00168\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u001c\u0010,\u0012\u0004\b-\u0010.¨\u00060"}, d2 = {"Landroidx/compose/runtime/snapshots/m$a;", "Ln0/b;", "snapshotObserver", "Landroidx/compose/runtime/snapshots/h;", "l", "(Landroidx/compose/runtime/snapshots/m$a;Ln0/b;)Landroidx/compose/runtime/snapshots/h;", "Landroidx/compose/runtime/snapshots/m;", "R", "parent", "Lkotlin/Function1;", "", "", "readObserver", "writeObserver", "", "readonly", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "block", "d", "(Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/snapshots/m;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "Lkotlin/Pair;", "Ln0/a;", "", "i", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;Landroidx/compose/runtime/snapshots/m;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/Pair;", "a", "b", "j", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "result", "observerMap", "e", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Ljava/util/Map;)V", "snapshot", "g", "(Landroidx/compose/runtime/snapshots/m;)V", "Landroidx/collection/j3;", "Landroidx/compose/runtime/snapshots/c1;", "changes", "f", "(Landroidx/compose/runtime/snapshots/m;Landroidx/collection/j3;)V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "h", "()V", "observers", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotObserver.kt\nandroidx/compose/runtime/snapshots/tooling/SnapshotObserverKt\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,242:1\n1941#2:243\n1941#2:265\n33#3:244\n33#3:266\n35#4,5:245\n35#4,5:250\n35#4,5:255\n35#4,5:260\n1#5:267\n*S KotlinDebug\n*F\n+ 1 SnapshotObserver.kt\nandroidx/compose/runtime/snapshots/tooling/SnapshotObserverKt\n*L\n147#1:243\n149#1:265\n147#1:244\n149#1:266\n192#1:245,5\n223#1:250,5\n231#1:255,5\n239#1:260,5\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m
    private static g<? extends b> f112294a;

    /* JADX WARN: Multi-variable type inference failed */
    @a2
    @l
    public static final <R extends androidx.compose.runtime.snapshots.m> R d(@m androidx.compose.runtime.snapshots.m mVar, @m Function1<Object, Unit> function1, @m Function1<Object, Unit> function12, boolean z10, @l Function2<? super Function1<Object, Unit>, ? super Function1<Object, Unit>, ? extends R> function2) {
        Map map;
        g<? extends b> gVar = f112294a;
        if (gVar != null) {
            Pair<a, Map<b, a>> pairI = i(gVar, mVar, z10, function1, function12);
            a aVar = (a) pairI.e();
            Function1<Object, Unit> function1A = aVar.a();
            function12 = aVar.b();
            map = (Map) pairI.f();
            function1 = function1A;
        } else {
            map = null;
        }
        R r10 = (R) function2.invoke(function1, function12);
        if (gVar != null) {
            e(gVar, mVar, r10, map);
        }
        return r10;
    }

    @a2
    public static final void e(@l g<? extends b> gVar, @m androidx.compose.runtime.snapshots.m mVar, @l androidx.compose.runtime.snapshots.m mVar2, @m Map<b, a> map) {
        int size = gVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = gVar.get(i10);
            if (map != null) {
                map.get(bVar);
            }
            bVar.getClass();
        }
    }

    public static final void f(@l androidx.compose.runtime.snapshots.m mVar, @m j3<c1> j3Var) {
        g<? extends b> gVar = f112294a;
        if (gVar == null || gVar.isEmpty()) {
            return;
        }
        if (j3Var == null) {
            EmptySet emptySet = EmptySet.f107857a;
        }
        int size = gVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            gVar.get(i10).getClass();
        }
    }

    public static final void g(@l androidx.compose.runtime.snapshots.m mVar) {
        g<? extends b> gVar = f112294a;
        if (gVar != null) {
            int size = gVar.size();
            for (int i10 = 0; i10 < size; i10++) {
                gVar.get(i10).getClass();
            }
        }
    }

    @a2
    private static /* synthetic */ void h() {
    }

    @a2
    @l
    public static final Pair<a, Map<b, a>> i(@l g<? extends b> gVar, @m androidx.compose.runtime.snapshots.m mVar, boolean z10, @m Function1<Object, Unit> function1, @m Function1<Object, Unit> function12) {
        int size = gVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            gVar.get(i10).getClass();
        }
        return new Pair<>(new a(function1, function12), null);
    }

    private static final Function1<Object, Unit> j(final Function1<Object, Unit> function1, final Function1<Object, Unit> function12) {
        return (function1 == null || function12 == null) ? function1 == null ? function12 : function1 : new Function1() { // from class: n0.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e.k(function1, function12, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Function1 function1, Function1 function12, Object obj) {
        function1.invoke(obj);
        function12.invoke(obj);
        return Unit.f107790a;
    }

    @a2
    @l
    public static final h l(@l m.a aVar, @l final b bVar) {
        synchronized (a0.O()) {
            g<? extends b> gVarB = f112294a;
            if (gVarB == null) {
                gVarB = o.b();
            }
            f112294a = gVarB.add(bVar);
            Unit unit = Unit.f107790a;
        }
        return new h() { // from class: n0.d
            @Override // androidx.compose.runtime.snapshots.h
            public final void dispose() {
                e.m(bVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(b bVar) {
        synchronized (a0.O()) {
            try {
                g<? extends b> gVar = f112294a;
                g<? extends b> gVar2 = null;
                g<? extends b> gVarRemove = gVar != null ? gVar.remove(bVar) : null;
                if (gVarRemove != null && !gVarRemove.isEmpty()) {
                    gVar2 = gVarRemove;
                }
                f112294a = gVar2;
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}