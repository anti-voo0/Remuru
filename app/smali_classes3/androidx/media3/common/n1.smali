.class public final Landroidx/media3/common/n1;
.super Ljava/lang/Object;
.source "PlayerTransferState.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/n1$b;
    }
.end annotation


# instance fields
.field private final a:Z

.field private final b:I

.field private final c:Z

.field private final d:I

.field private final e:J

.field private final f:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/z0;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Landroidx/media3/common/l1;

.field private final h:Landroidx/media3/common/t4;


# direct methods
.method private constructor <init>(Landroidx/media3/common/n1$b;)V
    .locals 2

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Landroidx/media3/common/n1$b;->h(Landroidx/media3/common/n1$b;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/common/n1;->a:Z

    .line 4
    invoke-static {p1}, Landroidx/media3/common/n1$b;->a(Landroidx/media3/common/n1$b;)I

    move-result v0

    iput v0, p0, Landroidx/media3/common/n1;->b:I

    .line 5
    invoke-static {p1}, Landroidx/media3/common/n1$b;->b(Landroidx/media3/common/n1$b;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/common/n1;->c:Z

    .line 6
    invoke-static {p1}, Landroidx/media3/common/n1$b;->c(Landroidx/media3/common/n1$b;)I

    move-result v0

    iput v0, p0, Landroidx/media3/common/n1;->d:I

    .line 7
    invoke-static {p1}, Landroidx/media3/common/n1$b;->d(Landroidx/media3/common/n1$b;)J

    move-result-wide v0

    iput-wide v0, p0, Landroidx/media3/common/n1;->e:J

    .line 8
    invoke-static {p1}, Landroidx/media3/common/n1$b;->e(Landroidx/media3/common/n1$b;)Lcom/google/common/collect/k6;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/common/n1;->f:Lcom/google/common/collect/k6;

    .line 9
    invoke-static {p1}, Landroidx/media3/common/n1$b;->f(Landroidx/media3/common/n1$b;)Landroidx/media3/common/l1;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/common/n1;->g:Landroidx/media3/common/l1;

    .line 10
    invoke-static {p1}, Landroidx/media3/common/n1$b;->g(Landroidx/media3/common/n1$b;)Landroidx/media3/common/t4;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/common/n1;->h:Landroidx/media3/common/t4;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/common/n1$b;Landroidx/media3/common/n1$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/n1;-><init>(Landroidx/media3/common/n1$b;)V

    return-void
.end method

.method static synthetic a(Landroidx/media3/common/n1;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/common/n1;->a:Z

    .line 3
    return p0
.end method

.method static synthetic b(Landroidx/media3/common/n1;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/n1;->b:I

    .line 3
    return p0
.end method

.method static synthetic c(Landroidx/media3/common/n1;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/common/n1;->c:Z

    .line 3
    return p0
.end method

.method static synthetic d(Landroidx/media3/common/n1;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/n1;->d:I

    .line 3
    return p0
.end method

.method static synthetic e(Landroidx/media3/common/n1;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/n1;->e:J

    .line 3
    return-wide v0
.end method

.method static synthetic f(Landroidx/media3/common/n1;)Lcom/google/common/collect/k6;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/n1;->f:Lcom/google/common/collect/k6;

    .line 3
    return-object p0
.end method

.method static synthetic g(Landroidx/media3/common/n1;)Landroidx/media3/common/l1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/n1;->g:Landroidx/media3/common/l1;

    .line 3
    return-object p0
.end method

.method static synthetic h(Landroidx/media3/common/n1;)Landroidx/media3/common/t4;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/n1;->h:Landroidx/media3/common/t4;

    .line 3
    return-object p0
.end method

.method public static j(Landroidx/media3/common/m1;)Landroidx/media3/common/n1$b;
    .locals 4

    .prologue
    .line 1
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    invoke-interface {p0}, Landroidx/media3/common/m1;->t1()I

    .line 13
    move-result v2

    .line 14
    if-ge v1, v2, :cond_0

    .line 16
    invoke-interface {p0, v1}, Landroidx/media3/common/m1;->s0(I)Landroidx/media3/common/z0;

    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v1, Landroidx/media3/common/n1$b;

    .line 28
    invoke-direct {v1}, Landroidx/media3/common/n1$b;-><init>()V

    .line 31
    invoke-interface {p0}, Landroidx/media3/common/m1;->p0()Z

    .line 34
    move-result v2

    .line 35
    invoke-virtual {v1, v2}, Landroidx/media3/common/n1$b;->m(Z)Landroidx/media3/common/n1$b;

    .line 38
    invoke-interface {p0}, Landroidx/media3/common/m1;->getRepeatMode()I

    .line 41
    move-result v2

    .line 42
    invoke-virtual {v1, v2}, Landroidx/media3/common/n1$b;->o(I)Landroidx/media3/common/n1$b;

    .line 45
    invoke-interface {p0}, Landroidx/media3/common/m1;->z2()Z

    .line 48
    move-result v2

    .line 49
    invoke-virtual {v1, v2}, Landroidx/media3/common/n1$b;->p(Z)Landroidx/media3/common/n1$b;

    .line 52
    invoke-interface {p0}, Landroidx/media3/common/m1;->s2()I

    .line 55
    move-result v2

    .line 56
    invoke-virtual {v1, v2}, Landroidx/media3/common/n1$b;->j(I)Landroidx/media3/common/n1$b;

    .line 59
    invoke-interface {p0}, Landroidx/media3/common/m1;->b1()J

    .line 62
    move-result-wide v2

    .line 63
    invoke-virtual {v1, v2, v3}, Landroidx/media3/common/n1$b;->k(J)Landroidx/media3/common/n1$b;

    .line 66
    invoke-virtual {v1, v0}, Landroidx/media3/common/n1$b;->l(Ljava/util/List;)Landroidx/media3/common/n1$b;

    .line 69
    invoke-interface {p0}, Landroidx/media3/common/m1;->d()Landroidx/media3/common/l1;

    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v1, v0}, Landroidx/media3/common/n1$b;->n(Landroidx/media3/common/l1;)Landroidx/media3/common/n1$b;

    .line 76
    invoke-interface {p0}, Landroidx/media3/common/m1;->k0()Landroidx/media3/common/t4;

    .line 79
    move-result-object p0

    .line 80
    invoke-virtual {v1, p0}, Landroidx/media3/common/n1$b;->q(Landroidx/media3/common/t4;)Landroidx/media3/common/n1$b;

    .line 83
    return-object v1
.end method

.method public static k(Landroidx/media3/common/m1;)Landroidx/media3/common/n1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/n1;->j(Landroidx/media3/common/m1;)Landroidx/media3/common/n1$b;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroidx/media3/common/n1$b;->i()Landroidx/media3/common/n1;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    move-result-object v1

    .line 8
    const-class v2, Landroidx/media3/common/n1;

    .line 10
    if-eq v2, v1, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    check-cast p1, Landroidx/media3/common/n1;

    .line 15
    iget-boolean v1, p0, Landroidx/media3/common/n1;->a:Z

    .line 17
    iget-boolean v2, p1, Landroidx/media3/common/n1;->a:Z

    .line 19
    if-ne v1, v2, :cond_1

    .line 21
    iget v1, p0, Landroidx/media3/common/n1;->b:I

    .line 23
    iget v2, p1, Landroidx/media3/common/n1;->b:I

    .line 25
    if-ne v1, v2, :cond_1

    .line 27
    iget-boolean v1, p0, Landroidx/media3/common/n1;->c:Z

    .line 29
    iget-boolean v2, p1, Landroidx/media3/common/n1;->c:Z

    .line 31
    if-ne v1, v2, :cond_1

    .line 33
    iget v1, p0, Landroidx/media3/common/n1;->d:I

    .line 35
    iget v2, p1, Landroidx/media3/common/n1;->d:I

    .line 37
    if-ne v1, v2, :cond_1

    .line 39
    iget-wide v1, p0, Landroidx/media3/common/n1;->e:J

    .line 41
    iget-wide v3, p1, Landroidx/media3/common/n1;->e:J

    .line 43
    cmp-long v1, v1, v3

    .line 45
    if-nez v1, :cond_1

    .line 47
    iget-object v1, p0, Landroidx/media3/common/n1;->f:Lcom/google/common/collect/k6;

    .line 49
    iget-object v2, p1, Landroidx/media3/common/n1;->f:Lcom/google/common/collect/k6;

    .line 51
    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_1

    .line 57
    iget-object v1, p0, Landroidx/media3/common/n1;->g:Landroidx/media3/common/l1;

    .line 59
    iget-object v2, p1, Landroidx/media3/common/n1;->g:Landroidx/media3/common/l1;

    .line 61
    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_1

    .line 67
    iget-object v1, p0, Landroidx/media3/common/n1;->h:Landroidx/media3/common/t4;

    .line 69
    iget-object p1, p1, Landroidx/media3/common/n1;->h:Landroidx/media3/common/t4;

    .line 71
    invoke-static {v1, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_1

    .line 77
    const/4 p1, 0x1

    .line 78
    return p1

    .line 79
    :cond_1
    :goto_0
    return v0
.end method

.method public hashCode()I
    .locals 9

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/n1;->a:Z

    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object v1

    .line 7
    iget v0, p0, Landroidx/media3/common/n1;->b:I

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object v2

    .line 13
    iget-boolean v0, p0, Landroidx/media3/common/n1;->c:Z

    .line 15
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    move-result-object v3

    .line 19
    iget v0, p0, Landroidx/media3/common/n1;->d:I

    .line 21
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    move-result-object v4

    .line 25
    iget-wide v5, p0, Landroidx/media3/common/n1;->e:J

    .line 27
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 30
    move-result-object v5

    .line 31
    iget-object v6, p0, Landroidx/media3/common/n1;->f:Lcom/google/common/collect/k6;

    .line 33
    iget-object v7, p0, Landroidx/media3/common/n1;->g:Landroidx/media3/common/l1;

    .line 35
    iget-object v8, p0, Landroidx/media3/common/n1;->h:Landroidx/media3/common/t4;

    .line 37
    filled-new-array/range {v1 .. v8}, [Ljava/lang/Object;

    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 44
    move-result v0

    .line 45
    return v0
.end method

.method public i()Landroidx/media3/common/n1$b;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/n1$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/media3/common/n1$b;-><init>(Landroidx/media3/common/n1;Landroidx/media3/common/n1$a;)V

    .line 7
    return-object v0
.end method

.method public l()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/n1;->d:I

    .line 3
    return v0
.end method

.method public m()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/n1;->e:J

    .line 3
    return-wide v0
.end method

.method public n()Lcom/google/common/collect/k6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/z0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n1;->f:Lcom/google/common/collect/k6;

    .line 3
    return-object v0
.end method

.method public o()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/n1;->a:Z

    .line 3
    return v0
.end method

.method public p()Landroidx/media3/common/l1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n1;->g:Landroidx/media3/common/l1;

    .line 3
    return-object v0
.end method

.method public q()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/n1;->b:I

    .line 3
    return v0
.end method

.method public r()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/n1;->c:Z

    .line 3
    return v0
.end method

.method public s()Landroidx/media3/common/t4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/n1;->h:Landroidx/media3/common/t4;

    .line 3
    return-object v0
.end method

.method public t(Landroidx/media3/common/m1;)V
    .locals 4

    .prologue
    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    invoke-interface {p1}, Landroidx/media3/common/m1;->X1()Landroidx/media3/common/m1$c;

    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1}, Landroidx/media3/common/m1$c;->c(I)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-boolean v0, p0, Landroidx/media3/common/n1;->a:Z

    .line 17
    invoke-interface {p1, v0}, Landroidx/media3/common/m1;->z1(Z)V

    .line 20
    :cond_0
    invoke-interface {p1}, Landroidx/media3/common/m1;->X1()Landroidx/media3/common/m1$c;

    .line 23
    move-result-object v0

    .line 24
    const/16 v1, 0xf

    .line 26
    invoke-virtual {v0, v1}, Landroidx/media3/common/m1$c;->c(I)Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 32
    iget v0, p0, Landroidx/media3/common/n1;->b:I

    .line 34
    invoke-interface {p1, v0}, Landroidx/media3/common/m1;->setRepeatMode(I)V

    .line 37
    :cond_1
    invoke-interface {p1}, Landroidx/media3/common/m1;->X1()Landroidx/media3/common/m1$c;

    .line 40
    move-result-object v0

    .line 41
    const/16 v1, 0xe

    .line 43
    invoke-virtual {v0, v1}, Landroidx/media3/common/m1$c;->c(I)Z

    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_2

    .line 49
    iget-boolean v0, p0, Landroidx/media3/common/n1;->c:Z

    .line 51
    invoke-interface {p1, v0}, Landroidx/media3/common/m1;->q0(Z)V

    .line 54
    :cond_2
    invoke-interface {p1}, Landroidx/media3/common/m1;->X1()Landroidx/media3/common/m1$c;

    .line 57
    move-result-object v0

    .line 58
    const/16 v1, 0x1f

    .line 60
    invoke-virtual {v0, v1}, Landroidx/media3/common/m1$c;->c(I)Z

    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_3

    .line 66
    iget-object v0, p0, Landroidx/media3/common/n1;->f:Lcom/google/common/collect/k6;

    .line 68
    iget v1, p0, Landroidx/media3/common/n1;->d:I

    .line 70
    iget-wide v2, p0, Landroidx/media3/common/n1;->e:J

    .line 72
    invoke-interface {p1, v0, v1, v2, v3}, Landroidx/media3/common/m1;->F0(Ljava/util/List;IJ)V

    .line 75
    :cond_3
    invoke-interface {p1}, Landroidx/media3/common/m1;->X1()Landroidx/media3/common/m1$c;

    .line 78
    move-result-object v0

    .line 79
    const/16 v1, 0xd

    .line 81
    invoke-virtual {v0, v1}, Landroidx/media3/common/m1$c;->c(I)Z

    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_4

    .line 87
    iget-object v0, p0, Landroidx/media3/common/n1;->g:Landroidx/media3/common/l1;

    .line 89
    invoke-interface {p1, v0}, Landroidx/media3/common/m1;->c(Landroidx/media3/common/l1;)V

    .line 92
    :cond_4
    invoke-interface {p1}, Landroidx/media3/common/m1;->X1()Landroidx/media3/common/m1$c;

    .line 95
    move-result-object v0

    .line 96
    const/16 v1, 0x1d

    .line 98
    invoke-virtual {v0, v1}, Landroidx/media3/common/m1$c;->c(I)Z

    .line 101
    move-result v0

    .line 102
    if-eqz v0, :cond_5

    .line 104
    iget-object v0, p0, Landroidx/media3/common/n1;->h:Landroidx/media3/common/t4;

    .line 106
    invoke-interface {p1, v0}, Landroidx/media3/common/m1;->O0(Landroidx/media3/common/t4;)V

    .line 109
    :cond_5
    return-void
.end method
