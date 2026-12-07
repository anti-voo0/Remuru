package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import androidx.annotation.s0;
import androidx.camera.camera2.impl.a;
import androidx.camera.core.impl.w0;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CaptureRequestParameterCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/camera/camera2/internal/compat/params/b;", "", "<init>", "()V", "Landroidx/camera/camera2/impl/a$a;", "options", "Landroidx/camera/core/impl/w0$c;", "priority", "", "a", "(Landroidx/camera/camera2/impl/a$a;Landroidx/camera/core/impl/w0$c;)V", "camera-camera2_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b f3297a = new b();

    private b() {
    }

    @JvmStatic
    @s0(markerClass = {androidx.camera.camera2.interop.n.class})
    public static final void a(@qd.l a.C0013a options, @qd.l w0.c priority) {
        Intrinsics.p(options, "options");
        Intrinsics.p(priority, "priority");
        if (Build.VERSION.SDK_INT >= 34) {
            options.m(CaptureRequest.CONTROL_SETTINGS_OVERRIDE, 1, priority);
        }
    }
}