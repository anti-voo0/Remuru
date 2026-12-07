.class public final Landroidx/media3/extractor/n0;
.super Ljava/lang/Object;
.source "IndexSeekMap.java"

# interfaces
.implements Landroidx/media3/extractor/s0;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Landroidx/media3/common/util/d0;

.field private final b:Landroidx/media3/common/util/d0;

.field private c:J


# direct methods
.method public constructor <init>([J[JJ)V
    .locals 6

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    array-length v0, p1

    .line 5
    array-length v1, p2

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    move v0, v3

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v0, v2

    .line 13
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 16
    array-length v0, p2

    .line 17
    if-lez v0, :cond_1

    .line 19
    aget-wide v1, p2, v2

    .line 21
    const-wide/16 v4, 0x0

    .line 23
    cmp-long v1, v1, v4

    .line 25
    if-lez v1, :cond_1

    .line 27
    new-instance v1, Landroidx/media3/common/util/d0;

    .line 29
    add-int/2addr v0, v3

    .line 30
    invoke-direct {v1, v0}, Landroidx/media3/common/util/d0;-><init>(I)V

    .line 33
    iput-object v1, p0, Landroidx/media3/extractor/n0;->a:Landroidx/media3/common/util/d0;

    .line 35
    new-instance v2, Landroidx/media3/common/util/d0;

    .line 37
    invoke-direct {v2, v0}, Landroidx/media3/common/util/d0;-><init>(I)V

    .line 40
    iput-object v2, p0, Landroidx/media3/extractor/n0;->b:Landroidx/media3/common/util/d0;

    .line 42
    invoke-virtual {v1, v4, v5}, Landroidx/media3/common/util/d0;->a(J)V

    .line 45
    invoke-virtual {v2, v4, v5}, Landroidx/media3/common/util/d0;->a(J)V

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    new-instance v1, Landroidx/media3/common/util/d0;

    .line 51
    invoke-direct {v1, v0}, Landroidx/media3/common/util/d0;-><init>(I)V

    .line 54
    iput-object v1, p0, Landroidx/media3/extractor/n0;->a:Landroidx/media3/common/util/d0;

    .line 56
    new-instance v1, Landroidx/media3/common/util/d0;

    .line 58
    invoke-direct {v1, v0}, Landroidx/media3/common/util/d0;-><init>(I)V

    .line 61
    iput-object v1, p0, Landroidx/media3/extractor/n0;->b:Landroidx/media3/common/util/d0;

    .line 63
    :goto_1
    iget-object v0, p0, Landroidx/media3/extractor/n0;->a:Landroidx/media3/common/util/d0;

    .line 65
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/d0;->b([J)V

    .line 68
    iget-object p1, p0, Landroidx/media3/extractor/n0;->b:Landroidx/media3/common/util/d0;

    .line 70
    invoke-virtual {p1, p2}, Landroidx/media3/common/util/d0;->b([J)V

    .line 73
    iput-wide p3, p0, Landroidx/media3/extractor/n0;->c:J

    .line 75
    return-void
.end method


# virtual methods
.method public a(J)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/n0;->b:Landroidx/media3/common/util/d0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/d0;->d()I

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    return-wide p1

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/n0;->a:Landroidx/media3/common/util/d0;

    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-static {v0, p1, p2, v1, v1}, Landroidx/media3/common/util/r1;->k(Landroidx/media3/common/util/d0;JZZ)I

    .line 21
    move-result p1

    .line 22
    iget-object p2, p0, Landroidx/media3/extractor/n0;->b:Landroidx/media3/common/util/d0;

    .line 24
    invoke-virtual {p2, p1}, Landroidx/media3/common/util/d0;->c(I)J

    .line 27
    move-result-wide p1

    .line 28
    return-wide p1
.end method

.method public b(J)Landroidx/media3/extractor/s0$a;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/n0;->b:Landroidx/media3/common/util/d0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/d0;->d()I

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    new-instance p1, Landroidx/media3/extractor/s0$a;

    .line 11
    sget-object p2, Landroidx/media3/extractor/t0;->c:Landroidx/media3/extractor/t0;

    .line 13
    invoke-direct {p1, p2, p2}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 16
    return-object p1

    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/n0;->b:Landroidx/media3/common/util/d0;

    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-static {v0, p1, p2, v1, v1}, Landroidx/media3/common/util/r1;->k(Landroidx/media3/common/util/d0;JZZ)I

    .line 23
    move-result v0

    .line 24
    new-instance v2, Landroidx/media3/extractor/t0;

    .line 26
    iget-object v3, p0, Landroidx/media3/extractor/n0;->b:Landroidx/media3/common/util/d0;

    .line 28
    invoke-virtual {v3, v0}, Landroidx/media3/common/util/d0;->c(I)J

    .line 31
    move-result-wide v3

    .line 32
    iget-object v5, p0, Landroidx/media3/extractor/n0;->a:Landroidx/media3/common/util/d0;

    .line 34
    invoke-virtual {v5, v0}, Landroidx/media3/common/util/d0;->c(I)J

    .line 37
    move-result-wide v5

    .line 38
    invoke-direct {v2, v3, v4, v5, v6}, Landroidx/media3/extractor/t0;-><init>(JJ)V

    .line 41
    cmp-long p1, v3, p1

    .line 43
    if-eqz p1, :cond_2

    .line 45
    iget-object p1, p0, Landroidx/media3/extractor/n0;->b:Landroidx/media3/common/util/d0;

    .line 47
    invoke-virtual {p1}, Landroidx/media3/common/util/d0;->d()I

    .line 50
    move-result p1

    .line 51
    sub-int/2addr p1, v1

    .line 52
    if-ne v0, p1, :cond_1

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    new-instance p1, Landroidx/media3/extractor/t0;

    .line 57
    iget-object p2, p0, Landroidx/media3/extractor/n0;->b:Landroidx/media3/common/util/d0;

    .line 59
    add-int/2addr v0, v1

    .line 60
    invoke-virtual {p2, v0}, Landroidx/media3/common/util/d0;->c(I)J

    .line 63
    move-result-wide v3

    .line 64
    iget-object p2, p0, Landroidx/media3/extractor/n0;->a:Landroidx/media3/common/util/d0;

    .line 66
    invoke-virtual {p2, v0}, Landroidx/media3/common/util/d0;->c(I)J

    .line 69
    move-result-wide v0

    .line 70
    invoke-direct {p1, v3, v4, v0, v1}, Landroidx/media3/extractor/t0;-><init>(JJ)V

    .line 73
    new-instance p2, Landroidx/media3/extractor/s0$a;

    .line 75
    invoke-direct {p2, v2, p1}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 78
    return-object p2

    .line 79
    :cond_2
    :goto_0
    new-instance p1, Landroidx/media3/extractor/s0$a;

    .line 81
    invoke-direct {p1, v2, v2}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 84
    return-object p1
.end method

.method public c(JJ)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/n0;->b:Landroidx/media3/common/util/d0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/d0;->d()I

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const-wide/16 v0, 0x0

    .line 11
    cmp-long v2, p1, v0

    .line 13
    if-lez v2, :cond_0

    .line 15
    iget-object v2, p0, Landroidx/media3/extractor/n0;->a:Landroidx/media3/common/util/d0;

    .line 17
    invoke-virtual {v2, v0, v1}, Landroidx/media3/common/util/d0;->a(J)V

    .line 20
    iget-object v2, p0, Landroidx/media3/extractor/n0;->b:Landroidx/media3/common/util/d0;

    .line 22
    invoke-virtual {v2, v0, v1}, Landroidx/media3/common/util/d0;->a(J)V

    .line 25
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/n0;->a:Landroidx/media3/common/util/d0;

    .line 27
    invoke-virtual {v0, p3, p4}, Landroidx/media3/common/util/d0;->a(J)V

    .line 30
    iget-object p3, p0, Landroidx/media3/extractor/n0;->b:Landroidx/media3/common/util/d0;

    .line 32
    invoke-virtual {p3, p1, p2}, Landroidx/media3/common/util/d0;->a(J)V

    .line 35
    return-void
.end method

.method public d()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/n0;->b:Landroidx/media3/common/util/d0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/d0;->d()I

    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public k()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/n0;->c:J

    .line 3
    return-wide v0
.end method

.method public l(JJ)Z
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/n0;->b:Landroidx/media3/common/util/d0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/d0;->d()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/n0;->b:Landroidx/media3/common/util/d0;

    .line 13
    invoke-virtual {v0}, Landroidx/media3/common/util/d0;->d()I

    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x1

    .line 18
    sub-int/2addr v2, v3

    .line 19
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/d0;->c(I)J

    .line 22
    move-result-wide v4

    .line 23
    sub-long/2addr p1, v4

    .line 24
    cmp-long p1, p1, p3

    .line 26
    if-gez p1, :cond_1

    .line 28
    return v3

    .line 29
    :cond_1
    return v1
.end method

.method public m(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/extractor/n0;->c:J

    .line 3
    return-void
.end method
