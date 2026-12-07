package dagger.android;

import dagger.android.d;
import dagger.internal.t;
import dagger.internal.w;
import dagger.internal.x;
import java.util.Map;

/* JADX INFO: compiled from: DispatchingAndroidInjector_Factory.java */
/* JADX INFO: loaded from: classes7.dex */
@dagger.internal.e
@x
@w
public final class l<T> implements dagger.internal.h<DispatchingAndroidInjector<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<Map<Class<?>, wb.c<d.b<?>>>> f96460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t<Map<String, wb.c<d.b<?>>>> f96461b;

    private l(t<Map<Class<?>, wb.c<d.b<?>>>> injectorFactoriesWithClassKeysProvider, t<Map<String, wb.c<d.b<?>>>> injectorFactoriesWithStringKeysProvider) {
        this.f96460a = injectorFactoriesWithClassKeysProvider;
        this.f96461b = injectorFactoriesWithStringKeysProvider;
    }

    public static <T> l<T> a(t<Map<Class<?>, wb.c<d.b<?>>>> injectorFactoriesWithClassKeysProvider, t<Map<String, wb.c<d.b<?>>>> injectorFactoriesWithStringKeysProvider) {
        return new l<>(injectorFactoriesWithClassKeysProvider, injectorFactoriesWithStringKeysProvider);
    }

    public static <T> DispatchingAndroidInjector<T> c(Map<Class<?>, wb.c<d.b<?>>> injectorFactoriesWithClassKeys, Map<String, wb.c<d.b<?>>> injectorFactoriesWithStringKeys) {
        return new DispatchingAndroidInjector<>(injectorFactoriesWithClassKeys, injectorFactoriesWithStringKeys);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DispatchingAndroidInjector<T> get() {
        return new DispatchingAndroidInjector<>(this.f96460a.get(), this.f96461b.get());
    }
}