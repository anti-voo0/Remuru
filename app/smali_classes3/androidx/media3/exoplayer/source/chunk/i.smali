.class public Landroidx/media3/exoplayer/source/chunk/i;
.super Ljava/lang/Object;
.source "ChunkSampleStream.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/q1;
.implements Landroidx/media3/exoplayer/source/r1;
.implements Landroidx/media3/exoplayer/upstream/Loader$b;
.implements Landroidx/media3/exoplayer/upstream/Loader$f;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/chunk/i$a;,
        Landroidx/media3/exoplayer/source/chunk/i$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Landroidx/media3/exoplayer/source/chunk/j;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/media3/exoplayer/source/q1;",
        "Landroidx/media3/exoplayer/source/r1;",
        "Landroidx/media3/exoplayer/upstream/Loader$b<",
        "Landroidx/media3/exoplayer/source/chunk/f;",
        ">;",
        "Landroidx/media3/exoplayer/upstream/Loader$f;"
    }
.end annotation


# static fields
.field private static final A:Ljava/lang/String;


# instance fields
.field public final a:I

.field private final b:[I

.field private final c:[Landroidx/media3/common/m0;

.field private final d:[Z

.field private final e:Landroidx/media3/exoplayer/source/chunk/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field private final f:Landroidx/media3/exoplayer/source/r1$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/exoplayer/source/r1$a<",
            "Landroidx/media3/exoplayer/source/chunk/i<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field private final g:Landroidx/media3/exoplayer/source/a1$a;

.field private final h:Landroidx/media3/exoplayer/upstream/m;

.field private final i:Landroidx/media3/exoplayer/upstream/Loader;

.field private final j:Landroidx/media3/exoplayer/source/chunk/h;

.field private final k:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/source/chunk/a;",
            ">;"
        }
    .end annotation
.end field

.field private final l:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/source/chunk/a;",
            ">;"
        }
    .end annotation
.end field

.field private final m:Landroidx/media3/exoplayer/source/p1;

.field private final n:[Landroidx/media3/exoplayer/source/p1;

.field private final o:Landroidx/media3/exoplayer/source/chunk/c;

.field private p:Landroidx/media3/exoplayer/source/chunk/f;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private q:Landroidx/media3/common/m0;

.field private r:Landroidx/media3/exoplayer/source/chunk/i$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/exoplayer/source/chunk/i$b<",
            "TT;>;"
        }
    .end annotation
.end field

.field private s:J

.field private t:J

.field private u:I

.field private v:Landroidx/media3/exoplayer/source/chunk/a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private w:Z

.field private x:Z

.field private y:Z

.field z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "ChunkSampleStream"

    sput-object v0, Landroidx/media3/exoplayer/source/chunk/i;->A:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(I[I[Landroidx/media3/common/m0;Landroidx/media3/exoplayer/source/chunk/j;Landroidx/media3/exoplayer/source/r1$a;Landroidx/media3/exoplayer/upstream/b;JLandroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/drm/q$a;Landroidx/media3/exoplayer/upstream/m;Landroidx/media3/exoplayer/source/a1$a;ZJLandroidx/media3/exoplayer/util/c;)V
    .locals 5
    .param p2    # [I
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # [Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p16    # Landroidx/media3/exoplayer/util/c;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I[I[",
            "Landroidx/media3/common/m0;",
            "TT;",
            "Landroidx/media3/exoplayer/source/r1$a<",
            "Landroidx/media3/exoplayer/source/chunk/i<",
            "TT;>;>;",
            "Landroidx/media3/exoplayer/upstream/b;",
            "J",
            "Landroidx/media3/exoplayer/drm/r;",
            "Landroidx/media3/exoplayer/drm/q$a;",
            "Landroidx/media3/exoplayer/upstream/m;",
            "Landroidx/media3/exoplayer/source/a1$a;",
            "ZJ",
            "Landroidx/media3/exoplayer/util/c;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p13

    .line 3
    move-object/from16 v1, p16

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->a:I

    .line 10
    const/4 v2, 0x0

    .line 11
    if-nez p2, :cond_0

    .line 13
    new-array p2, v2, [I

    .line 15
    :cond_0
    iput-object p2, p0, Landroidx/media3/exoplayer/source/chunk/i;->b:[I

    .line 17
    if-nez p3, :cond_1

    .line 19
    new-array p3, v2, [Landroidx/media3/common/m0;

    .line 21
    :cond_1
    iput-object p3, p0, Landroidx/media3/exoplayer/source/chunk/i;->c:[Landroidx/media3/common/m0;

    .line 23
    iput-object p4, p0, Landroidx/media3/exoplayer/source/chunk/i;->e:Landroidx/media3/exoplayer/source/chunk/j;

    .line 25
    iput-object p5, p0, Landroidx/media3/exoplayer/source/chunk/i;->f:Landroidx/media3/exoplayer/source/r1$a;

    .line 27
    move-object/from16 p3, p12

    .line 29
    iput-object p3, p0, Landroidx/media3/exoplayer/source/chunk/i;->g:Landroidx/media3/exoplayer/source/a1$a;

    .line 31
    move-object/from16 p3, p11

    .line 33
    iput-object p3, p0, Landroidx/media3/exoplayer/source/chunk/i;->h:Landroidx/media3/exoplayer/upstream/m;

    .line 35
    new-instance p3, Landroidx/media3/exoplayer/upstream/Loader;

    .line 37
    if-eqz v1, :cond_2

    .line 39
    invoke-direct {p3, v1}, Landroidx/media3/exoplayer/upstream/Loader;-><init>(Landroidx/media3/exoplayer/util/c;)V

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    const-string p4, "ChunkSampleStream"

    .line 45
    invoke-direct {p3, p4}, Landroidx/media3/exoplayer/upstream/Loader;-><init>(Ljava/lang/String;)V

    .line 48
    :goto_0
    iput-object p3, p0, Landroidx/media3/exoplayer/source/chunk/i;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 50
    new-instance p3, Landroidx/media3/exoplayer/source/chunk/h;

    .line 52
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 55
    iput-object p3, p0, Landroidx/media3/exoplayer/source/chunk/i;->j:Landroidx/media3/exoplayer/source/chunk/h;

    .line 57
    new-instance p3, Ljava/util/ArrayList;

    .line 59
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 62
    iput-object p3, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 64
    invoke-static {p3}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 67
    move-result-object p3

    .line 68
    iput-object p3, p0, Landroidx/media3/exoplayer/source/chunk/i;->l:Ljava/util/List;

    .line 70
    array-length p2, p2

    .line 71
    new-array p3, p2, [Landroidx/media3/exoplayer/source/p1;

    .line 73
    iput-object p3, p0, Landroidx/media3/exoplayer/source/chunk/i;->n:[Landroidx/media3/exoplayer/source/p1;

    .line 75
    new-array p3, p2, [Z

    .line 77
    iput-object p3, p0, Landroidx/media3/exoplayer/source/chunk/i;->d:[Z

    .line 79
    add-int/lit8 p3, p2, 0x1

    .line 81
    new-array p4, p3, [I

    .line 83
    new-array p3, p3, [Landroidx/media3/exoplayer/source/p1;

    .line 85
    move-object v3, p9

    .line 86
    move-object v4, p10

    .line 87
    invoke-static {p6, p9, p10}, Landroidx/media3/exoplayer/source/p1;->n(Landroidx/media3/exoplayer/upstream/b;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/drm/q$a;)Landroidx/media3/exoplayer/source/p1;

    .line 90
    move-result-object v3

    .line 91
    iput-object v3, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 93
    aput p1, p4, v2

    .line 95
    aput-object v3, p3, v2

    .line 97
    move p1, v2

    .line 98
    :goto_1
    if-ge p1, p2, :cond_3

    .line 100
    invoke-static {p6}, Landroidx/media3/exoplayer/source/p1;->o(Landroidx/media3/exoplayer/upstream/b;)Landroidx/media3/exoplayer/source/p1;

    .line 103
    move-result-object v3

    .line 104
    iget-object v4, p0, Landroidx/media3/exoplayer/source/chunk/i;->n:[Landroidx/media3/exoplayer/source/p1;

    .line 106
    aput-object v3, v4, p1

    .line 108
    add-int/lit8 v4, p1, 0x1

    .line 110
    aput-object v3, p3, v4

    .line 112
    iget-object v3, p0, Landroidx/media3/exoplayer/source/chunk/i;->b:[I

    .line 114
    aget p1, v3, p1

    .line 116
    aput p1, p4, v4

    .line 118
    move p1, v4

    .line 119
    goto :goto_1

    .line 120
    :cond_3
    new-instance p1, Landroidx/media3/exoplayer/source/chunk/c;

    .line 122
    invoke-direct {p1, p4, p3}, Landroidx/media3/exoplayer/source/chunk/c;-><init>([I[Landroidx/media3/exoplayer/source/p1;)V

    .line 125
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->o:Landroidx/media3/exoplayer/source/chunk/c;

    .line 127
    iput-wide p7, p0, Landroidx/media3/exoplayer/source/chunk/i;->s:J

    .line 129
    iput-wide p7, p0, Landroidx/media3/exoplayer/source/chunk/i;->t:J

    .line 131
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->w:Z

    .line 133
    if-eqz v0, :cond_5

    .line 135
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 140
    cmp-long p1, p14, p1

    .line 142
    if-eqz p1, :cond_5

    .line 144
    iput-boolean v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->w:Z

    .line 146
    cmp-long p1, p14, p7

    .line 148
    if-gez p1, :cond_4

    .line 150
    const/4 v2, 0x1

    .line 151
    :cond_4
    iput-boolean v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->x:Z

    .line 153
    :cond_5
    return-void
.end method

.method static synthetic A(Landroidx/media3/exoplayer/source/chunk/i;)[Landroidx/media3/common/m0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/chunk/i;->c:[Landroidx/media3/common/m0;

    .line 3
    return-object p0
.end method

.method static synthetic B(Landroidx/media3/exoplayer/source/chunk/i;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->t:J

    .line 3
    return-wide v0
.end method

.method static synthetic C(Landroidx/media3/exoplayer/source/chunk/i;)Landroidx/media3/exoplayer/source/a1$a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/chunk/i;->g:Landroidx/media3/exoplayer/source/a1$a;

    .line 3
    return-object p0
.end method

.method private E(I)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/source/chunk/i;->U(II)I

    .line 5
    move-result p1

    .line 6
    iget v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->u:I

    .line 8
    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    .line 11
    move-result p1

    .line 12
    if-lez p1, :cond_0

    .line 14
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 16
    invoke-static {v1, v0, p1}, Landroidx/media3/common/util/r1;->h2(Ljava/util/List;II)V

    .line 19
    iget v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->u:I

    .line 21
    sub-int/2addr v0, p1

    .line 22
    iput v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->u:I

    .line 24
    :cond_0
    return-void
.end method

.method private F(I)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->k()Z

    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 9
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 14
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 17
    move-result v0

    .line 18
    :goto_0
    const/4 v1, -0x1

    .line 19
    if-ge p1, v0, :cond_1

    .line 21
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/chunk/i;->K(I)Z

    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_0

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    move p1, v1

    .line 32
    :goto_1
    if-ne p1, v1, :cond_2

    .line 34
    return-void

    .line 35
    :cond_2
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/chunk/i;->J()Landroidx/media3/exoplayer/source/chunk/a;

    .line 38
    move-result-object v0

    .line 39
    iget-wide v5, v0, Landroidx/media3/exoplayer/source/chunk/f;->h:J

    .line 41
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/chunk/i;->G(I)Landroidx/media3/exoplayer/source/chunk/a;

    .line 44
    move-result-object p1

    .line 45
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 47
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_3

    .line 53
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->t:J

    .line 55
    iput-wide v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->s:J

    .line 57
    :cond_3
    const/4 v0, 0x0

    .line 58
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->z:Z

    .line 60
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->g:Landroidx/media3/exoplayer/source/a1$a;

    .line 62
    iget v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->a:I

    .line 64
    iget-wide v3, p1, Landroidx/media3/exoplayer/source/chunk/f;->g:J

    .line 66
    invoke-virtual/range {v1 .. v6}, Landroidx/media3/exoplayer/source/a1$a;->B(IJJ)V

    .line 69
    return-void
.end method

.method private G(I)Landroidx/media3/exoplayer/source/chunk/a;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/source/chunk/a;

    .line 9
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 11
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 14
    move-result v2

    .line 15
    invoke-static {v1, p1, v2}, Landroidx/media3/common/util/r1;->h2(Ljava/util/List;II)V

    .line 18
    iget p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->u:I

    .line 20
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 22
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 25
    move-result v1

    .line 26
    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    .line 29
    move-result p1

    .line 30
    iput p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->u:I

    .line 32
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/chunk/a;->i(I)I

    .line 38
    move-result v2

    .line 39
    invoke-virtual {p1, v2}, Landroidx/media3/exoplayer/source/p1;->y(I)V

    .line 42
    :goto_0
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->n:[Landroidx/media3/exoplayer/source/p1;

    .line 44
    array-length v2, p1

    .line 45
    if-ge v1, v2, :cond_0

    .line 47
    aget-object p1, p1, v1

    .line 49
    add-int/lit8 v1, v1, 0x1

    .line 51
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/chunk/a;->i(I)I

    .line 54
    move-result v2

    .line 55
    invoke-virtual {p1, v2}, Landroidx/media3/exoplayer/source/p1;->y(I)V

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    return-object v0
.end method

.method private J()Landroidx/media3/exoplayer/source/chunk/a;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/compose/runtime/l2;->a(Ljava/util/ArrayList;I)Ljava/lang/Object;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/media3/exoplayer/source/chunk/a;

    .line 10
    return-object v0
.end method

.method private K(I)Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/media3/exoplayer/source/chunk/a;

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 11
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/p1;->H()I

    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p1, v1}, Landroidx/media3/exoplayer/source/chunk/a;->i(I)I

    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x1

    .line 21
    if-le v0, v2, :cond_0

    .line 23
    return v3

    .line 24
    :cond_0
    move v0, v1

    .line 25
    :cond_1
    iget-object v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->n:[Landroidx/media3/exoplayer/source/p1;

    .line 27
    array-length v4, v2

    .line 28
    if-ge v0, v4, :cond_2

    .line 30
    aget-object v2, v2, v0

    .line 32
    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/p1;->H()I

    .line 35
    move-result v2

    .line 36
    add-int/lit8 v0, v0, 0x1

    .line 38
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/source/chunk/a;->i(I)I

    .line 41
    move-result v4

    .line 42
    if-le v2, v4, :cond_1

    .line 44
    return v3

    .line 45
    :cond_2
    return v1
.end method

.method private L(Landroidx/media3/exoplayer/source/chunk/f;)Z
    .locals 0

    .prologue
    .line 1
    instance-of p1, p1, Landroidx/media3/exoplayer/source/chunk/a;

    .line 3
    return p1
.end method

.method private O()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/p1;->H()I

    .line 6
    move-result v0

    .line 7
    iget v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->u:I

    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 11
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/source/chunk/i;->U(II)I

    .line 14
    move-result v0

    .line 15
    :goto_0
    iget v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->u:I

    .line 17
    if-gt v1, v0, :cond_0

    .line 19
    add-int/lit8 v2, v1, 0x1

    .line 21
    iput v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->u:I

    .line 23
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/source/chunk/i;->P(I)V

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method private P(I)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/media3/exoplayer/source/chunk/a;

    .line 9
    iget-object v2, p1, Landroidx/media3/exoplayer/source/chunk/f;->d:Landroidx/media3/common/m0;

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->q:Landroidx/media3/common/m0;

    .line 13
    invoke-virtual {v2, v0}, Landroidx/media3/common/m0;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->g:Landroidx/media3/exoplayer/source/a1$a;

    .line 21
    iget v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->a:I

    .line 23
    iget v3, p1, Landroidx/media3/exoplayer/source/chunk/f;->e:I

    .line 25
    iget-object v4, p1, Landroidx/media3/exoplayer/source/chunk/f;->f:Ljava/lang/Object;

    .line 27
    iget-wide v5, p1, Landroidx/media3/exoplayer/source/chunk/f;->g:J

    .line 29
    invoke-virtual/range {v0 .. v6}, Landroidx/media3/exoplayer/source/a1$a;->j(ILandroidx/media3/common/m0;ILjava/lang/Object;J)V

    .line 32
    :cond_0
    iput-object v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->q:Landroidx/media3/common/m0;

    .line 34
    return-void
.end method

.method private U(II)I
    .locals 2

    .prologue
    .line 1
    :cond_0
    add-int/lit8 p2, p2, 0x1

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 8
    move-result v0

    .line 9
    if-ge p2, v0, :cond_1

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 13
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroidx/media3/exoplayer/source/chunk/a;

    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/chunk/a;->i(I)I

    .line 23
    move-result v0

    .line 24
    if-le v0, p1, :cond_0

    .line 26
    add-int/lit8 p2, p2, -0x1

    .line 28
    return p2

    .line 29
    :cond_1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 31
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 34
    move-result p1

    .line 35
    add-int/lit8 p1, p1, -0x1

    .line 37
    return p1
.end method

.method private X()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/p1;->b0(Z)V

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->n:[Landroidx/media3/exoplayer/source/p1;

    .line 9
    array-length v2, v0

    .line 10
    move v3, v1

    .line 11
    :goto_0
    if-ge v3, v2, :cond_0

    .line 13
    aget-object v4, v0, v3

    .line 15
    invoke-virtual {v4, v1}, Landroidx/media3/exoplayer/source/p1;->b0(Z)V

    .line 18
    add-int/lit8 v3, v3, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return-void
.end method

.method static synthetic t(Landroidx/media3/exoplayer/source/chunk/i;)Landroidx/media3/exoplayer/source/chunk/a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/chunk/i;->v:Landroidx/media3/exoplayer/source/chunk/a;

    .line 3
    return-object p0
.end method

.method static synthetic y(Landroidx/media3/exoplayer/source/chunk/i;)[Z
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/chunk/i;->d:[Z

    .line 3
    return-object p0
.end method

.method static synthetic z(Landroidx/media3/exoplayer/source/chunk/i;)[I
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/chunk/i;->b:[I

    .line 3
    return-object p0
.end method


# virtual methods
.method public D()Z
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->x:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->x:Z

    .line 6
    return v1

    .line 7
    :catchall_0
    move-exception v1

    .line 8
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->x:Z

    .line 10
    throw v1
.end method

.method public H(J)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->k()Z

    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 9
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 12
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/chunk/i;->M()Z

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_5

    .line 18
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    cmp-long v2, p1, v0

    .line 25
    if-eqz v2, :cond_5

    .line 27
    iget-object v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 29
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_0

    .line 35
    goto :goto_2

    .line 36
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/chunk/i;->J()Landroidx/media3/exoplayer/source/chunk/a;

    .line 39
    move-result-object v2

    .line 40
    iget-wide v3, v2, Landroidx/media3/exoplayer/source/chunk/a;->l:J

    .line 42
    cmp-long v0, v3, v0

    .line 44
    if-eqz v0, :cond_1

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    iget-wide v3, v2, Landroidx/media3/exoplayer/source/chunk/f;->h:J

    .line 49
    :goto_0
    cmp-long v0, v3, p1

    .line 51
    if-gtz v0, :cond_2

    .line 53
    goto :goto_2

    .line 54
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 56
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/p1;->E()J

    .line 59
    move-result-wide v5

    .line 60
    cmp-long v0, v5, p1

    .line 62
    if-gtz v0, :cond_3

    .line 64
    goto :goto_2

    .line 65
    :cond_3
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 67
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/p1;->F()J

    .line 70
    move-result-wide v0

    .line 71
    const-wide/16 v2, 0x1

    .line 73
    add-long/2addr v0, v2

    .line 74
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 77
    move-result-wide v0

    .line 78
    iget-object v4, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 80
    invoke-virtual {v4, v0, v1}, Landroidx/media3/exoplayer/source/p1;->w(J)V

    .line 83
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->n:[Landroidx/media3/exoplayer/source/p1;

    .line 85
    array-length v1, v0

    .line 86
    const/4 v4, 0x0

    .line 87
    :goto_1
    if-ge v4, v1, :cond_4

    .line 89
    aget-object v7, v0, v4

    .line 91
    invoke-virtual {v7}, Landroidx/media3/exoplayer/source/p1;->F()J

    .line 94
    move-result-wide v8

    .line 95
    add-long/2addr v8, v2

    .line 96
    invoke-static {p1, p2, v8, v9}, Ljava/lang/Math;->max(JJ)J

    .line 99
    move-result-wide v8

    .line 100
    invoke-virtual {v7, v8, v9}, Landroidx/media3/exoplayer/source/p1;->w(J)V

    .line 103
    add-int/lit8 v4, v4, 0x1

    .line 105
    goto :goto_1

    .line 106
    :cond_4
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->g:Landroidx/media3/exoplayer/source/a1$a;

    .line 108
    iget v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->a:I

    .line 110
    move-wide v3, p1

    .line 111
    invoke-virtual/range {v1 .. v6}, Landroidx/media3/exoplayer/source/a1$a;->B(IJJ)V

    .line 114
    :cond_5
    :goto_2
    return-void
.end method

.method public I()Landroidx/media3/exoplayer/source/chunk/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->e:Landroidx/media3/exoplayer/source/chunk/j;

    .line 3
    return-object v0
.end method

.method M()Z
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->s:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v0, v0, v2

    .line 10
    if-eqz v0, :cond_0

    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method public N()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->w:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->x:Z

    .line 7
    if-eqz v0, :cond_1

    .line 9
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->z:Z

    .line 11
    if-nez v0, :cond_1

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 15
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 21
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public Q(Landroidx/media3/exoplayer/source/chunk/f;JJZ)V
    .locals 13

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->p:Landroidx/media3/exoplayer/source/chunk/f;

    .line 4
    iput-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->v:Landroidx/media3/exoplayer/source/chunk/a;

    .line 6
    new-instance v1, Landroidx/media3/exoplayer/source/c0;

    .line 8
    iget-wide v2, p1, Landroidx/media3/exoplayer/source/chunk/f;->a:J

    .line 10
    iget-object v4, p1, Landroidx/media3/exoplayer/source/chunk/f;->b:Landroidx/media3/datasource/v;

    .line 12
    iget-object v0, p1, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 14
    invoke-virtual {v0}, Landroidx/media3/datasource/k1;->v()Landroid/net/Uri;

    .line 17
    move-result-object v5

    .line 18
    iget-object v0, p1, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 20
    invoke-virtual {v0}, Landroidx/media3/datasource/k1;->w()Ljava/util/Map;

    .line 23
    move-result-object v6

    .line 24
    iget-object v0, p1, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 26
    invoke-virtual {v0}, Landroidx/media3/datasource/k1;->u()J

    .line 29
    move-result-wide v11

    .line 30
    move-wide v7, p2

    .line 31
    move-wide/from16 v9, p4

    .line 33
    invoke-direct/range {v1 .. v12}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 36
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->h:Landroidx/media3/exoplayer/upstream/m;

    .line 38
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    move-object v2, v1

    .line 42
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->g:Landroidx/media3/exoplayer/source/a1$a;

    .line 44
    iget v3, p1, Landroidx/media3/exoplayer/source/chunk/f;->c:I

    .line 46
    iget v4, p0, Landroidx/media3/exoplayer/source/chunk/i;->a:I

    .line 48
    iget-object v5, p1, Landroidx/media3/exoplayer/source/chunk/f;->d:Landroidx/media3/common/m0;

    .line 50
    iget v6, p1, Landroidx/media3/exoplayer/source/chunk/f;->e:I

    .line 52
    iget-object v7, p1, Landroidx/media3/exoplayer/source/chunk/f;->f:Ljava/lang/Object;

    .line 54
    iget-wide v8, p1, Landroidx/media3/exoplayer/source/chunk/f;->g:J

    .line 56
    iget-wide v10, p1, Landroidx/media3/exoplayer/source/chunk/f;->h:J

    .line 58
    invoke-virtual/range {v1 .. v11}, Landroidx/media3/exoplayer/source/a1$a;->m(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 61
    if-nez p6, :cond_2

    .line 63
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/chunk/i;->M()Z

    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_0

    .line 69
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/chunk/i;->X()V

    .line 72
    goto :goto_0

    .line 73
    :cond_0
    instance-of p1, p1, Landroidx/media3/exoplayer/source/chunk/a;

    .line 75
    if-eqz p1, :cond_1

    .line 77
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 79
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 82
    move-result p1

    .line 83
    add-int/lit8 p1, p1, -0x1

    .line 85
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/chunk/i;->G(I)Landroidx/media3/exoplayer/source/chunk/a;

    .line 88
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 90
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 93
    move-result p1

    .line 94
    if-eqz p1, :cond_1

    .line 96
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->t:J

    .line 98
    iput-wide v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->s:J

    .line 100
    :cond_1
    :goto_0
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->f:Landroidx/media3/exoplayer/source/r1$a;

    .line 102
    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/r1$a;->m(Landroidx/media3/exoplayer/source/r1;)V

    .line 105
    :cond_2
    return-void
.end method

.method public R(Landroidx/media3/exoplayer/source/chunk/f;JJ)V
    .locals 13

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->p:Landroidx/media3/exoplayer/source/chunk/f;

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->e:Landroidx/media3/exoplayer/source/chunk/j;

    .line 6
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/chunk/j;->d(Landroidx/media3/exoplayer/source/chunk/f;)V

    .line 9
    new-instance v1, Landroidx/media3/exoplayer/source/c0;

    .line 11
    iget-wide v2, p1, Landroidx/media3/exoplayer/source/chunk/f;->a:J

    .line 13
    iget-object v4, p1, Landroidx/media3/exoplayer/source/chunk/f;->b:Landroidx/media3/datasource/v;

    .line 15
    iget-object v0, p1, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 17
    invoke-virtual {v0}, Landroidx/media3/datasource/k1;->v()Landroid/net/Uri;

    .line 20
    move-result-object v5

    .line 21
    iget-object v0, p1, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 23
    invoke-virtual {v0}, Landroidx/media3/datasource/k1;->w()Ljava/util/Map;

    .line 26
    move-result-object v6

    .line 27
    iget-object v0, p1, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 29
    invoke-virtual {v0}, Landroidx/media3/datasource/k1;->u()J

    .line 32
    move-result-wide v11

    .line 33
    move-wide v7, p2

    .line 34
    move-wide/from16 v9, p4

    .line 36
    invoke-direct/range {v1 .. v12}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 39
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->h:Landroidx/media3/exoplayer/upstream/m;

    .line 41
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    move-object v2, v1

    .line 45
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->g:Landroidx/media3/exoplayer/source/a1$a;

    .line 47
    iget v3, p1, Landroidx/media3/exoplayer/source/chunk/f;->c:I

    .line 49
    iget v4, p0, Landroidx/media3/exoplayer/source/chunk/i;->a:I

    .line 51
    iget-object v5, p1, Landroidx/media3/exoplayer/source/chunk/f;->d:Landroidx/media3/common/m0;

    .line 53
    iget v6, p1, Landroidx/media3/exoplayer/source/chunk/f;->e:I

    .line 55
    iget-object v7, p1, Landroidx/media3/exoplayer/source/chunk/f;->f:Ljava/lang/Object;

    .line 57
    iget-wide v8, p1, Landroidx/media3/exoplayer/source/chunk/f;->g:J

    .line 59
    iget-wide v10, p1, Landroidx/media3/exoplayer/source/chunk/f;->h:J

    .line 61
    invoke-virtual/range {v1 .. v11}, Landroidx/media3/exoplayer/source/a1$a;->p(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 64
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->f:Landroidx/media3/exoplayer/source/r1$a;

    .line 66
    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/r1$a;->m(Landroidx/media3/exoplayer/source/r1;)V

    .line 69
    return-void
.end method

.method public S(Landroidx/media3/exoplayer/source/chunk/f;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;
    .locals 29

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    iget-object v2, v1, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 7
    invoke-virtual {v2}, Landroidx/media3/datasource/k1;->u()J

    .line 10
    move-result-wide v13

    .line 11
    instance-of v2, v1, Landroidx/media3/exoplayer/source/chunk/a;

    .line 13
    iget-object v3, v0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 15
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 18
    move-result v3

    .line 19
    const/4 v15, 0x1

    .line 20
    sub-int/2addr v3, v15

    .line 21
    const-wide/16 v4, 0x0

    .line 23
    cmp-long v4, v13, v4

    .line 25
    const/4 v5, 0x0

    .line 26
    if-eqz v4, :cond_1

    .line 28
    if-eqz v2, :cond_1

    .line 30
    invoke-direct {v0, v3}, Landroidx/media3/exoplayer/source/chunk/i;->K(I)Z

    .line 33
    move-result v4

    .line 34
    if-nez v4, :cond_0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v4, v5

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :goto_0
    move v4, v15

    .line 40
    :goto_1
    new-instance v17, Landroidx/media3/exoplayer/source/c0;

    .line 42
    move v7, v4

    .line 43
    move v6, v5

    .line 44
    iget-wide v4, v1, Landroidx/media3/exoplayer/source/chunk/f;->a:J

    .line 46
    move v8, v6

    .line 47
    iget-object v6, v1, Landroidx/media3/exoplayer/source/chunk/f;->b:Landroidx/media3/datasource/v;

    .line 49
    iget-object v9, v1, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 51
    invoke-virtual {v9}, Landroidx/media3/datasource/k1;->v()Landroid/net/Uri;

    .line 54
    move-result-object v9

    .line 55
    iget-object v10, v1, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 57
    invoke-virtual {v10}, Landroidx/media3/datasource/k1;->w()Ljava/util/Map;

    .line 60
    move-result-object v10

    .line 61
    move-wide/from16 v11, p4

    .line 63
    move v15, v3

    .line 64
    move-object v8, v10

    .line 65
    move-object/from16 v3, v17

    .line 67
    move/from16 v17, v2

    .line 69
    move v2, v7

    .line 70
    move-object v7, v9

    .line 71
    move-wide/from16 v9, p2

    .line 73
    invoke-direct/range {v3 .. v14}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 76
    new-instance v4, Landroidx/media3/exoplayer/source/g0;

    .line 78
    iget v5, v1, Landroidx/media3/exoplayer/source/chunk/f;->c:I

    .line 80
    iget v6, v0, Landroidx/media3/exoplayer/source/chunk/i;->a:I

    .line 82
    iget-object v7, v1, Landroidx/media3/exoplayer/source/chunk/f;->d:Landroidx/media3/common/m0;

    .line 84
    iget v8, v1, Landroidx/media3/exoplayer/source/chunk/f;->e:I

    .line 86
    iget-object v9, v1, Landroidx/media3/exoplayer/source/chunk/f;->f:Ljava/lang/Object;

    .line 88
    iget-wide v10, v1, Landroidx/media3/exoplayer/source/chunk/f;->g:J

    .line 90
    invoke-static {v10, v11}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 93
    move-result-wide v10

    .line 94
    iget-wide v12, v1, Landroidx/media3/exoplayer/source/chunk/f;->h:J

    .line 96
    invoke-static {v12, v13}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 99
    move-result-wide v12

    .line 100
    invoke-direct/range {v4 .. v13}, Landroidx/media3/exoplayer/source/g0;-><init>(IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 103
    new-instance v5, Landroidx/media3/exoplayer/upstream/m$d;

    .line 105
    move-object/from16 v6, p6

    .line 107
    move/from16 v7, p7

    .line 109
    invoke-direct {v5, v3, v4, v6, v7}, Landroidx/media3/exoplayer/upstream/m$d;-><init>(Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Ljava/io/IOException;I)V

    .line 112
    iget-object v4, v0, Landroidx/media3/exoplayer/source/chunk/i;->e:Landroidx/media3/exoplayer/source/chunk/j;

    .line 114
    iget-object v7, v0, Landroidx/media3/exoplayer/source/chunk/i;->h:Landroidx/media3/exoplayer/upstream/m;

    .line 116
    invoke-interface {v4, v1, v2, v5, v7}, Landroidx/media3/exoplayer/source/chunk/j;->a(Landroidx/media3/exoplayer/source/chunk/f;ZLandroidx/media3/exoplayer/upstream/m$d;Landroidx/media3/exoplayer/upstream/m;)Z

    .line 119
    move-result v4

    .line 120
    if-eqz v4, :cond_4

    .line 122
    if-eqz v2, :cond_3

    .line 124
    sget-object v2, Landroidx/media3/exoplayer/upstream/Loader;->k:Landroidx/media3/exoplayer/upstream/Loader$c;

    .line 126
    if-eqz v17, :cond_5

    .line 128
    invoke-direct {v0, v15}, Landroidx/media3/exoplayer/source/chunk/i;->G(I)Landroidx/media3/exoplayer/source/chunk/a;

    .line 131
    move-result-object v4

    .line 132
    if-ne v4, v1, :cond_2

    .line 134
    const/4 v15, 0x1

    .line 135
    goto :goto_2

    .line 136
    :cond_2
    const/4 v15, 0x0

    .line 137
    :goto_2
    invoke-static {v15}, Lcom/google/common/base/j0;->g0(Z)V

    .line 140
    iget-object v4, v0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 142
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 145
    move-result v4

    .line 146
    if-eqz v4, :cond_5

    .line 148
    iget-wide v8, v0, Landroidx/media3/exoplayer/source/chunk/i;->t:J

    .line 150
    iput-wide v8, v0, Landroidx/media3/exoplayer/source/chunk/i;->s:J

    .line 152
    goto :goto_3

    .line 153
    :cond_3
    const-string v2, "ChunkSampleStream"

    .line 155
    const-string v4, "Ignoring attempt to cancel non-cancelable load."

    .line 157
    invoke-static {v2, v4}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 160
    :cond_4
    const/4 v2, 0x0

    .line 161
    :cond_5
    :goto_3
    if-nez v2, :cond_7

    .line 163
    iget-object v2, v0, Landroidx/media3/exoplayer/source/chunk/i;->h:Landroidx/media3/exoplayer/upstream/m;

    .line 165
    invoke-interface {v2, v5}, Landroidx/media3/exoplayer/upstream/m;->c(Landroidx/media3/exoplayer/upstream/m$d;)J

    .line 168
    move-result-wide v4

    .line 169
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 174
    cmp-long v2, v4, v8

    .line 176
    if-eqz v2, :cond_6

    .line 178
    const/4 v8, 0x0

    .line 179
    invoke-static {v8, v4, v5}, Landroidx/media3/exoplayer/upstream/Loader;->i(ZJ)Landroidx/media3/exoplayer/upstream/Loader$c;

    .line 182
    move-result-object v2

    .line 183
    goto :goto_4

    .line 184
    :cond_6
    sget-object v2, Landroidx/media3/exoplayer/upstream/Loader;->l:Landroidx/media3/exoplayer/upstream/Loader$c;

    .line 186
    :cond_7
    :goto_4
    invoke-virtual {v2}, Landroidx/media3/exoplayer/upstream/Loader$c;->c()Z

    .line 189
    move-result v4

    .line 190
    xor-int/lit8 v28, v4, 0x1

    .line 192
    iget-object v5, v0, Landroidx/media3/exoplayer/source/chunk/i;->g:Landroidx/media3/exoplayer/source/a1$a;

    .line 194
    iget v8, v1, Landroidx/media3/exoplayer/source/chunk/f;->c:I

    .line 196
    iget v9, v0, Landroidx/media3/exoplayer/source/chunk/i;->a:I

    .line 198
    iget-object v10, v1, Landroidx/media3/exoplayer/source/chunk/f;->d:Landroidx/media3/common/m0;

    .line 200
    iget v11, v1, Landroidx/media3/exoplayer/source/chunk/f;->e:I

    .line 202
    iget-object v12, v1, Landroidx/media3/exoplayer/source/chunk/f;->f:Ljava/lang/Object;

    .line 204
    iget-wide v13, v1, Landroidx/media3/exoplayer/source/chunk/f;->g:J

    .line 206
    move/from16 v18, v8

    .line 208
    iget-wide v7, v1, Landroidx/media3/exoplayer/source/chunk/f;->h:J

    .line 210
    move-object/from16 v17, v3

    .line 212
    move-object/from16 v16, v5

    .line 214
    move-object/from16 v27, v6

    .line 216
    move-wide/from16 v25, v7

    .line 218
    move/from16 v19, v9

    .line 220
    move-object/from16 v20, v10

    .line 222
    move/from16 v21, v11

    .line 224
    move-object/from16 v22, v12

    .line 226
    move-wide/from16 v23, v13

    .line 228
    invoke-virtual/range {v16 .. v28}, Landroidx/media3/exoplayer/source/a1$a;->r(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    .line 231
    if-nez v4, :cond_8

    .line 233
    const/4 v1, 0x0

    .line 234
    iput-object v1, v0, Landroidx/media3/exoplayer/source/chunk/i;->p:Landroidx/media3/exoplayer/source/chunk/f;

    .line 236
    iget-object v1, v0, Landroidx/media3/exoplayer/source/chunk/i;->h:Landroidx/media3/exoplayer/upstream/m;

    .line 238
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 241
    iget-object v1, v0, Landroidx/media3/exoplayer/source/chunk/i;->f:Landroidx/media3/exoplayer/source/r1$a;

    .line 243
    invoke-interface {v1, v0}, Landroidx/media3/exoplayer/source/r1$a;->m(Landroidx/media3/exoplayer/source/r1;)V

    .line 246
    :cond_8
    return-object v2
.end method

.method public T(Landroidx/media3/exoplayer/source/chunk/f;JJI)V
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    if-nez p6, :cond_0

    .line 7
    new-instance v2, Landroidx/media3/exoplayer/source/c0;

    .line 9
    iget-wide v3, v1, Landroidx/media3/exoplayer/source/chunk/f;->a:J

    .line 11
    iget-object v5, v1, Landroidx/media3/exoplayer/source/chunk/f;->b:Landroidx/media3/datasource/v;

    .line 13
    move-wide/from16 v6, p2

    .line 15
    invoke-direct/range {v2 .. v7}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;J)V

    .line 18
    move-object v5, v2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v3, Landroidx/media3/exoplayer/source/c0;

    .line 22
    iget-wide v4, v1, Landroidx/media3/exoplayer/source/chunk/f;->a:J

    .line 24
    iget-object v6, v1, Landroidx/media3/exoplayer/source/chunk/f;->b:Landroidx/media3/datasource/v;

    .line 26
    iget-object v2, v1, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 28
    invoke-virtual {v2}, Landroidx/media3/datasource/k1;->v()Landroid/net/Uri;

    .line 31
    move-result-object v7

    .line 32
    iget-object v2, v1, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 34
    invoke-virtual {v2}, Landroidx/media3/datasource/k1;->w()Ljava/util/Map;

    .line 37
    move-result-object v8

    .line 38
    iget-object v2, v1, Landroidx/media3/exoplayer/source/chunk/f;->i:Landroidx/media3/datasource/k1;

    .line 40
    invoke-virtual {v2}, Landroidx/media3/datasource/k1;->u()J

    .line 43
    move-result-wide v13

    .line 44
    move-wide/from16 v9, p2

    .line 46
    move-wide/from16 v11, p4

    .line 48
    invoke-direct/range {v3 .. v14}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 51
    move-object v5, v3

    .line 52
    :goto_0
    iget-object v4, v0, Landroidx/media3/exoplayer/source/chunk/i;->g:Landroidx/media3/exoplayer/source/a1$a;

    .line 54
    iget v6, v1, Landroidx/media3/exoplayer/source/chunk/f;->c:I

    .line 56
    iget v7, v0, Landroidx/media3/exoplayer/source/chunk/i;->a:I

    .line 58
    iget-object v8, v1, Landroidx/media3/exoplayer/source/chunk/f;->d:Landroidx/media3/common/m0;

    .line 60
    iget v9, v1, Landroidx/media3/exoplayer/source/chunk/f;->e:I

    .line 62
    iget-object v10, v1, Landroidx/media3/exoplayer/source/chunk/f;->f:Ljava/lang/Object;

    .line 64
    iget-wide v11, v1, Landroidx/media3/exoplayer/source/chunk/f;->g:J

    .line 66
    iget-wide v13, v1, Landroidx/media3/exoplayer/source/chunk/f;->h:J

    .line 68
    move/from16 v15, p6

    .line 70
    invoke-virtual/range {v4 .. v15}, Landroidx/media3/exoplayer/source/a1$a;->x(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJI)V

    .line 73
    return-void
.end method

.method public V()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/chunk/i;->W(Landroidx/media3/exoplayer/source/chunk/i$b;)V

    .line 5
    return-void
.end method

.method public W(Landroidx/media3/exoplayer/source/chunk/i$b;)V
    .locals 3
    .param p1    # Landroidx/media3/exoplayer/source/chunk/i$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/chunk/i$b<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->r:Landroidx/media3/exoplayer/source/chunk/i$b;

    .line 3
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 5
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/p1;->W()V

    .line 8
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->n:[Landroidx/media3/exoplayer/source/p1;

    .line 10
    array-length v0, p1

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    if-ge v1, v0, :cond_0

    .line 14
    aget-object v2, p1, v1

    .line 16
    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/p1;->W()V

    .line 19
    add-int/lit8 v1, v1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 24
    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/upstream/Loader;->m(Landroidx/media3/exoplayer/upstream/Loader$f;)V

    .line 27
    return-void
.end method

.method public Y(J)V
    .locals 8

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->t:J

    .line 3
    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->w:Z

    .line 6
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->x:Z

    .line 8
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/chunk/i;->M()Z

    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->s:J

    .line 16
    return-void

    .line 17
    :cond_0
    move v1, v0

    .line 18
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 20
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 23
    move-result v2

    .line 24
    if-ge v1, v2, :cond_3

    .line 26
    iget-object v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 28
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Landroidx/media3/exoplayer/source/chunk/a;

    .line 34
    iget-wide v3, v2, Landroidx/media3/exoplayer/source/chunk/f;->g:J

    .line 36
    cmp-long v3, v3, p1

    .line 38
    if-nez v3, :cond_1

    .line 40
    iget-wide v4, v2, Landroidx/media3/exoplayer/source/chunk/a;->k:J

    .line 42
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 47
    cmp-long v4, v4, v6

    .line 49
    if-nez v4, :cond_1

    .line 51
    goto :goto_2

    .line 52
    :cond_1
    if-lez v3, :cond_2

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_3
    :goto_1
    const/4 v2, 0x0

    .line 59
    :goto_2
    const/4 v1, 0x1

    .line 60
    if-eqz v2, :cond_4

    .line 62
    iget-object v3, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 64
    invoke-virtual {v2, v0}, Landroidx/media3/exoplayer/source/chunk/a;->i(I)I

    .line 67
    move-result v2

    .line 68
    invoke-virtual {v3, v2}, Landroidx/media3/exoplayer/source/p1;->d0(I)Z

    .line 71
    move-result v2

    .line 72
    goto :goto_5

    .line 73
    :cond_4
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/chunk/i;->g()J

    .line 76
    move-result-wide v2

    .line 77
    const-wide/high16 v4, -0x8000000000000000L

    .line 79
    cmp-long v4, v2, v4

    .line 81
    if-eqz v4, :cond_6

    .line 83
    cmp-long v2, p1, v2

    .line 85
    if-gez v2, :cond_5

    .line 87
    goto :goto_3

    .line 88
    :cond_5
    move v2, v0

    .line 89
    goto :goto_4

    .line 90
    :cond_6
    :goto_3
    move v2, v1

    .line 91
    :goto_4
    iget-object v3, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 93
    invoke-virtual {v3, p1, p2, v2}, Landroidx/media3/exoplayer/source/p1;->e0(JZ)Z

    .line 96
    move-result v2

    .line 97
    :goto_5
    if-eqz v2, :cond_7

    .line 99
    iget-object v3, p0, Landroidx/media3/exoplayer/source/chunk/i;->v:Landroidx/media3/exoplayer/source/chunk/a;

    .line 101
    if-eqz v3, :cond_7

    .line 103
    invoke-virtual {v3, v0}, Landroidx/media3/exoplayer/source/chunk/a;->i(I)I

    .line 106
    move-result v3

    .line 107
    iget-object v4, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 109
    invoke-virtual {v4}, Landroidx/media3/exoplayer/source/p1;->H()I

    .line 112
    move-result v4

    .line 113
    if-gt v3, v4, :cond_7

    .line 115
    move v2, v0

    .line 116
    :cond_7
    if-eqz v2, :cond_9

    .line 118
    iget-object v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 120
    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/p1;->H()I

    .line 123
    move-result v2

    .line 124
    invoke-direct {p0, v2, v0}, Landroidx/media3/exoplayer/source/chunk/i;->U(II)I

    .line 127
    move-result v2

    .line 128
    iput v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->u:I

    .line 130
    iget-object v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->n:[Landroidx/media3/exoplayer/source/p1;

    .line 132
    array-length v3, v2

    .line 133
    :goto_6
    if-ge v0, v3, :cond_8

    .line 135
    aget-object v4, v2, v0

    .line 137
    invoke-virtual {v4, p1, p2, v1}, Landroidx/media3/exoplayer/source/p1;->e0(JZ)Z

    .line 140
    add-int/lit8 v0, v0, 0x1

    .line 142
    goto :goto_6

    .line 143
    :cond_8
    return-void

    .line 144
    :cond_9
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->s:J

    .line 146
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->z:Z

    .line 148
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 150
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 153
    iput v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->u:I

    .line 155
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 157
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/Loader;->k()Z

    .line 160
    move-result p1

    .line 161
    if-eqz p1, :cond_b

    .line 163
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 165
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/p1;->u()V

    .line 168
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->n:[Landroidx/media3/exoplayer/source/p1;

    .line 170
    array-length p2, p1

    .line 171
    :goto_7
    if-ge v0, p2, :cond_a

    .line 173
    aget-object v1, p1, v0

    .line 175
    invoke-virtual {v1}, Landroidx/media3/exoplayer/source/p1;->u()V

    .line 178
    add-int/lit8 v0, v0, 0x1

    .line 180
    goto :goto_7

    .line 181
    :cond_a
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 183
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/Loader;->g()V

    .line 186
    return-void

    .line 187
    :cond_b
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 189
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/Loader;->h()V

    .line 192
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/chunk/i;->X()V

    .line 195
    return-void
.end method

.method public Z(JI)Landroidx/media3/exoplayer/source/chunk/i$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JI)",
            "Landroidx/media3/exoplayer/source/chunk/i<",
            "TT;>.a;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->n:[Landroidx/media3/exoplayer/source/p1;

    .line 4
    array-length v1, v1

    .line 5
    if-ge v0, v1, :cond_1

    .line 7
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->b:[I

    .line 9
    aget v1, v1, v0

    .line 11
    if-ne v1, p3, :cond_0

    .line 13
    iget-object p3, p0, Landroidx/media3/exoplayer/source/chunk/i;->d:[Z

    .line 15
    aget-boolean p3, p3, v0

    .line 17
    const/4 v1, 0x1

    .line 18
    xor-int/2addr p3, v1

    .line 19
    invoke-static {p3}, Lcom/google/common/base/j0;->g0(Z)V

    .line 22
    iget-object p3, p0, Landroidx/media3/exoplayer/source/chunk/i;->d:[Z

    .line 24
    aput-boolean v1, p3, v0

    .line 26
    iget-object p3, p0, Landroidx/media3/exoplayer/source/chunk/i;->n:[Landroidx/media3/exoplayer/source/p1;

    .line 28
    aget-object p3, p3, v0

    .line 30
    invoke-virtual {p3, p1, p2, v1}, Landroidx/media3/exoplayer/source/p1;->e0(JZ)Z

    .line 33
    new-instance p1, Landroidx/media3/exoplayer/source/chunk/i$a;

    .line 35
    iget-object p2, p0, Landroidx/media3/exoplayer/source/chunk/i;->n:[Landroidx/media3/exoplayer/source/p1;

    .line 37
    aget-object p2, p2, v0

    .line 39
    invoke-direct {p1, p0, p0, p2, v0}, Landroidx/media3/exoplayer/source/chunk/i$a;-><init>(Landroidx/media3/exoplayer/source/chunk/i;Landroidx/media3/exoplayer/source/chunk/i;Landroidx/media3/exoplayer/source/p1;I)V

    .line 42
    return-object p1

    .line 43
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 48
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 51
    throw p1
.end method

.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->k()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public a0(J)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/source/p1;->f0(J)V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->n:[Landroidx/media3/exoplayer/source/p1;

    .line 8
    array-length v1, v0

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v1, :cond_0

    .line 12
    aget-object v3, v0, v2

    .line 14
    invoke-virtual {v3, p1, p2}, Landroidx/media3/exoplayer/source/p1;->f0(J)V

    .line 17
    add-int/lit8 v2, v2, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-void
.end method

.method public b()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->b()V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 8
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/p1;->S()V

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 13
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->k()Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->e:Landroidx/media3/exoplayer/source/chunk/j;

    .line 21
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/chunk/j;->b()V

    .line 24
    :cond_0
    return-void
.end method

.method public b0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->y:Z

    .line 3
    return-void
.end method

.method public c(JLandroidx/media3/exoplayer/o5;)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->e:Landroidx/media3/exoplayer/source/chunk/j;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/source/chunk/j;->c(JLandroidx/media3/exoplayer/o5;)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public d()J
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->z:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const-wide/high16 v0, -0x8000000000000000L

    .line 7
    return-wide v0

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/chunk/i;->M()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->s:J

    .line 16
    return-wide v0

    .line 17
    :cond_1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->t:J

    .line 19
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/chunk/i;->J()Landroidx/media3/exoplayer/source/chunk/a;

    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/chunk/n;->h()Z

    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_2

    .line 29
    goto :goto_0

    .line 30
    :cond_2
    iget-object v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 32
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 35
    move-result v2

    .line 36
    const/4 v3, 0x1

    .line 37
    if-le v2, v3, :cond_3

    .line 39
    iget-object v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 41
    const/4 v3, 0x2

    .line 42
    invoke-static {v2, v3}, Landroidx/compose/runtime/l2;->a(Ljava/util/ArrayList;I)Ljava/lang/Object;

    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Landroidx/media3/exoplayer/source/chunk/a;

    .line 48
    goto :goto_0

    .line 49
    :cond_3
    const/4 v2, 0x0

    .line 50
    :goto_0
    if-eqz v2, :cond_4

    .line 52
    iget-wide v2, v2, Landroidx/media3/exoplayer/source/chunk/f;->h:J

    .line 54
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 57
    move-result-wide v0

    .line 58
    :cond_4
    iget-object v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 60
    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/p1;->E()J

    .line 63
    move-result-wide v2

    .line 64
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 67
    move-result-wide v0

    .line 68
    return-wide v0
.end method

.method public e(J)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_4

    .line 9
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/chunk/i;->M()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 18
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->k()Z

    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x1

    .line 23
    if-eqz v0, :cond_2

    .line 25
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->p:Landroidx/media3/exoplayer/source/chunk/f;

    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    instance-of v2, v0, Landroidx/media3/exoplayer/source/chunk/a;

    .line 32
    if-eqz v2, :cond_1

    .line 34
    iget-object v3, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 36
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 39
    move-result v3

    .line 40
    sub-int/2addr v3, v1

    .line 41
    invoke-direct {p0, v3}, Landroidx/media3/exoplayer/source/chunk/i;->K(I)Z

    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_1

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->e:Landroidx/media3/exoplayer/source/chunk/j;

    .line 50
    iget-object v3, p0, Landroidx/media3/exoplayer/source/chunk/i;->l:Ljava/util/List;

    .line 52
    invoke-interface {v1, p1, p2, v0, v3}, Landroidx/media3/exoplayer/source/chunk/j;->i(JLandroidx/media3/exoplayer/source/chunk/f;Ljava/util/List;)Z

    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_4

    .line 58
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 60
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/Loader;->g()V

    .line 63
    if-eqz v2, :cond_4

    .line 65
    check-cast v0, Landroidx/media3/exoplayer/source/chunk/a;

    .line 67
    iput-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->v:Landroidx/media3/exoplayer/source/chunk/a;

    .line 69
    return-void

    .line 70
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->e:Landroidx/media3/exoplayer/source/chunk/j;

    .line 72
    iget-object v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->l:Ljava/util/List;

    .line 74
    invoke-interface {v0, p1, p2, v2}, Landroidx/media3/exoplayer/source/chunk/j;->g(JLjava/util/List;)I

    .line 77
    move-result p1

    .line 78
    iget-object p2, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 80
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 83
    move-result p2

    .line 84
    if-ge p1, p2, :cond_3

    .line 86
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/chunk/i;->F(I)V

    .line 89
    :cond_3
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 91
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/p1;->N()Z

    .line 94
    move-result p1

    .line 95
    if-eqz p1, :cond_4

    .line 97
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->z:Z

    .line 99
    :cond_4
    :goto_0
    return-void
.end method

.method public f(Landroidx/media3/exoplayer/w3;)Z
    .locals 11

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->z:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_9

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 8
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->k()Z

    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_9

    .line 14
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 16
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 22
    goto/16 :goto_4

    .line 24
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/chunk/i;->M()Z

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 30
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 32
    iget-wide v3, p0, Landroidx/media3/exoplayer/source/chunk/i;->s:J

    .line 34
    :goto_0
    move-object v9, v2

    .line 35
    move-wide v7, v3

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    iget-object v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->l:Ljava/util/List;

    .line 39
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/chunk/i;->J()Landroidx/media3/exoplayer/source/chunk/a;

    .line 42
    move-result-object v3

    .line 43
    iget-wide v3, v3, Landroidx/media3/exoplayer/source/chunk/f;->h:J

    .line 45
    goto :goto_0

    .line 46
    :goto_1
    iget-object v5, p0, Landroidx/media3/exoplayer/source/chunk/i;->e:Landroidx/media3/exoplayer/source/chunk/j;

    .line 48
    iget-object v10, p0, Landroidx/media3/exoplayer/source/chunk/i;->j:Landroidx/media3/exoplayer/source/chunk/h;

    .line 50
    move-object v6, p1

    .line 51
    invoke-interface/range {v5 .. v10}, Landroidx/media3/exoplayer/source/chunk/j;->e(Landroidx/media3/exoplayer/w3;JLjava/util/List;Landroidx/media3/exoplayer/source/chunk/h;)V

    .line 54
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->j:Landroidx/media3/exoplayer/source/chunk/h;

    .line 56
    iget-boolean v2, p1, Landroidx/media3/exoplayer/source/chunk/h;->b:Z

    .line 58
    iget-object v3, p1, Landroidx/media3/exoplayer/source/chunk/h;->a:Landroidx/media3/exoplayer/source/chunk/f;

    .line 60
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/chunk/h;->a()V

    .line 63
    const/4 p1, 0x1

    .line 64
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 69
    if-eqz v2, :cond_2

    .line 71
    iput-wide v4, p0, Landroidx/media3/exoplayer/source/chunk/i;->s:J

    .line 73
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->z:Z

    .line 75
    return p1

    .line 76
    :cond_2
    if-nez v3, :cond_3

    .line 78
    goto :goto_4

    .line 79
    :cond_3
    iput-object v3, p0, Landroidx/media3/exoplayer/source/chunk/i;->p:Landroidx/media3/exoplayer/source/chunk/f;

    .line 81
    instance-of v2, v3, Landroidx/media3/exoplayer/source/chunk/a;

    .line 83
    if-eqz v2, :cond_7

    .line 85
    move-object v2, v3

    .line 86
    check-cast v2, Landroidx/media3/exoplayer/source/chunk/a;

    .line 88
    if-eqz v0, :cond_6

    .line 90
    iget-wide v6, v2, Landroidx/media3/exoplayer/source/chunk/f;->g:J

    .line 92
    iget-wide v8, p0, Landroidx/media3/exoplayer/source/chunk/i;->s:J

    .line 94
    cmp-long v0, v6, v8

    .line 96
    if-gez v0, :cond_5

    .line 98
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 100
    invoke-virtual {v0, v8, v9}, Landroidx/media3/exoplayer/source/p1;->h0(J)V

    .line 103
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->n:[Landroidx/media3/exoplayer/source/p1;

    .line 105
    array-length v6, v0

    .line 106
    move v7, v1

    .line 107
    :goto_2
    if-ge v7, v6, :cond_4

    .line 109
    aget-object v8, v0, v7

    .line 111
    iget-wide v9, p0, Landroidx/media3/exoplayer/source/chunk/i;->s:J

    .line 113
    invoke-virtual {v8, v9, v10}, Landroidx/media3/exoplayer/source/p1;->h0(J)V

    .line 116
    add-int/lit8 v7, v7, 0x1

    .line 118
    goto :goto_2

    .line 119
    :cond_4
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->w:Z

    .line 121
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->x:Z

    .line 123
    :cond_5
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->w:Z

    .line 125
    iput-wide v4, p0, Landroidx/media3/exoplayer/source/chunk/i;->s:J

    .line 127
    :cond_6
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->o:Landroidx/media3/exoplayer/source/chunk/c;

    .line 129
    invoke-virtual {v2, v0}, Landroidx/media3/exoplayer/source/chunk/a;->k(Landroidx/media3/exoplayer/source/chunk/c;)V

    .line 132
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->k:Ljava/util/ArrayList;

    .line 134
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 137
    goto :goto_3

    .line 138
    :cond_7
    instance-of v0, v3, Landroidx/media3/exoplayer/source/chunk/m;

    .line 140
    if-eqz v0, :cond_8

    .line 142
    move-object v0, v3

    .line 143
    check-cast v0, Landroidx/media3/exoplayer/source/chunk/m;

    .line 145
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->o:Landroidx/media3/exoplayer/source/chunk/c;

    .line 147
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/chunk/m;->h(Landroidx/media3/exoplayer/source/chunk/g$b;)V

    .line 150
    :cond_8
    :goto_3
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 152
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->h:Landroidx/media3/exoplayer/upstream/m;

    .line 154
    iget v2, v3, Landroidx/media3/exoplayer/source/chunk/f;->c:I

    .line 156
    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/upstream/m;->d(I)I

    .line 159
    move-result v1

    .line 160
    invoke-virtual {v0, v3, p0, v1}, Landroidx/media3/exoplayer/upstream/Loader;->n(Landroidx/media3/exoplayer/upstream/Loader$e;Landroidx/media3/exoplayer/upstream/Loader$b;I)J

    .line 163
    return p1

    .line 164
    :cond_9
    :goto_4
    return v1
.end method

.method public g()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/chunk/i;->M()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->s:J

    .line 9
    return-wide v0

    .line 10
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->z:Z

    .line 12
    if-eqz v0, :cond_1

    .line 14
    const-wide/high16 v0, -0x8000000000000000L

    .line 16
    return-wide v0

    .line 17
    :cond_1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/chunk/i;->J()Landroidx/media3/exoplayer/source/chunk/a;

    .line 20
    move-result-object v0

    .line 21
    iget-wide v0, v0, Landroidx/media3/exoplayer/source/chunk/f;->h:J

    .line 23
    return-wide v0
.end method

.method public bridge synthetic h(Landroidx/media3/exoplayer/upstream/Loader$e;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/source/chunk/f;

    .line 3
    invoke-virtual/range {p0 .. p7}, Landroidx/media3/exoplayer/source/chunk/i;->S(Landroidx/media3/exoplayer/source/chunk/f;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public isReady()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/chunk/i;->M()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 9
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->z:Z

    .line 11
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/p1;->Q(Z)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public m()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/p1;->Y()V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->n:[Landroidx/media3/exoplayer/source/p1;

    .line 8
    array-length v1, v0

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v1, :cond_0

    .line 12
    aget-object v3, v0, v2

    .line 14
    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/p1;->Y()V

    .line 17
    add-int/lit8 v2, v2, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->e:Landroidx/media3/exoplayer/source/chunk/j;

    .line 22
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/chunk/j;->release()V

    .line 25
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->r:Landroidx/media3/exoplayer/source/chunk/i$b;

    .line 27
    if-eqz v0, :cond_1

    .line 29
    invoke-interface {v0, p0}, Landroidx/media3/exoplayer/source/chunk/i$b;->b(Landroidx/media3/exoplayer/source/chunk/i;)V

    .line 32
    :cond_1
    return-void
.end method

.method public bridge synthetic n(Landroidx/media3/exoplayer/upstream/Loader$e;JJI)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/source/chunk/f;

    .line 3
    invoke-virtual/range {p0 .. p6}, Landroidx/media3/exoplayer/source/chunk/i;->T(Landroidx/media3/exoplayer/source/chunk/f;JJI)V

    .line 6
    return-void
.end method

.method public o(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/chunk/i;->M()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 7
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/chunk/i;->N()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_2

    .line 13
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->y:Z

    .line 15
    if-eqz v0, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->v:Landroidx/media3/exoplayer/source/chunk/a;

    .line 20
    if-eqz v0, :cond_1

    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/chunk/a;->i(I)I

    .line 26
    move-result v0

    .line 27
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 29
    invoke-virtual {v1}, Landroidx/media3/exoplayer/source/p1;->H()I

    .line 32
    move-result v1

    .line 33
    if-gt v0, v1, :cond_1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/chunk/i;->O()V

    .line 39
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 41
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->z:Z

    .line 43
    invoke-virtual {v0, p1, p2, p3, v1}, Landroidx/media3/exoplayer/source/p1;->X(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;IZ)I

    .line 46
    move-result p1

    .line 47
    return p1

    .line 48
    :cond_2
    :goto_0
    const/4 p1, -0x3

    .line 49
    return p1
.end method

.method public bridge synthetic q(Landroidx/media3/exoplayer/upstream/Loader$e;JJZ)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/source/chunk/f;

    .line 3
    invoke-virtual/range {p0 .. p6}, Landroidx/media3/exoplayer/source/chunk/i;->Q(Landroidx/media3/exoplayer/source/chunk/f;JJZ)V

    .line 6
    return-void
.end method

.method public r(J)I
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/chunk/i;->M()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_2

    .line 8
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/chunk/i;->N()Z

    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_2

    .line 14
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->y:Z

    .line 16
    if-eqz v0, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 21
    iget-boolean v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->z:Z

    .line 23
    invoke-virtual {v0, p1, p2, v2}, Landroidx/media3/exoplayer/source/p1;->J(JZ)I

    .line 26
    move-result p1

    .line 27
    iget-object p2, p0, Landroidx/media3/exoplayer/source/chunk/i;->v:Landroidx/media3/exoplayer/source/chunk/a;

    .line 29
    if-eqz p2, :cond_1

    .line 31
    invoke-virtual {p2, v1}, Landroidx/media3/exoplayer/source/chunk/a;->i(I)I

    .line 34
    move-result p2

    .line 35
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 37
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/p1;->H()I

    .line 40
    move-result v0

    .line 41
    sub-int/2addr p2, v0

    .line 42
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 45
    move-result p1

    .line 46
    :cond_1
    iget-object p2, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 48
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/source/p1;->k0(I)V

    .line 51
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/chunk/i;->O()V

    .line 54
    return p1

    .line 55
    :cond_2
    :goto_0
    return v1
.end method

.method public bridge synthetic w(Landroidx/media3/exoplayer/upstream/Loader$e;JJ)V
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
    check-cast p1, Landroidx/media3/exoplayer/source/chunk/f;

    .line 3
    invoke-virtual/range {p0 .. p5}, Landroidx/media3/exoplayer/source/chunk/i;->R(Landroidx/media3/exoplayer/source/chunk/f;JJ)V

    .line 6
    return-void
.end method

.method public x(JZ)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/chunk/i;->M()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 10
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/p1;->C()I

    .line 13
    move-result v0

    .line 14
    iget-object v1, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 16
    const/4 v2, 0x1

    .line 17
    invoke-virtual {v1, p1, p2, p3, v2}, Landroidx/media3/exoplayer/source/p1;->t(JZZ)V

    .line 20
    iget-object p1, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 22
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/p1;->C()I

    .line 25
    move-result p1

    .line 26
    if-le p1, v0, :cond_1

    .line 28
    iget-object p2, p0, Landroidx/media3/exoplayer/source/chunk/i;->m:Landroidx/media3/exoplayer/source/p1;

    .line 30
    invoke-virtual {p2}, Landroidx/media3/exoplayer/source/p1;->D()J

    .line 33
    move-result-wide v0

    .line 34
    const/4 p2, 0x0

    .line 35
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/source/chunk/i;->n:[Landroidx/media3/exoplayer/source/p1;

    .line 37
    array-length v3, v2

    .line 38
    if-ge p2, v3, :cond_1

    .line 40
    aget-object v2, v2, p2

    .line 42
    iget-object v3, p0, Landroidx/media3/exoplayer/source/chunk/i;->d:[Z

    .line 44
    aget-boolean v3, v3, p2

    .line 46
    invoke-virtual {v2, v0, v1, p3, v3}, Landroidx/media3/exoplayer/source/p1;->t(JZZ)V

    .line 49
    add-int/lit8 p2, p2, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/chunk/i;->E(I)V

    .line 55
    return-void
.end method
