package com.bumptech.glide.load.data;

import androidx.annotation.o0;
import com.bumptech.glide.load.data.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: DataRewinderRegistry.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e.a<?> f75023b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, e.a<?>> f75024a = new HashMap();

    /* JADX INFO: compiled from: DataRewinderRegistry.java */
    class a implements e.a<Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.data.e.a
        @o0
        public Class<Object> a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.e.a
        @o0
        public e<Object> b(@o0 Object obj) {
            return new b(obj);
        }
    }

    /* JADX INFO: compiled from: DataRewinderRegistry.java */
    private static final class b implements e<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f75025a;

        b(@o0 Object obj) {
            this.f75025a = obj;
        }

        @Override // com.bumptech.glide.load.data.e
        @o0
        public Object a() {
            return this.f75025a;
        }

        @Override // com.bumptech.glide.load.data.e
        public void b() {
        }
    }

    @o0
    public synchronized <T> e<T> a(@o0 T t10) {
        e.a<?> aVar;
        try {
            com.bumptech.glide.util.k.d(t10);
            aVar = this.f75024a.get(t10.getClass());
            if (aVar == null) {
                Iterator<e.a<?>> it = this.f75024a.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    e.a<?> next = it.next();
                    if (next.a().isAssignableFrom(t10.getClass())) {
                        aVar = next;
                        break;
                    }
                }
            }
            if (aVar == null) {
                aVar = f75023b;
            }
        } catch (Throwable th) {
            throw th;
        }
        return (e<T>) aVar.b(t10);
    }

    public synchronized void b(@o0 e.a<?> aVar) {
        this.f75024a.put(aVar.a(), aVar);
    }
}