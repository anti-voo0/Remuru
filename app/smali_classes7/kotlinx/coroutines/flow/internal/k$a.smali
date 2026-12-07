.class final Lkotlinx/coroutines/flow/internal/k$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "Combine.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlinx/coroutines/flow/internal/k;->a(Lkotlinx/coroutines/flow/j;[Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        0x0,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2"
    f = "Combine.kt"
    i = {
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
        0x2
    }
    l = {
        0x33,
        0x49,
        0x4c
    }
    m = "invokeSuspend"
    n = {
        "latestValues",
        "resultChannel",
        "lastReceivedEpoch",
        "remainingAbsentValues",
        "currentEpoch",
        "latestValues",
        "resultChannel",
        "lastReceivedEpoch",
        "remainingAbsentValues",
        "currentEpoch",
        "latestValues",
        "resultChannel",
        "lastReceivedEpoch",
        "remainingAbsentValues",
        "currentEpoch"
    }
    s = {
        "L$0",
        "L$1",
        "L$2",
        "I$0",
        "I$1",
        "L$0",
        "L$1",
        "L$2",
        "I$0",
        "I$1",
        "L$0",
        "L$1",
        "L$2",
        "I$0",
        "I$1"
    }
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:I

.field d:I

.field e:I

.field private synthetic f:Ljava/lang/Object;

.field final synthetic g:[Lkotlinx/coroutines/flow/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lkotlinx/coroutines/flow/i<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic h:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "[TT;>;"
        }
    .end annotation
.end field

