.class public final Landroidx/media3/exoplayer/audio/l1;
.super Ljava/lang/Object;
.source "DefaultAudioOffloadSupportProvider.java"

# interfaces
.implements Landroidx/media3/exoplayer/audio/o1$b;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final c:Ljava/lang/String;


# instance fields
.field private final a:Landroid/content/Context;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private b:Ljava/lang/Boolean;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "offloadVariableRateSupported"

    sput-object v0, Landroidx/media3/exoplayer/audio/l1;->c:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/audio/l1;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/l1;->a:Landroid/content/Context;

    return-void
.end method

.method private static b(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;Z)Landroidx/media3/exoplayer/audio/q;
    .locals 0
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/audio/j1;->a(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;)Z

    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 7
    sget-object p0, Landroidx/media3/exoplayer/audio/q;->d:Landroidx/media3/exoplayer/audio/q;

    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance p0, Landroidx/media3/exoplayer/audio/q$b;

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/audio/q$b;->e(Z)Landroidx/media3/exoplayer/audio/q$b;

    .line 19
    invoke-virtual {p0, p2}, Landroidx/media3/exoplayer/audio/q$b;->g(Z)Landroidx/media3/exoplayer/audio/q$b;

    .line 22
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/q$b;->d()Landroidx/media3/exoplayer/audio/q;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method private static c(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;Z)Landroidx/media3/exoplayer/audio/q;
    .locals 3
    .annotation build Landroidx/annotation/x0;
        value = 0x1f
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/audio/k1;->a(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;)I

    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 7
    sget-object p0, Landroidx/media3/exoplayer/audio/q;->d:Landroidx/media3/exoplayer/audio/q;

    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance p1, Landroidx/media3/exoplayer/audio/q$b;

    .line 12
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 15
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 17
    const/16 v1, 0x20

    .line 19
    const/4 v2, 0x1

    .line 20
    if-le v0, v1, :cond_1

    .line 22
    const/4 v0, 0x2

    .line 23
    if-ne p0, v0, :cond_1

    .line 25
    move p0, v2

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 p0, 0x0

    .line 28
    :goto_0
    invoke-virtual {p1, v2}, Landroidx/media3/exoplayer/audio/q$b;->e(Z)Landroidx/media3/exoplayer/audio/q$b;

    .line 31
    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/audio/q$b;->f(Z)Landroidx/media3/exoplayer/audio/q$b;

    .line 34
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/audio/q$b;->g(Z)Landroidx/media3/exoplayer/audio/q$b;

    .line 37
    invoke-virtual {p1}, Landroidx/media3/exoplayer/audio/q$b;->d()Landroidx/media3/exoplayer/audio/q;

    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method private static d(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;Z)Landroidx/media3/exoplayer/audio/q;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x21
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/audio/i1;->a(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;)I

    .line 4
    move-result p0

    .line 5
    and-int/lit8 p1, p0, 0x1

    .line 7
    if-nez p1, :cond_0

    .line 9
    sget-object p0, Landroidx/media3/exoplayer/audio/q;->d:Landroidx/media3/exoplayer/audio/q;

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p1, 0x3

    .line 13
    and-int/2addr p0, p1

    .line 14
    const/4 v0, 0x1

    .line 15
    if-ne p0, p1, :cond_1

    .line 17
    move p0, v0

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 p0, 0x0

    .line 20
    :goto_0
    new-instance p1, Landroidx/media3/exoplayer/audio/q$b;

    .line 22
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 25
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/audio/q$b;->e(Z)Landroidx/media3/exoplayer/audio/q$b;

    .line 28
    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/audio/q$b;->f(Z)Landroidx/media3/exoplayer/audio/q$b;

    .line 31
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/audio/q$b;->g(Z)Landroidx/media3/exoplayer/audio/q$b;

    .line 34
    invoke-virtual {p1}, Landroidx/media3/exoplayer/audio/q$b;->d()Landroidx/media3/exoplayer/audio/q;

    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method

