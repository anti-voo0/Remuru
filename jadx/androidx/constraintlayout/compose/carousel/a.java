package androidx.constraintlayout.compose.carousel;

import androidx.compose.animation.core.n;
import androidx.compose.foundation.gestures.u2;
import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.gestures.x2;
import androidx.compose.foundation.interaction.j;
import androidx.compose.foundation.s1;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.q;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y1;
import androidx.compose.ui.g0;
import androidx.compose.ui.platform.l2;
import androidx.compose.ui.platform.n2;
import androidx.compose.ui.platform.o1;
import androidx.compose.ui.unit.d0;
import androidx.media3.exoplayer.i5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.k;
import kotlinx.coroutines.r0;
import org.objectweb.asm.w;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: CarouselSwipeable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\\\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032#\b\u0002\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001aK\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u000f\u001a\u00028\u00002\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00100\u00062\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a¶\u0001\u0010'\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0001*\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\n2\b\b\u0002\u0010\u001b\u001a\u00020\n2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c28\b\u0002\u0010\"\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b( \u0012\u0004\u0012\u00020!0\u001e2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010&\u001a\u00020%H\u0000ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001a+\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00040+2\u0006\u0010)\u001a\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040*H\u0002¢\u0006\u0004\b,\u0010-\u001aW\u00100\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040*2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001e2\u0006\u0010/\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b0\u00101\u001a/\u00102\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b2\u00103\"$\u00107\u001a\u000204\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b5\u00106\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00068"}, d2 = {"", "T", "initialValue", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "newValue", "", "confirmStateChange", "Landroidx/constraintlayout/compose/carousel/b;", "j", "(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/constraintlayout/compose/carousel/b;", "value", "", "onValueChange", "k", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;Landroidx/compose/runtime/h0;II)Landroidx/constraintlayout/compose/carousel/b;", "Landroidx/compose/ui/g0;", "state", "", "anchors", "Landroidx/compose/foundation/gestures/u3;", "orientation", "enabled", "reverseDirection", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Lkotlin/Function2;", "from", "to", "Landroidx/constraintlayout/compose/carousel/h;", "thresholds", "Landroidx/constraintlayout/compose/carousel/e;", "resistance", "Landroidx/compose/ui/unit/i;", "velocityThreshold", "d", "(Landroidx/compose/ui/g0;Landroidx/constraintlayout/compose/carousel/b;Ljava/util/Map;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/constraintlayout/compose/carousel/e;F)Landroidx/compose/ui/g0;", "offset", "", "", "g", "(FLjava/util/Set;)Ljava/util/List;", "lastValue", "velocity", "f", "(FFLjava/util/Set;Lkotlin/jvm/functions/Function2;FF)F", "h", "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;", "Landroidx/compose/ui/input/nestedscroll/a;", "i", "(Landroidx/constraintlayout/compose/carousel/b;)Landroidx/compose/ui/input/nestedscroll/a;", "PreUpPostDownNestedScrollConnection", "constraintlayout-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCarouselSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,850:1\n1225#2,6:851\n1225#2,6:857\n1225#2,6:863\n1225#2,6:869\n1225#2,6:875\n135#3:881\n766#4:882\n857#4,2:883\n766#4:898\n857#4,2:899\n288#4,2:914\n171#5,13:885\n482#5,13:901\n*S KotlinDebug\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableKt\n*L\n459#1:851,6\n483#1:857,6\n490#1:863,6\n491#1:869,6\n496#1:875,6\n555#1:881\n708#1:882\n708#1:883,2\n709#1:898\n709#1:899,2\n766#1:914,2\n708#1:885,13\n709#1:901,13\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: androidx.constraintlayout.compose.carousel.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CarouselSwipeable.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u0002*\u00020\u0003H\u0002ø\u0001\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0010H\u0096@ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0010H\u0096@ø\u0001\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, d2 = {"androidx/constraintlayout/compose/carousel/a$a", "Landroidx/compose/ui/input/nestedscroll/a;", "", "Lo0/g;", "b", "(F)J", "a", "(J)F", "available", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "ja", "(JI)J", "consumed", "L2", "(JJI)J", "Landroidx/compose/ui/unit/d0;", "k5", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0297a implements androidx.compose.ui.input.nestedscroll.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.constraintlayout.compose.carousel.b<T> f37674a;

        /* JADX INFO: renamed from: androidx.constraintlayout.compose.carousel.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CarouselSwipeable.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableKt$PreUpPostDownNestedScrollConnection$1", f = "CarouselSwipeable.kt", i = {0}, l = {842}, m = "onPostFling-RZ2iAVY", n = {"available"}, s = {"J$0"})
        static final class C0298a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f37675a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f37676b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f37678d;

            C0298a(Continuation<? super C0298a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f37676b = obj;
                this.f37678d |= Integer.MIN_VALUE;
                return C0297a.this.M0(0L, 0L, this);
            }
        }

        /* JADX INFO: renamed from: androidx.constraintlayout.compose.carousel.a$a$b */
        /* JADX INFO: compiled from: CarouselSwipeable.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableKt$PreUpPostDownNestedScrollConnection$1", f = "CarouselSwipeable.kt", i = {0}, l = {833}, m = "onPreFling-QWom1Mo", n = {"available"}, s = {"J$0"})
        static final class b extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f37679a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f37680b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f37682d;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f37680b = obj;
                this.f37682d |= Integer.MIN_VALUE;
                return C0297a.this.k5(0L, this);
            }
        }

        C0297a(androidx.constraintlayout.compose.carousel.b<T> bVar) {
            this.f37674a = bVar;
        }

        private final float a(long j10) {
            return o0.g.s(j10);
        }

        private final long b(float f10) {
            return o0.h.a(0.0f, f10);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // androidx.compose.ui.input.nestedscroll.a
        public long L2(long j10, long j11, int i10) {
            androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
            if (i10 == androidx.compose.ui.input.nestedscroll.g.e()) {
                return o0.h.a(0.0f, this.f37674a.C(o0.g.s(j11)));
            }
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // androidx.compose.ui.input.nestedscroll.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object M0(long j10, long j11, Continuation<? super d0> continuation) {
            C0298a c0298a;
            if (continuation instanceof C0298a) {
                c0298a = (C0298a) continuation;
                int i10 = c0298a.f37678d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0298a.f37678d = i10 - Integer.MIN_VALUE;
                } else {
                    c0298a = new C0298a(continuation);
                }
            }
            Object obj = c0298a.f37676b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c0298a.f37678d;
            if (i11 == 0) {
                ResultKt.n(obj);
                androidx.constraintlayout.compose.carousel.b<T> bVar = this.f37674a;
                float fS = o0.g.s(o0.h.a(d0.l(j11), d0.n(j11)));
                c0298a.f37675a = j11;
                c0298a.f37678d = 1;
                if (bVar.D(fS, c0298a) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j11 = c0298a.f37675a;
                ResultKt.n(obj);
            }
            return d0.b(j11);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // androidx.compose.ui.input.nestedscroll.a
        public long ja(long j10, int i10) {
            float fS = o0.g.s(j10);
            if (fS < 0.0f) {
                androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
                if (i10 == androidx.compose.ui.input.nestedscroll.g.e()) {
                    return o0.h.a(0.0f, this.f37674a.C(fS));
                }
            }
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // androidx.compose.ui.input.nestedscroll.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object k5(long j10, Continuation<? super d0> continuation) {
            b bVar;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i10 = bVar.f37682d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f37682d = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(continuation);
                }
            }
            Object obj = bVar.f37680b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = bVar.f37682d;
            if (i11 == 0) {
                ResultKt.n(obj);
                float fS = o0.g.s(o0.h.a(d0.l(j10), d0.n(j10)));
                if (fS >= 0.0f || this.f37674a.u().d() <= this.f37674a.t()) {
                    d0.f37227b.getClass();
                    j10 = d0.a();
                } else {
                    androidx.constraintlayout.compose.carousel.b<T> bVar2 = this.f37674a;
                    bVar.f37679a = j10;
                    bVar.f37682d = 1;
                    if (bVar2.D(fS, bVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = bVar.f37679a;
                ResultKt.n(obj);
            }
            return d0.b(j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: CarouselSwipeable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "<anonymous parameter 0>", "<anonymous parameter 1>", "Landroidx/constraintlayout/compose/carousel/c;", "d", "(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/constraintlayout/compose/carousel/c;"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nCarouselSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableKt$carouselSwipeable$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,850:1\n149#2:851\n*S KotlinDebug\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableKt$carouselSwipeable$1\n*L\n549#1:851\n*E\n"})
    public static final class b extends Lambda implements Function2<Object, Object, androidx.constraintlayout.compose.carousel.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f37683b = new b(2);

        b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final androidx.constraintlayout.compose.carousel.c invoke(Object obj, Object obj2) {
            return new androidx.constraintlayout.compose.carousel.c(56, null);
        }
    }

    /* JADX INFO: compiled from: CarouselSwipeable.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Landroidx/compose/ui/g0;", "d", "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nCarouselSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableKt$carouselSwipeable$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,850:1\n1#2:851\n77#3:852\n1225#4,6:853\n1225#4,6:859\n*S KotlinDebug\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableKt$carouselSwipeable$3\n*L\n572#1:852\n574#1:853,6\n593#1:859,6\n*E\n"})
    static final class c extends Lambda implements Function3<g0, h0, Integer, g0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map<Float, T> f37684b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.constraintlayout.compose.carousel.b<T> f37685c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.constraintlayout.compose.carousel.e f37686d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<T, T, androidx.constraintlayout.compose.carousel.h> f37687e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f37688f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ u3 f37689g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f37690h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ j f37691i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f37692j;

        /* JADX INFO: renamed from: androidx.constraintlayout.compose.carousel.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CarouselSwipeable.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableKt$carouselSwipeable$3$3$1", f = "CarouselSwipeable.kt", i = {}, l = {584}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nCarouselSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableKt$carouselSwipeable$3$3$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,850:1\n1#2:851\n*E\n"})
        static final class C0299a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f37693a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.constraintlayout.compose.carousel.b<T> f37694b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Map<Float, T> f37695c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ androidx.constraintlayout.compose.carousel.e f37696d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.unit.e f37697e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ Function2<T, T, androidx.constraintlayout.compose.carousel.h> f37698f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ float f37699g;

            /* JADX INFO: renamed from: androidx.constraintlayout.compose.carousel.a$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CarouselSwipeable.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "a", "b", "d", "(FF)Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0})
            @SourceDebugExtension({"SMAP\nCarouselSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableKt$carouselSwipeable$3$3$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,850:1\n1#2:851\n*E\n"})
            static final class C0300a extends Lambda implements Function2<Float, Float, Float> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Map<Float, T> f37700b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ Function2<T, T, androidx.constraintlayout.compose.carousel.h> f37701c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ androidx.compose.ui.unit.e f37702d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0300a(Map<Float, ? extends T> map, Function2<? super T, ? super T, ? extends androidx.constraintlayout.compose.carousel.h> function2, androidx.compose.ui.unit.e eVar) {
                    super(2);
                    this.f37700b = map;
                    this.f37701c = function2;
                    this.f37702d = eVar;
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                public final Float d(float f10, float f11) {
                    return Float.valueOf(this.f37701c.invoke((T) MapsKt.K(this.f37700b, Float.valueOf(f10)), (T) MapsKt.K(this.f37700b, Float.valueOf(f11))).a(this.f37702d, f10, f11));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Float invoke(Float f10, Float f11) {
                    return d(f10.floatValue(), f11.floatValue());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0299a(androidx.constraintlayout.compose.carousel.b<T> bVar, Map<Float, ? extends T> map, androidx.constraintlayout.compose.carousel.e eVar, androidx.compose.ui.unit.e eVar2, Function2<? super T, ? super T, ? extends androidx.constraintlayout.compose.carousel.h> function2, float f10, Continuation<? super C0299a> continuation) {
                super(2, continuation);
                this.f37694b = bVar;
                this.f37695c = map;
                this.f37696d = eVar;
                this.f37697e = eVar2;
                this.f37698f = function2;
                this.f37699g = f10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0299a(this.f37694b, this.f37695c, this.f37696d, this.f37697e, this.f37698f, this.f37699g, continuation);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f37693a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    Map mapM = this.f37694b.m();
                    this.f37694b.F(this.f37695c);
                    this.f37694b.K(this.f37696d);
                    this.f37694b.L(new C0300a(this.f37695c, this.f37698f, this.f37697e));
                    this.f37694b.M(this.f37697e.va(this.f37699g));
                    androidx.constraintlayout.compose.carousel.b<T> bVar = this.f37694b;
                    Object obj2 = this.f37695c;
                    this.f37693a = 1;
                    if (bVar.E(mapM, obj2, this) == coroutineSingletons) {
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
            public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C0299a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: CarouselSwipeable.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlinx/coroutines/r0;", "", "velocity", "", "<anonymous>", "(Lkotlinx/coroutines/r0;F)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableKt$carouselSwipeable$3$4$1", f = "CarouselSwipeable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function3<r0, Float, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f37703a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f37704b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ float f37705c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ androidx.constraintlayout.compose.carousel.b<T> f37706d;

            /* JADX INFO: renamed from: androidx.constraintlayout.compose.carousel.a$c$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CarouselSwipeable.kt */
            @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableKt$carouselSwipeable$3$4$1$1", f = "CarouselSwipeable.kt", i = {}, l = {593}, m = "invokeSuspend", n = {}, s = {})
            static final class C0301a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f37707a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ androidx.constraintlayout.compose.carousel.b<T> f37708b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ float f37709c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0301a(androidx.constraintlayout.compose.carousel.b<T> bVar, float f10, Continuation<? super C0301a> continuation) {
                    super(2, continuation);
                    this.f37708b = bVar;
                    this.f37709c = f10;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0301a(this.f37708b, this.f37709c, continuation);
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f37707a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        androidx.constraintlayout.compose.carousel.b<T> bVar = this.f37708b;
                        float f10 = this.f37709c;
                        this.f37707a = 1;
                        if (bVar.D(f10, this) == coroutineSingletons) {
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
                public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((C0301a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(androidx.constraintlayout.compose.carousel.b<T> bVar, Continuation<? super b> continuation) {
                super(3, continuation);
                this.f37706d = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f37703a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                k.f((r0) this.f37704b, null, null, new C0301a(this.f37706d, this.f37705c, null), 3, null);
                return Unit.f107790a;
            }

            public final Object j(r0 r0Var, float f10, Continuation<? super Unit> continuation) {
                b bVar = new b(this.f37706d, continuation);
                bVar.f37704b = r0Var;
                bVar.f37705c = f10;
                return bVar.invokeSuspend(Unit.f107790a);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object r(r0 r0Var, Float f10, Continuation<? super Unit> continuation) {
                return j(r0Var, f10.floatValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Map<Float, ? extends T> map, androidx.constraintlayout.compose.carousel.b<T> bVar, androidx.constraintlayout.compose.carousel.e eVar, Function2<? super T, ? super T, ? extends androidx.constraintlayout.compose.carousel.h> function2, float f10, u3 u3Var, boolean z10, j jVar, boolean z11) {
            super(3);
            this.f37684b = map;
            this.f37685c = bVar;
            this.f37686d = eVar;
            this.f37687e = function2;
            this.f37688f = f10;
            this.f37689g = u3Var;
            this.f37690h = z10;
            this.f37691i = jVar;
            this.f37692j = z11;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @q
        public final g0 d(g0 g0Var, h0 h0Var, int i10) {
            h0Var.N(1858597191);
            if (j0.G()) {
                j0.Q(1858597191, i10, -1, "androidx.constraintlayout.compose.carousel.carouselSwipeable.<anonymous> (CarouselSwipeable.kt:567)");
            }
            if (this.f37684b.isEmpty()) {
                throw new IllegalArgumentException("You must have at least one anchor.");
            }
            if (CollectionsKt.e2(this.f37684b.values()).size() != this.f37684b.size()) {
                throw new IllegalArgumentException("You cannot have two anchors mapped to the same state.");
            }
            androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(o1.m());
            this.f37685c.l(this.f37684b);
            Object obj = this.f37684b;
            Object obj2 = this.f37685c;
            boolean zM = h0Var.M(obj2) | h0Var.t0(this.f37684b) | h0Var.M(this.f37686d) | h0Var.M(this.f37687e) | h0Var.M(eVar) | h0Var.R(this.f37688f);
            androidx.constraintlayout.compose.carousel.b<T> bVar = this.f37685c;
            Map<Float, T> map = this.f37684b;
            androidx.constraintlayout.compose.carousel.e eVar2 = this.f37686d;
            Function2<T, T, androidx.constraintlayout.compose.carousel.h> function2 = this.f37687e;
            float f10 = this.f37688f;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == h0.f30440a.a()) {
                Object c0299a = new C0299a(bVar, map, eVar2, eVar, function2, f10, null);
                h0Var.h0(c0299a);
                objR0 = c0299a;
            }
            y1.h(obj, obj2, (Function2) objR0, h0Var, 0);
            g0.a aVar = g0.O;
            boolean zB = this.f37685c.B();
            x2 x2VarR = this.f37685c.r();
            u3 u3Var = this.f37689g;
            boolean z10 = this.f37690h;
            j jVar = this.f37691i;
            boolean zM2 = h0Var.M(this.f37685c);
            androidx.constraintlayout.compose.carousel.b<T> bVar2 = this.f37685c;
            Object objR02 = h0Var.r0();
            if (zM2 || objR02 == h0.f30440a.a()) {
                objR02 = new b(bVar2, null);
                h0Var.h0(objR02);
            }
            g0 g0VarG = u2.g(aVar, x2VarR, u3Var, z10, jVar, zB, null, (Function3) objR02, this.f37692j, 32, null);
            if (j0.G()) {
                j0.P();
            }
            h0Var.J();
            return g0VarG;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ g0 r(g0 g0Var, h0 h0Var, Integer num) {
            return d(g0Var, h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableKt\n*L\n1#1,178:1\n556#2,11:179\n*E\n"})
    public static final class d extends Lambda implements Function1<n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.constraintlayout.compose.carousel.b f37710b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map f37711c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ u3 f37712d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f37713e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f37714f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ j f37715g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2 f37716h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ androidx.constraintlayout.compose.carousel.e f37717i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ float f37718j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(androidx.constraintlayout.compose.carousel.b bVar, Map map, u3 u3Var, boolean z10, boolean z11, j jVar, Function2 function2, androidx.constraintlayout.compose.carousel.e eVar, float f10) {
            super(1);
            this.f37710b = bVar;
            this.f37711c = map;
            this.f37712d = u3Var;
            this.f37713e = z10;
            this.f37714f = z11;
            this.f37715g = jVar;
            this.f37716h = function2;
            this.f37717i = eVar;
            this.f37718j = f10;
        }

        public final void d(@l n2 n2Var) {
            n2Var.d("swipeable");
            n2Var.b().c("state", this.f37710b);
            n2Var.b().c("anchors", this.f37711c);
            n2Var.b().c("orientation", this.f37712d);
            s1.a(this.f37714f, s1.a(this.f37713e, n2Var.b(), "enabled", n2Var), "reverseDirection", n2Var).c("interactionSource", this.f37715g);
            n2Var.b().c("thresholds", this.f37716h);
            n2Var.b().c("resistance", this.f37717i);
            n2Var.b().c("velocityThreshold", androidx.compose.ui.unit.i.d(this.f37718j));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: CarouselSwipeable.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    static final class e<T> extends Lambda implements Function1<T, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f37719b = new e(1);

        e() {
            super(1);
        }

        public final Boolean d(T t10) {
            return Boolean.TRUE;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Object obj) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: CarouselSwipeable.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "T", "Landroidx/constraintlayout/compose/carousel/b;", "d", "()Landroidx/constraintlayout/compose/carousel/b;"}, k = 3, mv = {1, 8, 0})
    static final class f<T> extends Lambda implements Function0<androidx.constraintlayout.compose.carousel.b<T>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T f37720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n<Float> f37721c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<T, Boolean> f37722d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(T t10, n<Float> nVar, Function1<? super T, Boolean> function1) {
            super(0);
            this.f37720b = t10;
            this.f37721c = nVar;
            this.f37722d = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final androidx.constraintlayout.compose.carousel.b<T> invoke() {
            return new androidx.constraintlayout.compose.carousel.b<>(this.f37720b, this.f37721c, this.f37722d);
        }
    }

    /* JADX INFO: compiled from: CarouselSwipeable.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableKt$rememberCarouselSwipeableStateFor$1$1", f = "CarouselSwipeable.kt", i = {}, l = {org.apache.tools.zip.d.f116359m2}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T f37724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.constraintlayout.compose.carousel.b<T> f37725c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(T t10, androidx.constraintlayout.compose.carousel.b<T> bVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f37724b = t10;
            this.f37725c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f37724b, this.f37725c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f37723a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (!Intrinsics.g(this.f37724b, this.f37725c.p())) {
                    androidx.constraintlayout.compose.carousel.b<T> bVar = this.f37725c;
                    T t10 = this.f37724b;
                    this.f37723a = 1;
                    if (androidx.constraintlayout.compose.carousel.b.k(bVar, t10, null, this, 2, null) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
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
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((g) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: CarouselSwipeable.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Landroidx/compose/runtime/s1;", "Landroidx/compose/runtime/r1;", "d", "(Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nCarouselSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableKt$rememberCarouselSwipeableStateFor$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,850:1\n64#2,5:851\n*S KotlinDebug\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableKt$rememberCarouselSwipeableStateFor$2$1\n*L\n501#1:851,5\n*E\n"})
    static final class h extends Lambda implements Function1<androidx.compose.runtime.s1, r1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T f37726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.constraintlayout.compose.carousel.b<T> f37727c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<T, Unit> f37728d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e5<Boolean> f37729e;

        /* JADX INFO: renamed from: androidx.constraintlayout.compose.carousel.a$h$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableKt$rememberCarouselSwipeableStateFor$2$1\n*L\n1#1,490:1\n501#2:491\n*E\n"})
        public static final class C0302a implements r1 {
            @Override // androidx.compose.runtime.r1
            public void dispose() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        h(T t10, androidx.constraintlayout.compose.carousel.b<T> bVar, Function1<? super T, Unit> function1, e5<Boolean> e5Var) {
            super(1);
            this.f37726b = t10;
            this.f37727c = bVar;
            this.f37728d = function1;
            this.f37729e = e5Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final r1 invoke(androidx.compose.runtime.s1 s1Var) {
            if (!Intrinsics.g(this.f37726b, this.f37727c.p())) {
                this.f37728d.invoke((T) this.f37727c.p());
                this.f37729e.setValue(Boolean.valueOf(!((Boolean) r2.getValue()).booleanValue()));
            }
            return new C0302a();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: CarouselSwipeable.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "it", "", "d", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    static final class i<T> extends Lambda implements Function1<T, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final i f37730b = new i(1);

        i() {
            super(1);
        }

        public final Boolean d(T t10) {
            return Boolean.TRUE;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Object obj) {
            return Boolean.TRUE;
        }
    }

    @l
    public static final <T> g0 d(@l g0 g0Var, @l androidx.constraintlayout.compose.carousel.b<T> bVar, @l Map<Float, ? extends T> map, @l u3 u3Var, boolean z10, boolean z11, @m j jVar, @l Function2<? super T, ? super T, ? extends androidx.constraintlayout.compose.carousel.h> function2, @m androidx.constraintlayout.compose.carousel.e eVar, float f10) {
        return androidx.compose.ui.n.f(g0Var, l2.e() ? new d(bVar, map, u3Var, z10, z11, jVar, function2, eVar, f10) : l2.b(), new c(map, bVar, eVar, function2, f10, u3Var, z10, jVar, z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float f(float f10, float f11, Set<Float> set, Function2<? super Float, ? super Float, Float> function2, float f12, float f13) {
        List<Float> listG = g(f10, set);
        int size = listG.size();
        if (size == 0) {
            return f11;
        }
        if (size == 1) {
            return listG.get(0).floatValue();
        }
        float fFloatValue = listG.get(0).floatValue();
        float fFloatValue2 = listG.get(1).floatValue();
        return (f11 > f10 ? f12 > (-f13) && f10 > function2.invoke(Float.valueOf(fFloatValue2), Float.valueOf(fFloatValue)).floatValue() : f12 >= f13 || f10 >= function2.invoke(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2)).floatValue()) ? fFloatValue2 : fFloatValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Float> g(float f10, Set<Float> set) {
        Object obj;
        Set<Float> set2 = set;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : set2) {
            if (((Number) obj2).floatValue() <= ((double) f10) + 0.001d) {
                arrayList.add(obj2);
            }
        }
        Object obj3 = null;
        int i10 = 1;
        if (arrayList.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList.get(0);
            float fFloatValue = ((Number) obj).floatValue();
            int iL = CollectionsKt.L(arrayList);
            if (1 <= iL) {
                int i11 = 1;
                while (true) {
                    Object obj4 = arrayList.get(i11);
                    float fFloatValue2 = ((Number) obj4).floatValue();
                    if (Float.compare(fFloatValue, fFloatValue2) < 0) {
                        obj = obj4;
                        fFloatValue = fFloatValue2;
                    }
                    if (i11 == iL) {
                        break;
                    }
                    i11++;
                }
            }
        }
        Float f11 = (Float) obj;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj5 : set2) {
            if (((Number) obj5).floatValue() >= ((double) f10) - 0.001d) {
                arrayList2.add(obj5);
            }
        }
        if (!arrayList2.isEmpty()) {
            Object obj6 = arrayList2.get(0);
            float fFloatValue3 = ((Number) obj6).floatValue();
            int iL2 = CollectionsKt.L(arrayList2);
            if (1 <= iL2) {
                while (true) {
                    Object obj7 = arrayList2.get(i10);
                    float fFloatValue4 = ((Number) obj7).floatValue();
                    if (Float.compare(fFloatValue3, fFloatValue4) > 0) {
                        obj6 = obj7;
                        fFloatValue3 = fFloatValue4;
                    }
                    if (i10 == iL2) {
                        break;
                    }
                    i10++;
                }
            }
            obj3 = obj6;
        }
        Float f12 = (Float) obj3;
        return f11 == null ? CollectionsKt.R(f12) : f12 == null ? CollectionsKt.l(f11) : Intrinsics.f(f11, f12) ? CollectionsKt.l(f11) : CollectionsKt.Q(f11, f12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Float h(Map<Float, ? extends T> map, T t10) {
        T next;
        Iterator<T> it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.g(((Map.Entry) next).getValue(), t10)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (Float) entry.getKey();
        }
        return null;
    }

    @l
    public static final <T> androidx.compose.ui.input.nestedscroll.a i(@l androidx.constraintlayout.compose.carousel.b<T> bVar) {
        return new C0297a(bVar);
    }

    @l
    @q
    public static final <T> androidx.constraintlayout.compose.carousel.b<T> j(@l T t10, @m n<Float> nVar, @m Function1<? super T, Boolean> function1, @m h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = androidx.constraintlayout.compose.carousel.g.f37808a.a();
        }
        if ((i11 & 4) != 0) {
            function1 = e.f37719b;
        }
        if (j0.G()) {
            j0.Q(1633385233, i10, -1, "androidx.constraintlayout.compose.carousel.rememberCarouselSwipeableState (CarouselSwipeable.kt:451)");
        }
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.d0<androidx.constraintlayout.compose.carousel.b<T>, T> d0VarA = androidx.constraintlayout.compose.carousel.b.f37731q.a(nVar, function1);
        boolean zT0 = ((((i10 & 14) ^ 6) > 4 && h0Var.t0(t10)) || (i10 & 6) == 4) | h0Var.t0(nVar) | ((((i10 & 896) ^ i5.R0) > 256 && h0Var.M(function1)) || (i10 & i5.R0) == 256);
        Object objR0 = h0Var.r0();
        if (zT0 || objR0 == h0.f30440a.a()) {
            objR0 = new f(t10, nVar, function1);
            h0Var.h0(objR0);
        }
        androidx.constraintlayout.compose.carousel.b<T> bVar = (androidx.constraintlayout.compose.carousel.b) androidx.compose.runtime.saveable.j.k(objArr, d0VarA, null, (Function0) objR0, h0Var, 0, 4);
        if (j0.G()) {
            j0.P();
        }
        return bVar;
    }

    @l
    @q
    public static final <T> androidx.constraintlayout.compose.carousel.b<T> k(@l T t10, @l Function1<? super T, Unit> function1, @m n<Float> nVar, @m h0 h0Var, int i10, int i11) {
        if ((i11 & 4) != 0) {
            nVar = androidx.constraintlayout.compose.carousel.g.f37808a.a();
        }
        if (j0.G()) {
            j0.Q(-2074386230, i10, -1, "androidx.constraintlayout.compose.carousel.rememberCarouselSwipeableStateFor (CarouselSwipeable.kt:481)");
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = new androidx.constraintlayout.compose.carousel.b(t10, nVar, i.f37730b);
            h0Var.h0(objR0);
        }
        androidx.constraintlayout.compose.carousel.b<T> bVar = (androidx.constraintlayout.compose.carousel.b) objR0;
        Object objR02 = h0Var.r0();
        if (objR02 == aVar.a()) {
            objR02 = t8.l(Boolean.FALSE, null, 2, null);
            h0Var.h0(objR02);
        }
        e5 e5Var = (e5) objR02;
        Object value = e5Var.getValue();
        int i12 = i10 & 14;
        int i13 = i12 ^ 6;
        boolean z10 = (i13 > 4 && h0Var.t0(t10)) || (i10 & 6) == 4;
        Object objR03 = h0Var.r0();
        if (z10 || objR03 == aVar.a()) {
            objR03 = new g(t10, bVar, null);
            h0Var.h0(objR03);
        }
        int i14 = i10 & 8;
        y1.h(t10, value, (Function2) objR03, h0Var, i12);
        T tP = bVar.p();
        boolean z11 = ((i13 > 4 && h0Var.t0(t10)) || (i10 & 6) == 4) | ((((i10 & w.Y1) ^ 48) > 32 && h0Var.M(function1)) || (i10 & 48) == 32);
        Object objR04 = h0Var.r0();
        if (z11 || objR04 == aVar.a()) {
            objR04 = new h(t10, bVar, function1, e5Var);
            h0Var.h0(objR04);
        }
        y1.d(tP, (Function1) objR04, h0Var, i14);
        if (j0.G()) {
            j0.P();
        }
        return bVar;
    }
}