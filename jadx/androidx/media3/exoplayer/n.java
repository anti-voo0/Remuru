package androidx.media3.exoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
import android.media.MediaRouter2$RouteCallback;
import android.media.RouteDiscoveryPreference;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.util.g;
import androidx.media3.exoplayer.h6;
import androidx.media3.exoplayer.n;
import com.google.common.collect.k6;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DefaultSuitableOutputChecker.java */
/* JADX INFO: loaded from: classes3.dex */
final class n implements h6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h6 f52363a;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultSuitableOutputChecker.java */
    static final class b implements h6 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        private AudioManager f52364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AudioDeviceCallback f52365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.media3.common.util.g<Boolean> f52366c;

        /* JADX INFO: compiled from: DefaultSuitableOutputChecker.java */
        class a extends AudioDeviceCallback {
            a() {
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                b.this.f52366c.g(Boolean.valueOf(b.this.i()));
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                b.this.f52366c.g(Boolean.valueOf(b.this.i()));
            }
        }

        private b() {
        }

        public static void d(b bVar, Context context) {
            AudioManager audioManager;
            bVar.f52366c.getClass();
            if (androidx.media3.common.util.r1.z1(context) && (audioManager = (AudioManager) context.getSystemService("audio")) != null) {
                bVar.f52364a = audioManager;
                a aVar = bVar.new a();
                bVar.f52365b = aVar;
                Looper looperMyLooper = Looper.myLooper();
                looperMyLooper.getClass();
                audioManager.registerAudioDeviceCallback(aVar, new Handler(looperMyLooper));
                bVar.f52366c.g(Boolean.valueOf(bVar.i()));
            }
        }

        public static void f(b bVar) {
            AudioManager audioManager = bVar.f52364a;
            if (audioManager != null) {
                AudioDeviceCallback audioDeviceCallback = bVar.f52365b;
                audioDeviceCallback.getClass();
                audioManager.unregisterAudioDeviceCallback(audioDeviceCallback);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean i() {
            AudioManager audioManager = this.f52364a;
            audioManager.getClass();
            for (AudioDeviceInfo audioDeviceInfo : audioManager.getDevices(2)) {
                if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 5 || audioDeviceInfo.getType() == 6 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                    return true;
                }
                int i10 = Build.VERSION.SDK_INT;
                if (audioDeviceInfo.getType() == 22) {
                    return true;
                }
                if (i10 >= 28 && audioDeviceInfo.getType() == 23) {
                    return true;
                }
                if (i10 >= 31 && (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 27)) {
                    return true;
                }
                if (i10 >= 33 && audioDeviceInfo.getType() == 30) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.exoplayer.h6
        public boolean a() {
            androidx.media3.common.util.g<Boolean> gVar = this.f52366c;
            if (gVar == null) {
                return true;
            }
            return ((Boolean) gVar.d()).booleanValue();
        }

        @Override // androidx.media3.exoplayer.h6
        public void b(final h6.a aVar, final Context context, Looper looper, Looper looper2, androidx.media3.common.util.k kVar) {
            androidx.media3.common.util.g<Boolean> gVar = new androidx.media3.common.util.g<>(Boolean.TRUE, looper2, looper, kVar, new g.a() { // from class: androidx.media3.exoplayer.p
                @Override // androidx.media3.common.util.g.a
                public final void a(Object obj, Object obj2) {
                    aVar.a(((Boolean) obj2).booleanValue());
                }
            });
            this.f52366c = gVar;
            gVar.e(new Runnable() { // from class: androidx.media3.exoplayer.q
                @Override // java.lang.Runnable
                public final void run() {
                    n.b.d(this.f52703a, context);
                }
            });
        }

        @Override // androidx.media3.exoplayer.h6
        public void e() {
            androidx.media3.common.util.g<Boolean> gVar = this.f52366c;
            gVar.getClass();
            gVar.e(new Runnable() { // from class: androidx.media3.exoplayer.o
                @Override // java.lang.Runnable
                public final void run() {
                    n.b.f(this.f52399a);
                }
            });
        }

        b(a aVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultSuitableOutputChecker.java */
    @androidx.annotation.x0(35)
    static final class c implements h6 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final RouteDiscoveryPreference f52368e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MediaRouter2 f52369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private MediaRouter2$RouteCallback f52370b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private MediaRouter2$ControllerCallback f52371c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private androidx.media3.common.util.g<Boolean> f52372d;

        /* JADX INFO: compiled from: DefaultSuitableOutputChecker.java */
        class a extends MediaRouter2$RouteCallback {
            a() {
            }
        }

        /* JADX INFO: compiled from: DefaultSuitableOutputChecker.java */
        class b extends MediaRouter2$ControllerCallback {
            b() {
            }

            public void onControllerUpdated(MediaRouter2.RoutingController routingController) {
                c.this.f52372d.g(Boolean.valueOf(c.k(c.this.f52369a)));
            }
        }

        static {
            z.a();
            f52368e = y.a(k6.I(), false).build();
        }

        private c() {
        }

        public static void c(c cVar) {
            MediaRouter2 mediaRouter2 = cVar.f52369a;
            mediaRouter2.getClass();
            MediaRouter2 mediaRouter2A = c0.a(mediaRouter2);
            MediaRouter2$ControllerCallback mediaRouter2$ControllerCallback = cVar.f52371c;
            mediaRouter2$ControllerCallback.getClass();
            mediaRouter2A.unregisterControllerCallback(u.a(mediaRouter2$ControllerCallback));
            cVar.f52371c = null;
            MediaRouter2 mediaRouter22 = cVar.f52369a;
            MediaRouter2$RouteCallback mediaRouter2$RouteCallback = cVar.f52370b;
            mediaRouter2$RouteCallback.getClass();
            mediaRouter22.unregisterRouteCallback(w.a(mediaRouter2$RouteCallback));
        }

        public static void f(c cVar, Context context) {
            cVar.f52372d.getClass();
            cVar.f52369a = MediaRouter2.getInstance(context);
            cVar.f52370b = cVar.new a();
            final androidx.media3.common.util.g<Boolean> gVar = cVar.f52372d;
            Objects.requireNonNull(gVar);
            Executor executor = new Executor() { // from class: androidx.media3.exoplayer.j0
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    gVar.e(runnable);
                }
            };
            cVar.f52369a.registerRouteCallback(executor, cVar.f52370b, f52368e);
            b bVar = cVar.new b();
            cVar.f52371c = bVar;
            cVar.f52369a.registerControllerCallback(executor, bVar);
            cVar.f52372d.g(Boolean.valueOf(k(cVar.f52369a)));
        }

        private static boolean j(MediaRoute2Info mediaRoute2Info, int i10, boolean z10) {
            int suitabilityStatus = mediaRoute2Info.getSuitabilityStatus();
            return suitabilityStatus == 1 ? (i10 == 1 || i10 == 2) && z10 : suitabilityStatus == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean k(MediaRouter2 mediaRouter2) {
            mediaRouter2.getClass();
            int transferReason = c0.a(mediaRouter2).getSystemController().getRoutingSessionInfo().getTransferReason();
            boolean zWasTransferInitiatedBySelf = mediaRouter2.getSystemController().wasTransferInitiatedBySelf();
            Iterator it = mediaRouter2.getSystemController().getSelectedRoutes().iterator();
            while (it.hasNext()) {
                if (j(i0.a(it.next()), transferReason, zWasTransferInitiatedBySelf)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.exoplayer.h6
        public boolean a() {
            androidx.media3.common.util.g<Boolean> gVar = this.f52372d;
            if (gVar == null) {
                return true;
            }
            return ((Boolean) gVar.d()).booleanValue();
        }

        @Override // androidx.media3.exoplayer.h6
        @SuppressLint({"ThreadSafe"})
        public void b(final h6.a aVar, final Context context, Looper looper, Looper looper2, androidx.media3.common.util.k kVar) {
            androidx.media3.common.util.g<Boolean> gVar = new androidx.media3.common.util.g<>(Boolean.TRUE, looper2, looper, kVar, new g.a() { // from class: androidx.media3.exoplayer.l0
                @Override // androidx.media3.common.util.g.a
                public final void a(Object obj, Object obj2) {
                    aVar.a(((Boolean) obj2).booleanValue());
                }
            });
            this.f52372d = gVar;
            gVar.e(new Runnable() { // from class: androidx.media3.exoplayer.m0
                @Override // java.lang.Runnable
                public final void run() {
                    n.c.f(this.f52157a, context);
                }
            });
        }

        @Override // androidx.media3.exoplayer.h6
        public void e() {
            androidx.media3.common.util.g<Boolean> gVar = this.f52372d;
            gVar.getClass();
            gVar.e(new Runnable() { // from class: androidx.media3.exoplayer.k0
                @Override // java.lang.Runnable
                public final void run() {
                    n.c.c(this.f52101a);
                }
            });
        }

        c(a aVar) {
        }
    }

    public n() {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f52363a = new c();
        } else {
            this.f52363a = new b();
        }
    }

    @Override // androidx.media3.exoplayer.h6
    public boolean a() {
        return this.f52363a.a();
    }

    @Override // androidx.media3.exoplayer.h6
    public void b(h6.a aVar, Context context, Looper looper, Looper looper2, androidx.media3.common.util.k kVar) {
        this.f52363a.b(aVar, context, looper, looper2, kVar);
    }

    @Override // androidx.media3.exoplayer.h6
    public void e() {
        this.f52363a.e();
    }
}