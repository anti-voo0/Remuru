.class public final Landroidx/compose/foundation/gestures/snapping/m;
.super Ljava/lang/Object;
.source "SnapFlingBehavior.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSnapFlingBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehaviorKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,476:1\n472#1,4:484\n472#1,4:488\n472#1,4:492\n75#2:477\n1047#3,6:478\n118#4:496\n*S KotlinDebug\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehaviorKt\n*L\n325#1:484,4\n370#1:488,4\n446#1:492,4\n232#1:477\n234#1:478,6\n432#1:496\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u001a1\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001ag\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u0018*\u00020\u000c2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f2!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0003\u00a2\u0006\u000c\u0008\u0013\u0012\u0008\u0008\u0014\u0012\u0004\u0008\u0008(\u0015\u0012\u0004\u0012\u00020\u00160\u0012H\u0082@\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001a*\u0010\u001e\u001a\u00028\u0000\"\u000e\u0008\u0000\u0010\u001c*\u0008\u0012\u0004\u0012\u00028\u00000\u001b*\u0008\u0012\u0004\u0012\u00028\u00000\u001dH\u0082\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a*\u0010 \u001a\u00028\u0000\"\u000e\u0008\u0000\u0010\u001c*\u0008\u0012\u0004\u0012\u00028\u00000\u001b*\u0008\u0012\u0004\u0012\u00028\u00000\u001dH\u0082\u0002\u00a2\u0006\u0004\u0008 \u0010\u001f\u001am\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u0018*\u00020\u000c2\u0006\u0010!\u001a\u00020\u00032\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\"2\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0003\u00a2\u0006\u000c\u0008\u0013\u0012\u0008\u0008\u0014\u0012\u0004\u0008\u0008(\u0015\u0012\u0004\u0012\u00020\u00160\u0012H\u0082@\u00a2\u0006\u0004\u0008$\u0010%\u001au\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u0018*\u00020\u000c2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\"2\u000c\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00052!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0003\u00a2\u0006\u000c\u0008\u0013\u0012\u0008\u0008\u0014\u0012\u0004\u0008\u0008(\u0015\u0012\u0004\u0012\u00020\u00160\u0012H\u0082@\u00a2\u0006\u0004\u0008(\u0010)\u001a\u001b\u0010+\u001a\u00020\u0003*\u00020\u00032\u0006\u0010*\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008+\u0010,\u001a\'\u00101\u001a\u00020\u00032\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u00081\u00102\u001a\u001e\u00106\u001a\u00020\u00162\u000c\u00105\u001a\u0008\u0012\u0004\u0012\u00020403H\u0082\u0008\u00a2\u0006\u0004\u00086\u00107\"\u001a\u0010=\u001a\u0002088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010<\"\u0014\u0010?\u001a\u00020\u00038\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008>\u0010:\"\u0014\u0010A\u001a\u00020\u00038\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008@\u0010:\"\u0014\u0010E\u001a\u00020B8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008C\u0010D\u00a8\u0006F"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/snapping/n;",
        "snapLayoutInfoProvider",
        "Landroidx/compose/animation/core/g0;",
        "",
        "decayAnimationSpec",
        "Landroidx/compose/animation/core/n;",
        "snapAnimationSpec",
        "Landroidx/compose/foundation/gestures/l5;",
        "t",
        "(Landroidx/compose/foundation/gestures/snapping/n;Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;)Landroidx/compose/foundation/gestures/l5;",
        "s",
        "(Landroidx/compose/foundation/gestures/snapping/n;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/l5;",
        "Landroidx/compose/foundation/gestures/d4;",
        "initialTargetOffset",
        "initialVelocity",
        "Landroidx/compose/foundation/gestures/snapping/b;",
        "Landroidx/compose/animation/core/r;",
        "animation",
        "Lkotlin/Function1;",
        "Lkotlin/ParameterName;",
        "name",
        "delta",
        "",
        "onAnimationStep",
        "Landroidx/compose/foundation/gestures/snapping/a;",
        "k",
        "(Landroidx/compose/foundation/gestures/d4;FFLandroidx/compose/foundation/gestures/snapping/b;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "T",
        "Lkotlin/ranges/ClosedFloatingPointRange;",
        "o",
        "(Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;",
        "p",
        "targetOffset",
        "Landroidx/compose/animation/core/p;",
        "animationState",
        "f",
        "(Landroidx/compose/foundation/gestures/d4;FLandroidx/compose/animation/core/p;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "cancelOffset",
        "animationSpec",
        "i",
        "(Landroidx/compose/foundation/gestures/d4;FFLandroidx/compose/animation/core/p;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "target",
        "n",
        "(FF)F",
        "Landroidx/compose/foundation/gestures/snapping/d;",
        "snappingOffset",
        "lowerBound",
        "upperBound",
        "l",
        "(IFF)F",
        "Lkotlin/Function0;",
        "",
        "generateMsg",
        "q",
        "(Lkotlin/jvm/functions/Function0;)V",
        "Landroidx/compose/ui/unit/i;",
        "a",
        "F",
        "r",
        "()F",
        "MinFlingVelocityDp",
        "b",
        "NoDistance",
        "c",
        "NoVelocity",
        "",
        "d",
        "Z",
        "DEBUG",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSnapFlingBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehaviorKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,476:1\n472#1,4:484\n472#1,4:488\n472#1,4:492\n75#2:477\n1047#3,6:478\n118#4:496\n*S KotlinDebug\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehaviorKt\n*L\n325#1:484,4\n370#1:488,4\n446#1:492,4\n232#1:477\n234#1:478,6\n432#1:496\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F

