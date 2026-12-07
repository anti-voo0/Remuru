package androidx.compose.ui.draw;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.f3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DrawModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJH\u0010\u0014\u001a\u00020\u0011*\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012¢\u0006\u0004\b\u0014\u0010\u0015J&\u0010\u0018\u001a\u00020\u00172\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012¢\u0006\u0004\b\u0018\u0010\u0019J&\u0010\u001a\u001a\u00020\u00172\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012¢\u0006\u0004\b\u001a\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010)\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u00100\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u00109\u001a\n\u0012\u0004\u0012\u000202\u0018\u0001018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0011\u0010\u000e\u001a\u00020:8F¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0011\u0010\f\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010\n\u001a\u00020?8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010@R\u0014\u0010B\u001a\u00020?8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010@¨\u0006C"}, d2 = {"Landroidx/compose/ui/draw/k;", "Landroidx/compose/ui/unit/e;", "<init>", "()V", "Landroidx/compose/ui/graphics/layer/c;", "G", "()Landroidx/compose/ui/graphics/layer/c;", "Landroidx/compose/ui/graphics/shadow/m;", "L", "()Landroidx/compose/ui/graphics/shadow/m;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/v;", "size", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/c;", "", "Lkotlin/ExtensionFunctionType;", "block", "P", "(Landroidx/compose/ui/graphics/layer/c;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;JLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/drawscope/f;", "Landroidx/compose/ui/draw/r;", "M", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draw/r;", "O", "Landroidx/compose/ui/draw/h;", "a", "Landroidx/compose/ui/draw/h;", "i", "()Landroidx/compose/ui/draw/h;", "T", "(Landroidx/compose/ui/draw/h;)V", "cacheParams", "b", "Landroidx/compose/ui/draw/r;", "w", "()Landroidx/compose/ui/draw/r;", "Y", "(Landroidx/compose/ui/draw/r;)V", "drawResult", "c", "Landroidx/compose/ui/graphics/drawscope/c;", "o", "()Landroidx/compose/ui/graphics/drawscope/c;", "W", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "contentDrawScope", "Lkotlin/Function0;", "Landroidx/compose/ui/graphics/f3;", "d", "Lkotlin/jvm/functions/Function0;", "z", "()Lkotlin/jvm/functions/Function0;", "Z", "(Lkotlin/jvm/functions/Function0;)V", "graphicsContextProvider", "Lo0/n;", "e", "()J", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "", "()F", "s0", "fontScale", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nDrawModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/CacheDrawScope\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,475:1\n1#2:476\n*E\n"})
public final class k implements androidx.compose.ui.unit.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f31956e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private h f31957a = w.f31980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private r f31958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.drawscope.c f31959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Function0<? extends f3> f31960d;

    /* JADX INFO: compiled from: DrawModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/c;", "", "d", "(Landroidx/compose/ui/graphics/drawscope/c;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<androidx.compose.ui.graphics.drawscope.c, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.graphics.drawscope.f, Unit> f31961b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1) {
            super(1);
            this.f31961b = function1;
        }

        public final void d(androidx.compose.ui.graphics.drawscope.c cVar) {
            this.f31961b.invoke(cVar);
            cVar.d6();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.drawscope.c cVar) {
            d(cVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: DrawModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "", "d", "(Landroidx/compose/ui/graphics/drawscope/f;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<androidx.compose.ui.graphics.drawscope.f, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.graphics.drawscope.c, Unit> f31962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.drawscope.c f31963c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.unit.e f31964d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.unit.x f31965e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.unit.e f31966f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.unit.x f31967g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super androidx.compose.ui.graphics.drawscope.c, Unit> function1, androidx.compose.ui.graphics.drawscope.c cVar, androidx.compose.ui.unit.e eVar, androidx.compose.ui.unit.x xVar, androidx.compose.ui.unit.e eVar2, androidx.compose.ui.unit.x xVar2) {
            super(1);
            this.f31962b = function1;
            this.f31963c = cVar;
            this.f31964d = eVar;
            this.f31965e = xVar;
            this.f31966f = eVar2;
            this.f31967g = xVar2;
        }

        public final void d(androidx.compose.ui.graphics.drawscope.f fVar) {
            androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
            androidx.compose.ui.unit.e eVar = this.f31964d;
            androidx.compose.ui.unit.x xVar = this.f31965e;
            dVarJ5.f(eVar);
            dVarJ5.d(xVar);
            try {
                this.f31962b.invoke(this.f31963c);
            } finally {
                androidx.compose.ui.graphics.drawscope.d dVarJ52 = fVar.j5();
                androidx.compose.ui.unit.e eVar2 = this.f31966f;
                androidx.compose.ui.unit.x xVar2 = this.f31967g;
                dVarJ52.f(eVar2);
                dVarJ52.d(xVar2);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.drawscope.f fVar) {
            d(fVar);
            return Unit.f107790a;
        }
    }

    public static void S(k kVar, androidx.compose.ui.graphics.layer.c cVar, androidx.compose.ui.unit.e eVar, androidx.compose.ui.unit.x xVar, long j10, Function1 function1, int i10, Object obj) {
        androidx.compose.ui.unit.e eVar2 = eVar;
        if ((i10 & 1) != 0) {
            eVar2 = kVar;
        }
        if ((i10 & 2) != 0) {
            xVar = kVar.f31957a.getLayoutDirection();
        }
        if ((i10 & 4) != 0) {
            j10 = androidx.compose.ui.unit.w.g(kVar.f31957a.e());
        }
        kVar.P(cVar, eVar2, xVar, j10, function1);
    }

    @qd.l
    public final androidx.compose.ui.graphics.layer.c G() {
        Function0<? extends f3> function0 = this.f31960d;
        Intrinsics.m(function0);
        return function0.invoke().b();
    }

    @qd.l
    public final androidx.compose.ui.graphics.shadow.m L() {
        Function0<? extends f3> function0 = this.f31960d;
        Intrinsics.m(function0);
        return function0.invoke().a();
    }

    @qd.l
    public final r M(@qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1) {
        return O(new a(function1));
    }

    @qd.l
    public final r O(@qd.l Function1<? super androidx.compose.ui.graphics.drawscope.c, Unit> function1) {
        r rVar = new r(function1);
        this.f31958b = rVar;
        return rVar;
    }

    public final void P(@qd.l androidx.compose.ui.graphics.layer.c cVar, @qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar, long j10, @qd.l Function1<? super androidx.compose.ui.graphics.drawscope.c, Unit> function1) {
        androidx.compose.ui.graphics.drawscope.c cVar2 = this.f31959c;
        Intrinsics.m(cVar2);
        cVar2.M4(cVar, j10, new b(function1, cVar2, eVar, xVar, cVar2.j5().a(), cVar2.j5().getLayoutDirection()));
    }

    public final void T(@qd.l h hVar) {
        this.f31957a = hVar;
    }

    public final void W(@qd.m androidx.compose.ui.graphics.drawscope.c cVar) {
        this.f31959c = cVar;
    }

    public final void Y(@qd.m r rVar) {
        this.f31958b = rVar;
    }

    public final void Z(@qd.m Function0<? extends f3> function0) {
        this.f31960d = function0;
    }

    @Override // androidx.compose.ui.unit.e
    public float a() {
        return this.f31957a.a().a();
    }

    public final long e() {
        return this.f31957a.e();
    }

    @qd.l
    public final androidx.compose.ui.unit.x getLayoutDirection() {
        return this.f31957a.getLayoutDirection();
    }

    @qd.l
    public final h i() {
        return this.f31957a;
    }

    @qd.m
    public final androidx.compose.ui.graphics.drawscope.c o() {
        return this.f31959c;
    }

    @Override // androidx.compose.ui.unit.o
    public float s0() {
        return this.f31957a.a().s0();
    }

    @qd.m
    public final r w() {
        return this.f31958b;
    }

    @qd.m
    public final Function0<f3> z() {
        return this.f31960d;
    }
}