package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: TextDrawableHelper.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f79701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f79702d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private com.google.android.material.resources.d f79705g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextPaint f79699a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.material.resources.f f79700b = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f79703e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private WeakReference<b> f79704f = new WeakReference<>(null);

    /* JADX INFO: compiled from: TextDrawableHelper.java */
    class a extends com.google.android.material.resources.f {
        a() {
        }

        @Override // com.google.android.material.resources.f
        public void a(int i10) {
            z.this.f79703e = true;
            b bVar = (b) z.this.f79704f.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // com.google.android.material.resources.f
        public void b(@o0 Typeface typeface, boolean z10) {
            if (z10) {
                return;
            }
            z.this.f79703e = true;
            b bVar = (b) z.this.f79704f.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    /* JADX INFO: compiled from: TextDrawableHelper.java */
    public interface b {
        void a();

        @o0
        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public z(@q0 b bVar) {
        k(bVar);
    }

    private float c(@q0 String str) {
        if (str == null) {
            return 0.0f;
        }
        return Math.abs(this.f79699a.getFontMetrics().ascent);
    }

    private float d(@q0 CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f79699a.measureText(charSequence, 0, charSequence.length());
    }

    private void j(String str) {
        this.f79701c = d(str);
        this.f79702d = c(str);
        this.f79703e = false;
    }

    @q0
    public com.google.android.material.resources.d e() {
        return this.f79705g;
    }

    public float f(@q0 String str) {
        if (!this.f79703e) {
            return this.f79702d;
        }
        j(str);
        return this.f79702d;
    }

    @o0
    public TextPaint g() {
        return this.f79699a;
    }

    public float h(String str) {
        if (!this.f79703e) {
            return this.f79701c;
        }
        j(str);
        return this.f79701c;
    }

    public boolean i() {
        return this.f79703e;
    }

    public void k(@q0 b bVar) {
        this.f79704f = new WeakReference<>(bVar);
    }

    public void l(@q0 com.google.android.material.resources.d dVar, Context context) {
        if (this.f79705g != dVar) {
            this.f79705g = dVar;
            if (dVar != null) {
                dVar.s(context, this.f79699a, this.f79700b);
                b bVar = this.f79704f.get();
                if (bVar != null) {
                    this.f79699a.drawableState = bVar.getState();
                }
                dVar.r(context, this.f79699a, this.f79700b);
                this.f79703e = true;
            }
            b bVar2 = this.f79704f.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void m(boolean z10) {
        this.f79703e = z10;
    }

    public void n(boolean z10) {
        this.f79703e = z10;
    }

    public void o(Context context) {
        this.f79705g.r(context, this.f79699a, this.f79700b);
    }
}