package androidx.camera.camera2.internal.compat.workaround;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import androidx.camera.core.impl.t2;
import androidx.camera.core.j2;

/* JADX INFO: compiled from: UseFlashModeTorchFor3aUpdate.java */
/* JADX INFO: loaded from: classes.dex */
public class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f3403b = "UseFlashModeTorchFor3aUpdate";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final TorchFlashRequiredFor3aUpdateQuirk f3404a;

    public a0(@o0 t2 t2Var) {
        this.f3404a = (TorchFlashRequiredFor3aUpdateQuirk) t2Var.c(TorchFlashRequiredFor3aUpdateQuirk.class);
    }

    public boolean a() {
        TorchFlashRequiredFor3aUpdateQuirk torchFlashRequiredFor3aUpdateQuirk = this.f3404a;
        boolean z10 = torchFlashRequiredFor3aUpdateQuirk != null && torchFlashRequiredFor3aUpdateQuirk.h();
        j2.a("UseFlashModeTorchFor3aUpdate", "shouldUseFlashModeTorch: " + z10);
        return z10;
    }
}