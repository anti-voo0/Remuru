package androidx.camera.camera2.internal.compat.workaround;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.t2;
import androidx.camera.core.j2;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ForceCloseDeferrableSurface.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f3413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f3415c;

    public i(@o0 t2 t2Var, @o0 t2 t2Var2) {
        this.f3413a = t2Var2.b(TextureViewIsClosedQuirk.class);
        this.f3414b = t2Var.b(PreviewOrientationIncorrectQuirk.class);
        this.f3415c = t2Var.b(ConfigureSurfaceToSecondarySessionFailQuirk.class);
    }

    public void a(@q0 List<DeferrableSurface> list) {
        if (!b() || list == null) {
            return;
        }
        Iterator<DeferrableSurface> it = list.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        j2.a("ForceCloseDeferrableSurface", "deferrableSurface closed");
    }

    public boolean b() {
        return this.f3413a || this.f3414b || this.f3415c;
    }
}