package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.util.Size;
import android.view.Display;
import com.hivemq.client.mqtt.MqttProxyConfig;

/* JADX INFO: compiled from: DisplayInfoManager.java */
/* JADX INFO: loaded from: classes.dex */
public class v3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Size f3923e = new Size(1920, MqttProxyConfig.DEFAULT_SOCKS_PROXY_PORT);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Size f3924f = new Size(320, androidx.media3.extractor.ts.c0.A);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Size f3925g = new Size(640, g4.b.f96925h);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f3926h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile v3 f3927i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final DisplayManager f3928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Size f3929b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.workaround.k f3930c = new androidx.camera.camera2.internal.compat.workaround.k();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.workaround.d f3931d = new androidx.camera.camera2.internal.compat.workaround.d();

    private v3(@androidx.annotation.o0 Context context) {
        this.f3928a = (DisplayManager) context.getSystemService("display");
    }

    private Size a() {
        Size sizeB = b();
        int height = sizeB.getHeight() * sizeB.getWidth();
        Size size = f3923e;
        if (height > size.getHeight() * size.getWidth()) {
            sizeB = size;
        }
        return this.f3930c.a(sizeB);
    }

    @androidx.annotation.o0
    private Size b() {
        Point point = new Point();
        d(false).getRealSize(point);
        Size size = new Size(point.x, point.y);
        if (androidx.camera.core.internal.utils.c.f(size, f3924f) && (size = this.f3931d.a()) == null) {
            size = f3925g;
        }
        return size.getHeight() > size.getWidth() ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    @androidx.annotation.o0
    public static v3 c(@androidx.annotation.o0 Context context) {
        if (f3927i == null) {
            synchronized (f3926h) {
                try {
                    if (f3927i == null) {
                        f3927i = new v3(context);
                    }
                } finally {
                }
            }
        }
        return f3927i;
    }

    @androidx.annotation.q0
    private Display e(@androidx.annotation.o0 Display[] displayArr, boolean z10) {
        Display display = null;
        int i10 = -1;
        for (Display display2 : displayArr) {
            if (!z10 || display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i11 = point.x;
                int i12 = point.y;
                if (i11 * i12 > i10) {
                    display = display2;
                    i10 = i11 * i12;
                }
            }
        }
        return display;
    }

    @androidx.annotation.m1
    static void h() {
        f3927i = null;
    }

    @androidx.annotation.o0
    public Display d(boolean z10) {
        Display[] displays = this.f3928a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display displayE = e(displays, z10);
        if (displayE == null && z10) {
            displayE = e(displays, false);
        }
        if (displayE != null) {
            return displayE;
        }
        throw new IllegalArgumentException("No display can be found from the input display manager!");
    }

    @androidx.annotation.o0
    Size f() {
        if (this.f3929b != null) {
            return this.f3929b;
        }
        this.f3929b = a();
        return this.f3929b;
    }

    void g() {
        this.f3929b = a();
    }
}