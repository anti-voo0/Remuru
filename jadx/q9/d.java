package q9;

import android.content.Context;
import android.os.Handler;
import org.apache.log4j.Logger;

/* JADX INFO: compiled from: ServerCollectorFactoryImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class d implements com.sand.server.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f118229c = com.sand.airdroidkid.common.configs.log.e.c.f("ServerCollectorFactoryImpl");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static long f118230d = 1200000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static long f118231e = 1200000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f118232f = 1800000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static long f118233g = f118232f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f118234h = f118232f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f118235i = 300000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.sand.server.c f118236a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.sand.server.c f118237b = new a();

    public synchronized void a() {
        throw new IllegalStateException("Not supported.");
    }

    public synchronized com.sand.server.c b(Context context, Handler handler) {
        return this.f118236a;
    }

    public synchronized void c() {
        throw new IllegalStateException("Not supported.");
    }

    public synchronized com.sand.server.c d(Context context, Handler handler) {
        return this.f118237b;
    }

    public com.sand.server.c e() {
        return this.f118237b;
    }

    public com.sand.server.c f() {
        return this.f118236a;
    }
}