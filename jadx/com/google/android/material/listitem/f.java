package com.google.android.material.listitem;

import android.view.View;
import androidx.annotation.c1;
import androidx.annotation.o0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: SwipeableListItem.java */
/* JADX INFO: loaded from: classes4.dex */
public interface f {

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public static final int f79761m1 = 1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public static final int f79762n1 = 2;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public static final int f79763o1 = 3;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public static final int f79764q1 = 4;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public static final int f79765r1 = 5;

    /* JADX INFO: compiled from: SwipeableListItem.java */
    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: SwipeableListItem.java */
    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    void a(int i10);

    int d();

    void g(boolean z10);

    boolean m();

    <T extends View & e> void o(int i10, @o0 T t10, int i11);
}