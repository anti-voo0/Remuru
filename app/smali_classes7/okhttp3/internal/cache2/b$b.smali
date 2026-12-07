.class public final Lokhttp3/internal/cache2/b$b;
.super Ljava/lang/Object;
.source "Relay.kt"

# interfaces
.implements Lokio/c1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokhttp3/internal/cache2/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Relay.kt\nokhttp3/internal/cache2/Relay$RelaySource\n+ 2 Util.kt\nokhttp3/internal/Util\n*L\n1#1,356:1\n563#2:357\n*S KotlinDebug\n*F\n+ 1 Relay.kt\nokhttp3/internal/cache2/Relay$RelaySource\n*L\n267#1:357\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0080\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\u0008\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001a"
    }
    d2 = {
        "Lokhttp3/internal/cache2/b$b;",
        "Lokio/c1;",
        "<init>",
        "(Lokhttp3/internal/cache2/b;)V",
        "Lokio/l;",
        "sink",
        "",
        "byteCount",
        "D4",
        "(Lokio/l;J)J",
        "Lokio/f1;",
        "I",
        "()Lokio/f1;",
        "",
        "close",
        "()V",
        "a",
        "Lokio/f1;",
        "timeout",
        "Lokhttp3/internal/cache2/a;",
        "b",
        "Lokhttp3/internal/cache2/a;",
        "fileOperator",
        "c",
        "J",
        "sourcePos",
        "okhttp"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nRelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Relay.kt\nokhttp3/internal/cache2/Relay$RelaySource\n+ 2 Util.kt\nokhttp3/internal/Util\n*L\n1#1,356:1\n563#2:357\n*S KotlinDebug\n*F\n+ 1 Relay.kt\nokhttp3/internal/cache2/Relay$RelaySource\n*L\n267#1:357\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Lokio/f1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Lokhttp3/internal/cache2/a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:J

.field final synthetic d:Lokhttp3/internal/cache2/b;


# direct methods
.method public constructor <init>(Lokhttp3/internal/cache2/b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lokhttp3/internal/cache2/b$b;->d:Lokhttp3/internal/cache2/b;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v0, Lokio/f1;

    .line 8
    invoke-direct {v0}, Lokio/f1;-><init>()V

    .line 11
    iput-object v0, p0, Lokhttp3/internal/cache2/b$b;->a:Lokio/f1;

    .line 13
    new-instance v0, Lokhttp3/internal/cache2/a;

    .line 15
    invoke-virtual {p1}, Lokhttp3/internal/cache2/b;->f()Ljava/io/RandomAccessFile;

    .line 18
    move-result-object p1

    .line 19
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 22
    invoke-virtual {p1}, Ljava/io/RandomAccessFile;->getChannel()Ljava/nio/channels/FileChannel;

    .line 25
    move-result-object p1

    .line 26
    const-string v1, "file!!.channel"

    .line 28
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    invoke-direct {v0, p1}, Lokhttp3/internal/cache2/a;-><init>(Ljava/nio/channels/FileChannel;)V

    .line 34
    iput-object v0, p0, Lokhttp3/internal/cache2/b$b;->b:Lokhttp3/internal/cache2/a;

    .line 36
    return-void
.end method


# virtual methods
.method public D4(Lokio/l;J)J
    .locals 19
    .param p1    # Lokio/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-wide/from16 v2, p2

    .line 5
    const-string v0, "sink"

    .line 7
    move-object/from16 v5, p1

    .line 9
    invoke-static {v5, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    iget-object v0, v1, Lokhttp3/internal/cache2/b$b;->b:Lokhttp3/internal/cache2/a;

    .line 14
    if-eqz v0, :cond_7

    .line 16
    iget-object v8, v1, Lokhttp3/internal/cache2/b$b;->d:Lokhttp3/internal/cache2/b;

    .line 18
    monitor-enter v8

    .line 19
    :goto_0
    :try_start_0
    invoke-virtual {v8}, Lokhttp3/internal/cache2/b;->j()J

    .line 22
    move-result-wide v6

    .line 23
    iget-wide v9, v1, Lokhttp3/internal/cache2/b$b;->c:J

    .line 25
    cmp-long v0, v9, v6

    .line 27
    const/4 v4, 0x2

    .line 28
    const-wide/16 v6, -0x1

    .line 30
    if-nez v0, :cond_2

    .line 32
    invoke-virtual {v8}, Lokhttp3/internal/cache2/b;->e()Z

    .line 35
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    if-eqz v0, :cond_0

    .line 38
    monitor-exit v8

    .line 39
    return-wide v6

    .line 40
    :cond_0
    :try_start_1
    invoke-virtual {v8}, Lokhttp3/internal/cache2/b;->k()Ljava/lang/Thread;

    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_1

    .line 46
    iget-object v0, v1, Lokhttp3/internal/cache2/b$b;->a:Lokio/f1;

    .line 48
    invoke-virtual {v0, v8}, Lokio/f1;->m(Ljava/lang/Object;)V

    .line 51
    goto :goto_0

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    goto/16 :goto_5

    .line 55
    :cond_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v8, v0}, Lokhttp3/internal/cache2/b;->t(Ljava/lang/Thread;)V

    .line 62
    const/4 v0, 0x1

    .line 63
    goto :goto_1

    .line 64
    :cond_2
    invoke-virtual {v8}, Lokhttp3/internal/cache2/b;->j()J

    .line 67
    move-result-wide v9

    .line 68
    invoke-virtual {v8}, Lokhttp3/internal/cache2/b;->c()Lokio/l;

    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0}, Lokio/l;->size()J

    .line 75
    move-result-wide v11

    .line 76
    sub-long/2addr v9, v11

    .line 77
    iget-wide v11, v1, Lokhttp3/internal/cache2/b$b;->c:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    cmp-long v0, v11, v9

    .line 81
    if-gez v0, :cond_6

    .line 83
    move v0, v4

    .line 84
    :goto_1
    monitor-exit v8

    .line 85
    const-wide/16 v8, 0x20

    .line 87
    if-ne v0, v4, :cond_3

    .line 89
    iget-object v0, v1, Lokhttp3/internal/cache2/b$b;->d:Lokhttp3/internal/cache2/b;

    .line 91
    invoke-virtual {v0}, Lokhttp3/internal/cache2/b;->j()J

    .line 94
    move-result-wide v6

    .line 95
    iget-wide v10, v1, Lokhttp3/internal/cache2/b$b;->c:J

    .line 97
    sub-long/2addr v6, v10

    .line 98
    invoke-static {v2, v3, v6, v7}, Ljava/lang/Math;->min(JJ)J

    .line 101
    move-result-wide v6

    .line 102
    iget-object v2, v1, Lokhttp3/internal/cache2/b$b;->b:Lokhttp3/internal/cache2/a;

    .line 104
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 107
    iget-wide v3, v1, Lokhttp3/internal/cache2/b$b;->c:J

    .line 109
    add-long/2addr v3, v8

    .line 110
    invoke-virtual/range {v2 .. v7}, Lokhttp3/internal/cache2/a;->a(JLokio/l;J)V

    .line 113
    iget-wide v2, v1, Lokhttp3/internal/cache2/b$b;->c:J

    .line 115
    add-long/2addr v2, v6

    .line 116
    iput-wide v2, v1, Lokhttp3/internal/cache2/b$b;->c:J

    .line 118
    return-wide v6

    .line 119
    :cond_3
    const/4 v10, 0x0

    .line 120
    :try_start_2
    iget-object v0, v1, Lokhttp3/internal/cache2/b$b;->d:Lokhttp3/internal/cache2/b;

    .line 122
    invoke-virtual {v0}, Lokhttp3/internal/cache2/b;->h()Lokio/c1;

    .line 125
    move-result-object v0

    .line 126
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 129
    iget-object v4, v1, Lokhttp3/internal/cache2/b$b;->d:Lokhttp3/internal/cache2/b;

    .line 131
    invoke-virtual {v4}, Lokhttp3/internal/cache2/b;->i()Lokio/l;

    .line 134
    move-result-object v4

    .line 135
    iget-object v5, v1, Lokhttp3/internal/cache2/b$b;->d:Lokhttp3/internal/cache2/b;

    .line 137
    invoke-virtual {v5}, Lokhttp3/internal/cache2/b;->d()J

    .line 140
    move-result-wide v11

    .line 141
    invoke-interface {v0, v4, v11, v12}, Lokio/c1;->D4(Lokio/l;J)J

    .line 144
    move-result-wide v11

    .line 145
    cmp-long v0, v11, v6

    .line 147
    if-nez v0, :cond_4

    .line 149
    iget-object v0, v1, Lokhttp3/internal/cache2/b$b;->d:Lokhttp3/internal/cache2/b;

    .line 151
    invoke-virtual {v0}, Lokhttp3/internal/cache2/b;->j()J

    .line 154
    move-result-wide v2

    .line 155
    invoke-virtual {v0, v2, v3}, Lokhttp3/internal/cache2/b;->b(J)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 158
    iget-object v2, v1, Lokhttp3/internal/cache2/b$b;->d:Lokhttp3/internal/cache2/b;

    .line 160
    monitor-enter v2

    .line 161
    :try_start_3
    invoke-virtual {v2, v10}, Lokhttp3/internal/cache2/b;->t(Ljava/lang/Thread;)V

    .line 164
    invoke-virtual {v2}, Ljava/lang/Object;->notifyAll()V

    .line 167
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 169
    monitor-exit v2

    .line 170
    return-wide v6

    .line 171
    :catchall_1
    move-exception v0

    .line 172
    monitor-exit v2

    .line 173
    throw v0

    .line 174
    :catchall_2
    move-exception v0

    .line 175
    goto/16 :goto_4

    .line 177
    :cond_4
    :try_start_4
    invoke-static {v11, v12, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 180
    move-result-wide v6

    .line 181
    iget-object v0, v1, Lokhttp3/internal/cache2/b$b;->d:Lokhttp3/internal/cache2/b;

    .line 183
    invoke-virtual {v0}, Lokhttp3/internal/cache2/b;->i()Lokio/l;

    .line 186
    move-result-object v2

    .line 187
    const-wide/16 v4, 0x0

    .line 189
    move-object/from16 v3, p1

    .line 191
    invoke-virtual/range {v2 .. v7}, Lokio/l;->o(Lokio/l;JJ)Lokio/l;

    .line 194
    iget-wide v2, v1, Lokhttp3/internal/cache2/b$b;->c:J

    .line 196
    add-long/2addr v2, v6

    .line 197
    iput-wide v2, v1, Lokhttp3/internal/cache2/b$b;->c:J

    .line 199
    iget-object v13, v1, Lokhttp3/internal/cache2/b$b;->b:Lokhttp3/internal/cache2/a;

    .line 201
    invoke-static {v13}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 204
    iget-object v0, v1, Lokhttp3/internal/cache2/b$b;->d:Lokhttp3/internal/cache2/b;

    .line 206
    invoke-virtual {v0}, Lokhttp3/internal/cache2/b;->j()J

    .line 209
    move-result-wide v2

    .line 210
    add-long v14, v2, v8

    .line 212
    iget-object v0, v1, Lokhttp3/internal/cache2/b$b;->d:Lokhttp3/internal/cache2/b;

    .line 214
    invoke-virtual {v0}, Lokhttp3/internal/cache2/b;->i()Lokio/l;

    .line 217
    move-result-object v0

    .line 218
    invoke-virtual {v0}, Lokio/l;->f()Lokio/l;

    .line 221
    move-result-object v16

    .line 222
    move-wide/from16 v17, v11

    .line 224
    invoke-virtual/range {v13 .. v18}, Lokhttp3/internal/cache2/a;->b(JLokio/l;J)V

    .line 227
    move-wide/from16 v2, v17

    .line 229
    iget-object v4, v1, Lokhttp3/internal/cache2/b$b;->d:Lokhttp3/internal/cache2/b;

    .line 231
    monitor-enter v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 232
    :try_start_5
    invoke-virtual {v4}, Lokhttp3/internal/cache2/b;->c()Lokio/l;

    .line 235
    move-result-object v0

    .line 236
    invoke-virtual {v4}, Lokhttp3/internal/cache2/b;->i()Lokio/l;

    .line 239
    move-result-object v5

    .line 240
    invoke-virtual {v0, v5, v2, v3}, Lokio/l;->m3(Lokio/l;J)V

    .line 243
    invoke-virtual {v4}, Lokhttp3/internal/cache2/b;->c()Lokio/l;

    .line 246
    move-result-object v0

    .line 247
    invoke-virtual {v0}, Lokio/l;->size()J

    .line 250
    move-result-wide v8

    .line 251
    invoke-virtual {v4}, Lokhttp3/internal/cache2/b;->d()J

    .line 254
    move-result-wide v11

    .line 255
    cmp-long v0, v8, v11

    .line 257
    if-lez v0, :cond_5

    .line 259
    invoke-virtual {v4}, Lokhttp3/internal/cache2/b;->c()Lokio/l;

    .line 262
    move-result-object v0

    .line 263
    invoke-virtual {v4}, Lokhttp3/internal/cache2/b;->c()Lokio/l;

    .line 266
    move-result-object v5

    .line 267
    invoke-virtual {v5}, Lokio/l;->size()J

    .line 270
    move-result-wide v8

    .line 271
    invoke-virtual {v4}, Lokhttp3/internal/cache2/b;->d()J

    .line 274
    move-result-wide v11

    .line 275
    sub-long/2addr v8, v11

    .line 276
    invoke-virtual {v0, v8, v9}, Lokio/l;->skip(J)V

    .line 279
    goto :goto_2

    .line 280
    :catchall_3
    move-exception v0

    .line 281
    goto :goto_3

    .line 282
    :cond_5
    :goto_2
    invoke-virtual {v4}, Lokhttp3/internal/cache2/b;->j()J

    .line 285
    move-result-wide v8

    .line 286
    add-long/2addr v8, v2

    .line 287
    invoke-virtual {v4, v8, v9}, Lokhttp3/internal/cache2/b;->s(J)V

    .line 290
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 292
    :try_start_6
    monitor-exit v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 293
    iget-object v2, v1, Lokhttp3/internal/cache2/b$b;->d:Lokhttp3/internal/cache2/b;

    .line 295
    monitor-enter v2

    .line 296
    :try_start_7
    invoke-virtual {v2, v10}, Lokhttp3/internal/cache2/b;->t(Ljava/lang/Thread;)V

    .line 299
    invoke-virtual {v2}, Ljava/lang/Object;->notifyAll()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 302
    monitor-exit v2

    .line 303
    return-wide v6

    .line 304
    :catchall_4
    move-exception v0

    .line 305
    monitor-exit v2

    .line 306
    throw v0

    .line 307
    :goto_3
    :try_start_8
    monitor-exit v4

    .line 308
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 309
    :goto_4
    iget-object v2, v1, Lokhttp3/internal/cache2/b$b;->d:Lokhttp3/internal/cache2/b;

    .line 311
    monitor-enter v2

    .line 312
    :try_start_9
    invoke-virtual {v2, v10}, Lokhttp3/internal/cache2/b;->t(Ljava/lang/Thread;)V

    .line 315
    invoke-virtual {v2}, Ljava/lang/Object;->notifyAll()V

    .line 318
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 320
    monitor-exit v2

    .line 321
    throw v0

    .line 322
    :catchall_5
    move-exception v0

    .line 323
    monitor-exit v2

    .line 324
    throw v0

    .line 325
    :cond_6
    :try_start_a
    invoke-virtual {v8}, Lokhttp3/internal/cache2/b;->j()J

    .line 328
    move-result-wide v4

    .line 329
    iget-wide v6, v1, Lokhttp3/internal/cache2/b$b;->c:J

    .line 331
    sub-long/2addr v4, v6

    .line 332
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->min(JJ)J

    .line 335
    move-result-wide v6

    .line 336
    invoke-virtual {v8}, Lokhttp3/internal/cache2/b;->c()Lokio/l;

    .line 339
    move-result-object v2

    .line 340
    iget-wide v3, v1, Lokhttp3/internal/cache2/b$b;->c:J

    .line 342
    sub-long v4, v3, v9

    .line 344
    move-object/from16 v3, p1

    .line 346
    invoke-virtual/range {v2 .. v7}, Lokio/l;->o(Lokio/l;JJ)Lokio/l;

    .line 349
    iget-wide v2, v1, Lokhttp3/internal/cache2/b$b;->c:J

    .line 351
    add-long/2addr v2, v6

    .line 352
    iput-wide v2, v1, Lokhttp3/internal/cache2/b$b;->c:J
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 354
    monitor-exit v8

    .line 355
    return-wide v6

    .line 356
    :goto_5
    monitor-exit v8

    .line 357
    throw v0

    .line 358
    :cond_7
    const-string v0, "Check failed."

    .line 360
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 362
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 365
    throw v2
.end method

.method public I()Lokio/f1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/cache2/b$b;->a:Lokio/f1;

    .line 3
    return-object v0
.end method

.method public close()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/cache2/b$b;->b:Lokhttp3/internal/cache2/a;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_1

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lokhttp3/internal/cache2/b$b;->b:Lokhttp3/internal/cache2/a;

    .line 9
    iget-object v1, p0, Lokhttp3/internal/cache2/b$b;->d:Lokhttp3/internal/cache2/b;

    .line 11
    monitor-enter v1

    .line 12
    :try_start_0
    invoke-virtual {v1}, Lokhttp3/internal/cache2/b;->g()I

    .line 15
    move-result v2

    .line 16
    add-int/lit8 v2, v2, -0x1

    .line 18
    invoke-virtual {v1, v2}, Lokhttp3/internal/cache2/b;->q(I)V

    .line 21
    invoke-virtual {v1}, Lokhttp3/internal/cache2/b;->g()I

    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_1

    .line 27
    invoke-virtual {v1}, Lokhttp3/internal/cache2/b;->f()Ljava/io/RandomAccessFile;

    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v0}, Lokhttp3/internal/cache2/b;->p(Ljava/io/RandomAccessFile;)V

    .line 34
    move-object v0, v2

    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    goto :goto_2

    .line 38
    :cond_1
    :goto_0
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    monitor-exit v1

    .line 41
    if-eqz v0, :cond_2

    .line 43
    invoke-static {v0}, Lgc/f;->o(Ljava/io/Closeable;)V

    .line 46
    :cond_2
    :goto_1
    return-void

    .line 47
    :goto_2
    monitor-exit v1

    .line 48
    throw v0
.end method
