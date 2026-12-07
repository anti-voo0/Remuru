package androidx.compose.foundation.shape;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.w4;
import androidx.compose.ui.graphics.y3;
import androidx.compose.ui.unit.x;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AbsoluteRoundedCornerShape.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J#\u0010&\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010'¨\u0006("}, d2 = {"Landroidx/compose/foundation/shape/c;", "Landroidx/compose/foundation/shape/e;", "Landroidx/compose/foundation/shape/f;", "topLeft", "topRight", "bottomRight", "bottomLeft", "<init>", "(Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;)V", "", "Lo0/a;", "l", "(F)J", "Lo0/n;", "size", "topStart", "topEnd", "bottomEnd", "bottomStart", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/graphics/y3;", "f", "(JFFFFLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/graphics/y3;", "k", "(Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/c;", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "t", "b", "(Ljava/lang/Object;F)Ljava/lang/Object;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nAbsoluteRoundedCornerShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsoluteRoundedCornerShape.kt\nandroidx/compose/foundation/shape/AbsoluteRoundedCornerShape\n+ 2 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,222:1\n33#2:223\n33#2:227\n33#2:231\n33#2:235\n33#2:239\n53#3,3:224\n53#3,3:228\n53#3,3:232\n53#3,3:236\n53#3,3:240\n*S KotlinDebug\n*F\n+ 1 AbsoluteRoundedCornerShape.kt\nandroidx/compose/foundation/shape/AbsoluteRoundedCornerShape\n*L\n68#1:223\n69#1:227\n70#1:231\n71#1:235\n114#1:239\n68#1:224,3\n69#1:228,3\n70#1:232,3\n71#1:236,3\n114#1:240,3\n*E\n"})
public final class c extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f12850g = 0;

    public c(@qd.l f fVar, @qd.l f fVar2, @qd.l f fVar3, @qd.l f fVar4) {
        super(fVar, fVar2, fVar3, fVar4);
    }

    private final long l(float f10) {
        return (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L);
    }

    @Override // androidx.compose.foundation.shape.e, androidx.compose.ui.graphics.p3
    @qd.m
    public Object b(@qd.m Object obj, float f10) {
        if (Intrinsics.g(obj, w4.a()) || obj == null) {
            obj = d.a(0.0f);
        }
        if (obj instanceof c) {
            return d.k(this, (c) obj, f10);
        }
        return null;
    }

    @Override // androidx.compose.foundation.shape.e
    public e d(f fVar, f fVar2, f fVar3, f fVar4) {
        return new c(fVar, fVar2, fVar3, fVar4);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.g(j(), cVar.j()) && Intrinsics.g(i(), cVar.i()) && Intrinsics.g(g(), cVar.g()) && Intrinsics.g(h(), cVar.h());
    }

    @Override // androidx.compose.foundation.shape.e
    @qd.l
    public y3 f(long j10, float f10, float f11, float f12, float f13, @qd.l x xVar) {
        if (f10 + f11 + f12 + f13 == 0.0f) {
            return new y3.b(o0.o.m(j10));
        }
        return new y3.c(o0.m.c(o0.o.m(j10), (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), (((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L), (((long) Float.floatToRawIntBits(f13)) & 4294967295L) | (Float.floatToRawIntBits(f13) << 32)));
    }

    public int hashCode() {
        return h().hashCode() + ((g().hashCode() + ((i().hashCode() + (j().hashCode() * 31)) * 31)) * 31);
    }

    @qd.l
    public c k(@qd.l f fVar, @qd.l f fVar2, @qd.l f fVar3, @qd.l f fVar4) {
        return new c(fVar, fVar2, fVar3, fVar4);
    }

    @qd.l
    public String toString() {
        return "AbsoluteRoundedCornerShape(topLeft = " + j() + ", topRight = " + i() + ", bottomRight = " + g() + ", bottomLeft = " + h() + ')';
    }
}