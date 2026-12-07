.class public final Landroidx/media3/extractor/mp4/c0;
.super Ljava/lang/Object;
.source "UnsupportedBrandsSniffFailure.java"

# interfaces
.implements Landroidx/media3/extractor/w0;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field public final a:I

.field public final b:Lcom/google/common/primitives/j;


# direct methods
.method public constructor <init>(I[I)V
    .locals 0
    .param p2    # [I
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/media3/extractor/mp4/c0;->a:I

    .line 6
    if-eqz p2, :cond_0

    .line 8
    invoke-static {p2}, Lcom/google/common/primitives/j;->j([I)Lcom/google/common/primitives/j;

    .line 11
    move-result-object p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {}, Lcom/google/common/primitives/j;->q()Lcom/google/common/primitives/j;

    .line 16
    move-result-object p1

    .line 17
    :goto_0
    iput-object p1, p0, Landroidx/media3/extractor/mp4/c0;->b:Lcom/google/common/primitives/j;

    .line 19
    return-void
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    iget-object v1, p0, Landroidx/media3/extractor/mp4/c0;->b:Lcom/google/common/primitives/j;

    .line 5
    invoke-virtual {v1}, Lcom/google/common/primitives/j;->p()I

    .line 8
    move-result v1

    .line 9
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    iget-object v2, p0, Landroidx/media3/extractor/mp4/c0;->b:Lcom/google/common/primitives/j;

    .line 15
    invoke-virtual {v2}, Lcom/google/common/primitives/j;->p()I

    .line 18
    move-result v2

    .line 19
    if-ge v1, v2, :cond_0

    .line 21
    iget-object v2, p0, Landroidx/media3/extractor/mp4/c0;->b:Lcom/google/common/primitives/j;

    .line 23
    invoke-virtual {v2, v1}, Lcom/google/common/primitives/j;->k(I)I

    .line 26
    move-result v2

    .line 27
    invoke-static {v2}, Landroidx/media3/common/util/r1;->K2(I)Ljava/lang/String;

    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 39
    const-string v2, "UnsupportedBrands{major="

    .line 41
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 44
    iget v2, p0, Landroidx/media3/extractor/mp4/c0;->a:I

    .line 46
    invoke-static {v2}, Landroidx/media3/common/util/r1;->K2(I)Ljava/lang/String;

    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    const-string v2, ", compatible="

    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    const-string v0, "}"

    .line 63
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    move-result-object v0

    .line 70
    return-object v0
.end method
