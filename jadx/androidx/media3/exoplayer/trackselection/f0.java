package androidx.media3.exoplayer.trackselection;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.common.x4;
import androidx.media3.exoplayer.k5;
import com.google.common.base.j0;
import java.util.Objects;

/* JADX INFO: compiled from: TrackSelectorResult.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k5[] f53930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v[] f53931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x4 f53932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    public final Object f53933e;

    @Deprecated
    public f0(k5[] k5VarArr, v[] vVarArr, @q0 Object obj) {
        this(k5VarArr, vVarArr, x4.f49176b, obj);
    }

    public boolean a(@q0 f0 f0Var) {
        if (f0Var == null || f0Var.f53931c.length != this.f53931c.length) {
            return false;
        }
        for (int i10 = 0; i10 < this.f53931c.length; i10++) {
            if (!b(f0Var, i10)) {
                return false;
            }
        }
        return true;
    }

    public boolean b(@q0 f0 f0Var, int i10) {
        return f0Var != null && Objects.equals(this.f53930b[i10], f0Var.f53930b[i10]) && Objects.equals(this.f53931c[i10], f0Var.f53931c[i10]);
    }

    public boolean c(int i10) {
        return this.f53930b[i10] != null;
    }

    public f0(k5[] k5VarArr, v[] vVarArr, x4 x4Var, @q0 Object obj) {
        j0.d(k5VarArr.length == vVarArr.length);
        this.f53930b = k5VarArr;
        this.f53931c = (v[]) vVarArr.clone();
        this.f53932d = x4Var;
        this.f53933e = obj;
        this.f53929a = k5VarArr.length;
    }
}