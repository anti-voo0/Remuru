package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.impl.q2;
import androidx.camera.core.j2;
import com.amap.api.services.core.AMapException;
import com.hivemq.client.mqtt.MqttProxyConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ExcludedSupportedSizesQuirk implements q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3356a = "ExcludedSupportedSizesQuirk";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f3357b = -1;

    @o0
    private List<Size> g(@o0 String str, int i10, @q0 Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && (i10 == 34 || i10 == 35 || cls != null)) {
            arrayList.add(new Size(720, 720));
            arrayList.add(new Size(400, 400));
        }
        return arrayList;
    }

    @o0
    private List<Size> h(@o0 String str, int i10) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i10 == 256) {
            arrayList.add(new Size(4160, 3120));
            arrayList.add(new Size(AMapException.L3, 3000));
        }
        return arrayList;
    }

    @o0
    private List<Size> i(@o0 String str, int i10) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i10 == 256) {
            arrayList.add(new Size(4160, 3120));
            arrayList.add(new Size(AMapException.L3, 3000));
        }
        return arrayList;
    }

    @o0
    private List<Size> j(@o0 String str, int i10) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i10 == 256) {
            arrayList.add(new Size(9280, 6944));
        }
        return arrayList;
    }

    @o0
    private List<Size> k(@o0 String str, int i10, @q0 Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0")) {
            if (i10 == 34 || cls != null) {
                arrayList.add(new Size(4128, 3096));
                arrayList.add(new Size(4128, 2322));
                arrayList.add(new Size(3088, 3088));
                arrayList.add(new Size(3264, 2448));
                arrayList.add(new Size(3264, 1836));
                arrayList.add(new Size(2048, 1536));
                arrayList.add(new Size(2048, 1152));
                arrayList.add(new Size(1920, MqttProxyConfig.DEFAULT_SOCKS_PROXY_PORT));
                return arrayList;
            }
            if (i10 == 35) {
                arrayList.add(new Size(2048, 1536));
                arrayList.add(new Size(2048, 1152));
                arrayList.add(new Size(1920, MqttProxyConfig.DEFAULT_SOCKS_PROXY_PORT));
                return arrayList;
            }
        } else if (str.equals("1") && (i10 == 34 || i10 == 35 || cls != null)) {
            arrayList.add(new Size(2576, 1932));
            arrayList.add(new Size(2560, 1440));
            arrayList.add(new Size(1920, 1920));
            arrayList.add(new Size(2048, 1536));
            arrayList.add(new Size(2048, 1152));
            arrayList.add(new Size(1920, MqttProxyConfig.DEFAULT_SOCKS_PROXY_PORT));
        }
        return arrayList;
    }

    @o0
    private List<Size> l(@o0 String str, int i10, @q0 Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0")) {
            if (i10 == 34 || cls != null) {
                arrayList.add(new Size(4128, 3096));
                arrayList.add(new Size(4128, 2322));
                arrayList.add(new Size(3088, 3088));
                arrayList.add(new Size(3264, 2448));
                arrayList.add(new Size(3264, 1836));
                arrayList.add(new Size(2048, 1536));
                arrayList.add(new Size(2048, 1152));
                arrayList.add(new Size(1920, MqttProxyConfig.DEFAULT_SOCKS_PROXY_PORT));
                return arrayList;
            }
            if (i10 == 35) {
                arrayList.add(new Size(4128, 2322));
                arrayList.add(new Size(3088, 3088));
                arrayList.add(new Size(3264, 2448));
                arrayList.add(new Size(3264, 1836));
                arrayList.add(new Size(2048, 1536));
                arrayList.add(new Size(2048, 1152));
                arrayList.add(new Size(1920, MqttProxyConfig.DEFAULT_SOCKS_PROXY_PORT));
                return arrayList;
            }
        } else if (str.equals("1") && (i10 == 34 || i10 == 35 || cls != null)) {
            arrayList.add(new Size(3264, 2448));
            arrayList.add(new Size(3264, 1836));
            arrayList.add(new Size(2448, 2448));
            arrayList.add(new Size(1920, 1920));
            arrayList.add(new Size(2048, 1536));
            arrayList.add(new Size(2048, 1152));
            arrayList.add(new Size(1920, MqttProxyConfig.DEFAULT_SOCKS_PROXY_PORT));
        }
        return arrayList;
    }

    private static boolean m() {
        return "HUAWEI".equalsIgnoreCase(Build.BRAND) && "HWANE".equalsIgnoreCase(Build.DEVICE);
    }

    private static boolean n() {
        return "OnePlus".equalsIgnoreCase(Build.BRAND) && "OnePlus6".equalsIgnoreCase(Build.DEVICE);
    }

    private static boolean o() {
        return "OnePlus".equalsIgnoreCase(Build.BRAND) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE);
    }

    private static boolean p() {
        return "REDMI".equalsIgnoreCase(Build.BRAND) && "joyeuse".equalsIgnoreCase(Build.DEVICE);
    }

    private static boolean q() {
        return "SAMSUNG".equalsIgnoreCase(Build.BRAND) && "J7XELTE".equalsIgnoreCase(Build.DEVICE) && Build.VERSION.SDK_INT >= 27;
    }

    private static boolean r() {
        return "SAMSUNG".equalsIgnoreCase(Build.BRAND) && "ON7XELTE".equalsIgnoreCase(Build.DEVICE) && Build.VERSION.SDK_INT >= 27;
    }

    static boolean s() {
        return n() || o() || m() || r() || q() || p();
    }

    @o0
    public List<Size> e(@o0 String str, int i10) {
        if (n()) {
            return h(str, i10);
        }
        if (o()) {
            return i(str, i10);
        }
        if (m()) {
            return g(str, i10, null);
        }
        if (r()) {
            return l(str, i10, null);
        }
        if (q()) {
            return k(str, i10, null);
        }
        if (p()) {
            return j(str, i10);
        }
        j2.q("ExcludedSupportedSizesQuirk", "Cannot retrieve list of supported sizes to exclude on this device.");
        return Collections.EMPTY_LIST;
    }

    @o0
    public List<Size> f(@o0 String str, @o0 Class<?> cls) {
        if (m()) {
            return g(str, -1, cls);
        }
        if (r()) {
            return l(str, -1, cls);
        }
        if (q()) {
            return k(str, -1, cls);
        }
        j2.q("ExcludedSupportedSizesQuirk", "Cannot retrieve list of supported sizes to exclude on this device.");
        return Collections.EMPTY_LIST;
    }
}