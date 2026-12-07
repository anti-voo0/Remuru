package androidx.media3.datasource;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.media3.common.util.r1;
import androidx.media3.datasource.o;
import androidx.media3.datasource.w;
import com.google.common.util.concurrent.t1;
import com.google.common.util.concurrent.x1;
import java.io.IOException;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: DataSourceBitmapLoader.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class s implements androidx.media3.common.util.h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.common.base.s0<x1> f50104f = com.google.common.base.t0.b(new p());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x1 f50105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o.a f50106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private final BitmapFactory.Options f50107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f50108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f50109e;

    /* JADX INFO: compiled from: DataSourceBitmapLoader.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f50110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private x1 f50111b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private o.a f50112c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private BitmapFactory.Options f50113d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f50114e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f50115f;

        public b(Context context) {
            this.f50110a = context;
        }

        public s g() {
            return new s(this);
        }

        @y5.a
        public b h(@androidx.annotation.q0 BitmapFactory.Options options) {
            this.f50113d = options;
            return this;
        }

        @y5.a
        public b i(o.a aVar) {
            this.f50112c = aVar;
            return this;
        }

        @y5.a
        public b j(x1 x1Var) {
            this.f50111b = x1Var;
            return this;
        }

        @y5.a
        public b k(boolean z10) {
            this.f50115f = z10;
            return this;
        }

        @y5.a
        public b l(int i10) {
            this.f50114e = i10;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap h(o oVar, Uri uri, @androidx.annotation.q0 BitmapFactory.Options options, int i10, boolean z10) throws IOException {
        try {
            oVar.a(new v(uri));
            byte[] bArrC = u.c(oVar);
            return i(z10, f.a(bArrC, bArrC.length, options, i10));
        } finally {
            oVar.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap i(boolean z10, Bitmap bitmap) {
        return z10 ? f.b(bitmap) : bitmap;
    }

    @Override // androidx.media3.common.util.h
    public t1<Bitmap> a(final byte[] bArr) {
        return this.f50105a.submit(new Callable() { // from class: androidx.media3.datasource.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                s sVar = this.f50100a;
                byte[] bArr2 = bArr;
                return s.i(sVar.f50109e, f.a(bArr2, bArr2.length, sVar.f50107c, sVar.f50108d));
            }
        });
    }

    @Override // androidx.media3.common.util.h
    public boolean b(String str) {
        return r1.n1(str);
    }

    @Override // androidx.media3.common.util.h
    public t1<Bitmap> d(final Uri uri) {
        return this.f50105a.submit(new Callable() { // from class: androidx.media3.datasource.r
            @Override // java.util.concurrent.Callable
            public final Object call() {
                s sVar = this.f50102a;
                return s.h(sVar.f50106b.a(), uri, sVar.f50107c, sVar.f50108d, sVar.f50109e);
            }
        });
    }

    @Deprecated
    public s(Context context) {
        this(new b(context));
    }

    @Deprecated
    public s(Context context, int i10) {
        b bVar = new b(context);
        bVar.l(i10);
        this(bVar);
    }

    @Deprecated
    public s(x1 x1Var, o.a aVar) {
        this(x1Var, aVar, null, -1);
    }

    @Deprecated
    public s(x1 x1Var, o.a aVar, @androidx.annotation.q0 BitmapFactory.Options options) {
        this(x1Var, aVar, options, -1);
    }

    @Deprecated
    public s(x1 x1Var, o.a aVar, @androidx.annotation.q0 BitmapFactory.Options options, int i10) {
        this.f50105a = x1Var;
        this.f50106b = aVar;
        this.f50107c = options;
        this.f50108d = i10;
        this.f50109e = false;
    }

    private s(b bVar) {
        o.a aVar;
        x1 x1Var;
        if (bVar.f50112c != null) {
            aVar = bVar.f50112c;
        } else {
            aVar = new w.a(bVar.f50110a);
        }
        this.f50106b = aVar;
        if (bVar.f50111b != null) {
            x1Var = bVar.f50111b;
        } else {
            x1Var = f50104f.get();
            x1Var.getClass();
        }
        this.f50105a = x1Var;
        this.f50107c = bVar.f50113d;
        this.f50108d = bVar.f50114e;
        this.f50109e = bVar.f50115f;
    }
}