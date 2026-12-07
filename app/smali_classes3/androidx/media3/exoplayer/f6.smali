.class final Landroidx/media3/exoplayer/f6;
.super Ljava/lang/Object;
.source "StreamVolumeManager.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/f6$c;,
        Landroidx/media3/exoplayer/f6$d;,
        Landroidx/media3/exoplayer/f6$b;
    }
.end annotation


# static fields
.field private static final g:Ljava/lang/String;

.field private static final h:Ljava/lang/String;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Landroidx/media3/exoplayer/f6$b;

.field private final c:Landroidx/media3/common/util/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/common/util/g<",
            "Landroidx/media3/exoplayer/f6$c;",
            ">;"
        }
    .end annotation
.end field

.field private d:Landroid/media/AudioManager;

.field private e:Landroidx/media3/exoplayer/f6$d;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private f:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "StreamVolumeManager"

    sput-object v0, Landroidx/media3/exoplayer/f6;->g:Ljava/lang/String;

    const-string v0, "android.media.VOLUME_CHANGED_ACTION"

    sput-object v0, Landroidx/media3/exoplayer/f6;->h:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/f6$b;ILandroid/os/Looper;Landroid/os/Looper;Landroidx/media3/common/util/k;)V
    .locals 6

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Landroidx/media3/exoplayer/f6;->a:Landroid/content/Context;

    .line 10
    iput-object p2, p0, Landroidx/media3/exoplayer/f6;->b:Landroidx/media3/exoplayer/f6$b;

    .line 12
    new-instance v0, Landroidx/media3/exoplayer/f6$c;

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    move v1, p3

    .line 19
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/f6$c;-><init>(IIZII)V

    .line 22
    move p1, v1

    .line 23
    new-instance p2, Landroidx/media3/common/util/g;

    .line 25
    new-instance v5, Landroidx/media3/exoplayer/r5;

    .line 27
    invoke-direct {v5, p0}, Landroidx/media3/exoplayer/r5;-><init>(Landroidx/media3/exoplayer/f6;)V

    .line 30
    move-object v2, p4

    .line 31
    move-object v3, p5

    .line 32
    move-object v4, p6

    .line 33
    move-object v1, v0

    .line 34
    move-object v0, p2

    .line 35
    invoke-direct/range {v0 .. v5}, Landroidx/media3/common/util/g;-><init>(Ljava/lang/Object;Landroid/os/Looper;Landroid/os/Looper;Landroidx/media3/common/util/k;Landroidx/media3/common/util/g$a;)V

    .line 38
    iput-object v0, p0, Landroidx/media3/exoplayer/f6;->c:Landroidx/media3/common/util/g;

    .line 40
    new-instance p2, Landroidx/media3/exoplayer/w5;

    .line 42
    invoke-direct {p2, p0, p1}, Landroidx/media3/exoplayer/w5;-><init>(Landroidx/media3/exoplayer/f6;I)V

    .line 45
    invoke-virtual {v0, p2}, Landroidx/media3/common/util/g;->e(Ljava/lang/Runnable;)V

    .line 48
    return-void
.end method

.method public static synthetic a(Landroidx/media3/exoplayer/f6;ZLandroidx/media3/exoplayer/f6$c;)Landroidx/media3/exoplayer/f6$c;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Landroidx/media3/exoplayer/f6$c;

    .line 6
    iget v1, p2, Landroidx/media3/exoplayer/f6$c;->a:I

    .line 8
    iget-boolean v2, p2, Landroidx/media3/exoplayer/f6$c;->c:Z

    .line 10
    if-ne v2, p1, :cond_0

    .line 12
    iget p0, p2, Landroidx/media3/exoplayer/f6$c;->b:I

    .line 14
    :goto_0
    move v2, p0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    if-eqz p1, :cond_1

    .line 18
    const/4 p0, 0x0

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    iget p0, p0, Landroidx/media3/exoplayer/f6;->f:I

    .line 22
    goto :goto_0

    .line 23
    :goto_1
    iget v4, p2, Landroidx/media3/exoplayer/f6$c;->d:I

    .line 25
    iget v5, p2, Landroidx/media3/exoplayer/f6$c;->e:I

    .line 27
    move v3, p1

    .line 28
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/f6$c;-><init>(IIZII)V

    .line 31
    return-object v0
