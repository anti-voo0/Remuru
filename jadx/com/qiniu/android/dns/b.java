package com.qiniu.android.dns;

/* JADX INFO: compiled from: Domain.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f93570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f93571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f93572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f93573d;

    public b(String str, boolean z10, boolean z11) {
        this(str, z10, z11, 0);
    }

    public b(String str, boolean z10, boolean z11, int i10) {
        this.f93570a = str;
        this.f93571b = z10;
        this.f93573d = z11;
        this.f93572c = i10;
    }

    public b(String str, boolean z10) {
        this(str, z10, false, 0);
    }

    public b(String str) {
        this(str, false, false, 0);
    }
}