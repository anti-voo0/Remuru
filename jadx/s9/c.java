package s9;

import dagger.g;
import dagger.internal.e;
import dagger.internal.k;
import dagger.internal.t;
import dagger.internal.w;
import qd.m;

/* JADX INFO: compiled from: LocalServiceState_MembersInjector.java */
/* JADX INFO: loaded from: classes6.dex */
@e
@w
public final class c implements g<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<org.greenrobot.eventbus.c> f118551a;

    private c(t<org.greenrobot.eventbus.c> mBusProvider) {
        this.f118551a = mBusProvider;
    }

    public static g<a> b(t<org.greenrobot.eventbus.c> mBusProvider) {
        return new c(mBusProvider);
    }

    @k("com.sand.airdroidkid.common.servers.managers.local.LocalServiceState.mBus")
    public static void c(a instance, @m org.greenrobot.eventbus.c mBus) {
        instance.f118549k = mBus;
    }

    @Override // dagger.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(a instance) {
        instance.f118549k = this.f118551a.get();
    }
}