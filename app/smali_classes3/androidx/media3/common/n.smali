.class public abstract Landroidx/media3/common/n;
.super Ljava/lang/Object;
.source "BasePlayer.java"

# interfaces
.implements Landroidx/media3/common/m1;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field protected final f1:Landroidx/media3/common/o4$d;


# direct methods
.method protected constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/media3/common/o4$d;

    .line 6
    invoke-direct {v0}, Landroidx/media3/common/o4$d;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 11
    return-void
.end method

.method private G2()I
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->getRepeatMode()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    const/4 v0, 0x0

    .line 9
    :cond_0
    return v0
.end method

.method private H2(I)V
    .locals 6

    .prologue
    .line 1
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v1, -0x1

    .line 8
    move-object v0, p0

    .line 9
    move v4, p1

    .line 10
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/common/n;->J2(IJIZ)V

    .line 13
    return-void
.end method

.method private I2(I)V
    .locals 6

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->s2()I

    .line 4
    move-result v1

    .line 5
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    const/4 v5, 0x1

    .line 11
    move-object v0, p0

    .line 12
    move v4, p1

    .line 13
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/common/n;->J2(IJIZ)V

    .line 16
    return-void
.end method

.method private K2(JI)V
    .locals 6

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->s2()I

    .line 4
    move-result v1

    .line 5
    const/4 v5, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-wide v2, p1

    .line 8
    move v4, p3

    .line 9
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/common/n;->J2(IJIZ)V

    .line 12
    return-void
.end method

.method private L2(II)V
    .locals 6

    .prologue
    .line 1
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    const/4 v5, 0x0

    .line 7
    move-object v0, p0

    .line 8
    move v1, p1

    .line 9
    move v4, p2

    .line 10
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/common/n;->J2(IJIZ)V

    .line 13
    return-void
.end method

.method private M2(I)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/n;->G1()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    invoke-direct {p0, p1}, Landroidx/media3/common/n;->H2(I)V

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-interface {p0}, Landroidx/media3/common/m1;->s2()I

    .line 15
    move-result v1

    .line 16
    if-ne v0, v1, :cond_1

    .line 18
    invoke-direct {p0, p1}, Landroidx/media3/common/n;->I2(I)V

    .line 21
    return-void

    .line 22
    :cond_1
    invoke-direct {p0, v0, p1}, Landroidx/media3/common/n;->L2(II)V

    .line 25
    return-void
.end method

.method private N2(JI)V
    .locals 4

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->b1()J

    .line 4
    move-result-wide v0

    .line 5
    add-long/2addr v0, p1

    .line 6
    invoke-interface {p0}, Landroidx/media3/common/m1;->b()J

    .line 9
    move-result-wide p1

    .line 10
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 15
    cmp-long v2, p1, v2

    .line 17
    if-eqz v2, :cond_0

    .line 19
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->min(JJ)J

    .line 22
    move-result-wide v0

    .line 23
    :cond_0
    const-wide/16 p1, 0x0

    .line 25
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 28
    move-result-wide p1

    .line 29
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/common/n;->K2(JI)V

    .line 32
    return-void
.end method

.method private O2(I)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/n;->j1()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    invoke-direct {p0, p1}, Landroidx/media3/common/n;->H2(I)V

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-interface {p0}, Landroidx/media3/common/m1;->s2()I

    .line 15
    move-result v1

    .line 16
    if-ne v0, v1, :cond_1

    .line 18
    invoke-direct {p0, p1}, Landroidx/media3/common/n;->I2(I)V

    .line 21
    return-void

    .line 22
    :cond_1
    invoke-direct {p0, v0, p1}, Landroidx/media3/common/n;->L2(II)V

    .line 25
    return-void
.end method


# virtual methods
.method public final D2()V
    .locals 3

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->F2()J

    .line 4
    move-result-wide v0

    .line 5
    neg-long v0, v0

    .line 6
    const/16 v2, 0xb

    .line 8
    invoke-direct {p0, v0, v1, v2}, Landroidx/media3/common/n;->N2(JI)V

    .line 11
    return-void