.method private e(Landroid/content/Context;)Z
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/l1;->b:Ljava/lang/Boolean;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    if-eqz p1, :cond_2

    .line 12
    invoke-static {p1}, Landroidx/media3/common/audio/m;->c(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 15
    move-result-object p1

    .line 16
    const-string v0, "offloadVariableRateSupported"

    .line 18
    invoke-virtual {p1, v0}, Landroid/media/AudioManager;->getParameters(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    move-result-object p1

    .line 22
    if-eqz p1, :cond_1

    .line 24
    const-string v0, "offloadVariableRateSupported=1"

    .line 26
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_1

    .line 32
    const/4 p1, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 p1, 0x0

    .line 35
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/l1;->b:Ljava/lang/Boolean;

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 44
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/l1;->b:Ljava/lang/Boolean;

    .line 46
    :goto_1
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/l1;->b:Ljava/lang/Boolean;

    .line 48
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 51
    move-result p1

    .line 52
    return p1
.end method


# virtual methods
.method public a(Landroidx/media3/common/m0;Landroidx/media3/common/h;)Landroidx/media3/exoplayer/audio/q;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    const/16 v1, 0x1d

    .line 11
    if-lt v0, v1, :cond_6

    .line 13
    iget v1, p1, Landroidx/media3/common/m0;->I:I

    .line 15
    const/4 v2, -0x1

    .line 16
    if-ne v1, v2, :cond_0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/l1;->a:Landroid/content/Context;

    .line 21
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/audio/l1;->e(Landroid/content/Context;)Z

    .line 24
    move-result v1

    .line 25
    iget-object v2, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 27
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    iget-object v3, p1, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 32
    invoke-static {v2, v3}, Landroidx/media3/common/h1;->g(Ljava/lang/String;Ljava/lang/String;)I

    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_5

    .line 38
    invoke-static {v2}, Landroidx/media3/common/util/r1;->a0(I)I

    .line 41
    move-result v3

    .line 42
    if-ge v0, v3, :cond_1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget v3, p1, Landroidx/media3/common/m0;->H:I

    .line 47
    invoke-static {v3}, Landroidx/media3/common/util/r1;->d0(I)I

    .line 50
    move-result v3

    .line 51
    if-nez v3, :cond_2

    .line 53
    sget-object p1, Landroidx/media3/exoplayer/audio/q;->d:Landroidx/media3/exoplayer/audio/q;

    .line 55
    return-object p1

    .line 56
    :cond_2
    :try_start_0
    iget p1, p1, Landroidx/media3/common/m0;->I:I

    .line 58
    invoke-static {p1, v3, v2}, Landroidx/media3/common/util/r1;->c0(III)Landroid/media/AudioFormat;

    .line 61
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    const/16 v2, 0x21

    .line 64
    if-lt v0, v2, :cond_3

    .line 66
    invoke-virtual {p2}, Landroidx/media3/common/h;->d()Landroid/media/AudioAttributes;

    .line 69
    move-result-object p2

    .line 70
    invoke-static {p1, p2, v1}, Landroidx/media3/exoplayer/audio/l1;->d(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;Z)Landroidx/media3/exoplayer/audio/q;

    .line 73
    move-result-object p1

    .line 74
    return-object p1

    .line 75
    :cond_3
    const/16 v2, 0x1f

    .line 77
    if-lt v0, v2, :cond_4

    .line 79
    invoke-virtual {p2}, Landroidx/media3/common/h;->d()Landroid/media/AudioAttributes;

    .line 82
    move-result-object p2

    .line 83
    invoke-static {p1, p2, v1}, Landroidx/media3/exoplayer/audio/l1;->c(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;Z)Landroidx/media3/exoplayer/audio/q;

    .line 86
    move-result-object p1

    .line 87
    return-object p1

    .line 88
    :cond_4
    invoke-virtual {p2}, Landroidx/media3/common/h;->d()Landroid/media/AudioAttributes;

    .line 91
    move-result-object p2

    .line 92
    invoke-static {p1, p2, v1}, Landroidx/media3/exoplayer/audio/l1;->b(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;Z)Landroidx/media3/exoplayer/audio/q;

    .line 95
    move-result-object p1

    .line 96
    return-object p1

    .line 97
    :catch_0
    sget-object p1, Landroidx/media3/exoplayer/audio/q;->d:Landroidx/media3/exoplayer/audio/q;

    .line 99
    return-object p1

    .line 100
    :cond_5
    :goto_0
    sget-object p1, Landroidx/media3/exoplayer/audio/q;->d:Landroidx/media3/exoplayer/audio/q;

    .line 102
    return-object p1

    .line 103
    :cond_6
    :goto_1
    sget-object p1, Landroidx/media3/exoplayer/audio/q;->d:Landroidx/media3/exoplayer/audio/q;

    .line 105
    return-object p1
.end method
