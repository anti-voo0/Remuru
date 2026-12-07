.class Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;
.super Landroid/os/Handler;
.source "DefaultDrmSession.java"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "HandlerLeak"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/drm/DefaultDrmSession;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "c"
.end annotation


# instance fields
.field private a:Z
    .annotation build Landroidx/annotation/b0;
        value = "this"
    .end annotation
.end field

.field final synthetic b:Landroidx/media3/exoplayer/drm/DefaultDrmSession;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/drm/DefaultDrmSession;Landroid/os/Looper;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSession;

    .line 3
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 6
    return-void
.end method

.method private a(Landroid/os/Message;Landroidx/media3/exoplayer/drm/MediaDrmCallbackException;)Z
    .locals 21

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 9
    check-cast v3, Landroidx/media3/exoplayer/drm/DefaultDrmSession$d;

    .line 11
    iget-boolean v4, v3, Landroidx/media3/exoplayer/drm/DefaultDrmSession$d;->b:Z

    .line 13
    if-nez v4, :cond_0

    .line 15
    :goto_0
    const/4 v4, 0x0

    .line 16
    goto :goto_2

    .line 17
    :cond_0
    iget v4, v3, Landroidx/media3/exoplayer/drm/DefaultDrmSession$d;->e:I

    .line 19
    const/4 v6, 0x1

    .line 20
    add-int/2addr v4, v6

    .line 21
    iput v4, v3, Landroidx/media3/exoplayer/drm/DefaultDrmSession$d;->e:I

    .line 23
    iget-object v7, v1, Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSession;

    .line 25
    invoke-static {v7}, Landroidx/media3/exoplayer/drm/DefaultDrmSession;->s(Landroidx/media3/exoplayer/drm/DefaultDrmSession;)Landroidx/media3/exoplayer/upstream/m;

    .line 28
    move-result-object v7

    .line 29
    const/4 v8, 0x3

    .line 30
    invoke-interface {v7, v8}, Landroidx/media3/exoplayer/upstream/m;->d(I)I

    .line 33
    move-result v7

    .line 34
    if-le v4, v7, :cond_1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    new-instance v9, Landroidx/media3/exoplayer/source/c0;

    .line 39
    iget-wide v10, v3, Landroidx/media3/exoplayer/drm/DefaultDrmSession$d;->a:J

    .line 41
    iget-object v12, v2, Landroidx/media3/exoplayer/drm/MediaDrmCallbackException;->a:Landroidx/media3/datasource/v;

    .line 43
    iget-object v13, v2, Landroidx/media3/exoplayer/drm/MediaDrmCallbackException;->b:Landroid/net/Uri;

    .line 45
    iget-object v14, v2, Landroidx/media3/exoplayer/drm/MediaDrmCallbackException;->c:Ljava/util/Map;

    .line 47
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 50
    move-result-wide v15

    .line 51
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 54
    move-result-wide v17

    .line 55
    move v7, v6

    .line 56
    const/4 v4, 0x0

    .line 57
    iget-wide v5, v3, Landroidx/media3/exoplayer/drm/DefaultDrmSession$d;->c:J

    .line 59
    sub-long v17, v17, v5

    .line 61
    iget-wide v5, v2, Landroidx/media3/exoplayer/drm/MediaDrmCallbackException;->d:J

    .line 63
    move-wide/from16 v19, v5

    .line 65
    invoke-direct/range {v9 .. v20}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 68
    new-instance v5, Landroidx/media3/exoplayer/source/g0;

    .line 70
    invoke-direct {v5, v8}, Landroidx/media3/exoplayer/source/g0;-><init>(I)V

    .line 73
    invoke-virtual {v2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 76
    move-result-object v6

    .line 77
    instance-of v6, v6, Ljava/io/IOException;

    .line 79
    if-eqz v6, :cond_2

    .line 81
    invoke-virtual {v2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Ljava/io/IOException;

    .line 87
    goto :goto_1

    .line 88
    :cond_2
    new-instance v6, Landroidx/media3/exoplayer/drm/DefaultDrmSession$UnexpectedDrmSessionException;

    .line 90
    invoke-virtual {v2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 93
    move-result-object v2

    .line 94
    invoke-direct {v6, v2}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 97
    move-object v2, v6

    .line 98
    :goto_1
    iget-object v6, v1, Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSession;

    .line 100
    invoke-static {v6}, Landroidx/media3/exoplayer/drm/DefaultDrmSession;->s(Landroidx/media3/exoplayer/drm/DefaultDrmSession;)Landroidx/media3/exoplayer/upstream/m;

    .line 103
    move-result-object v6

    .line 104
    new-instance v8, Landroidx/media3/exoplayer/upstream/m$d;

    .line 106
    iget v3, v3, Landroidx/media3/exoplayer/drm/DefaultDrmSession$d;->e:I

    .line 108
    invoke-direct {v8, v9, v5, v2, v3}, Landroidx/media3/exoplayer/upstream/m$d;-><init>(Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Ljava/io/IOException;I)V

    .line 111
    invoke-interface {v6, v8}, Landroidx/media3/exoplayer/upstream/m;->c(Landroidx/media3/exoplayer/upstream/m$d;)J

    .line 114
    move-result-wide v2

    .line 115
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 120
    cmp-long v5, v2, v5

    .line 122
    if-nez v5, :cond_3

    .line 124
    :goto_2
    return v4

    .line 125
    :cond_3
    iget-object v5, v1, Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSession;

    .line 127
    invoke-static {v5}, Landroidx/media3/exoplayer/drm/DefaultDrmSession;->q(Landroidx/media3/exoplayer/drm/DefaultDrmSession;)Ljava/lang/Object;

    .line 130
    move-result-object v5

    .line 131
    monitor-enter v5

    .line 132
    :try_start_0
    iget-object v6, v1, Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSession;

    .line 134
    invoke-static {v6}, Landroidx/media3/exoplayer/drm/DefaultDrmSession;->r(Landroidx/media3/exoplayer/drm/DefaultDrmSession;)Landroidx/media3/exoplayer/drm/n0$b;

    .line 137
    move-result-object v6

    .line 138
    if-eqz v6, :cond_4

    .line 140
    iget-object v6, v1, Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSession;

    .line 142
    invoke-static {v6}, Landroidx/media3/exoplayer/drm/DefaultDrmSession;->r(Landroidx/media3/exoplayer/drm/DefaultDrmSession;)Landroidx/media3/exoplayer/drm/n0$b;

    .line 145
    move-result-object v6

    .line 146
    invoke-virtual {v6, v9}, Landroidx/media3/exoplayer/drm/n0$b;->c(Landroidx/media3/exoplayer/source/c0;)Landroidx/media3/exoplayer/drm/n0$b;

    .line 149
    goto :goto_3

    .line 150
    :catchall_0
    move-exception v0

    .line 151
    goto :goto_5

    .line 152
    :cond_4
    :goto_3
    monitor-exit v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 153
    monitor-enter p0

    .line 154
    :try_start_1
    iget-boolean v5, v1, Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;->a:Z

    .line 156
    if-nez v5, :cond_5

    .line 158
    invoke-static {v0}, Landroid/os/Message;->obtain(Landroid/os/Message;)Landroid/os/Message;

    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 165
    monitor-exit p0

    .line 166
    return v7

    .line 167
    :catchall_1
    move-exception v0

    .line 168
    goto :goto_4

    .line 169
    :cond_5
    monitor-exit p0

    .line 170
    return v4

    .line 171
    :goto_4
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 172
    throw v0

    .line 173
    :goto_5
    :try_start_2
    monitor-exit v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 174
    throw v0
.end method


# virtual methods
.method b(ILjava/lang/Object;Z)V
    .locals 7

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$d;

    .line 3
    invoke-static {}, Landroidx/media3/exoplayer/source/c0;->b()J

    .line 6
    move-result-wide v1

    .line 7
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 10
    move-result-wide v4

    .line 11
    move-object v6, p2

    .line 12
    move v3, p3

    .line 13
    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/drm/DefaultDrmSession$d;-><init>(JZJLjava/lang/Object;)V

    .line 16
    invoke-virtual {p0, p1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 23
    return-void
.end method

.method public declared-synchronized c()V
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    monitor-exit p0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    throw v0
.end method

.method public handleMessage(Landroid/os/Message;)V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3
    check-cast v0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$d;

    .line 5
    :try_start_0
    iget v1, p1, Landroid/os/Message;->what:I

    .line 7
    const/4 v2, 0x1

    .line 8
    if-eq v1, v2, :cond_2

    .line 10
    const/4 v2, 0x2

    .line 11
    if-ne v1, v2, :cond_1

    .line 13
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSession;

    .line 15
    invoke-static {v1}, Landroidx/media3/exoplayer/drm/DefaultDrmSession;->p(Landroidx/media3/exoplayer/drm/DefaultDrmSession;)Landroidx/media3/exoplayer/drm/p0;

    .line 18
    move-result-object v1

    .line 19
    iget-object v2, p0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSession;

    .line 21
    invoke-static {v2}, Landroidx/media3/exoplayer/drm/DefaultDrmSession;->o(Landroidx/media3/exoplayer/drm/DefaultDrmSession;)Ljava/util/UUID;

    .line 24
    move-result-object v2

    .line 25
    iget-object v3, v0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$d;->d:Ljava/lang/Object;

    .line 27
    check-cast v3, Landroidx/media3/exoplayer/drm/x$b;

    .line 29
    invoke-interface {v1, v2, v3}, Landroidx/media3/exoplayer/drm/p0;->a(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/x$b;)Landroidx/media3/exoplayer/drm/p0$b;

    .line 32
    move-result-object v1

    .line 33
    iget-object v2, p0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSession;

    .line 35
    invoke-static {v2}, Landroidx/media3/exoplayer/drm/DefaultDrmSession;->q(Landroidx/media3/exoplayer/drm/DefaultDrmSession;)Ljava/lang/Object;

    .line 38
    move-result-object v2

    .line 39
    monitor-enter v2
    :try_end_0
    .catch Landroidx/media3/exoplayer/drm/MediaDrmCallbackException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    :try_start_1
    iget-object v3, p0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSession;

    .line 42
    invoke-static {v3}, Landroidx/media3/exoplayer/drm/DefaultDrmSession;->r(Landroidx/media3/exoplayer/drm/DefaultDrmSession;)Landroidx/media3/exoplayer/drm/n0$b;

    .line 45
    move-result-object v3

    .line 46
    if-eqz v3, :cond_0

    .line 48
    iget-object v3, v1, Landroidx/media3/exoplayer/drm/p0$b;->b:Landroidx/media3/exoplayer/source/c0;

    .line 50
    if-eqz v3, :cond_0

    .line 52
    iget-object v3, p0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSession;

    .line 54
    invoke-static {v3}, Landroidx/media3/exoplayer/drm/DefaultDrmSession;->r(Landroidx/media3/exoplayer/drm/DefaultDrmSession;)Landroidx/media3/exoplayer/drm/n0$b;

    .line 57
    move-result-object v3

    .line 58
    iget-object v4, v1, Landroidx/media3/exoplayer/drm/p0$b;->b:Landroidx/media3/exoplayer/source/c0;

    .line 60
    iget-wide v5, v0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$d;->a:J

    .line 62
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 65
    move-result-wide v7

    .line 66
    iget-wide v9, v0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$d;->c:J

    .line 68
    sub-long/2addr v7, v9

    .line 69
    invoke-virtual {v4, v5, v6, v7, v8}, Landroidx/media3/exoplayer/source/c0;->a(JJ)Landroidx/media3/exoplayer/source/c0;

    .line 72
    move-result-object v4

    .line 73
    invoke-virtual {v3, v4}, Landroidx/media3/exoplayer/drm/n0$b;->c(Landroidx/media3/exoplayer/source/c0;)Landroidx/media3/exoplayer/drm/n0$b;

    .line 76
    goto :goto_0

    .line 77
    :catchall_0
    move-exception v1

    .line 78
    goto :goto_1

    .line 79
    :cond_0
    :goto_0
    monitor-exit v2

    .line 80
    goto :goto_4

    .line 81
    :goto_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 82
    :try_start_2
    throw v1

    .line 83
    :catch_0
    move-exception v1

    .line 84
    goto :goto_2

    .line 85
    :catch_1
    move-exception v1

    .line 86
    goto :goto_3

    .line 87
    :cond_1
    new-instance v1, Ljava/lang/RuntimeException;

    .line 89
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 92
    throw v1

    .line 93
    :cond_2
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSession;

    .line 95
    invoke-static {v1}, Landroidx/media3/exoplayer/drm/DefaultDrmSession;->p(Landroidx/media3/exoplayer/drm/DefaultDrmSession;)Landroidx/media3/exoplayer/drm/p0;

    .line 98
    move-result-object v1

    .line 99
    iget-object v2, p0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSession;

    .line 101
    invoke-static {v2}, Landroidx/media3/exoplayer/drm/DefaultDrmSession;->o(Landroidx/media3/exoplayer/drm/DefaultDrmSession;)Ljava/util/UUID;

    .line 104
    move-result-object v2

    .line 105
    iget-object v3, v0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$d;->d:Ljava/lang/Object;

    .line 107
    check-cast v3, Landroidx/media3/exoplayer/drm/x$h;

    .line 109
    invoke-interface {v1, v2, v3}, Landroidx/media3/exoplayer/drm/p0;->b(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/x$h;)Landroidx/media3/exoplayer/drm/p0$b;

    .line 112
    move-result-object v1
    :try_end_2
    .catch Landroidx/media3/exoplayer/drm/MediaDrmCallbackException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 113
    goto :goto_4

    .line 114
    :goto_2
    const-string v2, "DefaultDrmSession"

    .line 116
    const-string v3, "Key/provisioning request produced an unexpected exception. Not retrying."

    .line 118
    invoke-static {v2, v3, v1}, Landroidx/media3/common/util/c0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 121
    goto :goto_4

    .line 122
    :goto_3
    invoke-direct {p0, p1, v1}, Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;->a(Landroid/os/Message;Landroidx/media3/exoplayer/drm/MediaDrmCallbackException;)Z

    .line 125
    move-result v2

    .line 126
    if-eqz v2, :cond_3

    .line 128
    goto :goto_6

    .line 129
    :cond_3
    :goto_4
    iget-object v2, p0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSession;

    .line 131
    invoke-static {v2}, Landroidx/media3/exoplayer/drm/DefaultDrmSession;->s(Landroidx/media3/exoplayer/drm/DefaultDrmSession;)Landroidx/media3/exoplayer/upstream/m;

    .line 134
    move-result-object v2

    .line 135
    iget-wide v3, v0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$d;->a:J

    .line 137
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    monitor-enter p0

    .line 141
    :try_start_3
    iget-boolean v2, p0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;->a:Z

    .line 143
    if-nez v2, :cond_4

    .line 145
    iget-object v2, p0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$c;->b:Landroidx/media3/exoplayer/drm/DefaultDrmSession;

    .line 147
    invoke-static {v2}, Landroidx/media3/exoplayer/drm/DefaultDrmSession;->t(Landroidx/media3/exoplayer/drm/DefaultDrmSession;)Landroidx/media3/exoplayer/drm/DefaultDrmSession$e;

    .line 150
    move-result-object v2

    .line 151
    iget p1, p1, Landroid/os/Message;->what:I

    .line 153
    iget-object v0, v0, Landroidx/media3/exoplayer/drm/DefaultDrmSession$d;->d:Ljava/lang/Object;

    .line 155
    invoke-static {v0, v1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 158
    move-result-object v0

    .line 159
    invoke-virtual {v2, p1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 162
    move-result-object p1

    .line 163
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 166
    goto :goto_5

    .line 167
    :catchall_1
    move-exception p1

    .line 168
    goto :goto_7

    .line 169
    :cond_4
    :goto_5
    monitor-exit p0

    .line 170
    :goto_6
    return-void

    .line 171
    :goto_7
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 172
    throw p1
.end method
