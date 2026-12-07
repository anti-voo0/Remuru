.class final Landroidx/media3/exoplayer/source/preload/w0;
.super Ljava/lang/Object;
.source "PreloadMediaPeriod.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/r0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/preload/w0$b;
    }
.end annotation


# instance fields
.field public final a:Landroidx/media3/exoplayer/source/r0;

.field public b:Z

.field private c:Z

.field private d:Landroidx/media3/exoplayer/source/r0$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e:Landroidx/media3/exoplayer/source/preload/w0$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/r0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 6
    return-void
.end method

.method static synthetic b(Landroidx/media3/exoplayer/source/preload/w0;)Landroidx/media3/exoplayer/source/r0$a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/w0;->d:Landroidx/media3/exoplayer/source/r0$a;

    .line 3
    return-object p0
.end method

.method private static h(Landroidx/media3/exoplayer/trackselection/v;Landroidx/media3/exoplayer/trackselection/v;)Z
    .locals 4

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/trackselection/b0;->i()Landroidx/media3/common/q4;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1}, Landroidx/media3/exoplayer/trackselection/b0;->i()Landroidx/media3/common/q4;

    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_3

    .line 16
    invoke-interface {p0}, Landroidx/media3/exoplayer/trackselection/b0;->length()I

    .line 19
    move-result v0

    .line 20
    invoke-interface {p1}, Landroidx/media3/exoplayer/trackselection/b0;->length()I

    .line 23
    move-result v2

    .line 24
    if-eq v0, v2, :cond_0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    move v0, v1

    .line 28
    :goto_0
    invoke-interface {p0}, Landroidx/media3/exoplayer/trackselection/b0;->length()I

    .line 31
    move-result v2

    .line 32
    if-ge v0, v2, :cond_2

    .line 34
    invoke-interface {p0, v0}, Landroidx/media3/exoplayer/trackselection/b0;->d(I)I

    .line 37
    move-result v2

    .line 38
    invoke-interface {p1, v0}, Landroidx/media3/exoplayer/trackselection/b0;->d(I)I

    .line 41
    move-result v3

    .line 42
    if-eq v2, v3, :cond_1

    .line 44
    return v1

    .line 45
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const/4 p0, 0x1

    .line 49
    return p0

    .line 50
    :cond_3
    :goto_1
    return v1
.end method

