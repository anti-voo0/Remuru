package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.r5;
import androidx.compose.ui.input.pointer.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Transformable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\t\u001a-\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001aA\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a*\u0010\u0014\u001a\u00020\u0013*\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0019\u001a\u0004\u0018\u00010\t*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001d\u0010\u001b\u001a\u0004\u0018\u00010\t*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u001d*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a>\u0010!\u001a\u00020\u0013*\u00020\u00162\u0006\u0010 \u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\bH\u0082@¢\u0006\u0004\b!\u0010\"\"\u0014\u0010%\u001a\u00020\u001d8\u0000X\u0080T¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/gestures/b6;", "state", "", "lockRotationOnZoomPan", "enabled", "m", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/b6;ZZ)Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Lo0/g;", "canPan", "l", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/b6;Lkotlin/jvm/functions/Function1;ZZ)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/input/pointer/n0;", "Lkotlinx/coroutines/channels/p;", "Landroidx/compose/foundation/gestures/r5;", "channel", "Landroidx/compose/foundation/gestures/y3;", "scrollConfig", "", "j", "(Landroidx/compose/ui/input/pointer/n0;Lkotlinx/coroutines/channels/p;Landroidx/compose/foundation/gestures/y3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/pointer/c;", "Landroidx/compose/ui/input/pointer/s;", "pointer", "g", "(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;Landroidx/compose/foundation/gestures/y3;)Lo0/g;", "h", "(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;)Lo0/g;", "", "i", "(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/s;)Ljava/lang/Float;", "panZoomLock", "k", "(Landroidx/compose/ui/input/pointer/c;ZLkotlinx/coroutines/channels/p;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "F", "SCROLL_FACTOR", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransformable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transformable.kt\nandroidx/compose/foundation/gestures/TransformableKt\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,539:1\n326#2:540\n1#3:541\n150#4:542\n150#4:556\n270#5,2:543\n35#5,5:545\n272#5:550\n35#5,5:551\n270#5,2:557\n35#5,5:559\n272#5:564\n35#5,5:565\n35#5,3:570\n35#5,5:573\n39#5:578\n35#5,5:579\n103#5:584\n35#5,5:585\n104#5:590\n35#5,5:591\n103#5:596\n35#5,5:597\n104#5:602\n103#5:603\n35#5,5:604\n104#5:609\n*S KotlinDebug\n*F\n+ 1 Transformable.kt\nandroidx/compose/foundation/gestures/TransformableKt\n*L\n279#1:540\n383#1:542\n412#1:556\n384#1:543,2\n384#1:545,5\n384#1:550\n396#1:551,5\n413#1:557,2\n413#1:559,5\n413#1:564\n422#1:565,5\n437#1:570,3\n439#1:573,5\n437#1:578\n446#1:579,5\n466#1:584\n466#1:585,5\n466#1:590\n512#1:591,5\n523#1:596\n523#1:597,5\n523#1:602\n524#1:603\n524#1:604,5\n524#1:609\n*E\n"})
public final class y5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f9463a = 545.0f;

    /* JADX INFO: compiled from: Transformable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableKt$detectNonTouchGestures$2", f = "Transformable.kt", i = {0, 1, 2, 3}, l = {288, 315, 331, 349}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "$this$awaitPointerEventScope", "$this$awaitPointerEventScope", "$this$awaitPointerEventScope"}, s = {"L$0", "L$0", "L$0", "L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nTransformable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transformable.kt\nandroidx/compose/foundation/gestures/TransformableKt$detectNonTouchGestures$2\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,539:1\n69#2:540\n70#3:541\n23#4:542\n*S KotlinDebug\n*F\n+ 1 Transformable.kt\nandroidx/compose/foundation/gestures/TransformableKt$detectNonTouchGestures$2\n*L\n306#1:540\n306#1:541\n306#1:542\n*E\n"})
    static final class a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f9464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f9465c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f9466d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ y3 f9467e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.channels.p<r5> f9468f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(CoroutineContext coroutineContext, y3 y3Var, kotlinx.coroutines.channels.p<r5> pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9466d = coroutineContext;
            this.f9467e = y3Var;
            this.f9468f = pVar;
        }

        private static final boolean A(androidx.compose.ui.input.pointer.f0 f0Var) {
            return true;
        }

        private static final boolean B(androidx.compose.ui.input.pointer.f0 f0Var) {
            return true;
        }

        public static /* synthetic */ boolean j(androidx.compose.ui.input.pointer.f0 f0Var) {
            return true;
        }

        public static /* synthetic */ boolean l(androidx.compose.ui.input.pointer.f0 f0Var) {
            return true;
        }

        public static /* synthetic */ boolean n(androidx.compose.ui.input.pointer.f0 f0Var) {
            return true;
        }

        private static final boolean z(androidx.compose.ui.input.pointer.f0 f0Var) {
            return true;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f9466d, this.f9467e, this.f9468f, continuation);
            aVar.f9465c = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:53:0x0158, code lost:
        
            if (r9 != r0) goto L55;
         */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0065  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0079 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x007f A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:9:0x001a, B:55:0x015b, B:57:0x0163, B:52:0x012d, B:27:0x005b, B:30:0x0067, B:35:0x007f, B:36:0x008a, B:39:0x00ce, B:41:0x00d8, B:43:0x00df, B:44:0x00eb, B:47:0x0112, B:49:0x011a, B:51:0x0121, B:60:0x0171, B:61:0x0178, B:16:0x0030, B:19:0x003b, B:22:0x0046), top: B:66:0x000c }] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00cc  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00d8 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:9:0x001a, B:55:0x015b, B:57:0x0163, B:52:0x012d, B:27:0x005b, B:30:0x0067, B:35:0x007f, B:36:0x008a, B:39:0x00ce, B:41:0x00d8, B:43:0x00df, B:44:0x00eb, B:47:0x0112, B:49:0x011a, B:51:0x0121, B:60:0x0171, B:61:0x0178, B:16:0x0030, B:19:0x003b, B:22:0x0046), top: B:66:0x000c }] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00dd  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x0111  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x011a A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:9:0x001a, B:55:0x015b, B:57:0x0163, B:52:0x012d, B:27:0x005b, B:30:0x0067, B:35:0x007f, B:36:0x008a, B:39:0x00ce, B:41:0x00d8, B:43:0x00df, B:44:0x00eb, B:47:0x0112, B:49:0x011a, B:51:0x0121, B:60:0x0171, B:61:0x0178, B:16:0x0030, B:19:0x003b, B:22:0x0046), top: B:66:0x000c }] */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0181  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x007b -> B:27:0x005b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00d6 -> B:59:0x0168). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00d8 -> B:36:0x008a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0118 -> B:59:0x0168). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x011a -> B:44:0x00eb). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0158 -> B:55:0x015b). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            androidx.compose.ui.input.pointer.c cVar;
            Object objX1;
            androidx.compose.ui.input.pointer.s sVar;
            o0.g gVarH;
            Object objX12;
            o0.g gVarG;
            Object objX13;
            o0.g gVarG2;
            float fFloatValue;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9464b;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    cVar = (androidx.compose.ui.input.pointer.c) this.f9465c;
                    if (!kotlinx.coroutines.o2.D(this.f9466d)) {
                    }
                    this.f9465c = cVar;
                    this.f9464b = 1;
                    objX13 = androidx.compose.ui.input.pointer.c.x1(cVar, null, this, 1, null);
                    if (objX13 == coroutineSingletons) {
                    }
                    sVar = (androidx.compose.ui.input.pointer.s) objX13;
                    gVarG2 = y5.g(cVar, sVar, this.f9467e);
                    o0.g gVarH2 = y5.h(cVar, sVar);
                    Float fI = y5.i(cVar, sVar);
                    if (gVarG2 == null) {
                    }
                    if (gVarG2 != null) {
                    }
                } else if (i10 == 1) {
                    cVar = (androidx.compose.ui.input.pointer.c) this.f9465c;
                    ResultKt.n(obj);
                    objX13 = obj;
                    sVar = (androidx.compose.ui.input.pointer.s) objX13;
                    gVarG2 = y5.g(cVar, sVar, this.f9467e);
                    o0.g gVarH22 = y5.h(cVar, sVar);
                    Float fI2 = y5.i(cVar, sVar);
                    if (gVarG2 == null) {
                    }
                    if (gVarG2 != null) {
                    }
                } else if (i10 == 2) {
                    cVar = (androidx.compose.ui.input.pointer.c) this.f9465c;
                    ResultKt.n(obj);
                    objX12 = obj;
                    sVar = (androidx.compose.ui.input.pointer.s) objX12;
                    gVarG = y5.g(cVar, sVar, this.f9467e);
                    if (gVarG != null) {
                    }
                    if (!kotlinx.coroutines.o2.D(this.f9466d)) {
                    }
                    this.f9465c = cVar;
                    this.f9464b = 1;
                    objX13 = androidx.compose.ui.input.pointer.c.x1(cVar, null, this, 1, null);
                    if (objX13 == coroutineSingletons) {
                    }
                    sVar = (androidx.compose.ui.input.pointer.s) objX13;
                    gVarG2 = y5.g(cVar, sVar, this.f9467e);
                    o0.g gVarH222 = y5.h(cVar, sVar);
                    Float fI22 = y5.i(cVar, sVar);
                    if (gVarG2 == null) {
                    }
                    if (gVarG2 != null) {
                    }
                } else if (i10 == 3) {
                    cVar = (androidx.compose.ui.input.pointer.c) this.f9465c;
                    ResultKt.n(obj);
                    objX1 = obj;
                    sVar = (androidx.compose.ui.input.pointer.s) objX1;
                    gVarH = y5.h(cVar, sVar);
                    if (gVarH != null) {
                    }
                    if (!kotlinx.coroutines.o2.D(this.f9466d)) {
                    }
                    this.f9465c = cVar;
                    this.f9464b = 1;
                    objX13 = androidx.compose.ui.input.pointer.c.x1(cVar, null, this, 1, null);
                    if (objX13 == coroutineSingletons) {
                    }
                    sVar = (androidx.compose.ui.input.pointer.s) objX13;
                    gVarG2 = y5.g(cVar, sVar, this.f9467e);
                    o0.g gVarH2222 = y5.h(cVar, sVar);
                    Float fI222 = y5.i(cVar, sVar);
                    if (gVarG2 == null) {
                    }
                    if (gVarG2 != null) {
                    }
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cVar = (androidx.compose.ui.input.pointer.c) this.f9465c;
                    ResultKt.n(obj);
                    Object objX14 = obj;
                    sVar = (androidx.compose.ui.input.pointer.s) objX14;
                    Float fI3 = y5.i(cVar, sVar);
                    if (fI3 != null) {
                        fFloatValue = fI3.floatValue();
                        kotlinx.coroutines.channels.p<r5> pVar = this.f9468f;
                        long jF = t5.f(sVar, false, new x5(), 1, null);
                        o0.g.f114490b.getClass();
                        pVar.n(new r5.a(jF, fFloatValue, o0.g.f114491c, 0.0f, null));
                        this.f9465c = cVar;
                        this.f9464b = 4;
                        objX14 = androidx.compose.ui.input.pointer.c.x1(cVar, null, this, 1, null);
                    }
                    if (!kotlinx.coroutines.o2.D(this.f9466d)) {
                        return Unit.f107790a;
                    }
                    this.f9465c = cVar;
                    this.f9464b = 1;
                    objX13 = androidx.compose.ui.input.pointer.c.x1(cVar, null, this, 1, null);
                    if (objX13 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    sVar = (androidx.compose.ui.input.pointer.s) objX13;
                    gVarG2 = y5.g(cVar, sVar, this.f9467e);
                    o0.g gVarH22222 = y5.h(cVar, sVar);
                    Float fI2222 = y5.i(cVar, sVar);
                    if (gVarG2 == null || gVarH22222 != null || fI2222 != null) {
                        if (gVarG2 != null) {
                            long jB = gVarG2.B();
                            this.f9468f.n(r5.b.f9030a);
                            float fPow = (float) Math.pow(2.0f, Float.intBitsToFloat((int) (jB & 4294967295L)) / 545.0f);
                            kotlinx.coroutines.channels.p<r5> pVar2 = this.f9468f;
                            long jF2 = t5.f(sVar, false, new x5(), 1, null);
                            o0.g.f114490b.getClass();
                            pVar2.n(new r5.a(jF2, fPow, o0.g.f114491c, 0.0f, null));
                            this.f9465c = cVar;
                            this.f9464b = 2;
                            objX12 = androidx.compose.ui.input.pointer.c.x1(cVar, null, this, 1, null);
                            if (objX12 == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            sVar = (androidx.compose.ui.input.pointer.s) objX12;
                            gVarG = y5.g(cVar, sVar, this.f9467e);
                            if (gVarG != null) {
                                jB = gVarG.B();
                                float fPow2 = (float) Math.pow(2.0f, Float.intBitsToFloat((int) (jB & 4294967295L)) / 545.0f);
                                kotlinx.coroutines.channels.p<r5> pVar22 = this.f9468f;
                                long jF22 = t5.f(sVar, false, new x5(), 1, null);
                                o0.g.f114490b.getClass();
                                pVar22.n(new r5.a(jF22, fPow2, o0.g.f114491c, 0.0f, null));
                                this.f9465c = cVar;
                                this.f9464b = 2;
                                objX12 = androidx.compose.ui.input.pointer.c.x1(cVar, null, this, 1, null);
                                if (objX12 == coroutineSingletons) {
                                }
                                sVar = (androidx.compose.ui.input.pointer.s) objX12;
                                gVarG = y5.g(cVar, sVar, this.f9467e);
                                if (gVarG != null) {
                                }
                            }
                            if (!kotlinx.coroutines.o2.D(this.f9466d)) {
                            }
                        } else if (gVarH22222 != null) {
                            long jB2 = gVarH22222.B();
                            this.f9468f.n(r5.b.f9030a);
                            long jB3 = jB2;
                            this.f9468f.n(new r5.a(t5.f(sVar, false, new x5(), 1, null), 1.0f, jB3, 0.0f, null));
                            this.f9465c = cVar;
                            this.f9464b = 3;
                            objX1 = androidx.compose.ui.input.pointer.c.x1(cVar, null, this, 1, null);
                            if (objX1 == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            sVar = (androidx.compose.ui.input.pointer.s) objX1;
                            gVarH = y5.h(cVar, sVar);
                            if (gVarH != null) {
                                jB3 = gVarH.B();
                                this.f9468f.n(new r5.a(t5.f(sVar, false, new x5(), 1, null), 1.0f, jB3, 0.0f, null));
                                this.f9465c = cVar;
                                this.f9464b = 3;
                                objX1 = androidx.compose.ui.input.pointer.c.x1(cVar, null, this, 1, null);
                                if (objX1 == coroutineSingletons) {
                                }
                                sVar = (androidx.compose.ui.input.pointer.s) objX1;
                                gVarH = y5.h(cVar, sVar);
                                if (gVarH != null) {
                                }
                            }
                            if (!kotlinx.coroutines.o2.D(this.f9466d)) {
                            }
                        } else {
                            if (fI2222 == null) {
                                throw new IllegalStateException("One of zoomOffset, panOffset and scaleDelta must be non-null");
                            }
                            float fFloatValue2 = fI2222.floatValue();
                            this.f9468f.n(r5.b.f9030a);
                            fFloatValue = fFloatValue2;
                            kotlinx.coroutines.channels.p<r5> pVar3 = this.f9468f;
                            long jF3 = t5.f(sVar, false, new x5(), 1, null);
                            o0.g.f114490b.getClass();
                            pVar3.n(new r5.a(jF3, fFloatValue, o0.g.f114491c, 0.0f, null));
                            this.f9465c = cVar;
                            this.f9464b = 4;
                            objX14 = androidx.compose.ui.input.pointer.c.x1(cVar, null, this, 1, null);
                        }
                    }
                    this.f9465c = cVar;
                    this.f9464b = 1;
                    objX13 = androidx.compose.ui.input.pointer.c.x1(cVar, null, this, 1, null);
                    if (objX13 == coroutineSingletons) {
                    }
                    sVar = (androidx.compose.ui.input.pointer.s) objX13;
                    gVarG2 = y5.g(cVar, sVar, this.f9467e);
                    o0.g gVarH222222 = y5.h(cVar, sVar);
                    Float fI22222 = y5.i(cVar, sVar);
                    if (gVarG2 == null) {
                    }
                    if (gVarG2 != null) {
                    }
                }
            } finally {
                this.f9468f.n(r5.c.f9032a);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
            return ((a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Transformable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableKt", f = "Transformable.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {461, 463, 521}, m = "detectZoom", n = {"$this$detectZoom", "channel", "canPan", "panZoomLock", "rotation", "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom", "$this$detectZoom", "channel", "canPan", "panZoomLock", "rotation", "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom", "$this$detectZoom", "channel", "canPan", "event", "panZoomLock", "rotation", "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom", "canceled"}, s = {"L$0", "L$1", "L$2", "Z$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1", "L$0", "L$1", "L$2", "Z$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1", "L$0", "L$1", "L$2", "L$3", "Z$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1", "I$2"}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9470b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9471c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f9472d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f9473e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f9474f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f9475g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float f9476h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f9477i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f9478j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f9479k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f9480l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f9481m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f9482n;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9481m = obj;
            this.f9482n |= Integer.MIN_VALUE;
            return y5.k(null, false, null, null, this);
        }
    }

    public static /* synthetic */ boolean a(o0.g gVar) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.g g(androidx.compose.ui.input.pointer.c cVar, androidx.compose.ui.input.pointer.s sVar, y3 y3Var) {
        long jW;
        androidx.compose.ui.input.pointer.f0 f0Var;
        if (!androidx.compose.ui.input.pointer.x.i(sVar.h())) {
            return null;
        }
        int iJ = sVar.j();
        androidx.compose.ui.input.pointer.w.f33972b.getClass();
        if (iJ != androidx.compose.ui.input.pointer.w.f33979i && sVar.j() != androidx.compose.ui.input.pointer.w.f33983m && sVar.j() != androidx.compose.ui.input.pointer.w.f33984n && sVar.j() != androidx.compose.ui.input.pointer.w.f33985o) {
            return null;
        }
        long jC = y3Var.c(cVar, sVar, cVar.b());
        if (!androidx.compose.foundation.k2.f9699k || (f0Var = (androidx.compose.ui.input.pointer.f0) CollectionsKt.L2(sVar.e())) == null) {
            o0.g.f114490b.getClass();
            jW = o0.g.f114491c;
        } else {
            long jW2 = f0Var.w() ^ (-9223372034707292160L);
            List<androidx.compose.ui.input.pointer.e> listT = f0Var.t();
            o0.g.f114490b.getClass();
            o0.g gVarD = o0.g.d(o0.g.f114491c);
            int size = listT.size();
            for (int i10 = 0; i10 < size; i10++) {
                gVarD = o0.g.d(o0.g.v(gVarD.B(), listT.get(i10).b()));
            }
            jW = o0.g.w(jW2, gVarD.B());
        }
        long jW3 = o0.g.w(jC, jW);
        o0.g.f114490b.getClass();
        if (o0.g.l(jW3, o0.g.f114491c)) {
            return null;
        }
        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
        int size2 = listE.size();
        for (int i11 = 0; i11 < size2; i11++) {
            listE.get(i11).a();
        }
        return o0.g.d(jW3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        if (r12 == androidx.compose.ui.input.pointer.w.f33985o) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final o0.g h(androidx.compose.ui.input.pointer.c cVar, androidx.compose.ui.input.pointer.s sVar) {
        long jW;
        if (androidx.compose.foundation.k2.f9699k) {
            int iJ = sVar.j();
            w.a aVar = androidx.compose.ui.input.pointer.w.f33972b;
            aVar.getClass();
            if (iJ != androidx.compose.ui.input.pointer.w.f33983m) {
                int iJ2 = sVar.j();
                aVar.getClass();
                if (iJ2 != androidx.compose.ui.input.pointer.w.f33984n) {
                    int iJ3 = sVar.j();
                    aVar.getClass();
                }
            }
            androidx.compose.ui.input.pointer.f0 f0Var = (androidx.compose.ui.input.pointer.f0) CollectionsKt.L2(sVar.e());
            if (f0Var != null) {
                long jW2 = f0Var.w() ^ (-9223372034707292160L);
                List<androidx.compose.ui.input.pointer.e> listT = f0Var.t();
                o0.g.f114490b.getClass();
                o0.g gVarD = o0.g.d(o0.g.f114491c);
                int size = listT.size();
                for (int i10 = 0; i10 < size; i10++) {
                    gVarD = o0.g.d(o0.g.v(gVarD.B(), listT.get(i10).b()));
                }
                jW = o0.g.w(jW2, gVarD.B());
            } else {
                o0.g.f114490b.getClass();
                jW = o0.g.f114491c;
            }
            o0.g.f114490b.getClass();
            if (o0.g.l(jW, o0.g.f114491c)) {
                return null;
            }
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            int size2 = listE.size();
            for (int i11 = 0; i11 < size2; i11++) {
                listE.get(i11).a();
            }
            return o0.g.d(jW);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        if (r10 == androidx.compose.ui.input.pointer.w.f33982l) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Float i(androidx.compose.ui.input.pointer.c cVar, androidx.compose.ui.input.pointer.s sVar) {
        if (androidx.compose.foundation.k2.f9699k) {
            int iJ = sVar.j();
            w.a aVar = androidx.compose.ui.input.pointer.w.f33972b;
            aVar.getClass();
            if (iJ != androidx.compose.ui.input.pointer.w.f33980j) {
                int iJ2 = sVar.j();
                aVar.getClass();
                if (iJ2 != androidx.compose.ui.input.pointer.w.f33981k) {
                    int iJ3 = sVar.j();
                    aVar.getClass();
                }
            }
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            int size = listE.size();
            float f10 = 1.0f;
            int i10 = 0;
            while (i10 < size) {
                androidx.compose.ui.input.pointer.f0 f0Var = listE.get(i10);
                float fE = f0Var.E() * f10;
                List<androidx.compose.ui.input.pointer.e> listT = f0Var.t();
                int size2 = listT.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    fE *= listT.get(i11).d();
                }
                i10++;
                f10 = fE;
            }
            if (f10 == 1.0f) {
                return null;
            }
            List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
            int size3 = listE2.size();
            for (int i12 = 0; i12 < size3; i12++) {
                listE2.get(i12).a();
            }
            return Float.valueOf(f10);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object j(androidx.compose.ui.input.pointer.n0 n0Var, kotlinx.coroutines.channels.p<r5> pVar, y3 y3Var, Continuation<? super Unit> continuation) {
        Object objT6 = n0Var.T6(new a(continuation.getContext(), y3Var, pVar, null), continuation);
        return objT6 == CoroutineSingletons.COROUTINE_SUSPENDED ? objT6 : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x02f7, code lost:
    
        if (r6 != 0) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x02f9, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x014f, code lost:
    
        if (androidx.compose.foundation.k2.f9699k == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0151, code lost:
    
        r2 = r0.j();
        androidx.compose.ui.input.pointer.w.f33972b.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x015e, code lost:
    
        if (r2 != androidx.compose.ui.input.pointer.w.f33983m) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0169, code lost:
    
        if (r0.j() != androidx.compose.ui.input.pointer.w.f33984n) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0174, code lost:
    
        if (r0.j() != androidx.compose.ui.input.pointer.w.f33985o) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x017f, code lost:
    
        if (r0.j() != androidx.compose.ui.input.pointer.w.f33980j) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x018a, code lost:
    
        if (r0.j() != androidx.compose.ui.input.pointer.w.f33981k) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0195, code lost:
    
        if (r0.j() != androidx.compose.ui.input.pointer.w.f33982l) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0199, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02fe A[EDGE_INSN: B:124:0x02fe->B:113:0x02fe BREAK  A[LOOP:0: B:107:0x02e9->B:112:0x02fb], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x014d A[EDGE_INSN: B:128:0x014d->B:33:0x014d BREAK  A[LOOP:2: B:28:0x013b->B:32:0x014a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0275  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x02ca -> B:106:0x02d8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object k(androidx.compose.ui.input.pointer.c cVar, boolean z10, kotlinx.coroutines.channels.p<r5> pVar, Function1<? super o0.g, Boolean> function1, Continuation<? super Unit> continuation) {
        b bVar;
        kotlinx.coroutines.channels.p<r5> pVar2;
        Function1<? super o0.g, Boolean> function12;
        boolean z11;
        float f10;
        long j10;
        int i10;
        int i11;
        float f11;
        float f12;
        androidx.compose.ui.input.pointer.c cVar2;
        Function1<? super o0.g, Boolean> function13;
        androidx.compose.ui.input.pointer.c cVar3;
        boolean z12;
        float f13;
        kotlinx.coroutines.channels.p<r5> pVar3;
        int size;
        int i12;
        int i13;
        b bVar2;
        long j11;
        int i14;
        int i15;
        Object objW8;
        float f14;
        int i16;
        int i17;
        b bVar3;
        androidx.compose.ui.input.pointer.c cVar4;
        kotlinx.coroutines.channels.p<r5> pVar4;
        float f15;
        androidx.compose.ui.input.pointer.s sVar;
        long j12;
        int size2;
        int i18;
        int size3;
        int i19;
        int size4;
        int i20;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i21 = bVar.f9482n;
            if ((i21 & Integer.MIN_VALUE) != 0) {
                bVar.f9482n = i21 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        b bVar4 = bVar;
        Object objX1 = bVar4.f9481m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i22 = bVar4.f9482n;
        if (i22 == 0) {
            ResultKt.n(objX1);
            o0.g.f114490b.getClass();
            long j13 = o0.g.f114491c;
            float fG = cVar.c().g();
            bVar4.f9469a = cVar;
            pVar2 = pVar;
            bVar4.f9470b = pVar2;
            function12 = function1;
            bVar4.f9471c = function12;
            z11 = z10;
            bVar4.f9473e = z11;
            bVar4.f9474f = 0.0f;
            bVar4.f9475g = 1.0f;
            bVar4.f9477i = j13;
            bVar4.f9478j = 0;
            bVar4.f9476h = fG;
            bVar4.f9479k = 0;
            bVar4.f9482n = 1;
            if (j5.f(cVar, false, null, bVar4, 2, null) != coroutineSingletons) {
                f10 = fG;
                j10 = j13;
                i10 = 0;
                i11 = 0;
                f11 = 1.0f;
                f12 = 0.0f;
                cVar2 = cVar;
            }
            return coroutineSingletons;
        }
        if (i22 != 1) {
            if (i22 != 2) {
                if (i22 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i13 = bVar4.f9480l;
                i16 = bVar4.f9479k;
                float f16 = bVar4.f9476h;
                i17 = bVar4.f9478j;
                j11 = bVar4.f9477i;
                float f17 = bVar4.f9475g;
                f13 = bVar4.f9474f;
                boolean z13 = bVar4.f9473e;
                sVar = (androidx.compose.ui.input.pointer.s) bVar4.f9472d;
                function13 = (Function1) bVar4.f9471c;
                kotlinx.coroutines.channels.p<r5> pVar5 = (kotlinx.coroutines.channels.p) bVar4.f9470b;
                androidx.compose.ui.input.pointer.c cVar5 = (androidx.compose.ui.input.pointer.c) bVar4.f9469a;
                ResultKt.n(objX1);
                cVar4 = cVar5;
                z11 = z13;
                pVar4 = pVar5;
                f15 = f17;
                bVar3 = bVar4;
                f14 = f16;
                objW8 = objX1;
                List<androidx.compose.ui.input.pointer.f0> listE = ((androidx.compose.ui.input.pointer.s) objW8).e();
                size3 = listE.size();
                CoroutineSingletons coroutineSingletons2 = coroutineSingletons;
                i19 = 0;
                while (true) {
                    if (i19 >= size3) {
                        break;
                    }
                    if (listE.get(i19).J()) {
                        break;
                    }
                    i19++;
                }
                boolean z14 = false;
                if (i13 == 0 && !z14) {
                    List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
                    size4 = listE2.size();
                    for (i20 = 0; i20 < size4; i20++) {
                        if (listE2.get(i20).z()) {
                            i10 = i16;
                            f10 = f14;
                            i11 = i17;
                            bVar4 = bVar3;
                            f11 = f15;
                            f12 = f13;
                            pVar2 = pVar4;
                            function12 = function13;
                            j10 = j11;
                            cVar2 = cVar4;
                            coroutineSingletons = coroutineSingletons2;
                        }
                    }
                }
                return Unit.f107790a;
            }
            i10 = bVar4.f9479k;
            f10 = bVar4.f9476h;
            i11 = bVar4.f9478j;
            j10 = bVar4.f9477i;
            f11 = bVar4.f9475g;
            float f18 = bVar4.f9474f;
            boolean z15 = bVar4.f9473e;
            Function1<? super o0.g, Boolean> function14 = (Function1) bVar4.f9471c;
            kotlinx.coroutines.channels.p<r5> pVar6 = (kotlinx.coroutines.channels.p) bVar4.f9470b;
            androidx.compose.ui.input.pointer.c cVar6 = (androidx.compose.ui.input.pointer.c) bVar4.f9469a;
            ResultKt.n(objX1);
            f13 = f18;
            pVar3 = pVar6;
            cVar3 = cVar6;
            function13 = function14;
            z12 = z15;
            androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) objX1;
            List<androidx.compose.ui.input.pointer.f0> listE3 = sVar2.e();
            size = listE3.size();
            int i23 = i10;
            i12 = 0;
            while (true) {
                if (i12 >= size) {
                    break;
                }
                if (listE3.get(i12).J()) {
                    break;
                }
                i12++;
            }
            i13 = 1;
            if (i13 != 0) {
                float fL = t5.l(sVar2);
                float fK = t5.k(sVar2);
                long j14 = t5.j(sVar2);
                if (i11 == 0) {
                    f11 *= fL;
                    f13 += fK;
                    long jW = o0.g.w(j10, j14);
                    int i24 = i11;
                    float fH = t5.h(sVar2, false);
                    float fAbs = Math.abs(1 - f11) * fH;
                    float fAbs2 = Math.abs(((3.1415927f * f13) * fH) / 180.0f);
                    float fM = o0.g.m(jW);
                    if (fAbs > f10 || fAbs2 > f10 || (fM > f10 && function13.invoke(o0.g.d(j14)).booleanValue())) {
                        i14 = (!z12 || fAbs2 >= f10) ? 0 : 1;
                        pVar3.n(r5.b.f9030a);
                        i15 = 1;
                    } else {
                        i14 = i23;
                        i15 = i24;
                    }
                    j12 = jW;
                } else {
                    j12 = j10;
                    i14 = i23;
                    i15 = i11;
                }
                if (i15 != 0) {
                    long jC = t5.c(sVar2, false);
                    float f19 = i14 != 0 ? 0.0f : fK;
                    if (f19 == 0.0f && fL == 1.0f) {
                        o0.g.f114490b.getClass();
                        bVar2 = bVar4;
                        if (!o0.g.l(j14, o0.g.f114491c) && function13.invoke(o0.g.d(j14)).booleanValue()) {
                        }
                        List<androidx.compose.ui.input.pointer.f0> listE4 = sVar2.e();
                        size2 = listE4.size();
                        for (i18 = 0; i18 < size2; i18++) {
                            androidx.compose.ui.input.pointer.f0 f0Var = listE4.get(i18);
                            if (androidx.compose.ui.input.pointer.t.p(f0Var)) {
                                f0Var.a();
                            }
                        }
                    } else {
                        bVar2 = bVar4;
                    }
                    pVar3.n(new r5.a(jC, fL, j14, f19, null));
                    List<androidx.compose.ui.input.pointer.f0> listE42 = sVar2.e();
                    size2 = listE42.size();
                    while (i18 < size2) {
                    }
                } else {
                    bVar2 = bVar4;
                }
                j11 = j12;
            } else {
                bVar2 = bVar4;
                pVar3.n(r5.c.f9032a);
                j11 = j10;
                i14 = i23;
                i15 = i11;
            }
            androidx.compose.ui.input.pointer.u uVar = androidx.compose.ui.input.pointer.u.Final;
            b bVar5 = bVar2;
            bVar5.f9469a = cVar3;
            bVar5.f9470b = pVar3;
            bVar5.f9471c = function13;
            bVar5.f9472d = sVar2;
            bVar5.f9473e = z12;
            bVar5.f9474f = f13;
            bVar5.f9475g = f11;
            bVar5.f9477i = j11;
            bVar5.f9478j = i15;
            bVar5.f9476h = f10;
            bVar5.f9479k = i14;
            bVar5.f9480l = i13;
            bVar5.f9482n = 3;
            objW8 = cVar3.W8(uVar, bVar5);
            if (objW8 != coroutineSingletons) {
                f14 = f10;
                i16 = i14;
                i17 = i15;
                bVar3 = bVar5;
                cVar4 = cVar3;
                z11 = z12;
                pVar4 = pVar3;
                f15 = f11;
                sVar = sVar2;
                List<androidx.compose.ui.input.pointer.f0> listE5 = ((androidx.compose.ui.input.pointer.s) objW8).e();
                size3 = listE5.size();
                CoroutineSingletons coroutineSingletons22 = coroutineSingletons;
                i19 = 0;
                while (true) {
                    if (i19 >= size3) {
                    }
                    i19++;
                }
                boolean z142 = false;
                if (i13 == 0) {
                    List<androidx.compose.ui.input.pointer.f0> listE22 = sVar.e();
                    size4 = listE22.size();
                    while (i20 < size4) {
                    }
                }
                return Unit.f107790a;
            }
            return coroutineSingletons;
        }
        i10 = bVar4.f9479k;
        f10 = bVar4.f9476h;
        i11 = bVar4.f9478j;
        j10 = bVar4.f9477i;
        f11 = bVar4.f9475g;
        f12 = bVar4.f9474f;
        boolean z16 = bVar4.f9473e;
        function12 = (Function1) bVar4.f9471c;
        kotlinx.coroutines.channels.p<r5> pVar7 = (kotlinx.coroutines.channels.p) bVar4.f9470b;
        cVar2 = (androidx.compose.ui.input.pointer.c) bVar4.f9469a;
        ResultKt.n(objX1);
        z11 = z16;
        pVar2 = pVar7;
        bVar4.f9469a = cVar2;
        bVar4.f9470b = pVar2;
        bVar4.f9471c = function12;
        bVar4.f9472d = null;
        bVar4.f9473e = z11;
        bVar4.f9474f = f12;
        bVar4.f9475g = f11;
        bVar4.f9477i = j10;
        bVar4.f9478j = i11;
        bVar4.f9476h = f10;
        bVar4.f9479k = i10;
        bVar4.f9482n = 2;
        objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, null, bVar4, 1, null);
        if (objX1 != coroutineSingletons) {
            kotlinx.coroutines.channels.p<r5> pVar8 = pVar2;
            f13 = f12;
            pVar3 = pVar8;
            androidx.compose.ui.input.pointer.c cVar7 = cVar2;
            function13 = function12;
            z12 = z11;
            cVar3 = cVar7;
            androidx.compose.ui.input.pointer.s sVar22 = (androidx.compose.ui.input.pointer.s) objX1;
            List<androidx.compose.ui.input.pointer.f0> listE32 = sVar22.e();
            size = listE32.size();
            int i232 = i10;
            i12 = 0;
            while (true) {
                if (i12 >= size) {
                }
                i12++;
            }
            i13 = 1;
            if (i13 != 0) {
            }
            androidx.compose.ui.input.pointer.u uVar2 = androidx.compose.ui.input.pointer.u.Final;
            b bVar52 = bVar2;
            bVar52.f9469a = cVar3;
            bVar52.f9470b = pVar3;
            bVar52.f9471c = function13;
            bVar52.f9472d = sVar22;
            bVar52.f9473e = z12;
            bVar52.f9474f = f13;
            bVar52.f9475g = f11;
            bVar52.f9477i = j11;
            bVar52.f9478j = i15;
            bVar52.f9476h = f10;
            bVar52.f9479k = i14;
            bVar52.f9480l = i13;
            bVar52.f9482n = 3;
            objW8 = cVar3.W8(uVar2, bVar52);
            if (objW8 != coroutineSingletons) {
            }
        }
        return coroutineSingletons;
    }

    @qd.l
    public static final androidx.compose.ui.g0 l(@qd.l androidx.compose.ui.g0 g0Var, @qd.l b6 b6Var, @qd.l Function1<? super o0.g, Boolean> function1, boolean z10, boolean z11) {
        return g0Var.w3(new v5(b6Var, function1, z10, z11));
    }

    @qd.l
    public static final androidx.compose.ui.g0 m(@qd.l androidx.compose.ui.g0 g0Var, @qd.l b6 b6Var, boolean z10, boolean z11) {
        return l(g0Var, b6Var, new w5(), z10, z11);
    }

    public static /* synthetic */ androidx.compose.ui.g0 n(androidx.compose.ui.g0 g0Var, b6 b6Var, Function1 function1, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        return l(g0Var, b6Var, function1, z10, z11);
    }

    public static /* synthetic */ androidx.compose.ui.g0 o(androidx.compose.ui.g0 g0Var, b6 b6Var, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        return m(g0Var, b6Var, z10, z11);
    }

    private static final boolean p(o0.g gVar) {
        return true;
    }
}