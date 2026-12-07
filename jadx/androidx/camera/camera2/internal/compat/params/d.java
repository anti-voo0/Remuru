package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.DynamicRangeProfiles;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.camera.core.m0;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: DynamicRangeConversions.java */
/* JADX INFO: loaded from: classes.dex */
@x0(33)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Long, m0> f3298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<m0, List<Long>> f3299b;

    static {
        HashMap map = new HashMap();
        f3298a = map;
        HashMap map2 = new HashMap();
        f3299b = map2;
        m0 m0Var = m0.f5149n;
        map.put(1L, m0Var);
        map2.put(m0Var, Collections.singletonList(1L));
        map.put(2L, m0.f5151p);
        map2.put((m0) map.get(2L), Collections.singletonList(2L));
        m0 m0Var2 = m0.f5152q;
        map.put(4L, m0Var2);
        map2.put(m0Var2, Collections.singletonList(4L));
        m0 m0Var3 = m0.f5153r;
        map.put(8L, m0Var3);
        map2.put(m0Var3, Collections.singletonList(8L));
        List<Long> listAsList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator<Long> it = listAsList.iterator();
        while (it.hasNext()) {
            f3298a.put(it.next(), m0.f5154s);
        }
        f3299b.put(m0.f5154s, listAsList);
        List<Long> listAsList2 = Arrays.asList(1024L, 2048L, 256L, 512L);
        Iterator<Long> it2 = listAsList2.iterator();
        while (it2.hasNext()) {
            f3298a.put(it2.next(), m0.f5155t);
        }
        f3299b.put(m0.f5155t, listAsList2);
    }

    private d() {
    }

    @q0
    public static Long a(@o0 m0 m0Var, @o0 DynamicRangeProfiles dynamicRangeProfiles) {
        List<Long> list = f3299b.get(m0Var);
        if (list == null) {
            return null;
        }
        Set setA = c.a(dynamicRangeProfiles);
        for (Long l10 : list) {
            if (setA.contains(l10)) {
                return l10;
            }
        }
        return null;
    }

    @q0
    public static m0 b(long j10) {
        return f3298a.get(Long.valueOf(j10));
    }
}