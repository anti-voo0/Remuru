.class public Landroidx/media3/exoplayer/b4;
.super Ljava/lang/Object;
.source "MediaExtractorCompatInternal.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/b4$e;,
        Landroidx/media3/exoplayer/b4$c;,
        Landroidx/media3/exoplayer/b4$b;,
        Landroidx/media3/exoplayer/b4$d;
    }
.end annotation


# static fields
.field private static final u:J = 0x2710L

.field private static final v:Ljava/lang/String;


# instance fields
.field private final a:Landroidx/media3/exoplayer/source/e1;

.field private final b:Landroidx/media3/datasource/o$a;

.field private final c:Landroidx/media3/extractor/q0;

.field private final d:Landroidx/media3/exoplayer/upstream/b;

.field private final e:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/b4$d;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/media3/exoplayer/b4$c;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Landroidx/media3/exoplayer/b4$e;

.field private final h:Landroidx/media3/exoplayer/s3;

.field private final i:Landroidx/media3/decoder/DecoderInputBuffer;

.field private final j:Landroidx/media3/decoder/DecoderInputBuffer;

.field private final k:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private l:Z

.field private m:J

.field private n:Landroidx/media3/datasource/o;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private o:Landroidx/media3/extractor/t0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private p:Landroidx/media3/extractor/s0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private q:Z

.field private r:I

.field private s:Ljava/util/Map;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private t:Landroid/media/metrics/LogSessionId;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "MediaExtractorCompatInt"

    sput-object v0, Landroidx/media3/exoplayer/b4;->v:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/source/e1;Landroidx/media3/datasource/o$a;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/b4;->a:Landroidx/media3/exoplayer/source/e1;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/b4;->b:Landroidx/media3/datasource/o$a;

    .line 8
    new-instance p1, Landroidx/media3/extractor/q0;

    .line 10
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 13
    iput-object p1, p0, Landroidx/media3/exoplayer/b4;->c:Landroidx/media3/extractor/q0;

    .line 15
    new-instance p1, Landroidx/media3/exoplayer/upstream/i;

    .line 17
    const/4 p2, 0x1

    .line 18
    const/high16 v0, 0x10000

    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-direct {p1, p2, v0, v1}, Landroidx/media3/exoplayer/upstream/i;-><init>(ZII)V

    .line 24
    iput-object p1, p0, Landroidx/media3/exoplayer/b4;->d:Landroidx/media3/exoplayer/upstream/b;

    .line 26
    new-instance p1, Ljava/util/ArrayList;

    .line 28
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 31
    iput-object p1, p0, Landroidx/media3/exoplayer/b4;->e:Ljava/util/ArrayList;

    .line 33
    new-instance p1, Landroid/util/SparseArray;

    .line 35
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 38
    iput-object p1, p0, Landroidx/media3/exoplayer/b4;->f:Landroid/util/SparseArray;

    .line 40
    new-instance p1, Landroidx/media3/exoplayer/b4$e;

    .line 42
    invoke-direct {p1}, Landroidx/media3/exoplayer/b4$e;-><init>()V

    .line 45
    iput-object p1, p0, Landroidx/media3/exoplayer/b4;->g:Landroidx/media3/exoplayer/b4$e;

    .line 47
    new-instance p1, Landroidx/media3/exoplayer/s3;

    .line 49
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 52
    iput-object p1, p0, Landroidx/media3/exoplayer/b4;->h:Landroidx/media3/exoplayer/s3;

    .line 54
    invoke-static {}, Landroidx/media3/decoder/DecoderInputBuffer;->t()Landroidx/media3/decoder/DecoderInputBuffer;

    .line 57
    move-result-object p1

    .line 58
    iput-object p1, p0, Landroidx/media3/exoplayer/b4;->i:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 60
    new-instance p1, Landroidx/media3/decoder/DecoderInputBuffer;

    .line 62
    const/4 p2, 0x2

    .line 63
    invoke-direct {p1, p2, v1}, Landroidx/media3/decoder/DecoderInputBuffer;-><init>(II)V

    .line 66
    iput-object p1, p0, Landroidx/media3/exoplayer/b4;->j:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 68
    new-instance p1, Ljava/util/HashSet;

    .line 70
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 73
    iput-object p1, p0, Landroidx/media3/exoplayer/b4;->k:Ljava/util/Set;

    .line 75
    return-void
.end method

.method private A(Landroidx/media3/decoder/DecoderInputBuffer;)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->e:Ljava/util/ArrayList;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/b4;->g:Landroidx/media3/exoplayer/b4$e;

    .line 5
    invoke-virtual {v1}, Landroidx/media3/exoplayer/b4$e;->e()Landroidx/media3/exoplayer/b4$e$a;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    iget v1, v1, Landroidx/media3/exoplayer/b4$e$a;->c:I

    .line 14
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Landroidx/media3/exoplayer/b4$d;

    .line 20
    iget-object v0, v0, Landroidx/media3/exoplayer/b4$d;->a:Landroidx/media3/exoplayer/b4$c;

    .line 22
    iget-object v1, p0, Landroidx/media3/exoplayer/b4;->h:Landroidx/media3/exoplayer/s3;

    .line 24
    const/4 v2, 0x1

    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-virtual {v0, v1, p1, v2, v3}, Landroidx/media3/exoplayer/source/p1;->X(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;IZ)I

    .line 29
    move-result v1

    .line 30
    const/4 v4, -0x5

    .line 31
    if-ne v1, v4, :cond_0

    .line 33
    iget-object v1, p0, Landroidx/media3/exoplayer/b4;->h:Landroidx/media3/exoplayer/s3;

    .line 35
    invoke-virtual {v0, v1, p1, v2, v3}, Landroidx/media3/exoplayer/source/p1;->X(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;IZ)I

    .line 38
    move-result v1

    .line 39
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/b4;->h:Landroidx/media3/exoplayer/s3;

    .line 41
    invoke-virtual {p1}, Landroidx/media3/exoplayer/s3;->a()V

    .line 44
    const/4 p1, -0x4

    .line 45
    if-ne v1, p1, :cond_1

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    move v2, v3

    .line 49
    :goto_0
    invoke-static {v2}, Lcom/google/common/base/j0;->g0(Z)V

    .line 52
    return-void
