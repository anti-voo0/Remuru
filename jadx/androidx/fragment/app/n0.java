package androidx.fragment.app;

import androidx.lifecycle.g2;
import androidx.lifecycle.k2;
import androidx.lifecycle.n2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: FragmentManagerViewModel.java */
/* JADX INFO: loaded from: classes2.dex */
final class n0 extends g2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f46325h = "FragmentManager";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final k2.c f46326i = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f46330d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, Fragment> f46327a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, n0> f46328b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, n2> f46329c = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f46331e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f46332f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f46333g = false;

    /* JADX INFO: compiled from: FragmentManagerViewModel.java */
    class a implements k2.c {
        a() {
        }

        @Override // androidx.lifecycle.k2.c
        @androidx.annotation.o0
        public <T extends g2> T create(@androidx.annotation.o0 Class<T> cls) {
            return new n0(true);
        }
    }

    n0(boolean z10) {
        this.f46330d = z10;
    }

    private void e(@androidx.annotation.o0 String str, boolean z10) {
        n0 n0Var = this.f46328b.get(str);
        if (n0Var != null) {
            if (z10) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(n0Var.f46328b.keySet());
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    n0Var.d((String) obj, true);
                }
            }
            n0Var.onCleared();
            this.f46328b.remove(str);
        }
        n2 n2Var = this.f46329c.get(str);
        if (n2Var != null) {
            n2Var.a();
            this.f46329c.remove(str);
        }
    }

    @androidx.annotation.o0
    static n0 h(n2 n2Var) {
        return (n0) new k2(n2Var, f46326i).c(n0.class);
    }

    void b(@androidx.annotation.o0 Fragment fragment) {
        if (this.f46333g) {
            FragmentManager.b1(2);
        } else {
            if (this.f46327a.containsKey(fragment.mWho)) {
                return;
            }
            this.f46327a.put(fragment.mWho, fragment);
            if (FragmentManager.b1(2)) {
                fragment.toString();
            }
        }
    }

    void c(@androidx.annotation.o0 Fragment fragment, boolean z10) {
        if (FragmentManager.b1(3)) {
            Objects.toString(fragment);
        }
        e(fragment.mWho, z10);
    }

    void d(@androidx.annotation.o0 String str, boolean z10) {
        FragmentManager.b1(3);
        e(str, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n0.class == obj.getClass()) {
            n0 n0Var = (n0) obj;
            if (this.f46327a.equals(n0Var.f46327a) && this.f46328b.equals(n0Var.f46328b) && this.f46329c.equals(n0Var.f46329c)) {
                return true;
            }
        }
        return false;
    }

    @androidx.annotation.q0
    Fragment f(String str) {
        return this.f46327a.get(str);
    }

    @androidx.annotation.o0
    n0 g(@androidx.annotation.o0 Fragment fragment) {
        n0 n0Var = this.f46328b.get(fragment.mWho);
        if (n0Var != null) {
            return n0Var;
        }
        n0 n0Var2 = new n0(this.f46330d);
        this.f46328b.put(fragment.mWho, n0Var2);
        return n0Var2;
    }

    public int hashCode() {
        return this.f46329c.hashCode() + ((this.f46328b.hashCode() + (this.f46327a.hashCode() * 31)) * 31);
    }

    @androidx.annotation.o0
    Collection<Fragment> i() {
        return new ArrayList(this.f46327a.values());
    }

    @androidx.annotation.q0
    @Deprecated
    m0 j() {
        if (this.f46327a.isEmpty() && this.f46328b.isEmpty() && this.f46329c.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        for (Map.Entry<String, n0> entry : this.f46328b.entrySet()) {
            m0 m0VarJ = entry.getValue().j();
            if (m0VarJ != null) {
                map.put(entry.getKey(), m0VarJ);
            }
        }
        this.f46332f = true;
        if (this.f46327a.isEmpty() && map.isEmpty() && this.f46329c.isEmpty()) {
            return null;
        }
        return new m0(new ArrayList(this.f46327a.values()), map, new HashMap(this.f46329c));
    }

    @androidx.annotation.o0
    n2 k(@androidx.annotation.o0 Fragment fragment) {
        n2 n2Var = this.f46329c.get(fragment.mWho);
        if (n2Var != null) {
            return n2Var;
        }
        n2 n2Var2 = new n2();
        this.f46329c.put(fragment.mWho, n2Var2);
        return n2Var2;
    }

    boolean l() {
        return this.f46331e;
    }

    void m(@androidx.annotation.o0 Fragment fragment) {
        if (this.f46333g) {
            FragmentManager.b1(2);
        } else {
            if (this.f46327a.remove(fragment.mWho) == null || !FragmentManager.b1(2)) {
                return;
            }
            fragment.toString();
        }
    }

    @Deprecated
    void n(@androidx.annotation.q0 m0 m0Var) {
        this.f46327a.clear();
        this.f46328b.clear();
        this.f46329c.clear();
        if (m0Var != null) {
            Collection<Fragment> collectionB = m0Var.b();
            if (collectionB != null) {
                for (Fragment fragment : collectionB) {
                    if (fragment != null) {
                        this.f46327a.put(fragment.mWho, fragment);
                    }
                }
            }
            Map<String, m0> mapA = m0Var.a();
            if (mapA != null) {
                for (Map.Entry<String, m0> entry : mapA.entrySet()) {
                    n0 n0Var = new n0(this.f46330d);
                    n0Var.n(entry.getValue());
                    this.f46328b.put(entry.getKey(), n0Var);
                }
            }
            Map<String, n2> mapC = m0Var.c();
            if (mapC != null) {
                this.f46329c.putAll(mapC);
            }
        }
        this.f46332f = false;
    }

    void o(boolean z10) {
        this.f46333g = z10;
    }

    @Override // androidx.lifecycle.g2
    protected void onCleared() {
        if (FragmentManager.b1(3)) {
            toString();
        }
        this.f46331e = true;
    }

    boolean p(@androidx.annotation.o0 Fragment fragment) {
        if (this.f46327a.containsKey(fragment.mWho)) {
            return this.f46330d ? this.f46331e : !this.f46332f;
        }
        return true;
    }

    @androidx.annotation.o0
    public String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator<Fragment> it = this.f46327a.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator<String> it2 = this.f46328b.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator<String> it3 = this.f46329c.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append(it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}