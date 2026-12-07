package u;

import androidx.compose.animation.f1;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.c1;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.drawscope.n;
import androidx.compose.ui.graphics.g2;
import androidx.compose.ui.graphics.m4;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.y3;
import androidx.media3.extractor.ts.c0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.j;
import o0.l;
import qd.m;

/* JADX INFO: compiled from: BorderLogic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b\u0005\u0010\u0006J>\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00112\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J0\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J0\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJM\u0010\"\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u000f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R)\u00102\u001a\u0015\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e¢\u0006\u0002\b\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lu/f;", "", "<init>", "()V", "", "q", "()F", "Landroidx/compose/ui/graphics/x1;", "brush", "Lkotlin/Function0;", "Landroidx/compose/ui/graphics/layer/c;", "graphicsLayerProvider", "Landroidx/compose/ui/graphics/y3$a;", "outline", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/f;", "", "Lkotlin/ExtensionFunctionType;", "f", "(Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/y3$a;)Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/graphics/d4;", "p", "()Landroidx/compose/ui/graphics/d4;", "Landroidx/compose/ui/graphics/y3$c;", "k", "(Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/y3$c;)Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/graphics/y3$b;", "i", "(Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/y3$b;)Lkotlin/jvm/functions/Function1;", "drawScope", "width", "Landroidx/compose/ui/graphics/y3;", "Lo0/g;", "offset", "n", "(Landroidx/compose/ui/graphics/drawscope/f;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/y3;J)V", "a", "Landroidx/compose/ui/graphics/d4;", "borderPath", "b", "Lkotlin/jvm/functions/Function0;", "borderWidth", "c", "Landroidx/compose/ui/graphics/x1;", "lastBrush", "d", "Landroidx/compose/ui/graphics/y3;", "lastOutline", "e", "Lkotlin/jvm/functions/Function1;", "drawBorder", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nBorderLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BorderLogic.kt\nandroidx/compose/foundation/border/BorderLogic\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 6 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 10 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 11 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 12 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n*L\n1#1,337:1\n123#1:390\n123#1:398\n123#1:440\n123#1:441\n65#2:338\n69#2:341\n60#3:339\n70#3:342\n80#3:357\n60#3:363\n70#3:366\n53#3,3:400\n53#3,3:404\n60#3:408\n53#3,3:421\n53#3,3:425\n53#3,3:433\n53#3,3:437\n53#3,3:443\n53#3,3:453\n23#4:340\n23#4:364\n23#4:409\n120#5,7:343\n120#5,3:359\n167#5,6:367\n249#5,14:373\n124#5,3:387\n120#5,7:391\n209#5:410\n249#5,9:411\n259#5,4:428\n57#6,6:350\n57#6,6:446\n30#7:356\n1#8:358\n57#9:362\n61#9:365\n30#10:399\n30#10:420\n30#10:432\n30#10:442\n33#11:403\n33#11:424\n33#11:436\n33#11:452\n48#12:407\n*S KotlinDebug\n*F\n+ 1 BorderLogic.kt\nandroidx/compose/foundation/border/BorderLogic\n*L\n149#1:390\n199#1:398\n258#1:440\n276#1:441\n119#1:338\n119#1:341\n119#1:339\n119#1:342\n146#1:357\n173#1:363\n173#1:366\n210#1:400,3\n211#1:404,3\n215#1:408\n229#1:421,3\n230#1:425,3\n243#1:433,3\n245#1:437,3\n286#1:443,3\n292#1:453,3\n119#1:340\n173#1:364\n215#1:409\n119#1:343,7\n160#1:359,3\n173#1:367,6\n173#1:373,14\n160#1:387,3\n156#1:391,7\n220#1:410\n220#1:411,9\n220#1:428,4\n146#1:350,6\n292#1:446,6\n146#1:356\n173#1:362\n173#1:365\n210#1:399\n229#1:420\n243#1:432\n286#1:442\n211#1:403\n230#1:424\n245#1:436\n292#1:452\n215#1:407\n*E\n"})
public final class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f118870f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m
    private d4 f118871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private Function0<Float> f118872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private x1 f118873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private y3 f118874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m
    private Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> f118875e;

    @d0.d
    public f() {
    }

    private final Function1<androidx.compose.ui.graphics.drawscope.f, Unit> f(final x1 x1Var, final Function0<androidx.compose.ui.graphics.layer.c> function0, final y3.a aVar) {
        final j bounds = aVar.b().getBounds();
        final float fW = bounds.w();
        final d4 d4VarP = p();
        d4VarP.reset();
        d4.s(d4VarP, bounds, null, 2, null);
        d4 d4VarB = aVar.b();
        m4.f32758b.getClass();
        d4VarP.V(d4VarP, d4VarB, m4.f32759c);
        final long jCeil = (((long) ((int) Math.ceil(bounds.x() - bounds.t()))) << 32) | (((long) ((int) Math.ceil(bounds.j() - bounds.B()))) & 4294967295L);
        return new Function1() { // from class: u.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return f.g(this.f118862a, fW, aVar, x1Var, function0, bounds, jCeil, d4VarP, (androidx.compose.ui.graphics.drawscope.f) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(f fVar, float f10, final y3.a aVar, final x1 x1Var, Function0 function0, final j jVar, long j10, final d4 d4Var, androidx.compose.ui.graphics.drawscope.f fVar2) {
        Function0<Float> function02 = fVar.f118872b;
        Intrinsics.m(function02);
        float fFloatValue = ((Number) function02.invoke()).floatValue();
        final float f11 = fFloatValue < 0.0f ? 0.0f : fFloatValue;
        if (2 * f11 > f10) {
            androidx.compose.ui.graphics.drawscope.f.Q4(fVar2, aVar.b(), x1Var, 0.0f, null, null, 0, 60, null);
        } else {
            androidx.compose.ui.graphics.layer.c cVar = (androidx.compose.ui.graphics.layer.c) function0.invoke();
            androidx.compose.ui.graphics.layer.b.f32593b.getClass();
            cVar.b0(androidx.compose.ui.graphics.layer.b.f32595d);
            float fT = jVar.t();
            float fB = jVar.B();
            fVar2.j5().j().c(fT, fB);
            try {
                fVar2.M4(cVar, j10, new Function1() { // from class: u.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return f.h(jVar, aVar, x1Var, f11, d4Var, (androidx.compose.ui.graphics.drawscope.f) obj);
                    }
                });
                androidx.compose.ui.graphics.layer.e.a(fVar2, cVar);
            } finally {
                fVar2.j5().j().c(-fT, -fB);
            }
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(j jVar, y3.a aVar, x1 x1Var, float f10, d4 d4Var, androidx.compose.ui.graphics.drawscope.f fVar) {
        float f11 = -jVar.t();
        float f12 = -jVar.B();
        fVar.j5().j().c(f11, f12);
        try {
            androidx.compose.ui.graphics.drawscope.f.Q4(fVar, aVar.b(), x1Var, 0.0f, new n(f10 * 2, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
            float f13 = 1;
            float fIntBitsToFloat = (Float.intBitsToFloat((int) (fVar.e() >> 32)) + f13) / Float.intBitsToFloat((int) (fVar.e() >> 32));
            float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (fVar.e() & 4294967295L)) + f13) / Float.intBitsToFloat((int) (fVar.e() & 4294967295L));
            long jD0 = fVar.d0();
            androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
            long jE = dVarJ5.e();
            dVarJ5.g().I();
            try {
                dVarJ5.j().g(fIntBitsToFloat, fIntBitsToFloat2, jD0);
                n1.f32781b.getClass();
                androidx.compose.ui.graphics.drawscope.f.Q4(fVar, d4Var, x1Var, 0.0f, null, null, n1.f32782c, 28, null);
                fVar.j5().j().c(-f11, -f12);
                return Unit.f107790a;
            } finally {
                dVarJ5.g().x();
                dVarJ5.h(jE);
            }
        } catch (Throwable th) {
            fVar.j5().j().c(-f11, -f12);
            throw th;
        }
    }

    private final Function1<androidx.compose.ui.graphics.drawscope.f, Unit> i(final x1 x1Var, y3.b bVar) {
        final j jVarB = bVar.b();
        return new Function1() { // from class: u.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return f.j(this.f118859a, jVarB, x1Var, (androidx.compose.ui.graphics.drawscope.f) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(f fVar, j jVar, x1 x1Var, androidx.compose.ui.graphics.drawscope.f fVar2) {
        long jFloatToRawIntBits;
        long jFloatToRawIntBits2;
        Function0<Float> function0 = fVar.f118872b;
        Intrinsics.m(function0);
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        float f10 = fFloatValue < 0.0f ? 0.0f : fFloatValue;
        float f11 = 2;
        boolean z10 = f10 * f11 > jVar.w();
        if (z10) {
            jFloatToRawIntBits = jVar.E();
        } else {
            float f12 = f10 / f11;
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(jVar.B() + f12)) & 4294967295L) | (((long) Float.floatToRawIntBits(jVar.t() + f12)) << 32);
        }
        long j10 = jFloatToRawIntBits;
        if (z10) {
            jFloatToRawIntBits2 = jVar.z();
        } else {
            jFloatToRawIntBits2 = (4294967295L & ((long) Float.floatToRawIntBits((jVar.j() - jVar.B()) - f10))) | (((long) Float.floatToRawIntBits((jVar.x() - jVar.t()) - f10)) << 32);
        }
        androidx.compose.ui.graphics.drawscope.f.d4(fVar2, x1Var, j10, jFloatToRawIntBits2, 0.0f, z10 ? androidx.compose.ui.graphics.drawscope.m.f32414b : new n(f10, 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
        return Unit.f107790a;
    }

    private final Function1<androidx.compose.ui.graphics.drawscope.f, Unit> k(final x1 x1Var, y3.c cVar) {
        final l lVarB = cVar.b();
        if (o0.m.q(lVarB)) {
            return new Function1() { // from class: u.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f.l(this.f118850a, lVarB, x1Var, (androidx.compose.ui.graphics.drawscope.f) obj);
                }
            };
        }
        final d4 d4VarP = p();
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.f108333a = Float.NaN;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        return new Function1() { // from class: u.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return f.m(this.f118853a, lVarB, floatRef, objectRef, d4VarP, x1Var, (androidx.compose.ui.graphics.drawscope.f) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(f fVar, l lVar, x1 x1Var, androidx.compose.ui.graphics.drawscope.f fVar2) {
        Function0<Float> function0 = fVar.f118872b;
        Intrinsics.m(function0);
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        float f10 = fFloatValue < 0.0f ? 0.0f : fFloatValue;
        float f11 = 2;
        float f12 = f10 / f11;
        boolean z10 = f11 * f10 > o0.m.j(lVar);
        long jT = lVar.t();
        n nVar = new n(f10, 0.0f, 0, 0, null, 30, null);
        if (z10) {
            androidx.compose.ui.graphics.drawscope.f.lb(fVar2, x1Var, (((long) Float.floatToRawIntBits(lVar.q())) << 32) | (((long) Float.floatToRawIntBits(lVar.s())) & 4294967295L), (((long) Float.floatToRawIntBits(lVar.v())) << 32) | (((long) Float.floatToRawIntBits(lVar.p())) & 4294967295L), jT, 0.0f, null, null, 0, c0.A, null);
        } else if (Float.intBitsToFloat((int) (jT >> 32)) < f12) {
            float fQ = lVar.q() + f10;
            float fS = lVar.s() + f10;
            float fR = lVar.r() - f10;
            float fM = lVar.m() - f10;
            g2.f32486b.getClass();
            int i10 = g2.f32487c;
            androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar2.j5();
            long jE = dVarJ5.e();
            dVarJ5.g().I();
            try {
                dVarJ5.j().b(fQ, fS, fR, fM, i10);
                androidx.compose.ui.graphics.drawscope.f.lb(fVar2, x1Var, (((long) Float.floatToRawIntBits(lVar.q())) << 32) | (((long) Float.floatToRawIntBits(lVar.s())) & 4294967295L), (((long) Float.floatToRawIntBits(lVar.v())) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(lVar.p()))), jT, 0.0f, null, null, 0, c0.A, null);
            } finally {
                f1.a(dVarJ5, jE);
            }
        } else {
            androidx.compose.ui.graphics.drawscope.f.lb(fVar2, x1Var, (((long) Float.floatToRawIntBits(lVar.q() + f12)) << 32) | (((long) Float.floatToRawIntBits(lVar.s() + f12)) & 4294967295L), (((long) Float.floatToRawIntBits(lVar.v() - f10)) << 32) | (((long) Float.floatToRawIntBits(lVar.p() - f10)) & 4294967295L), g.e(jT, f12), 0.0f, nVar, null, 0, 208, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(f fVar, l lVar, Ref.FloatRef floatRef, Ref.ObjectRef objectRef, d4 d4Var, x1 x1Var, androidx.compose.ui.graphics.drawscope.f fVar2) {
        Function0<Float> function0 = fVar.f118872b;
        Intrinsics.m(function0);
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        if (fFloatValue < 0.0f) {
            fFloatValue = 0.0f;
        }
        boolean z10 = ((float) 2) * fFloatValue > o0.m.j(lVar);
        if (floatRef.f108333a != fFloatValue) {
            g.a(d4Var, lVar, fFloatValue, z10);
            objectRef.f108336a = d4Var;
            floatRef.f108333a = fFloatValue;
        }
        Object obj = objectRef.f108336a;
        Intrinsics.m(obj);
        androidx.compose.ui.graphics.drawscope.f.Q4(fVar2, (d4) obj, x1Var, 0.0f, null, null, 0, 60, null);
        return Unit.f107790a;
    }

    public static void o(f fVar, androidx.compose.ui.graphics.drawscope.f fVar2, Function0 function0, x1 x1Var, Function0 function02, y3 y3Var, long j10, int i10, Object obj) {
        long jC;
        if ((i10 & 32) != 0) {
            o0.g.f114490b.getClass();
            jC = o0.g.c();
        } else {
            jC = j10;
        }
        fVar.n(fVar2, function0, x1Var, function02, y3Var, jC);
    }

    private final d4 p() {
        d4 d4Var = this.f118871a;
        if (d4Var != null) {
            return d4Var;
        }
        d4 d4VarA = c1.a();
        this.f118871a = d4VarA;
        return d4VarA;
    }

    private final float q() {
        Function0<Float> function0 = this.f118872b;
        Intrinsics.m(function0);
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        if (fFloatValue < 0.0f) {
            return 0.0f;
        }
        return fFloatValue;
    }

    public final void n(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, @qd.l Function0<Float> function0, @qd.l x1 x1Var, @qd.l Function0<androidx.compose.ui.graphics.layer.c> function02, @qd.l y3 y3Var, long j10) {
        Function1<androidx.compose.ui.graphics.drawscope.f, Unit> function1I;
        this.f118872b = function0;
        if (!Intrinsics.g(x1Var, this.f118873c) || !Intrinsics.g(y3Var, this.f118874d) || this.f118875e == null) {
            this.f118873c = x1Var;
            this.f118874d = y3Var;
            if (y3Var instanceof y3.a) {
                function1I = f(x1Var, function02, (y3.a) y3Var);
            } else if (y3Var instanceof y3.c) {
                function1I = k(x1Var, (y3.c) y3Var);
            } else {
                if (!(y3Var instanceof y3.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                function1I = i(x1Var, (y3.b) y3Var);
            }
            this.f118875e = function1I;
        }
        o0.g.f114490b.getClass();
        if (o0.g.l(j10, o0.g.c())) {
            Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1 = this.f118875e;
            Intrinsics.m(function1);
            function1.invoke(fVar);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & j10));
        fVar.j5().j().c(fIntBitsToFloat, fIntBitsToFloat2);
        try {
            Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function12 = this.f118875e;
            Intrinsics.m(function12);
            function12.invoke(fVar);
        } finally {
            fVar.j5().j().c(-fIntBitsToFloat, -fIntBitsToFloat2);
        }
    }
}