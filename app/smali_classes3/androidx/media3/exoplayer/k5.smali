.class public final Landroidx/media3/exoplayer/k5;
.super Ljava/lang/Object;
.source "RendererConfiguration.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field public static final c:Landroidx/media3/exoplayer/k5;


# instance fields
.field public final a:I

.field public final b:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/k5;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, v1}, Landroidx/media3/exoplayer/k5;-><init>(IZ)V

    .line 7
    sput-object v0, Landroidx/media3/exoplayer/k5;->c:Landroidx/media3/exoplayer/k5;

    .line 9
    return-void
.end method

.method public constructor <init>(IZ)V
    .locals 0

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput p1, p0, Landroidx/media3/exoplayer/k5;->a:I

    .line 6
    iput-boolean p2, p0, Landroidx/media3/exoplayer/k5;->b:Z

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/media3/exoplayer/k5;->a:I

    .line 3
    iput-boolean p1, p0, Landroidx/media3/exoplayer/k5;->b:Z

    return-void
.end method


# virtual methods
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
    const-class v3, Landroidx/media3/exoplayer/k5;

    .line 14
    if-eq v3, v2, :cond_1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    check-cast p1, Landroidx/media3/exoplayer/k5;

    .line 19
    iget v2, p0, Landroidx/media3/exoplayer/k5;->a:I

    .line 21
    iget v3, p1, Landroidx/media3/exoplayer/k5;->a:I

    .line 23
    if-ne v2, v3, :cond_2

    .line 25
    iget-boolean v2, p0, Landroidx/media3/exoplayer/k5;->b:Z

    .line 27
    iget-boolean p1, p1, Landroidx/media3/exoplayer/k5;->b:Z

    .line 29
    if-ne v2, p1, :cond_2

    .line 31
    return v0

    .line 32
    :cond_2
    :goto_0
    return v1
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/k5;->a:I

    .line 3
    shl-int/lit8 v0, v0, 0x1

    .line 5
    iget-boolean v1, p0, Landroidx/media3/exoplayer/k5;->b:Z

    .line 7
    add-int/2addr v0, v1

    .line 8
    return v0
.end method
