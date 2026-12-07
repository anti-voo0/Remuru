.class public final Landroidx/media3/common/o4$c;
.super Landroidx/media3/common/o4;
.source "Timeline.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/o4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field private final e:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/o4$d;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/o4$b;",
            ">;"
        }
    .end annotation
.end field

.field private final g:[I

.field private final h:[I


# direct methods
.method public constructor <init>(Lcom/google/common/collect/k6;Lcom/google/common/collect/k6;[I)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/o4$d;",
            ">;",
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/o4$b;",
            ">;[I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/o4;-><init>()V

    .line 4
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    .line 7
    move-result v0

    .line 8
    array-length v1, p3

    .line 9
    const/4 v2, 0x0

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v0, v2

    .line 15
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 18
    iput-object p1, p0, Landroidx/media3/common/o4$c;->e:Lcom/google/common/collect/k6;

    .line 20
    iput-object p2, p0, Landroidx/media3/common/o4$c;->f:Lcom/google/common/collect/k6;

    .line 22
    iput-object p3, p0, Landroidx/media3/common/o4$c;->g:[I

    .line 24
    array-length p1, p3

    .line 25
    new-array p1, p1, [I

    .line 27
    iput-object p1, p0, Landroidx/media3/common/o4$c;->h:[I

    .line 29
    :goto_1
    array-length p1, p3

    .line 30
    if-ge v2, p1, :cond_1

    .line 32
    iget-object p1, p0, Landroidx/media3/common/o4$c;->h:[I

    .line 34
    aget p2, p3, v2

    .line 36
    aput v2, p1, p2

    .line 38
    add-int/lit8 v2, v2, 0x1

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    return-void
.end method


# virtual methods
.method public h(Z)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/o4;->z()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 p1, -0x1

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    if-eqz p1, :cond_1

    .line 12
    iget-object p1, p0, Landroidx/media3/common/o4$c;->g:[I

    .line 14
    aget p1, p1, v0

    .line 16
    return p1

    .line 17
    :cond_1
    return v0
.end method

.method public i(Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw p1
.end method

.method public j(Z)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/o4;->z()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 p1, -0x1

    .line 8
    return p1

    .line 9
    :cond_0
    if-eqz p1, :cond_1

    .line 11
    iget-object p1, p0, Landroidx/media3/common/o4$c;->g:[I

    .line 13
    iget-object v0, p0, Landroidx/media3/common/o4$c;->e:Lcom/google/common/collect/k6;

    .line 15
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 18
    move-result v0

    .line 19
    add-int/lit8 v0, v0, -0x1

    .line 21
    aget p1, p1, v0

    .line 23
    return p1

    .line 24
    :cond_1
    iget-object p1, p0, Landroidx/media3/common/o4$c;->e:Lcom/google/common/collect/k6;

    .line 26
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    .line 29
    move-result p1

    .line 30
    add-int/lit8 p1, p1, -0x1

    .line 32
    return p1
.end method

.method public l(IIZ)I
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p2, v0, :cond_0

    .line 4
    return p1

    .line 5
    :cond_0
    invoke-virtual {p0, p3}, Landroidx/media3/common/o4$c;->j(Z)I

    .line 8
    move-result v1

    .line 9
    if-ne p1, v1, :cond_2

    .line 11
    const/4 p1, 0x2

    .line 12
    if-ne p2, p1, :cond_1

    .line 14
    invoke-virtual {p0, p3}, Landroidx/media3/common/o4$c;->h(Z)I

    .line 17
    move-result p1

    .line 18
    return p1

    .line 19
    :cond_1
    const/4 p1, -0x1

    .line 20
    return p1

    .line 21
    :cond_2
    if-eqz p3, :cond_3

    .line 23
    iget-object p2, p0, Landroidx/media3/common/o4$c;->g:[I

    .line 25
    iget-object p3, p0, Landroidx/media3/common/o4$c;->h:[I

    .line 27
    aget p1, p3, p1

    .line 29
    add-int/2addr p1, v0

    .line 30
    aget p1, p2, p1

    .line 32
    return p1

    .line 33
    :cond_3
    add-int/2addr p1, v0

    .line 34
    return p1
.end method

.method public n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;
    .locals 10

    .prologue
    .line 1
    iget-object p3, p0, Landroidx/media3/common/o4$c;->f:Lcom/google/common/collect/k6;

    .line 3
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/media3/common/o4$b;

    .line 9
    iget-object v1, p1, Landroidx/media3/common/o4$b;->a:Ljava/lang/Object;

    .line 11
    iget-object v2, p1, Landroidx/media3/common/o4$b;->b:Ljava/lang/Object;

    .line 13
    iget v3, p1, Landroidx/media3/common/o4$b;->c:I

    .line 15
    iget-wide v4, p1, Landroidx/media3/common/o4$b;->d:J

    .line 17
    iget-wide v6, p1, Landroidx/media3/common/o4$b;->e:J

    .line 19
    iget-object v8, p1, Landroidx/media3/common/o4$b;->g:Landroidx/media3/common/b;

    .line 21
    iget-boolean v9, p1, Landroidx/media3/common/o4$b;->f:Z

    .line 23
    move-object v0, p2

    .line 24
    invoke-virtual/range {v0 .. v9}, Landroidx/media3/common/o4$b;->x(Ljava/lang/Object;Ljava/lang/Object;IJJLandroidx/media3/common/b;Z)Landroidx/media3/common/o4$b;

    .line 27
    return-object v0
.end method

.method public p()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o4$c;->f:Lcom/google/common/collect/k6;

    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public u(IIZ)I
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p2, v0, :cond_0

    .line 4
    return p1

    .line 5
    :cond_0
    invoke-virtual {p0, p3}, Landroidx/media3/common/o4$c;->h(Z)I

    .line 8
    move-result v1

    .line 9
    if-ne p1, v1, :cond_2

    .line 11
    const/4 p1, 0x2

    .line 12
    if-ne p2, p1, :cond_1

    .line 14
    invoke-virtual {p0, p3}, Landroidx/media3/common/o4$c;->j(Z)I

    .line 17
    move-result p1

    .line 18
    return p1

    .line 19
    :cond_1
    const/4 p1, -0x1

    .line 20
    return p1

    .line 21
    :cond_2
    if-eqz p3, :cond_3

    .line 23
    iget-object p2, p0, Landroidx/media3/common/o4$c;->g:[I

    .line 25
    iget-object p3, p0, Landroidx/media3/common/o4$c;->h:[I

    .line 27
    aget p1, p3, p1

    .line 29
    sub-int/2addr p1, v0

    .line 30
    aget p1, p2, p1

    .line 32
    return p1

    .line 33
    :cond_3
    sub-int/2addr p1, v0

    .line 34
    return p1
.end method

.method public v(I)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw p1
.end method

.method public x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;
    .locals 26

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/media3/common/o4$c;->e:Lcom/google/common/collect/k6;

    .line 5
    move/from16 v2, p1

    .line 7
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Landroidx/media3/common/o4$d;

    .line 13
    iget-object v2, v1, Landroidx/media3/common/o4$d;->a:Ljava/lang/Object;

    .line 15
    move-object v3, v2

    .line 16
    iget-object v2, v1, Landroidx/media3/common/o4$d;->c:Landroidx/media3/common/z0;

    .line 18
    move-object v4, v3

    .line 19
    iget-object v3, v1, Landroidx/media3/common/o4$d;->d:Ljava/lang/Object;

    .line 21
    move-object v6, v4

    .line 22
    iget-wide v4, v1, Landroidx/media3/common/o4$d;->e:J

    .line 24
    move-object v8, v6

    .line 25
    iget-wide v6, v1, Landroidx/media3/common/o4$d;->f:J

    .line 27
    move-object v10, v8

    .line 28
    iget-wide v8, v1, Landroidx/media3/common/o4$d;->g:J

    .line 30
    move-object v11, v10

    .line 31
    iget-boolean v10, v1, Landroidx/media3/common/o4$d;->h:Z

    .line 33
    move-object v12, v11

    .line 34
    iget-boolean v11, v1, Landroidx/media3/common/o4$d;->i:Z

    .line 36
    move-object v13, v12

    .line 37
    iget-object v12, v1, Landroidx/media3/common/o4$d;->j:Landroidx/media3/common/z0$g;

    .line 39
    move-object v15, v13

    .line 40
    iget-wide v13, v1, Landroidx/media3/common/o4$d;->l:J

    .line 42
    move-object/from16 v16, v2

    .line 44
    move-object/from16 v17, v3

    .line 46
    iget-wide v2, v1, Landroidx/media3/common/o4$d;->m:J

    .line 48
    iget v0, v1, Landroidx/media3/common/o4$d;->n:I

    .line 50
    move/from16 v18, v0

    .line 52
    iget v0, v1, Landroidx/media3/common/o4$d;->o:I

    .line 54
    move-wide/from16 v19, v2

    .line 56
    iget-wide v2, v1, Landroidx/media3/common/o4$d;->p:J

    .line 58
    move-object/from16 v21, v1

    .line 60
    move-object v1, v15

    .line 61
    move/from16 v22, v0

    .line 63
    move-object/from16 v0, p2

    .line 65
    move/from16 v23, v18

    .line 67
    move/from16 v18, v22

    .line 69
    move-wide/from16 v24, v2

    .line 71
    move-object/from16 v2, v16

    .line 73
    move-object/from16 v3, v17

    .line 75
    move/from16 v17, v23

    .line 77
    move-wide/from16 v15, v19

    .line 79
    move-wide/from16 v19, v24

    .line 81
    invoke-virtual/range {v0 .. v20}, Landroidx/media3/common/o4$d;->k(Ljava/lang/Object;Landroidx/media3/common/z0;Ljava/lang/Object;JJJZZLandroidx/media3/common/z0$g;JJIIJ)Landroidx/media3/common/o4$d;

    .line 84
    move-object/from16 v1, v21

    .line 86
    iget-boolean v1, v1, Landroidx/media3/common/o4$d;->k:Z

    .line 88
    iput-boolean v1, v0, Landroidx/media3/common/o4$d;->k:Z

    .line 90
    return-object v0
.end method

.method public y()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o4$c;->e:Lcom/google/common/collect/k6;

    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method
