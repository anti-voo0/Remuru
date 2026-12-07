package c9;

import dagger.internal.t;
import dagger.internal.w;
import dagger.internal.x;

/* JADX INFO: compiled from: ConfigModule_ProvideBaseUrlsFactory.java */
/* JADX INFO: loaded from: classes6.dex */
@dagger.internal.e
@x
@w
public final class e implements dagger.internal.h<com.sand.airdroidkid.common.configs.urls.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f68575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t<com.sand.airdroidkid.common.configs.urls.c> f68576b;

    private e(c module, t<com.sand.airdroidkid.common.configs.urls.c> domainProvider) {
        this.f68575a = module;
        this.f68576b = domainProvider;
    }

    public static e a(c module, t<com.sand.airdroidkid.common.configs.urls.c> domainProvider) {
        return new e(module, domainProvider);
    }

    public static com.sand.airdroidkid.common.configs.urls.a c(c instance, com.sand.airdroidkid.common.configs.urls.c domainProvider) {
        return instance.b(domainProvider);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.sand.airdroidkid.common.configs.urls.a get() {
        return this.f68575a.b(this.f68576b.get());
    }
}