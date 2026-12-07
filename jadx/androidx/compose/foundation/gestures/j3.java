package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.j3;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.sequences.SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1;
import kotlinx.coroutines.channels.t;

/* JADX INFO: compiled from: MouseWheelScrollingLogic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001HBR\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00121\u0010\u000e\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u001b*\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010 \u001a\u00020\u0017*\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\"\u0010#J,\u0010'\u001a\u00020\f*\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0082@¢\u0006\u0004\b'\u0010(J[\u00103\u001a\u00020\f*\u00020)2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020+0*2\u0006\u0010-\u001a\u00020$2\u0006\u0010/\u001a\u00020.2!\u00102\u001a\u001d\u0012\u0013\u0012\u00110$¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\u001700H\u0082@¢\u0006\u0004\b3\u00104J\u001b\u00106\u001a\u00020$*\u00020)2\u0006\u00105\u001a\u00020$H\u0002¢\u0006\u0004\b6\u00107J'\u0010:\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u00109\u001a\u0002082\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u00020\f2\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006I"}, d2 = {"Landroidx/compose/foundation/gestures/j3;", "Landroidx/compose/foundation/gestures/n3;", "Landroidx/compose/foundation/gestures/g5;", "scrollingLogic", "Landroidx/compose/foundation/gestures/y3;", "mouseWheelScrollConfig", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/d0;", "Lkotlin/ParameterName;", "name", "velocity", "Lkotlin/coroutines/Continuation;", "", "", "onScrollStopped", "Landroidx/compose/ui/unit/e;", "density", "<init>", "(Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/y3;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/unit/e;)V", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "Landroidx/compose/ui/unit/v;", "bounds", "", "D", "(Landroidx/compose/ui/input/pointer/s;J)Z", "Lkotlinx/coroutines/channels/p;", "Landroidx/compose/foundation/gestures/j3$a;", "E", "(Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/j3$a;", "Lo0/g;", "scrollDelta", "z", "(Landroidx/compose/foundation/gestures/g5;J)Z", "G", "(Landroidx/compose/foundation/gestures/j3$a;)V", "", "threshold", "speed", "B", "(Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/j3$a;FFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/m3;", "Landroidx/compose/animation/core/p;", "Landroidx/compose/animation/core/r;", "animationState", "targetValue", "", "durationMillis", "Lkotlin/Function1;", "lastValue", "shouldCancelAnimation", "x", "(Landroidx/compose/foundation/gestures/m3;Landroidx/compose/animation/core/p;FILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "A", "(Landroidx/compose/foundation/gestures/m3;F)F", "Landroidx/compose/ui/input/pointer/u;", "pass", "h", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "Lkotlinx/coroutines/r0;", "coroutineScope", "k", "(Lkotlinx/coroutines/r0;)V", "g", "Landroidx/compose/foundation/gestures/y3;", "Lkotlinx/coroutines/channels/p;", "channel", "Lkotlinx/coroutines/m2;", "i", "Lkotlinx/coroutines/m2;", "receivingMouseWheelEventsJob", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nMouseWheelScrollingLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MouseWheelScrollingLogic.kt\nandroidx/compose/foundation/gestures/MouseWheelScrollingLogic\n+ 2 NonTouchScrollingLogic.kt\nandroidx/compose/foundation/gestures/NonTouchScrollingLogic\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,321:1\n46#2:322\n103#3:323\n35#3,5:324\n104#3:329\n1#4:330\n*S KotlinDebug\n*F\n+ 1 MouseWheelScrollingLogic.kt\nandroidx/compose/foundation/gestures/MouseWheelScrollingLogic\n*L\n57#1:322\n57#1:323\n57#1:324,5\n57#1:329\n*E\n"})
public final class j3 extends n3 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f8602j = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final y3 f8603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.channels.p<a> f8604h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.m2 f8605i;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MouseWheelScrollingLogic.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001a\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Landroidx/compose/foundation/gestures/j3$a;", "", "Lo0/g;", "value", "", "timeMillis", "", "shouldApplyImmediately", "<init>", "(JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "i", "(Landroidx/compose/foundation/gestures/j3$a;)Landroidx/compose/foundation/gestures/j3$a;", "a", "()J", "b", "c", "()Z", "d", "(JJZ)Landroidx/compose/foundation/gestures/j3$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "equals", "(Ljava/lang/Object;)Z", "J", "h", "g", "Z", "f", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f8606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f8607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f8608c;

        public /* synthetic */ a(long j10, long j11, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10, j11, z10);
        }

        public static a e(a aVar, long j10, long j11, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = aVar.f8606a;
            }
            long j12 = j10;
            if ((i10 & 2) != 0) {
                j11 = aVar.f8607b;
            }
            long j13 = j11;
            if ((i10 & 4) != 0) {
                z10 = aVar.f8608c;
            }
            aVar.getClass();
            return new a(j12, j13, z10);
        }

        public final long a() {
            return this.f8606a;
        }

        public final long b() {
            return this.f8607b;
        }

        public final boolean c() {
            return this.f8608c;
        }

        @qd.l
        public final a d(long j10, long j11, boolean z10) {
            return new a(j10, j11, z10);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return o0.g.l(this.f8606a, aVar.f8606a) && this.f8607b == aVar.f8607b && this.f8608c == aVar.f8608c;
        }

        public final boolean f() {
            return this.f8608c;
        }

        public final long g() {
            return this.f8607b;
        }

        public final long h() {
            return this.f8606a;
        }

        public int hashCode() {
            return Boolean.hashCode(this.f8608c) + androidx.compose.foundation.h4.a(this.f8607b, Long.hashCode(this.f8606a) * 31, 31);
        }

        @qd.l
        public final a i(@qd.l a aVar) {
            return new a(o0.g.w(this.f8606a, aVar.f8606a), Math.max(this.f8607b, aVar.f8607b), this.f8608c);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("MouseWheelScrollDelta(value=");
            sb2.append((Object) o0.g.z(this.f8606a));
            sb2.append(", timeMillis=");
            sb2.append(this.f8607b);
            sb2.append(", shouldApplyImmediately=");
            return androidx.camera.core.impl.r3.a(sb2, this.f8608c, ')');
        }

        private a(long j10, long j11, boolean z10) {
            this.f8606a = j10;
            this.f8607b = j11;
            this.f8608c = z10;
        }
    }

    /* JADX INFO: compiled from: MouseWheelScrollingLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic", f = "MouseWheelScrollingLogic.kt", i = {0, 0, 0}, l = {219, 273}, m = "dispatchMouseWheelScroll", n = {"$this$dispatchMouseWheelScroll", "targetValue", "speed"}, s = {"L$0", "L$1", "F$0"}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f8610b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f8611c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f8612d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f8614f;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8612d = obj;
            this.f8614f |= Integer.MIN_VALUE;
            return j3.this.B(null, null, 0.0f, 0.0f, this);
        }
    }

    /* JADX INFO: compiled from: MouseWheelScrollingLogic.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/m3;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/m3;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$3", f = "MouseWheelScrollingLogic.kt", i = {0, 0, 1, 1, 1, 2, 2}, l = {228, 241, 261}, m = "invokeSuspend", n = {"$this$userScroll", "requiredAnimation", "$this$userScroll", "requiredAnimation", "durationMillis", "$this$userScroll", "requiredAnimation"}, s = {"L$0", "L$1", "L$0", "L$1", "I$0", "L$0", "L$1"}, v = 1)
    static final class c extends SuspendLambda implements Function2<m3, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f8616b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8617c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8618d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f8619e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f8620f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<androidx.compose.animation.core.p<Float, androidx.compose.animation.core.r>> f8621g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<a> f8622h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f8623i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ j3 f8624j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ float f8625k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ g5 f8626l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Ref.FloatRef floatRef, Ref.ObjectRef<androidx.compose.animation.core.p<Float, androidx.compose.animation.core.r>> objectRef, Ref.ObjectRef<a> objectRef2, float f10, j3 j3Var, float f11, g5 g5Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f8620f = floatRef;
            this.f8621g = objectRef;
            this.f8622h = objectRef2;
            this.f8623i = f10;
            this.f8624j = j3Var;
            this.f8625k = f11;
            this.f8626l = g5Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v4, types: [T, androidx.compose.foundation.gestures.j3$a] */
        public static final boolean n(j3 j3Var, Ref.ObjectRef objectRef, Ref.FloatRef floatRef, g5 g5Var, Ref.BooleanRef booleanRef, float f10) {
            a aVarE = j3Var.E(j3Var.f8604h);
            if (aVarE != null) {
                j3Var.G(aVarE);
                ?? I = ((a) objectRef.f108336a).i(aVarE);
                objectRef.f108336a = I;
                floatRef.f108333a = g5Var.K(g5Var.A(I.h()));
                booleanRef.f108329a = !l3.d(r2 - f10);
            }
            return aVarE != null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f8620f, this.f8621g, this.f8622h, this.f8623i, this.f8624j, this.f8625k, this.f8626l, continuation);
            cVar.f8619e = obj;
            return cVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0128  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x015a  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x018b  */
        /* JADX WARN: Type inference failed for: r2v12, types: [T, androidx.compose.animation.core.p] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x014c -> B:34:0x014e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x015a -> B:13:0x0065). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            m3 m3Var;
            Ref.BooleanRef booleanRef;
            m3 m3Var2;
            Ref.BooleanRef booleanRef2;
            int i10;
            Ref.BooleanRef booleanRef3;
            m3 m3Var3;
            c cVar = this;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = cVar.f8618d;
            if (i11 == 0) {
                ResultKt.n(obj);
                m3 m3Var4 = (m3) cVar.f8619e;
                Ref.BooleanRef booleanRef4 = new Ref.BooleanRef();
                booleanRef4.f108329a = true;
                m3Var = m3Var4;
                booleanRef = booleanRef4;
                if (!booleanRef.f108329a) {
                }
            } else if (i11 == 1) {
                Ref.BooleanRef booleanRef5 = (Ref.BooleanRef) cVar.f8616b;
                booleanRef3 = (Ref.BooleanRef) cVar.f8615a;
                m3Var3 = (m3) cVar.f8619e;
                ResultKt.n(obj);
                booleanRef5.f108329a = ((Boolean) obj).booleanValue();
                cVar = this;
                booleanRef = booleanRef3;
                m3Var = m3Var3;
                if (!booleanRef.f108329a) {
                }
            } else if (i11 == 2) {
                i10 = cVar.f8617c;
                Ref.BooleanRef booleanRef6 = (Ref.BooleanRef) cVar.f8615a;
                m3 m3Var5 = (m3) cVar.f8619e;
                ResultKt.n(obj);
                booleanRef2 = booleanRef6;
                m3Var2 = m3Var5;
                if (booleanRef2.f108329a) {
                }
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ref.BooleanRef booleanRef7 = (Ref.BooleanRef) cVar.f8616b;
                booleanRef3 = (Ref.BooleanRef) cVar.f8615a;
                m3Var3 = (m3) cVar.f8619e;
                ResultKt.n(obj);
                booleanRef2 = booleanRef7;
                Object objC = obj;
                booleanRef2.f108329a = ((Boolean) objC).booleanValue();
                booleanRef = booleanRef3;
                m3Var = m3Var3;
                if (!booleanRef.f108329a) {
                    booleanRef.f108329a = false;
                    float fFloatValue = cVar.f8620f.f108333a - ((Number) cVar.f8621g.f108336a.getValue()).floatValue();
                    if (cVar.f8622h.f108336a.f() || Math.abs(fFloatValue) < cVar.f8623i) {
                        Ref.BooleanRef booleanRef8 = booleanRef;
                        m3 m3Var6 = m3Var;
                        cVar.f8624j.A(m3Var6, fFloatValue);
                        j3 j3Var = cVar.f8624j;
                        Ref.ObjectRef<a> objectRef = cVar.f8622h;
                        Ref.FloatRef floatRef = cVar.f8620f;
                        g5 g5Var = cVar.f8626l;
                        Ref.ObjectRef<androidx.compose.animation.core.p<Float, androidx.compose.animation.core.r>> objectRef2 = cVar.f8621g;
                        cVar.f8619e = m3Var6;
                        cVar.f8615a = booleanRef8;
                        cVar.f8616b = booleanRef8;
                        cVar.f8618d = 1;
                        Object objC2 = j3.C(j3Var, objectRef, floatRef, g5Var, objectRef2, 50L, cVar);
                        if (objC2 != coroutineSingletons) {
                            booleanRef3 = booleanRef8;
                            m3Var3 = m3Var6;
                            booleanRef8.f108329a = ((Boolean) objC2).booleanValue();
                            cVar = this;
                            booleanRef = booleanRef3;
                            m3Var = m3Var3;
                            if (!booleanRef.f108329a) {
                                return Unit.f107790a;
                            }
                        }
                    } else {
                        float fSignum = Math.signum(fFloatValue) * cVar.f8623i;
                        cVar.f8624j.A(m3Var, fSignum);
                        Ref.ObjectRef<androidx.compose.animation.core.p<Float, androidx.compose.animation.core.r>> objectRef3 = cVar.f8621g;
                        androidx.compose.animation.core.p<Float, androidx.compose.animation.core.r> pVar = objectRef3.f108336a;
                        objectRef3.f108336a = androidx.compose.animation.core.q.g(pVar, ((Number) pVar.getValue()).floatValue() + fSignum, 0.0f, 0L, 0L, false, 30, null);
                        int iL0 = MathKt.L0(Math.abs(cVar.f8620f.f108333a - ((Number) cVar.f8621g.f108336a.getValue()).floatValue()) / cVar.f8625k);
                        int i12 = iL0 > 100 ? 100 : iL0;
                        final j3 j3Var2 = cVar.f8624j;
                        androidx.compose.animation.core.p<Float, androidx.compose.animation.core.r> pVar2 = cVar.f8621g.f108336a;
                        final Ref.FloatRef floatRef2 = cVar.f8620f;
                        float f10 = floatRef2.f108333a;
                        final Ref.ObjectRef<a> objectRef4 = cVar.f8622h;
                        final g5 g5Var2 = cVar.f8626l;
                        final Ref.BooleanRef booleanRef9 = booleanRef;
                        Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.k3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Boolean.valueOf(j3.c.n(j3Var2, objectRef4, floatRef2, g5Var2, booleanRef9, ((Float) obj2).floatValue()));
                            }
                        };
                        booleanRef2 = booleanRef9;
                        cVar.f8619e = m3Var;
                        cVar.f8615a = booleanRef2;
                        cVar.f8616b = null;
                        cVar.f8617c = i12;
                        cVar.f8618d = 2;
                        Object objX = j3Var2.x(m3Var, pVar2, f10, i12, function1, cVar);
                        m3Var2 = m3Var;
                        if (objX != coroutineSingletons) {
                            i10 = i12;
                            if (booleanRef2.f108329a) {
                                cVar.f8619e = m3Var2;
                                cVar.f8615a = booleanRef2;
                                cVar.f8616b = booleanRef2;
                                cVar.f8618d = 3;
                                objC = j3.C(cVar.f8624j, cVar.f8622h, cVar.f8620f, cVar.f8626l, cVar.f8621g, 50 - ((long) i10), cVar);
                                if (objC != coroutineSingletons) {
                                    booleanRef3 = booleanRef2;
                                    m3Var3 = m3Var2;
                                    booleanRef2.f108329a = ((Boolean) objC).booleanValue();
                                    booleanRef = booleanRef3;
                                    m3Var = m3Var3;
                                    if (!booleanRef.f108329a) {
                                    }
                                }
                            } else {
                                booleanRef = booleanRef2;
                                m3Var = m3Var2;
                                if (!booleanRef.f108329a) {
                                }
                            }
                        }
                    }
                    return coroutineSingletons;
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(m3 m3Var, Continuation<? super Unit> continuation) {
            return ((c) create(m3Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: MouseWheelScrollingLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic", f = "MouseWheelScrollingLogic.kt", i = {0, 0, 0, 0, 0}, l = {201}, m = "dispatchMouseWheelScroll$waitNextScrollDelta", n = {"this$0", "targetScrollDelta", "targetValue", "$this_dispatchMouseWheelScroll", "animationState"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f8628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f8629c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f8630d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f8631e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f8632f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f8633g;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8632f = obj;
            this.f8633g |= Integer.MIN_VALUE;
            return j3.C(null, null, null, null, null, 0L, this);
        }
    }

    /* JADX INFO: compiled from: MouseWheelScrollingLogic.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Landroidx/compose/foundation/gestures/j3$a;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/compose/foundation/gestures/j3$a;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$2", f = "MouseWheelScrollingLogic.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8634a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return j3.this.new e(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8634a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            kotlinx.coroutines.channels.p pVar = j3.this.f8604h;
            this.f8634a = 1;
            Object objA = p3.a(pVar, this);
            return objA == coroutineSingletons ? coroutineSingletons : objA;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super a> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: MouseWheelScrollingLogic.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$startReceivingEvents$1", f = "MouseWheelScrollingLogic.kt", i = {0, 1}, l = {109, org.objectweb.asm.w.Y1}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nMouseWheelScrollingLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MouseWheelScrollingLogic.kt\nandroidx/compose/foundation/gestures/MouseWheelScrollingLogic$startReceivingEvents$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,321:1\n1#2:322\n*E\n"})
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8637b;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = j3.this.new f(continuation);
            fVar.f8637b = obj;
            return fVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            f fVar;
            kotlinx.coroutines.r0 r0Var;
            kotlinx.coroutines.r0 r0Var2;
            Throwable th2;
            a aVar;
            float fVa;
            float fVa2;
            j3 j3Var;
            g5 g5VarD;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8636a;
            try {
                if (i10 != 0) {
                    try {
                        if (i10 == 1) {
                            r0Var = (kotlinx.coroutines.r0) this.f8637b;
                            ResultKt.n(obj);
                            try {
                                aVar = (a) obj;
                                fVa = j3.this.b().va(l3.f8843a);
                                fVa2 = j3.this.b().va(l3.f8844b);
                                j3Var = j3.this;
                                g5VarD = j3Var.d();
                                this.f8637b = r0Var;
                                this.f8636a = 2;
                                if (j3Var.B(g5VarD, aVar, fVa, fVa2, fVar) != coroutineSingletons) {
                                    r0Var2 = r0Var;
                                }
                                return coroutineSingletons;
                            } catch (Throwable th3) {
                                th2 = th3;
                                th = th2;
                                j3.this.f8605i = null;
                                throw th;
                            }
                            fVar = this;
                        } else {
                            if (i10 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlinx.coroutines.r0 r0Var3 = (kotlinx.coroutines.r0) this.f8637b;
                            ResultKt.n(obj);
                            r0Var2 = r0Var3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        fVar = this;
                        j3.this.f8605i = null;
                        throw th;
                    }
                } else {
                    ResultKt.n(obj);
                    r0Var2 = (kotlinx.coroutines.r0) this.f8637b;
                }
                if (!kotlinx.coroutines.o2.D(r0Var2.getCoroutineContext())) {
                    j3.this.f8605i = null;
                    return Unit.f107790a;
                }
                kotlinx.coroutines.channels.p pVar = j3.this.f8604h;
                this.f8637b = r0Var2;
                this.f8636a = 1;
                Object objX = pVar.X(this);
                if (objX == coroutineSingletons) {
                    return coroutineSingletons;
                }
                r0Var = r0Var2;
                obj = objX;
                aVar = (a) obj;
                fVa = j3.this.b().va(l3.f8843a);
                fVa2 = j3.this.b().va(l3.f8844b);
                j3Var = j3.this;
                g5VarD = j3Var.d();
                this.f8637b = r0Var;
                this.f8636a = 2;
                fVar = this;
                if (j3Var.B(g5VarD, aVar, fVa, fVa2, fVar) != coroutineSingletons) {
                }
                return coroutineSingletons;
            } catch (Throwable th5) {
                th2 = th5;
                fVar = this;
                th = th2;
                j3.this.f8605i = null;
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public j3(@qd.l g5 g5Var, @qd.l y3 y3Var, @qd.l Function2<? super androidx.compose.ui.unit.d0, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l androidx.compose.ui.unit.e eVar) {
        super(g5Var, function2, eVar);
        this.f8603g = y3Var;
        this.f8604h = kotlinx.coroutines.channels.s.d(Integer.MAX_VALUE, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float A(m3 m3Var, float f10) {
        g5 g5VarD = d();
        long J = g5VarD.J(g5VarD.z(f10));
        androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
        return g5VarD.I(g5VarD.A(m3Var.b(J, androidx.compose.ui.input.nestedscroll.g.f33760c)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0108, code lost:
    
        if (r0.invoke(r1, r9) == r10) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, androidx.compose.foundation.gestures.j3$a] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, androidx.compose.animation.core.p] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object B(g5 g5Var, a aVar, float f10, float f11, Continuation<? super Unit> continuation) {
        b bVar;
        Ref.FloatRef floatRef;
        float f12;
        g5 g5Var2;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f8614f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f8614f = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        b bVar2 = bVar;
        Object obj = bVar2.f8612d;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar2.f8614f;
        if (i11 == 0) {
            Ref.ObjectRef objectRefA = i3.a(obj);
            objectRefA.f108336a = aVar;
            G(aVar);
            a aVarE = E(this.f8604h);
            if (aVarE != null) {
                G(aVarE);
                objectRefA.f108336a = ((a) objectRefA.f108336a).i(aVarE);
            }
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            float fI = g5Var.I(g5Var.A(((a) objectRefA.f108336a).h()));
            floatRef2.f108333a = fI;
            if (l3.d(fI)) {
                return Unit.f107790a;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.f108336a = androidx.compose.animation.core.q.c(0.0f, 0.0f, 0L, 0L, false, 30, null);
            Function2<? super m3, ? super Continuation<? super Unit>, ? extends Object> cVar = new c(floatRef2, objectRef, objectRefA, f10, this, f11, g5Var, null);
            bVar2.f8609a = g5Var;
            bVar2.f8610b = floatRef2;
            bVar2.f8611c = f11;
            bVar2.f8614f = 1;
            if (m(cVar, bVar2) != obj2) {
                floatRef = floatRef2;
                f12 = f11;
                g5Var2 = g5Var;
            }
            return obj2;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Unit.f107790a;
        }
        f12 = bVar2.f8611c;
        floatRef = (Ref.FloatRef) bVar2.f8610b;
        g5Var2 = (g5) bVar2.f8609a;
        ResultKt.n(obj);
        long jB = e().b();
        androidx.compose.ui.unit.d0.f37227b.getClass();
        if (androidx.compose.ui.unit.d0.j(jB, androidx.compose.ui.unit.d0.f37228c)) {
            jB = g5Var2.L(g5Var2.z(Math.signum(floatRef.f108333a)) * Math.min(Math.abs(floatRef.f108333a) / 100, f12) * 1000);
        }
        Function2<androidx.compose.ui.unit.d0, Continuation<? super Unit>, Object> function2C = c();
        androidx.compose.ui.unit.d0 d0VarB = androidx.compose.ui.unit.d0.b(jB);
        bVar2.f8609a = null;
        bVar2.f8610b = null;
        bVar2.f8614f = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, androidx.compose.foundation.gestures.j3$a] */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, androidx.compose.animation.core.p] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object C(j3 j3Var, Ref.ObjectRef<a> objectRef, Ref.FloatRef floatRef, g5 g5Var, Ref.ObjectRef<androidx.compose.animation.core.p<Float, androidx.compose.animation.core.r>> objectRef2, long j10, Continuation<? super Boolean> continuation) {
        d dVar;
        Ref.FloatRef floatRef2;
        g5 g5Var2;
        Ref.ObjectRef<androidx.compose.animation.core.p<Float, androidx.compose.animation.core.r>> objectRef3;
        Ref.ObjectRef<a> objectRef4;
        boolean z10;
        j3 j3Var2 = j3Var;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f8633g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f8633g = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object objE = dVar.f8632f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f8633g;
        if (i11 == 0) {
            ResultKt.n(objE);
            if (j10 < 0) {
                return Boolean.FALSE;
            }
            e eVar = j3Var2.new e(null);
            dVar.f8627a = j3Var2;
            dVar.f8628b = objectRef;
            floatRef2 = floatRef;
            dVar.f8629c = floatRef2;
            g5Var2 = g5Var;
            dVar.f8630d = g5Var2;
            objectRef3 = objectRef2;
            dVar.f8631e = objectRef3;
            dVar.f8633g = 1;
            objE = kotlinx.coroutines.w3.e(j10, eVar, dVar);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
            objectRef4 = objectRef;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ref.ObjectRef<androidx.compose.animation.core.p<Float, androidx.compose.animation.core.r>> objectRef5 = (Ref.ObjectRef) dVar.f8631e;
            g5 g5Var3 = (g5) dVar.f8630d;
            Ref.FloatRef floatRef3 = (Ref.FloatRef) dVar.f8629c;
            objectRef4 = (Ref.ObjectRef) dVar.f8628b;
            j3 j3Var3 = (j3) dVar.f8627a;
            ResultKt.n(objE);
            objectRef3 = objectRef5;
            g5Var2 = g5Var3;
            floatRef2 = floatRef3;
            j3Var2 = j3Var3;
        }
        a aVar = (a) objE;
        if (aVar != null) {
            ?? E = a.e(aVar, 0L, 0L, objectRef4.f108336a.f(), 3, null);
            objectRef4.f108336a = E;
            floatRef2.f108333a = g5Var2.K(g5Var2.A(E.h()));
            objectRef3.f108336a = androidx.compose.animation.core.q.c(0.0f, 0.0f, 0L, 0L, false, 30, null);
            j3Var2.G(aVar);
            z10 = !l3.d(floatRef2.f108333a);
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    private final boolean D(androidx.compose.ui.input.pointer.s sVar, long j10) {
        if (!z(d(), this.f8603g.c(b(), sVar, j10))) {
            return g();
        }
        kotlinx.coroutines.channels.p<a> pVar = this.f8604h;
        long jH = ((androidx.compose.ui.input.pointer.f0) CollectionsKt.G2(sVar.e())).H();
        this.f8603g.getClass();
        this.f8603g.getClass();
        return !(pVar.n(new a(r3, jH, false, null)) instanceof t.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final a E(final kotlinx.coroutines.channels.p<a> pVar) {
        a aVarI = null;
        for (a aVar : (SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1) p3.b(new Function0() { // from class: androidx.compose.foundation.gestures.g3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return j3.F(pVar);
            }
        })) {
            aVarI = aVarI == null ? aVar : aVarI.i(aVar);
        }
        return aVarI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a F(kotlinx.coroutines.channels.p pVar) {
        return (a) kotlinx.coroutines.channels.t.h(pVar.B());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(a aVar) {
        e().a(aVar.g(), aVar.h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object x(final m3 m3Var, androidx.compose.animation.core.p<Float, androidx.compose.animation.core.r> pVar, float f10, int i10, final Function1<? super Float, Boolean> function1, Continuation<? super Unit> continuation) {
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.f108333a = ((Number) pVar.getValue()).floatValue();
        Object objC = androidx.compose.animation.core.h3.C(pVar, new Float(f10), androidx.compose.animation.core.o.t(i10, 0, androidx.compose.animation.core.v0.e(), 2, null), true, new Function1() { // from class: androidx.compose.foundation.gestures.h3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j3.y(floatRef, this, m3Var, function1, (androidx.compose.animation.core.m) obj);
            }
        }, continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(Ref.FloatRef floatRef, j3 j3Var, m3 m3Var, Function1 function1, androidx.compose.animation.core.m mVar) {
        float fFloatValue = ((Number) mVar.g()).floatValue() - floatRef.f108333a;
        if (!l3.d(fFloatValue)) {
            if (!l3.d(fFloatValue - j3Var.A(m3Var, fFloatValue))) {
                mVar.a();
                return Unit.f107790a;
            }
            floatRef.f108333a += fFloatValue;
        }
        if (((Boolean) function1.invoke(Float.valueOf(floatRef.f108333a))).booleanValue()) {
            mVar.a();
        }
        return Unit.f107790a;
    }

    private final boolean z(g5 g5Var, long j10) {
        float fK = g5Var.K(g5Var.A(j10));
        if (fK == 0.0f) {
            return false;
        }
        return fK > 0.0f ? g5Var.t().g() : g5Var.t().l();
    }

    @Override // androidx.compose.foundation.gestures.n3
    public void h(@qd.l androidx.compose.ui.input.pointer.s sVar, @qd.l androidx.compose.ui.input.pointer.u uVar, long j10) {
        int iJ = sVar.j();
        androidx.compose.ui.input.pointer.w.f33972b.getClass();
        if (iJ == androidx.compose.ui.input.pointer.w.f33979i) {
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            int size = listE.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (listE.get(i10).J()) {
                    return;
                }
            }
            if (uVar == androidx.compose.ui.input.pointer.u.Initial && g()) {
                D(sVar, j10);
                a(sVar);
            }
            if (uVar == androidx.compose.ui.input.pointer.u.Main && !g() && D(sVar, j10)) {
                a(sVar);
            }
        }
    }

    @Override // androidx.compose.foundation.gestures.n3
    public void k(@qd.l kotlinx.coroutines.r0 r0Var) {
        if (this.f8605i == null) {
            this.f8605i = kotlinx.coroutines.k.f(r0Var, null, null, new f(null), 3, null);
        }
    }
}