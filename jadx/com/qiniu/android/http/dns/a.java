package com.qiniu.android.http.dns;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: BaseDns.java */
/* JADX INFO: loaded from: classes5.dex */
class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final ExecutorService f93699b = new ThreadPoolExecutor(0, 4, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f93700a = 10;

    a() {
    }
}