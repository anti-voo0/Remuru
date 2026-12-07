.class final Landroidx/compose/foundation/text/selection/s4$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TextFieldSelectionManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/selection/s4;->R()Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lo0/g;",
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
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lo0/g;",
        "clickLocation",
        "",
        "<anonymous>",
        "(Lo0/g;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$1"
    f = "TextFieldSelectionManager.kt"
    i = {
        0x0
    }
    l = {
        0xe4,
        0xe6
    }
    m = "invokeSuspend"
    n = {
        "clickLocation"
    }
    s = {
        "J$0"
    }
    v = 0x1
.end annotation


# instance fields
.field a:I

.field synthetic b:J

.field final synthetic c:Landroidx/compose/foundation/text/selection/s4;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/selection/s4;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/selection/s4$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4$a;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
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
    new-instance v0, Landroidx/compose/foundation/text/selection/s4$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/s4$a;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 5
    invoke-direct {v0, v1, p2}, Landroidx/compose/foundation/text/selection/s4$a;-><init>(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)V

    .line 8
    check-cast p1, Lo0/g;

    .line 10
    invoke-virtual {p1}, Lo0/g;->B()J

    .line 13
    move-result-wide p1

    .line 14
    iput-wide p1, v0, Landroidx/compose/foundation/text/selection/s4$a;->b:J

    .line 16
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    check-cast p1, Lo0/g;

    .line 3
    invoke-virtual {p1}, Lo0/g;->B()J

    .line 6
    move-result-wide v0

    .line 7
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 9
    invoke-virtual {p0, v0, v1, p2}, Landroidx/compose/foundation/text/selection/s4$a;->j(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/selection/s4$a;->a:I

    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 9
    if-eq v1, v3, :cond_1

    .line 11
    if-ne v1, v2, :cond_0

    .line 13
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 16
    goto :goto_2

    .line 17
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 19
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    throw p1

    .line 25
    :cond_1
    iget-wide v3, p0, Landroidx/compose/foundation/text/selection/s4$a;->b:J

    .line 27
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 34
    iget-wide v4, p0, Landroidx/compose/foundation/text/selection/s4$a;->b:J

    .line 36
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$a;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 38
    iput-wide v4, p0, Landroidx/compose/foundation/text/selection/s4$a;->b:J

    .line 40
    iput v3, p0, Landroidx/compose/foundation/text/selection/s4$a;->a:I

    .line 42
    invoke-virtual {p1, p0}, Landroidx/compose/foundation/text/selection/s4;->j1(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 45
    move-result-object p1

    .line 46
    if-ne p1, v0, :cond_3

    .line 48
    goto :goto_1

    .line 49
    :cond_3
    move-wide v3, v4

    .line 50
    :goto_0
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$a;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 52
    invoke-static {p1}, Landroidx/compose/foundation/text/selection/s4;->f(Landroidx/compose/foundation/text/selection/s4;)Lkotlin/Pair;

    .line 55
    move-result-object p1

    .line 56
    if-eqz p1, :cond_4

    .line 58
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/s4$a;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 60
    invoke-virtual {p1}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 63
    move-result-object v5

    .line 64
    move-object v7, v5

    .line 65
    check-cast v7, Ljava/lang/String;

    .line 67
    invoke-virtual {p1}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Landroidx/compose/ui/text/t4;

    .line 73
    invoke-virtual {p1}, Landroidx/compose/ui/text/t4;->r()J

    .line 76
    move-result-wide v8

    .line 77
    invoke-virtual {v1}, Landroidx/compose/foundation/text/selection/s4;->j0()Landroidx/compose/foundation/text/selection/b0;

    .line 80
    move-result-object v6

    .line 81
    if-eqz v6, :cond_4

    .line 83
    invoke-static {v3, v4}, Lo0/g;->d(J)Lo0/g;

    .line 86
    move-result-object v10

    .line 87
    iput v2, p0, Landroidx/compose/foundation/text/selection/s4$a;->a:I

    .line 89
    move-object v11, p0

    .line 90
    invoke-interface/range {v6 .. v11}, Landroidx/compose/foundation/text/selection/b0;->a(Ljava/lang/CharSequence;JLo0/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 93
    move-result-object p1

    .line 94
    if-ne p1, v0, :cond_4

    .line 96
    :goto_1
    return-object v0

    .line 97
    :cond_4
    :goto_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 99
    return-object p1
.end method

.method public final j(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Lo0/g;->d(J)Lo0/g;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p3}, Landroidx/compose/foundation/text/selection/s4$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Landroidx/compose/foundation/text/selection/s4$a;

    .line 11
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/selection/s4$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
