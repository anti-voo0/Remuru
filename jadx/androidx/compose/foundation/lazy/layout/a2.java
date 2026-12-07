package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyLayoutScrollScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u001e\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0082\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a4\u0010\u0010\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0080@¢\u0006\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0017\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014\"\u0014\u0010\u001b\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lkotlin/Function0;", "", "generateMsg", "", "g", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/foundation/lazy/layout/x1;", "", "index", "", "h", "(Landroidx/compose/foundation/lazy/layout/x1;I)Z", "scrollOffset", "numOfItemsForTeleport", "Landroidx/compose/ui/unit/e;", "density", "c", "(Landroidx/compose/foundation/lazy/layout/x1;IIILandroidx/compose/ui/unit/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/unit/i;", "a", "F", "TargetDistance", "b", "BoundDistance", "MinimumDistance", "d", "Z", "DEBUG", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutScrollScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutScrollScope.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutScrollScopeKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,297:1\n42#1,4:303\n42#1,4:307\n42#1,4:311\n42#1,4:315\n42#1,4:319\n42#1,4:323\n42#1,4:327\n42#1,4:331\n42#1,4:335\n42#1,4:339\n42#1,4:343\n42#1,4:347\n42#1,4:351\n42#1,4:355\n97#2,4:298\n1#3:302\n118#4:359\n118#4:360\n118#4:361\n*S KotlinDebug\n*F\n+ 1 LazyLayoutScrollScope.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutScrollScopeKt\n*L\n169#1:303,4\n263#1:307,4\n179#1:311,4\n189#1:315,4\n195#1:319,4\n198#1:323,4\n206#1:327,4\n211#1:331,4\n221#1:335,4\n229#1:339,4\n239#1:343,4\n250#1:347,4\n275#1:351,4\n280#1:355,4\n116#1:298,4\n35#1:359\n36#1:360\n37#1:361\n*E\n"})
public final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f11316a = com.android.volley.g.f72553e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f11317b = 1500;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f11318c = 50;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f11319d = false;

    /* JADX INFO: compiled from: LazyLayoutScrollScope.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutScrollScopeKt", f = "LazyLayoutScrollScope.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {org.objectweb.asm.w.f117696l3, 264}, m = "animateScrollToItem", n = {"$this$animateScrollToItem", "loop", "anim", "loops", "index", "scrollOffset", "numOfItemsForTeleport", "targetDistancePx", "boundDistancePx", "minDistancePx", "forward", "$this$animateScrollToItem", "index", "scrollOffset"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "F$0", "F$1", "F$2", "I$3", "L$0", "I$0", "I$1"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f11320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f11321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f11322c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f11323d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f11324e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f11325f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f11326g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f11327h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f11328i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f11329j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f11330k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f11331l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f11332m;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f11331l = obj;
            this.f11332m |= Integer.MIN_VALUE;
            return a2.c(null, 0, 0, 0, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e9 A[Catch: r -> 0x01e9, TryCatch #7 {r -> 0x01e9, blocks: (B:34:0x00e5, B:36:0x00e9, B:38:0x00ef, B:52:0x011c, B:56:0x0159, B:60:0x0161), top: B:118:0x00e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x024d  */
    /* JADX WARN: Type inference failed for: r12v4, types: [T, androidx.compose.animation.core.p] */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, androidx.compose.animation.core.p] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x01b3 -> B:108:0x01be). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(@qd.l x1 x1Var, int i10, int i11, int i12, @qd.l androidx.compose.ui.unit.e eVar, @qd.l Continuation<? super Unit> continuation) {
        a aVar;
        float f10;
        final x1 x1Var2;
        int i13;
        int i14;
        int i15;
        float fVa;
        float fVa2;
        float fVa3;
        Ref.BooleanRef booleanRef;
        Ref.ObjectRef objectRef;
        final int i16;
        final int i17;
        final float f11;
        final Ref.IntRef intRef;
        float f12;
        a aVar2;
        float f13;
        int i18;
        int i19;
        x1 x1Var3;
        androidx.compose.animation.core.p pVarG;
        Float f14;
        int i20;
        Function1 function1;
        x1 x1Var4;
        int i21;
        int i22;
        a aVar3;
        float fMax;
        final x1 x1Var5;
        final int i23;
        final Ref.BooleanRef booleanRef2;
        final Ref.ObjectRef objectRef2;
        float f15;
        int i24;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i25 = aVar.f11332m;
            if ((i25 & Integer.MIN_VALUE) != 0) {
                aVar.f11332m = i25 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f11331l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i26 = aVar.f11332m;
        int i27 = 0;
        int i28 = 1;
        if (i26 == 0) {
            f10 = 0.0f;
            ResultKt.n(obj);
            if (!(((float) i10) >= 0.0f)) {
                androidx.compose.foundation.internal.g.g("Index should be non-negative");
            }
            try {
                fVa = eVar.va(f11316a);
                fVa2 = eVar.va(f11317b);
                fVa3 = eVar.va(f11318c);
                booleanRef = new Ref.BooleanRef();
                booleanRef.f108329a = true;
                objectRef = new Ref.ObjectRef();
                objectRef.f108336a = androidx.compose.animation.core.q.c(0.0f, 0.0f, 0L, 0L, false, 30, null);
            } catch (r e10) {
                e = e10;
                x1Var2 = x1Var;
                i13 = 0;
            }
            if (h(x1Var, i10)) {
                x1Var2 = x1Var;
                i13 = 0;
                try {
                    throw new r(x1.b(x1Var2, i10, 0, 2, null), (androidx.compose.animation.core.p) objectRef.f108336a);
                } catch (r e11) {
                    e = e11;
                    i14 = i11;
                    i15 = i10;
                    pVarG = androidx.compose.animation.core.q.g(e.b(), 0.0f, 0.0f, 0L, 0L, false, 30, null);
                    final float fA = e.a() + i14;
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    f14 = new Float(fA);
                    if (((Number) pVarG.M()).floatValue() == f10) {
                    }
                    function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.z1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return a2.f(fA, floatRef, x1Var2, (androidx.compose.animation.core.m) obj2);
                        }
                    };
                    aVar.f11320a = x1Var2;
                    aVar.f11321b = null;
                    aVar.f11322c = null;
                    aVar.f11323d = null;
                    aVar.f11324e = i15;
                    aVar.f11325f = i14;
                    aVar.f11332m = 2;
                    if (androidx.compose.animation.core.h3.D(pVarG, f14, null, i20 ^ 1, function1, aVar, 2, null) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
            }
            try {
                int i29 = i10 > x1Var.c() ? 1 : 0;
                Ref.IntRef intRef2 = new Ref.IntRef();
                intRef2.f108334a = 1;
                i16 = i11;
                i17 = i12;
                f11 = fVa2;
                intRef = intRef2;
                f12 = fVa;
                aVar2 = aVar;
                f13 = fVa3;
                i18 = i10;
                i19 = i29;
                x1Var3 = x1Var;
                if (booleanRef.f108329a) {
                }
            } catch (r e12) {
                e = e12;
                x1Var2 = x1Var;
                i14 = i11;
                i15 = i10;
                i13 = 0;
                pVarG = androidx.compose.animation.core.q.g(e.b(), 0.0f, 0.0f, 0L, 0L, false, 30, null);
                final float fA2 = e.a() + i14;
                final Ref.FloatRef floatRef2 = new Ref.FloatRef();
                f14 = new Float(fA2);
                if (((Number) pVarG.M()).floatValue() == f10) {
                }
                function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.z1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return a2.f(fA2, floatRef2, x1Var2, (androidx.compose.animation.core.m) obj2);
                    }
                };
                aVar.f11320a = x1Var2;
                aVar.f11321b = null;
                aVar.f11322c = null;
                aVar.f11323d = null;
                aVar.f11324e = i15;
                aVar.f11325f = i14;
                aVar.f11332m = 2;
                if (androidx.compose.animation.core.h3.D(pVarG, f14, null, i20 ^ 1, function1, aVar, 2, null) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return Unit.f107790a;
        }
        if (i26 != 1) {
            if (i26 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i22 = aVar.f11325f;
            i21 = aVar.f11324e;
            x1Var4 = (x1) aVar.f11320a;
            ResultKt.n(obj);
            x1Var4.e(i21, i22);
            return Unit.f107790a;
        }
        i19 = aVar.f11327h;
        float f16 = aVar.f11330k;
        float f17 = aVar.f11329j;
        f12 = aVar.f11328i;
        int i30 = aVar.f11326g;
        int i31 = aVar.f11325f;
        int i32 = aVar.f11324e;
        Ref.IntRef intRef3 = (Ref.IntRef) aVar.f11323d;
        f10 = 0.0f;
        Ref.ObjectRef objectRef3 = (Ref.ObjectRef) aVar.f11322c;
        Ref.BooleanRef booleanRef3 = (Ref.BooleanRef) aVar.f11321b;
        x1 x1Var6 = (x1) aVar.f11320a;
        try {
            ResultKt.n(obj);
            objectRef = objectRef3;
            booleanRef = booleanRef3;
            f11 = f17;
            i24 = i30;
            i16 = i31;
            i18 = i32;
            aVar2 = aVar;
            f13 = f16;
            x1Var3 = x1Var6;
            try {
                try {
                    intRef3.f108334a++;
                } catch (r e13) {
                    e = e13;
                    i15 = i18;
                    aVar = aVar2;
                    i14 = i16;
                    i13 = 0;
                    x1Var2 = x1Var3;
                    pVarG = androidx.compose.animation.core.q.g(e.b(), 0.0f, 0.0f, 0L, 0L, false, 30, null);
                    final float fA22 = e.a() + i14;
                    final Ref.FloatRef floatRef22 = new Ref.FloatRef();
                    f14 = new Float(fA22);
                    if (((Number) pVarG.M()).floatValue() == f10) {
                    }
                    function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.z1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return a2.f(fA22, floatRef22, x1Var2, (androidx.compose.animation.core.m) obj2);
                        }
                    };
                    aVar.f11320a = x1Var2;
                    aVar.f11321b = null;
                    aVar.f11322c = null;
                    aVar.f11323d = null;
                    aVar.f11324e = i15;
                    aVar.f11325f = i14;
                    aVar.f11332m = 2;
                    if (androidx.compose.animation.core.h3.D(pVarG, f14, null, i20 ^ 1, function1, aVar, 2, null) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
            } catch (r e14) {
                e = e14;
                i15 = i18;
                aVar3 = aVar2;
                i14 = i16;
                x1Var2 = x1Var3;
            }
            i17 = i24;
            intRef = intRef3;
            i27 = 0;
            i28 = 1;
        } catch (r e15) {
            e = e15;
            x1Var2 = x1Var6;
            i13 = 0;
            i14 = i31;
            i15 = i32;
            pVarG = androidx.compose.animation.core.q.g(e.b(), 0.0f, 0.0f, 0L, 0L, false, 30, null);
            final float fA222 = e.a() + i14;
            final Ref.FloatRef floatRef222 = new Ref.FloatRef();
            f14 = new Float(fA222);
            if (((Number) pVarG.M()).floatValue() == f10) {
            }
            function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.z1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return a2.f(fA222, floatRef222, x1Var2, (androidx.compose.animation.core.m) obj2);
                }
            };
            aVar.f11320a = x1Var2;
            aVar.f11321b = null;
            aVar.f11322c = null;
            aVar.f11323d = null;
            aVar.f11324e = i15;
            aVar.f11325f = i14;
            aVar.f11332m = 2;
            if (androidx.compose.animation.core.h3.D(pVarG, f14, null, i20 ^ 1, function1, aVar, 2, null) != coroutineSingletons) {
            }
        }
        if (booleanRef.f108329a && x1Var3.a() > 0) {
            try {
                try {
                    try {
                        int iB = x1.b(x1Var3, i18, i27, 2, null) + i16;
                        if (Math.abs(iB) >= f12) {
                            fMax = i19 != 0 ? f12 : -f12;
                        } else {
                            try {
                                fMax = Math.max(Math.abs(iB), f13);
                                if (i19 == 0) {
                                    fMax = -fMax;
                                }
                            } catch (r e16) {
                                e = e16;
                                i15 = i18;
                                aVar = aVar2;
                                i13 = i27;
                                i14 = i16;
                                x1Var2 = x1Var3;
                                pVarG = androidx.compose.animation.core.q.g(e.b(), 0.0f, 0.0f, 0L, 0L, false, 30, null);
                                final float fA2222 = e.a() + i14;
                                final Ref.FloatRef floatRef2222 = new Ref.FloatRef();
                                f14 = new Float(fA2222);
                                if (((Number) pVarG.M()).floatValue() == f10) {
                                }
                                function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.z1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return a2.f(fA2222, floatRef2222, x1Var2, (androidx.compose.animation.core.m) obj2);
                                    }
                                };
                                aVar.f11320a = x1Var2;
                                aVar.f11321b = null;
                                aVar.f11322c = null;
                                aVar.f11323d = null;
                                aVar.f11324e = i15;
                                aVar.f11325f = i14;
                                aVar.f11332m = 2;
                                if (androidx.compose.animation.core.h3.D(pVarG, f14, null, i20 ^ 1, function1, aVar, 2, null) != coroutineSingletons) {
                                }
                                return coroutineSingletons;
                            }
                        }
                        objectRef.f108336a = androidx.compose.animation.core.q.g((androidx.compose.animation.core.p) objectRef.f108336a, 0.0f, 0.0f, 0L, 0L, false, 30, null);
                        final Ref.FloatRef floatRef3 = new Ref.FloatRef();
                        androidx.compose.animation.core.p pVar = (androidx.compose.animation.core.p) objectRef.f108336a;
                        Float f18 = new Float(fMax);
                        boolean z10 = (((Number) ((androidx.compose.animation.core.p) objectRef.f108336a).M()).floatValue() != f10 ? i28 : i27) ^ i28;
                        final boolean z11 = i19 == 0 ? i28 : i27;
                        Function1 function12 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.y1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return a2.e(x1Var5, i23, f, floatRef3, booleanRef2, z11, f11, intRef, i17, i16, objectRef2, (androidx.compose.animation.core.m) obj2);
                            }
                        };
                        aVar2.f11320a = x1Var2;
                        aVar2.f11321b = booleanRef2;
                        aVar2.f11322c = objectRef2;
                        aVar2.f11323d = intRef3;
                        aVar2.f11324e = i15;
                        aVar2.f11325f = i14;
                        aVar2.f11326g = i24;
                        aVar2.f11328i = f12;
                        aVar2.f11329j = f15;
                        aVar2.f11330k = f13;
                        aVar2.f11327h = i19;
                        aVar2.f11332m = 1;
                        if (androidx.compose.animation.core.h3.D(pVar, f18, null, z10, function12, aVar3, 2, null) != coroutineSingletons) {
                            objectRef = objectRef2;
                            booleanRef = booleanRef2;
                            x1Var3 = x1Var2;
                            i18 = i15;
                            aVar2 = aVar3;
                            f11 = f15;
                            i16 = i14;
                            intRef3.f108334a++;
                            i17 = i24;
                            intRef = intRef3;
                            i27 = 0;
                            i28 = 1;
                            if (booleanRef.f108329a) {
                                int iB2 = x1.b(x1Var3, i18, i27, 2, null) + i16;
                                if (Math.abs(iB2) >= f12) {
                                }
                                objectRef.f108336a = androidx.compose.animation.core.q.g((androidx.compose.animation.core.p) objectRef.f108336a, 0.0f, 0.0f, 0L, 0L, false, 30, null);
                                final Ref.FloatRef floatRef32 = new Ref.FloatRef();
                                androidx.compose.animation.core.p pVar2 = (androidx.compose.animation.core.p) objectRef.f108336a;
                                Float f182 = new Float(fMax);
                                boolean z102 = (((Number) ((androidx.compose.animation.core.p) objectRef.f108336a).M()).floatValue() != f10 ? i28 : i27) ^ i28;
                                if (i19 == 0) {
                                }
                                x1Var5 = x1Var3;
                                i23 = i18;
                                booleanRef2 = booleanRef;
                                objectRef2 = objectRef;
                                final float f19 = fMax;
                                Function1 function122 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.y1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return a2.e(x1Var5, i23, f19, floatRef32, booleanRef2, z11, f11, intRef, i17, i16, objectRef2, (androidx.compose.animation.core.m) obj2);
                                    }
                                };
                                x1Var2 = x1Var5;
                                i15 = i23;
                                f15 = f11;
                                intRef3 = intRef;
                                i24 = i17;
                                i14 = i16;
                                aVar2.f11320a = x1Var2;
                                aVar2.f11321b = booleanRef2;
                                aVar2.f11322c = objectRef2;
                                aVar2.f11323d = intRef3;
                                aVar2.f11324e = i15;
                                aVar2.f11325f = i14;
                                aVar2.f11326g = i24;
                                aVar2.f11328i = f12;
                                aVar2.f11329j = f15;
                                aVar2.f11330k = f13;
                                aVar2.f11327h = i19;
                                aVar2.f11332m = 1;
                                aVar3 = aVar2;
                                if (androidx.compose.animation.core.h3.D(pVar2, f182, null, z102, function122, aVar3, 2, null) != coroutineSingletons) {
                                }
                            }
                        }
                    } catch (r e17) {
                        e = e17;
                        aVar3 = aVar2;
                        x1Var2 = x1Var5;
                        i15 = i23;
                        i14 = i16;
                    }
                    x1Var5 = x1Var3;
                    i23 = i18;
                    booleanRef2 = booleanRef;
                    objectRef2 = objectRef;
                    final float f192 = fMax;
                } catch (r e18) {
                    e = e18;
                    aVar = aVar3;
                    i13 = 0;
                    pVarG = androidx.compose.animation.core.q.g(e.b(), 0.0f, 0.0f, 0L, 0L, false, 30, null);
                    final float fA22222 = e.a() + i14;
                    final Ref.FloatRef floatRef22222 = new Ref.FloatRef();
                    f14 = new Float(fA22222);
                    if (((Number) pVarG.M()).floatValue() == f10) {
                    }
                    function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.z1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return a2.f(fA22222, floatRef22222, x1Var2, (androidx.compose.animation.core.m) obj2);
                        }
                    };
                    aVar.f11320a = x1Var2;
                    aVar.f11321b = null;
                    aVar.f11322c = null;
                    aVar.f11323d = null;
                    aVar.f11324e = i15;
                    aVar.f11325f = i14;
                    aVar.f11332m = 2;
                    if (androidx.compose.animation.core.h3.D(pVarG, f14, null, i20 ^ 1, function1, aVar, 2, null) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                aVar3 = aVar2;
            } catch (r e19) {
                e = e19;
                aVar3 = aVar2;
            }
            x1Var2 = x1Var5;
            i15 = i23;
            f15 = f11;
            intRef3 = intRef;
            i24 = i17;
            i14 = i16;
            return coroutineSingletons;
        }
        return Unit.f107790a;
        pVarG = androidx.compose.animation.core.q.g(e.b(), 0.0f, 0.0f, 0L, 0L, false, 30, null);
        final float fA222222 = e.a() + i14;
        final Ref.FloatRef floatRef222222 = new Ref.FloatRef();
        f14 = new Float(fA222222);
        i20 = ((Number) pVarG.M()).floatValue() == f10 ? 1 : i13;
        function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.z1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return a2.f(fA222222, floatRef222222, x1Var2, (androidx.compose.animation.core.m) obj2);
            }
        };
        aVar.f11320a = x1Var2;
        aVar.f11321b = null;
        aVar.f11322c = null;
        aVar.f11323d = null;
        aVar.f11324e = i15;
        aVar.f11325f = i14;
        aVar.f11332m = 2;
        if (androidx.compose.animation.core.h3.D(pVarG, f14, null, i20 ^ 1, function1, aVar, 2, null) != coroutineSingletons) {
            x1Var4 = x1Var2;
            i21 = i15;
            i22 = i14;
            x1Var4.e(i21, i22);
            return Unit.f107790a;
        }
        return coroutineSingletons;
    }

    private static final boolean d(boolean z10, x1 x1Var, int i10, int i11) {
        if (z10) {
            if (x1Var.c() > i10) {
                return true;
            }
            return x1Var.c() == i10 && x1Var.i() > i11;
        }
        if (x1Var.c() < i10) {
            return true;
        }
        return x1Var.c() == i10 && x1Var.i() < i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c A[PHI: r0
      0x001c: PHI (r0v11 float) = (r0v5 float), (r0v14 float) binds: [B:11:0x002a, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit e(x1 x1Var, int i10, float f10, Ref.FloatRef floatRef, Ref.BooleanRef booleanRef, boolean z10, float f11, Ref.IntRef intRef, int i11, int i12, Ref.ObjectRef objectRef, androidx.compose.animation.core.m mVar) {
        float fFloatValue;
        float f12;
        float f13;
        if (!h(x1Var, i10)) {
            if (f10 > 0.0f) {
                fFloatValue = ((Number) mVar.g()).floatValue();
                if (fFloatValue <= f10) {
                    f10 = fFloatValue;
                }
                f12 = f10 - floatRef.f108333a;
                f13 = x1Var.f(f12);
                if (!h(x1Var, i10) && !d(z10, x1Var, i10, i12)) {
                    if (f12 == f13) {
                        mVar.a();
                        booleanRef.f108329a = false;
                        return Unit.f107790a;
                    }
                    floatRef.f108333a += f12;
                    if (z10) {
                        if (((Number) mVar.g()).floatValue() > f11) {
                            mVar.a();
                        }
                    } else if (((Number) mVar.g()).floatValue() < (-f11)) {
                        mVar.a();
                    }
                    if (z10) {
                        if (intRef.f108334a >= 2 && i10 - x1Var.d() > i11) {
                            x1Var.e(i10 - i11, 0);
                        }
                    } else if (intRef.f108334a >= 2 && x1Var.c() - i10 > i11) {
                        x1Var.e(i11 + i10, 0);
                    }
                }
            } else {
                fFloatValue = ((Number) mVar.g()).floatValue();
                if (fFloatValue >= f10) {
                }
                f12 = f10 - floatRef.f108333a;
                f13 = x1Var.f(f12);
                if (!h(x1Var, i10)) {
                    if (f12 == f13) {
                    }
                }
            }
        }
        if (!d(z10, x1Var, i10, i12)) {
            if (h(x1Var, i10)) {
                throw new r(x1.b(x1Var, i10, 0, 2, null), (androidx.compose.animation.core.p) objectRef.f108336a);
            }
            return Unit.f107790a;
        }
        x1Var.e(i10, i12);
        booleanRef.f108329a = false;
        mVar.a();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014 A[PHI: r0
      0x0014: PHI (r0v6 float) = (r0v3 float), (r0v9 float) binds: [B:12:0x0027, B:5:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit f(float f10, Ref.FloatRef floatRef, x1 x1Var, androidx.compose.animation.core.m mVar) {
        float fFloatValue;
        float f11 = 0.0f;
        if (f10 > 0.0f) {
            fFloatValue = ((Number) mVar.g()).floatValue();
            if (fFloatValue <= f10) {
                f10 = fFloatValue;
            }
            f11 = f10;
        } else if (f10 < 0.0f) {
            fFloatValue = ((Number) mVar.g()).floatValue();
            if (fFloatValue >= f10) {
            }
            f11 = f10;
        }
        float f12 = f11 - floatRef.f108333a;
        if (f12 != x1Var.f(f12) || f11 != ((Number) mVar.g()).floatValue()) {
            mVar.a();
        }
        floatRef.f108333a += f12;
        return Unit.f107790a;
    }

    private static final void g(Function0<String> function0) {
    }

    public static final boolean h(@qd.l x1 x1Var, int i10) {
        return i10 <= x1Var.d() && x1Var.c() <= i10;
    }
}