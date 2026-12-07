.class public final Landroidx/media3/exoplayer/util/d;
.super Ljava/lang/Object;
.source "SntpClient.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/util/d$b;,
        Landroidx/media3/exoplayer/util/d$d;,
        Landroidx/media3/exoplayer/util/d$c;
    }
.end annotation


# static fields
.field public static final a:Ljava/lang/String;

.field public static final b:I = 0x3e8

.field private static final c:I = 0xa

.field private static final d:I = 0x18

.field private static final e:I = 0x20

.field private static final f:I = 0x28

.field private static final g:I = 0x30

.field private static final h:I = 0x7b

.field private static final i:I = 0x3

.field private static final j:I = 0x4

.field private static final k:I = 0x5

.field private static final l:I = 0x3

.field private static final m:I = 0x3

.field private static final n:I = 0x0

.field private static final o:I = 0xf

.field private static final p:J = 0x83aa7e80L

.field private static final q:Ljava/lang/Object;

.field private static final r:Ljava/lang/Object;

.field private static s:Z = false
    .annotation build Landroidx/annotation/b0;
        value = "valueLock"
    .end annotation
.end field

.field private static t:J = 0x0L
    .annotation build Landroidx/annotation/b0;
        value = "valueLock"
    .end annotation
.end field

.field private static u:Ljava/lang/String; = null
    .annotation build Landroidx/annotation/b0;
        value = "valueLock"
    .end annotation
.end field

.field private static v:I = 0x3e8
    .annotation build Landroidx/annotation/b0;
        value = "valueLock"
    .end annotation
.end field

.field private static w:J = -0x7fffffffffffffffL
    .annotation build Landroidx/annotation/b0;
        value = "valueLock"
    .end annotation
.end field

.field private static x:J = -0x7fffffffffffffffL
    .annotation build Landroidx/annotation/b0;
        value = "valueLock"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "time.android.com"

    sput-object v0, Landroidx/media3/exoplayer/util/d;->a:Ljava/lang/String;

    const-string v0, "time.android.com"

    sput-object v0, Landroidx/media3/exoplayer/util/d;->u:Ljava/lang/String;

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/exoplayer/util/d;->q:Ljava/lang/Object;

    .line 8
    new-instance v0, Ljava/lang/Object;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    sput-object v0, Landroidx/media3/exoplayer/util/d;->r:Ljava/lang/Object;

    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static synthetic a()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/util/d;->q:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method static synthetic b()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/util/d;->r:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method static synthetic c()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Landroidx/media3/exoplayer/util/d;->s:Z

    .line 3
    return v0
.end method

.method static synthetic d(Z)Z
    .locals 0

    .prologue
    .line 1
    sput-boolean p0, Landroidx/media3/exoplayer/util/d;->s:Z

    .line 3
    return p0
.end method

.method static synthetic e()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/media3/exoplayer/util/d;->o()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method static synthetic f(J)J
    .locals 0

    .prologue
    .line 1
    sput-wide p0, Landroidx/media3/exoplayer/util/d;->x:J

    .line 3
    return-wide p0
.end method

.method static synthetic g(J)J
    .locals 0

    .prologue
    .line 1
    sput-wide p0, Landroidx/media3/exoplayer/util/d;->t:J

    .line 3
    return-wide p0
.end method

