.class final Landroidx/camera/camera2/internal/g;
.super Landroidx/camera/camera2/internal/m5$b;
.source "AutoValue_SupportedSurfaceCombination_FeatureSettings.java"


# instance fields
.field private final a:I

.field private final b:I

.field private final c:Z

.field private final d:Z


# direct methods
.method constructor <init>(IIZZ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/camera/camera2/internal/m5$b;-><init>()V

    .line 4
    iput p1, p0, Landroidx/camera/camera2/internal/g;->a:I

    .line 6
    iput p2, p0, Landroidx/camera/camera2/internal/g;->b:I

    .line 8
    iput-boolean p3, p0, Landroidx/camera/camera2/internal/g;->c:Z

    .line 10
    iput-boolean p4, p0, Landroidx/camera/camera2/internal/g;->d:Z

    .line 12
    return-void
.end method


# virtual methods
.method a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/camera/camera2/internal/g;->a:I

    .line 3
    return v0
.end method

.method b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/camera/camera2/internal/g;->b:I

    .line 3
    return v0
.end method

.method c()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/camera/camera2/internal/g;->c:Z

    .line 3
    return v0
.end method

.method d()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/camera/camera2/internal/g;->d:Z

    .line 3
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    .prologue
    .line 1
    if-ne p1, p0, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, Landroidx/camera/camera2/internal/m5$b;

    .line 6
    if-eqz v0, :cond_1

    .line 8
    check-cast p1, Landroidx/camera/camera2/internal/m5$b;

    .line 10
    iget v0, p0, Landroidx/camera/camera2/internal/g;->a:I

    .line 12
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/m5$b;->a()I

    .line 15
    move-result v1

    .line 16
    if-ne v0, v1, :cond_1

    .line 18
    iget v0, p0, Landroidx/camera/camera2/internal/g;->b:I

    .line 20
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/m5$b;->b()I

    .line 23
    move-result v1

    .line 24
    if-ne v0, v1, :cond_1

    .line 26
    iget-boolean v0, p0, Landroidx/camera/camera2/internal/g;->c:Z

    .line 28
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/m5$b;->c()Z

    .line 31
    move-result v1

    .line 32
    if-ne v0, v1, :cond_1

    .line 34
    iget-boolean v0, p0, Landroidx/camera/camera2/internal/g;->d:Z

    .line 36
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/m5$b;->d()Z

    .line 39
    move-result p1

    .line 40
    if-ne v0, p1, :cond_1

    .line 42
    :goto_0
    const/4 p1, 0x1

    .line 43
    return p1

    .line 44
    :cond_1
    const/4 p1, 0x0

    .line 45
    return p1
.end method

.method public hashCode()I
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/camera/camera2/internal/g;->a:I

    .line 3
    const v1, 0xf4243

    .line 6
    xor-int/2addr v0, v1

    .line 7
    mul-int/2addr v0, v1

    .line 8
    iget v2, p0, Landroidx/camera/camera2/internal/g;->b:I

    .line 10
    xor-int/2addr v0, v2

    .line 11
    mul-int/2addr v0, v1

    .line 12
    iget-boolean v2, p0, Landroidx/camera/camera2/internal/g;->c:Z

    .line 14
    const/16 v3, 0x4d5

    .line 16
    const/16 v4, 0x4cf

    .line 18
    if-eqz v2, :cond_0

    .line 20
    move v2, v4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move v2, v3

    .line 23
    :goto_0
    xor-int/2addr v0, v2

    .line 24
    mul-int/2addr v0, v1

    .line 25
    iget-boolean v1, p0, Landroidx/camera/camera2/internal/g;->d:Z

    .line 27
    if-eqz v1, :cond_1

    .line 29
    move v3, v4

    .line 30
    :cond_1
    xor-int/2addr v0, v3

    .line 31
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "FeatureSettings{cameraMode="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Landroidx/camera/camera2/internal/g;->a:I

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", requiredMaxBitDepth="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget v1, p0, Landroidx/camera/camera2/internal/g;->b:I

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", previewStabilizationOn="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-boolean v1, p0, Landroidx/camera/camera2/internal/g;->c:Z

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ", ultraHdrOn="

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget-boolean v1, p0, Landroidx/camera/camera2/internal/g;->d:Z

    .line 40
    const-string v2, "}"

    .line 42
    invoke-static {v0, v1, v2}, Landroidx/appcompat/app/h;->a(Ljava/lang/StringBuilder;ZLjava/lang/String;)Ljava/lang/String;

    .line 45
    move-result-object v0

    .line 46
    return-object v0
.end method
