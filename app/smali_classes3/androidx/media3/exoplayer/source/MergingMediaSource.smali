.class public final Landroidx/media3/exoplayer/source/MergingMediaSource;
.super Landroidx/media3/exoplayer/source/f;
.source "MergingMediaSource.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/MergingMediaSource$IllegalMergeException;,
        Landroidx/media3/exoplayer/source/MergingMediaSource$c;,
        Landroidx/media3/exoplayer/source/MergingMediaSource$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/media3/exoplayer/source/f<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# static fields
.field private static final x:I = -0x1

.field private static final y:Landroidx/media3/common/z0;


# instance fields
.field private final k:Z

.field private final l:Z

.field private final m:[Landroidx/media3/exoplayer/source/s0;

.field private final n:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/source/MergingMediaSource$c;",
            ">;>;"
        }
    .end annotation
.end field

.field private final o:[Landroidx/media3/common/o4;

.field private final p:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/source/s0;",
            ">;"
        }
    .end annotation
.end field

.field private final q:Landroidx/media3/exoplayer/source/h;

.field private final r:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Object;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private final s:Lcom/google/common/collect/j8;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/j8<",
            "Ljava/lang/Object;",
            "Landroidx/media3/exoplayer/source/d;",
            ">;"
        }
    .end annotation
.end field

.field private t:I

