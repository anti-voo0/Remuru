package androidx.compose.animation.core;

import androidx.annotation.c1;
import androidx.compose.animation.core.n3;
import androidx.compose.animation.core.n3.a;
import androidx.compose.animation.core.n3.d;
import androidx.compose.animation.core.y3;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.runtime.t8;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Transition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a/\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\u001ac\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0013R\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000\"\b\b\u0002\u0010\u0010*\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a^\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022&\u0010\u001b\u001a\"\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00028\u00010\u0016¢\u0006\u0002\b\u001aH\u0087\b¢\u0006\u0004\b\u001c\u0010\u001d\u001aC\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u001e\u001a\u00028\u00012\u0006\u0010\u0001\u001a\u00028\u00012\u0006\u0010\u001f\u001a\u00020\u0002H\u0001¢\u0006\u0004\b \u0010!\u001a¨\u0001\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010(\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000\"\b\b\u0002\u0010\u0010*\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00112*\b\n\u0010%\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\"\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010#0\u0016¢\u0006\u0002\b\u001a¢\u0006\u0002\b$2\b\b\u0002\u0010\u0003\u001a\u00020\u00022&\u0010'\u001a\"\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(&\u0012\u0004\u0012\u00028\u00010\u0016¢\u0006\u0002\b\u001aH\u0087\b¢\u0006\u0004\b)\u0010*\u001ao\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00010(\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000\"\b\b\u0002\u0010\u0010*\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010+\u001a\u00028\u00012\u0006\u0010,\u001a\u00028\u00012\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00010#2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b.\u0010/\u001ak\u00103\u001a\u000202\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000\"\b\b\u0002\u0010\u0010*\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00042\u001c\u00101\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u000200R\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010+\u001a\u00028\u00012\u0006\u0010,\u001a\u00028\u00012\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00010#H\u0003¢\u0006\u0004\b3\u00104\u001a\u0084\u0001\u00106\u001a\b\u0012\u0004\u0012\u0002050(\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00000\u00042*\b\n\u0010%\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\"\u0012\n\u0012\b\u0012\u0004\u0012\u0002050#0\u0016¢\u0006\u0002\b\u001a¢\u0006\u0002\b$2\b\b\u0002\u0010\u0003\u001a\u00020\u00022&\u0010'\u001a\"\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(&\u0012\u0004\u0012\u0002050\u0016¢\u0006\u0002\b\u001aH\u0087\b¢\u0006\u0004\b6\u00107\u001a\u0084\u0001\u00109\u001a\b\u0012\u0004\u0012\u0002080(\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00000\u00042*\b\n\u0010%\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\"\u0012\n\u0012\b\u0012\u0004\u0012\u0002080#0\u0016¢\u0006\u0002\b\u001a¢\u0006\u0002\b$2\b\b\u0002\u0010\u0003\u001a\u00020\u00022&\u0010'\u001a\"\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(&\u0012\u0004\u0012\u0002080\u0016¢\u0006\u0002\b\u001aH\u0087\b¢\u0006\u0004\b9\u00107\u001a\u0084\u0001\u0010;\u001a\b\u0012\u0004\u0012\u00020:0(\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00000\u00042*\b\n\u0010%\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0#0\u0016¢\u0006\u0002\b\u001a¢\u0006\u0002\b$2\b\b\u0002\u0010\u0003\u001a\u00020\u00022&\u0010'\u001a\"\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020:0\u0016¢\u0006\u0002\b\u001aH\u0087\b¢\u0006\u0004\b;\u00107\u001a\u0084\u0001\u0010=\u001a\b\u0012\u0004\u0012\u00020<0(\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00000\u00042*\b\n\u0010%\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0#0\u0016¢\u0006\u0002\b\u001a¢\u0006\u0002\b$2\b\b\u0002\u0010\u0003\u001a\u00020\u00022&\u0010'\u001a\"\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020<0\u0016¢\u0006\u0002\b\u001aH\u0087\b¢\u0006\u0004\b=\u00107\u001a\u0084\u0001\u0010?\u001a\b\u0012\u0004\u0012\u00020>0(\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00000\u00042*\b\n\u0010%\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0#0\u0016¢\u0006\u0002\b\u001a¢\u0006\u0002\b$2\b\b\u0002\u0010\u0003\u001a\u00020\u00022&\u0010'\u001a\"\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020>0\u0016¢\u0006\u0002\b\u001aH\u0087\b¢\u0006\u0004\b?\u00107\u001a\u0084\u0001\u0010A\u001a\b\u0012\u0004\u0012\u00020@0(\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00000\u00042*\b\n\u0010%\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0#0\u0016¢\u0006\u0002\b\u001a¢\u0006\u0002\b$2\b\b\u0002\u0010\u0003\u001a\u00020\u00022&\u0010'\u001a\"\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020@0\u0016¢\u0006\u0002\b\u001aH\u0087\b¢\u0006\u0004\bA\u00107\u001a\u0084\u0001\u0010C\u001a\b\u0012\u0004\u0012\u00020B0(\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00000\u00042*\b\n\u0010%\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0#0\u0016¢\u0006\u0002\b\u001a¢\u0006\u0002\b$2\b\b\u0002\u0010\u0003\u001a\u00020\u00022&\u0010'\u001a\"\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020B0\u0016¢\u0006\u0002\b\u001aH\u0087\b¢\u0006\u0004\bC\u00107\u001a\u0084\u0001\u0010E\u001a\b\u0012\u0004\u0012\u00020D0(\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00000\u00042*\b\n\u0010%\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0#0\u0016¢\u0006\u0002\b\u001a¢\u0006\u0002\b$2\b\b\u0002\u0010\u0003\u001a\u00020\u00022&\u0010'\u001a\"\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020D0\u0016¢\u0006\u0002\b\u001aH\u0087\b¢\u0006\u0004\bE\u00107\"\u0014\u0010G\u001a\u00020@8\u0000X\u0080T¢\u0006\u0006\n\u0004\bF\u0010\u0005\"$\u0010K\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030H\u0012\u0004\u0012\u0002020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J\"\u0014\u0010N\u001a\u0002058\u0002X\u0082T¢\u0006\u0006\n\u0004\bL\u0010M\"\u0014\u0010P\u001a\u0002058\u0002X\u0082T¢\u0006\u0006\n\u0004\bO\u0010M\"\u0014\u0010R\u001a\u0002058\u0002X\u0082T¢\u0006\u0006\n\u0004\bQ\u0010M\"\u0014\u0010T\u001a\u0002058\u0002X\u0082T¢\u0006\u0006\n\u0004\bS\u0010M\"\u0014\u0010V\u001a\u0002058\u0002X\u0082T¢\u0006\u0006\n\u0004\bU\u0010M¨\u0006W"}, d2 = {"T", "targetState", "", "label", "Landroidx/compose/animation/core/n3;", "I", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3;", "Landroidx/compose/animation/core/z3;", "transitionState", "D", "(Landroidx/compose/animation/core/z3;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3;", "Landroidx/compose/animation/core/y1;", "H", "(Landroidx/compose/animation/core/y1;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3;", "S", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/b4;", "typeConverter", "Landroidx/compose/animation/core/n3$a;", "z", "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/b4;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3$a;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "parentState", "Landroidx/compose/runtime/q;", "transformToChildState", "w", "(Landroidx/compose/animation/core/n3;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3;", "initialState", "childLabel", "x", "(Landroidx/compose/animation/core/n3;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/n3;", "Landroidx/compose/animation/core/n3$b;", "Landroidx/compose/animation/core/z0;", "Lkotlin/ExtensionFunctionType;", "transitionSpec", "state", "targetValueByState", "Landroidx/compose/runtime/d9;", "v", "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/b4;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "initialValue", "targetValue", "animationSpec", "B", "(Landroidx/compose/animation/core/n3;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/b4;Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "Landroidx/compose/animation/core/n3$d;", "transitionAnimation", "", "k", "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$d;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/z0;Landroidx/compose/runtime/h0;I)V", "", "o", "(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "Landroidx/compose/ui/unit/i;", "n", "Lo0/g;", "s", "Lo0/n;", "u", "Landroidx/compose/ui/unit/r;", "q", "", "p", "Landroidx/compose/ui/unit/v;", "r", "Lo0/j;", "t", "a", "AnimationDebugDurationScale", "Landroidx/compose/animation/core/l2;", "b", "Lkotlin/jvm/functions/Function1;", "SeekableTransitionStateTotalDurationChanged", "c", "F", "NoReset", "d", "ResetNoSnap", "e", "ResetAnimationSnap", "f", "ResetAnimationSnapCurrent", "g", "ResetAnimationSnapTarget", "animation-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,2188:1\n1859#1,7:2320\n1866#1,3:2340\n1861#1,19:2343\n1859#1,7:2362\n1866#1,3:2382\n1861#1,19:2385\n1859#1,7:2404\n1866#1,3:2424\n1861#1,19:2427\n1859#1,7:2446\n1866#1,3:2466\n1861#1,19:2469\n1859#1,7:2488\n1866#1,3:2508\n1861#1,19:2511\n1859#1,7:2530\n1866#1,3:2550\n1861#1,19:2553\n1859#1,7:2572\n1866#1,3:2592\n1861#1,19:2595\n1859#1,7:2614\n1866#1,3:2634\n1861#1,19:2637\n1047#2,6:2189\n1047#2,6:2195\n1047#2,3:2201\n1050#2,3:2211\n1047#2,3:2221\n1050#2,3:2225\n1047#2,6:2228\n1047#2,6:2234\n1047#2,6:2240\n1047#2,6:2246\n1047#2,6:2252\n1047#2,6:2258\n1047#2,6:2264\n1047#2,6:2270\n1047#2,3:2276\n1050#2,3:2286\n1047#2,6:2289\n1047#2,6:2295\n1047#2,3:2301\n1050#2,3:2311\n1047#2,6:2314\n1047#2,3:2327\n1050#2,3:2337\n1047#2,3:2369\n1050#2,3:2379\n1047#2,3:2411\n1050#2,3:2421\n1047#2,3:2453\n1050#2,3:2463\n1047#2,3:2495\n1050#2,3:2505\n1047#2,3:2537\n1050#2,3:2547\n1047#2,3:2579\n1050#2,3:2589\n1047#2,3:2621\n1050#2,3:2631\n614#3,7:2204\n614#3,7:2279\n614#3,7:2304\n614#3,7:2330\n614#3,7:2372\n614#3,7:2414\n614#3,7:2456\n614#3,7:2498\n614#3,7:2540\n614#3,7:2582\n614#3,7:2624\n615#4:2214\n612#4,6:2215\n613#5:2224\n68#6,5:2656\n68#6,5:2661\n68#6,5:2666\n68#6,5:2671\n68#6,5:2676\n68#6,5:2681\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1972#1:2320,7\n1972#1:2340,3\n1972#1:2343,19\n2002#1:2362,7\n2002#1:2382,3\n2002#1:2385,19\n2032#1:2404,7\n2032#1:2424,3\n2032#1:2427,19\n2062#1:2446,7\n2062#1:2466,3\n2062#1:2469,19\n2096#1:2488,7\n2096#1:2508,3\n2096#1:2511,19\n2126#1:2530,7\n2126#1:2550,3\n2126#1:2553,19\n2157#1:2572,7\n2157#1:2592,3\n2157#1:2595,19\n2187#1:2614,7\n2187#1:2634,3\n2187#1:2637,19\n89#1:2189,6\n91#1:2195,6\n814#1:2201,3\n814#1:2211,3\n822#1:2221,3\n822#1:2225,3\n823#1:2228,6\n835#1:2234,6\n846#1:2240,6\n1760#1:2246,6\n1761#1:2252,6\n1789#1:2258,6\n1803#1:2264,6\n1807#1:2270,6\n1865#1:2276,3\n1865#1:2286,3\n1876#1:2289,6\n1877#1:2295,6\n1892#1:2301,3\n1892#1:2311,3\n1912#1:2314,6\n1972#1:2327,3\n1972#1:2337,3\n2002#1:2369,3\n2002#1:2379,3\n2032#1:2411,3\n2032#1:2421,3\n2062#1:2453,3\n2062#1:2463,3\n2096#1:2495,3\n2096#1:2505,3\n2126#1:2537,3\n2126#1:2547,3\n2157#1:2579,3\n2157#1:2589,3\n2187#1:2621,3\n2187#1:2631,3\n819#1:2204,7\n1865#1:2279,7\n1897#1:2304,7\n1972#1:2330,7\n2002#1:2372,7\n2032#1:2414,7\n2062#1:2456,7\n2096#1:2498,7\n2126#1:2540,7\n2157#1:2582,7\n2187#1:2624,7\n822#1:2214\n822#1:2215,6\n822#1:2224\n92#1:2656,5\n833#1:2661,5\n847#1:2666,5\n1761#1:2671,5\n1809#1:2676,5\n1914#1:2681,5\n*E\n"})
public final class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f7026a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final Function1<l2<?>, Unit> f7027b = new u3();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f7028c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f7029d = -2.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f7030e = -3.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f7031f = -4.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f7032g = -5.0f;

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateDp$1\n*L\n1#1,2188:1\n*E\n"})
    public static final class a<S> implements Function3<n3.b<S>, androidx.compose.runtime.h0, Integer, s2<androidx.compose.ui.unit.i>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f7033a = new a();

        @androidx.compose.runtime.internal.k0(endOffset = 85855, key = -1953972046, startOffset = 85787)
        @androidx.compose.runtime.q
        public final s2<androidx.compose.ui.unit.i> d(n3.b<S> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(-1953972046);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1953972046, i10, -1, "androidx.compose.animation.core.animateDp.<anonymous> (Transition.kt:1997)");
            }
            l5.a(androidx.compose.ui.unit.i.f37235b);
            s2<androidx.compose.ui.unit.i> s2VarR = androidx.compose.animation.core.o.r(0.0f, 0.0f, androidx.compose.ui.unit.i.d(0.4f), 3, null);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return s2VarR;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ s2<androidx.compose.ui.unit.i> r(Object obj, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d((n3.b) obj, h0Var, num.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateFloat$1\n*L\n1#1,2188:1\n*E\n"})
    public static final class b<S> implements Function3<n3.b<S>, androidx.compose.runtime.h0, Integer, s2<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f7034a = new b();

        @androidx.compose.runtime.internal.k0(endOffset = 84128, key = -985243360, startOffset = 84104)
        @androidx.compose.runtime.q
        public final s2<Float> d(n3.b<S> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(-985243360);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-985243360, i10, -1, "androidx.compose.animation.core.animateFloat.<anonymous> (Transition.kt:1967)");
            }
            s2<Float> s2VarR = androidx.compose.animation.core.o.r(0.0f, 0.0f, null, 7, null);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return s2VarR;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ s2<Float> r(Object obj, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d((n3.b) obj, h0Var, num.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateInt$1\n*L\n1#1,2188:1\n*E\n"})
    public static final class c<S> implements Function3<n3.b<S>, androidx.compose.runtime.h0, Integer, s2<Integer>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f7035a = new c();

        @androidx.compose.runtime.internal.k0(endOffset = 92824, key = 2109424115, startOffset = 92777)
        @androidx.compose.runtime.q
        public final s2<Integer> d(n3.b<S> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(2109424115);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2109424115, i10, -1, "androidx.compose.animation.core.animateInt.<anonymous> (Transition.kt:2121)");
            }
            s2<Integer> s2VarR = androidx.compose.animation.core.o.r(0.0f, 0.0f, 1, 3, null);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return s2VarR;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ s2<Integer> r(Object obj, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d((n3.b) obj, h0Var, num.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateIntOffset$1\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,2188:1\n32#2:2189\n80#3:2190\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateIntOffset$1\n*L\n2091#1:2189\n2091#1:2190\n*E\n"})
    public static final class d<S> implements Function3<n3.b<S>, androidx.compose.runtime.h0, Integer, s2<androidx.compose.ui.unit.r>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f7036a = new d();

        @androidx.compose.runtime.internal.k0(endOffset = 91095, key = -428458074, startOffset = 91026)
        @androidx.compose.runtime.q
        public final s2<androidx.compose.ui.unit.r> d(n3.b<S> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(-428458074);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-428458074, i10, -1, "androidx.compose.animation.core.animateIntOffset.<anonymous> (Transition.kt:2090)");
            }
            long j10 = 1;
            s2<androidx.compose.ui.unit.r> s2VarR = androidx.compose.animation.core.o.r(0.0f, 0.0f, androidx.compose.ui.unit.r.c((j10 & 4294967295L) | (j10 << 32)), 3, null);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return s2VarR;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ s2<androidx.compose.ui.unit.r> r(Object obj, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d((n3.b) obj, h0Var, num.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateIntSize$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,2188:1\n30#2:2189\n80#3:2190\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateIntSize$1\n*L\n2153#1:2189\n2153#1:2190\n*E\n"})
    public static final class e<S> implements Function3<n3.b<S>, androidx.compose.runtime.h0, Integer, s2<androidx.compose.ui.unit.v>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f7037a = new e();

        @androidx.compose.runtime.internal.k0(endOffset = 94565, key = 811932052, startOffset = 94498)
        @androidx.compose.runtime.q
        public final s2<androidx.compose.ui.unit.v> d(n3.b<S> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(811932052);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(811932052, i10, -1, "androidx.compose.animation.core.animateIntSize.<anonymous> (Transition.kt:2152)");
            }
            long j10 = 1;
            s2<androidx.compose.ui.unit.v> s2VarR = androidx.compose.animation.core.o.r(0.0f, 0.0f, androidx.compose.ui.unit.v.b((j10 & 4294967295L) | (j10 << 32)), 3, null);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return s2VarR;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ s2<androidx.compose.ui.unit.v> r(Object obj, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d((n3.b) obj, h0Var, num.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateOffset$1\n*L\n1#1,2188:1\n*E\n"})
    public static final class f<S> implements Function3<n3.b<S>, androidx.compose.runtime.h0, Integer, s2<o0.g>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f7038a = new f();

        @androidx.compose.runtime.internal.k0(endOffset = 87587, key = -1662821959, startOffset = 87515)
        @androidx.compose.runtime.q
        public final s2<o0.g> d(n3.b<S> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(-1662821959);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1662821959, i10, -1, "androidx.compose.animation.core.animateOffset.<anonymous> (Transition.kt:2027)");
            }
            s2<o0.g> s2VarR = androidx.compose.animation.core.o.r(0.0f, 0.0f, o0.g.d(l5.f(o0.g.f114490b)), 3, null);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return s2VarR;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ s2<o0.g> r(Object obj, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d((n3.b) obj, h0Var, num.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateRect$1\n*L\n1#1,2188:1\n*E\n"})
    public static final class g<S> implements Function3<n3.b<S>, androidx.compose.runtime.h0, Integer, s2<o0.j>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f7039a = new g();

        @androidx.compose.runtime.internal.k0(endOffset = 96308, key = 946173386, startOffset = 96238)
        @androidx.compose.runtime.q
        public final s2<o0.j> d(n3.b<S> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(946173386);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(946173386, i10, -1, "androidx.compose.animation.core.animateRect.<anonymous> (Transition.kt:2182)");
            }
            s2<o0.j> s2VarR = androidx.compose.animation.core.o.r(0.0f, 0.0f, l5.h(o0.j.f114495e), 3, null);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return s2VarR;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ s2<o0.j> r(Object obj, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d((n3.b) obj, h0Var, num.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateSize$1\n*L\n1#1,2188:1\n*E\n"})
    public static final class h<S> implements Function3<n3.b<S>, androidx.compose.runtime.h0, Integer, s2<o0.n>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f7040a = new h();

        @androidx.compose.runtime.internal.k0(endOffset = 89326, key = 493329511, startOffset = 89256)
        @androidx.compose.runtime.q
        public final s2<o0.n> d(n3.b<S> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(493329511);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(493329511, i10, -1, "androidx.compose.animation.core.animateSize.<anonymous> (Transition.kt:2057)");
            }
            s2<o0.n> s2VarR = androidx.compose.animation.core.o.r(0.0f, 0.0f, o0.n.c(l5.g(o0.n.f114514b)), 3, null);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return s2VarR;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ s2<o0.n> r(Object obj, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d((n3.b) obj, h0Var, num.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S, T] */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateValue$1\n*L\n1#1,2188:1\n*E\n"})
    public static final class i<S, T> implements Function3<n3.b<S>, androidx.compose.runtime.h0, Integer, s2<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f7041a = new i();

        @androidx.compose.runtime.internal.k0(endOffset = 78806, key = -2137771706, startOffset = 78782)
        @androidx.compose.runtime.q
        public final s2<T> d(n3.b<S> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(-2137771706);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2137771706, i10, -1, "androidx.compose.animation.core.animateValue.<anonymous> (Transition.kt:1854)");
            }
            s2<T> s2VarR = androidx.compose.animation.core.o.r(0.0f, 0.0f, null, 7, null);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return s2VarR;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(Object obj, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d((n3.b) obj, h0Var, num.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateValue$animationSpec$1$1\n*L\n1#1,2188:1\n*E\n"})
    public static final class j<S> implements Function0<n3.b<S>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3<S> f7042a;

        public j(n3<S> n3Var) {
            this.f7042a = n3Var;
        }

        public final n3.b<S> d() {
            return this.f7042a.w();
        }

        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            return this.f7042a.w();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateValue$targetValue$1$1\n*L\n1#1,2188:1\n*E\n"})
    public static final class k<S> implements Function0<S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3<S> f7043a;

        public k(n3<S> n3Var) {
            this.f7043a = n3Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final S invoke() {
            return this.f7043a.y();
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1#1,629:1\n1809#2:630\n*E\n"})
    public static final class l implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3 f7044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n3 f7045b;

        public l(n3 n3Var, n3 n3Var2) {
            this.f7044a = n3Var;
            this.f7045b = n3Var2;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f7044a.N(this.f7045b);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1#1,629:1\n1761#2:630\n*E\n"})
    public static final class m implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3 f7046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n3.a f7047b;

        public m(n3 n3Var, n3.a aVar) {
            this.f7046a = n3Var;
            this.f7047b = aVar;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f7046a.L(this.f7047b);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1#1,629:1\n1914#2:630\n*E\n"})
    public static final class n implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3 f7048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n3.d f7049b;

        public n(n3 n3Var, n3.d dVar) {
            this.f7048a = n3Var;
            this.f7049b = dVar;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f7048a.M(this.f7049b);
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.animation.core.TransitionKt$rememberTransition$1$1$snapshotStateObserver$1$1", f = "Transition.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class o extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f7051b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(Function0<Unit> function0, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f7051b = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new o(this.f7051b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f7050a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f7051b.invoke();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((o) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.animation.core.TransitionKt$rememberTransition$2$1", f = "Transition.kt", i = {0}, l = {2194}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$rememberTransition$2$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,2188:1\n116#2,11:2189\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$rememberTransition$2$1\n*L\n837#1:2189,11\n*E\n"})
    static final class p extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f7053b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7054c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z3<T> f7055d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(z3<T> z3Var, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f7055d = z3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new p(this.f7055d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.sync.a aVarK;
            z3 z3Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f7054c;
            if (i10 == 0) {
                ResultKt.n(obj);
                ((l2) this.f7055d).P();
                aVarK = ((l2) this.f7055d).K();
                z3 z3Var2 = this.f7055d;
                this.f7052a = aVarK;
                this.f7053b = z3Var2;
                this.f7054c = 1;
                if (aVarK.h(null, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                z3Var = z3Var2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z3Var = (z3) this.f7053b;
                aVarK = (kotlinx.coroutines.sync.a) this.f7052a;
                ResultKt.n(obj);
            }
            try {
                ((l2) z3Var).X(((l2) z3Var).b());
                kotlinx.coroutines.n nVarJ = ((l2) z3Var).J();
                if (nVarJ != null) {
                    Result.Companion companion = Result.f107742b;
                    nVarJ.resumeWith(((l2) z3Var).b());
                }
                ((l2) z3Var).Y(null);
                Unit unit = Unit.f107790a;
                aVarK.i(null);
                return unit;
            } catch (Throwable th) {
                aVarK.i(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((p) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1#1,629:1\n833#2:630\n*E\n"})
    public static final class q implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z3 f7056a;

        public q(z3 z3Var) {
            this.f7056a = z3Var;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            ((l2) this.f7056a).a0(null);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1#1,629:1\n850#2,2:630\n*E\n"})
    public static final class r implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3 f7057a;

        public r(n3 n3Var) {
            this.f7057a = n3Var;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f7057a.G();
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1#1,629:1\n95#2,2:630\n*E\n"})
    public static final class s implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3 f7058a;

        public s(n3 n3Var) {
            this.f7058a = n3Var;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f7058a.G();
        }
    }

    private static final androidx.compose.runtime.r1 A(n3 n3Var, n3.a aVar, androidx.compose.runtime.s1 s1Var) {
        return new m(n3Var, aVar);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 81575, key = -304821198, startOffset = 80046)
    @qd.l
    @androidx.compose.runtime.q
    @PublishedApi
    public static final <S, T, V extends v> d9<T> B(@qd.l final n3<S> n3Var, T t10, T t11, @qd.l z0<T> z0Var, @qd.l b4<T, V> b4Var, @qd.l String str, @qd.m androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
        androidx.compose.runtime.snapshots.m mVar;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-304821198, i10, -1, "androidx.compose.animation.core.createTransitionAnimation (Transition.kt:1889)");
        }
        int i11 = i10 & 14;
        int i12 = i11 ^ 6;
        boolean z10 = (i12 > 4 && h0Var.M(n3Var)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
            androidx.compose.runtime.snapshots.m mVarG = aVar.g();
            Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
            androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
            try {
                mVar = mVarM;
                try {
                    Object dVar = n3Var.new d(t10, androidx.compose.animation.core.q.i(b4Var, t11), b4Var, str);
                    aVar.z(mVarG, mVar, function1L);
                    h0Var.h0(dVar);
                    objR0 = dVar;
                } catch (Throwable th) {
                    th = th;
                    aVar.z(mVarG, mVar, function1L);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                mVar = mVarM;
            }
        }
        final n3.d dVar2 = (n3.d) objR0;
        int i13 = (i10 >> 3) & 8;
        int i14 = i10 << 3;
        k(n3Var, dVar2, t10, t11, z0Var, h0Var, (i13 << 9) | (i13 << 6) | i11 | (i14 & 896) | (i14 & 7168) | (57344 & i14));
        boolean zM = h0Var.M(dVar2) | ((i12 > 4 && h0Var.M(n3Var)) || (i10 & 6) == 4);
        Object objR02 = h0Var.r0();
        if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new Function1() { // from class: androidx.compose.animation.core.v3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return y3.C(n3Var, dVar2, (androidx.compose.runtime.s1) obj);
                }
            };
            h0Var.h0(objR02);
        }
        androidx.compose.runtime.y1.d(dVar2, (Function1) objR02, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return dVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.r1 C(n3 n3Var, n3.d dVar, androidx.compose.runtime.s1 s1Var) {
        n3Var.f(dVar);
        return new n(n3Var, dVar);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 36725, key = 1643203617, startOffset = 34719)
    @qd.l
    @androidx.compose.runtime.q
    public static final <T> n3<T> D(@qd.l final z3<T> z3Var, @qd.m String str, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1643203617, i10, -1, "androidx.compose.animation.core.rememberTransition (Transition.kt:811)");
        }
        int i12 = (i10 & 14) ^ 6;
        boolean z10 = true;
        boolean z11 = (i12 > 4 && h0Var.M(z3Var)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
            androidx.compose.runtime.snapshots.m mVarG = aVar.g();
            Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
            androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
            try {
                Object n3Var = new n3(z3Var, null, str);
                aVar.z(mVarG, mVarM, function1L);
                h0Var.h0(n3Var);
                objR0 = n3Var;
            } catch (Throwable th) {
                aVar.z(mVarG, mVarM, function1L);
                throw th;
            }
        }
        final n3<T> n3Var2 = (n3) objR0;
        if (z3Var instanceof l2) {
            h0Var.N(-1357590553);
            Object objR02 = h0Var.r0();
            h0.a aVar2 = androidx.compose.runtime.h0.f30440a;
            if (objR02 == aVar2.a()) {
                objR02 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0Var);
                h0Var.h0(objR02);
            }
            final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR02;
            boolean zT0 = h0Var.t0(r0Var) | ((i12 > 4 && h0Var.M(z3Var)) || (i10 & 6) == 4);
            Object objR03 = h0Var.r0();
            if (zT0 || objR03 == aVar2.a()) {
                objR03 = new Function1() { // from class: androidx.compose.animation.core.p3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return y3.E(z3Var, r0Var, (androidx.compose.runtime.s1) obj);
                    }
                };
                h0Var.h0(objR03);
            }
            androidx.compose.runtime.y1.d(r0Var, (Function1) objR03, h0Var, 0);
            l2 l2Var = (l2) z3Var;
            Object objA = l2Var.a();
            Object objB = l2Var.b();
            if ((i12 <= 4 || !h0Var.M(z3Var)) && (i10 & 6) != 4) {
                z10 = false;
            }
            Object objR04 = h0Var.r0();
            if (z10 || objR04 == aVar2.a()) {
                objR04 = new p(z3Var, null);
                h0Var.h0(objR04);
            }
            androidx.compose.runtime.y1.h(objA, objB, (Function2) objR04, h0Var, 0);
            h0Var.J();
        } else {
            h0Var.N(-1356604288);
            n3Var2.h(z3Var.b(), h0Var, 0);
            h0Var.J();
        }
        boolean zM = h0Var.M(n3Var2);
        Object objR05 = h0Var.r0();
        if (zM || objR05 == androidx.compose.runtime.h0.f30440a.a()) {
            objR05 = new Function1() { // from class: androidx.compose.animation.core.q3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new y3.r(n3Var2);
                }
            };
            h0Var.h0(objR05);
        }
        androidx.compose.runtime.y1.d(n3Var2, (Function1) objR05, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return n3Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.r1 E(z3 z3Var, final kotlinx.coroutines.r0 r0Var, androidx.compose.runtime.s1 s1Var) {
        final Thread threadCurrentThread = Thread.currentThread();
        ((l2) z3Var).a0(new androidx.compose.runtime.snapshots.q0(new Function1() { // from class: androidx.compose.animation.core.t3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y3.F(threadCurrentThread, r0Var, (Function0) obj);
            }
        }));
        return new q(z3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(Object obj, kotlinx.coroutines.r0 r0Var, Function0 function0) {
        if (obj == Thread.currentThread()) {
            function0.invoke();
        } else {
            kotlinx.coroutines.k.f(r0Var, null, null, new o(function0, null), 3, null);
        }
        return Unit.f107790a;
    }

    private static final androidx.compose.runtime.r1 G(n3 n3Var, androidx.compose.runtime.s1 s1Var) {
        return new r(n3Var);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 38204, key = 882913843, startOffset = 37987)
    @qd.l
    @Deprecated(message = "Use rememberTransition() instead", replaceWith = @ReplaceWith(expression = "rememberTransition(transitionState, label)", imports = {}))
    @androidx.compose.runtime.q
    public static final <T> n3<T> H(@qd.l y1<T> y1Var, @qd.m String str, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(882913843, i10, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:883)");
        }
        n3<T> n3VarD = D(y1Var, str, h0Var, i10 & 126, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return n3VarD;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4227, key = 2029166765, startOffset = 3788)
    @qd.l
    @androidx.compose.runtime.q
    public static final <T> n3<T> I(T t10, @qd.m String str, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(2029166765, i10, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:87)");
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = new n3(t10, str);
            h0Var.h0(objR0);
        }
        final n3<T> n3Var = (n3) objR0;
        n3Var.h(t10, h0Var, (i10 & 8) | 48 | (i10 & 14));
        Object objR02 = h0Var.r0();
        if (objR02 == aVar.a()) {
            objR02 = new Function1() { // from class: androidx.compose.animation.core.w3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new y3.s(n3Var);
                }
            };
            h0Var.h0(objR02);
        }
        androidx.compose.runtime.y1.d(n3Var, (Function1) objR02, h0Var, 54);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return n3Var;
    }

    private static final androidx.compose.runtime.r1 J(n3 n3Var, androidx.compose.runtime.s1 s1Var) {
        return new s(n3Var);
    }

    public static Unit d(l2 l2Var) {
        l2Var.Q();
        return Unit.f107790a;
    }

    public static androidx.compose.runtime.r1 e(n3 n3Var, androidx.compose.runtime.s1 s1Var) {
        return new r(n3Var);
    }

    public static androidx.compose.runtime.r1 g(n3 n3Var, androidx.compose.runtime.s1 s1Var) {
        return new s(n3Var);
    }

    public static androidx.compose.runtime.r1 i(n3 n3Var, n3.a aVar, androidx.compose.runtime.s1 s1Var) {
        return new m(n3Var, aVar);
    }

    private static final Unit j(l2 l2Var) {
        l2Var.Q();
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 82374, key = 867041821, startOffset = 81844)
    @androidx.compose.runtime.q
    private static final <S, T, V extends v> void k(final n3<S> n3Var, final n3<S>.d<T, V> dVar, final T t10, final T t11, final z0<T> z0Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(867041821);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(n3Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(dVar) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= (i10 & 512) == 0 ? h0VarA0.M(t10) : h0VarA0.t0(t10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? h0VarA0.M(t11) : h0VarA0.t0(t11) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= (32768 & i10) == 0 ? h0VarA0.M(z0Var) : h0VarA0.t0(z0Var) ? 16384 : 8192;
        }
        if (h0VarA0.r((i11 & 9363) != 9362, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(867041821, i11, -1, "androidx.compose.animation.core.UpdateInitialAndTargetValues (Transition.kt:1927)");
            }
            if (n3Var.E()) {
                dVar.u0(t10, t11, z0Var);
            } else {
                dVar.w0(t11, z0Var);
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.animation.core.x3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return y3.l(n3Var, dVar, t10, t11, z0Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(n3 n3Var, n3.d dVar, Object obj, Object obj2, z0 z0Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        k(n3Var, dVar, obj, obj2, z0Var, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 86036, key = -89793049, startOffset = 85659)
    @androidx.compose.runtime.r(scheme = "[0[0][0]]")
    @qd.l
    @androidx.compose.runtime.q
    public static final <S> d9<androidx.compose.ui.unit.i> n(@qd.l n3<S> n3Var, @qd.m Function3<? super n3.b<S>, ? super androidx.compose.runtime.h0, ? super Integer, ? extends z0<androidx.compose.ui.unit.i>> function3, @qd.m String str, @qd.l Function3<? super S, ? super androidx.compose.runtime.h0, ? super Integer, androidx.compose.ui.unit.i> function32, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        Object objP;
        if ((i11 & 1) != 0) {
            function3 = a.f7033a;
        }
        if ((i11 & 2) != 0) {
            str = "DpAnimation";
        }
        String str2 = str;
        b4<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> b4VarL = v4.L(androidx.compose.ui.unit.i.f37235b);
        int i12 = i10 & 14;
        int i13 = i10 << 3;
        int i14 = i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344);
        boolean z10 = true;
        if (n3Var.E()) {
            h0Var.N(1666827533);
            h0Var.J();
            objP = n3Var.p();
        } else {
            h0Var.N(1666573488);
            boolean z11 = (((i14 & 14) ^ 6) > 4 && h0Var.M(n3Var)) || (i14 & 6) == 4;
            objP = h0Var.r0();
            if (z11 || objP == androidx.compose.runtime.h0.f30440a.a()) {
                m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
                androidx.compose.runtime.snapshots.m mVarG = aVar.g();
                Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
                androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
                try {
                    S sP = n3Var.p();
                    aVar.z(mVarG, mVarM, function1L);
                    h0Var.h0(sP);
                    objP = sP;
                } catch (Throwable th) {
                    aVar.z(mVarG, mVarM, function1L);
                    throw th;
                }
            }
            h0Var.J();
        }
        int i15 = (i14 >> 9) & org.objectweb.asm.w.Y1;
        androidx.compose.ui.unit.i iVarR = function32.r(objP, h0Var, Integer.valueOf(i15));
        int i16 = i14 & 14;
        int i17 = i16 ^ 6;
        boolean z12 = (i17 > 4 && h0Var.M(n3Var)) || (i14 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = t8.e(new k(n3Var));
            h0Var.h0(objR0);
        }
        androidx.compose.ui.unit.i iVarR2 = function32.r((Object) ((d9) objR0).getValue(), h0Var, Integer.valueOf(i15));
        if ((i17 <= 4 || !h0Var.M(n3Var)) && (i14 & 6) != 4) {
            z10 = false;
        }
        Object objR02 = h0Var.r0();
        if (z10 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = t8.e(new j(n3Var));
            h0Var.h0(objR02);
        }
        return B(n3Var, iVarR, iVarR2, function3.r((Object) ((d9) objR02).getValue(), h0Var, Integer.valueOf((i14 >> 3) & org.objectweb.asm.w.Y1)), b4VarL, str2, h0Var, i16 | ((i14 << 6) & org.objectweb.asm.w.f117652d));
    }

    @androidx.compose.runtime.internal.k0(endOffset = 84321, key = 844118987, startOffset = 83970)
    @androidx.compose.runtime.r(scheme = "[0[0][0]]")
    @qd.l
    @androidx.compose.runtime.q
    public static final <S> d9<Float> o(@qd.l n3<S> n3Var, @qd.m Function3<? super n3.b<S>, ? super androidx.compose.runtime.h0, ? super Integer, ? extends z0<Float>> function3, @qd.m String str, @qd.l Function3<? super S, ? super androidx.compose.runtime.h0, ? super Integer, Float> function32, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        Object objP;
        if ((i11 & 1) != 0) {
            function3 = b.f7034a;
        }
        if ((i11 & 2) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        b4<Float, androidx.compose.animation.core.r> b4VarP = v4.P(FloatCompanionObject.f108300a);
        int i12 = i10 & 14;
        int i13 = i10 << 3;
        int i14 = i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344);
        boolean z10 = true;
        if (n3Var.E()) {
            h0Var.N(1666827533);
            h0Var.J();
            objP = n3Var.p();
        } else {
            h0Var.N(1666573488);
            boolean z11 = (((i14 & 14) ^ 6) > 4 && h0Var.M(n3Var)) || (i14 & 6) == 4;
            objP = h0Var.r0();
            if (z11 || objP == androidx.compose.runtime.h0.f30440a.a()) {
                m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
                androidx.compose.runtime.snapshots.m mVarG = aVar.g();
                Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
                androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
                try {
                    S sP = n3Var.p();
                    aVar.z(mVarG, mVarM, function1L);
                    h0Var.h0(sP);
                    objP = sP;
                } catch (Throwable th) {
                    aVar.z(mVarG, mVarM, function1L);
                    throw th;
                }
            }
            h0Var.J();
        }
        int i15 = (i14 >> 9) & org.objectweb.asm.w.Y1;
        Float fR = function32.r(objP, h0Var, Integer.valueOf(i15));
        int i16 = i14 & 14;
        int i17 = i16 ^ 6;
        boolean z12 = (i17 > 4 && h0Var.M(n3Var)) || (i14 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = t8.e(new k(n3Var));
            h0Var.h0(objR0);
        }
        Float fR2 = function32.r((Object) ((d9) objR0).getValue(), h0Var, Integer.valueOf(i15));
        if ((i17 <= 4 || !h0Var.M(n3Var)) && (i14 & 6) != 4) {
            z10 = false;
        }
        Object objR02 = h0Var.r0();
        if (z10 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = t8.e(new j(n3Var));
            h0Var.h0(objR02);
        }
        return B(n3Var, fR, fR2, function3.r((Object) ((d9) objR02).getValue(), h0Var, Integer.valueOf((i14 >> 3) & org.objectweb.asm.w.Y1)), b4VarP, str2, h0Var, i16 | ((i14 << 6) & org.objectweb.asm.w.f117652d));
    }

    @androidx.compose.runtime.internal.k0(endOffset = 93009, key = -230569122, startOffset = 92647)
    @androidx.compose.runtime.r(scheme = "[0[0][0]]")
    @qd.l
    @androidx.compose.runtime.q
    public static final <S> d9<Integer> p(@qd.l n3<S> n3Var, @qd.m Function3<? super n3.b<S>, ? super androidx.compose.runtime.h0, ? super Integer, ? extends z0<Integer>> function3, @qd.m String str, @qd.l Function3<? super S, ? super androidx.compose.runtime.h0, ? super Integer, Integer> function32, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        Object objP;
        if ((i11 & 1) != 0) {
            function3 = c.f7035a;
        }
        if ((i11 & 2) != 0) {
            str = "IntAnimation";
        }
        String str2 = str;
        b4<Integer, androidx.compose.animation.core.r> b4VarQ = v4.Q(IntCompanionObject.f108310a);
        int i12 = i10 & 14;
        int i13 = i10 << 3;
        int i14 = i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344);
        boolean z10 = true;
        if (n3Var.E()) {
            h0Var.N(1666827533);
            h0Var.J();
            objP = n3Var.p();
        } else {
            h0Var.N(1666573488);
            boolean z11 = (((i14 & 14) ^ 6) > 4 && h0Var.M(n3Var)) || (i14 & 6) == 4;
            objP = h0Var.r0();
            if (z11 || objP == androidx.compose.runtime.h0.f30440a.a()) {
                m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
                androidx.compose.runtime.snapshots.m mVarG = aVar.g();
                Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
                androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
                try {
                    S sP = n3Var.p();
                    aVar.z(mVarG, mVarM, function1L);
                    h0Var.h0(sP);
                    objP = sP;
                } catch (Throwable th) {
                    aVar.z(mVarG, mVarM, function1L);
                    throw th;
                }
            }
            h0Var.J();
        }
        int i15 = (i14 >> 9) & org.objectweb.asm.w.Y1;
        Integer numR = function32.r(objP, h0Var, Integer.valueOf(i15));
        int i16 = i14 & 14;
        int i17 = i16 ^ 6;
        boolean z12 = (i17 > 4 && h0Var.M(n3Var)) || (i14 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = t8.e(new k(n3Var));
            h0Var.h0(objR0);
        }
        Integer numR2 = function32.r((Object) ((d9) objR0).getValue(), h0Var, Integer.valueOf(i15));
        if ((i17 <= 4 || !h0Var.M(n3Var)) && (i14 & 6) != 4) {
            z10 = false;
        }
        Object objR02 = h0Var.r0();
        if (z10 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = t8.e(new j(n3Var));
            h0Var.h0(objR02);
        }
        return B(n3Var, numR, numR2, function3.r((Object) ((d9) objR02).getValue(), h0Var, Integer.valueOf((i14 >> 3) & org.objectweb.asm.w.Y1)), b4VarQ, str2, h0Var, i16 | ((i14 << 6) & org.objectweb.asm.w.f117652d));
    }

    @androidx.compose.runtime.internal.k0(endOffset = 91308, key = -1335046959, startOffset = 90860)
    @androidx.compose.runtime.r(scheme = "[0[0][0]]")
    @qd.l
    @androidx.compose.runtime.q
    public static final <S> d9<androidx.compose.ui.unit.r> q(@qd.l n3<S> n3Var, @qd.m Function3<? super n3.b<S>, ? super androidx.compose.runtime.h0, ? super Integer, ? extends z0<androidx.compose.ui.unit.r>> function3, @qd.m String str, @qd.l Function3<? super S, ? super androidx.compose.runtime.h0, ? super Integer, androidx.compose.ui.unit.r> function32, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        Object objP;
        if ((i11 & 1) != 0) {
            function3 = d.f7036a;
        }
        if ((i11 & 2) != 0) {
            str = "IntOffsetAnimation";
        }
        String str2 = str;
        b4<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> b4VarN = v4.N(androidx.compose.ui.unit.r.f37255b);
        int i12 = i10 & 14;
        int i13 = i10 << 3;
        int i14 = i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344);
        boolean z10 = true;
        if (n3Var.E()) {
            h0Var.N(1666827533);
            h0Var.J();
            objP = n3Var.p();
        } else {
            h0Var.N(1666573488);
            boolean z11 = (((i14 & 14) ^ 6) > 4 && h0Var.M(n3Var)) || (i14 & 6) == 4;
            objP = h0Var.r0();
            if (z11 || objP == androidx.compose.runtime.h0.f30440a.a()) {
                m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
                androidx.compose.runtime.snapshots.m mVarG = aVar.g();
                Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
                androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
                try {
                    S sP = n3Var.p();
                    aVar.z(mVarG, mVarM, function1L);
                    h0Var.h0(sP);
                    objP = sP;
                } catch (Throwable th) {
                    aVar.z(mVarG, mVarM, function1L);
                    throw th;
                }
            }
            h0Var.J();
        }
        int i15 = (i14 >> 9) & org.objectweb.asm.w.Y1;
        androidx.compose.ui.unit.r rVarR = function32.r(objP, h0Var, Integer.valueOf(i15));
        int i16 = i14 & 14;
        int i17 = i16 ^ 6;
        boolean z12 = (i17 > 4 && h0Var.M(n3Var)) || (i14 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = t8.e(new k(n3Var));
            h0Var.h0(objR0);
        }
        androidx.compose.ui.unit.r rVarR2 = function32.r((Object) ((d9) objR0).getValue(), h0Var, Integer.valueOf(i15));
        if ((i17 <= 4 || !h0Var.M(n3Var)) && (i14 & 6) != 4) {
            z10 = false;
        }
        Object objR02 = h0Var.r0();
        if (z10 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = t8.e(new j(n3Var));
            h0Var.h0(objR02);
        }
        return B(n3Var, rVarR, rVarR2, function3.r((Object) ((d9) objR02).getValue(), h0Var, Integer.valueOf((i14 >> 3) & org.objectweb.asm.w.Y1)), b4VarN, str2, h0Var, i16 | ((i14 << 6) & org.objectweb.asm.w.f117652d));
    }

    @androidx.compose.runtime.internal.k0(endOffset = 94766, key = -2107443841, startOffset = 94352)
    @androidx.compose.runtime.r(scheme = "[0[0][0]]")
    @qd.l
    @androidx.compose.runtime.q
    public static final <S> d9<androidx.compose.ui.unit.v> r(@qd.l n3<S> n3Var, @qd.m Function3<? super n3.b<S>, ? super androidx.compose.runtime.h0, ? super Integer, ? extends z0<androidx.compose.ui.unit.v>> function3, @qd.m String str, @qd.l Function3<? super S, ? super androidx.compose.runtime.h0, ? super Integer, androidx.compose.ui.unit.v> function32, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        Object objP;
        if ((i11 & 1) != 0) {
            function3 = e.f7037a;
        }
        if ((i11 & 2) != 0) {
            str = "IntSizeAnimation";
        }
        String str2 = str;
        b4<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> b4VarO = v4.O(androidx.compose.ui.unit.v.f37266b);
        int i12 = i10 & 14;
        int i13 = i10 << 3;
        int i14 = i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344);
        boolean z10 = true;
        if (n3Var.E()) {
            h0Var.N(1666827533);
            h0Var.J();
            objP = n3Var.p();
        } else {
            h0Var.N(1666573488);
            boolean z11 = (((i14 & 14) ^ 6) > 4 && h0Var.M(n3Var)) || (i14 & 6) == 4;
            objP = h0Var.r0();
            if (z11 || objP == androidx.compose.runtime.h0.f30440a.a()) {
                m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
                androidx.compose.runtime.snapshots.m mVarG = aVar.g();
                Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
                androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
                try {
                    S sP = n3Var.p();
                    aVar.z(mVarG, mVarM, function1L);
                    h0Var.h0(sP);
                    objP = sP;
                } catch (Throwable th) {
                    aVar.z(mVarG, mVarM, function1L);
                    throw th;
                }
            }
            h0Var.J();
        }
        int i15 = (i14 >> 9) & org.objectweb.asm.w.Y1;
        androidx.compose.ui.unit.v vVarR = function32.r(objP, h0Var, Integer.valueOf(i15));
        int i16 = i14 & 14;
        int i17 = i16 ^ 6;
        boolean z12 = (i17 > 4 && h0Var.M(n3Var)) || (i14 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = t8.e(new k(n3Var));
            h0Var.h0(objR0);
        }
        androidx.compose.ui.unit.v vVarR2 = function32.r((Object) ((d9) objR0).getValue(), h0Var, Integer.valueOf(i15));
        if ((i17 <= 4 || !h0Var.M(n3Var)) && (i14 & 6) != 4) {
            z10 = false;
        }
        Object objR02 = h0Var.r0();
        if (z10 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = t8.e(new j(n3Var));
            h0Var.h0(objR02);
        }
        return B(n3Var, vVarR, vVarR2, function3.r((Object) ((d9) objR02).getValue(), h0Var, Integer.valueOf((i14 >> 3) & org.objectweb.asm.w.Y1)), b4VarO, str2, h0Var, i16 | ((i14 << 6) & org.objectweb.asm.w.f117652d));
    }

    @androidx.compose.runtime.internal.k0(endOffset = 87784, key = -787164050, startOffset = 87379)
    @androidx.compose.runtime.r(scheme = "[0[0][0]]")
    @qd.l
    @androidx.compose.runtime.q
    public static final <S> d9<o0.g> s(@qd.l n3<S> n3Var, @qd.m Function3<? super n3.b<S>, ? super androidx.compose.runtime.h0, ? super Integer, ? extends z0<o0.g>> function3, @qd.m String str, @qd.l Function3<? super S, ? super androidx.compose.runtime.h0, ? super Integer, o0.g> function32, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        Object objP;
        if ((i11 & 1) != 0) {
            function3 = f.f7038a;
        }
        if ((i11 & 2) != 0) {
            str = "OffsetAnimation";
        }
        String str2 = str;
        b4<o0.g, androidx.compose.animation.core.s> b4VarR = v4.R(o0.g.f114490b);
        int i12 = i10 & 14;
        int i13 = i10 << 3;
        int i14 = i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344);
        boolean z10 = true;
        if (n3Var.E()) {
            h0Var.N(1666827533);
            h0Var.J();
            objP = n3Var.p();
        } else {
            h0Var.N(1666573488);
            boolean z11 = (((i14 & 14) ^ 6) > 4 && h0Var.M(n3Var)) || (i14 & 6) == 4;
            objP = h0Var.r0();
            if (z11 || objP == androidx.compose.runtime.h0.f30440a.a()) {
                m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
                androidx.compose.runtime.snapshots.m mVarG = aVar.g();
                Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
                androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
                try {
                    S sP = n3Var.p();
                    aVar.z(mVarG, mVarM, function1L);
                    h0Var.h0(sP);
                    objP = sP;
                } catch (Throwable th) {
                    aVar.z(mVarG, mVarM, function1L);
                    throw th;
                }
            }
            h0Var.J();
        }
        int i15 = (i14 >> 9) & org.objectweb.asm.w.Y1;
        o0.g gVarR = function32.r(objP, h0Var, Integer.valueOf(i15));
        int i16 = i14 & 14;
        int i17 = i16 ^ 6;
        boolean z12 = (i17 > 4 && h0Var.M(n3Var)) || (i14 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = t8.e(new k(n3Var));
            h0Var.h0(objR0);
        }
        o0.g gVarR2 = function32.r((Object) ((d9) objR0).getValue(), h0Var, Integer.valueOf(i15));
        if ((i17 <= 4 || !h0Var.M(n3Var)) && (i14 & 6) != 4) {
            z10 = false;
        }
        Object objR02 = h0Var.r0();
        if (z10 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = t8.e(new j(n3Var));
            h0Var.h0(objR02);
        }
        return B(n3Var, gVarR, gVarR2, function3.r((Object) ((d9) objR02).getValue(), h0Var, Integer.valueOf((i14 >> 3) & org.objectweb.asm.w.Y1)), b4VarR, str2, h0Var, i16 | ((i14 << 6) & org.objectweb.asm.w.f117652d));
    }

    @androidx.compose.runtime.internal.k0(endOffset = 96497, key = 1420827071, startOffset = 96106)
    @androidx.compose.runtime.r(scheme = "[0[0][0]]")
    @qd.l
    @androidx.compose.runtime.q
    public static final <S> d9<o0.j> t(@qd.l n3<S> n3Var, @qd.m Function3<? super n3.b<S>, ? super androidx.compose.runtime.h0, ? super Integer, ? extends z0<o0.j>> function3, @qd.m String str, @qd.l Function3<? super S, ? super androidx.compose.runtime.h0, ? super Integer, o0.j> function32, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        Object objP;
        if ((i11 & 1) != 0) {
            function3 = g.f7039a;
        }
        if ((i11 & 2) != 0) {
            str = "RectAnimation";
        }
        String str2 = str;
        b4<o0.j, u> b4VarS = v4.S(o0.j.f114495e);
        int i12 = i10 & 14;
        int i13 = i10 << 3;
        int i14 = i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344);
        boolean z10 = true;
        if (n3Var.E()) {
            h0Var.N(1666827533);
            h0Var.J();
            objP = n3Var.p();
        } else {
            h0Var.N(1666573488);
            boolean z11 = (((i14 & 14) ^ 6) > 4 && h0Var.M(n3Var)) || (i14 & 6) == 4;
            objP = h0Var.r0();
            if (z11 || objP == androidx.compose.runtime.h0.f30440a.a()) {
                m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
                androidx.compose.runtime.snapshots.m mVarG = aVar.g();
                Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
                androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
                try {
                    S sP = n3Var.p();
                    aVar.z(mVarG, mVarM, function1L);
                    h0Var.h0(sP);
                    objP = sP;
                } catch (Throwable th) {
                    aVar.z(mVarG, mVarM, function1L);
                    throw th;
                }
            }
            h0Var.J();
        }
        int i15 = (i14 >> 9) & org.objectweb.asm.w.Y1;
        o0.j jVarR = function32.r(objP, h0Var, Integer.valueOf(i15));
        int i16 = i14 & 14;
        int i17 = i16 ^ 6;
        boolean z12 = (i17 > 4 && h0Var.M(n3Var)) || (i14 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = t8.e(new k(n3Var));
            h0Var.h0(objR0);
        }
        o0.j jVarR2 = function32.r((Object) ((d9) objR0).getValue(), h0Var, Integer.valueOf(i15));
        if ((i17 <= 4 || !h0Var.M(n3Var)) && (i14 & 6) != 4) {
            z10 = false;
        }
        Object objR02 = h0Var.r0();
        if (z10 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = t8.e(new j(n3Var));
            h0Var.h0(objR02);
        }
        return B(n3Var, jVarR, jVarR2, function3.r((Object) ((d9) objR02).getValue(), h0Var, Integer.valueOf((i14 >> 3) & org.objectweb.asm.w.Y1)), b4VarS, str2, h0Var, i16 | ((i14 << 6) & org.objectweb.asm.w.f117652d));
    }

    @androidx.compose.runtime.internal.k0(endOffset = 89515, key = 967983196, startOffset = 89124)
    @androidx.compose.runtime.r(scheme = "[0[0][0]]")
    @qd.l
    @androidx.compose.runtime.q
    public static final <S> d9<o0.n> u(@qd.l n3<S> n3Var, @qd.m Function3<? super n3.b<S>, ? super androidx.compose.runtime.h0, ? super Integer, ? extends z0<o0.n>> function3, @qd.m String str, @qd.l Function3<? super S, ? super androidx.compose.runtime.h0, ? super Integer, o0.n> function32, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        Object objP;
        if ((i11 & 1) != 0) {
            function3 = h.f7040a;
        }
        if ((i11 & 2) != 0) {
            str = "SizeAnimation";
        }
        String str2 = str;
        b4<o0.n, androidx.compose.animation.core.s> b4VarT = v4.T(o0.n.f114514b);
        int i12 = i10 & 14;
        int i13 = i10 << 3;
        int i14 = i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344);
        boolean z10 = true;
        if (n3Var.E()) {
            h0Var.N(1666827533);
            h0Var.J();
            objP = n3Var.p();
        } else {
            h0Var.N(1666573488);
            boolean z11 = (((i14 & 14) ^ 6) > 4 && h0Var.M(n3Var)) || (i14 & 6) == 4;
            objP = h0Var.r0();
            if (z11 || objP == androidx.compose.runtime.h0.f30440a.a()) {
                m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
                androidx.compose.runtime.snapshots.m mVarG = aVar.g();
                Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
                androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
                try {
                    S sP = n3Var.p();
                    aVar.z(mVarG, mVarM, function1L);
                    h0Var.h0(sP);
                    objP = sP;
                } catch (Throwable th) {
                    aVar.z(mVarG, mVarM, function1L);
                    throw th;
                }
            }
            h0Var.J();
        }
        int i15 = (i14 >> 9) & org.objectweb.asm.w.Y1;
        o0.n nVarR = function32.r(objP, h0Var, Integer.valueOf(i15));
        int i16 = i14 & 14;
        int i17 = i16 ^ 6;
        boolean z12 = (i17 > 4 && h0Var.M(n3Var)) || (i14 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = t8.e(new k(n3Var));
            h0Var.h0(objR0);
        }
        o0.n nVarR2 = function32.r((Object) ((d9) objR0).getValue(), h0Var, Integer.valueOf(i15));
        if ((i17 <= 4 || !h0Var.M(n3Var)) && (i14 & 6) != 4) {
            z10 = false;
        }
        Object objR02 = h0Var.r0();
        if (z10 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = t8.e(new j(n3Var));
            h0Var.h0(objR02);
        }
        return B(n3Var, nVarR, nVarR2, function3.r((Object) ((d9) objR02).getValue(), h0Var, Integer.valueOf((i14 >> 3) & org.objectweb.asm.w.Y1)), b4VarT, str2, h0Var, i16 | ((i14 << 6) & org.objectweb.asm.w.f117652d));
    }

    @androidx.compose.runtime.internal.k0(endOffset = 80009, key = 1143035377, startOffset = 78586)
    @androidx.compose.runtime.r(scheme = "[0[0][0]]")
    @qd.l
    @androidx.compose.runtime.q
    public static final <S, T, V extends v> d9<T> v(@qd.l n3<S> n3Var, @qd.l b4<T, V> b4Var, @qd.m Function3<? super n3.b<S>, ? super androidx.compose.runtime.h0, ? super Integer, ? extends z0<T>> function3, @qd.m String str, @qd.l Function3<? super S, ? super androidx.compose.runtime.h0, ? super Integer, ? extends T> function32, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        Object objP;
        Function3<? super n3.b<S>, ? super androidx.compose.runtime.h0, ? super Integer, ? extends z0<T>> function33 = (i11 & 2) != 0 ? i.f7041a : function3;
        String str2 = (i11 & 4) != 0 ? "ValueAnimation" : str;
        if (n3Var.E()) {
            h0Var.N(1666827533);
            h0Var.J();
            objP = n3Var.p();
        } else {
            h0Var.N(1666573488);
            boolean z10 = (((i10 & 14) ^ 6) > 4 && h0Var.M(n3Var)) || (i10 & 6) == 4;
            objP = h0Var.r0();
            if (z10 || objP == androidx.compose.runtime.h0.f30440a.a()) {
                m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
                androidx.compose.runtime.snapshots.m mVarG = aVar.g();
                Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
                androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
                try {
                    S sP = n3Var.p();
                    aVar.z(mVarG, mVarM, function1L);
                    h0Var.h0(sP);
                    objP = sP;
                } catch (Throwable th) {
                    aVar.z(mVarG, mVarM, function1L);
                    throw th;
                }
            }
            h0Var.J();
        }
        int i12 = (i10 >> 9) & org.objectweb.asm.w.Y1;
        T tR = function32.r(objP, h0Var, Integer.valueOf(i12));
        int i13 = i10 & 14;
        int i14 = i13 ^ 6;
        boolean z11 = (i14 > 4 && h0Var.M(n3Var)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = t8.e(new k(n3Var));
            h0Var.h0(objR0);
        }
        T tR2 = function32.r((Object) ((d9) objR0).getValue(), h0Var, Integer.valueOf(i12));
        boolean z12 = (i14 > 4 && h0Var.M(n3Var)) || (i10 & 6) == 4;
        Object objR02 = h0Var.r0();
        if (z12 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = t8.e(new j(n3Var));
            h0Var.h0(objR02);
        }
        return B(n3Var, tR, tR2, function33.r((Object) ((d9) objR02).getValue(), h0Var, Integer.valueOf((i10 >> 3) & org.objectweb.asm.w.Y1)), b4Var, str2, h0Var, (57344 & (i10 << 9)) | i13 | (458752 & (i10 << 6)));
    }

    @y0
    @androidx.compose.runtime.internal.k0(endOffset = 76200, key = -539313577, startOffset = 75730)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @qd.l
    @androidx.compose.runtime.q
    public static final <S, T> n3<T> w(@qd.l n3<S> n3Var, @qd.m String str, @qd.l Function3<? super S, ? super androidx.compose.runtime.h0, ? super Integer, ? extends T> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        boolean z10 = true;
        if ((i11 & 1) != 0) {
            str = "ChildTransition";
        }
        String str2 = str;
        int i12 = i10 & 14;
        if (((i12 ^ 6) <= 4 || !h0Var.M(n3Var)) && (i10 & 6) != 4) {
            z10 = false;
        }
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = n3Var.p();
            h0Var.h0(objR0);
        }
        if (n3Var.E()) {
            objR0 = n3Var.p();
        }
        int i13 = (i10 >> 3) & org.objectweb.asm.w.Y1;
        return x(n3Var, function3.r(objR0, h0Var, Integer.valueOf(i13)), function3.r(n3Var.y(), h0Var, Integer.valueOf(i13)), str2, h0Var, i12 | ((i10 << 6) & 7168));
    }

    @androidx.compose.runtime.internal.k0(endOffset = 76972, key = -198307638, startOffset = 76237)
    @qd.l
    @androidx.compose.runtime.q
    @PublishedApi
    public static final <S, T> n3<T> x(@qd.l final n3<S> n3Var, T t10, T t11, @qd.l String str, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-198307638, i10, -1, "androidx.compose.animation.core.createChildTransitionInternal (Transition.kt:1800)");
        }
        int i11 = (i10 & 14) ^ 6;
        boolean z10 = true;
        boolean z11 = (i11 > 4 && h0Var.M(n3Var)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new n3(new y1(t10), n3Var, n3Var.s() + " > " + str);
            h0Var.h0(objR0);
        }
        final n3<T> n3Var2 = (n3) objR0;
        if ((i11 <= 4 || !h0Var.M(n3Var)) && (i10 & 6) != 4) {
            z10 = false;
        }
        boolean zM = h0Var.M(n3Var2) | z10;
        Object objR02 = h0Var.r0();
        if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new Function1() { // from class: androidx.compose.animation.core.r3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return y3.y(n3Var, n3Var2, (androidx.compose.runtime.s1) obj);
                }
            };
            h0Var.h0(objR02);
        }
        androidx.compose.runtime.y1.d(n3Var2, (Function1) objR02, h0Var, 0);
        if (n3Var.E()) {
            n3Var2.P(t10, t11, n3Var.t());
        } else {
            n3Var2.c0(t11);
            n3Var2.U(false);
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return n3Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.r1 y(n3 n3Var, n3 n3Var2, androidx.compose.runtime.s1 s1Var) {
        n3Var.g(n3Var2);
        return new l(n3Var, n3Var2);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 74647, key = -1714122528, startOffset = 74217)
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY})
    @androidx.compose.runtime.q
    public static final <S, T, V extends v> n3<S>.a<T, V> z(@qd.l final n3<S> n3Var, @qd.l b4<T, V> b4Var, @qd.m String str, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            str = "DeferredAnimation";
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1714122528, i10, -1, "androidx.compose.animation.core.createDeferredAnimation (Transition.kt:1758)");
        }
        int i12 = (i10 & 14) ^ 6;
        boolean z10 = true;
        boolean z11 = (i12 > 4 && h0Var.M(n3Var)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = n3Var.new a(b4Var, str);
            h0Var.h0(objR0);
        }
        final n3<S>.a<T, V> aVar = (n3.a) objR0;
        if ((i12 <= 4 || !h0Var.M(n3Var)) && (i10 & 6) != 4) {
            z10 = false;
        }
        boolean zT0 = h0Var.t0(aVar) | z10;
        Object objR02 = h0Var.r0();
        if (zT0 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new Function1() { // from class: androidx.compose.animation.core.s3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new y3.m(n3Var, aVar);
                }
            };
            h0Var.h0(objR02);
        }
        androidx.compose.runtime.y1.d(aVar, (Function1) objR02, h0Var, 0);
        if (n3Var.E()) {
            aVar.f();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return aVar;
    }
}