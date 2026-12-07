.class public final Landroidx/media3/exoplayer/video/m$b;
.super Ljava/lang/Object;
.source "PlaybackVideoGraphWrapper.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/video/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Landroidx/media3/exoplayer/video/v;

.field private c:Landroidx/media3/common/a5$a;

.field private d:Z

.field private e:Landroidx/media3/common/util/k;

.field private f:Z

.field private g:Z

.field private h:J

.field private i:Landroidx/media3/exoplayer/video/w;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/video/v;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m$b;->a:Landroid/content/Context;

    .line 10
    iput-object p2, p0, Landroidx/media3/exoplayer/video/m$b;->b:Landroidx/media3/exoplayer/video/v;

    .line 12
    const-wide/16 p1, 0x3a98

    .line 14
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/m$b;->h:J

    .line 16
    new-instance p1, Landroidx/media3/exoplayer/video/w;

    .line 18
    const/high16 p2, 0x3f800000    # 1.0f

    .line 20
    invoke-direct {p1, p2}, Landroidx/media3/exoplayer/video/w;-><init>(F)V

    .line 23
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m$b;->i:Landroidx/media3/exoplayer/video/w;

    .line 25
    sget-object p1, Landroidx/media3/common/util/k;->a:Landroidx/media3/common/util/k;

    .line 27
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m$b;->e:Landroidx/media3/common/util/k;

    .line 29
    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/video/m$b;)Landroid/content/Context;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/m$b;->a:Landroid/content/Context;

    .line 3
    return-object p0
.end method

.method static synthetic b(Landroidx/media3/exoplayer/video/m$b;)Landroidx/media3/common/a5$a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/m$b;->c:Landroidx/media3/common/a5$a;

    .line 3
    return-object p0
.end method

.method static synthetic c(Landroidx/media3/exoplayer/video/m$b;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/video/m$b;->d:Z

    .line 3
    return p0
.end method

.method static synthetic d(Landroidx/media3/exoplayer/video/m$b;)Landroidx/media3/common/util/k;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/m$b;->e:Landroidx/media3/common/util/k;

    .line 3
    return-object p0
.end method

.method static synthetic e(Landroidx/media3/exoplayer/video/m$b;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/m$b;->h:J

    .line 3
    return-wide v0
.end method

.method static synthetic f(Landroidx/media3/exoplayer/video/m$b;)Landroidx/media3/exoplayer/video/w;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/m$b;->i:Landroidx/media3/exoplayer/video/w;

    .line 3
    return-object p0
.end method

.method static synthetic g(Landroidx/media3/exoplayer/video/m$b;)Landroidx/media3/exoplayer/video/v;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/m$b;->b:Landroidx/media3/exoplayer/video/v;

    .line 3
    return-object p0
.end method


# virtual methods
.method public h()Landroidx/media3/exoplayer/video/m;
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/m$b;->f:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    xor-int/2addr v0, v1

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$b;->c:Landroidx/media3/common/a5$a;

    .line 10
    if-nez v0, :cond_0

    .line 12
    new-instance v0, Landroidx/media3/exoplayer/video/m$g;

    .line 14
    iget-boolean v2, p0, Landroidx/media3/exoplayer/video/m$b;->g:Z

    .line 16
    invoke-direct {v0, v2}, Landroidx/media3/exoplayer/video/m$g;-><init>(Z)V

    .line 19
    iput-object v0, p0, Landroidx/media3/exoplayer/video/m$b;->c:Landroidx/media3/common/a5$a;

    .line 21
    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/video/m;

    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-direct {v0, p0, v2}, Landroidx/media3/exoplayer/video/m;-><init>(Landroidx/media3/exoplayer/video/m$b;Landroidx/media3/exoplayer/video/m$a;)V

    .line 27
    iput-boolean v1, p0, Landroidx/media3/exoplayer/video/m$b;->f:Z

    .line 29
    return-object v0
.end method

.method public i(J)Landroidx/media3/exoplayer/video/m$b;
    .locals 0
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/m$b;->h:J

    .line 3
    return-object p0
.end method

.method public j(Landroidx/media3/common/util/k;)Landroidx/media3/exoplayer/video/m$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m$b;->e:Landroidx/media3/common/util/k;

    .line 3
    return-object p0
.end method

.method public k(Z)Landroidx/media3/exoplayer/video/m$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/m$b;->d:Z

    .line 3
    return-object p0
.end method

.method public l(Z)Landroidx/media3/exoplayer/video/m$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/m$b;->g:Z

    .line 3
    return-object p0
.end method

.method m(Landroidx/media3/exoplayer/video/w;)Landroidx/media3/exoplayer/video/m$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m$b;->i:Landroidx/media3/exoplayer/video/w;

    .line 3
    return-object p0
.end method

.method public n(Landroidx/media3/common/a5$a;)Landroidx/media3/exoplayer/video/m$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m$b;->c:Landroidx/media3/common/a5$a;

    .line 3
    return-object p0
.end method
