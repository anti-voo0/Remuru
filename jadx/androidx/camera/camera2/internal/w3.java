package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: DynamicRangeResolver.java */
/* JADX INFO: loaded from: classes.dex */
final class w3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f3944d = "DynamicRangeResolver";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.w f3945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.params.g f3946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f3947c;

    /* JADX INFO: compiled from: DynamicRangeResolver.java */
    @androidx.annotation.x0(33)
    static final class a {
        private a() {
        }

        @androidx.annotation.q0
        static androidx.camera.core.m0 a(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar) {
            Long l10 = (Long) wVar.a(CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
            if (l10 != null) {
                return androidx.camera.camera2.internal.compat.params.d.b(l10.longValue());
            }
            return null;
        }
    }

    w3(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar) {
        this.f3945a = wVar;
        this.f3946b = androidx.camera.camera2.internal.compat.params.g.a(wVar);
        int[] iArr = (int[]) wVar.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z10 = false;
        if (iArr != null) {
            int length = iArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                if (iArr[i10] == 18) {
                    z10 = true;
                    break;
                }
                i10++;
            }
        }
        this.f3947c = z10;
    }

    private static boolean a(@androidx.annotation.o0 androidx.camera.core.m0 m0Var, @androidx.annotation.o0 androidx.camera.core.m0 m0Var2) {
        androidx.core.util.t.o(m0Var2.e(), "Fully specified range is not actually fully specified.");
        if (m0Var.b() == 2 && m0Var2.b() == 1) {
            return false;
        }
        if (m0Var.b() == 2 || m0Var.b() == 0 || m0Var.b() == m0Var2.b()) {
            return m0Var.a() == 0 || m0Var.a() == m0Var2.a();
        }
        return false;
    }

    private static boolean b(@androidx.annotation.o0 androidx.camera.core.m0 m0Var, @androidx.annotation.o0 androidx.camera.core.m0 m0Var2, @androidx.annotation.o0 Set<androidx.camera.core.m0> set) {
        if (set.contains(m0Var2)) {
            return a(m0Var, m0Var2);
        }
        androidx.camera.core.j2.a("DynamicRangeResolver", String.format("Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  %s\nCandidate dynamic range:\n  %s", m0Var, m0Var2));
        return false;
    }

    @androidx.annotation.q0
    private static androidx.camera.core.m0 c(@androidx.annotation.o0 androidx.camera.core.m0 m0Var, @androidx.annotation.o0 Collection<androidx.camera.core.m0> collection, @androidx.annotation.o0 Set<androidx.camera.core.m0> set) {
        if (m0Var.b() == 1) {
            return null;
        }
        for (androidx.camera.core.m0 m0Var2 : collection) {
            androidx.core.util.t.m(m0Var2, "Fully specified DynamicRange cannot be null.");
            int iB = m0Var2.b();
            androidx.core.util.t.o(m0Var2.e(), "Fully specified DynamicRange must have fully defined encoding.");
            if (iB != 1 && b(m0Var, m0Var2, set)) {
                return m0Var2;
            }
        }
        return null;
    }

    private static boolean e(@androidx.annotation.o0 androidx.camera.core.m0 m0Var) {
        return Objects.equals(m0Var, androidx.camera.core.m0.f5148m);
    }

    private static boolean f(@androidx.annotation.o0 androidx.camera.core.m0 m0Var) {
        if (m0Var.b() == 2) {
            return true;
        }
        if (m0Var.b() == 0 || m0Var.a() != 0) {
            return m0Var.b() == 0 && m0Var.a() != 0;
        }
        return true;
    }

    @androidx.annotation.q0
    private androidx.camera.core.m0 h(@androidx.annotation.o0 androidx.camera.core.m0 m0Var, @androidx.annotation.o0 Set<androidx.camera.core.m0> set, @androidx.annotation.o0 Set<androidx.camera.core.m0> set2, @androidx.annotation.o0 Set<androidx.camera.core.m0> set3, @androidx.annotation.o0 String str) {
        androidx.camera.core.m0 m0VarA;
        if (m0Var.e()) {
            if (set.contains(m0Var)) {
                return m0Var;
            }
            return null;
        }
        int iB = m0Var.b();
        int iA = m0Var.a();
        if (iB == 1 && iA == 0) {
            androidx.camera.core.m0 m0Var2 = androidx.camera.core.m0.f5149n;
            if (set.contains(m0Var2)) {
                return m0Var2;
            }
            return null;
        }
        androidx.camera.core.m0 m0VarC = c(m0Var, set2, set);
        if (m0VarC != null) {
            androidx.camera.core.j2.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from existing attached surface.\n%s\n->\n%s", str, m0Var, m0VarC));
            return m0VarC;
        }
        androidx.camera.core.m0 m0VarC2 = c(m0Var, set3, set);
        if (m0VarC2 != null) {
            androidx.camera.core.j2.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from concurrently bound use case.\n%s\n->\n%s", str, m0Var, m0VarC2));
            return m0VarC2;
        }
        androidx.camera.core.m0 m0Var3 = androidx.camera.core.m0.f5149n;
        if (b(m0Var, m0Var3, set)) {
            androidx.camera.core.j2.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s to no compatible HDR dynamic ranges.\n%s\n->\n%s", str, m0Var, m0Var3));
            return m0Var3;
        }
        if (iB == 2 && (iA == 10 || iA == 0)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (Build.VERSION.SDK_INT >= 33) {
                m0VarA = a.a(this.f3945a);
                if (m0VarA != null) {
                    linkedHashSet.add(m0VarA);
                }
            } else {
                m0VarA = null;
            }
            linkedHashSet.add(androidx.camera.core.m0.f5151p);
            androidx.camera.core.m0 m0VarC3 = c(m0Var, linkedHashSet, set);
            if (m0VarC3 != null) {
                androidx.camera.core.j2.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from %s 10-bit supported dynamic range.\n%s\n->\n%s", str, m0VarC3.equals(m0VarA) ? "recommended" : "required", m0Var, m0VarC3));
                return m0VarC3;
            }
        }
        for (androidx.camera.core.m0 m0Var4 : set) {
            androidx.core.util.t.o(m0Var4.e(), "Candidate dynamic range must be fully specified.");
            if (!m0Var4.equals(androidx.camera.core.m0.f5149n) && a(m0Var, m0Var4)) {
                androidx.camera.core.j2.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from validated dynamic range constraints or supported HDR dynamic ranges.\n%s\n->\n%s", str, m0Var, m0Var4));
                return m0Var4;
            }
        }
        return null;
    }

    private androidx.camera.core.m0 i(@androidx.annotation.o0 Set<androidx.camera.core.m0> set, @androidx.annotation.o0 Set<androidx.camera.core.m0> set2, @androidx.annotation.o0 Set<androidx.camera.core.m0> set3, @androidx.annotation.o0 androidx.camera.core.impl.s3<?> s3Var, @androidx.annotation.o0 Set<androidx.camera.core.m0> set4) {
        androidx.camera.core.m0 m0VarB = s3Var.B();
        androidx.camera.core.m0 m0VarH = h(m0VarB, set4, set2, set3, s3Var.K());
        if (m0VarH == null) {
            throw new IllegalArgumentException(String.format("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  %s\nRequested dynamic range:\n  %s\nSupported dynamic ranges:\n  %s\nConstrained set of concurrent dynamic ranges:\n  %s", s3Var.K(), m0VarB, TextUtils.join("\n  ", set), TextUtils.join("\n  ", set4)));
        }
        j(set4, m0VarH, this.f3946b);
        return m0VarH;
    }

    private static void j(@androidx.annotation.o0 Set<androidx.camera.core.m0> set, @androidx.annotation.o0 androidx.camera.core.m0 m0Var, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.params.g gVar) {
        androidx.core.util.t.o(!set.isEmpty(), "Cannot update already-empty constraints.");
        Set setB = gVar.b(m0Var);
        if (setB.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet(set);
        set.retainAll(setB);
        if (set.isEmpty()) {
            throw new IllegalArgumentException(String.format("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  %s\nConstraints:\n  %s\nExisting constraints:\n  %s", m0Var, TextUtils.join("\n  ", setB), TextUtils.join("\n  ", hashSet)));
        }
    }

    boolean d() {
        return this.f3947c;
    }

    Map<androidx.camera.core.impl.s3<?>, androidx.camera.core.m0> g(@androidx.annotation.o0 List<androidx.camera.core.impl.a> list, @androidx.annotation.o0 List<androidx.camera.core.impl.s3<?>> list2, @androidx.annotation.o0 List<Integer> list3) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<androidx.camera.core.impl.a> it = list.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(it.next().c());
        }
        Set setC = this.f3946b.c();
        HashSet hashSet = new HashSet(setC);
        Iterator<androidx.camera.core.m0> it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            j(hashSet, it2.next(), this.f3946b);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<Integer> it3 = list3.iterator();
        while (it3.hasNext()) {
            androidx.camera.core.impl.s3<?> s3Var = list2.get(it3.next().intValue());
            androidx.camera.core.m0 m0VarB = s3Var.B();
            if (m0VarB.equals(androidx.camera.core.m0.f5148m)) {
                arrayList3.add(s3Var);
            } else if (f(m0VarB)) {
                arrayList2.add(s3Var);
            } else {
                arrayList.add(s3Var);
            }
        }
        HashMap map = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        int size = arrayList4.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList4.get(i10);
            i10++;
            androidx.camera.core.impl.s3<?> s3Var2 = (androidx.camera.core.impl.s3) obj;
            androidx.camera.core.m0 m0VarI = i(setC, linkedHashSet, linkedHashSet2, s3Var2, hashSet);
            map.put(s3Var2, m0VarI);
            if (!linkedHashSet.contains(m0VarI)) {
                linkedHashSet2.add(m0VarI);
            }
        }
        return map;
    }
}