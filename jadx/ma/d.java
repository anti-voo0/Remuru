package ma;

import android.content.Context;
import dagger.internal.h;
import dagger.internal.t;
import dagger.internal.w;
import dagger.internal.x;

/* JADX INFO: compiled from: ForwardServiceModule_ProvideHandlerFactoryFactory.java */
/* JADX INFO: loaded from: classes6.dex */
@dagger.internal.e
@x("javax.inject.Singleton")
@w({"javax.inject.Named"})
public final class d implements h<com.sand.server.http.f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f112275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t<Context> f112276b;

    private d(b module, t<Context> contextProvider) {
        this.f112275a = module;
        this.f112276b = contextProvider;
    }

    public static d a(b module, t<Context> contextProvider) {
        return new d(module, contextProvider);
    }

    public static com.sand.server.http.f c(b instance, Context context) {
        return instance.c(context);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.sand.server.http.f get() {
        return this.f112275a.c(this.f112276b.get());
    }
}