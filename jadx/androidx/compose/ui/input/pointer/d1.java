package androidx.compose.ui.input.pointer;

import androidx.compose.runtime.a9;
import androidx.compose.ui.g0;
import androidx.compose.ui.platform.l5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001kB=\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rBZ\b\u0017\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b\u0012'\u0010\u0012\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000e¢\u0006\u0002\b\u0011¢\u0006\u0004\b\f\u0010\u0013J4\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u001a\u0010\u0018\u001a\u0016\u0012\f\u0012\n\u0012\u0002\b\u00030\u0017R\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u0016H\u0082\b¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0010H\u0016¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010 J?\u0010$\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0012\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b$\u0010\rJ'\u0010'\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0010H\u0016¢\u0006\u0004\b)\u0010 J?\u0010,\u001a\u00028\u0000\"\u0004\b\u0000\u0010*2'\u0010\u0018\u001a#\b\u0001\u0012\u0004\u0012\u00020+\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000e¢\u0006\u0002\b\u0011H\u0096@¢\u0006\u0004\b,\u0010-R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010/R\"\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R9\u00105\u001a%\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u000e¢\u0006\u0002\b\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00108\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\"\u0010C\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u00030\u0017R\u00020\u00000@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010F\u001a\u00060\u0005j\u0002`D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010/R\"\u0010H\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u00030\u0017R\u00020\u00000@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010BR\u0018\u0010J\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010>R\u0016\u0010M\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\"\u0010U\u001a\u00020N8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TRl\u0010\\\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000e¢\u0006\u0002\b\u00112'\u0010V\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000e¢\u0006\u0002\b\u00118V@VX\u0097\u000e¢\u0006\u0012\u0012\u0004\b[\u0010 \u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010\u000b\u001a\u00020\n2\u0006\u0010V\u001a\u00020\n8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u0014\u0010d\u001a\u00020a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bb\u0010cR\u0014\u0010f\u001a\u00020a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\be\u0010cR\u0014\u0010j\u001a\u00020g8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0014\u0010m\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0014\u0010p\u001a\u00020n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bo\u0010l¨\u0006q"}, d2 = {"Landroidx/compose/ui/input/pointer/d1;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/input/pointer/c1;", "Landroidx/compose/ui/input/pointer/n0;", "Landroidx/compose/ui/unit/e;", "", "key1", "key2", "", "keys", "Landroidx/compose/ui/input/pointer/PointerInputEventHandler;", "pointerInputEventHandler", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "pointerInputEvent", "(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/input/pointer/u;", "pass", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/d1$b;", "block", "mc", "(Landroidx/compose/ui/input/pointer/u;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "lc", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;)V", "Qb", "()V", "r0", "ab", "L8", "nc", "Landroidx/compose/ui/unit/v;", "bounds", "f7", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "s4", "R", "Landroidx/compose/ui/input/pointer/c;", "T6", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p", "Ljava/lang/Object;", "q", "r", "[Ljava/lang/Object;", "s", "Lkotlin/jvm/functions/Function2;", "_deprecatedPointerInputHandler", "t", "Landroidx/compose/ui/input/pointer/PointerInputEventHandler;", "_pointerInputEventHandler", "Lkotlinx/coroutines/m2;", "u", "Lkotlinx/coroutines/m2;", "pointerInputJob", "v", "Landroidx/compose/ui/input/pointer/s;", "currentEvent", "Landroidx/compose/runtime/collection/d;", "w", "Landroidx/compose/runtime/collection/d;", "pointerHandlers", "Landroidx/compose/ui/platform/SynchronizedObject;", "x", "pointerHandlersLock", "y", "dispatchingPointerHandlers", "z", "lastPointerEvent", "A", "J", "boundsSize", "", "B", "Z", "xa", "()Z", "D8", "(Z)V", "interceptOutOfBoundsChildEvents", "value", "Ya", "()Lkotlin/jvm/functions/Function2;", "c5", "(Lkotlin/jvm/functions/Function2;)V", "L3", "pointerInputHandler", "q1", "()Landroidx/compose/ui/input/pointer/PointerInputEventHandler;", "J7", "(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V", "", "a", "()F", "density", "s0", "fontScale", "Landroidx/compose/ui/platform/l5;", "c", "()Landroidx/compose/ui/platform/l5;", "viewConfiguration", "b", "()J", "size", "Lo0/n;", "n0", "extendedTouchPadding", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nSuspendingPointerInputFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 Synchronization.android.kt\nandroidx/compose/ui/platform/Synchronization_androidKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 10 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,918:1\n682#1:958\n683#1,4:961\n687#1:973\n690#1,3:982\n1107#2:919\n1085#2,2:920\n1107#2:923\n1085#2,2:924\n26#3:922\n32#3:940\n32#3:959\n32#3:1016\n57#4:926\n61#4:931\n60#5:927\n85#5:930\n70#5:932\n90#5:935\n53#5,3:937\n23#6:928\n23#6:933\n54#7:929\n59#7:934\n33#8:936\n144#9:941\n424#9,8:942\n448#9,8:950\n144#9:960\n424#9,8:965\n448#9,8:974\n643#9,2:1017\n88#10:985\n35#10,5:986\n89#10:991\n88#10:992\n35#10,5:993\n89#10:998\n440#10,2:999\n35#10,3:1001\n39#10:1005\n442#10:1006\n1#11:1004\n351#12,9:1007\n360#12,2:1019\n*S KotlinDebug\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl\n*L\n699#1:958\n699#1:961,4\n699#1:973\n699#1:982,3\n550#1:919\n550#1:920,2\n560#1:923\n560#1:924,2\n552#1:922\n682#1:940\n699#1:959\n773#1:1016\n580#1:926\n581#1:931\n580#1:927\n580#1:930\n581#1:932\n581#1:935\n582#1:937,3\n580#1:928\n581#1:933\n580#1:929\n581#1:934\n582#1:936\n682#1:941\n686#1:942,8\n687#1:950,8\n699#1:960\n699#1:965,8\n699#1:974,8\n774#1:1017,2\n729#1:985\n729#1:986,5\n729#1:991\n739#1:992\n739#1:993,5\n739#1:998\n743#1:999,2\n743#1:1001,3\n743#1:1005\n743#1:1006\n743#1:1004\n771#1:1007,9\n771#1:1019,2\n*E\n"})
public final class d1 extends g0.d implements c1, n0, androidx.compose.ui.unit.e {
    public static final int C = 0;
    private long A;
    private boolean B;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private Object f33794p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private Object f33795q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private Object[] f33796r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private Function2<? super n0, ? super Continuation<? super Unit>, ? extends Object> f33797s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private PointerInputEventHandler f33798t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private m2 f33799u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private s f33800v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<b<?>> f33801w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final Object f33802x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<b<?>> f33803y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.m
    private s f33804z;

