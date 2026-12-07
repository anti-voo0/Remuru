package androidx.camera.camera2.internal;

import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.os.Build;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.internal.compat.quirk.InvalidVideoProfilesQuirk;
import androidx.camera.core.impl.k1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Camera2EncoderProfilesProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class s2 implements androidx.camera.core.impl.j1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f3839h = "Camera2EncoderProfilesProvider";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f3840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f3841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Integer, androidx.camera.core.impl.k1> f3843f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final androidx.camera.core.impl.t2 f3844g;

    /* JADX INFO: compiled from: Camera2EncoderProfilesProvider.java */
    @androidx.annotation.x0(31)
    static class a {
        private a() {
        }

        static EncoderProfiles a(String str, int i10) {
            return CamcorderProfile.getAll(str, i10);
        }
    }

    public s2(@androidx.annotation.o0 String str, @androidx.annotation.o0 androidx.camera.core.impl.t2 t2Var) {
        boolean z10;
        int i10;
        this.f3841d = str;
        try {
            i10 = Integer.parseInt(str);
            z10 = true;
        } catch (NumberFormatException unused) {
            androidx.camera.core.j2.q("Camera2EncoderProfilesProvider", "Camera id is not an integer: " + str + ", unable to create Camera2EncoderProfilesProvider");
            z10 = false;
            i10 = -1;
        }
        this.f3840c = z10;
        this.f3842e = i10;
        this.f3844g = t2Var;
    }

    @androidx.annotation.q0
    private androidx.camera.core.impl.k1 c(int i10) {
        CamcorderProfile camcorderProfile;
        try {
            camcorderProfile = CamcorderProfile.get(this.f3842e, i10);
        } catch (RuntimeException e10) {
            androidx.camera.core.j2.r("Camera2EncoderProfilesProvider", "Unable to get CamcorderProfile by quality: " + i10, e10);
            camcorderProfile = null;
        }
        if (camcorderProfile != null) {
            return androidx.camera.core.impl.compat.a.a(camcorderProfile);
        }
        return null;
    }

    @androidx.annotation.q0
    private androidx.camera.core.impl.k1 d() {
        Iterator<Integer> it = androidx.camera.core.impl.j1.f4546b.iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.k1 k1VarA = a(it.next().intValue());
            if (k1VarA != null) {
                return k1VarA;
            }
        }
        return null;
    }

    @androidx.annotation.q0
    private androidx.camera.core.impl.k1 e() {
        for (int size = androidx.camera.core.impl.j1.f4546b.size() - 1; size >= 0; size--) {
            androidx.camera.core.impl.k1 k1VarA = a(size);
            if (k1VarA != null) {
                return k1VarA;
            }
        }
        return null;
    }

    @androidx.annotation.q0
    private androidx.camera.core.impl.k1 f(int i10) {
        if (Build.VERSION.SDK_INT >= 31) {
            EncoderProfiles encoderProfilesA = a.a(this.f3841d, i10);
            if (encoderProfilesA == null) {
                return null;
            }
            if (androidx.camera.camera2.internal.compat.quirk.c.b(InvalidVideoProfilesQuirk.class) != null) {
                androidx.camera.core.j2.a("Camera2EncoderProfilesProvider", "EncoderProfiles contains invalid video profiles, use CamcorderProfile to create EncoderProfilesProxy.");
            } else {
                try {
                    return androidx.camera.core.impl.compat.a.b(encoderProfilesA);
                } catch (NullPointerException e10) {
                    androidx.camera.core.j2.r("Camera2EncoderProfilesProvider", "Failed to create EncoderProfilesProxy, EncoderProfiles might  contain invalid video profiles. Use CamcorderProfile instead.", e10);
                }
            }
        }
        return c(i10);
    }

    private boolean g(@androidx.annotation.o0 androidx.camera.core.impl.k1 k1Var) {
        CamcorderProfileResolutionQuirk camcorderProfileResolutionQuirk = (CamcorderProfileResolutionQuirk) this.f3844g.c(CamcorderProfileResolutionQuirk.class);
        if (camcorderProfileResolutionQuirk == null) {
            return true;
        }
        List<k1.c> listE = k1Var.e();
        if (listE.isEmpty()) {
            return true;
        }
        k1.c cVar = listE.get(0);
        return ((ArrayList) camcorderProfileResolutionQuirk.e()).contains(new Size(cVar.k(), cVar.h()));
    }

    @Override // androidx.camera.core.impl.j1
    @androidx.annotation.q0
    public androidx.camera.core.impl.k1 a(int i10) {
        androidx.camera.core.impl.k1 k1VarE = null;
        if (!this.f3840c || !CamcorderProfile.hasProfile(this.f3842e, i10)) {
            return null;
        }
        if (this.f3843f.containsKey(Integer.valueOf(i10))) {
            return this.f3843f.get(Integer.valueOf(i10));
        }
        androidx.camera.core.impl.k1 k1VarF = f(i10);
        if (k1VarF == null || g(k1VarF)) {
            k1VarE = k1VarF;
        } else if (i10 == 1) {
            k1VarE = d();
        } else if (i10 == 0) {
            k1VarE = e();
        }
        this.f3843f.put(Integer.valueOf(i10), k1VarE);
        return k1VarE;
    }

    @Override // androidx.camera.core.impl.j1
    public boolean b(int i10) {
        return this.f3840c && a(i10) != null;
    }
}