.class final Landroidx/media3/exoplayer/b4$d;
.super Ljava/lang/Object;
.source "MediaExtractorCompatInternal.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/b4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "d"
.end annotation


# instance fields
.field public final a:Landroidx/media3/exoplayer/b4$c;

.field public final b:Z

.field public final c:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/b4$c;ZLjava/lang/String;)V
    .locals 0
    .param p3    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/b4$d;->a:Landroidx/media3/exoplayer/b4$c;

    .line 4
    iput-boolean p2, p0, Landroidx/media3/exoplayer/b4$d;->b:Z

    .line 5
    iput-object p3, p0, Landroidx/media3/exoplayer/b4$d;->c:Ljava/lang/String;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/b4$c;ZLjava/lang/String;Landroidx/media3/exoplayer/b4$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/b4$d;-><init>(Landroidx/media3/exoplayer/b4$c;ZLjava/lang/String;)V

    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/b4$d;Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;)Landroidx/media3/common/m0;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/b4$d;->d(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;)Landroidx/media3/common/m0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private d(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;)Landroidx/media3/common/m0;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/exoplayer/s3;->a()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/b4$d;->a:Landroidx/media3/exoplayer/b4$c;

    .line 6
    const/4 v1, 0x2

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, p1, p2, v1, v2}, Landroidx/media3/exoplayer/source/p1;->X(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;IZ)I

    .line 11
    iget-object p2, p1, Landroidx/media3/exoplayer/s3;->b:Landroidx/media3/common/m0;

    .line 13
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-virtual {p1}, Landroidx/media3/exoplayer/s3;->a()V

    .line 19
    return-object p2
.end method


# virtual methods
.method public b(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;)Landroid/media/MediaFormat;
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/b4$d;->d(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;)Landroidx/media3/common/m0;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Landroidx/media3/common/util/g0;->b(Landroidx/media3/common/m0;)Landroid/media/MediaFormat;

    .line 8
    move-result-object p2

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/b4$d;->c:Ljava/lang/String;

    .line 11
    if-eqz v0, :cond_1

    .line 13
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 15
    const/16 v1, 0x1d

    .line 17
    if-lt v0, v1, :cond_0

    .line 19
    const-string v0, "codecs-string"

    .line 21
    invoke-static {p2, v0}, Landroidx/media3/exoplayer/c4;->a(Landroid/media/MediaFormat;Ljava/lang/String;)V

    .line 24
    :cond_0
    const-string v0, "mime"

    .line 26
    iget-object v1, p0, Landroidx/media3/exoplayer/b4$d;->c:Ljava/lang/String;

    .line 28
    invoke-virtual {p2, v0, v1}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    :cond_1
    invoke-static {p1}, Landroidx/media3/common/util/m;->z(Landroidx/media3/common/m0;)Landroid/util/Pair;

    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_2

    .line 37
    iget-object v0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 39
    check-cast v0, Ljava/lang/Integer;

    .line 41
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 44
    move-result v0

    .line 45
    const-string v1, "profile"

    .line 47
    invoke-virtual {p2, v1, v0}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 50
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 52
    check-cast p1, Ljava/lang/Integer;

    .line 54
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 57
    move-result p1

    .line 58
    const-string v0, "level"

    .line 60
    invoke-virtual {p2, v0, p1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 63
    :cond_2
    return-object p2
.end method

.method public c()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b4$d;->a:Landroidx/media3/exoplayer/b4$c;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/p1;->k0(I)V

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/b4$d;->a:Landroidx/media3/exoplayer/b4$c;

    .line 9
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/p1;->v()V

    .line 12
    return-void
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b4$d;->a:Landroidx/media3/exoplayer/b4$c;

    .line 3
    iget v0, v0, Landroidx/media3/exoplayer/b4$c;->O:I

    .line 5
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/b4$d;->a:Landroidx/media3/exoplayer/b4$c;

    .line 3
    iget-boolean v1, p0, Landroidx/media3/exoplayer/b4$d;->b:Z

    .line 5
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Landroidx/media3/exoplayer/b4$d;->c:Ljava/lang/String;

    .line 11
    filled-new-array {v0, v1, v2}, [Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    const-string v1, "MediaExtractorSampleQueue: %s, isCompatibilityTrack: %s, compatibilityTrackMimeType: %s"

    .line 17
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method
