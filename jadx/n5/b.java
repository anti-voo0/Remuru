package n5;

import android.content.Context;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q;
import androidx.annotation.r;
import com.google.android.material.color.u;
import k5.a;

/* JADX INFO: compiled from: SurfaceColors.java */
/* JADX INFO: loaded from: classes4.dex */
public enum b {
    SURFACE_0(a.f.Kb),
    SURFACE_1(a.f.Lb),
    SURFACE_2(a.f.Mb),
    SURFACE_3(a.f.Nb),
    SURFACE_4(a.f.Ob),
    SURFACE_5(a.f.Pb);

    private final int elevationResId;

    b(@q int i10) {
        this.elevationResId = i10;
    }

    @l
    public static int c(@o0 Context context, @r float f10) {
        a aVar = new a(context);
        Integer numF = u.f(context, a.c.f104679s2);
        return aVar.c(numF != null ? numF.intValue() : 0, f10);
    }

    @l
    public int b(@o0 Context context) {
        return c(context, context.getResources().getDimension(this.elevationResId));
    }
}