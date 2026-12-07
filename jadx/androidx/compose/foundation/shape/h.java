package androidx.compose.foundation.shape;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.c1;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.v0;
import androidx.compose.ui.graphics.w4;
import androidx.compose.ui.graphics.y3;
import androidx.compose.ui.unit.x;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CutCornerShape.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ?\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001f\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/foundation/shape/h;", "Landroidx/compose/foundation/shape/e;", "Landroidx/compose/foundation/shape/f;", "topStart", "topEnd", "bottomEnd", "bottomStart", "<init>", "(Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;)V", "Lo0/n;", "size", "", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/graphics/y3;", "f", "(JFFFFLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/graphics/y3;", "k", "(Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/h;", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "t", "b", "(Ljava/lang/Object;F)Ljava/lang/Object;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nCutCornerShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CutCornerShape.kt\nandroidx/compose/foundation/shape/CutCornerShape\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,223:1\n57#2:224\n57#2:227\n57#2:230\n61#2:233\n57#2:235\n61#2:238\n61#2:240\n61#2:243\n60#3:225\n60#3:228\n60#3:231\n70#3:234\n60#3:236\n70#3:239\n70#3:241\n70#3:244\n23#4:226\n23#4:229\n23#4:232\n23#4:237\n23#4:242\n23#4:245\n*S KotlinDebug\n*F\n+ 1 CutCornerShape.kt\nandroidx/compose/foundation/shape/CutCornerShape\n*L\n72#1:224\n73#1:227\n75#1:230\n75#1:233\n76#1:235\n76#1:238\n78#1:240\n79#1:243\n72#1:225\n73#1:228\n75#1:231\n75#1:234\n76#1:236\n76#1:239\n78#1:241\n79#1:244\n72#1:226\n73#1:229\n75#1:232\n76#1:237\n78#1:242\n79#1:245\n*E\n"})
public final class h extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f12857g = 0;

    public h(@qd.l f fVar, @qd.l f fVar2, @qd.l f fVar3, @qd.l f fVar4) {
        super(fVar, fVar2, fVar3, fVar4);
    }

    @Override // androidx.compose.foundation.shape.e, androidx.compose.ui.graphics.p3
    @qd.m
    public Object b(@qd.m Object obj, float f10) {
        if (Intrinsics.g(obj, w4.a()) || obj == null) {
            obj = i.a(0.0f);
        }
        if (obj instanceof h) {
            return i.k(this, (h) obj, f10);
        }
        return null;
    }

    @Override // androidx.compose.foundation.shape.e
    public e d(f fVar, f fVar2, f fVar3, f fVar4) {
        return new h(fVar, fVar2, fVar3, fVar4);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.g(j(), hVar.j()) && Intrinsics.g(i(), hVar.i()) && Intrinsics.g(g(), hVar.g()) && Intrinsics.g(h(), hVar.h());
    }

    @Override // androidx.compose.foundation.shape.e
    @qd.l
    public y3 f(long j10, float f10, float f11, float f12, float f13, @qd.l x xVar) {
        if (f10 + f11 + f13 + f12 == 0.0f) {
            return new y3.b(o0.o.m(j10));
        }
        d4 d4VarA = c1.a();
        x xVar2 = x.Ltr;
        float f14 = xVar == xVar2 ? f10 : f11;
        v0 v0Var = (v0) d4VarA;
        v0Var.E(0.0f, f14);
        v0Var.I(f14, 0.0f);
        if (xVar == xVar2) {
            f10 = f11;
        }
        int i10 = (int) (j10 >> 32);
        v0Var.I(Float.intBitsToFloat(i10) - f10, 0.0f);
        v0Var.I(Float.intBitsToFloat(i10), f10);
        float f15 = xVar == xVar2 ? f12 : f13;
        int i11 = (int) (j10 & 4294967295L);
        v0Var.I(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11) - f15);
        v0Var.I(Float.intBitsToFloat(i10) - f15, Float.intBitsToFloat(i11));
        if (xVar == xVar2) {
            f12 = f13;
        }
        v0Var.I(f12, Float.intBitsToFloat(i11));
        v0Var.I(0.0f, Float.intBitsToFloat(i11) - f12);
        v0Var.close();
        return new y3.a(d4VarA);
    }

    public int hashCode() {
        return h().hashCode() + ((g().hashCode() + ((i().hashCode() + (j().hashCode() * 31)) * 31)) * 31);
    }

    @qd.l
    public h k(@qd.l f fVar, @qd.l f fVar2, @qd.l f fVar3, @qd.l f fVar4) {
        return new h(fVar, fVar2, fVar3, fVar4);
    }

    @qd.l
    public String toString() {
        return "CutCornerShape(topStart = " + j() + ", topEnd = " + i() + ", bottomEnd = " + g() + ", bottomStart = " + h() + ')';
    }
}