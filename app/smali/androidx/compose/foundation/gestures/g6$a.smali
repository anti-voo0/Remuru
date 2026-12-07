.class final Landroidx/compose/foundation/gestures/g6$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TransformableState.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/g6;->j(Landroidx/compose/foundation/gestures/b6;FJFLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.gestures.TransformableStateKt$animateBy$4"
    f = "TransformableState.kt"
    i = {}
    l = {
        0x19d
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Lkotlin/jvm/internal/Ref$ObjectRef;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/foundation/gestures/d0;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/compose/foundation/gestures/d0;

.field final synthetic e:Landroidx/compose/foundation/gestures/z0;

.field final synthetic f:J


# direct methods
.method constructor <init>(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/gestures/d0;Landroidx/compose/foundation/gestures/z0;JLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/foundation/gestures/d0;",
            ">;",
            "Landroidx/compose/foundation/gestures/d0;",
            "Landroidx/compose/foundation/gestures/z0;",
            "J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/g6$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/g6$a;->c:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/g6$a;->d:Landroidx/compose/foundation/gestures/d0;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/gestures/g6$a;->e:Landroidx/compose/foundation/gestures/z0;

    .line 7
    iput-wide p4, p0, Landroidx/compose/foundation/gestures/g6$a;->f:J

    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p6}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    return-void
.end method

.method public static synthetic j(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/gestures/u5;JLandroidx/compose/animation/core/m;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/g6$a;->n(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/gestures/u5;JLandroidx/compose/animation/core/m;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/gestures/u5;JLandroidx/compose/animation/core/m;)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 3
    check-cast v0, Landroidx/compose/foundation/gestures/d0;

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/d0;->h()F

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    cmpg-float v0, v0, v1

    .line 12
    if-nez v0, :cond_0

    .line 14
    const/high16 v0, 0x3f800000    # 1.0f

    .line 16
    :goto_0
    move v4, v0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroidx/compose/foundation/gestures/d0;

    .line 24
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/d0;->h()F

    .line 27
    move-result v0

    .line 28
    iget-object v1, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 30
    check-cast v1, Landroidx/compose/foundation/gestures/d0;

    .line 32
    invoke-virtual {v1}, Landroidx/compose/foundation/gestures/d0;->h()F

    .line 35
    move-result v1

    .line 36
    div-float/2addr v0, v1

    .line 37
    goto :goto_0

    .line 38
    :goto_1
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroidx/compose/foundation/gestures/d0;

    .line 44
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/d0;->f()F

    .line 47
    move-result v0

    .line 48
    iget-object v1, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 50
    check-cast v1, Landroidx/compose/foundation/gestures/d0;

    .line 52
    invoke-virtual {v1}, Landroidx/compose/foundation/gestures/d0;->f()F

    .line 55
    move-result v1

    .line 56
    sub-float v7, v0, v1

    .line 58
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Landroidx/compose/foundation/gestures/d0;

    .line 64
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/d0;->g()J

    .line 67
    move-result-wide v0

    .line 68
    iget-object v2, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 70
    check-cast v2, Landroidx/compose/foundation/gestures/d0;

    .line 72
    invoke-virtual {v2}, Landroidx/compose/foundation/gestures/d0;->g()J

    .line 75
    move-result-wide v2

    .line 76
    invoke-static {v0, v1, v2, v3}, Lo0/g;->v(JJ)J

    .line 79
    move-result-wide v5

    .line 80
    move-object v1, p1

    .line 81
    move-wide v2, p2

    .line 82
    invoke-interface/range {v1 .. v7}, Landroidx/compose/foundation/gestures/u5;->b(JFJF)V

    .line 85
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 88
    move-result-object p1

    .line 89
    iput-object p1, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 91
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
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
    new-instance v0, Landroidx/compose/foundation/gestures/g6$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/g6$a;->c:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/g6$a;->d:Landroidx/compose/foundation/gestures/d0;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/gestures/g6$a;->e:Landroidx/compose/foundation/gestures/z0;

    .line 9
    iget-wide v4, p0, Landroidx/compose/foundation/gestures/g6$a;->f:J

    .line 11
    move-object v6, p2

    .line 12
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/gestures/g6$a;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/gestures/d0;Landroidx/compose/foundation/gestures/z0;JLkotlin/coroutines/Continuation;)V

    .line 15
    iput-object p1, v0, Landroidx/compose/foundation/gestures/g6$a;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/g6$a;->l(Landroidx/compose/foundation/gestures/u5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .prologue
    .line 1
    move-object/from16 v5, p0

    .line 3
    sget-object v8, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v0, v5, Landroidx/compose/foundation/gestures/g6$a;->a:I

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
    iget-object v0, v5, Landroidx/compose/foundation/gestures/g6$a;->b:Ljava/lang/Object;

    .line 29
    check-cast v0, Landroidx/compose/foundation/gestures/u5;

    .line 31
    sget-object v9, Landroidx/compose/foundation/gestures/g0;->a:Landroidx/compose/foundation/gestures/g0;

    .line 33
    iget-object v2, v5, Landroidx/compose/foundation/gestures/g6$a;->c:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 35
    iget-object v10, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 37
    invoke-static {}, Landroidx/compose/foundation/gestures/g6;->g()Landroidx/compose/foundation/gestures/d0;

    .line 40
    move-result-object v11

    .line 41
    const/16 v17, 0x38

    .line 43
    const/16 v18, 0x0

    .line 45
    const-wide/16 v12, 0x0

    .line 47
    const-wide/16 v14, 0x0

    .line 49
    const/16 v16, 0x0

    .line 51
    invoke-static/range {v9 .. v18}, Landroidx/compose/animation/core/q;->d(Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/Object;JJZILjava/lang/Object;)Landroidx/compose/animation/core/p;

    .line 54
    move-result-object v2

    .line 55
    iget-object v3, v5, Landroidx/compose/foundation/gestures/g6$a;->d:Landroidx/compose/foundation/gestures/d0;

    .line 57
    move-object v4, v2

    .line 58
    iget-object v2, v5, Landroidx/compose/foundation/gestures/g6$a;->e:Landroidx/compose/foundation/gestures/z0;

    .line 60
    iget-object v6, v5, Landroidx/compose/foundation/gestures/g6$a;->c:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 62
    iget-wide v9, v5, Landroidx/compose/foundation/gestures/g6$a;->f:J

    .line 64
    move-object v7, v4

    .line 65
    new-instance v4, Landroidx/compose/foundation/gestures/f6;

    .line 67
    invoke-direct {v4, v6, v0, v9, v10}, Landroidx/compose/foundation/gestures/f6;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/gestures/u5;J)V

    .line 70
    iput v1, v5, Landroidx/compose/foundation/gestures/g6$a;->a:I

    .line 72
    move-object v1, v3

    .line 73
    const/4 v3, 0x0

    .line 74
    const/4 v6, 0x4

    .line 75
    move-object v0, v7

    .line 76
    const/4 v7, 0x0

    .line 77
    invoke-static/range {v0 .. v7}, Landroidx/compose/animation/core/h3;->D(Landroidx/compose/animation/core/p;Ljava/lang/Object;Landroidx/compose/animation/core/n;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 80
    move-result-object v0

    .line 81
    if-ne v0, v8, :cond_2

    .line 83
    return-object v8

    .line 84
    :cond_2
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/g6$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/g6$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/g6$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
