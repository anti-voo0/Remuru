.class public final Landroidx/compose/foundation/gestures/g6;
.super Ljava/lang/Object;
.source "TransformableState.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTransformableState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformableState.kt\nandroidx/compose/foundation/gestures/TransformableStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,704:1\n1047#2,6:705\n1047#2,6:711\n97#3,4:717\n97#3,4:721\n*S KotlinDebug\n*F\n+ 1 TransformableState.kt\nandroidx/compose/foundation/gestures/TransformableStateKt\n*L\n190#1:705,6\n213#1:711,6\n249#1:717,4\n402#1:721,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\\\u0010\u000b\u001a\u00020\n2K\u0010\t\u001aG\u0012\u0013\u0012\u00110\u0001\u00a2\u0006\u000c\u0008\u0002\u0012\u0008\u0008\u0003\u0012\u0004\u0008\u0008(\u0004\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\u000c\u0008\u0002\u0012\u0008\u0008\u0003\u0012\u0004\u0008\u0008(\u0006\u0012\u0013\u0012\u00110\u0001\u00a2\u0006\u000c\u0008\u0002\u0012\u0008\u0008\u0003\u0012\u0004\u0008\u0008(\u0007\u0012\u0004\u0012\u00020\u00080\u0000H\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001ao\u0010\u000f\u001a\u00020\n2`\u0010\t\u001a\\\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\u000c\u0008\u0002\u0012\u0008\u0008\u0003\u0012\u0004\u0008\u0008(\u000e\u0012\u0013\u0012\u00110\u0001\u00a2\u0006\u000c\u0008\u0002\u0012\u0008\u0008\u0003\u0012\u0004\u0008\u0008(\u0004\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\u000c\u0008\u0002\u0012\u0008\u0008\u0003\u0012\u0004\u0008\u0008(\u0006\u0012\u0013\u0012\u00110\u0001\u00a2\u0006\u000c\u0008\u0002\u0012\u0008\u0008\u0003\u0012\u0004\u0008\u0008(\u0007\u0012\u0004\u0012\u00020\u00080\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a\\\u0010\u0011\u001a\u00020\n2K\u0010\t\u001aG\u0012\u0013\u0012\u00110\u0001\u00a2\u0006\u000c\u0008\u0002\u0012\u0008\u0008\u0003\u0012\u0004\u0008\u0008(\u0004\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\u000c\u0008\u0002\u0012\u0008\u0008\u0003\u0012\u0004\u0008\u0008(\u0006\u0012\u0013\u0012\u00110\u0001\u00a2\u0006\u000c\u0008\u0002\u0012\u0008\u0008\u0003\u0012\u0004\u0008\u0008(\u0007\u0012\u0004\u0012\u00020\u00080\u0000H\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001aq\u0010\u0013\u001a\u00020\n2`\u0010\t\u001a\\\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\u000c\u0008\u0002\u0012\u0008\u0008\u0003\u0012\u0004\u0008\u0008(\u000e\u0012\u0013\u0012\u00110\u0001\u00a2\u0006\u000c\u0008\u0002\u0012\u0008\u0008\u0003\u0012\u0004\u0008\u0008(\u0004\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\u000c\u0008\u0002\u0012\u0008\u0008\u0003\u0012\u0004\u0008\u0008(\u0006\u0012\u0013\u0012\u00110\u0001\u00a2\u0006\u000c\u0008\u0002\u0012\u0008\u0008\u0003\u0012\u0004\u0008\u0008(\u0007\u0012\u0004\u0012\u00020\u00080\rH\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001a,\u0010\u0018\u001a\u00020\u0008*\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00012\u000e\u0008\u0002\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0016H\u0087@\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u001a6\u0010\u001a\u001a\u00020\u0008*\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00012\u000e\u0008\u0002\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00162\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001a,\u0010\u001d\u001a\u00020\u0008*\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00012\u000e\u0008\u0002\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0016H\u0087@\u00a2\u0006\u0004\u0008\u001d\u0010\u0019\u001a6\u0010\u001e\u001a\u00020\u0008*\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00012\u000e\u0008\u0002\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00162\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0004\u0008\u001e\u0010\u001b\u001a,\u0010 \u001a\u00020\u0008*\u00020\n2\u0006\u0010\u001f\u001a\u00020\u00052\u000e\u0008\u0002\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0016H\u0087@\u00a2\u0006\u0004\u0008 \u0010!\u001a6\u0010\"\u001a\u00020\u0008*\u00020\n2\u0006\u0010\u001f\u001a\u00020\u00052\u000e\u0008\u0002\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00162\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0004\u0008\"\u0010#\u001a\\\u0010)\u001a\u00020\u0008*\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00012\u000e\u0008\u0002\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00162\u000e\u0008\u0002\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00162\u000e\u0008\u0002\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0016H\u0087@\u00a2\u0006\u0004\u0008)\u0010*\u001af\u0010+\u001a\u00020\u0008*\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00012\u000e\u0008\u0002\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00162\u000e\u0008\u0002\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00162\u000e\u0008\u0002\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00162\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0004\u0008+\u0010,\u001a\u001c\u0010-\u001a\u00020\u0008*\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0001H\u0087@\u00a2\u0006\u0004\u0008-\u0010.\u001a&\u0010/\u001a\u00020\u0008*\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0004\u0008/\u00100\u001a\u001c\u00101\u001a\u00020\u0008*\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0001H\u0087@\u00a2\u0006\u0004\u00081\u0010.\u001a&\u00102\u001a\u00020\u0008*\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0004\u00082\u00100\u001a\u001c\u00103\u001a\u00020\u0008*\u00020\n2\u0006\u0010\u001f\u001a\u00020\u0005H\u0087@\u00a2\u0006\u0004\u00083\u00104\u001a&\u00105\u001a\u00020\u0008*\u00020\n2\u0006\u0010\u001f\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0004\u00085\u00106\u001a\u001e\u00109\u001a\u00020\u0008*\u00020\n2\u0008\u0008\u0002\u00108\u001a\u000207H\u0086@\u00a2\u0006\u0004\u00089\u0010:\"\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008<\u0010=\u00a8\u0006?"
    }
    d2 = {
        "Lkotlin/Function3;",
        "",
        "Lkotlin/ParameterName;",
        "name",
        "zoomChange",
        "Lo0/g;",
        "panChange",
        "rotationChange",
        "",
        "onTransformation",
        "Landroidx/compose/foundation/gestures/b6;",
        "d",
        "(Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/gestures/b6;",
        "Lkotlin/Function4;",
        "centroid",
        "e",
        "(Lkotlin/jvm/functions/Function4;)Landroidx/compose/foundation/gestures/b6;",
        "A",
        "(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/b6;",
        "B",
        "(Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/b6;",
        "zoomFactor",
        "Landroidx/compose/animation/core/n;",
        "animationSpec",
        "t",
        "(Landroidx/compose/foundation/gestures/b6;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "v",
        "(Landroidx/compose/foundation/gestures/b6;FLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "degrees",
        "p",
        "r",
        "offset",
        "l",
        "(Landroidx/compose/foundation/gestures/b6;JLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "n",
        "(Landroidx/compose/foundation/gestures/b6;JLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "panOffset",
        "rotationDegrees",
        "zoomAnimationSpec",
        "panAnimationSpec",
        "rotationAnimationSpec",
        "h",
        "(Landroidx/compose/foundation/gestures/b6;FJFLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "j",
        "(Landroidx/compose/foundation/gestures/b6;FJFLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "J",
        "(Landroidx/compose/foundation/gestures/b6;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "K",
        "(Landroidx/compose/foundation/gestures/b6;FJLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "E",
        "F",
        "z",
        "(Landroidx/compose/foundation/gestures/b6;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "x",
        "(Landroidx/compose/foundation/gestures/b6;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/foundation/z4;",
        "terminationPriority",
        "H",
        "(Landroidx/compose/foundation/gestures/b6;Landroidx/compose/foundation/z4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/foundation/gestures/d0;",
        "a",
        "Landroidx/compose/foundation/gestures/d0;",
        "ZeroAnimationVelocity",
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
        "SMAP\nTransformableState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformableState.kt\nandroidx/compose/foundation/gestures/TransformableStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,704:1\n1047#2,6:705\n1047#2,6:711\n97#3,4:717\n97#3,4:721\n*S KotlinDebug\n*F\n+ 1 TransformableState.kt\nandroidx/compose/foundation/gestures/TransformableStateKt\n*L\n190#1:705,6\n213#1:711,6\n249#1:717,4\n402#1:721,4\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/foundation/gestures/d0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/d0;

    .line 3
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Lo0/g;->c()J

    .line 11
    move-result-wide v2

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/gestures/d0;-><init>(FJFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    sput-object v0, Landroidx/compose/foundation/gestures/g6;->a:Landroidx/compose/foundation/gestures/d0;

    .line 20
    return-void
.end method

.method public static final A(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/b6;
    .locals 3
    .param p0    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2513
        key = 0x64386c11
        startOffset = 0x2439
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Ljava/lang/Float;",
            "-",
            "Lo0/g;",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/foundation/gestures/b6;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Prefer remembering a TransformableState with a onTransformation lambda that takes the centroid. This centroid (if specified) is the point at which zooming or rotation should happen around which allows for more natural transformations."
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
    const-string v0, "androidx.compose.foundation.gestures.rememberTransformableState (TransformableState.kt:189)"

    .line 9
    const v1, 0x64386c11

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    and-int/lit8 v0, p2, 0xe

    .line 18
    xor-int/lit8 v0, v0, 0x6

    .line 20
    const/4 v1, 0x0

    .line 21
    const/4 v2, 0x4

    .line 22
    if-le v0, v2, :cond_1

    .line 24
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_2

    .line 30
    :cond_1
    and-int/lit8 p2, p2, 0x6

    .line 32
    if-ne p2, v2, :cond_3

    .line 34
    :cond_2
    const/4 p2, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_3
    move p2, v1

    .line 37
    :goto_0
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 40
    move-result-object v0

    .line 41
    if-nez p2, :cond_4

    .line 43
    sget-object p2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 45
    invoke-virtual {p2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 48
    move-result-object p2

    .line 49
    if-ne v0, p2, :cond_5

    .line 51
    :cond_4
    new-instance v0, Landroidx/compose/foundation/gestures/e6;

    .line 53
    invoke-direct {v0, p0}, Landroidx/compose/foundation/gestures/e6;-><init>(Lkotlin/jvm/functions/Function3;)V

    .line 56
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 59
    :cond_5
    check-cast v0, Lkotlin/jvm/functions/Function4;

    .line 61
    invoke-static {v0, p1, v1}, Landroidx/compose/foundation/gestures/g6;->B(Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/b6;

    .line 64
    move-result-object p0

    .line 65
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 68
    move-result p1

    .line 69
    if-eqz p1, :cond_6

    .line 71
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 74
    :cond_6
    return-object p0
.end method

.method public static final B(Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/b6;
    .locals 3
    .param p0    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2a03
        key = -0x396c7d10
        startOffset = 0x28b5
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Lo0/g;",
            "-",
            "Ljava/lang/Float;",
            "-",
            "Lo0/g;",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/foundation/gestures/b6;"
        }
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
    const-string v0, "androidx.compose.foundation.gestures.rememberTransformableState (TransformableState.kt:210)"

    .line 9
    const v1, -0x396c7d10

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    and-int/lit8 p2, p2, 0xe

    .line 18
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/t8;->w(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 25
    move-result-object p2

    .line 26
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 28
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 31
    move-result-object v0

    .line 32
    if-ne p2, v0, :cond_1

    .line 34
    new-instance p2, Landroidx/compose/foundation/gestures/d6;

    .line 36
    invoke-direct {p2, p0}, Landroidx/compose/foundation/gestures/d6;-><init>(Landroidx/compose/runtime/d9;)V

    .line 39
    new-instance p0, Landroidx/compose/foundation/gestures/y0;

    .line 41
    invoke-direct {p0, p2}, Landroidx/compose/foundation/gestures/y0;-><init>(Lkotlin/jvm/functions/Function4;)V

    .line 44
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 47
    move-object p2, p0

    .line 48
    :cond_1
    check-cast p2, Landroidx/compose/foundation/gestures/b6;

    .line 50
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 53
    move-result p0

    .line 54
    if-eqz p0, :cond_2

    .line 56
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 59
    :cond_2
    return-object p2
.end method

.method private static final C(Lkotlin/jvm/functions/Function3;Lo0/g;FLo0/g;F)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 8
    move-result-object p2

    .line 9
    invoke-interface {p0, p1, p3, p2}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p0
.end method

.method private static final D(Landroidx/compose/runtime/d9;Lo0/g;FLo0/g;F)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lkotlin/jvm/functions/Function4;

    .line 7
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 10
    move-result-object p2

    .line 11
    invoke-static {p4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 14
    move-result-object p4

    .line 15
    invoke-interface {p0, p1, p2, p3, p4}, Lkotlin/jvm/functions/Function4;->H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p0
.end method

.method public static final E(Landroidx/compose/foundation/gestures/b6;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lo0/g;->b()J

    .line 9
    move-result-wide v0

    .line 10
    invoke-static {p0, p1, v0, v1, p2}, Landroidx/compose/foundation/gestures/g6;->F(Landroidx/compose/foundation/gestures/b6;FJLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    move-result-object p0

    .line 14
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 16
    if-ne p0, p1, :cond_0

    .line 18
    return-object p0

    .line 19
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    return-object p0
.end method

.method public static final F(Landroidx/compose/foundation/gestures/b6;FJLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .param p0    # Landroidx/compose/foundation/gestures/b6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/b6;",
            "FJ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v2, Landroidx/compose/foundation/gestures/g6$f;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v2, p2, p3, p1, v0}, Landroidx/compose/foundation/gestures/g6$f;-><init>(JFLkotlin/coroutines/Continuation;)V

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v3, p4

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/b6;->a(Landroidx/compose/foundation/gestures/b6;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 15
    move-result-object p0

    .line 16
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 18
    if-ne p0, p1, :cond_0

    .line 20
    return-object p0

    .line 21
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    return-object p0
.end method

.method public static G(Landroidx/compose/foundation/gestures/b6;FJLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x2

    .line 3
    if-eqz p5, :cond_0

    .line 5
    sget-object p2, Lo0/g;->b:Lo0/g$a;

    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Lo0/g;->b()J

    .line 13
    move-result-wide p2

    .line 14
    :cond_0
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/g6;->F(Landroidx/compose/foundation/gestures/b6;FJLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static final H(Landroidx/compose/foundation/gestures/b6;Landroidx/compose/foundation/z4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .param p0    # Landroidx/compose/foundation/gestures/b6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/z4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/b6;",
            "Landroidx/compose/foundation/z4;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/g6$g;

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 8
    invoke-interface {p0, p1, v0, p2}, Landroidx/compose/foundation/gestures/b6;->c(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 11
    move-result-object p0

    .line 12
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 14
    if-ne p0, p1, :cond_0

    .line 16
    return-object p0

    .line 17
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p0
.end method

.method public static synthetic I(Landroidx/compose/foundation/gestures/b6;Landroidx/compose/foundation/z4;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/foundation/z4;->Default:Landroidx/compose/foundation/z4;

    .line 7
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/g6;->H(Landroidx/compose/foundation/gestures/b6;Landroidx/compose/foundation/z4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final J(Landroidx/compose/foundation/gestures/b6;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lo0/g;->b()J

    .line 9
    move-result-wide v0

    .line 10
    invoke-static {p0, p1, v0, v1, p2}, Landroidx/compose/foundation/gestures/g6;->K(Landroidx/compose/foundation/gestures/b6;FJLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    move-result-object p0

    .line 14
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 16
    if-ne p0, p1, :cond_0

    .line 18
    return-object p0

    .line 19
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    return-object p0
.end method

.method public static final K(Landroidx/compose/foundation/gestures/b6;FJLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .param p0    # Landroidx/compose/foundation/gestures/b6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/b6;",
            "FJ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v2, Landroidx/compose/foundation/gestures/g6$h;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v2, p2, p3, p1, v0}, Landroidx/compose/foundation/gestures/g6$h;-><init>(JFLkotlin/coroutines/Continuation;)V

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v3, p4

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/b6;->a(Landroidx/compose/foundation/gestures/b6;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 15
    move-result-object p0

    .line 16
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 18
    if-ne p0, p1, :cond_0

    .line 20
    return-object p0

    .line 21
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    return-object p0
.end method

.method public static L(Landroidx/compose/foundation/gestures/b6;FJLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x2

    .line 3
    if-eqz p5, :cond_0

    .line 5
    sget-object p2, Lo0/g;->b:Lo0/g$a;

    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Lo0/g;->b()J

    .line 13
    move-result-wide p2

    .line 14
    :cond_0
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/g6;->K(Landroidx/compose/foundation/gestures/b6;FJLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static synthetic a(Lkotlin/jvm/functions/Function3;Lo0/g;FLo0/g;F)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/g6;->C(Lkotlin/jvm/functions/Function3;Lo0/g;FLo0/g;F)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function3;Lo0/g;FLo0/g;F)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/g6;->f(Lkotlin/jvm/functions/Function3;Lo0/g;FLo0/g;F)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/runtime/d9;Lo0/g;FLo0/g;F)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/g6;->D(Landroidx/compose/runtime/d9;Lo0/g;FLo0/g;F)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final d(Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/gestures/b6;
    .locals 1
    .param p0    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Ljava/lang/Float;",
            "-",
            "Lo0/g;",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/foundation/gestures/b6;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Prefer creating TransformableState with a onTransformation lambda that takes the centroid. This centroid (if specified) is the point at which zooming or rotation should happen around which allows for more natural transformations."
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/c6;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/foundation/gestures/c6;-><init>(Lkotlin/jvm/functions/Function3;)V

    .line 6
    new-instance p0, Landroidx/compose/foundation/gestures/y0;

    .line 8
    invoke-direct {p0, v0}, Landroidx/compose/foundation/gestures/y0;-><init>(Lkotlin/jvm/functions/Function4;)V

    .line 11
    return-object p0
.end method

.method public static final e(Lkotlin/jvm/functions/Function4;)Landroidx/compose/foundation/gestures/b6;
    .locals 1
    .param p0    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Lo0/g;",
            "-",
            "Ljava/lang/Float;",
            "-",
            "Lo0/g;",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/foundation/gestures/b6;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/y0;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/foundation/gestures/y0;-><init>(Lkotlin/jvm/functions/Function4;)V

    .line 6
    return-object v0
.end method

.method private static final f(Lkotlin/jvm/functions/Function3;Lo0/g;FLo0/g;F)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 8
    move-result-object p2

    .line 9
    invoke-interface {p0, p1, p3, p2}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p0
.end method

.method public static final synthetic g()Landroidx/compose/foundation/gestures/d0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/gestures/g6;->a:Landroidx/compose/foundation/gestures/d0;

    .line 3
    return-object v0
.end method

.method public static final h(Landroidx/compose/foundation/gestures/b6;FJFLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lo0/g;->b()J

    .line 9
    move-result-wide v9

    .line 10
    move-object v1, p0

    .line 11
    move v2, p1

    .line 12
    move-wide v3, p2

    .line 13
    move/from16 v5, p4

    .line 15
    move-object/from16 v6, p5

    .line 17
    move-object/from16 v7, p6

    .line 19
    move-object/from16 v8, p7

    .line 21
    move-object/from16 v11, p8

    .line 23
    invoke-static/range {v1 .. v11}, Landroidx/compose/foundation/gestures/g6;->j(Landroidx/compose/foundation/gestures/b6;FJFLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 26
    move-result-object p0

    .line 27
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    if-ne p0, p1, :cond_0

    .line 31
    return-object p0

    .line 32
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/foundation/gestures/b6;FJFLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    and-int/lit8 v0, p9, 0x8

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/compose/animation/core/s2;

    .line 7
    const/4 v5, 0x5

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    const/high16 v3, 0x43480000    # 200.0f

    .line 12
    const/4 v4, 0x0

    .line 13
    invoke-direct/range {v1 .. v6}, Landroidx/compose/animation/core/s2;-><init>(FFLjava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    move-object v7, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object/from16 v7, p5

    .line 20
    :goto_0
    and-int/lit8 v0, p9, 0x10

    .line 22
    if-eqz v0, :cond_1

    .line 24
    new-instance v1, Landroidx/compose/animation/core/s2;

    .line 26
    const/4 v5, 0x5

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v2, 0x0

    .line 29
    const/high16 v3, 0x43480000    # 200.0f

    .line 31
    const/4 v4, 0x0

    .line 32
    invoke-direct/range {v1 .. v6}, Landroidx/compose/animation/core/s2;-><init>(FFLjava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 35
    move-object v8, v1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move-object/from16 v8, p6

    .line 39
    :goto_1
    and-int/lit8 v0, p9, 0x20

    .line 41
    if-eqz v0, :cond_2

    .line 43
    new-instance v1, Landroidx/compose/animation/core/s2;

    .line 45
    const/4 v5, 0x5

    .line 46
    const/4 v6, 0x0

    .line 47
    const/4 v2, 0x0

    .line 48
    const/high16 v3, 0x43480000    # 200.0f

    .line 50
    const/4 v4, 0x0

    .line 51
    invoke-direct/range {v1 .. v6}, Landroidx/compose/animation/core/s2;-><init>(FFLjava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 54
    move-object v9, v1

    .line 55
    :goto_2
    move-object v2, p0

    .line 56
    move v3, p1

    .line 57
    move-wide v4, p2

    .line 58
    move v6, p4

    .line 59
    move-object/from16 v10, p8

    .line 61
    goto :goto_3

    .line 62
    :cond_2
    move-object/from16 v9, p7

    .line 64
    goto :goto_2

    .line 65
    :goto_3
    invoke-static/range {v2 .. v10}, Landroidx/compose/foundation/gestures/g6;->h(Landroidx/compose/foundation/gestures/b6;FJFLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 68
    move-result-object p0

    .line 69
    return-object p0
.end method

.method public static final j(Landroidx/compose/foundation/gestures/b6;FJFLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .param p0    # Landroidx/compose/foundation/gestures/b6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/b6;",
            "FJF",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/animation/core/n<",
            "Lo0/g;",
            ">;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 4
    if-lez v0, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    if-nez v0, :cond_1

    .line 11
    const-string v0, "zoom value should be greater than 0"

    .line 13
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 16
    :cond_1
    new-instance v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 18
    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 21
    new-instance v1, Landroidx/compose/foundation/gestures/d0;

    .line 23
    sget-object v2, Lo0/g;->b:Lo0/g$a;

    .line 25
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Lo0/g;->c()J

    .line 31
    move-result-wide v3

    .line 32
    const/4 v5, 0x0

    .line 33
    const/4 v6, 0x0

    .line 34
    const/high16 v2, 0x3f800000    # 1.0f

    .line 36
    invoke-direct/range {v1 .. v6}, Landroidx/compose/foundation/gestures/d0;-><init>(FJFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 39
    iput-object v1, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 41
    new-instance v2, Landroidx/compose/foundation/gestures/d0;

    .line 43
    const/4 v7, 0x0

    .line 44
    move v3, p1

    .line 45
    move-wide v4, p2

    .line 46
    move v6, p4

    .line 47
    invoke-direct/range {v2 .. v7}, Landroidx/compose/foundation/gestures/d0;-><init>(FJFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 50
    move-object p3, v2

    .line 51
    new-instance p4, Landroidx/compose/foundation/gestures/z0;

    .line 53
    invoke-direct {p4, p5, p6, p7}, Landroidx/compose/foundation/gestures/z0;-><init>(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;)V

    .line 56
    new-instance p1, Landroidx/compose/foundation/gestures/g6$a;

    .line 58
    const/4 p7, 0x0

    .line 59
    move-wide/from16 p5, p8

    .line 61
    move-object p2, v0

    .line 62
    invoke-direct/range {p1 .. p7}, Landroidx/compose/foundation/gestures/g6$a;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/gestures/d0;Landroidx/compose/foundation/gestures/z0;JLkotlin/coroutines/Continuation;)V

    .line 65
    const/4 v5, 0x1

    .line 66
    const/4 v6, 0x0

    .line 67
    const/4 v2, 0x0

    .line 68
    move-object v1, p0

    .line 69
    move-object v3, p1

    .line 70
    move-object/from16 v4, p10

    .line 72
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/gestures/b6;->a(Landroidx/compose/foundation/gestures/b6;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 75
    move-result-object p0

    .line 76
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 78
    if-ne p0, p1, :cond_2

    .line 80
    return-object p0

    .line 81
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    return-object p0
.end method

.method public static k(Landroidx/compose/foundation/gestures/b6;FJFLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    and-int/lit8 v0, p11, 0x8

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/compose/animation/core/s2;

    .line 7
    const/4 v5, 0x5

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    const/high16 v3, 0x43480000    # 200.0f

    .line 12
    const/4 v4, 0x0

    .line 13
    invoke-direct/range {v1 .. v6}, Landroidx/compose/animation/core/s2;-><init>(FFLjava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    move-object v7, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object/from16 v7, p5

    .line 20
    :goto_0
    and-int/lit8 v0, p11, 0x10

    .line 22
    if-eqz v0, :cond_1

    .line 24
    new-instance v1, Landroidx/compose/animation/core/s2;

    .line 26
    const/4 v5, 0x5

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v2, 0x0

    .line 29
    const/high16 v3, 0x43480000    # 200.0f

    .line 31
    const/4 v4, 0x0

    .line 32
    invoke-direct/range {v1 .. v6}, Landroidx/compose/animation/core/s2;-><init>(FFLjava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 35
    move-object v8, v1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move-object/from16 v8, p6

    .line 39
    :goto_1
    and-int/lit8 v0, p11, 0x20

    .line 41
    if-eqz v0, :cond_2

    .line 43
    new-instance v1, Landroidx/compose/animation/core/s2;

    .line 45
    const/4 v5, 0x5

    .line 46
    const/4 v6, 0x0

    .line 47
    const/4 v2, 0x0

    .line 48
    const/high16 v3, 0x43480000    # 200.0f

    .line 50
    const/4 v4, 0x0

    .line 51
    invoke-direct/range {v1 .. v6}, Landroidx/compose/animation/core/s2;-><init>(FFLjava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 54
    move-object v9, v1

    .line 55
    goto :goto_2

    .line 56
    :cond_2
    move-object/from16 v9, p7

    .line 58
    :goto_2
    and-int/lit8 v0, p11, 0x40

    .line 60
    if-eqz v0, :cond_3

    .line 62
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 64
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    invoke-static {}, Lo0/g;->b()J

    .line 70
    move-result-wide v0

    .line 71
    move-wide v10, v0

    .line 72
    :goto_3
    move-object v2, p0

    .line 73
    move v3, p1

    .line 74
    move-wide v4, p2

    .line 75
    move/from16 v6, p4

    .line 77
    move-object/from16 v12, p10

    .line 79
    goto :goto_4

    .line 80
    :cond_3
    move-wide/from16 v10, p8

    .line 82
    goto :goto_3

    .line 83
    :goto_4
    invoke-static/range {v2 .. v12}, Landroidx/compose/foundation/gestures/g6;->j(Landroidx/compose/foundation/gestures/b6;FJFLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 86
    move-result-object p0

    .line 87
    return-object p0
.end method

.method public static final l(Landroidx/compose/foundation/gestures/b6;JLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lo0/g;->b()J

    .line 9
    move-result-wide v5

    .line 10
    move-object v1, p0

    .line 11
    move-wide v2, p1

    .line 12
    move-object v4, p3

    .line 13
    move-object v7, p4

    .line 14
    invoke-static/range {v1 .. v7}, Landroidx/compose/foundation/gestures/g6;->n(Landroidx/compose/foundation/gestures/b6;JLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 17
    move-result-object p0

    .line 18
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 20
    if-ne p0, p1, :cond_0

    .line 22
    return-object p0

    .line 23
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method public static synthetic m(Landroidx/compose/foundation/gestures/b6;JLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x2

    .line 3
    if-eqz p5, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/animation/core/s2;

    .line 7
    const/4 v4, 0x5

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/high16 v2, 0x43480000    # 200.0f

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct/range {v0 .. v5}, Landroidx/compose/animation/core/s2;-><init>(FFLjava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    move-object p3, v0

    .line 17
    :cond_0
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/g6;->l(Landroidx/compose/foundation/gestures/b6;JLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static final n(Landroidx/compose/foundation/gestures/b6;JLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .param p0    # Landroidx/compose/foundation/gestures/b6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/b6;",
            "J",
            "Landroidx/compose/animation/core/n<",
            "Lo0/g;",
            ">;J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v1, Lkotlin/jvm/internal/Ref$LongRef;

    .line 3
    invoke-direct {v1}, Lkotlin/jvm/internal/Ref$LongRef;-><init>()V

    .line 6
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Lo0/g;->c()J

    .line 14
    move-result-wide v2

    .line 15
    iput-wide v2, v1, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 17
    new-instance v0, Landroidx/compose/foundation/gestures/g6$b;

    .line 19
    const/4 v7, 0x0

    .line 20
    move-wide v2, p1

    .line 21
    move-object v4, p3

    .line 22
    move-wide v5, p4

    .line 23
    invoke-direct/range {v0 .. v7}, Landroidx/compose/foundation/gestures/g6$b;-><init>(Lkotlin/jvm/internal/Ref$LongRef;JLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)V

    .line 26
    move-object p2, v0

    .line 27
    const/4 p4, 0x1

    .line 28
    const/4 p5, 0x0

    .line 29
    const/4 p1, 0x0

    .line 30
    move-object p3, p6

    .line 31
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/b6;->a(Landroidx/compose/foundation/gestures/b6;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 34
    move-result-object p0

    .line 35
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 37
    if-ne p0, p1, :cond_0

    .line 39
    return-object p0

    .line 40
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    return-object p0
.end method

.method public static o(Landroidx/compose/foundation/gestures/b6;JLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p8, p7, 0x2

    .line 3
    if-eqz p8, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/animation/core/s2;

    .line 7
    const/4 v4, 0x5

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/high16 v2, 0x43480000    # 200.0f

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct/range {v0 .. v5}, Landroidx/compose/animation/core/s2;-><init>(FFLjava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    move-object p3, v0

    .line 17
    :cond_0
    and-int/lit8 p7, p7, 0x4

    .line 19
    if-eqz p7, :cond_1

    .line 21
    sget-object p4, Lo0/g;->b:Lo0/g$a;

    .line 23
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Lo0/g;->b()J

    .line 29
    move-result-wide p4

    .line 30
    :cond_1
    invoke-static/range {p0 .. p6}, Landroidx/compose/foundation/gestures/g6;->n(Landroidx/compose/foundation/gestures/b6;JLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static final p(Landroidx/compose/foundation/gestures/b6;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lo0/g;->b()J

    .line 9
    move-result-wide v4

    .line 10
    move-object v1, p0

    .line 11
    move v2, p1

    .line 12
    move-object v3, p2

    .line 13
    move-object v6, p3

    .line 14
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/gestures/g6;->r(Landroidx/compose/foundation/gestures/b6;FLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 17
    move-result-object p0

    .line 18
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 20
    if-ne p0, p1, :cond_0

    .line 22
    return-object p0

    .line 23
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method public static synthetic q(Landroidx/compose/foundation/gestures/b6;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/animation/core/s2;

    .line 7
    const/4 v4, 0x5

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/high16 v2, 0x43480000    # 200.0f

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct/range {v0 .. v5}, Landroidx/compose/animation/core/s2;-><init>(FFLjava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    move-object p2, v0

    .line 17
    :cond_0
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/g6;->p(Landroidx/compose/foundation/gestures/b6;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static final r(Landroidx/compose/foundation/gestures/b6;FLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .param p0    # Landroidx/compose/foundation/gestures/b6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/b6;",
            "F",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v1, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 3
    invoke-direct {v1}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 6
    new-instance v0, Landroidx/compose/foundation/gestures/g6$c;

    .line 8
    const/4 v6, 0x0

    .line 9
    move v2, p1

    .line 10
    move-object v3, p2

    .line 11
    move-wide v4, p3

    .line 12
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/gestures/g6$c;-><init>(Lkotlin/jvm/internal/Ref$FloatRef;FLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)V

    .line 15
    move-object p2, v0

    .line 16
    const/4 p4, 0x1

    .line 17
    move-object p3, p5

    .line 18
    const/4 p5, 0x0

    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/b6;->a(Landroidx/compose/foundation/gestures/b6;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 23
    move-result-object p0

    .line 24
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 26
    if-ne p0, p1, :cond_0

    .line 28
    return-object p0

    .line 29
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p0
.end method

.method public static s(Landroidx/compose/foundation/gestures/b6;FLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x2

    .line 3
    if-eqz p7, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/animation/core/s2;

    .line 7
    const/4 v4, 0x5

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/high16 v2, 0x43480000    # 200.0f

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct/range {v0 .. v5}, Landroidx/compose/animation/core/s2;-><init>(FFLjava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    move-object p2, v0

    .line 17
    :cond_0
    and-int/lit8 p6, p6, 0x4

    .line 19
    if-eqz p6, :cond_1

    .line 21
    sget-object p3, Lo0/g;->b:Lo0/g$a;

    .line 23
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Lo0/g;->b()J

    .line 29
    move-result-wide p3

    .line 30
    :cond_1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/g6;->r(Landroidx/compose/foundation/gestures/b6;FLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static final t(Landroidx/compose/foundation/gestures/b6;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lo0/g;->b()J

    .line 9
    move-result-wide v4

    .line 10
    move-object v1, p0

    .line 11
    move v2, p1

    .line 12
    move-object v3, p2

    .line 13
    move-object v6, p3

    .line 14
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/gestures/g6;->v(Landroidx/compose/foundation/gestures/b6;FLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 17
    move-result-object p0

    .line 18
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 20
    if-ne p0, p1, :cond_0

    .line 22
    return-object p0

    .line 23
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method public static synthetic u(Landroidx/compose/foundation/gestures/b6;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/animation/core/s2;

    .line 7
    const/4 v4, 0x5

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/high16 v2, 0x43480000    # 200.0f

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct/range {v0 .. v5}, Landroidx/compose/animation/core/s2;-><init>(FFLjava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    move-object p2, v0

    .line 17
    :cond_0
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/g6;->t(Landroidx/compose/foundation/gestures/b6;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static final v(Landroidx/compose/foundation/gestures/b6;FLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .param p0    # Landroidx/compose/foundation/gestures/b6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/b6;",
            "F",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 4
    if-lez v0, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    if-nez v0, :cond_1

    .line 11
    const-string v0, "zoom value should be greater than 0"

    .line 13
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 16
    :cond_1
    new-instance v2, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 18
    invoke-direct {v2}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 21
    const/high16 v0, 0x3f800000    # 1.0f

    .line 23
    iput v0, v2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 25
    new-instance v1, Landroidx/compose/foundation/gestures/g6$d;

    .line 27
    const/4 v7, 0x0

    .line 28
    move v3, p1

    .line 29
    move-object v4, p2

    .line 30
    move-wide v5, p3

    .line 31
    invoke-direct/range {v1 .. v7}, Landroidx/compose/foundation/gestures/g6$d;-><init>(Lkotlin/jvm/internal/Ref$FloatRef;FLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)V

    .line 34
    move-object p2, v1

    .line 35
    const/4 p4, 0x1

    .line 36
    move-object p3, p5

    .line 37
    const/4 p5, 0x0

    .line 38
    const/4 p1, 0x0

    .line 39
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/b6;->a(Landroidx/compose/foundation/gestures/b6;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 42
    move-result-object p0

    .line 43
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 45
    if-ne p0, p1, :cond_2

    .line 47
    return-object p0

    .line 48
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    return-object p0
.end method

.method public static w(Landroidx/compose/foundation/gestures/b6;FLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x2

    .line 3
    if-eqz p7, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/animation/core/s2;

    .line 7
    const/4 v4, 0x5

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/high16 v2, 0x43480000    # 200.0f

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct/range {v0 .. v5}, Landroidx/compose/animation/core/s2;-><init>(FFLjava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    move-object p2, v0

    .line 17
    :cond_0
    and-int/lit8 p6, p6, 0x4

    .line 19
    if-eqz p6, :cond_1

    .line 21
    sget-object p3, Lo0/g;->b:Lo0/g$a;

    .line 23
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Lo0/g;->b()J

    .line 29
    move-result-wide p3

    .line 30
    :cond_1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/g6;->v(Landroidx/compose/foundation/gestures/b6;FLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static final x(Landroidx/compose/foundation/gestures/b6;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .param p0    # Landroidx/compose/foundation/gestures/b6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/b6;",
            "JJ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/g6$e;

    .line 3
    const/4 v5, 0x0

    .line 4
    move-wide v3, p1

    .line 5
    move-wide v1, p3

    .line 6
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/gestures/g6$e;-><init>(JJLkotlin/coroutines/Continuation;)V

    .line 9
    move-object p2, v0

    .line 10
    const/4 p4, 0x1

    .line 11
    move-object p3, p5

    .line 12
    const/4 p5, 0x0

    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/b6;->a(Landroidx/compose/foundation/gestures/b6;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 17
    move-result-object p0

    .line 18
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 20
    if-ne p0, p1, :cond_0

    .line 22
    return-object p0

    .line 23
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method public static y(Landroidx/compose/foundation/gestures/b6;JJLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p6, p6, 0x2

    .line 3
    if-eqz p6, :cond_0

    .line 5
    sget-object p3, Lo0/g;->b:Lo0/g$a;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Lo0/g;->b()J

    .line 13
    move-result-wide p3

    .line 14
    :cond_0
    move-object v0, p0

    .line 15
    move-wide v1, p1

    .line 16
    move-wide v3, p3

    .line 17
    move-object v5, p5

    .line 18
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/g6;->x(Landroidx/compose/foundation/gestures/b6;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static final z(Landroidx/compose/foundation/gestures/b6;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lo0/g;->b()J

    .line 9
    move-result-wide v4

    .line 10
    move-object v1, p0

    .line 11
    move-wide v2, p1

    .line 12
    move-object v6, p3

    .line 13
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/gestures/g6;->x(Landroidx/compose/foundation/gestures/b6;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 16
    move-result-object p0

    .line 17
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 19
    if-ne p0, p1, :cond_0

    .line 21
    return-object p0

    .line 22
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    return-object p0
.end method
