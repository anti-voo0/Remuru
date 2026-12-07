package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.drawscope.a;
import androidx.compose.ui.graphics.h0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.graphics.l3;
import androidx.compose.ui.graphics.m3;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.graphics.n3;
import androidx.compose.ui.graphics.z1;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DrawCache.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007JF\u0010\u0013\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\u0002\b\u0011¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bR*\u0010#\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0006\u0010\u001d\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010'R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010+R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010,R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010.¨\u00060"}, d2 = {"Landroidx/compose/ui/graphics/vector/a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/drawscope/f;", "", "a", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "Landroidx/compose/ui/graphics/m3;", "config", "Landroidx/compose/ui/unit/v;", "size", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "b", "(IJLandroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Lkotlin/jvm/functions/Function1;)V", "target", "", "alpha", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "c", "(Landroidx/compose/ui/graphics/drawscope/f;FLandroidx/compose/ui/graphics/i2;)V", "Landroidx/compose/ui/graphics/l3;", "Landroidx/compose/ui/graphics/l3;", "e", "()Landroidx/compose/ui/graphics/l3;", "g", "(Landroidx/compose/ui/graphics/l3;)V", "f", "mCachedImage", "Landroidx/compose/ui/graphics/z1;", "Landroidx/compose/ui/graphics/z1;", "cachedCanvas", "Landroidx/compose/ui/unit/e;", "scopeDensity", "d", "Landroidx/compose/ui/unit/x;", "J", "I", "Landroidx/compose/ui/graphics/drawscope/a;", "Landroidx/compose/ui/graphics/drawscope/a;", "cacheScope", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nDrawCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawCache.kt\nandroidx/compose/ui/graphics/vector/DrawCache\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,107:1\n54#2:108\n59#2:110\n54#2:112\n59#2:114\n85#3:109\n90#3:111\n85#3:113\n90#3:115\n536#4,17:116\n57#5,4:133\n*S KotlinDebug\n*F\n+ 1 DrawCache.kt\nandroidx/compose/ui/graphics/vector/DrawCache\n*L\n70#1:108\n71#1:110\n74#1:112\n74#1:114\n70#1:109\n71#1:111\n74#1:113\n74#1:115\n82#1:116,17\n92#1:133,4\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f33023h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private l3 f33024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private z1 f33025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.e f33026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.x f33027d = androidx.compose.ui.unit.x.Ltr;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f33028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f33029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.drawscope.a f33030g;

    public a() {
        androidx.compose.ui.unit.v.f37266b.getClass();
        this.f33028e = androidx.compose.ui.unit.v.f37267c;
        m3.f32751b.getClass();
        this.f33029f = m3.b();
        this.f33030g = new androidx.compose.ui.graphics.drawscope.a();
    }

    private final void a(androidx.compose.ui.graphics.drawscope.f fVar) {
        h2.f32494b.getClass();
        long jA = h2.a();
        n1.f32781b.getClass();
        androidx.compose.ui.graphics.drawscope.f.e5(fVar, jA, 0L, 0L, 0.0f, null, null, n1.a(), 62, null);
    }

    public static /* synthetic */ void d(a aVar, androidx.compose.ui.graphics.drawscope.f fVar, float f10, i2 i2Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 1.0f;
        }
        if ((i10 & 4) != 0) {
            i2Var = null;
        }
        aVar.c(fVar, f10, i2Var);
    }

    @PublishedApi
    public static /* synthetic */ void f() {
    }

    public final void b(int i10, long j10, @qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar, @qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1) {
        this.f33026c = eVar;
        this.f33027d = xVar;
        l3 l3VarB = this.f33024a;
        z1 z1VarA = this.f33025b;
        if (l3VarB == null || z1VarA == null || ((int) (j10 >> 32)) > l3VarB.getWidth() || ((int) (j10 & 4294967295L)) > l3VarB.getHeight() || this.f33029f != i10) {
            l3VarB = n3.b((int) (j10 >> 32), (int) (4294967295L & j10), i10, false, null, 24, null);
            z1VarA = h0.a(l3VarB);
            this.f33024a = l3VarB;
            this.f33025b = z1VarA;
            this.f33029f = i10;
        }
        this.f33028e = j10;
        androidx.compose.ui.graphics.drawscope.a aVar = this.f33030g;
        long jH = androidx.compose.ui.unit.w.h(j10);
        a.C0233a c0233aS = aVar.S();
        androidx.compose.ui.unit.e eVarA = c0233aS.a();
        androidx.compose.ui.unit.x xVarB = c0233aS.b();
        z1 z1VarC = c0233aS.c();
        long jD = c0233aS.d();
        a.C0233a c0233aS2 = aVar.S();
        c0233aS2.l(eVar);
        c0233aS2.m(xVar);
        c0233aS2.k(z1VarA);
        c0233aS2.n(jH);
        z1VarA.I();
        a(aVar);
        function1.invoke(aVar);
        z1VarA.x();
        a.C0233a c0233aS3 = aVar.S();
        c0233aS3.l(eVarA);
        c0233aS3.m(xVarB);
        c0233aS3.k(z1VarC);
        c0233aS3.n(jD);
        l3VarB.b();
    }

    public final void c(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, float f10, @qd.m i2 i2Var) {
        l3 l3Var = this.f33024a;
        if (!(l3Var != null)) {
            u0.a.i("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        androidx.compose.ui.graphics.drawscope.f.J0(fVar, l3Var, 0L, this.f33028e, 0L, 0L, f10, null, i2Var, 0, 0, 858, null);
    }

    @qd.m
    public final l3 e() {
        return this.f33024a;
    }

    public final void g(@qd.m l3 l3Var) {
        this.f33024a = l3Var;
    }
}