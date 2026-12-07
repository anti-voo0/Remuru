package com.bumptech.glide.request.target;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: NotificationTarget.java */
/* JADX INFO: loaded from: classes3.dex */
public class l extends e<Bitmap> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RemoteViews f76065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f76066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f76067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f76068g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Notification f76069h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f76070i;

    public l(Context context, int i10, RemoteViews remoteViews, Notification notification, int i11) {
        this(context, i10, remoteViews, notification, i11, null);
    }

    private void b(@q0 Bitmap bitmap) {
        this.f76065d.setImageViewBitmap(this.f76070i, bitmap);
        c();
    }

    private void c() {
        NotificationManager notificationManager = (NotificationManager) this.f76066e.getSystemService("notification");
        com.bumptech.glide.util.k.e(notificationManager, "Argument must not be null");
        notificationManager.notify(this.f76068g, this.f76067f, this.f76069h);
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

    public l(Context context, int i10, RemoteViews remoteViews, Notification notification, int i11, String str) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i10, remoteViews, notification, i11, str);
    }

    public l(Context context, int i10, int i11, int i12, RemoteViews remoteViews, Notification notification, int i13, String str) {
        super(i10, i11);
        com.bumptech.glide.util.k.e(context, "Context must not be null!");
        this.f76066e = context;
        com.bumptech.glide.util.k.e(notification, "Notification object can not be null!");
        this.f76069h = notification;
        com.bumptech.glide.util.k.e(remoteViews, "RemoteViews object can not be null!");
        this.f76065d = remoteViews;
        this.f76070i = i12;
        this.f76067f = i13;
        this.f76068g = str;
    }
}