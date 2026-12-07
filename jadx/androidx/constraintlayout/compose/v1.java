package androidx.constraintlayout.compose;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.layout.u9;
import androidx.compose.runtime.a6;
import androidx.compose.runtime.b5;
import androidx.compose.runtime.b8;
import androidx.compose.runtime.c5;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.t8;
import androidx.compose.ui.node.g;
import androidx.constraintlayout.compose.e2;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MotionCarousel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ah\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a:\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\t2\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\r0\u0014¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aR\u0010 \u001a\u00020\r\"\u0004\b\u0000\u0010\u0019*\u00020\f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a2(\b\u0004\u0010\u001f\u001a\"\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u0015H\u0086\b¢\u0006\u0004\b \u0010!\u001aq\u0010'\u001a\u00020\r\"\u0004\b\u0000\u0010\u0019*\u00020\f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a2G\b\u0004\u0010\u001f\u001aA\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u001d\u0012\u001b\u0012\b\u0012\u00060$R\u00020%0#¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\r0\"¢\u0006\u0002\b\u0015H\u0086\b¢\u0006\u0004\b'\u0010(\u001a.\u0010*\u001a\b\u0012\u0004\u0012\u00020)0#2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0003¢\u0006\u0004\b*\u0010+¨\u00061²\u0006\u000e\u0010-\u001a\u00020,8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010/\u001a\u00020.8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00100\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/constraintlayout/compose/i2;", "motionScene", "", "initialSlotIndex", "numSlots", "", "backwardTransition", "forwardTransition", "slotPrefix", "", "showSlots", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/w1;", "", "Lkotlin/ExtensionFunctionType;", "content", "b", "(Landroidx/constraintlayout/compose/i2;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "i", "showSlot", "Lkotlin/Function0;", "Landroidx/compose/runtime/q;", "function", "a", "(ILjava/lang/String;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "T", "", "items", "Lkotlin/ParameterName;", "name", "item", "itemContent", "l", "(Landroidx/constraintlayout/compose/w1;Ljava/util/List;Lkotlin/jvm/functions/Function3;)V", "Lkotlin/Function2;", "Landroidx/compose/runtime/d9;", "Landroidx/constraintlayout/compose/e2$b;", "Landroidx/constraintlayout/compose/e2;", "properties", "m", "(Landroidx/constraintlayout/compose/w1;Ljava/util/List;Lkotlin/jvm/functions/Function4;)V", "Landroidx/constraintlayout/compose/a2;", "n", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "", "componentWidth", "Landroidx/constraintlayout/compose/j;", "state", "currentIndex", "constraintlayout-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMotionCarousel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionCarousel.kt\nandroidx/constraintlayout/compose/MotionCarouselKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,373:1\n1225#2,6:374\n1225#2,6:380\n1225#2,6:386\n1225#2,6:392\n1225#2,6:398\n1225#2,6:404\n1225#2,6:410\n1225#2,6:429\n1225#2,6:492\n249#3:416\n245#3,12:417\n257#3,2:435\n262#3:438\n279#3,10:439\n278#3:449\n290#3:450\n1#4:437\n149#5:451\n149#5:452\n71#6:453\n69#6,5:454\n74#6:487\n78#6:491\n79#7,6:459\n86#7,4:474\n90#7,2:484\n94#7:490\n368#8,9:465\n377#8:486\n378#8,2:488\n4034#9,6:478\n79#10:498\n112#10,2:499\n81#11:501\n107#11,2:502\n78#12:504\n111#12,2:505\n*S KotlinDebug\n*F\n+ 1 MotionCarousel.kt\nandroidx/constraintlayout/compose/MotionCarouselKt\n*L\n156#1:374,6\n160#1:380,6\n163#1:386,6\n178#1:392,6\n194#1:398,6\n205#1:404,6\n231#1:410,6\n216#1:429,6\n310#1:492,6\n216#1:416\n216#1:417,12\n216#1:435,2\n216#1:438\n216#1:439,10\n216#1:449\n216#1:450\n216#1:437\n257#1:451\n258#1:452\n260#1:453\n260#1:454,5\n260#1:487\n260#1:491\n260#1:459,6\n260#1:474,4\n260#1:484,2\n260#1:490\n260#1:465,9\n260#1:486\n260#1:488,2\n260#1:478,6\n156#1:498\n156#1:499,2\n160#1:501\n160#1:502,2\n163#1:504\n163#1:505,2\n*E\n"})
public final class v1 {

    /* JADX INFO: compiled from: MotionCarousel.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class a extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f38420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f38421c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f38422d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f38423e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f38424f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(int i10, String str, boolean z10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, int i11) {
            super(2);
            this.f38420b = i10;
            this.f38421c = str;
            this.f38422d = z10;
            this.f38423e = function2;
            this.f38424f = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            v1.a(this.f38420b, this.f38421c, this.f38422d, this.f38423e, h0Var, n6.a(this.f38424f | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/constraintlayout/compose/e2;", "", "d", "(Landroidx/constraintlayout/compose/e2;Landroidx/compose/runtime/h0;I)V", "androidx/constraintlayout/compose/d2$b"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nMotionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutKt$MotionLayout$contentDelegate$2\n+ 2 MotionCarousel.kt\nandroidx/constraintlayout/compose/MotionCarouselKt\n*L\n1#1,276:1\n233#2,4:277\n247#2:281\n*E\n"})
    public static final class b extends Lambda implements Function3<e2, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e5 f38425b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c1 f38426c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.h2 f38427d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f38428e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f38429f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ d9 f38430g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f38431h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f38432i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f38433j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ c5 f38434k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e5 e5Var, c1 c1Var, androidx.compose.ui.node.h2 h2Var, int i10, int i11, d9 d9Var, String str, boolean z10, int i12, c5 c5Var) {
            super(3);
            this.f38425b = e5Var;
            this.f38426c = c1Var;
            this.f38427d = h2Var;
            this.f38428e = i10;
            this.f38429f = i11;
            this.f38430g = d9Var;
            this.f38431h = str;
            this.f38432i = z10;
            this.f38433j = i12;
            this.f38434k = c5Var;
        }

        @androidx.compose.runtime.q
        public final void d(e2 e2Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-23317463, i10, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:264)");
            }
            this.f38425b.setValue(Unit.f107790a);
            if (this.f38426c.d() == null && this.f38427d.a() == o.Unknown) {
                this.f38427d.b(o.Content);
            }
            h0Var.N(-1854403913);
            h0Var.N(1187106508);
            int i11 = 0;
            while (i11 < this.f38428e) {
                int iH = (this.f38434k.h() + i11) - this.f38429f;
                boolean z10 = iH >= 0 && iH < ((a2) this.f38430g.getValue()).count();
                String str = this.f38431h;
                boolean z11 = this.f38432i;
                int i12 = i11;
                androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(-2020349941, true, new g(z10, this.f38430g, e2Var, str, i12, iH), h0Var, 54);
                int i13 = this.f38433j >> 12;
                v1.a(i12, str, z11, gVarE, h0Var, (i13 & 896) | (i13 & org.objectweb.asm.w.Y1) | 3072);
                i11 = i12 + 1;
            }
            h0Var.J();
            h0Var.J();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(e2 e2Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(e2Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionCarousel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$1$1", f = "MotionCarousel.kt", i = {}, l = {org.objectweb.asm.w.E3}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38435a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d9<a2> f38436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.constraintlayout.compose.carousel.b<String> f38437c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f38438d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e5<androidx.constraintlayout.compose.j> f38439e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(d9<? extends a2> d9Var, androidx.constraintlayout.compose.carousel.b<String> bVar, String str, e5<androidx.constraintlayout.compose.j> e5Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f38436b = d9Var;
            this.f38437c = bVar;
            this.f38438d = str;
            this.f38439e = e5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f38436b, this.f38437c, this.f38438d, this.f38439e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f38435a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (((androidx.constraintlayout.compose.j) this.f38439e.getValue()).j() + 1 < ((a2) this.f38436b.getValue()).count()) {
                    androidx.constraintlayout.compose.j jVar = (androidx.constraintlayout.compose.j) this.f38439e.getValue();
                    jVar.o(jVar.j() + 1);
                    androidx.constraintlayout.compose.carousel.b<String> bVar = this.f38437c;
                    String str = this.f38438d;
                    this.f38435a = 1;
                    if (bVar.O(str, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.f107790a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            ((androidx.constraintlayout.compose.j) this.f38439e.getValue()).n(u1.FORWARD);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: MotionCarousel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$2$1", f = "MotionCarousel.kt", i = {}, l = {209}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.constraintlayout.compose.carousel.b<String> f38441b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f38442c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e5<androidx.constraintlayout.compose.j> f38443d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(androidx.constraintlayout.compose.carousel.b<String> bVar, String str, e5<androidx.constraintlayout.compose.j> e5Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f38441b = bVar;
            this.f38442c = str;
            this.f38443d = e5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f38441b, this.f38442c, this.f38443d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f38440a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (((androidx.constraintlayout.compose.j) this.f38443d.getValue()).j() > 0) {
                    ((androidx.constraintlayout.compose.j) this.f38443d.getValue()).o(r4.j() - 1);
                }
                androidx.constraintlayout.compose.carousel.b<String> bVar = this.f38441b;
                String str = this.f38442c;
                this.f38440a = 1;
                if (bVar.O(str, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            ((androidx.constraintlayout.compose.j) this.f38443d.getValue()).n(u1.FORWARD);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: MotionCarousel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "<anonymous parameter 0>", "<anonymous parameter 1>", "Landroidx/constraintlayout/compose/carousel/h;", "d", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/constraintlayout/compose/carousel/h;"}, k = 3, mv = {1, 8, 0})
    static final class e extends Lambda implements Function2<String, String, androidx.constraintlayout.compose.carousel.h> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f38444b = new e(2);

        e() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final androidx.constraintlayout.compose.carousel.h invoke(String str, String str2) {
            return new androidx.constraintlayout.compose.carousel.d(0.3f);
        }
    }

    /* JADX INFO: compiled from: MotionCarousel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/unit/v;", "size", "", "d", "(J)V"}, k = 3, mv = {1, 8, 0})
    static final class f extends Lambda implements Function1<androidx.compose.ui.unit.v, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b5 f38445b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(b5 b5Var) {
            super(1);
            this.f38445b = b5Var;
        }

        public final void d(long j10) {
            this.f38445b.A((int) (j10 >> 32));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.unit.v vVar) {
            d(vVar.q());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionCarousel.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {1, 8, 0})
    static final class g extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f38446b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d9<a2> f38447c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e2 f38448d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f38449e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f38450f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f38451g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(boolean z10, d9<? extends a2> d9Var, e2 e2Var, String str, int i10, int i11) {
            super(2);
            this.f38446b = z10;
            this.f38447c = d9Var;
            this.f38448d = e2Var;
            this.f38449e = str;
            this.f38450f = i10;
            this.f38451g = i11;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if ((i10 & 3) == 2 && h0Var.n()) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2020349941, i10, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
            }
            if (this.f38446b) {
                if (((a2) this.f38447c.getValue()).b()) {
                    h0Var.N(-2023112919);
                    ((androidx.compose.runtime.internal.z) ((a2) this.f38447c.getValue()).c(this.f38451g, this.f38448d.n(this.f38449e + this.f38450f, h0Var, 0))).invoke(h0Var, 0);
                    h0Var.J();
                } else {
                    h0Var.N(-2022913031);
                    ((androidx.compose.runtime.internal.z) ((a2) this.f38447c.getValue()).d(this.f38451g)).invoke(h0Var, 0);
                    h0Var.J();
                }
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionCarousel.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class h extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i2 f38452b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f38453c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f38454d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f38455e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f38456f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f38457g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f38458h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function1<w1, Unit> f38459i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f38460j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ int f38461k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        h(i2 i2Var, int i10, int i11, String str, String str2, String str3, boolean z10, Function1<? super w1, Unit> function1, int i12, int i13) {
            super(2);
            this.f38452b = i2Var;
            this.f38453c = i10;
            this.f38454d = i11;
            this.f38455e = str;
            this.f38456f = str2;
            this.f38457g = str3;
            this.f38458h = z10;
            this.f38459i = function1;
            this.f38460j = i12;
            this.f38461k = i13;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            v1.b(this.f38452b, this.f38453c, this.f38454d, this.f38455e, this.f38456f, this.f38457g, this.f38458h, this.f38459i, h0Var, n6.a(this.f38460j | 1), this.f38461k);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionCarousel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "index", "", "d", "(ILandroidx/compose/runtime/h0;I)V"}, k = 3, mv = {1, 8, 0})
    public static final class i extends Lambda implements Function3<Integer, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<T, androidx.compose.runtime.h0, Integer, Unit> f38462b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List<T> f38463c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(Function3<? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, List<? extends T> list) {
            super(3);
            this.f38462b = function3;
            this.f38463c = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @androidx.compose.runtime.q
        public final void d(int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            if ((i11 & 6) == 0) {
                i11 |= h0Var.T(i10) ? 4 : 2;
            }
            if ((i11 & 19) == 18 && h0Var.n()) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(85623574, i11, -1, "androidx.constraintlayout.compose.items.<anonymous> (MotionCarousel.kt:278)");
            }
            this.f38462b.r((T) this.f38463c.get(i10), h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(Integer num, androidx.compose.runtime.h0 h0Var, Integer num2) {
            d(num.intValue(), h0Var, num2.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionCarousel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u00060\u0004R\u00020\u00050\u0003H\u000b¢\u0006\u0004\b\b\u0010\t"}, d2 = {"T", "", "index", "Landroidx/compose/runtime/d9;", "Landroidx/constraintlayout/compose/e2$b;", "Landroidx/constraintlayout/compose/e2;", "properties", "", "d", "(ILandroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {1, 8, 0})
    public static final class j extends Lambda implements Function4<Integer, d9<? extends e2.b>, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function4<T, d9<e2.b>, androidx.compose.runtime.h0, Integer, Unit> f38464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List<T> f38465c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(Function4<? super T, ? super d9<e2.b>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, List<? extends T> list) {
            super(4);
            this.f38464b = function4;
            this.f38465c = list;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(Integer num, d9<? extends e2.b> d9Var, androidx.compose.runtime.h0 h0Var, Integer num2) {
            d(num.intValue(), d9Var, h0Var, num2.intValue());
            return Unit.f107790a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @androidx.compose.runtime.q
        public final void d(int i10, d9<e2.b> d9Var, androidx.compose.runtime.h0 h0Var, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = (h0Var.T(i10) ? 4 : 2) | i11;
            } else {
                i12 = i11;
            }
            if ((i11 & 48) == 0) {
                i12 |= h0Var.M(d9Var) ? 32 : 16;
            }
            if ((i12 & org.objectweb.asm.w.H2) == 146 && h0Var.n()) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1304172608, i12, -1, "androidx.constraintlayout.compose.itemsWithProperties.<anonymous> (MotionCarousel.kt:302)");
            }
            this.f38464b.H((T) this.f38465c.get(i10), d9Var, h0Var, Integer.valueOf(i12 & org.objectweb.asm.w.Y1));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: MotionCarousel.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/constraintlayout/compose/x1;", "d", "()Landroidx/constraintlayout/compose/x1;"}, k = 3, mv = {1, 8, 0})
    static final class k extends Lambda implements Function0<x1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d9<Function1<w1, Unit>> f38466b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        k(d9<? extends Function1<? super w1, Unit>> d9Var) {
            super(0);
            this.f38466b = d9Var;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final x1 invoke() {
            x1 x1Var = new x1();
            ((Function1) this.f38466b.getValue()).invoke(x1Var);
            return x1Var;
        }
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void a(int i10, @qd.l String str, boolean z10, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1970516035);
        if ((i11 & 6) == 0) {
            i12 = (h0VarA0.T(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= h0VarA0.M(str) ? 32 : 16;
        }
        if ((i11 & i5.R0) == 0) {
            i12 |= h0VarA0.P(z10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= h0VarA0.t0(function2) ? 2048 : 1024;
        }
        if ((i12 & 1171) == 1170 && h0VarA0.n()) {
            h0VarA0.E();
        } else {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1970516035, i12, -1, "androidx.constraintlayout.compose.ItemHolder (MotionCarousel.kt:250)");
            }
            androidx.compose.ui.g0 g0VarD = y.d(androidx.compose.ui.g0.O, str + i10, null, 2, null);
            if (z10) {
                float f10 = 20;
                g0VarD = androidx.compose.foundation.c1.i(androidx.compose.ui.draw.l.a(g0VarD, androidx.compose.foundation.shape.o.h(f10)), 2, androidx.compose.ui.graphics.j2.c(0, 0, 0, 60), androidx.compose.foundation.shape.o.h(f10));
            }
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarD);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0 function0B = aVar.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            q9.o(h0VarA0, g0VarN, aVar.g());
            if (androidx.compose.foundation.r0.a((i12 >> 9) & 14, function2, h0VarA0)) {
                androidx.compose.runtime.j0.P();
            }
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new a(i10, str, z10, function2, i11));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0113  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(@qd.l i2 i2Var, int i10, int i11, @qd.m String str, @qd.m String str2, @qd.m String str3, boolean z10, @qd.l Function1<? super w1, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i12, int i13) {
        i2 i2Var2;
        int i14;
        int i15;
        String str4;
        int i16;
        String str5;
        int i17;
        String str6;
        int i18;
        boolean z11;
        int i19;
        Object objR0;
        h0.a aVar;
        String str7;
        float fD;
        Object objR02;
        Object objR03;
        c5 c5Var;
        String str8;
        Map mapW;
        Object objR04;
        e5 e5Var;
        float f10;
        String str9;
        e5 e5Var2;
        d9<a2> d9Var;
        Object objR05;
        Object objR06;
        Object objR07;
        boolean z12;
        String str10;
        String str11;
        e5 e5Var3;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1035994944);
        if ((i13 & 1) != 0) {
            i14 = i12 | 6;
            i2Var2 = i2Var;
        } else {
            i2Var2 = i2Var;
            if ((i12 & 6) == 0) {
                i14 = (h0VarA0.M(i2Var2) ? 4 : 2) | i12;
            } else {
                i14 = i12;
            }
        }
        if ((i13 & 2) != 0) {
            i14 |= 48;
        } else if ((i12 & 48) == 0) {
            i14 |= h0VarA0.T(i10) ? 32 : 16;
        }
        if ((i13 & 4) != 0) {
            i14 |= i5.R0;
            i15 = i11;
        } else {
            i15 = i11;
            if ((i12 & i5.R0) == 0) {
                i14 |= h0VarA0.T(i15) ? 256 : 128;
            }
        }
        int i20 = i13 & 8;
        if (i20 != 0) {
            i14 |= 3072;
        } else {
            if ((i12 & 3072) == 0) {
                str4 = str;
                i14 |= h0VarA0.M(str4) ? 2048 : 1024;
            }
            i16 = i13 & 16;
            if (i16 == 0) {
                i14 |= 24576;
            } else {
                if ((i12 & 24576) == 0) {
                    str5 = str2;
                    i14 |= h0VarA0.M(str5) ? 16384 : 8192;
                }
                i17 = i13 & 32;
                if (i17 == 0) {
                    if ((196608 & i12) == 0) {
                        str6 = str3;
                        i14 |= h0VarA0.M(str6) ? 131072 : 65536;
                    }
                    i18 = i13 & 64;
                    if (i18 == 0) {
                        i14 |= 1572864;
                        z11 = z10;
                    } else {
                        z11 = z10;
                        if ((i12 & 1572864) == 0) {
                            i14 |= h0VarA0.P(z11) ? 1048576 : 524288;
                        }
                    }
                    if ((i13 & 128) == 0) {
                        i14 |= 12582912;
                    } else if ((i12 & 12582912) == 0) {
                        i14 |= h0VarA0.t0(function1) ? 8388608 : 4194304;
                    }
                    i19 = i14;
                    if ((4793491 & i19) == 4793490 || !h0VarA0.n()) {
                        String str12 = i20 == 0 ? "backward" : str4;
                        if (i16 != 0) {
                            str5 = "forward";
                        }
                        String str13 = i17 == 0 ? "slot" : str6;
                        boolean z13 = i18 == 0 ? false : z11;
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1035994944, i19, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                        }
                        d9<a2> d9VarN = n(function1, h0VarA0, (i19 >> 21) & 14);
                        objR0 = h0VarA0.r0();
                        aVar = androidx.compose.runtime.h0.f30440a;
                        if (objR0 == aVar.a()) {
                            objR0 = a6.b(1000.0f);
                            h0VarA0.h0(objR0);
                        }
                        b5 b5Var = (b5) objR0;
                        String str14 = str5;
                        str7 = str12;
                        androidx.constraintlayout.compose.carousel.b bVarJ = androidx.constraintlayout.compose.carousel.a.j("start", null, null, h0VarA0, 6, 6);
                        fD = bVarJ.u().d() / b5Var.d();
                        objR02 = h0VarA0.r0();
                        if (objR02 == aVar.a()) {
                            e5 e5VarL = t8.l(new androidx.constraintlayout.compose.j(u1.FORWARD, 0, 0, false, false), null, 2, null);
                            h0VarA0.h0(e5VarL);
                            objR02 = e5VarL;
                        }
                        e5 e5Var4 = (e5) objR02;
                        objR03 = h0VarA0.r0();
                        if (objR03 == aVar.a()) {
                            objR03 = b8.b(0);
                            h0VarA0.h0(objR03);
                        }
                        c5Var = (c5) objR03;
                        if (c5Var.h() != 0) {
                            mapW = MapsKt.W(new Pair(Float.valueOf(0.0f), "start"), new Pair(Float.valueOf(b5Var.d()), "next"));
                        } else if (c5Var.h() == ((a2) d9VarN.getValue()).count() - 1) {
                            mapW = MapsKt.W(new Pair(Float.valueOf(-b5Var.d()), "previous"), new Pair(Float.valueOf(0.0f), "start"));
                        } else {
                            str8 = "start";
                            mapW = MapsKt.W(new Pair(Float.valueOf(-b5Var.d()), "previous"), new Pair(Float.valueOf(0.0f), "start"), new Pair(Float.valueOf(b5Var.d()), "next"));
                            objR04 = h0VarA0.r0();
                            if (objR04 == aVar.a()) {
                                objR04 = t8.l(str14, null, 2, null);
                                h0VarA0.h0(objR04);
                            }
                            e5Var = (e5) objR04;
                            if (fD >= 0.0f || ((androidx.constraintlayout.compose.j) e5Var4.getValue()).j() <= 0) {
                                ((androidx.constraintlayout.compose.j) e5Var4.getValue()).n(u1.FORWARD);
                                e5Var.setValue(str14);
                                f10 = fD;
                            } else {
                                ((androidx.constraintlayout.compose.j) e5Var4.getValue()).n(u1.BACKWARD);
                                e5Var.setValue(str7);
                                f10 = (-1) * fD;
                            }
                            h0VarA0.N(1162062662);
                            if (bVarJ.B()) {
                                str9 = str14;
                                e5Var2 = e5Var;
                                if (((androidx.constraintlayout.compose.j) e5Var4.getValue()).i() == u1.FORWARD && ((String) bVarJ.p()).equals("next")) {
                                    h0VarA0.N(1664382685);
                                    Boolean bool = Boolean.TRUE;
                                    boolean zM = h0VarA0.M(d9VarN) | h0VarA0.M(bVarJ);
                                    Object objR08 = h0VarA0.r0();
                                    if (zM || objR08 == aVar.a()) {
                                        objR08 = new c(d9VarN, bVarJ, str8, e5Var4, null);
                                        d9Var = d9VarN;
                                        e5Var3 = e5Var4;
                                        h0VarA0.h0(objR08);
                                    } else {
                                        d9Var = d9VarN;
                                        e5Var3 = e5Var4;
                                    }
                                    androidx.compose.runtime.y1.i(bool, (Function2) objR08, h0VarA0, 6);
                                    h0VarA0.J();
                                } else {
                                    d9Var = d9VarN;
                                    String str15 = str8;
                                    e5Var3 = e5Var4;
                                    if (((androidx.constraintlayout.compose.j) e5Var3.getValue()).i() == u1.BACKWARD && ((String) bVarJ.p()).equals("previous")) {
                                        h0VarA0.N(1664841950);
                                        Boolean bool2 = Boolean.TRUE;
                                        boolean zM2 = h0VarA0.M(bVarJ);
                                        Object objR09 = h0VarA0.r0();
                                        if (zM2 || objR09 == aVar.a()) {
                                            objR09 = new d(bVarJ, str15, e5Var3, null);
                                            h0VarA0.h0(objR09);
                                        }
                                        androidx.compose.runtime.y1.i(bool2, (Function2) objR09, h0VarA0, 6);
                                        h0VarA0.J();
                                    } else {
                                        h0VarA0.N(1665103342);
                                        h0VarA0.J();
                                    }
                                }
                                c5Var.o(((androidx.constraintlayout.compose.j) e5Var3.getValue()).j());
                            } else {
                                str9 = str14;
                                e5Var2 = e5Var;
                                d9Var = d9VarN;
                            }
                            h0VarA0.J();
                            String str16 = (String) e5Var2.getValue();
                            androidx.compose.ui.g0 g0VarF = u9.f(androidx.compose.ui.g0.O, 0.0f, 1, null);
                            androidx.compose.ui.graphics.h2.f32494b.getClass();
                            androidx.compose.ui.g0 g0VarE = androidx.constraintlayout.compose.carousel.a.e(androidx.compose.foundation.y.d(g0VarF, androidx.compose.ui.graphics.h2.l(), null, 2, null), bVarJ, mapW, u3.Horizontal, false, true, null, e.f38444b, null, 0.0f, 424, null);
                            objR05 = h0VarA0.r0();
                            if (objR05 == aVar.a()) {
                                objR05 = new f(b5Var);
                                h0VarA0.h0(objR05);
                            }
                            androidx.compose.ui.g0 g0VarA = androidx.compose.ui.layout.h2.a(g0VarE, (Function1) objR05);
                            h0.f38025b.getClass();
                            int iB = h0.b();
                            c1.f37661e.getClass();
                            c1 c1VarA = c1.a();
                            objR06 = h0VarA0.r0();
                            if (objR06 == aVar.a()) {
                                objR06 = t8.k(Unit.f107790a, t8.o());
                                h0VarA0.h0(objR06);
                            }
                            e5 e5Var5 = (e5) objR06;
                            objR07 = h0VarA0.r0();
                            Object obj = objR07;
                            if (objR07 == aVar.a()) {
                                androidx.compose.ui.node.h2 h2Var = new androidx.compose.ui.node.h2();
                                h2Var.b(o.Unknown);
                                h0VarA0.h0(h2Var);
                                obj = h2Var;
                            }
                            androidx.compose.ui.node.h2 h2Var2 = (androidx.compose.ui.node.h2) obj;
                            b bVar = new b(e5Var5, c1VarA, h2Var2, i15, i10, d9Var, str13, z13, i19, c5Var);
                            String str17 = str13;
                            boolean z14 = z13;
                            d2.e(i2Var2, f10, str16, 257, iB, g0VarA, e5Var5, h2Var2, c1VarA, androidx.compose.runtime.internal.a0.e(-23317463, true, bVar, h0VarA0, 54), h0VarA0, 806879232 | (i19 & 14) | (androidx.compose.ui.node.h2.f34609b << 21));
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            z12 = z14;
                            str10 = str17;
                            str11 = str9;
                        }
                        str8 = "start";
                        objR04 = h0VarA0.r0();
                        if (objR04 == aVar.a()) {
                        }
                        e5Var = (e5) objR04;
                        if (fD >= 0.0f) {
                            ((androidx.constraintlayout.compose.j) e5Var4.getValue()).n(u1.FORWARD);
                            e5Var.setValue(str14);
                            f10 = fD;
                            h0VarA0.N(1162062662);
                            if (bVarJ.B()) {
                            }
                            h0VarA0.J();
                            String str162 = (String) e5Var2.getValue();
                            androidx.compose.ui.g0 g0VarF2 = u9.f(androidx.compose.ui.g0.O, 0.0f, 1, null);
                            androidx.compose.ui.graphics.h2.f32494b.getClass();
                            androidx.compose.ui.g0 g0VarE2 = androidx.constraintlayout.compose.carousel.a.e(androidx.compose.foundation.y.d(g0VarF2, androidx.compose.ui.graphics.h2.l(), null, 2, null), bVarJ, mapW, u3.Horizontal, false, true, null, e.f38444b, null, 0.0f, 424, null);
                            objR05 = h0VarA0.r0();
                            if (objR05 == aVar.a()) {
                            }
                            androidx.compose.ui.g0 g0VarA2 = androidx.compose.ui.layout.h2.a(g0VarE2, (Function1) objR05);
                            h0.f38025b.getClass();
                            int iB2 = h0.b();
                            c1.f37661e.getClass();
                            c1 c1VarA2 = c1.a();
                            objR06 = h0VarA0.r0();
                            if (objR06 == aVar.a()) {
                            }
                            e5 e5Var52 = (e5) objR06;
                            objR07 = h0VarA0.r0();
                            Object obj2 = objR07;
                            if (objR07 == aVar.a()) {
                            }
                            androidx.compose.ui.node.h2 h2Var22 = (androidx.compose.ui.node.h2) obj2;
                            b bVar2 = new b(e5Var52, c1VarA2, h2Var22, i15, i10, d9Var, str13, z13, i19, c5Var);
                            String str172 = str13;
                            boolean z142 = z13;
                            d2.e(i2Var2, f10, str162, 257, iB2, g0VarA2, e5Var52, h2Var22, c1VarA2, androidx.compose.runtime.internal.a0.e(-23317463, true, bVar2, h0VarA0, 54), h0VarA0, 806879232 | (i19 & 14) | (androidx.compose.ui.node.h2.f34609b << 21));
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            z12 = z142;
                            str10 = str172;
                            str11 = str9;
                        }
                    } else {
                        h0VarA0.E();
                        str11 = str5;
                        z12 = z11;
                        str10 = str6;
                        str7 = str4;
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((m6) o7VarC0).a(new h(i2Var, i10, i11, str7, str11, str10, z12, function1, i12, i13));
                        return;
                    }
                    return;
                }
                i14 |= n.c.f61245m;
                str6 = str3;
                i18 = i13 & 64;
                if (i18 == 0) {
                }
                if ((i13 & 128) == 0) {
                }
                i19 = i14;
                if ((4793491 & i19) == 4793490) {
                    if (i20 == 0) {
                    }
                    if (i16 != 0) {
                    }
                    if (i17 == 0) {
                    }
                    if (i18 == 0) {
                    }
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    d9<a2> d9VarN2 = n(function1, h0VarA0, (i19 >> 21) & 14);
                    objR0 = h0VarA0.r0();
                    aVar = androidx.compose.runtime.h0.f30440a;
                    if (objR0 == aVar.a()) {
                    }
                    b5 b5Var2 = (b5) objR0;
                    String str142 = str5;
                    str7 = str12;
                    androidx.constraintlayout.compose.carousel.b bVarJ2 = androidx.constraintlayout.compose.carousel.a.j("start", null, null, h0VarA0, 6, 6);
                    fD = bVarJ2.u().d() / b5Var2.d();
                    objR02 = h0VarA0.r0();
                    if (objR02 == aVar.a()) {
                    }
                    e5 e5Var42 = (e5) objR02;
                    objR03 = h0VarA0.r0();
                    if (objR03 == aVar.a()) {
                    }
                    c5Var = (c5) objR03;
                    if (c5Var.h() != 0) {
                    }
                    str8 = "start";
                    objR04 = h0VarA0.r0();
                    if (objR04 == aVar.a()) {
                    }
                    e5Var = (e5) objR04;
                    if (fD >= 0.0f) {
                    }
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            str5 = str2;
            i17 = i13 & 32;
            if (i17 == 0) {
            }
            str6 = str3;
            i18 = i13 & 64;
            if (i18 == 0) {
            }
            if ((i13 & 128) == 0) {
            }
            i19 = i14;
            if ((4793491 & i19) == 4793490) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        str4 = str;
        i16 = i13 & 16;
        if (i16 == 0) {
        }
        str5 = str2;
        i17 = i13 & 32;
        if (i17 == 0) {
        }
        str6 = str3;
        i18 = i13 & 64;
        if (i18 == 0) {
        }
        if ((i13 & 128) == 0) {
        }
        i19 = i14;
        if ((4793491 & i19) == 4793490) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    private static final float c(b5 b5Var) {
        return b5Var.d();
    }

    private static final void d(b5 b5Var, float f10) {
        b5Var.A(f10);
    }

    private static final androidx.constraintlayout.compose.j e(e5<androidx.constraintlayout.compose.j> e5Var) {
        return (androidx.constraintlayout.compose.j) e5Var.getValue();
    }

    private static final void f(e5<androidx.constraintlayout.compose.j> e5Var, androidx.constraintlayout.compose.j jVar) {
        e5Var.setValue(jVar);
    }

    private static final int g(c5 c5Var) {
        return c5Var.h();
    }

    private static final void h(c5 c5Var, int i10) {
        c5Var.o(i10);
    }

    public static final void i(b5 b5Var, float f10) {
        b5Var.A(f10);
    }

    public static final androidx.constraintlayout.compose.j j(e5 e5Var) {
        return (androidx.constraintlayout.compose.j) e5Var.getValue();
    }

    public static final int k(c5 c5Var) {
        return c5Var.h();
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void l(@qd.l w1 w1Var, @qd.l List<? extends T> list, @qd.l Function3<? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
        w1Var.a(list.size(), new androidx.compose.runtime.internal.z(85623574, true, new i(function3, list)));
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void m(@qd.l w1 w1Var, @qd.l List<? extends T> list, @qd.l Function4<? super T, ? super d9<e2.b>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        w1Var.e(list.size(), new androidx.compose.runtime.internal.z(1304172608, true, new j(function4, list)));
    }

    @androidx.compose.runtime.q
    private static final d9<a2> n(Function1<? super w1, Unit> function1, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1507876322, i10, -1, "androidx.constraintlayout.compose.rememberStateOfItemsProvider (MotionCarousel.kt:307)");
        }
        d9 d9VarW = t8.w(function1, h0Var, i10 & 14);
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = t8.e(new k(d9VarW));
            h0Var.h0(objR0);
        }
        d9<a2> d9Var = (d9) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9Var;
    }
}