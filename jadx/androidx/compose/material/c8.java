package androidx.compose.material;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DragGestureDetectorCopy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a^\u0010\u000e\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u000326\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0005H\u0080@¢\u0006\u0004\b\u000e\u0010\u000f\u001aT\u0010\u0013\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u00052\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\u0010H\u0082H¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0017\u001a\u00020\u0016*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u001a\u001a\u00020\n*\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001d\"\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001d\"\u0014\u0010 \u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001d¨\u0006!"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "Landroidx/compose/ui/input/pointer/e0;", "pointerId", "Landroidx/compose/ui/input/pointer/t0;", "pointerType", "Lkotlin/Function2;", "Landroidx/compose/ui/input/pointer/f0;", "Lkotlin/ParameterName;", "name", "change", "", "overSlop", "", "onPointerSlopReached", "a", "(Landroidx/compose/ui/input/pointer/c;JILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lo0/g;", "getDragDirectionValue", "b", "(Landroidx/compose/ui/input/pointer/c;JILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/pointer/s;", "", "c", "(Landroidx/compose/ui/input/pointer/s;J)Z", "Landroidx/compose/ui/platform/l5;", "d", "(Landroidx/compose/ui/platform/l5;I)F", "Landroidx/compose/ui/unit/i;", "F", "mouseSlop", "defaultTouchSlop", "mouseToTouchSlopRatio", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDragGestureDetectorCopy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetectorCopy.kt\nandroidx/compose/material/DragGestureDetectorCopyKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,116:1\n54#1,10:117\n64#1,4:136\n68#1,11:147\n79#1,18:161\n117#2,2:127\n34#2,6:129\n119#2:135\n34#2,6:140\n119#2:146\n117#2,2:179\n34#2,6:181\n119#2:187\n117#2,2:188\n34#2,6:190\n119#2:196\n117#2,2:197\n34#2,6:199\n119#2:205\n65#3:158\n60#4:159\n22#5:160\n118#6:206\n113#6:207\n63#7:208\n*S KotlinDebug\n*F\n+ 1 DragGestureDetectorCopy.kt\nandroidx/compose/material/DragGestureDetectorCopyKt\n*L\n41#1:117,10\n41#1:136,4\n41#1:147,11\n41#1:161,18\n41#1:127,2\n41#1:129,6\n41#1:135\n41#1:140,6\n41#1:146\n63#1:179,2\n63#1:181,6\n63#1:187\n67#1:188,2\n67#1:190,6\n67#1:196\n104#1:197,2\n104#1:199,6\n104#1:205\n45#1:158\n45#1:159\n45#1:160\n106#1:206\n107#1:207\n108#1:208\n*E\n"})
public final class c8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f16480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f16481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f16482c;

    /* JADX INFO: compiled from: DragGestureDetectorCopy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.DragGestureDetectorCopyKt", f = "DragGestureDetectorCopy.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {125, org.objectweb.asm.w.f117641a3}, m = "awaitHorizontalPointerSlopOrCancellation-gDDlDlE", n = {"onPointerSlopReached", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "touchSlop$iv", "totalPositionChange$iv", "onPointerSlopReached", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "dragEvent$iv", "touchSlop$iv", "totalPositionChange$iv"}, s = {"L$0", "L$1", "L$2", "F$0", "F$1", "L$0", "L$1", "L$2", "L$3", "F$0", "F$1"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f16483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f16484b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f16485c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f16486d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f16487e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f16488f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f16489g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f16490h;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f16489g = obj;
            this.f16490h |= Integer.MIN_VALUE;
            return c8.a(null, 0L, 0, null, this);
        }
    }

    static {
        float f10 = (float) 0.125d;
        f16480a = f10;
        float f11 = 18;
        f16481b = f11;
        f16482c = f10 / f11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x016b, code lost:
    
        if (r5.J() == false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x011f -> B:47:0x0127). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0165 -> B:55:0x0167). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0183 -> B:48:0x0129). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(@qd.l androidx.compose.ui.input.pointer.c cVar, long j10, int i10, @qd.l Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function2, @qd.l Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
        a aVar;
        androidx.compose.ui.input.pointer.c cVar2;
        Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function22;
        Ref.LongRef longRef;
        a aVar2;
        float f10;
        float fIntBitsToFloat;
        Ref.LongRef longRef2;
        a aVar3;
        androidx.compose.ui.input.pointer.f0 f0Var;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        androidx.compose.ui.input.pointer.f0 f0Var3;
        int i11;
        Object objX1;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i12 = aVar.f16490h;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                aVar.f16490h = i12 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f16489g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = aVar.f16490h;
        int i14 = 1;
        if (i13 == 0) {
            ResultKt.n(obj);
            if (!c(cVar.Z8(), j10)) {
                float fD = d(cVar.c(), i10);
                Ref.LongRef longRef3 = new Ref.LongRef();
                longRef3.f108335a = j10;
                cVar2 = cVar;
                function22 = function2;
                longRef = longRef3;
                aVar2 = aVar;
                f10 = fD;
                fIntBitsToFloat = 0.0f;
                aVar2.f16483a = function22;
                aVar2.f16484b = cVar2;
                aVar2.f16485c = longRef;
                aVar2.f16486d = null;
                aVar2.f16487e = f10;
                aVar2.f16488f = fIntBitsToFloat;
                aVar2.f16490h = i14;
                objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, null, aVar2, i14, null);
                if (objX1 != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return null;
        }
        if (i13 == 1) {
            float f11 = aVar.f16488f;
            float f12 = aVar.f16487e;
            Ref.LongRef longRef4 = (Ref.LongRef) aVar.f16485c;
            androidx.compose.ui.input.pointer.c cVar3 = (androidx.compose.ui.input.pointer.c) aVar.f16484b;
            Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function23 = (Function2) aVar.f16483a;
            ResultKt.n(obj);
            a aVar4 = aVar;
            float f13 = f11;
            cVar2 = cVar3;
            aVar3 = aVar4;
            float f14 = f12;
            function22 = function23;
            longRef2 = longRef4;
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) obj;
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            int size = listE.size();
            int i15 = 0;
            while (true) {
                if (i15 < size) {
                    f0Var = null;
                    break;
                }
                f0Var = listE.get(i15);
                i11 = i15;
                if (androidx.compose.ui.input.pointer.e0.d(f0Var.u(), longRef2.f108335a)) {
                    break;
                }
                i15 = i11 + 1;
            }
            Intrinsics.m(f0Var);
            androidx.compose.ui.input.pointer.f0 f0Var4 = f0Var;
            if (!f0Var4.J()) {
                if (!androidx.compose.ui.input.pointer.t.e(f0Var4)) {
                    fIntBitsToFloat = (Float.intBitsToFloat((int) (f0Var4.x() >> 32)) - Float.intBitsToFloat((int) (f0Var4.B() >> 32))) + f13;
                    if (Math.abs(fIntBitsToFloat) < f14) {
                        androidx.compose.ui.input.pointer.u uVar = androidx.compose.ui.input.pointer.u.Final;
                        aVar3.f16483a = function22;
                        aVar3.f16484b = cVar2;
                        aVar3.f16485c = longRef2;
                        aVar3.f16486d = f0Var4;
                        aVar3.f16487e = f14;
                        aVar3.f16488f = fIntBitsToFloat;
                        aVar3.f16490h = 2;
                        if (cVar2.W8(uVar, aVar3) != coroutineSingletons) {
                            f10 = f14;
                            f0Var2 = f0Var4;
                        }
                        return coroutineSingletons;
                    }
                    function22.invoke(f0Var4, new Float(fIntBitsToFloat - (Math.signum(fIntBitsToFloat) * f14)));
                    if (f0Var4.J()) {
                        return f0Var4;
                    }
                    f10 = f14;
                    aVar2 = aVar3;
                    longRef = longRef2;
                    fIntBitsToFloat = 0.0f;
                    i14 = 1;
                    aVar2.f16483a = function22;
                    aVar2.f16484b = cVar2;
                    aVar2.f16485c = longRef;
                    aVar2.f16486d = null;
                    aVar2.f16487e = f10;
                    aVar2.f16488f = fIntBitsToFloat;
                    aVar2.f16490h = i14;
                    objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, null, aVar2, i14, null);
                    if (objX1 != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
                int size2 = listE2.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size2) {
                        f0Var3 = null;
                        break;
                    }
                    f0Var3 = listE2.get(i16);
                    if (f0Var3.z()) {
                        break;
                    }
                    i16++;
                }
                androidx.compose.ui.input.pointer.f0 f0Var5 = f0Var3;
                if (f0Var5 != null) {
                    longRef2.f108335a = f0Var5.u();
                    fIntBitsToFloat = f13;
                    f10 = f14;
                    aVar2 = aVar3;
                    longRef = longRef2;
                    i14 = 1;
                    aVar2.f16483a = function22;
                    aVar2.f16484b = cVar2;
                    aVar2.f16485c = longRef;
                    aVar2.f16486d = null;
                    aVar2.f16487e = f10;
                    aVar2.f16488f = fIntBitsToFloat;
                    aVar2.f16490h = i14;
                    objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, null, aVar2, i14, null);
                    if (objX1 != coroutineSingletons) {
                        float f15 = f10;
                        f13 = fIntBitsToFloat;
                        obj = objX1;
                        longRef2 = longRef;
                        aVar3 = aVar2;
                        f14 = f15;
                        androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) obj;
                        List<androidx.compose.ui.input.pointer.f0> listE3 = sVar2.e();
                        int size3 = listE3.size();
                        int i152 = 0;
                        while (true) {
                            if (i152 < size3) {
                            }
                            i152 = i11 + 1;
                        }
                        Intrinsics.m(f0Var);
                        androidx.compose.ui.input.pointer.f0 f0Var42 = f0Var;
                        if (!f0Var42.J()) {
                        }
                    }
                    return coroutineSingletons;
                }
            }
            return null;
        }
        if (i13 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        float f16 = aVar.f16488f;
        float f17 = aVar.f16487e;
        f0Var2 = (androidx.compose.ui.input.pointer.f0) aVar.f16486d;
        Ref.LongRef longRef5 = (Ref.LongRef) aVar.f16485c;
        androidx.compose.ui.input.pointer.c cVar4 = (androidx.compose.ui.input.pointer.c) aVar.f16484b;
        Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function24 = (Function2) aVar.f16483a;
        ResultKt.n(obj);
        fIntBitsToFloat = f16;
        cVar2 = cVar4;
        longRef2 = longRef5;
        aVar3 = aVar;
        f10 = f17;
        function22 = function24;
    }

    private static final Object b(androidx.compose.ui.input.pointer.c cVar, long j10, int i10, Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function2, Function1<? super o0.g, Float> function1, Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
        float f10;
        androidx.compose.ui.input.pointer.f0 f0Var;
        float f11;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        if (!c(cVar.Z8(), j10)) {
            float fD = d(cVar.c(), i10);
            Ref.LongRef longRef = new Ref.LongRef();
            longRef.f108335a = j10;
            float f12 = 0.0f;
            while (true) {
                androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) androidx.compose.ui.input.pointer.c.x1(cVar, null, continuation, 1, null);
                List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
                int size = listE.size();
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    if (i12 >= size) {
                        f10 = f12;
                        f0Var = null;
                        break;
                    }
                    f0Var = listE.get(i12);
                    f10 = f12;
                    if (androidx.compose.ui.input.pointer.e0.d(f0Var.u(), longRef.f108335a)) {
                        break;
                    }
                    i12++;
                    f12 = f10;
                }
                Intrinsics.m(f0Var);
                androidx.compose.ui.input.pointer.f0 f0Var3 = f0Var;
                if (f0Var3.J()) {
                    break;
                }
                if (androidx.compose.ui.input.pointer.t.e(f0Var3)) {
                    List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
                    int size2 = listE2.size();
                    while (true) {
                        if (i11 >= size2) {
                            f0Var2 = null;
                            break;
                        }
                        f0Var2 = listE2.get(i11);
                        if (f0Var2.z()) {
                            break;
                        }
                        i11++;
                    }
                    androidx.compose.ui.input.pointer.f0 f0Var4 = f0Var2;
                    if (f0Var4 == null) {
                        break;
                    }
                    longRef.f108335a = f0Var4.u();
                    f11 = f10;
                } else {
                    float fFloatValue = (function1.invoke(o0.g.d(f0Var3.x())).floatValue() - function1.invoke(o0.g.d(f0Var3.B())).floatValue()) + f10;
                    if (Math.abs(fFloatValue) < fD) {
                        cVar.W8(androidx.compose.ui.input.pointer.u.Final, continuation);
                        if (f0Var3.J()) {
                            break;
                        }
                        f11 = fFloatValue;
                    } else {
                        function2.invoke(f0Var3, Float.valueOf(fFloatValue - (Math.signum(fFloatValue) * fD)));
                        if (f0Var3.J()) {
                            return f0Var3;
                        }
                        f11 = 0.0f;
                    }
                }
                f12 = f11;
            }
        }
        return null;
    }

    private static final boolean c(androidx.compose.ui.input.pointer.s sVar, long j10) {
        androidx.compose.ui.input.pointer.f0 f0Var;
        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
        int size = listE.size();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                f0Var = null;
                break;
            }
            f0Var = listE.get(i10);
            if (androidx.compose.ui.input.pointer.e0.d(f0Var.u(), j10)) {
                break;
            }
            i10++;
        }
        androidx.compose.ui.input.pointer.f0 f0Var2 = f0Var;
        if (f0Var2 != null && f0Var2.z()) {
            z10 = true;
        }
        return true ^ z10;
    }

    public static final float d(@qd.l androidx.compose.ui.platform.l5 l5Var, int i10) {
        androidx.compose.ui.input.pointer.t0.f33964b.getClass();
        return i10 == androidx.compose.ui.input.pointer.t0.f33967e ? l5Var.g() * f16482c : l5Var.g();
    }
}