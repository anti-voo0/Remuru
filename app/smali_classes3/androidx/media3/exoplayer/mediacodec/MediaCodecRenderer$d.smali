.class final Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;
.super Ljava/lang/Object;
.source "MediaCodecRenderer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "d"
.end annotation


# static fields
.field private static final g:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;


# instance fields
.field private final a:J

.field private final b:J

.field private final c:J

.field private final d:Landroidx/media3/common/util/b1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/common/util/b1<",
            "Landroidx/media3/common/m0;",
            ">;"
        }
    .end annotation
.end field

.field private e:Z

.field private f:J


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 3
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 13
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;-><init>(JJJ)V

    .line 21
    sput-object v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->g:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 23
    return-void
.end method

.method private constructor <init>(JJJ)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->a:J

    .line 4
    iput-wide p3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->b:J

    .line 5
    iput-wide p5, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->c:J

    .line 6
    new-instance p1, Landroidx/media3/common/util/b1;

    invoke-direct {p1}, Landroidx/media3/common/util/b1;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->d:Landroidx/media3/common/util/b1;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 7
    iput-wide p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->f:J

    return-void
.end method

.method synthetic constructor <init>(JJJLandroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p6}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;-><init>(JJJ)V

    return-void
.end method

.method static synthetic a()Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->g:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 3
    return-object v0
.end method

.method static synthetic b(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)Landroidx/media3/common/util/b1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->d:Landroidx/media3/common/util/b1;

    .line 3
    return-object p0
.end method

.method static synthetic c(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->c:J

    .line 3
    return-wide v0
.end method

.method static synthetic d(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->e:Z

    .line 3
    return p0
.end method

.method static synthetic e(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->e:Z

    .line 3
    return p1
.end method

.method static synthetic f(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->f:J

    .line 3
    return-wide v0
.end method

.method static synthetic g(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;J)J
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->f:J

    .line 3
    return-wide p1
.end method

.method static synthetic h(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->a:J

    .line 3
    return-wide v0
.end method

.method static synthetic i(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->b:J

    .line 3
    return-wide v0
.end method
