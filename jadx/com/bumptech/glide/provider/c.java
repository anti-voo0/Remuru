package com.bumptech.glide.provider;

import androidx.annotation.q0;
import com.bumptech.glide.load.engine.i;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.resource.transcode.g;
import com.bumptech.glide.util.j;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: LoadPathCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final s<?, ?, ?> f75937c = new s<>(Object.class, Object.class, Object.class, Collections.singletonList(new i(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new g(), null)), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.collection.a<j, s<?, ?, ?>> f75938a = new androidx.collection.a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<j> f75939b = new AtomicReference<>();

    private j b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        j andSet = this.f75939b.getAndSet(null);
        if (andSet == null) {
            andSet = new j();
        }
        andSet.b(cls, cls2, cls3);
        return andSet;
    }

    @q0
    public <Data, TResource, Transcode> s<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        s<Data, TResource, Transcode> sVar;
        j jVarB = b(cls, cls2, cls3);
        synchronized (this.f75938a) {
            sVar = (s) this.f75938a.get(jVarB);
        }
        this.f75939b.set(jVarB);
        return sVar;
    }

    public boolean c(@q0 s<?, ?, ?> sVar) {
        return f75937c.equals(sVar);
    }

    public void d(Class<?> cls, Class<?> cls2, Class<?> cls3, @q0 s<?, ?, ?> sVar) {
        synchronized (this.f75938a) {
            androidx.collection.a<j, s<?, ?, ?>> aVar = this.f75938a;
            j jVar = new j(cls, cls2, cls3);
            if (sVar == null) {
                sVar = f75937c;
            }
            aVar.put(jVar, sVar);
        }
    }
}