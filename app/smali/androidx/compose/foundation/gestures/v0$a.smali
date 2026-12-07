.class final Landroidx/compose/foundation/gestures/v0$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "Scrollable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/v0;->a(Landroidx/compose/foundation/gestures/d4;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/r0;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ljava/lang/Float;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lkotlinx/coroutines/r0;",
        "",
        "<anonymous>",
        "(Lkotlinx/coroutines/r0;)F"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2"
    f = "Scrollable.kt"
    i = {
        0x0,
        0x0
    }
    l = {
        0x437
    }
    m = "invokeSuspend"
    n = {
        "velocityLeft",
        "animationState"
    }
    s = {
        "L$0",
        "L$1"
    }
    v = 0x1
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:I

.field final synthetic d:F

.field final synthetic e:Landroidx/compose/foundation/gestures/v0;

.field final synthetic f:Landroidx/compose/foundation/gestures/d4;


# direct methods
.method constructor <init>(FLandroidx/compose/foundation/gestures/v0;Landroidx/compose/foundation/gestures/d4;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Landroidx/compose/foundation/gestures/v0;",
            "Landroidx/compose/foundation/gestures/d4;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/v0$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/gestures/v0$a;->d:F

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/v0$a;->e:Landroidx/compose/foundation/gestures/v0;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/gestures/v0$a;->f:Landroidx/compose/foundation/gestures/d4;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method

.method public static synthetic j(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/d4;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/v0;Landroidx/compose/animation/core/m;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/v0$a;->n(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/d4;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/v0;Landroidx/compose/animation/core/m;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/d4;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/v0;Landroidx/compose/animation/core/m;)Lkotlin/Unit;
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
    iget v1, p0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 13
    sub-float/2addr v0, v1

    .line 14
    invoke-interface {p1, v0}, Landroidx/compose/foundation/gestures/d4;->f(F)F

    .line 17
    move-result p1

    .line 18
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Ljava/lang/Number;

    .line 24
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 27
    move-result v1

    .line 28
    iput v1, p0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 30
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->h()Ljava/lang/Object;

    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Ljava/lang/Number;

    .line 36
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 39
    move-result p0

    .line 40
    iput p0, p2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 42
    sub-float/2addr v0, p1

    .line 43
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 46
    move-result p0

    .line 47
    const/high16 p1, 0x3f000000    # 0.5f

    .line 49
    cmpl-float p0, p0, p1

    .line 51
    if-lez p0, :cond_0

    .line 53
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->a()V

    .line 56
    :cond_0
    invoke-virtual {p3}, Landroidx/compose/foundation/gestures/v0;->f()I

    .line 59
    move-result p0

    .line 60
    add-int/lit8 p0, p0, 0x1

    .line 62
    invoke-virtual {p3, p0}, Landroidx/compose/foundation/gestures/v0;->g(I)V

    .line 65
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Landroidx/compose/foundation/gestures/v0$a;

    .line 3
    iget v0, p0, Landroidx/compose/foundation/gestures/v0$a;->d:F

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/gestures/v0$a;->e:Landroidx/compose/foundation/gestures/v0;

    .line 7
    iget-object v2, p0, Landroidx/compose/foundation/gestures/v0$a;->f:Landroidx/compose/foundation/gestures/d4;

    .line 9
    invoke-direct {p1, v0, v1, v2, p2}, Landroidx/compose/foundation/gestures/v0$a;-><init>(FLandroidx/compose/foundation/gestures/v0;Landroidx/compose/foundation/gestures/d4;Lkotlin/coroutines/Continuation;)V

    .line 12
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/v0$a;->l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v4, p0

    .line 3
    sget-object v7, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v0, v4, Landroidx/compose/foundation/gestures/v0$a;->c:I

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_1

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    iget-object v0, v4, Landroidx/compose/foundation/gestures/v0$a;->b:Ljava/lang/Object;

    .line 14
    check-cast v0, Landroidx/compose/animation/core/p;

    .line 16
    iget-object v1, v4, Landroidx/compose/foundation/gestures/v0$a;->a:Ljava/lang/Object;

    .line 18
    check-cast v1, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 20
    :try_start_0
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2

    .line 23
    goto/16 :goto_2

    .line 25
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 27
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    throw v0

    .line 33
    :cond_1
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 36
    iget v0, v4, Landroidx/compose/foundation/gestures/v0$a;->d:F

    .line 38
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 41
    move-result v0

    .line 42
    const/high16 v2, 0x3f800000    # 1.0f

    .line 44
    cmpl-float v0, v0, v2

    .line 46
    if-lez v0, :cond_3

    .line 48
    new-instance v8, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 50
    invoke-direct {v8}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 53
    iget v0, v4, Landroidx/compose/foundation/gestures/v0$a;->d:F

    .line 55
    iput v0, v8, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 57
    new-instance v0, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 59
    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 62
    iget v10, v4, Landroidx/compose/foundation/gestures/v0$a;->d:F

    .line 64
    const/16 v16, 0x1c

    .line 66
    const/16 v17, 0x0

    .line 68
    const/4 v9, 0x0

    .line 69
    const-wide/16 v11, 0x0

    .line 71
    const-wide/16 v13, 0x0

    .line 73
    const/4 v15, 0x0

    .line 74
    invoke-static/range {v9 .. v17}, Landroidx/compose/animation/core/q;->c(FFJJZILjava/lang/Object;)Landroidx/compose/animation/core/p;

    .line 77
    move-result-object v2

    .line 78
    :try_start_1
    iget-object v3, v4, Landroidx/compose/foundation/gestures/v0$a;->e:Landroidx/compose/foundation/gestures/v0;

    .line 80
    invoke-static {v3}, Landroidx/compose/foundation/gestures/v0;->e(Landroidx/compose/foundation/gestures/v0;)Landroidx/compose/animation/core/g0;

    .line 83
    move-result-object v3

    .line 84
    iget-object v5, v4, Landroidx/compose/foundation/gestures/v0$a;->f:Landroidx/compose/foundation/gestures/d4;

    .line 86
    iget-object v6, v4, Landroidx/compose/foundation/gestures/v0$a;->e:Landroidx/compose/foundation/gestures/v0;

    .line 88
    move-object v9, v3

    .line 89
    new-instance v3, Landroidx/compose/foundation/gestures/u0;

    .line 91
    invoke-direct {v3, v0, v5, v8, v6}, Landroidx/compose/foundation/gestures/u0;-><init>(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/d4;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/v0;)V

    .line 94
    iput-object v8, v4, Landroidx/compose/foundation/gestures/v0$a;->a:Ljava/lang/Object;

    .line 96
    iput-object v2, v4, Landroidx/compose/foundation/gestures/v0$a;->b:Ljava/lang/Object;

    .line 98
    iput v1, v4, Landroidx/compose/foundation/gestures/v0$a;->c:I
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1

    .line 100
    move-object v0, v2

    .line 101
    const/4 v2, 0x0

    .line 102
    const/4 v5, 0x2

    .line 103
    const/4 v6, 0x0

    .line 104
    move-object v1, v9

    .line 105
    :try_start_2
    invoke-static/range {v0 .. v6}, Landroidx/compose/animation/core/h3;->z(Landroidx/compose/animation/core/p;Landroidx/compose/animation/core/g0;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 108
    move-result-object v0
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    .line 109
    if-ne v0, v7, :cond_2

    .line 111
    return-object v7

    .line 112
    :cond_2
    move-object v1, v8

    .line 113
    goto :goto_2

    .line 114
    :catch_0
    :goto_0
    move-object v1, v8

    .line 115
    goto :goto_1

    .line 116
    :catch_1
    move-object v0, v2

    .line 117
    goto :goto_0

    .line 118
    :catch_2
    :goto_1
    invoke-virtual {v0}, Landroidx/compose/animation/core/p;->M()Ljava/lang/Object;

    .line 121
    move-result-object v0

    .line 122
    check-cast v0, Ljava/lang/Number;

    .line 124
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 127
    move-result v0

    .line 128
    iput v0, v1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 130
    :goto_2
    iget v0, v1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 132
    goto :goto_3

    .line 133
    :cond_3
    iget v0, v4, Landroidx/compose/foundation/gestures/v0$a;->d:F

    .line 135
    :goto_3
    new-instance v1, Ljava/lang/Float;

    .line 137
    invoke-direct {v1, v0}, Ljava/lang/Float;-><init>(F)V

    .line 140
    return-object v1
.end method

.method public final l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Float;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/v0$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/v0$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/v0$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
