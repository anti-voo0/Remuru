.class public final Landroidx/media3/exoplayer/audio/e1$b;
.super Ljava/lang/Object;
.source "AudioTrackAudioOutputProvider.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/e1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:Landroid/content/Context;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private b:Ljava/util/function/BiConsumer;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/BiConsumer<",
            "Landroid/media/AudioTrack$Builder;",
            "Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;",
            ">;"
        }
    .end annotation
.end field

.field private c:Landroidx/media3/exoplayer/audio/o1$b;

.field private d:Landroidx/media3/exoplayer/audio/o1$e;

.field private e:Landroidx/media3/exoplayer/audio/e;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private f:F

.field private g:Landroidx/media3/exoplayer/audio/o1$f;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    if-eqz p1, :cond_0

    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 9
    move-result-object v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/e1$b;->a:Landroid/content/Context;

    .line 14
    sget-object v0, Landroidx/media3/exoplayer/audio/o1$e;->a:Landroidx/media3/exoplayer/audio/o1$e;

    .line 16
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/e1$b;->d:Landroidx/media3/exoplayer/audio/o1$e;

    .line 18
    if-nez p1, :cond_1

    .line 20
    sget-object p1, Landroidx/media3/exoplayer/audio/e;->i:Landroidx/media3/exoplayer/audio/e;

    .line 22
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/e1$b;->e:Landroidx/media3/exoplayer/audio/e;

    .line 24
    :cond_1
    const/high16 p1, 0x41000000    # 8.0f

    .line 26
    iput p1, p0, Landroidx/media3/exoplayer/audio/e1$b;->f:F

    .line 28
    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/audio/e1$b;)Landroid/content/Context;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/e1$b;->a:Landroid/content/Context;

    .line 3
    return-object p0
.end method

.method static synthetic b(Landroidx/media3/exoplayer/audio/e1$b;)Ljava/util/function/BiConsumer;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/e1$b;->b:Ljava/util/function/BiConsumer;

    .line 3
    return-object p0
.end method

.method static synthetic c(Landroidx/media3/exoplayer/audio/e1$b;)Landroidx/media3/exoplayer/audio/o1$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/e1$b;->c:Landroidx/media3/exoplayer/audio/o1$b;

    .line 3
    return-object p0
.end method

.method static synthetic d(Landroidx/media3/exoplayer/audio/e1$b;)Landroidx/media3/exoplayer/audio/o1$e;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/e1$b;->d:Landroidx/media3/exoplayer/audio/o1$e;

    .line 3
    return-object p0
.end method

.method static synthetic e(Landroidx/media3/exoplayer/audio/e1$b;)Landroidx/media3/exoplayer/audio/e;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/e1$b;->e:Landroidx/media3/exoplayer/audio/e;

    .line 3
    return-object p0
.end method

.method static synthetic f(Landroidx/media3/exoplayer/audio/e1$b;)Landroidx/media3/exoplayer/audio/o1$f;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/e1$b;->g:Landroidx/media3/exoplayer/audio/o1$f;

    .line 3
    return-object p0
.end method

.method static synthetic g(Landroidx/media3/exoplayer/audio/e1$b;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/audio/e1$b;->f:F

    .line 3
    return p0
.end method


# virtual methods
.method public h()Landroidx/media3/exoplayer/audio/e1;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1$b;->c:Landroidx/media3/exoplayer/audio/o1$b;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/media3/exoplayer/audio/l1;

    .line 7
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/e1$b;->a:Landroid/content/Context;

    .line 9
    invoke-direct {v0, v1}, Landroidx/media3/exoplayer/audio/l1;-><init>(Landroid/content/Context;)V

    .line 12
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/e1$b;->c:Landroidx/media3/exoplayer/audio/o1$b;

    .line 14
    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/audio/e1;

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-direct {v0, p0, v1}, Landroidx/media3/exoplayer/audio/e1;-><init>(Landroidx/media3/exoplayer/audio/e1$b;Landroidx/media3/exoplayer/audio/e1$a;)V

    .line 20
    return-object v0
.end method

.method i(Landroidx/media3/exoplayer/audio/e;)Landroidx/media3/exoplayer/audio/e1$b;
    .locals 1
    .param p1    # Landroidx/media3/exoplayer/audio/e;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1$b;->a:Landroid/content/Context;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/e1$b;->e:Landroidx/media3/exoplayer/audio/e;

    .line 7
    :cond_0
    return-object p0
.end method

.method public j(Landroidx/media3/exoplayer/audio/o1$b;)Landroidx/media3/exoplayer/audio/e1$b;
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/e1$b;->c:Landroidx/media3/exoplayer/audio/o1$b;

    .line 3
    return-object p0
.end method

.method public k(Landroidx/media3/exoplayer/audio/o1$e;)Landroidx/media3/exoplayer/audio/e1$b;
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/e1$b;->d:Landroidx/media3/exoplayer/audio/o1$e;

    .line 3
    return-object p0
.end method

.method public l(Ljava/util/function/BiConsumer;)Landroidx/media3/exoplayer/audio/e1$b;
    .locals 0
    .annotation build Landroidx/annotation/x0;
        value = 0x18
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/function/BiConsumer<",
            "Landroid/media/AudioTrack$Builder;",
            "Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;",
            ">;)",
            "Landroidx/media3/exoplayer/audio/e1$b;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/e1$b;->b:Ljava/util/function/BiConsumer;

    .line 3
    return-object p0
.end method

.method m(Landroidx/media3/exoplayer/audio/o1$f;)Landroidx/media3/exoplayer/audio/e1$b;
    .locals 0
    .param p1    # Landroidx/media3/exoplayer/audio/o1$f;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/e1$b;->g:Landroidx/media3/exoplayer/audio/o1$f;

    .line 3
    return-object p0
.end method

.method public n(F)Landroidx/media3/exoplayer/audio/e1$b;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    cmpl-float v0, p1, v0

    .line 5
    if-ltz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 13
    iput p1, p0, Landroidx/media3/exoplayer/audio/e1$b;->f:F

    .line 15
    return-object p0
.end method
