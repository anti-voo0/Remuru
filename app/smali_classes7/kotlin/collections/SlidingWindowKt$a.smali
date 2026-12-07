.class final Lkotlin/collections/SlidingWindowKt$a;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "SlidingWindow.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlin/collections/SlidingWindowKt;->b(Ljava/util/Iterator;IIZZ)Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlin/sequences/SequenceScope<",
        "-",
        "Ljava/util/List<",
        "+TT;>;>;",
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
        "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \u0010\u0000\u001a\u00020\u0001\"\u0004\u0008\u0000\u0010\u0002*\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u0002H\u00020\u00040\u0003H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "T",
        "Lkotlin/sequences/SequenceScope;",
        ""
    }
    k = 0x3
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "kotlin.collections.SlidingWindowKt$windowedIterator$1"
    f = "SlidingWindow.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x1,
        0x1,
        0x1,
        0x1,
        0x1,
        0x2,
        0x2,
        0x2,
        0x2,
        0x2,
        0x3,
        0x3,
        0x3,
        0x3,
        0x4,
        0x4,
        0x4,
        0x4
    }
    l = {
        0x22,
        0x28,
        0x31,
        0x37,
        0x3a
    }
    m = "invokeSuspend"
    n = {
        "$this$iterator",
        "buffer",
        "e",
        "bufferInitialCapacity",
        "gap",
        "skip",
        "$this$iterator",
        "buffer",
        "bufferInitialCapacity",
        "gap",
        "skip",
        "$this$iterator",
        "buffer",
        "e",
        "bufferInitialCapacity",
        "gap",
        "$this$iterator",
        "buffer",
        "bufferInitialCapacity",
        "gap",
        "$this$iterator",
        "buffer",
        "bufferInitialCapacity",
        "gap"
    }
    nl = {
        0x23,
        0x2b,
        0x32,
        0x38,
        0x3d
    }
    s = {
        "L$0",
        "L$1",
        "L$3",
        "I$0",
        "I$1",
        "I$2",
        "L$0",
        "L$1",
        "I$0",
        "I$1",
        "I$2",
        "L$0",
        "L$1",
        "L$3",
        "I$0",
        "I$1",
        "L$0",
        "L$1",
        "I$0",
        "I$1",
        "L$0",
        "L$1",
        "I$0",
        "I$1"
    }
    v = 0x2
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:Ljava/lang/Object;

.field e:I

.field f:I

.field g:I

.field h:I

.field private synthetic i:Ljava/lang/Object;

.field final synthetic j:I

.field final synthetic k:I

.field final synthetic l:Ljava/util/Iterator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Iterator<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic m:Z

.field final synthetic n:Z


