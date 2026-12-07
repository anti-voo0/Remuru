.class final Landroidx/media3/extractor/ts/p0;
.super Ljava/lang/Object;
.source "UserDataReader.java"


# static fields
.field private static final e:I = 0x1b2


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
    iput-object p1, p0, Landroidx/media3/extractor/ts/p0;->a:Ljava/util/List;

    .line 6
    iput-object p2, p0, Landroidx/media3/extractor/ts/p0;->b:Ljava/lang/String;

    .line 8
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    move-result p1

    .line 12
    new-array p1, p1, [Landroidx/media3/extractor/a1;

    .line 14
    iput-object p1, p0, Landroidx/media3/extractor/ts/p0;->c:[Landroidx/media3/extractor/a1;

    .line 16
    new-instance p1, Landroidx/media3/container/m;

    .line 18
    new-instance p2, Landroidx/media3/extractor/ts/o0;

    .line 20
    invoke-direct {p2, p0}, Landroidx/media3/extractor/ts/o0;-><init>(Landroidx/media3/extractor/ts/p0;)V

    .line 23
    invoke-direct {p1, p2}, Landroidx/media3/container/m;-><init>(Landroidx/media3/container/m$b;)V

    .line 26
    iput-object p1, p0, Landroidx/media3/extractor/ts/p0;->d:Landroidx/media3/container/m;

    .line 28
    const/4 p2, 0x3

    .line 29
    invoke-virtual {p1, p2}, Landroidx/media3/container/m;->g(I)V

    .line 32
    return-void
.end method

.method public static synthetic a(Landroidx/media3/extractor/ts/p0;JLandroidx/media3/common/util/s0;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/extractor/ts/p0;->c:[Landroidx/media3/extractor/a1;

    .line 3
    invoke-static {p1, p2, p3, p0}, Landroidx/media3/extractor/f;->b(JLandroidx/media3/common/util/s0;[Landroidx/media3/extractor/a1;)V

    .line 6
    return-void
.end method


# virtual methods
.method public b(JLandroidx/media3/common/util/s0;)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x9

    .line 7
    if-ge v0, v1, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p3}, Landroidx/media3/common/util/s0;->B()I

    .line 13
    move-result v0

    .line 14
    invoke-virtual {p3}, Landroidx/media3/common/util/s0;->B()I

    .line 17
    move-result v1

    .line 18
    invoke-virtual {p3}, Landroidx/media3/common/util/s0;->U()I

    .line 21
    move-result v2

    .line 22
    const/16 v3, 0x1b2

    .line 24
    if-ne v0, v3, :cond_1

    .line 26
    const v0, 0x47413934

    .line 29
    if-ne v1, v0, :cond_1

    .line 31
    const/4 v0, 0x3

    .line 32
    if-ne v2, v0, :cond_1

    .line 34
    iget-object v0, p0, Landroidx/media3/extractor/ts/p0;->d:Landroidx/media3/container/m;

    .line 36
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/container/m;->a(JLandroidx/media3/common/util/s0;)V

    .line 39
    :cond_1
    :goto_0
    return-void
.end method

.method public c(Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Landroidx/media3/extractor/ts/p0;->c:[Landroidx/media3/extractor/a1;

    .line 5
    array-length v2, v2

    .line 6
    if-ge v1, v2, :cond_2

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
    iget-object v3, p0, Landroidx/media3/extractor/ts/p0;->a:Ljava/util/List;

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
    new-instance v5, Landroidx/media3/common/m0$b;

    .line 57
    invoke-direct {v5}, Landroidx/media3/common/m0$b;-><init>()V

    .line 60
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->b()Ljava/lang/String;

    .line 63
    move-result-object v6

    .line 64
    invoke-virtual {v5, v6}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 67
    iget-object v6, p0, Landroidx/media3/extractor/ts/p0;->b:Ljava/lang/String;

    .line 69
    invoke-virtual {v5, v6}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 72
    invoke-virtual {v5, v4}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 75
    iget v4, v3, Landroidx/media3/common/m0;->e:I

    .line 77
    invoke-virtual {v5, v4}, Landroidx/media3/common/m0$b;->C0(I)Landroidx/media3/common/m0$b;

    .line 80
    iget-object v4, v3, Landroidx/media3/common/m0;->d:Ljava/lang/String;

    .line 82
    invoke-virtual {v5, v4}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 85
    iget v4, v3, Landroidx/media3/common/m0;->M:I

    .line 87
    invoke-virtual {v5, v4}, Landroidx/media3/common/m0$b;->R(I)Landroidx/media3/common/m0$b;

    .line 90
    iget-object v3, v3, Landroidx/media3/common/m0;->s:Ljava/util/List;

    .line 92
    invoke-virtual {v5, v3}, Landroidx/media3/common/m0$b;->l0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 95
    invoke-virtual {v5}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 98
    move-result-object v3

    .line 99
    invoke-interface {v2, v3}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 102
    iget-object v3, p0, Landroidx/media3/extractor/ts/p0;->c:[Landroidx/media3/extractor/a1;

    .line 104
    aput-object v2, v3, v1

    .line 106
    add-int/lit8 v1, v1, 0x1

    .line 108
    goto :goto_0

    .line 109
    :cond_2
    return-void
.end method
