.class final Landroidx/media3/extractor/heif/c;
.super Ljava/lang/Object;
.source "HeifSniffer.java"


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Landroidx/media3/extractor/t;Z)Z
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 3
    const/16 v1, 0x10

    .line 5
    invoke-direct {v0, v1}, Landroidx/media3/common/util/s0;-><init>(I)V

    .line 8
    const/4 v2, 0x1

    .line 9
    move v3, v2

    .line 10
    :cond_0
    :goto_0
    const/16 v4, 0x8

    .line 12
    invoke-virtual {v0, v4}, Landroidx/media3/common/util/s0;->f0(I)V

    .line 15
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 18
    move-result-object v5

    .line 19
    const/4 v6, 0x0

    .line 20
    invoke-interface {p0, v5, v6, v4, v2}, Landroidx/media3/extractor/t;->n([BIIZ)Z

    .line 23
    move-result v5

    .line 24
    if-nez v5, :cond_1

    .line 26
    return v6

    .line 27
    :cond_1
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->W()J

    .line 30
    move-result-wide v7

    .line 31
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->B()I

    .line 34
    move-result v5

    .line 35
    const-wide/16 v9, 0x1

    .line 37
    cmp-long v9, v7, v9

    .line 39
    if-nez v9, :cond_3

    .line 41
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 44
    move-result-object v7

    .line 45
    invoke-interface {p0, v7, v4, v4, v2}, Landroidx/media3/extractor/t;->n([BIIZ)Z

    .line 48
    move-result v7

    .line 49
    if-nez v7, :cond_2

    .line 51
    return v6

    .line 52
    :cond_2
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->b0()J

    .line 55
    move-result-wide v7

    .line 56
    move v9, v1

    .line 57
    goto :goto_1

    .line 58
    :cond_3
    move v9, v4

    .line 59
    :goto_1
    int-to-long v9, v9

    .line 60
    cmp-long v11, v7, v9

    .line 62
    if-gez v11, :cond_4

    .line 64
    return v6

    .line 65
    :cond_4
    sub-long/2addr v7, v9

    .line 66
    long-to-int v7, v7

    .line 67
    if-eqz v3, :cond_9

    .line 69
    const v3, 0x66747970

    .line 72
    if-ne v5, v3, :cond_8

    .line 74
    if-ge v7, v4, :cond_5

    .line 76
    goto :goto_2

    .line 77
    :cond_5
    const/4 v3, 0x4

    .line 78
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/s0;->f0(I)V

    .line 81
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 84
    move-result-object v4

    .line 85
    invoke-interface {p0, v4, v6, v3}, Landroidx/media3/extractor/t;->j([BII)V

    .line 88
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->B()I

    .line 91
    move-result v3

    .line 92
    const v4, 0x68656963

    .line 95
    if-eq v3, v4, :cond_6

    .line 97
    return v6

    .line 98
    :cond_6
    if-nez p1, :cond_7

    .line 100
    return v2

    .line 101
    :cond_7
    add-int/lit8 v7, v7, -0x4

    .line 103
    invoke-interface {p0, v7}, Landroidx/media3/extractor/t;->q(I)V

    .line 106
    move v3, v6

    .line 107
    goto :goto_0

    .line 108
    :cond_8
    :goto_2
    return v6

    .line 109
    :cond_9
    const v4, 0x6d707664

    .line 112
    if-ne v5, v4, :cond_a

    .line 114
    return v2

    .line 115
    :cond_a
    if-eqz v7, :cond_0

    .line 117
    invoke-interface {p0, v7}, Landroidx/media3/extractor/t;->q(I)V

    .line 120
    goto :goto_0
.end method
