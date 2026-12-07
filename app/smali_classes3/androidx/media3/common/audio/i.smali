.class public final Landroidx/media3/common/audio/i;
.super Ljava/lang/Object;
.source "AudioFocusRequestCompat.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/audio/i$c;,
        Landroidx/media3/common/audio/i$b;
    }
.end annotation


# instance fields
.field private final a:I

.field private final b:Landroid/media/AudioManager$OnAudioFocusChangeListener;

.field private final c:Landroid/os/Handler;

.field private final d:Landroidx/media3/common/h;

.field private final e:Z

.field private final f:Z

.field private final g:Ljava/lang/Object;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method constructor <init>(ILandroid/media/AudioManager$OnAudioFocusChangeListener;Landroid/os/Handler;Landroidx/media3/common/h;ZZ)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/media3/common/audio/i;->a:I

    .line 6
    iput-object p3, p0, Landroidx/media3/common/audio/i;->c:Landroid/os/Handler;

    .line 8
    iput-object p4, p0, Landroidx/media3/common/audio/i;->d:Landroidx/media3/common/h;

    .line 10
    iput-boolean p5, p0, Landroidx/media3/common/audio/i;->e:Z

    .line 12
    iput-boolean p6, p0, Landroidx/media3/common/audio/i;->f:Z

    .line 14
    iput-object p2, p0, Landroidx/media3/common/audio/i;->b:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    .line 16
    new-instance v0, Landroid/media/AudioFocusRequest$Builder;

    .line 18
    invoke-direct {v0, p1}, Landroid/media/AudioFocusRequest$Builder;-><init>(I)V

    .line 21
    invoke-virtual {p4}, Landroidx/media3/common/h;->d()Landroid/media/AudioAttributes;

    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v0, p1}, Landroid/media/AudioFocusRequest$Builder;->setAudioAttributes(Landroid/media/AudioAttributes;)Landroid/media/AudioFocusRequest$Builder;

    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1, p5}, Landroid/media/AudioFocusRequest$Builder;->setWillPauseWhenDucked(Z)Landroid/media/AudioFocusRequest$Builder;

    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1, p2, p3}, Landroid/media/AudioFocusRequest$Builder;->setOnAudioFocusChangeListener(Landroid/media/AudioManager$OnAudioFocusChangeListener;Landroid/os/Handler;)Landroid/media/AudioFocusRequest$Builder;

    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1, p6}, Landroid/media/AudioFocusRequest$Builder;->setAcceptsDelayedFocusGain(Z)Landroid/media/AudioFocusRequest$Builder;

    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Landroid/media/AudioFocusRequest$Builder;->build()Landroid/media/AudioFocusRequest;

    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, Landroidx/media3/common/audio/i;->g:Ljava/lang/Object;

    .line 47
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/audio/i;->f:Z

    .line 3
    return v0
.end method

.method public b()Landroidx/media3/common/audio/i$b;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/audio/i$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/media3/common/audio/i$b;-><init>(Landroidx/media3/common/audio/i;Landroidx/media3/common/audio/i$a;)V

    .line 7
    return-object v0
.end method

.method public c()Landroidx/media3/common/h;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/i;->d:Landroidx/media3/common/h;

    .line 3
    return-object v0
.end method

.method d()Landroid/media/AudioFocusRequest;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/i;->g:Ljava/lang/Object;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    check-cast v0, Landroid/media/AudioFocusRequest;

    .line 8
    return-object v0
.end method

.method public e()Landroid/os/Handler;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/i;->c:Landroid/os/Handler;

    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/media3/common/audio/i;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/media3/common/audio/i;

    .line 13
    iget v1, p0, Landroidx/media3/common/audio/i;->a:I

    .line 15
    iget v3, p1, Landroidx/media3/common/audio/i;->a:I

    .line 17
    if-ne v1, v3, :cond_2

    .line 19
    iget-boolean v1, p0, Landroidx/media3/common/audio/i;->e:Z

    .line 21
    iget-boolean v3, p1, Landroidx/media3/common/audio/i;->e:Z

    .line 23
    if-ne v1, v3, :cond_2

    .line 25
    iget-object v1, p0, Landroidx/media3/common/audio/i;->b:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    .line 27
    iget-object v3, p1, Landroidx/media3/common/audio/i;->b:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    .line 29
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_2

    .line 35
    iget-object v1, p0, Landroidx/media3/common/audio/i;->c:Landroid/os/Handler;

    .line 37
    iget-object v3, p1, Landroidx/media3/common/audio/i;->c:Landroid/os/Handler;

    .line 39
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_2

    .line 45
    iget-object v1, p0, Landroidx/media3/common/audio/i;->d:Landroidx/media3/common/h;

    .line 47
    iget-object p1, p1, Landroidx/media3/common/audio/i;->d:Landroidx/media3/common/h;

    .line 49
    invoke-static {v1, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_2

    .line 55
    return v0

    .line 56
    :cond_2
    return v2
.end method

.method public f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/audio/i;->a:I

    .line 3
    return v0
.end method

.method public g()Landroid/media/AudioManager$OnAudioFocusChangeListener;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/i;->b:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    .line 3
    return-object v0
.end method

.method public h()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/audio/i;->e:Z

    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/audio/i;->a:I

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/media3/common/audio/i;->b:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    .line 9
    iget-object v2, p0, Landroidx/media3/common/audio/i;->c:Landroid/os/Handler;

    .line 11
    iget-object v3, p0, Landroidx/media3/common/audio/i;->d:Landroidx/media3/common/h;

    .line 13
    iget-boolean v4, p0, Landroidx/media3/common/audio/i;->e:Z

    .line 15
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    move-result-object v4

    .line 19
    filled-new-array {v0, v1, v2, v3, v4}, [Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 26
    move-result v0

    .line 27
    return v0
.end method