.field private u:[[J

.field private v:Landroidx/media3/exoplayer/source/MergingMediaSource$IllegalMergeException;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private w:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/z0$c;

    .line 3
    invoke-direct {v0}, Landroidx/media3/common/z0$c;-><init>()V

    .line 6
    const-string v1, "MergingMediaSource"

    .line 8
    invoke-virtual {v0, v1}, Landroidx/media3/common/z0$c;->E(Ljava/lang/String;)Landroidx/media3/common/z0$c;

    .line 11
    invoke-virtual {v0}, Landroidx/media3/common/z0$c;->a()Landroidx/media3/common/z0;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Landroidx/media3/exoplayer/source/MergingMediaSource;->y:Landroidx/media3/common/z0;

    .line 17
    return-void
.end method

.method public varargs constructor <init>(ZZLandroidx/media3/exoplayer/source/h;[Landroidx/media3/exoplayer/source/s0;)V
    .locals 1

    .prologue
    .line 6
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/f;-><init>()V

    .line 7
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->k:Z

    .line 8
    iput-boolean p2, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->l:Z

    .line 9
    iput-object p4, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->m:[Landroidx/media3/exoplayer/source/s0;

    .line 10
    iput-object p3, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->q:Landroidx/media3/exoplayer/source/h;

    .line 11
    new-instance p1, Ljava/util/ArrayList;

    invoke-static {p4}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->p:Ljava/util/ArrayList;

    const/4 p1, -0x1

    .line 12
    iput p1, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->t:I

    .line 13
    new-instance p1, Ljava/util/ArrayList;

    array-length p2, p4

    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->n:Ljava/util/List;

    const/4 p1, 0x0

    move p2, p1

    .line 14
    :goto_0
    array-length p3, p4

    if-ge p2, p3, :cond_0

    .line 15
    iget-object p3, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->n:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    .line 16
    :cond_0
    array-length p2, p4

    new-array p2, p2, [Landroidx/media3/common/o4;

    iput-object p2, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->o:[Landroidx/media3/common/o4;

    .line 17
    new-array p1, p1, [[J

    iput-object p1, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->u:[[J

    .line 18
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->r:Ljava/util/Map;

    const/16 p1, 0x8

    .line 19
    invoke-static {p1}, Lcom/google/common/collect/k8;->e(I)Lcom/google/common/collect/k8$k;

    move-result-object p1

    const/4 p2, 0x2

    .line 20
    invoke-virtual {p1, p2}, Lcom/google/common/collect/k8$k;->b(I)Lcom/google/common/collect/k8$j;

    move-result-object p1

    .line 21
    invoke-virtual {p1}, Lcom/google/common/collect/k8$j;->j()Lcom/google/common/collect/v7;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->s:Lcom/google/common/collect/j8;

    return-void
.end method

.method public varargs constructor <init>(ZZ[Landroidx/media3/exoplayer/source/s0;)V
    .locals 1

    .prologue
    .line 3
    new-instance v0, Landroidx/media3/exoplayer/source/m;

    .line 4
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 5
    invoke-direct {p0, p1, p2, v0, p3}, Landroidx/media3/exoplayer/source/MergingMediaSource;-><init>(ZZLandroidx/media3/exoplayer/source/h;[Landroidx/media3/exoplayer/source/s0;)V

    return-void
.end method

.method public varargs constructor <init>(Z[Landroidx/media3/exoplayer/source/s0;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0, p2}, Landroidx/media3/exoplayer/source/MergingMediaSource;-><init>(ZZ[Landroidx/media3/exoplayer/source/s0;)V

    return-void
.end method

.method public varargs constructor <init>([Landroidx/media3/exoplayer/source/s0;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0, v0, p1}, Landroidx/media3/exoplayer/source/MergingMediaSource;-><init>(ZZ[Landroidx/media3/exoplayer/source/s0;)V

    return-void
.end method

.method private E0()V
    .locals 9

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/o4$b;

    .line 3
    invoke-direct {v0}, Landroidx/media3/common/o4$b;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    iget v3, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->t:I

    .line 10
    if-ge v2, v3, :cond_1

    .line 12
    iget-object v3, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->o:[Landroidx/media3/common/o4;

    .line 14
    aget-object v3, v3, v1

    .line 16
    invoke-virtual {v3, v2, v0, v1}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 19
    move-result-object v3

    .line 20
    iget-wide v3, v3, Landroidx/media3/common/o4$b;->e:J

    .line 22
    neg-long v3, v3

    .line 23
    const/4 v5, 0x1

    .line 24
    :goto_1
    iget-object v6, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->o:[Landroidx/media3/common/o4;

    .line 26
    array-length v7, v6

    .line 27
    if-ge v5, v7, :cond_0

    .line 29
    aget-object v6, v6, v5

    .line 31
    invoke-virtual {v6, v2, v0, v1}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 34
    move-result-object v6

    .line 35
    iget-wide v6, v6, Landroidx/media3/common/o4$b;->e:J

    .line 37
    neg-long v6, v6

    .line 38
    iget-object v8, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->u:[[J

    .line 40
    aget-object v8, v8, v2

    .line 42
    sub-long v6, v3, v6

    .line 44
    aput-wide v6, v8, v5

    .line 46
    add-int/lit8 v5, v5, 0x1

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    return-void
.end method

.method private I0()V
    .locals 13

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/o4$b;

    .line 3
    invoke-direct {v0}, Landroidx/media3/common/o4$b;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    iget v3, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->t:I

    .line 10
    if-ge v2, v3, :cond_5

    .line 12
    const-wide/high16 v3, -0x8000000000000000L

    .line 14
    move v5, v1

    .line 15
    move-wide v6, v3

    .line 16
    :goto_1
    iget-object v8, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->o:[Landroidx/media3/common/o4;

    .line 18
    array-length v9, v8

    .line 19
    if-ge v5, v9, :cond_3

    .line 21
    aget-object v8, v8, v5

    .line 23
    invoke-virtual {v8, v2, v0, v1}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 26
    move-result-object v8

    .line 27
    iget-wide v8, v8, Landroidx/media3/common/o4$b;->d:J

    .line 29
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 34
    cmp-long v10, v8, v10

    .line 36
    if-nez v10, :cond_0

    .line 38
    goto :goto_2

    .line 39
    :cond_0
    iget-object v10, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->u:[[J

    .line 41
    aget-object v10, v10, v2

    .line 43
    aget-wide v11, v10, v5

    .line 45
    add-long/2addr v8, v11

    .line 46
    cmp-long v10, v6, v3

    .line 48
    if-eqz v10, :cond_1

    .line 50
    cmp-long v10, v8, v6

    .line 52
    if-gez v10, :cond_2

    .line 54
    :cond_1
    move-wide v6, v8

    .line 55
    :cond_2
    :goto_2
    add-int/lit8 v5, v5, 0x1

    .line 57
    goto :goto_1

    .line 58
    :cond_3
    aget-object v3, v8, v1

    .line 60
    invoke-virtual {v3, v2}, Landroidx/media3/common/o4;->v(I)Ljava/lang/Object;

    .line 63
    move-result-object v3

    .line 64
    iget-object v4, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->r:Ljava/util/Map;

    .line 66
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 69
    move-result-object v5

    .line 70
    invoke-interface {v4, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    iget-object v4, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->s:Lcom/google/common/collect/j8;

    .line 75
    invoke-interface {v4, v3}, Lcom/google/common/collect/j8;->get(Ljava/lang/Object;)Ljava/util/Collection;

    .line 78
    move-result-object v3

    .line 79
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 82
    move-result-object v3

    .line 83
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    move-result v4

    .line 87
    if-eqz v4, :cond_4

    .line 89
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 92
    move-result-object v4

    .line 93
    check-cast v4, Landroidx/media3/exoplayer/source/d;

    .line 95
    const-wide/16 v8, 0x0

    .line 97
    invoke-virtual {v4, v8, v9, v6, v7}, Landroidx/media3/exoplayer/source/d;->B(JJ)V

    .line 100
    goto :goto_3

    .line 101
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 103
    goto :goto_0

    .line 104
    :cond_5
    return-void
.end method


# virtual methods
.method protected bridge synthetic B0(Ljava/lang/Object;Landroidx/media3/exoplayer/source/s0;Landroidx/media3/common/o4;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 3
    invoke-virtual {p0, p1, p2, p3}, Landroidx/media3/exoplayer/source/MergingMediaSource;->G0(Ljava/lang/Integer;Landroidx/media3/exoplayer/source/s0;Landroidx/media3/common/o4;)V

    .line 6
    return-void
.end method

.method public D(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/r0;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->m:[Landroidx/media3/exoplayer/source/s0;

    .line 3
    array-length v0, v0

    .line 4
    new-array v1, v0, [Landroidx/media3/exoplayer/source/r0;

    .line 6
    iget-object v2, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->o:[Landroidx/media3/common/o4;

    .line 8
    const/4 v3, 0x0

    .line 9
    aget-object v2, v2, v3

    .line 11
    iget-object v4, p1, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 13
    invoke-virtual {v2, v4}, Landroidx/media3/common/o4;->i(Ljava/lang/Object;)I

    .line 16
    move-result v2

    .line 17
    :goto_0
    if-ge v3, v0, :cond_0

    .line 19
    iget-object v4, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->o:[Landroidx/media3/common/o4;

    .line 21
    aget-object v4, v4, v3

    .line 23
    invoke-virtual {v4, v2}, Landroidx/media3/common/o4;->v(I)Ljava/lang/Object;

    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {p1, v4}, Landroidx/media3/exoplayer/source/s0$b;->a(Ljava/lang/Object;)Landroidx/media3/exoplayer/source/s0$b;

    .line 30
    move-result-object v4

    .line 31
    iget-object v5, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->m:[Landroidx/media3/exoplayer/source/s0;

    .line 33
    aget-object v5, v5, v3

    .line 35
    iget-object v6, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->u:[[J

    .line 37
    aget-object v6, v6, v2

    .line 39
    aget-wide v7, v6, v3

    .line 41
    sub-long v6, p3, v7

    .line 43
    invoke-interface {v5, v4, p2, v6, v7}, Landroidx/media3/exoplayer/source/s0;->D(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/r0;

    .line 46
    move-result-object v5

    .line 47
    aput-object v5, v1, v3

    .line 49
    iget-object v5, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->n:Ljava/util/List;

    .line 51
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 54
    move-result-object v5

    .line 55
    check-cast v5, Ljava/util/List;

    .line 57
    new-instance v6, Landroidx/media3/exoplayer/source/MergingMediaSource$c;

    .line 59
    aget-object v7, v1, v3

    .line 61
    const/4 v8, 0x0

    .line 62
    invoke-direct {v6, v4, v7, v8}, Landroidx/media3/exoplayer/source/MergingMediaSource$c;-><init>(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/r0;Landroidx/media3/exoplayer/source/MergingMediaSource$a;)V

    .line 65
    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 68
    add-int/lit8 v3, v3, 0x1

    .line 70
    goto :goto_0

    .line 71
    :cond_0
    new-instance v5, Landroidx/media3/exoplayer/source/d1;

    .line 73
    iget-object p2, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->q:Landroidx/media3/exoplayer/source/h;

    .line 75
    iget-object v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->u:[[J

    .line 77
    aget-object v0, v0, v2

    .line 79
    invoke-direct {v5, p2, v0, v1}, Landroidx/media3/exoplayer/source/d1;-><init>(Landroidx/media3/exoplayer/source/h;[J[Landroidx/media3/exoplayer/source/r0;)V

    .line 82
    iget-boolean p2, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->l:Z

    .line 84
    if-eqz p2, :cond_1

    .line 86
    new-instance v4, Landroidx/media3/exoplayer/source/d;

    .line 88
    iget-object p2, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->r:Ljava/util/Map;

    .line 90
    iget-object v0, p1, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 92
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    move-result-object p2

    .line 96
    check-cast p2, Ljava/lang/Long;

    .line 98
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 104
    move-result-wide v9

    .line 105
    iget-boolean v11, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->w:Z

    .line 107
    const/4 v6, 0x0

    .line 108
    const-wide/16 v7, 0x0

    .line 110
    invoke-direct/range {v4 .. v11}, Landroidx/media3/exoplayer/source/d;-><init>(Landroidx/media3/exoplayer/source/r0;ZJJZ)V

    .line 113
    iget-object p2, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->s:Lcom/google/common/collect/j8;

    .line 115
    iget-object p1, p1, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 117
    invoke-interface {p2, p1, v4}, Lcom/google/common/collect/j8;->put(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    return-object v4

    .line 121
    :cond_1
    return-object v5
.end method

.method protected F0(Ljava/lang/Integer;Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/s0$b;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->n:Ljava/util/List;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 6
    move-result p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/util/List;

    .line 13
    const/4 v0, 0x0

    .line 14
    move v1, v0

    .line 15
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 18
    move-result v2

    .line 19
    if-ge v1, v2, :cond_1

    .line 21
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Landroidx/media3/exoplayer/source/MergingMediaSource$c;

    .line 27
    invoke-static {v2}, Landroidx/media3/exoplayer/source/MergingMediaSource$c;->b(Landroidx/media3/exoplayer/source/MergingMediaSource$c;)Landroidx/media3/exoplayer/source/s0$b;

    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2, p2}, Landroidx/media3/exoplayer/source/s0$b;->equals(Ljava/lang/Object;)Z

    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_0

    .line 37
    iget-object p1, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->n:Ljava/util/List;

    .line 39
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Ljava/util/List;

    .line 45
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Landroidx/media3/exoplayer/source/MergingMediaSource$c;

    .line 51
    invoke-static {p1}, Landroidx/media3/exoplayer/source/MergingMediaSource$c;->b(Landroidx/media3/exoplayer/source/MergingMediaSource$c;)Landroidx/media3/exoplayer/source/s0$b;

    .line 54
    move-result-object p1

    .line 55
    return-object p1

    .line 56
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/4 p1, 0x0

    .line 60
    return-object p1
.end method

.method protected G0(Ljava/lang/Integer;Landroidx/media3/exoplayer/source/s0;Landroidx/media3/common/o4;)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->v:Landroidx/media3/exoplayer/source/MergingMediaSource$IllegalMergeException;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->t:I

    .line 8
    const/4 v1, -0x1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-ne v0, v1, :cond_1

    .line 12
    invoke-virtual {p3}, Landroidx/media3/common/o4;->p()I

    .line 15
    move-result v0

    .line 16
    iput v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->t:I

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    invoke-virtual {p3}, Landroidx/media3/common/o4;->p()I

    .line 22
    move-result v0

    .line 23
    iget v1, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->t:I

    .line 25
    if-eq v0, v1, :cond_2

    .line 27
    new-instance p1, Landroidx/media3/exoplayer/source/MergingMediaSource$IllegalMergeException;

    .line 29
    invoke-direct {p1, v2}, Landroidx/media3/exoplayer/source/MergingMediaSource$IllegalMergeException;-><init>(I)V

    .line 32
    iput-object p1, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->v:Landroidx/media3/exoplayer/source/MergingMediaSource$IllegalMergeException;

    .line 34
    return-void

    .line 35
    :cond_2
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->u:[[J

    .line 37
    array-length v0, v0

    .line 38
    if-nez v0, :cond_3

    .line 40
    iget v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->t:I

    .line 42
    iget-object v1, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->o:[Landroidx/media3/common/o4;

    .line 44
    array-length v1, v1

    .line 45
    const/4 v3, 0x2

    .line 46
    new-array v3, v3, [I

    .line 48
    const/4 v4, 0x1

    .line 49
    aput v1, v3, v4

    .line 51
    aput v0, v3, v2

    .line 53
    sget-object v0, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 55
    invoke-static {v0, v3}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 58
    move-result-object v0

    .line 59
    check-cast v0, [[J

    .line 61
    iput-object v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->u:[[J

    .line 63
    :cond_3
    iget-object v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->p:Ljava/util/ArrayList;

    .line 65
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 68
    iget-object p2, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->o:[Landroidx/media3/common/o4;

    .line 70
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 73
    move-result p1

    .line 74
    aput-object p3, p2, p1

    .line 76
    iget-object p1, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->p:Ljava/util/ArrayList;

    .line 78
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 81
    move-result p1

    .line 82
    if-eqz p1, :cond_6

    .line 84
    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->k:Z

    .line 86
    if-eqz p1, :cond_4

    .line 88
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/MergingMediaSource;->E0()V

    .line 91
    :cond_4
    iget-object p1, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->o:[Landroidx/media3/common/o4;

    .line 93
    aget-object p1, p1, v2

    .line 95
    iget-boolean p2, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->l:Z

    .line 97
    if-eqz p2, :cond_5

    .line 99
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/MergingMediaSource;->I0()V

    .line 102
    new-instance p2, Landroidx/media3/exoplayer/source/MergingMediaSource$b;

    .line 104
    iget-object p3, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->r:Ljava/util/Map;

    .line 106
    invoke-direct {p2, p1, p3}, Landroidx/media3/exoplayer/source/MergingMediaSource$b;-><init>(Landroidx/media3/common/o4;Ljava/util/Map;)V

    .line 109
    move-object p1, p2

    .line 110
    :cond_5
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/a;->p0(Landroidx/media3/common/o4;)V

    .line 113
    :cond_6
    :goto_1
    return-void
.end method

.method public H0(Z)V
    .locals 0
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->w:Z

    .line 3
    return-void
.end method

.method public M(Landroidx/media3/common/z0;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->m:[Landroidx/media3/exoplayer/source/s0;

    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 6
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0;->M(Landroidx/media3/common/z0;)V

    .line 9
    return-void
.end method

.method public R(Landroidx/media3/common/z0;)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->m:[Landroidx/media3/exoplayer/source/s0;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    if-lez v1, :cond_0

    .line 7
    aget-object v0, v0, v2

    .line 9
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0;->R(Landroidx/media3/common/z0;)Z

    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_0
    return v2
.end method

.method public b()Landroidx/media3/common/z0;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->m:[Landroidx/media3/exoplayer/source/s0;

    .line 3
    array-length v1, v0

    .line 4
    if-lez v1, :cond_0

    .line 6
    const/4 v1, 0x0

    .line 7
    aget-object v0, v0, v1

    .line 9
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/s0;->b()Landroidx/media3/common/z0;

    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    sget-object v0, Landroidx/media3/exoplayer/source/MergingMediaSource;->y:Landroidx/media3/common/z0;

    .line 16
    return-object v0
.end method

.method protected o0(Landroidx/media3/datasource/m1;)V
    .locals 2
    .param p1    # Landroidx/media3/datasource/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/exoplayer/source/f;->o0(Landroidx/media3/datasource/m1;)V

    .line 4
    const/4 p1, 0x0

    .line 5
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->m:[Landroidx/media3/exoplayer/source/s0;

    .line 7
    array-length v0, v0

    .line 8
    if-ge p1, v0, :cond_0

    .line 10
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->m:[Landroidx/media3/exoplayer/source/s0;

    .line 16
    aget-object v1, v1, p1

    .line 18
    invoke-virtual {p0, v0, v1}, Landroidx/media3/exoplayer/source/f;->C0(Ljava/lang/Object;Landroidx/media3/exoplayer/source/s0;)V

    .line 21
    add-int/lit8 p1, p1, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method protected q0()V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/exoplayer/source/f;->q0()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->o:[Landroidx/media3/common/o4;

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 10
    const/4 v0, -0x1

    .line 11
    iput v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->t:I

    .line 13
    iput-object v1, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->v:Landroidx/media3/exoplayer/source/MergingMediaSource$IllegalMergeException;

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->p:Ljava/util/ArrayList;

    .line 17
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 20
    iget-object v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->p:Ljava/util/ArrayList;

    .line 22
    iget-object v1, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->m:[Landroidx/media3/exoplayer/source/s0;

    .line 24
    invoke-static {v0, v1}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 27
    return-void
.end method

.method public r(Landroidx/media3/exoplayer/source/r0;)V
    .locals 6

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->l:Z

    .line 3
    if-eqz v0, :cond_2

    .line 5
    check-cast p1, Landroidx/media3/exoplayer/source/d;

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->s:Lcom/google/common/collect/j8;

    .line 9
    invoke-interface {v0}, Lcom/google/common/collect/j8;->entries()Ljava/util/Collection;

    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 16
    move-result-object v0

    .line 17
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Ljava/util/Map$Entry;

    .line 29
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Landroidx/media3/exoplayer/source/d;

    .line 35
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_0

    .line 41
    iget-object v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->s:Lcom/google/common/collect/j8;

    .line 43
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 46
    move-result-object v2

    .line 47
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 50
    move-result-object v1

    .line 51
    invoke-interface {v0, v2, v1}, Lcom/google/common/collect/j8;->remove(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    :cond_1
    iget-object p1, p1, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 56
    :cond_2
    check-cast p1, Landroidx/media3/exoplayer/source/d1;

    .line 58
    const/4 v0, 0x0

    .line 59
    move v1, v0

    .line 60
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->m:[Landroidx/media3/exoplayer/source/s0;

    .line 62
    array-length v2, v2

    .line 63
    if-ge v1, v2, :cond_5

    .line 65
    iget-object v2, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->n:Ljava/util/List;

    .line 67
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    move-result-object v2

    .line 71
    check-cast v2, Ljava/util/List;

    .line 73
    invoke-virtual {p1, v1}, Landroidx/media3/exoplayer/source/d1;->n(I)Landroidx/media3/exoplayer/source/r0;

    .line 76
    move-result-object v3

    .line 77
    move v4, v0

    .line 78
    :goto_1
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 81
    move-result v5

    .line 82
    if-ge v4, v5, :cond_4

    .line 84
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 87
    move-result-object v5

    .line 88
    check-cast v5, Landroidx/media3/exoplayer/source/MergingMediaSource$c;

    .line 90
    invoke-static {v5}, Landroidx/media3/exoplayer/source/MergingMediaSource$c;->a(Landroidx/media3/exoplayer/source/MergingMediaSource$c;)Landroidx/media3/exoplayer/source/r0;

    .line 93
    move-result-object v5

    .line 94
    invoke-virtual {v5, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 97
    move-result v5

    .line 98
    if-eqz v5, :cond_3

    .line 100
    invoke-interface {v2, v4}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 103
    goto :goto_2

    .line 104
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 106
    goto :goto_1

    .line 107
    :cond_4
    :goto_2
    iget-object v2, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->m:[Landroidx/media3/exoplayer/source/s0;

    .line 109
    aget-object v2, v2, v1

    .line 111
    invoke-virtual {p1, v1}, Landroidx/media3/exoplayer/source/d1;->n(I)Landroidx/media3/exoplayer/source/r0;

    .line 114
    move-result-object v3

    .line 115
    invoke-interface {v2, v3}, Landroidx/media3/exoplayer/source/s0;->r(Landroidx/media3/exoplayer/source/r0;)V

    .line 118
    add-int/lit8 v1, v1, 0x1

    .line 120
    goto :goto_0

    .line 121
    :cond_5
    return-void
.end method

.method public v()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/MergingMediaSource;->v:Landroidx/media3/exoplayer/source/MergingMediaSource$IllegalMergeException;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-super {p0}, Landroidx/media3/exoplayer/source/f;->v()V

    .line 8
    return-void

    .line 9
    :cond_0
    throw v0
.end method

.method protected bridge synthetic y0(Ljava/lang/Object;Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/s0$b;
    .locals 0
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/source/MergingMediaSource;->F0(Ljava/lang/Integer;Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/s0$b;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
