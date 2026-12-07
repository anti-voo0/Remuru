package androidx.camera.core.impl.compat;

import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.os.Build;
import androidx.annotation.o0;
import androidx.annotation.x0;
import androidx.camera.camera2.internal.y4;
import androidx.camera.core.impl.k1;
import androidx.camera.core.j2;

/* JADX INFO: compiled from: EncoderProfilesProxyCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4470a = "EncoderProfilesProxyCompat";

    private a() {
    }

    @o0
    public static k1 a(@o0 CamcorderProfile camcorderProfile) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            j2.q("EncoderProfilesProxyCompat", "Should use from(EncoderProfiles) on API " + i10 + "instead. CamcorderProfile is deprecated on API 31.");
        }
        return d.a(camcorderProfile);
    }

    @o0
    @x0(31)
    public static k1 b(@o0 EncoderProfiles encoderProfiles) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            return c.a(encoderProfiles);
        }
        if (i10 >= 31) {
            return b.a(encoderProfiles);
        }
        throw new RuntimeException(y4.a("Unable to call from(EncoderProfiles) on API ", i10, ". Version 31 or higher required."));
    }
}