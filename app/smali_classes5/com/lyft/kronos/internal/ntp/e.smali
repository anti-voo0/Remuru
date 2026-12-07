.class public Lcom/lyft/kronos/internal/ntp/e;
.super Ljava/lang/Object;
.source "SntpClient.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/lyft/kronos/internal/ntp/e$b;,
        Lcom/lyft/kronos/internal/ntp/e$a;
    }
.end annotation


# static fields
.field private static final e:I = 0x30

.field private static final f:I = 0x7b

.field private static final g:I = 0x4

.field private static final h:I = 0x5

.field private static final i:I = 0x3

.field private static final j:I = 0x0

.field private static final k:I = 0xf

.field public static final l:J = 0x83aa7e80L

.field private static final m:J = 0x3e8L


# instance fields
.field private final a:Ls7/c;

.field private final b:Lcom/lyft/kronos/internal/ntp/c;

.field private final c:Lcom/lyft/kronos/internal/ntp/a;

.field private final d:Lu7/c;


# direct methods
.method public constructor <init>(Ls7/c;Lcom/lyft/kronos/internal/ntp/c;Lcom/lyft/kronos/internal/ntp/a;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Lu7/c$a;

    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/lyft/kronos/internal/ntp/e;->d:Lu7/c;

    .line 11
    iput-object p1, p0, Lcom/lyft/kronos/internal/ntp/e;->a:Ls7/c;

    .line 13
    iput-object p2, p0, Lcom/lyft/kronos/internal/ntp/e;->b:Lcom/lyft/kronos/internal/ntp/c;

    .line 15
    iput-object p3, p0, Lcom/lyft/kronos/internal/ntp/e;->c:Lcom/lyft/kronos/internal/ntp/a;

    .line 17
    return-void
.end method

.method private static a(BBIJ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/lyft/kronos/internal/ntp/e$a;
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
    new-instance p0, Lcom/lyft/kronos/internal/ntp/e$a;

    .line 13
    const-string p2, "untrusted mode: "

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
    new-instance p0, Lcom/lyft/kronos/internal/ntp/e$a;

    .line 38
    const-string p1, "zero transmitTime"

    .line 40
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 43
    throw p0

    .line 44
    :cond_3
    new-instance p0, Lcom/lyft/kronos/internal/ntp/e$a;

    .line 46
    const-string p1, "untrusted stratum: "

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
    new-instance p0, Lcom/lyft/kronos/internal/ntp/e$a;

    .line 58
    const-string p1, "unsynchronized server"

    .line 60
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 63
    throw p0
.end method

.method private static b([BI)J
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

.method static c([BI)J
    .locals 4

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/lyft/kronos/internal/ntp/e;->b([BI)J

    .line 4
    move-result-wide v0

    .line 5
    add-int/lit8 p1, p1, 0x4

    .line 7
    invoke-static {p0, p1}, Lcom/lyft/kronos/internal/ntp/e;->b([BI)J

    .line 10
    move-result-wide p0

    .line 11
    const-wide v2, 0x83aa7e80L

    .line 16
    sub-long/2addr v0, v2

    .line 17
    const-wide/16 v2, 0x3e8

    .line 19
    mul-long/2addr v0, v2

    .line 20
    mul-long/2addr p0, v2

    .line 21
    const-wide v2, 0x100000000L

    .line 26
    div-long/2addr p0, v2

    .line 27
    add-long/2addr p0, v0

    .line 28
    return-wide p0
.end method


# virtual methods
.method public d(Ljava/lang/String;Ljava/lang/Long;)Lcom/lyft/kronos/internal/ntp/e$b;
    .locals 28
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    const/4 v2, 0x0

    .line 4
    :try_start_0
    iget-object v0, v1, Lcom/lyft/kronos/internal/ntp/e;->b:Lcom/lyft/kronos/internal/ntp/c;

    .line 6
    move-object/from16 v3, p1

    .line 8
    invoke-interface {v0, v3}, Lcom/lyft/kronos/internal/ntp/c;->resolve(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 11
    move-result-object v0

    .line 12
    iget-object v3, v1, Lcom/lyft/kronos/internal/ntp/e;->c:Lcom/lyft/kronos/internal/ntp/a;

    .line 14
    invoke-interface {v3}, Lcom/lyft/kronos/internal/ntp/a;->a()Ljava/net/DatagramSocket;

    .line 17
    move-result-object v2

    .line 18
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Long;->intValue()I

    .line 21
    move-result v3

    .line 22
    invoke-virtual {v2, v3}, Ljava/net/DatagramSocket;->setSoTimeout(I)V

    .line 25
    iget-object v3, v1, Lcom/lyft/kronos/internal/ntp/e;->a:Ls7/c;

    .line 27
    invoke-interface {v3}, Ls7/c;->a()J

    .line 30
    move-result-wide v3

    .line 31
    iget-object v5, v1, Lcom/lyft/kronos/internal/ntp/e;->a:Ls7/c;

    .line 33
    invoke-interface {v5}, Ls7/c;->f()J

    .line 36
    move-result-wide v5

    .line 37
    new-instance v7, Lu7/b;

    .line 39
    sget-object v8, Lu7/b$a;->Client:Lu7/b$a;

    .line 41
    invoke-virtual {v8}, Lu7/b$a;->c()B

    .line 44
    move-result v10

    .line 45
    sget-object v8, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 47
    invoke-virtual {v8, v3, v4}, Ljava/util/concurrent/TimeUnit;->toSeconds(J)J

    .line 50
    move-result-wide v8

    .line 51
    const-wide v26, 0x83aa7e80L

    .line 56
    add-long v8, v8, v26

    .line 58
    long-to-double v8, v8

    .line 59
    const-wide/16 v20, 0x0

    .line 61
    const-wide/16 v22, 0x0

    .line 63
    move-wide/from16 v24, v8

    .line 65
    const/4 v8, 0x0

    .line 66
    const/4 v9, 0x3

    .line 67
    const/4 v11, 0x0

    .line 68
    const/4 v12, 0x0

    .line 69
    const/4 v13, 0x0

    .line 70
    const-wide/16 v14, 0x0

    .line 72
    const-wide/16 v16, 0x0

    .line 74
    const-wide/16 v18, 0x0

    .line 76
    invoke-direct/range {v7 .. v25}, Lu7/b;-><init>(BBBBBBDDDDDD)V

    .line 79
    iget-object v8, v1, Lcom/lyft/kronos/internal/ntp/e;->d:Lu7/c;

    .line 81
    invoke-interface {v8, v7}, Lu7/c;->a(Lu7/b;)Ljava/nio/ByteBuffer;

    .line 84
    move-result-object v7

    .line 85
    iget-object v8, v1, Lcom/lyft/kronos/internal/ntp/e;->c:Lcom/lyft/kronos/internal/ntp/a;

    .line 87
    invoke-virtual {v7}, Ljava/nio/ByteBuffer;->array()[B

    .line 90
    move-result-object v7

    .line 91
    const/16 v9, 0x7b

    .line 93
    invoke-interface {v8, v7, v0, v9}, Lcom/lyft/kronos/internal/ntp/a;->c([BLjava/net/InetAddress;I)Ljava/net/DatagramPacket;

    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v2, v0}, Ljava/net/DatagramSocket;->send(Ljava/net/DatagramPacket;)V

    .line 100
    const/16 v0, 0x30

    .line 102
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 105
    move-result-object v0

    .line 106
    iget-object v7, v1, Lcom/lyft/kronos/internal/ntp/e;->c:Lcom/lyft/kronos/internal/ntp/a;

    .line 108
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    .line 111
    move-result-object v8

    .line 112
    invoke-interface {v7, v8}, Lcom/lyft/kronos/internal/ntp/a;->b([B)Ljava/net/DatagramPacket;

    .line 115
    move-result-object v7

    .line 116
    invoke-virtual {v2, v7}, Ljava/net/DatagramSocket;->receive(Ljava/net/DatagramPacket;)V

    .line 119
    iget-object v7, v1, Lcom/lyft/kronos/internal/ntp/e;->a:Ls7/c;

    .line 121
    invoke-interface {v7}, Ls7/c;->f()J

    .line 124
    move-result-wide v11

    .line 125
    sub-long v5, v11, v5

    .line 127
    add-long v9, v5, v3

    .line 129
    iget-object v3, v1, Lcom/lyft/kronos/internal/ntp/e;->d:Lu7/c;

    .line 131
    invoke-interface {v3, v0}, Lu7/c;->b(Ljava/nio/ByteBuffer;)Lu7/b;

    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {v0}, Lu7/b;->z()B

    .line 138
    move-result v3

    .line 139
    invoke-virtual {v0}, Lu7/b;->r()B

    .line 142
    move-result v4

    .line 143
    invoke-virtual {v0}, Lu7/b;->x()B

    .line 146
    move-result v5

    .line 147
    sget-object v6, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 149
    invoke-virtual {v0}, Lu7/b;->p()D

    .line 152
    move-result-wide v7

    .line 153
    double-to-long v7, v7

    .line 154
    sub-long v7, v7, v26

    .line 156
    invoke-virtual {v6, v7, v8}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 159
    move-result-wide v7

    .line 160
    invoke-virtual {v0}, Lu7/b;->t()D

    .line 163
    move-result-wide v13

    .line 164
    double-to-long v13, v13

    .line 165
    sub-long v13, v13, v26

    .line 167
    invoke-virtual {v6, v13, v14}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 170
    move-result-wide v13

    .line 171
    move-wide/from16 p1, v7

    .line 173
    invoke-virtual {v0}, Lu7/b;->y()D

    .line 176
    move-result-wide v7

    .line 177
    double-to-long v7, v7

    .line 178
    sub-long v7, v7, v26

    .line 180
    invoke-virtual {v6, v7, v8}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 183
    move-result-wide v6

    .line 184
    invoke-static {v3, v4, v5, v6, v7}, Lcom/lyft/kronos/internal/ntp/e;->a(BBIJ)V

    .line 187
    sub-long v13, v13, p1

    .line 189
    sub-long/2addr v6, v9

    .line 190
    add-long/2addr v6, v13

    .line 191
    const-wide/16 v3, 0x2

    .line 193
    div-long v13, v6, v3

    .line 195
    new-instance v8, Lcom/lyft/kronos/internal/ntp/e$b;

    .line 197
    iget-object v15, v1, Lcom/lyft/kronos/internal/ntp/e;->a:Ls7/c;

    .line 199
    invoke-direct/range {v8 .. v15}, Lcom/lyft/kronos/internal/ntp/e$b;-><init>(JJJLs7/c;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 202
    invoke-virtual {v2}, Ljava/net/DatagramSocket;->close()V

    .line 205
    return-object v8

    .line 206
    :catchall_0
    move-exception v0

    .line 207
    if-eqz v2, :cond_0

    .line 209
    invoke-virtual {v2}, Ljava/net/DatagramSocket;->close()V

    .line 212
    :cond_0
    throw v0
.end method
