.class public final Landroidx/media3/common/audio/i$b;
.super Ljava/lang/Object;
.source "AudioFocusRequestCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/audio/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private a:I

.field private b:Landroid/media/AudioManager$OnAudioFocusChangeListener;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private c:Landroid/os/Handler;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:Landroidx/media3/common/h;

.field private e:Z

.field private f:Z


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    sget-object v0, Landroidx/media3/common/h;->i:Landroidx/media3/common/h;

    iput-object v0, p0, Landroidx/media3/common/audio/i$b;->d:Landroidx/media3/common/h;

    .line 4
    iput p1, p0, Landroidx/media3/common/audio/i$b;->a:I

    return-void
.end method

.method private constructor <init>(Landroidx/media3/common/audio/i;)V
    .locals 1

    .prologue
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-virtual {p1}, Landroidx/media3/common/audio/i;->f()I

    move-result v0

    iput v0, p0, Landroidx/media3/common/audio/i$b;->a:I

    .line 7
    invoke-virtual {p1}, Landroidx/media3/common/audio/i;->g()Landroid/media/AudioManager$OnAudioFocusChangeListener;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/common/audio/i$b;->b:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    .line 8
    invoke-virtual {p1}, Landroidx/media3/common/audio/i;->e()Landroid/os/Handler;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/common/audio/i$b;->c:Landroid/os/Handler;

    .line 9
    invoke-virtual {p1}, Landroidx/media3/common/audio/i;->c()Landroidx/media3/common/h;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/common/audio/i$b;->d:Landroidx/media3/common/h;

    .line 10
    invoke-virtual {p1}, Landroidx/media3/common/audio/i;->h()Z

    move-result p1

    iput-boolean p1, p0, Landroidx/media3/common/audio/i$b;->e:Z

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/common/audio/i;Landroidx/media3/common/audio/i$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/audio/i$b;-><init>(Landroidx/media3/common/audio/i;)V

    return-void
.end method

.method private static b(I)Z
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_0

    .line 4
    const/4 v1, 0x2

    .line 5
    if-eq p0, v1, :cond_0

    .line 7
    const/4 v1, 0x3

    .line 8
    if-eq p0, v1, :cond_0

    .line 10
    const/4 v1, 0x4

    .line 11
    if-eq p0, v1, :cond_0

    .line 13
    const/4 p0, 0x0

    .line 14
    return p0

    .line 15
    :cond_0
    return v0
.end method


# virtual methods
.method public a()Landroidx/media3/common/audio/i;
    .locals 7

    .prologue
    .line 1
    iget-object v2, p0, Landroidx/media3/common/audio/i$b;->b:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    .line 3
    if-eqz v2, :cond_0

    .line 5
    new-instance v0, Landroidx/media3/common/audio/i;

    .line 7
    iget v1, p0, Landroidx/media3/common/audio/i$b;->a:I

    .line 9
    iget-object v3, p0, Landroidx/media3/common/audio/i$b;->c:Landroid/os/Handler;

    .line 11
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    iget-object v4, p0, Landroidx/media3/common/audio/i$b;->d:Landroidx/media3/common/h;

    .line 16
    iget-boolean v5, p0, Landroidx/media3/common/audio/i$b;->e:Z

    .line 18
    iget-boolean v6, p0, Landroidx/media3/common/audio/i$b;->f:Z

    .line 20
    invoke-direct/range {v0 .. v6}, Landroidx/media3/common/audio/i;-><init>(ILandroid/media/AudioManager$OnAudioFocusChangeListener;Landroid/os/Handler;Landroidx/media3/common/h;ZZ)V

    .line 23
    return-object v0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 26
    const-string v1, "Can\'t build an AudioFocusRequestCompat instance without a listener"

    .line 28
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    throw v0
.end method

.method public c(Z)Landroidx/media3/common/audio/i$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/common/audio/i$b;->f:Z

    .line 3
    return-object p0
.end method

.method public d(Landroidx/media3/common/h;)Landroidx/media3/common/audio/i$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Landroidx/media3/common/audio/i$b;->d:Landroidx/media3/common/h;

    .line 6
    return-object p0
.end method

.method public e(I)Landroidx/media3/common/audio/i$b;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/common/audio/i$b;->b(I)Z

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 8
    iput p1, p0, Landroidx/media3/common/audio/i$b;->a:I

    .line 10
    return-object p0
.end method

.method public f(Landroid/media/AudioManager$OnAudioFocusChangeListener;)Landroidx/media3/common/audio/i$b;
    .locals 2
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 10
    invoke-virtual {p0, p1, v0}, Landroidx/media3/common/audio/i$b;->g(Landroid/media/AudioManager$OnAudioFocusChangeListener;Landroid/os/Handler;)Landroidx/media3/common/audio/i$b;

    .line 13
    return-object p0
.end method

.method public g(Landroid/media/AudioManager$OnAudioFocusChangeListener;Landroid/os/Handler;)Landroidx/media3/common/audio/i$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iput-object p1, p0, Landroidx/media3/common/audio/i$b;->b:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    .line 9
    iput-object p2, p0, Landroidx/media3/common/audio/i$b;->c:Landroid/os/Handler;

    .line 11
    return-object p0
.end method

.method public h(Z)Landroidx/media3/common/audio/i$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/common/audio/i$b;->e:Z

    .line 3
    return-object p0
.end method
