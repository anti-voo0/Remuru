.class Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;
.super Ljava/lang/Thread;
.source "WebRtcAudioTrack.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/webrtc/audio/WebRtcAudioTrack;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "AudioTrackThread"
.end annotation


# instance fields
.field private final audioBuffer:Ljava/nio/ByteBuffer;

.field private final audioTrack:Landroid/media/AudioTrack;

.field private final bufferManager:Lorg/webrtc/audio/LowLatencyAudioBufferManager;

.field private volatile deliverStopCallbackOnExit:Z

.field private volatile keepAlive:Z

.field private final muteBuffer:[B

.field private final nativeAudioTrack:J

.field private final playoutState:Ljava/util/concurrent/atomic/AtomicInteger;

.field private final samplesReadyCallback:Lorg/webrtc/audio/JavaAudioDeviceModule$SamplesReadyCallback;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final stopCompleted:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private volatile stopCompletionRequested:Z

.field final synthetic this$0:Lorg/webrtc/audio/WebRtcAudioTrack;

.field private final workerStopped:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(Lorg/webrtc/audio/WebRtcAudioTrack;Ljava/lang/String;Landroid/media/AudioTrack;Ljava/nio/ByteBuffer;[BJLorg/webrtc/audio/JavaAudioDeviceModule$SamplesReadyCallback;)V
    .locals 0
    .param p6    # J
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->this$0:Lorg/webrtc/audio/WebRtcAudioTrack;

    .line 2
    invoke-direct {p0, p2}, Ljava/lang/Thread;-><init>(Ljava/lang/String;)V

    const/4 p1, 0x1

    .line 3
    iput-boolean p1, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->keepAlive:Z

    .line 4
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->stopCompleted:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->workerStopped:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 6
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    iput-object p1, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->playoutState:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    iput-object p3, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioTrack:Landroid/media/AudioTrack;

    .line 8
    iput-object p4, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioBuffer:Ljava/nio/ByteBuffer;

    .line 9
    iput-object p5, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->muteBuffer:[B

    .line 10
    iput-wide p6, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->nativeAudioTrack:J

    .line 11
    iput-object p8, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->samplesReadyCallback:Lorg/webrtc/audio/JavaAudioDeviceModule$SamplesReadyCallback;

    .line 12
    new-instance p1, Lorg/webrtc/audio/LowLatencyAudioBufferManager;

    invoke-direct {p1}, Lorg/webrtc/audio/LowLatencyAudioBufferManager;-><init>()V

    iput-object p1, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->bufferManager:Lorg/webrtc/audio/LowLatencyAudioBufferManager;

    return-void
.end method

.method static bridge synthetic a(Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;)Landroid/media/AudioTrack;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioTrack:Landroid/media/AudioTrack;

    .line 3
    return-object p0
.end method

.method private completeStop()V
    .locals 5

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->stopCompleted:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    goto/16 :goto_6

    .line 17
    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    const/4 v0, 0x0

    .line 19
    :try_start_1
    iget-boolean v1, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->deliverStopCallbackOnExit:Z

    .line 21
    if-eqz v1, :cond_1

    .line 23
    iget-object v1, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->this$0:Lorg/webrtc/audio/WebRtcAudioTrack;

    .line 25
    invoke-static {v1, v2}, Lorg/webrtc/audio/WebRtcAudioTrack;->g(Lorg/webrtc/audio/WebRtcAudioTrack;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 28
    goto :goto_0

    .line 29
    :catchall_1
    move-exception v1

    .line 30
    goto :goto_3

    .line 31
    :cond_1
    :goto_0
    iget-object v1, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->this$0:Lorg/webrtc/audio/WebRtcAudioTrack;

    .line 33
    invoke-static {v1}, Lorg/webrtc/audio/WebRtcAudioTrack;->c(Lorg/webrtc/audio/WebRtcAudioTrack;)Ljava/lang/Object;

    .line 36
    move-result-object v1

    .line 37
    monitor-enter v1

    .line 38
    :try_start_2
    iget-object v2, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioTrack:Landroid/media/AudioTrack;

    .line 40
    invoke-virtual {v2}, Landroid/media/AudioTrack;->release()V

    .line 43
    iget-object v2, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->this$0:Lorg/webrtc/audio/WebRtcAudioTrack;

    .line 45
    invoke-static {v2}, Lorg/webrtc/audio/WebRtcAudioTrack;->a(Lorg/webrtc/audio/WebRtcAudioTrack;)Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;

    .line 48
    move-result-object v2

    .line 49
    if-ne v2, p0, :cond_2

    .line 51
    iget-object v2, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->this$0:Lorg/webrtc/audio/WebRtcAudioTrack;

    .line 53
    invoke-static {v2}, Lorg/webrtc/audio/WebRtcAudioTrack;->b(Lorg/webrtc/audio/WebRtcAudioTrack;)Landroid/media/AudioTrack;

    .line 56
    move-result-object v2

    .line 57
    iget-object v3, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioTrack:Landroid/media/AudioTrack;

    .line 59
    if-ne v2, v3, :cond_2

    .line 61
    iget-object v2, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->this$0:Lorg/webrtc/audio/WebRtcAudioTrack;

    .line 63
    invoke-static {v2, v0}, Lorg/webrtc/audio/WebRtcAudioTrack;->e(Lorg/webrtc/audio/WebRtcAudioTrack;Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;)V

    .line 66
    iget-object v2, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->this$0:Lorg/webrtc/audio/WebRtcAudioTrack;

    .line 68
    invoke-static {v2, v0}, Lorg/webrtc/audio/WebRtcAudioTrack;->f(Lorg/webrtc/audio/WebRtcAudioTrack;Landroid/media/AudioTrack;)V

    .line 71
    goto :goto_1

    .line 72
    :catchall_2
    move-exception v0

    .line 73
    goto :goto_2

    .line 74
    :cond_2
    :goto_1
    monitor-exit v1

    .line 75
    return-void

    .line 76
    :goto_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 77
    throw v0

    .line 78
    :goto_3
    iget-object v2, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->this$0:Lorg/webrtc/audio/WebRtcAudioTrack;

    .line 80
    invoke-static {v2}, Lorg/webrtc/audio/WebRtcAudioTrack;->c(Lorg/webrtc/audio/WebRtcAudioTrack;)Ljava/lang/Object;

    .line 83
    move-result-object v2

    .line 84
    monitor-enter v2

    .line 85
    :try_start_3
    iget-object v3, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioTrack:Landroid/media/AudioTrack;

    .line 87
    invoke-virtual {v3}, Landroid/media/AudioTrack;->release()V

    .line 90
    iget-object v3, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->this$0:Lorg/webrtc/audio/WebRtcAudioTrack;

    .line 92
    invoke-static {v3}, Lorg/webrtc/audio/WebRtcAudioTrack;->a(Lorg/webrtc/audio/WebRtcAudioTrack;)Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;

    .line 95
    move-result-object v3

    .line 96
    if-ne v3, p0, :cond_3

    .line 98
    iget-object v3, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->this$0:Lorg/webrtc/audio/WebRtcAudioTrack;

    .line 100
    invoke-static {v3}, Lorg/webrtc/audio/WebRtcAudioTrack;->b(Lorg/webrtc/audio/WebRtcAudioTrack;)Landroid/media/AudioTrack;

    .line 103
    move-result-object v3

    .line 104
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioTrack:Landroid/media/AudioTrack;

    .line 106
    if-ne v3, v4, :cond_3

    .line 108
    iget-object v3, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->this$0:Lorg/webrtc/audio/WebRtcAudioTrack;

    .line 110
    invoke-static {v3, v0}, Lorg/webrtc/audio/WebRtcAudioTrack;->e(Lorg/webrtc/audio/WebRtcAudioTrack;Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;)V

    .line 113
    iget-object v3, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->this$0:Lorg/webrtc/audio/WebRtcAudioTrack;

    .line 115
    invoke-static {v3, v0}, Lorg/webrtc/audio/WebRtcAudioTrack;->f(Lorg/webrtc/audio/WebRtcAudioTrack;Landroid/media/AudioTrack;)V

    .line 118
    goto :goto_4

    .line 119
    :catchall_3
    move-exception v0

    .line 120
    goto :goto_5

    .line 121
    :cond_3
    :goto_4
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 122
    throw v1

    .line 123
    :goto_5
    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 124
    throw v0

    .line 125
    :goto_6
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 126
    throw v0
.end method

.method private writeBytes(Landroid/media/AudioTrack;Ljava/nio/ByteBuffer;I)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, p2, p3, v0}, Landroid/media/AudioTrack;->write(Ljava/nio/ByteBuffer;II)I

    .line 5
    move-result p1

    .line 6
    return p1
.end method


# virtual methods
.method public completeStopWhenWorkerStops(Z)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_0

    .line 4
    iput-boolean v0, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->deliverStopCallbackOnExit:Z

    .line 6
    :cond_0
    iput-boolean v0, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->stopCompletionRequested:Z

    .line 8
    iget-object p1, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->workerStopped:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 10
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_1

    .line 16
    invoke-direct {p0}, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->completeStop()V

    .line 19
    :cond_1
    return-void
.end method

.method public isStopCompleted()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->stopCompleted:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public run()V
    .locals 11

    .prologue
    .line 1
    const-string v0, "AudioTrackThread"

    .line 3
    const/16 v1, -0x13

    .line 5
    const/4 v2, 0x1

    .line 6
    :try_start_0
    invoke-static {v1}, Landroid/os/Process;->setThreadPriority(I)V

    .line 9
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioTrack;->i()Lorg/apache/log4j/Logger;

    .line 12
    move-result-object v1

    .line 13
    new-instance v3, Ljava/lang/StringBuilder;

    .line 15
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioUtils;->getThreadInfo()Ljava/lang/String;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 32
    iget-object v0, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->this$0:Lorg/webrtc/audio/WebRtcAudioTrack;

    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-static {v0, v1}, Lorg/webrtc/audio/WebRtcAudioTrack;->g(Lorg/webrtc/audio/WebRtcAudioTrack;I)V

    .line 38
    iget-boolean v0, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->keepAlive:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    if-nez v0, :cond_0

    .line 42
    iget-object v0, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->workerStopped:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 44
    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 47
    iget-boolean v0, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->stopCompletionRequested:Z

    .line 49
    if-eqz v0, :cond_d

    .line 51
    invoke-direct {p0}, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->completeStop()V

    .line 54
    return-void

    .line 55
    :cond_0
    :try_start_1
    iget-object v0, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioTrack:Landroid/media/AudioTrack;

    .line 57
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getPlayState()I

    .line 60
    move-result v0

    .line 61
    const/4 v3, 0x3

    .line 62
    if-ne v0, v3, :cond_1

    .line 64
    move v0, v2

    .line 65
    goto :goto_0

    .line 66
    :cond_1
    move v0, v1

    .line 67
    :goto_0
    invoke-static {v0}, Lorg/webrtc/audio/WebRtcAudioTrack;->k(Z)V

    .line 70
    iget-object v0, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioBuffer:Ljava/nio/ByteBuffer;

    .line 72
    invoke-virtual {v0}, Ljava/nio/Buffer;->capacity()I

    .line 75
    move-result v0

    .line 76
    :cond_2
    :goto_1
    iget-boolean v4, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->keepAlive:Z

    .line 78
    if-eqz v4, :cond_c

    .line 80
    iget-wide v4, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->nativeAudioTrack:J

    .line 82
    invoke-static {v4, v5, v0}, Lorg/webrtc/audio/WebRtcAudioTrack;->l(JI)V

    .line 85
    iget-boolean v4, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->keepAlive:Z

    .line 87
    if-nez v4, :cond_3

    .line 89
    goto/16 :goto_6

    .line 91
    :cond_3
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioBuffer:Ljava/nio/ByteBuffer;

    .line 93
    invoke-virtual {v4}, Ljava/nio/Buffer;->remaining()I

    .line 96
    move-result v4

    .line 97
    if-gt v0, v4, :cond_4

    .line 99
    move v4, v2

    .line 100
    goto :goto_2

    .line 101
    :cond_4
    move v4, v1

    .line 102
    :goto_2
    invoke-static {v4}, Lorg/webrtc/audio/WebRtcAudioTrack;->k(Z)V

    .line 105
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioTrack;->j()Z

    .line 108
    move-result v4

    .line 109
    if-eqz v4, :cond_5

    .line 111
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioBuffer:Ljava/nio/ByteBuffer;

    .line 113
    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 116
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioBuffer:Ljava/nio/ByteBuffer;

    .line 118
    iget-object v5, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->muteBuffer:[B

    .line 120
    invoke-virtual {v4, v5}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 123
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioBuffer:Ljava/nio/ByteBuffer;

    .line 125
    invoke-virtual {v4, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 128
    goto :goto_3

    .line 129
    :catchall_0
    move-exception v0

    .line 130
    goto/16 :goto_7

    .line 132
    :cond_5
    :goto_3
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->playoutState:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 134
    invoke-virtual {v4, v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 137
    move-result v4

    .line 138
    if-nez v4, :cond_6

    .line 140
    goto/16 :goto_6

    .line 142
    :cond_6
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioTrack:Landroid/media/AudioTrack;

    .line 144
    iget-object v5, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioBuffer:Ljava/nio/ByteBuffer;

    .line 146
    invoke-direct {p0, v4, v5, v0}, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->writeBytes(Landroid/media/AudioTrack;Ljava/nio/ByteBuffer;I)I

    .line 149
    move-result v4

    .line 150
    if-eq v4, v0, :cond_7

    .line 152
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioTrack;->i()Lorg/apache/log4j/Logger;

    .line 155
    move-result-object v5

    .line 156
    new-instance v6, Ljava/lang/StringBuilder;

    .line 158
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 161
    const-string v7, "AudioTrack.write played invalid number of bytes: "

    .line 163
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 169
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 172
    move-result-object v6

    .line 173
    invoke-virtual {v5, v6}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 176
    if-gez v4, :cond_7

    .line 178
    iput-boolean v1, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->keepAlive:Z

    .line 180
    iget-object v5, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->playoutState:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 182
    invoke-virtual {v5, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 185
    iget-object v5, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->this$0:Lorg/webrtc/audio/WebRtcAudioTrack;

    .line 187
    new-instance v6, Ljava/lang/StringBuilder;

    .line 189
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 192
    const-string v7, "AudioTrack.write failed: "

    .line 194
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 200
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 203
    move-result-object v4

    .line 204
    invoke-static {v5, v4}, Lorg/webrtc/audio/WebRtcAudioTrack;->h(Lorg/webrtc/audio/WebRtcAudioTrack;Ljava/lang/String;)V

    .line 207
    :cond_7
    iget-boolean v4, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->keepAlive:Z

    .line 209
    if-eqz v4, :cond_c

    .line 211
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->playoutState:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 213
    const/4 v5, 0x2

    .line 214
    invoke-virtual {v4, v2, v5}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 217
    move-result v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 218
    if-nez v4, :cond_8

    .line 220
    goto :goto_6

    .line 221
    :cond_8
    :try_start_2
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->this$0:Lorg/webrtc/audio/WebRtcAudioTrack;

    .line 223
    invoke-static {v4}, Lorg/webrtc/audio/WebRtcAudioTrack;->d(Lorg/webrtc/audio/WebRtcAudioTrack;)Z

    .line 226
    move-result v4

    .line 227
    if-eqz v4, :cond_9

    .line 229
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->bufferManager:Lorg/webrtc/audio/LowLatencyAudioBufferManager;

    .line 231
    iget-object v6, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioTrack:Landroid/media/AudioTrack;

    .line 233
    invoke-virtual {v4, v6}, Lorg/webrtc/audio/LowLatencyAudioBufferManager;->maybeAdjustBufferSize(Landroid/media/AudioTrack;)V

    .line 236
    goto :goto_4

    .line 237
    :catchall_1
    move-exception v0

    .line 238
    goto :goto_5

    .line 239
    :cond_9
    :goto_4
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->samplesReadyCallback:Lorg/webrtc/audio/JavaAudioDeviceModule$SamplesReadyCallback;

    .line 241
    if-eqz v4, :cond_a

    .line 243
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioBuffer:Ljava/nio/ByteBuffer;

    .line 245
    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->array()[B

    .line 248
    move-result-object v4

    .line 249
    iget-object v6, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioBuffer:Ljava/nio/ByteBuffer;

    .line 251
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 254
    move-result v6

    .line 255
    iget-object v7, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioBuffer:Ljava/nio/ByteBuffer;

    .line 257
    invoke-virtual {v7}, Ljava/nio/Buffer;->capacity()I

    .line 260
    move-result v7

    .line 261
    iget-object v8, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioBuffer:Ljava/nio/ByteBuffer;

    .line 263
    invoke-virtual {v8}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 266
    move-result v8

    .line 267
    add-int/2addr v7, v8

    .line 268
    invoke-static {v4, v6, v7}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 271
    move-result-object v4

    .line 272
    iget-object v6, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->samplesReadyCallback:Lorg/webrtc/audio/JavaAudioDeviceModule$SamplesReadyCallback;

    .line 274
    new-instance v7, Lorg/webrtc/audio/JavaAudioDeviceModule$AudioSamples;

    .line 276
    iget-object v8, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioTrack:Landroid/media/AudioTrack;

    .line 278
    invoke-virtual {v8}, Landroid/media/AudioTrack;->getAudioFormat()I

    .line 281
    move-result v8

    .line 282
    iget-object v9, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioTrack:Landroid/media/AudioTrack;

    .line 284
    invoke-virtual {v9}, Landroid/media/AudioTrack;->getChannelCount()I

    .line 287
    move-result v9

    .line 288
    iget-object v10, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioTrack:Landroid/media/AudioTrack;

    .line 290
    invoke-virtual {v10}, Landroid/media/AudioTrack;->getSampleRate()I

    .line 293
    move-result v10

    .line 294
    invoke-direct {v7, v8, v9, v10, v4}, Lorg/webrtc/audio/JavaAudioDeviceModule$AudioSamples;-><init>(III[B)V

    .line 297
    invoke-interface {v6, v7}, Lorg/webrtc/audio/JavaAudioDeviceModule$SamplesReadyCallback;->onWebRtcAudioRecordSamplesReady(Lorg/webrtc/audio/JavaAudioDeviceModule$AudioSamples;)V

    .line 300
    :cond_a
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->audioBuffer:Ljava/nio/ByteBuffer;

    .line 302
    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 305
    :try_start_3
    iget-object v4, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->playoutState:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 307
    invoke-virtual {v4, v5, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 310
    move-result v4

    .line 311
    if-nez v4, :cond_2

    .line 313
    iput-boolean v1, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->keepAlive:Z

    .line 315
    goto/16 :goto_1

    .line 317
    :goto_5
    iget-object v3, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->playoutState:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 319
    invoke-virtual {v3, v5, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 322
    move-result v3

    .line 323
    if-nez v3, :cond_b

    .line 325
    iput-boolean v1, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->keepAlive:Z

    .line 327
    :cond_b
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 328
    :cond_c
    :goto_6
    iget-object v0, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->workerStopped:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 330
    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 333
    iget-boolean v0, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->stopCompletionRequested:Z

    .line 335
    if-eqz v0, :cond_d

    .line 337
    invoke-direct {p0}, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->completeStop()V

    .line 340
    :cond_d
    return-void

    .line 341
    :goto_7
    iget-object v1, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->workerStopped:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 343
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 346
    iget-boolean v1, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->stopCompletionRequested:Z

    .line 348
    if-eqz v1, :cond_e

    .line 350
    invoke-direct {p0}, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->completeStop()V

    .line 353
    :cond_e
    throw v0
.end method

.method public stopThread()V
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioTrack;->i()Lorg/apache/log4j/Logger;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "stopThread"

    .line 7
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->keepAlive:Z

    .line 13
    iget-object v0, p0, Lorg/webrtc/audio/WebRtcAudioTrack$AudioTrackThread;->playoutState:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 15
    const/4 v1, 0x3

    .line 16
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 19
    return-void
.end method
