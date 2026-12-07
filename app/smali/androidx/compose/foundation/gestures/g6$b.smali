.class final Landroidx/compose/foundation/gestures/g6$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TransformableState.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/g6;->n(Landroidx/compose/foundation/gestures/b6;JLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$3"
    f = "TransformableState.kt"
    i = {}
    l = {
        0x144
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Lkotlin/jvm/internal/Ref$LongRef;

.field final synthetic d:J

.field final synthetic e:Landroidx/compose/animation/core/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n<",
            "Lo0/g;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic f:J


# direct methods
.method constructor <init>(Lkotlin/jvm/internal/Ref$LongRef;JLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/Ref$LongRef;",
            "J",
            "Landroidx/compose/animation/core/n<",
            "Lo0/g;",
            ">;J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/g6$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/g6$b;->c:Lkotlin/jvm/internal/Ref$LongRef;

    .line 3
    iput-wide p2, p0, Landroidx/compose/foundation/gestures/g6$b;->d:J

    .line 5
    iput-object p4, p0, Landroidx/compose/foundation/gestures/g6$b;->e:Landroidx/compose/animation/core/n;

    .line 7
    iput-wide p5, p0, Landroidx/compose/foundation/gestures/g6$b;->f:J

    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p7}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    return-void
.end method

.method public static synthetic j(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/gestures/u5;JLandroidx/compose/animation/core/m;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/g6$b;->n(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/gestures/u5;JLandroidx/compose/animation/core/m;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/gestures/u5;JLandroidx/compose/animation/core/m;)Lkotlin/Unit;
    .locals 13

    .prologue
    .line 1
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lo0/g;

    .line 7
    invoke-virtual {v0}, Lo0/g;->B()J

    .line 10
    move-result-wide v0

    .line 11
    iget-wide v2, p0, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 13
    invoke-static {v0, v1, v2, v3}, Lo0/g;->v(JJ)J

    .line 16
    move-result-wide v8

    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v10, 0x0

    .line 19
    const/16 v11, 0xa

    .line 21
    const/4 v12, 0x0

    .line 22
    move-object v4, p1

    .line 23
    move-wide v5, p2

    .line 24
    invoke-static/range {v4 .. v12}, Landroidx/compose/foundation/gestures/u5;->d(Landroidx/compose/foundation/gestures/u5;JFJFILjava/lang/Object;)V

    .line 27
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Lo0/g;

    .line 33
    invoke-virtual {p1}, Lo0/g;->B()J

    .line 36
    move-result-wide v0

    .line 37
    iput-wide v0, p0, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, Landroidx/compose/foundation/gestures/g6$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/g6$b;->c:Lkotlin/jvm/internal/Ref$LongRef;

    .line 5
    iget-wide v2, p0, Landroidx/compose/foundation/gestures/g6$b;->d:J

    .line 7
    iget-object v4, p0, Landroidx/compose/foundation/gestures/g6$b;->e:Landroidx/compose/animation/core/n;

    .line 9
    iget-wide v5, p0, Landroidx/compose/foundation/gestures/g6$b;->f:J

    .line 11
    move-object v7, p2

    .line 12
    invoke-direct/range {v0 .. v7}, Landroidx/compose/foundation/gestures/g6$b;-><init>(Lkotlin/jvm/internal/Ref$LongRef;JLandroidx/compose/animation/core/n;JLkotlin/coroutines/Continuation;)V

    .line 15
    iput-object p1, v0, Landroidx/compose/foundation/gestures/g6$b;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/g6$b;->l(Landroidx/compose/foundation/gestures/u5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/gestures/g6$b;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p1

    .line 22
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 25
    iget-object p1, p0, Landroidx/compose/foundation/gestures/g6$b;->b:Ljava/lang/Object;

    .line 27
    check-cast p1, Landroidx/compose/foundation/gestures/u5;

    .line 29
    new-instance v3, Landroidx/compose/animation/core/p;

    .line 31
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 33
    invoke-static {v1}, Landroidx/compose/animation/core/v4;->R(Lo0/g$a;)Landroidx/compose/animation/core/b4;

    .line 36
    move-result-object v4

    .line 37
    iget-object v1, p0, Landroidx/compose/foundation/gestures/g6$b;->c:Lkotlin/jvm/internal/Ref$LongRef;

    .line 39
    iget-wide v5, v1, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 41
    invoke-static {v5, v6}, Lo0/g;->d(J)Lo0/g;

    .line 44
    move-result-object v5

    .line 45
    const/16 v12, 0x3c

    .line 47
    const/4 v13, 0x0

    .line 48
    const/4 v6, 0x0

    .line 49
    const-wide/16 v7, 0x0

    .line 51
    const-wide/16 v9, 0x0

    .line 53
    const/4 v11, 0x0

    .line 54
    invoke-direct/range {v3 .. v13}, Landroidx/compose/animation/core/p;-><init>(Landroidx/compose/animation/core/b4;Ljava/lang/Object;Landroidx/compose/animation/core/v;JJZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 57
    iget-wide v4, p0, Landroidx/compose/foundation/gestures/g6$b;->d:J

    .line 59
    invoke-static {v4, v5}, Lo0/g;->d(J)Lo0/g;

    .line 62
    move-result-object v4

    .line 63
    iget-object v5, p0, Landroidx/compose/foundation/gestures/g6$b;->e:Landroidx/compose/animation/core/n;

    .line 65
    iget-object v1, p0, Landroidx/compose/foundation/gestures/g6$b;->c:Lkotlin/jvm/internal/Ref$LongRef;

    .line 67
    iget-wide v6, p0, Landroidx/compose/foundation/gestures/g6$b;->f:J

    .line 69
    move-wide v8, v6

    .line 70
    new-instance v7, Landroidx/compose/foundation/gestures/h6;

    .line 72
    invoke-direct {v7, v1, p1, v8, v9}, Landroidx/compose/foundation/gestures/h6;-><init>(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/gestures/u5;J)V

    .line 75
    iput v2, p0, Landroidx/compose/foundation/gestures/g6$b;->a:I

    .line 77
    const/4 v6, 0x0

    .line 78
    const/4 v9, 0x4

    .line 79
    const/4 v10, 0x0

    .line 80
    move-object v8, p0

    .line 81
    invoke-static/range {v3 .. v10}, Landroidx/compose/animation/core/h3;->D(Landroidx/compose/animation/core/p;Ljava/lang/Object;Landroidx/compose/animation/core/n;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 84
    move-result-object p1

    .line 85
    if-ne p1, v0, :cond_2

    .line 87
    return-object v0

    .line 88
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/g6$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/g6$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/g6$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
