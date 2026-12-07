.class public final Landroidx/media3/extractor/text/s;
.super Ljava/lang/Object;
.source "SubtitleTranscodingExtractorOutput.java"

# interfaces
.implements Landroidx/media3/extractor/u;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Landroidx/media3/extractor/u;

.field private final b:Landroidx/media3/extractor/text/q$a;

.field private final c:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/media3/extractor/text/u;",
            ">;"
        }
    .end annotation
.end field

.field private d:Z


# direct methods
.method public constructor <init>(Landroidx/media3/extractor/u;Landroidx/media3/extractor/text/q$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/text/s;->a:Landroidx/media3/extractor/u;

    .line 6
    iput-object p2, p0, Landroidx/media3/extractor/text/s;->b:Landroidx/media3/extractor/text/q$a;

    .line 8
    new-instance p1, Landroid/util/SparseArray;

    .line 10
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 13
    iput-object p1, p0, Landroidx/media3/extractor/text/s;->c:Landroid/util/SparseArray;

    .line 15
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/media3/extractor/text/s;->c:Landroid/util/SparseArray;

    .line 4
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/media3/extractor/text/s;->c:Landroid/util/SparseArray;

    .line 12
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/media3/extractor/text/u;

    .line 18
    invoke-virtual {v1}, Landroidx/media3/extractor/text/u;->k()V

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public b(II)Landroidx/media3/extractor/a1;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    if-eq p2, v0, :cond_0

    .line 4
    const/4 v1, 0x5

    .line 5
    if-eq p2, v1, :cond_0

    .line 7
    const/4 v1, 0x1

    .line 8
    iput-boolean v1, p0, Landroidx/media3/extractor/text/s;->d:Z

    .line 10
    :cond_0
    if-eq p2, v0, :cond_1

    .line 12
    iget-object v0, p0, Landroidx/media3/extractor/text/s;->a:Landroidx/media3/extractor/u;

    .line 14
    invoke-interface {v0, p1, p2}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 17
    move-result-object p1

    .line 18
    return-object p1

    .line 19
    :cond_1
    iget-object v0, p0, Landroidx/media3/extractor/text/s;->c:Landroid/util/SparseArray;

    .line 21
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroidx/media3/extractor/text/u;

    .line 27
    if-eqz v0, :cond_2

    .line 29
    return-object v0

    .line 30
    :cond_2
    new-instance v0, Landroidx/media3/extractor/text/u;

    .line 32
    iget-object v1, p0, Landroidx/media3/extractor/text/s;->a:Landroidx/media3/extractor/u;

    .line 34
    invoke-interface {v1, p1, p2}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 37
    move-result-object p2

    .line 38
    iget-object v1, p0, Landroidx/media3/extractor/text/s;->b:Landroidx/media3/extractor/text/q$a;

    .line 40
    invoke-direct {v0, p2, v1}, Landroidx/media3/extractor/text/u;-><init>(Landroidx/media3/extractor/a1;Landroidx/media3/extractor/text/q$a;)V

    .line 43
    iget-object p2, p0, Landroidx/media3/extractor/text/s;->c:Landroid/util/SparseArray;

    .line 45
    invoke-virtual {p2, p1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 48
    return-object v0
.end method

.method public o()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/s;->a:Landroidx/media3/extractor/u;

    .line 3
    invoke-interface {v0}, Landroidx/media3/extractor/u;->o()V

    .line 6
    iget-boolean v0, p0, Landroidx/media3/extractor/text/s;->d:Z

    .line 8
    if-eqz v0, :cond_0

    .line 10
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v1, p0, Landroidx/media3/extractor/text/s;->c:Landroid/util/SparseArray;

    .line 13
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 16
    move-result v1

    .line 17
    if-ge v0, v1, :cond_0

    .line 19
    iget-object v1, p0, Landroidx/media3/extractor/text/s;->c:Landroid/util/SparseArray;

    .line 21
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Landroidx/media3/extractor/text/u;

    .line 27
    const/4 v2, 0x1

    .line 28
    invoke-virtual {v1, v2}, Landroidx/media3/extractor/text/u;->l(Z)V

    .line 31
    add-int/lit8 v0, v0, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return-void
.end method

.method public t(Landroidx/media3/extractor/s0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/s;->a:Landroidx/media3/extractor/u;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 6
    return-void
.end method
