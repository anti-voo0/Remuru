.class public final Landroidx/media3/extractor/mp3/h$a;
.super Ljava/lang/Object;
.source "Mp3InfoReplayGain.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/mp3/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/mp3/h$a$b;,
        Landroidx/media3/extractor/mp3/h$a$a;
    }
.end annotation


# static fields
.field public static final d:I = 0x1

.field public static final e:I = 0x2

.field public static final f:I = 0x0

.field public static final g:I = 0x1

.field public static final h:I = 0x2

.field public static final i:I = 0x3

.field public static final j:I = 0x4


# instance fields
.field public final a:I

.field public final b:I

.field public final c:F


# direct methods
.method private constructor <init>(IIF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/media3/extractor/mp3/h$a;->a:I

    .line 6
    iput p2, p0, Landroidx/media3/extractor/mp3/h$a;->b:I

    .line 8
    iput p3, p0, Landroidx/media3/extractor/mp3/h$a;->c:F

    .line 10
    return-void
.end method

.method static synthetic a(I)Landroidx/media3/extractor/mp3/h$a;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/extractor/mp3/h$a;->b(I)Landroidx/media3/extractor/mp3/h$a;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static b(I)Landroidx/media3/extractor/mp3/h$a;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    shr-int/lit8 v0, p0, 0xd

    .line 3
    and-int/lit8 v0, v0, 0x7

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    shr-int/lit8 v1, p0, 0xa

    .line 11
    and-int/lit8 v1, v1, 0x7

    .line 13
    and-int/lit16 v2, p0, 0x1ff

    .line 15
    and-int/lit16 p0, p0, 0x200

    .line 17
    if-eqz p0, :cond_1

    .line 19
    const/4 p0, -0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 p0, 0x1

    .line 22
    :goto_0
    mul-int/2addr v2, p0

    .line 23
    int-to-float p0, v2

    .line 24
    const/high16 v2, 0x41200000    # 10.0f

    .line 26
    div-float/2addr p0, v2

    .line 27
    new-instance v2, Landroidx/media3/extractor/mp3/h$a;

    .line 29
    invoke-direct {v2, v0, v1, p0}, Landroidx/media3/extractor/mp3/h$a;-><init>(IIF)V

    .line 32
    return-object v2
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
    instance-of v0, p1, Landroidx/media3/extractor/mp3/h$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Landroidx/media3/extractor/mp3/h$a;

    .line 9
    iget v0, p0, Landroidx/media3/extractor/mp3/h$a;->a:I

    .line 11
    iget v2, p1, Landroidx/media3/extractor/mp3/h$a;->a:I

    .line 13
    if-ne v0, v2, :cond_1

    .line 15
    iget v0, p0, Landroidx/media3/extractor/mp3/h$a;->b:I

    .line 17
    iget v2, p1, Landroidx/media3/extractor/mp3/h$a;->b:I

    .line 19
    if-ne v0, v2, :cond_1

    .line 21
    iget v0, p0, Landroidx/media3/extractor/mp3/h$a;->c:F

    .line 23
    iget p1, p1, Landroidx/media3/extractor/mp3/h$a;->c:F

    .line 25
    invoke-static {v0, p1}, Ljava/lang/Float;->compare(FF)I

    .line 28
    move-result p1

    .line 29
    if-nez p1, :cond_1

    .line 31
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_1
    return v1
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mp3/h$a;->a:I

    .line 3
    mul-int/lit8 v0, v0, 0x1f

    .line 5
    iget v1, p0, Landroidx/media3/extractor/mp3/h$a;->b:I

    .line 7
    add-int/2addr v0, v1

    .line 8
    mul-int/lit8 v0, v0, 0x1f

    .line 10
    iget v1, p0, Landroidx/media3/extractor/mp3/h$a;->c:F

    .line 12
    invoke-static {v1}, Ljava/lang/Float;->hashCode(F)I

    .line 15
    move-result v1

    .line 16
    add-int/2addr v1, v0

    .line 17
    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "GainField{name="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Landroidx/media3/extractor/mp3/h$a;->a:I

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", originator="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget v1, p0, Landroidx/media3/extractor/mp3/h$a;->b:I

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", gain="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget v1, p0, Landroidx/media3/extractor/mp3/h$a;->c:F

    .line 30
    const/16 v2, 0x7d

    .line 32
    invoke-static {v0, v1, v2}, Landroidx/compose/animation/e;->a(Ljava/lang/StringBuilder;FC)Ljava/lang/String;

    .line 35
    move-result-object v0

    .line 36
    return-object v0
.end method
