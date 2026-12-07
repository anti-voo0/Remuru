package androidx.camera.camera2.internal;

import android.os.Build;
import androidx.camera.camera2.internal.m5;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.f3;
import androidx.camera.core.impl.t3;
import androidx.camera.core.impl.w0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: StreamUseCaseUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class k5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3600a = "StreamUseCaseUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w0.a<Long> f3601b = w0.a.a("camera2.streamSpec.streamUseCase", Long.TYPE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<Long, Set<t3.b>> f3602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<Long, Set<t3.b>> f3603d;

    static {
        HashMap map = new HashMap();
        f3602c = map;
        HashMap map2 = new HashMap();
        f3603d = map2;
        if (Build.VERSION.SDK_INT >= 33) {
            HashSet hashSet = new HashSet();
            t3.b bVar = t3.b.PREVIEW;
            hashSet.add(bVar);
            t3.b bVar2 = t3.b.METERING_REPEATING;
            hashSet.add(bVar2);
            map.put(4L, hashSet);
            HashSet hashSet2 = new HashSet();
            hashSet2.add(bVar);
            hashSet2.add(bVar2);
            hashSet2.add(t3.b.IMAGE_ANALYSIS);
            map.put(1L, hashSet2);
            HashSet hashSet3 = new HashSet();
            t3.b bVar3 = t3.b.IMAGE_CAPTURE;
            hashSet3.add(bVar3);
            map.put(2L, hashSet3);
            HashSet hashSet4 = new HashSet();
            t3.b bVar4 = t3.b.VIDEO_CAPTURE;
            hashSet4.add(bVar4);
            map.put(3L, hashSet4);
            HashSet hashSet5 = new HashSet();
            hashSet5.add(bVar);
            hashSet5.add(bVar3);
            hashSet5.add(bVar4);
            map2.put(4L, hashSet5);
            HashSet hashSet6 = new HashSet();
            hashSet6.add(bVar);
            hashSet6.add(bVar4);
            map2.put(3L, hashSet6);
        }
    }

    private k5() {
    }

    public static boolean a(@androidx.annotation.o0 Map<Integer, androidx.camera.core.impl.a> map, @androidx.annotation.o0 Map<Integer, androidx.camera.core.impl.s3<?>> map2, @androidx.annotation.o0 List<androidx.camera.core.impl.h3> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            long jF = list.get(i10).f();
            if (map.containsKey(Integer.valueOf(i10))) {
                androidx.camera.core.impl.a aVar = map.get(Integer.valueOf(i10));
                if (!g(aVar.b().size() == 1 ? aVar.b().get(0) : t3.b.STREAM_SHARING, jF, aVar.b())) {
                    return false;
                }
            } else {
                if (!map2.containsKey(Integer.valueOf(i10))) {
                    throw new AssertionError("SurfaceConfig does not map to any use case");
                }
                androidx.camera.core.impl.s3<?> s3Var = map2.get(Integer.valueOf(i10));
                if (!g(s3Var.l0(), jF, s3Var.l0() == t3.b.STREAM_SHARING ? ((androidx.camera.core.streamsharing.h) s3Var).p0() : Collections.EMPTY_LIST)) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean b(Set<Long> set, Set<Long> set2) {
        Iterator<Long> it = set2.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar, @androidx.annotation.o0 List<androidx.camera.core.impl.h3> list) {
        long[] jArr;
        if (Build.VERSION.SDK_INT >= 33 && (jArr = (long[]) wVar.a(j5.a())) != null && jArr.length != 0) {
            HashSet hashSet = new HashSet();
            for (long j10 : jArr) {
                hashSet.add(Long.valueOf(j10));
            }
            Iterator<androidx.camera.core.impl.h3> it = list.iterator();
            while (it.hasNext()) {
                if (!hashSet.contains(Long.valueOf(it.next().f()))) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean d(@androidx.annotation.o0 List<androidx.camera.core.impl.a> list, @androidx.annotation.o0 List<androidx.camera.core.impl.s3<?>> list2) {
        for (androidx.camera.core.impl.a aVar : list) {
            if (j(aVar.e(), aVar.b().get(0))) {
                return true;
            }
        }
        for (androidx.camera.core.impl.s3<?> s3Var : list2) {
            if (j(s3Var, s3Var.l0())) {
                return true;
            }
        }
        return false;
    }

    @androidx.annotation.o0
    @androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
    public static androidx.camera.camera2.impl.a e(@androidx.annotation.o0 androidx.camera.core.impl.s3<?> s3Var) {
        androidx.camera.core.impl.h2 h2VarS0 = androidx.camera.core.impl.h2.s0();
        w0.a<?> aVar = androidx.camera.camera2.impl.a.P;
        if (s3Var.g(aVar)) {
            h2VarS0.U(aVar, (Long) s3Var.c(aVar));
        }
        w0.a<?> aVar2 = androidx.camera.core.impl.s3.D;
        if (s3Var.g(aVar2)) {
            h2VarS0.U(aVar2, (Boolean) s3Var.c(aVar2));
        }
        w0.a<?> aVar3 = androidx.camera.core.impl.q1.N;
        if (s3Var.g(aVar3)) {
            h2VarS0.U(aVar3, (Integer) s3Var.c(aVar3));
        }
        w0.a<?> aVar4 = androidx.camera.core.impl.t1.f4661j;
        if (s3Var.g(aVar4)) {
            h2VarS0.U(aVar4, (Integer) s3Var.c(aVar4));
        }
        return new androidx.camera.camera2.impl.a(h2VarS0);
    }

    @androidx.annotation.q0
    @androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
    private static androidx.camera.core.impl.w0 f(androidx.camera.core.impl.w0 w0Var, long j10) {
        w0.a<Long> aVar = f3601b;
        if (w0Var.g(aVar) && ((Long) w0Var.c(aVar)).longValue() == j10) {
            return null;
        }
        androidx.camera.core.impl.h2 h2VarT0 = androidx.camera.core.impl.h2.t0(w0Var);
        h2VarT0.U(aVar, Long.valueOf(j10));
        return new androidx.camera.camera2.impl.a(h2VarT0);
    }

    private static boolean g(t3.b bVar, long j10, List<t3.b> list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (bVar != t3.b.STREAM_SHARING) {
            Map<Long, Set<t3.b>> map = f3602c;
            return map.containsKey(Long.valueOf(j10)) && map.get(Long.valueOf(j10)).contains(bVar);
        }
        Map<Long, Set<t3.b>> map2 = f3603d;
        if (!map2.containsKey(Long.valueOf(j10))) {
            return false;
        }
        Set<t3.b> set = map2.get(Long.valueOf(j10));
        if (list.size() != set.size()) {
            return false;
        }
        Iterator<t3.b> it = list.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
    public static boolean h(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar) {
        long[] jArr;
        return (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) wVar.a(j5.a())) == null || jArr.length == 0) ? false : true;
    }

    @androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
    private static boolean i(List<androidx.camera.core.impl.a> list, List<androidx.camera.core.impl.s3<?>> list2, Set<Long> set) {
        boolean z10;
        boolean z11;
        HashSet hashSet = new HashSet();
        Iterator<androidx.camera.core.impl.a> it = list.iterator();
        if (it.hasNext()) {
            androidx.camera.core.impl.a next = it.next();
            androidx.camera.core.impl.w0 w0VarE = next.e();
            w0.a<?> aVar = androidx.camera.camera2.impl.a.P;
            if (w0VarE.g(aVar) && ((Long) next.e().c(aVar)).longValue() != 0) {
                z10 = true;
                z11 = false;
            } else {
                z11 = true;
                z10 = false;
            }
        } else {
            z10 = false;
            z11 = false;
        }
        for (androidx.camera.core.impl.s3<?> s3Var : list2) {
            w0.a<?> aVar2 = androidx.camera.camera2.impl.a.P;
            if (s3Var.g(aVar2)) {
                Long l10 = (Long) s3Var.c(aVar2);
                if (l10.longValue() != 0) {
                    if (z11) {
                        o();
                        throw null;
                    }
                    hashSet.add(l10);
                    z10 = true;
                } else if (z10) {
                    o();
                    throw null;
                }
            } else if (z10) {
                o();
                throw null;
            }
            z11 = true;
        }
        return !z11 && b(set, hashSet);
    }

    private static boolean j(androidx.camera.core.impl.w0 w0Var, t3.b bVar) {
        if (((Boolean) w0Var.f(androidx.camera.core.impl.s3.D, Boolean.FALSE)).booleanValue()) {
            return false;
        }
        w0.a<Integer> aVar = androidx.camera.core.impl.q1.N;
        return w0Var.g(aVar) && z5.b(bVar, ((Integer) w0Var.c(aVar)).intValue()) == 5;
    }

    @androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
    public static boolean k(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar, @androidx.annotation.o0 List<androidx.camera.core.impl.a> list, @androidx.annotation.o0 Map<androidx.camera.core.impl.s3<?>, androidx.camera.core.impl.f3> map, @androidx.annotation.o0 Map<androidx.camera.core.impl.a, androidx.camera.core.impl.f3> map2) {
        int i10 = 0;
        if (Build.VERSION.SDK_INT >= 33) {
            ArrayList arrayList = new ArrayList(map.keySet());
            Iterator<androidx.camera.core.impl.a> it = list.iterator();
            while (it.hasNext()) {
                it.next().e().getClass();
            }
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                androidx.camera.core.impl.f3 f3Var = map.get((androidx.camera.core.impl.s3) obj);
                f3Var.getClass();
                f3Var.d().getClass();
            }
            long[] jArr = (long[]) wVar.a(j5.a());
            if (jArr != null && jArr.length != 0) {
                HashSet hashSet = new HashSet();
                for (long j10 : jArr) {
                    hashSet.add(Long.valueOf(j10));
                }
                if (i(list, arrayList, hashSet)) {
                    for (androidx.camera.core.impl.a aVar : list) {
                        androidx.camera.core.impl.w0 w0VarE = aVar.e();
                        androidx.camera.core.impl.w0 w0VarF = f(w0VarE, ((Long) w0VarE.c(androidx.camera.camera2.impl.a.P)).longValue());
                        if (w0VarF != null) {
                            map2.put(aVar, aVar.i(w0VarF));
                        }
                    }
                    int size2 = arrayList.size();
                    while (i10 < size2) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        androidx.camera.core.impl.s3<?> s3Var = (androidx.camera.core.impl.s3) obj2;
                        androidx.camera.core.impl.f3 f3Var2 = map.get(s3Var);
                        androidx.camera.core.impl.w0 w0VarD = f3Var2.d();
                        androidx.camera.core.impl.w0 w0VarF2 = f(w0VarD, ((Long) w0VarD.c(androidx.camera.camera2.impl.a.P)).longValue());
                        if (w0VarF2 != null) {
                            f3.a aVarG = f3Var2.g();
                            aVarG.d(w0VarF2);
                            map.put(s3Var, aVarG.a());
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static void l(@androidx.annotation.o0 Map<androidx.camera.core.impl.s3<?>, androidx.camera.core.impl.f3> map, @androidx.annotation.o0 Map<androidx.camera.core.impl.a, androidx.camera.core.impl.f3> map2, @androidx.annotation.o0 Map<Integer, androidx.camera.core.impl.a> map3, @androidx.annotation.o0 Map<Integer, androidx.camera.core.impl.s3<?>> map4, @androidx.annotation.o0 List<androidx.camera.core.impl.h3> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            long jF = list.get(i10).f();
            if (map3.containsKey(Integer.valueOf(i10))) {
                androidx.camera.core.impl.a aVar = map3.get(Integer.valueOf(i10));
                androidx.camera.core.impl.w0 w0VarF = f(aVar.e(), jF);
                if (w0VarF != null) {
                    map2.put(aVar, aVar.i(w0VarF));
                }
            } else {
                if (!map4.containsKey(Integer.valueOf(i10))) {
                    throw new AssertionError("SurfaceConfig does not map to any use case");
                }
                androidx.camera.core.impl.s3<?> s3Var = map4.get(Integer.valueOf(i10));
                androidx.camera.core.impl.f3 f3Var = map.get(s3Var);
                androidx.camera.core.impl.w0 w0VarF2 = f(f3Var.d(), jF);
                if (w0VarF2 != null) {
                    f3.a aVarG = f3Var.g();
                    aVarG.d(w0VarF2);
                    map.put(s3Var, aVarG.a());
                }
            }
        }
    }

    @androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
    public static void m(@androidx.annotation.o0 Collection<androidx.camera.core.impl.z2> collection, @androidx.annotation.o0 Collection<androidx.camera.core.impl.s3<?>> collection2, @androidx.annotation.o0 Map<DeferrableSurface, Long> map) {
        ArrayList arrayList = new ArrayList(collection2);
        for (androidx.camera.core.impl.z2 z2Var : collection) {
            androidx.camera.core.impl.w0 w0VarG = z2Var.g();
            w0.a<Long> aVar = f3601b;
            if (w0VarG.g(aVar) && z2Var.p().size() != 1) {
                androidx.camera.core.j2.c("StreamUseCaseUtil", String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Integer.valueOf(z2Var.p().size())));
                return;
            }
            if (z2Var.g().g(aVar)) {
                int i10 = 0;
                for (androidx.camera.core.impl.z2 z2Var2 : collection) {
                    if (((androidx.camera.core.impl.s3) arrayList.get(i10)).l0() == t3.b.METERING_REPEATING) {
                        androidx.core.util.t.o(!z2Var2.p().isEmpty(), "MeteringRepeating should contain a surface");
                        map.put(z2Var2.p().get(0), 1L);
                    } else {
                        androidx.camera.core.impl.w0 w0VarG2 = z2Var2.g();
                        w0.a<Long> aVar2 = f3601b;
                        if (w0VarG2.g(aVar2) && !z2Var2.p().isEmpty()) {
                            map.put(z2Var2.p().get(0), (Long) z2Var2.g().c(aVar2));
                        }
                    }
                    i10++;
                }
                return;
            }
        }
    }

    public static boolean n(@androidx.annotation.o0 m5.b bVar) {
        return bVar.a() == 0 && bVar.b() == 8;
    }

    private static void o() {
        throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
    }
}