package androidx.compose.material;

import androidx.compose.ui.graphics.y3;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\r\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\u0015\u001a\u00020\f*\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0001HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ$\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b.\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010/\u001a\u0004\b0\u0010\u001f¨\u00061"}, d2 = {"Landroidx/compose/material/u2;", "Landroidx/compose/ui/graphics/j5;", "cutoutShape", "Landroidx/compose/material/db;", "fabPlacement", "<init>", "(Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/db;)V", "Landroidx/compose/ui/graphics/d4;", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "", "b", "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)V", "", "cutoutStartPosition", "cutoutEndPosition", "cutoutRadius", "roundedEdgeRadius", "verticalOffset", "c", "(Landroidx/compose/ui/graphics/d4;FFFFF)V", "Lo0/n;", "size", "Landroidx/compose/ui/graphics/y3;", "a", "(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;", "d", "()Landroidx/compose/ui/graphics/j5;", "e", "()Landroidx/compose/material/db;", "f", "(Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/db;)Landroidx/compose/material/u2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/graphics/j5;", "h", "Landroidx/compose/material/db;", "i", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material/BottomAppBarCutoutShape\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 AppBar.kt\nandroidx/compose/material/AppBarKt\n*L\n1#1,736:1\n1#2:737\n57#3:738\n61#3:741\n57#3:747\n61#3:750\n60#4:739\n70#4:742\n53#4,3:744\n60#4:748\n70#4:751\n53#4,3:754\n22#5:740\n22#5:749\n22#5:752\n33#6:743\n30#7:753\n609#8:757\n584#8:758\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material/BottomAppBarCutoutShape\n*L\n472#1:738\n472#1:741\n497#1:747\n499#1:750\n472#1:739\n472#1:742\n491#1:744,3\n497#1:748\n499#1:751\n505#1:754,3\n472#1:740\n497#1:749\n499#1:752\n491#1:743\n505#1:753\n540#1:757\n540#1:758\n*E\n"})
final class u2 implements androidx.compose.ui.graphics.j5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.j5 f19449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final db f19450c;

    public u2(@qd.l androidx.compose.ui.graphics.j5 j5Var, @qd.l db dbVar) {
        this.f19449b = j5Var;
        this.f19450c = dbVar;
    }

    private final void b(androidx.compose.ui.graphics.d4 d4Var, androidx.compose.ui.unit.x xVar, androidx.compose.ui.unit.e eVar) {
        float fVa = eVar.va(y0.f19889e);
        float f10 = 2 * fVa;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(this.f19450c.c() + f10)) << 32) | (((long) Float.floatToRawIntBits(this.f19450c.a() + f10)) & 4294967295L);
        float fB = this.f19450c.b() - fVa;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) + fB;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) / 2.0f;
        androidx.compose.ui.graphics.z3.a(d4Var, this.f19449b.a(jFloatToRawIntBits, xVar, eVar));
        d4Var.m((((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(-fIntBitsToFloat2)) & 4294967295L));
        if (Intrinsics.g(this.f19449b, androidx.compose.foundation.shape.o.k())) {
            c(d4Var, fB, fIntBitsToFloat, fIntBitsToFloat2, eVar.va(y0.f19890f), 0.0f);
        }
    }

    private final void c(androidx.compose.ui.graphics.d4 d4Var, float f10, float f11, float f12, float f13, float f14) {
        float f15 = -((float) Math.sqrt((f12 * f12) - (f14 * f14)));
        float f16 = f12 + f15;
        float f17 = f10 + f16;
        float f18 = f11 - f16;
        Pair<Float, Float> pairJ = y0.J(f15 - 1.0f, f14, f12);
        float fFloatValue = pairJ.a().floatValue() + f12;
        float fFloatValue2 = pairJ.b().floatValue() - f14;
        d4Var.E(f17 - f13, 0.0f);
        d4Var.O(f17 - 1.0f, 0.0f, f10 + fFloatValue, fFloatValue2);
        d4Var.I(f11 - fFloatValue, fFloatValue2);
        d4Var.O(f18 + 1.0f, 0.0f, f13 + f18, 0.0f);
        d4Var.close();
    }

    public static u2 g(u2 u2Var, androidx.compose.ui.graphics.j5 j5Var, db dbVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j5Var = u2Var.f19449b;
        }
        if ((i10 & 2) != 0) {
            dbVar = u2Var.f19450c;
        }
        u2Var.getClass();
        return new u2(j5Var, dbVar);
    }

    @Override // androidx.compose.ui.graphics.j5
    @qd.l
    public androidx.compose.ui.graphics.y3 a(long j10, @qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.unit.e eVar) {
        androidx.compose.ui.graphics.d4 d4VarA = androidx.compose.ui.graphics.c1.a();
        androidx.compose.ui.graphics.d4.s(d4VarA, new o0.j(0.0f, 0.0f, Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L))), null, 2, null);
        androidx.compose.ui.graphics.d4 d4VarA2 = androidx.compose.ui.graphics.c1.a();
        b(d4VarA2, xVar, eVar);
        androidx.compose.ui.graphics.m4.f32758b.getClass();
        androidx.compose.ui.graphics.d4 d4Var = (androidx.compose.ui.graphics.v0) d4VarA2;
        d4Var.V(d4VarA, d4Var, androidx.compose.ui.graphics.m4.f32759c);
        return new y3.a(d4VarA2);
    }

    @qd.l
    public final androidx.compose.ui.graphics.j5 d() {
        return this.f19449b;
    }

    @qd.l
    public final db e() {
        return this.f19450c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u2)) {
            return false;
        }
        u2 u2Var = (u2) obj;
        return Intrinsics.g(this.f19449b, u2Var.f19449b) && Intrinsics.g(this.f19450c, u2Var.f19450c);
    }

    @qd.l
    public final u2 f(@qd.l androidx.compose.ui.graphics.j5 j5Var, @qd.l db dbVar) {
        return new u2(j5Var, dbVar);
    }

    @qd.l
    public final androidx.compose.ui.graphics.j5 h() {
        return this.f19449b;
    }

    public int hashCode() {
        return this.f19450c.hashCode() + (this.f19449b.hashCode() * 31);
    }

    @qd.l
    public final db i() {
        return this.f19450c;
    }

    @qd.l
    public String toString() {
        return "BottomAppBarCutoutShape(cutoutShape=" + this.f19449b + ", fabPlacement=" + this.f19450c + ')';
    }
}