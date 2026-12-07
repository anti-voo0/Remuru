.class public final Landroidx/media3/extractor/metadata/id3/d;
.super Landroidx/media3/extractor/metadata/id3/i;
.source "ChapterTocFrame.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field public static final g:Ljava/lang/String;


# instance fields
.field public final b:Ljava/lang/String;

.field public final c:Z

.field public final d:Z

.field public final e:[Ljava/lang/String;

.field private final f:[Landroidx/media3/extractor/metadata/id3/i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "CTOC"

    sput-object v0, Landroidx/media3/extractor/metadata/id3/d;->g:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ZZ[Ljava/lang/String;[Landroidx/media3/extractor/metadata/id3/i;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "CTOC"

    .line 3
    invoke-direct {p0, v0}, Landroidx/media3/extractor/metadata/id3/i;-><init>(Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/media3/extractor/metadata/id3/d;->b:Ljava/lang/String;

    .line 8
    iput-boolean p2, p0, Landroidx/media3/extractor/metadata/id3/d;->c:Z

    .line 10
    iput-boolean p3, p0, Landroidx/media3/extractor/metadata/id3/d;->d:Z

    .line 12
    iput-object p4, p0, Landroidx/media3/extractor/metadata/id3/d;->e:[Ljava/lang/String;

    .line 14
    iput-object p5, p0, Landroidx/media3/extractor/metadata/id3/d;->f:[Landroidx/media3/extractor/metadata/id3/i;

    .line 16
    return-void
.end method


# virtual methods
.method public d(I)Landroidx/media3/extractor/metadata/id3/i;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/metadata/id3/d;->f:[Landroidx/media3/extractor/metadata/id3/i;

    .line 3
    aget-object p1, v0, p1

    .line 5
    return-object p1
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/metadata/id3/d;->f:[Landroidx/media3/extractor/metadata/id3/i;

    .line 3
    array-length v0, v0

    .line 4
    return v0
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
    const-class v3, Landroidx/media3/extractor/metadata/id3/d;

    .line 14
    if-eq v3, v2, :cond_1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    check-cast p1, Landroidx/media3/extractor/metadata/id3/d;

    .line 19
    iget-boolean v2, p0, Landroidx/media3/extractor/metadata/id3/d;->c:Z

    .line 21
    iget-boolean v3, p1, Landroidx/media3/extractor/metadata/id3/d;->c:Z

    .line 23
    if-ne v2, v3, :cond_2

    .line 25
    iget-boolean v2, p0, Landroidx/media3/extractor/metadata/id3/d;->d:Z

    .line 27
    iget-boolean v3, p1, Landroidx/media3/extractor/metadata/id3/d;->d:Z

    .line 29
    if-ne v2, v3, :cond_2

    .line 31
    iget-object v2, p0, Landroidx/media3/extractor/metadata/id3/d;->b:Ljava/lang/String;

    .line 33
    iget-object v3, p1, Landroidx/media3/extractor/metadata/id3/d;->b:Ljava/lang/String;

    .line 35
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_2

    .line 41
    iget-object v2, p0, Landroidx/media3/extractor/metadata/id3/d;->e:[Ljava/lang/String;

    .line 43
    iget-object v3, p1, Landroidx/media3/extractor/metadata/id3/d;->e:[Ljava/lang/String;

    .line 45
    invoke-static {v2, v3}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_2

    .line 51
    iget-object v2, p0, Landroidx/media3/extractor/metadata/id3/d;->f:[Landroidx/media3/extractor/metadata/id3/i;

    .line 53
    iget-object p1, p1, Landroidx/media3/extractor/metadata/id3/d;->f:[Landroidx/media3/extractor/metadata/id3/i;

    .line 55
    invoke-static {v2, p1}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_2

    .line 61
    return v0

    .line 62
    :cond_2
    :goto_0
    return v1
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/metadata/id3/d;->c:Z

    .line 3
    const/16 v1, 0x20f

    .line 5
    add-int/2addr v1, v0

    .line 6
    mul-int/lit8 v1, v1, 0x1f

    .line 8
    iget-boolean v0, p0, Landroidx/media3/extractor/metadata/id3/d;->d:Z

    .line 10
    add-int/2addr v1, v0

    .line 11
    mul-int/lit8 v1, v1, 0x1f

    .line 13
    iget-object v0, p0, Landroidx/media3/extractor/metadata/id3/d;->b:Ljava/lang/String;

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 20
    move-result v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    add-int/2addr v1, v0

    .line 24
    return v1
.end method
