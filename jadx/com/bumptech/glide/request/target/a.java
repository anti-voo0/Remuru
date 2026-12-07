package com.bumptech.glide.request.target;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: AppWidgetTarget.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends e<Bitmap> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f76033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ComponentName f76034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RemoteViews f76035f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f76036g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f76037h;

    public a(Context context, int i10, int i11, int i12, RemoteViews remoteViews, int... iArr) {
        super(i10, i11);
        if (iArr.length == 0) {
            throw new IllegalArgumentException("WidgetIds must have length > 0");
        }
        com.bumptech.glide.util.k.e(context, "Context can not be null!");
        this.f76036g = context;
        com.bumptech.glide.util.k.e(remoteViews, "RemoteViews object can not be null!");
        this.f76035f = remoteViews;
        this.f76033d = iArr;
        this.f76037h = i12;
        this.f76034e = null;
    }

    private void b(@q0 Bitmap bitmap) {
        this.f76035f.setImageViewBitmap(this.f76037h, bitmap);
        c();
    }

    private void c() {
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(this.f76036g);
        ComponentName componentName = this.f76034e;
        if (componentName != null) {
            appWidgetManager.updateAppWidget(componentName, this.f76035f);
        } else {
            appWidgetManager.updateAppWidget(this.f76033d, this.f76035f);
        }
    }

    @Override // com.bumptech.glide.request.target.p
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onResourceReady(@o0 Bitmap bitmap, @q0 com.bumptech.glide.request.transition.f<? super Bitmap> fVar) {
        b(bitmap);
    }

    @Override // com.bumptech.glide.request.target.p
    public void onLoadCleared(@q0 Drawable drawable) {
        b(null);
    }

    public a(Context context, int i10, RemoteViews remoteViews, int... iArr) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i10, remoteViews, iArr);
    }

    public a(Context context, int i10, int i11, int i12, RemoteViews remoteViews, ComponentName componentName) {
        super(i10, i11);
        com.bumptech.glide.util.k.e(context, "Context can not be null!");
        this.f76036g = context;
        com.bumptech.glide.util.k.e(remoteViews, "RemoteViews object can not be null!");
        this.f76035f = remoteViews;
        com.bumptech.glide.util.k.e(componentName, "ComponentName can not be null!");
        this.f76034e = componentName;
        this.f76037h = i12;
        this.f76033d = null;
    }

    public a(Context context, int i10, RemoteViews remoteViews, ComponentName componentName) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i10, remoteViews, componentName);
    }
}