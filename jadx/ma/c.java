package ma;

import android.content.Context;
import dagger.internal.h;
import dagger.internal.t;
import dagger.internal.w;
import dagger.internal.x;

/* JADX INFO: compiled from: ForwardServiceModule_ProvideAcceptorFactory.java */
/* JADX INFO: loaded from: classes6.dex */
@dagger.internal.e
@x
@w({"javax.inject.Named"})
public final class c implements h<com.sand.server.http.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f112271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t<Context> f112272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t<com.sand.server.http.f> f112273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t<com.sand.airdroidkid.common.servers.forward.b> f112274d;

    private c(b module, t<Context> contextProvider, t<com.sand.server.http.f> factoryProvider, t<com.sand.airdroidkid.common.servers.forward.b> authorizerProvider) {
        this.f112271a = module;
        this.f112272b = contextProvider;
        this.f112273c = factoryProvider;
        this.f112274d = authorizerProvider;
    }

    public static c a(b module, t<Context> contextProvider, t<com.sand.server.http.f> factoryProvider, t<com.sand.airdroidkid.common.servers.forward.b> authorizerProvider) {
        return new c(module, contextProvider, factoryProvider, authorizerProvider);
    }

    public static com.sand.server.http.a c(b instance, Context context, com.sand.server.http.f factory, com.sand.airdroidkid.common.servers.forward.b authorizer) {
        return instance.b(context, factory, authorizer);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.sand.server.http.a get() {
        return this.f112271a.b(this.f112272b.get(), this.f112273c.get(), this.f112274d.get());
    }
}