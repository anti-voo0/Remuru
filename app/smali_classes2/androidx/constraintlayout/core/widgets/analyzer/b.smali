.class public Landroidx/constraintlayout/core/widgets/analyzer/b;
.super Ljava/lang/Object;
.source "BasicMeasure.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/widgets/analyzer/b$a;,
        Landroidx/constraintlayout/core/widgets/analyzer/b$b;
    }
.end annotation


# static fields
.field private static final d:Z = false

.field private static final e:Z = false

.field private static final f:I = 0x1e

.field public static final g:I = 0x0

.field public static final h:I = 0x40000000

.field public static final i:I = -0x80000000

.field public static final j:I = -0x1

.field public static final k:I = -0x2

.field public static final l:I = -0x3


# instance fields
.field private final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/widgets/e;",
            ">;"
        }
    .end annotation
.end field

.field private b:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

.field private c:Landroidx/constraintlayout/core/widgets/f;


# direct methods
.method public constructor <init>(Landroidx/constraintlayout/core/widgets/f;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/b;->a:Ljava/util/ArrayList;

    .line 11
    new-instance v0, Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/b;->b:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 18
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/b;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 20
    return-void
.end method

.method private a(Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/e;I)Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/b;->b:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 3
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 6
    move-result-object v1

    .line 7
    iput-object v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->a:Landroidx/constraintlayout/core/widgets/e$b;

    .line 9
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/b;->b:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 11
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 14
    move-result-object v1

    .line 15
    iput-object v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->b:Landroidx/constraintlayout/core/widgets/e$b;

    .line 17
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/b;->b:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 19
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 22
    move-result v1

    .line 23
    iput v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->c:I

    .line 25
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/b;->b:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 27
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 30
    move-result v1

    .line 31
    iput v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->d:I

    .line 33
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/b;->b:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 35
    const/4 v1, 0x0

    .line 36
    iput-boolean v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->i:Z

    .line 38
    iput p3, v0, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->j:I

    .line 40
    iget-object p3, v0, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->a:Landroidx/constraintlayout/core/widgets/e$b;

    .line 42
    sget-object v2, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 44
    const/4 v3, 0x1

    .line 45
    if-ne p3, v2, :cond_0

    .line 47
    move p3, v3

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    move p3, v1

    .line 50
    :goto_0
    iget-object v4, v0, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->b:Landroidx/constraintlayout/core/widgets/e$b;

    .line 52
    if-ne v4, v2, :cond_1

    .line 54
    move v2, v3

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    move v2, v1

    .line 57
    :goto_1
    const/4 v4, 0x0

    .line 58
    if-eqz p3, :cond_2

    .line 60
    iget p3, p2, Landroidx/constraintlayout/core/widgets/e;->f0:F

    .line 62
    cmpl-float p3, p3, v4

    .line 64
    if-lez p3, :cond_2

    .line 66
    move p3, v3

    .line 67
    goto :goto_2

    .line 68
    :cond_2
    move p3, v1

    .line 69
    :goto_2
    if-eqz v2, :cond_3

    .line 71
    iget v2, p2, Landroidx/constraintlayout/core/widgets/e;->f0:F

    .line 73
    cmpl-float v2, v2, v4

    .line 75
    if-lez v2, :cond_3

    .line 77
    move v2, v3

    .line 78
    goto :goto_3

    .line 79
    :cond_3
    move v2, v1

    .line 80
    :goto_3
    const/4 v4, 0x4

    .line 81
    if-eqz p3, :cond_4

    .line 83
    iget-object p3, p2, Landroidx/constraintlayout/core/widgets/e;->y:[I

    .line 85
    aget p3, p3, v1

    .line 87
    if-ne p3, v4, :cond_4

    .line 89
    sget-object p3, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 91
    iput-object p3, v0, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->a:Landroidx/constraintlayout/core/widgets/e$b;

    .line 93
    :cond_4
    if-eqz v2, :cond_5

    .line 95
    iget-object p3, p2, Landroidx/constraintlayout/core/widgets/e;->y:[I

    .line 97
    aget p3, p3, v3

    .line 99
    if-ne p3, v4, :cond_5

    .line 101
    sget-object p3, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 103
    iput-object p3, v0, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->b:Landroidx/constraintlayout/core/widgets/e$b;

    .line 105
    :cond_5
    invoke-interface {p1, p2, v0}, Landroidx/constraintlayout/core/widgets/analyzer/b$b;->c(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$a;)V

    .line 108
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/b;->b:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 110
    iget p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->e:I

    .line 112
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 115
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/b;->b:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 117
    iget p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->f:I

    .line 119
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 122
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/b;->b:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 124
    iget-boolean p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->h:Z

    .line 126
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/widgets/e;->y1(Z)V

    .line 129
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/b;->b:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 131
    iget p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->g:I

    .line 133
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/widgets/e;->h1(I)V

    .line 136
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/b;->b:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 138
    sget p2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->k:I

    .line 140
    iput p2, p1, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->j:I

    .line 142
    iget-boolean p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->i:Z

    .line 144
    return p1
.end method

.method private b(Landroidx/constraintlayout/core/widgets/f;)V
    .locals 12

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x40

    .line 9
    invoke-virtual {p1, v1}, Landroidx/constraintlayout/core/widgets/f;->T2(I)Z

    .line 12
    move-result v1

    .line 13
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/f;->H2()Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 16
    move-result-object v2

    .line 17
    const/4 v3, 0x0

    .line 18
    move v4, v3

    .line 19
    :goto_0
    if-ge v4, v0, :cond_b

    .line 21
    iget-object v5, p1, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 23
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v5

    .line 27
    check-cast v5, Landroidx/constraintlayout/core/widgets/e;

    .line 29
    instance-of v6, v5, Landroidx/constraintlayout/core/widgets/h;

    .line 31
    if-eqz v6, :cond_0

    .line 33
    goto/16 :goto_3

    .line 35
    :cond_0
    instance-of v6, v5, Landroidx/constraintlayout/core/widgets/a;

    .line 37
    if-eqz v6, :cond_1

    .line 39
    goto/16 :goto_3

    .line 41
    :cond_1
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->E0()Z

    .line 44
    move-result v6

    .line 45
    if-eqz v6, :cond_2

    .line 47
    goto/16 :goto_3

    .line 49
    :cond_2
    if-eqz v1, :cond_3

    .line 51
    iget-object v6, v5, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 53
    if-eqz v6, :cond_3

    .line 55
    iget-object v7, v5, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 57
    if-eqz v7, :cond_3

    .line 59
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 61
    iget-boolean v6, v6, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 63
    if-eqz v6, :cond_3

    .line 65
    iget-object v6, v7, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 67
    iget-boolean v6, v6, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 69
    if-eqz v6, :cond_3

    .line 71
    goto/16 :goto_3

    .line 73
    :cond_3
    invoke-virtual {v5, v3}, Landroidx/constraintlayout/core/widgets/e;->z(I)Landroidx/constraintlayout/core/widgets/e$b;

    .line 76
    move-result-object v6

    .line 77
    const/4 v7, 0x1

    .line 78
    invoke-virtual {v5, v7}, Landroidx/constraintlayout/core/widgets/e;->z(I)Landroidx/constraintlayout/core/widgets/e$b;

    .line 81
    move-result-object v8

    .line 82
    sget-object v9, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 84
    if-ne v6, v9, :cond_4

    .line 86
    iget v10, v5, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 88
    if-eq v10, v7, :cond_4

    .line 90
    if-ne v8, v9, :cond_4

    .line 92
    iget v10, v5, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 94
    if-eq v10, v7, :cond_4

    .line 96
    move v10, v7

    .line 97
    goto :goto_1

    .line 98
    :cond_4
    move v10, v3

    .line 99
    :goto_1
    if-nez v10, :cond_8

    .line 101
    invoke-virtual {p1, v7}, Landroidx/constraintlayout/core/widgets/f;->T2(I)Z

    .line 104
    move-result v11

    .line 105
    if-eqz v11, :cond_8

    .line 107
    instance-of v11, v5, Landroidx/constraintlayout/core/widgets/n;

    .line 109
    if-nez v11, :cond_8

    .line 111
    if-ne v6, v9, :cond_5

    .line 113
    iget v11, v5, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 115
    if-nez v11, :cond_5

    .line 117
    if-eq v8, v9, :cond_5

    .line 119
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->B0()Z

    .line 122
    move-result v11

    .line 123
    if-nez v11, :cond_5

    .line 125
    move v10, v7

    .line 126
    :cond_5
    if-ne v8, v9, :cond_6

    .line 128
    iget v11, v5, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 130
    if-nez v11, :cond_6

    .line 132
    if-eq v6, v9, :cond_6

    .line 134
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->B0()Z

    .line 137
    move-result v11

    .line 138
    if-nez v11, :cond_6

    .line 140
    move v10, v7

    .line 141
    :cond_6
    if-eq v6, v9, :cond_7

    .line 143
    if-ne v8, v9, :cond_8

    .line 145
    :cond_7
    iget v6, v5, Landroidx/constraintlayout/core/widgets/e;->f0:F

    .line 147
    const/4 v8, 0x0

    .line 148
    cmpl-float v6, v6, v8

    .line 150
    if-lez v6, :cond_8

    .line 152
    goto :goto_2

    .line 153
    :cond_8
    move v7, v10

    .line 154
    :goto_2
    if-eqz v7, :cond_9

    .line 156
    goto :goto_3

    .line 157
    :cond_9
    sget v6, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->k:I

    .line 159
    invoke-direct {p0, v2, v5, v6}, Landroidx/constraintlayout/core/widgets/analyzer/b;->a(Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/e;I)Z

    .line 162
    iget-object v5, p1, Landroidx/constraintlayout/core/widgets/f;->H1:Landroidx/constraintlayout/core/f;

    .line 164
    if-eqz v5, :cond_a

    .line 166
    iget-wide v6, v5, Landroidx/constraintlayout/core/f;->c:J

    .line 168
    const-wide/16 v8, 0x1

    .line 170
    add-long/2addr v6, v8

    .line 171
    iput-wide v6, v5, Landroidx/constraintlayout/core/f;->c:J

    .line 173
    :cond_a
    :goto_3
    add-int/lit8 v4, v4, 0x1

    .line 175
    goto/16 :goto_0

    .line 177
    :cond_b
    invoke-interface {v2}, Landroidx/constraintlayout/core/widgets/analyzer/b$b;->b()V

    .line 180
    return-void
.end method

.method private c(Landroidx/constraintlayout/core/widgets/f;Ljava/lang/String;III)V
    .locals 4

    .prologue
    .line 1
    iget-object p2, p1, Landroidx/constraintlayout/core/widgets/f;->H1:Landroidx/constraintlayout/core/f;

    .line 3
    if-eqz p2, :cond_0

    .line 5
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 8
    move-result-wide v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-wide/16 v0, 0x0

    .line 12
    :goto_0
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->Q()I

    .line 15
    move-result p2

    .line 16
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->P()I

    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-virtual {p1, v3}, Landroidx/constraintlayout/core/widgets/e;->Q1(I)V

    .line 24
    invoke-virtual {p1, v3}, Landroidx/constraintlayout/core/widgets/e;->P1(I)V

    .line 27
    invoke-virtual {p1, p4}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 30
    invoke-virtual {p1, p5}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 33
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/widgets/e;->Q1(I)V

    .line 36
    invoke-virtual {p1, v2}, Landroidx/constraintlayout/core/widgets/e;->P1(I)V

    .line 39
    iget-object p2, p0, Landroidx/constraintlayout/core/widgets/analyzer/b;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 41
    invoke-virtual {p2, p3}, Landroidx/constraintlayout/core/widgets/f;->Y2(I)V

    .line 44
    iget-object p2, p0, Landroidx/constraintlayout/core/widgets/analyzer/b;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 46
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/f;->o2()V

    .line 49
    iget-object p2, p1, Landroidx/constraintlayout/core/widgets/f;->H1:Landroidx/constraintlayout/core/f;

    .line 51
    if-eqz p2, :cond_1

    .line 53
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 56
    move-result-wide p2

    .line 57
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/f;->H1:Landroidx/constraintlayout/core/f;

    .line 59
    iget-wide p4, p1, Landroidx/constraintlayout/core/f;->R:J

    .line 61
    const-wide/16 v2, 0x1

    .line 63
    add-long/2addr p4, v2

    .line 64
    iput-wide p4, p1, Landroidx/constraintlayout/core/f;->R:J

    .line 66
    iget-wide p4, p1, Landroidx/constraintlayout/core/f;->b:J

    .line 68
    sub-long/2addr p2, v0

    .line 69
    add-long/2addr p2, p4

    .line 70
    iput-wide p2, p1, Landroidx/constraintlayout/core/f;->b:J

    .line 72
    :cond_1
    return-void
.end method


# virtual methods
.method public d(Landroidx/constraintlayout/core/widgets/f;IIIIIIIII)J
    .locals 23

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move/from16 v2, p2

    .line 7
    move/from16 v3, p5

    .line 9
    move/from16 v4, p7

    .line 11
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/f;->H2()Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 14
    move-result-object v5

    .line 15
    iget-object v6, v1, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 17
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 20
    move-result v6

    .line 21
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 24
    move-result v7

    .line 25
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 28
    move-result v8

    .line 29
    const/16 v9, 0x80

    .line 31
    invoke-static {v2, v9}, Landroidx/constraintlayout/core/widgets/k;->b(II)Z

    .line 34
    move-result v9

    .line 35
    const/4 v11, 0x0

    .line 36
    if-nez v9, :cond_1

    .line 38
    const/16 v12, 0x40

    .line 40
    invoke-static {v2, v12}, Landroidx/constraintlayout/core/widgets/k;->b(II)Z

    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_0

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    move v2, v11

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    :goto_0
    const/4 v2, 0x1

    .line 50
    :goto_1
    if-eqz v2, :cond_a

    .line 52
    move v12, v11

    .line 53
    :goto_2
    if-ge v12, v6, :cond_a

    .line 55
    iget-object v13, v1, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 57
    invoke-virtual {v13, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 60
    move-result-object v13

    .line 61
    check-cast v13, Landroidx/constraintlayout/core/widgets/e;

    .line 63
    invoke-virtual {v13}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 66
    move-result-object v14

    .line 67
    sget-object v15, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 69
    if-ne v14, v15, :cond_2

    .line 71
    const/4 v14, 0x1

    .line 72
    goto :goto_3

    .line 73
    :cond_2
    move v14, v11

    .line 74
    :goto_3
    invoke-virtual {v13}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 77
    move-result-object v10

    .line 78
    if-ne v10, v15, :cond_3

    .line 80
    const/4 v10, 0x1

    .line 81
    goto :goto_4

    .line 82
    :cond_3
    move v10, v11

    .line 83
    :goto_4
    if-eqz v14, :cond_4

    .line 85
    if-eqz v10, :cond_4

    .line 87
    invoke-virtual {v13}, Landroidx/constraintlayout/core/widgets/e;->A()F

    .line 90
    move-result v10

    .line 91
    const/4 v14, 0x0

    .line 92
    cmpl-float v10, v10, v14

    .line 94
    if-lez v10, :cond_4

    .line 96
    const/4 v10, 0x1

    .line 97
    goto :goto_5

    .line 98
    :cond_4
    move v10, v11

    .line 99
    :goto_5
    invoke-virtual {v13}, Landroidx/constraintlayout/core/widgets/e;->B0()Z

    .line 102
    move-result v14

    .line 103
    if-eqz v14, :cond_6

    .line 105
    if-eqz v10, :cond_6

    .line 107
    :cond_5
    :goto_6
    move v2, v11

    .line 108
    goto :goto_7

    .line 109
    :cond_6
    invoke-virtual {v13}, Landroidx/constraintlayout/core/widgets/e;->D0()Z

    .line 112
    move-result v14

    .line 113
    if-eqz v14, :cond_7

    .line 115
    if-eqz v10, :cond_7

    .line 117
    goto :goto_6

    .line 118
    :cond_7
    instance-of v10, v13, Landroidx/constraintlayout/core/widgets/n;

    .line 120
    if-eqz v10, :cond_8

    .line 122
    goto :goto_6

    .line 123
    :cond_8
    invoke-virtual {v13}, Landroidx/constraintlayout/core/widgets/e;->B0()Z

    .line 126
    move-result v10

    .line 127
    if-nez v10, :cond_5

    .line 129
    invoke-virtual {v13}, Landroidx/constraintlayout/core/widgets/e;->D0()Z

    .line 132
    move-result v10

    .line 133
    if-eqz v10, :cond_9

    .line 135
    goto :goto_6

    .line 136
    :cond_9
    add-int/lit8 v12, v12, 0x1

    .line 138
    goto :goto_2

    .line 139
    :cond_a
    :goto_7
    const-wide/16 v12, 0x1

    .line 141
    if-eqz v2, :cond_b

    .line 143
    sget-object v10, Landroidx/constraintlayout/core/e;->C:Landroidx/constraintlayout/core/f;

    .line 145
    if-eqz v10, :cond_b

    .line 147
    iget-wide v14, v10, Landroidx/constraintlayout/core/f;->e:J

    .line 149
    add-long/2addr v14, v12

    .line 150
    iput-wide v14, v10, Landroidx/constraintlayout/core/f;->e:J

    .line 152
    :cond_b
    const/high16 v10, 0x40000000    # 2.0f

    .line 154
    if-ne v3, v10, :cond_c

    .line 156
    if-eq v4, v10, :cond_d

    .line 158
    :cond_c
    if-eqz v9, :cond_e

    .line 160
    :cond_d
    const/4 v14, 0x1

    .line 161
    goto :goto_8

    .line 162
    :cond_e
    move v14, v11

    .line 163
    :goto_8
    and-int/2addr v2, v14

    .line 164
    const/4 v14, 0x2

    .line 165
    if-eqz v2, :cond_16

    .line 167
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->O()I

    .line 170
    move-result v15

    .line 171
    move-wide/from16 v16, v12

    .line 173
    move/from16 v12, p6

    .line 175
    invoke-static {v15, v12}, Ljava/lang/Math;->min(II)I

    .line 178
    move-result v12

    .line 179
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->N()I

    .line 182
    move-result v13

    .line 183
    move/from16 v15, p8

    .line 185
    invoke-static {v13, v15}, Ljava/lang/Math;->min(II)I

    .line 188
    move-result v13

    .line 189
    if-ne v3, v10, :cond_f

    .line 191
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 194
    move-result v15

    .line 195
    if-eq v15, v12, :cond_f

    .line 197
    invoke-virtual {v1, v12}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 200
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/f;->M2()V

    .line 203
    :cond_f
    if-ne v4, v10, :cond_10

    .line 205
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 208
    move-result v12

    .line 209
    if-eq v12, v13, :cond_10

    .line 211
    invoke-virtual {v1, v13}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 214
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/f;->M2()V

    .line 217
    :cond_10
    if-ne v3, v10, :cond_11

    .line 219
    if-ne v4, v10, :cond_11

    .line 221
    invoke-virtual {v1, v9}, Landroidx/constraintlayout/core/widgets/f;->C2(Z)Z

    .line 224
    move-result v9

    .line 225
    move v13, v14

    .line 226
    goto :goto_a

    .line 227
    :cond_11
    invoke-virtual {v1, v9}, Landroidx/constraintlayout/core/widgets/f;->D2(Z)Z

    .line 230
    move-result v12

    .line 231
    if-ne v3, v10, :cond_12

    .line 233
    invoke-virtual {v1, v9, v11}, Landroidx/constraintlayout/core/widgets/f;->E2(ZI)Z

    .line 236
    move-result v13

    .line 237
    and-int/2addr v12, v13

    .line 238
    const/4 v13, 0x1

    .line 239
    goto :goto_9

    .line 240
    :cond_12
    move v13, v11

    .line 241
    :goto_9
    if-ne v4, v10, :cond_13

    .line 243
    const/4 v15, 0x1

    .line 244
    invoke-virtual {v1, v9, v15}, Landroidx/constraintlayout/core/widgets/f;->E2(ZI)Z

    .line 247
    move-result v9

    .line 248
    and-int/2addr v9, v12

    .line 249
    add-int/lit8 v13, v13, 0x1

    .line 251
    goto :goto_a

    .line 252
    :cond_13
    move v9, v12

    .line 253
    :goto_a
    if-eqz v9, :cond_17

    .line 255
    if-ne v3, v10, :cond_14

    .line 257
    const/4 v15, 0x1

    .line 258
    goto :goto_b

    .line 259
    :cond_14
    move v15, v11

    .line 260
    :goto_b
    if-ne v4, v10, :cond_15

    .line 262
    const/4 v3, 0x1

    .line 263
    goto :goto_c

    .line 264
    :cond_15
    move v3, v11

    .line 265
    :goto_c
    invoke-virtual {v1, v15, v3}, Landroidx/constraintlayout/core/widgets/f;->j2(ZZ)V

    .line 268
    goto :goto_d

    .line 269
    :cond_16
    move-wide/from16 v16, v12

    .line 271
    move v9, v11

    .line 272
    move v13, v9

    .line 273
    :cond_17
    :goto_d
    const-wide/16 v3, 0x0

    .line 275
    if-eqz v9, :cond_18

    .line 277
    if-eq v13, v14, :cond_36

    .line 279
    :cond_18
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/f;->I2()I

    .line 282
    move-result v9

    .line 283
    if-lez v6, :cond_19

    .line 285
    invoke-direct/range {p0 .. p1}, Landroidx/constraintlayout/core/widgets/analyzer/b;->b(Landroidx/constraintlayout/core/widgets/f;)V

    .line 288
    :cond_19
    iget-object v10, v1, Landroidx/constraintlayout/core/widgets/f;->H1:Landroidx/constraintlayout/core/f;

    .line 290
    if-eqz v10, :cond_1a

    .line 292
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 295
    move-result-wide v3

    .line 296
    :cond_1a
    invoke-virtual/range {p0 .. p1}, Landroidx/constraintlayout/core/widgets/analyzer/b;->e(Landroidx/constraintlayout/core/widgets/f;)V

    .line 299
    iget-object v10, v0, Landroidx/constraintlayout/core/widgets/analyzer/b;->a:Ljava/util/ArrayList;

    .line 301
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 304
    move-result v10

    .line 305
    if-lez v6, :cond_1b

    .line 307
    const-string v6, "First pass"

    .line 309
    const/4 v12, 0x0

    .line 310
    move-object/from16 p2, v0

    .line 312
    move-object/from16 p3, v1

    .line 314
    move-object/from16 p4, v6

    .line 316
    move/from16 p6, v7

    .line 318
    move/from16 p7, v8

    .line 320
    move/from16 p5, v12

    .line 322
    invoke-direct/range {p2 .. p7}, Landroidx/constraintlayout/core/widgets/analyzer/b;->c(Landroidx/constraintlayout/core/widgets/f;Ljava/lang/String;III)V

    .line 325
    move/from16 v6, p6

    .line 327
    move/from16 v7, p7

    .line 329
    goto :goto_e

    .line 330
    :cond_1b
    move v6, v7

    .line 331
    move v7, v8

    .line 332
    :goto_e
    if-lez v10, :cond_34

    .line 334
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 337
    move-result-object v8

    .line 338
    sget-object v12, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 340
    if-ne v8, v12, :cond_1c

    .line 342
    const/4 v15, 0x1

    .line 343
    goto :goto_f

    .line 344
    :cond_1c
    move v15, v11

    .line 345
    :goto_f
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 348
    move-result-object v8

    .line 349
    if-ne v8, v12, :cond_1d

    .line 351
    const/4 v8, 0x1

    .line 352
    goto :goto_10

    .line 353
    :cond_1d
    move v8, v11

    .line 354
    :goto_10
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 357
    move-result v12

    .line 358
    iget-object v13, v0, Landroidx/constraintlayout/core/widgets/analyzer/b;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 360
    invoke-virtual {v13}, Landroidx/constraintlayout/core/widgets/e;->Q()I

    .line 363
    move-result v13

    .line 364
    invoke-static {v12, v13}, Ljava/lang/Math;->max(II)I

    .line 367
    move-result v12

    .line 368
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 371
    move-result v13

    .line 372
    iget-object v11, v0, Landroidx/constraintlayout/core/widgets/analyzer/b;->c:Landroidx/constraintlayout/core/widgets/f;

    .line 374
    invoke-virtual {v11}, Landroidx/constraintlayout/core/widgets/e;->P()I

    .line 377
    move-result v11

    .line 378
    invoke-static {v13, v11}, Ljava/lang/Math;->max(II)I

    .line 381
    move-result v11

    .line 382
    const/4 v13, 0x0

    .line 383
    const/16 v18, 0x0

    .line 385
    :goto_11
    if-ge v13, v10, :cond_24

    .line 387
    iget-object v14, v0, Landroidx/constraintlayout/core/widgets/analyzer/b;->a:Ljava/util/ArrayList;

    .line 389
    invoke-virtual {v14, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 392
    move-result-object v14

    .line 393
    check-cast v14, Landroidx/constraintlayout/core/widgets/e;

    .line 395
    move/from16 v20, v2

    .line 397
    instance-of v2, v14, Landroidx/constraintlayout/core/widgets/n;

    .line 399
    if-nez v2, :cond_1e

    .line 401
    move-wide/from16 v21, v3

    .line 403
    move/from16 p6, v6

    .line 405
    move/from16 p7, v7

    .line 407
    goto/16 :goto_13

    .line 409
    :cond_1e
    invoke-virtual {v14}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 412
    move-result v2

    .line 413
    move-wide/from16 v21, v3

    .line 415
    invoke-virtual {v14}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 418
    move-result v3

    .line 419
    sget v4, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->l:I

    .line 421
    invoke-direct {v0, v5, v14, v4}, Landroidx/constraintlayout/core/widgets/analyzer/b;->a(Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/e;I)Z

    .line 424
    move-result v4

    .line 425
    or-int v4, v18, v4

    .line 427
    move/from16 p2, v4

    .line 429
    iget-object v4, v1, Landroidx/constraintlayout/core/widgets/f;->H1:Landroidx/constraintlayout/core/f;

    .line 431
    move/from16 p6, v6

    .line 433
    move/from16 p7, v7

    .line 435
    if-eqz v4, :cond_1f

    .line 437
    iget-wide v6, v4, Landroidx/constraintlayout/core/f;->d:J

    .line 439
    add-long v6, v6, v16

    .line 441
    iput-wide v6, v4, Landroidx/constraintlayout/core/f;->d:J

    .line 443
    :cond_1f
    invoke-virtual {v14}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 446
    move-result v4

    .line 447
    invoke-virtual {v14}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 450
    move-result v6

    .line 451
    if-eq v4, v2, :cond_21

    .line 453
    invoke-virtual {v14, v4}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 456
    if-eqz v15, :cond_20

    .line 458
    invoke-virtual {v14}, Landroidx/constraintlayout/core/widgets/e;->X()I

    .line 461
    move-result v2

    .line 462
    if-le v2, v12, :cond_20

    .line 464
    invoke-virtual {v14}, Landroidx/constraintlayout/core/widgets/e;->X()I

    .line 467
    move-result v2

    .line 468
    sget-object v4, Landroidx/constraintlayout/core/widgets/d$a;->RIGHT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 470
    invoke-virtual {v14, v4}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 473
    move-result-object v4

    .line 474
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 477
    move-result v4

    .line 478
    add-int/2addr v4, v2

    .line 479
    invoke-static {v12, v4}, Ljava/lang/Math;->max(II)I

    .line 482
    move-result v12

    .line 483
    :cond_20
    const/4 v2, 0x1

    .line 484
    goto :goto_12

    .line 485
    :cond_21
    move/from16 v2, p2

    .line 487
    :goto_12
    if-eq v6, v3, :cond_23

    .line 489
    invoke-virtual {v14, v6}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 492
    if-eqz v8, :cond_22

    .line 494
    invoke-virtual {v14}, Landroidx/constraintlayout/core/widgets/e;->v()I

    .line 497
    move-result v2

    .line 498
    if-le v2, v11, :cond_22

    .line 500
    invoke-virtual {v14}, Landroidx/constraintlayout/core/widgets/e;->v()I

    .line 503
    move-result v2

    .line 504
    sget-object v3, Landroidx/constraintlayout/core/widgets/d$a;->BOTTOM:Landroidx/constraintlayout/core/widgets/d$a;

    .line 506
    invoke-virtual {v14, v3}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 509
    move-result-object v3

    .line 510
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 513
    move-result v3

    .line 514
    add-int/2addr v3, v2

    .line 515
    invoke-static {v11, v3}, Ljava/lang/Math;->max(II)I

    .line 518
    move-result v11

    .line 519
    :cond_22
    const/4 v2, 0x1

    .line 520
    :cond_23
    check-cast v14, Landroidx/constraintlayout/core/widgets/n;

    .line 522
    invoke-virtual {v14}, Landroidx/constraintlayout/core/widgets/n;->z2()Z

    .line 525
    move-result v3

    .line 526
    or-int v18, v2, v3

    .line 528
    :goto_13
    add-int/lit8 v13, v13, 0x1

    .line 530
    move/from16 v6, p6

    .line 532
    move/from16 v7, p7

    .line 534
    move/from16 v2, v20

    .line 536
    move-wide/from16 v3, v21

    .line 538
    const/4 v14, 0x2

    .line 539
    goto/16 :goto_11

    .line 541
    :cond_24
    move/from16 v20, v2

    .line 543
    move-wide/from16 v21, v3

    .line 545
    move/from16 p6, v6

    .line 547
    move/from16 p7, v7

    .line 549
    move v2, v14

    .line 550
    const/4 v3, 0x0

    .line 551
    :goto_14
    if-ge v3, v2, :cond_35

    .line 553
    const/4 v4, 0x0

    .line 554
    :goto_15
    if-ge v4, v10, :cond_32

    .line 556
    iget-object v6, v0, Landroidx/constraintlayout/core/widgets/analyzer/b;->a:Ljava/util/ArrayList;

    .line 558
    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 561
    move-result-object v6

    .line 562
    check-cast v6, Landroidx/constraintlayout/core/widgets/e;

    .line 564
    instance-of v7, v6, Landroidx/constraintlayout/core/widgets/i;

    .line 566
    if-eqz v7, :cond_25

    .line 568
    instance-of v7, v6, Landroidx/constraintlayout/core/widgets/n;

    .line 570
    if-eqz v7, :cond_31

    .line 572
    :cond_25
    instance-of v7, v6, Landroidx/constraintlayout/core/widgets/h;

    .line 574
    if-eqz v7, :cond_26

    .line 576
    goto/16 :goto_17

    .line 578
    :cond_26
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->l0()I

    .line 581
    move-result v7

    .line 582
    const/16 v13, 0x8

    .line 584
    if-ne v7, v13, :cond_27

    .line 586
    goto/16 :goto_17

    .line 588
    :cond_27
    if-eqz v20, :cond_28

    .line 590
    iget-object v7, v6, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 592
    iget-object v7, v7, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 594
    iget-boolean v7, v7, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 596
    if-eqz v7, :cond_28

    .line 598
    iget-object v7, v6, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 600
    iget-object v7, v7, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 602
    iget-boolean v7, v7, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 604
    if-eqz v7, :cond_28

    .line 606
    goto/16 :goto_17

    .line 608
    :cond_28
    instance-of v7, v6, Landroidx/constraintlayout/core/widgets/n;

    .line 610
    if-eqz v7, :cond_29

    .line 612
    goto/16 :goto_17

    .line 614
    :cond_29
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 617
    move-result v7

    .line 618
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 621
    move-result v13

    .line 622
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->t()I

    .line 625
    move-result v14

    .line 626
    sget v19, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->l:I

    .line 628
    const/4 v2, 0x1

    .line 629
    if-ne v3, v2, :cond_2a

    .line 631
    sget v19, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->m:I

    .line 633
    :cond_2a
    move/from16 v2, v19

    .line 635
    invoke-direct {v0, v5, v6, v2}, Landroidx/constraintlayout/core/widgets/analyzer/b;->a(Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/e;I)Z

    .line 638
    move-result v2

    .line 639
    or-int v2, v18, v2

    .line 641
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/f;->H1:Landroidx/constraintlayout/core/f;

    .line 643
    move/from16 p2, v2

    .line 645
    if-eqz v0, :cond_2b

    .line 647
    iget-wide v1, v0, Landroidx/constraintlayout/core/f;->d:J

    .line 649
    add-long v1, v1, v16

    .line 651
    iput-wide v1, v0, Landroidx/constraintlayout/core/f;->d:J

    .line 653
    :cond_2b
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 656
    move-result v0

    .line 657
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 660
    move-result v1

    .line 661
    if-eq v0, v7, :cond_2d

    .line 663
    invoke-virtual {v6, v0}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 666
    if-eqz v15, :cond_2c

    .line 668
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->X()I

    .line 671
    move-result v0

    .line 672
    if-le v0, v12, :cond_2c

    .line 674
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->X()I

    .line 677
    move-result v0

    .line 678
    sget-object v2, Landroidx/constraintlayout/core/widgets/d$a;->RIGHT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 680
    invoke-virtual {v6, v2}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 683
    move-result-object v2

    .line 684
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 687
    move-result v2

    .line 688
    add-int/2addr v2, v0

    .line 689
    invoke-static {v12, v2}, Ljava/lang/Math;->max(II)I

    .line 692
    move-result v12

    .line 693
    :cond_2c
    const/4 v0, 0x1

    .line 694
    goto :goto_16

    .line 695
    :cond_2d
    move/from16 v0, p2

    .line 697
    :goto_16
    if-eq v1, v13, :cond_2f

    .line 699
    invoke-virtual {v6, v1}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 702
    if-eqz v8, :cond_2e

    .line 704
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->v()I

    .line 707
    move-result v0

    .line 708
    if-le v0, v11, :cond_2e

    .line 710
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->v()I

    .line 713
    move-result v0

    .line 714
    sget-object v1, Landroidx/constraintlayout/core/widgets/d$a;->BOTTOM:Landroidx/constraintlayout/core/widgets/d$a;

    .line 716
    invoke-virtual {v6, v1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 719
    move-result-object v1

    .line 720
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 723
    move-result v1

    .line 724
    add-int/2addr v1, v0

    .line 725
    invoke-static {v11, v1}, Ljava/lang/Math;->max(II)I

    .line 728
    move-result v11

    .line 729
    :cond_2e
    const/4 v0, 0x1

    .line 730
    :cond_2f
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->q0()Z

    .line 733
    move-result v1

    .line 734
    if-eqz v1, :cond_30

    .line 736
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->t()I

    .line 739
    move-result v1

    .line 740
    if-eq v14, v1, :cond_30

    .line 742
    const/16 v18, 0x1

    .line 744
    goto :goto_17

    .line 745
    :cond_30
    move/from16 v18, v0

    .line 747
    :cond_31
    :goto_17
    add-int/lit8 v4, v4, 0x1

    .line 749
    move-object/from16 v0, p0

    .line 751
    move-object/from16 v1, p1

    .line 753
    const/4 v2, 0x2

    .line 754
    goto/16 :goto_15

    .line 756
    :cond_32
    if-eqz v18, :cond_33

    .line 758
    add-int/lit8 v3, v3, 0x1

    .line 760
    const-string v0, "intermediate pass"

    .line 762
    move-object/from16 p2, p0

    .line 764
    move-object/from16 p3, p1

    .line 766
    move-object/from16 p4, v0

    .line 768
    move/from16 p5, v3

    .line 770
    invoke-direct/range {p2 .. p7}, Landroidx/constraintlayout/core/widgets/analyzer/b;->c(Landroidx/constraintlayout/core/widgets/f;Ljava/lang/String;III)V

    .line 773
    move-object/from16 v0, p0

    .line 775
    move-object/from16 v1, p3

    .line 777
    const/4 v2, 0x2

    .line 778
    const/16 v18, 0x0

    .line 780
    goto/16 :goto_14

    .line 782
    :cond_33
    move-object/from16 v1, p1

    .line 784
    goto :goto_18

    .line 785
    :cond_34
    move-wide/from16 v21, v3

    .line 787
    :cond_35
    :goto_18
    invoke-virtual {v1, v9}, Landroidx/constraintlayout/core/widgets/f;->W2(I)V

    .line 790
    move-wide/from16 v3, v21

    .line 792
    :cond_36
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/f;->H1:Landroidx/constraintlayout/core/f;

    .line 794
    if-eqz v0, :cond_37

    .line 796
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 799
    move-result-wide v0

    .line 800
    sub-long/2addr v0, v3

    .line 801
    return-wide v0

    .line 802
    :cond_37
    return-wide v3
.end method

.method public e(Landroidx/constraintlayout/core/widgets/f;)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/b;->a:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 6
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    if-ge v1, v0, :cond_2

    .line 15
    iget-object v2, p1, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 17
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Landroidx/constraintlayout/core/widgets/e;

    .line 23
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 26
    move-result-object v3

    .line 27
    sget-object v4, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 29
    if-eq v3, v4, :cond_0

    .line 31
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 34
    move-result-object v3

    .line 35
    if-ne v3, v4, :cond_1

    .line 37
    :cond_0
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/analyzer/b;->a:Ljava/util/ArrayList;

    .line 39
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/f;->M2()V

    .line 48
    return-void
.end method
