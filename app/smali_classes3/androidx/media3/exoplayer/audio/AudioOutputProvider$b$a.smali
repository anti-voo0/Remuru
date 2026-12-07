.class public final Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;
.super Ljava/lang/Object;
.source "AudioOutputProvider.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Landroidx/media3/common/m0;

.field private b:Landroidx/media3/common/h;

.field private c:Landroid/media/AudioDeviceInfo;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:Z

.field private e:Z

.field private f:Z

.field private g:I

.field private h:I

.field private i:Z

.field private j:I


# direct methods
.method public constructor <init>(Landroidx/media3/common/m0;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->a:Landroidx/media3/common/m0;

    .line 4
    sget-object p1, Landroidx/media3/common/h;->i:Landroidx/media3/common/h;

    iput-object p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->b:Landroidx/media3/common/h;

    const/4 p1, 0x0

    .line 5
    iput p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->g:I

    const/4 p1, -0x1

    .line 6
    iput p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->h:I

    .line 7
    iput p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->j:I

    return-void
.end method

.method private constructor <init>(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;)V
    .locals 1

    .prologue
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iget-object v0, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->a:Landroidx/media3/common/m0;

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->a:Landroidx/media3/common/m0;

    .line 10
    iget-object v0, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->b:Landroidx/media3/common/h;

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->b:Landroidx/media3/common/h;

    .line 11
    iget-object v0, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->c:Landroid/media/AudioDeviceInfo;

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->c:Landroid/media/AudioDeviceInfo;

    .line 12
    iget-boolean v0, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->d:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->d:Z

    .line 13
    iget-boolean v0, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->e:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->e:Z

    .line 14
    iget-boolean v0, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->f:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->f:Z

    .line 15
    iget v0, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->g:I

    iput v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->g:I

    .line 16
    iget v0, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->h:I

    iput v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->h:I

    .line 17
    iget-boolean v0, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->i:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->i:Z

    .line 18
    iget p1, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->j:I

    iput p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->j:I

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;Landroidx/media3/exoplayer/audio/AudioOutputProvider$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;-><init>(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;)V

    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)Landroidx/media3/common/m0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->a:Landroidx/media3/common/m0;

    .line 3
    return-object p0
.end method

.method static synthetic b(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)Landroidx/media3/common/h;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->b:Landroidx/media3/common/h;

    .line 3
    return-object p0
.end method

.method static synthetic c(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)Landroid/media/AudioDeviceInfo;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->c:Landroid/media/AudioDeviceInfo;

    .line 3
    return-object p0
.end method

.method static synthetic d(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->d:Z

    .line 3
    return p0
.end method

.method static synthetic e(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->e:Z

    .line 3
    return p0
.end method

.method static synthetic f(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->f:Z

    .line 3
    return p0
.end method

.method static synthetic g(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->g:I

    .line 3
    return p0
.end method

.method static synthetic h(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->h:I

    .line 3
    return p0
.end method

.method static synthetic i(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->i:Z

    .line 3
    return p0
.end method

.method static synthetic j(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->j:I

    .line 3
    return p0
.end method


# virtual methods
.method public k()Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;-><init>(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;Landroidx/media3/exoplayer/audio/AudioOutputProvider$a;)V

    .line 7
    return-object v0
.end method

.method public l(Landroidx/media3/common/h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->b:Landroidx/media3/common/h;

    .line 3
    return-object p0
.end method

.method public m(I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->g:I

    .line 3
    return-object p0
.end method

.method public n(Z)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->d:Z

    .line 3
    return-object p0
.end method

.method public o(Z)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->f:Z

    .line 3
    return-object p0
.end method

.method public p(Z)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->e:Z

    .line 3
    return-object p0
.end method

.method public q(Z)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->i:Z

    .line 3
    return-object p0
.end method

.method public r(I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->j:I

    .line 3
    return-object p0
.end method

.method public s(Landroid/media/AudioDeviceInfo;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;
    .locals 0
    .param p1    # Landroid/media/AudioDeviceInfo;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->c:Landroid/media/AudioDeviceInfo;

    .line 3
    return-object p0
.end method

.method public t(I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b$a;->h:I

    .line 3
    return-object p0
.end method
