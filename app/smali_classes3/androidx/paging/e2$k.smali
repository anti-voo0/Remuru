.class final Landroidx/paging/e2$k;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "PageFetcherSnapshot.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/e2;-><init>(Ljava/lang/Object;Landroidx/paging/w3;Landroidx/paging/c3;Lkotlinx/coroutines/flow/i;ILandroidx/paging/w4;Landroidx/paging/y3;Lkotlin/jvm/functions/Function0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/paging/b5<",
        "Landroidx/paging/b2<",
        "TValue;>;>;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$pageEventFlow$1\n+ 2 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,687:1\n471#2:688\n471#2:700\n116#3,11:689\n116#3,11:701\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$pageEventFlow$1\n*L\n173#1:688\n182#1:700\n173#1:689,11\n182#1:701,11\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u0004\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "",
        "Value",
        "Landroidx/paging/b5;",
        "Landroidx/paging/b2;",
        "",
        "<anonymous>",
        "(Landroidx/paging/b5;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1"
    f = "PageFetcherSnapshot.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x0,
        0x1,
        0x2,
        0x2,
        0x2
    }
    l = {
        0x2b6,
        0xb2,
        0x2c2
    }
    m = "invokeSuspend"
    n = {
        "$this$cancelableChannelFlow",
        "it",
        "this_$iv",
        "$this$withLock_u24default$iv$iv",
        "$this$cancelableChannelFlow",
        "$this$cancelableChannelFlow",
        "this_$iv",
        "$this$withLock_u24default$iv$iv"
    }
    s = {
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$0",
        "L$0",
        "L$1",
        "L$2"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$pageEventFlow$1\n+ 2 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,687:1\n471#2:688\n471#2:700\n116#3,11:689\n116#3,11:701\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$pageEventFlow$1\n*L\n173#1:688\n182#1:700\n173#1:689,11\n182#1:701,11\n*E\n"
    }
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:I

.field private synthetic e:Ljava/lang/Object;

