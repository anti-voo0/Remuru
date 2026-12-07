package androidx.compose.material;

import androidx.compose.material.xl;
import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.constraintlayout.core.motion.utils.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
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

/* JADX INFO: compiled from: Swipeable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\\\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032#\b\u0002\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aK\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u000f\u001a\u00028\u00002\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00100\u00062\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a³\u0001\u0010'\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0001*\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\n2\b\b\u0002\u0010\u001b\u001a\u00020\n2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c28\b\u0002\u0010\"\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b( \u0012\u0004\u0012\u00020!0\u001e2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b'\u0010(\u001a+\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00040+2\u0006\u0010)\u001a\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040*H\u0002¢\u0006\u0004\b,\u0010-\u001aW\u00100\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040*2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001e2\u0006\u0010/\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b0\u00101\u001a/\u00102\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b2\u00103\"\u0014\u00107\u001a\u0002048\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u00106\"*\u0010=\u001a\u000208\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\f8@X\u0081\u0004¢\u0006\f\u0012\u0004\b;\u0010<\u001a\u0004\b9\u0010:¨\u0006>"}, d2 = {"", "T", "initialValue", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "newValue", "", "confirmStateChange", "Landroidx/compose/material/em;", "o", "(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material/em;", "value", "", "onValueChange", "r", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;Landroidx/compose/runtime/h0;II)Landroidx/compose/material/em;", "Landroidx/compose/ui/g0;", "state", "", "anchors", "Landroidx/compose/foundation/gestures/u3;", "orientation", "enabled", "reverseDirection", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Lkotlin/Function2;", "from", "to", "Landroidx/compose/material/lq;", "thresholds", "Landroidx/compose/material/fh;", "resistance", "Landroidx/compose/ui/unit/i;", "velocityThreshold", "u", "(Landroidx/compose/ui/g0;Landroidx/compose/material/em;Ljava/util/Map;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/fh;F)Landroidx/compose/ui/g0;", "offset", "", "", "k", "(FLjava/util/Set;)Ljava/util/List;", "lastValue", "velocity", "j", "(FFLjava/util/Set;Lkotlin/jvm/functions/Function2;FF)F", "l", "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;", "", "a", "Ljava/lang/String;", "SwipeableDeprecation", "Landroidx/compose/ui/input/nestedscroll/a;", "m", "(Landroidx/compose/material/em;)Landroidx/compose/ui/input/nestedscroll/a;", "n", "(Landroidx/compose/material/em;)V", "PreUpPostDownNestedScrollConnection", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,881:1\n1047#2,6:882\n1047#2,6:888\n1047#2,6:894\n1047#2,6:900\n1047#2,6:906\n1047#2,6:912\n1047#2,6:961\n1047#2,6:967\n110#3:918\n774#4:919\n865#4,2:920\n774#4:935\n865#4,2:936\n295#4,2:951\n168#5,13:922\n503#5,13:938\n68#6,5:953\n113#7:958\n1#8:959\n75#9:960\n*S KotlinDebug\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableKt\n*L\n466#1:882,6\n474#1:888,6\n499#1:894,6\n506#1:900,6\n507#1:906,6\n512#1:912,6\n592#1:961,6\n611#1:967,6\n573#1:918\n733#1:919\n733#1:920,2\n734#1:935\n734#1:936,2\n791#1:951,2\n733#1:922,13\n734#1:938,13\n517#1:953,5\n567#1:958\n590#1:960\n*E\n"})
public final class xl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f19840a = "Material's Swipeable has been replaced by Foundation's AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide.";

    /* JADX INFO: compiled from: Swipeable.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u0002*\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"androidx/compose/material/xl$a", "Landroidx/compose/ui/input/nestedscroll/a;", "", "Lo0/g;", "b", "(F)J", "a", "(J)F", "available", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "ja", "(JI)J", "consumed", "L2", "(JJI)J", "Landroidx/compose/ui/unit/d0;", "k5", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableKt$PreUpPostDownNestedScrollConnection$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,881:1\n30#2:882\n30#2:886\n30#2:890\n53#3,3:883\n53#3,3:887\n53#3,3:891\n70#3:895\n69#4:894\n22#5:896\n*S KotlinDebug\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableKt$PreUpPostDownNestedScrollConnection$1\n*L\n857#1:882\n868#1:886\n872#1:890\n857#1:883,3\n868#1:887,3\n872#1:891,3\n874#1:895\n874#1:894\n874#1:896\n*E\n"})
    public static final class a implements androidx.compose.ui.input.nestedscroll.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ em<T> f19841a;

        /* JADX INFO: renamed from: androidx.compose.material.xl$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Swipeable.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material.SwipeableKt$PreUpPostDownNestedScrollConnection$1", f = "Swipeable.kt", i = {0}, l = {868}, m = "onPostFling-RZ2iAVY", n = {"available"}, s = {"J$0"}, v = 1)
        static final class C0148a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f19842a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f19843b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f19845d;

            C0148a(Continuation<? super C0148a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f19843b = obj;
                this.f19845d |= Integer.MIN_VALUE;
                return a.this.M0(0L, 0L, this);
            }
        }

        /* JADX INFO: compiled from: Swipeable.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material.SwipeableKt$PreUpPostDownNestedScrollConnection$1", f = "Swipeable.kt", i = {0}, l = {859}, m = "onPreFling-QWom1Mo", n = {"available"}, s = {"J$0"}, v = 1)
        static final class b extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f19846a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f19847b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f19849d;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f19847b = obj;
                this.f19849d |= Integer.MIN_VALUE;
                return a.this.k5(0L, this);
            }
        }

        a(em<T> emVar) {
            this.f19841a = emVar;
        }

        private final float a(long j10) {
            return Float.intBitsToFloat((int) (j10 & 4294967295L));
        }

        private final long b(float f10) {
            return (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L);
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
            if (i10 == androidx.compose.ui.input.nestedscroll.g.f33760c) {
                return b(this.f19841a.K(a(j11)));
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
        public Object M0(long j10, long j11, Continuation<? super androidx.compose.ui.unit.d0> continuation) {
            C0148a c0148a;
            if (continuation instanceof C0148a) {
                c0148a = (C0148a) continuation;
                int i10 = c0148a.f19845d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0148a.f19845d = i10 - Integer.MIN_VALUE;
                } else {
                    c0148a = new C0148a(continuation);
                }
            }
            Object obj = c0148a.f19843b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c0148a.f19845d;
            if (i11 == 0) {
                ResultKt.n(obj);
                em<T> emVar = this.f19841a;
                float fL = androidx.compose.ui.unit.d0.l(j11);
                float fN = androidx.compose.ui.unit.d0.n(j11);
                float fA = a((((long) Float.floatToRawIntBits(fL)) << 32) | (((long) Float.floatToRawIntBits(fN)) & 4294967295L));
                c0148a.f19842a = j11;
                c0148a.f19845d = 1;
                if (emVar.L(fA, c0148a) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j11 = c0148a.f19842a;
                ResultKt.n(obj);
            }
            return androidx.compose.ui.unit.d0.b(j11);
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
            float fA = a(j10);
            if (fA < 0.0f) {
                androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
                if (i10 == androidx.compose.ui.input.nestedscroll.g.f33760c) {
                    return b(this.f19841a.K(fA));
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
        public Object k5(long j10, Continuation<? super androidx.compose.ui.unit.d0> continuation) {
            b bVar;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i10 = bVar.f19849d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f19849d = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(continuation);
                }
            }
            Object obj = bVar.f19847b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = bVar.f19849d;
            if (i11 == 0) {
                ResultKt.n(obj);
                float fL = androidx.compose.ui.unit.d0.l(j10);
                float fN = androidx.compose.ui.unit.d0.n(j10);
                float fA = a((((long) Float.floatToRawIntBits(fL)) << 32) | (((long) Float.floatToRawIntBits(fN)) & 4294967295L));
                if (fA >= 0.0f || this.f19841a.z().getValue().floatValue() <= this.f19841a.y()) {
                    androidx.compose.ui.unit.d0.f37227b.getClass();
                    j10 = androidx.compose.ui.unit.d0.f37228c;
                } else {
                    em<T> emVar = this.f19841a;
                    bVar.f19846a = j10;
                    bVar.f19849d = 1;
                    if (emVar.L(fA, bVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = bVar.f19846a;
                ResultKt.n(obj);
            }
            return androidx.compose.ui.unit.d0.b(j10);
        }
    }

    /* JADX INFO: compiled from: Swipeable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.SwipeableKt$rememberSwipeableStateFor$1$1", f = "Swipeable.kt", i = {}, l = {509}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f19850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T f19851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ em<T> f19852c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(T t10, em<T> emVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f19851b = t10;
            this.f19852c = emVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f19851b, this.f19852c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f19850a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (!Intrinsics.g(this.f19851b, this.f19852c.t())) {
                    em<T> emVar = this.f19852c;
                    T t10 = this.f19851b;
                    this.f19850a = 1;
                    if (em.n(emVar, t10, null, this, 2, null) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Swipeable.kt\nandroidx/compose/material/SwipeableKt\n*L\n1#1,629:1\n517#2:630\n*E\n"})
    public static final class c implements androidx.compose.runtime.r1 {
        @Override // androidx.compose.runtime.r1
        public void dispose() {
        }
    }

    /* JADX INFO: compiled from: Swipeable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.SwipeableKt$swipeable$3$3$1", f = "Swipeable.kt", i = {}, l = {v.e.f39439r}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableKt$swipeable$3$3$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,881:1\n1#2:882\n*E\n"})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f19853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ em<T> f19854b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map<Float, T> f19855c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ fh f19856d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.unit.e f19857e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<T, T, lq> f19858f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ float f19859g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(em<T> emVar, Map<Float, ? extends T> map, fh fhVar, androidx.compose.ui.unit.e eVar, Function2<? super T, ? super T, ? extends lq> function2, float f10, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f19854b = emVar;
            this.f19855c = map;
            this.f19856d = fhVar;
            this.f19857e = eVar;
            this.f19858f = function2;
            this.f19859g = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float n(Map map, Function2 function2, androidx.compose.ui.unit.e eVar, float f10, float f11) {
            return ((lq) function2.invoke(MapsKt.K(map, Float.valueOf(f10)), MapsKt.K(map, Float.valueOf(f11)))).a(eVar, f10, f11);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f19854b, this.f19855c, this.f19856d, this.f19857e, this.f19858f, this.f19859g, continuation);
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
            int i10 = this.f19853a;
            if (i10 == 0) {
                ResultKt.n(obj);
                Map mapQ = this.f19854b.q();
                this.f19854b.N(this.f19855c);
                this.f19854b.S(this.f19856d);
                em<T> emVar = this.f19854b;
                final Map<Float, T> map = this.f19855c;
                final Function2<T, T, lq> function2 = this.f19858f;
                final androidx.compose.ui.unit.e eVar = this.f19857e;
                emVar.T(new Function2() { // from class: androidx.compose.material.yl
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return Float.valueOf(xl.d.n(map, function2, eVar, ((Float) obj2).floatValue(), ((Float) obj3).floatValue()));
                    }
                });
                this.f19854b.U(this.f19857e.va(this.f19859g));
                em<T> emVar2 = this.f19854b;
                Object obj2 = this.f19855c;
                this.f19853a = 1;
                if (emVar2.M(mapQ, obj2, this) == coroutineSingletons) {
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
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Swipeable.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/r0;", "", "velocity", "", "<anonymous>", "(Lkotlinx/coroutines/r0;F)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.SwipeableKt$swipeable$3$4$1", f = "Swipeable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function3<kotlinx.coroutines.r0, Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f19860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f19861b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ float f19862c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ em<T> f19863d;

        /* JADX INFO: compiled from: Swipeable.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.material.SwipeableKt$swipeable$3$4$1$1", f = "Swipeable.kt", i = {}, l = {v.e.A}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f19864a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ em<T> f19865b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ float f19866c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(em<T> emVar, float f10, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f19865b = emVar;
                this.f19866c = f10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f19865b, this.f19866c, continuation);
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
                int i10 = this.f19864a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    em<T> emVar = this.f19865b;
                    float f10 = this.f19866c;
                    this.f19864a = 1;
                    if (emVar.L(f10, this) == coroutineSingletons) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(em<T> emVar, Continuation<? super e> continuation) {
            super(3, continuation);
            this.f19863d = emVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f19860a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            kotlinx.coroutines.k.f((kotlinx.coroutines.r0) this.f19861b, null, null, new a(this.f19863d, this.f19862c, null), 3, null);
            return Unit.f107790a;
        }

        public final Object j(kotlinx.coroutines.r0 r0Var, float f10, Continuation<? super Unit> continuation) {
            e eVar = new e(this.f19863d, continuation);
            eVar.f19861b = r0Var;
            eVar.f19862c = f10;
            return eVar.invokeSuspend(Unit.f107790a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(kotlinx.coroutines.r0 r0Var, Float f10, Continuation<? super Unit> continuation) {
            return j(r0Var, f10.floatValue(), continuation);
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Swipeable.kt\nandroidx/compose/material/SwipeableKt\n*L\n1#1,110:1\n574#2,11:111\n*E\n"})
    public static final class f extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ em f19867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map f19868c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.gestures.u3 f19869d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f19870e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f19871f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f19872g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2 f19873h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ fh f19874i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ float f19875j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(em emVar, Map map, androidx.compose.foundation.gestures.u3 u3Var, boolean z10, boolean z11, androidx.compose.foundation.interaction.j jVar, Function2 function2, fh fhVar, float f10) {
            super(1);
            this.f19867b = emVar;
            this.f19868c = map;
            this.f19869d = u3Var;
            this.f19870e = z10;
            this.f19871f = z11;
            this.f19872g = jVar;
            this.f19873h = function2;
            this.f19874i = fhVar;
            this.f19875j = f10;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("swipeable");
            n2Var.b().c("state", this.f19867b);
            n2Var.b().c("anchors", this.f19868c);
            n2Var.b().c("orientation", this.f19869d);
            androidx.compose.foundation.s1.a(this.f19871f, androidx.compose.foundation.s1.a(this.f19870e, n2Var.b(), "enabled", n2Var), "reverseDirection", n2Var).c("interactionSource", this.f19872g);
            n2Var.b().c("thresholds", this.f19873h);
            n2Var.b().c("resistance", this.f19874i);
            n2Var.b().c("velocityThreshold", androidx.compose.ui.unit.i.d(this.f19875j));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    public static /* synthetic */ boolean b(Object obj) {
        return true;
    }

    public static em c(Object obj, androidx.compose.animation.core.n nVar, Function1 function1) {
        return new em(obj, nVar, function1);
    }

    public static /* synthetic */ boolean f(Object obj) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float j(float f10, float f11, Set<Float> set, Function2<? super Float, ? super Float, Float> function2, float f12, float f13) {
        List<Float> listK = k(f10, set);
        int size = listK.size();
        if (size == 0) {
            return f11;
        }
        if (size == 1) {
            return listK.get(0).floatValue();
        }
        float fFloatValue = listK.get(0).floatValue();
        float fFloatValue2 = listK.get(1).floatValue();
        return (f11 > f10 ? f12 > (-f13) && f10 > function2.invoke(Float.valueOf(fFloatValue2), Float.valueOf(fFloatValue)).floatValue() : f12 >= f13 || f10 >= function2.invoke(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2)).floatValue()) ? fFloatValue2 : fFloatValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Float> k(float f10, Set<Float> set) {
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
    public static final <T> Float l(Map<Float, ? extends T> map, T t10) {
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

    @qd.l
    public static final <T> androidx.compose.ui.input.nestedscroll.a m(@qd.l em<T> emVar) {
        return new a(emVar);
    }

    @ga
    public static /* synthetic */ void n(em emVar) {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 19958, key = -1237755169, startOffset = 19375)
    @qd.l
    @Deprecated(message = "Material's Swipeable has been replaced by Foundation's AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide.")
    @ga
    @androidx.compose.runtime.q
    public static final <T> em<T> o(@qd.l final T t10, @qd.m final androidx.compose.animation.core.n<Float> nVar, @qd.m final Function1<? super T, Boolean> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = sl.f19339a.a();
        }
        if ((i11 & 4) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new androidx.compose.foundation.gestures.p();
                h0Var.h0(objR0);
            }
            function1 = (Function1) objR0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1237755169, i10, -1, "androidx.compose.material.rememberSwipeableState (Swipeable.kt:466)");
        }
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.d0<em<T>, T> d0VarC = em.f16914q.c(nVar, function1);
        boolean z10 = true;
        boolean zT0 = ((((i10 & 14) ^ 6) > 4 && h0Var.t0(t10)) || (i10 & 6) == 4) | h0Var.t0(nVar);
        if ((((i10 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256 || !h0Var.M(function1)) && (i10 & androidx.media3.exoplayer.i5.R0) != 256) {
            z10 = false;
        }
        boolean z11 = zT0 | z10;
        Object objR02 = h0Var.r0();
        if (z11 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new Function0() { // from class: androidx.compose.material.tl
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return new em(t10, nVar, function1);
                }
            };
            h0Var.h0(objR02);
        }
        em<T> emVar = (em) androidx.compose.runtime.saveable.j.l(objArr, d0VarC, (Function0) objR02, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return emVar;
    }

    private static final boolean p(Object obj) {
        return true;
    }

    private static final em q(Object obj, androidx.compose.animation.core.n nVar, Function1 function1) {
        return new em(obj, nVar, function1);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 21511, key = 1156387078, startOffset = 20626)
    @qd.l
    @Deprecated(message = "Material's Swipeable has been replaced by Foundation's AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide.")
    @ga
    @androidx.compose.runtime.q
    public static final <T> em<T> r(@qd.l final T t10, @qd.l final Function1<? super T, Unit> function1, @qd.m androidx.compose.animation.core.n<Float> nVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 4) != 0) {
            nVar = sl.f19339a.a();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1156387078, i10, -1, "androidx.compose.material.rememberSwipeableStateFor (Swipeable.kt:497)");
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = new em(t10, nVar, new androidx.compose.foundation.gestures.p());
            h0Var.h0(objR0);
        }
        final em<T> emVar = (em) objR0;
        Object objR02 = h0Var.r0();
        if (objR02 == aVar.a()) {
            objR02 = androidx.compose.runtime.y8.g(Boolean.FALSE, null, 2, null);
            h0Var.h0(objR02);
        }
        final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR02;
        Object value = e5Var.getValue();
        int i12 = i10 & 14;
        int i13 = i12 ^ 6;
        boolean z10 = (i13 > 4 && h0Var.t0(t10)) || (i10 & 6) == 4;
        Object objR03 = h0Var.r0();
        if (z10 || objR03 == aVar.a()) {
            objR03 = new b(t10, emVar, null);
            h0Var.h0(objR03);
        }
        int i14 = i10 & 8;
        androidx.compose.runtime.y1.h(t10, value, (Function2) objR03, h0Var, i12);
        T t11 = emVar.t();
        boolean z11 = ((i13 > 4 && h0Var.t0(t10)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(function1)) || (i10 & 48) == 32);
        Object objR04 = h0Var.r0();
        if (z11 || objR04 == aVar.a()) {
            objR04 = new Function1() { // from class: androidx.compose.material.vl
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return xl.t(t10, emVar, function1, e5Var, (androidx.compose.runtime.s1) obj);
                }
            };
            h0Var.h0(objR04);
        }
        androidx.compose.runtime.y1.d(t11, (Function1) objR04, h0Var, i14);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return emVar;
    }

    private static final boolean s(Object obj) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.r1 t(Object obj, em emVar, Function1 function1, androidx.compose.runtime.e5 e5Var, androidx.compose.runtime.s1 s1Var) {
        if (!Intrinsics.g(obj, emVar.t())) {
            function1.invoke(emVar.t());
            e5Var.setValue(Boolean.valueOf(!((Boolean) e5Var.getValue()).booleanValue()));
        }
        return new c();
    }

    @Deprecated(message = "Material's Swipeable has been replaced by Foundation's AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide.")
    @ga
    @qd.l
    public static final <T> androidx.compose.ui.g0 u(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final em<T> emVar, @qd.l final Map<Float, ? extends T> map, @qd.l final androidx.compose.foundation.gestures.u3 u3Var, final boolean z10, final boolean z11, @qd.m final androidx.compose.foundation.interaction.j jVar, @qd.l final Function2<? super T, ? super T, ? extends lq> function2, @qd.m final fh fhVar, final float f10) {
        return androidx.compose.ui.n.f(g0Var, androidx.compose.ui.platform.l2.e() ? new f(emVar, map, u3Var, z10, z11, jVar, function2, fhVar, f10) : androidx.compose.ui.platform.l2.b(), new Function3() { // from class: androidx.compose.material.ul
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return xl.x(map, emVar, fhVar, function2, f10, u3Var, z10, jVar, z11, (androidx.compose.ui.g0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hb w(Object obj, Object obj2) {
        return new hb(56, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 26395, key = 43594985, startOffset = 25153)
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.g0 x(Map map, em emVar, fh fhVar, Function2 function2, float f10, androidx.compose.foundation.gestures.u3 u3Var, boolean z10, androidx.compose.foundation.interaction.j jVar, boolean z11, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(43594985);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(43594985, i10, -1, "androidx.compose.material.swipeable.<anonymous> (Swipeable.kt:585)");
        }
        if (map.isEmpty()) {
            throw new IllegalArgumentException("You must have at least one anchor.");
        }
        if (CollectionsKt.e2(map.values()).size() != map.size()) {
            throw new IllegalArgumentException("You cannot have two anchors mapped to the same state.");
        }
        androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        emVar.p(map);
        boolean zM = h0Var.M(emVar) | h0Var.t0(map) | h0Var.M(fhVar) | h0Var.M(function2) | h0Var.M(eVar) | h0Var.R(f10);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            Object dVar = new d(emVar, map, fhVar, eVar, function2, f10, null);
            h0Var.h0(dVar);
            objR0 = dVar;
        }
        androidx.compose.runtime.y1.h(map, emVar, (Function2) objR0, h0Var, 0);
        g0.a aVar = androidx.compose.ui.g0.O;
        boolean zI = emVar.I();
        androidx.compose.foundation.gestures.x2 x2VarW = emVar.w();
        boolean zM2 = h0Var.M(emVar);
        Object objR02 = h0Var.r0();
        if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new e(emVar, null);
            h0Var.h0(objR02);
        }
        androidx.compose.ui.g0 g0VarG = androidx.compose.foundation.gestures.u2.g(aVar, x2VarW, u3Var, z10, jVar, zI, null, (Function3) objR02, z11, 32, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return g0VarG;
    }
}