.end method

.method public static synthetic b(ILandroidx/media3/exoplayer/f6$c;)Landroidx/media3/exoplayer/f6$c;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/f6$c;

    .line 3
    iget v2, p1, Landroidx/media3/exoplayer/f6$c;->b:I

    .line 5
    iget-boolean v3, p1, Landroidx/media3/exoplayer/f6$c;->c:Z

    .line 7
    iget v4, p1, Landroidx/media3/exoplayer/f6$c;->d:I

    .line 9
    iget v5, p1, Landroidx/media3/exoplayer/f6$c;->e:I

    .line 11
    move v1, p0

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/f6$c;-><init>(IIZII)V

    .line 15
    return-object v0
.end method

.method public static synthetic c(Landroidx/media3/exoplayer/f6$c;)Landroidx/media3/exoplayer/f6$c;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public static synthetic d(ILandroidx/media3/exoplayer/f6$c;)Landroidx/media3/exoplayer/f6$c;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/f6$c;

    .line 3
    iget v1, p1, Landroidx/media3/exoplayer/f6$c;->a:I

    .line 5
    iget v4, p1, Landroidx/media3/exoplayer/f6$c;->d:I

    .line 7
    if-lt p0, v4, :cond_0

    .line 9
    iget v2, p1, Landroidx/media3/exoplayer/f6$c;->e:I

    .line 11
    if-gt p0, v2, :cond_0

    .line 13
    move v2, p0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget v2, p1, Landroidx/media3/exoplayer/f6$c;->b:I

    .line 17
    :goto_0
    if-nez p0, :cond_1

    .line 19
    const/4 p0, 0x1

    .line 20
    :goto_1
    move v3, p0

    .line 21
    goto :goto_2

    .line 22
    :cond_1
    const/4 p0, 0x0

    .line 23
    goto :goto_1

    .line 24
    :goto_2
    iget v5, p1, Landroidx/media3/exoplayer/f6$c;->e:I

    .line 26
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/f6$c;-><init>(IIZII)V

    .line 29
    return-object v0
.end method

.method public static synthetic e(Landroidx/media3/exoplayer/f6$c;)Landroidx/media3/exoplayer/f6$c;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/f6$c;

    .line 3
    iget v1, p0, Landroidx/media3/exoplayer/f6$c;->a:I

    .line 5
    iget v2, p0, Landroidx/media3/exoplayer/f6$c;->b:I

    .line 7
    iget v4, p0, Landroidx/media3/exoplayer/f6$c;->d:I

    .line 9
    if-le v2, v4, :cond_0

    .line 11
    add-int/lit8 v3, v2, -0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v3, v4

    .line 15
    :goto_0
    const/4 v5, 0x1

    .line 16
    if-gt v2, v5, :cond_1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    const/4 v5, 0x0

    .line 20
    :goto_1
    iget p0, p0, Landroidx/media3/exoplayer/f6$c;->e:I

    .line 22
    move v2, v3

    .line 23
    move v3, v5

    .line 24
    move v5, p0

    .line 25
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/f6$c;-><init>(IIZII)V

    .line 28
    return-object v0
.end method

