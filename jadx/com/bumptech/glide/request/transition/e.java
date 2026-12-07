package com.bumptech.glide.request.transition;

import com.bumptech.glide.request.transition.f;

/* JADX INFO: compiled from: NoTransition.java */
/* JADX INFO: loaded from: classes3.dex */
public class e<R> implements f<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final e<?> f76096a = new e<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g<?> f76097b = new a();

    /* JADX INFO: compiled from: NoTransition.java */
    public static class a<R> implements g<R> {
        @Override // com.bumptech.glide.request.transition.g
        public f<R> a(com.bumptech.glide.load.a aVar, boolean z10) {
            return e.f76096a;
        }
    }

    public static <R> f<R> b() {
        return f76096a;
    }

    public static <R> g<R> c() {
        return (g<R>) f76097b;
    }

    @Override // com.bumptech.glide.request.transition.f
    public boolean a(Object obj, f.a aVar) {
        return false;
    }
}