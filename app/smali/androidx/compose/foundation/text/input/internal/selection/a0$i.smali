.class final Landroidx/compose/foundation/text/input/internal/selection/a0$i;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TextFieldSelectionState.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/input/internal/selection/a0;->Q0()V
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
    c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$maybeSuggestSelectionRange$1"
    f = "TextFieldSelectionState.kt"
    i = {}
    l = {
        0x460
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/foundation/text/selection/b0;

.field final synthetic c:Ljava/lang/CharSequence;

.field final synthetic d:J

.field final synthetic e:Landroidx/compose/foundation/text/input/internal/selection/a0;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/selection/b0;Ljava/lang/CharSequence;JLandroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/selection/b0;",
            "Ljava/lang/CharSequence;",
            "J",
            "Landroidx/compose/foundation/text/input/internal/selection/a0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/input/internal/selection/a0$i;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->b:Landroidx/compose/foundation/text/selection/b0;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->c:Ljava/lang/CharSequence;

    .line 5
    iput-wide p3, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->d:J

    .line 7
    iput-object p5, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->e:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p6}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    return-void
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
    new-instance v0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->b:Landroidx/compose/foundation/text/selection/b0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->c:Ljava/lang/CharSequence;

    .line 7
    iget-wide v3, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->d:J

    .line 9
    iget-object v5, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->e:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 11
    move-object v6, p2

    .line 12
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/text/input/internal/selection/a0$i;-><init>(Landroidx/compose/foundation/text/selection/b0;Ljava/lang/CharSequence;JLandroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/coroutines/Continuation;)V

    .line 15
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->a:I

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
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->b:Landroidx/compose/foundation/text/selection/b0;

    .line 27
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->c:Ljava/lang/CharSequence;

    .line 29
    iget-wide v3, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->d:J

    .line 31
    iput v2, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->a:I

    .line 33
    invoke-interface {p1, v1, v3, v4, p0}, Landroidx/compose/foundation/text/selection/b0;->c(Ljava/lang/CharSequence;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 36
    move-result-object p1

    .line 37
    if-ne p1, v0, :cond_2

    .line 39
    return-object v0

    .line 40
    :cond_2
    :goto_0
    check-cast p1, Landroidx/compose/ui/text/t4;

    .line 42
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->e:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 44
    invoke-static {v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->r(Landroidx/compose/foundation/text/input/internal/selection/a0;)Z

    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_3

    .line 50
    if-eqz p1, :cond_3

    .line 52
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->e:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 54
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->D0()Landroidx/compose/foundation/text/input/internal/n7;

    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->i()Ljava/lang/CharSequence;

    .line 65
    move-result-object v0

    .line 66
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->c:Ljava/lang/CharSequence;

    .line 68
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_3

    .line 74
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->e:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 76
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->D0()Landroidx/compose/foundation/text/input/internal/n7;

    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 87
    move-result-wide v0

    .line 88
    iget-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->d:J

    .line 90
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/text/t4;->g(JJ)Z

    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_3

    .line 96
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->e:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 98
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->D0()Landroidx/compose/foundation/text/input/internal/n7;

    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 109
    move-result-wide v0

    .line 110
    invoke-virtual {p1}, Landroidx/compose/ui/text/t4;->r()J

    .line 113
    move-result-wide v2

    .line 114
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/ui/text/t4;->g(JJ)Z

    .line 117
    move-result v0

    .line 118
    if-nez v0, :cond_3

    .line 120
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->e:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 122
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->D0()Landroidx/compose/foundation/text/input/internal/n7;

    .line 125
    move-result-object v0

    .line 126
    invoke-virtual {p1}, Landroidx/compose/ui/text/t4;->r()J

    .line 129
    move-result-wide v1

    .line 130
    invoke-virtual {v0, v1, v2}, Landroidx/compose/foundation/text/input/internal/n7;->O(J)V

    .line 133
    :cond_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/input/internal/selection/a0$i;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0$i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
