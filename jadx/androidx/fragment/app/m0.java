package androidx.fragment.app;

import androidx.lifecycle.n2;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: FragmentManagerNonConfig.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.q0
    private final Collection<Fragment> f46321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private final Map<String, m0> f46322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private final Map<String, n2> f46323c;

    m0(@androidx.annotation.q0 Collection<Fragment> collection, @androidx.annotation.q0 Map<String, m0> map, @androidx.annotation.q0 Map<String, n2> map2) {
        this.f46321a = collection;
        this.f46322b = map;
        this.f46323c = map2;
    }

    @androidx.annotation.q0
    Map<String, m0> a() {
        return this.f46322b;
    }

    @androidx.annotation.q0
    Collection<Fragment> b() {
        return this.f46321a;
    }

    @androidx.annotation.q0
    Map<String, n2> c() {
        return this.f46323c;
    }

    boolean d(Fragment fragment) {
        Collection<Fragment> collection = this.f46321a;
        if (collection == null) {
            return false;
        }
        return collection.contains(fragment);
    }
}