.method private static h(BBIJ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    if-eq p0, v0, :cond_4

    .line 4
    const/4 p0, 0x4

    .line 5
    if-eq p1, p0, :cond_1

    .line 7
    const/4 p0, 0x5

    .line 8
    if-ne p1, p0, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance p0, Ljava/io/IOException;

    .line 13
    const-string p2, "SNTP: Untrusted mode: "

    .line 15
    invoke-static {p2, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 22
    throw p0

    .line 23
    :cond_1
    :goto_0
    if-eqz p2, :cond_3

    .line 25
    const/16 p0, 0xf

    .line 27
    if-gt p2, p0, :cond_3

    .line 29
    const-wide/16 p0, 0x0

    .line 31
    cmp-long p0, p3, p0

    .line 33
    if-eqz p0, :cond_2

    .line 35
    return-void

    .line 36
    :cond_2
    new-instance p0, Ljava/io/IOException;

    .line 38
    const-string p1, "SNTP: Zero transmitTime"

    .line 40
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 43
    throw p0

    .line 44
    :cond_3
    new-instance p0, Ljava/io/IOException;

    .line 46
    const-string p1, "SNTP: Untrusted stratum: "

    .line 48
    invoke-static {p1, p2}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 51
    move-result-object p1

    .line 52
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 55
    throw p0

    .line 56
    :cond_4
    new-instance p0, Ljava/io/IOException;

    .line 58
    const-string p1, "SNTP: Unsynchronized server"

    .line 60
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 63
    throw p0
.end method

.method public static i()J
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/util/d;->r:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-boolean v1, Landroidx/media3/exoplayer/util/d;->s:Z

    .line 6
    if-eqz v1, :cond_0

    .line 8
    sget-wide v1, Landroidx/media3/exoplayer/util/d;->t:J

    .line 10
    goto :goto_0

    .line 11
    :catchall_0
    move-exception v1

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    :goto_0
    monitor-exit v0

    .line 19
    return-wide v1

    .line 20
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw v1
.end method

.method public static j()J
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/util/d;->r:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-wide v1, Landroidx/media3/exoplayer/util/d;->w:J

    .line 6
    monitor-exit v0

    .line 7
    return-wide v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw v1
.end method

.method public static k()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/util/d;->r:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Landroidx/media3/exoplayer/util/d;->u:Ljava/lang/String;

    .line 6
    monitor-exit v0

    .line 7
    return-object v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw v1
.end method

.method public static l()I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/util/d;->r:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget v1, Landroidx/media3/exoplayer/util/d;->v:I

    .line 6
    monitor-exit v0

    .line 7
    return v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw v1
.end method

.method public static m(Landroidx/media3/exoplayer/upstream/Loader;Landroidx/media3/exoplayer/util/d$b;)V
    .locals 2
    .param p0    # Landroidx/media3/exoplayer/upstream/Loader;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p1    # Landroidx/media3/exoplayer/util/d$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {}, Landroidx/media3/exoplayer/util/d;->n()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    invoke-interface {p1}, Landroidx/media3/exoplayer/util/d$b;->b()V

    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    if-nez p0, :cond_2

    .line 15
    new-instance p0, Landroidx/media3/exoplayer/upstream/Loader;

    .line 17
    const-string v0, "SntpClient"

    .line 19
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/upstream/Loader;-><init>(Ljava/lang/String;)V

    .line 22
    :cond_2
    new-instance v0, Landroidx/media3/exoplayer/util/d$d;

    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 27
    new-instance v1, Landroidx/media3/exoplayer/util/d$c;

    .line 29
    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/util/d$c;-><init>(Landroidx/media3/exoplayer/util/d$b;)V

    .line 32
    const/4 p1, 0x1

    .line 33
    invoke-virtual {p0, v0, v1, p1}, Landroidx/media3/exoplayer/upstream/Loader;->n(Landroidx/media3/exoplayer/upstream/Loader$e;Landroidx/media3/exoplayer/upstream/Loader$b;I)J

    .line 36
    return-void
.end method

.method public static n()Z
    .locals 5

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/util/d;->r:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-wide v1, Landroidx/media3/exoplayer/util/d;->x:J

    .line 6
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    cmp-long v1, v1, v3

    .line 13
    if-eqz v1, :cond_1

    .line 15
    sget-wide v1, Landroidx/media3/exoplayer/util/d;->w:J

    .line 17
    cmp-long v1, v1, v3

    .line 19
    if-eqz v1, :cond_1

    .line 21
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 24
    move-result-wide v1

    .line 25
    sget-wide v3, Landroidx/media3/exoplayer/util/d;->x:J

    .line 27
    sub-long/2addr v1, v3

    .line 28
    sget-boolean v3, Landroidx/media3/exoplayer/util/d;->s:Z

    .line 30
    if-eqz v3, :cond_0

    .line 32
    sget-wide v3, Landroidx/media3/exoplayer/util/d;->w:J

    .line 34
    cmp-long v1, v1, v3

    .line 36
    if-gez v1, :cond_0

    .line 38
    const/4 v1, 0x1

    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception v1

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    const/4 v1, 0x0

    .line 43
    :goto_0
    sput-boolean v1, Landroidx/media3/exoplayer/util/d;->s:Z

    .line 45
    :cond_1
    sget-boolean v1, Landroidx/media3/exoplayer/util/d;->s:Z

    .line 47
    monitor-exit v0

    .line 48
    return v1

    .line 49
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    throw v1
.end method

.method private static o()J
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/net/DatagramSocket;

    .line 3
    invoke-direct {v0}, Ljava/net/DatagramSocket;-><init>()V

    .line 6
    :try_start_0
    invoke-static {}, Landroidx/media3/exoplayer/util/d;->l()I

    .line 9
    move-result v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/net/DatagramSocket;->setSoTimeout(I)V

    .line 13
    invoke-static {}, Landroidx/media3/exoplayer/util/d;->k()Ljava/lang/String;

    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1}, Ljava/net/InetAddress;->getAllByName(Ljava/lang/String;)[Ljava/net/InetAddress;

    .line 20
    move-result-object v1

    .line 21
    array-length v2, v1

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    move v5, v3

    .line 25
    move v6, v5

    .line 26
    :goto_0
    if-ge v5, v2, :cond_1

    .line 28
    aget-object v7, v1, v5

    .line 30
    const/16 v8, 0x30

    .line 32
    new-array v9, v8, [B

    .line 34
    new-instance v10, Ljava/net/DatagramPacket;

    .line 36
    const/16 v11, 0x7b

    .line 38
    invoke-direct {v10, v9, v8, v7, v11}, Ljava/net/DatagramPacket;-><init>([BILjava/net/InetAddress;I)V

    .line 41
    const/16 v7, 0x1b

    .line 43
    aput-byte v7, v9, v3

    .line 45
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 48
    move-result-wide v11

    .line 49
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 52
    move-result-wide v13

    .line 53
    const/16 v7, 0x28

    .line 55
    invoke-static {v9, v7, v11, v12}, Landroidx/media3/exoplayer/util/d;->u([BIJ)V

    .line 58
    invoke-virtual {v0, v10}, Ljava/net/DatagramSocket;->send(Ljava/net/DatagramPacket;)V

    .line 61
    new-instance v10, Ljava/net/DatagramPacket;

    .line 63
    invoke-direct {v10, v9, v8}, Ljava/net/DatagramPacket;-><init>([BI)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    :try_start_1
    invoke-virtual {v0, v10}, Ljava/net/DatagramSocket;->receive(Ljava/net/DatagramPacket;)V
    :try_end_1
    .catch Ljava/net/SocketTimeoutException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    :try_start_2
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 72
    move-result-wide v1

    .line 73
    sub-long v4, v1, v13

    .line 75
    add-long/2addr v4, v11

    .line 76
    aget-byte v3, v9, v3

    .line 78
    shr-int/lit8 v6, v3, 0x6

    .line 80
    and-int/lit8 v6, v6, 0x3

    .line 82
    int-to-byte v6, v6

    .line 83
    and-int/lit8 v3, v3, 0x7

    .line 85
    int-to-byte v3, v3

    .line 86
    const/4 v8, 0x1

    .line 87
    aget-byte v8, v9, v8

    .line 89
    and-int/lit16 v8, v8, 0xff

    .line 91
    const/16 v10, 0x18

    .line 93
    invoke-static {v9, v10}, Landroidx/media3/exoplayer/util/d;->q([BI)J

    .line 96
    move-result-wide v10

    .line 97
    const/16 v12, 0x20

    .line 99
    invoke-static {v9, v12}, Landroidx/media3/exoplayer/util/d;->q([BI)J

    .line 102
    move-result-wide v12

    .line 103
    invoke-static {v9, v7}, Landroidx/media3/exoplayer/util/d;->q([BI)J

    .line 106
    move-result-wide v14

    .line 107
    invoke-static {v6, v3, v8, v14, v15}, Landroidx/media3/exoplayer/util/d;->h(BBIJ)V

    .line 110
    sub-long/2addr v12, v10

    .line 111
    sub-long/2addr v14, v4

    .line 112
    add-long/2addr v14, v12

    .line 113
    const-wide/16 v6, 0x2

    .line 115
    div-long/2addr v14, v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 116
    add-long/2addr v4, v14

    .line 117
    sub-long/2addr v4, v1

    .line 118
    invoke-virtual {v0}, Ljava/net/DatagramSocket;->close()V

    .line 121
    return-wide v4

    .line 122
    :catchall_0
    move-exception v1

    .line 123
    goto :goto_2

    .line 124
    :catch_0
    move-exception v7

    .line 125
    if-nez v4, :cond_0

    .line 127
    move-object v4, v7

    .line 128
    goto :goto_1

    .line 129
    :cond_0
    :try_start_3
    invoke-virtual {v4, v7}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 132
    :goto_1
    add-int/lit8 v7, v6, 0x1

    .line 134
    const/16 v8, 0xa

    .line 136
    if-ge v6, v8, :cond_1

    .line 138
    add-int/lit8 v5, v5, 0x1

    .line 140
    move v6, v7

    .line 141
    goto :goto_0

    .line 142
    :cond_1
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 145
    throw v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 146
    :goto_2
    :try_start_4
    invoke-virtual {v0}, Ljava/net/DatagramSocket;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 149
    goto :goto_3

    .line 150
    :catchall_1
    move-exception v0

    .line 151
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 154
    :goto_3
    throw v1
.end method

.method private static p([BI)J
    .locals 5

    .prologue
    .line 1
    aget-byte v0, p0, p1

    .line 3
    add-int/lit8 v1, p1, 0x1

    .line 5
    aget-byte v1, p0, v1

    .line 7
    add-int/lit8 v2, p1, 0x2

    .line 9
    aget-byte v2, p0, v2

    .line 11
    add-int/lit8 p1, p1, 0x3

    .line 13
    aget-byte p0, p0, p1

    .line 15
    and-int/lit16 p1, v0, 0x80

    .line 17
    const/16 v3, 0x80

    .line 19
    if-ne p1, v3, :cond_0

    .line 21
    and-int/lit8 p1, v0, 0x7f

    .line 23
    add-int/lit16 v0, p1, 0x80

    .line 25
    :cond_0
    and-int/lit16 p1, v1, 0x80

    .line 27
    if-ne p1, v3, :cond_1

    .line 29
    and-int/lit8 p1, v1, 0x7f

    .line 31
    add-int/lit16 v1, p1, 0x80

    .line 33
    :cond_1
    and-int/lit16 p1, v2, 0x80

    .line 35
    if-ne p1, v3, :cond_2

    .line 37
    and-int/lit8 p1, v2, 0x7f

    .line 39
    add-int/lit16 v2, p1, 0x80

    .line 41
    :cond_2
    and-int/lit16 p1, p0, 0x80

    .line 43
    if-ne p1, v3, :cond_3

    .line 45
    and-int/lit8 p0, p0, 0x7f

    .line 47
    add-int/2addr p0, v3

    .line 48
    :cond_3
    int-to-long v3, v0

    .line 49
    const/16 p1, 0x18

    .line 51
    shl-long/2addr v3, p1

    .line 52
    int-to-long v0, v1

    .line 53
    const/16 p1, 0x10

    .line 55
    shl-long/2addr v0, p1

    .line 56
    add-long/2addr v3, v0

    .line 57
    int-to-long v0, v2

    .line 58
    const/16 p1, 0x8

    .line 60
    shl-long/2addr v0, p1

    .line 61
    add-long/2addr v3, v0

    .line 62
    int-to-long p0, p0

    .line 63
    add-long/2addr v3, p0

    .line 64
    return-wide v3
.end method

.method private static q([BI)J
    .locals 5

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/util/d;->p([BI)J

    .line 4
    move-result-wide v0

    .line 5
    add-int/lit8 p1, p1, 0x4

    .line 7
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/util/d;->p([BI)J

    .line 10
    move-result-wide p0

    .line 11
    const-wide/16 v2, 0x0

    .line 13
    cmp-long v4, v0, v2

    .line 15
    if-nez v4, :cond_0

    .line 17
    cmp-long v4, p0, v2

    .line 19
    if-nez v4, :cond_0

    .line 21
    return-wide v2

    .line 22
    :cond_0
    const-wide v2, 0x83aa7e80L

    .line 27
    sub-long/2addr v0, v2

    .line 28
    const-wide/16 v2, 0x3e8

    .line 30
    mul-long/2addr v0, v2

    .line 31
    mul-long/2addr p0, v2

    .line 32
    const-wide v2, 0x100000000L

    .line 37
    div-long/2addr p0, v2

    .line 38
    add-long/2addr p0, v0

    .line 39
    return-wide p0
.end method

.method public static r(J)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/util/d;->r:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sput-wide p0, Landroidx/media3/exoplayer/util/d;->w:J

    .line 6
    monitor-exit v0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p0

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw p0
.end method

.method public static s(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/util/d;->r:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Landroidx/media3/exoplayer/util/d;->u:Ljava/lang/String;

    .line 6
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_0

    .line 12
    sput-object p0, Landroidx/media3/exoplayer/util/d;->u:Ljava/lang/String;

    .line 14
    const/4 p0, 0x0

    .line 15
    sput-boolean p0, Landroidx/media3/exoplayer/util/d;->s:Z

    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    monitor-exit v0

    .line 21
    return-void

    .line 22
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p0
.end method

.method public static t(I)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/util/d;->r:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget v1, Landroidx/media3/exoplayer/util/d;->v:I

    .line 6
    if-eq v1, p0, :cond_0

    .line 8
    sput p0, Landroidx/media3/exoplayer/util/d;->v:I

    .line 10
    const/4 p0, 0x0

    .line 11
    sput-boolean p0, Landroidx/media3/exoplayer/util/d;->s:Z

    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    monitor-exit v0

    .line 17
    return-void

    .line 18
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw p0
.end method

.method private static u([BIJ)V
    .locals 11

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p2, v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    add-int/lit8 p2, p1, 0x8

    .line 9
    const/4 p3, 0x0

    .line 10
    invoke-static {p0, p1, p2, p3}, Ljava/util/Arrays;->fill([BIIB)V

    .line 13
    return-void

    .line 14
    :cond_0
    const-wide/16 v0, 0x3e8

    .line 16
    div-long v2, p2, v0

    .line 18
    mul-long v4, v2, v0

    .line 20
    sub-long/2addr p2, v4

    .line 21
    const-wide v4, 0x83aa7e80L

    .line 26
    add-long/2addr v2, v4

    .line 27
    add-int/lit8 v4, p1, 0x1

    .line 29
    const/16 v5, 0x18

    .line 31
    shr-long v6, v2, v5

    .line 33
    long-to-int v6, v6

    .line 34
    int-to-byte v6, v6

    .line 35
    aput-byte v6, p0, p1

    .line 37
    add-int/lit8 v6, p1, 0x2

    .line 39
    const/16 v7, 0x10

    .line 41
    shr-long v8, v2, v7

    .line 43
    long-to-int v8, v8

    .line 44
    int-to-byte v8, v8

    .line 45
    aput-byte v8, p0, v4

    .line 47
    add-int/lit8 v4, p1, 0x3

    .line 49
    const/16 v8, 0x8

    .line 51
    shr-long v9, v2, v8

    .line 53
    long-to-int v9, v9

    .line 54
    int-to-byte v9, v9

    .line 55
    aput-byte v9, p0, v6

    .line 57
    add-int/lit8 v6, p1, 0x4

    .line 59
    long-to-int v2, v2

    .line 60
    int-to-byte v2, v2

    .line 61
    aput-byte v2, p0, v4

    .line 63
    const-wide v2, 0x100000000L

    .line 68
    mul-long/2addr p2, v2

    .line 69
    div-long/2addr p2, v0

    .line 70
    add-int/lit8 v0, p1, 0x5

    .line 72
    shr-long v1, p2, v5

    .line 74
    long-to-int v1, v1

    .line 75
    int-to-byte v1, v1

    .line 76
    aput-byte v1, p0, v6

    .line 78
    add-int/lit8 v1, p1, 0x6

    .line 80
    shr-long v2, p2, v7

    .line 82
    long-to-int v2, v2

    .line 83
    int-to-byte v2, v2

    .line 84
    aput-byte v2, p0, v0

    .line 86
    add-int/lit8 p1, p1, 0x7

    .line 88
    shr-long/2addr p2, v8

    .line 89
    long-to-int p2, p2

    .line 90
    int-to-byte p2, p2

    .line 91
    aput-byte p2, p0, v1

    .line 93
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 96
    move-result-wide p2

    .line 97
    const-wide v0, 0x406fe00000000000L    # 255.0

    .line 102
    mul-double/2addr p2, v0

    .line 103
    double-to-int p2, p2

    .line 104
    int-to-byte p2, p2

    .line 105
    aput-byte p2, p0, p1

    .line 107
    return-void
.end method
