.class final Landroidx/compose/foundation/gestures/z3$d;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "ScrollExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/z3;->c(Landroidx/compose/foundation/gestures/l4;JLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/foundation/gestures/x3;",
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
        "Landroidx/compose/foundation/gestures/x3;",
        "",
        "<anonymous>",
        "(Landroidx/compose/foundation/gestures/x3;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$4"
    f = "ScrollExtensions.kt"
    i = {}
    l = {
        0x3f
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:J

.field final synthetic d:Landroidx/compose/animation/core/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n<",
            "Lo0/g;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Lkotlin/jvm/internal/Ref$LongRef;


# direct methods
.method constructor <init>(JLandroidx/compose/animation/core/n;Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/compose/animation/core/n<",
            "Lo0/g;",
            ">;",
            "Lkotlin/jvm/internal/Ref$LongRef;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/z3$d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/gestures/z3$d;->c:J

    .line 3
    iput-object p3, p0, Landroidx/compose/foundation/gestures/z3$d;->d:Landroidx/compose/animation/core/n;

    .line 5
    iput-object p4, p0, Landroidx/compose/foundation/gestures/z3$d;->e:Lkotlin/jvm/internal/Ref$LongRef;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method

.method public static synthetic j(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/gestures/x3;Lo0/g;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/z3$d;->n(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/gestures/x3;Lo0/g;Lo0/g;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/gestures/x3;Lo0/g;Lo0/g;)Lkotlin/Unit;
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 3
    invoke-virtual {p2}, Lo0/g;->B()J

    .line 6
    move-result-wide p2

    .line 7
    iget-wide v2, p0, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 9
    invoke-static {p2, p3, v2, v3}, Lo0/g;->v(JJ)J

    .line 12
    move-result-wide p2

    .line 13
    invoke-interface {p1, p2, p3}, Landroidx/compose/foundation/gestures/x3;->a(J)J

    .line 16
    move-result-wide p1

    .line 17
    invoke-static {v0, v1, p1, p2}, Lo0/g;->w(JJ)J

    .line 20
    move-result-wide p1

    .line 21
    iput-wide p1, p0, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Landroidx/compose/foundation/gestures/z3$d;

    .line 3
    iget-wide v1, p0, Landroidx/compose/foundation/gestures/z3$d;->c:J

    .line 5
    iget-object v3, p0, Landroidx/compose/foundation/gestures/z3$d;->d:Landroidx/compose/animation/core/n;

    .line 7
    iget-object v4, p0, Landroidx/compose/foundation/gestures/z3$d;->e:Lkotlin/jvm/internal/Ref$LongRef;

    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/gestures/z3$d;-><init>(JLandroidx/compose/animation/core/n;Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/coroutines/Continuation;)V

    .line 13
    iput-object p1, v0, Landroidx/compose/foundation/gestures/z3$d;->b:Ljava/lang/Object;

    .line 15
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/gestures/x3;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/z3$d;->l(Landroidx/compose/foundation/gestures/x3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/gestures/z3$d;->a:I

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
    iget-object p1, p0, Landroidx/compose/foundation/gestures/z3$d;->b:Ljava/lang/Object;

    .line 27
    check-cast p1, Landroidx/compose/foundation/gestures/x3;

    .line 29
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 31
    invoke-static {v1}, Landroidx/compose/animation/core/v4;->R(Lo0/g$a;)Landroidx/compose/animation/core/b4;

    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Lo0/g;->c()J

    .line 41
    move-result-wide v4

    .line 42
    invoke-static {v4, v5}, Lo0/g;->d(J)Lo0/g;

    .line 45
    move-result-object v4

    .line 46
    iget-wide v5, p0, Landroidx/compose/foundation/gestures/z3$d;->c:J

    .line 48
    invoke-static {v5, v6}, Lo0/g;->d(J)Lo0/g;

    .line 51
    move-result-object v5

    .line 52
    iget-object v7, p0, Landroidx/compose/foundation/gestures/z3$d;->d:Landroidx/compose/animation/core/n;

    .line 54
    iget-object v1, p0, Landroidx/compose/foundation/gestures/z3$d;->e:Lkotlin/jvm/internal/Ref$LongRef;

    .line 56
    new-instance v8, Landroidx/compose/foundation/gestures/b4;

    .line 58
    invoke-direct {v8, v1, p1}, Landroidx/compose/foundation/gestures/b4;-><init>(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/gestures/x3;)V

    .line 61
    iput v2, p0, Landroidx/compose/foundation/gestures/z3$d;->a:I

    .line 63
    const/4 v6, 0x0

    .line 64
    const/16 v10, 0x8

    .line 66
    const/4 v11, 0x0

    .line 67
    move-object v9, p0

    .line 68
    invoke-static/range {v3 .. v11}, Landroidx/compose/animation/core/h3;->q(Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 71
    move-result-object p1

    .line 72
    if-ne p1, v0, :cond_2

    .line 74
    return-object v0

    .line 75
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    return-object p1
.end method

.method public final l(Landroidx/compose/foundation/gestures/x3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/x3;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/z3$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/z3$d;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/z3$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
