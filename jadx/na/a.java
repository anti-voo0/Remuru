package na;

import android.app.Application;
import androidx.compose.runtime.internal.y0;
import com.sand.airdroidkid.common.base.h0;
import com.sand.airdroidkid.common.servers.http.customs.b;
import com.sand.airdroidkids.e1;
import com.sand.common.ServerCustom;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import q9.d;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ServerCustomIniter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R$\u0010\u001e\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lna/a;", "", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "g", "()V", "Lcom/sand/airdroidkid/common/configs/app/a;", "appConfig", "Lcom/sand/common/ServerCustom$LocalServerConfigQuery;", "localServerConfigQuery", "e", "(Lcom/sand/airdroidkid/common/configs/app/a;Lcom/sand/common/ServerCustom$LocalServerConfigQuery;)V", "f", "a", "Landroid/app/Application;", "b", "Lcom/sand/airdroidkid/common/configs/app/a;", "mAppConfig", "Lcom/sand/airdroidkid/common/base/h0;", "c", "Lcom/sand/airdroidkid/common/base/h0;", "mExternalStorage", "d", "Lcom/sand/common/ServerCustom$LocalServerConfigQuery;", "()Lcom/sand/common/ServerCustom$LocalServerConfigQuery;", "h", "(Lcom/sand/common/ServerCustom$LocalServerConfigQuery;)V", "mLocalServerConfigQuery", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f112306f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Application f112308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.sand.airdroidkid.common.configs.app.a f112309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final h0 f112310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private ServerCustom.LocalServerConfigQuery f112311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    public static final C1215a f112305e = new C1215a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private static final Object f112307g = new Object();

    /* JADX INFO: renamed from: na.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ServerCustomIniter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lna/a$a;", "", "<init>", "()V", "Landroid/app/Application;", "application", "", "a", "(Landroid/app/Application;)V", "Lcom/sand/common/ServerCustom$EventCenterEventPusher;", "b", "(Landroid/app/Application;)Lcom/sand/common/ServerCustom$EventCenterEventPusher;", "eventCenterEventPusherLock", "Ljava/lang/Object;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C1215a {
        private C1215a() {
        }

        @JvmStatic
        public final void a(@l Application application) {
            Intrinsics.p(application, "application");
            if (ServerCustom.sEventCenterEventPusher != null) {
                return;
            }
            synchronized (a.f112307g) {
                try {
                    if (ServerCustom.sEventCenterEventPusher == null) {
                        ServerCustom.sEventCenterEventPusher = new b(application.getApplicationContext());
                    }
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @JvmStatic
        @l
        public final ServerCustom.EventCenterEventPusher b(@l Application application) {
            Intrinsics.p(application, "application");
            a(application);
            ServerCustom.EventCenterEventPusher eventCenterEventPusher = ServerCustom.sEventCenterEventPusher;
            if (eventCenterEventPusher != null) {
                return eventCenterEventPusher;
            }
            throw new IllegalStateException("EventCenterEventPusher failed to initialize");
        }

        public C1215a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public a(@l Application application) {
        Intrinsics.p(application, "application");
        this.f112308a = application;
        this.f112310c = new h0(application);
    }

    @JvmStatic
    public static final void b(@l Application application) {
        f112305e.a(application);
    }

    @JvmStatic
    @l
    public static final ServerCustom.EventCenterEventPusher c(@l Application application) {
        return f112305e.b(application);
    }

    private final void g() {
        ServerCustom.sServerCollectorFactory = new d();
        ServerCustom.sLocalServerConfigQuery = this.f112311d;
        f112305e.a(this.f112308a);
        ServerCustom.sAppPropertiesQuery = new com.sand.airdroidkid.common.servers.http.customs.a();
    }

    @m
    public final ServerCustom.LocalServerConfigQuery d() {
        return this.f112311d;
    }

    public void e(@l com.sand.airdroidkid.common.configs.app.a appConfig, @l ServerCustom.LocalServerConfigQuery localServerConfigQuery) {
        Intrinsics.p(appConfig, "appConfig");
        Intrinsics.p(localServerConfigQuery, "localServerConfigQuery");
        this.f112309b = appConfig;
        this.f112311d = localServerConfigQuery;
        g();
        ServerCustom.SMS_SENDED_ACTION = "com.sand.airdroidkids.action.sms.message_sended";
        ServerCustom.ACTION_QR_SCAN_RESULT = "com.sand.airdroidkids.action.scan_result";
        ServerCustom.ACTION_QR_SCAN_AUTH = "com.sand.airdroidkids.action.auth";
        Application application = this.f112308a;
        ServerCustom.sContext = application;
        ServerCustom.IS_DEUBG = false;
        ServerCustom.APPLICATION_NAME = application.getString(e1.r.Cd);
        ServerCustom.PACKAGE_NAME = "com.sand.airdroidkids";
        ServerCustom.PATH_SCREEN_SHOT_EXEC = android.support.v4.media.d.a("/data/data/", "com.sand.airdroidkids", "/screenshot");
    }

    public final void f() {
        ServerCustom.ResString.df_today_template = e1.r.fa;
        ServerCustom.ResString.df_yesterday_template = e1.r.ga;
        ServerCustom.ResString.ws_contacts_coworkers = e1.r.Mq;
        ServerCustom.ResString.ws_contacts_family = e1.r.Nq;
        ServerCustom.ResString.ws_contacts_friends = e1.r.Pq;
        ServerCustom.ResString.ws_contacts_all = e1.r.Lq;
        ServerCustom.ResString.ws_contacts_favorites = e1.r.Oq;
        ServerCustom.ResString.ws_contacts_has_phone = e1.r.Qq;
        ServerCustom.ResString.ws_contacts_un_group = e1.r.Rq;
        ServerCustom.ResString.ps_screenshot_fname = e1.r.So;
    }

    public final void h(@m ServerCustom.LocalServerConfigQuery localServerConfigQuery) {
        this.f112311d = localServerConfigQuery;
    }
}