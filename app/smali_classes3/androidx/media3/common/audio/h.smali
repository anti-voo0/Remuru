.class public final Landroidx/media3/common/audio/h;
.super Ljava/lang/Object;
.source "AudioFocusManager.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/audio/h$b;,
        Landroidx/media3/common/audio/h$a;
    }
.end annotation


# static fields
.field public static final j:I = -0x1

.field public static final k:I = 0x0

.field public static final l:I = 0x1

.field private static final m:I = 0x0

.field private static final n:I = 0x1

.field private static final o:I = 0x2

.field private static final p:I = 0x3

.field private static final q:I = 0x4

.field private static final r:Ljava/lang/String;

.field private static final s:F = 0.2f

.field private static final t:F = 1.0f


# instance fields
.field private final a:Lcom/google/common/base/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/s0<",
            "Landroid/media/AudioManager;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Landroid/os/Handler;

.field private c:Landroidx/media3/common/audio/h$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:Landroidx/media3/common/h;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e:I

.field private f:I

.field private g:F

.field private h:Landroidx/media3/common/audio/i;

.field private i:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "AudioFocusManager"

    sput-object v0, Landroidx/media3/common/audio/h;->r:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;Landroidx/media3/common/audio/h$b;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 6
    iput v0, p0, Landroidx/media3/common/audio/h;->g:F

    .line 8
    new-instance v0, Landroidx/media3/common/audio/f;

    .line 10
    invoke-direct {v0, p1}, Landroidx/media3/common/audio/f;-><init>(Landroid/content/Context;)V

    .line 13
    invoke-static {v0}, Lcom/google/common/base/t0;->b(Lcom/google/common/base/s0;)Lcom/google/common/base/s0;

    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Landroidx/media3/common/audio/h;->a:Lcom/google/common/base/s0;

    .line 19
    iput-object p3, p0, Landroidx/media3/common/audio/h;->c:Landroidx/media3/common/audio/h$b;

    .line 21
    new-instance p1, Landroid/os/Handler;

    .line 23
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 26
    iput-object p1, p0, Landroidx/media3/common/audio/h;->b:Landroid/os/Handler;

    .line 28
    const/4 p1, 0x0

    .line 29
    iput p1, p0, Landroidx/media3/common/audio/h;->e:I

    .line 31
    return-void
.end method

