package com.qiniu.android.utils;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: Wait.java */
/* JADX INFO: loaded from: classes5.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final CountDownLatch f94361a = new CountDownLatch(1);

    public void a() {
        while (this.f94361a.getCount() > 0) {
            try {
                this.f94361a.await();
                return;
            } catch (InterruptedException unused) {
            }
        }
    }

    public void b() {
        this.f94361a.countDown();
    }
}