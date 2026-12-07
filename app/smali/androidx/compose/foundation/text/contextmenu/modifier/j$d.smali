.class final Landroidx/compose/foundation/text/contextmenu/modifier/j$d;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TextContextMenuGesturesModifier.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/contextmenu/modifier/j;->wc(J)V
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
    c = "androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuGestureNode$tryShowContextMenu$1"
    f = "TextContextMenuGesturesModifier.kt"
    i = {}
    l = {
        0x6b,
        0x6c
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/foundation/text/contextmenu/modifier/j;

.field final synthetic c:J

.field final synthetic d:Landroidx/compose/foundation/text/contextmenu/provider/l;

.field final synthetic e:Landroidx/compose/foundation/text/contextmenu/modifier/j$b;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/contextmenu/modifier/j;JLandroidx/compose/foundation/text/contextmenu/provider/l;Landroidx/compose/foundation/text/contextmenu/modifier/j$b;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/contextmenu/modifier/j;",
            "J",
            "Landroidx/compose/foundation/text/contextmenu/provider/l;",
            "Landroidx/compose/foundation/text/contextmenu/modifier/j$b;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/contextmenu/modifier/j$d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;->b:Landroidx/compose/foundation/text/contextmenu/modifier/j;

    .line 3
    iput-wide p2, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;->c:J

    .line 5
    iput-object p4, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;->d:Landroidx/compose/foundation/text/contextmenu/provider/l;

    .line 7
    iput-object p5, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;->e:Landroidx/compose/foundation/text/contextmenu/modifier/j$b;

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
    new-instance v0, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;->b:Landroidx/compose/foundation/text/contextmenu/modifier/j;

    .line 5
    iget-wide v2, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;->c:J

    .line 7
    iget-object v4, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;->d:Landroidx/compose/foundation/text/contextmenu/provider/l;

    .line 9
    iget-object v5, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;->e:Landroidx/compose/foundation/text/contextmenu/modifier/j$b;

    .line 11
    move-object v6, p2

    .line 12
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;-><init>(Landroidx/compose/foundation/text/contextmenu/modifier/j;JLandroidx/compose/foundation/text/contextmenu/provider/l;Landroidx/compose/foundation/text/contextmenu/modifier/j$b;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;->a:I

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
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 32
    iget-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;->b:Landroidx/compose/foundation/text/contextmenu/modifier/j;

    .line 34
    invoke-static {p1}, Landroidx/compose/foundation/text/contextmenu/modifier/j;->sc(Landroidx/compose/foundation/text/contextmenu/modifier/j;)Lkotlin/jvm/functions/Function2;

    .line 37
    move-result-object p1

    .line 38
    if-eqz p1, :cond_3

    .line 40
    iget-wide v4, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;->c:J

    .line 42
    invoke-static {v4, v5}, Lo0/g;->d(J)Lo0/g;

    .line 45
    move-result-object v1

    .line 46
    iput v3, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;->a:I

    .line 48
    invoke-interface {p1, v1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    move-result-object p1

    .line 52
    if-ne p1, v0, :cond_3

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    :goto_0
    iget-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;->d:Landroidx/compose/foundation/text/contextmenu/provider/l;

    .line 57
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;->e:Landroidx/compose/foundation/text/contextmenu/modifier/j$b;

    .line 59
    iput v2, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;->a:I

    .line 61
    invoke-interface {p1, v1, p0}, Landroidx/compose/foundation/text/contextmenu/provider/l;->a(Landroidx/compose/foundation/text/contextmenu/provider/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 64
    move-result-object p1

    .line 65
    if-ne p1, v0, :cond_4

    .line 67
    :goto_1
    return-object v0

    .line 68
    :cond_4
    :goto_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/contextmenu/modifier/j$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
