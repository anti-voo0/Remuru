package androidx.work.impl;

import androidx.annotation.c1;

/* JADX INFO: compiled from: Scheduler.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public interface v {

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public static final int f65852e1 = 50;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public static final int f65853f1 = 200;

    boolean a();

    void b(@androidx.annotation.o0 String workSpecId);

    void c(@androidx.annotation.o0 androidx.work.impl.model.x... workSpecs);
}