# direct methods
.method constructor <init>(IILjava/util/Iterator;ZZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/Iterator<",
            "+TT;>;ZZ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/collections/SlidingWindowKt$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Lkotlin/collections/SlidingWindowKt$a;->j:I

    .line 3
    iput p2, p0, Lkotlin/collections/SlidingWindowKt$a;->k:I

    .line 5
    iput-object p3, p0, Lkotlin/collections/SlidingWindowKt$a;->l:Ljava/util/Iterator;

    .line 7
    iput-boolean p4, p0, Lkotlin/collections/SlidingWindowKt$a;->m:Z

    .line 9
    iput-boolean p5, p0, Lkotlin/collections/SlidingWindowKt$a;->n:Z

    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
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
    new-instance v0, Lkotlin/collections/SlidingWindowKt$a;

    .line 3
    iget v1, p0, Lkotlin/collections/SlidingWindowKt$a;->j:I

    .line 5
    iget v2, p0, Lkotlin/collections/SlidingWindowKt$a;->k:I

    .line 7
    iget-object v3, p0, Lkotlin/collections/SlidingWindowKt$a;->l:Ljava/util/Iterator;

    .line 9
    iget-boolean v4, p0, Lkotlin/collections/SlidingWindowKt$a;->m:Z

    .line 11
    iget-boolean v5, p0, Lkotlin/collections/SlidingWindowKt$a;->n:Z

    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lkotlin/collections/SlidingWindowKt$a;-><init>(IILjava/util/Iterator;ZZLkotlin/coroutines/Continuation;)V

    .line 17
    iput-object p1, v0, Lkotlin/collections/SlidingWindowKt$a;->i:Ljava/lang/Object;

    .line 19
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/sequences/SequenceScope;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Lkotlin/collections/SlidingWindowKt$a;->j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Lkotlin/collections/SlidingWindowKt$a;->i:Ljava/lang/Object;

    .line 3
    check-cast v0, Lkotlin/sequences/SequenceScope;

    .line 5
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 7
    iget v2, p0, Lkotlin/collections/SlidingWindowKt$a;->h:I

    .line 9
    const/4 v3, 0x5

    .line 10
    const/4 v4, 0x4

    .line 11
    const/4 v5, 0x3

    .line 12
    const/4 v6, 0x2

    .line 13
    const/4 v7, 0x1

    .line 14
    const/4 v8, 0x0

    .line 15
    if-eqz v2, :cond_6

    .line 17
    if-eq v2, v7, :cond_4

    .line 19
    if-eq v2, v6, :cond_3

    .line 21
    if-eq v2, v5, :cond_2

    .line 23
    if-eq v2, v4, :cond_1

    .line 25
    if-ne v2, v3, :cond_0

    .line 27
    iget-object v0, p0, Lkotlin/collections/SlidingWindowKt$a;->b:Ljava/lang/Object;

    .line 29
    check-cast v0, Lkotlin/collections/RingBuffer;

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 34
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 36
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    throw p1

    .line 40
    :cond_1
    iget v2, p0, Lkotlin/collections/SlidingWindowKt$a;->f:I

    .line 42
    iget v5, p0, Lkotlin/collections/SlidingWindowKt$a;->e:I

    .line 44
    iget-object v6, p0, Lkotlin/collections/SlidingWindowKt$a;->b:Ljava/lang/Object;

    .line 46
    check-cast v6, Lkotlin/collections/RingBuffer;

    .line 48
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 51
    goto/16 :goto_a

    .line 53
    :cond_2
    iget v2, p0, Lkotlin/collections/SlidingWindowKt$a;->f:I

    .line 55
    iget v6, p0, Lkotlin/collections/SlidingWindowKt$a;->e:I

    .line 57
    iget-object v7, p0, Lkotlin/collections/SlidingWindowKt$a;->c:Ljava/lang/Object;

    .line 59
    check-cast v7, Ljava/util/Iterator;

    .line 61
    iget-object v9, p0, Lkotlin/collections/SlidingWindowKt$a;->b:Ljava/lang/Object;

    .line 63
    check-cast v9, Lkotlin/collections/RingBuffer;

    .line 65
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 68
    goto/16 :goto_7

    .line 70
    :cond_3
    iget-object v0, p0, Lkotlin/collections/SlidingWindowKt$a;->b:Ljava/lang/Object;

    .line 72
    check-cast v0, Ljava/util/ArrayList;

    .line 74
    :goto_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 77
    goto/16 :goto_c

    .line 79
    :cond_4
    iget v2, p0, Lkotlin/collections/SlidingWindowKt$a;->f:I

    .line 81
    iget v3, p0, Lkotlin/collections/SlidingWindowKt$a;->e:I

    .line 83
    iget-object v4, p0, Lkotlin/collections/SlidingWindowKt$a;->c:Ljava/lang/Object;

    .line 85
    check-cast v4, Ljava/util/Iterator;

    .line 87
    iget-object v5, p0, Lkotlin/collections/SlidingWindowKt$a;->b:Ljava/lang/Object;

    .line 89
    check-cast v5, Ljava/util/ArrayList;

    .line 91
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 94
    :cond_5
    move p1, v2

    .line 95
    goto :goto_3

    .line 96
    :cond_6
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 99
    iget p1, p0, Lkotlin/collections/SlidingWindowKt$a;->j:I

    .line 101
    const/16 v2, 0x400

    .line 103
    if-le p1, v2, :cond_7

    .line 105
    goto :goto_1

    .line 106
    :cond_7
    move v2, p1

    .line 107
    :goto_1
    iget v9, p0, Lkotlin/collections/SlidingWindowKt$a;->k:I

    .line 109
    sub-int/2addr v9, p1

    .line 110
    if-ltz v9, :cond_d

    .line 112
    new-instance p1, Ljava/util/ArrayList;

    .line 114
    invoke-direct {p1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 117
    iget-object v3, p0, Lkotlin/collections/SlidingWindowKt$a;->l:Ljava/util/Iterator;

    .line 119
    const/4 v4, 0x0

    .line 120
    move-object v5, p1

    .line 121
    move p1, v4

    .line 122
    move-object v4, v3

    .line 123
    move v3, v2

    .line 124
    move v2, v9

    .line 125
    :cond_8
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 128
    move-result v9

    .line 129
    if-eqz v9, :cond_b

    .line 131
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 134
    move-result-object v9

    .line 135
    if-lez p1, :cond_9

    .line 137
    add-int/lit8 p1, p1, -0x1

    .line 139
    goto :goto_2

    .line 140
    :cond_9
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 143
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 146
    move-result v9

    .line 147
    iget v10, p0, Lkotlin/collections/SlidingWindowKt$a;->j:I

    .line 149
    if-ne v9, v10, :cond_8

    .line 151
    iput-object v0, p0, Lkotlin/collections/SlidingWindowKt$a;->i:Ljava/lang/Object;

    .line 153
    iput-object v5, p0, Lkotlin/collections/SlidingWindowKt$a;->b:Ljava/lang/Object;

    .line 155
    iput-object v4, p0, Lkotlin/collections/SlidingWindowKt$a;->c:Ljava/lang/Object;

    .line 157
    iput-object v8, p0, Lkotlin/collections/SlidingWindowKt$a;->d:Ljava/lang/Object;

    .line 159
    iput v3, p0, Lkotlin/collections/SlidingWindowKt$a;->e:I

    .line 161
    iput v2, p0, Lkotlin/collections/SlidingWindowKt$a;->f:I

    .line 163
    iput p1, p0, Lkotlin/collections/SlidingWindowKt$a;->g:I

    .line 165
    iput v7, p0, Lkotlin/collections/SlidingWindowKt$a;->h:I

    .line 167
    invoke-virtual {v0, v5, p0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 170
    move-result-object p1

    .line 171
    if-ne p1, v1, :cond_5

    .line 173
    goto/16 :goto_b

    .line 175
    :goto_3
    iget-boolean v2, p0, Lkotlin/collections/SlidingWindowKt$a;->m:Z

    .line 177
    if-eqz v2, :cond_a

    .line 179
    invoke-virtual {v5}, Ljava/util/ArrayList;->clear()V

    .line 182
    goto :goto_4

    .line 183
    :cond_a
    new-instance v2, Ljava/util/ArrayList;

    .line 185
    iget v5, p0, Lkotlin/collections/SlidingWindowKt$a;->j:I

    .line 187
    invoke-direct {v2, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 190
    move-object v5, v2

    .line 191
    :goto_4
    move v2, p1

    .line 192
    goto :goto_2

    .line 193
    :cond_b
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 196
    move-result v4

    .line 197
    if-nez v4, :cond_16

    .line 199
    iget-boolean v4, p0, Lkotlin/collections/SlidingWindowKt$a;->n:Z

    .line 201
    if-nez v4, :cond_c

    .line 203
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 206
    move-result v4

    .line 207
    iget v7, p0, Lkotlin/collections/SlidingWindowKt$a;->j:I

    .line 209
    if-ne v4, v7, :cond_16

    .line 211
    :cond_c
    iput-object v8, p0, Lkotlin/collections/SlidingWindowKt$a;->i:Ljava/lang/Object;

    .line 213
    iput-object v8, p0, Lkotlin/collections/SlidingWindowKt$a;->b:Ljava/lang/Object;

    .line 215
    iput-object v8, p0, Lkotlin/collections/SlidingWindowKt$a;->c:Ljava/lang/Object;

    .line 217
    iput-object v8, p0, Lkotlin/collections/SlidingWindowKt$a;->d:Ljava/lang/Object;

    .line 219
    iput v3, p0, Lkotlin/collections/SlidingWindowKt$a;->e:I

    .line 221
    iput v2, p0, Lkotlin/collections/SlidingWindowKt$a;->f:I

    .line 223
    iput p1, p0, Lkotlin/collections/SlidingWindowKt$a;->g:I

    .line 225
    iput v6, p0, Lkotlin/collections/SlidingWindowKt$a;->h:I

    .line 227
    invoke-virtual {v0, v5, p0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 230
    move-result-object p1

    .line 231
    if-ne p1, v1, :cond_16

    .line 233
    goto/16 :goto_b

    .line 235
    :cond_d
    new-instance p1, Lkotlin/collections/RingBuffer;

    .line 237
    invoke-direct {p1, v2}, Lkotlin/collections/RingBuffer;-><init>(I)V

    .line 240
    iget-object v6, p0, Lkotlin/collections/SlidingWindowKt$a;->l:Ljava/util/Iterator;

    .line 242
    move-object v7, v6

    .line 243
    move v6, v2

    .line 244
    move v2, v9

    .line 245
    move-object v9, p1

    .line 246
    :cond_e
    :goto_5
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 249
    move-result p1

    .line 250
    if-eqz p1, :cond_12

    .line 252
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 255
    move-result-object p1

    .line 256
    invoke-virtual {v9, p1}, Lkotlin/collections/RingBuffer;->m(Ljava/lang/Object;)V

    .line 259
    invoke-virtual {v9}, Lkotlin/collections/RingBuffer;->p3()Z

    .line 262
    move-result p1

    .line 263
    if-eqz p1, :cond_e

    .line 265
    invoke-virtual {v9}, Lkotlin/collections/RingBuffer;->c()I

    .line 268
    move-result p1

    .line 269
    iget v10, p0, Lkotlin/collections/SlidingWindowKt$a;->j:I

    .line 271
    if-ge p1, v10, :cond_f

    .line 273
    invoke-virtual {v9, v10}, Lkotlin/collections/RingBuffer;->n(I)Lkotlin/collections/RingBuffer;

    .line 276
    move-result-object v9

    .line 277
    goto :goto_5

    .line 278
    :cond_f
    iget-boolean p1, p0, Lkotlin/collections/SlidingWindowKt$a;->m:Z

    .line 280
    if-eqz p1, :cond_10

    .line 282
    move-object p1, v9

    .line 283
    goto :goto_6

    .line 284
    :cond_10
    new-instance p1, Ljava/util/ArrayList;

    .line 286
    invoke-direct {p1, v9}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 289
    :goto_6
    iput-object v0, p0, Lkotlin/collections/SlidingWindowKt$a;->i:Ljava/lang/Object;

    .line 291
    iput-object v9, p0, Lkotlin/collections/SlidingWindowKt$a;->b:Ljava/lang/Object;

    .line 293
    iput-object v7, p0, Lkotlin/collections/SlidingWindowKt$a;->c:Ljava/lang/Object;

    .line 295
    iput-object v8, p0, Lkotlin/collections/SlidingWindowKt$a;->d:Ljava/lang/Object;

    .line 297
    iput v6, p0, Lkotlin/collections/SlidingWindowKt$a;->e:I

    .line 299
    iput v2, p0, Lkotlin/collections/SlidingWindowKt$a;->f:I

    .line 301
    iput v5, p0, Lkotlin/collections/SlidingWindowKt$a;->h:I

    .line 303
    invoke-virtual {v0, p1, p0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 306
    move-result-object p1

    .line 307
    if-ne p1, v1, :cond_11

    .line 309
    goto :goto_b

    .line 310
    :cond_11
    :goto_7
    iget p1, p0, Lkotlin/collections/SlidingWindowKt$a;->k:I

    .line 312
    invoke-virtual {v9, p1}, Lkotlin/collections/RingBuffer;->q(I)V

    .line 315
    goto :goto_5

    .line 316
    :cond_12
    iget-boolean p1, p0, Lkotlin/collections/SlidingWindowKt$a;->n:Z

    .line 318
    if-eqz p1, :cond_16

    .line 320
    move v5, v6

    .line 321
    move-object v6, v9

    .line 322
    :goto_8
    invoke-virtual {v6}, Lkotlin/collections/RingBuffer;->c()I

    .line 325
    move-result p1

    .line 326
    iget v7, p0, Lkotlin/collections/SlidingWindowKt$a;->k:I

    .line 328
    if-le p1, v7, :cond_15

    .line 330
    iget-boolean p1, p0, Lkotlin/collections/SlidingWindowKt$a;->m:Z

    .line 332
    if-eqz p1, :cond_13

    .line 334
    move-object p1, v6

    .line 335
    goto :goto_9

    .line 336
    :cond_13
    new-instance p1, Ljava/util/ArrayList;

    .line 338
    invoke-direct {p1, v6}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 341
    :goto_9
    iput-object v0, p0, Lkotlin/collections/SlidingWindowKt$a;->i:Ljava/lang/Object;

    .line 343
    iput-object v6, p0, Lkotlin/collections/SlidingWindowKt$a;->b:Ljava/lang/Object;

    .line 345
    iput-object v8, p0, Lkotlin/collections/SlidingWindowKt$a;->c:Ljava/lang/Object;

    .line 347
    iput-object v8, p0, Lkotlin/collections/SlidingWindowKt$a;->d:Ljava/lang/Object;

    .line 349
    iput v5, p0, Lkotlin/collections/SlidingWindowKt$a;->e:I

    .line 351
    iput v2, p0, Lkotlin/collections/SlidingWindowKt$a;->f:I

    .line 353
    iput v4, p0, Lkotlin/collections/SlidingWindowKt$a;->h:I

    .line 355
    invoke-virtual {v0, p1, p0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 358
    move-result-object p1

    .line 359
    if-ne p1, v1, :cond_14

    .line 361
    goto :goto_b

    .line 362
    :cond_14
    :goto_a
    iget p1, p0, Lkotlin/collections/SlidingWindowKt$a;->k:I

    .line 364
    invoke-virtual {v6, p1}, Lkotlin/collections/RingBuffer;->q(I)V

    .line 367
    goto :goto_8

    .line 368
    :cond_15
    invoke-virtual {v6}, Lkotlin/collections/AbstractCollection;->isEmpty()Z

    .line 371
    move-result p1

    .line 372
    if-nez p1, :cond_16

    .line 374
    iput-object v8, p0, Lkotlin/collections/SlidingWindowKt$a;->i:Ljava/lang/Object;

    .line 376
    iput-object v8, p0, Lkotlin/collections/SlidingWindowKt$a;->b:Ljava/lang/Object;

    .line 378
    iput-object v8, p0, Lkotlin/collections/SlidingWindowKt$a;->c:Ljava/lang/Object;

    .line 380
    iput-object v8, p0, Lkotlin/collections/SlidingWindowKt$a;->d:Ljava/lang/Object;

    .line 382
    iput v5, p0, Lkotlin/collections/SlidingWindowKt$a;->e:I

    .line 384
    iput v2, p0, Lkotlin/collections/SlidingWindowKt$a;->f:I

    .line 386
    iput v3, p0, Lkotlin/collections/SlidingWindowKt$a;->h:I

    .line 388
    invoke-virtual {v0, v6, p0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 391
    move-result-object p1

    .line 392
    if-ne p1, v1, :cond_16

    .line 394
    :goto_b
    return-object v1

    .line 395
    :cond_16
    :goto_c
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 397
    return-object p1
.end method

.method public final j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/sequences/SequenceScope<",
            "-",
            "Ljava/util/List<",
            "+TT;>;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lkotlin/collections/SlidingWindowKt$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lkotlin/collections/SlidingWindowKt$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Lkotlin/collections/SlidingWindowKt$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
