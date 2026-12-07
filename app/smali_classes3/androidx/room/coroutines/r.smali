.class final Landroidx/room/coroutines/r;
.super Ljava/lang/Object;
.source "ConnectionPoolImpl.kt"

# interfaces
.implements Landroidx/room/v2;
.implements Landroidx/room/coroutines/s;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/room/coroutines/r$a;,
        Landroidx/room/coroutines/r$b;,
        Landroidx/room/coroutines/r$c;,
        Landroidx/room/coroutines/r$d;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,624:1\n551#1,11:625\n551#1,11:646\n551#1,11:657\n116#2,7:636\n124#2,2:644\n116#2,10:668\n116#2,10:678\n1#3:643\n*S KotlinDebug\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl\n*L\n434#1:625,11\n443#1:646,11\n445#1:657,11\n435#1:636,7\n435#1:644,2\n490#1:668,10\n507#1:678,10\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0003#.*B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJO\u0010\u0014\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u000b2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c2-\u0010\u0013\u001a)\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u000f\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000e\u00a2\u0006\u0002\u0008\u0012H\u0082@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000cH\u0082@\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0007H\u0082@\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ$\u0010\u001d\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u000b2\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001cH\u0082H\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ2\u0010#\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u000b2\u0006\u0010 \u001a\u00020\u001f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00028\u00000!H\u0096@\u00a2\u0006\u0004\u0008#\u0010$JM\u0010%\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u000b2\u0006\u0010\r\u001a\u00020\u000c2-\u0010\u0013\u001a)\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u000f\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000e\u00a2\u0006\u0002\u0008\u0012H\u0096@\u00a2\u0006\u0004\u0008%\u0010\u0015J\u0010\u0010&\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0004\u0008&\u0010\'J\r\u0010(\u001a\u00020\u0016\u00a2\u0006\u0004\u0008(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008*\u0010+\u001a\u0004\u0008,\u0010-R\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008.\u0010/\u001a\u0004\u00080\u00101R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008#\u00102\u001a\u0004\u00083\u00104R\u001a\u00108\u001a\u0008\u0012\u0004\u0012\u000206058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u00107R\u0016\u00109\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008&\u00102R\u0014\u0010<\u001a\u00020:8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008.\u0010;\u00a8\u0006="
    }
    d2 = {
        "Landroidx/room/coroutines/r;",
        "Landroidx/room/v2;",
        "Landroidx/room/coroutines/s;",
        "Landroidx/room/coroutines/b;",
        "connectionElementKey",
        "Landroidx/room/coroutines/k;",
        "delegate",
        "",
        "isReadOnly",
        "<init>",
        "(Landroidx/room/coroutines/b;Landroidx/room/coroutines/k;Z)V",
        "R",
        "Landroidx/room/v2$a;",
        "type",
        "Lkotlin/Function2;",
        "Landroidx/room/u2;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "r",
        "(Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "l",
        "(Landroidx/room/v2$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "success",
        "m",
        "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lkotlin/Function0;",
        "s",
        "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "sql",
        "Lkotlin/Function1;",
        "Lu3/f;",
        "c",
        "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "d",
        "e",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "q",
        "()V",
        "a",
        "Landroidx/room/coroutines/b;",
        "n",
        "()Landroidx/room/coroutines/b;",
        "b",
        "Landroidx/room/coroutines/k;",
        "o",
        "()Landroidx/room/coroutines/k;",
        "Z",
        "p",
        "()Z",
        "Lkotlin/collections/ArrayDeque;",
        "Landroidx/room/coroutines/r$c;",
        "Lkotlin/collections/ArrayDeque;",
        "transactionStack",
        "isRecycled",
        "Lu3/c;",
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
        "SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,624:1\n551#1,11:625\n551#1,11:646\n551#1,11:657\n116#2,7:636\n124#2,2:644\n116#2,10:668\n116#2,10:678\n1#3:643\n*S KotlinDebug\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl\n*L\n434#1:625,11\n443#1:646,11\n445#1:657,11\n435#1:636,7\n435#1:644,2\n490#1:668,10\n507#1:678,10\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/room/coroutines/b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/room/coroutines/k;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Z

.field private final d:Lkotlin/collections/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/collections/ArrayDeque<",
            "Landroidx/room/coroutines/r$c;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private volatile e:Z


# direct methods
.method public constructor <init>(Landroidx/room/coroutines/b;Landroidx/room/coroutines/k;Z)V
    .locals 1
    .param p1    # Landroidx/room/coroutines/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/room/coroutines/k;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "connectionElementKey"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "delegate"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, Landroidx/room/coroutines/r;->a:Landroidx/room/coroutines/b;

    .line 16
    iput-object p2, p0, Landroidx/room/coroutines/r;->b:Landroidx/room/coroutines/k;

    .line 18
    iput-boolean p3, p0, Landroidx/room/coroutines/r;->c:Z

    .line 20
    new-instance p1, Lkotlin/collections/ArrayDeque;

    .line 22
    invoke-direct {p1}, Lkotlin/collections/ArrayDeque;-><init>()V

    .line 25
    iput-object p1, p0, Landroidx/room/coroutines/r;->d:Lkotlin/collections/ArrayDeque;

    .line 27
    return-void
.end method

.method public static final synthetic g(Landroidx/room/coroutines/r;Landroidx/room/v2$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/room/coroutines/r;->l(Landroidx/room/v2$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic h(Landroidx/room/coroutines/r;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/room/coroutines/r;->m(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic i(Landroidx/room/coroutines/r;)Lkotlin/collections/ArrayDeque;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/room/coroutines/r;->d:Lkotlin/collections/ArrayDeque;

    .line 3
    return-object p0
.end method

.method public static final synthetic j(Landroidx/room/coroutines/r;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/room/coroutines/r;->e:Z

    .line 3
    return p0
.end method

.method public static final synthetic k(Landroidx/room/coroutines/r;Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/room/coroutines/r;->r(Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final l(Landroidx/room/v2$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/room/v2$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "SAVEPOINT \'"

    .line 3
    instance-of v1, p2, Landroidx/room/coroutines/r$e;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    move-object v1, p2

    .line 8
    check-cast v1, Landroidx/room/coroutines/r$e;

    .line 10
    iget v2, v1, Landroidx/room/coroutines/r$e;->e:I

    .line 12
    const/high16 v3, -0x80000000

    .line 14
    and-int v4, v2, v3

    .line 16
    if-eqz v4, :cond_0

    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Landroidx/room/coroutines/r$e;->e:I

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Landroidx/room/coroutines/r$e;

    .line 24
    invoke-direct {v1, p0, p2}, Landroidx/room/coroutines/r$e;-><init>(Landroidx/room/coroutines/r;Lkotlin/coroutines/Continuation;)V

    .line 27
    :goto_0
    iget-object p2, v1, Landroidx/room/coroutines/r$e;->c:Ljava/lang/Object;

    .line 29
    sget-object v2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 31
    iget v3, v1, Landroidx/room/coroutines/r$e;->e:I

    .line 33
    const/4 v4, 0x1

    .line 34
    const/4 v5, 0x0

    .line 35
    if-eqz v3, :cond_2

    .line 37
    if-ne v3, v4, :cond_1

    .line 39
    iget-object p1, v1, Landroidx/room/coroutines/r$e;->b:Ljava/lang/Object;

    .line 41
    check-cast p1, Lkotlinx/coroutines/sync/a;

    .line 43
    iget-object v1, v1, Landroidx/room/coroutines/r$e;->a:Ljava/lang/Object;

    .line 45
    check-cast v1, Landroidx/room/v2$a;

    .line 47
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 50
    move-object p2, p1

    .line 51
    move-object p1, v1

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 55
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    throw p1

    .line 61
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 64
    iget-object p2, p0, Landroidx/room/coroutines/r;->b:Landroidx/room/coroutines/k;

    .line 66
    iput-object p1, v1, Landroidx/room/coroutines/r$e;->a:Ljava/lang/Object;

    .line 68
    iput-object p2, v1, Landroidx/room/coroutines/r$e;->b:Ljava/lang/Object;

    .line 70
    iput v4, v1, Landroidx/room/coroutines/r$e;->e:I

    .line 72
    invoke-interface {p2, v5, v1}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 75
    move-result-object v1

    .line 76
    if-ne v1, v2, :cond_3

    .line 78
    return-object v2

    .line 79
    :cond_3
    :goto_1
    :try_start_0
    iget-object v1, p0, Landroidx/room/coroutines/r;->d:Lkotlin/collections/ArrayDeque;

    .line 81
    invoke-virtual {v1}, Lkotlin/collections/ArrayDeque;->b()I

    .line 84
    move-result v1

    .line 85
    iget-object v2, p0, Landroidx/room/coroutines/r;->d:Lkotlin/collections/ArrayDeque;

    .line 87
    invoke-virtual {v2}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 90
    move-result v2

    .line 91
    if-eqz v2, :cond_7

    .line 93
    sget-object v0, Landroidx/room/coroutines/r$d;->a:[I

    .line 95
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 98
    move-result p1

    .line 99
    aget p1, v0, p1

    .line 101
    if-eq p1, v4, :cond_6

    .line 103
    const/4 v0, 0x2

    .line 104
    if-eq p1, v0, :cond_5

    .line 106
    const/4 v0, 0x3

    .line 107
    if-ne p1, v0, :cond_4

    .line 109
    iget-object p1, p0, Landroidx/room/coroutines/r;->b:Landroidx/room/coroutines/k;

    .line 111
    const-string v0, "BEGIN EXCLUSIVE TRANSACTION"

    .line 113
    invoke-static {p1, v0}, Lu3/b;->a(Lu3/c;Ljava/lang/String;)V

    .line 116
    goto :goto_2

    .line 117
    :catchall_0
    move-exception p1

    .line 118
    goto :goto_3

    .line 119
    :cond_4
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 121
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 124
    throw p1

    .line 125
    :cond_5
    iget-object p1, p0, Landroidx/room/coroutines/r;->b:Landroidx/room/coroutines/k;

    .line 127
    const-string v0, "BEGIN IMMEDIATE TRANSACTION"

    .line 129
    invoke-static {p1, v0}, Lu3/b;->a(Lu3/c;Ljava/lang/String;)V

    .line 132
    goto :goto_2

    .line 133
    :cond_6
    iget-object p1, p0, Landroidx/room/coroutines/r;->b:Landroidx/room/coroutines/k;

    .line 135
    const-string v0, "BEGIN DEFERRED TRANSACTION"

    .line 137
    invoke-static {p1, v0}, Lu3/b;->a(Lu3/c;Ljava/lang/String;)V

    .line 140
    goto :goto_2

    .line 141
    :cond_7
    iget-object p1, p0, Landroidx/room/coroutines/r;->b:Landroidx/room/coroutines/k;

    .line 143
    new-instance v2, Ljava/lang/StringBuilder;

    .line 145
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 148
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 151
    const/16 v0, 0x27

    .line 153
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 156
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 159
    move-result-object v0

    .line 160
    invoke-static {p1, v0}, Lu3/b;->a(Lu3/c;Ljava/lang/String;)V

    .line 163
    :goto_2
    iget-object p1, p0, Landroidx/room/coroutines/r;->d:Lkotlin/collections/ArrayDeque;

    .line 165
    new-instance v0, Landroidx/room/coroutines/r$c;

    .line 167
    const/4 v2, 0x0

    .line 168
    invoke-direct {v0, v1, v2}, Landroidx/room/coroutines/r$c;-><init>(IZ)V

    .line 171
    invoke-virtual {p1, v0}, Lkotlin/collections/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 174
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 176
    invoke-interface {p2, v5}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 179
    return-object p1

    .line 180
    :goto_3
    invoke-interface {p2, v5}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 183
    throw p1
.end method

.method private final m(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "ROLLBACK TRANSACTION TO SAVEPOINT \'"

    .line 3
    const-string v1, "RELEASE SAVEPOINT \'"

    .line 5
    instance-of v2, p2, Landroidx/room/coroutines/r$f;

    .line 7
    if-eqz v2, :cond_0

    .line 9
    move-object v2, p2

    .line 10
    check-cast v2, Landroidx/room/coroutines/r$f;

    .line 12
    iget v3, v2, Landroidx/room/coroutines/r$f;->e:I

    .line 14
    const/high16 v4, -0x80000000

    .line 16
    and-int v5, v3, v4

    .line 18
    if-eqz v5, :cond_0

    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Landroidx/room/coroutines/r$f;->e:I

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Landroidx/room/coroutines/r$f;

    .line 26
    invoke-direct {v2, p0, p2}, Landroidx/room/coroutines/r$f;-><init>(Landroidx/room/coroutines/r;Lkotlin/coroutines/Continuation;)V

    .line 29
    :goto_0
    iget-object p2, v2, Landroidx/room/coroutines/r$f;->c:Ljava/lang/Object;

    .line 31
    sget-object v3, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 33
    iget v4, v2, Landroidx/room/coroutines/r$f;->e:I

    .line 35
    const/4 v5, 0x1

    .line 36
    const/4 v6, 0x0

    .line 37
    if-eqz v4, :cond_2

    .line 39
    if-ne v4, v5, :cond_1

    .line 41
    iget-boolean p1, v2, Landroidx/room/coroutines/r$f;->a:Z

    .line 43
    iget-object v2, v2, Landroidx/room/coroutines/r$f;->b:Ljava/lang/Object;

    .line 45
    check-cast v2, Lkotlinx/coroutines/sync/a;

    .line 47
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 53
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    throw p1

    .line 59
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 62
    iget-object p2, p0, Landroidx/room/coroutines/r;->b:Landroidx/room/coroutines/k;

    .line 64
    iput-object p2, v2, Landroidx/room/coroutines/r$f;->b:Ljava/lang/Object;

    .line 66
    iput-boolean p1, v2, Landroidx/room/coroutines/r$f;->a:Z

    .line 68
    iput v5, v2, Landroidx/room/coroutines/r$f;->e:I

    .line 70
    invoke-interface {p2, v6, v2}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 73
    move-result-object v2

    .line 74
    if-ne v2, v3, :cond_3

    .line 76
    return-object v3

    .line 77
    :cond_3
    move-object v2, p2

    .line 78
    :goto_1
    :try_start_0
    iget-object p2, p0, Landroidx/room/coroutines/r;->d:Lkotlin/collections/ArrayDeque;

    .line 80
    invoke-virtual {p2}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 83
    move-result p2

    .line 84
    if-nez p2, :cond_7

    .line 86
    iget-object p2, p0, Landroidx/room/coroutines/r;->d:Lkotlin/collections/ArrayDeque;

    .line 88
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->Q0(Ljava/util/List;)Ljava/lang/Object;

    .line 91
    move-result-object p2

    .line 92
    check-cast p2, Landroidx/room/coroutines/r$c;

    .line 94
    const/16 v3, 0x27

    .line 96
    if-eqz p1, :cond_5

    .line 98
    invoke-virtual {p2}, Landroidx/room/coroutines/r$c;->b()Z

    .line 101
    move-result p1

    .line 102
    if-nez p1, :cond_5

    .line 104
    iget-object p1, p0, Landroidx/room/coroutines/r;->d:Lkotlin/collections/ArrayDeque;

    .line 106
    invoke-virtual {p1}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 109
    move-result p1

    .line 110
    if-eqz p1, :cond_4

    .line 112
    iget-object p1, p0, Landroidx/room/coroutines/r;->b:Landroidx/room/coroutines/k;

    .line 114
    const-string p2, "END TRANSACTION"

    .line 116
    invoke-static {p1, p2}, Lu3/b;->a(Lu3/c;Ljava/lang/String;)V

    .line 119
    goto :goto_2

    .line 120
    :catchall_0
    move-exception p1

    .line 121
    goto :goto_3

    .line 122
    :cond_4
    iget-object p1, p0, Landroidx/room/coroutines/r;->b:Landroidx/room/coroutines/k;

    .line 124
    new-instance v0, Ljava/lang/StringBuilder;

    .line 126
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 129
    invoke-virtual {p2}, Landroidx/room/coroutines/r$c;->a()I

    .line 132
    move-result p2

    .line 133
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 136
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 139
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    move-result-object p2

    .line 143
    invoke-static {p1, p2}, Lu3/b;->a(Lu3/c;Ljava/lang/String;)V

    .line 146
    goto :goto_2

    .line 147
    :cond_5
    iget-object p1, p0, Landroidx/room/coroutines/r;->d:Lkotlin/collections/ArrayDeque;

    .line 149
    invoke-virtual {p1}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 152
    move-result p1

    .line 153
    if-eqz p1, :cond_6

    .line 155
    iget-object p1, p0, Landroidx/room/coroutines/r;->b:Landroidx/room/coroutines/k;

    .line 157
    const-string p2, "ROLLBACK TRANSACTION"

    .line 159
    invoke-static {p1, p2}, Lu3/b;->a(Lu3/c;Ljava/lang/String;)V

    .line 162
    goto :goto_2

    .line 163
    :cond_6
    iget-object p1, p0, Landroidx/room/coroutines/r;->b:Landroidx/room/coroutines/k;

    .line 165
    new-instance v1, Ljava/lang/StringBuilder;

    .line 167
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 170
    invoke-virtual {p2}, Landroidx/room/coroutines/r$c;->a()I

    .line 173
    move-result p2

    .line 174
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 177
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 180
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    move-result-object p2

    .line 184
    invoke-static {p1, p2}, Lu3/b;->a(Lu3/c;Ljava/lang/String;)V

    .line 187
    :goto_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 189
    invoke-interface {v2, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 192
    return-object p1

    .line 193
    :cond_7
    :try_start_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 195
    const-string p2, "Not in a transaction"

    .line 197
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 200
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 201
    :goto_3
    invoke-interface {v2, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 204
    throw p1
.end method

.method private final r(Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/room/v2$a;",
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

    .prologue
    .line 1
    instance-of v0, p3, Landroidx/room/coroutines/r$g;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/room/coroutines/r$g;

    .line 8
    iget v1, v0, Landroidx/room/coroutines/r$g;->f:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/room/coroutines/r$g;->f:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/room/coroutines/r$g;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/room/coroutines/r$g;-><init>(Landroidx/room/coroutines/r;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/room/coroutines/r$g;->d:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/room/coroutines/r$g;->f:I

    .line 31
    const/4 v3, 0x5

    .line 32
    const/4 v4, 0x4

    .line 33
    const/4 v5, 0x3

    .line 34
    const/4 v6, 0x2

    .line 35
    const/4 v7, 0x0

    .line 36
    const/4 v8, 0x1

    .line 37
    const/4 v9, 0x0

    .line 38
    if-eqz v2, :cond_6

    .line 40
    if-eq v2, v8, :cond_5

    .line 42
    if-eq v2, v6, :cond_4

    .line 44
    if-eq v2, v5, :cond_3

    .line 46
    if-eq v2, v4, :cond_2

    .line 48
    if-eq v2, v3, :cond_1

    .line 50
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 52
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    throw p1

    .line 58
    :cond_1
    iget-object p1, v0, Landroidx/room/coroutines/r$g;->b:Ljava/lang/Object;

    .line 60
    check-cast p1, Ljava/lang/Throwable;

    .line 62
    iget-object p2, v0, Landroidx/room/coroutines/r$g;->a:Ljava/lang/Object;

    .line 64
    check-cast p2, Ljava/lang/Throwable;

    .line 66
    :try_start_0
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/database/SQLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    goto/16 :goto_7

    .line 71
    :catch_0
    move-exception p3

    .line 72
    goto/16 :goto_6

    .line 74
    :cond_2
    iget-object p1, v0, Landroidx/room/coroutines/r$g;->a:Ljava/lang/Object;

    .line 76
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 79
    return-object p1

    .line 80
    :cond_3
    iget-object p1, v0, Landroidx/room/coroutines/r$g;->a:Ljava/lang/Object;

    .line 82
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 85
    return-object p1

    .line 86
    :cond_4
    iget p1, v0, Landroidx/room/coroutines/r$g;->c:I

    .line 88
    :try_start_1
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 91
    goto :goto_2

    .line 92
    :catchall_0
    move-exception p1

    .line 93
    goto :goto_3

    .line 94
    :cond_5
    iget-object p1, v0, Landroidx/room/coroutines/r$g;->a:Ljava/lang/Object;

    .line 96
    move-object p2, p1

    .line 97
    check-cast p2, Lkotlin/jvm/functions/Function2;

    .line 99
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 102
    goto :goto_1

    .line 103
    :cond_6
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 106
    if-nez p1, :cond_7

    .line 108
    sget-object p1, Landroidx/room/v2$a;->DEFERRED:Landroidx/room/v2$a;

    .line 110
    :cond_7
    iput-object p2, v0, Landroidx/room/coroutines/r$g;->a:Ljava/lang/Object;

    .line 112
    iput v8, v0, Landroidx/room/coroutines/r$g;->f:I

    .line 114
    invoke-direct {p0, p1, v0}, Landroidx/room/coroutines/r;->l(Landroidx/room/v2$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 117
    move-result-object p1

    .line 118
    if-ne p1, v1, :cond_8

    .line 120
    goto :goto_5

    .line 121
    :cond_8
    :goto_1
    :try_start_2
    new-instance p1, Landroidx/room/coroutines/r$b;

    .line 123
    invoke-direct {p1, p0}, Landroidx/room/coroutines/r$b;-><init>(Landroidx/room/coroutines/r;)V

    .line 126
    iput-object v9, v0, Landroidx/room/coroutines/r$g;->a:Ljava/lang/Object;

    .line 128
    iput v8, v0, Landroidx/room/coroutines/r$g;->c:I

    .line 130
    iput v6, v0, Landroidx/room/coroutines/r$g;->f:I

    .line 132
    invoke-interface {p2, p1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    move-result-object p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 136
    if-ne p3, v1, :cond_9

    .line 138
    goto :goto_5

    .line 139
    :cond_9
    move p1, v8

    .line 140
    :goto_2
    if-eqz p1, :cond_a

    .line 142
    move v7, v8

    .line 143
    :cond_a
    iput-object p3, v0, Landroidx/room/coroutines/r$g;->a:Ljava/lang/Object;

    .line 145
    iput v5, v0, Landroidx/room/coroutines/r$g;->f:I

    .line 147
    invoke-direct {p0, v7, v0}, Landroidx/room/coroutines/r;->m(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 150
    move-result-object p1

    .line 151
    if-ne p1, v1, :cond_b

    .line 153
    goto :goto_5

    .line 154
    :cond_b
    return-object p3

    .line 155
    :goto_3
    :try_start_3
    instance-of p2, p1, Landroidx/room/coroutines/c$a;

    .line 157
    if-eqz p2, :cond_d

    .line 159
    check-cast p1, Landroidx/room/coroutines/c$a;

    .line 161
    invoke-virtual {p1}, Landroidx/room/coroutines/c$a;->a()Ljava/lang/Object;

    .line 164
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 165
    iput-object p1, v0, Landroidx/room/coroutines/r$g;->a:Ljava/lang/Object;

    .line 167
    iput v4, v0, Landroidx/room/coroutines/r$g;->f:I

    .line 169
    invoke-direct {p0, v7, v0}, Landroidx/room/coroutines/r;->m(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 172
    move-result-object p2

    .line 173
    if-ne p2, v1, :cond_c

    .line 175
    goto :goto_5

    .line 176
    :cond_c
    return-object p1

    .line 177
    :catchall_1
    move-exception p1

    .line 178
    goto :goto_4

    .line 179
    :cond_d
    :try_start_4
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 180
    :catchall_2
    move-exception p2

    .line 181
    move-object v9, p1

    .line 182
    move-object p1, p2

    .line 183
    :goto_4
    :try_start_5
    iput-object v9, v0, Landroidx/room/coroutines/r$g;->a:Ljava/lang/Object;

    .line 185
    iput-object p1, v0, Landroidx/room/coroutines/r$g;->b:Ljava/lang/Object;

    .line 187
    iput v3, v0, Landroidx/room/coroutines/r$g;->f:I

    .line 189
    invoke-direct {p0, v7, v0}, Landroidx/room/coroutines/r;->m(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 192
    move-result-object p2
    :try_end_5
    .catch Landroid/database/SQLException; {:try_start_5 .. :try_end_5} :catch_1

    .line 193
    if-ne p2, v1, :cond_e

    .line 195
    :goto_5
    return-object v1

    .line 196
    :catch_1
    move-exception p3

    .line 197
    move-object p2, v9

    .line 198
    :goto_6
    if-eqz p2, :cond_f

    .line 200
    invoke-static {p2, p3}, Lkotlin/ExceptionsKt;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 203
    :cond_e
    :goto_7
    throw p1

    .line 204
    :cond_f
    throw p3
.end method

.method private final s(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function0<",
            "+TR;>;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean p1, p0, Landroidx/room/coroutines/r;->e:Z

    .line 3
    const/4 p2, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 6
    const/16 p1, 0x15

    .line 8
    const-string v0, "Connection is recycled"

    .line 10
    invoke-static {p1, v0}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 13
    throw p2

    .line 14
    :cond_0
    throw p2
.end method


# virtual methods
.method public b()Lu3/c;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r;->b:Landroidx/room/coroutines/k;

    .line 3
    return-object v0
.end method

.method public c(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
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
    instance-of v0, p3, Landroidx/room/coroutines/r$h;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/room/coroutines/r$h;

    .line 8
    iget v1, v0, Landroidx/room/coroutines/r$h;->f:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/room/coroutines/r$h;->f:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/room/coroutines/r$h;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/room/coroutines/r$h;-><init>(Landroidx/room/coroutines/r;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/room/coroutines/r$h;->d:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/room/coroutines/r$h;->f:I

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 35
    if-ne v2, v4, :cond_1

    .line 37
    iget-object p1, v0, Landroidx/room/coroutines/r$h;->c:Ljava/lang/Object;

    .line 39
    check-cast p1, Lkotlinx/coroutines/sync/a;

    .line 41
    iget-object p2, v0, Landroidx/room/coroutines/r$h;->b:Ljava/lang/Object;

    .line 43
    check-cast p2, Lkotlin/jvm/functions/Function1;

    .line 45
    iget-object v0, v0, Landroidx/room/coroutines/r$h;->a:Ljava/lang/Object;

    .line 47
    check-cast v0, Ljava/lang/String;

    .line 49
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 52
    move-object p3, p1

    .line 53
    move-object p1, v0

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 57
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    throw p1

    .line 63
    :cond_2
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 66
    iget-boolean p3, p0, Landroidx/room/coroutines/r;->e:Z

    .line 68
    const/16 v2, 0x15

    .line 70
    if-nez p3, :cond_5

    .line 72
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 75
    move-result-object p3

    .line 76
    iget-object v5, p0, Landroidx/room/coroutines/r;->a:Landroidx/room/coroutines/b;

    .line 78
    invoke-interface {p3, v5}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 81
    move-result-object p3

    .line 82
    check-cast p3, Landroidx/room/coroutines/a;

    .line 84
    if-eqz p3, :cond_4

    .line 86
    invoke-virtual {p3}, Landroidx/room/coroutines/a;->c()Landroidx/room/coroutines/r;

    .line 89
    move-result-object p3

    .line 90
    if-ne p3, p0, :cond_4

    .line 92
    iget-object p3, p0, Landroidx/room/coroutines/r;->b:Landroidx/room/coroutines/k;

    .line 94
    iput-object p1, v0, Landroidx/room/coroutines/r$h;->a:Ljava/lang/Object;

    .line 96
    iput-object p2, v0, Landroidx/room/coroutines/r$h;->b:Ljava/lang/Object;

    .line 98
    iput-object p3, v0, Landroidx/room/coroutines/r$h;->c:Ljava/lang/Object;

    .line 100
    iput v4, v0, Landroidx/room/coroutines/r$h;->f:I

    .line 102
    invoke-virtual {p3, v3, v0}, Landroidx/room/coroutines/k;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 105
    move-result-object v0

    .line 106
    if-ne v0, v1, :cond_3

    .line 108
    return-object v1

    .line 109
    :cond_3
    :goto_1
    :try_start_0
    new-instance v0, Landroidx/room/coroutines/r$a;

    .line 111
    iget-object v1, p0, Landroidx/room/coroutines/r;->b:Landroidx/room/coroutines/k;

    .line 113
    invoke-virtual {v1, p1}, Landroidx/room/coroutines/k;->F2(Ljava/lang/String;)Lu3/f;

    .line 116
    move-result-object p1

    .line 117
    invoke-direct {v0, p0, p1}, Landroidx/room/coroutines/r$a;-><init>(Landroidx/room/coroutines/r;Lu3/f;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 120
    :try_start_1
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 124
    :try_start_2
    invoke-static {v0}, Landroidx/activity/c1;->a(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 127
    invoke-interface {p3, v3}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 130
    return-object p1

    .line 131
    :catchall_0
    move-exception p1

    .line 132
    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 133
    :catchall_1
    move-exception p2

    .line 134
    :try_start_4
    invoke-static {v0, p1}, Lkotlin/jdk7/AutoCloseableKt;->c(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 137
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 138
    :catchall_2
    move-exception p1

    .line 139
    invoke-interface {p3, v3}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 142
    throw p1

    .line 143
    :cond_4
    const-string p1, "Attempted to use connection on a different coroutine"

    .line 145
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 148
    throw v3

    .line 149
    :cond_5
    const-string p1, "Connection is recycled"

    .line 151
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 154
    throw v3
.end method

.method public d(Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .param p1    # Landroidx/room/v2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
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
            "Landroidx/room/v2$a;",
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
    iget-boolean v0, p0, Landroidx/room/coroutines/r;->e:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    const/16 v2, 0x15

    .line 6
    if-nez v0, :cond_1

    .line 8
    invoke-interface {p3}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 11
    move-result-object v0

    .line 12
    iget-object v3, p0, Landroidx/room/coroutines/r;->a:Landroidx/room/coroutines/b;

    .line 14
    invoke-interface {v0, v3}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Landroidx/room/coroutines/a;

    .line 20
    if-eqz v0, :cond_0

    .line 22
    invoke-virtual {v0}, Landroidx/room/coroutines/a;->c()Landroidx/room/coroutines/r;

    .line 25
    move-result-object v0

    .line 26
    if-ne v0, p0, :cond_0

    .line 28
    invoke-direct {p0, p1, p2, p3}, Landroidx/room/coroutines/r;->r(Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_0
    const-string p1, "Attempted to use connection on a different coroutine"

    .line 35
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 38
    throw v1

    .line 39
    :cond_1
    const-string p1, "Connection is recycled"

    .line 41
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 44
    throw v1
.end method

.method public e(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/room/coroutines/r;->e:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    const/16 v2, 0x15

    .line 6
    if-nez v0, :cond_3

    .line 8
    invoke-interface {p1}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, Landroidx/room/coroutines/r;->a:Landroidx/room/coroutines/b;

    .line 14
    invoke-interface {p1, v0}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Landroidx/room/coroutines/a;

    .line 20
    if-eqz p1, :cond_2

    .line 22
    invoke-virtual {p1}, Landroidx/room/coroutines/a;->c()Landroidx/room/coroutines/r;

    .line 25
    move-result-object p1

    .line 26
    if-ne p1, p0, :cond_2

    .line 28
    iget-object p1, p0, Landroidx/room/coroutines/r;->d:Lkotlin/collections/ArrayDeque;

    .line 30
    invoke-virtual {p1}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_1

    .line 36
    iget-object p1, p0, Landroidx/room/coroutines/r;->b:Landroidx/room/coroutines/k;

    .line 38
    invoke-virtual {p1}, Landroidx/room/coroutines/k;->h0()Z

    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_0

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 p1, 0x0

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 48
    :goto_1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :cond_2
    const-string p1, "Attempted to use connection on a different coroutine"

    .line 55
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 58
    throw v1

    .line 59
    :cond_3
    const-string p1, "Connection is recycled"

    .line 61
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 64
    throw v1
.end method

.method public final n()Landroidx/room/coroutines/b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r;->a:Landroidx/room/coroutines/b;

    .line 3
    return-object v0
.end method

.method public final o()Landroidx/room/coroutines/k;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r;->b:Landroidx/room/coroutines/k;

    .line 3
    return-object v0
.end method

.method public final p()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/room/coroutines/r;->c:Z

    .line 3
    return v0
.end method

.method public final q()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/room/coroutines/r;->e:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/room/coroutines/r;->e:Z

    .line 8
    iget-object v0, p0, Landroidx/room/coroutines/r;->b:Landroidx/room/coroutines/k;

    .line 10
    invoke-virtual {v0}, Landroidx/room/coroutines/k;->h0()Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    iget-object v0, p0, Landroidx/room/coroutines/r;->b:Landroidx/room/coroutines/k;

    .line 18
    const-string v1, "ROLLBACK TRANSACTION"

    .line 20
    invoke-static {v0, v1}, Lu3/b;->a(Lu3/c;Ljava/lang/String;)V

    .line 23
    :cond_0
    return-void
.end method
