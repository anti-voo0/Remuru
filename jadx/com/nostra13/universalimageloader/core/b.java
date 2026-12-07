package com.nostra13.universalimageloader.core;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: DisplayBitmapTask.java */
/* JADX INFO: loaded from: classes5.dex */
final class b implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f93139i = "Display image in ImageAware (loaded from %1$s) [%2$s]";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f93140j = "ImageAware is reused for another image. Task is cancelled. [%s]";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f93141k = "ImageAware was collected by GC. Task is cancelled. [%s]";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f93142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f93143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.nostra13.universalimageloader.core.imageaware.a f93144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f93145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.nostra13.universalimageloader.core.display.a f93146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e8.a f93147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f f93148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.nostra13.universalimageloader.core.assist.f f93149h;

    public b(Bitmap bitmap, g gVar, f fVar, com.nostra13.universalimageloader.core.assist.f fVar2) {
        this.f93142a = bitmap;
        this.f93143b = gVar.f93316a;
        this.f93144c = gVar.f93318c;
        this.f93145d = gVar.f93317b;
        this.f93146e = gVar.f93320e.w();
        this.f93147f = gVar.f93321f;
        this.f93148g = fVar;
        this.f93149h = fVar2;
    }

    private boolean a() {
        return !this.f93145d.equals(this.f93148g.h(this.f93144c));
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f93144c.e()) {
            com.nostra13.universalimageloader.utils.d.a("ImageAware was collected by GC. Task is cancelled. [%s]", this.f93145d);
            e8.a aVar = this.f93147f;
            this.f93144c.c();
            aVar.getClass();
            return;
        }
        if (a()) {
            com.nostra13.universalimageloader.utils.d.a("ImageAware is reused for another image. Task is cancelled. [%s]", this.f93145d);
            e8.a aVar2 = this.f93147f;
            this.f93144c.c();
            aVar2.getClass();
            return;
        }
        com.nostra13.universalimageloader.utils.d.a("Display image in ImageAware (loaded from %1$s) [%2$s]", this.f93149h, this.f93145d);
        this.f93146e.a(this.f93142a, this.f93144c, this.f93149h);
        this.f93148g.d(this.f93144c);
        this.f93147f.c(this.f93143b, this.f93144c.c(), this.f93142a);
    }
}