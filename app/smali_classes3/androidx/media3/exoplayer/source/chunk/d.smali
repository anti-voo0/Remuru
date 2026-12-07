.class public final Landroidx/media3/exoplayer/source/chunk/d;
.super Ljava/lang/Object;
.source "BundledChunkExtractor.java"

# interfaces
.implements Landroidx/media3/extractor/u;
.implements Landroidx/media3/exoplayer/source/chunk/g;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/chunk/d$d;,
        Landroidx/media3/exoplayer/source/chunk/d$b;,
        Landroidx/media3/exoplayer/source/chunk/d$c;
    }
.end annotation


# static fields
.field public static final k:Landroidx/media3/exoplayer/source/chunk/d$c;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final l:Landroidx/media3/extractor/q0;


# instance fields
.field private final a:Landroidx/media3/extractor/s;

.field private final b:I

.field private final c:Landroidx/media3/common/m0;

.field private final d:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/media3/exoplayer/source/chunk/d$b;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Landroidx/media3/exoplayer/source/chunk/d$d;

.field private f:Z

.field private g:Landroidx/media3/exoplayer/source/chunk/g$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private h:J

.field private i:Landroidx/media3/extractor/s0;

.field private j:[Landroidx/media3/common/m0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/chunk/d$c;

    .line 3
    invoke-direct {v0}, Landroidx/media3/exoplayer/source/chunk/d$c;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/exoplayer/source/chunk/d;->k:Landroidx/media3/exoplayer/source/chunk/d$c;

    .line 8
    new-instance v0, Landroidx/media3/extractor/q0;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    sput-object v0, Landroidx/media3/exoplayer/source/chunk/d;->l:Landroidx/media3/extractor/q0;

    .line 15
    return-void
.end method

.method public constructor <init>(Landroidx/media3/extractor/s;ILandroidx/media3/common/m0;)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/source/chunk/d$d;->a:Landroidx/media3/exoplayer/source/chunk/d$d;

    invoke-direct {p0, p1, p2, p3, v0}, Landroidx/media3/exoplayer/source/chunk/d;-><init>(Landroidx/media3/extractor/s;ILandroidx/media3/common/m0;Landroidx/media3/exoplayer/source/chunk/d$d;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/extractor/s;ILandroidx/media3/common/m0;Landroidx/media3/exoplayer/source/chunk/d$d;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/d;->a:Landroidx/media3/extractor/s;

    .line 4
    iput p2, p0, Landroidx/media3/exoplayer/source/chunk/d;->b:I

    .line 5
    iput-object p3, p0, Landroidx/media3/exoplayer/source/chunk/d;->c:Landroidx/media3/common/m0;

    .line 6
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/d;->d:Landroid/util/SparseArray;

    .line 7
    iput-object p4, p0, Landroidx/media3/exoplayer/source/chunk/d;->e:Landroidx/media3/exoplayer/source/chunk/d$d;

    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/extractor/t;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/d;->a:Landroidx/media3/extractor/s;

    .line 3
    sget-object v1, Landroidx/media3/exoplayer/source/chunk/d;->l:Landroidx/media3/extractor/q0;

    .line 5
    invoke-interface {v0, p1, v1}, Landroidx/media3/extractor/s;->d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I

    .line 8
    move-result p1

    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-eq p1, v1, :cond_0

    .line 13
    move v2, v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v2, v0

    .line 16
    :goto_0
    invoke-static {v2}, Lcom/google/common/base/j0;->g0(Z)V

    .line 19
    if-nez p1, :cond_1

    .line 21
    return v1

    .line 22
    :cond_1
    return v0
.end method

.method public b(II)Landroidx/media3/extractor/a1;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/d;->d:Landroid/util/SparseArray;

    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/source/chunk/d$b;

    .line 9
    if-nez v0, :cond_2

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/d;->j:[Landroidx/media3/common/m0;

    .line 13
    if-nez v0, :cond_0

    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 21
    new-instance v1, Landroidx/media3/exoplayer/source/chunk/d$b;

    .line 23
    iget v0, p0, Landroidx/media3/exoplayer/source/chunk/d;->b:I

    .line 25
    if-ne p2, v0, :cond_1

    .line 27
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/d;->c:Landroidx/media3/common/m0;

    .line 29
    :goto_1
    move-object v4, v0

    .line 30
    goto :goto_2

    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    goto :goto_1

    .line 33
    :goto_2
    iget-object v5, p0, Landroidx/media3/exoplayer/source/chunk/d;->e:Landroidx/media3/exoplayer/source/chunk/d$d;

    .line 35
    const/4 v6, 0x0

    .line 36
    move v2, p1

    .line 37
    move v3, p2

    .line 38
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/source/chunk/d$b;-><init>(IILandroidx/media3/common/m0;Landroidx/media3/exoplayer/source/chunk/d$d;Landroidx/media3/exoplayer/source/chunk/d$a;)V

    .line 41
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/d;->g:Landroidx/media3/exoplayer/source/chunk/g$b;

    .line 43
    iget-wide v3, p0, Landroidx/media3/exoplayer/source/chunk/d;->h:J

    .line 45
    invoke-virtual {v1, p1, v3, v4}, Landroidx/media3/exoplayer/source/chunk/d$b;->h(Landroidx/media3/exoplayer/source/chunk/g$b;J)V

    .line 48
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/d;->d:Landroid/util/SparseArray;

    .line 50
    invoke-virtual {p1, v2, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 53
    return-object v1

    .line 54
    :cond_2
    return-object v0
.end method

.method public c()Landroidx/media3/extractor/g;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/d;->i:Landroidx/media3/extractor/s0;

    .line 3
    instance-of v1, v0, Landroidx/media3/extractor/g;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    check-cast v0, Landroidx/media3/extractor/g;

    .line 9
    return-object v0

    .line 10
    :cond_0
    instance-of v1, v0, Landroidx/media3/extractor/i;

    .line 12
    if-eqz v1, :cond_1

    .line 14
    check-cast v0, Landroidx/media3/extractor/i;

    .line 16
    invoke-interface {v0}, Landroidx/media3/extractor/i;->c()Landroidx/media3/extractor/g;

    .line 19
    move-result-object v0

    .line 20
    return-object v0

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    return-object v0
.end method

.method public d(Landroidx/media3/exoplayer/source/chunk/g$b;JJ)V
    .locals 5
    .param p1    # Landroidx/media3/exoplayer/source/chunk/g$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/d;->g:Landroidx/media3/exoplayer/source/chunk/g$b;

    .line 3
    iput-wide p4, p0, Landroidx/media3/exoplayer/source/chunk/d;->h:J

    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/d;->f:Z

    .line 7
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    const-wide/16 v3, 0x0

    .line 14
    if-nez v0, :cond_1

    .line 16
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/d;->a:Landroidx/media3/extractor/s;

    .line 18
    invoke-interface {p1, p0}, Landroidx/media3/extractor/s;->f(Landroidx/media3/extractor/u;)V

    .line 21
    cmp-long p1, p2, v1

    .line 23
    if-eqz p1, :cond_0

    .line 25
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/d;->a:Landroidx/media3/extractor/s;

    .line 27
    invoke-interface {p1, v3, v4, p2, p3}, Landroidx/media3/extractor/s;->a(JJ)V

    .line 30
    :cond_0
    const/4 p1, 0x1

    .line 31
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/chunk/d;->f:Z

    .line 33
    return-void

    .line 34
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/d;->a:Landroidx/media3/extractor/s;

    .line 36
    cmp-long v1, p2, v1

    .line 38
    if-nez v1, :cond_2

    .line 40
    move-wide p2, v3

    .line 41
    :cond_2
    invoke-interface {v0, v3, v4, p2, p3}, Landroidx/media3/extractor/s;->a(JJ)V

    .line 44
    const/4 p2, 0x0

    .line 45
    :goto_0
    iget-object p3, p0, Landroidx/media3/exoplayer/source/chunk/d;->d:Landroid/util/SparseArray;

    .line 47
    invoke-virtual {p3}, Landroid/util/SparseArray;->size()I

    .line 50
    move-result p3

    .line 51
    if-ge p2, p3, :cond_3

    .line 53
    iget-object p3, p0, Landroidx/media3/exoplayer/source/chunk/d;->d:Landroid/util/SparseArray;

    .line 55
    invoke-virtual {p3, p2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 58
    move-result-object p3

    .line 59
    check-cast p3, Landroidx/media3/exoplayer/source/chunk/d$b;

    .line 61
    invoke-virtual {p3, p1, p4, p5}, Landroidx/media3/exoplayer/source/chunk/d$b;->h(Landroidx/media3/exoplayer/source/chunk/g$b;J)V

    .line 64
    add-int/lit8 p2, p2, 0x1

    .line 66
    goto :goto_0

    .line 67
    :cond_3
    return-void
.end method

.method public e()[Landroidx/media3/common/m0;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/d;->j:[Landroidx/media3/common/m0;

    .line 3
    return-object v0
.end method

.method public o()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/d;->d:Landroid/util/SparseArray;

    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 6
    move-result v0

    .line 7
    new-array v0, v0, [Landroidx/media3/common/m0;

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/source/chunk/d;->d:Landroid/util/SparseArray;

    .line 12
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 15
    move-result v2

    .line 16
    if-ge v1, v2, :cond_0

    .line 18
    iget-object v2, p0, Landroidx/media3/exoplayer/source/chunk/d;->d:Landroid/util/SparseArray;

    .line 20
    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Landroidx/media3/exoplayer/source/chunk/d$b;

    .line 26
    iget-object v2, v2, Landroidx/media3/exoplayer/source/chunk/d$b;->i:Landroidx/media3/common/m0;

    .line 28
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    aput-object v2, v0, v1

    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iput-object v0, p0, Landroidx/media3/exoplayer/source/chunk/d;->j:[Landroidx/media3/common/m0;

    .line 38
    return-void
.end method

.method public release()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/d;->a:Landroidx/media3/extractor/s;

    .line 3
    invoke-interface {v0}, Landroidx/media3/extractor/s;->release()V

    .line 6
    return-void
.end method

.method public t(Landroidx/media3/extractor/s0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/d;->i:Landroidx/media3/extractor/s0;

    .line 3
    return-void
.end method
