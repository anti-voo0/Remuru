.class public final Landroidx/media3/exoplayer/drm/u;
.super Ljava/lang/Object;
.source "DrmUtil.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/drm/u$a;
    }
.end annotation


# static fields
.field private static final a:I = 0x5

.field public static final b:I = 0x1

.field public static final c:I = 0x2

.field public static final d:I = 0x3


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Landroidx/media3/datasource/o;Ljava/lang/String;[BLjava/util/Map;)Landroidx/media3/exoplayer/drm/p0$b;
    .locals 17
    .param p2    # [B
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/datasource/o;",
            "Ljava/lang/String;",
            "[B",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Landroidx/media3/exoplayer/drm/p0$b;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/drm/MediaDrmCallbackException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v1, Landroidx/media3/datasource/k1;

    .line 3
    move-object/from16 v0, p0

    .line 5
    invoke-direct {v1, v0}, Landroidx/media3/datasource/k1;-><init>(Landroidx/media3/datasource/o;)V

    .line 8
    new-instance v0, Landroidx/media3/datasource/v$b;

    .line 10
    invoke-direct {v0}, Landroidx/media3/datasource/v$b;-><init>()V

    .line 13
    move-object/from16 v2, p1

    .line 15
    invoke-virtual {v0, v2}, Landroidx/media3/datasource/v$b;->k(Ljava/lang/String;)Landroidx/media3/datasource/v$b;

    .line 18
    move-object/from16 v2, p3

    .line 20
    invoke-virtual {v0, v2}, Landroidx/media3/datasource/v$b;->f(Ljava/util/Map;)Landroidx/media3/datasource/v$b;

    .line 23
    const/4 v2, 0x2

    .line 24
    invoke-virtual {v0, v2}, Landroidx/media3/datasource/v$b;->e(I)Landroidx/media3/datasource/v$b;

    .line 27
    move-object/from16 v2, p2

    .line 29
    invoke-virtual {v0, v2}, Landroidx/media3/datasource/v$b;->d([B)Landroidx/media3/datasource/v$b;

    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-virtual {v0, v2}, Landroidx/media3/datasource/v$b;->c(I)Landroidx/media3/datasource/v$b;

    .line 36
    invoke-virtual {v0}, Landroidx/media3/datasource/v$b;->a()Landroidx/media3/datasource/v;

    .line 39
    move-result-object v4

    .line 40
    const/4 v0, 0x0

    .line 41
    move v2, v0

    .line 42
    move-object v15, v4

    .line 43
    :goto_0
    :try_start_0
    new-instance v3, Landroidx/media3/datasource/t;

    .line 45
    invoke-direct {v3, v1, v15}, Landroidx/media3/datasource/t;-><init>(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_4

    .line 48
    :try_start_1
    invoke-static {v3}, Lcom/google/common/io/h;->u(Ljava/io/InputStream;)[B

    .line 51
    move-result-object v0
    :try_end_1
    .catch Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException; {:try_start_1 .. :try_end_1} :catch_3
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 52
    move-object v5, v3

    .line 53
    :try_start_2
    new-instance v3, Landroidx/media3/exoplayer/source/c0;

    .line 55
    invoke-virtual {v1}, Landroidx/media3/datasource/k1;->v()Landroid/net/Uri;

    .line 58
    move-result-object v7

    .line 59
    invoke-virtual {v1}, Landroidx/media3/datasource/k1;->w()Ljava/util/Map;

    .line 62
    move-result-object v8

    .line 63
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 66
    move-result-wide v9

    .line 67
    array-length v6, v0
    :try_end_2
    .catch Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 68
    int-to-long v13, v6

    .line 69
    move-object v6, v4

    .line 70
    move-object v11, v5

    .line 71
    const-wide/16 v4, -0x1

    .line 73
    move-object/from16 v16, v11

    .line 75
    const-wide/16 v11, 0x0

    .line 77
    :try_start_3
    invoke-direct/range {v3 .. v14}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 80
    new-instance v4, Landroidx/media3/exoplayer/drm/p0$b$a;

    .line 82
    invoke-direct {v4, v0}, Landroidx/media3/exoplayer/drm/p0$b$a;-><init>([B)V

    .line 85
    invoke-virtual {v4, v3}, Landroidx/media3/exoplayer/drm/p0$b$a;->d(Landroidx/media3/exoplayer/source/c0;)Landroidx/media3/exoplayer/drm/p0$b$a;

    .line 88
    invoke-virtual {v4}, Landroidx/media3/exoplayer/drm/p0$b$a;->c()Landroidx/media3/exoplayer/drm/p0$b;

    .line 91
    move-result-object v0
    :try_end_3
    .catch Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 92
    :try_start_4
    invoke-static/range {v16 .. v16}, Landroidx/media3/common/util/r1;->t(Ljava/io/Closeable;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 95
    return-object v0

    .line 96
    :catch_0
    move-exception v0

    .line 97
    :goto_1
    move-object v9, v0

    .line 98
    goto :goto_4

    .line 99
    :catchall_0
    move-exception v0

    .line 100
    goto :goto_3

    .line 101
    :catch_1
    move-exception v0

    .line 102
    goto :goto_2

    .line 103
    :catchall_1
    move-exception v0

    .line 104
    move-object v6, v4

    .line 105
    move-object/from16 v16, v5

    .line 107
    goto :goto_3

    .line 108
    :catch_2
    move-exception v0

    .line 109
    move-object v6, v4

    .line 110
    move-object/from16 v16, v5

    .line 112
    goto :goto_2

    .line 113
    :catchall_2
    move-exception v0

    .line 114
    move-object/from16 v16, v3

    .line 116
    move-object v6, v4

    .line 117
    goto :goto_3

    .line 118
    :catch_3
    move-exception v0

    .line 119
    move-object/from16 v16, v3

    .line 121
    move-object v6, v4

    .line 122
    :goto_2
    :try_start_5
    invoke-static {v0, v2}, Landroidx/media3/exoplayer/drm/u;->c(Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;I)Ljava/lang/String;

    .line 125
    move-result-object v3

    .line 126
    if-eqz v3, :cond_0

    .line 128
    add-int/lit8 v2, v2, 0x1

    .line 130
    invoke-virtual {v15}, Landroidx/media3/datasource/v;->a()Landroidx/media3/datasource/v$b;

    .line 133
    move-result-object v0

    .line 134
    invoke-virtual {v0, v3}, Landroidx/media3/datasource/v$b;->k(Ljava/lang/String;)Landroidx/media3/datasource/v$b;

    .line 137
    invoke-virtual {v0}, Landroidx/media3/datasource/v$b;->a()Landroidx/media3/datasource/v;

    .line 140
    move-result-object v15
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 141
    :try_start_6
    invoke-static/range {v16 .. v16}, Landroidx/media3/common/util/r1;->t(Ljava/io/Closeable;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 144
    move-object v4, v6

    .line 145
    goto :goto_0

    .line 146
    :cond_0
    :try_start_7
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 147
    :goto_3
    :try_start_8
    invoke-static/range {v16 .. v16}, Landroidx/media3/common/util/r1;->t(Ljava/io/Closeable;)V

    .line 150
    throw v0
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0

    .line 151
    :catch_4
    move-exception v0

    .line 152
    move-object v6, v4

    .line 153
    goto :goto_1

    .line 154
    :goto_4
    new-instance v3, Landroidx/media3/exoplayer/drm/MediaDrmCallbackException;

    .line 156
    invoke-virtual {v1}, Landroidx/media3/datasource/k1;->v()Landroid/net/Uri;

    .line 159
    move-result-object v5

    .line 160
    move-object v4, v6

    .line 161
    invoke-virtual {v1}, Landroidx/media3/datasource/k1;->b()Ljava/util/Map;

    .line 164
    move-result-object v6

    .line 165
    invoke-virtual {v1}, Landroidx/media3/datasource/k1;->u()J

    .line 168
    move-result-wide v7

    .line 169
    invoke-direct/range {v3 .. v9}, Landroidx/media3/exoplayer/drm/MediaDrmCallbackException;-><init>(Landroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JLjava/lang/Throwable;)V

    .line 172
    throw v3
.end method

.method public static b(Ljava/lang/Throwable;I)I
    .locals 3

    .prologue
    .line 1
    instance-of v0, p0, Landroid/media/MediaDrm$MediaDrmStateException;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Landroid/media/MediaDrm$MediaDrmStateException;

    .line 7
    invoke-virtual {p0}, Landroid/media/MediaDrm$MediaDrmStateException;->getDiagnosticInfo()Ljava/lang/String;

    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Landroidx/media3/common/util/r1;->z0(Ljava/lang/String;)I

    .line 14
    move-result p0

    .line 15
    invoke-static {p0}, Landroidx/media3/common/util/r1;->y0(I)I

    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_0
    instance-of v0, p0, Landroid/media/MediaDrmResetException;

    .line 22
    const/16 v1, 0x1776

    .line 24
    if-eqz v0, :cond_1

    .line 26
    return v1

    .line 27
    :cond_1
    instance-of v0, p0, Landroid/media/NotProvisionedException;

    .line 29
    const/16 v2, 0x1772

    .line 31
    if-nez v0, :cond_a

    .line 33
    invoke-static {p0}, Landroidx/media3/exoplayer/drm/u;->d(Ljava/lang/Throwable;)Z

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    instance-of v0, p0, Landroid/media/DeniedByServerException;

    .line 42
    if-eqz v0, :cond_3

    .line 44
    const/16 p0, 0x1777

    .line 46
    return p0

    .line 47
    :cond_3
    instance-of v0, p0, Landroidx/media3/exoplayer/drm/UnsupportedDrmException;

    .line 49
    if-eqz v0, :cond_4

    .line 51
    const/16 p0, 0x1771

    .line 53
    return p0

    .line 54
    :cond_4
    instance-of v0, p0, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$MissingSchemeDataException;

    .line 56
    if-eqz v0, :cond_5

    .line 58
    const/16 p0, 0x1773

    .line 60
    return p0

    .line 61
    :cond_5
    instance-of p0, p0, Landroidx/media3/exoplayer/drm/KeysExpiredException;

    .line 63
    if-eqz p0, :cond_6

    .line 65
    const/16 p0, 0x1778

    .line 67
    return p0

    .line 68
    :cond_6
    const/4 p0, 0x1

    .line 69
    if-ne p1, p0, :cond_7

    .line 71
    return v1

    .line 72
    :cond_7
    const/4 p0, 0x2

    .line 73
    if-ne p1, p0, :cond_8

    .line 75
    const/16 p0, 0x1774

    .line 77
    return p0

    .line 78
    :cond_8
    const/4 p0, 0x3

    .line 79
    if-ne p1, p0, :cond_9

    .line 81
    return v2

    .line 82
    :cond_9
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 84
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 87
    throw p0

    .line 88
    :cond_a
    :goto_0
    return v2
.end method

.method private static c(Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;I)Ljava/lang/String;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;->h:I

    .line 3
    const/16 v1, 0x133

    .line 5
    const/4 v2, 0x0

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    const/16 v1, 0x134

    .line 10
    if-ne v0, v1, :cond_1

    .line 12
    :cond_0
    const/4 v0, 0x5

    .line 13
    if-ge p1, v0, :cond_1

    .line 15
    iget-object p0, p0, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;->j:Ljava/util/Map;

    .line 17
    if-eqz p0, :cond_1

    .line 19
    const-string p1, "Location"

    .line 21
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Ljava/util/List;

    .line 27
    if-eqz p0, :cond_1

    .line 29
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_1

    .line 35
    const/4 p1, 0x0

    .line 36
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Ljava/lang/String;

    .line 42
    return-object p0

    .line 43
    :cond_1
    return-object v2
.end method

.method public static d(Ljava/lang/Throwable;)Z
    .locals 2
    .param p0    # Ljava/lang/Throwable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x22

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    instance-of v0, p0, Ljava/lang/NoSuchMethodError;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 20
    move-result-object p0

    .line 21
    const-string v0, "Landroid/media/NotProvisionedException;.<init>("

    .line 23
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_0

    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public static e(Ljava/lang/Throwable;)Z
    .locals 2
    .param p0    # Ljava/lang/Throwable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x22

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    instance-of v0, p0, Ljava/lang/NoSuchMethodError;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 20
    move-result-object p0

    .line 21
    const-string v0, "Landroid/media/ResourceBusyException;.<init>("

    .line 23
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_0

    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return p0
.end method
