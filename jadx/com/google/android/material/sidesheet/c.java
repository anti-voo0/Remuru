package com.google.android.material.sidesheet;

import androidx.annotation.c1;
import com.google.android.material.sidesheet.d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: Sheet.java */
/* JADX INFO: loaded from: classes4.dex */
interface c<C extends d> extends com.google.android.material.motion.b {

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public static final int f80748s1 = 1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public static final int f80749t1 = 2;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public static final int f80750u1 = 3;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public static final int f80751v1 = 5;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public static final int f80752w1 = 0;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public static final int f80753x1 = 1;

    /* JADX INFO: compiled from: Sheet.java */
    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: Sheet.java */
    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Sheet.java */
    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0843c {
    }

    void a(C c10);

    void f(C c10);

    int getState();

    void h(int i10);
}