package androidx.compose.foundation;

import androidx.compose.ui.graphics.drawscope.a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Border.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÂ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÂ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÂ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÂ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J=\u0010\u001e\u001a\u00020\u0002*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0017\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0086\b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010\u0013J@\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, d2 = {"Landroidx/compose/foundation/z0;", "", "Landroidx/compose/ui/graphics/l3;", "imageBitmap", "Landroidx/compose/ui/graphics/z1;", "canvas", "Landroidx/compose/ui/graphics/drawscope/a;", "canvasDrawScope", "Landroidx/compose/ui/graphics/d4;", "borderPath", "<init>", "(Landroidx/compose/ui/graphics/l3;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/drawscope/a;Landroidx/compose/ui/graphics/d4;)V", "g", "()Landroidx/compose/ui/graphics/l3;", "h", "()Landroidx/compose/ui/graphics/z1;", "i", "()Landroidx/compose/ui/graphics/drawscope/a;", "j", "()Landroidx/compose/ui/graphics/d4;", "Landroidx/compose/ui/draw/k;", "Landroidx/compose/ui/unit/v;", "borderSize", "Landroidx/compose/ui/graphics/m3;", "config", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/f;", "", "Lkotlin/ExtensionFunctionType;", "block", "m", "(Landroidx/compose/ui/draw/k;JILkotlin/jvm/functions/Function1;)Landroidx/compose/ui/graphics/l3;", "n", "k", "(Landroidx/compose/ui/graphics/l3;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/drawscope/a;Landroidx/compose/ui/graphics/d4;)Landroidx/compose/foundation/z0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/ui/graphics/l3;", "b", "Landroidx/compose/ui/graphics/z1;", "c", "Landroidx/compose/ui/graphics/drawscope/a;", "d", "Landroidx/compose/ui/graphics/d4;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderCache\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n*L\n1#1,480:1\n57#2:481\n61#2:484\n60#3:482\n70#3:485\n85#3:488\n90#3:490\n23#4:483\n23#4:486\n54#5:487\n59#5:489\n1#6:491\n536#7,17:492\n*S KotlinDebug\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderCache\n*L\n387#1:481\n388#1:484\n387#1:482\n388#1:485\n392#1:488\n392#1:490\n387#1:483\n388#1:486\n392#1:487\n392#1:489\n401#1:492,17\n*E\n"})
final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.l3 f16208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.z1 f16209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.drawscope.a f16210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.d4 f16211d;

    public z0() {
        this(null, null, null, null, 15, null);
    }

    private final androidx.compose.ui.graphics.l3 g() {
        return this.f16208a;
    }

    private final androidx.compose.ui.graphics.z1 h() {
        return this.f16209b;
    }

    private final androidx.compose.ui.graphics.drawscope.a i() {
        return this.f16210c;
    }

    private final androidx.compose.ui.graphics.d4 j() {
        return this.f16211d;
    }

    public static z0 l(z0 z0Var, androidx.compose.ui.graphics.l3 l3Var, androidx.compose.ui.graphics.z1 z1Var, androidx.compose.ui.graphics.drawscope.a aVar, androidx.compose.ui.graphics.d4 d4Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l3Var = z0Var.f16208a;
        }
        if ((i10 & 2) != 0) {
            z1Var = z0Var.f16209b;
        }
        if ((i10 & 4) != 0) {
            aVar = z0Var.f16210c;
        }
        if ((i10 & 8) != 0) {
            d4Var = z0Var.f16211d;
        }
        z0Var.getClass();
        return new z0(l3Var, z1Var, aVar, d4Var);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return Intrinsics.g(this.f16208a, z0Var.f16208a) && Intrinsics.g(this.f16209b, z0Var.f16209b) && Intrinsics.g(this.f16210c, z0Var.f16210c) && Intrinsics.g(this.f16211d, z0Var.f16211d);
    }

    public int hashCode() {
        androidx.compose.ui.graphics.l3 l3Var = this.f16208a;
        int iHashCode = (l3Var == null ? 0 : l3Var.hashCode()) * 31;
        androidx.compose.ui.graphics.z1 z1Var = this.f16209b;
        int iHashCode2 = (iHashCode + (z1Var == null ? 0 : z1Var.hashCode())) * 31;
        androidx.compose.ui.graphics.drawscope.a aVar = this.f16210c;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        androidx.compose.ui.graphics.d4 d4Var = this.f16211d;
        return iHashCode3 + (d4Var != null ? d4Var.hashCode() : 0);
    }

    @qd.l
    public final z0 k(@qd.m androidx.compose.ui.graphics.l3 l3Var, @qd.m androidx.compose.ui.graphics.z1 z1Var, @qd.m androidx.compose.ui.graphics.drawscope.a aVar, @qd.m androidx.compose.ui.graphics.d4 d4Var) {
        return new z0(l3Var, z1Var, aVar, d4Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final androidx.compose.ui.graphics.l3 m(@qd.l androidx.compose.ui.draw.k kVar, long j10, int i10, @qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1) {
        int i11;
        boolean z10;
        androidx.compose.ui.graphics.drawscope.a aVar;
        androidx.compose.ui.graphics.l3 l3VarB = this.f16208a;
        androidx.compose.ui.graphics.z1 z1VarA = this.f16209b;
        androidx.compose.ui.graphics.m3 m3VarF = l3VarB != null ? androidx.compose.ui.graphics.m3.f(l3VarB.d()) : null;
        androidx.compose.ui.graphics.m3.f32751b.getClass();
        int i12 = androidx.compose.ui.graphics.m3.f32752c;
        if (m3VarF == null || m3VarF.m() != i12) {
            i11 = i10;
            if (!androidx.compose.ui.graphics.m3.h(i11, l3VarB != null ? androidx.compose.ui.graphics.m3.f(l3VarB.d()) : null)) {
                z10 = false;
            }
            if (l3VarB != null || z1VarA == null || Float.intBitsToFloat((int) (kVar.e() >> 32)) > l3VarB.getWidth() || Float.intBitsToFloat((int) (kVar.e() & 4294967295L)) > l3VarB.getHeight() || !z10) {
                l3VarB = androidx.compose.ui.graphics.n3.b((int) (j10 >> 32), (int) (j10 & 4294967295L), i11, false, null, 24, null);
                this.f16208a = l3VarB;
                z1VarA = androidx.compose.ui.graphics.h0.a(l3VarB);
                this.f16209b = z1VarA;
            }
            aVar = this.f16210c;
            if (aVar == null) {
                aVar = new androidx.compose.ui.graphics.drawscope.a();
                this.f16210c = aVar;
            }
            androidx.compose.ui.graphics.drawscope.a aVar2 = aVar;
            long jH = androidx.compose.ui.unit.w.h(j10);
            androidx.compose.ui.unit.x layoutDirection = kVar.getLayoutDirection();
            a.C0233a c0233aS = aVar2.S();
            androidx.compose.ui.unit.e eVarA = c0233aS.a();
            androidx.compose.ui.unit.x xVarB = c0233aS.b();
            androidx.compose.ui.graphics.z1 z1VarC = c0233aS.c();
            long jD = c0233aS.d();
            a.C0233a c0233aS2 = aVar2.S();
            c0233aS2.l(kVar);
            c0233aS2.m(layoutDirection);
            c0233aS2.k(z1VarA);
            c0233aS2.n(jH);
            z1VarA.I();
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            long j11 = androidx.compose.ui.graphics.h2.f32495c;
            androidx.compose.ui.graphics.n1.f32781b.getClass();
            androidx.compose.ui.graphics.l3 l3Var = l3VarB;
            androidx.compose.ui.graphics.drawscope.f.e5(aVar2, j11, 0L, jH, 0.0f, null, null, androidx.compose.ui.graphics.n1.f32782c, 58, null);
            function1.invoke(aVar2);
            z1VarA.x();
            a.C0233a c0233aS3 = aVar2.S();
            c0233aS3.l(eVarA);
            c0233aS3.m(xVarB);
            c0233aS3.k(z1VarC);
            c0233aS3.n(jD);
            l3Var.b();
            return l3Var;
        }
        i11 = i10;
        z10 = true;
        if (l3VarB != null) {
            l3VarB = androidx.compose.ui.graphics.n3.b((int) (j10 >> 32), (int) (j10 & 4294967295L), i11, false, null, 24, null);
            this.f16208a = l3VarB;
            z1VarA = androidx.compose.ui.graphics.h0.a(l3VarB);
            this.f16209b = z1VarA;
        }
        aVar = this.f16210c;
        if (aVar == null) {
        }
        androidx.compose.ui.graphics.drawscope.a aVar22 = aVar;
        long jH2 = androidx.compose.ui.unit.w.h(j10);
        androidx.compose.ui.unit.x layoutDirection2 = kVar.getLayoutDirection();
        a.C0233a c0233aS4 = aVar22.S();
        androidx.compose.ui.unit.e eVarA2 = c0233aS4.a();
        androidx.compose.ui.unit.x xVarB2 = c0233aS4.b();
        androidx.compose.ui.graphics.z1 z1VarC2 = c0233aS4.c();
        long jD2 = c0233aS4.d();
        a.C0233a c0233aS22 = aVar22.S();
        c0233aS22.l(kVar);
        c0233aS22.m(layoutDirection2);
        c0233aS22.k(z1VarA);
        c0233aS22.n(jH2);
        z1VarA.I();
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        long j112 = androidx.compose.ui.graphics.h2.f32495c;
        androidx.compose.ui.graphics.n1.f32781b.getClass();
        androidx.compose.ui.graphics.l3 l3Var2 = l3VarB;
        androidx.compose.ui.graphics.drawscope.f.e5(aVar22, j112, 0L, jH2, 0.0f, null, null, androidx.compose.ui.graphics.n1.f32782c, 58, null);
        function1.invoke(aVar22);
        z1VarA.x();
        a.C0233a c0233aS32 = aVar22.S();
        c0233aS32.l(eVarA2);
        c0233aS32.m(xVarB2);
        c0233aS32.k(z1VarC2);
        c0233aS32.n(jD2);
        l3Var2.b();
        return l3Var2;
    }

    @qd.l
    public final androidx.compose.ui.graphics.d4 n() {
        androidx.compose.ui.graphics.d4 d4Var = this.f16211d;
        if (d4Var != null) {
            return d4Var;
        }
        androidx.compose.ui.graphics.d4 d4VarA = androidx.compose.ui.graphics.c1.a();
        this.f16211d = d4VarA;
        return d4VarA;
    }

    @qd.l
    public String toString() {
        return "BorderCache(imageBitmap=" + this.f16208a + ", canvas=" + this.f16209b + ", canvasDrawScope=" + this.f16210c + ", borderPath=" + this.f16211d + ')';
    }

    public z0(@qd.m androidx.compose.ui.graphics.l3 l3Var, @qd.m androidx.compose.ui.graphics.z1 z1Var, @qd.m androidx.compose.ui.graphics.drawscope.a aVar, @qd.m androidx.compose.ui.graphics.d4 d4Var) {
        this.f16208a = l3Var;
        this.f16209b = z1Var;
        this.f16210c = aVar;
        this.f16211d = d4Var;
    }

    public /* synthetic */ z0(androidx.compose.ui.graphics.l3 l3Var, androidx.compose.ui.graphics.z1 z1Var, androidx.compose.ui.graphics.drawscope.a aVar, androidx.compose.ui.graphics.d4 d4Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : l3Var, (i10 & 2) != 0 ? null : z1Var, (i10 & 4) != 0 ? null : aVar, (i10 & 8) != 0 ? null : d4Var);
    }
}