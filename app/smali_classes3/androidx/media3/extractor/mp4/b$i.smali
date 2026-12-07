.class final Landroidx/media3/extractor/mp4/b$i;
.super Ljava/lang/Object;
.source "BoxParser.java"

# interfaces
.implements Landroidx/media3/extractor/mp4/b$f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/mp4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "i"
.end annotation


# instance fields
.field private final a:I

.field private final b:I

.field private final c:Landroidx/media3/common/util/s0;


# direct methods
.method public constructor <init>(Landroidx/media3/container/d$c;Landroidx/media3/common/m0;)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iget-object p1, p1, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 6
    iput-object p1, p0, Landroidx/media3/extractor/mp4/b$i;->c:Landroidx/media3/common/util/s0;

    .line 8
    const/16 v0, 0xc

    .line 10
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 13
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->Y()I

    .line 16
    move-result v0

    .line 17
    iget-object v1, p2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 19
    const-string v2, "audio/raw"

    .line 21
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 27
    iget v1, p2, Landroidx/media3/common/m0;->J:I

    .line 29
    iget p2, p2, Landroidx/media3/common/m0;->H:I

    .line 31
    invoke-static {v1, p2}, Landroidx/media3/common/util/r1;->L0(II)I

    .line 34
    move-result p2

    .line 35
    rem-int v1, v0, p2

    .line 37
    if-eqz v1, :cond_0

    .line 39
    new-instance v1, Ljava/lang/StringBuilder;

    .line 41
    const-string v2, "Audio sample size mismatch. stsd sample size: "

    .line 43
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 46
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    const-string v2, ", stsz sample size: "

    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 57
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    move-result-object v0

    .line 61
    const-string v1, "BoxParsers"

    .line 63
    invoke-static {v1, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    move v0, p2

    .line 67
    :cond_0
    if-nez v0, :cond_1

    .line 69
    const/4 v0, -0x1

    .line 70
    :cond_1
    iput v0, p0, Landroidx/media3/extractor/mp4/b$i;->a:I

    .line 72
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->Y()I

    .line 75
    move-result p1

    .line 76
    iput p1, p0, Landroidx/media3/extractor/mp4/b$i;->b:I

    .line 78
    return-void
.end method


# virtual methods
.method public a()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mp4/b$i;->a:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    iget-object v0, p0, Landroidx/media3/extractor/mp4/b$i;->c:Landroidx/media3/common/util/s0;

    .line 8
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Y()I

    .line 11
    move-result v0

    .line 12
    :cond_0
    return v0
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mp4/b$i;->b:I

    .line 3
    return v0
.end method

.method public c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/mp4/b$i;->a:I

    .line 3
    return v0
.end method
