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

/* JADX INFO: compiled from: AbsoluteCutCornerShape.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ?\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0015\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J#\u0010#\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\"\u001a\u00020\u000bH\u0016¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Landroidx/compose/foundation/shape/a;", "Landroidx/compose/foundation/shape/e;", "Landroidx/compose/foundation/shape/f;", "topLeft", "topRight", "bottomRight", "bottomLeft", "<init>", "(Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;)V", "Lo0/n;", "size", "", "topStart", "topEnd", "bottomEnd", "bottomStart", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/graphics/y3;", "f", "(JFFFFLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/graphics/y3;", "k", "(Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/a;", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "t", "b", "(Ljava/lang/Object;F)Ljava/lang/Object;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nAbsoluteCutCornerShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsoluteCutCornerShape.kt\nandroidx/compose/foundation/shape/AbsoluteCutCornerShape\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,227:1\n57#2:228\n57#2:231\n57#2:234\n61#2:237\n57#2:239\n61#2:242\n61#2:244\n61#2:247\n60#3:229\n60#3:232\n60#3:235\n70#3:238\n60#3:240\n70#3:243\n70#3:245\n70#3:248\n23#4:230\n23#4:233\n23#4:236\n23#4:241\n23#4:246\n23#4:249\n*S KotlinDebug\n*F\n+ 1 AbsoluteCutCornerShape.kt\nandroidx/compose/foundation/shape/AbsoluteCutCornerShape\n*L\n71#1:228\n72#1:231\n74#1:234\n74#1:237\n75#1:239\n75#1:242\n77#1:244\n78#1:247\n71#1:229\n72#1:232\n74#1:235\n74#1:238\n75#1:240\n75#1:243\n77#1:245\n78#1:248\n71#1:230\n72#1:233\n74#1:236\n75#1:241\n77#1:246\n78#1:249\n*E\n"})
public final class a extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f12849g = 0;

    public a(@qd.l f fVar, @qd.l f fVar2, @qd.l f fVar3, @qd.l f fVar4) {
        super(fVar, fVar2, fVar3, fVar4);
    }

    @Override // androidx.compose.foundation.shape.e, androidx.compose.ui.graphics.p3
    @qd.m
    public Object b(@qd.m Object obj, float f10) {
        if (Intrinsics.g(obj, w4.a()) || obj == null) {
            obj = b.a(0.0f);
        }
        if (obj instanceof a) {
            return b.k(this, (a) obj, f10);
        }
        return null;
    }

    @Override // androidx.compose.foundation.shape.e
    public e d(f fVar, f fVar2, f fVar3, f fVar4) {
        return new a(fVar, fVar2, fVar3, fVar4);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.g(j(), aVar.j()) && Intrinsics.g(i(), aVar.i()) && Intrinsics.g(g(), aVar.g()) && Intrinsics.g(h(), aVar.h());
    }

    @Override // androidx.compose.foundation.shape.e
    @qd.l
    public y3 f(long j10, float f10, float f11, float f12, float f13, @qd.l x xVar) {
        if (f10 + f11 + f13 + f12 == 0.0f) {
            return new y3.b(o0.o.m(j10));
        }
        d4 d4VarA = c1.a();
        v0 v0Var = (v0) d4VarA;
        v0Var.E(0.0f, f10);
        v0Var.I(f10, 0.0f);
        int i10 = (int) (j10 >> 32);
        v0Var.I(Float.intBitsToFloat(i10) - f11, 0.0f);
        v0Var.I(Float.intBitsToFloat(i10), f11);
        int i11 = (int) (j10 & 4294967295L);
        v0Var.I(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11) - f12);
        v0Var.I(Float.intBitsToFloat(i10) - f12, Float.intBitsToFloat(i11));
        v0Var.I(f13, Float.intBitsToFloat(i11));
        v0Var.I(0.0f, Float.intBitsToFloat(i11) - f13);
        v0Var.close();
        return new y3.a(d4VarA);
    }

    public int hashCode() {
        return h().hashCode() + ((g().hashCode() + ((i().hashCode() + (j().hashCode() * 31)) * 31)) * 31);
    }

    @qd.l
    public a k(@qd.l f fVar, @qd.l f fVar2, @qd.l f fVar3, @qd.l f fVar4) {
        return new a(fVar, fVar2, fVar3, fVar4);
    }

    @qd.l
    public String toString() {
        return "AbsoluteCutCornerShape(topLeft = " + j() + ", topRight = " + i() + ", bottomRight = " + g() + ", bottomLeft = " + h() + ')';
    }
}