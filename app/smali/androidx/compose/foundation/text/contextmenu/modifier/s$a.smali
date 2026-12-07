.class final Landroidx/compose/foundation/text/contextmenu/modifier/s$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TextContextMenuToolbarHandlerModifier.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/contextmenu/modifier/s;->Dc()V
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
    c = "androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode$show$1"
    f = "TextContextMenuToolbarHandlerModifier.kt"
    i = {}
    l = {
        0xcd,
        0xce,
        0xd0,
        0xd0
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field final synthetic c:Landroidx/compose/foundation/text/contextmenu/modifier/s;

.field final synthetic d:Landroidx/compose/foundation/text/contextmenu/provider/l;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/contextmenu/modifier/s;Landroidx/compose/foundation/text/contextmenu/provider/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/contextmenu/modifier/s;",
            "Landroidx/compose/foundation/text/contextmenu/provider/l;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/contextmenu/modifier/s$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;->c:Landroidx/compose/foundation/text/contextmenu/modifier/s;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;->d:Landroidx/compose/foundation/text/contextmenu/provider/l;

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
    new-instance p1, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;

    .line 3
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;->c:Landroidx/compose/foundation/text/contextmenu/modifier/s;

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;->d:Landroidx/compose/foundation/text/contextmenu/provider/l;

    .line 7
    invoke-direct {p1, v0, v1, p2}, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;-><init>(Landroidx/compose/foundation/text/contextmenu/modifier/s;Landroidx/compose/foundation/text/contextmenu/provider/l;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;->b:I

    .line 5
    const/4 v2, 0x4

    .line 6
    const/4 v3, 0x3

    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, 0x1

    .line 9
    if-eqz v1, :cond_4

    .line 11
    if-eq v1, v5, :cond_3

    .line 13
    if-eq v1, v4, :cond_2

    .line 15
    if-eq v1, v3, :cond_1

    .line 17
    if-eq v1, v2, :cond_0

    .line 19
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 21
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    throw p1

    .line 27
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;->a:Ljava/lang/Object;

    .line 29
    check-cast v0, Ljava/lang/Throwable;

    .line 31
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 34
    goto :goto_5

    .line 35
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 42
    goto :goto_1

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    goto :goto_3

    .line 45
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    goto :goto_0

    .line 49
    :cond_4
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 52
    :try_start_1
    iget-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;->c:Landroidx/compose/foundation/text/contextmenu/modifier/s;

    .line 54
    invoke-virtual {p1}, Landroidx/compose/foundation/text/contextmenu/modifier/s;->wc()Lkotlin/jvm/functions/Function1;

    .line 57
    move-result-object p1

    .line 58
    if-eqz p1, :cond_5

    .line 60
    iput v5, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;->b:I

    .line 62
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    move-result-object p1

    .line 66
    if-ne p1, v0, :cond_5

    .line 68
    goto :goto_4

    .line 69
    :cond_5
    :goto_0
    iget-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;->d:Landroidx/compose/foundation/text/contextmenu/provider/l;

    .line 71
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;->c:Landroidx/compose/foundation/text/contextmenu/modifier/s;

    .line 73
    iput v4, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;->b:I

    .line 75
    invoke-interface {p1, v1, p0}, Landroidx/compose/foundation/text/contextmenu/provider/l;->a(Landroidx/compose/foundation/text/contextmenu/provider/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 78
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    if-ne p1, v0, :cond_6

    .line 81
    goto :goto_4

    .line 82
    :cond_6
    :goto_1
    iget-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;->c:Landroidx/compose/foundation/text/contextmenu/modifier/s;

    .line 84
    invoke-virtual {p1}, Landroidx/compose/foundation/text/contextmenu/modifier/s;->vc()Lkotlin/jvm/functions/Function1;

    .line 87
    move-result-object p1

    .line 88
    if-eqz p1, :cond_7

    .line 90
    iput v3, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;->b:I

    .line 92
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    move-result-object p1

    .line 96
    if-ne p1, v0, :cond_7

    .line 98
    goto :goto_4

    .line 99
    :cond_7
    :goto_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    return-object p1

    .line 102
    :goto_3
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;->c:Landroidx/compose/foundation/text/contextmenu/modifier/s;

    .line 104
    invoke-virtual {v1}, Landroidx/compose/foundation/text/contextmenu/modifier/s;->vc()Lkotlin/jvm/functions/Function1;

    .line 107
    move-result-object v1

    .line 108
    if-eqz v1, :cond_9

    .line 110
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;->a:Ljava/lang/Object;

    .line 112
    iput v2, p0, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;->b:I

    .line 114
    invoke-interface {v1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    move-result-object v1

    .line 118
    if-ne v1, v0, :cond_8

    .line 120
    :goto_4
    return-object v0

    .line 121
    :cond_8
    move-object v0, p1

    .line 122
    :goto_5
    move-object p1, v0

    .line 123
    :cond_9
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/contextmenu/modifier/s$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
