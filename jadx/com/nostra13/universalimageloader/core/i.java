package com.nostra13.universalimageloader.core;

import android.graphics.Bitmap;
import android.os.Handler;

/* JADX INFO: compiled from: ProcessAndDisplayImageTask.java */
/* JADX INFO: loaded from: classes5.dex */
final class i implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f93358e = "PostProcess image before displaying [%s]";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f93359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bitmap f93360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f93361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f93362d;

    public i(f fVar, Bitmap bitmap, g gVar, Handler handler) {
        this.f93359a = fVar;
        this.f93360b = bitmap;
        this.f93361c = gVar;
        this.f93362d = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.nostra13.universalimageloader.utils.d.a("PostProcess image before displaying [%s]", this.f93361c.f93317b);
        h.t(new b(this.f93361c.f93320e.D().a(this.f93360b), this.f93361c, this.f93359a, com.nostra13.universalimageloader.core.assist.f.MEMORY_CACHE), this.f93361c.f93320e.J(), this.f93362d, this.f93359a);
    }
}