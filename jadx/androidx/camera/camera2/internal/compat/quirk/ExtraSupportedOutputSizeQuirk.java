package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Size;
import androidx.annotation.o0;
import androidx.camera.core.impl.q2;
import com.hivemq.client.mqtt.MqttProxyConfig;

/* JADX INFO: loaded from: classes.dex */
public class ExtraSupportedOutputSizeQuirk implements q2 {
    @o0
    private Size[] g() {
        return new Size[]{new Size(1440, MqttProxyConfig.DEFAULT_SOCKS_PROXY_PORT), new Size(960, 720)};
    }

    private static boolean h() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL);
    }

    static boolean i() {
        return h();
    }

    @o0
    public Size[] e(int i10) {
        return (i10 == 34 && h()) ? g() : new Size[0];
    }

    @o0
    public <T> Size[] f(@o0 Class<T> cls) {
        return (StreamConfigurationMap.isOutputSupportedFor(cls) && h()) ? g() : new Size[0];
    }
}