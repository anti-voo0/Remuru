package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import androidx.annotation.o0;
import androidx.camera.core.impl.q2;
import com.hivemq.client.mqtt.MqttProxyConfig;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class SmallDisplaySizeQuirk implements q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3381a = "SmallDisplaySizeQuirk";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, Size> f3382b;

    static {
        HashMap map = new HashMap();
        f3382b = map;
        map.put("REDMI NOTE 8", new Size(MqttProxyConfig.DEFAULT_SOCKS_PROXY_PORT, 2340));
        map.put("REDMI NOTE 7", new Size(MqttProxyConfig.DEFAULT_SOCKS_PROXY_PORT, 2340));
        map.put("SM-A207M", new Size(720, 1560));
        map.put("REDMI NOTE 7S", new Size(MqttProxyConfig.DEFAULT_SOCKS_PROXY_PORT, 2340));
        map.put("SM-A127F", new Size(720, g4.b.f96924g));
        map.put("SM-A536E", new Size(MqttProxyConfig.DEFAULT_SOCKS_PROXY_PORT, 2400));
        map.put("220233L2I", new Size(720, g4.b.f96924g));
        map.put("V2149", new Size(720, g4.b.f96924g));
        map.put("VIVO 1920", new Size(MqttProxyConfig.DEFAULT_SOCKS_PROXY_PORT, 2340));
        map.put("CPH2223", new Size(MqttProxyConfig.DEFAULT_SOCKS_PROXY_PORT, 2400));
        map.put("V2029", new Size(720, g4.b.f96924g));
        map.put("CPH1901", new Size(720, 1520));
        map.put("REDMI Y3", new Size(720, 1520));
        map.put("SM-A045M", new Size(720, g4.b.f96924g));
        map.put("SM-A146U", new Size(MqttProxyConfig.DEFAULT_SOCKS_PROXY_PORT, 2408));
        map.put("CPH1909", new Size(720, 1520));
        map.put("NOKIA 4.2", new Size(720, 1520));
        map.put("SM-G960U1", new Size(1440, 2960));
        map.put("SM-A137F", new Size(MqttProxyConfig.DEFAULT_SOCKS_PROXY_PORT, 2408));
        map.put("VIVO 1816", new Size(720, 1520));
        map.put("INFINIX X6817", new Size(720, 1612));
        map.put("SM-A037F", new Size(720, g4.b.f96924g));
        map.put("NOKIA 2.4", new Size(720, g4.b.f96924g));
        map.put("SM-A125M", new Size(720, g4.b.f96924g));
        map.put("INFINIX X670", new Size(MqttProxyConfig.DEFAULT_SOCKS_PROXY_PORT, 2400));
    }

    static boolean f() {
        return f3382b.containsKey(Build.MODEL.toUpperCase(Locale.US));
    }

    @o0
    public Size e() {
        return f3382b.get(Build.MODEL.toUpperCase(Locale.US));
    }
}