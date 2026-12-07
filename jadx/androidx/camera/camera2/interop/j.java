package androidx.camera.camera2.interop;

import android.hardware.camera2.CameraCharacteristics;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.e1;
import androidx.camera.camera2.internal.t2;
import androidx.camera.core.impl.h0;
import androidx.camera.core.v;
import androidx.core.util.t;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: Camera2CameraInfo.java */
/* JADX INFO: loaded from: classes.dex */
@n
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f4094c = "Camera2CameraInfo";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private e1 f4095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private t2 f4096b;

    @c1({c1.a.LIBRARY})
    public j(@o0 e1 e1Var) {
        this.f4095a = e1Var;
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public static CameraCharacteristics a(@o0 v vVar) {
        if (vVar instanceof t2) {
            return ((t2) vVar).M().f();
        }
        h0 h0VarF = ((h0) vVar).f();
        t.o(h0VarF instanceof e1, "CameraInfo does not contain any Camera2 information.");
        return ((e1) h0VarF).M().f();
    }

    @o0
    public static j b(@o0 v vVar) {
        if (vVar instanceof t2) {
            return ((t2) vVar).L();
        }
        h0 h0VarF = ((h0) vVar).f();
        t.b(h0VarF instanceof e1, "CameraInfo doesn't contain Camera2 implementation.");
        return ((e1) h0VarF).L();
    }

    @q0
    public <T> T c(@o0 CameraCharacteristics.Key<T> key) {
        t2 t2Var = this.f4096b;
        return t2Var != null ? (T) t2Var.M().a(key) : (T) this.f4095a.M().a(key);
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public Map<String, CameraCharacteristics> d() {
        return this.f4096b != null ? Collections.EMPTY_MAP : this.f4095a.N();
    }

    @o0
    public String e() {
        t2 t2Var = this.f4096b;
        return t2Var != null ? t2Var.h() : this.f4095a.h();
    }

    @c1({c1.a.LIBRARY})
    public j(@o0 t2 t2Var) {
        this.f4096b = t2Var;
    }
}