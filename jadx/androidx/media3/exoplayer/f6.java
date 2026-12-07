package androidx.media3.exoplayer;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Looper;
import androidx.media3.common.util.g;
import androidx.media3.exoplayer.f6;

/* JADX INFO: compiled from: StreamVolumeManager.java */
/* JADX INFO: loaded from: classes3.dex */
final class f6 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f51891g = "StreamVolumeManager";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f51892h = "android.media.VOLUME_CHANGED_ACTION";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f51893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f51894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.common.util.g<c> f51895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AudioManager f51896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private d f51897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f51898f;

    /* JADX INFO: compiled from: StreamVolumeManager.java */
    public interface b {
        void G(int i10);

        void J(int i10, boolean z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: StreamVolumeManager.java */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f51899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f51900b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f51901c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f51902d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f51903e;

        public c(int i10, int i11, boolean z10, int i12, int i13) {
            this.f51899a = i10;
            this.f51900b = i11;
            this.f51901c = z10;
            this.f51902d = i12;
            this.f51903e = i13;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: StreamVolumeManager.java */
    final class d extends BroadcastReceiver {
        private d() {
        }

        public static /* synthetic */ void a(d dVar) {
            if (f6.this.f51897e == null) {
                return;
            }
            f6.this.f51895c.g(f6.this.s(((c) f6.this.f51895c.d()).f51899a));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            f6.this.f51895c.e(new Runnable() { // from class: androidx.media3.exoplayer.g6
                @Override // java.lang.Runnable
                public final void run() {
                    f6.d.a(this.f51973a);
                }
            });
        }
    }

    public f6(Context context, b bVar, final int i10, Looper looper, Looper looper2, androidx.media3.common.util.k kVar) {
        this.f51893a = context.getApplicationContext();
        this.f51894b = bVar;
        androidx.media3.common.util.g<c> gVar = new androidx.media3.common.util.g<>(new c(i10, 0, false, 0, 0), looper, looper2, kVar, new g.a() { // from class: androidx.media3.exoplayer.r5
            @Override // androidx.media3.common.util.g.a
            public final void a(Object obj, Object obj2) {
                this.f52814a.y((f6.c) obj, (f6.c) obj2);
            }
        });
        this.f51895c = gVar;
        gVar.e(new Runnable() { // from class: androidx.media3.exoplayer.w5
            @Override // java.lang.Runnable
            public final void run() {
                f6.m(this.f55047a, i10);
            }
        });
    }

    public static /* synthetic */ c a(f6 f6Var, boolean z10, c cVar) {
        f6Var.getClass();
        return new c(cVar.f51899a, cVar.f51901c == z10 ? cVar.f51900b : z10 ? 0 : f6Var.f51898f, z10, cVar.f51902d, cVar.f51903e);
    }

    public static /* synthetic */ c b(int i10, c cVar) {
        return new c(i10, cVar.f51900b, cVar.f51901c, cVar.f51902d, cVar.f51903e);
    }

    public static /* synthetic */ c c(c cVar) {
        return cVar;
    }

    public static /* synthetic */ c d(int i10, c cVar) {
        int i11 = cVar.f51899a;
        int i12 = cVar.f51902d;
        return new c(i11, (i10 < i12 || i10 > cVar.f51903e) ? cVar.f51900b : i10, i10 == 0, i12, cVar.f51903e);
    }

    public static /* synthetic */ c e(c cVar) {
        int i10 = cVar.f51899a;
        int i11 = cVar.f51900b;
        int i12 = cVar.f51902d;
        return new c(i10, i11 > i12 ? i11 - 1 : i12, i11 <= 1, i12, cVar.f51903e);
    }

    public static c f(f6 f6Var, int i10, c cVar) {
        f6Var.getClass();
        if (cVar.f51900b <= cVar.f51902d) {
            return cVar;
        }
        AudioManager audioManager = f6Var.f51896d;
        audioManager.getClass();
        audioManager.adjustStreamVolume(cVar.f51899a, -1, i10);
        return f6Var.s(cVar.f51899a);
    }

    public static c g(f6 f6Var, int i10, int i11, c cVar) {
        f6Var.getClass();
        if (i10 == cVar.f51900b || i10 < cVar.f51902d || i10 > cVar.f51903e) {
            return cVar;
        }
        AudioManager audioManager = f6Var.f51896d;
        audioManager.getClass();
        audioManager.setStreamVolume(cVar.f51899a, i10, i11);
        return f6Var.s(cVar.f51899a);
    }

    public static /* synthetic */ c h(f6 f6Var, int i10, c cVar) {
        f6Var.getClass();
        return cVar.f51899a == i10 ? cVar : f6Var.s(i10);
    }

    public static /* synthetic */ c i(f6 f6Var, c cVar) {
        d dVar = f6Var.f51897e;
        if (dVar != null) {
            try {
                f6Var.f51893a.unregisterReceiver(dVar);
            } catch (RuntimeException e10) {
                androidx.media3.common.util.c0.o("StreamVolumeManager", "Error unregistering stream volume receiver", e10);
            }
            f6Var.f51897e = null;
        }
        return cVar;
    }

    public static c j(f6 f6Var, boolean z10, int i10, c cVar) {
        f6Var.getClass();
        if (cVar.f51901c == z10) {
            return cVar;
        }
        f6Var.f51896d.getClass();
        f6Var.f51896d.adjustStreamVolume(cVar.f51899a, z10 ? -100 : 100, i10);
        return f6Var.s(cVar.f51899a);
    }

    public static c k(f6 f6Var, int i10, c cVar) {
        f6Var.getClass();
        if (cVar.f51900b >= cVar.f51903e) {
            return cVar;
        }
        AudioManager audioManager = f6Var.f51896d;
        audioManager.getClass();
        audioManager.adjustStreamVolume(cVar.f51899a, 1, i10);
        return f6Var.s(cVar.f51899a);
    }

    public static void m(f6 f6Var, int i10) {
        AudioManager audioManager = (AudioManager) f6Var.f51893a.getSystemService("audio");
        audioManager.getClass();
        f6Var.f51896d = audioManager;
        d dVar = new d();
        try {
            f6Var.f51893a.registerReceiver(dVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            f6Var.f51897e = dVar;
        } catch (RuntimeException e10) {
            androidx.media3.common.util.c0.o("StreamVolumeManager", "Error registering stream volume receiver", e10);
        }
        f6Var.f51895c.g(f6Var.s(i10));
    }

    public static /* synthetic */ c n(c cVar) {
        int i10 = cVar.f51899a;
        int i11 = cVar.f51900b;
        int i12 = cVar.f51903e;
        return new c(i10, i11 < i12 ? i11 + 1 : i12, false, cVar.f51902d, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c s(int i10) {
        this.f51896d.getClass();
        return new c(i10, androidx.media3.common.audio.m.f(this.f51896d, i10), this.f51896d.isStreamMute(i10), androidx.media3.common.audio.m.e(this.f51896d, i10), this.f51896d.getStreamMaxVolume(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(c cVar, c cVar2) {
        boolean z10 = cVar.f51901c;
        if (!z10 && cVar2.f51901c) {
            this.f51898f = cVar.f51900b;
        }
        int i10 = cVar.f51900b;
        int i11 = cVar2.f51900b;
        if (i10 != i11 || z10 != cVar2.f51901c) {
            this.f51894b.J(i11, cVar2.f51901c);
        }
        int i12 = cVar.f51899a;
        int i13 = cVar2.f51899a;
        if (i12 == i13 && cVar.f51902d == cVar2.f51902d && cVar.f51903e == cVar2.f51903e) {
            return;
        }
        this.f51894b.G(i13);
    }

    @SuppressLint({"WrongConstant"})
    public void A(final boolean z10, final int i10) {
        this.f51895c.h(new com.google.common.base.t() { // from class: androidx.media3.exoplayer.d6
            @Override // com.google.common.base.t
            public final Object apply(Object obj) {
                return f6.a(this.f51325a, z10, (f6.c) obj);
            }
        }, new com.google.common.base.t() { // from class: androidx.media3.exoplayer.e6
            @Override // com.google.common.base.t
            public final Object apply(Object obj) {
                return f6.j(this.f51847a, z10, i10, (f6.c) obj);
            }
        });
    }

    public void B(final int i10) {
        this.f51895c.h(new com.google.common.base.t() { // from class: androidx.media3.exoplayer.b6
            @Override // com.google.common.base.t
            public final Object apply(Object obj) {
                return f6.b(i10, (f6.c) obj);
            }
        }, new com.google.common.base.t() { // from class: androidx.media3.exoplayer.c6
            @Override // com.google.common.base.t
            public final Object apply(Object obj) {
                return f6.h(this.f51298a, i10, (f6.c) obj);
            }
        });
    }

    @SuppressLint({"WrongConstant"})
    public void C(final int i10, final int i11) {
        this.f51895c.h(new com.google.common.base.t() { // from class: androidx.media3.exoplayer.z5
            @Override // com.google.common.base.t
            public final Object apply(Object obj) {
                return f6.d(i10, (f6.c) obj);
            }
        }, new com.google.common.base.t() { // from class: androidx.media3.exoplayer.a6
            @Override // com.google.common.base.t
            public final Object apply(Object obj) {
                return f6.g(this.f50357a, i10, i11, (f6.c) obj);
            }
        });
    }

    @SuppressLint({"WrongConstant"})
    public void r(final int i10) {
        this.f51895c.h(new x5(), new com.google.common.base.t() { // from class: androidx.media3.exoplayer.y5
            @Override // com.google.common.base.t
            public final Object apply(Object obj) {
                return f6.f(this.f55062a, i10, (f6.c) obj);
            }
        });
    }

    public int t() {
        return ((c) this.f51895c.d()).f51903e;
    }

    public int u() {
        return ((c) this.f51895c.d()).f51902d;
    }

    public int v() {
        return ((c) this.f51895c.d()).f51900b;
    }

    @SuppressLint({"WrongConstant"})
    public void w(final int i10) {
        this.f51895c.h(new u5(), new com.google.common.base.t() { // from class: androidx.media3.exoplayer.v5
            @Override // com.google.common.base.t
            public final Object apply(Object obj) {
                return f6.k(this.f54595a, i10, (f6.c) obj);
            }
        });
    }

    public boolean x() {
        return ((c) this.f51895c.d()).f51901c;
    }

    public void z() {
        this.f51895c.h(new s5(), new com.google.common.base.t() { // from class: androidx.media3.exoplayer.t5
            @Override // com.google.common.base.t
            public final Object apply(Object obj) {
                f6.c cVar = (f6.c) obj;
                f6.i(this.f53867a, cVar);
                return cVar;
            }
        });
    }
}