package com.google.android.material.color;

import android.app.Activity;
import android.graphics.Bitmap;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.material.color.o;
import com.google.android.material.color.utilities.n6;
import com.google.android.material.color.utilities.y5;
import java.util.ArrayList;

/* JADX INFO: compiled from: DynamicColorsOptions.java */
/* JADX INFO: loaded from: classes4.dex */
public class p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final o.f f78745e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final o.e f78746f = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @h1
    private final int f78747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final o.f f78748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final o.e f78749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private Integer f78750d;

    /* JADX INFO: compiled from: DynamicColorsOptions.java */
    class a implements o.f {
        a() {
        }

        @Override // com.google.android.material.color.o.f
        public boolean a(@o0 Activity activity, int i10) {
            return true;
        }
    }

    /* JADX INFO: compiled from: DynamicColorsOptions.java */
    class b implements o.e {
        b() {
        }

        @Override // com.google.android.material.color.o.e
        public void a(@o0 Activity activity) {
        }
    }

    /* JADX INFO: compiled from: DynamicColorsOptions.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @h1
        private int f78751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @o0
        private o.f f78752b = p.f78745e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @o0
        private o.e f78753c = p.f78746f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        private Bitmap f78754d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @q0
        private Integer f78755e;

        @o0
        public p f() {
            return new p(this, null);
        }

        @o0
        @y5.a
        public c g(@androidx.annotation.l int i10) {
            this.f78754d = null;
            this.f78755e = Integer.valueOf(i10);
            return this;
        }

        @o0
        @y5.a
        public c h(@o0 Bitmap bitmap) {
            this.f78754d = bitmap;
            this.f78755e = null;
            return this;
        }

        @o0
        @y5.a
        public c i(@o0 o.e eVar) {
            this.f78753c = eVar;
            return this;
        }

        @o0
        @y5.a
        public c j(@o0 o.f fVar) {
            this.f78752b = fVar;
            return this;
        }

        @o0
        @y5.a
        public c k(@h1 int i10) {
            this.f78751a = i10;
            return this;
        }
    }

    /* synthetic */ p(c cVar, a aVar) {
        this(cVar);
    }

    private static int c(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        return ((Integer) ((ArrayList) n6.a(y5.a(iArr, 128))).get(0)).intValue();
    }

    @q0
    public Integer d() {
        return this.f78750d;
    }

    @o0
    public o.e e() {
        return this.f78749c;
    }

    @o0
    public o.f f() {
        return this.f78748b;
    }

    @h1
    public int g() {
        return this.f78747a;
    }

    private p(c cVar) {
        this.f78747a = cVar.f78751a;
        this.f78748b = cVar.f78752b;
        this.f78749c = cVar.f78753c;
        if (cVar.f78755e != null) {
            this.f78750d = cVar.f78755e;
        } else if (cVar.f78754d != null) {
            this.f78750d = Integer.valueOf(c(cVar.f78754d));
        }
    }
}