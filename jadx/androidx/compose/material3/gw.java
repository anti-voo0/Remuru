package androidx.compose.material3;

import androidx.compose.ui.layout.t2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SegmentedButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R0\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Landroidx/compose/material3/gw;", "Landroidx/compose/ui/layout/m1;", "Lkotlinx/coroutines/r0;", "scope", "Landroidx/compose/animation/core/n;", "", "animationSpec", "<init>", "(Lkotlinx/coroutines/r0;Landroidx/compose/animation/core/n;)V", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "Lkotlinx/coroutines/r0;", "i", "()Lkotlinx/coroutines/r0;", "b", "Landroidx/compose/animation/core/n;", "h", "()Landroidx/compose/animation/core/n;", "Landroidx/compose/animation/core/c;", "Landroidx/compose/animation/core/r;", "c", "Landroidx/compose/animation/core/c;", "g", "()Landroidx/compose/animation/core/c;", "k", "(Landroidx/compose/animation/core/c;)V", "animatable", "d", "Ljava/lang/Integer;", "initialOffset", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nSegmentedButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonContentMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,848:1\n150#2,3:849\n34#2,6:852\n153#2:858\n168#2,13:859\n150#2,3:872\n34#2,6:875\n153#2:881\n168#2,13:882\n168#2,13:895\n34#2,6:909\n34#2,6:915\n1#3:908\n*S KotlinDebug\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonContentMeasurePolicy\n*L\n419#1:849,3\n419#1:852,6\n419#1:858\n420#1:859,13\n421#1:872,3\n421#1:875,6\n421#1:881\n422#1:882,13\n423#1:895,13\n447#1:909,6\n454#1:915,6\n*E\n"})
public final class gw implements androidx.compose.ui.layout.m1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f22354e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f22355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.n<Integer> f22356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private androidx.compose.animation.core.c<Integer, androidx.compose.animation.core.r> f22357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Integer f22358d;

    /* JADX INFO: compiled from: SegmentedButton.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SegmentedButtonContentMeasurePolicy$measure$1", f = "SegmentedButton.kt", i = {}, l = {442}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f22359a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<Integer, androidx.compose.animation.core.r> f22360b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f22361c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ gw f22362d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.animation.core.c<Integer, androidx.compose.animation.core.r> cVar, int i10, gw gwVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22360b = cVar;
            this.f22361c = i10;
            this.f22362d = gwVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f22360b, this.f22361c, this.f22362d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f22359a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c<Integer, androidx.compose.animation.core.r> cVar = this.f22360b;
                Integer num = new Integer(this.f22361c);
                androidx.compose.animation.core.n<Integer> nVarH = this.f22362d.h();
                this.f22359a = 1;
                if (androidx.compose.animation.core.c.i(cVar, num, nVarH, null, null, this, 12, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public gw(@qd.l kotlinx.coroutines.r0 r0Var, @qd.l androidx.compose.animation.core.n<Integer> nVar) {
        this.f22355a = r0Var;
        this.f22356b = nVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(List list, androidx.compose.ui.layout.h1 h1Var, gw gwVar, int i10, List list2, int i11, t2.a aVar) {
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            androidx.compose.ui.layout.t2 t2Var = (androidx.compose.ui.layout.t2) list.get(i12);
            t2.a.P(aVar, t2Var, 0, androidx.compose.material.p3.a(t2Var, i11, 2), 0.0f, 4, null);
        }
        int iF8 = h1Var.f8(uw.f28032b) + h1Var.f8(jw.f23983a.o());
        androidx.compose.animation.core.c<Integer, androidx.compose.animation.core.r> cVar = gwVar.f22357c;
        int iIntValue = iF8 + (cVar != null ? ((Number) cVar.v()).intValue() : i10);
        int size2 = list2.size();
        for (int i13 = 0; i13 < size2; i13++) {
            androidx.compose.ui.layout.t2 t2Var2 = (androidx.compose.ui.layout.t2) list2.get(i13);
            t2.a.P(aVar, t2Var2, iIntValue, androidx.compose.material.p3.a(t2Var2, i11, 2), 0.0f, 4, null);
        }
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.layout.m1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l final androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends List<? extends androidx.compose.ui.layout.e1>> list, long j10) {
        Object obj;
        Object obj2;
        Object obj3;
        List<? extends androidx.compose.ui.layout.e1> list2 = list.get(0);
        int i10 = 1;
        List<? extends androidx.compose.ui.layout.e1> list3 = list.get(1);
        final ArrayList arrayList = new ArrayList(list2.size());
        int size = list2.size();
        int iA = 0;
        while (iA < size) {
            iA = androidx.compose.foundation.lazy.layout.h1.a(list2.get(iA), j10, arrayList, iA, 1);
        }
        if (arrayList.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList.get(0);
            int iW1 = ((androidx.compose.ui.layout.t2) obj).w1();
            int iL = CollectionsKt.L(arrayList);
            if (1 <= iL) {
                int i11 = 1;
                while (true) {
                    Object obj4 = arrayList.get(i11);
                    int iW12 = ((androidx.compose.ui.layout.t2) obj4).w1();
                    if (iW1 < iW12) {
                        obj = obj4;
                        iW1 = iW12;
                    }
                    if (i11 == iL) {
                        break;
                    }
                    i11++;
                }
            }
        }
        androidx.compose.ui.layout.t2 t2Var = (androidx.compose.ui.layout.t2) obj;
        int iW13 = t2Var != null ? t2Var.w1() : 0;
        final ArrayList arrayList2 = new ArrayList(list3.size());
        int size2 = list3.size();
        int iA2 = 0;
        while (iA2 < size2) {
            iA2 = androidx.compose.foundation.lazy.layout.h1.a(list3.get(iA2), j10, arrayList2, iA2, 1);
        }
        if (arrayList2.isEmpty()) {
            obj2 = null;
        } else {
            obj2 = arrayList2.get(0);
            int iW14 = ((androidx.compose.ui.layout.t2) obj2).w1();
            int iL2 = CollectionsKt.L(arrayList2);
            if (1 <= iL2) {
                int i12 = 1;
                while (true) {
                    Object obj5 = arrayList2.get(i12);
                    int iW15 = ((androidx.compose.ui.layout.t2) obj5).w1();
                    if (iW14 < iW15) {
                        obj2 = obj5;
                        iW14 = iW15;
                    }
                    if (i12 == iL2) {
                        break;
                    }
                    i12++;
                }
            }
        }
        androidx.compose.ui.layout.t2 t2Var2 = (androidx.compose.ui.layout.t2) obj2;
        Integer numValueOf = t2Var2 != null ? Integer.valueOf(t2Var2.w1()) : null;
        if (arrayList2.isEmpty()) {
            obj3 = null;
        } else {
            obj3 = arrayList2.get(0);
            int iT1 = ((androidx.compose.ui.layout.t2) obj3).t1();
            int iL3 = CollectionsKt.L(arrayList2);
            if (1 <= iL3) {
                while (true) {
                    Object obj6 = arrayList2.get(i10);
                    int iT12 = ((androidx.compose.ui.layout.t2) obj6).t1();
                    if (iT1 < iT12) {
                        obj3 = obj6;
                        iT1 = iT12;
                    }
                    if (i10 == iL3) {
                        break;
                    }
                    i10++;
                }
            }
        }
        androidx.compose.ui.layout.t2 t2Var3 = (androidx.compose.ui.layout.t2) obj3;
        int iT13 = t2Var3 != null ? t2Var3.t1() : 0;
        jw jwVar = jw.f23983a;
        int iF8 = h1Var.f8(uw.f28032b) + Math.max(h1Var.f8(jwVar.o()), iW13) + (numValueOf != null ? numValueOf.intValue() : 0);
        final int i13 = iW13 == 0 ? (-(h1Var.f8(uw.f28032b) + h1Var.f8(jwVar.o()))) / 2 : 0;
        Integer num = this.f22358d;
        if (num == null) {
            this.f22358d = Integer.valueOf(i13);
        } else {
            androidx.compose.animation.core.c<Integer, androidx.compose.animation.core.r> cVar = this.f22357c;
            if (cVar == null) {
                androidx.compose.animation.core.c<Integer, androidx.compose.animation.core.r> cVar2 = new androidx.compose.animation.core.c<>(num, androidx.compose.animation.core.v4.Q(IntCompanionObject.f108310a), null, null, 12, null);
                this.f22357c = cVar2;
                cVar = cVar2;
            }
            if (((Number) cVar.s()).intValue() != i13) {
                kotlinx.coroutines.k.f(this.f22355a, null, null, new a(cVar, i13, this, null), 3, null);
            }
        }
        final int i14 = iT13;
        return androidx.compose.ui.layout.h1.h8(h1Var, iF8, i14, null, new Function1() { // from class: androidx.compose.material3.fw
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj7) {
                return gw.j(arrayList, h1Var, this, i13, arrayList2, i14, (t2.a) obj7);
            }
        }, 4, null);
    }

    @qd.m
    public final androidx.compose.animation.core.c<Integer, androidx.compose.animation.core.r> g() {
        return this.f22357c;
    }

    @qd.l
    public final androidx.compose.animation.core.n<Integer> h() {
        return this.f22356b;
    }

    @qd.l
    public final kotlinx.coroutines.r0 i() {
        return this.f22355a;
    }

    public final void k(@qd.m androidx.compose.animation.core.c<Integer, androidx.compose.animation.core.r> cVar) {
        this.f22357c = cVar;
    }
}