.method public static synthetic a(Landroidx/media3/common/audio/h;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/audio/h;->h(I)V

    .line 4
    return-void
.end method

.method public static synthetic b(Landroid/content/Context;)Landroid/media/AudioManager;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/audio/m;->c(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private c()V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/audio/h;->e:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 6
    if-nez v0, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/audio/h;->h:Landroidx/media3/common/audio/i;

    .line 11
    if-eqz v0, :cond_1

    .line 13
    iget-object v0, p0, Landroidx/media3/common/audio/h;->a:Lcom/google/common/base/s0;

    .line 15
    invoke-interface {v0}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/media/AudioManager;

    .line 21
    iget-object v1, p0, Landroidx/media3/common/audio/h;->h:Landroidx/media3/common/audio/i;

    .line 23
    invoke-static {v0, v1}, Landroidx/media3/common/audio/m;->b(Landroid/media/AudioManager;Landroidx/media3/common/audio/i;)I

    .line 26
    :cond_1
    :goto_0
    return-void
.end method

.method private static d(Landroidx/media3/common/h;)I
    .locals 6
    .param p0    # Landroidx/media3/common/h;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    iget v1, p0, Landroidx/media3/common/h;->c:I

    .line 7
    const/4 v2, 0x3

    .line 8
    const/4 v3, 0x2

    .line 9
    const-string v4, "AudioFocusManager"

    .line 11
    const/4 v5, 0x1

    .line 12
    packed-switch v1, :pswitch_data_0

    .line 15
    :pswitch_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    const-string v2, "Unidentified audio usage: "

    .line 19
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    iget p0, p0, Landroidx/media3/common/h;->c:I

    .line 24
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    move-result-object p0

    .line 31
    invoke-static {v4, p0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    return v0

    .line 35
    :pswitch_1
    const/4 p0, 0x4

    .line 36
    return p0

    .line 37
    :pswitch_2
    iget p0, p0, Landroidx/media3/common/h;->a:I

    .line 39
    if-ne p0, v5, :cond_1

    .line 41
    return v3

    .line 42
    :cond_1
    :pswitch_3
    return v2

    .line 43
    :pswitch_4
    return v0

    .line 44
    :pswitch_5
    return v3

    .line 45
    :pswitch_6
    return v5

    .line 46
    :pswitch_7
    const-string p0, "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default."

    .line 48
    invoke-static {v4, p0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    return v5

    .line 12
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_5
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_3
        :pswitch_6
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method private e(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/h;->c:Landroidx/media3/common/audio/h$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Landroidx/media3/common/audio/h$b;->f(I)V

    .line 8
    :cond_0
    return-void
.end method

.method private h(I)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, -0x3

    .line 2
    const/4 v1, -0x2

    .line 3
    if-eq p1, v0, :cond_2

    .line 5
    if-eq p1, v1, :cond_2

    .line 7
    const/4 v0, -0x1

    .line 8
    const/4 v1, 0x1

    .line 9
    if-eq p1, v0, :cond_1

    .line 11
    if-eq p1, v1, :cond_0

    .line 13
    const-string v0, "Unknown focus change type: "

    .line 15
    const-string v1, "AudioFocusManager"

    .line 17
    invoke-static {v0, p1, v1}, Landroidx/media3/common/audio/g;->a(Ljava/lang/String;ILjava/lang/String;)V

    .line 20
    return-void

    .line 21
    :cond_0
    const/4 p1, 0x2

    .line 22
    invoke-direct {p0, p1}, Landroidx/media3/common/audio/h;->m(I)V

    .line 25
    invoke-direct {p0, v1}, Landroidx/media3/common/audio/h;->e(I)V

    .line 28
    return-void

    .line 29
    :cond_1
    invoke-direct {p0, v0}, Landroidx/media3/common/audio/h;->e(I)V

    .line 32
    invoke-direct {p0}, Landroidx/media3/common/audio/h;->c()V

    .line 35
    invoke-direct {p0, v1}, Landroidx/media3/common/audio/h;->m(I)V

    .line 38
    return-void

    .line 39
    :cond_2
    if-eq p1, v1, :cond_4

    .line 41
    invoke-direct {p0}, Landroidx/media3/common/audio/h;->p()Z

    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_3

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    const/4 p1, 0x4

    .line 49
    invoke-direct {p0, p1}, Landroidx/media3/common/audio/h;->m(I)V

    .line 52
    return-void

    .line 53
    :cond_4
    :goto_0
    const/4 p1, 0x0

    .line 54
    invoke-direct {p0, p1}, Landroidx/media3/common/audio/h;->e(I)V

    .line 57
    const/4 p1, 0x3

    .line 58
    invoke-direct {p0, p1}, Landroidx/media3/common/audio/h;->m(I)V

    .line 61
    return-void
.end method

.method private j()I
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/audio/h;->e:I

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x2

    .line 5
    if-ne v0, v2, :cond_0

    .line 7
    return v1

    .line 8
    :cond_0
    invoke-direct {p0}, Landroidx/media3/common/audio/h;->k()I

    .line 11
    move-result v0

    .line 12
    if-eq v0, v1, :cond_2

    .line 14
    if-ne v0, v2, :cond_1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-direct {p0, v1}, Landroidx/media3/common/audio/h;->m(I)V

    .line 20
    const/4 v0, -0x1

    .line 21
    return v0

    .line 22
    :cond_2
    :goto_0
    invoke-direct {p0, v2}, Landroidx/media3/common/audio/h;->m(I)V

    .line 25
    return v1
.end method

.method private k()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/h;->h:Landroidx/media3/common/audio/i;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-boolean v1, p0, Landroidx/media3/common/audio/h;->i:Z

    .line 7
    if-eqz v1, :cond_2

    .line 9
    :cond_0
    if-nez v0, :cond_1

    .line 11
    new-instance v0, Landroidx/media3/common/audio/i$b;

    .line 13
    iget v1, p0, Landroidx/media3/common/audio/h;->f:I

    .line 15
    invoke-direct {v0, v1}, Landroidx/media3/common/audio/i$b;-><init>(I)V

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    invoke-virtual {v0}, Landroidx/media3/common/audio/i;->b()Landroidx/media3/common/audio/i$b;

    .line 22
    move-result-object v0

    .line 23
    :goto_0
    invoke-direct {p0}, Landroidx/media3/common/audio/h;->p()Z

    .line 26
    move-result v1

    .line 27
    iget-object v2, p0, Landroidx/media3/common/audio/h;->d:Landroidx/media3/common/h;

    .line 29
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-virtual {v0, v2}, Landroidx/media3/common/audio/i$b;->d(Landroidx/media3/common/h;)Landroidx/media3/common/audio/i$b;

    .line 35
    invoke-virtual {v0, v1}, Landroidx/media3/common/audio/i$b;->h(Z)Landroidx/media3/common/audio/i$b;

    .line 38
    const/4 v1, 0x1

    .line 39
    invoke-virtual {v0, v1}, Landroidx/media3/common/audio/i$b;->c(Z)Landroidx/media3/common/audio/i$b;

    .line 42
    new-instance v1, Landroidx/media3/common/audio/e;

    .line 44
    invoke-direct {v1, p0}, Landroidx/media3/common/audio/e;-><init>(Landroidx/media3/common/audio/h;)V

    .line 47
    iget-object v2, p0, Landroidx/media3/common/audio/h;->b:Landroid/os/Handler;

    .line 49
    invoke-virtual {v0, v1, v2}, Landroidx/media3/common/audio/i$b;->g(Landroid/media/AudioManager$OnAudioFocusChangeListener;Landroid/os/Handler;)Landroidx/media3/common/audio/i$b;

    .line 52
    invoke-virtual {v0}, Landroidx/media3/common/audio/i$b;->a()Landroidx/media3/common/audio/i;

    .line 55
    move-result-object v0

    .line 56
    iput-object v0, p0, Landroidx/media3/common/audio/h;->h:Landroidx/media3/common/audio/i;

    .line 58
    const/4 v0, 0x0

    .line 59
    iput-boolean v0, p0, Landroidx/media3/common/audio/h;->i:Z

    .line 61
    :cond_2
    iget-object v0, p0, Landroidx/media3/common/audio/h;->a:Lcom/google/common/base/s0;

    .line 63
    invoke-interface {v0}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Landroid/media/AudioManager;

    .line 69
    iget-object v1, p0, Landroidx/media3/common/audio/h;->h:Landroidx/media3/common/audio/i;

    .line 71
    invoke-static {v0, v1}, Landroidx/media3/common/audio/m;->h(Landroid/media/AudioManager;Landroidx/media3/common/audio/i;)I

    .line 74
    move-result v0

    .line 75
    return v0
.end method

.method private m(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/audio/h;->e:I

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iput p1, p0, Landroidx/media3/common/audio/h;->e:I

    .line 8
    const/4 v0, 0x4

    .line 9
    if-ne p1, v0, :cond_1

    .line 11
    const p1, 0x3e4ccccd    # 0.2f

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/high16 p1, 0x3f800000    # 1.0f

    .line 17
    :goto_0
    iget v0, p0, Landroidx/media3/common/audio/h;->g:F

    .line 19
    cmpl-float v0, v0, p1

    .line 21
    if-nez v0, :cond_2

    .line 23
    goto :goto_1

    .line 24
    :cond_2
    iput p1, p0, Landroidx/media3/common/audio/h;->g:F

    .line 26
    iget-object v0, p0, Landroidx/media3/common/audio/h;->c:Landroidx/media3/common/audio/h$b;

    .line 28
    if-eqz v0, :cond_3

    .line 30
    invoke-interface {v0, p1}, Landroidx/media3/common/audio/h$b;->e(F)V

    .line 33
    :cond_3
    :goto_1
    return-void
.end method

.method private n(I)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_0

    .line 4
    iget p1, p0, Landroidx/media3/common/audio/h;->f:I

    .line 6
    if-ne p1, v0, :cond_0

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return p1
.end method

.method private p()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/h;->d:Landroidx/media3/common/h;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget v0, v0, Landroidx/media3/common/h;->a:I

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method


# virtual methods
.method f()Landroid/media/AudioManager$OnAudioFocusChangeListener;
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/audio/e;

    .line 3
    invoke-direct {v0, p0}, Landroidx/media3/common/audio/e;-><init>(Landroidx/media3/common/audio/h;)V

    .line 6
    return-object v0
.end method

.method public g()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/audio/h;->g:F

    .line 3
    return v0
.end method

.method public i()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/common/audio/h;->c:Landroidx/media3/common/audio/h$b;

    .line 4
    invoke-direct {p0}, Landroidx/media3/common/audio/h;->c()V

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-direct {p0, v0}, Landroidx/media3/common/audio/h;->m(I)V

    .line 11
    return-void
.end method

.method public l(Landroidx/media3/common/h;)V
    .locals 1
    .param p1    # Landroidx/media3/common/h;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/h;->d:Landroidx/media3/common/h;

    .line 3
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 9
    iput-object p1, p0, Landroidx/media3/common/audio/h;->d:Landroidx/media3/common/h;

    .line 11
    invoke-static {p1}, Landroidx/media3/common/audio/h;->d(Landroidx/media3/common/h;)I

    .line 14
    move-result p1

    .line 15
    iput p1, p0, Landroidx/media3/common/audio/h;->f:I

    .line 17
    const/4 v0, 0x1

    .line 18
    if-eq p1, v0, :cond_1

    .line 20
    if-nez p1, :cond_0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    :cond_1
    :goto_0
    const-string p1, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME."

    .line 26
    invoke-static {v0, p1}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 29
    :cond_2
    return-void
.end method

.method public o(ZI)I
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/media3/common/audio/h;->n(I)Z

    .line 4
    move-result p2

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    if-nez p2, :cond_0

    .line 9
    invoke-direct {p0}, Landroidx/media3/common/audio/h;->c()V

    .line 12
    invoke-direct {p0, v0}, Landroidx/media3/common/audio/h;->m(I)V

    .line 15
    return v1

    .line 16
    :cond_0
    if-eqz p1, :cond_1

    .line 18
    invoke-direct {p0}, Landroidx/media3/common/audio/h;->j()I

    .line 21
    move-result p1

    .line 22
    return p1

    .line 23
    :cond_1
    iget p1, p0, Landroidx/media3/common/audio/h;->e:I

    .line 25
    if-eq p1, v1, :cond_3

    .line 27
    const/4 p2, 0x3

    .line 28
    if-eq p1, p2, :cond_2

    .line 30
    return v1

    .line 31
    :cond_2
    return v0

    .line 32
    :cond_3
    const/4 p1, -0x1

    .line 33
    return p1
.end method
