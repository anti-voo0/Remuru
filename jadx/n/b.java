package n;

import android.hardware.camera2.CameraCharacteristics;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.s0;
import androidx.camera.camera2.internal.b3;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.f0;
import androidx.camera.camera2.internal.compat.k0;
import androidx.camera.camera2.internal.q2;
import androidx.camera.camera2.interop.j;
import androidx.camera.camera2.interop.n;
import androidx.camera.core.InitializationException;
import androidx.camera.core.j2;
import androidx.camera.core.u;
import androidx.camera.core.v;
import androidx.camera.core.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o.a;

/* JADX INFO: compiled from: Camera2CameraCoordinator.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements o.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f112281j = "Camera2CameraCoordinator";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    private final k0 f112282d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f112287i = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    private final Map<String, List<String>> f112284f = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    private Set<Set<String>> f112286h = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    private final List<a.b> f112283e = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    private List<v> f112285g = new ArrayList();

    public b(@o0 k0 k0Var) {
        this.f112282d = k0Var;
        k();
    }

    public static /* synthetic */ List i(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            v vVar = (v) it.next();
            if (str.equals(j.b(vVar).e())) {
                return Collections.singletonList(vVar);
            }
        }
        throw new IllegalArgumentException(q2.a("No camera can be find for id: ", str));
    }

    @s0(markerClass = {n.class})
    private static x j(@o0 k0 k0Var, @o0 final String str) {
        x.a aVar = new x.a();
        aVar.a(new u() { // from class: n.a
            @Override // androidx.camera.core.u
            public final List b(List list) {
                return b.i(str, list);
            }
        });
        try {
            aVar.d(((Integer) k0Var.d(str).a(CameraCharacteristics.LENS_FACING)).intValue());
            return aVar.b();
        } catch (CameraAccessExceptionCompat e10) {
            throw new RuntimeException(e10);
        }
    }

    private void k() {
        Set<Set<String>> hashSet = new HashSet<>();
        try {
            hashSet = this.f112282d.f();
        } catch (CameraAccessExceptionCompat unused) {
            j2.c("Camera2CameraCoordinator", "Failed to get concurrent camera ids");
        }
        Iterator<Set<String>> it = hashSet.iterator();
        while (it.hasNext()) {
            ArrayList arrayList = new ArrayList(it.next());
            if (arrayList.size() >= 2) {
                String str = (String) arrayList.get(0);
                String str2 = (String) arrayList.get(1);
                try {
                    if (b3.a(this.f112282d, str) && b3.a(this.f112282d, str2)) {
                        this.f112286h.add(new HashSet(Arrays.asList(str, str2)));
                        if (!this.f112284f.containsKey(str)) {
                            this.f112284f.put(str, new ArrayList());
                        }
                        if (!this.f112284f.containsKey(str2)) {
                            this.f112284f.put(str2, new ArrayList());
                        }
                        this.f112284f.get(str).add((String) arrayList.get(1));
                        this.f112284f.get(str2).add((String) arrayList.get(0));
                    }
                } catch (InitializationException unused2) {
                    j2.a("Camera2CameraCoordinator", f0.a("Concurrent camera id pair: (", str, ", ", str2, ") is not backward compatible"));
                }
            }
        }
    }

    @Override // o.a
    @o0
    public List<List<x>> a() {
        ArrayList arrayList = new ArrayList();
        for (Set<String> set : this.f112286h) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                arrayList2.add(j(this.f112282d, it.next()));
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    @Override // o.a
    public void b(@o0 List<v> list) {
        this.f112285g = new ArrayList(list);
    }

    @Override // o.a
    public void c(@o0 a.b bVar) {
        this.f112283e.add(bVar);
    }

    @Override // o.a
    @q0
    @s0(markerClass = {n.class})
    public String d(@o0 String str) {
        if (!this.f112284f.containsKey(str)) {
            return null;
        }
        for (String str2 : this.f112284f.get(str)) {
            Iterator<v> it = this.f112285g.iterator();
            while (it.hasNext()) {
                if (str2.equals(j.b(it.next()).e())) {
                    return str2;
                }
            }
        }
        return null;
    }

    @Override // o.a
    public int e() {
        return this.f112287i;
    }

    @Override // o.a
    public void f(@o0 a.b bVar) {
        this.f112283e.remove(bVar);
    }

    @Override // o.a
    @o0
    public List<v> g() {
        return this.f112285g;
    }

    @Override // o.a
    public void h(int i10) {
        if (i10 != this.f112287i) {
            Iterator<a.b> it = this.f112283e.iterator();
            while (it.hasNext()) {
                it.next().a(this.f112287i, i10);
            }
        }
        if (this.f112287i == 2 && i10 != 2) {
            this.f112285g.clear();
        }
        this.f112287i = i10;
    }

    @Override // o.a
    public void shutdown() {
        this.f112283e.clear();
        this.f112284f.clear();
        this.f112285g.clear();
        this.f112286h.clear();
        this.f112287i = 0;
    }
}