.class Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;
.super Ljava/lang/Object;
.source "SingleThreadEventExecutor.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->doStartThread()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 10

    .prologue
    .line 1
    const-string v0, "An event executor terminated with non-empty task queue ("

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 5
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 8
    move-result-object v2

    .line 9
    invoke-static {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$102(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;Ljava/lang/Thread;)Ljava/lang/Thread;

    .line 12
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 14
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 20
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 22
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Ljava/lang/Thread;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V

    .line 29
    :cond_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 31
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->updateLastExecutionTime()V

    .line 34
    const/4 v1, 0x4

    .line 35
    const/4 v2, 0x3

    .line 36
    const/4 v3, 0x0

    .line 37
    const/16 v4, 0x29

    .line 39
    const/4 v5, 0x5

    .line 40
    :try_start_0
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 42
    invoke-virtual {v6}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 45
    :cond_1
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 47
    invoke-static {v6}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)I

    .line 50
    move-result v6

    .line 51
    if-ge v6, v2, :cond_2

    .line 53
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$500()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 56
    move-result-object v7

    .line 57
    iget-object v8, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 59
    invoke-virtual {v7, v8, v6, v2}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 62
    move-result v6

    .line 63
    if-eqz v6, :cond_1

    .line 65
    :cond_2
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 67
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$600(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)J

    .line 70
    move-result-wide v6

    .line 71
    const-wide/16 v8, 0x0

    .line 73
    cmp-long v2, v6, v8

    .line 75
    if-nez v2, :cond_3

    .line 77
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 80
    move-result-object v2

    .line 81
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isErrorEnabled()Z

    .line 84
    move-result v2

    .line 85
    if-eqz v2, :cond_3

    .line 87
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 90
    move-result-object v2

    .line 91
    const-string v6, "Buggy EventExecutor implementation; SingleThreadEventExecutor.confirmShutdown() must be called before run() implementation terminates."

    .line 93
    invoke-interface {v2, v6}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->error(Ljava/lang/String;)V

    .line 96
    :cond_3
    :try_start_1
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 98
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->confirmShutdown()Z

    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_3

    .line 104
    :cond_4
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 106
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)I

    .line 109
    move-result v2

    .line 110
    if-ge v2, v1, :cond_5

    .line 112
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$500()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 115
    move-result-object v6

    .line 116
    iget-object v7, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 118
    invoke-virtual {v6, v7, v2, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 121
    move-result v2

    .line 122
    if-eqz v2, :cond_4

    .line 124
    goto :goto_0

    .line 125
    :catchall_0
    move-exception v1

    .line 126
    goto/16 :goto_1

    .line 128
    :cond_5
    :goto_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 130
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->confirmShutdown()Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 133
    :try_start_2
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 135
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->cleanup()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 138
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->removeAll()V

    .line 141
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$500()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 144
    move-result-object v1

    .line 145
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 147
    invoke-virtual {v1, v2, v5}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->set(Ljava/lang/Object;I)V

    .line 150
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 152
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$700(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Ljava/util/concurrent/CountDownLatch;

    .line 155
    move-result-object v1

    .line 156
    invoke-virtual {v1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 159
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 161
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->drainTasks()I

    .line 164
    move-result v1

    .line 165
    if-lez v1, :cond_6

    .line 167
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 170
    move-result-object v2

    .line 171
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isWarnEnabled()Z

    .line 174
    move-result v2

    .line 175
    if-eqz v2, :cond_6

    .line 177
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 180
    move-result-object v2

    .line 181
    new-instance v5, Ljava/lang/StringBuilder;

    .line 183
    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 186
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 189
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 192
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 195
    move-result-object v0

    .line 196
    invoke-interface {v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;)V

    .line 199
    :cond_6
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 201
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$800(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 204
    move-result-object v0

    .line 205
    invoke-interface {v0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 208
    return-void

    .line 209
    :catchall_1
    move-exception v1

    .line 210
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->removeAll()V

    .line 213
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$500()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 216
    move-result-object v2

    .line 217
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 219
    invoke-virtual {v2, v6, v5}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->set(Ljava/lang/Object;I)V

    .line 222
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 224
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$700(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Ljava/util/concurrent/CountDownLatch;

    .line 227
    move-result-object v2

    .line 228
    invoke-virtual {v2}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 231
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 233
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->drainTasks()I

    .line 236
    move-result v2

    .line 237
    if-lez v2, :cond_7

    .line 239
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 242
    move-result-object v5

    .line 243
    invoke-interface {v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isWarnEnabled()Z

    .line 246
    move-result v5

    .line 247
    if-eqz v5, :cond_7

    .line 249
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 252
    move-result-object v5

    .line 253
    new-instance v6, Ljava/lang/StringBuilder;

    .line 255
    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 258
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 261
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 264
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 267
    move-result-object v0

    .line 268
    invoke-interface {v5, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;)V

    .line 271
    :cond_7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 273
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$800(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 276
    move-result-object v0

    .line 277
    invoke-interface {v0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 280
    throw v1

    .line 281
    :goto_1
    :try_start_3
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 283
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->cleanup()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 286
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->removeAll()V

    .line 289
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$500()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 292
    move-result-object v2

    .line 293
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 295
    invoke-virtual {v2, v6, v5}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->set(Ljava/lang/Object;I)V

    .line 298
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 300
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$700(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Ljava/util/concurrent/CountDownLatch;

    .line 303
    move-result-object v2

    .line 304
    invoke-virtual {v2}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 307
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 309
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->drainTasks()I

    .line 312
    move-result v2

    .line 313
    if-lez v2, :cond_8

    .line 315
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 318
    move-result-object v5

    .line 319
    invoke-interface {v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isWarnEnabled()Z

    .line 322
    move-result v5

    .line 323
    if-eqz v5, :cond_8

    .line 325
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 328
    move-result-object v5

    .line 329
    new-instance v6, Ljava/lang/StringBuilder;

    .line 331
    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 334
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 337
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 340
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 343
    move-result-object v0

    .line 344
    invoke-interface {v5, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;)V

    .line 347
    :cond_8
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 349
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$800(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 352
    move-result-object v0

    .line 353
    invoke-interface {v0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 356
    throw v1

    .line 357
    :catchall_2
    move-exception v1

    .line 358
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->removeAll()V

    .line 361
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$500()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 364
    move-result-object v2

    .line 365
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 367
    invoke-virtual {v2, v6, v5}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->set(Ljava/lang/Object;I)V

    .line 370
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 372
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$700(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Ljava/util/concurrent/CountDownLatch;

    .line 375
    move-result-object v2

    .line 376
    invoke-virtual {v2}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 379
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 381
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->drainTasks()I

    .line 384
    move-result v2

    .line 385
    if-lez v2, :cond_9

    .line 387
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 390
    move-result-object v5

    .line 391
    invoke-interface {v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isWarnEnabled()Z

    .line 394
    move-result v5

    .line 395
    if-eqz v5, :cond_9

    .line 397
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 400
    move-result-object v5

    .line 401
    new-instance v6, Ljava/lang/StringBuilder;

    .line 403
    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 406
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 409
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 412
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 415
    move-result-object v0

    .line 416
    invoke-interface {v5, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;)V

    .line 419
    :cond_9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 421
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$800(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 424
    move-result-object v0

    .line 425
    invoke-interface {v0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 428
    throw v1

    .line 429
    :catchall_3
    move-exception v6

    .line 430
    :try_start_4
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 433
    move-result-object v7

    .line 434
    const-string v8, "Unexpected exception from an event executor: "

    .line 436
    invoke-interface {v7, v8, v6}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_7

    .line 439
    :cond_a
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 441
    invoke-static {v6}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)I

    .line 444
    move-result v6

    .line 445
    if-ge v6, v2, :cond_b

    .line 447
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$500()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 450
    move-result-object v7

    .line 451
    iget-object v8, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 453
    invoke-virtual {v7, v8, v6, v2}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 456
    move-result v6

    .line 457
    if-eqz v6, :cond_a

    .line 459
    :cond_b
    :try_start_5
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 461
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->confirmShutdown()Z

    .line 464
    move-result v2

    .line 465
    if-eqz v2, :cond_b

    .line 467
    :cond_c
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 469
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)I

    .line 472
    move-result v2

    .line 473
    if-ge v2, v1, :cond_d

    .line 475
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$500()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 478
    move-result-object v6

    .line 479
    iget-object v7, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 481
    invoke-virtual {v6, v7, v2, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 484
    move-result v2

    .line 485
    if-eqz v2, :cond_c

    .line 487
    goto :goto_2

    .line 488
    :catchall_4
    move-exception v1

    .line 489
    goto/16 :goto_3

    .line 491
    :cond_d
    :goto_2
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 493
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->confirmShutdown()Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 496
    :try_start_6
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 498
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->cleanup()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 501
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->removeAll()V

    .line 504
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$500()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 507
    move-result-object v1

    .line 508
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 510
    invoke-virtual {v1, v2, v5}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->set(Ljava/lang/Object;I)V

    .line 513
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 515
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$700(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Ljava/util/concurrent/CountDownLatch;

    .line 518
    move-result-object v1

    .line 519
    invoke-virtual {v1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 522
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 524
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->drainTasks()I

    .line 527
    move-result v1

    .line 528
    if-lez v1, :cond_e

    .line 530
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 533
    move-result-object v2

    .line 534
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isWarnEnabled()Z

    .line 537
    move-result v2

    .line 538
    if-eqz v2, :cond_e

    .line 540
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 543
    move-result-object v2

    .line 544
    new-instance v5, Ljava/lang/StringBuilder;

    .line 546
    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 549
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 552
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 555
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 558
    move-result-object v0

    .line 559
    invoke-interface {v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;)V

    .line 562
    :cond_e
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 564
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$800(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 567
    move-result-object v0

    .line 568
    invoke-interface {v0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 571
    return-void

    .line 572
    :catchall_5
    move-exception v1

    .line 573
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->removeAll()V

    .line 576
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$500()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 579
    move-result-object v2

    .line 580
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 582
    invoke-virtual {v2, v6, v5}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->set(Ljava/lang/Object;I)V

    .line 585
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 587
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$700(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Ljava/util/concurrent/CountDownLatch;

    .line 590
    move-result-object v2

    .line 591
    invoke-virtual {v2}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 594
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 596
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->drainTasks()I

    .line 599
    move-result v2

    .line 600
    if-lez v2, :cond_f

    .line 602
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 605
    move-result-object v5

    .line 606
    invoke-interface {v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isWarnEnabled()Z

    .line 609
    move-result v5

    .line 610
    if-eqz v5, :cond_f

    .line 612
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 615
    move-result-object v5

    .line 616
    new-instance v6, Ljava/lang/StringBuilder;

    .line 618
    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 621
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 624
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 627
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 630
    move-result-object v0

    .line 631
    invoke-interface {v5, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;)V

    .line 634
    :cond_f
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 636
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$800(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 639
    move-result-object v0

    .line 640
    invoke-interface {v0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 643
    throw v1

    .line 644
    :goto_3
    :try_start_7
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 646
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->cleanup()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    .line 649
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->removeAll()V

    .line 652
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$500()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 655
    move-result-object v2

    .line 656
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 658
    invoke-virtual {v2, v6, v5}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->set(Ljava/lang/Object;I)V

    .line 661
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 663
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$700(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Ljava/util/concurrent/CountDownLatch;

    .line 666
    move-result-object v2

    .line 667
    invoke-virtual {v2}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 670
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 672
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->drainTasks()I

    .line 675
    move-result v2

    .line 676
    if-lez v2, :cond_10

    .line 678
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 681
    move-result-object v5

    .line 682
    invoke-interface {v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isWarnEnabled()Z

    .line 685
    move-result v5

    .line 686
    if-eqz v5, :cond_10

    .line 688
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 691
    move-result-object v5

    .line 692
    new-instance v6, Ljava/lang/StringBuilder;

    .line 694
    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 697
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 700
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 703
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 706
    move-result-object v0

    .line 707
    invoke-interface {v5, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;)V

    .line 710
    :cond_10
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 712
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$800(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 715
    move-result-object v0

    .line 716
    invoke-interface {v0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 719
    throw v1

    .line 720
    :catchall_6
    move-exception v1

    .line 721
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->removeAll()V

    .line 724
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$500()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 727
    move-result-object v2

    .line 728
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 730
    invoke-virtual {v2, v6, v5}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->set(Ljava/lang/Object;I)V

    .line 733
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 735
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$700(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Ljava/util/concurrent/CountDownLatch;

    .line 738
    move-result-object v2

    .line 739
    invoke-virtual {v2}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 742
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 744
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->drainTasks()I

    .line 747
    move-result v2

    .line 748
    if-lez v2, :cond_11

    .line 750
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 753
    move-result-object v5

    .line 754
    invoke-interface {v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isWarnEnabled()Z

    .line 757
    move-result v5

    .line 758
    if-eqz v5, :cond_11

    .line 760
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 763
    move-result-object v5

    .line 764
    new-instance v6, Ljava/lang/StringBuilder;

    .line 766
    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 769
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 772
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 775
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 778
    move-result-object v0

    .line 779
    invoke-interface {v5, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;)V

    .line 782
    :cond_11
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 784
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$800(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 787
    move-result-object v0

    .line 788
    invoke-interface {v0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 791
    throw v1

    .line 792
    :catchall_7
    move-exception v6

    .line 793
    :cond_12
    iget-object v7, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 795
    invoke-static {v7}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)I

    .line 798
    move-result v7

    .line 799
    if-ge v7, v2, :cond_13

    .line 801
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$500()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 804
    move-result-object v8

    .line 805
    iget-object v9, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 807
    invoke-virtual {v8, v9, v7, v2}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 810
    move-result v7

    .line 811
    if-eqz v7, :cond_12

    .line 813
    :cond_13
    :try_start_8
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 815
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->confirmShutdown()Z

    .line 818
    move-result v2

    .line 819
    if-eqz v2, :cond_13

    .line 821
    :cond_14
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 823
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)I

    .line 826
    move-result v2

    .line 827
    if-ge v2, v1, :cond_15

    .line 829
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$500()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 832
    move-result-object v7

    .line 833
    iget-object v8, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 835
    invoke-virtual {v7, v8, v2, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 838
    move-result v2

    .line 839
    if-eqz v2, :cond_14

    .line 841
    goto :goto_4

    .line 842
    :catchall_8
    move-exception v1

    .line 843
    goto/16 :goto_5

    .line 845
    :cond_15
    :goto_4
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 847
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->confirmShutdown()Z
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_8

    .line 850
    :try_start_9
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 852
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->cleanup()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_9

    .line 855
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->removeAll()V

    .line 858
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$500()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 861
    move-result-object v1

    .line 862
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 864
    invoke-virtual {v1, v2, v5}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->set(Ljava/lang/Object;I)V

    .line 867
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 869
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$700(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Ljava/util/concurrent/CountDownLatch;

    .line 872
    move-result-object v1

    .line 873
    invoke-virtual {v1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 876
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 878
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->drainTasks()I

    .line 881
    move-result v1

    .line 882
    if-lez v1, :cond_16

    .line 884
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 887
    move-result-object v2

    .line 888
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isWarnEnabled()Z

    .line 891
    move-result v2

    .line 892
    if-eqz v2, :cond_16

    .line 894
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 897
    move-result-object v2

    .line 898
    new-instance v5, Ljava/lang/StringBuilder;

    .line 900
    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 903
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 906
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 909
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 912
    move-result-object v0

    .line 913
    invoke-interface {v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;)V

    .line 916
    :cond_16
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 918
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$800(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 921
    move-result-object v0

    .line 922
    invoke-interface {v0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 925
    throw v6

    .line 926
    :catchall_9
    move-exception v1

    .line 927
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->removeAll()V

    .line 930
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$500()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 933
    move-result-object v2

    .line 934
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 936
    invoke-virtual {v2, v6, v5}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->set(Ljava/lang/Object;I)V

    .line 939
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 941
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$700(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Ljava/util/concurrent/CountDownLatch;

    .line 944
    move-result-object v2

    .line 945
    invoke-virtual {v2}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 948
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 950
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->drainTasks()I

    .line 953
    move-result v2

    .line 954
    if-lez v2, :cond_17

    .line 956
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 959
    move-result-object v5

    .line 960
    invoke-interface {v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isWarnEnabled()Z

    .line 963
    move-result v5

    .line 964
    if-eqz v5, :cond_17

    .line 966
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 969
    move-result-object v5

    .line 970
    new-instance v6, Ljava/lang/StringBuilder;

    .line 972
    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 975
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 978
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 981
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 984
    move-result-object v0

    .line 985
    invoke-interface {v5, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;)V

    .line 988
    :cond_17
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 990
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$800(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 993
    move-result-object v0

    .line 994
    invoke-interface {v0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 997
    throw v1

    .line 998
    :goto_5
    :try_start_a
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 1000
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->cleanup()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_a

    .line 1003
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->removeAll()V

    .line 1006
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$500()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 1009
    move-result-object v2

    .line 1010
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 1012
    invoke-virtual {v2, v6, v5}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->set(Ljava/lang/Object;I)V

    .line 1015
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 1017
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$700(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Ljava/util/concurrent/CountDownLatch;

    .line 1020
    move-result-object v2

    .line 1021
    invoke-virtual {v2}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 1024
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 1026
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->drainTasks()I

    .line 1029
    move-result v2

    .line 1030
    if-lez v2, :cond_18

    .line 1032
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 1035
    move-result-object v5

    .line 1036
    invoke-interface {v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isWarnEnabled()Z

    .line 1039
    move-result v5

    .line 1040
    if-eqz v5, :cond_18

    .line 1042
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 1045
    move-result-object v5

    .line 1046
    new-instance v6, Ljava/lang/StringBuilder;

    .line 1048
    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1051
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1054
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 1057
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1060
    move-result-object v0

    .line 1061
    invoke-interface {v5, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;)V

    .line 1064
    :cond_18
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 1066
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$800(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 1069
    move-result-object v0

    .line 1070
    invoke-interface {v0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 1073
    throw v1

    .line 1074
    :catchall_a
    move-exception v1

    .line 1075
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->removeAll()V

    .line 1078
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$500()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 1081
    move-result-object v2

    .line 1082
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 1084
    invoke-virtual {v2, v6, v5}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->set(Ljava/lang/Object;I)V

    .line 1087
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 1089
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$700(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Ljava/util/concurrent/CountDownLatch;

    .line 1092
    move-result-object v2

    .line 1093
    invoke-virtual {v2}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 1096
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 1098
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->drainTasks()I

    .line 1101
    move-result v2

    .line 1102
    if-lez v2, :cond_19

    .line 1104
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 1107
    move-result-object v5

    .line 1108
    invoke-interface {v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isWarnEnabled()Z

    .line 1111
    move-result v5

    .line 1112
    if-eqz v5, :cond_19

    .line 1114
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 1117
    move-result-object v5

    .line 1118
    new-instance v6, Ljava/lang/StringBuilder;

    .line 1120
    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1123
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1126
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 1129
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1132
    move-result-object v0

    .line 1133
    invoke-interface {v5, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;)V

    .line 1136
    :cond_19
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 1138
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$800(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 1141
    move-result-object v0

    .line 1142
    invoke-interface {v0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 1145
    throw v1
.end method
