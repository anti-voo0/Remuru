package c9;

import dagger.internal.w;
import dagger.internal.x;

/* JADX INFO: compiled from: DispatcherModule_ProvidesDefaultDispatcherProviderFactory.java */
/* JADX INFO: loaded from: classes6.dex */
@dagger.internal.e
@x
@w
public final class j implements dagger.internal.h<k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f68581a;

    private j(h module) {
        this.f68581a = module;
    }

    public static j a(h module) {
        return new j(module);
    }

    public static k c(h instance) {
        instance.getClass();
        return new g();
    }

    public k b() {
        return c(this.f68581a);
    }

    @Override // wb.c, sb.c
    public Object get() {
        return c(this.f68581a);
    }
}