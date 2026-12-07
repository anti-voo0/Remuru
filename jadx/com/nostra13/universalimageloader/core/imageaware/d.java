package com.nostra13.universalimageloader.core.imageaware;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.nostra13.universalimageloader.core.assist.h;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: ViewAware.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f93366c = "Can't set a drawable into view. You should call ImageLoader on UI thread for it.";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f93367d = "Can't set a bitmap into view. You should call ImageLoader on UI thread for it.";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Reference<View> f93368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f93369b;

    public d(View view) {
        this(view, true);
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.a
    public h a() {
        return h.CROP;
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.a
    public boolean b(Bitmap bitmap) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            com.nostra13.universalimageloader.utils.d.i("Can't set a bitmap into view. You should call ImageLoader on UI thread for it.", new Object[0]);
            return false;
        }
        View view = this.f93368a.get();
        if (view == null) {
            return false;
        }
        f(bitmap, view);
        return true;
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.a
    public View c() {
        return this.f93368a.get();
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.a
    public boolean d(Drawable drawable) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            com.nostra13.universalimageloader.utils.d.i("Can't set a drawable into view. You should call ImageLoader on UI thread for it.", new Object[0]);
            return false;
        }
        View view = this.f93368a.get();
        if (view == null) {
            return false;
        }
        g(drawable, view);
        return true;
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.a
    public boolean e() {
        return this.f93368a.get() == null;
    }

    protected abstract void f(Bitmap bitmap, View view);

    protected abstract void g(Drawable drawable, View view);

    @Override // com.nostra13.universalimageloader.core.imageaware.a
    public int getHeight() {
        View view = this.f93368a.get();
        int height = 0;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (this.f93369b && layoutParams != null && layoutParams.height != -2) {
                height = view.getHeight();
            }
            if (height <= 0 && layoutParams != null) {
                return layoutParams.height;
            }
        }
        return height;
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.a
    public int getId() {
        View view = this.f93368a.get();
        return view == null ? super.hashCode() : view.hashCode();
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.a
    public int getWidth() {
        View view = this.f93368a.get();
        int width = 0;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (this.f93369b && layoutParams != null && layoutParams.width != -2) {
                width = view.getWidth();
            }
            if (width <= 0 && layoutParams != null) {
                return layoutParams.width;
            }
        }
        return width;
    }

    public d(View view, boolean z10) {
        if (view == null) {
            throw new IllegalArgumentException("view must not be null");
        }
        this.f93368a = new WeakReference(view);
        this.f93369b = z10;
    }
}