.class public final Landroidx/media3/extractor/mp3/h;
.super Ljava/lang/Object;
.source "Mp3InfoReplayGain.java"

# interfaces
.implements Landroidx/media3/common/g1$a;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/mp3/h$a;
    }
.end annotation


# instance fields
.field public final a:F

.field public b:Landroidx/media3/extractor/mp3/h$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public c:Landroidx/media3/extractor/mp3/h$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method private constructor <init>(FLandroidx/media3/extractor/mp3/h$a;Landroidx/media3/extractor/mp3/h$a;)V
    .locals 0
    .param p2    # Landroidx/media3/extractor/mp3/h$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroidx/media3/extractor/mp3/h$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/media3/extractor/mp3/h;->a:F

    .line 6
    iput-object p2, p0, Landroidx/media3/extractor/mp3/h;->b:Landroidx/media3/extractor/mp3/h$a;

    .line 8
    iput-object p3, p0, Landroidx/media3/extractor/mp3/h;->c:Landroidx/media3/extractor/mp3/h$a;

    .line 10
    return-void
.end method

.method public static d(FII)Landroidx/media3/extractor/mp3/h;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/extractor/mp3/h$a;->a(I)Landroidx/media3/extractor/mp3/h$a;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p2}, Landroidx/media3/extractor/mp3/h$a;->a(I)Landroidx/media3/extractor/mp3/h$a;

    .line 8
    move-result-object p2

    .line 9
    const/4 v0, 0x0

    .line 10
    cmpg-float v0, p0, v0

    .line 12
    if-gtz v0, :cond_0

    .line 14
    if-nez p1, :cond_0

    .line 16
    if-nez p2, :cond_0

    .line 18
    const/4 p0, 0x0

    .line 19
    return-object p0

    .line 20
    :cond_0
    new-instance v0, Landroidx/media3/extractor/mp3/h;

    .line 22
    invoke-direct {v0, p0, p1, p2}, Landroidx/media3/extractor/mp3/h;-><init>(FLandroidx/media3/extractor/mp3/h$a;Landroidx/media3/extractor/mp3/h$a;)V

    .line 25
    return-object v0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/media3/extractor/mp3/h;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Landroidx/media3/extractor/mp3/h;

    .line 9
    iget v0, p0, Landroidx/media3/extractor/mp3/h;->a:F

    .line 11
    iget v2, p1, Landroidx/media3/extractor/mp3/h;->a:F

    .line 13
    invoke-static {v0, v2}, Ljava/lang/Float;->compare(FF)I

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 19
    iget-object v0, p0, Landroidx/media3/extractor/mp3/h;->b:Landroidx/media3/extractor/mp3/h$a;

    .line 21
    iget-object v2, p1, Landroidx/media3/extractor/mp3/h;->b:Landroidx/media3/extractor/mp3/h$a;

    .line 23
    invoke-static {v0, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 29
    iget-object v0, p0, Landroidx/media3/extractor/mp3/h;->c:Landroidx/media3/extractor/mp3/h$a;

    .line 31
    iget-object p1, p1, Landroidx/media3/extractor/mp3/h;->c:Landroidx/media3/extractor/mp3/h$a;

    .line 33
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_1

    .line 39
    const/4 p1, 0x1

    .line 40
    return p1

    .line 41
    :cond_1
    return v1
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mp3/h;->a:F

    .line 3
    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget-object v1, p0, Landroidx/media3/extractor/mp3/h;->b:Landroidx/media3/extractor/mp3/h$a;

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 14
    invoke-virtual {v1}, Landroidx/media3/extractor/mp3/h$a;->hashCode()I

    .line 17
    move-result v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v1, v2

    .line 20
    :goto_0
    add-int/2addr v0, v1

    .line 21
    mul-int/lit8 v0, v0, 0x1f

    .line 23
    iget-object v1, p0, Landroidx/media3/extractor/mp3/h;->c:Landroidx/media3/extractor/mp3/h$a;

    .line 25
    if-eqz v1, :cond_1

    .line 27
    invoke-virtual {v1}, Landroidx/media3/extractor/mp3/h$a;->hashCode()I

    .line 30
    move-result v2

    .line 31
    :cond_1
    add-int/2addr v0, v2

    .line 32
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "ReplayGain Xing/Info: peak="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Landroidx/media3/extractor/mp3/h;->a:F

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", field 1="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Landroidx/media3/extractor/mp3/h;->b:Landroidx/media3/extractor/mp3/h$a;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", field 2="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-object v1, p0, Landroidx/media3/extractor/mp3/h;->c:Landroidx/media3/extractor/mp3/h$a;

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method