.field final synthetic f:Landroidx/paging/e2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/e2<",
            "TKey;TValue;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/paging/e2;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/e2<",
            "TKey;TValue;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/e2$k;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/e2$k;->f:Landroidx/paging/e2;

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
    new-instance v0, Landroidx/paging/e2$k;

    .line 3
    iget-object v1, p0, Landroidx/paging/e2$k;->f:Landroidx/paging/e2;

    .line 5
    invoke-direct {v0, v1, p2}, Landroidx/paging/e2$k;-><init>(Landroidx/paging/e2;Lkotlin/coroutines/Continuation;)V

    .line 8
    iput-object p1, v0, Landroidx/paging/e2$k;->e:Ljava/lang/Object;

    .line 10
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/paging/b5;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/paging/e2$k;->j(Landroidx/paging/b5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/paging/e2$k;->d:I

    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    if-eqz v1, :cond_3

    .line 11
    if-eq v1, v4, :cond_2

    .line 13
    if-eq v1, v3, :cond_1

    .line 15
    if-ne v1, v2, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/paging/e2$k;->b:Ljava/lang/Object;

    .line 19
    check-cast v0, Lkotlinx/coroutines/sync/a;

    .line 21
    iget-object v1, p0, Landroidx/paging/e2$k;->a:Ljava/lang/Object;

    .line 23
    check-cast v1, Landroidx/paging/g2$a;

    .line 25
    iget-object v2, p0, Landroidx/paging/e2$k;->e:Ljava/lang/Object;

    .line 27
    check-cast v2, Landroidx/paging/b5;

    .line 29
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 32
    move-object v3, v0

    .line 33
    goto/16 :goto_4

    .line 35
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 37
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 39
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    throw p1

    .line 43
    :cond_1
    iget-object v1, p0, Landroidx/paging/e2$k;->e:Ljava/lang/Object;

    .line 45
    check-cast v1, Landroidx/paging/b5;

    .line 47
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 50
    goto/16 :goto_2

    .line 52
    :cond_2
    iget-object v1, p0, Landroidx/paging/e2$k;->c:Ljava/lang/Object;

    .line 54
    check-cast v1, Lkotlinx/coroutines/sync/a;

    .line 56
    iget-object v4, p0, Landroidx/paging/e2$k;->b:Ljava/lang/Object;

    .line 58
    check-cast v4, Landroidx/paging/g2$a;

    .line 60
    iget-object v6, p0, Landroidx/paging/e2$k;->a:Ljava/lang/Object;

    .line 62
    check-cast v6, Landroidx/paging/w4;

    .line 64
    iget-object v7, p0, Landroidx/paging/e2$k;->e:Ljava/lang/Object;

    .line 66
    check-cast v7, Landroidx/paging/b5;

    .line 68
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 75
    iget-object p1, p0, Landroidx/paging/e2$k;->e:Ljava/lang/Object;

    .line 77
    move-object v6, p1

    .line 78
    check-cast v6, Landroidx/paging/b5;

    .line 80
    iget-object p1, p0, Landroidx/paging/e2$k;->f:Landroidx/paging/e2;

    .line 82
    invoke-static {p1}, Landroidx/paging/e2;->k(Landroidx/paging/e2;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 85
    move-result-object p1

    .line 86
    const/4 v1, 0x0

    .line 87
    invoke-virtual {p1, v1, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 90
    move-result p1

    .line 91
    if-eqz p1, :cond_a

    .line 93
    new-instance v9, Landroidx/paging/e2$k$a;

    .line 95
    iget-object p1, p0, Landroidx/paging/e2$k;->f:Landroidx/paging/e2;

    .line 97
    invoke-direct {v9, p1, v6, v5}, Landroidx/paging/e2$k$a;-><init>(Landroidx/paging/e2;Landroidx/paging/b5;Lkotlin/coroutines/Continuation;)V

    .line 100
    const/4 v7, 0x0

    .line 101
    const/4 v8, 0x0

    .line 102
    const/4 v10, 0x3

    .line 103
    const/4 v11, 0x0

    .line 104
    invoke-static/range {v6 .. v11}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 107
    const/4 p1, 0x6

    .line 108
    invoke-static {v1, v5, v5, p1, v5}, Lkotlinx/coroutines/channels/s;->d(ILkotlinx/coroutines/channels/j;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/coroutines/channels/p;

    .line 111
    move-result-object p1

    .line 112
    new-instance v9, Landroidx/paging/e2$k$b;

    .line 114
    iget-object v1, p0, Landroidx/paging/e2$k;->f:Landroidx/paging/e2;

    .line 116
    invoke-direct {v9, v1, p1, v5}, Landroidx/paging/e2$k$b;-><init>(Landroidx/paging/e2;Lkotlinx/coroutines/channels/p;Lkotlin/coroutines/Continuation;)V

    .line 119
    invoke-static/range {v6 .. v11}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 122
    new-instance v9, Landroidx/paging/e2$k$c;

    .line 124
    iget-object v1, p0, Landroidx/paging/e2$k;->f:Landroidx/paging/e2;

    .line 126
    invoke-direct {v9, p1, v1, v5}, Landroidx/paging/e2$k$c;-><init>(Lkotlinx/coroutines/channels/p;Landroidx/paging/e2;Lkotlin/coroutines/Continuation;)V

    .line 129
    invoke-static/range {v6 .. v11}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 132
    iget-object p1, p0, Landroidx/paging/e2$k;->f:Landroidx/paging/e2;

    .line 134
    invoke-virtual {p1}, Landroidx/paging/e2;->B()Landroidx/paging/w4;

    .line 137
    move-result-object p1

    .line 138
    if-eqz p1, :cond_6

    .line 140
    iget-object v1, p0, Landroidx/paging/e2$k;->f:Landroidx/paging/e2;

    .line 142
    invoke-static {v1}, Landroidx/paging/e2;->f(Landroidx/paging/e2;)Landroidx/paging/y3;

    .line 145
    move-result-object v7

    .line 146
    if-nez v7, :cond_5

    .line 148
    invoke-static {v1}, Landroidx/paging/e2;->m(Landroidx/paging/e2;)Landroidx/paging/g2$a;

    .line 151
    move-result-object v1

    .line 152
    invoke-static {v1}, Landroidx/paging/g2$a;->a(Landroidx/paging/g2$a;)Lkotlinx/coroutines/sync/a;

    .line 155
    move-result-object v7

    .line 156
    iput-object v6, p0, Landroidx/paging/e2$k;->e:Ljava/lang/Object;

    .line 158
    iput-object p1, p0, Landroidx/paging/e2$k;->a:Ljava/lang/Object;

    .line 160
    iput-object v1, p0, Landroidx/paging/e2$k;->b:Ljava/lang/Object;

    .line 162
    iput-object v7, p0, Landroidx/paging/e2$k;->c:Ljava/lang/Object;

    .line 164
    iput v4, p0, Landroidx/paging/e2$k;->d:I

    .line 166
    invoke-interface {v7, v5, p0}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 169
    move-result-object v4

    .line 170
    if-ne v4, v0, :cond_4

    .line 172
    goto :goto_3

    .line 173
    :cond_4
    move-object v4, v1

    .line 174
    move-object v1, v7

    .line 175
    move-object v7, v6

    .line 176
    move-object v6, p1

    .line 177
    :goto_0
    :try_start_0
    invoke-static {v4}, Landroidx/paging/g2$a;->b(Landroidx/paging/g2$a;)Landroidx/paging/g2;

    .line 180
    move-result-object p1

    .line 181
    invoke-virtual {p1, v5}, Landroidx/paging/g2;->g(Landroidx/paging/k5$a;)Landroidx/paging/y3;

    .line 184
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 185
    invoke-interface {v1, v5}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 188
    move-object v12, v7

    .line 189
    move-object v7, p1

    .line 190
    move-object p1, v6

    .line 191
    move-object v6, v12

    .line 192
    goto :goto_1

    .line 193
    :catchall_0
    move-exception v0

    .line 194
    move-object p1, v0

    .line 195
    invoke-interface {v1, v5}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 198
    throw p1

    .line 199
    :cond_5
    :goto_1
    invoke-interface {p1, v7}, Landroidx/paging/w4;->d(Landroidx/paging/y3;)V

    .line 202
    :cond_6
    iget-object p1, p0, Landroidx/paging/e2$k;->f:Landroidx/paging/e2;

    .line 204
    iput-object v6, p0, Landroidx/paging/e2$k;->e:Ljava/lang/Object;

    .line 206
    iput-object v5, p0, Landroidx/paging/e2$k;->a:Ljava/lang/Object;

    .line 208
    iput-object v5, p0, Landroidx/paging/e2$k;->b:Ljava/lang/Object;

    .line 210
    iput-object v5, p0, Landroidx/paging/e2$k;->c:Ljava/lang/Object;

    .line 212
    iput v3, p0, Landroidx/paging/e2$k;->d:I

    .line 214
    invoke-static {p1, p0}, Landroidx/paging/e2;->d(Landroidx/paging/e2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 217
    move-result-object p1

    .line 218
    if-ne p1, v0, :cond_7

    .line 220
    goto :goto_3

    .line 221
    :cond_7
    move-object v1, v6

    .line 222
    :goto_2
    iget-object p1, p0, Landroidx/paging/e2$k;->f:Landroidx/paging/e2;

    .line 224
    invoke-static {p1}, Landroidx/paging/e2;->m(Landroidx/paging/e2;)Landroidx/paging/g2$a;

    .line 227
    move-result-object p1

    .line 228
    invoke-static {p1}, Landroidx/paging/g2$a;->a(Landroidx/paging/g2$a;)Lkotlinx/coroutines/sync/a;

    .line 231
    move-result-object v3

    .line 232
    iput-object v1, p0, Landroidx/paging/e2$k;->e:Ljava/lang/Object;

    .line 234
    iput-object p1, p0, Landroidx/paging/e2$k;->a:Ljava/lang/Object;

    .line 236
    iput-object v3, p0, Landroidx/paging/e2$k;->b:Ljava/lang/Object;

    .line 238
    iput v2, p0, Landroidx/paging/e2$k;->d:I

    .line 240
    invoke-interface {v3, v5, p0}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 243
    move-result-object v2

    .line 244
    if-ne v2, v0, :cond_8

    .line 246
    :goto_3
    return-object v0

    .line 247
    :cond_8
    move-object v2, v1

    .line 248
    move-object v1, p1

    .line 249
    :goto_4
    :try_start_1
    invoke-static {v1}, Landroidx/paging/g2$a;->b(Landroidx/paging/g2$a;)Landroidx/paging/g2;

    .line 252
    move-result-object p1

    .line 253
    invoke-virtual {p1}, Landroidx/paging/g2;->q()Landroidx/paging/z1;

    .line 256
    move-result-object p1

    .line 257
    sget-object v0, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 259
    invoke-virtual {p1, v0}, Landroidx/paging/z1;->a(Landroidx/paging/r1;)Landroidx/paging/o1;

    .line 262
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 263
    invoke-interface {v3, v5}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 266
    instance-of p1, p1, Landroidx/paging/o1$a;

    .line 268
    if-nez p1, :cond_9

    .line 270
    iget-object p1, p0, Landroidx/paging/e2$k;->f:Landroidx/paging/e2;

    .line 272
    invoke-static {p1, v2}, Landroidx/paging/e2;->q(Landroidx/paging/e2;Lkotlinx/coroutines/r0;)V

    .line 275
    :cond_9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 277
    return-object p1

    .line 278
    :catchall_1
    move-exception v0

    .line 279
    move-object p1, v0

    .line 280
    invoke-interface {v3, v5}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 283
    throw p1

    .line 284
    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 286
    const-string v0, "Attempt to collect twice from pageEventFlow, which is an illegal operation. Did you forget to call Flow<PagingData<*>>.cachedIn(coroutineScope)?"

    .line 288
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 291
    throw p1
.end method

.method public final j(Landroidx/paging/b5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/b5<",
            "Landroidx/paging/b2<",
            "TValue;>;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/paging/e2$k;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/paging/e2$k;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/paging/e2$k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
