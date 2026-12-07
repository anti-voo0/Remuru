package androidx.constraintlayout.motion.utils;

import android.view.View;

/* JADX INFO: compiled from: ViewState.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f40228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f40231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f40232e;

    public void a(View view) {
        this.f40229b = view.getLeft();
        this.f40230c = view.getTop();
        this.f40231d = view.getRight();
        this.f40232e = view.getBottom();
        this.f40228a = view.getRotation();
    }

    public int b() {
        return this.f40232e - this.f40230c;
    }

    public int c() {
        return this.f40231d - this.f40229b;
    }
}