package com.bumptech.glide.load.resource.transcode;

import androidx.annotation.o0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: TranscoderRegistry.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<?, ?>> f75878a = new ArrayList();

    /* JADX INFO: compiled from: TranscoderRegistry.java */
    private static final class a<Z, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<Z> f75879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<R> f75880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e<Z, R> f75881c;

        a(@o0 Class<Z> cls, @o0 Class<R> cls2, @o0 e<Z, R> eVar) {
            this.f75879a = cls;
            this.f75880b = cls2;
            this.f75881c = eVar;
        }

        public boolean a(@o0 Class<?> cls, @o0 Class<?> cls2) {
            return this.f75879a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f75880b);
        }
    }

    @o0
    public synchronized <Z, R> e<Z, R> a(@o0 Class<Z> cls, @o0 Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return g.b();
        }
        for (a<?, ?> aVar : this.f75878a) {
            if (aVar.a(cls, cls2)) {
                return (e<Z, R>) aVar.f75881c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    @o0
    public synchronized <Z, R> List<Class<R>> b(@o0 Class<Z> cls, @o0 Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        Iterator<a<?, ?>> it = this.f75878a.iterator();
        while (it.hasNext()) {
            if (it.next().a(cls, cls2)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }

    public synchronized <Z, R> void c(@o0 Class<Z> cls, @o0 Class<R> cls2, @o0 e<Z, R> eVar) {
        this.f75878a.add(new a<>(cls, cls2, eVar));
    }
}