package dagger.android;

import dagger.internal.t;
import dagger.internal.w;

/* JADX INFO: compiled from: DaggerDialogFragment_MembersInjector.java */
/* JADX INFO: loaded from: classes7.dex */
@dagger.internal.e
@w
public final class i implements dagger.g<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<DispatchingAndroidInjector<Object>> f96457a;

    private i(t<DispatchingAndroidInjector<Object>> androidInjectorProvider) {
        this.f96457a = androidInjectorProvider;
    }

    public static dagger.g<h> b(t<DispatchingAndroidInjector<Object>> androidInjectorProvider) {
        return new i(androidInjectorProvider);
    }

    @dagger.internal.k("dagger.android.DaggerDialogFragment.androidInjector")
    public static void c(h instance, DispatchingAndroidInjector<Object> androidInjector) {
        instance.f96456a = androidInjector;
    }

    @Override // dagger.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(h instance) {
        instance.f96456a = this.f96457a.get();
    }
}