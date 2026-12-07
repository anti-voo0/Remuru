.class final Landroidx/compose/foundation/gestures/g6$d;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TransformableState.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/g6;->v(Landroidx/compose/foundation/gestures/b6;FLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/foundation/gestures/u5;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/u5;",
        "",
        "<anonymous>",
        "(Landroidx/compose/foundation/gestures/u5;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.gestures.TransformableStateKt$animateZoomBy$4"
    f = "TransformableState.kt"
    i = {}
    l = {
        0xfc
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Lkotlin/jvm/internal/Ref$FloatRef;

.field final synthetic d:F

.field final synthetic e:Landroidx/compose/animation/core/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic f:J


# direct methods
.method constructor <init>(Lkotlin/jvm/internal/Ref$FloatRef;FLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/Ref$FloatRef;",
            "F",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/g6$d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/g6$d;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 3
    iput p2, p0, Landroidx/compose/foundation/gestures/g6$d;->d:F

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/gestures/g6$d;->e:Landroidx/compose/animation/core/n;

    .line 7
    iput-wide p4, p0, Landroidx/compose/foundation/gestures/g6$d;->f:J

    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p6}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    return-void
.end method

.method public static synthetic j(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/u5;JLandroidx/compose/animation/core/m;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/g6$d;->n(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/u5;JLandroidx/compose/animation/core/m;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/u5;JLandroidx/compose/animation/core/m;)Lkotlin/Unit;
    .locals 10

    .prologue
    .line 1
    iget v0, p0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 3
    const/4 v1, 0x0

    .line 4
    cmpg-float v0, v0, v1

    .line 6
    if-nez v0, :cond_0

    .line 8
    const/high16 v0, 0x3f800000    # 1.0f

    .line 10
    :goto_0
    move v4, v0

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/Number;

    .line 18
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 21
    move-result v0

    .line 22
    iget v1, p0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 24
    div-float/2addr v0, v1

    .line 25
    goto :goto_0

    .line 26
    :goto_1
    const-wide/16 v5, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    const/16 v8, 0xc

    .line 31
    const/4 v9, 0x0

    .line 32
    move-object v1, p1

    .line 33
    move-wide v2, p2

    .line 34
    invoke-static/range {v1 .. v9}, Landroidx/compose/foundation/gestures/u5;->d(Landroidx/compose/foundation/gestures/u5;JFJFILjava/lang/Object;)V

    .line 37
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Ljava/lang/Number;

    .line 43
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 46
    move-result p1

    .line 47
    iput p1, p0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 49
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Landroidx/compose/foundation/gestures/g6$d;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/g6$d;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 5
    iget v2, p0, Landroidx/compose/foundation/gestures/g6$d;->d:F

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/gestures/g6$d;->e:Landroidx/compose/animation/core/n;

    .line 9
    iget-wide v4, p0, Landroidx/compose/foundation/gestures/g6$d;->f:J

    .line 11
    move-object v6, p2

    .line 12
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/gestures/g6$d;-><init>(Lkotlin/jvm/internal/Ref$FloatRef;FLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)V

    .line 15
    iput-object p1, v0, Landroidx/compose/foundation/gestures/g6$d;->b:Ljava/lang/Object;

    .line 17
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/gestures/u5;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/g6$d;->l(Landroidx/compose/foundation/gestures/u5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v5, p0

    .line 3
    sget-object v8, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v0, v5, Landroidx/compose/foundation/gestures/g6$d;->a:I

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_1

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 18
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    throw v0

    .line 24
    :cond_1
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 27
    iget-object v0, v5, Landroidx/compose/foundation/gestures/g6$d;->b:Ljava/lang/Object;

    .line 29
    check-cast v0, Landroidx/compose/foundation/gestures/u5;

    .line 31
    iget-object v2, v5, Landroidx/compose/foundation/gestures/g6$d;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 33
    iget v9, v2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 35
    const/16 v16, 0x1e

    .line 37
    const/16 v17, 0x0

    .line 39
    const/4 v10, 0x0

    .line 40
    const-wide/16 v11, 0x0

    .line 42
    const-wide/16 v13, 0x0

    .line 44
    const/4 v15, 0x0

    .line 45
    invoke-static/range {v9 .. v17}, Landroidx/compose/animation/core/q;->c(FFJJZILjava/lang/Object;)Landroidx/compose/animation/core/p;

    .line 48
    move-result-object v2

    .line 49
    iget v3, v5, Landroidx/compose/foundation/gestures/g6$d;->d:F

    .line 51
    new-instance v4, Ljava/lang/Float;

    .line 53
    invoke-direct {v4, v3}, Ljava/lang/Float;-><init>(F)V

    .line 56
    move-object v3, v2

    .line 57
    iget-object v2, v5, Landroidx/compose/foundation/gestures/g6$d;->e:Landroidx/compose/animation/core/n;

    .line 59
    iget-object v6, v5, Landroidx/compose/foundation/gestures/g6$d;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 61
    iget-wide v9, v5, Landroidx/compose/foundation/gestures/g6$d;->f:J

    .line 63
    move-object v7, v4

    .line 64
    new-instance v4, Landroidx/compose/foundation/gestures/j6;

    .line 66
    invoke-direct {v4, v6, v0, v9, v10}, Landroidx/compose/foundation/gestures/j6;-><init>(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/u5;J)V

    .line 69
    iput v1, v5, Landroidx/compose/foundation/gestures/g6$d;->a:I

    .line 71
    move-object v0, v3

    .line 72
    const/4 v3, 0x0

    .line 73
    const/4 v6, 0x4

    .line 74
    move-object v1, v7

    .line 75
    const/4 v7, 0x0

    .line 76
    invoke-static/range {v0 .. v7}, Landroidx/compose/animation/core/h3;->D(Landroidx/compose/animation/core/p;Ljava/lang/Object;Landroidx/compose/animation/core/n;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 79
    move-result-object v0

    .line 80
    if-ne v0, v8, :cond_2

    .line 82
    return-object v8

    .line 83
    :cond_2
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    return-object v0
.end method

.method public final l(Landroidx/compose/foundation/gestures/u5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/u5;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/g6$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/g6$d;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/g6$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
