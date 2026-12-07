.class public final Lkotlinx/coroutines/channels/n0;
.super Ljava/lang/Object;
.source "TickerChannels.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTickerChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TickerChannels.kt\nkotlinx/coroutines/channels/TickerChannelsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a;\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u001a.\u0010\r\u001a\u00020\u00082\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000bH\u0082@\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a.\u0010\u000f\u001a\u00020\u00082\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000bH\u0082@\u00a2\u0006\u0004\u0008\u000f\u0010\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "",
        "delayMillis",
        "initialDelayMillis",
        "Lkotlin/coroutines/CoroutineContext;",
        "context",
        "Lkotlinx/coroutines/channels/o0;",
        "mode",
        "Lkotlinx/coroutines/channels/l0;",
        "",
        "e",
        "(JJLkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/channels/o0;)Lkotlinx/coroutines/channels/l0;",
        "Lkotlinx/coroutines/channels/m0;",
        "channel",
        "d",
        "(JJLkotlinx/coroutines/channels/m0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "c",
        "kotlinx-coroutines-core"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTickerChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TickerChannels.kt\nkotlinx/coroutines/channels/TickerChannelsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"
    }
.end annotation


# direct methods
.method public static final synthetic a(JJLkotlinx/coroutines/channels/m0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Lkotlinx/coroutines/channels/n0;->c(JJLkotlinx/coroutines/channels/m0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(JJLkotlinx/coroutines/channels/m0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Lkotlinx/coroutines/channels/n0;->d(JJLkotlinx/coroutines/channels/m0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(JJLkotlinx/coroutines/channels/m0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Lkotlinx/coroutines/channels/m0<",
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
    instance-of v0, p5, Lkotlinx/coroutines/channels/n0$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, Lkotlinx/coroutines/channels/n0$a;

    .line 8
    iget v1, v0, Lkotlinx/coroutines/channels/n0$a;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lkotlinx/coroutines/channels/n0$a;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lkotlinx/coroutines/channels/n0$a;

    .line 22
    invoke-direct {v0, p5}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p5, v0, Lkotlinx/coroutines/channels/n0$a;->c:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Lkotlinx/coroutines/channels/n0$a;->d:I

    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_5

    .line 36
    if-eq v2, v5, :cond_4

    .line 38
    if-eq v2, v4, :cond_3

    .line 40
    if-ne v2, v3, :cond_2

    .line 42
    iget-wide p0, v0, Lkotlinx/coroutines/channels/n0$a;->a:J

    .line 44
    iget-object p2, v0, Lkotlinx/coroutines/channels/n0$a;->b:Ljava/lang/Object;

    .line 46
    check-cast p2, Lkotlinx/coroutines/channels/m0;

    .line 48
    invoke-static {p5}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 51
    :cond_1
    move-object p4, p2

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 55
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    throw p0

    .line 61
    :cond_3
    iget-wide p0, v0, Lkotlinx/coroutines/channels/n0$a;->a:J

    .line 63
    iget-object p2, v0, Lkotlinx/coroutines/channels/n0$a;->b:Ljava/lang/Object;

    .line 65
    check-cast p2, Lkotlinx/coroutines/channels/m0;

    .line 67
    invoke-static {p5}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 70
    goto :goto_2

    .line 71
    :cond_4
    iget-wide p0, v0, Lkotlinx/coroutines/channels/n0$a;->a:J

    .line 73
    iget-object p2, v0, Lkotlinx/coroutines/channels/n0$a;->b:Ljava/lang/Object;

    .line 75
    move-object p4, p2

    .line 76
    check-cast p4, Lkotlinx/coroutines/channels/m0;

    .line 78
    invoke-static {p5}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 81
    goto :goto_1

    .line 82
    :cond_5
    invoke-static {p5}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 85
    iput-object p4, v0, Lkotlinx/coroutines/channels/n0$a;->b:Ljava/lang/Object;

    .line 87
    iput-wide p0, v0, Lkotlinx/coroutines/channels/n0$a;->a:J

    .line 89
    iput v5, v0, Lkotlinx/coroutines/channels/n0$a;->d:I

    .line 91
    invoke-static {p2, p3, v0}, Lkotlinx/coroutines/c1;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 94
    move-result-object p2

    .line 95
    if-ne p2, v1, :cond_6

    .line 97
    goto :goto_3

    .line 98
    :cond_6
    :goto_1
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    iput-object p4, v0, Lkotlinx/coroutines/channels/n0$a;->b:Ljava/lang/Object;

    .line 102
    iput-wide p0, v0, Lkotlinx/coroutines/channels/n0$a;->a:J

    .line 104
    iput v4, v0, Lkotlinx/coroutines/channels/n0$a;->d:I

    .line 106
    invoke-interface {p4, p2, v0}, Lkotlinx/coroutines/channels/m0;->r0(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 109
    move-result-object p2

    .line 110
    if-ne p2, v1, :cond_7

    .line 112
    goto :goto_3

    .line 113
    :cond_7
    move-object p2, p4

    .line 114
    :goto_2
    iput-object p2, v0, Lkotlinx/coroutines/channels/n0$a;->b:Ljava/lang/Object;

    .line 116
    iput-wide p0, v0, Lkotlinx/coroutines/channels/n0$a;->a:J

    .line 118
    iput v3, v0, Lkotlinx/coroutines/channels/n0$a;->d:I

    .line 120
    invoke-static {p0, p1, v0}, Lkotlinx/coroutines/c1;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 123
    move-result-object p3

    .line 124
    if-ne p3, v1, :cond_1

    .line 126
    :goto_3
    return-object v1
.end method

.method private static final d(JJLkotlinx/coroutines/channels/m0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Lkotlinx/coroutines/channels/m0<",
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
    move-object/from16 v0, p5

    .line 3
    instance-of v1, v0, Lkotlinx/coroutines/channels/n0$b;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lkotlinx/coroutines/channels/n0$b;

    .line 10
    iget v2, v1, Lkotlinx/coroutines/channels/n0$b;->e:I

    .line 12
    const/high16 v3, -0x80000000

    .line 14
    and-int v4, v2, v3

    .line 16
    if-eqz v4, :cond_0

    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lkotlinx/coroutines/channels/n0$b;->e:I

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Lkotlinx/coroutines/channels/n0$b;

    .line 24
    invoke-direct {v1, v0}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 27
    :goto_0
    iget-object v0, v1, Lkotlinx/coroutines/channels/n0$b;->d:Ljava/lang/Object;

    .line 29
    sget-object v2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 31
    iget v3, v1, Lkotlinx/coroutines/channels/n0$b;->e:I

    .line 33
    const/4 v4, 0x4

    .line 34
    const/4 v5, 0x3

    .line 35
    const/4 v6, 0x2

    .line 36
    const/4 v7, 0x1

    .line 37
    if-eqz v3, :cond_6

    .line 39
    if-eq v3, v7, :cond_5

    .line 41
    if-eq v3, v6, :cond_4

    .line 43
    if-eq v3, v5, :cond_2

    .line 45
    if-ne v3, v4, :cond_1

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 50
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    throw v0

    .line 56
    :cond_2
    :goto_1
    iget-wide v7, v1, Lkotlinx/coroutines/channels/n0$b;->b:J

    .line 58
    iget-wide v9, v1, Lkotlinx/coroutines/channels/n0$b;->a:J

    .line 60
    iget-object v3, v1, Lkotlinx/coroutines/channels/n0$b;->c:Ljava/lang/Object;

    .line 62
    check-cast v3, Lkotlinx/coroutines/channels/m0;

    .line 64
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 67
    :cond_3
    move-wide/from16 v19, v9

    .line 69
    move-wide v9, v7

    .line 70
    move-wide/from16 v7, v19

    .line 72
    :goto_2
    move-object v0, v3

    .line 73
    goto :goto_5

    .line 74
    :cond_4
    iget-wide v7, v1, Lkotlinx/coroutines/channels/n0$b;->b:J

    .line 76
    iget-wide v9, v1, Lkotlinx/coroutines/channels/n0$b;->a:J

    .line 78
    iget-object v3, v1, Lkotlinx/coroutines/channels/n0$b;->c:Ljava/lang/Object;

    .line 80
    check-cast v3, Lkotlinx/coroutines/channels/m0;

    .line 82
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 85
    goto :goto_6

    .line 86
    :cond_5
    iget-wide v7, v1, Lkotlinx/coroutines/channels/n0$b;->b:J

    .line 88
    iget-wide v9, v1, Lkotlinx/coroutines/channels/n0$b;->a:J

    .line 90
    iget-object v3, v1, Lkotlinx/coroutines/channels/n0$b;->c:Ljava/lang/Object;

    .line 92
    check-cast v3, Lkotlinx/coroutines/channels/m0;

    .line 94
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 97
    move-object v0, v3

    .line 98
    move-wide v10, v9

    .line 99
    goto :goto_4

    .line 100
    :cond_6
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 103
    invoke-static {}, Lkotlinx/coroutines/c;->a()Lkotlinx/coroutines/b;

    .line 106
    move-result-object v0

    .line 107
    if-eqz v0, :cond_7

    .line 109
    invoke-virtual {v0}, Lkotlinx/coroutines/b;->b()J

    .line 112
    move-result-wide v8

    .line 113
    goto :goto_3

    .line 114
    :cond_7
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 117
    move-result-wide v8

    .line 118
    :goto_3
    invoke-static/range {p2 .. p3}, Lkotlinx/coroutines/u1;->d(J)J

    .line 121
    move-result-wide v10

    .line 122
    add-long/2addr v8, v10

    .line 123
    move-object/from16 v0, p4

    .line 125
    iput-object v0, v1, Lkotlinx/coroutines/channels/n0$b;->c:Ljava/lang/Object;

    .line 127
    move-wide/from16 v10, p0

    .line 129
    iput-wide v10, v1, Lkotlinx/coroutines/channels/n0$b;->a:J

    .line 131
    iput-wide v8, v1, Lkotlinx/coroutines/channels/n0$b;->b:J

    .line 133
    iput v7, v1, Lkotlinx/coroutines/channels/n0$b;->e:I

    .line 135
    move-wide/from16 v12, p2

    .line 137
    invoke-static {v12, v13, v1}, Lkotlinx/coroutines/c1;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 140
    move-result-object v3

    .line 141
    if-ne v3, v2, :cond_8

    .line 143
    goto/16 :goto_8

    .line 145
    :cond_8
    move-wide v7, v8

    .line 146
    :goto_4
    invoke-static {v10, v11}, Lkotlinx/coroutines/u1;->d(J)J

    .line 149
    move-result-wide v9

    .line 150
    :goto_5
    add-long/2addr v7, v9

    .line 151
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 153
    iput-object v0, v1, Lkotlinx/coroutines/channels/n0$b;->c:Ljava/lang/Object;

    .line 155
    iput-wide v7, v1, Lkotlinx/coroutines/channels/n0$b;->a:J

    .line 157
    iput-wide v9, v1, Lkotlinx/coroutines/channels/n0$b;->b:J

    .line 159
    iput v6, v1, Lkotlinx/coroutines/channels/n0$b;->e:I

    .line 161
    invoke-interface {v0, v3, v1}, Lkotlinx/coroutines/channels/m0;->r0(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 164
    move-result-object v3

    .line 165
    if-ne v3, v2, :cond_9

    .line 167
    goto :goto_8

    .line 168
    :cond_9
    move-wide/from16 v19, v9

    .line 170
    move-wide v9, v7

    .line 171
    move-wide/from16 v7, v19

    .line 173
    move-object v3, v0

    .line 174
    :goto_6
    invoke-static {}, Lkotlinx/coroutines/c;->a()Lkotlinx/coroutines/b;

    .line 177
    move-result-object v0

    .line 178
    if-eqz v0, :cond_a

    .line 180
    invoke-virtual {v0}, Lkotlinx/coroutines/b;->b()J

    .line 183
    move-result-wide v11

    .line 184
    goto :goto_7

    .line 185
    :cond_a
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 188
    move-result-wide v11

    .line 189
    :goto_7
    sub-long v13, v9, v11

    .line 191
    const-wide/16 v15, 0x0

    .line 193
    cmp-long v0, v13, v15

    .line 195
    if-gez v0, :cond_b

    .line 197
    move-wide v13, v15

    .line 198
    :cond_b
    cmp-long v0, v13, v15

    .line 200
    const-wide/32 v17, 0xf4240

    .line 203
    if-nez v0, :cond_d

    .line 205
    cmp-long v0, v7, v15

    .line 207
    if-eqz v0, :cond_d

    .line 209
    sub-long v9, v11, v9

    .line 211
    rem-long/2addr v9, v7

    .line 212
    sub-long v9, v7, v9

    .line 214
    add-long/2addr v11, v9

    .line 215
    div-long v9, v9, v17

    .line 217
    iput-object v3, v1, Lkotlinx/coroutines/channels/n0$b;->c:Ljava/lang/Object;

    .line 219
    iput-wide v11, v1, Lkotlinx/coroutines/channels/n0$b;->a:J

    .line 221
    iput-wide v7, v1, Lkotlinx/coroutines/channels/n0$b;->b:J

    .line 223
    iput v5, v1, Lkotlinx/coroutines/channels/n0$b;->e:I

    .line 225
    invoke-static {v9, v10, v1}, Lkotlinx/coroutines/c1;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 228
    move-result-object v0

    .line 229
    if-ne v0, v2, :cond_c

    .line 231
    goto :goto_8

    .line 232
    :cond_c
    move-wide v9, v7

    .line 233
    move-wide v7, v11

    .line 234
    goto/16 :goto_2

    .line 236
    :cond_d
    div-long v13, v13, v17

    .line 238
    iput-object v3, v1, Lkotlinx/coroutines/channels/n0$b;->c:Ljava/lang/Object;

    .line 240
    iput-wide v9, v1, Lkotlinx/coroutines/channels/n0$b;->a:J

    .line 242
    iput-wide v7, v1, Lkotlinx/coroutines/channels/n0$b;->b:J

    .line 244
    iput v4, v1, Lkotlinx/coroutines/channels/n0$b;->e:I

    .line 246
    invoke-static {v13, v14, v1}, Lkotlinx/coroutines/c1;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 249
    move-result-object v0

    .line 250
    if-ne v0, v2, :cond_3

    .line 252
    :goto_8
    return-object v2
.end method

.method public static final e(JJLkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/channels/o0;)Lkotlinx/coroutines/channels/l0;
    .locals 8
    .param p4    # Lkotlin/coroutines/CoroutineContext;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlinx/coroutines/channels/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Lkotlin/coroutines/CoroutineContext;",
            "Lkotlinx/coroutines/channels/o0;",
            ")",
            "Lkotlinx/coroutines/channels/l0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lkotlinx/coroutines/b3;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v2, p0, v0

    .line 5
    const-string v3, " ms"

    .line 7
    if-ltz v2, :cond_1

    .line 9
    cmp-long v0, p2, v0

    .line 11
    if-ltz v0, :cond_0

    .line 13
    sget-object v0, Lkotlinx/coroutines/d2;->a:Lkotlinx/coroutines/d2;

    .line 15
    invoke-static {}, Lkotlinx/coroutines/j1;->g()Lkotlinx/coroutines/m0;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1, p4}, Lkotlin/coroutines/AbstractCoroutineContextElement;->P(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 22
    move-result-object p4

    .line 23
    new-instance v1, Lkotlinx/coroutines/channels/n0$c;

    .line 25
    const/4 v7, 0x0

    .line 26
    move-wide v3, p0

    .line 27
    move-wide v5, p2

    .line 28
    move-object v2, p5

    .line 29
    invoke-direct/range {v1 .. v7}, Lkotlinx/coroutines/channels/n0$c;-><init>(Lkotlinx/coroutines/channels/o0;JJLkotlin/coroutines/Continuation;)V

    .line 32
    const/4 p0, 0x0

    .line 33
    invoke-static {v0, p4, p0, v1}, Lkotlinx/coroutines/channels/h0;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;ILkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/channels/l0;

    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :cond_0
    move-wide v5, p2

    .line 39
    const-string p0, "Expected non-negative initial delay, but has "

    .line 41
    invoke-static {p0, v5, v6, v3}, Landroidx/compose/ui/input/pointer/v;->a(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String;

    .line 44
    move-result-object p0

    .line 45
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 47
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 50
    move-result-object p0

    .line 51
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 54
    throw p1

    .line 55
    :cond_1
    const-string p2, "Expected non-negative delay, but has "

    .line 57
    invoke-static {p2, p0, p1, v3}, Landroidx/compose/ui/input/pointer/v;->a(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String;

    .line 60
    move-result-object p0

    .line 61
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 63
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 66
    move-result-object p0

    .line 67
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 70
    throw p1
.end method

.method public static synthetic f(JJLkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/channels/o0;ILjava/lang/Object;)Lkotlinx/coroutines/channels/l0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x2

    .line 3
    if-eqz p7, :cond_0

    .line 5
    move-wide p2, p0

    .line 6
    :cond_0
    and-int/lit8 p7, p6, 0x4

    .line 8
    if-eqz p7, :cond_1

    .line 10
    sget-object p4, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 12
    :cond_1
    and-int/lit8 p6, p6, 0x8

    .line 14
    if-eqz p6, :cond_2

    .line 16
    sget-object p5, Lkotlinx/coroutines/channels/o0;->FIXED_PERIOD:Lkotlinx/coroutines/channels/o0;

    .line 18
    :cond_2
    invoke-static/range {p0 .. p5}, Lkotlinx/coroutines/channels/n0;->e(JJLkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/channels/o0;)Lkotlinx/coroutines/channels/l0;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
