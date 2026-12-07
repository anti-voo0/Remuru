.class public final Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;
.super Ljava/lang/Object;
.source "AudioOutputProvider.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/AudioOutputProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:Z

.field public final e:Z

.field public final f:I

.field public final g:Landroidx/media3/common/h;

.field public final h:I

.field public final i:I

.field public final j:Z

.field public final k:Z


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->a(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;)I

    move-result v0

    iput v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a:I

    .line 4
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->b(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;)I

    move-result v0

    iput v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->b:I

    .line 5
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->c(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;)I

    move-result v0

    iput v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->c:I

    .line 6
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->d(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->d:Z

    .line 7
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->e(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->e:Z

    .line 8
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->f(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;)I

    move-result v0

    iput v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->f:I

    .line 9
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->g(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;)Landroidx/media3/common/h;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->g:Landroidx/media3/common/h;

    .line 10
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->h(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;)I

    move-result v0

    iput v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->h:I

    .line 11
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->i(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;)I

    move-result v0

    iput v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->i:I

    .line 12
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->j(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->j:Z

    .line 13
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->k(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;)Z

    move-result p1

    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->k:Z

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;Landroidx/media3/exoplayer/audio/AudioOutputProvider$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;-><init>(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;)V

    return-void
.end method


# virtual methods
.method public a()Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;-><init>(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;Landroidx/media3/exoplayer/audio/AudioOutputProvider$a;)V

    .line 7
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
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    move-result-object v2

    .line 12
    const-class v3, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 14
    if-eq v3, v2, :cond_1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    check-cast p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 19
    iget v2, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a:I

    .line 21
    iget v3, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a:I

    .line 23
    if-ne v2, v3, :cond_2

    .line 25
    iget v2, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->b:I

    .line 27
    iget v3, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->b:I

    .line 29
    if-ne v2, v3, :cond_2

    .line 31
    iget v2, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->c:I

    .line 33
    iget v3, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->c:I

    .line 35
    if-ne v2, v3, :cond_2

    .line 37
    iget-boolean v2, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->d:Z

    .line 39
    iget-boolean v3, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->d:Z

    .line 41
    if-ne v2, v3, :cond_2

    .line 43
    iget-boolean v2, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->e:Z

    .line 45
    iget-boolean v3, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->e:Z

    .line 47
    if-ne v2, v3, :cond_2

    .line 49
    iget v2, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->f:I

    .line 51
    iget v3, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->f:I

    .line 53
    if-ne v2, v3, :cond_2

    .line 55
    iget v2, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->h:I

    .line 57
    iget v3, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->h:I

    .line 59
    if-ne v2, v3, :cond_2

    .line 61
    iget v2, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->i:I

    .line 63
    iget v3, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->i:I

    .line 65
    if-ne v2, v3, :cond_2

    .line 67
    iget-boolean v2, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->j:Z

    .line 69
    iget-boolean v3, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->j:Z

    .line 71
    if-ne v2, v3, :cond_2

    .line 73
    iget-boolean v2, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->k:Z

    .line 75
    iget-boolean v3, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->k:Z

    .line 77
    if-ne v2, v3, :cond_2

    .line 79
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->g:Landroidx/media3/common/h;

    .line 81
    iget-object p1, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->g:Landroidx/media3/common/h;

    .line 83
    invoke-virtual {v2, p1}, Landroidx/media3/common/h;->equals(Ljava/lang/Object;)Z

    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_2

    .line 89
    return v0

    .line 90
    :cond_2
    :goto_0
    return v1
.end method

.method public hashCode()I
    .locals 12

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a:I

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    move-result-object v1

    .line 7
    iget v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->b:I

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object v2

    .line 13
    iget v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->c:I

    .line 15
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    move-result-object v3

    .line 19
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->d:Z

    .line 21
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    move-result-object v4

    .line 25
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->e:Z

    .line 27
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 30
    move-result-object v5

    .line 31
    iget v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->f:I

    .line 33
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    move-result-object v6

    .line 37
    iget-object v7, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->g:Landroidx/media3/common/h;

    .line 39
    iget v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->h:I

    .line 41
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    move-result-object v8

    .line 45
    iget v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->i:I

    .line 47
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    move-result-object v9

    .line 51
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->k:Z

    .line 53
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 56
    move-result-object v10

    .line 57
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->j:Z

    .line 59
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 62
    move-result-object v11

    .line 63
    filled-new-array/range {v1 .. v11}, [Ljava/lang/Object;

    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 70
    move-result v0

    .line 71
    return v0
.end method
