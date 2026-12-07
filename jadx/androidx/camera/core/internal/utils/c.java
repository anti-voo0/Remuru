package androidx.camera.core.internal.utils;

import android.util.Size;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.media3.extractor.ts.c0;
import com.hivemq.client.mqtt.MqttProxyConfig;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: SizeUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Size f5070a = new Size(0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Size f5071b = new Size(320, c0.A);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Size f5072c = new Size(640, g4.b.f96925h);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Size f5073d = new Size(720, g4.b.f96925h);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Size f5074e = new Size(1280, 720);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Size f5075f = new Size(1920, MqttProxyConfig.DEFAULT_SOCKS_PROXY_PORT);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Size f5076g = new Size(1920, 1440);

    private c() {
    }

    @q0
    public static <T> T a(@o0 Size size, @o0 TreeMap<Size, T> treeMap) {
        Map.Entry<Size, T> entryCeilingEntry = treeMap.ceilingEntry(size);
        if (entryCeilingEntry != null) {
            return entryCeilingEntry.getValue();
        }
        Map.Entry<Size, T> entryFloorEntry = treeMap.floorEntry(size);
        if (entryFloorEntry != null) {
            return entryFloorEntry.getValue();
        }
        return null;
    }

    public static int b(int i10, int i11) {
        return i10 * i11;
    }

    public static int c(@o0 Size size) {
        return size.getHeight() * size.getWidth();
    }

    @q0
    public static Size d(@o0 List<Size> list) {
        if (list.isEmpty()) {
            return null;
        }
        return (Size) Collections.max(list, new androidx.camera.core.impl.utils.g(false));
    }

    public static boolean e(@o0 Size size, @o0 Size size2) {
        return size.getWidth() > size2.getWidth() || size.getHeight() > size2.getHeight();
    }

    public static boolean f(@o0 Size size, @o0 Size size2) {
        return c(size) < c(size2);
    }
}