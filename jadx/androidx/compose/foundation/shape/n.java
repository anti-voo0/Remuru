package androidx.compose.foundation.shape;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.w4;
import androidx.compose.ui.graphics.y3;
import androidx.compose.ui.unit.x;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RoundedCornerShape.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ?\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001f\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/foundation/shape/n;", "Landroidx/compose/foundation/shape/e;", "Landroidx/compose/foundation/shape/f;", "topStart", "topEnd", "bottomEnd", "bottomStart", "<init>", "(Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;)V", "Lo0/n;", "size", "", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/graphics/y3;", "f", "(JFFFFLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/graphics/y3;", "k", "(Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/n;", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "t", "b", "(Ljava/lang/Object;F)Ljava/lang/Object;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nRoundedCornerShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundedCornerShape.kt\nandroidx/compose/foundation/shape/RoundedCornerShape\n+ 2 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,233:1\n33#2:234\n33#2:238\n33#2:242\n33#2:246\n53#3,3:235\n53#3,3:239\n53#3,3:243\n53#3,3:247\n*S KotlinDebug\n*F\n+ 1 RoundedCornerShape.kt\nandroidx/compose/foundation/shape/RoundedCornerShape\n*L\n72#1:234\n73#1:238\n75#1:242\n77#1:246\n72#1:235,3\n73#1:239,3\n75#1:243,3\n77#1:247,3\n*E\n"})
public final class n extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f12863g = 0;

    public n(@qd.l f fVar, @qd.l f fVar2, @qd.l f fVar3, @qd.l f fVar4) {
        super(fVar, fVar2, fVar3, fVar4);
    }

    @Override // androidx.compose.foundation.shape.e, androidx.compose.ui.graphics.p3
    @qd.m
    public Object b(@qd.m Object obj, float f10) {
        if (Intrinsics.g(obj, w4.a()) || obj == null) {
            obj = o.a(0.0f);
        }
        if (obj instanceof n) {
            return o.m(this, (n) obj, f10);
        }
        return null;
    }

    @Override // androidx.compose.foundation.shape.e
    public e d(f fVar, f fVar2, f fVar3, f fVar4) {
        return new n(fVar, fVar2, fVar3, fVar4);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.g(j(), nVar.j()) && Intrinsics.g(i(), nVar.i()) && Intrinsics.g(g(), nVar.g()) && Intrinsics.g(h(), nVar.h());
    }

    @Override // androidx.compose.foundation.shape.e
    @qd.l
    public y3 f(long j10, float f10, float f11, float f12, float f13, @qd.l x xVar) {
        if (f10 + f11 + f12 + f13 == 0.0f) {
            return new y3.b(o0.o.m(j10));
        }
        o0.j jVarM = o0.o.m(j10);
        x xVar2 = x.Ltr;
        float f14 = xVar == xVar2 ? f10 : f11;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f14)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L);
        float f15 = xVar == xVar2 ? f11 : f10;
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f15)) & 4294967295L) | (((long) Float.floatToRawIntBits(f15)) << 32);
        float f16 = xVar == xVar2 ? f12 : f13;
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f16)) << 32) | (((long) Float.floatToRawIntBits(f16)) & 4294967295L);
        float f17 = xVar == xVar2 ? f13 : f12;
        return new y3.c(o0.m.c(jVarM, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(f17)) << 32) | (((long) Float.floatToRawIntBits(f17)) & 4294967295L)));
    }

    public int hashCode() {
        return h().hashCode() + ((g().hashCode() + ((i().hashCode() + (j().hashCode() * 31)) * 31)) * 31);
    }

    @qd.l
    public n k(@qd.l f fVar, @qd.l f fVar2, @qd.l f fVar3, @qd.l f fVar4) {
        return new n(fVar, fVar2, fVar3, fVar4);
    }

    @qd.l
    public String toString() {
        return "RoundedCornerShape(topStart = " + j() + ", topEnd = " + i() + ", bottomEnd = " + g() + ", bottomStart = " + h() + ')';
    }
}