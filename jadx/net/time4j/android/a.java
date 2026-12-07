package net.time4j.android;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import net.time4j.android.spi.AndroidResourceLoader;
import net.time4j.d0;
import net.time4j.format.e;
import net.time4j.l0;
import net.time4j.m0;
import net.time4j.n0;
import net.time4j.tz.k;
import net.time4j.tz.l;
import net.time4j.tz.p;
import net.time4j.w0;

/* JADX INFO: compiled from: ApplicationStarter.java */
/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f112572b = 2021;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f112573c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f112574d = 27;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f112571a = "v4.8-2021a";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f112575e = "TIME4A";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicBoolean f112576f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicBoolean f112577g = new AtomicBoolean(false);

    /* JADX INFO: compiled from: ApplicationStarter.java */
    private static class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            System.nanoTime();
            k kVarS = p.s(TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 1000);
            Locale locale = Locale.getDefault();
            try {
                d0 d0VarC = w0.c();
                kVarS = l.e0().G();
                kVarS.b();
                locale.toString();
                e eVar = e.FULL;
                net.time4j.format.expert.c.Q(eVar, eVar, locale, kVarS).b(d0VarC);
                System.nanoTime();
            } catch (Throwable th) {
                kVarS.b();
                Objects.toString(locale);
                throw new IllegalStateException(th);
            }
        }

        b(C1220a c1220a) {
        }
    }

    /* JADX INFO: compiled from: ApplicationStarter.java */
    private static class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            l.b.a();
            l.e0().G().b();
            intent.getStringExtra("time-zone");
        }

        c(C1220a c1220a) {
        }
    }

    private a() {
    }

    public static void a(Application application) {
        b(application, null);
    }

    public static void b(Context context, Runnable runnable) {
        System.nanoTime();
        d(context, null);
        e(context.getApplicationContext());
        Objects.toString(n0.E0(l0.x1(f112572b, 3, 27), m0.d1()).K0());
        if (runnable != null) {
            Executors.defaultThreadFactory().newThread(runnable).start();
        }
        System.nanoTime();
    }

    public static void c(Context context, boolean z10) {
        b(context, z10 ? new b() : null);
    }

    public static void d(Context context, net.time4j.android.b bVar) {
        if (f112576f.getAndSet(true)) {
            return;
        }
        System.setProperty("net.time4j.base.ResourceLoader", "net.time4j.android.spi.AndroidResourceLoader");
        ((AndroidResourceLoader) net.time4j.base.d.c()).j(context, bVar);
    }

    public static void e(Context context) {
        if (context == null || f112577g.getAndSet(true)) {
            return;
        }
        System.setProperty("net.time4j.allow.system.tz.override", "true");
        context.registerReceiver(new c(), new IntentFilter("android.intent.action.TIMEZONE_CHANGED"));
    }
}