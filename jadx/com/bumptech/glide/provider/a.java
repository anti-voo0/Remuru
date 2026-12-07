package com.bumptech.glide.provider;

import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: EncoderRegistry.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<C0801a<?>> f75933a = new ArrayList();

    /* JADX INFO: renamed from: com.bumptech.glide.provider.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EncoderRegistry.java */
    private static final class C0801a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f75934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.bumptech.glide.load.d<T> f75935b;

        C0801a(@o0 Class<T> cls, @o0 com.bumptech.glide.load.d<T> dVar) {
            this.f75934a = cls;
            this.f75935b = dVar;
        }

        boolean a(@o0 Class<?> cls) {
            return this.f75934a.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void a(@o0 Class<T> cls, @o0 com.bumptech.glide.load.d<T> dVar) {
        this.f75933a.add(new C0801a<>(cls, dVar));
    }

    @q0
    public synchronized <T> com.bumptech.glide.load.d<T> b(@o0 Class<T> cls) {
        for (C0801a<?> c0801a : this.f75933a) {
            if (c0801a.a(cls)) {
                return (com.bumptech.glide.load.d<T>) c0801a.f75935b;
            }
        }
        return null;
    }

    public synchronized <T> void c(@o0 Class<T> cls, @o0 com.bumptech.glide.load.d<T> dVar) {
        this.f75933a.add(0, new C0801a<>(cls, dVar));
    }
}