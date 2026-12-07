package androidx.window.layout.adapter.sidecar;

import android.os.IBinder;
import androidx.annotation.b0;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class DistinctElementSidecarCallback implements SidecarInterface.SidecarCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f64743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @b0("mLock")
    private SidecarDeviceState f64744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @b0("mLock")
    private final Map<IBinder, SidecarWindowLayoutInfo> f64745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f64746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SidecarInterface.SidecarCallback f64747e;

    DistinctElementSidecarCallback(f fVar, SidecarInterface.SidecarCallback sidecarCallback) {
        this.f64743a = new Object();
        this.f64745c = new WeakHashMap();
        this.f64746d = fVar;
        this.f64747e = sidecarCallback;
    }

    public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState) {
        if (sidecarDeviceState == null) {
            return;
        }
        synchronized (this.f64743a) {
            try {
                if (this.f64746d.e(this.f64744b, sidecarDeviceState)) {
                    return;
                }
                this.f64744b = sidecarDeviceState;
                this.f64747e.onDeviceStateChanged(sidecarDeviceState);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
        synchronized (this.f64743a) {
            try {
                if (this.f64746d.h(this.f64745c.get(iBinder), sidecarWindowLayoutInfo)) {
                    return;
                }
                this.f64745c.put(iBinder, sidecarWindowLayoutInfo);
                this.f64747e.onWindowLayoutChanged(iBinder, sidecarWindowLayoutInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @m1
    public DistinctElementSidecarCallback(SidecarInterface.SidecarCallback sidecarCallback) {
        this.f64743a = new Object();
        this.f64745c = new WeakHashMap();
        this.f64746d = new f();
        this.f64747e = sidecarCallback;
    }
}