.field final synthetic i:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Lkotlinx/coroutines/flow/j<",
            "-TR;>;[TT;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic j:Lkotlinx/coroutines/flow/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/j<",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>([Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lkotlinx/coroutines/flow/i<",
            "+TT;>;",
            "Lkotlin/jvm/functions/Function0<",
            "[TT;>;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Lkotlinx/coroutines/flow/j<",
            "-TR;>;-[TT;-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlinx/coroutines/flow/j<",
            "-TR;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlinx/coroutines/flow/internal/k$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lkotlinx/coroutines/flow/internal/k$a;->g:[Lkotlinx/coroutines/flow/i;

    .line 3
    iput-object p2, p0, Lkotlinx/coroutines/flow/internal/k$a;->h:Lkotlin/jvm/functions/Function0;

    .line 5
    iput-object p3, p0, Lkotlinx/coroutines/flow/internal/k$a;->i:Lkotlin/jvm/functions/Function3;

    .line 7
    iput-object p4, p0, Lkotlinx/coroutines/flow/internal/k$a;->j:Lkotlinx/coroutines/flow/j;

    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lkotlinx/coroutines/flow/internal/k$a;

    .line 3
    iget-object v1, p0, Lkotlinx/coroutines/flow/internal/k$a;->g:[Lkotlinx/coroutines/flow/i;

    .line 5
    iget-object v2, p0, Lkotlinx/coroutines/flow/internal/k$a;->h:Lkotlin/jvm/functions/Function0;

    .line 7
    iget-object v3, p0, Lkotlinx/coroutines/flow/internal/k$a;->i:Lkotlin/jvm/functions/Function3;

    .line 9
    iget-object v4, p0, Lkotlinx/coroutines/flow/internal/k$a;->j:Lkotlinx/coroutines/flow/j;

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lkotlinx/coroutines/flow/internal/k$a;-><init>([Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)V

    .line 15
    iput-object p1, v0, Lkotlinx/coroutines/flow/internal/k$a;->f:Ljava/lang/Object;

    .line 17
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
    invoke-virtual {p0, p1, p2}, Lkotlinx/coroutines/flow/internal/k$a;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v2, v0, Lkotlinx/coroutines/flow/internal/k$a;->e:I

    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v2, :cond_3

    .line 12
    if-eq v2, v5, :cond_2

    .line 14
    if-eq v2, v4, :cond_1

    .line 16
    if-ne v2, v3, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 21
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    throw v1

    .line 27
    :cond_1
    :goto_0
    iget v2, v0, Lkotlinx/coroutines/flow/internal/k$a;->d:I

    .line 29
    iget v6, v0, Lkotlinx/coroutines/flow/internal/k$a;->c:I

    .line 31
    iget-object v7, v0, Lkotlinx/coroutines/flow/internal/k$a;->b:Ljava/lang/Object;

    .line 33
    check-cast v7, [B

    .line 35
    iget-object v8, v0, Lkotlinx/coroutines/flow/internal/k$a;->a:Ljava/lang/Object;

    .line 37
    check-cast v8, Lkotlinx/coroutines/channels/p;

    .line 39
    iget-object v9, v0, Lkotlinx/coroutines/flow/internal/k$a;->f:Ljava/lang/Object;

    .line 41
    check-cast v9, [Ljava/lang/Object;

    .line 43
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 46
    goto/16 :goto_5

    .line 48
    :cond_2
    iget v2, v0, Lkotlinx/coroutines/flow/internal/k$a;->d:I

    .line 50
    iget v6, v0, Lkotlinx/coroutines/flow/internal/k$a;->c:I

    .line 52
    iget-object v7, v0, Lkotlinx/coroutines/flow/internal/k$a;->b:Ljava/lang/Object;

    .line 54
    check-cast v7, [B

    .line 56
    iget-object v8, v0, Lkotlinx/coroutines/flow/internal/k$a;->a:Ljava/lang/Object;

    .line 58
    check-cast v8, Lkotlinx/coroutines/channels/p;

    .line 60
    iget-object v9, v0, Lkotlinx/coroutines/flow/internal/k$a;->f:Ljava/lang/Object;

    .line 62
    check-cast v9, [Ljava/lang/Object;

    .line 64
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 67
    move-object/from16 v10, p1

    .line 69
    check-cast v10, Lkotlinx/coroutines/channels/t;

    .line 71
    invoke-virtual {v10}, Lkotlinx/coroutines/channels/t;->o()Ljava/lang/Object;

    .line 74
    move-result-object v10

    .line 75
    goto/16 :goto_3

    .line 77
    :cond_3
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 80
    iget-object v2, v0, Lkotlinx/coroutines/flow/internal/k$a;->f:Ljava/lang/Object;

    .line 82
    move-object v6, v2

    .line 83
    check-cast v6, Lkotlinx/coroutines/r0;

    .line 85
    iget-object v2, v0, Lkotlinx/coroutines/flow/internal/k$a;->g:[Lkotlinx/coroutines/flow/i;

    .line 87
    array-length v2, v2

    .line 88
    if-nez v2, :cond_4

    .line 90
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    return-object v1

    .line 93
    :cond_4
    new-array v7, v2, [Ljava/lang/Object;

    .line 95
    sget-object v8, Lkotlinx/coroutines/flow/internal/s;->b:Lkotlinx/coroutines/internal/x0;

    .line 97
    const/4 v11, 0x6

    .line 98
    const/4 v12, 0x0

    .line 99
    const/4 v9, 0x0

    .line 100
    const/4 v10, 0x0

    .line 101
    invoke-static/range {v7 .. v12}, Lkotlin/collections/ArraysKt;->V1([Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 104
    move-object v12, v7

    .line 105
    const/4 v7, 0x6

    .line 106
    const/4 v8, 0x0

    .line 107
    invoke-static {v2, v8, v8, v7, v8}, Lkotlinx/coroutines/channels/s;->d(ILkotlinx/coroutines/channels/j;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/coroutines/channels/p;

    .line 110
    move-result-object v17

    .line 111
    new-instance v7, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 113
    invoke-direct {v7, v2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 116
    const/16 v19, 0x0

    .line 118
    move/from16 v15, v19

    .line 120
    :goto_1
    if-ge v15, v2, :cond_5

    .line 122
    new-instance v9, Lkotlinx/coroutines/flow/internal/k$a$a;

    .line 124
    iget-object v14, v0, Lkotlinx/coroutines/flow/internal/k$a;->g:[Lkotlinx/coroutines/flow/i;

    .line 126
    const/16 v18, 0x0

    .line 128
    move-object/from16 v16, v7

    .line 130
    move-object v13, v9

    .line 131
    invoke-direct/range {v13 .. v18}, Lkotlinx/coroutines/flow/internal/k$a$a;-><init>([Lkotlinx/coroutines/flow/i;ILjava/util/concurrent/atomic/AtomicInteger;Lkotlinx/coroutines/channels/p;Lkotlin/coroutines/Continuation;)V

    .line 134
    const/4 v10, 0x3

    .line 135
    const/4 v11, 0x0

    .line 136
    const/4 v7, 0x0

    .line 137
    const/4 v8, 0x0

    .line 138
    invoke-static/range {v6 .. v11}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 141
    add-int/lit8 v15, v15, 0x1

    .line 143
    move-object/from16 v7, v16

    .line 145
    goto :goto_1

    .line 146
    :cond_5
    new-array v6, v2, [B

    .line 148
    move-object v7, v12

    .line 149
    move-object/from16 v8, v17

    .line 151
    :goto_2
    add-int/lit8 v9, v19, 0x1

    .line 153
    int-to-byte v9, v9

    .line 154
    iput-object v7, v0, Lkotlinx/coroutines/flow/internal/k$a;->f:Ljava/lang/Object;

    .line 156
    iput-object v8, v0, Lkotlinx/coroutines/flow/internal/k$a;->a:Ljava/lang/Object;

    .line 158
    iput-object v6, v0, Lkotlinx/coroutines/flow/internal/k$a;->b:Ljava/lang/Object;

    .line 160
    iput v2, v0, Lkotlinx/coroutines/flow/internal/k$a;->c:I

    .line 162
    iput v9, v0, Lkotlinx/coroutines/flow/internal/k$a;->d:I

    .line 164
    iput v5, v0, Lkotlinx/coroutines/flow/internal/k$a;->e:I

    .line 166
    invoke-interface {v8, v0}, Lkotlinx/coroutines/channels/l0;->F(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 169
    move-result-object v10

    .line 170
    if-ne v10, v1, :cond_6

    .line 172
    goto/16 :goto_4

    .line 174
    :cond_6
    move-object/from16 v20, v6

    .line 176
    move v6, v2

    .line 177
    move v2, v9

    .line 178
    move-object v9, v7

    .line 179
    move-object/from16 v7, v20

    .line 181
    :goto_3
    invoke-static {v10}, Lkotlinx/coroutines/channels/t;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    move-result-object v10

    .line 185
    check-cast v10, Lkotlin/collections/IndexedValue;

    .line 187
    if-nez v10, :cond_7

    .line 189
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 191
    return-object v1

    .line 192
    :cond_7
    invoke-virtual {v10}, Lkotlin/collections/IndexedValue;->e()I

    .line 195
    move-result v11

    .line 196
    aget-object v12, v9, v11

    .line 198
    invoke-virtual {v10}, Lkotlin/collections/IndexedValue;->f()Ljava/lang/Object;

    .line 201
    move-result-object v10

    .line 202
    aput-object v10, v9, v11

    .line 204
    sget-object v10, Lkotlinx/coroutines/flow/internal/s;->b:Lkotlinx/coroutines/internal/x0;

    .line 206
    if-ne v12, v10, :cond_8

    .line 208
    add-int/lit8 v6, v6, -0x1

    .line 210
    :cond_8
    aget-byte v10, v7, v11

    .line 212
    if-eq v10, v2, :cond_9

    .line 214
    int-to-byte v10, v2

    .line 215
    aput-byte v10, v7, v11

    .line 217
    invoke-interface {v8}, Lkotlinx/coroutines/channels/l0;->B()Ljava/lang/Object;

    .line 220
    move-result-object v10

    .line 221
    invoke-static {v10}, Lkotlinx/coroutines/channels/t;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    move-result-object v10

    .line 225
    check-cast v10, Lkotlin/collections/IndexedValue;

    .line 227
    if-nez v10, :cond_7

    .line 229
    :cond_9
    if-nez v6, :cond_b

    .line 231
    iget-object v10, v0, Lkotlinx/coroutines/flow/internal/k$a;->h:Lkotlin/jvm/functions/Function0;

    .line 233
    invoke-interface {v10}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 236
    move-result-object v10

    .line 237
    check-cast v10, [Ljava/lang/Object;

    .line 239
    if-nez v10, :cond_a

    .line 241
    iget-object v10, v0, Lkotlinx/coroutines/flow/internal/k$a;->i:Lkotlin/jvm/functions/Function3;

    .line 243
    iget-object v11, v0, Lkotlinx/coroutines/flow/internal/k$a;->j:Lkotlinx/coroutines/flow/j;

    .line 245
    iput-object v9, v0, Lkotlinx/coroutines/flow/internal/k$a;->f:Ljava/lang/Object;

    .line 247
    iput-object v8, v0, Lkotlinx/coroutines/flow/internal/k$a;->a:Ljava/lang/Object;

    .line 249
    iput-object v7, v0, Lkotlinx/coroutines/flow/internal/k$a;->b:Ljava/lang/Object;

    .line 251
    iput v6, v0, Lkotlinx/coroutines/flow/internal/k$a;->c:I

    .line 253
    iput v2, v0, Lkotlinx/coroutines/flow/internal/k$a;->d:I

    .line 255
    iput v4, v0, Lkotlinx/coroutines/flow/internal/k$a;->e:I

    .line 257
    invoke-interface {v10, v11, v9, v0}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 260
    move-result-object v10

    .line 261
    if-ne v10, v1, :cond_b

    .line 263
    goto :goto_4

    .line 264
    :cond_a
    const/16 v14, 0xe

    .line 266
    const/4 v15, 0x0

    .line 267
    const/4 v11, 0x0

    .line 268
    const/4 v12, 0x0

    .line 269
    const/4 v13, 0x0

    .line 270
    invoke-static/range {v9 .. v15}, Lkotlin/collections/ArraysKt;->K0([Ljava/lang/Object;[Ljava/lang/Object;IIIILjava/lang/Object;)[Ljava/lang/Object;

    .line 273
    iget-object v11, v0, Lkotlinx/coroutines/flow/internal/k$a;->i:Lkotlin/jvm/functions/Function3;

    .line 275
    iget-object v12, v0, Lkotlinx/coroutines/flow/internal/k$a;->j:Lkotlinx/coroutines/flow/j;

    .line 277
    iput-object v9, v0, Lkotlinx/coroutines/flow/internal/k$a;->f:Ljava/lang/Object;

    .line 279
    iput-object v8, v0, Lkotlinx/coroutines/flow/internal/k$a;->a:Ljava/lang/Object;

    .line 281
    iput-object v7, v0, Lkotlinx/coroutines/flow/internal/k$a;->b:Ljava/lang/Object;

    .line 283
    iput v6, v0, Lkotlinx/coroutines/flow/internal/k$a;->c:I

    .line 285
    iput v2, v0, Lkotlinx/coroutines/flow/internal/k$a;->d:I

    .line 287
    iput v3, v0, Lkotlinx/coroutines/flow/internal/k$a;->e:I

    .line 289
    invoke-interface {v11, v12, v10, v0}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 292
    move-result-object v10

    .line 293
    if-ne v10, v1, :cond_b

    .line 295
    :goto_4
    return-object v1

    .line 296
    :cond_b
    :goto_5
    move/from16 v19, v2

    .line 298
    move v2, v6

    .line 299
    move-object v6, v7

    .line 300
    move-object v7, v9

    .line 301
    goto/16 :goto_2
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
    invoke-virtual {p0, p1, p2}, Lkotlinx/coroutines/flow/internal/k$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lkotlinx/coroutines/flow/internal/k$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Lkotlinx/coroutines/flow/internal/k$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
