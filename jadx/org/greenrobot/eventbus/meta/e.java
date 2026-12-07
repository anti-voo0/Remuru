package org.greenrobot.eventbus.meta;

import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: SubscriberMethodInfo.java */
/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f116487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadMode f116488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Class<?> f116489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f116490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f116491e;

    public e(String str, Class<?> cls, ThreadMode threadMode, int i10, boolean z10) {
        this.f116487a = str;
        this.f116488b = threadMode;
        this.f116489c = cls;
        this.f116490d = i10;
        this.f116491e = z10;
    }

    public e(String str, Class<?> cls) {
        this(str, cls, ThreadMode.POSTING, 0, false);
    }

    public e(String str, Class<?> cls, ThreadMode threadMode) {
        this(str, cls, threadMode, 0, false);
    }
}