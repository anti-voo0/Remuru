package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.k;
import com.bumptech.glide.load.m;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: GifFrameLoader.java */
/* JADX INFO: loaded from: classes3.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.gifdecoder.a f75839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f75840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<b> f75841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final k f75842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.e f75843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f75844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f75845g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f75846h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.bumptech.glide.j<Bitmap> f75847i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f75848j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f75849k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f75850l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f75851m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private m<Bitmap> f75852n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f75853o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    private d f75854p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f75855q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f75856r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f75857s;

    /* JADX INFO: compiled from: GifFrameLoader.java */
    @m1
    static class a extends com.bumptech.glide.request.target.e<Bitmap> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Handler f75858d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f75859e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f75860f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bitmap f75861g;

        a(Handler handler, int i10, long j10) {
            this.f75858d = handler;
            this.f75859e = i10;
            this.f75860f = j10;
        }

        Bitmap a() {
            return this.f75861g;
        }

        @Override // com.bumptech.glide.request.target.p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onResourceReady(@o0 Bitmap bitmap, @q0 com.bumptech.glide.request.transition.f<? super Bitmap> fVar) {
            this.f75861g = bitmap;
            this.f75858d.sendMessageAtTime(this.f75858d.obtainMessage(1, this), this.f75860f);
        }

        @Override // com.bumptech.glide.request.target.p
        public void onLoadCleared(@q0 Drawable drawable) {
            this.f75861g = null;
        }
    }

    /* JADX INFO: compiled from: GifFrameLoader.java */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: GifFrameLoader.java */
    private class c implements Handler.Callback {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final int f75862b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final int f75863c = 2;

        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                g.this.o((a) message.obj);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            g.this.f75842d.q((a) message.obj);
            return false;
        }
    }

    /* JADX INFO: compiled from: GifFrameLoader.java */
    @m1
    interface d {
        void a();
    }

    g(com.bumptech.glide.b bVar, com.bumptech.glide.gifdecoder.a aVar, int i10, int i11, m<Bitmap> mVar, Bitmap bitmap) {
        this(bVar.g(), com.bumptech.glide.b.D(bVar.i()), aVar, null, k(com.bumptech.glide.b.D(bVar.i()), i10, i11), mVar, bitmap);
    }

    private static com.bumptech.glide.load.f g() {
        return new com.bumptech.glide.signature.e(Double.valueOf(Math.random()));
    }

    private static com.bumptech.glide.j<Bitmap> k(k kVar, int i10, int i11) {
        return kVar.l().i(com.bumptech.glide.request.h.b1(com.bumptech.glide.load.engine.j.f75335b).T0(true).J0(true).x0(i10, i11));
    }

    private void n() {
        if (!this.f75844f || this.f75845g) {
            return;
        }
        if (this.f75846h) {
            com.bumptech.glide.util.k.a(this.f75853o == null, "Pending target must be null when starting from the first frame");
            this.f75839a.e();
            this.f75846h = false;
        }
        a aVar = this.f75853o;
        if (aVar != null) {
            this.f75853o = null;
            o(aVar);
            return;
        }
        this.f75845g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f75839a.l());
        this.f75839a.h();
        this.f75850l = new a(this.f75840b, this.f75839a.f(), jUptimeMillis);
        this.f75847i.i(com.bumptech.glide.request.h.t1(g())).d(this.f75839a).k1(this.f75850l);
    }

    private void p() {
        Bitmap bitmap = this.f75851m;
        if (bitmap != null) {
            this.f75843e.e(bitmap);
            this.f75851m = null;
        }
    }

    private void t() {
        if (this.f75844f) {
            return;
        }
        this.f75844f = true;
        this.f75849k = false;
        n();
    }

    private void u() {
        this.f75844f = false;
    }

    void a() {
        this.f75841c.clear();
        p();
        this.f75844f = false;
        a aVar = this.f75848j;
        if (aVar != null) {
            this.f75842d.q(aVar);
            this.f75848j = null;
        }
        a aVar2 = this.f75850l;
        if (aVar2 != null) {
            this.f75842d.q(aVar2);
            this.f75850l = null;
        }
        a aVar3 = this.f75853o;
        if (aVar3 != null) {
            this.f75842d.q(aVar3);
            this.f75853o = null;
        }
        this.f75839a.clear();
        this.f75849k = true;
    }

    ByteBuffer b() {
        return this.f75839a.getData().asReadOnlyBuffer();
    }

    Bitmap c() {
        a aVar = this.f75848j;
        return aVar != null ? aVar.a() : this.f75851m;
    }

    int d() {
        a aVar = this.f75848j;
        if (aVar != null) {
            return aVar.f75859e;
        }
        return -1;
    }

    Bitmap e() {
        return this.f75851m;
    }

    int f() {
        return this.f75839a.i();
    }

    m<Bitmap> h() {
        return this.f75852n;
    }

    int i() {
        return this.f75857s;
    }

    int j() {
        return this.f75839a.k();
    }

    int l() {
        return this.f75839a.g() + this.f75855q;
    }

    int m() {
        return this.f75856r;
    }

    @m1
    void o(a aVar) {
        d dVar = this.f75854p;
        if (dVar != null) {
            dVar.a();
        }
        this.f75845g = false;
        if (this.f75849k) {
            this.f75840b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f75844f) {
            this.f75853o = aVar;
            return;
        }
        if (aVar.a() != null) {
            p();
            a aVar2 = this.f75848j;
            this.f75848j = aVar;
            for (int size = this.f75841c.size() - 1; size >= 0; size--) {
                this.f75841c.get(size).a();
            }
            if (aVar2 != null) {
                this.f75840b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        n();
    }

    void q(m<Bitmap> mVar, Bitmap bitmap) {
        com.bumptech.glide.util.k.e(mVar, "Argument must not be null");
        this.f75852n = mVar;
        com.bumptech.glide.util.k.e(bitmap, "Argument must not be null");
        this.f75851m = bitmap;
        this.f75847i = this.f75847i.i(new com.bumptech.glide.request.h().M0(mVar));
        this.f75855q = com.bumptech.glide.util.m.h(bitmap);
        this.f75856r = bitmap.getWidth();
        this.f75857s = bitmap.getHeight();
    }

    void r() {
        com.bumptech.glide.util.k.a(!this.f75844f, "Can't restart a running animation");
        this.f75846h = true;
        a aVar = this.f75853o;
        if (aVar != null) {
            this.f75842d.q(aVar);
            this.f75853o = null;
        }
    }

    @m1
    void s(@q0 d dVar) {
        this.f75854p = dVar;
    }

    void v(b bVar) {
        if (this.f75849k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f75841c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f75841c.isEmpty();
        this.f75841c.add(bVar);
        if (zIsEmpty) {
            t();
        }
    }

    void w(b bVar) {
        this.f75841c.remove(bVar);
        if (this.f75841c.isEmpty()) {
            this.f75844f = false;
        }
    }

    g(com.bumptech.glide.load.engine.bitmap_recycle.e eVar, k kVar, com.bumptech.glide.gifdecoder.a aVar, Handler handler, com.bumptech.glide.j<Bitmap> jVar, m<Bitmap> mVar, Bitmap bitmap) {
        this.f75841c = new ArrayList();
        this.f75842d = kVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f75843e = eVar;
        this.f75840b = handler;
        this.f75847i = jVar;
        this.f75839a = aVar;
        q(mVar, bitmap);
    }
}