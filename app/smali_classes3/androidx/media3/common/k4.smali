.class public final Landroidx/media3/common/k4;
.super Ljava/lang/Object;
.source "SurfaceInfo.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field public final a:Landroid/view/Surface;

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:Z


# direct methods
.method public constructor <init>(Landroid/view/Surface;II)V
    .locals 6

    .prologue
    const/4 v5, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    .line 1
    invoke-direct/range {v0 .. v5}, Landroidx/media3/common/k4;-><init>(Landroid/view/Surface;IIIZ)V

    return-void
.end method

.method public constructor <init>(Landroid/view/Surface;III)V
    .locals 6

    .prologue
    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    .line 2
    invoke-direct/range {v0 .. v5}, Landroidx/media3/common/k4;-><init>(Landroid/view/Surface;IIIZ)V

    return-void
.end method

.method public constructor <init>(Landroid/view/Surface;IIIZ)V
    .locals 2

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p4, :cond_1

    const/16 v0, 0x5a

    if-eq p4, v0, :cond_1

    const/16 v0, 0xb4

    if-eq p4, v0, :cond_1

    const/16 v0, 0x10e

    if-ne p4, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 4
    :goto_1
    const-string v1, "orientationDegrees must be 0, 90, 180, or 270"

    invoke-static {v0, v1}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 5
    iput-object p1, p0, Landroidx/media3/common/k4;->a:Landroid/view/Surface;

    .line 6
    iput p2, p0, Landroidx/media3/common/k4;->b:I

    .line 7
    iput p3, p0, Landroidx/media3/common/k4;->c:I

    .line 8
    iput p4, p0, Landroidx/media3/common/k4;->d:I

    .line 9
    iput-boolean p5, p0, Landroidx/media3/common/k4;->e:Z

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
    instance-of v1, p1, Landroidx/media3/common/k4;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/media3/common/k4;

    .line 13
    iget v1, p0, Landroidx/media3/common/k4;->b:I

    .line 15
    iget v3, p1, Landroidx/media3/common/k4;->b:I

    .line 17
    if-ne v1, v3, :cond_2

    .line 19
    iget v1, p0, Landroidx/media3/common/k4;->c:I

    .line 21
    iget v3, p1, Landroidx/media3/common/k4;->c:I

    .line 23
    if-ne v1, v3, :cond_2

    .line 25
    iget v1, p0, Landroidx/media3/common/k4;->d:I

    .line 27
    iget v3, p1, Landroidx/media3/common/k4;->d:I

    .line 29
    if-ne v1, v3, :cond_2

    .line 31
    iget-boolean v1, p0, Landroidx/media3/common/k4;->e:Z

    .line 33
    iget-boolean v3, p1, Landroidx/media3/common/k4;->e:Z

    .line 35
    if-ne v1, v3, :cond_2

    .line 37
    iget-object v1, p0, Landroidx/media3/common/k4;->a:Landroid/view/Surface;

    .line 39
    iget-object p1, p1, Landroidx/media3/common/k4;->a:Landroid/view/Surface;

    .line 41
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_2

    .line 47
    return v0

    .line 48
    :cond_2
    return v2
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/k4;->a:Landroid/view/Surface;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget v1, p0, Landroidx/media3/common/k4;->b:I

    .line 11
    add-int/2addr v0, v1

    .line 12
    mul-int/lit8 v0, v0, 0x1f

    .line 14
    iget v1, p0, Landroidx/media3/common/k4;->c:I

    .line 16
    add-int/2addr v0, v1

    .line 17
    mul-int/lit8 v0, v0, 0x1f

    .line 19
    iget v1, p0, Landroidx/media3/common/k4;->d:I

    .line 21
    add-int/2addr v0, v1

    .line 22
    mul-int/lit8 v0, v0, 0x1f

    .line 24
    iget-boolean v1, p0, Landroidx/media3/common/k4;->e:Z

    .line 26
    add-int/2addr v0, v1

    .line 27
    return v0
.end method
