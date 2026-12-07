package androidx.media3.exoplayer.trackselection;

import android.graphics.Point;
import androidx.annotation.q0;
import androidx.media3.common.q4;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.x4;
import androidx.media3.exoplayer.source.f2;
import androidx.media3.exoplayer.trackselection.o;
import androidx.media3.exoplayer.trackselection.v;
import androidx.media3.exoplayer.trackselection.y;
import com.google.common.collect.k6;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: TrackSelectionUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class d0 {

    /* JADX INFO: compiled from: TrackSelectionUtil.java */
    public interface a {
        v a(v.a aVar);
    }

    private d0() {
    }

    public static x4 a(y.a aVar, b0[] b0VarArr) {
        List[] listArr = new List[b0VarArr.length];
        for (int i10 = 0; i10 < b0VarArr.length; i10++) {
            b0 b0Var = b0VarArr[i10];
            listArr[i10] = b0Var != null ? k6.J(b0Var) : k6.I();
        }
        return b(aVar, listArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r3v10, types: [int] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    public static x4 b(y.a aVar, List<? extends b0>[] listArr) {
        y.a aVar2 = aVar;
        List<? extends b0>[] listArr2 = listArr;
        k6.a aVar3 = new k6.a();
        boolean z10 = false;
        int i10 = 0;
        while (i10 < aVar2.d()) {
            f2 f2VarH = aVar2.h(i10);
            int i11 = z10 ? 1 : 0;
            y.a aVar4 = aVar2;
            boolean z11 = z10;
            while (i11 < f2VarH.f53199a) {
                q4 q4VarC = f2VarH.c(i11);
                boolean z12 = aVar4.a(i10, i11, z11) != 0 ? true : z11 ? 1 : 0;
                int i12 = q4VarC.f48570a;
                int[] iArr = new int[i12];
                boolean[] zArr = new boolean[i12];
                int i13 = z11 ? 1 : 0;
                y.a aVar5 = aVar4;
                boolean z13 = z11;
                while (i13 < q4VarC.f48570a) {
                    iArr[i13] = aVar5.i(i10, i11, i13);
                    int length = listArr2.length;
                    int i14 = z13 ? 1 : 0;
                    boolean z14 = i14;
                    boolean z15 = z13;
                    while (i14 < length) {
                        List<? extends b0> list = listArr2[i14];
                        ?? r32 = z15;
                        while (true) {
                            if (r32 < list.size()) {
                                b0 b0Var = list.get(r32);
                                if (b0Var.i().equals(q4VarC) && b0Var.h(i13) != -1) {
                                    z14 = true;
                                    break;
                                }
                                r32++;
                            }
                        }
                        i14++;
                        listArr2 = listArr;
                        z15 = false;
                        z14 = z14;
                    }
                    zArr[i13] = z14;
                    i13++;
                    aVar5 = aVar;
                    listArr2 = listArr;
                    z13 = false;
                }
                aVar3.j(new x4.a(q4VarC, z12, iArr, zArr));
                i11++;
                aVar4 = aVar;
                listArr2 = listArr;
                z11 = false;
            }
            i10++;
            aVar2 = aVar;
            listArr2 = listArr;
            z10 = false;
        }
        f2 f2VarK = aVar.k();
        for (int i15 = 0; i15 < f2VarK.f53199a; i15++) {
            q4 q4VarC2 = f2VarK.c(i15);
            int[] iArr2 = new int[q4VarC2.f48570a];
            Arrays.fill(iArr2, 0);
            aVar3.j(new x4.a(q4VarC2, false, iArr2, new boolean[q4VarC2.f48570a]));
        }
        return new x4(aVar3.e());
    }

    public static v[] c(v.a[] aVarArr, a aVar) {
        v[] vVarArr = new v[aVarArr.length];
        boolean z10 = false;
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            v.a aVar2 = aVarArr[i10];
            if (aVar2 != null) {
                int[] iArr = aVar2.f54045b;
                if (iArr.length <= 1 || z10) {
                    vVarArr[i10] = new w(aVar2.f54044a, iArr[0], aVar2.f54046c);
                } else {
                    vVarArr[i10] = aVar.a(aVar2);
                    z10 = true;
                }
            }
        }
        return vVarArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Point d(boolean z10, int i10, int i11, int i12, int i13) {
        if (z10) {
            if ((i12 > i13) == (i10 > i11)) {
                i11 = i10;
                i10 = i11;
            }
        }
        int i14 = i12 * i10;
        int i15 = i13 * i11;
        return i14 >= i15 ? new Point(i11, r1.q(i15, i12)) : new Point(r1.q(i14, i13), i10);
    }

    @Deprecated
    public static o.e e(o.e eVar, int i10, f2 f2Var, boolean z10, @q0 o.g gVar) {
        o.e.a aVarM = eVar.M();
        aVarM.g1(i10);
        aVarM.k2(i10, z10);
        if (gVar != null) {
            aVarM.n2(i10, f2Var, gVar);
        }
        return aVarM.K();
    }
}