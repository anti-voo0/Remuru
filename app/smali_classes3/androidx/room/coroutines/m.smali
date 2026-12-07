.class final Landroidx/room/coroutines/m;
.super Ljava/lang/Object;
.source "PassthroughConnectionPool.kt"

# interfaces
.implements Landroidx/room/v2;
.implements Landroidx/room/coroutines/s;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/room/coroutines/m$a;,
        Landroidx/room/coroutines/m$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPassthroughConnectionPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PassthroughConnectionPool.kt\nandroidx/room/coroutines/PassthroughConnection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1#2:178\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001eBQ\u0012@\u0010\u0008\u001a<\u0008\u0001\u0012\u0018\u0012\u0016\u0008\u0001\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003j\u0008\u0012\u0002\u0008\u0003\u0018\u0001`\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJM\u0010\u0013\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\r2\u0006\u0010\u000f\u001a\u00020\u000e2-\u0010\u0012\u001a)\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0010\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u00a2\u0006\u0002\u0008\u0011H\u0082@\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J2\u0010\u0018\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@\u00a2\u0006\u0004\u0008\u0018\u0010\u0019JM\u0010\u001a\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\r2\u0006\u0010\u000f\u001a\u00020\u000e2-\u0010\u0012\u001a)\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0010\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u00a2\u0006\u0002\u0008\u0011H\u0096@\u00a2\u0006\u0004\u0008\u001a\u0010\u0014J\u0010\u0010\u001c\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0004\u0008\u001c\u0010\u001dRQ\u0010\u0008\u001a<\u0008\u0001\u0012\u0018\u0012\u0016\u0008\u0001\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003j\u0008\u0012\u0002\u0008\u0003\u0018\u0001`\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008 \u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%R\u001a\u0010)\u001a\u00060&j\u0002`\'8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010*R\u0014\u0010,\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\"\u0010%\u00a8\u0006-"
    }
    d2 = {
        "Landroidx/room/coroutines/m;",
        "Landroidx/room/v2;",
        "Landroidx/room/coroutines/s;",
        "Lkotlin/Function2;",
        "Lkotlin/Function1;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "Landroidx/room/coroutines/TransactionWrapper;",
        "transactionWrapper",
        "Lu3/c;",
        "delegate",
        "<init>",
        "(Lkotlin/jvm/functions/Function2;Lu3/c;)V",
        "R",
        "Landroidx/room/v2$a;",
        "type",
        "Landroidx/room/u2;",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "k",
        "(Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "sql",
        "Lu3/f;",
        "c",
        "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "d",
        "",
        "e",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "a",
        "Lkotlin/jvm/functions/Function2;",
        "j",
        "()Lkotlin/jvm/functions/Function2;",
        "b",
        "Lu3/c;",
        "i",
        "()Lu3/c;",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Landroidx/room/concurrent/AtomicInt;",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "nestedTransactionCount",
        "Landroidx/room/v2$a;",
        "currentTransactionType",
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
        "SMAP\nPassthroughConnectionPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PassthroughConnectionPool.kt\nandroidx/room/coroutines/PassthroughConnection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1#2:178\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "Ljava/lang/Object;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final b:Lu3/c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Ljava/util/concurrent/atomic/AtomicInteger;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Landroidx/room/v2$a;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function2;Lu3/c;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lu3/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "Ljava/lang/Object;",
            ">;+",
            "Ljava/lang/Object;",
            ">;-",
            "Lkotlin/coroutines/Continuation<",
            "Ljava/lang/Object;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lu3/c;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "delegate"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/room/coroutines/m;->a:Lkotlin/jvm/functions/Function2;

    .line 11
    iput-object p2, p0, Landroidx/room/coroutines/m;->b:Lu3/c;

    .line 13
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 15
    const/4 p2, 0x0

    .line 16
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 19
    iput-object p1, p0, Landroidx/room/coroutines/m;->c:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 21
    return-void
.end method

.method public static final synthetic g(Landroidx/room/coroutines/m;)Landroidx/room/v2$a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/room/coroutines/m;->d:Landroidx/room/v2$a;

    .line 3
    return-object p0
.end method

.method public static final synthetic h(Landroidx/room/coroutines/m;Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/room/coroutines/m;->k(Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final k(Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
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
    instance-of v0, p3, Landroidx/room/coroutines/m$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/room/coroutines/m$c;

    .line 8
    iget v1, v0, Landroidx/room/coroutines/m$c;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/room/coroutines/m$c;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/room/coroutines/m$c;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/room/coroutines/m$c;-><init>(Landroidx/room/coroutines/m;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/room/coroutines/m$c;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/room/coroutines/m$c;->d:I

    .line 31
    const-string v3, "ROLLBACK TRANSACTION"

    .line 33
    const/4 v4, 0x1

    .line 34
    const/4 v5, 0x0

    .line 35
    if-eqz v2, :cond_2

    .line 37
    if-ne v2, v4, :cond_1

    .line 39
    iget v4, v0, Landroidx/room/coroutines/m$c;->a:I

    .line 41
    :try_start_0
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    goto :goto_2

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    goto :goto_3

    .line 47
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 49
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    throw p1

    .line 55
    :cond_2
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 58
    sget-object p3, Landroidx/room/coroutines/m$b;->a:[I

    .line 60
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 63
    move-result v2

    .line 64
    aget p3, p3, v2

    .line 66
    if-eq p3, v4, :cond_5

    .line 68
    const/4 v2, 0x2

    .line 69
    if-eq p3, v2, :cond_4

    .line 71
    const/4 v2, 0x3

    .line 72
    if-ne p3, v2, :cond_3

    .line 74
    iget-object p3, p0, Landroidx/room/coroutines/m;->b:Lu3/c;

    .line 76
    const-string v2, "BEGIN EXCLUSIVE TRANSACTION"

    .line 78
    invoke-static {p3, v2}, Lu3/b;->a(Lu3/c;Ljava/lang/String;)V

    .line 81
    goto :goto_1

    .line 82
    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 84
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 87
    throw p1

    .line 88
    :cond_4
    iget-object p3, p0, Landroidx/room/coroutines/m;->b:Lu3/c;

    .line 90
    const-string v2, "BEGIN IMMEDIATE TRANSACTION"

    .line 92
    invoke-static {p3, v2}, Lu3/b;->a(Lu3/c;Ljava/lang/String;)V

    .line 95
    goto :goto_1

    .line 96
    :cond_5
    iget-object p3, p0, Landroidx/room/coroutines/m;->b:Lu3/c;

    .line 98
    const-string v2, "BEGIN DEFERRED TRANSACTION"

    .line 100
    invoke-static {p3, v2}, Lu3/b;->a(Lu3/c;Ljava/lang/String;)V

    .line 103
    :goto_1
    iget-object p3, p0, Landroidx/room/coroutines/m;->c:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 105
    invoke-virtual {p3}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 108
    move-result p3

    .line 109
    if-lez p3, :cond_6

    .line 111
    iput-object p1, p0, Landroidx/room/coroutines/m;->d:Landroidx/room/v2$a;

    .line 113
    :cond_6
    :try_start_1
    new-instance p1, Landroidx/room/coroutines/m$a;

    .line 115
    invoke-direct {p1, p0}, Landroidx/room/coroutines/m$a;-><init>(Landroidx/room/coroutines/m;)V

    .line 118
    iput v4, v0, Landroidx/room/coroutines/m$c;->a:I

    .line 120
    iput v4, v0, Landroidx/room/coroutines/m$c;->d:I

    .line 122
    invoke-interface {p2, p1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    move-result-object p3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 126
    if-ne p3, v1, :cond_7

    .line 128
    return-object v1

    .line 129
    :cond_7
    :goto_2
    iget-object p1, p0, Landroidx/room/coroutines/m;->c:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 131
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 134
    move-result p1

    .line 135
    if-nez p1, :cond_8

    .line 137
    iput-object v5, p0, Landroidx/room/coroutines/m;->d:Landroidx/room/v2$a;

    .line 139
    :cond_8
    if-eqz v4, :cond_9

    .line 141
    iget-object p1, p0, Landroidx/room/coroutines/m;->b:Lu3/c;

    .line 143
    const-string p2, "END TRANSACTION"

    .line 145
    invoke-static {p1, p2}, Lu3/b;->a(Lu3/c;Ljava/lang/String;)V

    .line 148
    return-object p3

    .line 149
    :cond_9
    iget-object p1, p0, Landroidx/room/coroutines/m;->b:Lu3/c;

    .line 151
    invoke-static {p1, v3}, Lu3/b;->a(Lu3/c;Ljava/lang/String;)V

    .line 154
    return-object p3

    .line 155
    :goto_3
    :try_start_2
    instance-of p2, p1, Landroidx/room/coroutines/c$a;

    .line 157
    if-eqz p2, :cond_b

    .line 159
    check-cast p1, Landroidx/room/coroutines/c$a;

    .line 161
    invoke-virtual {p1}, Landroidx/room/coroutines/c$a;->a()Ljava/lang/Object;

    .line 164
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 165
    iget-object p2, p0, Landroidx/room/coroutines/m;->c:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 167
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 170
    move-result p2

    .line 171
    if-nez p2, :cond_a

    .line 173
    iput-object v5, p0, Landroidx/room/coroutines/m;->d:Landroidx/room/v2$a;

    .line 175
    :cond_a
    iget-object p2, p0, Landroidx/room/coroutines/m;->b:Lu3/c;

    .line 177
    invoke-static {p2, v3}, Lu3/b;->a(Lu3/c;Ljava/lang/String;)V

    .line 180
    return-object p1

    .line 181
    :catchall_1
    move-exception p1

    .line 182
    move-object p2, v5

    .line 183
    goto :goto_4

    .line 184
    :cond_b
    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 185
    :catchall_2
    move-exception p2

    .line 186
    move-object v6, p2

    .line 187
    move-object p2, p1

    .line 188
    move-object p1, v6

    .line 189
    :goto_4
    :try_start_4
    iget-object p3, p0, Landroidx/room/coroutines/m;->c:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 191
    invoke-virtual {p3}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 194
    move-result p3

    .line 195
    if-nez p3, :cond_c

    .line 197
    iput-object v5, p0, Landroidx/room/coroutines/m;->d:Landroidx/room/v2$a;

    .line 199
    goto :goto_5

    .line 200
    :catch_0
    move-exception p3

    .line 201
    goto :goto_6

    .line 202
    :cond_c
    :goto_5
    iget-object p3, p0, Landroidx/room/coroutines/m;->b:Lu3/c;

    .line 204
    invoke-static {p3, v3}, Lu3/b;->a(Lu3/c;Ljava/lang/String;)V
    :try_end_4
    .catch Landroid/database/SQLException; {:try_start_4 .. :try_end_4} :catch_0

    .line 207
    goto :goto_7

    .line 208
    :goto_6
    if-eqz p2, :cond_d

    .line 210
    invoke-static {p2, p3}, Lkotlin/ExceptionsKt;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 213
    :goto_7
    throw p1

    .line 214
    :cond_d
    throw p3
.end method


# virtual methods
.method public b()Lu3/c;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/m;->b:Lu3/c;

    .line 3
    return-object v0
.end method

.method public c(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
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
    instance-of v0, p3, Landroidx/room/coroutines/m$d;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/room/coroutines/m$d;

    .line 8
    iget v1, v0, Landroidx/room/coroutines/m$d;->e:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/room/coroutines/m$d;->e:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/room/coroutines/m$d;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/room/coroutines/m$d;-><init>(Landroidx/room/coroutines/m;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/room/coroutines/m$d;->c:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/room/coroutines/m$d;->e:I

    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 35
    if-eq v2, v4, :cond_2

    .line 37
    if-ne v2, v3, :cond_1

    .line 39
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 42
    return-object p3

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p1

    .line 51
    :cond_2
    iget-object p1, v0, Landroidx/room/coroutines/m$d;->b:Ljava/lang/Object;

    .line 53
    move-object p2, p1

    .line 54
    check-cast p2, Lkotlin/jvm/functions/Function1;

    .line 56
    iget-object p1, v0, Landroidx/room/coroutines/m$d;->a:Ljava/lang/Object;

    .line 58
    check-cast p1, Ljava/lang/String;

    .line 60
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 67
    iput-object p1, v0, Landroidx/room/coroutines/m$d;->a:Ljava/lang/Object;

    .line 69
    iput-object p2, v0, Landroidx/room/coroutines/m$d;->b:Ljava/lang/Object;

    .line 71
    iput v4, v0, Landroidx/room/coroutines/m$d;->e:I

    .line 73
    invoke-virtual {p0, v0}, Landroidx/room/coroutines/m;->e(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 76
    move-result-object p3

    .line 77
    if-ne p3, v1, :cond_4

    .line 79
    goto :goto_2

    .line 80
    :cond_4
    :goto_1
    check-cast p3, Ljava/lang/Boolean;

    .line 82
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 85
    move-result p3

    .line 86
    const/4 v2, 0x0

    .line 87
    if-eqz p3, :cond_6

    .line 89
    iget-object p3, p0, Landroidx/room/coroutines/m;->a:Lkotlin/jvm/functions/Function2;

    .line 91
    if-eqz p3, :cond_6

    .line 93
    new-instance v4, Landroidx/room/coroutines/m$e;

    .line 95
    invoke-direct {v4, p0, p1, p2, v2}, Landroidx/room/coroutines/m$e;-><init>(Landroidx/room/coroutines/m;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V

    .line 98
    iput-object v2, v0, Landroidx/room/coroutines/m$d;->a:Ljava/lang/Object;

    .line 100
    iput-object v2, v0, Landroidx/room/coroutines/m$d;->b:Ljava/lang/Object;

    .line 102
    iput v3, v0, Landroidx/room/coroutines/m$d;->e:I

    .line 104
    invoke-interface {p3, v4, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    move-result-object p1

    .line 108
    if-ne p1, v1, :cond_5

    .line 110
    :goto_2
    return-object v1

    .line 111
    :cond_5
    return-object p1

    .line 112
    :cond_6
    iget-object p3, p0, Landroidx/room/coroutines/m;->b:Lu3/c;

    .line 114
    invoke-interface {p3, p1}, Lu3/c;->F2(Ljava/lang/String;)Lu3/f;

    .line 117
    move-result-object p1

    .line 118
    :try_start_0
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 122
    invoke-static {p1, v2}, Lkotlin/jdk7/AutoCloseableKt;->c(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 125
    return-object p2

    .line 126
    :catchall_0
    move-exception p2

    .line 127
    :try_start_1
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 128
    :catchall_1
    move-exception p3

    .line 129
    invoke-static {p1, p2}, Lkotlin/jdk7/AutoCloseableKt;->c(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 132
    throw p3
.end method

.method public d(Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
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
    iget-object v0, p0, Landroidx/room/coroutines/m;->a:Lkotlin/jvm/functions/Function2;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Landroidx/room/coroutines/m$f;

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, p2, v2}, Landroidx/room/coroutines/m$f;-><init>(Landroidx/room/coroutines/m;Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V

    .line 11
    invoke-interface {v0, v1, p3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 17
    return-object p1

    .line 18
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/room/coroutines/m;->k(Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public e(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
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
    iget-object p1, p0, Landroidx/room/coroutines/m;->d:Landroidx/room/v2$a;

    .line 3
    if-nez p1, :cond_1

    .line 5
    iget-object p1, p0, Landroidx/room/coroutines/m;->b:Lu3/c;

    .line 7
    invoke-interface {p1}, Lu3/c;->h0()Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 17
    :goto_1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final i()Lu3/c;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/m;->b:Lu3/c;

    .line 3
    return-object v0
.end method

.method public final j()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "Ljava/lang/Object;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/m;->a:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object v0
.end method
