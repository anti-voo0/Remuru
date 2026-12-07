package org.greenrobot.eventbus.meta;

import org.greenrobot.eventbus.EventBusException;
import org.greenrobot.eventbus.ThreadMode;
import org.greenrobot.eventbus.n;

/* JADX INFO: compiled from: AbstractSubscriberInfo.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f116483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<? extends c> f116484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f116485c;

    protected a(Class cls, Class<? extends c> cls2, boolean z10) {
        this.f116483a = cls;
        this.f116484b = cls2;
        this.f116485c = z10;
    }

    @Override // org.greenrobot.eventbus.meta.c
    public Class b() {
        return this.f116483a;
    }

    @Override // org.greenrobot.eventbus.meta.c
    public boolean c() {
        return this.f116485c;
    }

    @Override // org.greenrobot.eventbus.meta.c
    public c d() {
        Class<? extends c> cls = this.f116484b;
        if (cls == null) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        }
    }

    protected n e(String str, Class<?> cls) {
        return g(str, cls, ThreadMode.POSTING, 0, false);
    }

    protected n f(String str, Class<?> cls, ThreadMode threadMode) {
        return g(str, cls, threadMode, 0, false);
    }

    protected n g(String str, Class<?> cls, ThreadMode threadMode, int i10, boolean z10) {
        try {
            return new n(this.f116483a.getDeclaredMethod(str, cls), cls, threadMode, i10, z10);
        } catch (NoSuchMethodException e10) {
            throw new EventBusException("Could not find subscriber method in " + this.f116483a + ". Maybe a missing ProGuard rule?", e10);
        }
    }
}