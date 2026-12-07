package com.bumptech.glide.provider;

import androidx.annotation.o0;
import com.bumptech.glide.load.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ResourceDecoderRegistry.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f75942a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, List<a<?, ?>>> f75943b = new HashMap();

    /* JADX INFO: compiled from: ResourceDecoderRegistry.java */
    private static class a<T, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f75944a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<R> f75945b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final k<T, R> f75946c;

        public a(@o0 Class<T> cls, @o0 Class<R> cls2, k<T, R> kVar) {
            this.f75944a = cls;
            this.f75945b = cls2;
            this.f75946c = kVar;
        }

        public boolean a(@o0 Class<?> cls, @o0 Class<?> cls2) {
            return this.f75944a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f75945b);
        }
    }

    @o0
    private synchronized List<a<?, ?>> c(@o0 String str) {
        List<a<?, ?>> arrayList;
        try {
            if (!this.f75942a.contains(str)) {
                this.f75942a.add(str);
            }
            arrayList = this.f75943b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f75943b.put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized <T, R> void a(@o0 String str, @o0 k<T, R> kVar, @o0 Class<T> cls, @o0 Class<R> cls2) {
        c(str).add(new a<>(cls, cls2, kVar));
    }

    @o0
    public synchronized <T, R> List<k<T, R>> b(@o0 Class<T> cls, @o0 Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f75942a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f75943b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f75946c);
                    }
                }
            }
        }
        return arrayList;
    }

    @o0
    public synchronized <T, R> List<Class<R>> d(@o0 Class<T> cls, @o0 Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f75942a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f75943b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f75945b)) {
                        arrayList.add(aVar.f75945b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized <T, R> void e(@o0 String str, @o0 k<T, R> kVar, @o0 Class<T> cls, @o0 Class<R> cls2) {
        c(str).add(0, new a<>(cls, cls2, kVar));
    }

    public synchronized void f(@o0 List<String> list) {
        try {
            ArrayList arrayList = new ArrayList(this.f75942a);
            this.f75942a.clear();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.f75942a.add(it.next());
            }
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                String str = (String) obj;
                if (!list.contains(str)) {
                    this.f75942a.add(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}