.end method

.method public final E1(Landroidx/media3/common/z0;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Landroidx/media3/common/n;->y2(Ljava/util/List;)V

    .line 8
    return-void
.end method

.method public final G0(I)V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0xa

    .line 3
    invoke-direct {p0, p1, v0}, Landroidx/media3/common/n;->L2(II)V

    .line 6
    return-void
.end method

.method public final G1()I
    .locals 4

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    const/4 v0, -0x1

    .line 12
    return v0

    .line 13
    :cond_0
    invoke-interface {p0}, Landroidx/media3/common/m1;->s2()I

    .line 16
    move-result v1

    .line 17
    invoke-direct {p0}, Landroidx/media3/common/n;->G2()I

    .line 20
    move-result v2

    .line 21
    invoke-interface {p0}, Landroidx/media3/common/m1;->z2()Z

    .line 24
    move-result v3

    .line 25
    invoke-virtual {v0, v1, v2, v3}, Landroidx/media3/common/o4;->l(IIZ)I

    .line 28
    move-result v0

    .line 29
    return v0
.end method

.method public final J0()Z
    .locals 5

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 11
    invoke-interface {p0}, Landroidx/media3/common/m1;->s2()I

    .line 14
    move-result v1

    .line 15
    iget-object v2, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 17
    const-wide/16 v3, 0x0

    .line 19
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 22
    move-result-object v0

    .line 23
    iget-boolean v0, v0, Landroidx/media3/common/o4$d;->h:Z

    .line 25
    if-eqz v0, :cond_0

    .line 27
    const/4 v0, 0x1

    .line 28
    return v0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    return v0
.end method

.method protected abstract J2(IJIZ)V
    .annotation build Ly5/g;
    .end annotation
.end method

.method public final K1()Z
    .locals 5

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 11
    invoke-interface {p0}, Landroidx/media3/common/m1;->s2()I

    .line 14
    move-result v1

    .line 15
    iget-object v2, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 17
    const-wide/16 v3, 0x0

    .line 19
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 22
    move-result-object v0

    .line 23
    iget-boolean v0, v0, Landroidx/media3/common/o4$d;->i:Z

    .line 25
    if-eqz v0, :cond_0

    .line 27
    const/4 v0, 0x1

    .line 28
    return v0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    return v0
.end method

.method public final M()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final Q0(II)V
    .locals 1

    .prologue
    .line 1
    if-eq p1, p2, :cond_0

    .line 3
    add-int/lit8 v0, p1, 0x1

    .line 5
    invoke-interface {p0, p1, v0, p2}, Landroidx/media3/common/m1;->x2(III)V

    .line 8
    :cond_0
    return-void
.end method

.method public final Q1()V
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x9

    .line 11
    if-nez v0, :cond_3

    .line 13
    invoke-interface {p0}, Landroidx/media3/common/m1;->w()Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/n;->Y()Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 26
    invoke-direct {p0, v1}, Landroidx/media3/common/n;->M2(I)V

    .line 29
    return-void

    .line 30
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/common/n;->c1()Z

    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 36
    invoke-virtual {p0}, Landroidx/media3/common/n;->K1()Z

    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_2

    .line 42
    invoke-interface {p0}, Landroidx/media3/common/m1;->s2()I

    .line 45
    move-result v0

    .line 46
    invoke-direct {p0, v0, v1}, Landroidx/media3/common/n;->L2(II)V

    .line 49
    return-void

    .line 50
    :cond_2
    invoke-direct {p0, v1}, Landroidx/media3/common/n;->H2(I)V

    .line 53
    return-void

    .line 54
    :cond_3
    :goto_0
    invoke-direct {p0, v1}, Landroidx/media3/common/n;->H2(I)V

    .line 57
    return-void
.end method

.method public final S()Ljava/lang/Object;
    .locals 5
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    const/4 v0, 0x0

    .line 12
    return-object v0

    .line 13
    :cond_0
    invoke-interface {p0}, Landroidx/media3/common/m1;->s2()I

    .line 16
    move-result v1

    .line 17
    iget-object v2, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 19
    const-wide/16 v3, 0x0

    .line 21
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 24
    move-result-object v0

    .line 25
    iget-object v0, v0, Landroidx/media3/common/o4$d;->d:Ljava/lang/Object;

    .line 27
    return-object v0
.end method

.method public final U(Landroidx/media3/common/z0;)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-interface {p0, p1, v0}, Landroidx/media3/common/m1;->E(Ljava/util/List;Z)V

    .line 9
    return-void
.end method

.method public final V()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-direct {p0, v0}, Landroidx/media3/common/n;->M2(I)V

    .line 6
    return-void
.end method

.method public final V1(ILandroidx/media3/common/z0;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p2}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p0, p1, p2}, Landroidx/media3/common/m1;->j2(ILjava/util/List;)V

    .line 8
    return-void
