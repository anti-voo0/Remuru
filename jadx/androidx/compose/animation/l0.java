package androidx.compose.animation;

import androidx.compose.animation.core.b4;
import androidx.compose.animation.core.l5;
import androidx.compose.animation.core.n3;
import androidx.compose.animation.core.v4;
import androidx.compose.animation.core.y3;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.y8;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.i3;
import androidx.compose.ui.graphics.j3;
import androidx.compose.ui.graphics.s5;
import androidx.compose.ui.graphics.t5;
import androidx.media3.exoplayer.i5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u001c\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0080\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001c\u0010\u0006\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0001H\u0080\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a)\u0010\u000f\u001a\u00020\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u000e\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aB\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00110\b2!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00110\u0012H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001aB\u0010\u001b\u001a\u00020\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00110\b2!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00110\u0012H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a3\u0010 \u001a\u00020\u00002\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u001d\u001a\u00020\t2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b \u0010!\u001a3\u0010#\u001a\u00020\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\"\u001a\u00020\t2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b#\u0010$\u001a3\u0010)\u001a\u00020\u00002\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020%0\b2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b)\u0010*\u001a3\u0010,\u001a\u00020\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020%0\b2\b\b\u0002\u0010+\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b,\u0010-\u001aX\u00102\u001a\u00020\u00002\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u00100\u001a\u00020'2#\b\u0002\u00101\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00130\u0012H\u0007¢\u0006\u0004\b2\u00103\u001aX\u00106\u001a\u00020\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\b\b\u0002\u00104\u001a\u00020.2\b\b\u0002\u00100\u001a\u00020'2#\b\u0002\u00105\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00130\u0012H\u0007¢\u0006\u0004\b6\u00107\u001aX\u0010<\u001a\u00020\u00002\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\b\b\u0002\u0010/\u001a\u0002082\b\b\u0002\u00100\u001a\u00020'2#\b\u0002\u0010;\u001a\u001d\u0012\u0013\u0012\u001109¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(:\u0012\u0004\u0012\u0002090\u0012H\u0007¢\u0006\u0004\b<\u0010=\u001aX\u0010A\u001a\u00020\u00002\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\b\b\u0002\u0010/\u001a\u00020>2\b\b\u0002\u00100\u001a\u00020'2#\b\u0002\u0010@\u001a\u001d\u0012\u0013\u0012\u001109¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(?\u0012\u0004\u0012\u0002090\u0012H\u0007¢\u0006\u0004\bA\u0010B\u001aX\u0010D\u001a\u00020\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\b\b\u0002\u00104\u001a\u0002082\b\b\u0002\u00100\u001a\u00020'2#\b\u0002\u0010C\u001a\u001d\u0012\u0013\u0012\u001109¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(:\u0012\u0004\u0012\u0002090\u0012H\u0007¢\u0006\u0004\bD\u0010E\u001aX\u0010G\u001a\u00020\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\b\b\u0002\u00104\u001a\u00020>2\b\b\u0002\u00100\u001a\u00020'2#\b\u0002\u0010F\u001a\u001d\u0012\u0013\u0012\u001109¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(?\u0012\u0004\u0012\u0002090\u0012H\u0007¢\u0006\u0004\bG\u0010H\u001aD\u0010J\u001a\u00020\u00002\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00110\b2#\b\u0002\u0010I\u001a\u001d\u0012\u0013\u0012\u001109¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(:\u0012\u0004\u0012\u0002090\u0012H\u0007¢\u0006\u0004\bJ\u0010\u0019\u001aD\u0010L\u001a\u00020\u00002\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00110\b2#\b\u0002\u0010K\u001a\u001d\u0012\u0013\u0012\u001109¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(?\u0012\u0004\u0012\u0002090\u0012H\u0007¢\u0006\u0004\bL\u0010\u0019\u001aD\u0010N\u001a\u00020\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00110\b2#\b\u0002\u0010M\u001a\u001d\u0012\u0013\u0012\u001109¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(:\u0012\u0004\u0012\u0002090\u0012H\u0007¢\u0006\u0004\bN\u0010\u001c\u001aD\u0010P\u001a\u00020\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00110\b2#\b\u0002\u0010O\u001a\u001d\u0012\u0013\u0012\u001109¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(?\u0012\u0004\u0012\u0002090\u0012H\u0007¢\u0006\u0004\bP\u0010\u001c\u001a\u0013\u0010Q\u001a\u00020.*\u000208H\u0002¢\u0006\u0004\bQ\u0010R\u001a\u0013\u0010S\u001a\u00020.*\u00020>H\u0002¢\u0006\u0004\bS\u0010T\u001a.\u0010X\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010U*\u00020\u0001*\u00020\u00002\f\u0010W\u001a\b\u0012\u0004\u0012\u00028\u00000VH\u0080\u0002¢\u0006\u0004\bX\u0010Y\u001a.\u0010Z\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010U*\u00020\u0001*\u00020\u00052\f\u0010W\u001a\b\u0012\u0004\u0012\u00028\u00000VH\u0080\u0002¢\u0006\u0004\bZ\u0010[\u001aK\u0010f\u001a\u00020e*\b\u0012\u0004\u0012\u00020]0\\2\u0006\u0010^\u001a\u00020\u00002\u0006\u0010_\u001a\u00020\u00052\b\b\u0002\u0010`\u001a\u00020'2\u000e\b\u0002\u0010b\u001a\b\u0012\u0004\u0012\u00020'0a2\u0006\u0010d\u001a\u00020cH\u0001¢\u0006\u0004\bf\u0010g\u001a!\u0010h\u001a\u00020\u0000*\b\u0012\u0004\u0012\u00020]0\\2\u0006\u0010^\u001a\u00020\u0000H\u0001¢\u0006\u0004\bh\u0010i\u001a!\u0010j\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020]0\\2\u0006\u0010_\u001a\u00020\u0005H\u0001¢\u0006\u0004\bj\u0010k\u001a1\u0010m\u001a\u00020l*\b\u0012\u0004\u0012\u00020]0\\2\u0006\u0010^\u001a\u00020\u00002\u0006\u0010_\u001a\u00020\u00052\u0006\u0010d\u001a\u00020cH\u0003¢\u0006\u0004\bm\u0010n\" \u0010s\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020p0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010r\"\u001a\u0010w\u001a\b\u0012\u0004\u0012\u00020\t0t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010v\"\u001a\u0010y\u001a\b\u0012\u0004\u0012\u00020%0t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010v\"\u001a\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00110t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010v\"\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00130t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010v¨\u0006\u0080\u0001²\u0006\u000e\u0010~\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u007f\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/animation/n0;", "Landroidx/compose/animation/a3;", "effect", "c0", "(Landroidx/compose/animation/n0;Landroidx/compose/animation/a3;)Landroidx/compose/animation/n0;", "Landroidx/compose/animation/p0;", "d0", "(Landroidx/compose/animation/p0;Landroidx/compose/animation/a3;)Landroidx/compose/animation/p0;", "Landroidx/compose/animation/core/z0;", "", "animationSpec", "initialAlpha", "o", "(Landroidx/compose/animation/core/z0;F)Landroidx/compose/animation/n0;", "targetAlpha", "q", "(Landroidx/compose/animation/core/z0;F)Landroidx/compose/animation/p0;", "Landroidx/compose/ui/unit/r;", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/v;", "Lkotlin/ParameterName;", "name", "fullSize", "initialOffset", "E", "(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;", "targetOffset", "K", "(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;", "initialScale", "Landroidx/compose/ui/graphics/s5;", "transformOrigin", "u", "(Landroidx/compose/animation/core/z0;FJ)Landroidx/compose/animation/n0;", "targetScale", "w", "(Landroidx/compose/animation/core/z0;FJ)Landroidx/compose/animation/p0;", "Landroidx/compose/ui/graphics/h2;", "initialColor", "", "matchParentSize", "Y", "(Landroidx/compose/animation/core/z0;JZ)Landroidx/compose/animation/n0;", "targetColor", "a0", "(Landroidx/compose/animation/core/z0;JZ)Landroidx/compose/animation/p0;", "Landroidx/compose/ui/e;", "expandFrom", "clip", "initialSize", "k", "(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;", "shrinkTowards", "targetSize", "A", "(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;", "Landroidx/compose/ui/e$b;", "", "fullWidth", "initialWidth", "i", "(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$b;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;", "Landroidx/compose/ui/e$c;", "fullHeight", "initialHeight", "m", "(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$c;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;", "targetWidth", "y", "(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$b;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;", "targetHeight", "C", "(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$c;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;", "initialOffsetX", "G", "initialOffsetY", "I", "targetOffsetX", "M", "targetOffsetY", "O", "Q", "(Landroidx/compose/ui/e$b;)Landroidx/compose/ui/e;", "R", "(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e;", "T", "Landroidx/compose/animation/b3;", "key", "s", "(Landroidx/compose/animation/n0;Landroidx/compose/animation/b3;)Landroidx/compose/animation/a3;", "t", "(Landroidx/compose/animation/p0;Landroidx/compose/animation/b3;)Landroidx/compose/animation/a3;", "Landroidx/compose/animation/core/n3;", "Landroidx/compose/animation/i0;", "enter", "exit", "trackActiveEnterExit", "Lkotlin/Function0;", "isEnabled", "", "label", "Landroidx/compose/ui/g0;", "h", "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/ui/g0;", "S", "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/n0;", "V", "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/p0;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/p0;", "Landroidx/compose/animation/y0;", "f", "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/y0;", "Landroidx/compose/animation/core/b4;", "Landroidx/compose/animation/core/s;", "a", "Landroidx/compose/animation/core/b4;", "TransformOriginVectorConverter", "Landroidx/compose/animation/core/s2;", "b", "Landroidx/compose/animation/core/s2;", "DefaultAlphaAndScaleSpring", "c", "DefaultColorAnimationSpec", "d", "DefaultOffsetAnimationSpec", "e", "DefaultSizeAnimationSpec", "activeEnter", "activeExit", "animation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1464:1\n1047#2,6:1465\n1047#2,6:1471\n1047#2,6:1477\n1047#2,6:1483\n1047#2,6:1489\n1047#2,6:1495\n1047#2,6:1501\n1047#2,6:1507\n1047#2,6:1513\n1047#2,6:1519\n1047#2,6:1525\n85#3:1531\n117#3,2:1532\n85#3:1534\n117#3,2:1535\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt\n*L\n932#1:1465,6\n945#1:1471,6\n951#1:1477,6\n958#1:1483,6\n977#1:1489,6\n988#1:1495,6\n1010#1:1501,6\n1030#1:1507,6\n1065#1:1513,6\n1073#1:1519,6\n1085#1:1525,6\n1010#1:1531\n1010#1:1532,2\n1030#1:1534\n1030#1:1535,2\n*E\n"})
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final b4<s5, androidx.compose.animation.core.s> f7295a = v4.K(a.f7300b, b.f7302b);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.s2<Float> f7296b = androidx.compose.animation.core.o.r(0.0f, 400.0f, null, 5, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.s2<androidx.compose.ui.graphics.h2> f7297c = androidx.compose.animation.core.o.r(0.0f, 400.0f, null, 5, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.s2<androidx.compose.ui.unit.r> f7298d = androidx.compose.animation.core.o.r(0.0f, 400.0f, androidx.compose.ui.unit.r.c(l5.d(androidx.compose.ui.unit.r.f37255b)), 1, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.s2<androidx.compose.ui.unit.v> f7299e = androidx.compose.animation.core.o.r(0.0f, 400.0f, androidx.compose.ui.unit.v.b(l5.e(androidx.compose.ui.unit.v.f37266b)), 1, null);

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/graphics/s5;", "it", "Landroidx/compose/animation/core/s;", "d", "(J)Landroidx/compose/animation/core/s;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<s5, androidx.compose.animation.core.s> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f7300b = new a(1);

        a() {
            super(1);
        }

        public final androidx.compose.animation.core.s d(long j10) {
            return new androidx.compose.animation.core.s(s5.k(j10), s5.l(j10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.animation.core.s invoke(s5 s5Var) {
            return d(s5Var.o());
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/unit/v;", "it", "Landroidx/compose/ui/unit/r;", "d", "(J)J"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideOutHorizontally$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1464:1\n54#2:1465\n85#3:1466\n80#3:1468\n32#4:1467\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideOutHorizontally$2\n*L\n824#1:1465\n824#1:1466\n824#1:1468\n824#1:1467\n*E\n"})
    static final class a0 extends Lambda implements Function1<androidx.compose.ui.unit.v, androidx.compose.ui.unit.r> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f7301b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a0(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f7301b = function1;
        }

        public final long d(long j10) {
            return (((long) this.f7301b.invoke(Integer.valueOf((int) (j10 >> 32))).intValue()) << 32) | (((long) 0) & 4294967295L);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.ui.unit.r invoke(androidx.compose.ui.unit.v vVar) {
            return androidx.compose.ui.unit.r.c(d(vVar.q()));
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/s;", "it", "Landroidx/compose/ui/graphics/s5;", "d", "(Landroidx/compose/animation/core/s;)J"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<androidx.compose.animation.core.s, s5> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f7302b = new b(1);

        b() {
            super(1);
        }

        public final long d(androidx.compose.animation.core.s sVar) {
            return t5.a(sVar.f(), sVar.g());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ s5 invoke(androidx.compose.animation.core.s sVar) {
            return s5.b(d(sVar));
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 1, 0})
    static final class b0 extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b0 f7303b = new b0(1);

        b0() {
            super(1);
        }

        public final Integer d(int i10) {
            return Integer.valueOf((-i10) / 2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/n3$b;", "Landroidx/compose/animation/i0;", "Landroidx/compose/animation/core/z0;", "", "d", "(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function1<n3.b<i0>, androidx.compose.animation.core.z0<Float>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n0 f7304b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p0 f7305c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(n0 n0Var, p0 p0Var) {
            super(1);
            this.f7304b = n0Var;
            this.f7305c = p0Var;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.animation.core.z0<Float> invoke(n3.b<i0> bVar) {
            androidx.compose.animation.core.z0<Float> z0VarF;
            androidx.compose.animation.core.z0<Float> z0VarF2;
            i0 i0Var = i0.PreEnter;
            i0 i0Var2 = i0.Visible;
            if (bVar.f(i0Var, i0Var2)) {
                u0 u0VarL = this.f7304b.b().l();
                return (u0VarL == null || (z0VarF2 = u0VarL.f()) == null) ? l0.f7296b : z0VarF2;
            }
            if (!bVar.f(i0Var2, i0.PostExit)) {
                return l0.f7296b;
            }
            u0 u0VarL2 = this.f7305c.c().l();
            return (u0VarL2 == null || (z0VarF = u0VarL2.f()) == null) ? l0.f7296b : z0VarF;
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/unit/v;", "it", "Landroidx/compose/ui/unit/r;", "d", "(J)J"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideOutVertically$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1464:1\n59#2:1465\n90#3:1466\n80#3:1468\n32#4:1467\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideOutVertically$2\n*L\n852#1:1465\n852#1:1466\n852#1:1468\n852#1:1467\n*E\n"})
    static final class c0 extends Lambda implements Function1<androidx.compose.ui.unit.v, androidx.compose.ui.unit.r> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f7306b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c0(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f7306b = function1;
        }

        public final long d(long j10) {
            return (((long) this.f7306b.invoke(Integer.valueOf((int) (j10 & 4294967295L))).intValue()) & 4294967295L) | (((long) 0) << 32);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.ui.unit.r invoke(androidx.compose.ui.unit.v vVar) {
            return androidx.compose.ui.unit.r.c(d(vVar.q()));
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/i0;", "it", "", "d", "(Landroidx/compose/animation/i0;)Ljava/lang/Float;"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function1<i0, Float> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n0 f7307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p0 f7308c;

        /* JADX INFO: compiled from: EnterExitTransition.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f7309a;

            static {
                int[] iArr = new int[i0.values().length];
                try {
                    iArr[i0.Visible.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[i0.PreEnter.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[i0.PostExit.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f7309a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(n0 n0Var, p0 p0Var) {
            super(1);
            this.f7307b = n0Var;
            this.f7308c = p0Var;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Float invoke(i0 i0Var) {
            int i10 = a.f7309a[i0Var.ordinal()];
            float fE = 1.0f;
            if (i10 != 1) {
                if (i10 == 2) {
                    u0 u0VarL = this.f7307b.b().l();
                    if (u0VarL != null) {
                        fE = u0VarL.e();
                    }
                } else {
                    if (i10 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    u0 u0VarL2 = this.f7308c.c().l();
                    if (u0VarL2 != null) {
                        fE = u0VarL2.e();
                    }
                }
            }
            return Float.valueOf(fE);
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/j3;", "", "d", "(Landroidx/compose/ui/graphics/j3;)V"}, k = 3, mv = {2, 1, 0})
    static final class e extends Lambda implements Function1<j3, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d9<Float> f7310b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d9<Float> f7311c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d9<s5> f7312d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(d9<Float> d9Var, d9<Float> d9Var2, d9<s5> d9Var3) {
            super(1);
            this.f7310b = d9Var;
            this.f7311c = d9Var2;
            this.f7312d = d9Var3;
        }

        public final void d(j3 j3Var) {
            long jO;
            d9<Float> d9Var = this.f7310b;
            j3Var.setAlpha(d9Var != null ? d9Var.getValue().floatValue() : 1.0f);
            d9<Float> d9Var2 = this.f7311c;
            j3Var.A(d9Var2 != null ? d9Var2.getValue().floatValue() : 1.0f);
            d9<Float> d9Var3 = this.f7311c;
            j3Var.D(d9Var3 != null ? d9Var3.getValue().floatValue() : 1.0f);
            d9<s5> d9Var4 = this.f7312d;
            if (d9Var4 != null) {
                jO = d9Var4.getValue().o();
            } else {
                s5.f32902b.getClass();
                jO = s5.f32903c;
            }
            j3Var.D2(jO);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(j3 j3Var) {
            d(j3Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/n3$b;", "Landroidx/compose/animation/i0;", "Landroidx/compose/animation/core/z0;", "", "d", "(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;"}, k = 3, mv = {2, 1, 0})
    static final class f extends Lambda implements Function1<n3.b<i0>, androidx.compose.animation.core.z0<Float>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n0 f7313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p0 f7314c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(n0 n0Var, p0 p0Var) {
            super(1);
            this.f7313b = n0Var;
            this.f7314c = p0Var;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.animation.core.z0<Float> invoke(n3.b<i0> bVar) {
            androidx.compose.animation.core.z0<Float> z0VarF;
            androidx.compose.animation.core.z0<Float> z0VarF2;
            i0 i0Var = i0.PreEnter;
            i0 i0Var2 = i0.Visible;
            if (bVar.f(i0Var, i0Var2)) {
                p1 p1VarN = this.f7313b.b().n();
                return (p1VarN == null || (z0VarF2 = p1VarN.f()) == null) ? l0.f7296b : z0VarF2;
            }
            if (!bVar.f(i0Var2, i0.PostExit)) {
                return l0.f7296b;
            }
            p1 p1VarN2 = this.f7314c.c().n();
            return (p1VarN2 == null || (z0VarF = p1VarN2.f()) == null) ? l0.f7296b : z0VarF;
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/i0;", "it", "", "d", "(Landroidx/compose/animation/i0;)Ljava/lang/Float;"}, k = 3, mv = {2, 1, 0})
    static final class g extends Lambda implements Function1<i0, Float> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n0 f7315b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p0 f7316c;

        /* JADX INFO: compiled from: EnterExitTransition.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f7317a;

            static {
                int[] iArr = new int[i0.values().length];
                try {
                    iArr[i0.Visible.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[i0.PreEnter.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[i0.PostExit.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f7317a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(n0 n0Var, p0 p0Var) {
            super(1);
            this.f7315b = n0Var;
            this.f7316c = p0Var;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Float invoke(i0 i0Var) {
            int i10 = a.f7317a[i0Var.ordinal()];
            float fG = 1.0f;
            if (i10 != 1) {
                if (i10 == 2) {
                    p1 p1VarN = this.f7315b.b().n();
                    if (p1VarN != null) {
                        fG = p1VarN.g();
                    }
                } else {
                    if (i10 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    p1 p1VarN2 = this.f7316c.c().n();
                    if (p1VarN2 != null) {
                        fG = p1VarN2.g();
                    }
                }
            }
            return Float.valueOf(fG);
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/n3$b;", "Landroidx/compose/animation/i0;", "Landroidx/compose/animation/core/z0;", "Landroidx/compose/ui/graphics/s5;", "d", "(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;"}, k = 3, mv = {2, 1, 0})
    static final class h extends Lambda implements Function1<n3.b<i0>, androidx.compose.animation.core.z0<s5>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f7318b = new h(1);

        h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.animation.core.z0<s5> invoke(n3.b<i0> bVar) {
            return androidx.compose.animation.core.o.r(0.0f, 0.0f, null, 7, null);
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/i0;", "it", "Landroidx/compose/ui/graphics/s5;", "d", "(Landroidx/compose/animation/i0;)J"}, k = 3, mv = {2, 1, 0})
    static final class i extends Lambda implements Function1<i0, s5> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s5 f7319b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n0 f7320c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p0 f7321d;

        /* JADX INFO: compiled from: EnterExitTransition.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f7322a;

            static {
                int[] iArr = new int[i0.values().length];
                try {
                    iArr[i0.Visible.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[i0.PreEnter.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[i0.PostExit.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f7322a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(s5 s5Var, n0 n0Var, p0 p0Var) {
            super(1);
            this.f7319b = s5Var;
            this.f7320c = n0Var;
            this.f7321d = p0Var;
        }

        public final long d(i0 i0Var) {
            s5 s5VarB;
            int i10 = a.f7322a[i0Var.ordinal()];
            if (i10 != 1) {
                s5VarB = null;
                if (i10 == 2) {
                    p1 p1VarN = this.f7320c.b().n();
                    if (p1VarN != null || (p1VarN = this.f7321d.c().n()) != null) {
                        s5VarB = s5.b(p1VarN.h());
                    }
                } else {
                    if (i10 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    p1 p1VarN2 = this.f7321d.c().n();
                    if (p1VarN2 != null || (p1VarN2 = this.f7320c.b().n()) != null) {
                        s5VarB = s5.b(p1VarN2.h());
                    }
                }
            } else {
                s5VarB = this.f7319b;
            }
            if (s5VarB != null) {
                return s5VarB.o();
            }
            s5.f32902b.getClass();
            return s5.f32903c;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ s5 invoke(i0 i0Var) {
            return s5.b(d(i0Var));
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class j extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final j f7323b = new j(0);

        j() {
            super(0);
        }

        public final Boolean d() {
            return Boolean.TRUE;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/j3;", "", "d", "(Landroidx/compose/ui/graphics/j3;)V"}, k = 3, mv = {2, 1, 0})
    static final class k extends Lambda implements Function1<j3, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f7324b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Boolean> f7325c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(boolean z10, Function0<Boolean> function0) {
            super(1);
            this.f7324b = z10;
            this.f7325c = function0;
        }

        public final void d(j3 j3Var) {
            j3Var.Q(!this.f7324b && this.f7325c.invoke().booleanValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(j3 j3Var) {
            d(j3Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 1, 0})
    public static final class l extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final l f7326b = new l(1);

        l() {
            super(1);
        }

        public final Integer d(int i10) {
            return 0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            num.intValue();
            return 0;
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/unit/v;", "it", "d", "(J)J"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$expandHorizontally$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,1464:1\n54#2:1465\n59#2:1467\n85#3:1466\n90#3:1468\n80#3:1470\n30#4:1469\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$expandHorizontally$2\n*L\n618#1:1465\n618#1:1467\n618#1:1466\n618#1:1468\n618#1:1470\n618#1:1469\n*E\n"})
    static final class m extends Lambda implements Function1<androidx.compose.ui.unit.v, androidx.compose.ui.unit.v> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f7327b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        m(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f7327b = function1;
        }

        public final long d(long j10) {
            int iIntValue = this.f7327b.invoke(Integer.valueOf((int) (j10 >> 32))).intValue();
            return (((long) ((int) (j10 & 4294967295L))) & 4294967295L) | (((long) iIntValue) << 32);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.ui.unit.v invoke(androidx.compose.ui.unit.v vVar) {
            return androidx.compose.ui.unit.v.b(d(vVar.q()));
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/unit/v;", "it", "d", "(J)J"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$expandIn$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1464:1\n30#2:1465\n80#3:1466\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$expandIn$1\n*L\n537#1:1465\n537#1:1466\n*E\n"})
    static final class n extends Lambda implements Function1<androidx.compose.ui.unit.v, androidx.compose.ui.unit.v> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final n f7328b = new n(1);

        n() {
            super(1);
        }

        public final long d(long j10) {
            long j11 = 0;
            return (j11 & 4294967295L) | (j11 << 32);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.ui.unit.v invoke(androidx.compose.ui.unit.v vVar) {
            return androidx.compose.ui.unit.v.b(d(vVar.q()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 1, 0})
    public static final class o extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final o f7329b = new o(1);

        o() {
            super(1);
        }

        public final Integer d(int i10) {
            return 0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            num.intValue();
            return 0;
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/unit/v;", "it", "d", "(J)J"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$expandVertically$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,1464:1\n54#2:1465\n59#2:1467\n85#3:1466\n90#3:1468\n80#3:1470\n30#4:1469\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$expandVertically$2\n*L\n656#1:1465\n656#1:1467\n656#1:1466\n656#1:1468\n656#1:1470\n656#1:1469\n*E\n"})
    static final class p extends Lambda implements Function1<androidx.compose.ui.unit.v, androidx.compose.ui.unit.v> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f7330b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        p(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f7330b = function1;
        }

        public final long d(long j10) {
            int i10 = (int) (j10 >> 32);
            return (((long) this.f7330b.invoke(Integer.valueOf((int) (j10 & 4294967295L))).intValue()) & 4294967295L) | (((long) i10) << 32);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.ui.unit.v invoke(androidx.compose.ui.unit.v vVar) {
            return androidx.compose.ui.unit.v.b(d(vVar.q()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 1, 0})
    public static final class q extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final q f7331b = new q(1);

        q() {
            super(1);
        }

        public final Integer d(int i10) {
            return 0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            num.intValue();
            return 0;
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/unit/v;", "it", "d", "(J)J"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$shrinkHorizontally$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,1464:1\n54#2:1465\n59#2:1467\n85#3:1466\n90#3:1468\n80#3:1470\n30#4:1469\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$shrinkHorizontally$2\n*L\n695#1:1465\n695#1:1467\n695#1:1466\n695#1:1468\n695#1:1470\n695#1:1469\n*E\n"})
    static final class r extends Lambda implements Function1<androidx.compose.ui.unit.v, androidx.compose.ui.unit.v> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f7332b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        r(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f7332b = function1;
        }

        public final long d(long j10) {
            int iIntValue = this.f7332b.invoke(Integer.valueOf((int) (j10 >> 32))).intValue();
            return (((long) ((int) (j10 & 4294967295L))) & 4294967295L) | (((long) iIntValue) << 32);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.ui.unit.v invoke(androidx.compose.ui.unit.v vVar) {
            return androidx.compose.ui.unit.v.b(d(vVar.q()));
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/unit/v;", "it", "d", "(J)J"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$shrinkOut$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1464:1\n30#2:1465\n80#3:1466\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$shrinkOut$1\n*L\n577#1:1465\n577#1:1466\n*E\n"})
    static final class s extends Lambda implements Function1<androidx.compose.ui.unit.v, androidx.compose.ui.unit.v> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final s f7333b = new s(1);

        s() {
            super(1);
        }

        public final long d(long j10) {
            long j11 = 0;
            return (j11 & 4294967295L) | (j11 << 32);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.ui.unit.v invoke(androidx.compose.ui.unit.v vVar) {
            return androidx.compose.ui.unit.v.b(d(vVar.q()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 1, 0})
    public static final class t extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final t f7334b = new t(1);

        t() {
            super(1);
        }

        public final Integer d(int i10) {
            return 0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            num.intValue();
            return 0;
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/unit/v;", "it", "d", "(J)J"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$shrinkVertically$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,1464:1\n54#2:1465\n59#2:1467\n85#3:1466\n90#3:1468\n80#3:1470\n30#4:1469\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$shrinkVertically$2\n*L\n734#1:1465\n734#1:1467\n734#1:1466\n734#1:1468\n734#1:1470\n734#1:1469\n*E\n"})
    static final class u extends Lambda implements Function1<androidx.compose.ui.unit.v, androidx.compose.ui.unit.v> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f7335b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        u(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f7335b = function1;
        }

        public final long d(long j10) {
            int i10 = (int) (j10 >> 32);
            return (((long) this.f7335b.invoke(Integer.valueOf((int) (j10 & 4294967295L))).intValue()) & 4294967295L) | (((long) i10) << 32);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.ui.unit.v invoke(androidx.compose.ui.unit.v vVar) {
            return androidx.compose.ui.unit.v.b(d(vVar.q()));
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 1, 0})
    static final class v extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final v f7336b = new v(1);

        v() {
            super(1);
        }

        public final Integer d(int i10) {
            return Integer.valueOf((-i10) / 2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/unit/v;", "it", "Landroidx/compose/ui/unit/r;", "d", "(J)J"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideInHorizontally$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1464:1\n54#2:1465\n85#3:1466\n80#3:1468\n32#4:1467\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideInHorizontally$2\n*L\n764#1:1465\n764#1:1466\n764#1:1468\n764#1:1467\n*E\n"})
    static final class w extends Lambda implements Function1<androidx.compose.ui.unit.v, androidx.compose.ui.unit.r> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f7337b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        w(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f7337b = function1;
        }

        public final long d(long j10) {
            return (((long) this.f7337b.invoke(Integer.valueOf((int) (j10 >> 32))).intValue()) << 32) | (((long) 0) & 4294967295L);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.ui.unit.r invoke(androidx.compose.ui.unit.v vVar) {
            return androidx.compose.ui.unit.r.c(d(vVar.q()));
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 1, 0})
    static final class x extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final x f7338b = new x(1);

        x() {
            super(1);
        }

        public final Integer d(int i10) {
            return Integer.valueOf((-i10) / 2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/unit/v;", "it", "Landroidx/compose/ui/unit/r;", "d", "(J)J"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideInVertically$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1464:1\n59#2:1465\n90#3:1466\n80#3:1468\n32#4:1467\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt$slideInVertically$2\n*L\n794#1:1465\n794#1:1466\n794#1:1468\n794#1:1467\n*E\n"})
    static final class y extends Lambda implements Function1<androidx.compose.ui.unit.v, androidx.compose.ui.unit.r> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Integer> f7339b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        y(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f7339b = function1;
        }

        public final long d(long j10) {
            return (((long) this.f7339b.invoke(Integer.valueOf((int) (j10 & 4294967295L))).intValue()) & 4294967295L) | (((long) 0) << 32);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.ui.unit.r invoke(androidx.compose.ui.unit.v vVar) {
            return androidx.compose.ui.unit.r.c(d(vVar.q()));
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 1, 0})
    static final class z extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final z f7340b = new z(1);

        z() {
            super(1);
        }

        public final Integer d(int i10) {
            return Integer.valueOf((-i10) / 2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return d(num.intValue());
        }
    }

    @a9
    @qd.l
    public static final p0 A(@qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> z0Var, @qd.l androidx.compose.ui.e eVar, boolean z10, @qd.l Function1<? super androidx.compose.ui.unit.v, androidx.compose.ui.unit.v> function1) {
        return new q0(new z2(null, null, new androidx.compose.animation.b0(eVar, function1, z0Var, z10), null, null, false, null, org.objectweb.asm.w.f117685j2, null));
    }

    public static /* synthetic */ p0 B(androidx.compose.animation.core.z0 z0Var, androidx.compose.ui.e eVar, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, androidx.compose.ui.unit.v.b(l5.e(androidx.compose.ui.unit.v.f37266b)), 1, null);
        }
        if ((i10 & 2) != 0) {
            eVar = androidx.compose.ui.e.f31990a.e();
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            function1 = s.f7333b;
        }
        return A(z0Var, eVar, z10, function1);
    }

    @a9
    @qd.l
    public static final p0 C(@qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> z0Var, @qd.l e.c cVar, boolean z10, @qd.l Function1<? super Integer, Integer> function1) {
        return A(z0Var, R(cVar), z10, new u(function1));
    }

    public static /* synthetic */ p0 D(androidx.compose.animation.core.z0 z0Var, e.c cVar, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, androidx.compose.ui.unit.v.b(l5.e(androidx.compose.ui.unit.v.f37266b)), 1, null);
        }
        if ((i10 & 2) != 0) {
            cVar = androidx.compose.ui.e.f31990a.a();
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            function1 = t.f7334b;
        }
        return C(z0Var, cVar, z10, function1);
    }

    @a9
    @qd.l
    public static final n0 E(@qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var, @qd.l Function1<? super androidx.compose.ui.unit.v, androidx.compose.ui.unit.r> function1) {
        return new o0(new z2(null, new q2(function1, z0Var), null, null, null, false, null, 125, null));
    }

    public static /* synthetic */ n0 F(androidx.compose.animation.core.z0 z0Var, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, androidx.compose.ui.unit.r.c(l5.d(androidx.compose.ui.unit.r.f37255b)), 1, null);
        }
        return E(z0Var, function1);
    }

    @a9
    @qd.l
    public static final n0 G(@qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var, @qd.l Function1<? super Integer, Integer> function1) {
        return E(z0Var, new w(function1));
    }

    public static /* synthetic */ n0 H(androidx.compose.animation.core.z0 z0Var, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, androidx.compose.ui.unit.r.c(l5.d(androidx.compose.ui.unit.r.f37255b)), 1, null);
        }
        if ((i10 & 2) != 0) {
            function1 = v.f7336b;
        }
        return G(z0Var, function1);
    }

    @a9
    @qd.l
    public static final n0 I(@qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var, @qd.l Function1<? super Integer, Integer> function1) {
        return E(z0Var, new y(function1));
    }

    public static /* synthetic */ n0 J(androidx.compose.animation.core.z0 z0Var, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, androidx.compose.ui.unit.r.c(l5.d(androidx.compose.ui.unit.r.f37255b)), 1, null);
        }
        if ((i10 & 2) != 0) {
            function1 = x.f7338b;
        }
        return I(z0Var, function1);
    }

    @a9
    @qd.l
    public static final p0 K(@qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var, @qd.l Function1<? super androidx.compose.ui.unit.v, androidx.compose.ui.unit.r> function1) {
        return new q0(new z2(null, new q2(function1, z0Var), null, null, null, false, null, 125, null));
    }

    public static /* synthetic */ p0 L(androidx.compose.animation.core.z0 z0Var, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, androidx.compose.ui.unit.r.c(l5.d(androidx.compose.ui.unit.r.f37255b)), 1, null);
        }
        return K(z0Var, function1);
    }

    @a9
    @qd.l
    public static final p0 M(@qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var, @qd.l Function1<? super Integer, Integer> function1) {
        return K(z0Var, new a0(function1));
    }

    public static /* synthetic */ p0 N(androidx.compose.animation.core.z0 z0Var, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, androidx.compose.ui.unit.r.c(l5.d(androidx.compose.ui.unit.r.f37255b)), 1, null);
        }
        if ((i10 & 2) != 0) {
            function1 = z.f7340b;
        }
        return M(z0Var, function1);
    }

    @a9
    @qd.l
    public static final p0 O(@qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var, @qd.l Function1<? super Integer, Integer> function1) {
        return K(z0Var, new c0(function1));
    }

    public static /* synthetic */ p0 P(androidx.compose.animation.core.z0 z0Var, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, androidx.compose.ui.unit.r.c(l5.d(androidx.compose.ui.unit.r.f37255b)), 1, null);
        }
        if ((i10 & 2) != 0) {
            function1 = b0.f7303b;
        }
        return O(z0Var, function1);
    }

    private static final androidx.compose.ui.e Q(e.b bVar) {
        e.a aVar = androidx.compose.ui.e.f31990a;
        return Intrinsics.g(bVar, aVar.u()) ? aVar.o() : Intrinsics.g(bVar, aVar.s()) ? aVar.k() : aVar.i();
    }

    private static final androidx.compose.ui.e R(e.c cVar) {
        e.a aVar = androidx.compose.ui.e.f31990a;
        return Intrinsics.g(cVar, aVar.w()) ? aVar.y() : Intrinsics.g(cVar, aVar.a()) ? aVar.c() : aVar.i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @androidx.compose.runtime.internal.k0(endOffset = 45369, key = 21614502, startOffset = 44406)
    @qd.l
    @androidx.compose.runtime.q
    public static final n0 S(@qd.l n3<i0> n3Var, @qd.l n0 n0Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(21614502, i10, -1, "androidx.compose.animation.trackActiveEnter (EnterExitTransition.kt:1004)");
        }
        boolean z10 = (((i10 & 14) ^ 6) > 4 && h0Var.M(n3Var)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = y8.g(n0Var, null, 2, null);
            h0Var.h0(objR0);
        }
        e5 e5Var = (e5) objR0;
        if (n3Var.p() == n3Var.y() && n3Var.p() == i0.Visible) {
            if (n3Var.E()) {
                e5Var.setValue(n0Var);
            } else {
                n0.f7419a.getClass();
                e5Var.setValue(n0.f7421c);
            }
        } else if (n3Var.y() == i0.Visible) {
            e5Var.setValue(((n0) e5Var.getValue()).c(n0Var));
        }
        n0 n0Var2 = (n0) e5Var.getValue();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return n0Var2;
    }

    private static final n0 T(e5<n0> e5Var) {
        return e5Var.getValue();
    }

    private static final void U(e5<n0> e5Var, n0 n0Var) {
        e5Var.setValue(n0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @androidx.compose.runtime.internal.k0(endOffset = 46342, key = -1363864804, startOffset = 45392)
    @qd.l
    @androidx.compose.runtime.q
    public static final p0 V(@qd.l n3<i0> n3Var, @qd.l p0 p0Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1363864804, i10, -1, "androidx.compose.animation.trackActiveExit (EnterExitTransition.kt:1024)");
        }
        boolean z10 = (((i10 & 14) ^ 6) > 4 && h0Var.M(n3Var)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = y8.g(p0Var, null, 2, null);
            h0Var.h0(objR0);
        }
        e5 e5Var = (e5) objR0;
        if (n3Var.p() == n3Var.y() && n3Var.p() == i0.Visible) {
            if (n3Var.E()) {
                e5Var.setValue(p0Var);
            } else {
                p0.f7554a.getClass();
                e5Var.setValue(p0.f7556c);
            }
        } else if (n3Var.y() != i0.Visible) {
            e5Var.setValue(((p0) e5Var.getValue()).d(p0Var));
        }
        p0 p0Var2 = (p0) e5Var.getValue();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return p0Var2;
    }

    private static final p0 W(e5<p0> e5Var) {
        return e5Var.getValue();
    }

    private static final void X(e5<p0> e5Var, p0 p0Var) {
        e5Var.setValue(p0Var);
    }

    @a9
    @qd.l
    @r0
    public static final n0 Y(@qd.l androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> z0Var, long j10, boolean z10) {
        return new o0(new z2(null, null, null, null, new d3(j10, androidx.compose.ui.graphics.h2.w(j10, 0.0f, 0.0f, 0.0f, 0.0f, 14, null), z0Var, z10, null), false, null, org.objectweb.asm.w.X1, null));
    }

    public static n0 Z(androidx.compose.animation.core.z0 z0Var, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, null, 5, null);
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.w(androidx.compose.ui.graphics.h2.f32495c, 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return Y(z0Var, j10, z10);
    }

    @a9
    @qd.l
    @r0
    public static final p0 a0(@qd.l androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> z0Var, long j10, boolean z10) {
        return new q0(new z2(null, null, null, null, new d3(androidx.compose.ui.graphics.h2.w(j10, 0.0f, 0.0f, 0.0f, 0.0f, 14, null), j10, z0Var, z10, null), false, null, org.objectweb.asm.w.X1, null));
    }

    public static p0 b0(androidx.compose.animation.core.z0 z0Var, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, null, 5, null);
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.w(androidx.compose.ui.graphics.h2.f32495c, 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return a0(z0Var, j10, z10);
    }

    @qd.l
    public static final n0 c0(@qd.l n0 n0Var, @qd.l a3 a3Var) {
        return new o0(new z2(null, null, null, null, null, false, MapsKt.k(new Pair(a3Var.a(), a3Var)), 63, null));
    }

    @qd.l
    public static final p0 d0(@qd.l p0 p0Var, @qd.l a3 a3Var) {
        return new q0(new z2(null, null, null, null, null, false, MapsKt.k(new Pair(a3Var.a(), a3Var)), 63, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x011e A[PHI: r1
      0x011e: PHI (r1v11 androidx.compose.animation.n0) = (r1v9 androidx.compose.animation.n0), (r1v12 androidx.compose.animation.n0) binds: [B:42:0x011c, B:38:0x0115] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0139 A[PHI: r2
      0x0139: PHI (r2v10 androidx.compose.animation.p0) = (r2v8 androidx.compose.animation.p0), (r2v11 androidx.compose.animation.p0) binds: [B:52:0x0137, B:48:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0182  */
    @androidx.compose.runtime.internal.k0(endOffset = 50859, key = 642253525, startOffset = 46469)
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final y0 f(final n3<i0> n3Var, n0 n0Var, p0 p0Var, String str, androidx.compose.runtime.h0 h0Var, int i10) {
        final n3.a aVar;
        final n3.a aVar2;
        n0 n0Var2;
        boolean z10;
        p0 p0Var2;
        boolean z11;
        boolean zT0;
        Object objR0;
        androidx.compose.runtime.h0 h0Var2 = h0Var;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(642253525, i10, -1, "androidx.compose.animation.createGraphicsLayerBlock (EnterExitTransition.kt:1052)");
        }
        boolean z12 = true;
        boolean z13 = (n0Var.b().l() == null && p0Var.c().l() == null) ? false : true;
        boolean z14 = (n0Var.b().n() == null && p0Var.c().n() == null) ? false : true;
        n3.a aVarZ = null;
        if (z13) {
            h0Var2.N(-703879421);
            b4<Float, androidx.compose.animation.core.r> b4VarP = v4.P(FloatCompanionObject.f108300a);
            Object objR02 = h0Var2.r0();
            if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = str + " alpha";
                h0Var2.h0(objR02);
            }
            n3.a aVarZ2 = y3.z(n3Var, b4VarP, (String) objR02, h0Var2, (i10 & 14) | i5.R0, 0);
            h0Var2 = h0Var2;
            h0Var2.J();
            aVar = aVarZ2;
        } else {
            h0Var2.N(-703709976);
            h0Var2.J();
            aVar = null;
        }
        if (z14) {
            h0Var2.N(-703642333);
            b4<Float, androidx.compose.animation.core.r> b4VarP2 = v4.P(FloatCompanionObject.f108300a);
            Object objR03 = h0Var2.r0();
            if (objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                objR03 = str + " scale";
                h0Var2.h0(objR03);
            }
            n3.a aVarZ3 = y3.z(n3Var, b4VarP2, (String) objR03, h0Var2, (i10 & 14) | i5.R0, 0);
            h0Var2.J();
            aVar2 = aVarZ3;
        } else {
            h0Var2.N(-703472888);
            h0Var2.J();
            aVar2 = null;
        }
        if (z14) {
            h0Var2.N(-703395232);
            aVarZ = y3.z(n3Var, f7295a, "TransformOriginInterruptionHandling", h0Var2, (i10 & 14) | i5.R0, 0);
            h0Var2.J();
        } else {
            h0Var2.N(-703222904);
            h0Var2.J();
        }
        boolean zT02 = h0Var2.t0(aVar);
        if (((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32) {
            n0Var2 = n0Var;
            if (h0Var2.M(n0Var2)) {
                z10 = true;
            }
            boolean z15 = zT02 | z10;
            if (((i10 & 896) ^ i5.R0) <= 256) {
                p0Var2 = p0Var;
                if (h0Var2.M(p0Var2)) {
                    z11 = true;
                }
                boolean zT03 = z15 | z11 | h0Var2.t0(aVar2);
                if ((((i10 & 14) ^ 6) <= 4 || !h0Var2.M(n3Var)) && (i10 & 6) != 4) {
                }
                zT0 = zT03 | z12 | h0Var2.t0(aVarZ);
                objR0 = h0Var2.r0();
                if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    final n0 n0Var3 = n0Var2;
                    final p0 p0Var3 = p0Var2;
                    final n3.a aVar3 = aVarZ;
                    y0 y0Var = new y0() { // from class: androidx.compose.animation.k0
                        @Override // androidx.compose.animation.y0
                        public final Function1 init() {
                            return l0.g(aVar, aVar2, n3Var, n0Var3, p0Var3, aVar3);
                        }
                    };
                    h0Var2.h0(y0Var);
                    objR0 = y0Var;
                }
                y0 y0Var2 = (y0) objR0;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                return y0Var2;
            }
            p0Var2 = p0Var;
            if ((i10 & i5.R0) == 256) {
                z11 = false;
            }
            boolean zT032 = z15 | z11 | h0Var2.t0(aVar2);
            z12 = ((i10 & 14) ^ 6) <= 4 ? false : false;
            zT0 = zT032 | z12 | h0Var2.t0(aVarZ);
            objR0 = h0Var2.r0();
            if (zT0) {
                final n0 n0Var32 = n0Var2;
                final p0 p0Var32 = p0Var2;
                final n3.a aVar32 = aVarZ;
                y0 y0Var3 = new y0() { // from class: androidx.compose.animation.k0
                    @Override // androidx.compose.animation.y0
                    public final Function1 init() {
                        return l0.g(aVar, aVar2, n3Var, n0Var32, p0Var32, aVar32);
                    }
                };
                h0Var2.h0(y0Var3);
                objR0 = y0Var3;
            }
            y0 y0Var22 = (y0) objR0;
            if (androidx.compose.runtime.j0.G()) {
            }
            return y0Var22;
        }
        n0Var2 = n0Var;
        if ((i10 & 48) != 32) {
            z10 = false;
        }
        boolean z152 = zT02 | z10;
        if (((i10 & 896) ^ i5.R0) <= 256) {
        }
        if ((i10 & i5.R0) == 256) {
        }
        boolean zT0322 = z152 | z11 | h0Var2.t0(aVar2);
        if (((i10 & 14) ^ 6) <= 4) {
        }
        zT0 = zT0322 | z12 | h0Var2.t0(aVarZ);
        objR0 = h0Var2.r0();
        if (zT0) {
        }
        y0 y0Var222 = (y0) objR0;
        if (androidx.compose.runtime.j0.G()) {
        }
        return y0Var222;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Function1 g(n3.a aVar, n3.a aVar2, n3 n3Var, n0 n0Var, p0 p0Var, n3.a aVar3) {
        s5 s5VarB;
        d9 d9VarA = aVar != null ? aVar.a(new c(n0Var, p0Var), new d(n0Var, p0Var)) : null;
        d9 d9VarA2 = aVar2 != null ? aVar2.a(new f(n0Var, p0Var), new g(n0Var, p0Var)) : null;
        if (n3Var.p() == i0.PreEnter) {
            p1 p1VarN = n0Var.b().n();
            s5VarB = (p1VarN == null && (p1VarN = p0Var.c().n()) == null) ? null : s5.b(p1VarN.h());
        } else {
            p1 p1VarN2 = p0Var.c().n();
            if (p1VarN2 != null || (p1VarN2 = n0Var.b().n()) != null) {
                s5VarB = s5.b(p1VarN2.h());
            }
        }
        return new e(d9VarA, d9VarA2, aVar3 != null ? aVar3.a(h.f7318b, new i(s5VarB, n0Var, p0Var)) : null);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 44383, key = -1899614022, startOffset = 41453)
    @qd.l
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.g0 h(@qd.l n3<i0> n3Var, @qd.l n0 n0Var, @qd.l p0 p0Var, boolean z10, @qd.m Function0<Boolean> function0, @qd.l String str, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        Function0<Boolean> function02;
        n0 n0Var2;
        p0 p0Var2;
        n3.a aVar;
        n3.a aVar2;
        n3.a aVar3;
        androidx.compose.animation.b0 b0VarJ;
        androidx.compose.ui.graphics.colorspace.c cVarE;
        n3<i0> n3Var2;
        androidx.compose.ui.g0 e3Var;
        boolean z11 = true;
        boolean z12 = (i11 & 4) != 0 ? true : z10;
        if ((i11 & 8) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = j.f7323b;
                h0Var.h0(objR0);
            }
            function02 = (Function0) objR0;
        } else {
            function02 = function0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1899614022, i10, -1, "androidx.compose.animation.createModifier (EnterExitTransition.kt:933)");
        }
        if (z12) {
            h0Var.N(-167965831);
            n0 n0VarS = S(n3Var, n0Var, h0Var, i10 & 126);
            h0Var.J();
            n0Var2 = n0VarS;
        } else {
            h0Var.N(-167964673);
            h0Var.J();
            n0Var2 = n0Var;
        }
        if (z12) {
            h0Var.N(-167962954);
            p0 p0VarV = V(n3Var, p0Var, h0Var, (i10 & 14) | ((i10 >> 3) & org.objectweb.asm.w.Y1));
            h0Var.J();
            p0Var2 = p0VarV;
        } else {
            h0Var.N(-167961890);
            h0Var.J();
            p0Var2 = p0Var;
        }
        boolean z13 = (n0Var2.b().p() == null && p0Var2.c().p() == null) ? false : true;
        boolean z14 = (n0Var2.b().o() == null && p0Var2.c().o() == null) ? false : true;
        boolean z15 = (n0Var2.b().j() == null && p0Var2.c().j() == null) ? false : true;
        if (z14) {
            h0Var.N(-911488127);
            b4<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> b4VarN = v4.N(androidx.compose.ui.unit.r.f37255b);
            Object objR02 = h0Var.r0();
            if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = str + " slide";
                h0Var.h0(objR02);
            }
            n3.a aVarZ = y3.z(n3Var, b4VarN, (String) objR02, h0Var, (i10 & 14) | i5.R0, 0);
            h0Var.J();
            aVar = aVarZ;
        } else {
            h0Var.N(-911382324);
            h0Var.J();
            aVar = null;
        }
        if (z15) {
            h0Var.N(-911290533);
            b4<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> b4VarO = v4.O(androidx.compose.ui.unit.v.f37266b);
            Object objR03 = h0Var.r0();
            if (objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                objR03 = str + " shrink/expand";
                h0Var.h0(objR03);
            }
            n3.a aVarZ2 = y3.z(n3Var, b4VarO, (String) objR03, h0Var, (i10 & 14) | i5.R0, 0);
            h0Var.J();
            aVar2 = aVarZ2;
        } else {
            h0Var.N(-911179709);
            h0Var.J();
            aVar2 = null;
        }
        if (z15) {
            h0Var.N(-911106083);
            b4<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> b4VarN2 = v4.N(androidx.compose.ui.unit.r.f37255b);
            Object objR04 = h0Var.r0();
            if (objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                objR04 = str + " InterruptionHandlingOffset";
                h0Var.h0(objR04);
            }
            n3.a aVarZ3 = y3.z(n3Var, b4VarN2, (String) objR04, h0Var, (i10 & 14) | i5.R0, 0);
            h0Var.J();
            aVar3 = aVarZ3;
        } else {
            h0Var.N(-910935677);
            h0Var.J();
            aVar3 = null;
        }
        androidx.compose.animation.b0 b0VarJ2 = n0Var2.b().j();
        boolean z16 = ((b0VarJ2 == null || b0VarJ2.i()) && ((b0VarJ = p0Var2.c().j()) == null || b0VarJ.i()) && z15) ? false : true;
        d3 d3VarP = n0Var2.b().p();
        if (d3VarP == null || (cVarE = androidx.compose.ui.graphics.h2.E(d3VarP.h())) == null) {
            d3 d3VarP2 = n0Var2.b().p();
            if (d3VarP2 != null) {
                cVarE = androidx.compose.ui.graphics.h2.E(d3VarP2.j());
            } else {
                d3 d3VarP3 = p0Var2.c().p();
                cVarE = d3VarP3 != null ? androidx.compose.ui.graphics.h2.E(d3VarP3.h()) : null;
                if (cVarE == null) {
                    d3 d3VarP4 = p0Var2.c().p();
                    androidx.compose.ui.graphics.colorspace.c cVarE2 = d3VarP4 != null ? androidx.compose.ui.graphics.h2.E(d3VarP4.j()) : null;
                    cVarE = cVarE2 == null ? androidx.compose.ui.graphics.colorspace.k.f32281a.K() : cVarE2;
                }
            }
        }
        if (z13) {
            h0Var.N(-910409203);
            b4<androidx.compose.ui.graphics.h2, androidx.compose.animation.core.u> b4VarInvoke = androidx.compose.animation.c0.a(androidx.compose.ui.graphics.h2.f32494b).invoke(cVarE);
            Object objR05 = h0Var.r0();
            if (objR05 == androidx.compose.runtime.h0.f30440a.a()) {
                objR05 = str + " veil";
                h0Var.h0(objR05);
            }
            n3Var2 = n3Var;
            e3Var = new e3(n3Var2, y3.z(n3Var2, b4VarInvoke, (String) objR05, h0Var, (i10 & 14) | i5.R0, 0), n0Var2, p0Var2);
            h0Var.J();
        } else {
            n3Var2 = n3Var;
            h0Var.N(-910130296);
            h0Var.J();
            e3Var = androidx.compose.ui.g0.O;
        }
        androidx.compose.ui.g0 g0Var = e3Var;
        d3 d3VarP5 = n0Var2.b().p();
        boolean zI = (d3VarP5 == null && (d3VarP5 = p0Var2.c().p()) == null) ? false : d3VarP5.i();
        n0 n0Var3 = n0Var2;
        p0 p0Var3 = p0Var2;
        y0 y0VarF = f(n3Var2, n0Var3, p0Var3, str, h0Var, (i10 & 14) | ((i10 >> 6) & 7168));
        androidx.compose.ui.g0 g0Var2 = zI ? g0Var : androidx.compose.ui.g0.O;
        g0.a aVar4 = androidx.compose.ui.g0.O;
        boolean zP = h0Var.P(z16);
        if ((((57344 & i10) ^ 24576) <= 16384 || !h0Var.M(function02)) && (i10 & 24576) != 16384) {
            z11 = false;
        }
        boolean z17 = zP | z11;
        Object objR06 = h0Var.r0();
        if (z17 || objR06 == androidx.compose.runtime.h0.f30440a.a()) {
            objR06 = new k(z16, function02);
            h0Var.h0(objR06);
        }
        androidx.compose.ui.g0 g0VarW3 = g0Var2.w3(i3.c(aVar4, (Function1) objR06)).w3(new j0(n3Var, aVar2, aVar3, aVar, n0Var3, p0Var3, function02, y0VarF));
        if (zI) {
            g0Var = aVar4;
        }
        androidx.compose.ui.g0 g0VarW32 = g0VarW3.w3(g0Var);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return g0VarW32;
    }

    @a9
    @qd.l
    public static final n0 i(@qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> z0Var, @qd.l e.b bVar, boolean z10, @qd.l Function1<? super Integer, Integer> function1) {
        return k(z0Var, Q(bVar), z10, new m(function1));
    }

    public static /* synthetic */ n0 j(androidx.compose.animation.core.z0 z0Var, e.b bVar, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, androidx.compose.ui.unit.v.b(l5.e(androidx.compose.ui.unit.v.f37266b)), 1, null);
        }
        if ((i10 & 2) != 0) {
            bVar = androidx.compose.ui.e.f31990a.s();
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            function1 = l.f7326b;
        }
        return i(z0Var, bVar, z10, function1);
    }

    @a9
    @qd.l
    public static final n0 k(@qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> z0Var, @qd.l androidx.compose.ui.e eVar, boolean z10, @qd.l Function1<? super androidx.compose.ui.unit.v, androidx.compose.ui.unit.v> function1) {
        return new o0(new z2(null, null, new androidx.compose.animation.b0(eVar, function1, z0Var, z10), null, null, false, null, org.objectweb.asm.w.f117685j2, null));
    }

    public static /* synthetic */ n0 l(androidx.compose.animation.core.z0 z0Var, androidx.compose.ui.e eVar, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, androidx.compose.ui.unit.v.b(l5.e(androidx.compose.ui.unit.v.f37266b)), 1, null);
        }
        if ((i10 & 2) != 0) {
            eVar = androidx.compose.ui.e.f31990a.e();
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            function1 = n.f7328b;
        }
        return k(z0Var, eVar, z10, function1);
    }

    @a9
    @qd.l
    public static final n0 m(@qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> z0Var, @qd.l e.c cVar, boolean z10, @qd.l Function1<? super Integer, Integer> function1) {
        return k(z0Var, R(cVar), z10, new p(function1));
    }

    public static /* synthetic */ n0 n(androidx.compose.animation.core.z0 z0Var, e.c cVar, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, androidx.compose.ui.unit.v.b(l5.e(androidx.compose.ui.unit.v.f37266b)), 1, null);
        }
        if ((i10 & 2) != 0) {
            cVar = androidx.compose.ui.e.f31990a.a();
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            function1 = o.f7329b;
        }
        return m(z0Var, cVar, z10, function1);
    }

    @a9
    @qd.l
    public static final n0 o(@qd.l androidx.compose.animation.core.z0<Float> z0Var, float f10) {
        return new o0(new z2(new u0(f10, z0Var), null, null, null, null, false, null, 126, null));
    }

    public static /* synthetic */ n0 p(androidx.compose.animation.core.z0 z0Var, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, null, 5, null);
        }
        if ((i10 & 2) != 0) {
            f10 = 0.0f;
        }
        return o(z0Var, f10);
    }

    @a9
    @qd.l
    public static final p0 q(@qd.l androidx.compose.animation.core.z0<Float> z0Var, float f10) {
        return new q0(new z2(new u0(f10, z0Var), null, null, null, null, false, null, 126, null));
    }

    public static /* synthetic */ p0 r(androidx.compose.animation.core.z0 z0Var, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, null, 5, null);
        }
        if ((i10 & 2) != 0) {
            f10 = 0.0f;
        }
        return q(z0Var, f10);
    }

    @qd.m
    public static final <T extends a3> T s(@qd.l n0 n0Var, @qd.l b3<T> b3Var) {
        a3 a3Var = n0Var.b().k().get(b3Var);
        if (a3Var instanceof a3) {
            return (T) a3Var;
        }
        return null;
    }

    @qd.m
    public static final <T extends a3> T t(@qd.l p0 p0Var, @qd.l b3<T> b3Var) {
        a3 a3Var = p0Var.c().k().get(b3Var);
        if (a3Var instanceof a3) {
            return (T) a3Var;
        }
        return null;
    }

    @a9
    @qd.l
    public static final n0 u(@qd.l androidx.compose.animation.core.z0<Float> z0Var, float f10, long j10) {
        return new o0(new z2(null, null, null, new p1(f10, j10, z0Var, null), null, false, null, org.objectweb.asm.w.f117665f2, null));
    }

    public static n0 v(androidx.compose.animation.core.z0 z0Var, float f10, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, null, 5, null);
        }
        if ((i10 & 2) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            s5.f32902b.getClass();
            j10 = s5.f32903c;
        }
        return u(z0Var, f10, j10);
    }

    @a9
    @qd.l
    public static final p0 w(@qd.l androidx.compose.animation.core.z0<Float> z0Var, float f10, long j10) {
        return new q0(new z2(null, null, null, new p1(f10, j10, z0Var, null), null, false, null, org.objectweb.asm.w.f117665f2, null));
    }

    public static p0 x(androidx.compose.animation.core.z0 z0Var, float f10, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, null, 5, null);
        }
        if ((i10 & 2) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            s5.f32902b.getClass();
            j10 = s5.f32903c;
        }
        return w(z0Var, f10, j10);
    }

    @a9
    @qd.l
    public static final p0 y(@qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> z0Var, @qd.l e.b bVar, boolean z10, @qd.l Function1<? super Integer, Integer> function1) {
        return A(z0Var, Q(bVar), z10, new r(function1));
    }

    public static /* synthetic */ p0 z(androidx.compose.animation.core.z0 z0Var, e.b bVar, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, androidx.compose.ui.unit.v.b(l5.e(androidx.compose.ui.unit.v.f37266b)), 1, null);
        }
        if ((i10 & 2) != 0) {
            bVar = androidx.compose.ui.e.f31990a.s();
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            function1 = q.f7331b;
        }
        return y(z0Var, bVar, z10, function1);
    }
}