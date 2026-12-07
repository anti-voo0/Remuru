package androidx.compose.animation.core;

import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimateAsState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0011\u001aY\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aO\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0006\u0010\u0001\u001a\u00020\r2\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aO\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u0001\u001a\u00020\u00102\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aO\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010\u0001\u001a\u00020\u00132\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00130\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0014\u0010\u0012\u001aO\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\n2\u0006\u0010\u0001\u001a\u00020\u00152\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00150\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aO\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\n2\u0006\u0010\u0001\u001a\u00020\u00182\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00180\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001aO\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\n2\u0006\u0010\u0001\u001a\u00020\u001b2\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u001c\u0010\u0012\u001aO\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\n2\u0006\u0010\u0001\u001a\u00020\u001d2\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u001e\u0010\u0012\u001a\u007f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u001f\"\b\b\u0001\u0010!*\u00020 2\u0006\u0010\u0001\u001a\u00028\u00002\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"2\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b$\u0010%\u001aO\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00002\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b&\u0010'\u001aE\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0006\u0010\u0001\u001a\u00020\r2\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b(\u0010)\u001aE\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u0001\u001a\u00020\u00102\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b*\u0010+\u001aE\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010\u0001\u001a\u00020\u00132\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00130\u00022\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b,\u0010+\u001aE\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00150\n2\u0006\u0010\u0001\u001a\u00020\u00152\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00150\u00022\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b-\u0010.\u001aE\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00180\n2\u0006\u0010\u0001\u001a\u00020\u00182\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00180\u00022\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b/\u00100\u001aE\u00101\u001a\b\u0012\u0004\u0012\u00020\u001b0\n2\u0006\u0010\u0001\u001a\u00020\u001b2\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00022\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b1\u0010+\u001aE\u00102\u001a\b\u0012\u0004\u0012\u00020\u001d0\n2\u0006\u0010\u0001\u001a\u00020\u001d2\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00022\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b2\u0010+\u001au\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u001f\"\b\b\u0001\u0010!*\u00020 2\u0006\u0010\u0001\u001a\u00028\u00002\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"2\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00018\u00002\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b3\u00104\"\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u0000058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107\"\u0014\u0010;\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u0010:\"\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\r058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00107\"\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u0010058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00107\"\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u0013058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00107\"\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u0015058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00107\"\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u0018058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00107\"\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001b058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00107\"\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001d058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00107¨\u0006F²\u0006 \u0010D\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u001f8\nX\u008a\u0084\u0002²\u0006\u0018\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u001f8\nX\u008a\u0084\u0002"}, d2 = {"", "targetValue", "Landroidx/compose/animation/core/n;", "animationSpec", "visibilityThreshold", "", "label", "Lkotlin/Function1;", "", "finishedListener", "Landroidx/compose/runtime/d9;", "f", "(FLandroidx/compose/animation/core/n;FLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "Landroidx/compose/ui/unit/i;", "d", "(FLandroidx/compose/animation/core/n;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "Lo0/n;", "s", "(JLandroidx/compose/animation/core/n;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "Lo0/g;", "n", "Lo0/j;", "p", "(Lo0/j;Landroidx/compose/animation/core/n;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "", "h", "(ILandroidx/compose/animation/core/n;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "Landroidx/compose/ui/unit/r;", "k", "Landroidx/compose/ui/unit/v;", "l", "T", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/b4;", "typeConverter", "t", "(Ljava/lang/Object;Landroidx/compose/animation/core/b4;Landroidx/compose/animation/core/n;Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "g", "(FLandroidx/compose/animation/core/n;FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "e", "(FLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "r", "(JLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "o", "q", "(Lo0/j;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "i", "(ILandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "j", "m", "u", "(Ljava/lang/Object;Landroidx/compose/animation/core/b4;Landroidx/compose/animation/core/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "Landroidx/compose/animation/core/s2;", "a", "Landroidx/compose/animation/core/s2;", "defaultAnimation", "b", "F", "DefaultFloatVisibilityThreshold", "c", "dpDefaultSpring", "sizeDefaultSpring", "offsetDefaultSpring", "rectDefaultSpring", "intDefaultSpring", "intOffsetDefaultSpring", "intSizeDefaultSpring", "listener", "animSpec", "animation-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimateAsState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimateAsState.kt\nandroidx/compose/animation/core/AnimateAsStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,612:1\n1047#2,6:613\n1047#2,6:619\n1047#2,6:625\n1047#2,6:631\n1047#2,6:637\n1047#2,6:643\n1047#2,6:649\n1047#2,6:655\n85#3:661\n85#3:662\n*S KotlinDebug\n*F\n+ 1 AnimateAsState.kt\nandroidx/compose/animation/core/AnimateAsStateKt\n*L\n78#1:613,6\n404#1:619,6\n410#1:625,6\n411#1:631,6\n427#1:637,6\n428#1:643,6\n429#1:649,6\n600#1:655,6\n412#1:661\n414#1:662\n*E\n"})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final s2<Float> f6553a = o.r(0.0f, 0.0f, null, 7, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f6554b = 0.01f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final s2<androidx.compose.ui.unit.i> f6555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final s2<o0.n> f6556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final s2<o0.g> f6557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final s2<o0.j> f6558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final s2<Integer> f6559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final s2<androidx.compose.ui.unit.r> f6560h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final s2<androidx.compose.ui.unit.v> f6561i;

    /* JADX INFO: compiled from: AnimateAsState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1", f = "AnimateAsState.kt", i = {0}, l = {430}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f6562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f6564c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.channels.p<T> f6565d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ c<T, V> f6566e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ d9<n<T>> f6567f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ d9<Function1<T, Unit>> f6568g;

        /* JADX INFO: renamed from: androidx.compose.animation.core.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AnimateAsState.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1", f = "AnimateAsState.kt", i = {}, l = {439}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0036a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f6569a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ T f6570b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ c<T, V> f6571c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ d9<n<T>> f6572d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ d9<Function1<T, Unit>> f6573e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0036a(T t10, c<T, V> cVar, d9<? extends n<T>> d9Var, d9<? extends Function1<? super T, Unit>> d9Var2, Continuation<? super C0036a> continuation) {
                super(2, continuation);
                this.f6570b = t10;
                this.f6571c = cVar;
                this.f6572d = d9Var;
                this.f6573e = d9Var2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0036a(this.f6570b, this.f6571c, this.f6572d, this.f6573e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C0036a c0036a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f6569a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    if (Intrinsics.g(this.f6570b, this.f6571c.s())) {
                        return Unit.f107790a;
                    }
                    c<T, V> cVar = this.f6571c;
                    T t10 = this.f6570b;
                    n nVarC = f.c(this.f6572d);
                    this.f6569a = 1;
                    c0036a = this;
                    if (c.i(cVar, t10, nVarC, null, null, c0036a, 12, null) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    c0036a = this;
                }
                Function1 function1B = f.b(c0036a.f6573e);
                if (function1B != null) {
                    function1B.invoke(c0036a.f6571c.v());
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C0036a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(kotlinx.coroutines.channels.p<T> pVar, c<T, V> cVar, d9<? extends n<T>> d9Var, d9<? extends Function1<? super T, Unit>> d9Var2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f6565d = pVar;
            this.f6566e = cVar;
            this.f6567f = d9Var;
            this.f6568g = d9Var2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f6565d, this.f6566e, this.f6567f, this.f6568g, continuation);
            aVar.f6564c = obj;
            return aVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0037 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:12:0x0038). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.channels.r it;
            kotlinx.coroutines.r0 r0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f6563b;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var2 = (kotlinx.coroutines.r0) this.f6564c;
                it = this.f6565d.iterator();
                r0Var = r0Var2;
                this.f6564c = r0Var;
                this.f6562a = it;
                this.f6563b = 1;
                obj = it.c(this);
                if (obj == coroutineSingletons) {
                }
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (kotlinx.coroutines.channels.r) this.f6562a;
                r0Var = (kotlinx.coroutines.r0) this.f6564c;
                ResultKt.n(obj);
                if (((Boolean) obj).booleanValue()) {
                    Object next = it.next();
                    Object objH = kotlinx.coroutines.channels.t.h(this.f6565d.B());
                    kotlinx.coroutines.k.f(r0Var, null, null, new C0036a(objH == null ? next : objH, this.f6566e, this.f6567f, this.f6568g, null), 3, null);
                    this.f6564c = r0Var;
                    this.f6562a = it;
                    this.f6563b = 1;
                    obj = it.c(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.f107790a;
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    static {
        l5.a(androidx.compose.ui.unit.i.f37235b);
        f6555c = o.r(0.0f, 0.0f, androidx.compose.ui.unit.i.d(0.4f), 3, null);
        f6556d = o.r(0.0f, 0.0f, o0.n.c(l5.g(o0.n.f114514b)), 3, null);
        f6557e = o.r(0.0f, 0.0f, o0.g.d(l5.f(o0.g.f114490b)), 3, null);
        f6558f = o.r(0.0f, 0.0f, l5.h(o0.j.f114495e), 3, null);
        IntCompanionObject intCompanionObject = IntCompanionObject.f108310a;
        f6559g = o.r(0.0f, 0.0f, 1, 3, null);
        f6560h = o.r(0.0f, 0.0f, androidx.compose.ui.unit.r.c(l5.d(androidx.compose.ui.unit.r.f37255b)), 3, null);
        f6561i = o.r(0.0f, 0.0f, androidx.compose.ui.unit.v.b(l5.e(androidx.compose.ui.unit.v.f37266b)), 3, null);
    }

    public static Unit a(kotlinx.coroutines.channels.p pVar, Object obj) {
        pVar.n(obj);
        return Unit.f107790a;
    }

    public static final Function1 b(d9 d9Var) {
        return (Function1) d9Var.getValue();
    }

    public static final n c(d9 d9Var) {
        return (n) d9Var.getValue();
    }

    @androidx.compose.runtime.internal.k0(endOffset = 5978, key = -1407150062, startOffset = 5604)
    @qd.l
    @androidx.compose.runtime.q
    public static final d9<androidx.compose.ui.unit.i> d(float f10, @qd.m n<androidx.compose.ui.unit.i> nVar, @qd.m String str, @qd.m Function1<? super androidx.compose.ui.unit.i, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = f6555c;
        }
        n<androidx.compose.ui.unit.i> nVar2 = nVar;
        if ((i11 & 4) != 0) {
            str = "DpAnimation";
        }
        String str2 = str;
        if ((i11 & 8) != 0) {
            function1 = null;
        }
        Function1<? super androidx.compose.ui.unit.i, Unit> function12 = function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1407150062, i10, -1, "androidx.compose.animation.core.animateDpAsState (AnimateAsState.kt:123)");
        }
        int i12 = i10 << 6;
        d9<androidx.compose.ui.unit.i> d9VarT = t(androidx.compose.ui.unit.i.d(f10), v4.L(androidx.compose.ui.unit.i.f37235b), nVar2, null, str2, function12, h0Var, (i10 & 14) | ((i10 << 3) & 896) | (57344 & i12) | (i12 & org.objectweb.asm.w.f117652d), 8);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarT;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @androidx.compose.runtime.internal.k0(endOffset = 21492, key = 704104481, startOffset = 21176)
    @androidx.compose.runtime.q
    public static final /* synthetic */ d9 e(float f10, n nVar, Function1 function1, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = f6555c;
        }
        n nVar2 = nVar;
        if ((i11 & 4) != 0) {
            function1 = null;
        }
        Function1 function12 = function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(704104481, i10, -1, "androidx.compose.animation.core.animateDpAsState (AnimateAsState.kt:474)");
        }
        d9 d9VarT = t(androidx.compose.ui.unit.i.d(f10), v4.L(androidx.compose.ui.unit.i.f37235b), nVar2, null, null, function12, h0Var, (i10 & 14) | ((i10 << 3) & 896) | ((i10 << 9) & org.objectweb.asm.w.f117652d), 24);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarT;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4284, key = 668842840, startOffset = 3261)
    @qd.l
    @androidx.compose.runtime.q
    public static final d9<Float> f(float f10, @qd.m n<Float> nVar, float f11, @qd.m String str, @qd.m Function1<? super Float, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = f6553a;
        }
        if ((i11 & 4) != 0) {
            f11 = 0.01f;
        }
        if ((i11 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        Function1<? super Float, Unit> function12 = (i11 & 16) != 0 ? null : function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(668842840, i10, -1, "androidx.compose.animation.core.animateFloatAsState (AnimateAsState.kt:74)");
        }
        if (nVar == f6553a) {
            h0Var.N(1144115775);
            boolean z10 = (((i10 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.R(f11)) || (i10 & androidx.media3.exoplayer.i5.R0) == 256;
            Object objR0 = h0Var.r0();
            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = o.r(0.0f, 0.0f, Float.valueOf(f11), 3, null);
                h0Var.h0(objR0);
            }
            nVar = (s2) objR0;
            h0Var.J();
        } else {
            h0Var.N(1144225701);
            h0Var.J();
        }
        int i12 = i10 << 3;
        d9<Float> d9VarT = t(Float.valueOf(f10), v4.P(FloatCompanionObject.f108300a), nVar, f11 != 0.01f ? Float.valueOf(f11) : null, str2, function12, h0Var, (i10 & 14) | (57344 & i12) | (i12 & org.objectweb.asm.w.f117652d), 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarT;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @androidx.compose.runtime.internal.k0(endOffset = 21037, key = 1091643291, startOffset = 20673)
    @androidx.compose.runtime.q
    public static final /* synthetic */ d9 g(float f10, n nVar, float f11, Function1 function1, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = f6553a;
        }
        n nVar2 = nVar;
        if ((i11 & 4) != 0) {
            f11 = 0.01f;
        }
        float f12 = f11;
        if ((i11 & 8) != 0) {
            function1 = null;
        }
        Function1 function12 = function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1091643291, i10, -1, "androidx.compose.animation.core.animateFloatAsState (AnimateAsState.kt:458)");
        }
        d9<Float> d9VarF = f(f10, nVar2, f12, null, function12, h0Var, (i10 & androidx.media3.exoplayer.analytics.b.f50371b0) | ((i10 << 3) & 57344), 8);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarF;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 13216, key = 428074472, startOffset = 12834)
    @qd.l
    @androidx.compose.runtime.q
    public static final d9<Integer> h(int i10, @qd.m n<Integer> nVar, @qd.m String str, @qd.m Function1<? super Integer, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        if ((i12 & 2) != 0) {
            nVar = f6559g;
        }
        n<Integer> nVar2 = nVar;
        if ((i12 & 4) != 0) {
            str = "IntAnimation";
        }
        String str2 = str;
        if ((i12 & 8) != 0) {
            function1 = null;
        }
        Function1<? super Integer, Unit> function12 = function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(428074472, i11, -1, "androidx.compose.animation.core.animateIntAsState (AnimateAsState.kt:282)");
        }
        int i13 = i11 << 6;
        d9<Integer> d9VarT = t(Integer.valueOf(i10), v4.Q(IntCompanionObject.f108310a), nVar2, null, str2, function12, h0Var, (i11 & 14) | ((i11 << 3) & 896) | (57344 & i13) | (i13 & org.objectweb.asm.w.f117652d), 8);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarT;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @androidx.compose.runtime.internal.k0(endOffset = 23375, key = -842612981, startOffset = 23052)
    @androidx.compose.runtime.q
    public static final /* synthetic */ d9 i(int i10, n nVar, Function1 function1, androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        if ((i12 & 2) != 0) {
            nVar = f6559g;
        }
        n nVar2 = nVar;
        if ((i12 & 4) != 0) {
            function1 = null;
        }
        Function1 function12 = function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-842612981, i11, -1, "androidx.compose.animation.core.animateIntAsState (AnimateAsState.kt:546)");
        }
        d9 d9VarT = t(Integer.valueOf(i10), v4.Q(IntCompanionObject.f108310a), nVar2, null, null, function12, h0Var, (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & org.objectweb.asm.w.f117652d), 24);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarT;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @androidx.compose.runtime.internal.k0(endOffset = 23879, key = 1010307371, startOffset = 23514)
    @androidx.compose.runtime.q
    public static final /* synthetic */ d9 j(long j10, n nVar, Function1 function1, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = f6560h;
        }
        n nVar2 = nVar;
        if ((i11 & 4) != 0) {
            function1 = null;
        }
        Function1 function12 = function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1010307371, i10, -1, "androidx.compose.animation.core.animateIntOffsetAsState (AnimateAsState.kt:564)");
        }
        d9 d9VarT = t(androidx.compose.ui.unit.r.c(j10), v4.N(androidx.compose.ui.unit.r.f37255b), nVar2, null, null, function12, h0Var, (i10 & 14) | ((i10 << 3) & 896) | ((i10 << 9) & org.objectweb.asm.w.f117652d), 24);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarT;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 15072, key = -696782904, startOffset = 14642)
    @qd.l
    @androidx.compose.runtime.q
    public static final d9<androidx.compose.ui.unit.r> k(long j10, @qd.m n<androidx.compose.ui.unit.r> nVar, @qd.m String str, @qd.m Function1<? super androidx.compose.ui.unit.r, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = f6560h;
        }
        n<androidx.compose.ui.unit.r> nVar2 = nVar;
        if ((i11 & 4) != 0) {
            str = "IntOffsetAnimation";
        }
        String str2 = str;
        if ((i11 & 8) != 0) {
            function1 = null;
        }
        Function1<? super androidx.compose.ui.unit.r, Unit> function12 = function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-696782904, i10, -1, "androidx.compose.animation.core.animateIntOffsetAsState (AnimateAsState.kt:321)");
        }
        int i12 = i10 << 6;
        d9<androidx.compose.ui.unit.r> d9VarT = t(androidx.compose.ui.unit.r.c(j10), v4.N(androidx.compose.ui.unit.r.f37255b), nVar2, null, str2, function12, h0Var, (i10 & 14) | ((i10 << 3) & 896) | (57344 & i12) | (i12 & org.objectweb.asm.w.f117652d), 8);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarT;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 16847, key = 582576328, startOffset = 16433)
    @qd.l
    @androidx.compose.runtime.q
    public static final d9<androidx.compose.ui.unit.v> l(long j10, @qd.m n<androidx.compose.ui.unit.v> nVar, @qd.m String str, @qd.m Function1<? super androidx.compose.ui.unit.v, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = f6561i;
        }
        n<androidx.compose.ui.unit.v> nVar2 = nVar;
        if ((i11 & 4) != 0) {
            str = "IntSizeAnimation";
        }
        String str2 = str;
        if ((i11 & 8) != 0) {
            function1 = null;
        }
        Function1<? super androidx.compose.ui.unit.v, Unit> function12 = function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(582576328, i10, -1, "androidx.compose.animation.core.animateIntSizeAsState (AnimateAsState.kt:359)");
        }
        int i12 = i10 << 6;
        d9<androidx.compose.ui.unit.v> d9VarT = t(androidx.compose.ui.unit.v.b(j10), v4.O(androidx.compose.ui.unit.v.f37266b), nVar2, null, str2, function12, h0Var, (i10 & 14) | ((i10 << 3) & 896) | (57344 & i12) | (i12 & org.objectweb.asm.w.f117652d), 8);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarT;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @androidx.compose.runtime.internal.k0(endOffset = 24369, key = -1749239765, startOffset = 24018)
    @androidx.compose.runtime.q
    public static final /* synthetic */ d9 m(long j10, n nVar, Function1 function1, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = f6561i;
        }
        n nVar2 = nVar;
        if ((i11 & 4) != 0) {
            function1 = null;
        }
        Function1 function12 = function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1749239765, i10, -1, "androidx.compose.animation.core.animateIntSizeAsState (AnimateAsState.kt:582)");
        }
        d9 d9VarT = t(androidx.compose.ui.unit.v.b(j10), v4.O(androidx.compose.ui.unit.v.f37266b), nVar2, null, null, function12, h0Var, (i10 & 14) | ((i10 << 3) & 896) | ((i10 << 9) & org.objectweb.asm.w.f117652d), 24);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarT;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 9643, key = 357896800, startOffset = 9237)
    @qd.l
    @androidx.compose.runtime.q
    public static final d9<o0.g> n(long j10, @qd.m n<o0.g> nVar, @qd.m String str, @qd.m Function1<? super o0.g, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = f6557e;
        }
        n<o0.g> nVar2 = nVar;
        if ((i11 & 4) != 0) {
            str = "OffsetAnimation";
        }
        String str2 = str;
        if ((i11 & 8) != 0) {
            function1 = null;
        }
        Function1<? super o0.g, Unit> function12 = function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(357896800, i10, -1, "androidx.compose.animation.core.animateOffsetAsState (AnimateAsState.kt:203)");
        }
        int i12 = i10 << 6;
        d9<o0.g> d9VarT = t(o0.g.d(j10), v4.R(o0.g.f114490b), nVar2, null, str2, function12, h0Var, (i10 & 14) | ((i10 << 3) & 896) | (57344 & i12) | (i12 & org.objectweb.asm.w.f117652d), 8);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarT;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @androidx.compose.runtime.internal.k0(endOffset = 22444, key = -456513133, startOffset = 22100)
    @androidx.compose.runtime.q
    public static final /* synthetic */ d9 o(long j10, n nVar, Function1 function1, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = f6557e;
        }
        n nVar2 = nVar;
        if ((i11 & 4) != 0) {
            function1 = null;
        }
        Function1 function12 = function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-456513133, i10, -1, "androidx.compose.animation.core.animateOffsetAsState (AnimateAsState.kt:510)");
        }
        d9 d9VarT = t(o0.g.d(j10), v4.R(o0.g.f114490b), nVar2, null, null, function12, h0Var, (i10 & 14) | ((i10 << 3) & 896) | ((i10 << 9) & org.objectweb.asm.w.f117652d), 24);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarT;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 11495, key = 536062978, startOffset = 11105)
    @qd.l
    @androidx.compose.runtime.q
    public static final d9<o0.j> p(@qd.l o0.j jVar, @qd.m n<o0.j> nVar, @qd.m String str, @qd.m Function1<? super o0.j, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = f6558f;
        }
        n<o0.j> nVar2 = nVar;
        if ((i11 & 4) != 0) {
            str = "RectAnimation";
        }
        String str2 = str;
        if ((i11 & 8) != 0) {
            function1 = null;
        }
        Function1<? super o0.j, Unit> function12 = function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(536062978, i10, -1, "androidx.compose.animation.core.animateRectAsState (AnimateAsState.kt:244)");
        }
        int i12 = i10 << 6;
        d9<o0.j> d9VarT = t(jVar, v4.S(o0.j.f114495e), nVar2, null, str2, function12, h0Var, (i10 & 14) | ((i10 << 3) & 896) | (57344 & i12) | (i12 & org.objectweb.asm.w.f117652d), 8);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarT;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @androidx.compose.runtime.internal.k0(endOffset = 22913, key = -782613967, startOffset = 22583)
    @androidx.compose.runtime.q
    public static final /* synthetic */ d9 q(o0.j jVar, n nVar, Function1 function1, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = f6558f;
        }
        n nVar2 = nVar;
        if ((i11 & 4) != 0) {
            function1 = null;
        }
        Function1 function12 = function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-782613967, i10, -1, "androidx.compose.animation.core.animateRectAsState (AnimateAsState.kt:528)");
        }
        d9 d9VarT = t(jVar, v4.S(o0.j.f114495e), nVar2, null, null, function12, h0Var, (i10 & 14) | ((i10 << 3) & 896) | ((i10 << 9) & org.objectweb.asm.w.f117652d), 24);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarT;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @androidx.compose.runtime.internal.k0(endOffset = 21961, key = 875212471, startOffset = 21631)
    @androidx.compose.runtime.q
    public static final /* synthetic */ d9 r(long j10, n nVar, Function1 function1, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = f6556d;
        }
        n nVar2 = nVar;
        if ((i11 & 4) != 0) {
            function1 = null;
        }
        Function1 function12 = function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(875212471, i10, -1, "androidx.compose.animation.core.animateSizeAsState (AnimateAsState.kt:492)");
        }
        d9 d9VarT = t(o0.n.c(j10), v4.T(o0.n.f114514b), nVar2, null, null, function12, h0Var, (i10 & 14) | ((i10 << 3) & 896) | ((i10 << 9) & org.objectweb.asm.w.f117652d), 24);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarT;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7819, key = 1374633148, startOffset = 7429)
    @qd.l
    @androidx.compose.runtime.q
    public static final d9<o0.n> s(long j10, @qd.m n<o0.n> nVar, @qd.m String str, @qd.m Function1<? super o0.n, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = f6556d;
        }
        n<o0.n> nVar2 = nVar;
        if ((i11 & 4) != 0) {
            str = "SizeAnimation";
        }
        String str2 = str;
        if ((i11 & 8) != 0) {
            function1 = null;
        }
        Function1<? super o0.n, Unit> function12 = function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1374633148, i10, -1, "androidx.compose.animation.core.animateSizeAsState (AnimateAsState.kt:164)");
        }
        int i12 = i10 << 6;
        d9<o0.n> d9VarT = t(o0.n.c(j10), v4.T(o0.n.f114514b), nVar2, null, str2, function12, h0Var, (i10 & 14) | ((i10 << 3) & 896) | (57344 & i12) | (i12 & org.objectweb.asm.w.f117652d), 8);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarT;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 20534, key = -1994373980, startOffset = 18628)
    @qd.l
    @androidx.compose.runtime.q
    public static final <T, V extends v> d9<T> t(final T t10, @qd.l b4<T, V> b4Var, @qd.m n<T> nVar, @qd.m T t11, @qd.m String str, @qd.m Function1<? super T, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        n<T> s2Var;
        kotlinx.coroutines.channels.p pVar;
        if ((i11 & 4) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = o.r(0.0f, 0.0f, null, 7, null);
                h0Var.h0(objR0);
            }
            s2Var = (s2) objR0;
        } else {
            s2Var = nVar;
        }
        T t12 = (i11 & 8) != 0 ? null : t11;
        String str2 = (i11 & 16) != 0 ? "ValueAnimation" : str;
        Function1<? super T, Unit> function12 = (i11 & 32) != 0 ? null : function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1994373980, i10, -1, "androidx.compose.animation.core.animateValueAsState (AnimateAsState.kt:407)");
        }
        Object objR02 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR02 == aVar.a()) {
            objR02 = y8.g(null, null, 2, null);
            h0Var.h0(objR02);
        }
        androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR02;
        Object objR03 = h0Var.r0();
        if (objR03 == aVar.a()) {
            objR03 = new c(t10, b4Var, t12, str2);
            h0Var.h0(objR03);
        }
        c cVar = (c) objR03;
        d9 d9VarW = t8.w(function12, h0Var, (i10 >> 15) & 14);
        if (t12 != null && (s2Var instanceof s2)) {
            s2 s2Var2 = (s2) s2Var;
            if (!Intrinsics.g(s2Var2.j(), t12)) {
                s2Var = new s2(s2Var2.h(), s2Var2.i(), t12);
            }
        }
        d9 d9VarW2 = t8.w(s2Var, h0Var, 0);
        Object objR04 = h0Var.r0();
        if (objR04 == aVar.a()) {
            objR04 = kotlinx.coroutines.channels.s.d(-1, null, null, 6, null);
            h0Var.h0(objR04);
        }
        final kotlinx.coroutines.channels.p pVar2 = (kotlinx.coroutines.channels.p) objR04;
        boolean zT0 = ((((i10 & 14) ^ 6) > 4 && h0Var.t0(t10)) || (i10 & 6) == 4) | h0Var.t0(pVar2);
        Object objR05 = h0Var.r0();
        if (zT0 || objR05 == aVar.a()) {
            objR05 = new Function0() { // from class: androidx.compose.animation.core.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return f.a(pVar2, t10);
                }
            };
            h0Var.h0(objR05);
        }
        androidx.compose.runtime.y1.m((Function0) objR05, h0Var, 0);
        boolean zT02 = h0Var.t0(pVar2) | h0Var.t0(cVar) | h0Var.M(d9VarW2) | h0Var.M(d9VarW);
        Object objR06 = h0Var.r0();
        if (zT02 || objR06 == aVar.a()) {
            pVar = pVar2;
            Object aVar2 = new a(pVar, cVar, d9VarW2, d9VarW, null);
            h0Var.h0(aVar2);
            objR06 = aVar2;
        } else {
            pVar = pVar2;
        }
        androidx.compose.runtime.y1.i(pVar, (Function2) objR06, h0Var, 0);
        d9<T> d9VarJ = (d9) e5Var.getValue();
        if (d9VarJ == null) {
            d9VarJ = cVar.j();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarJ;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @androidx.compose.runtime.internal.k0(endOffset = 25049, key = -846382129, startOffset = 24508)
    @androidx.compose.runtime.q
    public static final /* synthetic */ d9 u(Object obj, b4 b4Var, n nVar, Object obj2, Function1 function1, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        androidx.compose.runtime.h0 h0Var2;
        if ((i11 & 4) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = o.r(0.0f, 0.0f, null, 7, null);
                h0Var2 = h0Var;
                h0Var2.h0(objR0);
            } else {
                h0Var2 = h0Var;
            }
            nVar = (s2) objR0;
        } else {
            h0Var2 = h0Var;
        }
        n nVar2 = nVar;
        Object obj3 = (i11 & 8) != 0 ? null : obj2;
        Function1 function12 = (i11 & 16) != 0 ? null : function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-846382129, i10, -1, "androidx.compose.animation.core.animateValueAsState (AnimateAsState.kt:603)");
        }
        int i12 = i10 & 8;
        d9 d9VarT = t(obj, b4Var, nVar2, obj3, "ValueAnimation", function12, h0Var2, (i12 << 9) | i12 | 24576 | (i10 & 14) | (i10 & org.objectweb.asm.w.Y1) | (i10 & 896) | (i10 & 7168) | ((i10 << 3) & org.objectweb.asm.w.f117652d), 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarT;
    }

    private static final <T> Function1<T, Unit> v(d9<? extends Function1<? super T, Unit>> d9Var) {
        return d9Var.getValue();
    }

    private static final <T> n<T> w(d9<? extends n<T>> d9Var) {
        return d9Var.getValue();
    }

    private static final Unit x(kotlinx.coroutines.channels.p pVar, Object obj) {
        pVar.n(obj);
        return Unit.f107790a;
    }
}