.end method

.method private B(Landroid/media/MediaCodec$CryptoInfo;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->j:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 3
    iget-object v0, v0, Landroidx/media3/decoder/DecoderInputBuffer;->c:Landroidx/media3/decoder/c;

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-virtual {v0}, Landroidx/media3/decoder/c;->a()Landroid/media/MediaCodec$CryptoInfo;

    .line 11
    move-result-object v0

    .line 12
    iget v1, v0, Landroid/media/MediaCodec$CryptoInfo;->numSubSamples:I

    .line 14
    iput v1, p1, Landroid/media/MediaCodec$CryptoInfo;->numSubSamples:I

    .line 16
    iget-object v1, v0, Landroid/media/MediaCodec$CryptoInfo;->numBytesOfClearData:[I

    .line 18
    iput-object v1, p1, Landroid/media/MediaCodec$CryptoInfo;->numBytesOfClearData:[I

    .line 20
    iget-object v1, v0, Landroid/media/MediaCodec$CryptoInfo;->numBytesOfEncryptedData:[I

    .line 22
    iput-object v1, p1, Landroid/media/MediaCodec$CryptoInfo;->numBytesOfEncryptedData:[I

    .line 24
    iget-object v1, v0, Landroid/media/MediaCodec$CryptoInfo;->key:[B

    .line 26
    iput-object v1, p1, Landroid/media/MediaCodec$CryptoInfo;->key:[B

    .line 28
    iget-object v1, v0, Landroid/media/MediaCodec$CryptoInfo;->iv:[B

    .line 30
    iput-object v1, p1, Landroid/media/MediaCodec$CryptoInfo;->iv:[B

    .line 32
    iget v0, v0, Landroid/media/MediaCodec$CryptoInfo;->mode:I

    .line 34
    iput v0, p1, Landroid/media/MediaCodec$CryptoInfo;->mode:I

    .line 36
    return-void
.end method

.method private C(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;)V
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/b4;->l:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    xor-int/2addr v0, v1

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    iput-boolean v1, p0, Landroidx/media3/exoplayer/b4;->l:Z

    .line 10
    iget-wide v2, p2, Landroidx/media3/datasource/v;->g:J

    .line 12
    iput-wide v2, p0, Landroidx/media3/exoplayer/b4;->m:J

    .line 14
    iput-object p1, p0, Landroidx/media3/exoplayer/b4;->n:Landroidx/media3/datasource/o;

    .line 16
    invoke-interface {p1, p2}, Landroidx/media3/datasource/o;->a(Landroidx/media3/datasource/v;)J

    .line 19
    move-result-wide v10

    .line 20
    iget-object v4, p0, Landroidx/media3/exoplayer/b4;->a:Landroidx/media3/exoplayer/source/e1;

    .line 22
    iget-object v5, p0, Landroidx/media3/exoplayer/b4;->n:Landroidx/media3/datasource/o;

    .line 24
    invoke-interface {v5}, Landroidx/media3/datasource/o;->getUri()Landroid/net/Uri;

    .line 27
    move-result-object v6

    .line 28
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    iget-object p1, p0, Landroidx/media3/exoplayer/b4;->n:Landroidx/media3/datasource/o;

    .line 33
    invoke-interface {p1}, Landroidx/media3/datasource/o;->b()Ljava/util/Map;

    .line 36
    move-result-object v7

    .line 37
    new-instance v12, Landroidx/media3/exoplayer/b4$b;

    .line 39
    const/4 p1, 0x0

    .line 40
    invoke-direct {v12, p0, p1}, Landroidx/media3/exoplayer/b4$b;-><init>(Landroidx/media3/exoplayer/b4;Landroidx/media3/exoplayer/b4$a;)V

    .line 43
    const-wide/16 v8, 0x0

    .line 45
    invoke-interface/range {v4 .. v12}, Landroidx/media3/exoplayer/source/e1;->b(Landroidx/media3/common/b0;Landroid/net/Uri;Ljava/util/Map;JJLandroidx/media3/extractor/u;)V

    .line 48
    move p2, v1

    .line 49
    :goto_0
    if-eqz p2, :cond_6

    .line 51
    const/4 p2, -0x1

    .line 52
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->a:Landroidx/media3/exoplayer/source/e1;

    .line 54
    iget-object v2, p0, Landroidx/media3/exoplayer/b4;->c:Landroidx/media3/extractor/q0;

    .line 56
    invoke-interface {v0, v2}, Landroidx/media3/exoplayer/source/e1;->f(Landroidx/media3/extractor/q0;)I

    .line 59
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    goto :goto_3

    .line 61
    :catch_0
    move-exception v0

    .line 62
    :goto_1
    move-object p1, v0

    .line 63
    goto :goto_2

    .line 64
    :catch_1
    move-exception v0

    .line 65
    goto :goto_1

    .line 66
    :goto_2
    move v0, p2

    .line 67
    :goto_3
    iget-boolean v2, p0, Landroidx/media3/exoplayer/b4;->q:Z

    .line 69
    if-eqz v2, :cond_1

    .line 71
    iget v2, p0, Landroidx/media3/exoplayer/b4;->r:I

    .line 73
    iget-object v3, p0, Landroidx/media3/exoplayer/b4;->f:Landroid/util/SparseArray;

    .line 75
    invoke-virtual {v3}, Landroid/util/SparseArray;->size()I

    .line 78
    move-result v3

    .line 79
    if-lt v2, v3, :cond_1

    .line 81
    iget-object v2, p0, Landroidx/media3/exoplayer/b4;->p:Landroidx/media3/extractor/s0;

    .line 83
    if-nez v2, :cond_0

    .line 85
    goto :goto_4

    .line 86
    :cond_0
    const/4 v2, 0x0

    .line 87
    goto :goto_5

    .line 88
    :cond_1
    :goto_4
    move v2, v1

    .line 89
    :goto_5
    if-nez p1, :cond_4

    .line 91
    if-eqz v2, :cond_2

    .line 93
    if-ne v0, p2, :cond_2

    .line 95
    goto :goto_6

    .line 96
    :cond_2
    if-ne v0, v1, :cond_3

    .line 98
    iget-object p2, p0, Landroidx/media3/exoplayer/b4;->c:Landroidx/media3/extractor/q0;

    .line 100
    iget-wide v3, p2, Landroidx/media3/extractor/q0;->a:J

    .line 102
    invoke-direct {p0, v3, v4}, Landroidx/media3/exoplayer/b4;->F(J)V

    .line 105
    :cond_3
    move p2, v2

    .line 106
    goto :goto_0

    .line 107
    :cond_4
    :goto_6
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b4;->E()V

    .line 110
    if-eqz p1, :cond_5

    .line 112
    const-string p2, "Exception encountered while parsing input media."

    .line 114
    goto :goto_7

    .line 115
    :cond_5
    const-string p2, "Reached end of input before preparation completed."

    .line 117
    :goto_7
    invoke-static {p2, p1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 120
    move-result-object p1

    .line 121
    throw p1

    .line 122
    :cond_6
    return-void
.end method

.method private F(J)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/media3/exoplayer/b4;->n:Landroidx/media3/datasource/o;

    .line 3
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-interface {v1}, Landroidx/media3/datasource/o;->getUri()Landroid/net/Uri;

    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    invoke-static {v1}, Landroidx/media3/datasource/u;->a(Landroidx/media3/datasource/o;)V

    .line 16
    iget-wide v3, p0, Landroidx/media3/exoplayer/b4;->m:J

    .line 18
    add-long/2addr v3, p1

    .line 19
    invoke-direct {p0, v2, v3, v4}, Landroidx/media3/exoplayer/b4;->j(Landroid/net/Uri;J)Landroidx/media3/datasource/v;

    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v1, v0}, Landroidx/media3/datasource/o;->a(Landroidx/media3/datasource/v;)J

    .line 26
    move-result-wide v3

    .line 27
    const-wide/16 v5, -0x1

    .line 29
    cmp-long v0, v3, v5

    .line 31
    if-eqz v0, :cond_0

    .line 33
    add-long/2addr v3, p1

    .line 34
    :cond_0
    move-wide v6, v3

    .line 35
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->a:Landroidx/media3/exoplayer/source/e1;

    .line 37
    invoke-interface {v1}, Landroidx/media3/datasource/o;->b()Ljava/util/Map;

    .line 40
    move-result-object v3

    .line 41
    new-instance v8, Landroidx/media3/exoplayer/b4$b;

    .line 43
    const/4 v4, 0x0

    .line 44
    invoke-direct {v8, p0, v4}, Landroidx/media3/exoplayer/b4$b;-><init>(Landroidx/media3/exoplayer/b4;Landroidx/media3/exoplayer/b4$a;)V

    .line 47
    move-wide v4, p1

    .line 48
    invoke-interface/range {v0 .. v8}, Landroidx/media3/exoplayer/source/e1;->b(Landroidx/media3/common/b0;Landroid/net/Uri;Ljava/util/Map;JJLandroidx/media3/extractor/u;)V

    .line 51
    return-void
.end method

.method private R()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->g:Landroidx/media3/exoplayer/b4$e;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4$e;->f()Landroidx/media3/exoplayer/b4$e$a;

    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Landroidx/media3/exoplayer/b4$e$a;->c:I

    .line 9
    iget-object v1, p0, Landroidx/media3/exoplayer/b4;->e:Ljava/util/ArrayList;

    .line 11
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/media3/exoplayer/b4$d;

    .line 17
    iget-boolean v1, v0, Landroidx/media3/exoplayer/b4$d;->b:Z

    .line 19
    if-nez v1, :cond_0

    .line 21
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4$d;->c()V

    .line 24
    :cond_0
    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/b4;)Landroid/util/SparseArray;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/b4;->f:Landroid/util/SparseArray;

    .line 3
    return-object p0
.end method

.method static synthetic b(Landroidx/media3/exoplayer/b4;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/b4;->q:Z

    .line 3
    return p0
.end method

.method static synthetic c(Landroidx/media3/exoplayer/b4;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/b4;->q:Z

    .line 3
    return p1
.end method

.method static synthetic d(Landroidx/media3/exoplayer/b4;)Landroidx/media3/exoplayer/upstream/b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/b4;->d:Landroidx/media3/exoplayer/upstream/b;

    .line 3
    return-object p0
.end method

.method static synthetic e(Landroidx/media3/exoplayer/b4;Landroidx/media3/extractor/s0;)Landroidx/media3/extractor/s0;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/b4;->p:Landroidx/media3/extractor/s0;

    .line 3
    return-object p1
.end method

.method static synthetic f(Landroidx/media3/exoplayer/b4;Landroidx/media3/exoplayer/b4$c;Landroidx/media3/common/m0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/b4;->z(Landroidx/media3/exoplayer/b4$c;Landroidx/media3/common/m0;)V

    .line 4
    return-void
.end method

.method static synthetic g(Landroidx/media3/exoplayer/b4;)Landroidx/media3/exoplayer/b4$e;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/b4;->g:Landroidx/media3/exoplayer/b4$e;

    .line 3
    return-object p0
.end method

.method private i()Z
    .locals 8
    .annotation runtime Lxc/e;
        expression = {
            "sampleMetadataQueue.peekFirst()"
        }
        result = true
    .end annotation

    .prologue
    .line 1
    const-string v0, "Treating exception as the end of input."

    .line 3
    const-string v1, "MediaExtractorCompatInt"

    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/b4;->y()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2

    .line 9
    move v3, v2

    .line 10
    :cond_0
    :goto_0
    iget-object v4, p0, Landroidx/media3/exoplayer/b4;->g:Landroidx/media3/exoplayer/b4$e;

    .line 12
    invoke-virtual {v4}, Landroidx/media3/exoplayer/b4$e;->c()Z

    .line 15
    move-result v4

    .line 16
    const/4 v5, 0x1

    .line 17
    if-nez v4, :cond_2

    .line 19
    iget-object v4, p0, Landroidx/media3/exoplayer/b4;->k:Ljava/util/Set;

    .line 21
    iget-object v6, p0, Landroidx/media3/exoplayer/b4;->g:Landroidx/media3/exoplayer/b4$e;

    .line 23
    invoke-virtual {v6}, Landroidx/media3/exoplayer/b4$e;->e()Landroidx/media3/exoplayer/b4$e$a;

    .line 26
    move-result-object v6

    .line 27
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    iget v6, v6, Landroidx/media3/exoplayer/b4$e$a;->c:I

    .line 32
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    move-result-object v6

    .line 36
    invoke-interface {v4, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_1

    .line 42
    return v5

    .line 43
    :cond_1
    invoke-direct {p0}, Landroidx/media3/exoplayer/b4;->R()V

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    if-nez v3, :cond_4

    .line 49
    :try_start_1
    iget-object v4, p0, Landroidx/media3/exoplayer/b4;->a:Landroidx/media3/exoplayer/source/e1;

    .line 51
    iget-object v6, p0, Landroidx/media3/exoplayer/b4;->c:Landroidx/media3/extractor/q0;

    .line 53
    invoke-interface {v4, v6}, Landroidx/media3/exoplayer/source/e1;->f(Landroidx/media3/extractor/q0;)I

    .line 56
    move-result v4

    .line 57
    const/4 v6, -0x1

    .line 58
    if-ne v4, v6, :cond_3

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    if-ne v4, v5, :cond_0

    .line 63
    iget-object v4, p0, Landroidx/media3/exoplayer/b4;->c:Landroidx/media3/extractor/q0;

    .line 65
    iget-wide v6, v4, Landroidx/media3/extractor/q0;->a:J

    .line 67
    invoke-direct {p0, v6, v7}, Landroidx/media3/exoplayer/b4;->F(J)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_0

    .line 70
    goto :goto_0

    .line 71
    :catch_0
    move-exception v3

    .line 72
    goto :goto_1

    .line 73
    :catch_1
    move-exception v3

    .line 74
    :goto_1
    invoke-static {v1, v0, v3}, Landroidx/media3/common/util/c0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 77
    :goto_2
    move v3, v5

    .line 78
    goto :goto_0

    .line 79
    :cond_4
    return v2

    .line 80
    :catch_2
    move-exception v3

    .line 81
    invoke-static {v1, v0, v3}, Landroidx/media3/common/util/c0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 84
    return v2
.end method

.method private j(Landroid/net/Uri;J)Landroidx/media3/datasource/v;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/datasource/v$b;

    .line 3
    invoke-direct {v0}, Landroidx/media3/datasource/v$b;-><init>()V

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/datasource/v$b;->j(Landroid/net/Uri;)Landroidx/media3/datasource/v$b;

    .line 9
    invoke-virtual {v0, p2, p3}, Landroidx/media3/datasource/v$b;->i(J)Landroidx/media3/datasource/v$b;

    .line 12
    const/4 p1, 0x6

    .line 13
    invoke-virtual {v0, p1}, Landroidx/media3/datasource/v$b;->c(I)Landroidx/media3/datasource/v$b;

    .line 16
    iget-object p1, p0, Landroidx/media3/exoplayer/b4;->s:Ljava/util/Map;

    .line 18
    if-eqz p1, :cond_0

    .line 20
    invoke-virtual {v0, p1}, Landroidx/media3/datasource/v$b;->f(Ljava/util/Map;)Landroidx/media3/datasource/v$b;

    .line 23
    :cond_0
    invoke-virtual {v0}, Landroidx/media3/datasource/v$b;->a()Landroidx/media3/datasource/v;

    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method private y()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->o:Landroidx/media3/extractor/t0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    iget-object v1, p0, Landroidx/media3/exoplayer/b4;->a:Landroidx/media3/exoplayer/source/e1;

    .line 11
    iget-wide v2, v0, Landroidx/media3/extractor/t0;->b:J

    .line 13
    iget-wide v4, v0, Landroidx/media3/extractor/t0;->a:J

    .line 15
    invoke-interface {v1, v2, v3, v4, v5}, Landroidx/media3/exoplayer/source/e1;->a(JJ)V

    .line 18
    iget-wide v0, v0, Landroidx/media3/extractor/t0;->b:J

    .line 20
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/b4;->F(J)V

    .line 23
    const/4 v0, 0x0

    .line 24
    iput-object v0, p0, Landroidx/media3/exoplayer/b4;->o:Landroidx/media3/extractor/t0;

    .line 26
    return-void
.end method

.method private z(Landroidx/media3/exoplayer/b4$c;Landroidx/media3/common/m0;)V
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/b4;->r:I

    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, Landroidx/media3/exoplayer/b4;->r:I

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->e:Ljava/util/ArrayList;

    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    move-result v0

    .line 13
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/b4$c;->p0(I)V

    .line 16
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->e:Ljava/util/ArrayList;

    .line 18
    new-instance v2, Landroidx/media3/exoplayer/b4$d;

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-direct {v2, p1, v3, v4, v4}, Landroidx/media3/exoplayer/b4$d;-><init>(Landroidx/media3/exoplayer/b4$c;ZLjava/lang/String;Landroidx/media3/exoplayer/b4$a;)V

    .line 25
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 28
    invoke-static {p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->j(Landroidx/media3/common/m0;)Ljava/lang/String;

    .line 31
    move-result-object p2

    .line 32
    if-eqz p2, :cond_0

    .line 34
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->e:Ljava/util/ArrayList;

    .line 36
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 39
    move-result v0

    .line 40
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/b4$c;->o0(I)V

    .line 43
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->e:Ljava/util/ArrayList;

    .line 45
    new-instance v2, Landroidx/media3/exoplayer/b4$d;

    .line 47
    invoke-direct {v2, p1, v1, p2, v4}, Landroidx/media3/exoplayer/b4$d;-><init>(Landroidx/media3/exoplayer/b4$c;ZLjava/lang/String;Landroidx/media3/exoplayer/b4$a;)V

    .line 50
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    :cond_0
    return-void
.end method


# virtual methods
.method public D(Ljava/nio/ByteBuffer;I)I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/b4;->i()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 p1, -0x1

    .line 8
    return p1

    .line 9
    :cond_0
    invoke-virtual {p1, p2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 12
    invoke-virtual {p1}, Ljava/nio/Buffer;->capacity()I

    .line 15
    move-result v0

    .line 16
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 19
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->i:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 21
    iput-object p1, v0, Landroidx/media3/decoder/DecoderInputBuffer;->d:Ljava/nio/ByteBuffer;

    .line 23
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/b4;->A(Landroidx/media3/decoder/DecoderInputBuffer;)V

    .line 26
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 29
    invoke-virtual {p1, p2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 32
    iget-object p2, p0, Landroidx/media3/exoplayer/b4;->i:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 34
    const/4 v0, 0x0

    .line 35
    iput-object v0, p2, Landroidx/media3/decoder/DecoderInputBuffer;->d:Ljava/nio/ByteBuffer;

    .line 37
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 40
    move-result p1

    .line 41
    return p1
.end method

.method public E()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/b4;->f:Landroid/util/SparseArray;

    .line 4
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/b4;->f:Landroid/util/SparseArray;

    .line 12
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/media3/exoplayer/b4$c;

    .line 18
    invoke-virtual {v1}, Landroidx/media3/exoplayer/source/p1;->Y()V

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->f:Landroid/util/SparseArray;

    .line 26
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 29
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->a:Landroidx/media3/exoplayer/source/e1;

    .line 31
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/e1;->release()V

    .line 34
    const/4 v0, 0x0

    .line 35
    iput-object v0, p0, Landroidx/media3/exoplayer/b4;->o:Landroidx/media3/extractor/t0;

    .line 37
    iget-object v1, p0, Landroidx/media3/exoplayer/b4;->n:Landroidx/media3/datasource/o;

    .line 39
    invoke-static {v1}, Landroidx/media3/datasource/u;->a(Landroidx/media3/datasource/o;)V

    .line 42
    iput-object v0, p0, Landroidx/media3/exoplayer/b4;->n:Landroidx/media3/datasource/o;

    .line 44
    return-void
.end method

.method public G(JI)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->p:Landroidx/media3/extractor/s0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->k:Ljava/util/Set;

    .line 8
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-ne v0, v1, :cond_2

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->p:Landroidx/media3/extractor/s0;

    .line 17
    instance-of v2, v0, Landroidx/media3/extractor/z0;

    .line 19
    if-eqz v2, :cond_2

    .line 21
    check-cast v0, Landroidx/media3/extractor/z0;

    .line 23
    iget-object v2, p0, Landroidx/media3/exoplayer/b4;->e:Ljava/util/ArrayList;

    .line 25
    iget-object v3, p0, Landroidx/media3/exoplayer/b4;->k:Ljava/util/Set;

    .line 27
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 30
    move-result-object v3

    .line 31
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Ljava/lang/Integer;

    .line 37
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 40
    move-result v3

    .line 41
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Landroidx/media3/exoplayer/b4$d;

    .line 47
    iget-object v2, v2, Landroidx/media3/exoplayer/b4$d;->a:Landroidx/media3/exoplayer/b4$c;

    .line 49
    iget v2, v2, Landroidx/media3/exoplayer/b4$c;->O:I

    .line 51
    invoke-interface {v0, v2}, Landroidx/media3/extractor/z0;->e(I)Z

    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_1

    .line 57
    invoke-interface {v0, p1, p2, v2}, Landroidx/media3/extractor/z0;->i(JI)Landroidx/media3/extractor/s0$a;

    .line 60
    move-result-object v0

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    invoke-interface {v0, p1, p2}, Landroidx/media3/extractor/s0;->b(J)Landroidx/media3/extractor/s0$a;

    .line 65
    move-result-object v0

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->p:Landroidx/media3/extractor/s0;

    .line 69
    invoke-interface {v0, p1, p2}, Landroidx/media3/extractor/s0;->b(J)Landroidx/media3/extractor/s0$a;

    .line 72
    move-result-object v0

    .line 73
    :goto_0
    if-eqz p3, :cond_6

    .line 75
    if-eq p3, v1, :cond_5

    .line 77
    const/4 v1, 0x2

    .line 78
    if-ne p3, v1, :cond_4

    .line 80
    iget-object p3, v0, Landroidx/media3/extractor/s0$a;->b:Landroidx/media3/extractor/t0;

    .line 82
    iget-wide v1, p3, Landroidx/media3/extractor/t0;->a:J

    .line 84
    sub-long v1, p1, v1

    .line 86
    invoke-static {v1, v2}, Ljava/lang/Math;->abs(J)J

    .line 89
    move-result-wide v1

    .line 90
    iget-object p3, v0, Landroidx/media3/extractor/s0$a;->a:Landroidx/media3/extractor/t0;

    .line 92
    iget-wide v3, p3, Landroidx/media3/extractor/t0;->a:J

    .line 94
    sub-long/2addr p1, v3

    .line 95
    invoke-static {p1, p2}, Ljava/lang/Math;->abs(J)J

    .line 98
    move-result-wide p1

    .line 99
    cmp-long p1, v1, p1

    .line 101
    if-gez p1, :cond_3

    .line 103
    iget-object p1, v0, Landroidx/media3/extractor/s0$a;->b:Landroidx/media3/extractor/t0;

    .line 105
    goto :goto_1

    .line 106
    :cond_3
    iget-object p1, v0, Landroidx/media3/extractor/s0$a;->a:Landroidx/media3/extractor/t0;

    .line 108
    goto :goto_1

    .line 109
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 111
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 114
    throw p1

    .line 115
    :cond_5
    iget-object p1, v0, Landroidx/media3/extractor/s0$a;->b:Landroidx/media3/extractor/t0;

    .line 117
    goto :goto_1

    .line 118
    :cond_6
    iget-object p1, v0, Landroidx/media3/extractor/s0$a;->a:Landroidx/media3/extractor/t0;

    .line 120
    :goto_1
    iget-object p2, p0, Landroidx/media3/exoplayer/b4;->g:Landroidx/media3/exoplayer/b4$e;

    .line 122
    invoke-virtual {p2}, Landroidx/media3/exoplayer/b4$e;->b()V

    .line 125
    const/4 p2, 0x0

    .line 126
    move p3, p2

    .line 127
    :goto_2
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->f:Landroid/util/SparseArray;

    .line 129
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 132
    move-result v0

    .line 133
    if-ge p3, v0, :cond_7

    .line 135
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->f:Landroid/util/SparseArray;

    .line 137
    invoke-virtual {v0, p3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 140
    move-result-object v0

    .line 141
    check-cast v0, Landroidx/media3/exoplayer/b4$c;

    .line 143
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/source/p1;->b0(Z)V

    .line 146
    add-int/lit8 p3, p3, 0x1

    .line 148
    goto :goto_2

    .line 149
    :cond_7
    iput-object p1, p0, Landroidx/media3/exoplayer/b4;->o:Landroidx/media3/extractor/t0;

    .line 151
    return-void
.end method

.method public H(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->k:Ljava/util/Set;

    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 10
    return-void
.end method

.method public I(Landroid/content/Context;Landroid/net/Uri;Ljava/util/Map;)V
    .locals 1
    .param p3    # Ljava/util/Map;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p2}, Landroidx/media3/common/util/r1;->s1(Landroid/net/Uri;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p2}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/b4;->O(Ljava/lang/String;)V

    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 21
    move-result-object p1

    .line 22
    :try_start_0
    const-string v0, "r"

    .line 24
    invoke-virtual {p1, p2, v0}, Landroid/content/ContentResolver;->openAssetFileDescriptor(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/res/AssetFileDescriptor;

    .line 27
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    if-eqz p1, :cond_1

    .line 30
    :try_start_1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/b4;->J(Landroid/content/res/AssetFileDescriptor;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    :try_start_2
    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->close()V
    :try_end_2
    .catch Ljava/lang/SecurityException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/io/FileNotFoundException; {:try_start_2 .. :try_end_2} :catch_0

    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    :try_start_3
    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 41
    goto :goto_0

    .line 42
    :catchall_1
    move-exception p1

    .line 43
    :try_start_4
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 46
    :goto_0
    throw v0

    .line 47
    :cond_1
    if-eqz p1, :cond_2

    .line 49
    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->close()V
    :try_end_4
    .catch Ljava/lang/SecurityException; {:try_start_4 .. :try_end_4} :catch_0
    .catch Ljava/io/FileNotFoundException; {:try_start_4 .. :try_end_4} :catch_0

    .line 52
    :catch_0
    :cond_2
    invoke-virtual {p2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p0, p1, p3}, Landroidx/media3/exoplayer/b4;->P(Ljava/lang/String;Ljava/util/Map;)V

    .line 59
    return-void
.end method

.method public J(Landroid/content/res/AssetFileDescriptor;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->getDeclaredLength()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, -0x1

    .line 7
    cmp-long v0, v0, v2

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/b4;->M(Ljava/io/FileDescriptor;)V

    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->getStartOffset()J

    .line 26
    move-result-wide v2

    .line 27
    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->getDeclaredLength()J

    .line 30
    move-result-wide v4

    .line 31
    move-object v0, p0

    .line 32
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/b4;->N(Ljava/io/FileDescriptor;JJ)V

    .line 35
    return-void
.end method

.method public K(Landroid/media/MediaDataSource;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/datasource/d1;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, v1}, Landroidx/media3/datasource/d1;-><init>(Landroid/media/MediaDataSource;Z)V

    .line 7
    sget-object p1, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 9
    const-wide/16 v1, 0x0

    .line 11
    invoke-direct {p0, p1, v1, v2}, Landroidx/media3/exoplayer/b4;->j(Landroid/net/Uri;J)Landroidx/media3/datasource/v;

    .line 14
    move-result-object p1

    .line 15
    invoke-direct {p0, v0, p1}, Landroidx/media3/exoplayer/b4;->C(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;)V

    .line 18
    return-void
.end method

.method public L(Landroid/net/Uri;J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->b:Landroidx/media3/datasource/o$a;

    .line 3
    invoke-interface {v0}, Landroidx/media3/datasource/o$a;->a()Landroidx/media3/datasource/o;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/b4;->j(Landroid/net/Uri;J)Landroidx/media3/datasource/v;

    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p0, v0, p1}, Landroidx/media3/exoplayer/b4;->C(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;)V

    .line 14
    return-void
.end method

.method public M(Ljava/io/FileDescriptor;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-wide/16 v2, 0x0

    .line 3
    const-wide/16 v4, -0x1

    .line 5
    move-object v0, p0

    .line 6
    move-object v1, p1

    .line 7
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/b4;->N(Ljava/io/FileDescriptor;JJ)V

    .line 10
    return-void
.end method

.method public N(Ljava/io/FileDescriptor;JJ)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/datasource/c0;

    .line 3
    move-object v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move-wide v4, p4

    .line 6
    invoke-direct/range {v0 .. v5}, Landroidx/media3/datasource/c0;-><init>(Ljava/io/FileDescriptor;JJ)V

    .line 9
    sget-object p1, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 11
    const-wide/16 p2, 0x0

    .line 13
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/b4;->j(Landroid/net/Uri;J)Landroidx/media3/datasource/v;

    .line 16
    move-result-object p1

    .line 17
    invoke-direct {p0, v0, p1}, Landroidx/media3/exoplayer/b4;->C(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;)V

    .line 20
    return-void
.end method

.method public O(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/media3/exoplayer/b4;->P(Ljava/lang/String;Ljava/util/Map;)V

    .line 5
    return-void
.end method

.method public P(Ljava/lang/String;Ljava/util/Map;)V
    .locals 2
    .param p2    # Ljava/util/Map;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iput-object p2, p0, Landroidx/media3/exoplayer/b4;->s:Ljava/util/Map;

    .line 3
    iget-object p2, p0, Landroidx/media3/exoplayer/b4;->b:Landroidx/media3/datasource/o$a;

    .line 5
    invoke-interface {p2}, Landroidx/media3/datasource/o$a;->a()Landroidx/media3/datasource/o;

    .line 8
    move-result-object p2

    .line 9
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 12
    move-result-object p1

    .line 13
    const-wide/16 v0, 0x0

    .line 15
    invoke-direct {p0, p1, v0, v1}, Landroidx/media3/exoplayer/b4;->j(Landroid/net/Uri;J)Landroidx/media3/datasource/v;

    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p0, p2, p1}, Landroidx/media3/exoplayer/b4;->C(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;)V

    .line 22
    return-void
.end method

.method public Q(Landroid/media/metrics/LogSessionId;)V
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1f
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/media3/exoplayer/z3;->a()Landroid/media/metrics/LogSessionId;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/a4;->a(Landroid/media/metrics/LogSessionId;Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    iput-object p1, p0, Landroidx/media3/exoplayer/b4;->t:Landroid/media/metrics/LogSessionId;

    .line 13
    :cond_0
    return-void
.end method

.method public S(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->k:Ljava/util/Set;

    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 10
    return-void
.end method

.method public h()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/b4;->i()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 v0, 0x0

    .line 8
    return v0

    .line 9
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/b4;->R()V

    .line 12
    invoke-direct {p0}, Landroidx/media3/exoplayer/b4;->i()Z

    .line 15
    move-result v0

    .line 16
    return v0
.end method

.method public k()Landroidx/media3/exoplayer/upstream/b;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->d:Landroidx/media3/exoplayer/upstream/b;

    .line 3
    return-object v0
.end method

.method public l()J
    .locals 13

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/b4;->i()Z

    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 7
    if-nez v0, :cond_0

    .line 9
    return-wide v1

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    const-wide/high16 v3, -0x8000000000000000L

    .line 13
    move v5, v0

    .line 14
    move-wide v6, v3

    .line 15
    move-wide v8, v6

    .line 16
    :goto_0
    iget-object v10, p0, Landroidx/media3/exoplayer/b4;->e:Ljava/util/ArrayList;

    .line 18
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 21
    move-result v10

    .line 22
    if-ge v5, v10, :cond_1

    .line 24
    iget-object v10, p0, Landroidx/media3/exoplayer/b4;->e:Ljava/util/ArrayList;

    .line 26
    invoke-virtual {v10, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 29
    move-result-object v10

    .line 30
    check-cast v10, Landroidx/media3/exoplayer/b4$d;

    .line 32
    iget-object v10, v10, Landroidx/media3/exoplayer/b4$d;->a:Landroidx/media3/exoplayer/b4$c;

    .line 34
    invoke-virtual {v10}, Landroidx/media3/exoplayer/source/p1;->F()J

    .line 37
    move-result-wide v11

    .line 38
    invoke-static {v8, v9, v11, v12}, Ljava/lang/Math;->max(JJ)J

    .line 41
    move-result-wide v8

    .line 42
    invoke-virtual {v10}, Landroidx/media3/exoplayer/source/p1;->E()J

    .line 45
    move-result-wide v10

    .line 46
    invoke-static {v6, v7, v10, v11}, Ljava/lang/Math;->max(JJ)J

    .line 49
    move-result-wide v6

    .line 50
    add-int/lit8 v5, v5, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    cmp-long v5, v6, v3

    .line 55
    if-eqz v5, :cond_2

    .line 57
    const/4 v0, 0x1

    .line 58
    :cond_2
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 61
    cmp-long v0, v8, v6

    .line 63
    if-nez v0, :cond_3

    .line 65
    return-wide v1

    .line 66
    :cond_3
    cmp-long v0, v8, v3

    .line 68
    if-nez v0, :cond_4

    .line 70
    goto :goto_1

    .line 71
    :cond_4
    move-wide v1, v8

    .line 72
    :goto_1
    sub-long/2addr v6, v1

    .line 73
    const-wide/16 v0, 0x2710

    .line 75
    add-long/2addr v6, v0

    .line 76
    return-wide v6
.end method

.method public m()Landroidx/media3/common/DrmInitData;
    .locals 4
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/b4;->e:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/b4;->e:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/media3/exoplayer/b4$d;

    .line 18
    iget-object v2, p0, Landroidx/media3/exoplayer/b4;->h:Landroidx/media3/exoplayer/s3;

    .line 20
    iget-object v3, p0, Landroidx/media3/exoplayer/b4;->i:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 22
    invoke-static {v1, v2, v3}, Landroidx/media3/exoplayer/b4$d;->a(Landroidx/media3/exoplayer/b4$d;Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;)Landroidx/media3/common/m0;

    .line 25
    move-result-object v1

    .line 26
    iget-object v1, v1, Landroidx/media3/common/m0;->t:Landroidx/media3/common/DrmInitData;

    .line 28
    if-nez v1, :cond_0

    .line 30
    add-int/lit8 v0, v0, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-object v1

    .line 34
    :cond_1
    const/4 v0, 0x0

    .line 35
    return-object v0
.end method

.method public n()Landroid/media/metrics/LogSessionId;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1f
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->t:Landroid/media/metrics/LogSessionId;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-static {}, Landroidx/media3/exoplayer/z3;->a()Landroid/media/metrics/LogSessionId;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public o()Landroid/os/PersistableBundle;
    .locals 4
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/os/PersistableBundle;

    .line 3
    invoke-direct {v0}, Landroid/os/PersistableBundle;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/media3/exoplayer/b4;->a:Landroidx/media3/exoplayer/source/e1;

    .line 8
    invoke-interface {v1}, Landroidx/media3/exoplayer/source/e1;->d()Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    const-string v2, "android.media.mediaextractor.fmt"

    .line 16
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/b4;->e:Ljava/util/ArrayList;

    .line 21
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_1

    .line 27
    iget-object v1, p0, Landroidx/media3/exoplayer/b4;->e:Ljava/util/ArrayList;

    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Landroidx/media3/exoplayer/b4$d;

    .line 36
    iget-object v2, p0, Landroidx/media3/exoplayer/b4;->h:Landroidx/media3/exoplayer/s3;

    .line 38
    iget-object v3, p0, Landroidx/media3/exoplayer/b4;->i:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 40
    invoke-static {v1, v2, v3}, Landroidx/media3/exoplayer/b4$d;->a(Landroidx/media3/exoplayer/b4$d;Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;)Landroidx/media3/common/m0;

    .line 43
    move-result-object v1

    .line 44
    iget-object v1, v1, Landroidx/media3/common/m0;->o:Ljava/lang/String;

    .line 46
    if-eqz v1, :cond_1

    .line 48
    const-string v2, "android.media.mediaextractor.mime"

    .line 50
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    :cond_1
    iget-object v1, p0, Landroidx/media3/exoplayer/b4;->e:Ljava/util/ArrayList;

    .line 55
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 58
    move-result v1

    .line 59
    const-string v2, "android.media.mediaextractor.ntrk"

    .line 61
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 64
    return-object v0
.end method

.method public p()Ljava/util/Map;
    .locals 6
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/util/UUID;",
            "[B>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b4;->m()Landroidx/media3/common/DrmInitData;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return-object v1

    .line 9
    :cond_0
    new-instance v2, Ljava/util/HashMap;

    .line 11
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 14
    const/4 v3, 0x0

    .line 15
    :goto_0
    iget v4, v0, Landroidx/media3/common/DrmInitData;->d:I

    .line 17
    if-ge v3, v4, :cond_3

    .line 19
    invoke-virtual {v0, v3}, Landroidx/media3/common/DrmInitData;->k(I)Landroidx/media3/common/DrmInitData$SchemeData;

    .line 22
    move-result-object v4

    .line 23
    iget-object v4, v4, Landroidx/media3/common/DrmInitData$SchemeData;->e:[B

    .line 25
    if-nez v4, :cond_1

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    invoke-static {v4}, Landroidx/media3/extractor/mp4/u;->d([B)Landroidx/media3/extractor/mp4/u$a;

    .line 31
    move-result-object v4

    .line 32
    if-eqz v4, :cond_2

    .line 34
    iget-object v5, v4, Landroidx/media3/extractor/mp4/u$a;->a:Ljava/util/UUID;

    .line 36
    iget-object v4, v4, Landroidx/media3/extractor/mp4/u$a;->c:[B

    .line 38
    invoke-virtual {v2, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    :cond_2
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_3
    invoke-virtual {v2}, Ljava/util/HashMap;->isEmpty()Z

    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_4

    .line 50
    return-object v1

    .line 51
    :cond_4
    return-object v2
.end method

.method public q(Landroid/media/MediaCodec$CryptoInfo;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/b4;->i()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->g:Landroidx/media3/exoplayer/b4$e;

    .line 11
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4$e;->e()Landroidx/media3/exoplayer/b4$e$a;

    .line 14
    move-result-object v0

    .line 15
    iget v0, v0, Landroidx/media3/exoplayer/b4$e$a;->a:I

    .line 17
    and-int/lit8 v0, v0, 0x2

    .line 19
    if-eqz v0, :cond_1

    .line 21
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->j:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 23
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/b4;->A(Landroidx/media3/decoder/DecoderInputBuffer;)V

    .line 26
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/b4;->B(Landroid/media/MediaCodec$CryptoInfo;)V

    .line 29
    const/4 p1, 0x1

    .line 30
    return p1

    .line 31
    :cond_1
    return v1
.end method

.method public r()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/b4;->i()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->g:Landroidx/media3/exoplayer/b4$e;

    .line 11
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4$e;->e()Landroidx/media3/exoplayer/b4$e$a;

    .line 14
    move-result-object v0

    .line 15
    iget v0, v0, Landroidx/media3/exoplayer/b4$e$a;->a:I

    .line 17
    return v0
.end method

.method public s()J
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/b4;->i()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const-wide/16 v0, -0x1

    .line 9
    return-wide v0

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->j:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 12
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/b4;->A(Landroidx/media3/decoder/DecoderInputBuffer;)V

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->j:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 17
    iget-object v0, v0, Landroidx/media3/decoder/DecoderInputBuffer;->d:Ljava/nio/ByteBuffer;

    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 30
    int-to-long v0, v1

    .line 31
    return-wide v0
.end method

.method public t()J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/b4;->i()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const-wide/16 v0, -0x1

    .line 9
    return-wide v0

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->g:Landroidx/media3/exoplayer/b4$e;

    .line 12
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4$e;->e()Landroidx/media3/exoplayer/b4$e$a;

    .line 15
    move-result-object v0

    .line 16
    iget-wide v0, v0, Landroidx/media3/exoplayer/b4$e$a;->b:J

    .line 18
    return-wide v0
.end method

.method public u()I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/b4;->i()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->g:Landroidx/media3/exoplayer/b4$e;

    .line 11
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4$e;->e()Landroidx/media3/exoplayer/b4$e$a;

    .line 14
    move-result-object v0

    .line 15
    iget v0, v0, Landroidx/media3/exoplayer/b4$e$a;->c:I

    .line 17
    return v0
.end method

.method public v()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->e:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public w(I)Landroid/media/MediaFormat;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->e:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/media3/exoplayer/b4$d;

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/b4;->h:Landroidx/media3/exoplayer/s3;

    .line 11
    iget-object v1, p0, Landroidx/media3/exoplayer/b4;->i:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 13
    invoke-virtual {p1, v0, v1}, Landroidx/media3/exoplayer/b4$d;->b(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;)Landroid/media/MediaFormat;

    .line 16
    move-result-object v0

    .line 17
    iget-object p1, p1, Landroidx/media3/exoplayer/b4$d;->a:Landroidx/media3/exoplayer/b4$c;

    .line 19
    iget-wide v1, p1, Landroidx/media3/exoplayer/b4$c;->P:J

    .line 21
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 26
    cmp-long p1, v1, v3

    .line 28
    const-string v5, "durationUs"

    .line 30
    if-eqz p1, :cond_0

    .line 32
    invoke-virtual {v0, v5, v1, v2}, Landroid/media/MediaFormat;->setLong(Ljava/lang/String;J)V

    .line 35
    return-object v0

    .line 36
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/b4;->p:Landroidx/media3/extractor/s0;

    .line 38
    if-eqz p1, :cond_1

    .line 40
    invoke-interface {p1}, Landroidx/media3/extractor/s0;->k()J

    .line 43
    move-result-wide v1

    .line 44
    cmp-long p1, v1, v3

    .line 46
    if-eqz p1, :cond_1

    .line 48
    iget-object p1, p0, Landroidx/media3/exoplayer/b4;->p:Landroidx/media3/extractor/s0;

    .line 50
    invoke-interface {p1}, Landroidx/media3/extractor/s0;->k()J

    .line 53
    move-result-wide v1

    .line 54
    invoke-virtual {v0, v5, v1, v2}, Landroid/media/MediaFormat;->setLong(Ljava/lang/String;J)V

    .line 57
    :cond_1
    return-object v0
.end method

.method public x()Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b4;->l()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    cmp-long v0, v0, v2

    .line 9
    if-nez v0, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method
