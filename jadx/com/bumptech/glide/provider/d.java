package com.bumptech.glide.provider;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.util.j;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ModelToResourceClassCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<j> f75940a = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.collection.a<j, List<Class<?>>> f75941b = new androidx.collection.a<>();

    public void a() {
        synchronized (this.f75941b) {
            this.f75941b.clear();
        }
    }

    @q0
    public List<Class<?>> b(@o0 Class<?> cls, @o0 Class<?> cls2, @o0 Class<?> cls3) {
        List<Class<?>> list;
        j andSet = this.f75940a.getAndSet(null);
        if (andSet == null) {
            andSet = new j(cls, cls2, cls3);
        } else {
            andSet.b(cls, cls2, cls3);
        }
        synchronized (this.f75941b) {
            list = (List) this.f75941b.get(andSet);
        }
        this.f75940a.set(andSet);
        return list;
    }

    public void c(@o0 Class<?> cls, @o0 Class<?> cls2, @o0 Class<?> cls3, @o0 List<Class<?>> list) {
        synchronized (this.f75941b) {
            this.f75941b.put(new j(cls, cls2, cls3), list);
        }
    }
}