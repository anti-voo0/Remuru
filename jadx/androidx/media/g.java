package androidx.media;

import android.content.Context;
import android.media.session.MediaSessionManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.media.o;
import androidx.media.p;

/* JADX INFO: compiled from: MediaSessionManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f47338b = "MediaSessionManager";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final boolean f47339c = Log.isLoggable("MediaSessionManager", 3);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f47340d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile g f47341e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    a f47342a;

    /* JADX INFO: compiled from: MediaSessionManager.java */
    interface a {
        boolean a(c cVar);

        Context getContext();
    }

    /* JADX INFO: compiled from: MediaSessionManager.java */
    interface c {
        int a();

        int b();

        String getPackageName();
    }

    private g(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f47342a = new o(context);
        } else {
            this.f47342a = new h(context);
        }
    }

    @o0
    public static g b(@o0 Context context) {
        g gVar;
        g gVar2 = f47341e;
        if (gVar2 != null) {
            return gVar2;
        }
        synchronized (f47340d) {
            try {
                gVar = f47341e;
                if (gVar == null) {
                    f47341e = new g(context.getApplicationContext());
                    gVar = f47341e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    Context a() {
        return this.f47342a.getContext();
    }

    public boolean c(@o0 b bVar) {
        if (bVar != null) {
            return this.f47342a.a(bVar.f47344a);
        }
        throw new IllegalArgumentException("userInfo should not be null");
    }

    /* JADX INFO: compiled from: MediaSessionManager.java */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f47343b = "android.media.session.MediaController";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c f47344a;

        public b(@o0 String str, int i10, int i11) {
            if (Build.VERSION.SDK_INT >= 28) {
                this.f47344a = new o.a(str, i10, i11);
            } else {
                this.f47344a = new p.a(str, i10, i11);
            }
        }

        @o0
        public String a() {
            return this.f47344a.getPackageName();
        }

        public int b() {
            return this.f47344a.b();
        }

        public int c() {
            return this.f47344a.a();
        }

        public boolean equals(@q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f47344a.equals(((b) obj).f47344a);
            }
            return false;
        }

        public int hashCode() {
            return this.f47344a.hashCode();
        }

        @c1({c1.a.LIBRARY_GROUP})
        @x0(28)
        public b(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            this.f47344a = new o.a(remoteUserInfo);
        }
    }
}