.class Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;
.super Ljava/lang/Thread;
.source "WebRtcAudioRecord.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/webrtc/audio/WebRtcAudioRecord;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "AudioRecordThread"
.end annotation


# instance fields
.field private volatile keepAlive:Z

.field final synthetic this$0:Lorg/webrtc/audio/WebRtcAudioRecord;


# direct methods
.method public constructor <init>(Lorg/webrtc/audio/WebRtcAudioRecord;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 3
    invoke-direct {p0, p2}, Ljava/lang/Thread;-><init>(Ljava/lang/String;)V

    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->keepAlive:Z

    .line 9
    return-void
.end method


# virtual methods
.method public run()V
    .locals 14

    .prologue
    .line 1
    const/16 v0, -0x13

    .line 3
    invoke-static {v0}, Landroid/os/Process;->setThreadPriority(I)V

    .line 6
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioRecord;->m()Lorg/apache/log4j/Logger;

    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    const-string v2, "AudioRecordThread"

    .line 14
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioUtils;->getThreadInfo()Ljava/lang/String;

    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 31
    iget-object v0, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-static {v0, v1}, Lorg/webrtc/audio/WebRtcAudioRecord;->h(Lorg/webrtc/audio/WebRtcAudioRecord;I)V

    .line 37
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 40
    new-instance v0, Landroid/media/AudioTimestamp;

    .line 42
    invoke-direct {v0}, Landroid/media/AudioTimestamp;-><init>()V

    .line 45
    :cond_0
    :goto_0
    iget-boolean v2, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->keepAlive:Z

    .line 47
    if-eqz v2, :cond_10

    .line 49
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioRecord;->n()Z

    .line 52
    move-result v2

    .line 53
    const/4 v3, 0x0

    .line 54
    if-eqz v2, :cond_1

    .line 56
    iget-object v2, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 58
    invoke-static {v2}, Lorg/webrtc/audio/WebRtcAudioRecord;->b(Lorg/webrtc/audio/WebRtcAudioRecord;)Landroid/media/AudioRecord;

    .line 61
    move-result-object v2

    .line 62
    if-eqz v2, :cond_1

    .line 64
    iget-object v2, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 66
    invoke-static {v2}, Lorg/webrtc/audio/WebRtcAudioRecord;->e(Lorg/webrtc/audio/WebRtcAudioRecord;)Ljava/nio/ByteBuffer;

    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v2}, Ljava/nio/Buffer;->capacity()I

    .line 73
    move-result v2

    .line 74
    invoke-static {v2}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 77
    move-result-object v2

    .line 78
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 80
    invoke-static {v4}, Lorg/webrtc/audio/WebRtcAudioRecord;->b(Lorg/webrtc/audio/WebRtcAudioRecord;)Landroid/media/AudioRecord;

    .line 83
    move-result-object v4

    .line 84
    invoke-virtual {v2}, Ljava/nio/Buffer;->capacity()I

    .line 87
    move-result v5

    .line 88
    invoke-virtual {v4, v2, v5}, Landroid/media/AudioRecord;->read(Ljava/nio/ByteBuffer;I)I

    .line 91
    move-result v4

    .line 92
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioRecord;->p()Z

    .line 95
    move-result v5

    .line 96
    if-eqz v5, :cond_2

    .line 98
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 101
    iget-object v5, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 103
    invoke-static {v5}, Lorg/webrtc/audio/WebRtcAudioRecord;->f(Lorg/webrtc/audio/WebRtcAudioRecord;)[B

    .line 106
    move-result-object v5

    .line 107
    invoke-virtual {v2, v5}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 110
    goto :goto_1

    .line 111
    :cond_1
    move v4, v1

    .line 112
    move-object v2, v3

    .line 113
    :cond_2
    :goto_1
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioRecord;->o()Z

    .line 116
    move-result v5

    .line 117
    if-eqz v5, :cond_3

    .line 119
    iget-object v5, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 121
    invoke-static {v5}, Lorg/webrtc/audio/WebRtcAudioRecord;->c(Lorg/webrtc/audio/WebRtcAudioRecord;)Landroid/media/AudioRecord;

    .line 124
    move-result-object v5

    .line 125
    if-eqz v5, :cond_3

    .line 127
    iget-object v3, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 129
    invoke-static {v3}, Lorg/webrtc/audio/WebRtcAudioRecord;->e(Lorg/webrtc/audio/WebRtcAudioRecord;)Ljava/nio/ByteBuffer;

    .line 132
    move-result-object v3

    .line 133
    invoke-virtual {v3}, Ljava/nio/Buffer;->capacity()I

    .line 136
    move-result v3

    .line 137
    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 140
    move-result-object v3

    .line 141
    iget-object v5, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 143
    invoke-static {v5}, Lorg/webrtc/audio/WebRtcAudioRecord;->c(Lorg/webrtc/audio/WebRtcAudioRecord;)Landroid/media/AudioRecord;

    .line 146
    move-result-object v5

    .line 147
    invoke-virtual {v3}, Ljava/nio/Buffer;->capacity()I

    .line 150
    move-result v6

    .line 151
    invoke-virtual {v5, v3, v6}, Landroid/media/AudioRecord;->read(Ljava/nio/ByteBuffer;I)I

    .line 154
    move-result v5

    .line 155
    goto :goto_2

    .line 156
    :cond_3
    move v5, v1

    .line 157
    :goto_2
    const/4 v6, -0x3

    .line 158
    if-eq v4, v6, :cond_8

    .line 160
    if-ne v5, v6, :cond_4

    .line 162
    goto :goto_5

    .line 163
    :cond_4
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioRecord;->n()Z

    .line 166
    move-result v7

    .line 167
    if-eqz v7, :cond_7

    .line 169
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioRecord;->o()Z

    .line 172
    move-result v7

    .line 173
    if-eqz v7, :cond_7

    .line 175
    if-eq v4, v5, :cond_5

    .line 177
    move v7, v6

    .line 178
    goto :goto_3

    .line 179
    :cond_5
    move v7, v4

    .line 180
    :goto_3
    if-ne v7, v6, :cond_6

    .line 182
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioRecord;->m()Lorg/apache/log4j/Logger;

    .line 185
    move-result-object v8

    .line 186
    new-instance v9, Ljava/lang/StringBuilder;

    .line 188
    const-string v10, "AudioRecordThread: keepAlive: "

    .line 190
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 193
    iget-boolean v10, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->keepAlive:Z

    .line 195
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 198
    const-string v10, ", isEnableAudio: "

    .line 200
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioRecord;->l()Z

    .line 206
    move-result v10

    .line 207
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 210
    const-string v10, ", bytesReadMic: "

    .line 212
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 218
    const-string v4, ", bytesReadSystem: "

    .line 220
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    invoke-static {v9, v5, v8}, Lcom/sand/airdroid/y1;->a(Ljava/lang/StringBuilder;ILorg/apache/log4j/Logger;)V

    .line 226
    iget-boolean v4, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->keepAlive:Z

    .line 228
    if-eqz v4, :cond_0

    .line 230
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioRecord;->l()Z

    .line 233
    move-result v4

    .line 234
    if-nez v4, :cond_6

    .line 236
    goto/16 :goto_0

    .line 238
    :cond_6
    :goto_4
    move v11, v7

    .line 239
    goto :goto_6

    .line 240
    :cond_7
    add-int v7, v4, v5

    .line 242
    goto :goto_4

    .line 243
    :cond_8
    :goto_5
    move v11, v6

    .line 244
    :goto_6
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 246
    invoke-static {v4}, Lorg/webrtc/audio/WebRtcAudioRecord;->e(Lorg/webrtc/audio/WebRtcAudioRecord;)Ljava/nio/ByteBuffer;

    .line 249
    move-result-object v4

    .line 250
    invoke-virtual {v4}, Ljava/nio/Buffer;->capacity()I

    .line 253
    move-result v4

    .line 254
    if-ne v11, v4, :cond_f

    .line 256
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioRecord;->n()Z

    .line 259
    move-result v4

    .line 260
    if-eqz v4, :cond_9

    .line 262
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioRecord;->o()Z

    .line 265
    move-result v4

    .line 266
    if-eqz v4, :cond_9

    .line 268
    if-eqz v3, :cond_b

    .line 270
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 272
    invoke-static {v4}, Lorg/webrtc/audio/WebRtcAudioRecord;->e(Lorg/webrtc/audio/WebRtcAudioRecord;)Ljava/nio/ByteBuffer;

    .line 275
    move-result-object v4

    .line 276
    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 279
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 281
    invoke-static {v4}, Lorg/webrtc/audio/WebRtcAudioRecord;->e(Lorg/webrtc/audio/WebRtcAudioRecord;)Ljava/nio/ByteBuffer;

    .line 284
    move-result-object v4

    .line 285
    iget-object v5, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 287
    invoke-static {v5, v2, v3}, Lorg/webrtc/audio/WebRtcAudioRecord;->i(Lorg/webrtc/audio/WebRtcAudioRecord;Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 290
    move-result-object v2

    .line 291
    invoke-virtual {v4, v2}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 294
    goto :goto_7

    .line 295
    :cond_9
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioRecord;->n()Z

    .line 298
    move-result v4

    .line 299
    if-eqz v4, :cond_a

    .line 301
    if-eqz v2, :cond_b

    .line 303
    iget-object v3, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 305
    invoke-static {v3}, Lorg/webrtc/audio/WebRtcAudioRecord;->e(Lorg/webrtc/audio/WebRtcAudioRecord;)Ljava/nio/ByteBuffer;

    .line 308
    move-result-object v3

    .line 309
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 312
    iget-object v3, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 314
    invoke-static {v3}, Lorg/webrtc/audio/WebRtcAudioRecord;->e(Lorg/webrtc/audio/WebRtcAudioRecord;)Ljava/nio/ByteBuffer;

    .line 317
    move-result-object v3

    .line 318
    invoke-virtual {v3, v2}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 321
    goto :goto_7

    .line 322
    :cond_a
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioRecord;->o()Z

    .line 325
    move-result v2

    .line 326
    if-eqz v2, :cond_b

    .line 328
    if-eqz v3, :cond_b

    .line 330
    iget-object v2, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 332
    invoke-static {v2}, Lorg/webrtc/audio/WebRtcAudioRecord;->e(Lorg/webrtc/audio/WebRtcAudioRecord;)Ljava/nio/ByteBuffer;

    .line 335
    move-result-object v2

    .line 336
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 339
    iget-object v2, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 341
    invoke-static {v2}, Lorg/webrtc/audio/WebRtcAudioRecord;->e(Lorg/webrtc/audio/WebRtcAudioRecord;)Ljava/nio/ByteBuffer;

    .line 344
    move-result-object v2

    .line 345
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 348
    :cond_b
    :goto_7
    iget-object v2, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 350
    invoke-static {v2}, Lorg/webrtc/audio/WebRtcAudioRecord;->b(Lorg/webrtc/audio/WebRtcAudioRecord;)Landroid/media/AudioRecord;

    .line 353
    move-result-object v2

    .line 354
    if-eqz v2, :cond_c

    .line 356
    iget-object v2, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 358
    invoke-static {v2}, Lorg/webrtc/audio/WebRtcAudioRecord;->b(Lorg/webrtc/audio/WebRtcAudioRecord;)Landroid/media/AudioRecord;

    .line 361
    move-result-object v2

    .line 362
    goto :goto_8

    .line 363
    :cond_c
    iget-object v2, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 365
    invoke-static {v2}, Lorg/webrtc/audio/WebRtcAudioRecord;->c(Lorg/webrtc/audio/WebRtcAudioRecord;)Landroid/media/AudioRecord;

    .line 368
    move-result-object v2

    .line 369
    :goto_8
    if-eqz v2, :cond_0

    .line 371
    iget-boolean v3, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->keepAlive:Z

    .line 373
    if-eqz v3, :cond_e

    .line 375
    invoke-virtual {v2, v0, v1}, Landroid/media/AudioRecord;->getTimestamp(Landroid/media/AudioTimestamp;I)I

    .line 378
    move-result v3

    .line 379
    if-nez v3, :cond_d

    .line 381
    iget-wide v3, v0, Landroid/media/AudioTimestamp;->nanoTime:J

    .line 383
    :goto_9
    move-wide v12, v3

    .line 384
    goto :goto_a

    .line 385
    :cond_d
    const-wide/16 v3, 0x0

    .line 387
    goto :goto_9

    .line 388
    :goto_a
    iget-object v8, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 390
    invoke-static {v8}, Lorg/webrtc/audio/WebRtcAudioRecord;->g(Lorg/webrtc/audio/WebRtcAudioRecord;)J

    .line 393
    move-result-wide v9

    .line 394
    invoke-static/range {v8 .. v13}, Lorg/webrtc/audio/WebRtcAudioRecord;->j(Lorg/webrtc/audio/WebRtcAudioRecord;JIJ)V

    .line 397
    :cond_e
    iget-object v3, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 399
    invoke-static {v3}, Lorg/webrtc/audio/WebRtcAudioRecord;->d(Lorg/webrtc/audio/WebRtcAudioRecord;)Lorg/webrtc/audio/JavaAudioDeviceModule$SamplesReadyCallback;

    .line 402
    move-result-object v3

    .line 403
    if-eqz v3, :cond_0

    .line 405
    iget-object v3, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 407
    invoke-static {v3}, Lorg/webrtc/audio/WebRtcAudioRecord;->e(Lorg/webrtc/audio/WebRtcAudioRecord;)Ljava/nio/ByteBuffer;

    .line 410
    move-result-object v3

    .line 411
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->array()[B

    .line 414
    move-result-object v3

    .line 415
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 417
    invoke-static {v4}, Lorg/webrtc/audio/WebRtcAudioRecord;->e(Lorg/webrtc/audio/WebRtcAudioRecord;)Ljava/nio/ByteBuffer;

    .line 420
    move-result-object v4

    .line 421
    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 424
    move-result v4

    .line 425
    iget-object v5, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 427
    invoke-static {v5}, Lorg/webrtc/audio/WebRtcAudioRecord;->e(Lorg/webrtc/audio/WebRtcAudioRecord;)Ljava/nio/ByteBuffer;

    .line 430
    move-result-object v5

    .line 431
    invoke-virtual {v5}, Ljava/nio/Buffer;->capacity()I

    .line 434
    move-result v5

    .line 435
    iget-object v6, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 437
    invoke-static {v6}, Lorg/webrtc/audio/WebRtcAudioRecord;->e(Lorg/webrtc/audio/WebRtcAudioRecord;)Ljava/nio/ByteBuffer;

    .line 440
    move-result-object v6

    .line 441
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 444
    move-result v6

    .line 445
    add-int/2addr v6, v5

    .line 446
    invoke-static {v3, v4, v6}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 449
    move-result-object v3

    .line 450
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 452
    invoke-static {v4}, Lorg/webrtc/audio/WebRtcAudioRecord;->d(Lorg/webrtc/audio/WebRtcAudioRecord;)Lorg/webrtc/audio/JavaAudioDeviceModule$SamplesReadyCallback;

    .line 455
    move-result-object v4

    .line 456
    new-instance v5, Lorg/webrtc/audio/JavaAudioDeviceModule$AudioSamples;

    .line 458
    invoke-virtual {v2}, Landroid/media/AudioRecord;->getAudioFormat()I

    .line 461
    move-result v6

    .line 462
    invoke-virtual {v2}, Landroid/media/AudioRecord;->getChannelCount()I

    .line 465
    move-result v7

    .line 466
    invoke-virtual {v2}, Landroid/media/AudioRecord;->getSampleRate()I

    .line 469
    move-result v2

    .line 470
    invoke-direct {v5, v6, v7, v2, v3}, Lorg/webrtc/audio/JavaAudioDeviceModule$AudioSamples;-><init>(III[B)V

    .line 473
    invoke-interface {v4, v5}, Lorg/webrtc/audio/JavaAudioDeviceModule$SamplesReadyCallback;->onWebRtcAudioRecordSamplesReady(Lorg/webrtc/audio/JavaAudioDeviceModule$AudioSamples;)V

    .line 476
    goto/16 :goto_0

    .line 478
    :cond_f
    const-string v2, "AudioRecord.read failed: "

    .line 480
    invoke-static {v2, v11}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 483
    move-result-object v2

    .line 484
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioRecord;->m()Lorg/apache/log4j/Logger;

    .line 487
    move-result-object v3

    .line 488
    invoke-virtual {v3, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 491
    if-ne v11, v6, :cond_0

    .line 493
    iput-boolean v1, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->keepAlive:Z

    .line 495
    iget-object v3, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 497
    invoke-static {v3, v2}, Lorg/webrtc/audio/WebRtcAudioRecord;->k(Lorg/webrtc/audio/WebRtcAudioRecord;Ljava/lang/String;)V

    .line 500
    goto/16 :goto_0

    .line 502
    :cond_10
    :try_start_0
    iget-object v0, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 504
    invoke-static {v0}, Lorg/webrtc/audio/WebRtcAudioRecord;->b(Lorg/webrtc/audio/WebRtcAudioRecord;)Landroid/media/AudioRecord;

    .line 507
    move-result-object v0

    .line 508
    const/4 v1, 0x1

    .line 509
    if-eqz v0, :cond_11

    .line 511
    iget-object v0, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 513
    invoke-static {v0}, Lorg/webrtc/audio/WebRtcAudioRecord;->b(Lorg/webrtc/audio/WebRtcAudioRecord;)Landroid/media/AudioRecord;

    .line 516
    move-result-object v0

    .line 517
    invoke-virtual {v0}, Landroid/media/AudioRecord;->stop()V

    .line 520
    iget-object v0, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 522
    invoke-static {v0, v1}, Lorg/webrtc/audio/WebRtcAudioRecord;->h(Lorg/webrtc/audio/WebRtcAudioRecord;I)V

    .line 525
    goto :goto_b

    .line 526
    :catch_0
    move-exception v0

    .line 527
    goto :goto_c

    .line 528
    :cond_11
    :goto_b
    iget-object v0, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 530
    invoke-static {v0}, Lorg/webrtc/audio/WebRtcAudioRecord;->c(Lorg/webrtc/audio/WebRtcAudioRecord;)Landroid/media/AudioRecord;

    .line 533
    move-result-object v0

    .line 534
    if-eqz v0, :cond_12

    .line 536
    iget-object v0, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 538
    invoke-static {v0}, Lorg/webrtc/audio/WebRtcAudioRecord;->c(Lorg/webrtc/audio/WebRtcAudioRecord;)Landroid/media/AudioRecord;

    .line 541
    move-result-object v0

    .line 542
    invoke-virtual {v0}, Landroid/media/AudioRecord;->stop()V

    .line 545
    iget-object v0, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->this$0:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 547
    invoke-static {v0, v1}, Lorg/webrtc/audio/WebRtcAudioRecord;->h(Lorg/webrtc/audio/WebRtcAudioRecord;I)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 550
    return-void

    .line 551
    :goto_c
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioRecord;->m()Lorg/apache/log4j/Logger;

    .line 554
    move-result-object v1

    .line 555
    new-instance v2, Ljava/lang/StringBuilder;

    .line 557
    const-string v3, "AudioRecord.stop failed: "

    .line 559
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 562
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 565
    move-result-object v0

    .line 566
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 569
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 572
    move-result-object v0

    .line 573
    invoke-virtual {v1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 576
    :cond_12
    return-void
.end method

.method public stopThread()V
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioRecord;->m()Lorg/apache/log4j/Logger;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "stopThread"

    .line 7
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lorg/webrtc/audio/WebRtcAudioRecord$AudioRecordThread;->keepAlive:Z

    .line 13
    return-void
.end method