.method public static f(Landroidx/media3/exoplayer/f6;ILandroidx/media3/exoplayer/f6$c;)Landroidx/media3/exoplayer/f6$c;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget v0, p2, Landroidx/media3/exoplayer/f6$c;->b:I

    .line 6
    iget v1, p2, Landroidx/media3/exoplayer/f6$c;->d:I

    .line 8
    if-gt v0, v1, :cond_0

    .line 10
    return-object p2

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->d:Landroid/media/AudioManager;

    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    iget v1, p2, Landroidx/media3/exoplayer/f6$c;->a:I

    .line 18
    const/4 v2, -0x1

    .line 19
    invoke-virtual {v0, v1, v2, p1}, Landroid/media/AudioManager;->adjustStreamVolume(III)V

    .line 22
    iget p1, p2, Landroidx/media3/exoplayer/f6$c;->a:I

    .line 24
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/f6;->s(I)Landroidx/media3/exoplayer/f6$c;

    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static g(Landroidx/media3/exoplayer/f6;IILandroidx/media3/exoplayer/f6$c;)Landroidx/media3/exoplayer/f6$c;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget v0, p3, Landroidx/media3/exoplayer/f6$c;->b:I

    .line 6
    if-eq p1, v0, :cond_1

    .line 8
    iget v0, p3, Landroidx/media3/exoplayer/f6$c;->d:I

    .line 10
    if-lt p1, v0, :cond_1

    .line 12
    iget v0, p3, Landroidx/media3/exoplayer/f6$c;->e:I

    .line 14
    if-le p1, v0, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->d:Landroid/media/AudioManager;

    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    iget v1, p3, Landroidx/media3/exoplayer/f6$c;->a:I

    .line 24
    invoke-virtual {v0, v1, p1, p2}, Landroid/media/AudioManager;->setStreamVolume(III)V

    .line 27
    iget p1, p3, Landroidx/media3/exoplayer/f6$c;->a:I

    .line 29
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/f6;->s(I)Landroidx/media3/exoplayer/f6$c;

    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_1
    :goto_0
    return-object p3
.end method

.method public static synthetic h(Landroidx/media3/exoplayer/f6;ILandroidx/media3/exoplayer/f6$c;)Landroidx/media3/exoplayer/f6$c;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget v0, p2, Landroidx/media3/exoplayer/f6$c;->a:I

    .line 6
    if-ne v0, p1, :cond_0

    .line 8
    return-object p2

    .line 9
    :cond_0
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/f6;->s(I)Landroidx/media3/exoplayer/f6$c;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static synthetic i(Landroidx/media3/exoplayer/f6;Landroidx/media3/exoplayer/f6$c;)Landroidx/media3/exoplayer/f6$c;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->e:Landroidx/media3/exoplayer/f6$d;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/f6;->a:Landroid/content/Context;

    .line 7
    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    goto :goto_0

    .line 11
    :catch_0
    move-exception v0

    .line 12
    const-string v1, "StreamVolumeManager"

    .line 14
    const-string v2, "Error unregistering stream volume receiver"

    .line 16
    invoke-static {v1, v2, v0}, Landroidx/media3/common/util/c0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    :goto_0
    const/4 v0, 0x0

    .line 20
    iput-object v0, p0, Landroidx/media3/exoplayer/f6;->e:Landroidx/media3/exoplayer/f6$d;

    .line 22
    :cond_0
    return-object p1
.end method

