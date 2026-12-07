.class public final Landroidx/media3/extractor/ts/g0;
.super Ljava/lang/Object;
.source "SeiReader.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/common/m0;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Ljava/lang/String;

.field private final c:[Landroidx/media3/extractor/a1;

.field private final d:Landroidx/media3/container/m;


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/m0;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/ts/g0;->a:Ljava/util/List;

    .line 6
    iput-object p2, p0, Landroidx/media3/extractor/ts/g0;->b:Ljava/lang/String;

    .line 8
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    move-result p1

    .line 12
    new-array p1, p1, [Landroidx/media3/extractor/a1;

    .line 14
    iput-object p1, p0, Landroidx/media3/extractor/ts/g0;->c:[Landroidx/media3/extractor/a1;

    .line 16
    new-instance p1, Landroidx/media3/container/m;

    .line 18
    new-instance p2, Landroidx/media3/extractor/ts/f0;

    .line 20
    invoke-direct {p2, p0}, Landroidx/media3/extractor/ts/f0;-><init>(Landroidx/media3/extractor/ts/g0;)V

    .line 23
    invoke-direct {p1, p2}, Landroidx/media3/container/m;-><init>(Landroidx/media3/container/m$b;)V

    .line 26
    iput-object p1, p0, Landroidx/media3/extractor/ts/g0;->d:Landroidx/media3/container/m;

    .line 28
    return-void
.end method

.method public static synthetic a(Landroidx/media3/extractor/ts/g0;JLandroidx/media3/common/util/s0;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/extractor/ts/g0;->c:[Landroidx/media3/extractor/a1;

    .line 3
    invoke-static {p1, p2, p3, p0}, Landroidx/media3/extractor/f;->a(JLandroidx/media3/common/util/s0;[Landroidx/media3/extractor/a1;)V

    .line 6
    return-void
.end method


# virtual methods
.method public b()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/g0;->d:Landroidx/media3/container/m;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/container/m;->d()V

    .line 6
    return-void
.end method

.method public c(JLandroidx/media3/common/util/s0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/g0;->d:Landroidx/media3/container/m;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/container/m;->a(JLandroidx/media3/common/util/s0;)V

    .line 6
    return-void
.end method

.method public d(Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Landroidx/media3/extractor/ts/g0;->c:[Landroidx/media3/extractor/a1;

    .line 5
    array-length v2, v2

    .line 6
    if-ge v1, v2, :cond_3

    .line 8
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->a()V

    .line 11
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->c()I

    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x3

    .line 16
    invoke-interface {p1, v2, v3}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 19
    move-result-object v2

    .line 20
    iget-object v3, p0, Landroidx/media3/extractor/ts/g0;->a:Ljava/util/List;

    .line 22
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Landroidx/media3/common/m0;

    .line 28
    iget-object v4, v3, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 30
    const-string v5, "application/cea-608"

    .line 32
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    move-result v5

    .line 36
    if-nez v5, :cond_1

    .line 38
    const-string v5, "application/cea-708"

    .line 40
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    move-result v5

    .line 44
    if-eqz v5, :cond_0

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    move v5, v0

    .line 48
    goto :goto_2

    .line 49
    :cond_1
    :goto_1
    const/4 v5, 0x1

    .line 50
    :goto_2
    const-string v6, "Invalid closed caption MIME type provided: %s"

    .line 52
    invoke-static {v5, v6, v4}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 55
    iget-object v5, v3, Landroidx/media3/common/m0;->a:Ljava/lang/String;

    .line 57
    if-eqz v5, :cond_2

    .line 59
    goto :goto_3

    .line 60
    :cond_2
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->b()Ljava/lang/String;

    .line 63
    move-result-object v5

    .line 64
    :goto_3
    new-instance v6, Landroidx/media3/common/m0$b;

    .line 66
    invoke-direct {v6}, Landroidx/media3/common/m0$b;-><init>()V

    .line 69
    invoke-virtual {v6, v5}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 72
    iget-object v5, p0, Landroidx/media3/extractor/ts/g0;->b:Ljava/lang/String;

    .line 74
    invoke-virtual {v6, v5}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 77
    invoke-virtual {v6, v4}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 80
    iget v4, v3, Landroidx/media3/common/m0;->e:I

    .line 82
    invoke-virtual {v6, v4}, Landroidx/media3/common/m0$b;->C0(I)Landroidx/media3/common/m0$b;

    .line 85
    iget-object v4, v3, Landroidx/media3/common/m0;->d:Ljava/lang/String;

    .line 87
    invoke-virtual {v6, v4}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 90
    iget v4, v3, Landroidx/media3/common/m0;->M:I

    .line 92
    invoke-virtual {v6, v4}, Landroidx/media3/common/m0$b;->R(I)Landroidx/media3/common/m0$b;

    .line 95
    iget-object v3, v3, Landroidx/media3/common/m0;->s:Ljava/util/List;

    .line 97
    invoke-virtual {v6, v3}, Landroidx/media3/common/m0$b;->l0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 100
    invoke-virtual {v6}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 103
    move-result-object v3

    .line 104
    invoke-interface {v2, v3}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 107
    iget-object v3, p0, Landroidx/media3/extractor/ts/g0;->c:[Landroidx/media3/extractor/a1;

    .line 109
    aput-object v2, v3, v1

    .line 111
    add-int/lit8 v1, v1, 0x1

    .line 113
    goto :goto_0

    .line 114
    :cond_3
    return-void
.end method

.method public e()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/g0;->d:Landroidx/media3/container/m;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/container/m;->d()V

    .line 6
    return-void
.end method

.method public f(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/g0;->d:Landroidx/media3/container/m;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/container/m;->g(I)V

    .line 6
    return-void
.end method
