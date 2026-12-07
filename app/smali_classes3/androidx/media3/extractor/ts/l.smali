.class public final Landroidx/media3/extractor/ts/l;
.super Ljava/lang/Object;
.source "DvbSubtitleReader.java"

# interfaces
.implements Landroidx/media3/extractor/ts/m;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/extractor/ts/m0$a;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Ljava/lang/String;

.field private final c:[Landroidx/media3/extractor/a1;

.field private d:Z

.field private e:I

.field private f:I

.field private g:J


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/extractor/ts/m0$a;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/ts/l;->a:Ljava/util/List;

    .line 6
    iput-object p2, p0, Landroidx/media3/extractor/ts/l;->b:Ljava/lang/String;

    .line 8
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    move-result p1

    .line 12
    new-array p1, p1, [Landroidx/media3/extractor/a1;

    .line 14
    iput-object p1, p0, Landroidx/media3/extractor/ts/l;->c:[Landroidx/media3/extractor/a1;

    .line 16
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 21
    iput-wide p1, p0, Landroidx/media3/extractor/ts/l;->g:J

    .line 23
    return-void
.end method

.method private f(Landroidx/media3/common/util/s0;I)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 12
    move-result p1

    .line 13
    if-eq p1, p2, :cond_1

    .line 15
    iput-boolean v1, p0, Landroidx/media3/extractor/ts/l;->d:Z

    .line 17
    :cond_1
    iget p1, p0, Landroidx/media3/extractor/ts/l;->e:I

    .line 19
    add-int/lit8 p1, p1, -0x1

    .line 21
    iput p1, p0, Landroidx/media3/extractor/ts/l;->e:I

    .line 23
    iget-boolean p1, p0, Landroidx/media3/extractor/ts/l;->d:Z

    .line 25
    return p1
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/s0;)V
    .locals 6

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/l;->d:Z

    .line 3
    if-eqz v0, :cond_3

    .line 5
    iget v0, p0, Landroidx/media3/extractor/ts/l;->e:I

    .line 7
    const/4 v1, 0x2

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    const/16 v0, 0x20

    .line 12
    invoke-direct {p0, p1, v0}, Landroidx/media3/extractor/ts/l;->f(Landroidx/media3/common/util/s0;I)Z

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    iget v0, p0, Landroidx/media3/extractor/ts/l;->e:I

    .line 21
    const/4 v1, 0x0

    .line 22
    const/4 v2, 0x1

    .line 23
    if-ne v0, v2, :cond_1

    .line 25
    invoke-direct {p0, p1, v1}, Landroidx/media3/extractor/ts/l;->f(Landroidx/media3/common/util/s0;I)Z

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->g()I

    .line 35
    move-result v0

    .line 36
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 39
    move-result v2

    .line 40
    iget-object v3, p0, Landroidx/media3/extractor/ts/l;->c:[Landroidx/media3/extractor/a1;

    .line 42
    array-length v4, v3

    .line 43
    :goto_0
    if-ge v1, v4, :cond_2

    .line 45
    aget-object v5, v3, v1

    .line 47
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 50
    invoke-interface {v5, p1, v2}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 53
    add-int/lit8 v1, v1, 0x1

    .line 55
    goto :goto_0

    .line 56
    :cond_2
    iget p1, p0, Landroidx/media3/extractor/ts/l;->f:I

    .line 58
    add-int/2addr p1, v2

    .line 59
    iput p1, p0, Landroidx/media3/extractor/ts/l;->f:I

    .line 61
    :cond_3
    :goto_1
    return-void
.end method

.method public b()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/l;->d:Z

    .line 4
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    iput-wide v0, p0, Landroidx/media3/extractor/ts/l;->g:J

    .line 11
    return-void
.end method

.method public c(Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/media3/extractor/ts/l;->c:[Landroidx/media3/extractor/a1;

    .line 4
    array-length v1, v1

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    iget-object v1, p0, Landroidx/media3/extractor/ts/l;->a:Ljava/util/List;

    .line 9
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Landroidx/media3/extractor/ts/m0$a;

    .line 15
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->a()V

    .line 18
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->c()I

    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x3

    .line 23
    invoke-interface {p1, v2, v3}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 26
    move-result-object v2

    .line 27
    new-instance v3, Landroidx/media3/common/m0$b;

    .line 29
    invoke-direct {v3}, Landroidx/media3/common/m0$b;-><init>()V

    .line 32
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->b()Ljava/lang/String;

    .line 35
    move-result-object v4

    .line 36
    invoke-virtual {v3, v4}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 39
    iget-object v4, p0, Landroidx/media3/extractor/ts/l;->b:Ljava/lang/String;

    .line 41
    invoke-virtual {v3, v4}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 44
    const-string v4, "application/dvbsubs"

    .line 46
    invoke-virtual {v3, v4}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 49
    iget-object v4, v1, Landroidx/media3/extractor/ts/m0$a;->c:[B

    .line 51
    invoke-static {v4}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 54
    move-result-object v4

    .line 55
    invoke-virtual {v3, v4}, Landroidx/media3/common/m0$b;->l0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 58
    iget-object v1, v1, Landroidx/media3/extractor/ts/m0$a;->a:Ljava/lang/String;

    .line 60
    invoke-virtual {v3, v1}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 63
    invoke-virtual {v3}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 66
    move-result-object v1

    .line 67
    invoke-interface {v2, v1}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 70
    iget-object v1, p0, Landroidx/media3/extractor/ts/l;->c:[Landroidx/media3/extractor/a1;

    .line 72
    aput-object v2, v1, v0

    .line 74
    add-int/lit8 v0, v0, 0x1

    .line 76
    goto :goto_0

    .line 77
    :cond_0
    return-void
.end method

.method public d(JI)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x4

    .line 3
    if-nez p3, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 p3, 0x1

    .line 7
    iput-boolean p3, p0, Landroidx/media3/extractor/ts/l;->d:Z

    .line 9
    iput-wide p1, p0, Landroidx/media3/extractor/ts/l;->g:J

    .line 11
    const/4 p1, 0x0

    .line 12
    iput p1, p0, Landroidx/media3/extractor/ts/l;->f:I

    .line 14
    const/4 p1, 0x2

    .line 15
    iput p1, p0, Landroidx/media3/extractor/ts/l;->e:I

    .line 17
    return-void
.end method

.method public e(Z)V
    .locals 10

    .prologue
    .line 1
    iget-boolean p1, p0, Landroidx/media3/extractor/ts/l;->d:Z

    .line 3
    if-eqz p1, :cond_2

    .line 5
    iget-wide v0, p0, Landroidx/media3/extractor/ts/l;->g:J

    .line 7
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    cmp-long p1, v0, v2

    .line 14
    const/4 v0, 0x0

    .line 15
    if-eqz p1, :cond_0

    .line 17
    const/4 p1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move p1, v0

    .line 20
    :goto_0
    invoke-static {p1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 23
    iget-object p1, p0, Landroidx/media3/extractor/ts/l;->c:[Landroidx/media3/extractor/a1;

    .line 25
    array-length v1, p1

    .line 26
    move v2, v0

    .line 27
    :goto_1
    if-ge v2, v1, :cond_1

    .line 29
    aget-object v3, p1, v2

    .line 31
    iget-wide v4, p0, Landroidx/media3/extractor/ts/l;->g:J

    .line 33
    iget v7, p0, Landroidx/media3/extractor/ts/l;->f:I

    .line 35
    const/4 v8, 0x0

    .line 36
    const/4 v9, 0x0

    .line 37
    const/4 v6, 0x1

    .line 38
    invoke-interface/range {v3 .. v9}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 41
    add-int/lit8 v2, v2, 0x1

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/l;->d:Z

    .line 46
    :cond_2
    return-void
.end method
