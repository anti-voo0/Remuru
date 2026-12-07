package s9;

import dagger.internal.e;
import dagger.internal.h;
import dagger.internal.t;
import dagger.internal.w;
import dagger.internal.x;

/* JADX INFO: compiled from: LocalServiceState_Factory.java */
/* JADX INFO: loaded from: classes6.dex */
@e
@x("javax.inject.Singleton")
@w
public final class b implements h<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<org.greenrobot.eventbus.c> f118550a;

    private b(t<org.greenrobot.eventbus.c> mBusProvider) {
        this.f118550a = mBusProvider;
    }

    public static b a(t<org.greenrobot.eventbus.c> mBusProvider) {
        return new b(mBusProvider);
    }

    public static a c() {
        return new a();
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        a aVar = new a();
        aVar.f118549k = this.f118550a.get();
        return aVar;
    }
}