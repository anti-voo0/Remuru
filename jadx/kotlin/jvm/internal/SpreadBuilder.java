package kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class SpreadBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<Object> f108348a;

    public SpreadBuilder(int i10) {
        this.f108348a = new ArrayList<>(i10);
    }

    public void a(Object obj) {
        this.f108348a.add(obj);
    }

    public void b(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                ArrayList<Object> arrayList = this.f108348a;
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(this.f108348a, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            this.f108348a.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                this.f108348a.add(it.next());
            }
            return;
        }
        if (!(obj instanceof Iterator)) {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
        Iterator it2 = (Iterator) obj;
        while (it2.hasNext()) {
            this.f108348a.add(it2.next());
        }
    }

    public int c() {
        return this.f108348a.size();
    }

    public Object[] d(Object[] objArr) {
        return this.f108348a.toArray(objArr);
    }
}