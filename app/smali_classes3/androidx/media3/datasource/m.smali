.class public final Landroidx/media3/datasource/m;
.super Landroidx/media3/datasource/d;
.source "DataSchemeDataSource.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field public static final j:Ljava/lang/String;


# instance fields
.field private f:Landroidx/media3/datasource/v;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private g:[B
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private h:I

.field private i:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "data"

    sput-object v0, Landroidx/media3/datasource/m;->j:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/datasource/d;-><init>(Z)V

    .line 5
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/datasource/v;)J
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/datasource/d;->w(Landroidx/media3/datasource/v;)V

    .line 4
    iput-object p1, p0, Landroidx/media3/datasource/m;->f:Landroidx/media3/datasource/v;

    .line 6
    iget-object v0, p1, Landroidx/media3/datasource/v;->a:Landroid/net/Uri;

    .line 8
    invoke-virtual {v0}, Landroid/net/Uri;->normalizeScheme()Landroid/net/Uri;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 15
    move-result-object v1

    .line 16
    const-string v2, "data"

    .line 18
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result v2

    .line 22
    const-string v3, "Unsupported scheme: %s"

    .line 24
    invoke-static {v2, v3, v1}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 27
    invoke-virtual {v0}, Landroid/net/Uri;->getSchemeSpecificPart()Ljava/lang/String;

    .line 30
    move-result-object v1

    .line 31
    const-string v2, ","

    .line 33
    invoke-static {v1, v2}, Landroidx/media3/common/util/r1;->z2(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 36
    move-result-object v1

    .line 37
    array-length v2, v1

    .line 38
    const/4 v3, 0x2

    .line 39
    const/4 v4, 0x0

    .line 40
    if-ne v2, v3, :cond_4

    .line 42
    const/4 v0, 0x1

    .line 43
    aget-object v0, v1, v0

    .line 45
    const/4 v2, 0x0

    .line 46
    aget-object v1, v1, v2

    .line 48
    const-string v3, ";base64"

    .line 50
    invoke-virtual {v1, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_0

    .line 56
    :try_start_0
    invoke-static {v0, v2}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 59
    move-result-object v1

    .line 60
    iput-object v1, p0, Landroidx/media3/datasource/m;->g:[B
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    goto :goto_0

    .line 63
    :catch_0
    move-exception p1

    .line 64
    new-instance v1, Ljava/lang/StringBuilder;

    .line 66
    const-string v2, "Error while parsing Base64 encoded string: "

    .line 68
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 71
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    move-result-object v0

    .line 78
    invoke-static {v0, p1}, Landroidx/media3/common/ParserException;->b(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 81
    move-result-object p1

    .line 82
    throw p1

    .line 83
    :cond_0
    sget-object v1, Ljava/nio/charset/StandardCharsets;->US_ASCII:Ljava/nio/charset/Charset;

    .line 85
    invoke-virtual {v1}, Ljava/nio/charset/Charset;->name()Ljava/lang/String;

    .line 88
    move-result-object v1

    .line 89
    invoke-static {v0, v1}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 92
    move-result-object v0

    .line 93
    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 98
    move-result-object v0

    .line 99
    iput-object v0, p0, Landroidx/media3/datasource/m;->g:[B

    .line 101
    :goto_0
    iget-wide v0, p1, Landroidx/media3/datasource/v;->g:J

    .line 103
    iget-object v2, p0, Landroidx/media3/datasource/m;->g:[B

    .line 105
    array-length v3, v2

    .line 106
    int-to-long v5, v3

    .line 107
    cmp-long v3, v0, v5

    .line 109
    if-gtz v3, :cond_3

    .line 111
    long-to-int v0, v0

    .line 112
    iput v0, p0, Landroidx/media3/datasource/m;->h:I

    .line 114
    array-length v1, v2

    .line 115
    sub-int/2addr v1, v0

    .line 116
    iput v1, p0, Landroidx/media3/datasource/m;->i:I

    .line 118
    iget-wide v2, p1, Landroidx/media3/datasource/v;->h:J

    .line 120
    const-wide/16 v4, -0x1

    .line 122
    cmp-long v0, v2, v4

    .line 124
    if-eqz v0, :cond_1

    .line 126
    int-to-long v0, v1

    .line 127
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 130
    move-result-wide v0

    .line 131
    long-to-int v0, v0

    .line 132
    iput v0, p0, Landroidx/media3/datasource/m;->i:I

    .line 134
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/media3/datasource/d;->x(Landroidx/media3/datasource/v;)V

    .line 137
    iget-wide v0, p1, Landroidx/media3/datasource/v;->h:J

    .line 139
    cmp-long p1, v0, v4

    .line 141
    if-eqz p1, :cond_2

    .line 143
    return-wide v0

    .line 144
    :cond_2
    iget p1, p0, Landroidx/media3/datasource/m;->i:I

    .line 146
    int-to-long v0, p1

    .line 147
    return-wide v0

    .line 148
    :cond_3
    iput-object v4, p0, Landroidx/media3/datasource/m;->g:[B

    .line 150
    new-instance p1, Landroidx/media3/datasource/DataSourceException;

    .line 152
    const/16 v0, 0x7d8

    .line 154
    invoke-direct {p1, v0}, Landroidx/media3/datasource/DataSourceException;-><init>(I)V

    .line 157
    throw p1

    .line 158
    :cond_4
    new-instance p1, Ljava/lang/StringBuilder;

    .line 160
    const-string v1, "Unexpected URI format: "

    .line 162
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 165
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 168
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 171
    move-result-object p1

    .line 172
    invoke-static {p1, v4}, Landroidx/media3/common/ParserException;->b(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 175
    move-result-object p1

    .line 176
    throw p1
.end method

.method public close()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/m;->g:[B

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    iput-object v1, p0, Landroidx/media3/datasource/m;->g:[B

    .line 8
    invoke-virtual {p0}, Landroidx/media3/datasource/d;->v()V

    .line 11
    :cond_0
    iput-object v1, p0, Landroidx/media3/datasource/m;->f:Landroidx/media3/datasource/v;

    .line 13
    return-void
.end method

.method public getUri()Landroid/net/Uri;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/m;->f:Landroidx/media3/datasource/v;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, v0, Landroidx/media3/datasource/v;->a:Landroid/net/Uri;

    .line 7
    return-object v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return-object v0
.end method

.method public read([BII)I
    .locals 2

    .prologue
    .line 1
    if-nez p3, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    iget v0, p0, Landroidx/media3/datasource/m;->i:I

    .line 7
    if-nez v0, :cond_1

    .line 9
    const/4 p1, -0x1

    .line 10
    return p1

    .line 11
    :cond_1
    invoke-static {p3, v0}, Ljava/lang/Math;->min(II)I

    .line 14
    move-result p3

    .line 15
    iget-object v0, p0, Landroidx/media3/datasource/m;->g:[B

    .line 17
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    iget v1, p0, Landroidx/media3/datasource/m;->h:I

    .line 22
    invoke-static {v0, v1, p1, p2, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 25
    iget p1, p0, Landroidx/media3/datasource/m;->h:I

    .line 27
    add-int/2addr p1, p3

    .line 28
    iput p1, p0, Landroidx/media3/datasource/m;->h:I

    .line 30
    iget p1, p0, Landroidx/media3/datasource/m;->i:I

    .line 32
    sub-int/2addr p1, p3

    .line 33
    iput p1, p0, Landroidx/media3/datasource/m;->i:I

    .line 35
    invoke-virtual {p0, p3}, Landroidx/media3/datasource/d;->u(I)V

    .line 38
    return p3
.end method
