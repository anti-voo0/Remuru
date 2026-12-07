.class public final Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;
.super Ljava/lang/Object;
.source "AudioOutputProvider.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/AudioOutputProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;
    }
.end annotation


# instance fields
.field public final a:Landroidx/media3/common/m0;

.field public final b:Landroidx/media3/common/h;

.field public final c:Landroid/media/AudioDeviceInfo;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final d:Z

.field public final e:Z

.field public final f:Z

.field public final g:I

.field public final h:I

.field public final i:Z

.field public final j:I


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->a(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)Landroidx/media3/common/m0;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->a:Landroidx/media3/common/m0;

    .line 4
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->b(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)Landroidx/media3/common/h;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->b:Landroidx/media3/common/h;

    .line 5
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->c(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)Landroid/media/AudioDeviceInfo;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->c:Landroid/media/AudioDeviceInfo;

    .line 6
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->d(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->d:Z

    .line 7
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->e(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->e:Z

    .line 8
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->f(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->f:Z

    .line 9
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->g(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)I

    move-result v0

    iput v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->g:I

    .line 10
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->h(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)I

    move-result v0

    iput v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->h:I

    .line 11
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->i(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->i:Z

    .line 12
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->j(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)I

    move-result p1

    iput p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->j:I

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;Landroidx/media3/exoplayer/audio/AudioOutputProvider$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;-><init>(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)V

    return-void
.end method


# virtual methods
.method public a()Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;-><init>(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;Landroidx/media3/exoplayer/audio/AudioOutputProvider$a;)V

    .line 7
    return-object v0
.end method
