package androidx.compose.foundation.gestures;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.g;

/* JADX INFO: compiled from: TransformGestureDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0080\u0001\u0010\u000e\u001a\u00020\f*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012`\u0010\r\u001a\\\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0003H\u0086@¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0011\u001a\u00020\t*\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0013\u001a\u00020\t*\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0015\u001a\u00020\t*\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0012\u001a\u0011\u0010\u0016\u001a\u00020\u0004*\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0019\u001a\u00020\t*\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001b\u001a\u00020\u0004*\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a1\u0010 \u001a\u00020\u0004*\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u00012\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00010\u001dH\u0000¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Landroidx/compose/ui/input/pointer/n0;", "", "panZoomLock", "Lkotlin/Function4;", "Lo0/g;", "Lkotlin/ParameterName;", "name", "centroid", "pan", "", "zoom", "rotation", "", "onGesture", "m", "(Landroidx/compose/ui/input/pointer/n0;ZLkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/pointer/s;", "k", "(Landroidx/compose/ui/input/pointer/s;)F", "b", "(J)F", "l", "j", "(Landroidx/compose/ui/input/pointer/s;)J", "useCurrent", "h", "(Landroidx/compose/ui/input/pointer/s;Z)F", "c", "(Landroidx/compose/ui/input/pointer/s;Z)J", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/f0;", "pointerInputChangeMatcher", "d", "(Landroidx/compose/ui/input/pointer/s;ZLkotlin/jvm/functions/Function1;)J", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransformGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformGestureDetector.kt\nandroidx/compose/foundation/gestures/TransformGestureDetectorKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,269:1\n134#2,2:270\n35#2,5:272\n136#2:277\n35#2,5:278\n35#2,5:288\n35#2,5:293\n65#3:283\n69#3:286\n60#4:284\n70#4:287\n23#5:285\n*S KotlinDebug\n*F\n+ 1 TransformGestureDetector.kt\nandroidx/compose/foundation/gestures/TransformGestureDetectorKt\n*L\n116#1:270,2\n116#1:272,5\n116#1:277\n131#1:278,5\n217#1:288,5\n256#1:293,5\n162#1:283\n162#1:286\n162#1:284\n162#1:287\n162#1:285\n*E\n"})
public final class t5 {

    /* JADX INFO: compiled from: TransformGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformGestureDetectorKt$detectTransformGestures$2", f = "TransformGestureDetector.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {60, 62}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "rotation", "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom", "$this$awaitEachGesture", "rotation", "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom"}, s = {"L$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1", "L$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nTransformGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformGestureDetector.kt\nandroidx/compose/foundation/gestures/TransformGestureDetectorKt$detectTransformGestures$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,269:1\n103#2:270\n35#2,5:271\n104#2:276\n35#2,5:277\n103#2:282\n35#2,5:283\n104#2:288\n*S KotlinDebug\n*F\n+ 1 TransformGestureDetector.kt\nandroidx/compose/foundation/gestures/TransformGestureDetectorKt$detectTransformGestures$2\n*L\n63#1:270\n63#1:271,5\n63#1:276\n95#1:277,5\n102#1:282\n102#1:283,5\n102#1:288\n*E\n"})
    static final class a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f9150b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f9151c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f9152d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f9153e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f9154f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f9155g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f9156h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private /* synthetic */ Object f9157i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f9158j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function4<o0.g, o0.g, Float, Float, Unit> f9159k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(boolean z10, Function4<? super o0.g, ? super o0.g, ? super Float, ? super Float, Unit> function4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9158j = z10;
            this.f9159k = function4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f9158j, this.f9159k, continuation);
            aVar.f9157i = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0094, code lost:
        
            if (r15 == r6) goto L16;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:58:0x016c  */
        /* JADX WARN: Type inference failed for: r7v10 */
        /* JADX WARN: Type inference failed for: r7v4 */
        /* JADX WARN: Type inference failed for: r7v5 */
        /* JADX WARN: Type inference failed for: r8v12 */
        /* JADX WARN: Type inference failed for: r8v3 */
        /* JADX WARN: Type inference failed for: r8v4, types: [int] */
        /* JADX WARN: Type inference failed for: r9v15 */
        /* JADX WARN: Type inference failed for: r9v3 */
        /* JADX WARN: Type inference failed for: r9v4, types: [int] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0094 -> B:17:0x0097). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int i10;
            long jW;
            float f10;
            androidx.compose.ui.input.pointer.c cVar;
            float f11;
            float f12;
            int i11;
            Object objX1;
            ?? r72;
            float f13;
            float f14;
            int i12;
            int size;
            int i13;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i14 = this.f9156h;
            float f15 = 1.0f;
            int i15 = 2;
            float f16 = 0.0f;
            boolean z10 = false;
            int i16 = 1;
            if (i14 == 0) {
                ResultKt.n(obj);
                androidx.compose.ui.input.pointer.c cVar2 = (androidx.compose.ui.input.pointer.c) this.f9157i;
                o0.g.f114490b.getClass();
                long j10 = o0.g.f114491c;
                float fG = cVar2.c().g();
                this.f9157i = cVar2;
                this.f9150b = 0.0f;
                this.f9151c = 1.0f;
                this.f9153e = j10;
                this.f9154f = 0;
                this.f9152d = fG;
                this.f9155g = 0;
                this.f9156h = 1;
                if (j5.f(cVar2, false, null, this, 2, null) != coroutineSingletons) {
                    i10 = 0;
                    jW = j10;
                    f10 = fG;
                    cVar = cVar2;
                    f11 = 1.0f;
                    f12 = 0.0f;
                    i11 = 0;
                }
                return coroutineSingletons;
            }
            if (i14 != 1) {
                if (i14 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i11 = this.f9155g;
                f10 = this.f9152d;
                i10 = this.f9154f;
                jW = this.f9153e;
                f11 = this.f9151c;
                f12 = this.f9150b;
                cVar = (androidx.compose.ui.input.pointer.c) this.f9157i;
                ResultKt.n(obj);
                objX1 = obj;
                androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) objX1;
                float f17 = f15;
                List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
                int size2 = listE.size();
                float f18 = f16;
                ?? r92 = z10;
                while (true) {
                    if (r92 >= size2) {
                        r72 = z10;
                        break;
                    }
                    if (listE.get(r92).J()) {
                        r72 = i16;
                        break;
                    }
                    r92++;
                }
                if (r72 == 0) {
                    float fL = t5.l(sVar);
                    float fK = t5.k(sVar);
                    float f19 = f11;
                    long j11 = t5.j(sVar);
                    if (i10 == 0) {
                        f14 = f19 * fL;
                        f12 += fK;
                        jW = o0.g.w(jW, j11);
                        float fH = t5.h(sVar, z10);
                        int i17 = i11;
                        float fAbs = Math.abs(1 - f14) * fH;
                        float fAbs2 = Math.abs(((3.1415927f * f12) * fH) / 180.0f);
                        float fM = o0.g.m(jW);
                        if (fAbs > f10 || fAbs2 > f10 || fM > f10) {
                            i11 = (!this.f9158j || fAbs2 >= f10) ? 0 : 1;
                            i10 = 1;
                        } else {
                            i11 = i17;
                        }
                    } else {
                        f14 = f19;
                    }
                    if (i10 != 0) {
                        z10 = false;
                        long jC = t5.c(sVar, false);
                        if (i11 != 0) {
                            fK = f18;
                        }
                        if (fK == f18 && fL == f17) {
                            o0.g.f114490b.getClass();
                            i12 = i11;
                            f13 = f10;
                            if (!o0.g.l(j11, o0.g.f114491c)) {
                            }
                            List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
                            size = listE2.size();
                            for (i13 = 0; i13 < size; i13++) {
                                androidx.compose.ui.input.pointer.f0 f0Var = listE2.get(i13);
                                if (androidx.compose.ui.input.pointer.t.p(f0Var)) {
                                    f0Var.a();
                                }
                            }
                        } else {
                            i12 = i11;
                            f13 = f10;
                        }
                        this.f9159k.H(o0.g.d(jC), o0.g.d(j11), new Float(fL), new Float(fK));
                        List<androidx.compose.ui.input.pointer.f0> listE22 = sVar.e();
                        size = listE22.size();
                        while (i13 < size) {
                        }
                    } else {
                        i12 = i11;
                        f13 = f10;
                        z10 = false;
                    }
                    i11 = i12;
                    f11 = f14;
                } else {
                    f13 = f10;
                }
                if (r72 == 0) {
                    List<androidx.compose.ui.input.pointer.f0> listE3 = sVar.e();
                    int size3 = listE3.size();
                    for (?? r82 = z10; r82 < size3; r82++) {
                        if (listE3.get(r82).z()) {
                            f15 = f17;
                            f16 = f18;
                            f10 = f13;
                            i15 = 2;
                            i16 = 1;
                        }
                    }
                }
                return Unit.f107790a;
            }
            i11 = this.f9155g;
            f10 = this.f9152d;
            i10 = this.f9154f;
            jW = this.f9153e;
            f11 = this.f9151c;
            f12 = this.f9150b;
            cVar = (androidx.compose.ui.input.pointer.c) this.f9157i;
            ResultKt.n(obj);
            this.f9157i = cVar;
            this.f9150b = f12;
            this.f9151c = f11;
            this.f9153e = jW;
            this.f9154f = i10;
            this.f9152d = f10;
            this.f9155g = i11;
            this.f9156h = i15;
            objX1 = androidx.compose.ui.input.pointer.c.x1(cVar, null, this, i16, null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
            return ((a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    private static final float b(long j10) {
        if (Float.intBitsToFloat((int) (j10 >> 32)) == 0.0f && Float.intBitsToFloat((int) (j10 & 4294967295L)) == 0.0f) {
            return 0.0f;
        }
        return ((-((float) Math.atan2(Float.intBitsToFloat(r0), Float.intBitsToFloat((int) (j10 & 4294967295L))))) * 180.0f) / 3.1415927f;
    }

    public static final long c(@qd.l androidx.compose.ui.input.pointer.s sVar, boolean z10) {
        return d(sVar, z10, new s5());
    }

    public static final long d(@qd.l androidx.compose.ui.input.pointer.s sVar, boolean z10, @qd.l Function1<? super androidx.compose.ui.input.pointer.f0, Boolean> function1) {
        o0.g.f114490b.getClass();
        long jW = o0.g.f114491c;
        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
        int size = listE.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            androidx.compose.ui.input.pointer.f0 f0Var = listE.get(i11);
            if (function1.invoke(f0Var).booleanValue()) {
                jW = o0.g.w(jW, z10 ? f0Var.x() : f0Var.B());
                i10++;
            }
        }
        if (i10 != 0) {
            return o0.g.j(jW, i10);
        }
        o0.g.f114490b.getClass();
        return o0.g.f114493e;
    }

    public static /* synthetic */ long e(androidx.compose.ui.input.pointer.s sVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return c(sVar, z10);
    }

    public static /* synthetic */ long f(androidx.compose.ui.input.pointer.s sVar, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return d(sVar, z10, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(androidx.compose.ui.input.pointer.f0 f0Var) {
        return f0Var.z() && f0Var.C();
    }

    public static final float h(@qd.l androidx.compose.ui.input.pointer.s sVar, boolean z10) {
        long jC = c(sVar, z10);
        o0.g.f114490b.getClass();
        float fM = 0.0f;
        if (o0.g.l(jC, o0.g.f114493e)) {
            return 0.0f;
        }
        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
        int size = listE.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            androidx.compose.ui.input.pointer.f0 f0Var = listE.get(i11);
            if (f0Var.z() && f0Var.C()) {
                i10++;
                fM = o0.g.m(o0.g.v(z10 ? f0Var.x() : f0Var.B(), jC)) + fM;
            }
        }
        return fM / i10;
    }

    public static /* synthetic */ float i(androidx.compose.ui.input.pointer.s sVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return h(sVar, z10);
    }

    public static final long j(@qd.l androidx.compose.ui.input.pointer.s sVar) {
        long jC = c(sVar, true);
        g.a aVar = o0.g.f114490b;
        aVar.getClass();
        if (!o0.g.l(jC, o0.g.f114493e)) {
            return o0.g.v(jC, c(sVar, false));
        }
        aVar.getClass();
        return o0.g.f114491c;
    }

    public static final float k(@qd.l androidx.compose.ui.input.pointer.s sVar) {
        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
        int size = listE.size();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = 1;
            if (i10 >= size) {
                break;
            }
            androidx.compose.ui.input.pointer.f0 f0Var = listE.get(i10);
            if (!f0Var.C() || !f0Var.z()) {
                i12 = 0;
            }
            i11 += i12;
            i10++;
        }
        if (i11 < 2) {
            return 0.0f;
        }
        long jC = c(sVar, true);
        long jC2 = c(sVar, false);
        List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
        int size2 = listE2.size();
        float f10 = 0.0f;
        float f11 = 0.0f;
        for (int i13 = 0; i13 < size2; i13++) {
            androidx.compose.ui.input.pointer.f0 f0Var2 = listE2.get(i13);
            if (f0Var2.z() && f0Var2.C()) {
                long jX = f0Var2.x();
                long jV = o0.g.v(f0Var2.B(), jC2);
                long jV2 = o0.g.v(jX, jC);
                float fB = b(jV2) - b(jV);
                float fM = o0.g.m(o0.g.w(jV2, jV)) / 2.0f;
                if (fB > 180.0f) {
                    fB -= 360.0f;
                } else if (fB < -180.0f) {
                    fB += 360.0f;
                }
                f11 += fB * fM;
                f10 += fM;
            }
        }
        if (f10 == 0.0f) {
            return 0.0f;
        }
        return f11 / f10;
    }

    public static final float l(@qd.l androidx.compose.ui.input.pointer.s sVar) {
        float fH = h(sVar, true);
        float fH2 = h(sVar, false);
        if (fH == 0.0f || fH2 == 0.0f) {
            return 1.0f;
        }
        return fH / fH2;
    }

    @qd.m
    public static final Object m(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, boolean z10, @qd.l Function4<? super o0.g, ? super o0.g, ? super Float, ? super Float, Unit> function4, @qd.l Continuation<? super Unit> continuation) {
        Object objE = z2.e(n0Var, new a(z10, function4, null), continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }

    public static /* synthetic */ Object n(androidx.compose.ui.input.pointer.n0 n0Var, boolean z10, Function4 function4, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return m(n0Var, z10, function4, continuation);
    }
}