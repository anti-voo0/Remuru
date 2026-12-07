package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import androidx.annotation.b0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.b;
import com.bumptech.glide.request.target.r;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GlideContext.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @m1
    static final l<?, ?> f74703k = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.b f74704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Registry f74705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.request.target.k f74706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b.a f74707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<com.bumptech.glide.request.g<Object>> f74708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Class<?>, l<?, ?>> f74709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.k f74710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f74711h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f74712i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    @b0("this")
    private com.bumptech.glide.request.h f74713j;

    public d(@o0 Context context, @o0 com.bumptech.glide.load.engine.bitmap_recycle.b bVar, @o0 Registry registry, @o0 com.bumptech.glide.request.target.k kVar, @o0 b.a aVar, @o0 Map<Class<?>, l<?, ?>> map, @o0 List<com.bumptech.glide.request.g<Object>> list, @o0 com.bumptech.glide.load.engine.k kVar2, boolean z10, int i10) {
        super(context.getApplicationContext());
        this.f74704a = bVar;
        this.f74705b = registry;
        this.f74706c = kVar;
        this.f74707d = aVar;
        this.f74708e = list;
        this.f74709f = map;
        this.f74710g = kVar2;
        this.f74711h = z10;
        this.f74712i = i10;
    }

    @o0
    public <X> r<ImageView, X> a(@o0 ImageView imageView, @o0 Class<X> cls) {
        return this.f74706c.a(imageView, cls);
    }

    @o0
    public com.bumptech.glide.load.engine.bitmap_recycle.b b() {
        return this.f74704a;
    }

    public List<com.bumptech.glide.request.g<Object>> c() {
        return this.f74708e;
    }

    public synchronized com.bumptech.glide.request.h d() {
        try {
            if (this.f74713j == null) {
                this.f74713j = this.f74707d.build().m0();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f74713j;
    }

    @o0
    public <T> l<?, T> e(@o0 Class<T> cls) {
        l<?, T> lVar = (l) this.f74709f.get(cls);
        if (lVar == null) {
            for (Map.Entry<Class<?>, l<?, ?>> entry : this.f74709f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    lVar = (l) entry.getValue();
                }
            }
        }
        return lVar == null ? (l<?, T>) f74703k : lVar;
    }

    @o0
    public com.bumptech.glide.load.engine.k f() {
        return this.f74710g;
    }

    public int g() {
        return this.f74712i;
    }

    @o0
    public Registry h() {
        return this.f74705b;
    }

    public boolean i() {
        return this.f74711h;
    }
}