package j5;

import android.util.SparseArray;
import androidx.annotation.o0;
import com.google.android.datatransport.h;
import java.util.HashMap;

/* JADX INFO: compiled from: PriorityMapping.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SparseArray<h> f103984a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashMap<h, Integer> f103985b;

    static {
        HashMap<h, Integer> map = new HashMap<>();
        f103985b = map;
        map.put(h.DEFAULT, 0);
        f103985b.put(h.VERY_LOW, 1);
        f103985b.put(h.HIGHEST, 2);
        for (h hVar : f103985b.keySet()) {
            f103984a.append(f103985b.get(hVar).intValue(), hVar);
        }
    }

    public static int a(@o0 h hVar) {
        Integer num = f103985b.get(hVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + hVar);
    }

    @o0
    public static h b(int i10) {
        h hVar = f103984a.get(i10);
        if (hVar != null) {
            return hVar;
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Unknown Priority for value ", i10));
    }
}