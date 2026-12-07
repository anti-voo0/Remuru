.class final Landroidx/media3/exoplayer/audio/o1$h;
.super Ljava/lang/Object;
.source "DefaultAudioSink.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/o1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "h"
.end annotation


# instance fields
.field private final a:Landroidx/media3/common/m0;

.field private final b:Landroidx/media3/common/m0;

.field private final c:I

.field private final d:I

.field private final e:Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

.field private final f:Landroidx/media3/common/audio/o;


# direct methods
.method private constructor <init>(Landroidx/media3/common/m0;Landroidx/media3/common/m0;IILandroidx/media3/exoplayer/audio/AudioOutputProvider$e;Landroidx/media3/common/audio/o;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1$h;->a:Landroidx/media3/common/m0;

    .line 4
    iput-object p2, p0, Landroidx/media3/exoplayer/audio/o1$h;->b:Landroidx/media3/common/m0;

    .line 5
    iput p3, p0, Landroidx/media3/exoplayer/audio/o1$h;->c:I

    .line 6
    iput p4, p0, Landroidx/media3/exoplayer/audio/o1$h;->d:I

    .line 7
    iput-object p5, p0, Landroidx/media3/exoplayer/audio/o1$h;->e:Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 8
    iput-object p6, p0, Landroidx/media3/exoplayer/audio/o1$h;->f:Landroidx/media3/common/audio/o;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/common/m0;Landroidx/media3/common/m0;IILandroidx/media3/exoplayer/audio/AudioOutputProvider$e;Landroidx/media3/common/audio/o;Landroidx/media3/exoplayer/audio/o1$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p6}, Landroidx/media3/exoplayer/audio/o1$h;-><init>(Landroidx/media3/common/m0;Landroidx/media3/common/m0;IILandroidx/media3/exoplayer/audio/AudioOutputProvider$e;Landroidx/media3/common/audio/o;)V

    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/common/audio/o;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/o1$h;->f:Landroidx/media3/common/audio/o;

    .line 3
    return-object p0
.end method

.method static synthetic b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/o1$h;->e:Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 3
    return-object p0
.end method

.method static synthetic c(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/common/m0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/o1$h;->a:Landroidx/media3/common/m0;

    .line 3
    return-object p0
.end method

.method static synthetic d(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioSink$a;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1$h;->l()Landroidx/media3/exoplayer/audio/AudioSink$a;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic e(Landroidx/media3/exoplayer/audio/o1$h;Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Landroidx/media3/exoplayer/audio/o1$h;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/o1$h;->m(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Landroidx/media3/exoplayer/audio/o1$h;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic f(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/common/m0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/o1$h;->b:Landroidx/media3/common/m0;

    .line 3
    return-object p0
.end method

.method static synthetic g(Landroidx/media3/exoplayer/audio/o1$h;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/o1$h;->p()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic h(Landroidx/media3/exoplayer/audio/o1$h;J)J
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/audio/o1$h;->o(J)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method static synthetic i(Landroidx/media3/exoplayer/audio/o1$h;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/audio/o1$h;->d:I

    .line 3
    return p0
.end method

.method static synthetic j(Landroidx/media3/exoplayer/audio/o1$h;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/audio/o1$h;->c:I

    .line 3
    return p0
.end method

.method static synthetic k(Landroidx/media3/exoplayer/audio/o1$h;J)J
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/audio/o1$h;->n(J)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method private l()Landroidx/media3/exoplayer/audio/AudioSink$a;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/audio/AudioSink$a;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1$h;->e:Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 5
    move-object v2, v1

    .line 6
    iget v1, v2, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a:I

    .line 8
    move-object v3, v2

    .line 9
    iget v2, v3, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->b:I

    .line 11
    move-object v4, v3

    .line 12
    iget v3, v4, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->c:I

    .line 14
    move-object v5, v4

    .line 15
    iget-boolean v4, v5, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->d:Z

    .line 17
    move-object v6, v5

    .line 18
    iget-boolean v5, v6, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->e:Z

    .line 20
    iget v6, v6, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->f:I

    .line 22
    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/audio/AudioSink$a;-><init>(IIIZZI)V

    .line 25
    return-object v0
.end method

.method private m(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Landroidx/media3/exoplayer/audio/o1$h;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/audio/o1$h;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1$h;->a:Landroidx/media3/common/m0;

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1$h;->b:Landroidx/media3/common/m0;

    .line 7
    iget v3, p0, Landroidx/media3/exoplayer/audio/o1$h;->c:I

    .line 9
    iget v4, p0, Landroidx/media3/exoplayer/audio/o1$h;->d:I

    .line 11
    iget-object v6, p0, Landroidx/media3/exoplayer/audio/o1$h;->f:Landroidx/media3/common/audio/o;

    .line 13
    move-object v5, p1

    .line 14
    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/audio/o1$h;-><init>(Landroidx/media3/common/m0;Landroidx/media3/common/m0;IILandroidx/media3/exoplayer/audio/AudioOutputProvider$e;Landroidx/media3/common/audio/o;)V

    .line 17
    return-object v0
.end method

.method private n(J)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$h;->e:Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 3
    iget v0, v0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->b:I

    .line 5
    invoke-static {p1, p2, v0}, Landroidx/media3/common/util/r1;->k2(JI)J

    .line 8
    move-result-wide p1

    .line 9
    return-wide p1
.end method

.method private o(J)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$h;->a:Landroidx/media3/common/m0;

    .line 3
    iget v0, v0, Landroidx/media3/common/m0;->I:I

    .line 5
    invoke-static {p1, p2, v0}, Landroidx/media3/common/util/r1;->k2(JI)J

    .line 8
    move-result-wide p1

    .line 9
    return-wide p1
.end method

.method private p()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$h;->a:Landroidx/media3/common/m0;

    .line 3
    iget-object v0, v0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 5
    const-string v1, "audio/raw"

    .line 7
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    return v0
.end method
