.class final Landroidx/room/coroutines/r$b;
.super Ljava/lang/Object;
.source "ConnectionPoolImpl.kt"

# interfaces
.implements Landroidx/room/u2;
.implements Landroidx/room/coroutines/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/room/coroutines/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/room/u2<",
        "TT;>;",
        "Landroidx/room/coroutines/s;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl$TransactionImpl\n+ 2 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,624:1\n551#2,11:625\n551#2,11:636\n116#3,10:647\n*S KotlinDebug\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl$TransactionImpl\n*L\n539#1:625,11\n541#1:636,11\n545#1:647,10\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0001\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0082\u0004\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J2\u0010\u000c\u001a\u00028\u0001\"\u0004\u0008\u0001\u0010\u00062\u0006\u0010\u0008\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00010\tH\u0096@\u00a2\u0006\u0004\u0008\u000c\u0010\rJ@\u0010\u0011\u001a\u00028\u0001\"\u0004\u0008\u0001\u0010\u00062(\u0010\u000b\u001a$\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\u0002\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0096@\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0000H\u0096@\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001b"
    }
    d2 = {
        "Landroidx/room/coroutines/r$b;",
        "T",
        "Landroidx/room/u2;",
        "Landroidx/room/coroutines/s;",
        "<init>",
        "(Landroidx/room/coroutines/r;)V",
        "R",
        "",
        "sql",
        "Lkotlin/Function1;",
        "Lu3/f;",
        "block",
        "c",
        "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lkotlin/Function2;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "f",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "result",
        "",
        "a",
        "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lu3/c;",
        "b",
        "()Lu3/c;",
        "rawConnection",
        "room-runtime"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl$TransactionImpl\n+ 2 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,624:1\n551#2,11:625\n551#2,11:636\n116#3,10:647\n*S KotlinDebug\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl$TransactionImpl\n*L\n539#1:625,11\n541#1:636,11\n545#1:647,10\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/room/coroutines/r;


# direct methods
.method public constructor <init>(Landroidx/room/coroutines/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/room/coroutines/r$b;->a:Landroidx/room/coroutines/r;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/room/coroutines/r$b$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/room/coroutines/r$b$a;

    .line 8
    iget v1, v0, Landroidx/room/coroutines/r$b$a;->f:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/room/coroutines/r$b$a;->f:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/room/coroutines/r$b$a;

    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/room/coroutines/r$b$a;-><init>(Landroidx/room/coroutines/r$b;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/room/coroutines/r$b$a;->d:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/room/coroutines/r$b$a;->f:I

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 35
    if-eq v2, v4, :cond_1

    .line 37
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 39
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 41
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    throw p1

    .line 45
    :cond_1
    iget-object p1, v0, Landroidx/room/coroutines/r$b$a;->c:Ljava/lang/Object;

    .line 47
    check-cast p1, Lkotlinx/coroutines/sync/a;

    .line 49
    iget-object v1, v0, Landroidx/room/coroutines/r$b$a;->b:Ljava/lang/Object;

    .line 51
    check-cast v1, Landroidx/room/coroutines/r;

    .line 53
    iget-object v0, v0, Landroidx/room/coroutines/r$b$a;->a:Ljava/lang/Object;

    .line 55
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 62
    iget-object p2, p0, Landroidx/room/coroutines/r$b;->a:Landroidx/room/coroutines/r;

    .line 64
    invoke-static {p2}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 67
    move-result v2

    .line 68
    const/16 v5, 0x15

    .line 70
    if-nez v2, :cond_6

    .line 72
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {p2}, Landroidx/room/coroutines/r;->n()Landroidx/room/coroutines/b;

    .line 79
    move-result-object v6

    .line 80
    invoke-interface {v2, v6}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 83
    move-result-object v2

    .line 84
    check-cast v2, Landroidx/room/coroutines/a;

    .line 86
    if-eqz v2, :cond_5

    .line 88
    invoke-virtual {v2}, Landroidx/room/coroutines/a;->c()Landroidx/room/coroutines/r;

    .line 91
    move-result-object v2

    .line 92
    if-ne v2, p2, :cond_5

    .line 94
    invoke-static {p2}, Landroidx/room/coroutines/r;->i(Landroidx/room/coroutines/r;)Lkotlin/collections/ArrayDeque;

    .line 97
    move-result-object v2

    .line 98
    invoke-virtual {v2}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 101
    move-result v2

    .line 102
    if-nez v2, :cond_4

    .line 104
    invoke-virtual {p2}, Landroidx/room/coroutines/r;->o()Landroidx/room/coroutines/k;

    .line 107
    move-result-object v2

    .line 108
    iput-object p1, v0, Landroidx/room/coroutines/r$b$a;->a:Ljava/lang/Object;

    .line 110
    iput-object p2, v0, Landroidx/room/coroutines/r$b$a;->b:Ljava/lang/Object;

    .line 112
    iput-object v2, v0, Landroidx/room/coroutines/r$b$a;->c:Ljava/lang/Object;

    .line 114
    iput v4, v0, Landroidx/room/coroutines/r$b$a;->f:I

    .line 116
    invoke-virtual {v2, v3, v0}, Landroidx/room/coroutines/k;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 119
    move-result-object v0

    .line 120
    if-ne v0, v1, :cond_3

    .line 122
    return-object v1

    .line 123
    :cond_3
    move-object v0, p1

    .line 124
    move-object v1, p2

    .line 125
    move-object p1, v2

    .line 126
    :goto_1
    :try_start_0
    invoke-static {v1}, Landroidx/room/coroutines/r;->i(Landroidx/room/coroutines/r;)Lkotlin/collections/ArrayDeque;

    .line 129
    move-result-object p2

    .line 130
    invoke-virtual {p2}, Lkotlin/collections/ArrayDeque;->last()Ljava/lang/Object;

    .line 133
    move-result-object p2

    .line 134
    check-cast p2, Landroidx/room/coroutines/r$c;

    .line 136
    invoke-virtual {p2, v4}, Landroidx/room/coroutines/r$c;->c(Z)V

    .line 139
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 141
    invoke-interface {p1, v3}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 144
    new-instance p1, Landroidx/room/coroutines/c$a;

    .line 146
    invoke-direct {p1, v0}, Landroidx/room/coroutines/c$a;-><init>(Ljava/lang/Object;)V

    .line 149
    throw p1

    .line 150
    :catchall_0
    move-exception p2

    .line 151
    invoke-interface {p1, v3}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 154
    throw p2

    .line 155
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 157
    const-string p2, "Not in a transaction"

    .line 159
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 162
    throw p1

    .line 163
    :cond_5
    const-string p1, "Attempted to use connection on a different coroutine"

    .line 165
    invoke-static {v5, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 168
    throw v3

    .line 169
    :cond_6
    const-string p1, "Connection is recycled"

    .line 171
    invoke-static {v5, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 174
    throw v3
.end method

.method public b()Lu3/c;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r$b;->a:Landroidx/room/coroutines/r;

    .line 3
    invoke-virtual {v0}, Landroidx/room/coroutines/r;->b()Lu3/c;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public c(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lu3/f;",
            "+TR;>;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r$b;->a:Landroidx/room/coroutines/r;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/room/coroutines/r;->c(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public f(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/room/u2<",
            "TR;>;-",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r$b;->a:Landroidx/room/coroutines/r;

    .line 3
    invoke-static {v0}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 6
    move-result v1

    .line 7
    const/16 v2, 0x15

    .line 9
    const/4 v3, 0x0

    .line 10
    if-nez v1, :cond_1

    .line 12
    invoke-interface {p2}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0}, Landroidx/room/coroutines/r;->n()Landroidx/room/coroutines/b;

    .line 19
    move-result-object v4

    .line 20
    invoke-interface {v1, v4}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroidx/room/coroutines/a;

    .line 26
    if-eqz v1, :cond_0

    .line 28
    invoke-virtual {v1}, Landroidx/room/coroutines/a;->c()Landroidx/room/coroutines/r;

    .line 31
    move-result-object v1

    .line 32
    if-ne v1, v0, :cond_0

    .line 34
    invoke-static {v0, v3, p1, p2}, Landroidx/room/coroutines/r;->k(Landroidx/room/coroutines/r;Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 37
    move-result-object p1

    .line 38
    return-object p1

    .line 39
    :cond_0
    const-string p1, "Attempted to use connection on a different coroutine"

    .line 41
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 44
    throw v3

    .line 45
    :cond_1
    const-string p1, "Connection is recycled"

    .line 47
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 50
    throw v3
.end method
