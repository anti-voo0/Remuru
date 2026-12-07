package ma;

import android.content.Context;
import androidx.compose.runtime.internal.y0;
import com.sand.airdroidkid.common.CommonApp;
import com.sand.airdroidkid.common.base.k2;
import com.sand.airdroidkid.common.components.g2;
import com.sand.airdroidkid.common.d;
import com.sand.airdroidkid.common.servers.forward.data.g;
import com.sand.common.Network;
import com.sand.common.UrlBuilder;
import dagger.h;
import dagger.i;
import java.net.URI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.log4j.Logger;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ForwardServiceModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001c"}, d2 = {"Lma/b;", "", "Lcom/sand/airdroidkid/common/CommonApp;", "app", "<init>", "(Lcom/sand/airdroidkid/common/CommonApp;)V", "Lcom/sand/airdroidkid/common/servers/forward/data/g;", "handler", "Landroid/content/Context;", "context", "Lcom/sand/module/network/websocket/i;", "d", "(Lcom/sand/airdroidkid/common/servers/forward/data/g;Landroid/content/Context;)Lcom/sand/module/network/websocket/i;", "Lcom/sand/server/http/f;", "c", "(Landroid/content/Context;)Lcom/sand/server/http/f;", "factory", "Lcom/sand/airdroidkid/common/servers/forward/b;", "authorizer", "Lcom/sand/server/http/a;", "b", "(Landroid/content/Context;Lcom/sand/server/http/f;Lcom/sand/airdroidkid/common/servers/forward/b;)Lcom/sand/server/http/a;", "a", "Lcom/sand/airdroidkid/common/CommonApp;", "Lorg/apache/log4j/Logger;", "Lorg/apache/log4j/Logger;", "()Lorg/apache/log4j/Logger;", "logger", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
@h(subcomponents = {ma.a.class})
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f112266d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final CommonApp f112269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final Logger f112270b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    public static final String f112267e = "1";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    public static final String f112268f = "0";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    public static final a f112265c = new a();

    /* JADX INFO: compiled from: ForwardServiceModule.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lma/b$a;", "", "<init>", "()V", "", "HEARTBEAT_ENABLE", "Ljava/lang/String;", "HEARTBEAT_DISABLE", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public b(@l CommonApp app) {
        Intrinsics.p(app, "app");
        this.f112269a = app;
        this.f112270b = com.sand.airdroidkid.common.configs.log.e.c.f("ForwardServiceModule");
    }

    @l
    public final Logger a() {
        return this.f112270b;
    }

    @i
    @l
    public com.sand.server.http.a b(@l Context context, @l @wb.b("forward") com.sand.server.http.f factory, @l com.sand.airdroidkid.common.servers.forward.b authorizer) {
        Intrinsics.p(context, "context");
        Intrinsics.p(factory, "factory");
        Intrinsics.p(authorizer, "authorizer");
        com.sand.airdroidkid.common.servers.forward.stream.d dVar = new com.sand.airdroidkid.common.servers.forward.stream.d();
        dVar.v(context);
        dVar.S0(factory);
        dVar.v0(authorizer);
        return dVar;
    }

    @i
    @l
    @wb.b("forward")
    @wb.f
    public com.sand.server.http.f c(@l Context context) {
        Intrinsics.p(context, "context");
        return new com.sand.airdroidkids.servers.forward.data.processing.a(context);
    }

    @i
    @m
    public final com.sand.module.network.websocket.i d(@l g handler, @l Context context) {
        Intrinsics.p(handler, "handler");
        Intrinsics.p(context, "context");
        com.sand.airdroidkid.common.components.g gVar = com.sand.airdroidkid.common.components.g.m;
        UrlBuilder urlBuilder = new UrlBuilder(gVar.w().concat("/phone"));
        urlBuilder.add("id", gVar.x());
        urlBuilder.add("token", gVar.u());
        g2 g2Var = g2.m;
        urlBuilder.add("heartbeat", g2Var.Q() ? "1" : "0");
        String strBuild = urlBuilder.build();
        k2 k2Var = new k2(context);
        d.a aVar = com.sand.airdroidkid.common.d.a;
        String strMakeWsString = Network.makeWsString(strBuild, aVar.c(context).intValue(), k2Var.s(), aVar.a(context));
        if (g2Var.I()) {
            strMakeWsString = Network.enableDebug(strMakeWsString);
        }
        this.f112270b.info("dataforward url: " + strMakeWsString);
        URI uriCreate = URI.create(strMakeWsString);
        Intrinsics.o(uriCreate, "create(...)");
        return new com.sand.module.network.websocket.i(uriCreate, handler, context, (bb.a) null, (ya.c) null, (com.sand.module.network.websocket.f) null, (com.sand.module.network.websocket.b) null, 120, (DefaultConstructorMarker) null);
    }
}