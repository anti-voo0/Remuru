package ma;

import android.content.Context;
import com.sand.airdroidkid.common.servers.forward.data.g;
import com.sand.module.network.websocket.i;
import dagger.internal.h;
import dagger.internal.t;
import dagger.internal.w;
import dagger.internal.x;
import qd.m;

/* JADX INFO: compiled from: ForwardServiceModule_ProvideWebSocketClientFactory.java */
/* JADX INFO: loaded from: classes6.dex */
@dagger.internal.e
@x
@w
public final class e implements h<i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f112277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t<g> f112278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t<Context> f112279c;

    private e(b module, t<g> handlerProvider, t<Context> contextProvider) {
        this.f112277a = module;
        this.f112278b = handlerProvider;
        this.f112279c = contextProvider;
    }

    public static e a(b module, t<g> handlerProvider, t<Context> contextProvider) {
        return new e(module, handlerProvider, contextProvider);
    }

    @m
    public static i c(b instance, g handler, Context context) {
        return instance.d(handler, context);
    }

    @Override // wb.c, sb.c
    @m
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return this.f112277a.d(this.f112278b.get(), this.f112279c.get());
    }
}