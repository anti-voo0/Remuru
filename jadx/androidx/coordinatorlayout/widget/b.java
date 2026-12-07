package androidx.coordinatorlayout.widget;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.collection.o3;
import androidx.core.util.s;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: DirectedAcyclicGraph.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY})
public final class b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s.a<ArrayList<T>> f42042a = new s.b(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o3<T, ArrayList<T>> f42043b = new o3<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<T> f42044c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<T> f42045d = new HashSet<>();

    /* JADX WARN: Multi-variable type inference failed */
    private void e(T t10, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t10)) {
            return;
        }
        if (hashSet.contains(t10)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t10);
        ArrayList arrayList2 = (ArrayList) this.f42043b.get(t10);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                e(arrayList2.get(i10), arrayList, hashSet);
            }
        }
        hashSet.remove(t10);
        arrayList.add(t10);
    }

    @o0
    private ArrayList<T> f() {
        ArrayList<T> arrayListA = this.f42042a.a();
        return arrayListA == null ? new ArrayList<>() : arrayListA;
    }

    private void k(@o0 ArrayList<T> arrayList) {
        arrayList.clear();
        this.f42042a.b(arrayList);
    }

    public void a(@o0 T t10, @o0 T t11) {
        if (!this.f42043b.containsKey(t10) || !this.f42043b.containsKey(t11)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayListF = (ArrayList) this.f42043b.get(t10);
        if (arrayListF == null) {
            arrayListF = f();
            this.f42043b.put(t10, arrayListF);
        }
        arrayListF.add(t11);
    }

    public void b(@o0 T t10) {
        if (this.f42043b.containsKey(t10)) {
            return;
        }
        this.f42043b.put(t10, null);
    }

    public void c() {
        int size = this.f42043b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList<T> arrayList = (ArrayList) this.f42043b.l(i10);
            if (arrayList != null) {
                arrayList.clear();
                this.f42042a.b(arrayList);
            }
        }
        this.f42043b.clear();
    }

    public boolean d(@o0 T t10) {
        return this.f42043b.containsKey(t10);
    }

    @q0
    public List g(@o0 T t10) {
        return (List) this.f42043b.get(t10);
    }

    @q0
    public List<T> h(@o0 T t10) {
        int size = this.f42043b.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList2 = (ArrayList) this.f42043b.l(i10);
            if (arrayList2 != null && arrayList2.contains(t10)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f42043b.h(i10));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @o0
    public ArrayList<T> i() {
        this.f42044c.clear();
        this.f42045d.clear();
        int size = this.f42043b.size();
        for (int i10 = 0; i10 < size; i10++) {
            e(this.f42043b.h(i10), this.f42044c, this.f42045d);
        }
        return this.f42044c;
    }

    public boolean j(@o0 T t10) {
        int size = this.f42043b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList = (ArrayList) this.f42043b.l(i10);
            if (arrayList != null && arrayList.contains(t10)) {
                return true;
            }
        }
        return false;
    }

    int l() {
        return this.f42043b.size();
    }
}