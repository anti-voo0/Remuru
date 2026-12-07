package androidx.room.util;

import androidx.annotation.c1;
import androidx.collection.i1;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RelationUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a[\u0010\n\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u001e\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aE\u0010\r\u001a\u00020\b\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0010\u001a\u00020\u000f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"", "K", "V", "", "map", "", "isRelationCollection", "Lkotlin/Function1;", "", "fetchBlock", "b", "(Ljava/util/Map;ZLkotlin/jvm/functions/Function1;)V", "Landroidx/collection/i1;", "a", "(Landroidx/collection/i1;ZLkotlin/jvm/functions/Function1;)V", "", "MAX_BIND_PARAMETER_CNT", "I", "room-runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/room/util/RelationUtil")
final /* synthetic */ class n {
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final <V> void a(@qd.l i1<V> map, boolean z10, @qd.l Function1<? super i1<V>, Unit> fetchBlock) {
        Intrinsics.p(map, "map");
        Intrinsics.p(fetchBlock, "fetchBlock");
        i1 i1Var = new i1(999);
        int iV = map.v();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iV) {
            if (z10) {
                i1Var.m(map.l(i10), map.w(i10));
            } else {
                i1Var.m(map.l(i10), null);
            }
            i10++;
            i11++;
            if (i11 == 999) {
                fetchBlock.invoke(i1Var);
                if (!z10) {
                    map.n(i1Var);
                }
                i1Var.b();
                i11 = 0;
            }
        }
        if (i11 > 0) {
            fetchBlock.invoke(i1Var);
            if (z10) {
                return;
            }
            map.n(i1Var);
        }
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final <K, V> void b(@qd.l Map<K, V> map, boolean z10, @qd.l Function1<? super Map<K, V>, Unit> fetchBlock) {
        int i10;
        Intrinsics.p(map, "map");
        Intrinsics.p(fetchBlock, "fetchBlock");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        loop0: while (true) {
            i10 = 0;
            for (K k10 : map.keySet()) {
                if (z10) {
                    linkedHashMap.put(k10, map.get(k10));
                } else {
                    linkedHashMap.put(k10, null);
                }
                i10++;
                if (i10 == 999) {
                    fetchBlock.invoke(linkedHashMap);
                    if (!z10) {
                        map.putAll(linkedHashMap);
                    }
                    linkedHashMap.clear();
                }
            }
            break loop0;
        }
        if (i10 > 0) {
            fetchBlock.invoke(linkedHashMap);
            if (z10) {
                return;
            }
            map.putAll(linkedHashMap);
        }
    }
}