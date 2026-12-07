.class public Landroidx/media3/datasource/z;
.super Landroidx/media3/datasource/d;
.source "DefaultHttpDataSource.java"

# interfaces
.implements Landroidx/media3/datasource/HttpDataSource;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/datasource/z$c;,
        Landroidx/media3/datasource/z$b;
    }
.end annotation


# static fields
.field private static final A:I = 0x134

.field public static final v:I = 0x1f40
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field public static final w:I = 0x1f40
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field private static final x:Ljava/lang/String;

.field private static final y:I = 0x14

.field private static final z:I = 0x133


# instance fields
.field private final f:Z

.field private final g:Z

.field private final h:I

.field private final i:I

.field private final j:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final k:Landroidx/media3/datasource/HttpDataSource$c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final l:Landroidx/media3/datasource/HttpDataSource$c;

.field private final m:Lcom/google/common/base/k0;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/k0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final n:Z

.field private o:Landroidx/media3/datasource/v;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private p:Ljava/net/HttpURLConnection;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private q:Ljava/io/InputStream;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private r:Z

.field private s:I

.field private t:J

.field private u:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "DefaultHttpDataSource"

    sput-object v0, Landroidx/media3/datasource/z;->x:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IIZZLandroidx/media3/datasource/HttpDataSource$c;Lcom/google/common/base/k0;Z)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Landroidx/media3/datasource/HttpDataSource$c;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p7    # Lcom/google/common/base/k0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "IIZZ",
            "Landroidx/media3/datasource/HttpDataSource$c;",
            "Lcom/google/common/base/k0<",
            "Ljava/lang/String;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/datasource/d;-><init>(Z)V

    .line 3
    iput-object p1, p0, Landroidx/media3/datasource/z;->j:Ljava/lang/String;

    .line 4
    iput p2, p0, Landroidx/media3/datasource/z;->h:I

    .line 5
    iput p3, p0, Landroidx/media3/datasource/z;->i:I

    .line 6
    iput-boolean p4, p0, Landroidx/media3/datasource/z;->f:Z

    .line 7
    iput-boolean p5, p0, Landroidx/media3/datasource/z;->g:Z

    if-eqz p4, :cond_1

    if-nez p5, :cond_0

    goto :goto_0

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "crossProtocolRedirectsForceOriginal should not be set if allowCrossProtocolRedirects is true"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 9
    :cond_1
    :goto_0
    iput-object p6, p0, Landroidx/media3/datasource/z;->k:Landroidx/media3/datasource/HttpDataSource$c;

    .line 10
    iput-object p7, p0, Landroidx/media3/datasource/z;->m:Lcom/google/common/base/k0;

    .line 11
    new-instance p1, Landroidx/media3/datasource/HttpDataSource$c;

    invoke-direct {p1}, Landroidx/media3/datasource/HttpDataSource$c;-><init>()V

    iput-object p1, p0, Landroidx/media3/datasource/z;->l:Landroidx/media3/datasource/HttpDataSource$c;

    .line 12
    iput-boolean p8, p0, Landroidx/media3/datasource/z;->n:Z

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;IIZZLandroidx/media3/datasource/HttpDataSource$c;Lcom/google/common/base/k0;ZLandroidx/media3/datasource/z$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p8}, Landroidx/media3/datasource/z;-><init>(Ljava/lang/String;IIZZLandroidx/media3/datasource/HttpDataSource$c;Lcom/google/common/base/k0;Z)V

    return-void
.end method