.end method

.method public final W1(IJ)V
    .locals 6

    .prologue
    .line 1
    const/16 v4, 0xa

    .line 3
    const/4 v5, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move v1, p1

    .line 6
    move-wide v2, p2

    .line 7
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/common/n;->J2(IJIZ)V

    .line 10
    return-void
.end method

.method public final X0()V
    .locals 3

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->H0()J

    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0xc

    .line 7
    invoke-direct {p0, v0, v1, v2}, Landroidx/media3/common/n;->N2(JI)V

    .line 10
    return-void
.end method

.method public final Y()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/n;->G1()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    const/4 v0, 0x1

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public final a1(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/z0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-interface {p0, p1, v0}, Landroidx/media3/common/m1;->E(Ljava/util/List;Z)V

    .line 5
    return-void
.end method

.method public final b0(I)Z
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->X1()Landroidx/media3/common/m1$c;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/media3/common/m1$c;->c(I)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public final c1()Z
    .locals 5

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 11
    invoke-interface {p0}, Landroidx/media3/common/m1;->s2()I

    .line 14
    move-result v1

    .line 15
    iget-object v2, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 17
    const-wide/16 v3, 0x0

    .line 19
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroidx/media3/common/o4$d;->j()Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method public final d2()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/n;->j1()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    const/4 v0, 0x1

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public final f1()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const v1, 0x7fffffff

    .line 5
    invoke-interface {p0, v0, v1}, Landroidx/media3/common/m1;->O(II)V

    .line 8
    return-void
.end method

.method public final h1()Landroidx/media3/common/z0;
    .locals 5
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    const/4 v0, 0x0

    .line 12
    return-object v0

    .line 13
    :cond_0
    invoke-interface {p0}, Landroidx/media3/common/m1;->s2()I

    .line 16
    move-result v1

    .line 17
    iget-object v2, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 19
    const-wide/16 v3, 0x0

    .line 21
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 24
    move-result-object v0

    .line 25
    iget-object v0, v0, Landroidx/media3/common/o4$d;->c:Landroidx/media3/common/z0;

    .line 27
    return-object v0
.end method

.method public final i1()I
    .locals 8

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/n;->b0(I)Z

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
    invoke-interface {p0}, Landroidx/media3/common/m1;->m2()J

    .line 14
    move-result-wide v2

    .line 15
    invoke-interface {p0}, Landroidx/media3/common/m1;->b()J

    .line 18
    move-result-wide v4

    .line 19
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 24
    cmp-long v0, v2, v6

    .line 26
    if-eqz v0, :cond_3

    .line 28
    cmp-long v0, v4, v6

    .line 30
    if-nez v0, :cond_1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const-wide/16 v6, 0x0

    .line 35
    cmp-long v0, v4, v6

    .line 37
    const/16 v6, 0x64

    .line 39
    if-nez v0, :cond_2

    .line 41
    return v6

    .line 42
    :cond_2
    invoke-static {v2, v3, v4, v5}, Landroidx/media3/common/util/r1;->Z1(JJ)I

    .line 45
    move-result v0

    .line 46
    invoke-static {v0, v1, v6}, Landroidx/media3/common/util/r1;->x(III)I

    .line 49
    move-result v0

    .line 50
    return v0

    .line 51
    :cond_3
    :goto_0
    return v1
.end method

.method public final j1()I
    .locals 4

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    const/4 v0, -0x1

    .line 12
    return v0

    .line 13
    :cond_0
    invoke-interface {p0}, Landroidx/media3/common/m1;->s2()I

    .line 16
    move-result v1

    .line 17
    invoke-direct {p0}, Landroidx/media3/common/n;->G2()I

    .line 20
    move-result v2

    .line 21
    invoke-interface {p0}, Landroidx/media3/common/m1;->z2()Z

    .line 24
    move-result v3

    .line 25
    invoke-virtual {v0, v1, v2, v3}, Landroidx/media3/common/o4;->u(IIZ)I

    .line 28
    move-result v0

    .line 29
    return v0
.end method

.method public final k(ILandroidx/media3/common/z0;)V
    .locals 1

    .prologue
    .line 1
    add-int/lit8 v0, p1, 0x1

    .line 3
    invoke-static {p2}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 6
    move-result-object p2

    .line 7
    invoke-interface {p0, p1, v0, p2}, Landroidx/media3/common/m1;->p(IILjava/util/List;)V

    .line 10
    return-void
.end method

.method public final k1()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/n;->J0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final k2()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/n;->j1()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final l()Z
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->getPlaybackState()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x3

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    invoke-interface {p0}, Landroidx/media3/common/m1;->p0()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-interface {p0}, Landroidx/media3/common/m1;->M1()I

    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 20
    const/4 v0, 0x1

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method public final l1()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x6

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/common/n;->O2(I)V

    .line 5
    return-void
.end method

.method public final m1()V
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->s2()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x4

    .line 6
    invoke-direct {p0, v0, v1}, Landroidx/media3/common/n;->L2(II)V

    .line 9
    return-void
.end method

.method public final n2(Landroidx/media3/common/z0;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0, p1, p2}, Landroidx/media3/common/m1;->E(Ljava/util/List;Z)V

    .line 8
    return-void
.end method

.method public final o0()J
    .locals 7

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 8
    move-result v1

    .line 9
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    if-eqz v1, :cond_0

    .line 16
    return-wide v2

    .line 17
    :cond_0
    invoke-interface {p0}, Landroidx/media3/common/m1;->s2()I

    .line 20
    move-result v1

    .line 21
    iget-object v4, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 23
    const-wide/16 v5, 0x0

    .line 25
    invoke-virtual {v0, v1, v4, v5, v6}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 28
    move-result-object v0

    .line 29
    iget-wide v0, v0, Landroidx/media3/common/o4$d;->f:J

    .line 31
    cmp-long v0, v0, v2

    .line 33
    if-nez v0, :cond_1

    .line 35
    return-wide v2

    .line 36
    :cond_1
    iget-object v0, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 38
    iget-wide v0, v0, Landroidx/media3/common/o4$d;->g:J

    .line 40
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->G0(J)J

    .line 43
    move-result-wide v0

    .line 44
    iget-object v2, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 46
    iget-wide v2, v2, Landroidx/media3/common/o4$d;->f:J

    .line 48
    sub-long/2addr v0, v2

    .line 49
    invoke-interface {p0}, Landroidx/media3/common/m1;->h2()J

    .line 52
    move-result-wide v2

    .line 53
    sub-long/2addr v0, v2

    .line 54
    return-wide v0
.end method

.method public final p1()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/n;->K1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final pause()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, v0}, Landroidx/media3/common/m1;->z1(Z)V

    .line 5
    return-void
