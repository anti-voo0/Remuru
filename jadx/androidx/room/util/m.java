package androidx.room.util;

import androidx.annotation.c1;
import androidx.collection.i1;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"androidx/room/util/n", "androidx/room/util/o"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f62930a = 999;

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final <K, V> void a(@qd.l androidx.collection.a<K, V> aVar, boolean z10, @qd.l Function1<? super androidx.collection.a<K, V>, Unit> function1) {
        o.a(aVar, z10, function1);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final <K, V> void b(@qd.l HashMap<K, V> map, boolean z10, @qd.l Function1<? super HashMap<K, V>, Unit> function1) {
        o.b(map, z10, function1);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final <V> void c(@qd.l i1<V> i1Var, boolean z10, @qd.l Function1<? super i1<V>, Unit> function1) {
        n.a(i1Var, z10, function1);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final <K, V> void d(@qd.l Map<K, V> map, boolean z10, @qd.l Function1<? super Map<K, V>, Unit> function1) {
        n.b(map, z10, function1);
    }
}