.class final Landroidx/media3/exoplayer/audio/d2;
.super Ljava/lang/Object;
.source "SpeakerLayoutUtil.java"


# static fields
.field private static final a:Ljava/lang/String;

.field private static final b:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "SpeakerLayoutUtil"

    sput-object v0, Landroidx/media3/exoplayer/audio/d2;->a:Ljava/lang/String;

    .line 1
    const/16 v0, 0xc

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Landroidx/media3/exoplayer/audio/d2;->b:Lcom/google/common/collect/k6;

    .line 13
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static a()Lcom/google/common/collect/k6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/audio/d2;->b:Lcom/google/common/collect/k6;

    .line 3
    return-object v0
.end method

.method private static b(Landroid/media/AudioDeviceInfo;)Lcom/google/common/collect/k6;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/media/AudioDeviceInfo;",
            ")",
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x24

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/c2;->a(Landroid/media/AudioDeviceInfo;)I

    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    if-eq p0, v0, :cond_0

    .line 16
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    move-result-object p0

    .line 20
    invoke-static {p0}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    const-string p0, "SpeakerLayoutUtil"

    .line 27
    const-string v0, "Built-in speaker\'s getSpeakerLayoutChannelMask not usable, defaulting to stereo."

    .line 29
    invoke-static {p0, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    sget-object p0, Landroidx/media3/exoplayer/audio/d2;->b:Lcom/google/common/collect/k6;

    .line 34
    return-object p0
.end method

.method private static c(Landroid/media/AudioDeviceInfo;)Lcom/google/common/collect/k6;
    .locals 2
    .annotation build Landroidx/annotation/x0;
        value = 0x1f
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/media/AudioDeviceInfo;",
            ")",
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/d2;->f(Landroid/media/AudioDeviceInfo;)Lcom/google/common/collect/k6;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/b2;->a(Landroid/media/AudioDeviceInfo;)Ljava/util/List;

    .line 15
    move-result-object p0

    .line 16
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/p;->c(Ljava/util/List;)Lcom/google/common/collect/k6;

    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 26
    return-object p0

    .line 27
    :cond_1
    sget-object p0, Landroidx/media3/exoplayer/audio/d2;->b:Lcom/google/common/collect/k6;

    .line 29
    return-object p0
.end method

.method private static d(Landroid/media/AudioDeviceInfo;)Lcom/google/common/collect/k6;
    .locals 2
    .annotation build Landroidx/annotation/x0;
        value = 0x1f
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/media/AudioDeviceInfo;",
            ")",
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/d2;->f(Landroid/media/AudioDeviceInfo;)Lcom/google/common/collect/k6;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/b2;->a(Landroid/media/AudioDeviceInfo;)Ljava/util/List;

    .line 15
    move-result-object p0

    .line 16
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    const/16 v1, 0x22

    .line 20
    if-lt v0, v1, :cond_1

    .line 22
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/p;->b(Ljava/util/List;)Lcom/google/common/collect/k6;

    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_1

    .line 32
    return-object v0

    .line 33
    :cond_1
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/p;->c(Ljava/util/List;)Lcom/google/common/collect/k6;

    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_2

    .line 43
    return-object p0

    .line 44
    :cond_2
    sget-object p0, Landroidx/media3/exoplayer/audio/d2;->b:Lcom/google/common/collect/k6;

    .line 46
    return-object p0
.end method

.method private static e(Landroid/media/AudioDeviceInfo;)Lcom/google/common/collect/k6;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1f
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/media/AudioDeviceInfo;",
            ")",
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/d2;->f(Landroid/media/AudioDeviceInfo;)Lcom/google/common/collect/k6;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object p0, Landroidx/media3/exoplayer/audio/d2;->b:Lcom/google/common/collect/k6;

    .line 14
    return-object p0
.end method

.method private static f(Landroid/media/AudioDeviceInfo;)Lcom/google/common/collect/k6;
    .locals 5
    .annotation build Landroidx/annotation/x0;
        value = 0x1f
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/media/AudioDeviceInfo;",
            ")",
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/a2;->a(Landroid/media/AudioDeviceInfo;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Ljava/util/TreeSet;

    .line 7
    new-instance v1, Landroidx/media3/exoplayer/audio/o;

    .line 9
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 12
    invoke-static {v1}, Ljava/util/Comparator;->comparing(Ljava/util/function/Function;)Ljava/util/Comparator;

    .line 15
    move-result-object v1

    .line 16
    invoke-interface {v1}, Ljava/util/Comparator;->reversed()Ljava/util/Comparator;

    .line 19
    move-result-object v1

    .line 20
    invoke-direct {v0, v1}, Ljava/util/TreeSet;-><init>(Ljava/util/Comparator;)V

    .line 23
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    move-result-object p0

    .line 27
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 33
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    move-result-object v1

    .line 37
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/a;->a(Ljava/lang/Object;)Landroid/media/AudioProfile;

    .line 40
    move-result-object v1

    .line 41
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/b;->a(Landroid/media/AudioProfile;)I

    .line 44
    move-result v2

    .line 45
    const/4 v3, 0x1

    .line 46
    if-ne v2, v3, :cond_1

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/c;->a(Landroid/media/AudioProfile;)I

    .line 52
    move-result v2

    .line 53
    invoke-static {v2}, Landroidx/media3/common/util/r1;->p1(I)Z

    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_0

    .line 59
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/d;->a(Landroid/media/AudioProfile;)[I

    .line 62
    move-result-object v1

    .line 63
    array-length v2, v1

    .line 64
    const/4 v3, 0x0

    .line 65
    :goto_1
    if-ge v3, v2, :cond_0

    .line 67
    aget v4, v1, v3

    .line 69
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    move-result-object v4

    .line 73
    invoke-virtual {v0, v4}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 76
    add-int/lit8 v3, v3, 0x1

    .line 78
    goto :goto_1

    .line 79
    :cond_2
    invoke-static {v0}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 82
    move-result-object p0

    .line 83
    return-object p0
.end method

.method public static g(Landroid/media/AudioDeviceInfo;)Lcom/google/common/collect/k6;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/media/AudioDeviceInfo;",
            ")",
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/r1;->a(I)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    sget-object p0, Landroidx/media3/exoplayer/audio/d2;->b:Lcom/google/common/collect/k6;

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x1

    .line 19
    if-ne v0, v1, :cond_1

    .line 21
    const/4 p0, 0x4

    .line 22
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    move-result-object p0

    .line 26
    invoke-static {p0}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_1
    invoke-virtual {p0}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 34
    move-result v0

    .line 35
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/r1;->c(I)Z

    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 41
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/d2;->b(Landroid/media/AudioDeviceInfo;)Lcom/google/common/collect/k6;

    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :cond_2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 48
    const/16 v1, 0x1f

    .line 50
    if-lt v0, v1, :cond_3

    .line 52
    invoke-virtual {p0}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 55
    move-result v2

    .line 56
    invoke-static {v2}, Landroidx/media3/exoplayer/audio/r1;->d(I)Z

    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_3

    .line 62
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/d2;->c(Landroid/media/AudioDeviceInfo;)Lcom/google/common/collect/k6;

    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :cond_3
    if-lt v0, v1, :cond_4

    .line 69
    invoke-virtual {p0}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 72
    move-result v2

    .line 73
    invoke-static {v2}, Landroidx/media3/exoplayer/audio/r1;->e(I)Z

    .line 76
    move-result v2

    .line 77
    if-eqz v2, :cond_4

    .line 79
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/d2;->d(Landroid/media/AudioDeviceInfo;)Lcom/google/common/collect/k6;

    .line 82
    move-result-object p0

    .line 83
    return-object p0

    .line 84
    :cond_4
    if-lt v0, v1, :cond_5

    .line 86
    invoke-virtual {p0}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 89
    move-result v0

    .line 90
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/r1;->f(I)Z

    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_5

    .line 96
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/d2;->e(Landroid/media/AudioDeviceInfo;)Lcom/google/common/collect/k6;

    .line 99
    move-result-object p0

    .line 100
    return-object p0

    .line 101
    :cond_5
    sget-object p0, Landroidx/media3/exoplayer/audio/d2;->b:Lcom/google/common/collect/k6;

    .line 103
    return-object p0
.end method
