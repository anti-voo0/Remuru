.class final Landroidx/compose/foundation/text/input/internal/d1$a$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "CursorAnimationState.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/input/internal/d1$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        "Lkotlinx/coroutines/r0;",
        "",
        "<anonymous>",
        "(Lkotlinx/coroutines/r0;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2$1"
    f = "CursorAnimationState.kt"
    i = {}
    l = {
        0x48,
        0x4d,
        0x4f,
        0x51
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Lkotlinx/coroutines/m2;

.field final synthetic c:Landroidx/compose/foundation/text/input/internal/d1;


# direct methods
.method constructor <init>(Lkotlinx/coroutines/m2;Landroidx/compose/foundation/text/input/internal/d1;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/m2;",
            "Landroidx/compose/foundation/text/input/internal/d1;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/input/internal/d1$a$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/d1$a$a;->b:Lkotlinx/coroutines/m2;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/d1$a$a;->c:Landroidx/compose/foundation/text/input/internal/d1;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance p1, Landroidx/compose/foundation/text/input/internal/d1$a$a;

    .line 3
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d1$a$a;->b:Lkotlinx/coroutines/m2;

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/d1$a$a;->c:Landroidx/compose/foundation/text/input/internal/d1;

    .line 7
    invoke-direct {p1, v0, v1, p2}, Landroidx/compose/foundation/text/input/internal/d1$a$a;-><init>(Lkotlinx/coroutines/m2;Landroidx/compose/foundation/text/input/internal/d1;Lkotlin/coroutines/Continuation;)V

    .line 10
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/d1$a$a;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/d1$a$a;->a:I

    .line 5
    const/4 v2, 0x0

    .line 6
    const-wide/16 v3, 0x1f4

    .line 8
    const/high16 v5, 0x3f800000    # 1.0f

    .line 10
    const/4 v6, 0x4

    .line 11
    const/4 v7, 0x3

    .line 12
    const/4 v8, 0x2

    .line 13
    const/4 v9, 0x1

    .line 14
    if-eqz v1, :cond_4

    .line 16
    if-eq v1, v9, :cond_3

    .line 18
    if-eq v1, v8, :cond_2

    .line 20
    if-eq v1, v7, :cond_1

    .line 22
    if-ne v1, v6, :cond_0

    .line 24
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    goto :goto_5

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    goto :goto_6

    .line 30
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 32
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 34
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    throw p1

    .line 38
    :cond_1
    :try_start_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 41
    goto :goto_3

    .line 42
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    goto :goto_1

    .line 46
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 49
    goto :goto_0

    .line 50
    :cond_4
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 53
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/d1$a$a;->b:Lkotlinx/coroutines/m2;

    .line 55
    if-eqz p1, :cond_5

    .line 57
    iput v9, p0, Landroidx/compose/foundation/text/input/internal/d1$a$a;->a:I

    .line 59
    invoke-static {p1, p0}, Lkotlinx/coroutines/o2;->l(Lkotlinx/coroutines/m2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 62
    move-result-object p1

    .line 63
    if-ne p1, v0, :cond_5

    .line 65
    goto :goto_4

    .line 66
    :cond_5
    :goto_0
    :try_start_2
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/d1$a$a;->c:Landroidx/compose/foundation/text/input/internal/d1;

    .line 68
    invoke-static {p1, v5}, Landroidx/compose/foundation/text/input/internal/d1;->b(Landroidx/compose/foundation/text/input/internal/d1;F)V

    .line 71
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/d1$a$a;->c:Landroidx/compose/foundation/text/input/internal/d1;

    .line 73
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/d1;->d()Z

    .line 76
    move-result p1

    .line 77
    if-nez p1, :cond_7

    .line 79
    iput v8, p0, Landroidx/compose/foundation/text/input/internal/d1$a$a;->a:I

    .line 81
    invoke-static {p0}, Lkotlinx/coroutines/c1;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    move-result-object p1

    .line 85
    if-ne p1, v0, :cond_6

    .line 87
    goto :goto_4

    .line 88
    :cond_6
    :goto_1
    new-instance p1, Lkotlin/KotlinNothingValueException;

    .line 90
    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 93
    throw p1

    .line 94
    :cond_7
    :goto_2
    iput v7, p0, Landroidx/compose/foundation/text/input/internal/d1$a$a;->a:I

    .line 96
    invoke-static {v3, v4, p0}, Lkotlinx/coroutines/c1;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 99
    move-result-object p1

    .line 100
    if-ne p1, v0, :cond_8

    .line 102
    goto :goto_4

    .line 103
    :cond_8
    :goto_3
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/d1$a$a;->c:Landroidx/compose/foundation/text/input/internal/d1;

    .line 105
    invoke-static {p1, v2}, Landroidx/compose/foundation/text/input/internal/d1;->b(Landroidx/compose/foundation/text/input/internal/d1;F)V

    .line 108
    iput v6, p0, Landroidx/compose/foundation/text/input/internal/d1$a$a;->a:I

    .line 110
    invoke-static {v3, v4, p0}, Lkotlinx/coroutines/c1;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 113
    move-result-object p1

    .line 114
    if-ne p1, v0, :cond_9

    .line 116
    :goto_4
    return-object v0

    .line 117
    :cond_9
    :goto_5
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/d1$a$a;->c:Landroidx/compose/foundation/text/input/internal/d1;

    .line 119
    invoke-static {p1, v5}, Landroidx/compose/foundation/text/input/internal/d1;->b(Landroidx/compose/foundation/text/input/internal/d1;F)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 122
    goto :goto_2

    .line 123
    :goto_6
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d1$a$a;->c:Landroidx/compose/foundation/text/input/internal/d1;

    .line 125
    invoke-static {v0, v2}, Landroidx/compose/foundation/text/input/internal/d1;->b(Landroidx/compose/foundation/text/input/internal/d1;F)V

    .line 128
    throw p1
.end method

.method public final j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/d1$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/input/internal/d1$a$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/input/internal/d1$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
