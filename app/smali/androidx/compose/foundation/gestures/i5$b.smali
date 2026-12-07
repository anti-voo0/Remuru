.class final Landroidx/compose/foundation/gestures/i5$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "Scrollable2D.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/i5;->a(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/foundation/gestures/m3;",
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
        "Landroidx/compose/foundation/gestures/m3;",
        "",
        "<anonymous>",
        "(Landroidx/compose/foundation/gestures/m3;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.gestures.ScrollingLogic2D$doFlingAnimation$2"
    f = "Scrollable2D.kt"
    i = {}
    l = {
        0x1cd
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:J

.field b:I

.field private synthetic c:Ljava/lang/Object;

.field final synthetic d:Landroidx/compose/foundation/gestures/i5;

.field final synthetic e:J

.field final synthetic f:Lkotlin/jvm/internal/Ref$LongRef;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/i5;JLkotlin/jvm/internal/Ref$LongRef;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/i5;",
            "J",
            "Lkotlin/jvm/internal/Ref$LongRef;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/i5$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/i5$b;->d:Landroidx/compose/foundation/gestures/i5;

    .line 3
    iput-wide p2, p0, Landroidx/compose/foundation/gestures/i5$b;->e:J

    .line 5
    iput-object p4, p0, Landroidx/compose/foundation/gestures/i5$b;->f:Lkotlin/jvm/internal/Ref$LongRef;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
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
    new-instance v0, Landroidx/compose/foundation/gestures/i5$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/i5$b;->d:Landroidx/compose/foundation/gestures/i5;

    .line 5
    iget-wide v2, p0, Landroidx/compose/foundation/gestures/i5$b;->e:J

    .line 7
    iget-object v4, p0, Landroidx/compose/foundation/gestures/i5$b;->f:Lkotlin/jvm/internal/Ref$LongRef;

    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/gestures/i5$b;-><init>(Landroidx/compose/foundation/gestures/i5;JLkotlin/jvm/internal/Ref$LongRef;Lkotlin/coroutines/Continuation;)V

    .line 13
    iput-object p1, v0, Landroidx/compose/foundation/gestures/i5$b;->c:Ljava/lang/Object;

    .line 15
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/gestures/m3;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/i5$b;->j(Landroidx/compose/foundation/gestures/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/gestures/i5$b;->b:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    iget-wide v0, p0, Landroidx/compose/foundation/gestures/i5$b;->a:J

    .line 12
    iget-object v2, p0, Landroidx/compose/foundation/gestures/i5$b;->c:Ljava/lang/Object;

    .line 14
    check-cast v2, Lkotlin/jvm/internal/Ref$LongRef;

    .line 16
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 22
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    throw p1

    .line 28
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 31
    iget-object p1, p0, Landroidx/compose/foundation/gestures/i5$b;->c:Ljava/lang/Object;

    .line 33
    check-cast p1, Landroidx/compose/foundation/gestures/m3;

    .line 35
    new-instance v1, Landroidx/compose/foundation/gestures/i5$b$a;

    .line 37
    iget-object v3, p0, Landroidx/compose/foundation/gestures/i5$b;->d:Landroidx/compose/foundation/gestures/i5;

    .line 39
    iget-wide v4, p0, Landroidx/compose/foundation/gestures/i5$b;->e:J

    .line 41
    invoke-direct {v1, v3, p1, v4, v5}, Landroidx/compose/foundation/gestures/i5$b$a;-><init>(Landroidx/compose/foundation/gestures/i5;Landroidx/compose/foundation/gestures/m3;J)V

    .line 44
    iget-object p1, p0, Landroidx/compose/foundation/gestures/i5$b;->f:Lkotlin/jvm/internal/Ref$LongRef;

    .line 46
    invoke-static {v3}, Landroidx/compose/foundation/gestures/i5;->h(Landroidx/compose/foundation/gestures/i5;)Landroidx/compose/foundation/gestures/y2;

    .line 49
    move-result-object v3

    .line 50
    invoke-static {v4, v5}, Landroidx/compose/foundation/gestures/f4;->b(J)F

    .line 53
    move-result v6

    .line 54
    iput-object p1, p0, Landroidx/compose/foundation/gestures/i5$b;->c:Ljava/lang/Object;

    .line 56
    iput-wide v4, p0, Landroidx/compose/foundation/gestures/i5$b;->a:J

    .line 58
    iput v2, p0, Landroidx/compose/foundation/gestures/i5$b;->b:I

    .line 60
    invoke-interface {v3, v1, v6, p0}, Landroidx/compose/foundation/gestures/y2;->a(Landroidx/compose/foundation/gestures/d4;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 63
    move-result-object v1

    .line 64
    if-ne v1, v0, :cond_2

    .line 66
    return-object v0

    .line 67
    :cond_2
    move-object v2, p1

    .line 68
    move-object p1, v1

    .line 69
    move-wide v0, v4

    .line 70
    :goto_0
    check-cast p1, Ljava/lang/Number;

    .line 72
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 75
    move-result p1

    .line 76
    invoke-static {p1, v0, v1}, Landroidx/compose/foundation/gestures/i5;->f(FJ)J

    .line 79
    move-result-wide v0

    .line 80
    iput-wide v0, v2, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 82
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    return-object p1
.end method

.method public final j(Landroidx/compose/foundation/gestures/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/m3;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/i5$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/i5$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/i5$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
