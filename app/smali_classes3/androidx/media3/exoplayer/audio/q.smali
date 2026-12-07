.class public final Landroidx/media3/exoplayer/audio/q;
.super Ljava/lang/Object;
.source "AudioOffloadSupport.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/audio/q$b;
    }
.end annotation


# static fields
.field public static final d:Landroidx/media3/exoplayer/audio/q;


# instance fields
.field public final a:Z

.field public final b:Z

.field public final c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/audio/q$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/q$b;->d()Landroidx/media3/exoplayer/audio/q;

    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Landroidx/media3/exoplayer/audio/q;->d:Landroidx/media3/exoplayer/audio/q;

    .line 12
    return-void
.end method

.method private constructor <init>(Landroidx/media3/exoplayer/audio/q$b;)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/q$b;->a(Landroidx/media3/exoplayer/audio/q$b;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/q;->a:Z

    .line 4
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/q$b;->b(Landroidx/media3/exoplayer/audio/q$b;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/q;->b:Z

    .line 5
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/q$b;->c(Landroidx/media3/exoplayer/audio/q$b;)Z

    move-result p1

    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/q;->c:Z

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/audio/q$b;Landroidx/media3/exoplayer/audio/q$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/q;-><init>(Landroidx/media3/exoplayer/audio/q$b;)V

    return-void
.end method


# virtual methods
.method public a()Landroidx/media3/exoplayer/audio/q$b;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/audio/q$b;

    .line 3
    invoke-direct {v0, p0}, Landroidx/media3/exoplayer/audio/q$b;-><init>(Landroidx/media3/exoplayer/audio/q;)V

    .line 6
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
    const-class v3, Landroidx/media3/exoplayer/audio/q;

    .line 14
    if-eq v3, v2, :cond_1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    check-cast p1, Landroidx/media3/exoplayer/audio/q;

    .line 19
    iget-boolean v2, p0, Landroidx/media3/exoplayer/audio/q;->a:Z

    .line 21
    iget-boolean v3, p1, Landroidx/media3/exoplayer/audio/q;->a:Z

    .line 23
    if-ne v2, v3, :cond_2

    .line 25
    iget-boolean v2, p0, Landroidx/media3/exoplayer/audio/q;->b:Z

    .line 27
    iget-boolean v3, p1, Landroidx/media3/exoplayer/audio/q;->b:Z

    .line 29
    if-ne v2, v3, :cond_2

    .line 31
    iget-boolean v2, p0, Landroidx/media3/exoplayer/audio/q;->c:Z

    .line 33
    iget-boolean p1, p1, Landroidx/media3/exoplayer/audio/q;->c:Z

    .line 35
    if-ne v2, p1, :cond_2

    .line 37
    return v0

    .line 38
    :cond_2
    :goto_0
    return v1
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/q;->a:Z

    .line 3
    shl-int/lit8 v0, v0, 0x2

    .line 5
    iget-boolean v1, p0, Landroidx/media3/exoplayer/audio/q;->b:Z

    .line 7
    shl-int/lit8 v1, v1, 0x1

    .line 9
    add-int/2addr v0, v1

    .line 10
    iget-boolean v1, p0, Landroidx/media3/exoplayer/audio/q;->c:Z

    .line 12
    add-int/2addr v0, v1

    .line 13
    return v0
.end method
