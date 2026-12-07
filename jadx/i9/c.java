package i9;

import dagger.g;
import dagger.internal.e;
import dagger.internal.k;
import dagger.internal.t;
import dagger.internal.w;

/* JADX INFO: compiled from: PushEventReceiver_MembersInjector.java */
/* JADX INFO: loaded from: classes6.dex */
@e
@w
public final class c implements g<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<org.greenrobot.eventbus.c> f98563a;

    private c(t<org.greenrobot.eventbus.c> mBusProvider) {
        this.f98563a = mBusProvider;
    }

    public static g<a> b(t<org.greenrobot.eventbus.c> mBusProvider) {
        return new c(mBusProvider);
    }

    @k("com.sand.airdroidkid.common.push.analytics.PushEventReceiver.mBus")
    public static void c(a instance, org.greenrobot.eventbus.c mBus) {
        instance.f98561b = mBus;
    }

    @Override // dagger.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(a instance) {
        instance.f98561b = this.f98563a.get();
    }
}