    /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/n0;", "", "invoke", "(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f33805a = new a();

        a() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
    @Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u0017\u0010\u0018JI\u0010\u001f\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\u00112\u0006\u0010\u001a\u001a\u00020\u00192'\u0010\u001e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b¢\u0006\u0002\b\u001dH\u0096@¢\u0006\u0004\b\u001f\u0010 JG\u0010!\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00112\u0006\u0010\u001a\u001a\u00020\u00192'\u0010\u001e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b¢\u0006\u0002\b\u001dH\u0096@¢\u0006\u0004\b!\u0010 J\u0014\u0010$\u001a\u00020#*\u00020\"H\u0097\u0001¢\u0006\u0004\b$\u0010%J\u0014\u0010'\u001a\u00020#*\u00020&H\u0097\u0001¢\u0006\u0004\b'\u0010(J\u0014\u0010*\u001a\u00020)*\u00020\"H\u0097\u0001¢\u0006\u0004\b*\u0010+J\u0014\u0010,\u001a\u00020)*\u00020&H\u0097\u0001¢\u0006\u0004\b,\u0010-J\u0014\u0010.\u001a\u00020\"*\u00020)H\u0097\u0001¢\u0006\u0004\b.\u0010/J\u0014\u00100\u001a\u00020\"*\u00020#H\u0097\u0001¢\u0006\u0004\b0\u0010%J\u0014\u00101\u001a\u00020\"*\u00020&H\u0097\u0001¢\u0006\u0004\b1\u0010(J\u0014\u00102\u001a\u00020&*\u00020)H\u0097\u0001¢\u0006\u0004\b2\u00103J\u0014\u00104\u001a\u00020&*\u00020#H\u0097\u0001¢\u0006\u0004\b4\u00105J\u0014\u00106\u001a\u00020&*\u00020\"H\u0097\u0001¢\u0006\u0004\b6\u00105J\u0014\u00109\u001a\u000208*\u000207H\u0097\u0001¢\u0006\u0004\b9\u0010:J\u0014\u0010=\u001a\u00020<*\u00020;H\u0097\u0001¢\u0006\u0004\b=\u0010>J\u0014\u0010?\u001a\u00020;*\u00020<H\u0097\u0001¢\u0006\u0004\b?\u0010>R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001e\u0010E\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010H\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001a\u0010N\u001a\u00020I8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010T\u001a\u00020R8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010SR\u0014\u0010W\u001a\u00020U8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010VR\u0014\u0010Y\u001a\u00020<8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bX\u0010SR\u0014\u0010\\\u001a\u00020#8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0014\u0010^\u001a\u00020#8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b]\u0010[¨\u0006_"}, d2 = {"Landroidx/compose/ui/input/pointer/d1$b;", "R", "Landroidx/compose/ui/input/pointer/c;", "Landroidx/compose/ui/unit/e;", "Lkotlin/coroutines/Continuation;", "completion", "<init>", "(Landroidx/compose/ui/input/pointer/d1;Lkotlin/coroutines/Continuation;)V", "Landroidx/compose/ui/input/pointer/s;", "event", "Landroidx/compose/ui/input/pointer/u;", "pass", "", "W", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;)V", "", "cause", "T", "(Ljava/lang/Throwable;)V", "Lkotlin/Result;", "result", "resumeWith", "(Ljava/lang/Object;)V", "W8", "(Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "timeMillis", "Lkotlin/Function2;", "", "Lkotlin/ExtensionFunctionType;", "block", "g7", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "G2", "Landroidx/compose/ui/unit/i;", "", "va", "(F)F", "Landroidx/compose/ui/unit/a0;", "s8", "(J)F", "", "f8", "(F)I", "Ha", "(J)I", "I4", "(I)F", "K4", "H", "F1", "(I)J", "I1", "(F)J", "i0", "Landroidx/compose/ui/unit/l;", "Lo0/j;", "U4", "(Landroidx/compose/ui/unit/l;)Lo0/j;", "Landroidx/compose/ui/unit/m;", "Lo0/n;", "E5", "(J)J", "O0", "b", "Lkotlin/coroutines/Continuation;", "Lkotlinx/coroutines/n;", "c", "Lkotlinx/coroutines/n;", "pointerAwaiter", "d", "Landroidx/compose/ui/input/pointer/u;", "awaitPass", "Lkotlin/coroutines/CoroutineContext;", "e", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "Z8", "()Landroidx/compose/ui/input/pointer/s;", "currentEvent", "Landroidx/compose/ui/unit/v;", "()J", "size", "Landroidx/compose/ui/platform/l5;", "()Landroidx/compose/ui/platform/l5;", "viewConfiguration", "n0", "extendedTouchPadding", "a", "()F", "density", "s0", "fontScale", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSuspendingPointerInputFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/platform/Synchronization_androidKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,918:1\n32#2:919\n648#3,2:920\n351#4,11:922\n*S KotlinDebug\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine\n*L\n845#1:919\n845#1:920,2\n850#1:922,11\n*E\n"})
    private final class b<R> implements androidx.compose.ui.input.pointer.c, androidx.compose.ui.unit.e, Continuation<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ d1 f33806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final Continuation<R> f33807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private kotlinx.coroutines.n<? super s> f33808c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private u f33809d = u.Main;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final CoroutineContext f33810e = EmptyCoroutineContext.f108033a;

        /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", f = "SuspendingPointerInputFilter.kt", i = {0}, l = {890}, m = "withTimeout", n = {"job"}, s = {"L$0"}, v = 1)
        static final class a<T> extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f33812a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f33813b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b<R> f33814c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f33815d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b<R> bVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f33814c = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f33813b = obj;
                this.f33815d |= Integer.MIN_VALUE;
                return this.f33814c.G2(0L, null, this);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.input.pointer.d1$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$job$1", f = "SuspendingPointerInputFilter.kt", i = {}, l = {882, 883}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0244b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f33816a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f33817b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b<R> f33818c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0244b(long j10, b<R> bVar, Continuation<? super C0244b> continuation) {
                super(2, continuation);
                this.f33817b = j10;
                this.f33818c = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0244b(this.f33817b, this.f33818c, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
            
                if (kotlinx.coroutines.c1.b(8, r8) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f33816a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    long j10 = this.f33817b - 8;
                    this.f33816a = 1;
                    if (kotlinx.coroutines.c1.b(j10, this) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    kotlinx.coroutines.n nVar = ((b) this.f33818c).f33808c;
                    if (nVar != null) {
                        Result.Companion companion = Result.f107742b;
                        nVar.resumeWith(ResultKt.a(new PointerEventTimeoutCancellationException(this.f33817b)));
                    }
                    return Unit.f107790a;
                }
                ResultKt.n(obj);
                this.f33816a = 2;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C0244b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", f = "SuspendingPointerInputFilter.kt", i = {}, l = {860}, m = "withTimeoutOrNull", n = {}, s = {}, v = 1)
        static final class c<T> extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f33819a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b<R> f33820b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f33821c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(b<R> bVar, Continuation<? super c> continuation) {
                super(continuation);
                this.f33820b = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f33819a = obj;
                this.f33821c |= Integer.MIN_VALUE;
                return this.f33820b.g7(0L, null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(@qd.l Continuation<? super R> continuation) {
            this.f33806a = d1.this;
            this.f33807b = continuation;
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public long E5(long j10) {
            return this.f33806a.E5(j10);
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public long F1(int i10) {
            return this.f33806a.F1(i10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r11v0, types: [long] */
        /* JADX WARN: Type inference failed for: r11v1, types: [kotlinx.coroutines.m2] */
        /* JADX WARN: Type inference failed for: r11v3, types: [kotlinx.coroutines.m2] */
        /* JADX WARN: Type inference failed for: r11v7 */
        /* JADX WARN: Type inference failed for: r11v8 */
        @Override // androidx.compose.ui.input.pointer.c
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public <T> Object G2(long j10, @qd.l Function2<? super androidx.compose.ui.input.pointer.c, ? super Continuation<? super T>, ? extends Object> function2, @qd.l Continuation<? super T> continuation) {
            a aVar;
            kotlinx.coroutines.n<? super s> nVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f33815d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f33815d = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object objInvoke = aVar.f33813b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f33815d;
            try {
                if (i11 == 0) {
                    ResultKt.n(objInvoke);
                    if (j10 <= 0 && (nVar = this.f33808c) != null) {
                        Result.Companion companion = Result.f107742b;
                        nVar.resumeWith(ResultKt.a(new PointerEventTimeoutCancellationException(j10)));
                    }
                    m2 m2VarF = kotlinx.coroutines.k.f(d1.this.Bb(), null, null, new C0244b(j10, this, null), 3, null);
                    aVar.f33812a = m2VarF;
                    aVar.f33815d = 1;
                    objInvoke = function2.invoke(this, aVar);
                    j10 = m2VarF;
                    if (objInvoke == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    m2 m2Var = (m2) aVar.f33812a;
                    ResultKt.n(objInvoke);
                    j10 = m2Var;
                }
                j10.d(CancelTimeoutCancellationException.f33767b);
                return objInvoke;
            } catch (Throwable th) {
                j10.d(CancelTimeoutCancellationException.f33767b);
                throw th;
            }
        }

        @Override // androidx.compose.ui.unit.o
        @a9
        public float H(long j10) {
            return this.f33806a.H(j10);
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public int Ha(long j10) {
            return this.f33806a.Ha(j10);
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public long I1(float f10) {
            return this.f33806a.I1(f10);
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public float I4(int i10) {
            return this.f33806a.I4(i10);
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public float K4(float f10) {
            return f10 / this.f33806a.a();
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public long O0(long j10) {
            return this.f33806a.O0(j10);
        }

        public final void T(@qd.m Throwable th) {
            kotlinx.coroutines.n<? super s> nVar = this.f33808c;
            if (nVar != null) {
                nVar.i(th);
            }
            this.f33808c = null;
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        @qd.l
        public o0.j U4(@qd.l androidx.compose.ui.unit.l lVar) {
            return this.f33806a.U4(lVar);
        }

        public final void W(@qd.l s sVar, @qd.l u uVar) {
            kotlinx.coroutines.n<? super s> nVar;
            if (uVar != this.f33809d || (nVar = this.f33808c) == null) {
                return;
            }
            this.f33808c = null;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(sVar);
        }

        @Override // androidx.compose.ui.input.pointer.c
        @qd.m
        public Object W8(@qd.l u uVar, @qd.l Continuation<? super s> continuation) {
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
            pVar.j0();
            this.f33809d = uVar;
            this.f33808c = pVar;
            Object objX = pVar.x();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return objX;
        }

        @Override // androidx.compose.ui.input.pointer.c
        @qd.l
        public s Z8() {
            return d1.this.f33800v;
        }

        @Override // androidx.compose.ui.unit.e
        public float a() {
            return this.f33806a.a();
        }

        @Override // androidx.compose.ui.input.pointer.c
        public long b() {
            return d1.this.A;
        }

        @Override // androidx.compose.ui.input.pointer.c
        @qd.l
        public l5 c() {
            return d1.this.c();
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public int f8(float f10) {
            return this.f33806a.f8(f10);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // androidx.compose.ui.input.pointer.c
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public <T> Object g7(long j10, @qd.l Function2<? super androidx.compose.ui.input.pointer.c, ? super Continuation<? super T>, ? extends Object> function2, @qd.l Continuation<? super T> continuation) {
            c cVar;
            if (continuation instanceof c) {
                cVar = (c) continuation;
                int i10 = cVar.f33821c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    cVar.f33821c = i10 - Integer.MIN_VALUE;
                } else {
                    cVar = new c(this, continuation);
                }
            }
            Object obj = cVar.f33819a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = cVar.f33821c;
            try {
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return obj;
                }
                ResultKt.n(obj);
                cVar.f33821c = 1;
                Object objG2 = G2(j10, function2, cVar);
                return objG2 == coroutineSingletons ? coroutineSingletons : objG2;
            } catch (PointerEventTimeoutCancellationException unused) {
                return null;
            }
        }

        @Override // kotlin.coroutines.Continuation
        @qd.l
        public CoroutineContext getContext() {
            return this.f33810e;
        }

        @Override // androidx.compose.ui.unit.o
        @a9
        public long i0(float f10) {
            return this.f33806a.i0(f10);
        }

        @Override // androidx.compose.ui.input.pointer.c
        public long n0() {
            return d1.this.n0();
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(@qd.l Object obj) {
            Object obj2 = d1.this.f33802x;
            d1 d1Var = d1.this;
            synchronized (obj2) {
                d1Var.f33801w.remove(this);
                Unit unit = Unit.f107790a;
            }
            this.f33807b.resumeWith(obj);
        }

        @Override // androidx.compose.ui.unit.o
        public float s0() {
            return this.f33806a.s0();
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public float s8(long j10) {
            return this.f33806a.s8(j10);
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public float va(float f10) {
            return this.f33806a.a() * f10;
        }
    }

    /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33822a;

        static {
            int[] iArr = new int[u.values().length];
            try {
                iArr[u.Initial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u.Final.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[u.Main.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f33822a = iArr;
        }
    }

    /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "d", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b<R> f33823b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(b<R> bVar) {
            super(1);
            this.f33823b = bVar;
        }

        public final void d(Throwable th) {
            this.f33823b.T(th);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            d(th);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$onPointerEvent$1", f = "SuspendingPointerInputFilter.kt", i = {}, l = {718, 720}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nSuspendingPointerInputFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl$onPointerEvent$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,918:1\n1#2:919\n*E\n"})
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f33824a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d1.this.new e(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
        
            if (r5.invoke(r1, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
        
            if (r5.invoke(r1, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f33824a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (d1.this.f33797s != null) {
                    Function2 function2 = d1.this.f33797s;
                    Intrinsics.m(function2);
                    d1 d1Var = d1.this;
                    this.f33824a = 1;
                } else {
                    PointerInputEventHandler pointerInputEventHandlerQ1 = d1.this.q1();
                    d1 d1Var2 = d1.this;
                    this.f33824a = 2;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/n0;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$pointerInputHandler$1", f = "SuspendingPointerInputFilter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f33826a;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f33826a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return ((f) create(n0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public d1(@qd.m Object obj, @qd.m Object obj2, @qd.m Object[] objArr, @qd.l PointerInputEventHandler pointerInputEventHandler) {
        this.f33794p = obj;
        this.f33795q = obj2;
        this.f33796r = objArr;
        this.f33798t = pointerInputEventHandler;
        this.f33800v = a1.c();
        androidx.compose.runtime.collection.d<b<?>> dVar = new androidx.compose.runtime.collection.d<>(new b[16], 0);
        this.f33801w = dVar;
        this.f33802x = dVar;
        this.f33803y = new androidx.compose.runtime.collection.d<>(new b[16], 0);
        androidx.compose.ui.unit.v.f37266b.getClass();
        this.A = androidx.compose.ui.unit.v.f37267c;
    }

    @Deprecated(message = "Super property deprecated")
    public static /* synthetic */ void L3() {
    }

    private final void lc(s sVar, u uVar) {
        synchronized (this.f33802x) {
            androidx.compose.runtime.collection.d<b<?>> dVar = this.f33803y;
            dVar.b(dVar.J(), this.f33801w);
        }
        try {
            int i10 = c.f33822a[uVar.ordinal()];
            if (i10 == 1 || i10 == 2) {
                androidx.compose.runtime.collection.d<b<?>> dVar2 = this.f33803y;
                Object[] objArr = dVar2.f29587a;
                int iJ = dVar2.J();
                for (int i11 = 0; i11 < iJ; i11++) {
                    ((b) objArr[i11]).W(sVar, uVar);
                }
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                androidx.compose.runtime.collection.d<b<?>> dVar3 = this.f33803y;
                int iJ2 = dVar3.J() - 1;
                Object[] objArr2 = dVar3.f29587a;
                if (iJ2 < objArr2.length) {
                    while (iJ2 >= 0) {
                        ((b) objArr2[iJ2]).W(sVar, uVar);
                        iJ2--;
                    }
                }
            }
            this.f33803y.clear();
        } catch (Throwable th) {
            this.f33803y.clear();
            throw th;
        }
    }

    private final void mc(u uVar, Function1<? super b<?>, Unit> function1) {
        synchronized (this.f33802x) {
            androidx.compose.runtime.collection.d<b<?>> dVar = this.f33803y;
            dVar.b(dVar.J(), this.f33801w);
        }
        try {
            int i10 = c.f33822a[uVar.ordinal()];
            if (i10 == 1 || i10 == 2) {
                androidx.compose.runtime.collection.d<b<?>> dVar2 = this.f33803y;
                Object[] objArr = dVar2.f29587a;
                int iJ = dVar2.J();
                for (int i11 = 0; i11 < iJ; i11++) {
                    function1.invoke(objArr[i11]);
                }
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                androidx.compose.runtime.collection.d<b<?>> dVar3 = this.f33803y;
                int iJ2 = dVar3.J() - 1;
                Object[] objArr2 = dVar3.f29587a;
                if (iJ2 < objArr2.length) {
                    while (iJ2 >= 0) {
                        function1.invoke(objArr2[iJ2]);
                        iJ2--;
                    }
                }
            }
            this.f33803y.clear();
        } catch (Throwable th) {
            this.f33803y.clear();
            throw th;
        }
    }

    @Override // androidx.compose.ui.input.pointer.n0
    public void D8(boolean z10) {
        this.B = z10;
    }

    @Override // androidx.compose.ui.input.pointer.c1
    public void J7(@qd.l PointerInputEventHandler pointerInputEventHandler) {
        L8();
        this.f33797s = null;
        this.f33798t = pointerInputEventHandler;
    }

    @Override // androidx.compose.ui.input.pointer.c1
    public void L8() {
        m2 m2Var = this.f33799u;
        if (m2Var != null) {
            m2Var.d(new PointerInputResetException());
            this.f33799u = null;
        }
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        L8();
    }

    @Override // androidx.compose.ui.input.pointer.n0
    @qd.m
    public <R> Object T6(@qd.l Function2<? super androidx.compose.ui.input.pointer.c, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        b bVar = new b(pVar);
        synchronized (this.f33802x) {
            this.f33801w.add(bVar);
            Continuation<Unit> continuationC = ContinuationKt.c(function2, bVar, bVar);
            Result.Companion companion = Result.f107742b;
            ((SafeContinuation) continuationC).resumeWith(Unit.f107790a);
        }
        pVar.Y(new d(bVar));
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    @Override // androidx.compose.ui.input.pointer.c1
    @qd.l
    public Function2<n0, Continuation<? super Unit>, Object> Ya() {
        Function2 function2 = this.f33797s;
        return function2 == null ? new f(2, null) : function2;
    }

    @Override // androidx.compose.ui.unit.e
    public float a() {
        return androidx.compose.ui.node.k.z(this).a().a();
    }

    @Override // androidx.compose.ui.node.f2
    public void ab() {
        L8();
    }

    @Override // androidx.compose.ui.input.pointer.n0
    public long b() {
        return this.A;
    }

    @Override // androidx.compose.ui.input.pointer.n0
    @qd.l
    public l5 c() {
        return androidx.compose.ui.node.k.z(this).c();
    }

    @Override // androidx.compose.ui.input.pointer.c1
    public void c5(@qd.l Function2<? super n0, ? super Continuation<? super Unit>, ? extends Object> function2) {
        L8();
        this.f33797s = function2;
    }

    @Override // androidx.compose.ui.node.f2
    public void f7(@qd.l s sVar, @qd.l u uVar, long j10) {
        this.A = j10;
        if (uVar == u.Initial) {
            this.f33800v = sVar;
        }
        if (this.f33799u == null) {
            this.f33799u = kotlinx.coroutines.k.f(Bb(), null, kotlinx.coroutines.t0.UNDISPATCHED, new e(null), 1, null);
        }
        lc(sVar, uVar);
        List<f0> listE = sVar.e();
        int size = listE.size();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                z10 = true;
                break;
            } else if (!t.e(listE.get(i10))) {
                break;
            } else {
                i10++;
            }
        }
        if (z10) {
            sVar = null;
        }
        this.f33804z = sVar;
    }

    @Override // androidx.compose.ui.input.pointer.n0
    public long n0() {
        long jE5 = E5(c().l());
        long j10 = this.A;
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jE5 >> 32)) - ((int) (j10 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jE5 & 4294967295L)) - ((int) (j10 & 4294967295L))) / 2.0f)) & 4294967295L);
    }

    public final void nc(@qd.m Object obj, @qd.m Object obj2, @qd.m Object[] objArr, @qd.l PointerInputEventHandler pointerInputEventHandler) {
        boolean z10 = !Intrinsics.g(this.f33794p, obj);
        this.f33794p = obj;
        if (!Intrinsics.g(this.f33795q, obj2)) {
            z10 = true;
        }
        this.f33795q = obj2;
        Object[] objArr2 = this.f33796r;
        if (objArr2 != null && objArr == null) {
            z10 = true;
        }
        if (objArr2 == null && objArr != null) {
            z10 = true;
        }
        if (objArr2 != null && objArr != null && !Arrays.equals(objArr, objArr2)) {
            z10 = true;
        }
        this.f33796r = objArr;
        if (this.f33798t.getClass() == pointerInputEventHandler.getClass() ? z10 : true) {
            L8();
        }
        this.f33798t = pointerInputEventHandler;
    }

    @Override // androidx.compose.ui.input.pointer.c1
    @qd.l
    public PointerInputEventHandler q1() {
        return this.f33798t;
    }

    @Override // androidx.compose.ui.node.j, androidx.compose.ui.node.f2
    public void r0() {
        L8();
    }

    @Override // androidx.compose.ui.unit.o
    public float s0() {
        return androidx.compose.ui.node.k.z(this).a().s0();
    }

    @Override // androidx.compose.ui.node.f2
    public void s4() {
        s sVar = this.f33804z;
        if (sVar == null) {
            return;
        }
        List<f0> listE = sVar.e();
        int size = listE.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (listE.get(i10).z()) {
                List<f0> listE2 = sVar.e();
                ArrayList arrayList = new ArrayList(listE2.size());
                int size2 = listE2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    f0 f0Var = listE2.get(i11);
                    arrayList.add(new f0(f0Var.u(), f0Var.H(), f0Var.x(), false, f0Var.A(), f0Var.H(), f0Var.x(), f0Var.z(), f0Var.z(), f0Var.G(), 0L, 0.0f, 0L, 7168, (DefaultConstructorMarker) null));
                }
                s sVar2 = new s(arrayList, null);
                this.f33800v = sVar2;
                lc(sVar2, u.Initial);
                lc(sVar2, u.Main);
                lc(sVar2, u.Final);
                this.f33804z = null;
                return;
            }
        }
    }

    @Override // androidx.compose.ui.input.pointer.n0
    public boolean xa() {
        return this.B;
    }

    public /* synthetic */ d1(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj, (i10 & 2) != 0 ? null : obj2, (i10 & 4) != 0 ? null : objArr, pointerInputEventHandler);
    }

    @Deprecated(message = "Exists to maintain compatibility with previous API shape")
    public d1(@qd.m Object obj, @qd.m Object obj2, @qd.m Object[] objArr, @qd.l Function2<? super n0, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this(obj, obj2, objArr, a.f33805a);
        this.f33797s = function2;
    }
}