.method private static n([Landroidx/media3/exoplayer/trackselection/v;Landroidx/media3/exoplayer/source/preload/w0$b;)Z
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget-object v0, p1, Landroidx/media3/exoplayer/source/preload/w0$b;->a:[Landroidx/media3/exoplayer/trackselection/v;

    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    move v3, v2

    .line 9
    :goto_0
    array-length v4, p0

    .line 10
    if-ge v2, v4, :cond_6

    .line 12
    aget-object v4, p0, v2

    .line 14
    aget-object v5, v0, v2

    .line 16
    if-nez v4, :cond_0

    .line 18
    if-nez v5, :cond_0

    .line 20
    goto :goto_3

    .line 21
    :cond_0
    iget-object v6, p1, Landroidx/media3/exoplayer/source/preload/w0$b;->b:[Z

    .line 23
    aput-boolean v1, v6, v2

    .line 25
    const/4 v6, 0x1

    .line 26
    if-nez v4, :cond_1

    .line 28
    iget-object v3, p1, Landroidx/media3/exoplayer/source/preload/w0$b;->a:[Landroidx/media3/exoplayer/trackselection/v;

    .line 30
    const/4 v4, 0x0

    .line 31
    aput-object v4, v3, v2

    .line 33
    :goto_1
    move v3, v6

    .line 34
    goto :goto_3

    .line 35
    :cond_1
    if-nez v5, :cond_2

    .line 37
    iget-object v3, p1, Landroidx/media3/exoplayer/source/preload/w0$b;->a:[Landroidx/media3/exoplayer/trackselection/v;

    .line 39
    aput-object v4, v3, v2

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    invoke-static {v4, v5}, Landroidx/media3/exoplayer/source/preload/w0;->h(Landroidx/media3/exoplayer/trackselection/v;Landroidx/media3/exoplayer/trackselection/v;)Z

    .line 45
    move-result v7

    .line 46
    if-nez v7, :cond_3

    .line 48
    iget-object v3, p1, Landroidx/media3/exoplayer/source/preload/w0$b;->a:[Landroidx/media3/exoplayer/trackselection/v;

    .line 50
    aput-object v4, v3, v2

    .line 52
    goto :goto_1

    .line 53
    :cond_3
    invoke-interface {v4}, Landroidx/media3/exoplayer/trackselection/b0;->i()Landroidx/media3/common/q4;

    .line 56
    move-result-object v7

    .line 57
    iget v7, v7, Landroidx/media3/common/q4;->c:I

    .line 59
    const/4 v8, 0x2

    .line 60
    if-eq v7, v8, :cond_5

    .line 62
    invoke-interface {v4}, Landroidx/media3/exoplayer/trackselection/b0;->i()Landroidx/media3/common/q4;

    .line 65
    move-result-object v7

    .line 66
    iget v7, v7, Landroidx/media3/common/q4;->c:I

    .line 68
    if-eq v7, v6, :cond_5

    .line 70
    invoke-interface {v4}, Landroidx/media3/exoplayer/trackselection/v;->m()I

    .line 73
    move-result v7

    .line 74
    invoke-interface {v5}, Landroidx/media3/exoplayer/trackselection/v;->m()I

    .line 77
    move-result v5

    .line 78
    if-ne v7, v5, :cond_4

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    iget-object v3, p1, Landroidx/media3/exoplayer/source/preload/w0$b;->a:[Landroidx/media3/exoplayer/trackselection/v;

    .line 83
    aput-object v4, v3, v2

    .line 85
    goto :goto_1

    .line 86
    :cond_5
    :goto_2
    iget-object v4, p1, Landroidx/media3/exoplayer/source/preload/w0$b;->b:[Z

    .line 88
    aput-boolean v6, v4, v2

    .line 90
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 92
    goto :goto_0

    .line 93
    :cond_6
    return v3
.end method

.method private q(J)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->c:Z

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 6
    new-instance v1, Landroidx/media3/exoplayer/source/preload/w0$a;

    .line 8
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/source/preload/w0$a;-><init>(Landroidx/media3/exoplayer/source/preload/w0;)V

    .line 11
    invoke-interface {v0, v1, p1, p2}, Landroidx/media3/exoplayer/source/r0;->v(Landroidx/media3/exoplayer/source/r0$a;J)V

    .line 14
    return-void
.end method

.method private t([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;[ZJ)J
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->e:Landroidx/media3/exoplayer/source/preload/w0$b;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 7
    move-object v1, p1

    .line 8
    move-object v2, p2

    .line 9
    move-object/from16 v3, p3

    .line 11
    move-object/from16 v4, p4

    .line 13
    move-wide/from16 v5, p5

    .line 15
    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/source/r0;->s([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;[ZJ)J

    .line 18
    move-result-wide p1

    .line 19
    return-wide p1

    .line 20
    :cond_0
    move-object/from16 v3, p3

    .line 22
    array-length v1, v3

    .line 23
    iget-object v0, v0, Landroidx/media3/exoplayer/source/preload/w0$b;->c:[Landroidx/media3/exoplayer/source/q1;

    .line 25
    array-length v0, v0

    .line 26
    const/4 v2, 0x1

    .line 27
    const/4 v4, 0x0

    .line 28
    if-ne v1, v0, :cond_1

    .line 30
    move v0, v2

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    move v0, v4

    .line 33
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 36
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->e:Landroidx/media3/exoplayer/source/preload/w0$b;

    .line 38
    iget-wide v5, v0, Landroidx/media3/exoplayer/source/preload/w0$b;->e:J

    .line 40
    cmp-long v1, p5, v5

    .line 42
    const/4 v5, 0x0

    .line 43
    if-eqz v1, :cond_4

    .line 45
    move v0, v4

    .line 46
    :goto_1
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/w0;->e:Landroidx/media3/exoplayer/source/preload/w0$b;

    .line 48
    iget-object v1, v1, Landroidx/media3/exoplayer/source/preload/w0$b;->c:[Landroidx/media3/exoplayer/source/q1;

    .line 50
    array-length v2, v1

    .line 51
    if-ge v0, v2, :cond_3

    .line 53
    aget-object v1, v1, v0

    .line 55
    if-eqz v1, :cond_2

    .line 57
    aput-object v1, v3, v0

    .line 59
    aput-boolean v4, p2, v0

    .line 61
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    iput-object v5, p0, Landroidx/media3/exoplayer/source/preload/w0;->e:Landroidx/media3/exoplayer/source/preload/w0$b;

    .line 66
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 68
    move-object v1, p1

    .line 69
    move-object v2, p2

    .line 70
    move-object/from16 v4, p4

    .line 72
    move-wide/from16 v5, p5

    .line 74
    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/source/r0;->s([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;[ZJ)J

    .line 77
    move-result-wide p1

    .line 78
    return-wide p1

    .line 79
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    iget-wide v6, v0, Landroidx/media3/exoplayer/source/preload/w0$b;->e:J

    .line 84
    iget-object p2, v0, Landroidx/media3/exoplayer/source/preload/w0$b;->d:[Z

    .line 86
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/source/preload/w0;->n([Landroidx/media3/exoplayer/trackselection/v;Landroidx/media3/exoplayer/source/preload/w0$b;)Z

    .line 89
    move-result p1

    .line 90
    if-eqz p1, :cond_7

    .line 92
    array-length p1, p2

    .line 93
    new-array v10, p1, [Z

    .line 95
    iget-object v6, p0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 97
    iget-object v7, v0, Landroidx/media3/exoplayer/source/preload/w0$b;->a:[Landroidx/media3/exoplayer/trackselection/v;

    .line 99
    iget-object v8, v0, Landroidx/media3/exoplayer/source/preload/w0$b;->b:[Z

    .line 101
    iget-object v9, v0, Landroidx/media3/exoplayer/source/preload/w0$b;->c:[Landroidx/media3/exoplayer/source/q1;

    .line 103
    iget-wide v11, v0, Landroidx/media3/exoplayer/source/preload/w0$b;->e:J

    .line 105
    invoke-interface/range {v6 .. v12}, Landroidx/media3/exoplayer/source/r0;->s([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;[ZJ)J

    .line 108
    move-result-wide v6

    .line 109
    move p1, v4

    .line 110
    :goto_2
    iget-object p2, v0, Landroidx/media3/exoplayer/source/preload/w0$b;->b:[Z

    .line 112
    array-length v1, p2

    .line 113
    if-ge p1, v1, :cond_6

    .line 115
    aget-boolean p2, p2, p1

    .line 117
    if-eqz p2, :cond_5

    .line 119
    aput-boolean v2, v10, p1

    .line 121
    :cond_5
    add-int/lit8 p1, p1, 0x1

    .line 123
    goto :goto_2

    .line 124
    :cond_6
    move-object p2, v10

    .line 125
    :cond_7
    iget-object p1, v0, Landroidx/media3/exoplayer/source/preload/w0$b;->c:[Landroidx/media3/exoplayer/source/q1;

    .line 127
    array-length v0, p1

    .line 128
    invoke-static {p1, v4, v3, v4, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 131
    array-length p1, p2

    .line 132
    move-object/from16 v0, p4

    .line 134
    invoke-static {p2, v4, v0, v4, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 137
    iput-object v5, p0, Landroidx/media3/exoplayer/source/preload/w0;->e:Landroidx/media3/exoplayer/source/preload/w0$b;

    .line 139
    return-wide v6
.end method


# virtual methods
.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->a()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public c(JLandroidx/media3/exoplayer/o5;)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/source/r0;->c(JLandroidx/media3/exoplayer/o5;)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public d()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->d()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public e(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/r0;->e(J)V

    .line 6
    return-void
.end method

.method public f(Landroidx/media3/exoplayer/w3;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/r0;->f(Landroidx/media3/exoplayer/w3;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public g()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->g()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public i(Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/trackselection/v;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/media3/common/StreamKey;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/r0;->i(Ljava/util/List;)Ljava/util/List;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public j(J)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/r0;->j(J)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public k()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->k()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public l(J)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/source/r0;->l(J)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public m()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->b:Z

    .line 3
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->e:Landroidx/media3/exoplayer/source/preload/w0$b;

    .line 8
    if-eqz v0, :cond_1

    .line 10
    iget-object v0, v0, Landroidx/media3/exoplayer/source/preload/w0$b;->c:[Landroidx/media3/exoplayer/source/q1;

    .line 12
    array-length v1, v0

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    if-ge v2, v1, :cond_1

    .line 16
    aget-object v3, v0, v2

    .line 18
    if-eqz v3, :cond_0

    .line 20
    invoke-interface {v3}, Landroidx/media3/exoplayer/source/q1;->b()V

    .line 23
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    return-void
.end method

.method public o(Landroidx/media3/exoplayer/source/r0$a;J)V
    .locals 1

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/w0;->d:Landroidx/media3/exoplayer/source/r0$a;

    .line 3
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->b:Z

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/r0$a;->h(Landroidx/media3/exoplayer/source/r0;)V

    .line 10
    :cond_0
    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/preload/w0;->c:Z

    .line 12
    if-nez p1, :cond_1

    .line 14
    invoke-direct {p0, p2, p3}, Landroidx/media3/exoplayer/source/preload/w0;->q(J)V

    .line 17
    :cond_1
    return-void
.end method

.method public p()Landroidx/media3/exoplayer/source/f2;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->p()Landroidx/media3/exoplayer/source/f2;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public r([Landroidx/media3/exoplayer/trackselection/v;J)J
    .locals 8

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    new-array v4, v0, [Landroidx/media3/exoplayer/source/q1;

    .line 4
    array-length v0, p1

    .line 5
    new-array v5, v0, [Z

    .line 7
    array-length v0, p1

    .line 8
    new-array v3, v0, [Z

    .line 10
    move-object v1, p0

    .line 11
    move-object v2, p1

    .line 12
    move-wide v6, p2

    .line 13
    invoke-direct/range {v1 .. v7}, Landroidx/media3/exoplayer/source/preload/w0;->t([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;[ZJ)J

    .line 16
    move-result-wide v6

    .line 17
    move-object p1, v1

    .line 18
    new-instance v1, Landroidx/media3/exoplayer/source/preload/w0$b;

    .line 20
    invoke-direct/range {v1 .. v7}, Landroidx/media3/exoplayer/source/preload/w0$b;-><init>([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;[ZJ)V

    .line 23
    iput-object v1, p1, Landroidx/media3/exoplayer/source/preload/w0;->e:Landroidx/media3/exoplayer/source/preload/w0$b;

    .line 25
    return-wide v6
.end method

.method public s([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;[ZJ)J
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p6}, Landroidx/media3/exoplayer/source/preload/w0;->t([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;[ZJ)J

    .line 4
    move-result-wide p1

    .line 5
    return-wide p1
.end method

.method public u()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/r0;->u()V

    .line 6
    return-void
.end method

.method public v(Landroidx/media3/exoplayer/source/r0$a;J)V
    .locals 1

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/w0;->d:Landroidx/media3/exoplayer/source/r0$a;

    .line 3
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->b:Z

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/r0$a;->h(Landroidx/media3/exoplayer/source/r0;)V

    .line 10
    return-void

    .line 11
    :cond_0
    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/preload/w0;->c:Z

    .line 13
    if-nez p1, :cond_1

    .line 15
    invoke-direct {p0, p2, p3}, Landroidx/media3/exoplayer/source/preload/w0;->q(J)V

    .line 18
    :cond_1
    return-void
.end method

.method public x(JZ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/source/r0;->x(JZ)V

    .line 6
    return-void
.end method