.method public static j(Landroidx/media3/exoplayer/f6;ZILandroidx/media3/exoplayer/f6$c;)Landroidx/media3/exoplayer/f6$c;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget-boolean v0, p3, Landroidx/media3/exoplayer/f6$c;->c:Z

    .line 6
    if-ne v0, p1, :cond_0

    .line 8
    return-object p3

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->d:Landroid/media/AudioManager;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->d:Landroid/media/AudioManager;

    .line 16
    iget v1, p3, Landroidx/media3/exoplayer/f6$c;->a:I

    .line 18
    if-eqz p1, :cond_1

    .line 20
    const/16 p1, -0x64

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/16 p1, 0x64

    .line 25
    :goto_0
    invoke-virtual {v0, v1, p1, p2}, Landroid/media/AudioManager;->adjustStreamVolume(III)V

    .line 28
    iget p1, p3, Landroidx/media3/exoplayer/f6$c;->a:I

    .line 30
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/f6;->s(I)Landroidx/media3/exoplayer/f6$c;

    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static k(Landroidx/media3/exoplayer/f6;ILandroidx/media3/exoplayer/f6$c;)Landroidx/media3/exoplayer/f6$c;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget v0, p2, Landroidx/media3/exoplayer/f6$c;->b:I

    .line 6
    iget v1, p2, Landroidx/media3/exoplayer/f6$c;->e:I

    .line 8
    if-lt v0, v1, :cond_0

    .line 10
    return-object p2

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->d:Landroid/media/AudioManager;

    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    iget v1, p2, Landroidx/media3/exoplayer/f6$c;->a:I

    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {v0, v1, v2, p1}, Landroid/media/AudioManager;->adjustStreamVolume(III)V

    .line 22
    iget p1, p2, Landroidx/media3/exoplayer/f6$c;->a:I

    .line 24
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/f6;->s(I)Landroidx/media3/exoplayer/f6$c;

    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static synthetic l(Landroidx/media3/exoplayer/f6;Landroidx/media3/exoplayer/f6$c;Landroidx/media3/exoplayer/f6$c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/f6;->y(Landroidx/media3/exoplayer/f6$c;Landroidx/media3/exoplayer/f6$c;)V

    .line 4
    return-void
.end method

.method public static m(Landroidx/media3/exoplayer/f6;I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->a:Landroid/content/Context;

    .line 3
    const-string v1, "audio"

    .line 5
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/media/AudioManager;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    iput-object v0, p0, Landroidx/media3/exoplayer/f6;->d:Landroid/media/AudioManager;

    .line 16
    new-instance v0, Landroidx/media3/exoplayer/f6$d;

    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-direct {v0, p0, v1}, Landroidx/media3/exoplayer/f6$d;-><init>(Landroidx/media3/exoplayer/f6;Landroidx/media3/exoplayer/f6$a;)V

    .line 22
    new-instance v1, Landroid/content/IntentFilter;

    .line 24
    const-string v2, "android.media.VOLUME_CHANGED_ACTION"

    .line 26
    invoke-direct {v1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 29
    :try_start_0
    iget-object v2, p0, Landroidx/media3/exoplayer/f6;->a:Landroid/content/Context;

    .line 31
    invoke-virtual {v2, v0, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 34
    iput-object v0, p0, Landroidx/media3/exoplayer/f6;->e:Landroidx/media3/exoplayer/f6$d;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    goto :goto_0

    .line 37
    :catch_0
    move-exception v0

    .line 38
    const-string v1, "StreamVolumeManager"

    .line 40
    const-string v2, "Error registering stream volume receiver"

    .line 42
    invoke-static {v1, v2, v0}, Landroidx/media3/common/util/c0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 45
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->c:Landroidx/media3/common/util/g;

    .line 47
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/f6;->s(I)Landroidx/media3/exoplayer/f6$c;

    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {v0, p0}, Landroidx/media3/common/util/g;->g(Ljava/lang/Object;)V

    .line 54
    return-void
.end method

.method public static synthetic n(Landroidx/media3/exoplayer/f6$c;)Landroidx/media3/exoplayer/f6$c;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/f6$c;

    .line 3
    iget v1, p0, Landroidx/media3/exoplayer/f6$c;->a:I

    .line 5
    iget v2, p0, Landroidx/media3/exoplayer/f6$c;->b:I

    .line 7
    iget v5, p0, Landroidx/media3/exoplayer/f6$c;->e:I

    .line 9
    if-ge v2, v5, :cond_0

    .line 11
    add-int/lit8 v2, v2, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v2, v5

    .line 15
    :goto_0
    const/4 v3, 0x0

    .line 16
    iget v4, p0, Landroidx/media3/exoplayer/f6$c;->d:I

    .line 18
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/f6$c;-><init>(IIZII)V

    .line 21
    return-object v0
.end method

.method static synthetic o(Landroidx/media3/exoplayer/f6;)Landroidx/media3/common/util/g;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/f6;->c:Landroidx/media3/common/util/g;

    .line 3
    return-object p0
.end method

.method static synthetic p(Landroidx/media3/exoplayer/f6;)Landroidx/media3/exoplayer/f6$d;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/f6;->e:Landroidx/media3/exoplayer/f6$d;

    .line 3
    return-object p0
.end method

.method static synthetic q(Landroidx/media3/exoplayer/f6;I)Landroidx/media3/exoplayer/f6$c;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/f6;->s(I)Landroidx/media3/exoplayer/f6$c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private s(I)Landroidx/media3/exoplayer/f6$c;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->d:Landroid/media/AudioManager;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->d:Landroid/media/AudioManager;

    .line 8
    invoke-static {v0, p1}, Landroidx/media3/common/audio/m;->f(Landroid/media/AudioManager;I)I

    .line 11
    move-result v3

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->d:Landroid/media/AudioManager;

    .line 14
    invoke-virtual {v0, p1}, Landroid/media/AudioManager;->isStreamMute(I)Z

    .line 17
    move-result v4

    .line 18
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->d:Landroid/media/AudioManager;

    .line 20
    invoke-static {v0, p1}, Landroidx/media3/common/audio/m;->e(Landroid/media/AudioManager;I)I

    .line 23
    move-result v5

    .line 24
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->d:Landroid/media/AudioManager;

    .line 26
    invoke-virtual {v0, p1}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    .line 29
    move-result v6

    .line 30
    new-instance v1, Landroidx/media3/exoplayer/f6$c;

    .line 32
    move v2, p1

    .line 33
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/f6$c;-><init>(IIZII)V

    .line 36
    return-object v1
.end method

.method private y(Landroidx/media3/exoplayer/f6$c;Landroidx/media3/exoplayer/f6$c;)V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p1, Landroidx/media3/exoplayer/f6$c;->c:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-boolean v1, p2, Landroidx/media3/exoplayer/f6$c;->c:Z

    .line 7
    if-eqz v1, :cond_0

    .line 9
    iget v1, p1, Landroidx/media3/exoplayer/f6$c;->b:I

    .line 11
    iput v1, p0, Landroidx/media3/exoplayer/f6;->f:I

    .line 13
    :cond_0
    iget v1, p1, Landroidx/media3/exoplayer/f6$c;->b:I

    .line 15
    iget v2, p2, Landroidx/media3/exoplayer/f6$c;->b:I

    .line 17
    if-ne v1, v2, :cond_1

    .line 19
    iget-boolean v1, p2, Landroidx/media3/exoplayer/f6$c;->c:Z

    .line 21
    if-eq v0, v1, :cond_2

    .line 23
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->b:Landroidx/media3/exoplayer/f6$b;

    .line 25
    iget-boolean v1, p2, Landroidx/media3/exoplayer/f6$c;->c:Z

    .line 27
    invoke-interface {v0, v2, v1}, Landroidx/media3/exoplayer/f6$b;->J(IZ)V

    .line 30
    :cond_2
    iget v0, p1, Landroidx/media3/exoplayer/f6$c;->a:I

    .line 32
    iget v1, p2, Landroidx/media3/exoplayer/f6$c;->a:I

    .line 34
    if-ne v0, v1, :cond_4

    .line 36
    iget v0, p1, Landroidx/media3/exoplayer/f6$c;->d:I

    .line 38
    iget v2, p2, Landroidx/media3/exoplayer/f6$c;->d:I

    .line 40
    if-ne v0, v2, :cond_4

    .line 42
    iget p1, p1, Landroidx/media3/exoplayer/f6$c;->e:I

    .line 44
    iget p2, p2, Landroidx/media3/exoplayer/f6$c;->e:I

    .line 46
    if-eq p1, p2, :cond_3

    .line 48
    goto :goto_0

    .line 49
    :cond_3
    return-void

    .line 50
    :cond_4
    :goto_0
    iget-object p1, p0, Landroidx/media3/exoplayer/f6;->b:Landroidx/media3/exoplayer/f6$b;

    .line 52
    invoke-interface {p1, v1}, Landroidx/media3/exoplayer/f6$b;->G(I)V

    .line 55
    return-void
.end method


# virtual methods
.method public A(ZI)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->c:Landroidx/media3/common/util/g;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/d6;

    .line 5
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/d6;-><init>(Landroidx/media3/exoplayer/f6;Z)V

    .line 8
    new-instance v2, Landroidx/media3/exoplayer/e6;

    .line 10
    invoke-direct {v2, p0, p1, p2}, Landroidx/media3/exoplayer/e6;-><init>(Landroidx/media3/exoplayer/f6;ZI)V

    .line 13
    invoke-virtual {v0, v1, v2}, Landroidx/media3/common/util/g;->h(Lcom/google/common/base/t;Lcom/google/common/base/t;)V

    .line 16
    return-void
.end method

.method public B(I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->c:Landroidx/media3/common/util/g;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/b6;

    .line 5
    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/b6;-><init>(I)V

    .line 8
    new-instance v2, Landroidx/media3/exoplayer/c6;

    .line 10
    invoke-direct {v2, p0, p1}, Landroidx/media3/exoplayer/c6;-><init>(Landroidx/media3/exoplayer/f6;I)V

    .line 13
    invoke-virtual {v0, v1, v2}, Landroidx/media3/common/util/g;->h(Lcom/google/common/base/t;Lcom/google/common/base/t;)V

    .line 16
    return-void
.end method

.method public C(II)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->c:Landroidx/media3/common/util/g;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/z5;

    .line 5
    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/z5;-><init>(I)V

    .line 8
    new-instance v2, Landroidx/media3/exoplayer/a6;

    .line 10
    invoke-direct {v2, p0, p1, p2}, Landroidx/media3/exoplayer/a6;-><init>(Landroidx/media3/exoplayer/f6;II)V

    .line 13
    invoke-virtual {v0, v1, v2}, Landroidx/media3/common/util/g;->h(Lcom/google/common/base/t;Lcom/google/common/base/t;)V

    .line 16
    return-void
.end method

.method public r(I)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->c:Landroidx/media3/common/util/g;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/x5;

    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance v2, Landroidx/media3/exoplayer/y5;

    .line 10
    invoke-direct {v2, p0, p1}, Landroidx/media3/exoplayer/y5;-><init>(Landroidx/media3/exoplayer/f6;I)V

    .line 13
    invoke-virtual {v0, v1, v2}, Landroidx/media3/common/util/g;->h(Lcom/google/common/base/t;Lcom/google/common/base/t;)V

    .line 16
    return-void
.end method

.method public t()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->c:Landroidx/media3/common/util/g;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/g;->d()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/f6$c;

    .line 9
    iget v0, v0, Landroidx/media3/exoplayer/f6$c;->e:I

    .line 11
    return v0
.end method

.method public u()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->c:Landroidx/media3/common/util/g;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/g;->d()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/f6$c;

    .line 9
    iget v0, v0, Landroidx/media3/exoplayer/f6$c;->d:I

    .line 11
    return v0
.end method

.method public v()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->c:Landroidx/media3/common/util/g;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/g;->d()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/f6$c;

    .line 9
    iget v0, v0, Landroidx/media3/exoplayer/f6$c;->b:I

    .line 11
    return v0
.end method

.method public w(I)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->c:Landroidx/media3/common/util/g;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/u5;

    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance v2, Landroidx/media3/exoplayer/v5;

    .line 10
    invoke-direct {v2, p0, p1}, Landroidx/media3/exoplayer/v5;-><init>(Landroidx/media3/exoplayer/f6;I)V

    .line 13
    invoke-virtual {v0, v1, v2}, Landroidx/media3/common/util/g;->h(Lcom/google/common/base/t;Lcom/google/common/base/t;)V

    .line 16
    return-void
.end method

.method public x()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->c:Landroidx/media3/common/util/g;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/g;->d()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/f6$c;

    .line 9
    iget-boolean v0, v0, Landroidx/media3/exoplayer/f6$c;->c:Z

    .line 11
    return v0
.end method

.method public z()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/f6;->c:Landroidx/media3/common/util/g;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/s5;

    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance v2, Landroidx/media3/exoplayer/t5;

    .line 10
    invoke-direct {v2, p0}, Landroidx/media3/exoplayer/t5;-><init>(Landroidx/media3/exoplayer/f6;)V

    .line 13
    invoke-virtual {v0, v1, v2}, Landroidx/media3/common/util/g;->h(Lcom/google/common/base/t;Lcom/google/common/base/t;)V

    .line 16
    return-void
.end method
