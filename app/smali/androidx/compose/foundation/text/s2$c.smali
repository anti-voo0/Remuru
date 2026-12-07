.class final Landroidx/compose/foundation/text/s2$c;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "CommonContextMenuArea.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/s2;->j(Landroidx/compose/foundation/text/input/internal/selection/a0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/s2$c$a;
    }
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
    c = "androidx.compose.foundation.text.CommonContextMenuAreaKt$CommonContextMenuArea$menuBuilder$1$1$1"
    f = "CommonContextMenuArea.kt"
    i = {}
    l = {
        0x69,
        0x6a,
        0x6b
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/foundation/text/o6;

.field final synthetic c:Landroidx/compose/foundation/text/input/internal/selection/a0;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/o6;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/o6;",
            "Landroidx/compose/foundation/text/input/internal/selection/a0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/s2$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/s2$c;->b:Landroidx/compose/foundation/text/o6;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/s2$c;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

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
    new-instance p1, Landroidx/compose/foundation/text/s2$c;

    .line 3
    iget-object v0, p0, Landroidx/compose/foundation/text/s2$c;->b:Landroidx/compose/foundation/text/o6;

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/text/s2$c;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 7
    invoke-direct {p1, v0, v1, p2}, Landroidx/compose/foundation/text/s2$c;-><init>(Landroidx/compose/foundation/text/o6;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/s2$c;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/compose/foundation/text/s2$c;->a:I

    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_2

    .line 10
    if-eq v1, v4, :cond_0

    .line 12
    if-eq v1, v3, :cond_0

    .line 14
    if-ne v1, v2, :cond_1

    .line 16
    :cond_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 22
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    throw p1

    .line 28
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 31
    iget-object p1, p0, Landroidx/compose/foundation/text/s2$c;->b:Landroidx/compose/foundation/text/o6;

    .line 33
    sget-object v1, Landroidx/compose/foundation/text/s2$c$a;->a:[I

    .line 35
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 38
    move-result p1

    .line 39
    aget p1, v1, p1

    .line 41
    if-eq p1, v4, :cond_7

    .line 43
    if-eq p1, v3, :cond_6

    .line 45
    if-eq p1, v2, :cond_5

    .line 47
    const/4 v0, 0x4

    .line 48
    if-eq p1, v0, :cond_4

    .line 50
    const/4 v0, 0x5

    .line 51
    if-ne p1, v0, :cond_3

    .line 53
    iget-object p1, p0, Landroidx/compose/foundation/text/s2$c;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 55
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->z()V

    .line 58
    goto :goto_1

    .line 59
    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 61
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 64
    throw p1

    .line 65
    :cond_4
    iget-object p1, p0, Landroidx/compose/foundation/text/s2$c;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 67
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->a1()V

    .line 70
    goto :goto_1

    .line 71
    :cond_5
    iget-object p1, p0, Landroidx/compose/foundation/text/s2$c;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 73
    iput v2, p0, Landroidx/compose/foundation/text/s2$c;->a:I

    .line 75
    invoke-virtual {p1, p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->X0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 78
    move-result-object p1

    .line 79
    if-ne p1, v0, :cond_8

    .line 81
    goto :goto_0

    .line 82
    :cond_6
    iget-object p1, p0, Landroidx/compose/foundation/text/s2$c;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 84
    iput v3, p0, Landroidx/compose/foundation/text/s2$c;->a:I

    .line 86
    const/4 v1, 0x0

    .line 87
    invoke-virtual {p1, v1, p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->I(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 90
    move-result-object p1

    .line 91
    if-ne p1, v0, :cond_8

    .line 93
    goto :goto_0

    .line 94
    :cond_7
    iget-object p1, p0, Landroidx/compose/foundation/text/s2$c;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 96
    iput v4, p0, Landroidx/compose/foundation/text/s2$c;->a:I

    .line 98
    invoke-virtual {p1, p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->N(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 101
    move-result-object p1

    .line 102
    if-ne p1, v0, :cond_8

    .line 104
    :goto_0
    return-object v0

    .line 105
    :cond_8
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/s2$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/s2$c;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/s2$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