.end method

.method public final play()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-interface {p0, v0}, Landroidx/media3/common/m1;->z1(Z)V

    .line 5
    return-void
.end method

.method public final q2(Landroidx/media3/common/z0;J)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-interface {p0, p1, v0, p2, p3}, Landroidx/media3/common/m1;->F0(Ljava/util/List;IJ)V

    .line 9
    return-void
.end method

.method public final r(F)V
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->d()Landroidx/media3/common/l1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/media3/common/l1;->e(F)Landroidx/media3/common/l1;

    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p0, p1}, Landroidx/media3/common/m1;->c(Landroidx/media3/common/l1;)V

    .line 12
    return-void
.end method

.method public final s0(I)Landroidx/media3/common/z0;
    .locals 4

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 7
    const-wide/16 v2, 0x0

    .line 9
    invoke-virtual {v0, p1, v1, v2, v3}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 12
    move-result-object p1

    .line 13
    iget-object p1, p1, Landroidx/media3/common/o4$d;->c:Landroidx/media3/common/z0;

    .line 15
    return-object p1
.end method

.method public final s1(I)V
    .locals 1

    .prologue
    .line 1
    add-int/lit8 v0, p1, 0x1

    .line 3
    invoke-interface {p0, p1, v0}, Landroidx/media3/common/m1;->O(II)V

    .line 6
    return-void
