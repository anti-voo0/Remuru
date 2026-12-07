.class final Lkotlinx/coroutines/channels/n0$c;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TickerChannels.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlinx/coroutines/channels/n0;->e(JJLkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/channels/o0;)Lkotlinx/coroutines/channels/l0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lkotlinx/coroutines/channels/n0$c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/channels/j0<",
        "-",
        "Lkotlin/Unit;",
        ">;",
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
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lkotlinx/coroutines/channels/j0;",
        "",
        "<anonymous>",
        "(Lkotlinx/coroutines/channels/j0;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "kotlinx.coroutines.channels.TickerChannelsKt$ticker$3"
    f = "TickerChannels.kt"
    i = {}
    l = {
        0x44,
        0x45
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Lkotlinx/coroutines/channels/o0;

.field final synthetic d:J

.field final synthetic e:J


# direct methods
.method constructor <init>(Lkotlinx/coroutines/channels/o0;JJLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/o0;",
            "JJ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlinx/coroutines/channels/n0$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lkotlinx/coroutines/channels/n0$c;->c:Lkotlinx/coroutines/channels/o0;

    .line 3
    iput-wide p2, p0, Lkotlinx/coroutines/channels/n0$c;->d:J

    .line 5
    iput-wide p4, p0, Lkotlinx/coroutines/channels/n0$c;->e:J

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p6}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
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
    new-instance v0, Lkotlinx/coroutines/channels/n0$c;

    .line 3
    iget-object v1, p0, Lkotlinx/coroutines/channels/n0$c;->c:Lkotlinx/coroutines/channels/o0;

    .line 5
    iget-wide v2, p0, Lkotlinx/coroutines/channels/n0$c;->d:J

    .line 7
    iget-wide v4, p0, Lkotlinx/coroutines/channels/n0$c;->e:J

    .line 9
    move-object v6, p2

    .line 10
    invoke-direct/range {v0 .. v6}, Lkotlinx/coroutines/channels/n0$c;-><init>(Lkotlinx/coroutines/channels/o0;JJLkotlin/coroutines/Continuation;)V

    .line 13
    iput-object p1, v0, Lkotlinx/coroutines/channels/n0$c;->b:Ljava/lang/Object;

    .line 15
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlinx/coroutines/channels/j0;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Lkotlinx/coroutines/channels/n0$c;->j(Lkotlinx/coroutines/channels/j0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Lkotlinx/coroutines/channels/n0$c;->a:I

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
    move-object v6, p0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 20
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    throw p1

    .line 26
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 33
    iget-object p1, p0, Lkotlinx/coroutines/channels/n0$c;->b:Ljava/lang/Object;

    .line 35
    check-cast p1, Lkotlinx/coroutines/channels/j0;

    .line 37
    iget-object v1, p0, Lkotlinx/coroutines/channels/n0$c;->c:Lkotlinx/coroutines/channels/o0;

    .line 39
    sget-object v4, Lkotlinx/coroutines/channels/n0$c$a;->a:[I

    .line 41
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 44
    move-result v1

    .line 45
    aget v1, v4, v1

    .line 47
    if-eq v1, v3, :cond_4

    .line 49
    if-ne v1, v2, :cond_3

    .line 51
    iget-wide v4, p0, Lkotlinx/coroutines/channels/n0$c;->d:J

    .line 53
    iget-wide v6, p0, Lkotlinx/coroutines/channels/n0$c;->e:J

    .line 55
    invoke-interface {p1}, Lkotlinx/coroutines/channels/j0;->c()Lkotlinx/coroutines/channels/m0;

    .line 58
    move-result-object v8

    .line 59
    iput v2, p0, Lkotlinx/coroutines/channels/n0$c;->a:I

    .line 61
    move-object v9, p0

    .line 62
    invoke-static/range {v4 .. v9}, Lkotlinx/coroutines/channels/n0;->a(JJLkotlinx/coroutines/channels/m0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 65
    move-result-object p1

    .line 66
    move-object v6, v9

    .line 67
    if-ne p1, v0, :cond_5

    .line 69
    goto :goto_0

    .line 70
    :cond_3
    move-object v6, p0

    .line 71
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 73
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 76
    throw p1

    .line 77
    :cond_4
    move-object v6, p0

    .line 78
    iget-wide v1, v6, Lkotlinx/coroutines/channels/n0$c;->d:J

    .line 80
    move v5, v3

    .line 81
    iget-wide v3, v6, Lkotlinx/coroutines/channels/n0$c;->e:J

    .line 83
    invoke-interface {p1}, Lkotlinx/coroutines/channels/j0;->c()Lkotlinx/coroutines/channels/m0;

    .line 86
    move-result-object p1

    .line 87
    iput v5, v6, Lkotlinx/coroutines/channels/n0$c;->a:I

    .line 89
    move-object v5, p1

    .line 90
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/channels/n0;->b(JJLkotlinx/coroutines/channels/m0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 93
    move-result-object p1

    .line 94
    if-ne p1, v0, :cond_5

    .line 96
    :goto_0
    return-object v0

    .line 97
    :cond_5
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 99
    return-object p1
.end method

.method public final j(Lkotlinx/coroutines/channels/j0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/j0<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lkotlinx/coroutines/channels/n0$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lkotlinx/coroutines/channels/n0$c;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Lkotlinx/coroutines/channels/n0$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
