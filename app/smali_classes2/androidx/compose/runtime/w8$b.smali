.class final Landroidx/compose/runtime/w8$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "SnapshotFlow.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/runtime/w8;->e(Landroidx/compose/runtime/z7;Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/flow/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/flow/j<",
        "-TT;>;",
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
        "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u0001H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "T",
        "Lkotlinx/coroutines/flow/j;",
        "",
        "<anonymous>",
        "(Lkotlinx/coroutines/flow/j;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1"
    f = "SnapshotFlow.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x0,
        0x1,
        0x1,
        0x1,
        0x1,
        0x2,
        0x2,
        0x2,
        0x2
    }
    l = {
        0x1dc,
        0x1df,
        0x1e4
    }
    m = "invokeSuspend"
    n = {
        "$this$flow",
        "manager",
        "needToRerunBlock",
        "lastValue",
        "$this$flow",
        "manager",
        "needToRerunBlock",
        "lastValue",
        "$this$flow",
        "manager",
        "needToRerunBlock",
        "lastValue"
    }
    s = {
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$0",
        "L$1",
        "L$2",
        "L$3"
    }
    v = 0x1
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:I

.field private synthetic e:Ljava/lang/Object;

.field final synthetic f:Landroidx/compose/runtime/z7;

.field final synthetic g:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/runtime/z7;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/z7;",
            "Lkotlin/jvm/functions/Function0<",
            "+TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/runtime/w8$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/w8$b;->f:Landroidx/compose/runtime/z7;

    .line 3
    iput-object p2, p0, Landroidx/compose/runtime/w8$b;->g:Lkotlin/jvm/functions/Function0;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, Landroidx/compose/runtime/w8$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/w8$b;->f:Landroidx/compose/runtime/z7;

    .line 5
    iget-object v2, p0, Landroidx/compose/runtime/w8$b;->g:Lkotlin/jvm/functions/Function0;

    .line 7
    invoke-direct {v0, v1, v2, p2}, Landroidx/compose/runtime/w8$b;-><init>(Landroidx/compose/runtime/z7;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/compose/runtime/w8$b;->e:Ljava/lang/Object;

    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlinx/coroutines/flow/j;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/runtime/w8$b;->j(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/w8$b;->d:I

    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_3

    .line 10
    if-eq v1, v4, :cond_2

    .line 12
    if-eq v1, v3, :cond_1

    .line 14
    if-ne v1, v2, :cond_0

    .line 16
    iget-object v1, p0, Landroidx/compose/runtime/w8$b;->c:Ljava/lang/Object;

    .line 18
    iget-object v4, p0, Landroidx/compose/runtime/w8$b;->b:Ljava/lang/Object;

    .line 20
    check-cast v4, Lkotlinx/coroutines/channels/p;

    .line 22
    iget-object v5, p0, Landroidx/compose/runtime/w8$b;->a:Ljava/lang/Object;

    .line 24
    check-cast v5, Landroidx/compose/runtime/z7;

    .line 26
    iget-object v6, p0, Landroidx/compose/runtime/w8$b;->e:Ljava/lang/Object;

    .line 28
    check-cast v6, Lkotlinx/coroutines/flow/j;

    .line 30
    :goto_0
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    goto :goto_1

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto/16 :goto_4

    .line 37
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 39
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 41
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    throw p1

    .line 45
    :cond_1
    iget-object v1, p0, Landroidx/compose/runtime/w8$b;->c:Ljava/lang/Object;

    .line 47
    iget-object v4, p0, Landroidx/compose/runtime/w8$b;->b:Ljava/lang/Object;

    .line 49
    check-cast v4, Lkotlinx/coroutines/channels/p;

    .line 51
    iget-object v5, p0, Landroidx/compose/runtime/w8$b;->a:Ljava/lang/Object;

    .line 53
    check-cast v5, Landroidx/compose/runtime/z7;

    .line 55
    iget-object v6, p0, Landroidx/compose/runtime/w8$b;->e:Ljava/lang/Object;

    .line 57
    check-cast v6, Lkotlinx/coroutines/flow/j;

    .line 59
    :try_start_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    goto :goto_2

    .line 63
    :cond_2
    iget-object v1, p0, Landroidx/compose/runtime/w8$b;->c:Ljava/lang/Object;

    .line 65
    iget-object v4, p0, Landroidx/compose/runtime/w8$b;->b:Ljava/lang/Object;

    .line 67
    check-cast v4, Lkotlinx/coroutines/channels/p;

    .line 69
    iget-object v5, p0, Landroidx/compose/runtime/w8$b;->a:Ljava/lang/Object;

    .line 71
    check-cast v5, Landroidx/compose/runtime/z7;

    .line 73
    iget-object v6, p0, Landroidx/compose/runtime/w8$b;->e:Ljava/lang/Object;

    .line 75
    check-cast v6, Lkotlinx/coroutines/flow/j;

    .line 77
    goto :goto_0

    .line 78
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 81
    iget-object p1, p0, Landroidx/compose/runtime/w8$b;->e:Ljava/lang/Object;

    .line 83
    move-object v6, p1

    .line 84
    check-cast v6, Lkotlinx/coroutines/flow/j;

    .line 86
    iget-object p1, p0, Landroidx/compose/runtime/w8$b;->f:Landroidx/compose/runtime/z7;

    .line 88
    if-nez p1, :cond_4

    .line 90
    new-instance p1, Landroidx/compose/runtime/z7;

    .line 92
    invoke-direct {p1}, Landroidx/compose/runtime/z7;-><init>()V

    .line 95
    :cond_4
    move-object v5, p1

    .line 96
    const/4 p1, 0x6

    .line 97
    const/4 v1, 0x0

    .line 98
    invoke-static {v4, v1, v1, p1, v1}, Lkotlinx/coroutines/channels/s;->d(ILkotlinx/coroutines/channels/j;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/coroutines/channels/p;

    .line 101
    move-result-object p1

    .line 102
    :try_start_2
    iget-object v1, p0, Landroidx/compose/runtime/w8$b;->g:Lkotlin/jvm/functions/Function0;

    .line 104
    invoke-virtual {v5, p1, v1}, Landroidx/compose/runtime/z7;->c(Lkotlinx/coroutines/channels/m0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 107
    move-result-object v1

    .line 108
    iput-object v6, p0, Landroidx/compose/runtime/w8$b;->e:Ljava/lang/Object;

    .line 110
    iput-object v5, p0, Landroidx/compose/runtime/w8$b;->a:Ljava/lang/Object;

    .line 112
    iput-object p1, p0, Landroidx/compose/runtime/w8$b;->b:Ljava/lang/Object;

    .line 114
    iput-object v1, p0, Landroidx/compose/runtime/w8$b;->c:Ljava/lang/Object;

    .line 116
    iput v4, p0, Landroidx/compose/runtime/w8$b;->d:I

    .line 118
    invoke-interface {v6, v1, p0}, Lkotlinx/coroutines/flow/j;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 121
    move-result-object v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 122
    if-ne v4, v0, :cond_5

    .line 124
    goto :goto_3

    .line 125
    :cond_5
    move-object v4, p1

    .line 126
    :cond_6
    :goto_1
    :try_start_3
    iput-object v6, p0, Landroidx/compose/runtime/w8$b;->e:Ljava/lang/Object;

    .line 128
    iput-object v5, p0, Landroidx/compose/runtime/w8$b;->a:Ljava/lang/Object;

    .line 130
    iput-object v4, p0, Landroidx/compose/runtime/w8$b;->b:Ljava/lang/Object;

    .line 132
    iput-object v1, p0, Landroidx/compose/runtime/w8$b;->c:Ljava/lang/Object;

    .line 134
    iput v3, p0, Landroidx/compose/runtime/w8$b;->d:I

    .line 136
    invoke-interface {v4, p0}, Lkotlinx/coroutines/channels/l0;->X(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 139
    move-result-object p1

    .line 140
    if-ne p1, v0, :cond_7

    .line 142
    goto :goto_3

    .line 143
    :cond_7
    :goto_2
    iget-object p1, p0, Landroidx/compose/runtime/w8$b;->g:Lkotlin/jvm/functions/Function0;

    .line 145
    invoke-virtual {v5, v4, p1}, Landroidx/compose/runtime/z7;->c(Lkotlinx/coroutines/channels/m0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 148
    move-result-object p1

    .line 149
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 152
    move-result v7

    .line 153
    if-nez v7, :cond_6

    .line 155
    iput-object v6, p0, Landroidx/compose/runtime/w8$b;->e:Ljava/lang/Object;

    .line 157
    iput-object v5, p0, Landroidx/compose/runtime/w8$b;->a:Ljava/lang/Object;

    .line 159
    iput-object v4, p0, Landroidx/compose/runtime/w8$b;->b:Ljava/lang/Object;

    .line 161
    iput-object p1, p0, Landroidx/compose/runtime/w8$b;->c:Ljava/lang/Object;

    .line 163
    iput v2, p0, Landroidx/compose/runtime/w8$b;->d:I

    .line 165
    invoke-interface {v6, p1, p0}, Lkotlinx/coroutines/flow/j;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 168
    move-result-object v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 169
    if-ne v1, v0, :cond_8

    .line 171
    :goto_3
    return-object v0

    .line 172
    :cond_8
    move-object v1, p1

    .line 173
    goto :goto_1

    .line 174
    :catchall_1
    move-exception v0

    .line 175
    move-object v4, p1

    .line 176
    move-object p1, v0

    .line 177
    :goto_4
    invoke-virtual {v5, v4}, Landroidx/compose/runtime/z7;->b(Lkotlinx/coroutines/channels/m0;)V

    .line 180
    iget-object v0, p0, Landroidx/compose/runtime/w8$b;->f:Landroidx/compose/runtime/z7;

    .line 182
    if-nez v0, :cond_9

    .line 184
    invoke-virtual {v5}, Landroidx/compose/runtime/z7;->a()V

    .line 187
    :cond_9
    throw p1
.end method

.method public final j(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/j<",
            "-TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/runtime/w8$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/runtime/w8$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/runtime/w8$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
