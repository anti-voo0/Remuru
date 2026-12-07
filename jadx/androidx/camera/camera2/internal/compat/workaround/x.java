package androidx.camera.camera2.internal.compat.workaround;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.camera.camera2.internal.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.internal.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: TargetAspectRatio.java */
/* JADX INFO: loaded from: classes.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f3440a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f3441b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f3442c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f3443d = 3;

    /* JADX INFO: compiled from: TargetAspectRatio.java */
    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public int a(@o0 String str, @o0 androidx.camera.camera2.internal.compat.w wVar) {
        return (((Nexus4AndroidLTargetAspectRatioQuirk) androidx.camera.camera2.internal.compat.quirk.c.b(Nexus4AndroidLTargetAspectRatioQuirk.class)) == null && ((AspectRatioLegacyApi21Quirk) androidx.camera.camera2.internal.compat.quirk.a.a(str, wVar).c(AspectRatioLegacyApi21Quirk.class)) == null) ? 3 : 2;
    }
}