.end method

.method public final seekTo(J)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/media3/common/n;->K2(JI)V

    .line 5
    return-void
.end method

.method public final t1()I
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/common/o4;->y()I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final t2()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/n;->G1()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final w0()J
    .locals 5

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 16
    return-wide v0

    .line 17
    :cond_0
    invoke-interface {p0}, Landroidx/media3/common/m1;->s2()I

    .line 20
    move-result v1

    .line 21
    iget-object v2, p0, Landroidx/media3/common/n;->f1:Landroidx/media3/common/o4$d;

    .line 23
    const-wide/16 v3, 0x0

    .line 25
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/media3/common/o4;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 28
    move-result-object v0

    .line 29
    iget-wide v0, v0, Landroidx/media3/common/o4$d;->m:J

    .line 31
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 34
    move-result-wide v0

    .line 35
    return-wide v0
.end method

.method public final w1()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->s2()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final w2()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/n;->c1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final x1()V
    .locals 6

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x7

    .line 10
    if-nez v0, :cond_4

    .line 12
    invoke-interface {p0}, Landroidx/media3/common/m1;->w()Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/n;->d2()Z

    .line 22
    move-result v0

    .line 23
    invoke-virtual {p0}, Landroidx/media3/common/n;->c1()Z

    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_2

    .line 29
    invoke-virtual {p0}, Landroidx/media3/common/n;->J0()Z

    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_2

    .line 35
    if-eqz v0, :cond_1

    .line 37
    invoke-direct {p0, v1}, Landroidx/media3/common/n;->O2(I)V

    .line 40
    return-void

    .line 41
    :cond_1
    invoke-direct {p0, v1}, Landroidx/media3/common/n;->H2(I)V

    .line 44
    return-void

    .line 45
    :cond_2
    if-eqz v0, :cond_3

    .line 47
    invoke-interface {p0}, Landroidx/media3/common/m1;->b1()J

    .line 50
    move-result-wide v2

    .line 51
    invoke-interface {p0}, Landroidx/media3/common/m1;->t0()J

    .line 54
    move-result-wide v4

    .line 55
    cmp-long v0, v2, v4

    .line 57
    if-gtz v0, :cond_3

    .line 59
    invoke-direct {p0, v1}, Landroidx/media3/common/n;->O2(I)V

    .line 62
    return-void

    .line 63
    :cond_3
    const-wide/16 v2, 0x0

    .line 65
    invoke-direct {p0, v2, v3, v1}, Landroidx/media3/common/n;->K2(JI)V

    .line 68
    return-void

    .line 69
    :cond_4
    :goto_0
    invoke-direct {p0, v1}, Landroidx/media3/common/n;->H2(I)V

    .line 72
    return-void
.end method

.method public final y2(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/z0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x7fffffff

    .line 4
    invoke-interface {p0, v0, p1}, Landroidx/media3/common/m1;->j2(ILjava/util/List;)V

    .line 7
    return-void
.end method
