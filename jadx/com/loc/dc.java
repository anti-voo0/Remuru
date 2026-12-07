package com.loc;

import android.os.SystemClock;
import com.loc.db;
import java.util.List;

/* JADX INFO: compiled from: FpsCollector.java */
/* JADX INFO: loaded from: classes5.dex */
public final class dc {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dc f91970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Object f91971h = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f91974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private eh f91975d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private eh f91977f = new eh();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private db f91972a = new db();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private dd f91973b = new dd();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private cy f91976e = new cy();

    /* JADX INFO: compiled from: FpsCollector.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public eh f91978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<ei> f91979b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f91980c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f91981d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f91982e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f91983f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public byte f91984g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f91985h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public List<eb> f91986i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f91987j;
    }

    private dc() {
    }

    public static dc a() {
        if (f91970g == null) {
            synchronized (f91971h) {
                try {
                    if (f91970g == null) {
                        f91970g = new dc();
                    }
                } finally {
                }
            }
        }
        return f91970g;
    }

    public final de a(a aVar) {
        de deVar = null;
        if (aVar == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        eh ehVar = this.f91975d;
        if (ehVar != null && aVar.f91978a.a(ehVar) < 10.0d) {
            return null;
        }
        db.a aVarA = this.f91972a.a(aVar.f91978a, aVar.f91987j, aVar.f91984g, aVar.f91985h, aVar.f91986i);
        List<ei> listA = this.f91973b.a(aVar.f91978a, aVar.f91979b, aVar.f91982e, aVar.f91981d, jCurrentTimeMillis);
        if (aVarA != null || listA != null) {
            dz.a(this.f91977f, aVar.f91978a, aVar.f91983f, jCurrentTimeMillis);
            deVar = new de(0, this.f91976e.a(this.f91977f, aVarA, aVar.f91980c, listA));
        }
        this.f91975d = aVar.f91978a;
        this.f91974c = jElapsedRealtime;
        return deVar;
    }
}