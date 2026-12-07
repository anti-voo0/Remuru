.class public final Landroidx/paging/k$c;
.super Landroidx/paging/o3;
.source "AsyncPagingDataDiffer.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/k;-><init>(Landroidx/recyclerview/widget/k$f;Landroidx/recyclerview/widget/v;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/paging/o3<",
        "TT;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "androidx/paging/k$c",
        "Landroidx/paging/o3;",
        "Landroidx/paging/m3;",
        "event",
        "",
        "w",
        "(Landroidx/paging/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "paging-runtime"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic m:Landroidx/paging/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/k<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/paging/k;Lkotlin/coroutines/CoroutineContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/k<",
            "TT;>;",
            "Lkotlin/coroutines/CoroutineContext;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/k$c;->m:Landroidx/paging/k;

    .line 3
    const/4 p1, 0x0

    .line 4
    const/4 v0, 0x2

    .line 5
    invoke-direct {p0, p2, p1, v0, p1}, Landroidx/paging/o3;-><init>(Lkotlin/coroutines/CoroutineContext;Landroidx/paging/d3;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    return-void
.end method


# virtual methods
.method public w(Landroidx/paging/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/m3<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/paging/k$c$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/paging/k$c$a;

    .line 8
    iget v1, v0, Landroidx/paging/k$c$a;->f:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/paging/k$c$a;->f:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/paging/k$c$a;

    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/paging/k$c$a;-><init>(Landroidx/paging/k$c;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/paging/k$c$a;->d:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/paging/k$c$a;->f:I

    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_2

    .line 35
    if-ne v2, v3, :cond_1

    .line 37
    iget-object p1, v0, Landroidx/paging/k$c$a;->c:Ljava/lang/Object;

    .line 39
    check-cast p1, Landroidx/paging/m3$e;

    .line 41
    iget-object v1, v0, Landroidx/paging/k$c$a;->b:Ljava/lang/Object;

    .line 43
    check-cast v1, Landroidx/paging/k;

    .line 45
    iget-object v0, v0, Landroidx/paging/k$c$a;->a:Ljava/lang/Object;

    .line 47
    check-cast v0, Landroidx/paging/m3;

    .line 49
    :try_start_0
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    goto/16 :goto_1

    .line 54
    :catchall_0
    move-exception p1

    .line 55
    goto/16 :goto_2

    .line 57
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 59
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    throw p1

    .line 65
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 68
    instance-of p2, p1, Landroidx/paging/m3$e;

    .line 70
    const/4 v2, 0x0

    .line 71
    if-eqz p2, :cond_6

    .line 73
    iget-object p2, p0, Landroidx/paging/k$c;->m:Landroidx/paging/k;

    .line 75
    move-object v5, p1

    .line 76
    check-cast v5, Landroidx/paging/m3$e;

    .line 78
    invoke-virtual {v5}, Landroidx/paging/m3$e;->b()Landroidx/paging/a4;

    .line 81
    move-result-object v6

    .line 82
    invoke-interface {v6}, Landroidx/paging/a4;->m()I

    .line 85
    move-result v6

    .line 86
    if-nez v6, :cond_3

    .line 88
    invoke-virtual {v5}, Landroidx/paging/m3$e;->a()Landroidx/paging/a4;

    .line 91
    move-result-object p1

    .line 92
    invoke-interface {p1}, Landroidx/paging/a4;->m()I

    .line 95
    move-result p1

    .line 96
    if-lez p1, :cond_15

    .line 98
    invoke-static {p2}, Landroidx/paging/k;->i(Landroidx/paging/k;)Landroidx/recyclerview/widget/v;

    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {v5}, Landroidx/paging/m3$e;->a()Landroidx/paging/a4;

    .line 105
    move-result-object p2

    .line 106
    invoke-interface {p2}, Landroidx/paging/a4;->m()I

    .line 109
    move-result p2

    .line 110
    invoke-interface {p1, v2, p2}, Landroidx/recyclerview/widget/v;->d(II)V

    .line 113
    goto/16 :goto_5

    .line 115
    :cond_3
    invoke-virtual {v5}, Landroidx/paging/m3$e;->a()Landroidx/paging/a4;

    .line 118
    move-result-object v6

    .line 119
    invoke-interface {v6}, Landroidx/paging/a4;->m()I

    .line 122
    move-result v6

    .line 123
    if-nez v6, :cond_4

    .line 125
    invoke-virtual {v5}, Landroidx/paging/m3$e;->b()Landroidx/paging/a4;

    .line 128
    move-result-object p1

    .line 129
    invoke-interface {p1}, Landroidx/paging/a4;->m()I

    .line 132
    move-result p1

    .line 133
    if-lez p1, :cond_15

    .line 135
    invoke-static {p2}, Landroidx/paging/k;->i(Landroidx/paging/k;)Landroidx/recyclerview/widget/v;

    .line 138
    move-result-object p1

    .line 139
    invoke-virtual {v5}, Landroidx/paging/m3$e;->b()Landroidx/paging/a4;

    .line 142
    move-result-object p2

    .line 143
    invoke-interface {p2}, Landroidx/paging/a4;->m()I

    .line 146
    move-result p2

    .line 147
    invoke-interface {p1, v2, p2}, Landroidx/recyclerview/widget/v;->g(II)V

    .line 150
    goto/16 :goto_5

    .line 152
    :cond_4
    invoke-static {p2}, Landroidx/paging/k;->g(Landroidx/paging/k;)Ljava/util/concurrent/atomic/AtomicReference;

    .line 155
    move-result-object v2

    .line 156
    invoke-virtual {v5}, Landroidx/paging/m3$e;->b()Landroidx/paging/a4;

    .line 159
    move-result-object v6

    .line 160
    invoke-virtual {v2, v6}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 163
    :try_start_1
    invoke-static {p2}, Landroidx/paging/k;->j(Landroidx/paging/k;)Lkotlin/coroutines/CoroutineContext;

    .line 166
    move-result-object v2

    .line 167
    new-instance v6, Landroidx/paging/k$c$b;

    .line 169
    invoke-direct {v6, v5, p2, v4}, Landroidx/paging/k$c$b;-><init>(Landroidx/paging/m3$e;Landroidx/paging/k;Lkotlin/coroutines/Continuation;)V

    .line 172
    iput-object p1, v0, Landroidx/paging/k$c$a;->a:Ljava/lang/Object;

    .line 174
    iput-object p2, v0, Landroidx/paging/k$c$a;->b:Ljava/lang/Object;

    .line 176
    iput-object v5, v0, Landroidx/paging/k$c$a;->c:Ljava/lang/Object;

    .line 178
    iput v3, v0, Landroidx/paging/k$c$a;->f:I

    .line 180
    invoke-static {v2, v6, v0}, Lkotlinx/coroutines/i;->h(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 183
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 184
    if-ne p1, v1, :cond_5

    .line 186
    return-object v1

    .line 187
    :cond_5
    move-object v1, p2

    .line 188
    move-object p2, p1

    .line 189
    move-object p1, v5

    .line 190
    :goto_1
    :try_start_2
    check-cast p2, Landroidx/paging/z3;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 192
    invoke-static {v1}, Landroidx/paging/k;->g(Landroidx/paging/k;)Ljava/util/concurrent/atomic/AtomicReference;

    .line 195
    move-result-object v0

    .line 196
    invoke-virtual {v0, v4}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 199
    invoke-virtual {p1}, Landroidx/paging/m3$e;->b()Landroidx/paging/a4;

    .line 202
    move-result-object v0

    .line 203
    invoke-static {v1}, Landroidx/paging/k;->i(Landroidx/paging/k;)Landroidx/recyclerview/widget/v;

    .line 206
    move-result-object v2

    .line 207
    invoke-virtual {p1}, Landroidx/paging/m3$e;->a()Landroidx/paging/a4;

    .line 210
    move-result-object v3

    .line 211
    invoke-static {v0, v2, v3, p2}, Landroidx/paging/b4;->b(Landroidx/paging/a4;Landroidx/recyclerview/widget/v;Landroidx/paging/a4;Landroidx/paging/z3;)V

    .line 214
    invoke-virtual {p1}, Landroidx/paging/m3$e;->b()Landroidx/paging/a4;

    .line 217
    move-result-object v0

    .line 218
    invoke-virtual {p1}, Landroidx/paging/m3$e;->a()Landroidx/paging/a4;

    .line 221
    move-result-object p1

    .line 222
    invoke-static {v1}, Landroidx/paging/k;->f(Landroidx/paging/k;)I

    .line 225
    move-result v2

    .line 226
    invoke-static {v0, p2, p1, v2}, Landroidx/paging/b4;->c(Landroidx/paging/a4;Landroidx/paging/z3;Landroidx/paging/a4;I)I

    .line 229
    move-result p1

    .line 230
    invoke-static {v1, p1}, Landroidx/paging/k;->k(Landroidx/paging/k;I)V

    .line 233
    invoke-virtual {p0, p1}, Landroidx/paging/o3;->q(I)Ljava/lang/Object;

    .line 236
    goto/16 :goto_5

    .line 238
    :catchall_1
    move-exception p1

    .line 239
    move-object v1, p2

    .line 240
    :goto_2
    invoke-static {v1}, Landroidx/paging/k;->g(Landroidx/paging/k;)Ljava/util/concurrent/atomic/AtomicReference;

    .line 243
    move-result-object p2

    .line 244
    invoke-virtual {p2, v4}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 247
    throw p1

    .line 248
    :cond_6
    instance-of p2, p1, Landroidx/paging/m3$d;

    .line 250
    if-eqz p2, :cond_a

    .line 252
    iget-object p2, p0, Landroidx/paging/k$c;->m:Landroidx/paging/k;

    .line 254
    check-cast p1, Landroidx/paging/m3$d;

    .line 256
    invoke-virtual {p1}, Landroidx/paging/m3$d;->a()Ljava/util/List;

    .line 259
    move-result-object v0

    .line 260
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 263
    move-result v0

    .line 264
    invoke-virtual {p1}, Landroidx/paging/m3$d;->c()I

    .line 267
    move-result v1

    .line 268
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 271
    move-result v1

    .line 272
    invoke-virtual {p1}, Landroidx/paging/m3$d;->c()I

    .line 275
    move-result v3

    .line 276
    sub-int/2addr v3, v1

    .line 277
    sub-int/2addr v0, v1

    .line 278
    if-lez v1, :cond_7

    .line 280
    invoke-static {p2}, Landroidx/paging/k;->i(Landroidx/paging/k;)Landroidx/recyclerview/widget/v;

    .line 283
    move-result-object v5

    .line 284
    invoke-interface {v5, v3, v1, v4}, Landroidx/recyclerview/widget/v;->a(IILjava/lang/Object;)V

    .line 287
    :cond_7
    if-lez v0, :cond_8

    .line 289
    invoke-static {p2}, Landroidx/paging/k;->i(Landroidx/paging/k;)Landroidx/recyclerview/widget/v;

    .line 292
    move-result-object v3

    .line 293
    invoke-interface {v3, v2, v0}, Landroidx/recyclerview/widget/v;->d(II)V

    .line 296
    :cond_8
    invoke-virtual {p1}, Landroidx/paging/m3$d;->b()I

    .line 299
    move-result v0

    .line 300
    invoke-virtual {p1}, Landroidx/paging/m3$d;->c()I

    .line 303
    move-result p1

    .line 304
    sub-int/2addr v0, p1

    .line 305
    add-int/2addr v0, v1

    .line 306
    if-lez v0, :cond_9

    .line 308
    invoke-static {p2}, Landroidx/paging/k;->i(Landroidx/paging/k;)Landroidx/recyclerview/widget/v;

    .line 311
    move-result-object p1

    .line 312
    invoke-interface {p1, v2, v0}, Landroidx/recyclerview/widget/v;->d(II)V

    .line 315
    goto/16 :goto_5

    .line 317
    :cond_9
    if-gez v0, :cond_15

    .line 319
    invoke-static {p2}, Landroidx/paging/k;->i(Landroidx/paging/k;)Landroidx/recyclerview/widget/v;

    .line 322
    move-result-object p1

    .line 323
    neg-int p2, v0

    .line 324
    invoke-interface {p1, v2, p2}, Landroidx/recyclerview/widget/v;->g(II)V

    .line 327
    goto/16 :goto_5

    .line 329
    :cond_a
    instance-of p2, p1, Landroidx/paging/m3$a;

    .line 331
    if-eqz p2, :cond_e

    .line 333
    iget-object p2, p0, Landroidx/paging/k$c;->m:Landroidx/paging/k;

    .line 335
    check-cast p1, Landroidx/paging/m3$a;

    .line 337
    invoke-virtual {p1}, Landroidx/paging/m3$a;->a()Ljava/util/List;

    .line 340
    move-result-object v0

    .line 341
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 344
    move-result v0

    .line 345
    invoke-virtual {p1}, Landroidx/paging/m3$a;->c()I

    .line 348
    move-result v1

    .line 349
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 352
    move-result v1

    .line 353
    invoke-virtual {p1}, Landroidx/paging/m3$a;->d()I

    .line 356
    move-result v2

    .line 357
    sub-int v3, v0, v1

    .line 359
    add-int v5, v2, v1

    .line 361
    if-lez v1, :cond_b

    .line 363
    invoke-static {p2}, Landroidx/paging/k;->i(Landroidx/paging/k;)Landroidx/recyclerview/widget/v;

    .line 366
    move-result-object v6

    .line 367
    invoke-interface {v6, v2, v1, v4}, Landroidx/recyclerview/widget/v;->a(IILjava/lang/Object;)V

    .line 370
    :cond_b
    if-lez v3, :cond_c

    .line 372
    invoke-static {p2}, Landroidx/paging/k;->i(Landroidx/paging/k;)Landroidx/recyclerview/widget/v;

    .line 375
    move-result-object v2

    .line 376
    invoke-interface {v2, v5, v3}, Landroidx/recyclerview/widget/v;->d(II)V

    .line 379
    :cond_c
    invoke-virtual {p1}, Landroidx/paging/m3$a;->b()I

    .line 382
    move-result v2

    .line 383
    invoke-virtual {p1}, Landroidx/paging/m3$a;->c()I

    .line 386
    move-result v3

    .line 387
    sub-int/2addr v2, v3

    .line 388
    add-int/2addr v2, v1

    .line 389
    invoke-virtual {p1}, Landroidx/paging/m3$a;->d()I

    .line 392
    move-result v1

    .line 393
    add-int/2addr v1, v0

    .line 394
    invoke-virtual {p1}, Landroidx/paging/m3$a;->b()I

    .line 397
    move-result p1

    .line 398
    add-int/2addr p1, v1

    .line 399
    if-lez v2, :cond_d

    .line 401
    invoke-static {p2}, Landroidx/paging/k;->i(Landroidx/paging/k;)Landroidx/recyclerview/widget/v;

    .line 404
    move-result-object p2

    .line 405
    sub-int/2addr p1, v2

    .line 406
    invoke-interface {p2, p1, v2}, Landroidx/recyclerview/widget/v;->d(II)V

    .line 409
    goto/16 :goto_5

    .line 411
    :cond_d
    if-gez v2, :cond_15

    .line 413
    invoke-static {p2}, Landroidx/paging/k;->i(Landroidx/paging/k;)Landroidx/recyclerview/widget/v;

    .line 416
    move-result-object p2

    .line 417
    neg-int v0, v2

    .line 418
    invoke-interface {p2, p1, v0}, Landroidx/recyclerview/widget/v;->g(II)V

    .line 421
    goto/16 :goto_5

    .line 423
    :cond_e
    instance-of p2, p1, Landroidx/paging/m3$c;

    .line 425
    if-eqz p2, :cond_11

    .line 427
    iget-object p2, p0, Landroidx/paging/k$c;->m:Landroidx/paging/k;

    .line 429
    check-cast p1, Landroidx/paging/m3$c;

    .line 431
    invoke-virtual {p1}, Landroidx/paging/m3$c;->b()I

    .line 434
    move-result v0

    .line 435
    invoke-virtual {p1}, Landroidx/paging/m3$c;->a()I

    .line 438
    move-result v1

    .line 439
    sub-int/2addr v0, v1

    .line 440
    invoke-virtual {p1}, Landroidx/paging/m3$c;->c()I

    .line 443
    move-result v1

    .line 444
    sub-int/2addr v0, v1

    .line 445
    if-lez v0, :cond_f

    .line 447
    invoke-static {p2}, Landroidx/paging/k;->i(Landroidx/paging/k;)Landroidx/recyclerview/widget/v;

    .line 450
    move-result-object v1

    .line 451
    invoke-interface {v1, v2, v0}, Landroidx/recyclerview/widget/v;->d(II)V

    .line 454
    goto :goto_3

    .line 455
    :cond_f
    if-gez v0, :cond_10

    .line 457
    invoke-static {p2}, Landroidx/paging/k;->i(Landroidx/paging/k;)Landroidx/recyclerview/widget/v;

    .line 460
    move-result-object v1

    .line 461
    neg-int v3, v0

    .line 462
    invoke-interface {v1, v2, v3}, Landroidx/recyclerview/widget/v;->g(II)V

    .line 465
    :cond_10
    :goto_3
    invoke-virtual {p1}, Landroidx/paging/m3$c;->c()I

    .line 468
    move-result v1

    .line 469
    add-int/2addr v1, v0

    .line 470
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 473
    move-result v0

    .line 474
    invoke-virtual {p1}, Landroidx/paging/m3$c;->b()I

    .line 477
    move-result p1

    .line 478
    sub-int/2addr p1, v0

    .line 479
    if-lez p1, :cond_15

    .line 481
    invoke-static {p2}, Landroidx/paging/k;->i(Landroidx/paging/k;)Landroidx/recyclerview/widget/v;

    .line 484
    move-result-object p2

    .line 485
    invoke-interface {p2, v0, p1, v4}, Landroidx/recyclerview/widget/v;->a(IILjava/lang/Object;)V

    .line 488
    goto :goto_5

    .line 489
    :cond_11
    instance-of p2, p1, Landroidx/paging/m3$b;

    .line 491
    if-eqz p2, :cond_16

    .line 493
    iget-object p2, p0, Landroidx/paging/k$c;->m:Landroidx/paging/k;

    .line 495
    check-cast p1, Landroidx/paging/m3$b;

    .line 497
    invoke-virtual {p1}, Landroidx/paging/m3$b;->b()I

    .line 500
    move-result v0

    .line 501
    invoke-virtual {p1}, Landroidx/paging/m3$b;->a()I

    .line 504
    move-result v1

    .line 505
    sub-int/2addr v0, v1

    .line 506
    invoke-virtual {p1}, Landroidx/paging/m3$b;->c()I

    .line 509
    move-result v1

    .line 510
    sub-int/2addr v0, v1

    .line 511
    invoke-virtual {p1}, Landroidx/paging/m3$b;->d()I

    .line 514
    move-result v1

    .line 515
    invoke-virtual {p1}, Landroidx/paging/m3$b;->b()I

    .line 518
    move-result v3

    .line 519
    add-int/2addr v3, v1

    .line 520
    if-lez v0, :cond_12

    .line 522
    invoke-static {p2}, Landroidx/paging/k;->i(Landroidx/paging/k;)Landroidx/recyclerview/widget/v;

    .line 525
    move-result-object v1

    .line 526
    sub-int/2addr v3, v0

    .line 527
    invoke-interface {v1, v3, v0}, Landroidx/recyclerview/widget/v;->d(II)V

    .line 530
    goto :goto_4

    .line 531
    :cond_12
    if-gez v0, :cond_13

    .line 533
    invoke-static {p2}, Landroidx/paging/k;->i(Landroidx/paging/k;)Landroidx/recyclerview/widget/v;

    .line 536
    move-result-object v1

    .line 537
    neg-int v5, v0

    .line 538
    invoke-interface {v1, v3, v5}, Landroidx/recyclerview/widget/v;->g(II)V

    .line 541
    :cond_13
    :goto_4
    if-gez v0, :cond_14

    .line 543
    invoke-virtual {p1}, Landroidx/paging/m3$b;->c()I

    .line 546
    move-result v1

    .line 547
    neg-int v0, v0

    .line 548
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 551
    move-result v2

    .line 552
    :cond_14
    invoke-virtual {p1}, Landroidx/paging/m3$b;->b()I

    .line 555
    move-result v0

    .line 556
    invoke-virtual {p1}, Landroidx/paging/m3$b;->c()I

    .line 559
    move-result v1

    .line 560
    sub-int/2addr v0, v1

    .line 561
    add-int/2addr v0, v2

    .line 562
    if-lez v0, :cond_15

    .line 564
    invoke-static {p2}, Landroidx/paging/k;->i(Landroidx/paging/k;)Landroidx/recyclerview/widget/v;

    .line 567
    move-result-object p2

    .line 568
    invoke-virtual {p1}, Landroidx/paging/m3$b;->d()I

    .line 571
    move-result p1

    .line 572
    invoke-interface {p2, p1, v0, v4}, Landroidx/recyclerview/widget/v;->a(IILjava/lang/Object;)V

    .line 575
    :cond_15
    :goto_5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 577
    return-object p1

    .line 578
    :cond_16
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 580
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 583
    throw p1
.end method
