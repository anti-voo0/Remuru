package androidx.room.util;

import androidx.annotation.c1;
import androidx.room.u1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MigrationUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\n\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e*\u00020\u00072\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aA\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e*\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00122\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/room/p;", "", "fromVersion", "toVersion", "", "d", "(Landroidx/room/p;II)Z", "Landroidx/room/u1$e;", "startVersion", "endVersion", "a", "(Landroidx/room/u1$e;II)Z", "start", "end", "", "Landroidx/room/migration/b;", "b", "(Landroidx/room/u1$e;II)Ljava/util/List;", "", "result", "upgrade", "c", "(Landroidx/room/u1$e;Ljava/util/List;ZII)Ljava/util/List;", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "MigrationUtil")
public final class l {
    public static final boolean a(@qd.l u1.e eVar, int i10, int i11) {
        Intrinsics.p(eVar, "<this>");
        Map<Integer, Map<Integer, androidx.room.migration.b>> mapF = eVar.f();
        if (!mapF.containsKey(Integer.valueOf(i10))) {
            return false;
        }
        Map<Integer, androidx.room.migration.b> mapZ = mapF.get(Integer.valueOf(i10));
        if (mapZ == null) {
            mapZ = MapsKt.z();
        }
        return mapZ.containsKey(Integer.valueOf(i11));
    }

    @qd.m
    public static final List<androidx.room.migration.b> b(@qd.l u1.e eVar, int i10, int i11) {
        Intrinsics.p(eVar, "<this>");
        if (i10 == i11) {
            return EmptyList.f107855a;
        }
        return c(eVar, new ArrayList(), i11 > i10, i10, i11);
    }

    private static final List<androidx.room.migration.b> c(u1.e eVar, List<androidx.room.migration.b> list, boolean z10, int i10, int i11) {
        int iIntValue;
        boolean z11;
        while (true) {
            if (z10) {
                if (i10 >= i11) {
                    return list;
                }
            } else if (i10 <= i11) {
                return list;
            }
            Pair<Map<Integer, androidx.room.migration.b>, Iterable<Integer>> pairG = z10 ? eVar.g(i10) : eVar.h(i10);
            if (pairG == null) {
                return null;
            }
            Map<Integer, androidx.room.migration.b> mapA = pairG.a();
            Iterator<Integer> it = pairG.b().iterator();
            while (it.hasNext()) {
                iIntValue = it.next().intValue();
                if (!z10) {
                    if (i11 <= iIntValue && iIntValue < i10) {
                        androidx.room.migration.b bVar = mapA.get(Integer.valueOf(iIntValue));
                        Intrinsics.m(bVar);
                        list.add(bVar);
                        z11 = true;
                        break;
                    }
                } else if (i10 + 1 <= iIntValue && iIntValue <= i11) {
                    androidx.room.migration.b bVar2 = mapA.get(Integer.valueOf(iIntValue));
                    Intrinsics.m(bVar2);
                    list.add(bVar2);
                    z11 = true;
                    break;
                }
            }
            iIntValue = i10;
            z11 = false;
            if (!z11) {
                return null;
            }
            i10 = iIntValue;
        }
    }

    public static final boolean d(@qd.l androidx.room.p pVar, int i10, int i11) {
        Intrinsics.p(pVar, "<this>");
        if (i10 > i11 && pVar.f62488l) {
            return false;
        }
        Set<Integer> setC = pVar.c();
        return pVar.f62487k && (setC == null || !setC.contains(Integer.valueOf(i10)));
    }
}