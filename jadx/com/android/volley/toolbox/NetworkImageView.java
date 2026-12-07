package com.android.volley.toolbox;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.l0;
import androidx.annotation.q0;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.q;

/* JADX INFO: loaded from: classes3.dex */
public class NetworkImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f72621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private Drawable f72622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private Bitmap f72623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f72624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private Drawable f72625f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private Bitmap f72626g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private q f72627h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private q.g f72628i;

    class a implements q.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f72629a;

        /* JADX INFO: renamed from: com.android.volley.toolbox.NetworkImageView$a$a, reason: collision with other inner class name */
        class RunnableC0727a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ q.g f72631a;

            RunnableC0727a(q.g gVar) {
                this.f72631a = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.a(this.f72631a, false);
            }
        }

        a(boolean z10) {
            this.f72629a = z10;
        }

        @Override // com.android.volley.toolbox.q.h
        public void a(q.g gVar, boolean z10) {
            if (z10 && this.f72629a) {
                NetworkImageView.this.post(new RunnableC0727a(gVar));
                return;
            }
            if (gVar.d() != null) {
                NetworkImageView.this.setImageBitmap(gVar.d());
                return;
            }
            if (NetworkImageView.this.f72621b != 0) {
                NetworkImageView networkImageView = NetworkImageView.this;
                networkImageView.setImageResource(networkImageView.f72621b);
            } else if (NetworkImageView.this.f72622c != null) {
                NetworkImageView networkImageView2 = NetworkImageView.this;
                networkImageView2.setImageDrawable(networkImageView2.f72622c);
            } else if (NetworkImageView.this.f72623d != null) {
                NetworkImageView networkImageView3 = NetworkImageView.this;
                networkImageView3.setImageBitmap(networkImageView3.f72623d);
            }
        }

        @Override // com.android.volley.q.a
        public void onErrorResponse(VolleyError volleyError) {
            if (NetworkImageView.this.f72624e != 0) {
                NetworkImageView networkImageView = NetworkImageView.this;
                networkImageView.setImageResource(networkImageView.f72624e);
            } else if (NetworkImageView.this.f72625f != null) {
                NetworkImageView networkImageView2 = NetworkImageView.this;
                networkImageView2.setImageDrawable(networkImageView2.f72625f);
            } else if (NetworkImageView.this.f72626g != null) {
                NetworkImageView networkImageView3 = NetworkImageView.this;
                networkImageView3.setImageBitmap(networkImageView3.f72626g);
            }
        }
    }

    public NetworkImageView(Context context) {
        this(context, null);
    }

    private void j() {
        int i10 = this.f72621b;
        if (i10 != 0) {
            setImageResource(i10);
            return;
        }
        Drawable drawable = this.f72622c;
        if (drawable != null) {
            setImageDrawable(drawable);
            return;
        }
        Bitmap bitmap = this.f72623d;
        if (bitmap != null) {
            setImageBitmap(bitmap);
        } else {
            setImageBitmap(null);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    void g(boolean z10) {
        boolean z11;
        boolean z12;
        int width = getWidth();
        int height = getHeight();
        ImageView.ScaleType scaleType = getScaleType();
        if (getLayoutParams() != null) {
            z11 = getLayoutParams().width == -2;
            z12 = getLayoutParams().height == -2;
        } else {
            z11 = false;
            z12 = false;
        }
        boolean z13 = z11 && z12;
        if (width == 0 && height == 0 && !z13) {
            return;
        }
        if (TextUtils.isEmpty(this.f72620a)) {
            q.g gVar = this.f72628i;
            if (gVar != null) {
                gVar.c();
                this.f72628i = null;
            }
            j();
            return;
        }
        q.g gVar2 = this.f72628i;
        if (gVar2 != null && gVar2.e() != null) {
            if (this.f72628i.e().equals(this.f72620a)) {
                return;
            }
            this.f72628i.c();
            j();
        }
        if (z11) {
            width = 0;
        }
        this.f72628i = this.f72627h.g(this.f72620a, new a(z10), width, z12 ? 0 : height, scaleType);
    }

    public void h(Bitmap bitmap) {
        this.f72621b = 0;
        this.f72622c = null;
        this.f72623d = bitmap;
    }

    public void i(@q0 Drawable drawable) {
        this.f72621b = 0;
        this.f72623d = null;
        this.f72622c = drawable;
    }

    public void k(int i10) {
        this.f72623d = null;
        this.f72622c = null;
        this.f72621b = i10;
    }

    public void l(Bitmap bitmap) {
        this.f72624e = 0;
        this.f72625f = null;
        this.f72626g = bitmap;
    }

    public void m(@q0 Drawable drawable) {
        this.f72624e = 0;
        this.f72626g = null;
        this.f72625f = drawable;
    }

    public void n(int i10) {
        this.f72626g = null;
        this.f72625f = null;
        this.f72624e = i10;
    }

    @l0
    public void o(String str, q qVar) {
        b0.a();
        this.f72620a = str;
        this.f72627h = qVar;
        g(false);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        q.g gVar = this.f72628i;
        if (gVar != null) {
            gVar.c();
            setImageBitmap(null);
            this.f72628i = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        g(true);
    }

    public NetworkImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NetworkImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}