.field public static final b:F

.field public static final c:F

.field private static final d:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x190

    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/foundation/gestures/snapping/m;->a:F

    .line 6
    return-void
.end method

.method public static synthetic a(FLkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/d4;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/m;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/snapping/m;->j(FLkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/d4;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/m;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(FLkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/d4;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/m;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/snapping/m;->h(FLkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/d4;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/m;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(Landroidx/compose/foundation/gestures/d4;FLandroidx/compose/animation/core/p;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/snapping/m;->f(Landroidx/compose/foundation/gestures/d4;FLandroidx/compose/animation/core/p;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d(Landroidx/compose/foundation/gestures/d4;FFLandroidx/compose/animation/core/p;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/foundation/gestures/snapping/m;->i(Landroidx/compose/foundation/gestures/d4;FFLandroidx/compose/animation/core/p;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Landroidx/compose/foundation/gestures/d4;FFLandroidx/compose/foundation/gestures/snapping/b;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/snapping/m;->k(Landroidx/compose/foundation/gestures/d4;FFLandroidx/compose/foundation/gestures/snapping/b;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final f(Landroidx/compose/foundation/gestures/d4;FLandroidx/compose/animation/core/p;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/d4;",
            "F",
            "Landroidx/compose/animation/core/p<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;",
            "Landroidx/compose/animation/core/g0<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/snapping/a<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p5, Landroidx/compose/foundation/gestures/snapping/m$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, Landroidx/compose/foundation/gestures/snapping/m$a;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/gestures/snapping/m$a;->e:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/gestures/snapping/m$a;->e:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/snapping/m$a;

    .line 22
    invoke-direct {v0, p5}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p5, v0, Landroidx/compose/foundation/gestures/snapping/m$a;->d:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/gestures/snapping/m$a;->e:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget p1, v0, Landroidx/compose/foundation/gestures/snapping/m$a;->a:F

    .line 38
    iget-object p0, v0, Landroidx/compose/foundation/gestures/snapping/m$a;->c:Ljava/lang/Object;

    .line 40
    check-cast p0, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 42
    iget-object p2, v0, Landroidx/compose/foundation/gestures/snapping/m$a;->b:Ljava/lang/Object;

    .line 44
    check-cast p2, Landroidx/compose/animation/core/p;

    .line 46
    invoke-static {p5}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 49
    goto :goto_2

    .line 50
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    throw p0

    .line 58
    :cond_2
    invoke-static {p5}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 61
    new-instance p5, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 63
    invoke-direct {p5}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 66
    invoke-virtual {p2}, Landroidx/compose/animation/core/p;->M()Ljava/lang/Object;

    .line 69
    move-result-object v2

    .line 70
    check-cast v2, Ljava/lang/Number;

    .line 72
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 75
    move-result v2

    .line 76
    const/4 v4, 0x0

    .line 77
    cmpg-float v2, v2, v4

    .line 79
    if-nez v2, :cond_3

    .line 81
    move v2, v3

    .line 82
    goto :goto_1

    .line 83
    :cond_3
    const/4 v2, 0x0

    .line 84
    :goto_1
    xor-int/2addr v2, v3

    .line 85
    new-instance v4, Landroidx/compose/foundation/gestures/snapping/k;

    .line 87
    invoke-direct {v4, p1, p5, p0, p4}, Landroidx/compose/foundation/gestures/snapping/k;-><init>(FLkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/d4;Lkotlin/jvm/functions/Function1;)V

    .line 90
    iput-object p2, v0, Landroidx/compose/foundation/gestures/snapping/m$a;->b:Ljava/lang/Object;

    .line 92
    iput-object p5, v0, Landroidx/compose/foundation/gestures/snapping/m$a;->c:Ljava/lang/Object;

    .line 94
    iput p1, v0, Landroidx/compose/foundation/gestures/snapping/m$a;->a:F

    .line 96
    iput v3, v0, Landroidx/compose/foundation/gestures/snapping/m$a;->e:I

    .line 98
    invoke-static {p2, p3, v2, v4, v0}, Landroidx/compose/animation/core/h3;->y(Landroidx/compose/animation/core/p;Landroidx/compose/animation/core/g0;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 101
    move-result-object p0

    .line 102
    if-ne p0, v1, :cond_4

    .line 104
    return-object v1

    .line 105
    :cond_4
    move-object p0, p5

    .line 106
    :goto_2
    new-instance p3, Landroidx/compose/foundation/gestures/snapping/a;

    .line 108
    iget p0, p0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 110
    sub-float/2addr p1, p0

    .line 111
    new-instance p0, Ljava/lang/Float;

    .line 113
    invoke-direct {p0, p1}, Ljava/lang/Float;-><init>(F)V

    .line 116
    invoke-direct {p3, p0, p2}, Landroidx/compose/foundation/gestures/snapping/a;-><init>(Ljava/lang/Object;Landroidx/compose/animation/core/p;)V

    .line 119
    return-object p3
.end method

.method private static final g(Landroidx/compose/animation/core/m;Landroidx/compose/foundation/gestures/d4;Lkotlin/jvm/functions/Function1;F)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/m<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;",
            "Landroidx/compose/foundation/gestures/d4;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;F)V"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-interface {p1, p3}, Landroidx/compose/foundation/gestures/d4;->f(F)F

    .line 4
    move-result p1
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    goto :goto_0

    .line 6
    :catch_0
    invoke-virtual {p0}, Landroidx/compose/animation/core/m;->a()V

    .line 9
    const/4 p1, 0x0

    .line 10
    :goto_0
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 13
    move-result-object v0

    .line 14
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    sub-float/2addr p3, p1

    .line 18
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 21
    move-result p1

    .line 22
    const/high16 p2, 0x3f000000    # 0.5f

    .line 24
    cmpl-float p1, p1, p2

    .line 26
    if-lez p1, :cond_0

    .line 28
    invoke-virtual {p0}, Landroidx/compose/animation/core/m;->a()V

    .line 31
    :cond_0
    return-void
.end method

.method private static final h(FLkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/d4;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/m;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Number;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result v0

    .line 11
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 14
    move-result v0

    .line 15
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 18
    move-result v1

    .line 19
    cmpl-float v0, v0, v1

    .line 21
    if-ltz v0, :cond_0

    .line 23
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/lang/Number;

    .line 29
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 32
    move-result v0

    .line 33
    invoke-static {v0, p0}, Landroidx/compose/foundation/gestures/snapping/m;->n(FF)F

    .line 36
    move-result p0

    .line 37
    iget v0, p1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 39
    sub-float v0, p0, v0

    .line 41
    invoke-static {p4, p2, p3, v0}, Landroidx/compose/foundation/gestures/snapping/m;->g(Landroidx/compose/animation/core/m;Landroidx/compose/foundation/gestures/d4;Lkotlin/jvm/functions/Function1;F)V

    .line 44
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->a()V

    .line 47
    iput p0, p1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Ljava/lang/Number;

    .line 56
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 59
    move-result p0

    .line 60
    iget v0, p1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 62
    sub-float/2addr p0, v0

    .line 63
    invoke-static {p4, p2, p3, p0}, Landroidx/compose/foundation/gestures/snapping/m;->g(Landroidx/compose/animation/core/m;Landroidx/compose/foundation/gestures/d4;Lkotlin/jvm/functions/Function1;F)V

    .line 66
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 69
    move-result-object p0

    .line 70
    check-cast p0, Ljava/lang/Number;

    .line 72
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 75
    move-result p0

    .line 76
    iput p0, p1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 78
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    return-object p0
.end method

.method private static final i(Landroidx/compose/foundation/gestures/d4;FFLandroidx/compose/animation/core/p;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/d4;",
            "FF",
            "Landroidx/compose/animation/core/p<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/snapping/a<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p6

    .line 3
    instance-of v1, v0, Landroidx/compose/foundation/gestures/snapping/m$b;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Landroidx/compose/foundation/gestures/snapping/m$b;

    .line 10
    iget v2, v1, Landroidx/compose/foundation/gestures/snapping/m$b;->f:I

    .line 12
    const/high16 v3, -0x80000000

    .line 14
    and-int v4, v2, v3

    .line 16
    if-eqz v4, :cond_0

    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Landroidx/compose/foundation/gestures/snapping/m$b;->f:I

    .line 21
    :goto_0
    move-object v7, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance v1, Landroidx/compose/foundation/gestures/snapping/m$b;

    .line 25
    invoke-direct {v1, v0}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    iget-object v0, v7, Landroidx/compose/foundation/gestures/snapping/m$b;->e:Ljava/lang/Object;

    .line 31
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 33
    iget v2, v7, Landroidx/compose/foundation/gestures/snapping/m$b;->f:I

    .line 35
    const/4 v3, 0x1

    .line 36
    if-eqz v2, :cond_2

    .line 38
    if-ne v2, v3, :cond_1

    .line 40
    iget p0, v7, Landroidx/compose/foundation/gestures/snapping/m$b;->b:F

    .line 42
    iget p1, v7, Landroidx/compose/foundation/gestures/snapping/m$b;->a:F

    .line 44
    iget-object p2, v7, Landroidx/compose/foundation/gestures/snapping/m$b;->d:Ljava/lang/Object;

    .line 46
    check-cast p2, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 48
    iget-object v1, v7, Landroidx/compose/foundation/gestures/snapping/m$b;->c:Ljava/lang/Object;

    .line 50
    check-cast v1, Landroidx/compose/animation/core/p;

    .line 52
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 55
    move-object v0, v1

    .line 56
    goto :goto_3

    .line 57
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 59
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    throw p0

    .line 65
    :cond_2
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 68
    new-instance v0, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 70
    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 73
    invoke-virtual {p3}, Landroidx/compose/animation/core/p;->M()Ljava/lang/Object;

    .line 76
    move-result-object v2

    .line 77
    check-cast v2, Ljava/lang/Number;

    .line 79
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 82
    move-result v8

    .line 83
    new-instance v2, Ljava/lang/Float;

    .line 85
    invoke-direct {v2, p1}, Ljava/lang/Float;-><init>(F)V

    .line 88
    invoke-virtual {p3}, Landroidx/compose/animation/core/p;->M()Ljava/lang/Object;

    .line 91
    move-result-object v4

    .line 92
    check-cast v4, Ljava/lang/Number;

    .line 94
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 97
    move-result v4

    .line 98
    const/4 v5, 0x0

    .line 99
    cmpg-float v4, v4, v5

    .line 101
    if-nez v4, :cond_3

    .line 103
    move v4, v3

    .line 104
    goto :goto_2

    .line 105
    :cond_3
    const/4 v4, 0x0

    .line 106
    :goto_2
    xor-int/lit8 v5, v4, 0x1

    .line 108
    new-instance v6, Landroidx/compose/foundation/gestures/snapping/l;

    .line 110
    invoke-direct {v6, p2, v0, p0, p5}, Landroidx/compose/foundation/gestures/snapping/l;-><init>(FLkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/d4;Lkotlin/jvm/functions/Function1;)V

    .line 113
    iput-object p3, v7, Landroidx/compose/foundation/gestures/snapping/m$b;->c:Ljava/lang/Object;

    .line 115
    iput-object v0, v7, Landroidx/compose/foundation/gestures/snapping/m$b;->d:Ljava/lang/Object;

    .line 117
    iput p1, v7, Landroidx/compose/foundation/gestures/snapping/m$b;->a:F

    .line 119
    iput v8, v7, Landroidx/compose/foundation/gestures/snapping/m$b;->b:F

    .line 121
    iput v3, v7, Landroidx/compose/foundation/gestures/snapping/m$b;->f:I

    .line 123
    move-object v4, p4

    .line 124
    move-object v3, v2

    .line 125
    move-object v2, p3

    .line 126
    invoke-static/range {v2 .. v7}, Landroidx/compose/animation/core/h3;->C(Landroidx/compose/animation/core/p;Ljava/lang/Object;Landroidx/compose/animation/core/n;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 129
    move-result-object p0

    .line 130
    if-ne p0, v1, :cond_4

    .line 132
    return-object v1

    .line 133
    :cond_4
    move-object p2, v0

    .line 134
    move p0, v8

    .line 135
    move-object v0, p3

    .line 136
    :goto_3
    invoke-virtual {v0}, Landroidx/compose/animation/core/p;->M()Ljava/lang/Object;

    .line 139
    move-result-object v1

    .line 140
    check-cast v1, Ljava/lang/Number;

    .line 142
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 145
    move-result v1

    .line 146
    invoke-static {v1, p0}, Landroidx/compose/foundation/gestures/snapping/m;->n(FF)F

    .line 149
    move-result v2

    .line 150
    new-instance p0, Landroidx/compose/foundation/gestures/snapping/a;

    .line 152
    iget p2, p2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 154
    sub-float/2addr p1, p2

    .line 155
    new-instance p2, Ljava/lang/Float;

    .line 157
    invoke-direct {p2, p1}, Ljava/lang/Float;-><init>(F)V

    .line 160
    const/16 v8, 0x1d

    .line 162
    const/4 v9, 0x0

    .line 163
    const/4 v1, 0x0

    .line 164
    const-wide/16 v3, 0x0

    .line 166
    const-wide/16 v5, 0x0

    .line 168
    const/4 v7, 0x0

    .line 169
    invoke-static/range {v0 .. v9}, Landroidx/compose/animation/core/q;->g(Landroidx/compose/animation/core/p;FFJJZILjava/lang/Object;)Landroidx/compose/animation/core/p;

    .line 172
    move-result-object p1

    .line 173
    invoke-direct {p0, p2, p1}, Landroidx/compose/foundation/gestures/snapping/a;-><init>(Ljava/lang/Object;Landroidx/compose/animation/core/p;)V

    .line 176
    return-object p0
.end method

.method private static final j(FLkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/d4;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/m;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Number;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result v0

    .line 11
    invoke-static {v0, p0}, Landroidx/compose/foundation/gestures/snapping/m;->n(FF)F

    .line 14
    move-result p0

    .line 15
    iget v0, p1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 17
    sub-float v0, p0, v0

    .line 19
    :try_start_0
    invoke-interface {p2, v0}, Landroidx/compose/foundation/gestures/d4;->f(F)F

    .line 22
    move-result p2
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    goto :goto_0

    .line 24
    :catch_0
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->a()V

    .line 27
    const/4 p2, 0x0

    .line 28
    :goto_0
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 31
    move-result-object v1

    .line 32
    invoke-interface {p3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    sub-float/2addr v0, p2

    .line 36
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 39
    move-result p3

    .line 40
    const/high16 v0, 0x3f000000    # 0.5f

    .line 42
    cmpl-float p3, p3, v0

    .line 44
    if-gtz p3, :cond_0

    .line 46
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 49
    move-result-object p3

    .line 50
    check-cast p3, Ljava/lang/Number;

    .line 52
    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    .line 55
    move-result p3

    .line 56
    cmpg-float p0, p0, p3

    .line 58
    if-nez p0, :cond_0

    .line 60
    goto :goto_1

    .line 61
    :cond_0
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->a()V

    .line 64
    :goto_1
    iget p0, p1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 66
    add-float/2addr p0, p2

    .line 67
    iput p0, p1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 69
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    return-object p0
.end method

.method private static final k(Landroidx/compose/foundation/gestures/d4;FFLandroidx/compose/foundation/gestures/snapping/b;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/d4;",
            "FF",
            "Landroidx/compose/foundation/gestures/snapping/b<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/snapping/a<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    move v0, p2

    .line 2
    new-instance p2, Ljava/lang/Float;

    .line 4
    invoke-direct {p2, p1}, Ljava/lang/Float;-><init>(F)V

    .line 7
    move-object p1, p0

    .line 8
    move-object p0, p3

    .line 9
    new-instance p3, Ljava/lang/Float;

    .line 11
    invoke-direct {p3, v0}, Ljava/lang/Float;-><init>(F)V

    .line 14
    invoke-interface/range {p0 .. p5}, Landroidx/compose/foundation/gestures/snapping/b;->a(Landroidx/compose/foundation/gestures/d4;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static final l(IFF)F
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/gestures/snapping/d;->b:Landroidx/compose/foundation/gestures/snapping/d$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/foundation/gestures/snapping/d;->a()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-ne p0, v1, :cond_0

    .line 13
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 16
    move-result p0

    .line 17
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 20
    move-result v0

    .line 21
    cmpg-float p0, p0, v0

    .line 23
    if-gtz p0, :cond_3

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-static {}, Landroidx/compose/foundation/gestures/snapping/d;->b()I

    .line 32
    move-result v1

    .line 33
    if-ne p0, v1, :cond_1

    .line 35
    :goto_0
    move p1, p2

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    invoke-static {}, Landroidx/compose/foundation/gestures/snapping/d;->c()I

    .line 43
    move-result p2

    .line 44
    if-ne p0, p2, :cond_2

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    move p1, v2

    .line 48
    :cond_3
    :goto_1
    invoke-static {p1}, Landroidx/compose/foundation/gestures/snapping/m;->m(F)Z

    .line 51
    move-result p0

    .line 52
    if-eqz p0, :cond_4

    .line 54
    return p1

    .line 55
    :cond_4
    return v2
.end method

.method private static final m(F)Z
    .locals 1

    .prologue
    .line 1
    const/high16 v0, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 3
    cmpg-float v0, p0, v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/high16 v0, -0x800000    # Float.NEGATIVE_INFINITY

    .line 10
    cmpg-float p0, p0, v0

    .line 12
    if-nez p0, :cond_1

    .line 14
    :goto_0
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_1
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method private static final n(FF)F
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p1, v0

    .line 4
    if-nez v1, :cond_0

    .line 6
    return v0

    .line 7
    :cond_0
    cmpl-float v0, p1, v0

    .line 9
    if-lez v0, :cond_1

    .line 11
    cmpl-float v0, p0, p1

    .line 13
    if-lez v0, :cond_2

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    cmpg-float v0, p0, p1

    .line 18
    if-gez v0, :cond_2

    .line 20
    :goto_0
    return p1

    .line 21
    :cond_2
    return p0
.end method

.method private static final o(Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/lang/Comparable<",
            "-TT;>;>(",
            "Lkotlin/ranges/ClosedFloatingPointRange<",
            "TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final p(Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/lang/Comparable<",
            "-TT;>;>(",
            "Lkotlin/ranges/ClosedFloatingPointRange<",
            "TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final q(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final r()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/foundation/gestures/snapping/m;->a:F

    .line 3
    return v0
.end method

.method public static final s(Landroidx/compose/foundation/gestures/snapping/n;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/l5;
    .locals 5
    .param p0    # Landroidx/compose/foundation/gestures/snapping/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x29ae
        key = -0x728b520e
        startOffset = 0x277d
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior (SnapFlingBehavior.kt:230)"

    .line 9
    const v1, -0x728b520e

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 19
    move-result-object v0

    .line 20
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroidx/compose/ui/unit/e;

    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-static {p1, v1}, Landroidx/compose/animation/v2;->b(Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/g0;

    .line 30
    move-result-object v2

    .line 31
    and-int/lit8 v3, p2, 0xe

    .line 33
    xor-int/lit8 v3, v3, 0x6

    .line 35
    const/4 v4, 0x4

    .line 36
    if-le v3, v4, :cond_1

    .line 38
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 41
    move-result v3

    .line 42
    if-nez v3, :cond_2

    .line 44
    :cond_1
    and-int/lit8 p2, p2, 0x6

    .line 46
    if-ne p2, v4, :cond_3

    .line 48
    :cond_2
    const/4 v1, 0x1

    .line 49
    :cond_3
    invoke-interface {p1, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 52
    move-result p2

    .line 53
    or-int/2addr p2, v1

    .line 54
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 57
    move-result v0

    .line 58
    or-int/2addr p2, v0

    .line 59
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 62
    move-result-object v0

    .line 63
    if-nez p2, :cond_4

    .line 65
    sget-object p2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 67
    invoke-virtual {p2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 70
    move-result-object p2

    .line 71
    if-ne v0, p2, :cond_5

    .line 73
    :cond_4
    const/4 p2, 0x0

    .line 74
    const/4 v0, 0x0

    .line 75
    const/high16 v1, 0x43c80000    # 400.0f

    .line 77
    const/4 v3, 0x5

    .line 78
    invoke-static {p2, v1, v0, v3, v0}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 81
    move-result-object p2

    .line 82
    new-instance v0, Landroidx/compose/foundation/gestures/snapping/h;

    .line 84
    invoke-direct {v0, p0, v2, p2}, Landroidx/compose/foundation/gestures/snapping/h;-><init>(Landroidx/compose/foundation/gestures/snapping/n;Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;)V

    .line 87
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 90
    :cond_5
    check-cast v0, Landroidx/compose/foundation/gestures/l5;

    .line 92
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 95
    move-result p0

    .line 96
    if-eqz p0, :cond_6

    .line 98
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 101
    :cond_6
    return-object v0
.end method

.method public static final t(Landroidx/compose/foundation/gestures/snapping/n;Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;)Landroidx/compose/foundation/gestures/l5;
    .locals 1
    .param p0    # Landroidx/compose/foundation/gestures/snapping/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/animation/core/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/snapping/n;",
            "Landroidx/compose/animation/core/g0<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;)",
            "Landroidx/compose/foundation/gestures/l5;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/snapping/h;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/foundation/gestures/snapping/h;-><init>(Landroidx/compose/foundation/gestures/snapping/n;Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;)V

    .line 6
    return-object v0
.end method
