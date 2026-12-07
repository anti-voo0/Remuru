package androidx.media3.exoplayer.drm;

import android.os.Build;
import androidx.media3.common.util.h1;
import java.util.UUID;

/* JADX INFO: compiled from: FrameworkCryptoConfig.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class y implements androidx.media3.decoder.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f51804d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f51805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f51806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public final boolean f51807c;

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    static {
        boolean z10;
        if ("Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            z10 = "AFTM".equals(str) || "AFTB".equals(str);
        }
        f51804d = z10;
    }

    public y(UUID uuid, byte[] bArr) {
        this(uuid, bArr, false);
    }

    @Deprecated
    public y(UUID uuid, byte[] bArr, boolean z10) {
        this.f51805a = uuid;
        this.f51806b = bArr;
        this.f51807c = z10;
    }
}