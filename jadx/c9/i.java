package c9;

import dagger.internal.w;
import dagger.internal.x;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: DispatcherModule_ProvidesApplicationScopeFactory.java */
/* JADX INFO: loaded from: classes6.dex */
@dagger.internal.e
@x("javax.inject.Singleton")
@w({"com.sand.airdroidkid.common.di.ApplicationScope"})
public final class i implements dagger.internal.h<r0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f68580a;

    private i(h module) {
        this.f68580a = module;
    }

    public static i a(h module) {
        return new i(module);
    }

    public static r0 c(h instance) {
        return instance.a();
    }

    public r0 b() {
        return this.f68580a.a();
    }

    @Override // wb.c, sb.c
    public Object get() {
        return this.f68580a.a();
    }
}