.method private A(Ljava/net/URL;Ljava/lang/String;Landroidx/media3/datasource/v;)Ljava/net/URL;
    .locals 5
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x7d1

    .line 4
    if-eqz p2, :cond_4

    .line 6
    :try_start_0
    new-instance v2, Ljava/net/URL;

    .line 8
    invoke-direct {v2, p1, p2}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_1

    .line 11
    invoke-virtual {v2}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    .line 14
    move-result-object p2

    .line 15
    const-string v3, "https"

    .line 17
    invoke-virtual {v3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_1

    .line 23
    const-string v3, "http"

    .line 25
    invoke-virtual {v3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance p1, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    .line 34
    const-string v2, "Unsupported protocol redirect: "

    .line 36
    invoke-static {v2, p2}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 39
    move-result-object p2

    .line 40
    invoke-direct {p1, p2, p3, v1, v0}, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;-><init>(Ljava/lang/String;Landroidx/media3/datasource/v;II)V

    .line 43
    throw p1

    .line 44
    :cond_1
    :goto_0
    iget-boolean v3, p0, Landroidx/media3/datasource/z;->f:Z

    .line 46
    if-nez v3, :cond_3

    .line 48
    invoke-virtual {p1}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    move-result v3

    .line 56
    if-nez v3, :cond_3

    .line 58
    iget-boolean v3, p0, Landroidx/media3/datasource/z;->g:Z

    .line 60
    if-eqz v3, :cond_2

    .line 62
    :try_start_1
    new-instance v3, Ljava/net/URL;

    .line 64
    invoke-virtual {v2}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {p1}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {v2, p2, p1}, Ljava/lang/String;->replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 75
    move-result-object p1

    .line 76
    invoke-direct {v3, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/net/MalformedURLException; {:try_start_1 .. :try_end_1} :catch_0

    .line 79
    return-object v3

    .line 80
    :catch_0
    move-exception p1

    .line 81
    new-instance p2, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    .line 83
    invoke-direct {p2, p1, p3, v1, v0}, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;-><init>(Ljava/io/IOException;Landroidx/media3/datasource/v;II)V

    .line 86
    throw p2

    .line 87
    :cond_2
    new-instance v2, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    .line 89
    new-instance v3, Ljava/lang/StringBuilder;

    .line 91
    const-string v4, "Disallowed cross-protocol redirect ("

    .line 93
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 96
    invoke-virtual {p1}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    const-string p1, " to "

    .line 105
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    const-string p1, ")"

    .line 113
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    move-result-object p1

    .line 120
    invoke-direct {v2, p1, p3, v1, v0}, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;-><init>(Ljava/lang/String;Landroidx/media3/datasource/v;II)V

    .line 123
    throw v2

    .line 124
    :cond_3
    return-object v2

    .line 125
    :catch_1
    move-exception p1

    .line 126
    new-instance p2, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    .line 128
    invoke-direct {p2, p1, p3, v1, v0}, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;-><init>(Ljava/io/IOException;Landroidx/media3/datasource/v;II)V

    .line 131
    throw p2

    .line 132
    :cond_4
    new-instance p1, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    .line 134
    const-string p2, "Null location redirect"

    .line 136
    invoke-direct {p1, p2, p3, v1, v0}, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;-><init>(Ljava/lang/String;Landroidx/media3/datasource/v;II)V

    .line 139
    throw p1
.end method

.method private static B(Ljava/net/HttpURLConnection;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "Content-Encoding"

    .line 3
    invoke-virtual {p0, v0}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    const-string v0, "gzip"

    .line 9
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method private C(Landroidx/media3/datasource/v;)Ljava/net/HttpURLConnection;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v11, p1

    .line 5
    new-instance v1, Ljava/net/URL;

    .line 7
    iget-object v2, v11, Landroidx/media3/datasource/v;->a:Landroid/net/Uri;

    .line 9
    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 12
    move-result-object v2

    .line 13
    invoke-direct {v1, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 16
    iget v2, v11, Landroidx/media3/datasource/v;->c:I

    .line 18
    iget-object v3, v11, Landroidx/media3/datasource/v;->d:[B

    .line 20
    iget-wide v4, v11, Landroidx/media3/datasource/v;->g:J

    .line 22
    iget-wide v6, v11, Landroidx/media3/datasource/v;->h:J

    .line 24
    const/4 v12, 0x1

    .line 25
    invoke-virtual {v11, v12}, Landroidx/media3/datasource/v;->d(I)Z

    .line 28
    move-result v8

    .line 29
    iget-boolean v9, v0, Landroidx/media3/datasource/z;->f:Z

    .line 31
    if-nez v9, :cond_0

    .line 33
    iget-boolean v9, v0, Landroidx/media3/datasource/z;->g:Z

    .line 35
    if-nez v9, :cond_0

    .line 37
    iget-boolean v9, v0, Landroidx/media3/datasource/z;->n:Z

    .line 39
    if-nez v9, :cond_0

    .line 41
    const/4 v9, 0x1

    .line 42
    iget-object v10, v11, Landroidx/media3/datasource/v;->e:Ljava/util/Map;

    .line 44
    invoke-direct/range {v0 .. v10}, Landroidx/media3/datasource/z;->D(Ljava/net/URL;I[BJJZZLjava/util/Map;)Ljava/net/HttpURLConnection;

    .line 47
    move-result-object v1

    .line 48
    return-object v1

    .line 49
    :cond_0
    const/4 v0, 0x0

    .line 50
    :goto_0
    add-int/lit8 v13, v0, 0x1

    .line 52
    const/16 v9, 0x14

    .line 54
    if-gt v0, v9, :cond_7

    .line 56
    const/4 v9, 0x0

    .line 57
    iget-object v10, v11, Landroidx/media3/datasource/v;->e:Ljava/util/Map;

    .line 59
    move-object/from16 v0, p0

    .line 61
    invoke-direct/range {v0 .. v10}, Landroidx/media3/datasource/z;->D(Ljava/net/URL;I[BJJZZLjava/util/Map;)Ljava/net/HttpURLConnection;

    .line 64
    move-result-object v9

    .line 65
    invoke-virtual {v9}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 68
    move-result v10

    .line 69
    const-string v14, "Location"

    .line 71
    invoke-virtual {v9, v14}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    move-result-object v14

    .line 75
    const/16 v15, 0x12e

    .line 77
    if-eq v2, v12, :cond_1

    .line 79
    const/4 v12, 0x3

    .line 80
    if-ne v2, v12, :cond_2

    .line 82
    :cond_1
    const/16 v12, 0x12c

    .line 84
    if-eq v10, v12, :cond_6

    .line 86
    const/16 v12, 0x12d

    .line 88
    if-eq v10, v12, :cond_6

    .line 90
    if-eq v10, v15, :cond_6

    .line 92
    const/16 v12, 0x12f

    .line 94
    if-eq v10, v12, :cond_6

    .line 96
    const/16 v12, 0x133

    .line 98
    if-eq v10, v12, :cond_6

    .line 100
    const/16 v12, 0x134

    .line 102
    if-ne v10, v12, :cond_2

    .line 104
    goto :goto_2

    .line 105
    :cond_2
    const/4 v12, 0x2

    .line 106
    if-ne v2, v12, :cond_5

    .line 108
    const/16 v12, 0x12c

    .line 110
    if-eq v10, v12, :cond_3

    .line 112
    const/16 v12, 0x12d

    .line 114
    if-eq v10, v12, :cond_3

    .line 116
    if-eq v10, v15, :cond_3

    .line 118
    const/16 v12, 0x12f

    .line 120
    if-ne v10, v12, :cond_5

    .line 122
    :cond_3
    invoke-virtual {v9}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 125
    iget-boolean v9, v0, Landroidx/media3/datasource/z;->n:Z

    .line 127
    if-eqz v9, :cond_4

    .line 129
    if-ne v10, v15, :cond_4

    .line 131
    goto :goto_1

    .line 132
    :cond_4
    const/4 v3, 0x0

    .line 133
    const/4 v2, 0x1

    .line 134
    :goto_1
    invoke-direct {v0, v1, v14, v11}, Landroidx/media3/datasource/z;->A(Ljava/net/URL;Ljava/lang/String;Landroidx/media3/datasource/v;)Ljava/net/URL;

    .line 137
    move-result-object v1

    .line 138
    goto :goto_3

    .line 139
    :cond_5
    return-object v9

    .line 140
    :cond_6
    :goto_2
    invoke-virtual {v9}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 143
    invoke-direct {v0, v1, v14, v11}, Landroidx/media3/datasource/z;->A(Ljava/net/URL;Ljava/lang/String;Landroidx/media3/datasource/v;)Ljava/net/URL;

    .line 146
    move-result-object v1

    .line 147
    :goto_3
    move v0, v13

    .line 148
    const/4 v12, 0x1

    .line 149
    goto :goto_0

    .line 150
    :cond_7
    move-object/from16 v0, p0

    .line 152
    new-instance v1, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    .line 154
    new-instance v2, Ljava/net/NoRouteToHostException;

    .line 156
    const-string v3, "Too many redirects: "

    .line 158
    invoke-static {v3, v13}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 161
    move-result-object v3

    .line 162
    invoke-direct {v2, v3}, Ljava/net/NoRouteToHostException;-><init>(Ljava/lang/String;)V

    .line 165
    const/16 v3, 0x7d1

    .line 167
    const/4 v4, 0x1

    .line 168
    invoke-direct {v1, v2, v11, v3, v4}, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;-><init>(Ljava/io/IOException;Landroidx/media3/datasource/v;II)V

    .line 171
    throw v1
.end method

.method private D(Ljava/net/URL;I[BJJZZLjava/util/Map;)Ljava/net/HttpURLConnection;
    .locals 2
    .param p3    # [B
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            "I[BJJZZ",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/net/HttpURLConnection;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/datasource/z;->E(Ljava/net/URL;)Ljava/net/HttpURLConnection;

    .line 4
    move-result-object p1

    .line 5
    iget v0, p0, Landroidx/media3/datasource/z;->h:I

    .line 7
    invoke-virtual {p1, v0}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 10
    iget v0, p0, Landroidx/media3/datasource/z;->i:I

    .line 12
    invoke-virtual {p1, v0}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 15
    new-instance v0, Ljava/util/HashMap;

    .line 17
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 20
    iget-object v1, p0, Landroidx/media3/datasource/z;->k:Landroidx/media3/datasource/HttpDataSource$c;

    .line 22
    if-eqz v1, :cond_0

    .line 24
    invoke-virtual {v1}, Landroidx/media3/datasource/HttpDataSource$c;->c()Ljava/util/Map;

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 31
    :cond_0
    iget-object v1, p0, Landroidx/media3/datasource/z;->l:Landroidx/media3/datasource/HttpDataSource$c;

    .line 33
    invoke-virtual {v1}, Landroidx/media3/datasource/HttpDataSource$c;->c()Ljava/util/Map;

    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 40
    invoke-virtual {v0, p10}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 43
    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 46
    move-result-object p10

    .line 47
    invoke-interface {p10}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 50
    move-result-object p10

    .line 51
    :goto_0
    invoke-interface {p10}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_1

    .line 57
    invoke-interface {p10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Ljava/util/Map$Entry;

    .line 63
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 66
    move-result-object v1

    .line 67
    check-cast v1, Ljava/lang/String;

    .line 69
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Ljava/lang/String;

    .line 75
    invoke-virtual {p1, v1, v0}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    goto :goto_0

    .line 79
    :cond_1
    invoke-static {p4, p5, p6, p7}, Landroidx/media3/datasource/c1;->a(JJ)Ljava/lang/String;

    .line 82
    move-result-object p4

    .line 83
    if-eqz p4, :cond_2

    .line 85
    const-string p5, "Range"

    .line 87
    invoke-virtual {p1, p5, p4}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 90
    :cond_2
    iget-object p4, p0, Landroidx/media3/datasource/z;->j:Ljava/lang/String;

    .line 92
    if-eqz p4, :cond_3

    .line 94
    const-string p5, "User-Agent"

    .line 96
    invoke-virtual {p1, p5, p4}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 99
    :cond_3
    if-eqz p8, :cond_4

    .line 101
    const-string p4, "gzip"

    .line 103
    goto :goto_1

    .line 104
    :cond_4
    const-string p4, "identity"

    .line 106
    :goto_1
    const-string p5, "Accept-Encoding"

    .line 108
    invoke-virtual {p1, p5, p4}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    invoke-virtual {p1, p9}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 114
    if-eqz p3, :cond_5

    .line 116
    const/4 p4, 0x1

    .line 117
    goto :goto_2

    .line 118
    :cond_5
    const/4 p4, 0x0

    .line 119
    :goto_2
    invoke-virtual {p1, p4}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 122
    invoke-static {p2}, Landroidx/media3/datasource/v;->c(I)Ljava/lang/String;

    .line 125
    move-result-object p2

    .line 126
    invoke-virtual {p1, p2}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 129
    if-eqz p3, :cond_6

    .line 131
    array-length p2, p3

    .line 132
    invoke-virtual {p1, p2}, Ljava/net/HttpURLConnection;->setFixedLengthStreamingMode(I)V

    .line 135
    invoke-virtual {p1}, Ljava/net/URLConnection;->connect()V

    .line 138
    invoke-virtual {p1}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 141
    move-result-object p2

    .line 142
    invoke-virtual {p2, p3}, Ljava/io/OutputStream;->write([B)V

    .line 145
    invoke-virtual {p2}, Ljava/io/OutputStream;->close()V

    .line 148
    return-object p1

    .line 149
    :cond_6
    invoke-virtual {p1}, Ljava/net/URLConnection;->connect()V

    .line 152
    return-object p1
.end method

.method private F([BII)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-nez p3, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    iget-wide v0, p0, Landroidx/media3/datasource/z;->t:J

    .line 7
    const-wide/16 v2, -0x1

    .line 9
    cmp-long v2, v0, v2

    .line 11
    const/4 v3, -0x1

    .line 12
    if-eqz v2, :cond_2

    .line 14
    iget-wide v4, p0, Landroidx/media3/datasource/z;->u:J

    .line 16
    sub-long/2addr v0, v4

    .line 17
    const-wide/16 v4, 0x0

    .line 19
    cmp-long v2, v0, v4

    .line 21
    if-nez v2, :cond_1

    .line 23
    return v3

    .line 24
    :cond_1
    int-to-long v4, p3

    .line 25
    invoke-static {v4, v5, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 28
    move-result-wide v0

    .line 29
    long-to-int p3, v0

    .line 30
    :cond_2
    iget-object v0, p0, Landroidx/media3/datasource/z;->q:Ljava/io/InputStream;

    .line 32
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    invoke-virtual {v0, p1, p2, p3}, Ljava/io/InputStream;->read([BII)I

    .line 38
    move-result p1

    .line 39
    if-ne p1, v3, :cond_3

    .line 41
    return v3

    .line 42
    :cond_3
    iget-wide p2, p0, Landroidx/media3/datasource/z;->u:J

    .line 44
    int-to-long v0, p1

    .line 45
    add-long/2addr p2, v0

    .line 46
    iput-wide p2, p0, Landroidx/media3/datasource/z;->u:J

    .line 48
    invoke-virtual {p0, p1}, Landroidx/media3/datasource/d;->u(I)V

    .line 51
    return p1
.end method

.method private G(JLandroidx/media3/datasource/v;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v2, p1, v0

    .line 5
    if-nez v2, :cond_0

    .line 7
    goto :goto_1

    .line 8
    :cond_0
    const/16 v2, 0x1000

    .line 10
    new-array v3, v2, [B

    .line 12
    :goto_0
    cmp-long v4, p1, v0

    .line 14
    if-lez v4, :cond_3

    .line 16
    int-to-long v4, v2

    .line 17
    invoke-static {p1, p2, v4, v5}, Ljava/lang/Math;->min(JJ)J

    .line 20
    move-result-wide v4

    .line 21
    long-to-int v4, v4

    .line 22
    iget-object v5, p0, Landroidx/media3/datasource/z;->q:Ljava/io/InputStream;

    .line 24
    invoke-static {v5}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    const/4 v6, 0x0

    .line 28
    invoke-virtual {v5, v3, v6, v4}, Ljava/io/InputStream;->read([BII)I

    .line 31
    move-result v4

    .line 32
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 35
    move-result-object v5

    .line 36
    invoke-virtual {v5}, Ljava/lang/Thread;->isInterrupted()Z

    .line 39
    move-result v5

    .line 40
    const/4 v6, 0x1

    .line 41
    if-nez v5, :cond_2

    .line 43
    const/4 v5, -0x1

    .line 44
    if-eq v4, v5, :cond_1

    .line 46
    int-to-long v5, v4

    .line 47
    sub-long/2addr p1, v5

    .line 48
    invoke-virtual {p0, v4}, Landroidx/media3/datasource/d;->u(I)V

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    new-instance p1, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    .line 54
    const/16 p2, 0x7d8

    .line 56
    invoke-direct {p1, p3, p2, v6}, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;-><init>(Landroidx/media3/datasource/v;II)V

    .line 59
    throw p1

    .line 60
    :cond_2
    new-instance p1, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    .line 62
    new-instance p2, Ljava/io/InterruptedIOException;

    .line 64
    invoke-direct {p2}, Ljava/io/InterruptedIOException;-><init>()V

    .line 67
    const/16 v0, 0x7d0

    .line 69
    invoke-direct {p1, p2, p3, v0, v6}, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;-><init>(Ljava/io/IOException;Landroidx/media3/datasource/v;II)V

    .line 72
    throw p1

    .line 73
    :cond_3
    :goto_1
    return-void
.end method

.method private y()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/z;->p:Ljava/net/HttpURLConnection;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    :try_start_0
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->disconnect()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    return-void

    .line 9
    :catch_0
    move-exception v0

    .line 10
    const-string v1, "DefaultHttpDataSource"

    .line 12
    const-string v2, "Unexpected error while disconnecting"

    .line 14
    invoke-static {v1, v2, v0}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 17
    :cond_0
    return-void
.end method

.method private static z()J
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 4
    move-result-object v0

    .line 5
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    const/16 v2, 0x24

    .line 9
    if-ge v1, v2, :cond_0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->getId()J

    .line 14
    move-result-wide v0

    .line 15
    return-wide v0

    .line 16
    :cond_0
    invoke-static {v0}, Landroidx/media3/datasource/y;->a(Ljava/lang/Thread;)J

    .line 19
    move-result-wide v0

    .line 20
    return-wide v0
.end method


# virtual methods
.method E(Ljava/net/URL;)Ljava/net/HttpURLConnection;
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/net/HttpURLConnection;

    .line 7
    return-object p1
.end method

.method public a(Landroidx/media3/datasource/v;)J
    .locals 14
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/datasource/z;->o:Landroidx/media3/datasource/v;

    .line 3
    const-wide/16 v0, 0x0

    .line 5
    iput-wide v0, p0, Landroidx/media3/datasource/z;->u:J

    .line 7
    iput-wide v0, p0, Landroidx/media3/datasource/z;->t:J

    .line 9
    invoke-virtual {p0, p1}, Landroidx/media3/datasource/d;->w(Landroidx/media3/datasource/v;)V

    .line 12
    const/4 v2, 0x1

    .line 13
    :try_start_0
    invoke-static {}, Landroidx/media3/datasource/z;->z()J

    .line 16
    move-result-wide v3

    .line 17
    long-to-int v3, v3

    .line 18
    invoke-static {v3}, Landroid/net/TrafficStats;->setThreadStatsTag(I)V

    .line 21
    invoke-direct {p0, p1}, Landroidx/media3/datasource/z;->C(Landroidx/media3/datasource/v;)Ljava/net/HttpURLConnection;

    .line 24
    move-result-object v3

    .line 25
    iput-object v3, p0, Landroidx/media3/datasource/z;->p:Ljava/net/HttpURLConnection;

    .line 27
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 30
    move-result v4

    .line 31
    iput v4, p0, Landroidx/media3/datasource/z;->s:I

    .line 33
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->getResponseMessage()Ljava/lang/String;

    .line 36
    move-result-object v7
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3

    .line 37
    iget v4, p0, Landroidx/media3/datasource/z;->s:I

    .line 39
    const-string v5, "Content-Range"

    .line 41
    const/16 v6, 0xc8

    .line 43
    const-wide/16 v8, -0x1

    .line 45
    if-lt v4, v6, :cond_0

    .line 47
    const/16 v10, 0x12b

    .line 49
    if-le v4, v10, :cond_1

    .line 51
    :cond_0
    move-wide v10, v8

    .line 52
    goto/16 :goto_4

    .line 54
    :cond_1
    invoke-virtual {v3}, Ljava/net/URLConnection;->getContentType()Ljava/lang/String;

    .line 57
    move-result-object v4

    .line 58
    iget-object v7, p0, Landroidx/media3/datasource/z;->m:Lcom/google/common/base/k0;

    .line 60
    if-eqz v7, :cond_3

    .line 62
    invoke-interface {v7, v4}, Lcom/google/common/base/k0;->apply(Ljava/lang/Object;)Z

    .line 65
    move-result v7

    .line 66
    if-eqz v7, :cond_2

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-direct {p0}, Landroidx/media3/datasource/z;->y()V

    .line 72
    new-instance v0, Landroidx/media3/datasource/HttpDataSource$InvalidContentTypeException;

    .line 74
    invoke-direct {v0, v4, p1}, Landroidx/media3/datasource/HttpDataSource$InvalidContentTypeException;-><init>(Ljava/lang/String;Landroidx/media3/datasource/v;)V

    .line 77
    throw v0

    .line 78
    :cond_3
    :goto_0
    iget v4, p0, Landroidx/media3/datasource/z;->s:I

    .line 80
    if-ne v4, v6, :cond_4

    .line 82
    iget-wide v6, p1, Landroidx/media3/datasource/v;->g:J

    .line 84
    cmp-long v4, v6, v0

    .line 86
    if-eqz v4, :cond_4

    .line 88
    move-wide v0, v6

    .line 89
    :cond_4
    invoke-static {v3}, Landroidx/media3/datasource/z;->B(Ljava/net/HttpURLConnection;)Z

    .line 92
    move-result v4

    .line 93
    if-nez v4, :cond_7

    .line 95
    iget-wide v6, p1, Landroidx/media3/datasource/v;->h:J

    .line 97
    cmp-long v10, v6, v8

    .line 99
    if-eqz v10, :cond_5

    .line 101
    iput-wide v6, p0, Landroidx/media3/datasource/z;->t:J

    .line 103
    goto :goto_1

    .line 104
    :cond_5
    const-string v6, "Content-Length"

    .line 106
    invoke-virtual {v3, v6}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 109
    move-result-object v6

    .line 110
    invoke-virtual {v3, v5}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 113
    move-result-object v5

    .line 114
    invoke-static {v6, v5}, Landroidx/media3/datasource/c1;->b(Ljava/lang/String;Ljava/lang/String;)J

    .line 117
    move-result-wide v5

    .line 118
    cmp-long v7, v5, v8

    .line 120
    if-eqz v7, :cond_6

    .line 122
    sub-long v8, v5, v0

    .line 124
    :cond_6
    iput-wide v8, p0, Landroidx/media3/datasource/z;->t:J

    .line 126
    goto :goto_1

    .line 127
    :cond_7
    iget-wide v5, p1, Landroidx/media3/datasource/v;->h:J

    .line 129
    iput-wide v5, p0, Landroidx/media3/datasource/z;->t:J

    .line 131
    :goto_1
    const/16 v5, 0x7d0

    .line 133
    :try_start_1
    invoke-virtual {v3}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 136
    move-result-object v3

    .line 137
    iput-object v3, p0, Landroidx/media3/datasource/z;->q:Ljava/io/InputStream;

    .line 139
    if-eqz v4, :cond_8

    .line 141
    new-instance v3, Ljava/util/zip/GZIPInputStream;

    .line 143
    iget-object v4, p0, Landroidx/media3/datasource/z;->q:Ljava/io/InputStream;

    .line 145
    invoke-direct {v3, v4}, Ljava/util/zip/GZIPInputStream;-><init>(Ljava/io/InputStream;)V

    .line 148
    iput-object v3, p0, Landroidx/media3/datasource/z;->q:Ljava/io/InputStream;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 150
    goto :goto_2

    .line 151
    :catch_0
    move-exception v0

    .line 152
    goto :goto_3

    .line 153
    :cond_8
    :goto_2
    iput-boolean v2, p0, Landroidx/media3/datasource/z;->r:Z

    .line 155
    invoke-virtual {p0, p1}, Landroidx/media3/datasource/d;->x(Landroidx/media3/datasource/v;)V

    .line 158
    :try_start_2
    invoke-direct {p0, v0, v1, p1}, Landroidx/media3/datasource/z;->G(JLandroidx/media3/datasource/v;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 161
    iget-wide v0, p0, Landroidx/media3/datasource/z;->t:J

    .line 163
    return-wide v0

    .line 164
    :catch_1
    move-exception v0

    .line 165
    invoke-direct {p0}, Landroidx/media3/datasource/z;->y()V

    .line 168
    instance-of v1, v0, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    .line 170
    if-eqz v1, :cond_9

    .line 172
    check-cast v0, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    .line 174
    throw v0

    .line 175
    :cond_9
    new-instance v1, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    .line 177
    invoke-direct {v1, v0, p1, v5, v2}, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;-><init>(Ljava/io/IOException;Landroidx/media3/datasource/v;II)V

    .line 180
    throw v1

    .line 181
    :goto_3
    invoke-direct {p0}, Landroidx/media3/datasource/z;->y()V

    .line 184
    new-instance v1, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    .line 186
    invoke-direct {v1, v0, p1, v5, v2}, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;-><init>(Ljava/io/IOException;Landroidx/media3/datasource/v;II)V

    .line 189
    throw v1

    .line 190
    :goto_4
    invoke-virtual {v3}, Ljava/net/URLConnection;->getHeaderFields()Ljava/util/Map;

    .line 193
    move-result-object v9

    .line 194
    iget v4, p0, Landroidx/media3/datasource/z;->s:I

    .line 196
    const/16 v6, 0x1a0

    .line 198
    if-ne v4, v6, :cond_b

    .line 200
    invoke-virtual {v3, v5}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 203
    move-result-object v4

    .line 204
    invoke-static {v4}, Landroidx/media3/datasource/c1;->d(Ljava/lang/String;)J

    .line 207
    move-result-wide v4

    .line 208
    iget-wide v12, p1, Landroidx/media3/datasource/v;->g:J

    .line 210
    cmp-long v4, v12, v4

    .line 212
    if-nez v4, :cond_b

    .line 214
    iput-boolean v2, p0, Landroidx/media3/datasource/z;->r:Z

    .line 216
    invoke-virtual {p0, p1}, Landroidx/media3/datasource/d;->x(Landroidx/media3/datasource/v;)V

    .line 219
    iget-wide v2, p1, Landroidx/media3/datasource/v;->h:J

    .line 221
    cmp-long p1, v2, v10

    .line 223
    if-eqz p1, :cond_a

    .line 225
    return-wide v2

    .line 226
    :cond_a
    return-wide v0

    .line 227
    :cond_b
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    .line 230
    move-result-object v0

    .line 231
    if-eqz v0, :cond_c

    .line 233
    :try_start_3
    invoke-static {v0}, Lcom/google/common/io/h;->u(Ljava/io/InputStream;)[B

    .line 236
    move-result-object v0

    .line 237
    goto :goto_5

    .line 238
    :cond_c
    sget-object v0, Landroidx/media3/common/util/r1;->f:[B
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    .line 240
    :goto_5
    move-object v11, v0

    .line 241
    goto :goto_6

    .line 242
    :catch_2
    sget-object v0, Landroidx/media3/common/util/r1;->f:[B

    .line 244
    goto :goto_5

    .line 245
    :goto_6
    invoke-direct {p0}, Landroidx/media3/datasource/z;->y()V

    .line 248
    iget v0, p0, Landroidx/media3/datasource/z;->s:I

    .line 250
    if-ne v0, v6, :cond_d

    .line 252
    new-instance v0, Landroidx/media3/datasource/DataSourceException;

    .line 254
    const/16 v1, 0x7d8

    .line 256
    invoke-direct {v0, v1}, Landroidx/media3/datasource/DataSourceException;-><init>(I)V

    .line 259
    :goto_7
    move-object v8, v0

    .line 260
    goto :goto_8

    .line 261
    :cond_d
    const/4 v0, 0x0

    .line 262
    goto :goto_7

    .line 263
    :goto_8
    new-instance v5, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    .line 265
    iget v6, p0, Landroidx/media3/datasource/z;->s:I

    .line 267
    move-object v10, p1

    .line 268
    invoke-direct/range {v5 .. v11}, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;-><init>(ILjava/lang/String;Ljava/io/IOException;Ljava/util/Map;Landroidx/media3/datasource/v;[B)V

    .line 271
    throw v5

    .line 272
    :catch_3
    move-exception v0

    .line 273
    move-object v10, p1

    .line 274
    move-object p1, v0

    .line 275
    invoke-direct {p0}, Landroidx/media3/datasource/z;->y()V

    .line 278
    invoke-static {p1, v10, v2}, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;->c(Ljava/io/IOException;Landroidx/media3/datasource/v;I)Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    .line 281
    move-result-object p1

    .line 282
    throw p1
.end method

.method public b()Ljava/util/Map;
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/z;->p:Ljava/net/HttpURLConnection;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-static {}, Lcom/google/common/collect/m6;->r()Lcom/google/common/collect/m6;

    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v1, Landroidx/media3/datasource/z$c;

    .line 12
    invoke-virtual {v0}, Ljava/net/URLConnection;->getHeaderFields()Ljava/util/Map;

    .line 15
    move-result-object v0

    .line 16
    invoke-direct {v1, v0}, Landroidx/media3/datasource/z$c;-><init>(Ljava/util/Map;)V

    .line 19
    return-object v1
.end method

.method public close()V
    .locals 7
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    iget-object v2, p0, Landroidx/media3/datasource/z;->q:Ljava/io/InputStream;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    if-eqz v2, :cond_0

    .line 7
    :try_start_1
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    goto :goto_0

    .line 11
    :catchall_0
    move-exception v2

    .line 12
    goto :goto_1

    .line 13
    :catch_0
    move-exception v2

    .line 14
    :try_start_2
    new-instance v3, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    .line 16
    iget-object v4, p0, Landroidx/media3/datasource/z;->o:Landroidx/media3/datasource/v;

    .line 18
    invoke-static {v4}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    const/16 v5, 0x7d0

    .line 23
    const/4 v6, 0x3

    .line 24
    invoke-direct {v3, v2, v4, v5, v6}, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;-><init>(Ljava/io/IOException;Landroidx/media3/datasource/v;II)V

    .line 27
    throw v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    :cond_0
    :goto_0
    iput-object v1, p0, Landroidx/media3/datasource/z;->q:Ljava/io/InputStream;

    .line 30
    invoke-direct {p0}, Landroidx/media3/datasource/z;->y()V

    .line 33
    iget-boolean v2, p0, Landroidx/media3/datasource/z;->r:Z

    .line 35
    if-eqz v2, :cond_1

    .line 37
    iput-boolean v0, p0, Landroidx/media3/datasource/z;->r:Z

    .line 39
    invoke-virtual {p0}, Landroidx/media3/datasource/d;->v()V

    .line 42
    :cond_1
    iput-object v1, p0, Landroidx/media3/datasource/z;->p:Ljava/net/HttpURLConnection;

    .line 44
    iput-object v1, p0, Landroidx/media3/datasource/z;->o:Landroidx/media3/datasource/v;

    .line 46
    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    .line 49
    return-void

    .line 50
    :goto_1
    iput-object v1, p0, Landroidx/media3/datasource/z;->q:Ljava/io/InputStream;

    .line 52
    invoke-direct {p0}, Landroidx/media3/datasource/z;->y()V

    .line 55
    iget-boolean v3, p0, Landroidx/media3/datasource/z;->r:Z

    .line 57
    if-eqz v3, :cond_2

    .line 59
    iput-boolean v0, p0, Landroidx/media3/datasource/z;->r:Z

    .line 61
    invoke-virtual {p0}, Landroidx/media3/datasource/d;->v()V

    .line 64
    :cond_2
    iput-object v1, p0, Landroidx/media3/datasource/z;->p:Ljava/net/HttpURLConnection;

    .line 66
    iput-object v1, p0, Landroidx/media3/datasource/z;->o:Landroidx/media3/datasource/v;

    .line 68
    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    .line 71
    throw v2
.end method

.method public f()I
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/z;->p:Ljava/net/HttpURLConnection;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget v0, p0, Landroidx/media3/datasource/z;->s:I

    .line 7
    if-gtz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return v0

    .line 11
    :cond_1
    :goto_0
    const/4 v0, -0x1

    .line 12
    return v0
.end method

.method public getUri()Landroid/net/Uri;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/z;->p:Ljava/net/HttpURLConnection;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Ljava/net/URLConnection;->getURL()Ljava/net/URL;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/media3/datasource/z;->o:Landroidx/media3/datasource/v;

    .line 20
    if-eqz v0, :cond_1

    .line 22
    iget-object v0, v0, Landroidx/media3/datasource/v;->a:Landroid/net/Uri;

    .line 24
    return-object v0

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    return-object v0
.end method

.method public i()V
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/z;->l:Landroidx/media3/datasource/HttpDataSource$c;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/datasource/HttpDataSource$c;->a()V

    .line 6
    return-void
.end method

.method public l(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iget-object v0, p0, Landroidx/media3/datasource/z;->l:Landroidx/media3/datasource/HttpDataSource$c;

    .line 9
    invoke-virtual {v0, p1, p2}, Landroidx/media3/datasource/HttpDataSource$c;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    return-void
.end method

.method public read([BII)I
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/datasource/z;->F([BII)I

    .line 4
    move-result p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return p1

    .line 6
    :catch_0
    move-exception p1

    .line 7
    iget-object p2, p0, Landroidx/media3/datasource/z;->o:Landroidx/media3/datasource/v;

    .line 9
    invoke-static {p2}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    const/4 p3, 0x2

    .line 13
    invoke-static {p1, p2, p3}, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;->c(Ljava/io/IOException;Landroidx/media3/datasource/v;I)Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    .line 16
    move-result-object p1

    .line 17
    throw p1
.end method

.method public t(Ljava/lang/String;)V
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget-object v0, p0, Landroidx/media3/datasource/z;->l:Landroidx/media3/datasource/HttpDataSource$c;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/datasource/HttpDataSource$c;->d(Ljava/lang/String;)V

    .line 9
    return-void
.end method
