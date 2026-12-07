.class public final Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;
.super Ljava/lang/Object;
.source "AudioOutputProvider.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:Z

.field private b:Z

.field private c:Z

.field private d:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->d:I

    return-void
.end method

.method private constructor <init>(Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;)V
    .locals 1

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iget-boolean v0, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;->a:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->a:Z

    .line 6
    iget-boolean v0, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;->b:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->b:Z

    .line 7
    iget-boolean v0, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;->c:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->c:Z

    .line 8
    iget p1, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;->d:I

    iput p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->d:I

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;Landroidx/media3/exoplayer/audio/AudioOutputProvider$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;-><init>(Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;)V

    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->a:Z

    .line 3
    return p0
.end method

.method static synthetic b(Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->b:Z

    .line 3
    return p0
.end method

.method static synthetic c(Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->c:Z

    .line 3
    return p0
.end method

.method static synthetic d(Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->d:I

    .line 3
    return p0
.end method


# virtual methods
.method public e()Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->a:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->b:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->c:Z

    .line 11
    if-nez v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 16
    const-string v1, "Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false"

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    throw v0

    .line 22
    :cond_1
    :goto_0
    new-instance v0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;

    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-direct {v0, p0, v1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;-><init>(Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;Landroidx/media3/exoplayer/audio/AudioOutputProvider$a;)V

    .line 28
    return-object v0
.end method

.method public f(I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->d:I

    .line 3
    return-object p0
.end method

.method public g(Z)Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->a:Z

    .line 3
    return-object p0
.end method

.method public h(Z)Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->b:Z

    .line 3
    return-object p0
.end method

.method public i(Z)Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->c:Z

    .line 3
    return-object p0
.end method
