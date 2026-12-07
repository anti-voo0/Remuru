.class public Lorg/java_websocket_new/c;
.super Ljava/lang/Object;
.source "SocketChannelIOHelper.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Lorg/java_websocket_new/g;Ljava/nio/channels/ByteChannel;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lorg/java_websocket_new/g;->c:Ljava/util/concurrent/BlockingQueue;

    .line 3
    invoke-interface {v0}, Ljava/util/Queue;->peek()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/nio/ByteBuffer;

    .line 9
    if-nez v0, :cond_0

    .line 11
    instance-of v0, p1, Lorg/java_websocket_new/i;

    .line 13
    if-eqz v0, :cond_2

    .line 15
    move-object v0, p1

    .line 16
    check-cast v0, Lorg/java_websocket_new/i;

    .line 18
    invoke-interface {v0}, Lorg/java_websocket_new/i;->j1()Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_3

    .line 24
    invoke-interface {v0}, Lorg/java_websocket_new/i;->x3()V

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-interface {p1, v0}, Ljava/nio/channels/WritableByteChannel;->write(Ljava/nio/ByteBuffer;)I

    .line 31
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 34
    move-result v0

    .line 35
    if-lez v0, :cond_1

    .line 37
    goto :goto_2

    .line 38
    :cond_1
    iget-object v0, p0, Lorg/java_websocket_new/g;->c:Ljava/util/concurrent/BlockingQueue;

    .line 40
    invoke-interface {v0}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 43
    iget-object v0, p0, Lorg/java_websocket_new/g;->c:Ljava/util/concurrent/BlockingQueue;

    .line 45
    invoke-interface {v0}, Ljava/util/Queue;->peek()Ljava/lang/Object;

    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Ljava/nio/ByteBuffer;

    .line 51
    if-nez v0, :cond_0

    .line 53
    :cond_2
    const/4 v0, 0x0

    .line 54
    :cond_3
    :goto_0
    iget-object v1, p0, Lorg/java_websocket_new/g;->c:Ljava/util/concurrent/BlockingQueue;

    .line 56
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_4

    .line 62
    invoke-virtual {p0}, Lorg/java_websocket_new/g;->f()Z

    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_4

    .line 68
    invoke-virtual {p0}, Lorg/java_websocket_new/g;->r()Lorg/java_websocket_new/drafts/a;

    .line 71
    move-result-object v1

    .line 72
    if-eqz v1, :cond_4

    .line 74
    invoke-virtual {p0}, Lorg/java_websocket_new/g;->r()Lorg/java_websocket_new/drafts/a;

    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {v1}, Lorg/java_websocket_new/drafts/a;->m()Lorg/java_websocket_new/d$b;

    .line 81
    move-result-object v1

    .line 82
    if-eqz v1, :cond_4

    .line 84
    invoke-virtual {p0}, Lorg/java_websocket_new/g;->r()Lorg/java_websocket_new/drafts/a;

    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {v1}, Lorg/java_websocket_new/drafts/a;->m()Lorg/java_websocket_new/d$b;

    .line 91
    move-result-object v1

    .line 92
    sget-object v2, Lorg/java_websocket_new/d$b;->SERVER:Lorg/java_websocket_new/d$b;

    .line 94
    if-ne v1, v2, :cond_4

    .line 96
    monitor-enter p0

    .line 97
    :try_start_0
    invoke-virtual {p0}, Lorg/java_websocket_new/g;->h()V

    .line 100
    monitor-exit p0

    .line 101
    goto :goto_1

    .line 102
    :catchall_0
    move-exception p1

    .line 103
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 104
    throw p1

    .line 105
    :cond_4
    :goto_1
    if-eqz v0, :cond_5

    .line 107
    check-cast p1, Lorg/java_websocket_new/i;

    .line 109
    invoke-interface {p1}, Lorg/java_websocket_new/i;->j1()Z

    .line 112
    move-result p0

    .line 113
    if-eqz p0, :cond_5

    .line 115
    :goto_2
    const/4 p0, 0x0

    .line 116
    return p0

    .line 117
    :cond_5
    const/4 p0, 0x1

    .line 118
    return p0
.end method

.method public static b(Ljava/nio/ByteBuffer;Lorg/java_websocket_new/g;Ljava/nio/channels/ByteChannel;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 4
    invoke-interface {p2, p0}, Ljava/nio/channels/ReadableByteChannel;->read(Ljava/nio/ByteBuffer;)I

    .line 7
    move-result p2

    .line 8
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 11
    const/4 p0, -0x1

    .line 12
    const/4 v0, 0x0

    .line 13
    if-ne p2, p0, :cond_0

    .line 15
    invoke-virtual {p1}, Lorg/java_websocket_new/g;->q()V

    .line 18
    return v0

    .line 19
    :cond_0
    if-eqz p2, :cond_1

    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_1
    return v0
.end method

.method public static c(Ljava/nio/ByteBuffer;Lorg/java_websocket_new/g;Lorg/java_websocket_new/i;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 4
    invoke-interface {p2, p0}, Lorg/java_websocket_new/i;->B3(Ljava/nio/ByteBuffer;)I

    .line 7
    move-result v0

    .line 8
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 11
    const/4 p0, -0x1

    .line 12
    if-ne v0, p0, :cond_0

    .line 14
    invoke-virtual {p1}, Lorg/java_websocket_new/g;->q()V

    .line 17
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_0
    invoke-interface {p2}, Lorg/java_websocket_new/i;->n1()Z

    .line 22
    move-result p0

    .line 23
    return p0
.end method
