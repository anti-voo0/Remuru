.class public Landroidx/core/app/v;
.super Ljava/lang/Object;
.source "NotificationChannelCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/app/v$a;,
        Landroidx/core/app/v$c;,
        Landroidx/core/app/v$b;,
        Landroidx/core/app/v$d;
    }
.end annotation


# static fields
.field public static final s:Ljava/lang/String;

.field private static final t:Z = true

.field private static final u:I


# instance fields
.field final a:Ljava/lang/String;

.field b:Ljava/lang/CharSequence;

.field c:I

.field d:Ljava/lang/String;

.field e:Ljava/lang/String;

.field f:Z

.field g:Landroid/net/Uri;

.field h:Landroid/media/AudioAttributes;

.field i:Z

.field j:I

.field k:Z

.field l:[J

.field m:Ljava/lang/String;

.field n:Ljava/lang/String;

.field private o:Z

.field private p:I

.field private q:Z

.field private r:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "miscellaneous"

    sput-object v0, Landroidx/core/app/v;->s:Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Landroid/app/NotificationChannel;)V
    .locals 3
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 9
    invoke-virtual {p1}, Landroid/app/NotificationChannel;->getId()Ljava/lang/String;

    move-result-object v0

    .line 10
    invoke-virtual {p1}, Landroid/app/NotificationChannel;->getImportance()I

    move-result v1

    .line 11
    invoke-direct {p0, v0, v1}, Landroidx/core/app/v;-><init>(Ljava/lang/String;I)V

    .line 12
    invoke-virtual {p1}, Landroid/app/NotificationChannel;->getName()Ljava/lang/CharSequence;

    move-result-object v0

    .line 13
    iput-object v0, p0, Landroidx/core/app/v;->b:Ljava/lang/CharSequence;

    .line 14
    invoke-virtual {p1}, Landroid/app/NotificationChannel;->getDescription()Ljava/lang/String;

    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/core/app/v;->d:Ljava/lang/String;

    .line 16
    invoke-virtual {p1}, Landroid/app/NotificationChannel;->getGroup()Ljava/lang/String;

    move-result-object v0

    .line 17
    iput-object v0, p0, Landroidx/core/app/v;->e:Ljava/lang/String;

    .line 18
    invoke-virtual {p1}, Landroid/app/NotificationChannel;->canShowBadge()Z

    move-result v0

    .line 19
    iput-boolean v0, p0, Landroidx/core/app/v;->f:Z

    .line 20
    invoke-virtual {p1}, Landroid/app/NotificationChannel;->getSound()Landroid/net/Uri;

    move-result-object v0

    .line 21
    iput-object v0, p0, Landroidx/core/app/v;->g:Landroid/net/Uri;

    .line 22
    invoke-virtual {p1}, Landroid/app/NotificationChannel;->getAudioAttributes()Landroid/media/AudioAttributes;

    move-result-object v0

    .line 23
    iput-object v0, p0, Landroidx/core/app/v;->h:Landroid/media/AudioAttributes;

    .line 24
    invoke-virtual {p1}, Landroid/app/NotificationChannel;->shouldShowLights()Z

    move-result v0

    .line 25
    iput-boolean v0, p0, Landroidx/core/app/v;->i:Z

    .line 26
    invoke-virtual {p1}, Landroid/app/NotificationChannel;->getLightColor()I

    move-result v0

    .line 27
    iput v0, p0, Landroidx/core/app/v;->j:I

    .line 28
    invoke-virtual {p1}, Landroid/app/NotificationChannel;->shouldVibrate()Z

    move-result v0

    .line 29
    iput-boolean v0, p0, Landroidx/core/app/v;->k:Z

    .line 30
    invoke-virtual {p1}, Landroid/app/NotificationChannel;->getVibrationPattern()[J

    move-result-object v0

    .line 31
    iput-object v0, p0, Landroidx/core/app/v;->l:[J

    .line 32
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    .line 33
    invoke-static {p1}, Landroidx/core/app/v$c;->b(Landroid/app/NotificationChannel;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Landroidx/core/app/v;->m:Ljava/lang/String;

    .line 34
    invoke-static {p1}, Landroidx/core/app/v$c;->a(Landroid/app/NotificationChannel;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Landroidx/core/app/v;->n:Ljava/lang/String;

    .line 35
    :cond_0
    invoke-virtual {p1}, Landroid/app/NotificationChannel;->canBypassDnd()Z

    move-result v2

    .line 36
    iput-boolean v2, p0, Landroidx/core/app/v;->o:Z

    .line 37
    invoke-virtual {p1}, Landroid/app/NotificationChannel;->getLockscreenVisibility()I

    move-result v2

    .line 38
    iput v2, p0, Landroidx/core/app/v;->p:I

    const/16 v2, 0x1d

    if-lt v0, v2, :cond_1

    .line 39
    invoke-static {p1}, Landroidx/core/app/v$b;->a(Landroid/app/NotificationChannel;)Z

    move-result v2

    iput-boolean v2, p0, Landroidx/core/app/v;->q:Z

    :cond_1
    if-lt v0, v1, :cond_2

    .line 40
    invoke-static {p1}, Landroidx/core/app/v$c;->c(Landroid/app/NotificationChannel;)Z

    move-result p1

    iput-boolean p1, p0, Landroidx/core/app/v;->r:Z

    :cond_2
    return-void
.end method

.method constructor <init>(Ljava/lang/String;I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/core/app/v;->f:Z

    .line 3
    sget-object v0, Landroid/provider/Settings$System;->DEFAULT_NOTIFICATION_URI:Landroid/net/Uri;

    iput-object v0, p0, Landroidx/core/app/v;->g:Landroid/net/Uri;

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Landroidx/core/app/v;->j:I

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iput-object p1, p0, Landroidx/core/app/v;->a:Ljava/lang/String;

    .line 7
    iput p2, p0, Landroidx/core/app/v;->c:I

    .line 8
    sget-object p1, Landroid/app/Notification;->AUDIO_ATTRIBUTES_DEFAULT:Landroid/media/AudioAttributes;

    iput-object p1, p0, Landroidx/core/app/v;->h:Landroid/media/AudioAttributes;

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/core/app/v;->q:Z

    .line 3
    return v0
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/core/app/v;->o:Z

    .line 3
    return v0
.end method

.method public c()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/core/app/v;->f:Z

    .line 3
    return v0
.end method

.method public d()Landroid/media/AudioAttributes;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/v;->h:Landroid/media/AudioAttributes;

    .line 3
    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/v;->n:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public f()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/v;->d:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public g()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/v;->e:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public h()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/v;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public i()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/app/v;->c:I

    .line 3
    return v0
.end method

.method public j()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/app/v;->j:I

    .line 3
    return v0
.end method

.method public k()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/app/v;->p:I

    .line 3
    return v0
.end method

.method public l()Ljava/lang/CharSequence;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/v;->b:Ljava/lang/CharSequence;

    .line 3
    return-object v0
.end method

.method m()Landroid/app/NotificationChannel;
    .locals 5

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    iget-object v1, p0, Landroidx/core/app/v;->a:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Landroidx/core/app/v;->b:Ljava/lang/CharSequence;

    .line 7
    iget v3, p0, Landroidx/core/app/v;->c:I

    .line 9
    new-instance v4, Landroid/app/NotificationChannel;

    .line 11
    invoke-direct {v4, v1, v2, v3}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 14
    iget-object v1, p0, Landroidx/core/app/v;->d:Ljava/lang/String;

    .line 16
    invoke-virtual {v4, v1}, Landroid/app/NotificationChannel;->setDescription(Ljava/lang/String;)V

    .line 19
    iget-object v1, p0, Landroidx/core/app/v;->e:Ljava/lang/String;

    .line 21
    invoke-virtual {v4, v1}, Landroid/app/NotificationChannel;->setGroup(Ljava/lang/String;)V

    .line 24
    iget-boolean v1, p0, Landroidx/core/app/v;->f:Z

    .line 26
    invoke-virtual {v4, v1}, Landroid/app/NotificationChannel;->setShowBadge(Z)V

    .line 29
    iget-object v1, p0, Landroidx/core/app/v;->g:Landroid/net/Uri;

    .line 31
    iget-object v2, p0, Landroidx/core/app/v;->h:Landroid/media/AudioAttributes;

    .line 33
    invoke-virtual {v4, v1, v2}, Landroid/app/NotificationChannel;->setSound(Landroid/net/Uri;Landroid/media/AudioAttributes;)V

    .line 36
    iget-boolean v1, p0, Landroidx/core/app/v;->i:Z

    .line 38
    invoke-virtual {v4, v1}, Landroid/app/NotificationChannel;->enableLights(Z)V

    .line 41
    iget v1, p0, Landroidx/core/app/v;->j:I

    .line 43
    invoke-virtual {v4, v1}, Landroid/app/NotificationChannel;->setLightColor(I)V

    .line 46
    iget-object v1, p0, Landroidx/core/app/v;->l:[J

    .line 48
    invoke-virtual {v4, v1}, Landroid/app/NotificationChannel;->setVibrationPattern([J)V

    .line 51
    iget-boolean v1, p0, Landroidx/core/app/v;->k:Z

    .line 53
    invoke-virtual {v4, v1}, Landroid/app/NotificationChannel;->enableVibration(Z)V

    .line 56
    const/16 v1, 0x1e

    .line 58
    if-lt v0, v1, :cond_0

    .line 60
    iget-object v0, p0, Landroidx/core/app/v;->m:Ljava/lang/String;

    .line 62
    if-eqz v0, :cond_0

    .line 64
    iget-object v1, p0, Landroidx/core/app/v;->n:Ljava/lang/String;

    .line 66
    if-eqz v1, :cond_0

    .line 68
    invoke-static {v4, v0, v1}, Landroidx/core/app/v$c;->d(Landroid/app/NotificationChannel;Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    :cond_0
    return-object v4
.end method

.method public n()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/v;->m:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public o()Landroid/net/Uri;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/v;->g:Landroid/net/Uri;

    .line 3
    return-object v0
.end method

.method public p()[J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/v;->l:[J

    .line 3
    return-object v0
.end method

.method public q()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/core/app/v;->r:Z

    .line 3
    return v0
.end method

.method public r()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/core/app/v;->i:Z

    .line 3
    return v0
.end method

.method public s()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/core/app/v;->k:Z

    .line 3
    return v0
.end method

.method public t()Landroidx/core/app/v$d;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/core/app/v$d;

    .line 3
    iget-object v1, p0, Landroidx/core/app/v;->a:Ljava/lang/String;

    .line 5
    iget v2, p0, Landroidx/core/app/v;->c:I

    .line 7
    invoke-direct {v0, v1, v2}, Landroidx/core/app/v$d;-><init>(Ljava/lang/String;I)V

    .line 10
    iget-object v1, p0, Landroidx/core/app/v;->b:Ljava/lang/CharSequence;

    .line 12
    invoke-virtual {v0, v1}, Landroidx/core/app/v$d;->h(Ljava/lang/CharSequence;)Landroidx/core/app/v$d;

    .line 15
    iget-object v1, p0, Landroidx/core/app/v;->d:Ljava/lang/String;

    .line 17
    invoke-virtual {v0, v1}, Landroidx/core/app/v$d;->c(Ljava/lang/String;)Landroidx/core/app/v$d;

    .line 20
    iget-object v1, p0, Landroidx/core/app/v;->e:Ljava/lang/String;

    .line 22
    invoke-virtual {v0, v1}, Landroidx/core/app/v$d;->d(Ljava/lang/String;)Landroidx/core/app/v$d;

    .line 25
    iget-boolean v1, p0, Landroidx/core/app/v;->f:Z

    .line 27
    invoke-virtual {v0, v1}, Landroidx/core/app/v$d;->i(Z)Landroidx/core/app/v$d;

    .line 30
    iget-object v1, p0, Landroidx/core/app/v;->g:Landroid/net/Uri;

    .line 32
    iget-object v2, p0, Landroidx/core/app/v;->h:Landroid/media/AudioAttributes;

    .line 34
    invoke-virtual {v0, v1, v2}, Landroidx/core/app/v$d;->j(Landroid/net/Uri;Landroid/media/AudioAttributes;)Landroidx/core/app/v$d;

    .line 37
    iget-boolean v1, p0, Landroidx/core/app/v;->i:Z

    .line 39
    invoke-virtual {v0, v1}, Landroidx/core/app/v$d;->g(Z)Landroidx/core/app/v$d;

    .line 42
    iget v1, p0, Landroidx/core/app/v;->j:I

    .line 44
    invoke-virtual {v0, v1}, Landroidx/core/app/v$d;->f(I)Landroidx/core/app/v$d;

    .line 47
    iget-boolean v1, p0, Landroidx/core/app/v;->k:Z

    .line 49
    invoke-virtual {v0, v1}, Landroidx/core/app/v$d;->k(Z)Landroidx/core/app/v$d;

    .line 52
    iget-object v1, p0, Landroidx/core/app/v;->l:[J

    .line 54
    invoke-virtual {v0, v1}, Landroidx/core/app/v$d;->l([J)Landroidx/core/app/v$d;

    .line 57
    iget-object v1, p0, Landroidx/core/app/v;->m:Ljava/lang/String;

    .line 59
    iget-object v2, p0, Landroidx/core/app/v;->n:Ljava/lang/String;

    .line 61
    invoke-virtual {v0, v1, v2}, Landroidx/core/app/v$d;->b(Ljava/lang/String;Ljava/lang/String;)Landroidx/core/app/v$d;

    .line 64
    return-object v0
.end method
