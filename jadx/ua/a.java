package ua;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.sand.control.network.d;
import org.apache.log4j.Logger;

/* JADX INFO: loaded from: classes7.dex */
public class a implements ua.b<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f119028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f119029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.sand.control.security.a f119030c = new com.sand.control.security.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f119026e = "https://test-server.airdroid.com/p20/casttv/CheckIdentifyCode";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f119027f = "https://biz-server.airdroid.com/p20/casttv/checkIdentifyCode";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Logger f119025d = Logger.getLogger(a.class.getSimpleName());

    /* JADX INFO: renamed from: ua.a$a, reason: collision with other inner class name */
    public static class C1321a extends com.sand.control.common.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f119031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f119032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f119033c;
    }

    public static class b extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f119034c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f119035d;
    }

    public a(Context context) {
        this.f119028a = context;
        this.f119029b = d.j(context);
    }

    @Override // ua.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b a() throws Exception {
        C1321a c1321a = new C1321a();
        c1321a.f119031a = Build.MANUFACTURER;
        c1321a.f119032b = Build.MODEL;
        c1321a.f119033c = "test";
        Logger logger = f119025d;
        logger.debug("request " + c1321a.toJson());
        String str = "https://test-server.airdroid.com/p20/casttv/CheckIdentifyCode/?q=" + this.f119030c.f(c1321a.toJson());
        com.codebutler.android_websockets.b.a("url ", str, logger);
        String strA = this.f119029b.a(str, a.class.getSimpleName());
        com.codebutler.android_websockets.b.a("res ", strA, logger);
        String strC = this.f119030c.c(strA);
        logger.debug("res ".concat(strC));
        try {
            return (b) com.sand.control.common.d.c().b(strC, b.class);
        } catch (Exception e10) {
            f119025d.error(Log.getStackTraceString(e10));
            return null;
        }
    }
}