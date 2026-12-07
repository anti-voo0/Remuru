package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextLayoutState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0007\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\b\u001a\u001b\u0010\n\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\b\u001a\u001b\u0010\u000b\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lo0/g;", "Lo0/j;", "rect", "a", "(JLo0/j;)J", "Landroidx/compose/foundation/text/input/internal/d7;", "offset", "c", "(Landroidx/compose/foundation/text/input/internal/d7;J)J", "b", "e", "d", "(Landroidx/compose/foundation/text/input/internal/d7;Lo0/j;)Lo0/j;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextLayoutState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayoutState.kt\nandroidx/compose/foundation/text/input/internal/TextLayoutStateKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,266:1\n65#2:267\n65#2:270\n65#2:273\n69#2:276\n69#2:279\n69#2:282\n60#3:268\n60#3:271\n60#3:274\n70#3:277\n70#3:280\n70#3:283\n53#3,3:286\n23#4:269\n23#4:272\n23#4:275\n23#4:278\n23#4:281\n23#4:284\n30#5:285\n1#6:289\n*S KotlinDebug\n*F\n+ 1 TextLayoutState.kt\nandroidx/compose/foundation/text/input/internal/TextLayoutStateKt\n*L\n208#1:267\n209#1:270\n210#1:273\n214#1:276\n215#1:279\n216#1:282\n208#1:268\n209#1:271\n210#1:274\n214#1:277\n215#1:280\n216#1:283\n218#1:286,3\n208#1:269\n209#1:272\n210#1:275\n214#1:278\n215#1:281\n216#1:284\n218#1:285\n*E\n"})
public final class e7 {
    public static final long a(long j10, @qd.l o0.j jVar) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i10) < jVar.t() ? jVar.t() : Float.intBitsToFloat(i10) > jVar.x() ? jVar.x() : Float.intBitsToFloat(i10))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i11) < jVar.B() ? jVar.B() : Float.intBitsToFloat(i11) > jVar.j() ? jVar.j() : Float.intBitsToFloat(i11))) & 4294967295L);
    }

    public static final long b(@qd.l d7 d7Var, long j10) {
        o0.g gVarD;
        androidx.compose.ui.layout.j0 j0VarK = d7Var.k();
        if (j0VarK != null) {
            androidx.compose.ui.layout.j0 j0VarE = d7Var.e();
            if (j0VarE != null) {
                gVarD = o0.g.d((j0VarK.z() && j0VarE.z()) ? j0VarK.w0(j0VarE, j10) : j10);
            } else {
                gVarD = null;
            }
            if (gVarD != null) {
                return gVarD.B();
            }
        }
        return j10;
    }

    public static final long c(@qd.l d7 d7Var, long j10) {
        androidx.compose.ui.layout.j0 j0VarK = d7Var.k();
        if (j0VarK != null) {
            o0.g gVarD = null;
            if (!j0VarK.z()) {
                j0VarK = null;
            }
            if (j0VarK != null) {
                androidx.compose.ui.layout.j0 j0VarD = d7Var.d();
                if (j0VarD != null) {
                    if (!j0VarD.z()) {
                        j0VarD = null;
                    }
                    if (j0VarD != null) {
                        gVarD = o0.g.d(j0VarD.w0(j0VarK, j10));
                    }
                }
                if (gVarD != null) {
                    return gVarD.B();
                }
            }
        }
        return j10;
    }

    @qd.l
    public static final o0.j d(@qd.l d7 d7Var, @qd.l o0.j jVar) {
        androidx.compose.ui.layout.j0 j0VarE;
        androidx.compose.ui.layout.j0 j0VarK = d7Var.k();
        if (j0VarK != null) {
            if (!j0VarK.z()) {
                j0VarK = null;
            }
            if (j0VarK != null && (j0VarE = d7Var.e()) != null) {
                androidx.compose.ui.layout.j0 j0Var = j0VarE.z() ? j0VarE : null;
                if (j0Var != null) {
                    return jVar.T(j0Var.c0(j0VarK, false).E());
                }
            }
        }
        return jVar;
    }

    public static final long e(@qd.l d7 d7Var, long j10) {
        androidx.compose.ui.layout.j0 j0VarE = d7Var.e();
        return (j0VarE == null || !j0VarE.z()) ? j10 : j0VarE.C0(j10);
    }
}