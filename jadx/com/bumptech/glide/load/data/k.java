package com.bumptech.glide.load.data;

import androidx.annotation.o0;
import com.bumptech.glide.load.data.e;
import com.bumptech.glide.load.resource.bitmap.a0;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: InputStreamRewinder.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements e<InputStream> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f75042b = 5242880;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0 f75043a;

    /* JADX INFO: compiled from: InputStreamRewinder.java */
    public static final class a implements e.a<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.load.engine.bitmap_recycle.b f75044a;

        public a(com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
            this.f75044a = bVar;
        }

        @Override // com.bumptech.glide.load.data.e.a
        @o0
        public Class<InputStream> a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.e.a
        @o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public e<InputStream> b(InputStream inputStream) {
            return new k(inputStream, this.f75044a);
        }
    }

    public k(InputStream inputStream, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        a0 a0Var = new a0(inputStream, bVar);
        this.f75043a = a0Var;
        a0Var.mark(f75042b);
    }

    @Override // com.bumptech.glide.load.data.e
    public void b() {
        this.f75043a.release();
    }

    public void c() {
        this.f75043a.b();
    }

    @Override // com.bumptech.glide.load.data.e
    @o0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InputStream a() throws IOException {
        this.f75043a.reset();
        return this.f75043a;
    }
}