.class public Landroidx/constraintlayout/core/widgets/analyzer/e;
.super Ljava/lang/Object;
.source "DependencyGraph.java"


# static fields
.field private static final j:Z = true

.field private static final k:Z


# instance fields
.field private a:Landroidx/constraintlayout/core/widgets/f;

.field private b:Z

.field private c:Z

.field private d:Landroidx/constraintlayout/core/widgets/f;

.field private e:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/widgets/analyzer/p;",
            ">;"
        }
    .end annotation
.end field

.field private f:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/widgets/analyzer/m;",
            ">;"
        }
    .end annotation
.end field

.field private g:Landroidx/constraintlayout/core/widgets/analyzer/b$b;

.field private h:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

.field i:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/widgets/analyzer/m;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/constraintlayout/core/widgets/f;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->b:Z

    .line 7
    iput-boolean v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->c:Z

    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->e:Ljava/util/ArrayList;

    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->f:Ljava/util/ArrayList;

    .line 23
    const/4 v0, 0x0

    .line 24
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->g:Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 26
    new-instance v0, Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 28
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 31
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->h:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 33
    new-instance v0, Ljava/util/ArrayList;

    .line 35
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 38
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->i:Ljava/util/ArrayList;

    .line 40
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 42
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->d:Landroidx/constraintlayout/core/widgets/f;

    .line 44
    return-void
.end method

.method private a(Landroidx/constraintlayout/core/widgets/analyzer/f;IILandroidx/constraintlayout/core/widgets/analyzer/f;Ljava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/m;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/constraintlayout/core/widgets/analyzer/f;",
            "II",
            "Landroidx/constraintlayout/core/widgets/analyzer/f;",
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/widgets/analyzer/m;",
            ">;",
            "Landroidx/constraintlayout/core/widgets/analyzer/m;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->d:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 3
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->c:Landroidx/constraintlayout/core/widgets/analyzer/m;

    .line 5
    if-nez v0, :cond_c

    .line 7
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 9
    iget-object v1, v0, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 11
    if-eq p1, v1, :cond_c

    .line 13
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 15
    if-ne p1, v0, :cond_0

    .line 17
    goto/16 :goto_7

    .line 19
    :cond_0
    if-nez p6, :cond_1

    .line 21
    new-instance p6, Landroidx/constraintlayout/core/widgets/analyzer/m;

    .line 23
    invoke-direct {p6, p1, p3}, Landroidx/constraintlayout/core/widgets/analyzer/m;-><init>(Landroidx/constraintlayout/core/widgets/analyzer/p;I)V

    .line 26
    invoke-virtual {p5, p6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    :cond_1
    move-object v6, p6

    .line 30
    iput-object v6, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->c:Landroidx/constraintlayout/core/widgets/analyzer/m;

    .line 32
    invoke-virtual {v6, p1}, Landroidx/constraintlayout/core/widgets/analyzer/m;->a(Landroidx/constraintlayout/core/widgets/analyzer/p;)V

    .line 35
    iget-object p3, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 37
    iget-object p3, p3, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 39
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 42
    move-result-object p3

    .line 43
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    move-result p6

    .line 47
    if-eqz p6, :cond_3

    .line 49
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    move-result-object p6

    .line 53
    check-cast p6, Landroidx/constraintlayout/core/widgets/analyzer/d;

    .line 55
    instance-of v0, p6, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 57
    if-eqz v0, :cond_2

    .line 59
    move-object v1, p6

    .line 60
    check-cast v1, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 62
    const/4 v3, 0x0

    .line 63
    move-object v0, p0

    .line 64
    move v2, p2

    .line 65
    move-object v4, p4

    .line 66
    move-object v5, p5

    .line 67
    invoke-direct/range {v0 .. v6}, Landroidx/constraintlayout/core/widgets/analyzer/e;->a(Landroidx/constraintlayout/core/widgets/analyzer/f;IILandroidx/constraintlayout/core/widgets/analyzer/f;Ljava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/m;)V

    .line 70
    goto :goto_1

    .line 71
    :cond_2
    move v2, p2

    .line 72
    move-object v4, p4

    .line 73
    move-object v5, p5

    .line 74
    :goto_1
    move p2, v2

    .line 75
    move-object p4, v4

    .line 76
    move-object p5, v5

    .line 77
    goto :goto_0

    .line 78
    :cond_3
    move v2, p2

    .line 79
    move-object v4, p4

    .line 80
    move-object v5, p5

    .line 81
    iget-object p2, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 83
    iget-object p2, p2, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 85
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 88
    move-result-object p2

    .line 89
    :cond_4
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 92
    move-result p3

    .line 93
    if-eqz p3, :cond_5

    .line 95
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 98
    move-result-object p3

    .line 99
    check-cast p3, Landroidx/constraintlayout/core/widgets/analyzer/d;

    .line 101
    instance-of p4, p3, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 103
    if-eqz p4, :cond_4

    .line 105
    move-object v1, p3

    .line 106
    check-cast v1, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 108
    const/4 v3, 0x1

    .line 109
    move-object v0, p0

    .line 110
    invoke-direct/range {v0 .. v6}, Landroidx/constraintlayout/core/widgets/analyzer/e;->a(Landroidx/constraintlayout/core/widgets/analyzer/f;IILandroidx/constraintlayout/core/widgets/analyzer/f;Ljava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/m;)V

    .line 113
    goto :goto_2

    .line 114
    :cond_5
    const/4 p2, 0x1

    .line 115
    if-ne v2, p2, :cond_7

    .line 117
    instance-of p3, p1, Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 119
    if-eqz p3, :cond_7

    .line 121
    move-object p3, p1

    .line 122
    check-cast p3, Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 124
    iget-object p3, p3, Landroidx/constraintlayout/core/widgets/analyzer/n;->k:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 126
    iget-object p3, p3, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 128
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 131
    move-result-object p3

    .line 132
    :cond_6
    :goto_3
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 135
    move-result p4

    .line 136
    if-eqz p4, :cond_7

    .line 138
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 141
    move-result-object p4

    .line 142
    check-cast p4, Landroidx/constraintlayout/core/widgets/analyzer/d;

    .line 144
    instance-of p5, p4, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 146
    if-eqz p5, :cond_6

    .line 148
    move-object v1, p4

    .line 149
    check-cast v1, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 151
    const/4 v3, 0x2

    .line 152
    move-object v0, p0

    .line 153
    invoke-direct/range {v0 .. v6}, Landroidx/constraintlayout/core/widgets/analyzer/e;->a(Landroidx/constraintlayout/core/widgets/analyzer/f;IILandroidx/constraintlayout/core/widgets/analyzer/f;Ljava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/m;)V

    .line 156
    goto :goto_3

    .line 157
    :cond_7
    iget-object p3, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 159
    iget-object p3, p3, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 161
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 164
    move-result-object p3

    .line 165
    :goto_4
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 168
    move-result p4

    .line 169
    if-eqz p4, :cond_9

    .line 171
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 174
    move-result-object p4

    .line 175
    move-object v1, p4

    .line 176
    check-cast v1, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 178
    if-ne v1, v4, :cond_8

    .line 180
    iput-boolean p2, v6, Landroidx/constraintlayout/core/widgets/analyzer/m;->b:Z

    .line 182
    :cond_8
    const/4 v3, 0x0

    .line 183
    move-object v0, p0

    .line 184
    invoke-direct/range {v0 .. v6}, Landroidx/constraintlayout/core/widgets/analyzer/e;->a(Landroidx/constraintlayout/core/widgets/analyzer/f;IILandroidx/constraintlayout/core/widgets/analyzer/f;Ljava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/m;)V

    .line 187
    goto :goto_4

    .line 188
    :cond_9
    iget-object p3, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 190
    iget-object p3, p3, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 192
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 195
    move-result-object p3

    .line 196
    :goto_5
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 199
    move-result p4

    .line 200
    if-eqz p4, :cond_b

    .line 202
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 205
    move-result-object p4

    .line 206
    move-object v1, p4

    .line 207
    check-cast v1, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 209
    if-ne v1, v4, :cond_a

    .line 211
    iput-boolean p2, v6, Landroidx/constraintlayout/core/widgets/analyzer/m;->b:Z

    .line 213
    :cond_a
    const/4 v3, 0x1

    .line 214
    move-object v0, p0

    .line 215
    invoke-direct/range {v0 .. v6}, Landroidx/constraintlayout/core/widgets/analyzer/e;->a(Landroidx/constraintlayout/core/widgets/analyzer/f;IILandroidx/constraintlayout/core/widgets/analyzer/f;Ljava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/m;)V

    .line 218
    goto :goto_5

    .line 219
    :cond_b
    if-ne v2, p2, :cond_c

    .line 221
    instance-of p2, p1, Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 223
    if-eqz p2, :cond_c

    .line 225
    check-cast p1, Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 227
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/n;->k:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 229
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 231
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 234
    move-result-object p1

    .line 235
    :goto_6
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 238
    move-result p2

    .line 239
    if-eqz p2, :cond_c

    .line 241
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 244
    move-result-object p2

    .line 245
    move-object v1, p2

    .line 246
    check-cast v1, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 248
    const/4 v3, 0x2

    .line 249
    move-object v0, p0

    .line 250
    invoke-direct/range {v0 .. v6}, Landroidx/constraintlayout/core/widgets/analyzer/e;->a(Landroidx/constraintlayout/core/widgets/analyzer/f;IILandroidx/constraintlayout/core/widgets/analyzer/f;Ljava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/m;)V

    .line 253
    goto :goto_6

    .line 254
    :cond_c
    :goto_7
    return-void
.end method

.method private b(Landroidx/constraintlayout/core/widgets/f;)Z
    .locals 21

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    iget-object v1, v0, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 5
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    move v4, v3

    .line 11
    :goto_0
    if-ge v4, v2, :cond_29

    .line 13
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v5

    .line 17
    add-int/lit8 v4, v4, 0x1

    .line 19
    move-object v7, v5

    .line 20
    check-cast v7, Landroidx/constraintlayout/core/widgets/e;

    .line 22
    iget-object v5, v7, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 24
    aget-object v6, v5, v3

    .line 26
    const/4 v12, 0x1

    .line 27
    aget-object v5, v5, v12

    .line 29
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->l0()I

    .line 32
    move-result v8

    .line 33
    const/16 v9, 0x8

    .line 35
    if-ne v8, v9, :cond_0

    .line 37
    iput-boolean v12, v7, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget v8, v7, Landroidx/constraintlayout/core/widgets/e;->B:F

    .line 42
    const/high16 v13, 0x3f800000    # 1.0f

    .line 44
    cmpg-float v8, v8, v13

    .line 46
    const/4 v9, 0x2

    .line 47
    if-gez v8, :cond_1

    .line 49
    sget-object v8, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 51
    if-ne v6, v8, :cond_1

    .line 53
    iput v9, v7, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 55
    :cond_1
    iget v8, v7, Landroidx/constraintlayout/core/widgets/e;->E:F

    .line 57
    cmpg-float v8, v8, v13

    .line 59
    if-gez v8, :cond_2

    .line 61
    sget-object v8, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 63
    if-ne v5, v8, :cond_2

    .line 65
    iput v9, v7, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 67
    :cond_2
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->A()F

    .line 70
    move-result v8

    .line 71
    const/4 v10, 0x0

    .line 72
    cmpl-float v8, v8, v10

    .line 74
    const/4 v10, 0x3

    .line 75
    if-lez v8, :cond_8

    .line 77
    sget-object v8, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 79
    if-ne v6, v8, :cond_4

    .line 81
    sget-object v11, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 83
    if-eq v5, v11, :cond_3

    .line 85
    sget-object v11, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 87
    if-ne v5, v11, :cond_4

    .line 89
    :cond_3
    iput v10, v7, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 91
    goto :goto_1

    .line 92
    :cond_4
    if-ne v5, v8, :cond_6

    .line 94
    sget-object v11, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 96
    if-eq v6, v11, :cond_5

    .line 98
    sget-object v11, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 100
    if-ne v6, v11, :cond_6

    .line 102
    :cond_5
    iput v10, v7, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 104
    goto :goto_1

    .line 105
    :cond_6
    if-ne v6, v8, :cond_8

    .line 107
    if-ne v5, v8, :cond_8

    .line 109
    iget v8, v7, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 111
    if-nez v8, :cond_7

    .line 113
    iput v10, v7, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 115
    :cond_7
    iget v8, v7, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 117
    if-nez v8, :cond_8

    .line 119
    iput v10, v7, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 121
    :cond_8
    :goto_1
    sget-object v8, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 123
    if-ne v6, v8, :cond_a

    .line 125
    iget v11, v7, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 127
    if-ne v11, v12, :cond_a

    .line 129
    iget-object v11, v7, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 131
    iget-object v11, v11, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 133
    if-eqz v11, :cond_9

    .line 135
    iget-object v11, v7, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 137
    iget-object v11, v11, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 139
    if-nez v11, :cond_a

    .line 141
    :cond_9
    sget-object v6, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 143
    :cond_a
    if-ne v5, v8, :cond_c

    .line 145
    iget v11, v7, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 147
    if-ne v11, v12, :cond_c

    .line 149
    iget-object v11, v7, Landroidx/constraintlayout/core/widgets/e;->R:Landroidx/constraintlayout/core/widgets/d;

    .line 151
    iget-object v11, v11, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 153
    if-eqz v11, :cond_b

    .line 155
    iget-object v11, v7, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 157
    iget-object v11, v11, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 159
    if-nez v11, :cond_c

    .line 161
    :cond_b
    sget-object v5, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 163
    :cond_c
    iget-object v11, v7, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 165
    iput-object v6, v11, Landroidx/constraintlayout/core/widgets/analyzer/p;->d:Landroidx/constraintlayout/core/widgets/e$b;

    .line 167
    iget v14, v7, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 169
    iput v14, v11, Landroidx/constraintlayout/core/widgets/analyzer/p;->a:I

    .line 171
    iget-object v11, v7, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 173
    iput-object v5, v11, Landroidx/constraintlayout/core/widgets/analyzer/p;->d:Landroidx/constraintlayout/core/widgets/e$b;

    .line 175
    iget v15, v7, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 177
    iput v15, v11, Landroidx/constraintlayout/core/widgets/analyzer/p;->a:I

    .line 179
    sget-object v11, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_PARENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 181
    move/from16 v16, v3

    .line 183
    if-eq v6, v11, :cond_d

    .line 185
    sget-object v3, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 187
    if-eq v6, v3, :cond_d

    .line 189
    sget-object v3, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 191
    if-ne v6, v3, :cond_f

    .line 193
    :cond_d
    if-eq v5, v11, :cond_e

    .line 195
    sget-object v3, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 197
    if-eq v5, v3, :cond_e

    .line 199
    sget-object v3, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 201
    if-ne v5, v3, :cond_f

    .line 203
    :cond_e
    move-object v10, v5

    .line 204
    move-object v8, v6

    .line 205
    goto/16 :goto_9

    .line 207
    :cond_f
    if-ne v6, v8, :cond_19

    .line 209
    move-object v3, v8

    .line 210
    const/high16 v17, 0x3f000000    # 0.5f

    .line 212
    sget-object v8, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 214
    move/from16 v18, v13

    .line 216
    if-eq v5, v8, :cond_11

    .line 218
    sget-object v13, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 220
    if-ne v5, v13, :cond_10

    .line 222
    goto :goto_2

    .line 223
    :cond_10
    move/from16 v20, v10

    .line 225
    move-object v10, v5

    .line 226
    move/from16 v5, v20

    .line 228
    goto/16 :goto_4

    .line 230
    :cond_11
    :goto_2
    if-ne v14, v10, :cond_14

    .line 232
    if-ne v5, v8, :cond_12

    .line 234
    const/4 v9, 0x0

    .line 235
    const/4 v11, 0x0

    .line 236
    move-object v10, v8

    .line 237
    move-object/from16 v6, p0

    .line 239
    invoke-direct/range {v6 .. v11}, Landroidx/constraintlayout/core/widgets/analyzer/e;->r(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/e$b;ILandroidx/constraintlayout/core/widgets/e$b;I)V

    .line 242
    :cond_12
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 245
    move-result v11

    .line 246
    int-to-float v3, v11

    .line 247
    iget v5, v7, Landroidx/constraintlayout/core/widgets/e;->f0:F

    .line 249
    mul-float/2addr v3, v5

    .line 250
    add-float v3, v3, v17

    .line 252
    float-to-int v9, v3

    .line 253
    sget-object v8, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 255
    move-object v10, v8

    .line 256
    move-object/from16 v6, p0

    .line 258
    invoke-direct/range {v6 .. v11}, Landroidx/constraintlayout/core/widgets/analyzer/e;->r(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/e$b;ILandroidx/constraintlayout/core/widgets/e$b;I)V

    .line 261
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 263
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 265
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 268
    move-result v5

    .line 269
    invoke-virtual {v3, v5}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 272
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 274
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 276
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 279
    move-result v5

    .line 280
    invoke-virtual {v3, v5}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 283
    iput-boolean v12, v7, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 285
    :cond_13
    :goto_3
    move/from16 v3, v16

    .line 287
    goto/16 :goto_0

    .line 289
    :cond_14
    if-ne v14, v12, :cond_15

    .line 291
    const/4 v9, 0x0

    .line 292
    const/4 v11, 0x0

    .line 293
    move-object/from16 v6, p0

    .line 295
    move-object v10, v5

    .line 296
    invoke-direct/range {v6 .. v11}, Landroidx/constraintlayout/core/widgets/analyzer/e;->r(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/e$b;ILandroidx/constraintlayout/core/widgets/e$b;I)V

    .line 299
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 301
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 303
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 306
    move-result v5

    .line 307
    iput v5, v3, Landroidx/constraintlayout/core/widgets/analyzer/g;->m:I

    .line 309
    goto :goto_3

    .line 310
    :cond_15
    move/from16 v20, v10

    .line 312
    move-object v10, v5

    .line 313
    move/from16 v5, v20

    .line 315
    if-ne v14, v9, :cond_17

    .line 317
    iget-object v8, v0, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 319
    aget-object v8, v8, v16

    .line 321
    sget-object v13, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 323
    if-eq v8, v13, :cond_16

    .line 325
    if-ne v8, v11, :cond_1a

    .line 327
    :cond_16
    iget v3, v7, Landroidx/constraintlayout/core/widgets/e;->B:F

    .line 329
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 332
    move-result v5

    .line 333
    int-to-float v5, v5

    .line 334
    mul-float/2addr v3, v5

    .line 335
    add-float v3, v3, v17

    .line 337
    float-to-int v9, v3

    .line 338
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 341
    move-result v11

    .line 342
    move-object/from16 v6, p0

    .line 344
    move-object v8, v13

    .line 345
    invoke-direct/range {v6 .. v11}, Landroidx/constraintlayout/core/widgets/analyzer/e;->r(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/e$b;ILandroidx/constraintlayout/core/widgets/e$b;I)V

    .line 348
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 350
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 352
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 355
    move-result v5

    .line 356
    invoke-virtual {v3, v5}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 359
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 361
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 363
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 366
    move-result v5

    .line 367
    invoke-virtual {v3, v5}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 370
    iput-boolean v12, v7, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 372
    goto :goto_3

    .line 373
    :cond_17
    iget-object v13, v7, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 375
    aget-object v9, v13, v16

    .line 377
    iget-object v9, v9, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 379
    if-eqz v9, :cond_18

    .line 381
    aget-object v9, v13, v12

    .line 383
    iget-object v9, v9, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 385
    if-nez v9, :cond_1a

    .line 387
    :cond_18
    const/4 v9, 0x0

    .line 388
    const/4 v11, 0x0

    .line 389
    move-object/from16 v6, p0

    .line 391
    invoke-direct/range {v6 .. v11}, Landroidx/constraintlayout/core/widgets/analyzer/e;->r(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/e$b;ILandroidx/constraintlayout/core/widgets/e$b;I)V

    .line 394
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 396
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 398
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 401
    move-result v5

    .line 402
    invoke-virtual {v3, v5}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 405
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 407
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 409
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 412
    move-result v5

    .line 413
    invoke-virtual {v3, v5}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 416
    iput-boolean v12, v7, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 418
    goto/16 :goto_3

    .line 420
    :cond_19
    move v3, v10

    .line 421
    move-object v10, v5

    .line 422
    move v5, v3

    .line 423
    move-object v3, v8

    .line 424
    move/from16 v18, v13

    .line 426
    const/high16 v17, 0x3f000000    # 0.5f

    .line 428
    :cond_1a
    :goto_4
    if-ne v10, v3, :cond_1b

    .line 430
    sget-object v8, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 432
    if-eq v6, v8, :cond_1c

    .line 434
    sget-object v9, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 436
    if-ne v6, v9, :cond_1b

    .line 438
    goto :goto_5

    .line 439
    :cond_1b
    move-object v8, v6

    .line 440
    goto/16 :goto_7

    .line 442
    :cond_1c
    :goto_5
    if-ne v15, v5, :cond_1f

    .line 444
    if-ne v6, v8, :cond_1d

    .line 446
    const/4 v9, 0x0

    .line 447
    const/4 v11, 0x0

    .line 448
    move-object v10, v8

    .line 449
    move-object/from16 v6, p0

    .line 451
    invoke-direct/range {v6 .. v11}, Landroidx/constraintlayout/core/widgets/analyzer/e;->r(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/e$b;ILandroidx/constraintlayout/core/widgets/e$b;I)V

    .line 454
    :cond_1d
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 457
    move-result v9

    .line 458
    iget v3, v7, Landroidx/constraintlayout/core/widgets/e;->f0:F

    .line 460
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->B()I

    .line 463
    move-result v5

    .line 464
    const/4 v6, -0x1

    .line 465
    if-ne v5, v6, :cond_1e

    .line 467
    div-float v3, v18, v3

    .line 469
    :cond_1e
    int-to-float v5, v9

    .line 470
    mul-float/2addr v5, v3

    .line 471
    add-float v5, v5, v17

    .line 473
    float-to-int v11, v5

    .line 474
    sget-object v8, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 476
    move-object v10, v8

    .line 477
    move-object/from16 v6, p0

    .line 479
    invoke-direct/range {v6 .. v11}, Landroidx/constraintlayout/core/widgets/analyzer/e;->r(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/e$b;ILandroidx/constraintlayout/core/widgets/e$b;I)V

    .line 482
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 484
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 486
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 489
    move-result v5

    .line 490
    invoke-virtual {v3, v5}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 493
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 495
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 497
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 500
    move-result v5

    .line 501
    invoke-virtual {v3, v5}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 504
    iput-boolean v12, v7, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 506
    goto/16 :goto_3

    .line 508
    :cond_1f
    if-ne v15, v12, :cond_20

    .line 510
    const/4 v9, 0x0

    .line 511
    const/4 v11, 0x0

    .line 512
    move-object v10, v8

    .line 513
    move-object v8, v6

    .line 514
    move-object/from16 v6, p0

    .line 516
    invoke-direct/range {v6 .. v11}, Landroidx/constraintlayout/core/widgets/analyzer/e;->r(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/e$b;ILandroidx/constraintlayout/core/widgets/e$b;I)V

    .line 519
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 521
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 523
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 526
    move-result v5

    .line 527
    iput v5, v3, Landroidx/constraintlayout/core/widgets/analyzer/g;->m:I

    .line 529
    goto/16 :goto_3

    .line 531
    :cond_20
    move-object v9, v8

    .line 532
    move-object v8, v6

    .line 533
    const/4 v6, 0x2

    .line 534
    if-ne v15, v6, :cond_23

    .line 536
    iget-object v5, v0, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 538
    aget-object v5, v5, v12

    .line 540
    move-object v6, v10

    .line 541
    sget-object v10, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 543
    if-eq v5, v10, :cond_22

    .line 545
    if-ne v5, v11, :cond_21

    .line 547
    goto :goto_6

    .line 548
    :cond_21
    move-object v10, v6

    .line 549
    goto :goto_7

    .line 550
    :cond_22
    :goto_6
    iget v3, v7, Landroidx/constraintlayout/core/widgets/e;->E:F

    .line 552
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 555
    move-result v9

    .line 556
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 559
    move-result v5

    .line 560
    int-to-float v5, v5

    .line 561
    mul-float/2addr v3, v5

    .line 562
    add-float v3, v3, v17

    .line 564
    float-to-int v11, v3

    .line 565
    move-object/from16 v6, p0

    .line 567
    invoke-direct/range {v6 .. v11}, Landroidx/constraintlayout/core/widgets/analyzer/e;->r(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/e$b;ILandroidx/constraintlayout/core/widgets/e$b;I)V

    .line 570
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 572
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 574
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 577
    move-result v5

    .line 578
    invoke-virtual {v3, v5}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 581
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 583
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 585
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 588
    move-result v5

    .line 589
    invoke-virtual {v3, v5}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 592
    iput-boolean v12, v7, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 594
    goto/16 :goto_3

    .line 596
    :cond_23
    move-object v6, v10

    .line 597
    iget-object v10, v7, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 599
    const/16 v19, 0x2

    .line 601
    aget-object v11, v10, v19

    .line 603
    iget-object v11, v11, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 605
    if-eqz v11, :cond_24

    .line 607
    aget-object v5, v10, v5

    .line 609
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 611
    if-nez v5, :cond_21

    .line 613
    :cond_24
    move-object v8, v9

    .line 614
    const/4 v9, 0x0

    .line 615
    const/4 v11, 0x0

    .line 616
    move-object v10, v6

    .line 617
    move-object/from16 v6, p0

    .line 619
    invoke-direct/range {v6 .. v11}, Landroidx/constraintlayout/core/widgets/analyzer/e;->r(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/e$b;ILandroidx/constraintlayout/core/widgets/e$b;I)V

    .line 622
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 624
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 626
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 629
    move-result v5

    .line 630
    invoke-virtual {v3, v5}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 633
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 635
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 637
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 640
    move-result v5

    .line 641
    invoke-virtual {v3, v5}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 644
    iput-boolean v12, v7, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 646
    goto/16 :goto_3

    .line 648
    :goto_7
    if-ne v8, v3, :cond_13

    .line 650
    if-ne v10, v3, :cond_13

    .line 652
    if-eq v14, v12, :cond_26

    .line 654
    if-ne v15, v12, :cond_25

    .line 656
    goto :goto_8

    .line 657
    :cond_25
    const/4 v6, 0x2

    .line 658
    if-ne v15, v6, :cond_13

    .line 660
    if-ne v14, v6, :cond_13

    .line 662
    iget-object v3, v0, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 664
    aget-object v5, v3, v16

    .line 666
    sget-object v8, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 668
    if-ne v5, v8, :cond_13

    .line 670
    aget-object v3, v3, v12

    .line 672
    if-ne v3, v8, :cond_13

    .line 674
    iget v3, v7, Landroidx/constraintlayout/core/widgets/e;->B:F

    .line 676
    iget v5, v7, Landroidx/constraintlayout/core/widgets/e;->E:F

    .line 678
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 681
    move-result v6

    .line 682
    int-to-float v6, v6

    .line 683
    mul-float/2addr v3, v6

    .line 684
    add-float v3, v3, v17

    .line 686
    float-to-int v9, v3

    .line 687
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 690
    move-result v3

    .line 691
    int-to-float v3, v3

    .line 692
    mul-float/2addr v5, v3

    .line 693
    add-float v5, v5, v17

    .line 695
    float-to-int v11, v5

    .line 696
    move-object v10, v8

    .line 697
    move-object/from16 v6, p0

    .line 699
    invoke-direct/range {v6 .. v11}, Landroidx/constraintlayout/core/widgets/analyzer/e;->r(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/e$b;ILandroidx/constraintlayout/core/widgets/e$b;I)V

    .line 702
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 704
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 706
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 709
    move-result v5

    .line 710
    invoke-virtual {v3, v5}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 713
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 715
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 717
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 720
    move-result v5

    .line 721
    invoke-virtual {v3, v5}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 724
    iput-boolean v12, v7, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 726
    goto/16 :goto_3

    .line 728
    :cond_26
    :goto_8
    sget-object v8, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 730
    const/4 v9, 0x0

    .line 731
    const/4 v11, 0x0

    .line 732
    move-object v10, v8

    .line 733
    move-object/from16 v6, p0

    .line 735
    invoke-direct/range {v6 .. v11}, Landroidx/constraintlayout/core/widgets/analyzer/e;->r(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/e$b;ILandroidx/constraintlayout/core/widgets/e$b;I)V

    .line 738
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 740
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 742
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 745
    move-result v5

    .line 746
    iput v5, v3, Landroidx/constraintlayout/core/widgets/analyzer/g;->m:I

    .line 748
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 750
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 752
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 755
    move-result v5

    .line 756
    iput v5, v3, Landroidx/constraintlayout/core/widgets/analyzer/g;->m:I

    .line 758
    goto/16 :goto_3

    .line 760
    :goto_9
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 763
    move-result v3

    .line 764
    if-ne v8, v11, :cond_27

    .line 766
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 769
    move-result v3

    .line 770
    iget-object v5, v7, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 772
    iget v5, v5, Landroidx/constraintlayout/core/widgets/d;->g:I

    .line 774
    sub-int/2addr v3, v5

    .line 775
    iget-object v5, v7, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 777
    iget v5, v5, Landroidx/constraintlayout/core/widgets/d;->g:I

    .line 779
    sub-int/2addr v3, v5

    .line 780
    sget-object v6, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 782
    move-object v8, v6

    .line 783
    :cond_27
    move v9, v3

    .line 784
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 787
    move-result v3

    .line 788
    if-ne v10, v11, :cond_28

    .line 790
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 793
    move-result v3

    .line 794
    iget-object v5, v7, Landroidx/constraintlayout/core/widgets/e;->R:Landroidx/constraintlayout/core/widgets/d;

    .line 796
    iget v5, v5, Landroidx/constraintlayout/core/widgets/d;->g:I

    .line 798
    sub-int/2addr v3, v5

    .line 799
    iget-object v5, v7, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 801
    iget v5, v5, Landroidx/constraintlayout/core/widgets/d;->g:I

    .line 803
    sub-int/2addr v3, v5

    .line 804
    sget-object v5, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 806
    move-object v10, v5

    .line 807
    :cond_28
    move-object/from16 v6, p0

    .line 809
    move v11, v3

    .line 810
    invoke-direct/range {v6 .. v11}, Landroidx/constraintlayout/core/widgets/analyzer/e;->r(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/e$b;ILandroidx/constraintlayout/core/widgets/e$b;I)V

    .line 813
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 815
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 817
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 820
    move-result v5

    .line 821
    invoke-virtual {v3, v5}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 824
    iget-object v3, v7, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 826
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 828
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 831
    move-result v5

    .line 832
    invoke-virtual {v3, v5}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 835
    iput-boolean v12, v7, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 837
    goto/16 :goto_3

    .line 839
    :cond_29
    move/from16 v16, v3

    .line 841
    return v16
.end method

.method private e(Landroidx/constraintlayout/core/widgets/f;I)I
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->i:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    const-wide/16 v1, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    if-ge v3, v0, :cond_0

    .line 12
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->i:Ljava/util/ArrayList;

    .line 14
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v4

    .line 18
    check-cast v4, Landroidx/constraintlayout/core/widgets/analyzer/m;

    .line 20
    invoke-virtual {v4, p1, p2}, Landroidx/constraintlayout/core/widgets/analyzer/m;->b(Landroidx/constraintlayout/core/widgets/f;I)J

    .line 23
    move-result-wide v4

    .line 24
    invoke-static {v1, v2, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 27
    move-result-wide v1

    .line 28
    add-int/lit8 v3, v3, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    long-to-int p1, v1

    .line 32
    return p1
.end method

.method private j()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->e:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v1

    .line 7
    const-string v2, "digraph {\n"

    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    if-ge v3, v1, :cond_0

    .line 12
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v4

    .line 16
    add-int/lit8 v3, v3, 0x1

    .line 18
    check-cast v4, Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 20
    invoke-direct {p0, v4, v2}, Landroidx/constraintlayout/core/widgets/analyzer/e;->m(Landroidx/constraintlayout/core/widgets/analyzer/p;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    move-result-object v2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const-string v0, "\n}\n"

    .line 27
    invoke-static {v2, v0}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    move-result-object v0

    .line 31
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 33
    new-instance v2, Ljava/lang/StringBuilder;

    .line 35
    const-string v3, "content:<<\n"

    .line 37
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    const-string v0, "\n>>"

    .line 45
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 55
    return-void
.end method

.method private k(Landroidx/constraintlayout/core/widgets/analyzer/p;ILjava/util/ArrayList;)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/constraintlayout/core/widgets/analyzer/p;",
            "I",
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/widgets/analyzer/m;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    iget-object v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 5
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 7
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v1

    .line 11
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_2

    .line 17
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Landroidx/constraintlayout/core/widgets/analyzer/d;

    .line 23
    instance-of v3, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 25
    if-eqz v3, :cond_1

    .line 27
    move-object v5, v2

    .line 28
    check-cast v5, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 30
    iget-object v8, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 32
    const/4 v10, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    move-object/from16 v4, p0

    .line 36
    move/from16 v6, p2

    .line 38
    move-object/from16 v9, p3

    .line 40
    invoke-direct/range {v4 .. v10}, Landroidx/constraintlayout/core/widgets/analyzer/e;->a(Landroidx/constraintlayout/core/widgets/analyzer/f;IILandroidx/constraintlayout/core/widgets/analyzer/f;Ljava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/m;)V

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    instance-of v3, v2, Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 46
    if-eqz v3, :cond_0

    .line 48
    check-cast v2, Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 50
    iget-object v12, v2, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 52
    iget-object v15, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 54
    const/16 v17, 0x0

    .line 56
    const/4 v14, 0x0

    .line 57
    move-object/from16 v11, p0

    .line 59
    move/from16 v13, p2

    .line 61
    move-object/from16 v16, p3

    .line 63
    invoke-direct/range {v11 .. v17}, Landroidx/constraintlayout/core/widgets/analyzer/e;->a(Landroidx/constraintlayout/core/widgets/analyzer/f;IILandroidx/constraintlayout/core/widgets/analyzer/f;Ljava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/m;)V

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    iget-object v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 69
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 71
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 74
    move-result-object v1

    .line 75
    :cond_3
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_5

    .line 81
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Landroidx/constraintlayout/core/widgets/analyzer/d;

    .line 87
    instance-of v3, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 89
    if-eqz v3, :cond_4

    .line 91
    move-object v12, v2

    .line 92
    check-cast v12, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 94
    iget-object v15, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 96
    const/16 v17, 0x0

    .line 98
    const/4 v14, 0x1

    .line 99
    move-object/from16 v11, p0

    .line 101
    move/from16 v13, p2

    .line 103
    move-object/from16 v16, p3

    .line 105
    invoke-direct/range {v11 .. v17}, Landroidx/constraintlayout/core/widgets/analyzer/e;->a(Landroidx/constraintlayout/core/widgets/analyzer/f;IILandroidx/constraintlayout/core/widgets/analyzer/f;Ljava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/m;)V

    .line 108
    goto :goto_1

    .line 109
    :cond_4
    instance-of v3, v2, Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 111
    if-eqz v3, :cond_3

    .line 113
    check-cast v2, Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 115
    iget-object v12, v2, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 117
    iget-object v15, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 119
    const/16 v17, 0x0

    .line 121
    const/4 v14, 0x1

    .line 122
    move-object/from16 v11, p0

    .line 124
    move/from16 v13, p2

    .line 126
    move-object/from16 v16, p3

    .line 128
    invoke-direct/range {v11 .. v17}, Landroidx/constraintlayout/core/widgets/analyzer/e;->a(Landroidx/constraintlayout/core/widgets/analyzer/f;IILandroidx/constraintlayout/core/widgets/analyzer/f;Ljava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/m;)V

    .line 131
    goto :goto_1

    .line 132
    :cond_5
    const/4 v1, 0x1

    .line 133
    move/from16 v13, p2

    .line 135
    if-ne v13, v1, :cond_7

    .line 137
    check-cast v0, Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 139
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/n;->k:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 141
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 143
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 146
    move-result-object v0

    .line 147
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 150
    move-result v1

    .line 151
    if-eqz v1, :cond_7

    .line 153
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 156
    move-result-object v1

    .line 157
    check-cast v1, Landroidx/constraintlayout/core/widgets/analyzer/d;

    .line 159
    instance-of v2, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 161
    if-eqz v2, :cond_6

    .line 163
    move-object v12, v1

    .line 164
    check-cast v12, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 166
    const/4 v15, 0x0

    .line 167
    const/16 v17, 0x0

    .line 169
    const/4 v14, 0x2

    .line 170
    move-object/from16 v11, p0

    .line 172
    move-object/from16 v16, p3

    .line 174
    invoke-direct/range {v11 .. v17}, Landroidx/constraintlayout/core/widgets/analyzer/e;->a(Landroidx/constraintlayout/core/widgets/analyzer/f;IILandroidx/constraintlayout/core/widgets/analyzer/f;Ljava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/m;)V

    .line 177
    :cond_6
    move/from16 v13, p2

    .line 179
    goto :goto_2

    .line 180
    :cond_7
    return-void
.end method

.method private l(Landroidx/constraintlayout/core/widgets/analyzer/c;Ljava/lang/String;)Ljava/lang/String;
    .locals 7

    .prologue
    .line 1
    iget v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->f:I

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    const-string v2, "subgraph cluster_"

    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    iget-object v2, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 12
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/e;->y()Ljava/lang/String;

    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    if-nez v0, :cond_0

    .line 21
    const-string v2, "_h"

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const-string v2, "_v"

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    :goto_0
    const-string v2, " {\n"

    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/c;->k:Ljava/util/ArrayList;

    .line 39
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 42
    move-result v2

    .line 43
    const-string v3, ""

    .line 45
    const/4 v4, 0x0

    .line 46
    :goto_1
    if-ge v4, v2, :cond_2

    .line 48
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 51
    move-result-object v5

    .line 52
    add-int/lit8 v4, v4, 0x1

    .line 54
    check-cast v5, Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 56
    iget-object v6, v5, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 58
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->y()Ljava/lang/String;

    .line 61
    move-result-object v6

    .line 62
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    if-nez v0, :cond_1

    .line 67
    const-string v6, "_HORIZONTAL"

    .line 69
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    goto :goto_2

    .line 73
    :cond_1
    const-string v6, "_VERTICAL"

    .line 75
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    :goto_2
    const-string v6, ";\n"

    .line 80
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    invoke-direct {p0, v5, v3}, Landroidx/constraintlayout/core/widgets/analyzer/e;->m(Landroidx/constraintlayout/core/widgets/analyzer/p;Ljava/lang/String;)Ljava/lang/String;

    .line 86
    move-result-object v3

    .line 87
    goto :goto_1

    .line 88
    :cond_2
    const-string p1, "}\n"

    .line 90
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    new-instance p1, Ljava/lang/StringBuilder;

    .line 95
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 107
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    move-result-object p1

    .line 111
    return-object p1
.end method

.method private m(Landroidx/constraintlayout/core/widgets/analyzer/p;Ljava/lang/String;)Ljava/lang/String;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 3
    iget-object v1, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 7
    invoke-direct {v2, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    instance-of v3, p1, Landroidx/constraintlayout/core/widgets/analyzer/k;

    .line 12
    if-nez v3, :cond_0

    .line 14
    iget-object v3, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 16
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_0

    .line 22
    iget-object v3, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 24
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_0

    .line 30
    iget-object v3, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 32
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_0

    .line 38
    iget-object v3, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 40
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_0

    .line 46
    return-object p2

    .line 47
    :cond_0
    invoke-direct {p0, p1}, Landroidx/constraintlayout/core/widgets/analyzer/e;->t(Landroidx/constraintlayout/core/widgets/analyzer/p;)Ljava/lang/String;

    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    invoke-direct {p0, v0, v1}, Landroidx/constraintlayout/core/widgets/analyzer/e;->q(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;)Z

    .line 57
    move-result v3

    .line 58
    invoke-direct {p0, v0, v3, p2}, Landroidx/constraintlayout/core/widgets/analyzer/e;->n(Landroidx/constraintlayout/core/widgets/analyzer/f;ZLjava/lang/String;)Ljava/lang/String;

    .line 61
    move-result-object p2

    .line 62
    invoke-direct {p0, v1, v3, p2}, Landroidx/constraintlayout/core/widgets/analyzer/e;->n(Landroidx/constraintlayout/core/widgets/analyzer/f;ZLjava/lang/String;)Ljava/lang/String;

    .line 65
    move-result-object p2

    .line 66
    instance-of v4, p1, Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 68
    if-eqz v4, :cond_1

    .line 70
    move-object v5, p1

    .line 71
    check-cast v5, Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 73
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/analyzer/n;->k:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 75
    invoke-direct {p0, v5, v3, p2}, Landroidx/constraintlayout/core/widgets/analyzer/e;->n(Landroidx/constraintlayout/core/widgets/analyzer/f;ZLjava/lang/String;)Ljava/lang/String;

    .line 78
    move-result-object p2

    .line 79
    :cond_1
    instance-of v3, p1, Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 81
    const/4 v5, 0x0

    .line 82
    const-string v6, " -> "

    .line 84
    const-string v7, "\n"

    .line 86
    if-nez v3, :cond_7

    .line 88
    instance-of v3, p1, Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 90
    if-eqz v3, :cond_2

    .line 92
    move-object v8, p1

    .line 93
    check-cast v8, Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 95
    iget v8, v8, Landroidx/constraintlayout/core/widgets/analyzer/p;->f:I

    .line 97
    if-nez v8, :cond_2

    .line 99
    goto/16 :goto_1

    .line 101
    :cond_2
    if-nez v4, :cond_3

    .line 103
    if-eqz v3, :cond_b

    .line 105
    move-object v3, p1

    .line 106
    check-cast v3, Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 108
    iget v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->f:I

    .line 110
    const/4 v4, 0x1

    .line 111
    if-ne v3, v4, :cond_b

    .line 113
    :cond_3
    iget-object v3, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 115
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 118
    move-result-object v3

    .line 119
    sget-object v4, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 121
    if-eq v3, v4, :cond_5

    .line 123
    sget-object v4, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 125
    if-ne v3, v4, :cond_4

    .line 127
    goto :goto_0

    .line 128
    :cond_4
    sget-object v0, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 130
    if-ne v3, v0, :cond_b

    .line 132
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 134
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->A()F

    .line 137
    move-result v0

    .line 138
    cmpl-float v0, v0, v5

    .line 140
    if-lez v0, :cond_b

    .line 142
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 147
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->y()Ljava/lang/String;

    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    const-string v0, "_VERTICAL -> "

    .line 156
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 161
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->y()Ljava/lang/String;

    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    const-string v0, "_HORIZONTAL;\n"

    .line 170
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    goto/16 :goto_3

    .line 175
    :cond_5
    :goto_0
    iget-object v3, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 177
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 180
    move-result v3

    .line 181
    if-nez v3, :cond_6

    .line 183
    iget-object v3, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 185
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 188
    move-result v3

    .line 189
    if-eqz v3, :cond_6

    .line 191
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/analyzer/f;->d()Ljava/lang/String;

    .line 197
    move-result-object v1

    .line 198
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/analyzer/f;->d()Ljava/lang/String;

    .line 207
    move-result-object v0

    .line 208
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    goto/16 :goto_3

    .line 216
    :cond_6
    iget-object v3, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 218
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 221
    move-result v3

    .line 222
    if-eqz v3, :cond_b

    .line 224
    iget-object v3, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 226
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 229
    move-result v3

    .line 230
    if-nez v3, :cond_b

    .line 232
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/analyzer/f;->d()Ljava/lang/String;

    .line 238
    move-result-object v0

    .line 239
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 242
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/analyzer/f;->d()Ljava/lang/String;

    .line 248
    move-result-object v0

    .line 249
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 252
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    goto/16 :goto_3

    .line 257
    :cond_7
    :goto_1
    iget-object v3, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 259
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 262
    move-result-object v3

    .line 263
    sget-object v4, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 265
    if-eq v3, v4, :cond_9

    .line 267
    sget-object v4, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 269
    if-ne v3, v4, :cond_8

    .line 271
    goto :goto_2

    .line 272
    :cond_8
    sget-object v0, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 274
    if-ne v3, v0, :cond_b

    .line 276
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 278
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->A()F

    .line 281
    move-result v0

    .line 282
    cmpl-float v0, v0, v5

    .line 284
    if-lez v0, :cond_b

    .line 286
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 291
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->y()Ljava/lang/String;

    .line 294
    move-result-object v0

    .line 295
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 298
    const-string v0, "_HORIZONTAL -> "

    .line 300
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 303
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 305
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->y()Ljava/lang/String;

    .line 308
    move-result-object v0

    .line 309
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 312
    const-string v0, "_VERTICAL;\n"

    .line 314
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    goto :goto_3

    .line 318
    :cond_9
    :goto_2
    iget-object v3, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 320
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 323
    move-result v3

    .line 324
    if-nez v3, :cond_a

    .line 326
    iget-object v3, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 328
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 331
    move-result v3

    .line 332
    if-eqz v3, :cond_a

    .line 334
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 337
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/analyzer/f;->d()Ljava/lang/String;

    .line 340
    move-result-object v1

    .line 341
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 344
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 347
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/analyzer/f;->d()Ljava/lang/String;

    .line 350
    move-result-object v0

    .line 351
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 354
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 357
    goto :goto_3

    .line 358
    :cond_a
    iget-object v3, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 360
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 363
    move-result v3

    .line 364
    if-eqz v3, :cond_b

    .line 366
    iget-object v3, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 368
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 371
    move-result v3

    .line 372
    if-nez v3, :cond_b

    .line 374
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 377
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/analyzer/f;->d()Ljava/lang/String;

    .line 380
    move-result-object v0

    .line 381
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 384
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 387
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/analyzer/f;->d()Ljava/lang/String;

    .line 390
    move-result-object v0

    .line 391
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 394
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 397
    :cond_b
    :goto_3
    instance-of v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 399
    if-eqz v0, :cond_c

    .line 401
    check-cast p1, Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 403
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/core/widgets/analyzer/e;->l(Landroidx/constraintlayout/core/widgets/analyzer/c;Ljava/lang/String;)Ljava/lang/String;

    .line 406
    move-result-object p1

    .line 407
    return-object p1

    .line 408
    :cond_c
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 411
    move-result-object p1

    .line 412
    return-object p1
.end method

.method private n(Landroidx/constraintlayout/core/widgets/analyzer/f;ZLjava/lang/String;)Ljava/lang/String;
    .locals 5

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    iget-object p3, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 8
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    move-result-object p3

    .line 12
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_5

    .line 18
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 26
    const-string v3, "\n"

    .line 28
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/analyzer/f;->d()Ljava/lang/String;

    .line 34
    move-result-object v4

    .line 35
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    move-result-object v2

    .line 42
    const-string v4, " -> "

    .line 44
    invoke-static {v2, v4}, Landroidx/camera/core/processing/util/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/analyzer/f;->d()Ljava/lang/String;

    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    move-result-object v1

    .line 59
    iget v2, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 61
    if-gtz v2, :cond_0

    .line 63
    if-nez p2, :cond_0

    .line 65
    iget-object v2, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->d:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 67
    instance-of v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/k;

    .line 69
    if-eqz v2, :cond_4

    .line 71
    :cond_0
    const-string v2, "["

    .line 73
    invoke-static {v1, v2}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 76
    move-result-object v1

    .line 77
    iget v2, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 79
    if-lez v2, :cond_1

    .line 81
    const-string v2, "label=\""

    .line 83
    invoke-static {v1, v2}, Landroidx/camera/core/processing/util/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    move-result-object v1

    .line 87
    iget v2, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 89
    const-string v4, "\""

    .line 91
    invoke-static {v1, v2, v4}, Landroid/support/v4/media/b;->a(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    .line 94
    move-result-object v1

    .line 95
    if-eqz p2, :cond_1

    .line 97
    const-string v2, ","

    .line 99
    invoke-static {v1, v2}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 102
    move-result-object v1

    .line 103
    :cond_1
    if-eqz p2, :cond_2

    .line 105
    const-string v2, " style=dashed "

    .line 107
    invoke-static {v1, v2}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 110
    move-result-object v1

    .line 111
    :cond_2
    iget-object v2, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->d:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 113
    instance-of v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/k;

    .line 115
    if-eqz v2, :cond_3

    .line 117
    const-string v2, " style=bold,color=gray "

    .line 119
    invoke-static {v1, v2}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 122
    move-result-object v1

    .line 123
    :cond_3
    const-string v2, "]"

    .line 125
    invoke-static {v1, v2}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 128
    move-result-object v1

    .line 129
    :cond_4
    new-instance v2, Ljava/lang/StringBuilder;

    .line 131
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 134
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    move-result-object v1

    .line 144
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    goto/16 :goto_0

    .line 149
    :cond_5
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    move-result-object p1

    .line 153
    return-object p1
.end method

.method private q(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_1

    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 21
    if-eq v3, p2, :cond_0

    .line 23
    add-int/lit8 v2, v2, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    iget-object p2, p2, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 28
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 31
    move-result-object p2

    .line 32
    move v0, v1

    .line 33
    :cond_2
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_3

    .line 39
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 45
    if-eq v3, p1, :cond_2

    .line 47
    add-int/lit8 v0, v0, 0x1

    .line 49
    goto :goto_1

    .line 50
    :cond_3
    if-lez v2, :cond_4

    .line 52
    if-lez v0, :cond_4

    .line 54
    const/4 p1, 0x1

    .line 55
    return p1

    .line 56
    :cond_4
    return v1
.end method

.method private r(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/e$b;ILandroidx/constraintlayout/core/widgets/e$b;I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->h:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 3
    iput-object p2, v0, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->a:Landroidx/constraintlayout/core/widgets/e$b;

    .line 5
    iput-object p4, v0, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->b:Landroidx/constraintlayout/core/widgets/e$b;

    .line 7
    iput p3, v0, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->c:I

    .line 9
    iput p5, v0, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->d:I

    .line 11
    iget-object p2, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->g:Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 13
    invoke-interface {p2, p1, v0}, Landroidx/constraintlayout/core/widgets/analyzer/b$b;->c(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$a;)V

    .line 16
    iget-object p2, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->h:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 18
    iget p2, p2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->e:I

    .line 20
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 23
    iget-object p2, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->h:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 25
    iget p2, p2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->f:I

    .line 27
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 30
    iget-object p2, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->h:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 32
    iget-boolean p2, p2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->h:Z

    .line 34
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/widgets/e;->y1(Z)V

    .line 37
    iget-object p2, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->h:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 39
    iget p2, p2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->g:I

    .line 41
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/widgets/e;->h1(I)V

    .line 44
    return-void
.end method

.method private t(Landroidx/constraintlayout/core/widgets/analyzer/p;)Ljava/lang/String;
    .locals 9

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 3
    iget-object v1, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 5
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->y()Ljava/lang/String;

    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Ljava/lang/StringBuilder;

    .line 11
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    if-nez v0, :cond_0

    .line 16
    iget-object v3, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 18
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 21
    move-result-object v3

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v3, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 25
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 28
    move-result-object v3

    .line 29
    :goto_0
    iget-object v4, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->c:Landroidx/constraintlayout/core/widgets/analyzer/m;

    .line 31
    if-nez v0, :cond_1

    .line 33
    const-string v5, "_HORIZONTAL"

    .line 35
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const-string v5, "_VERTICAL"

    .line 41
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    :goto_1
    const-string v5, " [shape=none, label=<<TABLE BORDER=\"0\" CELLSPACING=\"0\" CELLPADDING=\"2\">  <TR>"

    .line 46
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    const-string v5, "    <TD "

    .line 51
    const-string v6, " BGCOLOR=\"green\""

    .line 53
    if-nez v0, :cond_3

    .line 55
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    iget-object v7, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 60
    iget-boolean v7, v7, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 62
    if-eqz v7, :cond_2

    .line 64
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    :cond_2
    const-string v7, " PORT=\"LEFT\" BORDER=\"1\">L</TD>"

    .line 69
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    goto :goto_2

    .line 73
    :cond_3
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    iget-object v7, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 78
    iget-boolean v7, v7, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 80
    if-eqz v7, :cond_4

    .line 82
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    :cond_4
    const-string v7, " PORT=\"TOP\" BORDER=\"1\">T</TD>"

    .line 87
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    :goto_2
    const-string v7, "    <TD BORDER=\"1\" "

    .line 92
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    iget-object v7, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 97
    iget-boolean v7, v7, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 99
    if-eqz v7, :cond_5

    .line 101
    iget-object v8, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 103
    iget-boolean v8, v8, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 105
    if-nez v8, :cond_5

    .line 107
    const-string v7, " BGCOLOR=\"green\" "

    .line 109
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    goto :goto_3

    .line 113
    :cond_5
    if-eqz v7, :cond_6

    .line 115
    const-string v7, " BGCOLOR=\"lightgray\" "

    .line 117
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    goto :goto_3

    .line 121
    :cond_6
    iget-object v7, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 123
    iget-boolean v7, v7, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 125
    if-eqz v7, :cond_7

    .line 127
    const-string v7, " BGCOLOR=\"yellow\" "

    .line 129
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    :cond_7
    :goto_3
    sget-object v7, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 134
    if-ne v3, v7, :cond_8

    .line 136
    const-string v3, "style=\"dashed\""

    .line 138
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    :cond_8
    const-string v3, ">"

    .line 143
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    if-eqz v4, :cond_9

    .line 151
    const-string v1, " ["

    .line 153
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    iget v1, v4, Landroidx/constraintlayout/core/widgets/analyzer/m;->f:I

    .line 158
    add-int/lit8 v1, v1, 0x1

    .line 160
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 163
    const-string v1, "/"

    .line 165
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    sget v1, Landroidx/constraintlayout/core/widgets/analyzer/m;->k:I

    .line 170
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 173
    const-string v1, "]"

    .line 175
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    :cond_9
    const-string v1, " </TD>"

    .line 180
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    if-nez v0, :cond_b

    .line 185
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 190
    iget-boolean p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 192
    if-eqz p1, :cond_a

    .line 194
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    :cond_a
    const-string p1, " PORT=\"RIGHT\" BORDER=\"1\">R</TD>"

    .line 199
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    goto :goto_4

    .line 203
    :cond_b
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    move-object v0, p1

    .line 207
    check-cast v0, Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 209
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/n;->k:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 211
    iget-boolean v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 213
    if-eqz v0, :cond_c

    .line 215
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    :cond_c
    const-string v0, " PORT=\"BASELINE\" BORDER=\"1\">b</TD>    <TD "

    .line 220
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 225
    iget-boolean p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 227
    if-eqz p1, :cond_d

    .line 229
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    :cond_d
    const-string p1, " PORT=\"BOTTOM\" BORDER=\"1\">B</TD>"

    .line 234
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    :goto_4
    const-string p1, "  </TR></TABLE>>];\n"

    .line 239
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 242
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 245
    move-result-object p1

    .line 246
    return-object p1
.end method


# virtual methods
.method public c()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->e:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/widgets/analyzer/e;->d(Ljava/util/ArrayList;)V

    .line 6
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->i:Ljava/util/ArrayList;

    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 11
    const/4 v0, 0x0

    .line 12
    sput v0, Landroidx/constraintlayout/core/widgets/analyzer/m;->k:I

    .line 14
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 16
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 18
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->i:Ljava/util/ArrayList;

    .line 20
    invoke-direct {p0, v1, v0, v2}, Landroidx/constraintlayout/core/widgets/analyzer/e;->k(Landroidx/constraintlayout/core/widgets/analyzer/p;ILjava/util/ArrayList;)V

    .line 23
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 25
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 27
    const/4 v2, 0x1

    .line 28
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->i:Ljava/util/ArrayList;

    .line 30
    invoke-direct {p0, v1, v2, v3}, Landroidx/constraintlayout/core/widgets/analyzer/e;->k(Landroidx/constraintlayout/core/widgets/analyzer/p;ILjava/util/ArrayList;)V

    .line 33
    iput-boolean v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->b:Z

    .line 35
    return-void
.end method

.method public d(Ljava/util/ArrayList;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/widgets/analyzer/p;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 4
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->d:Landroidx/constraintlayout/core/widgets/f;

    .line 6
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 8
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/analyzer/l;->f()V

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->d:Landroidx/constraintlayout/core/widgets/f;

    .line 13
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 15
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/analyzer/n;->f()V

    .line 18
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->d:Landroidx/constraintlayout/core/widgets/f;

    .line 20
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 22
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->d:Landroidx/constraintlayout/core/widgets/f;

    .line 27
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 29
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 32
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->d:Landroidx/constraintlayout/core/widgets/f;

    .line 34
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 36
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 39
    move-result v1

    .line 40
    const/4 v2, 0x0

    .line 41
    const/4 v3, 0x0

    .line 42
    move v4, v3

    .line 43
    :cond_0
    :goto_0
    if-ge v4, v1, :cond_8

    .line 45
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 48
    move-result-object v5

    .line 49
    add-int/lit8 v4, v4, 0x1

    .line 51
    check-cast v5, Landroidx/constraintlayout/core/widgets/e;

    .line 53
    instance-of v6, v5, Landroidx/constraintlayout/core/widgets/h;

    .line 55
    if-eqz v6, :cond_1

    .line 57
    new-instance v6, Landroidx/constraintlayout/core/widgets/analyzer/j;

    .line 59
    invoke-direct {v6, v5}, Landroidx/constraintlayout/core/widgets/analyzer/j;-><init>(Landroidx/constraintlayout/core/widgets/e;)V

    .line 62
    invoke-virtual {p1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    goto :goto_0

    .line 66
    :cond_1
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->B0()Z

    .line 69
    move-result v6

    .line 70
    if-eqz v6, :cond_4

    .line 72
    iget-object v6, v5, Landroidx/constraintlayout/core/widgets/e;->c:Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 74
    if-nez v6, :cond_2

    .line 76
    new-instance v6, Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 78
    invoke-direct {v6, v5, v3}, Landroidx/constraintlayout/core/widgets/analyzer/c;-><init>(Landroidx/constraintlayout/core/widgets/e;I)V

    .line 81
    iput-object v6, v5, Landroidx/constraintlayout/core/widgets/e;->c:Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 83
    :cond_2
    if-nez v2, :cond_3

    .line 85
    new-instance v2, Ljava/util/HashSet;

    .line 87
    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 90
    :cond_3
    iget-object v6, v5, Landroidx/constraintlayout/core/widgets/e;->c:Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 92
    invoke-virtual {v2, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 95
    goto :goto_1

    .line 96
    :cond_4
    iget-object v6, v5, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 98
    invoke-virtual {p1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 101
    :goto_1
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->D0()Z

    .line 104
    move-result v6

    .line 105
    if-eqz v6, :cond_7

    .line 107
    iget-object v6, v5, Landroidx/constraintlayout/core/widgets/e;->d:Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 109
    if-nez v6, :cond_5

    .line 111
    new-instance v6, Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 113
    const/4 v7, 0x1

    .line 114
    invoke-direct {v6, v5, v7}, Landroidx/constraintlayout/core/widgets/analyzer/c;-><init>(Landroidx/constraintlayout/core/widgets/e;I)V

    .line 117
    iput-object v6, v5, Landroidx/constraintlayout/core/widgets/e;->d:Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 119
    :cond_5
    if-nez v2, :cond_6

    .line 121
    new-instance v2, Ljava/util/HashSet;

    .line 123
    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 126
    :cond_6
    iget-object v6, v5, Landroidx/constraintlayout/core/widgets/e;->d:Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 128
    invoke-virtual {v2, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 131
    goto :goto_2

    .line 132
    :cond_7
    iget-object v6, v5, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 134
    invoke-virtual {p1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 137
    :goto_2
    instance-of v6, v5, Landroidx/constraintlayout/core/widgets/j;

    .line 139
    if-eqz v6, :cond_0

    .line 141
    new-instance v6, Landroidx/constraintlayout/core/widgets/analyzer/k;

    .line 143
    invoke-direct {v6, v5}, Landroidx/constraintlayout/core/widgets/analyzer/p;-><init>(Landroidx/constraintlayout/core/widgets/e;)V

    .line 146
    invoke-virtual {p1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    goto :goto_0

    .line 150
    :cond_8
    if-eqz v2, :cond_9

    .line 152
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 155
    :cond_9
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 158
    move-result v0

    .line 159
    move v1, v3

    .line 160
    :goto_3
    if-ge v1, v0, :cond_a

    .line 162
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 165
    move-result-object v2

    .line 166
    add-int/lit8 v1, v1, 0x1

    .line 168
    check-cast v2, Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 170
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/analyzer/p;->f()V

    .line 173
    goto :goto_3

    .line 174
    :cond_a
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 177
    move-result v0

    .line 178
    :goto_4
    if-ge v3, v0, :cond_c

    .line 180
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 183
    move-result-object v1

    .line 184
    add-int/lit8 v3, v3, 0x1

    .line 186
    check-cast v1, Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 188
    iget-object v2, v1, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 190
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->d:Landroidx/constraintlayout/core/widgets/f;

    .line 192
    if-ne v2, v4, :cond_b

    .line 194
    goto :goto_4

    .line 195
    :cond_b
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/analyzer/p;->d()V

    .line 198
    goto :goto_4

    .line 199
    :cond_c
    return-void
.end method

.method public f(Landroidx/constraintlayout/core/widgets/e$b;Landroidx/constraintlayout/core/widgets/e$b;)V
    .locals 8

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->b:Z

    .line 3
    if-eqz v0, :cond_4

    .line 5
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/analyzer/e;->c()V

    .line 8
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 10
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x0

    .line 17
    move v3, v2

    .line 18
    move v4, v3

    .line 19
    :cond_0
    :goto_0
    const/4 v5, 0x1

    .line 20
    if-ge v4, v1, :cond_1

    .line 22
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v6

    .line 26
    add-int/lit8 v4, v4, 0x1

    .line 28
    check-cast v6, Landroidx/constraintlayout/core/widgets/e;

    .line 30
    iget-object v7, v6, Landroidx/constraintlayout/core/widgets/e;->g:[Z

    .line 32
    aput-boolean v5, v7, v2

    .line 34
    aput-boolean v5, v7, v5

    .line 36
    instance-of v6, v6, Landroidx/constraintlayout/core/widgets/a;

    .line 38
    if-eqz v6, :cond_0

    .line 40
    move v3, v5

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    if-nez v3, :cond_4

    .line 44
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->i:Ljava/util/ArrayList;

    .line 46
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 49
    move-result v1

    .line 50
    move v3, v2

    .line 51
    :goto_1
    if-ge v3, v1, :cond_4

    .line 53
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 56
    move-result-object v4

    .line 57
    add-int/lit8 v3, v3, 0x1

    .line 59
    check-cast v4, Landroidx/constraintlayout/core/widgets/analyzer/m;

    .line 61
    sget-object v6, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 63
    if-ne p1, v6, :cond_2

    .line 65
    move v7, v5

    .line 66
    goto :goto_2

    .line 67
    :cond_2
    move v7, v2

    .line 68
    :goto_2
    if-ne p2, v6, :cond_3

    .line 70
    move v6, v5

    .line 71
    goto :goto_3

    .line 72
    :cond_3
    move v6, v2

    .line 73
    :goto_3
    invoke-virtual {v4, v7, v6}, Landroidx/constraintlayout/core/widgets/analyzer/m;->d(ZZ)V

    .line 76
    goto :goto_1

    .line 77
    :cond_4
    return-void
.end method

.method public g(Z)Z
    .locals 10

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->b:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    iget-boolean v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->c:Z

    .line 8
    if-eqz v0, :cond_2

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 12
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 14
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 17
    move-result v2

    .line 18
    move v3, v1

    .line 19
    :goto_0
    if-ge v3, v2, :cond_1

    .line 21
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v4

    .line 25
    add-int/lit8 v3, v3, 0x1

    .line 27
    check-cast v4, Landroidx/constraintlayout/core/widgets/e;

    .line 29
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->q()V

    .line 32
    iput-boolean v1, v4, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 34
    iget-object v5, v4, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 36
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/analyzer/l;->n()V

    .line 39
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 41
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/analyzer/n;->n()V

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 47
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->q()V

    .line 50
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 52
    iput-boolean v1, v0, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 54
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 56
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/analyzer/l;->n()V

    .line 59
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 61
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 63
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/analyzer/n;->n()V

    .line 66
    iput-boolean v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->c:Z

    .line 68
    :cond_2
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->d:Landroidx/constraintlayout/core/widgets/f;

    .line 70
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/widgets/analyzer/e;->b(Landroidx/constraintlayout/core/widgets/f;)Z

    .line 73
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 75
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/widgets/e;->g2(I)V

    .line 78
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 80
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/widgets/e;->h2(I)V

    .line 83
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 85
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/widgets/e;->z(I)Landroidx/constraintlayout/core/widgets/e$b;

    .line 88
    move-result-object v0

    .line 89
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 91
    const/4 v3, 0x1

    .line 92
    invoke-virtual {v2, v3}, Landroidx/constraintlayout/core/widgets/e;->z(I)Landroidx/constraintlayout/core/widgets/e$b;

    .line 95
    move-result-object v2

    .line 96
    iget-boolean v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->b:Z

    .line 98
    if-eqz v4, :cond_3

    .line 100
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/analyzer/e;->c()V

    .line 103
    :cond_3
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 105
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->o0()I

    .line 108
    move-result v4

    .line 109
    iget-object v5, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 111
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->p0()I

    .line 114
    move-result v5

    .line 115
    iget-object v6, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 117
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 119
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 121
    invoke-virtual {v6, v4}, Landroidx/constraintlayout/core/widgets/analyzer/f;->e(I)V

    .line 124
    iget-object v6, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 126
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 128
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 130
    invoke-virtual {v6, v5}, Landroidx/constraintlayout/core/widgets/analyzer/f;->e(I)V

    .line 133
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/analyzer/e;->s()V

    .line 136
    sget-object v6, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 138
    if-eq v0, v6, :cond_4

    .line 140
    if-ne v2, v6, :cond_8

    .line 142
    :cond_4
    if-eqz p1, :cond_6

    .line 144
    iget-object v6, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->e:Ljava/util/ArrayList;

    .line 146
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 149
    move-result v7

    .line 150
    move v8, v1

    .line 151
    :cond_5
    if-ge v8, v7, :cond_6

    .line 153
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 156
    move-result-object v9

    .line 157
    add-int/lit8 v8, v8, 0x1

    .line 159
    check-cast v9, Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 161
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/analyzer/p;->p()Z

    .line 164
    move-result v9

    .line 165
    if-nez v9, :cond_5

    .line 167
    move p1, v1

    .line 168
    :cond_6
    if-eqz p1, :cond_7

    .line 170
    sget-object v6, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 172
    if-ne v0, v6, :cond_7

    .line 174
    iget-object v6, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 176
    sget-object v7, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 178
    invoke-virtual {v6, v7}, Landroidx/constraintlayout/core/widgets/e;->E1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 181
    iget-object v6, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 183
    invoke-direct {p0, v6, v1}, Landroidx/constraintlayout/core/widgets/analyzer/e;->e(Landroidx/constraintlayout/core/widgets/f;I)I

    .line 186
    move-result v7

    .line 187
    invoke-virtual {v6, v7}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 190
    iget-object v6, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 192
    iget-object v7, v6, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 194
    iget-object v7, v7, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 196
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 199
    move-result v6

    .line 200
    invoke-virtual {v7, v6}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 203
    :cond_7
    if-eqz p1, :cond_8

    .line 205
    sget-object p1, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 207
    if-ne v2, p1, :cond_8

    .line 209
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 211
    sget-object v6, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 213
    invoke-virtual {p1, v6}, Landroidx/constraintlayout/core/widgets/e;->Z1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 216
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 218
    invoke-direct {p0, p1, v3}, Landroidx/constraintlayout/core/widgets/analyzer/e;->e(Landroidx/constraintlayout/core/widgets/f;I)I

    .line 221
    move-result v6

    .line 222
    invoke-virtual {p1, v6}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 225
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 227
    iget-object v6, p1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 229
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 231
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 234
    move-result p1

    .line 235
    invoke-virtual {v6, p1}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 238
    :cond_8
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 240
    iget-object v6, p1, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 242
    aget-object v6, v6, v1

    .line 244
    sget-object v7, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 246
    if-eq v6, v7, :cond_a

    .line 248
    sget-object v8, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_PARENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 250
    if-ne v6, v8, :cond_9

    .line 252
    goto :goto_1

    .line 253
    :cond_9
    move p1, v1

    .line 254
    goto :goto_2

    .line 255
    :cond_a
    :goto_1
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 258
    move-result p1

    .line 259
    add-int/2addr p1, v4

    .line 260
    iget-object v6, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 262
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 264
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 266
    invoke-virtual {v6, p1}, Landroidx/constraintlayout/core/widgets/analyzer/f;->e(I)V

    .line 269
    iget-object v6, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 271
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 273
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 275
    sub-int/2addr p1, v4

    .line 276
    invoke-virtual {v6, p1}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 279
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/analyzer/e;->s()V

    .line 282
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 284
    iget-object v4, p1, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 286
    aget-object v4, v4, v3

    .line 288
    if-eq v4, v7, :cond_b

    .line 290
    sget-object v6, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_PARENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 292
    if-ne v4, v6, :cond_c

    .line 294
    :cond_b
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 297
    move-result p1

    .line 298
    add-int/2addr p1, v5

    .line 299
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 301
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 303
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 305
    invoke-virtual {v4, p1}, Landroidx/constraintlayout/core/widgets/analyzer/f;->e(I)V

    .line 308
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 310
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 312
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 314
    sub-int/2addr p1, v5

    .line 315
    invoke-virtual {v4, p1}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 318
    :cond_c
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/analyzer/e;->s()V

    .line 321
    move p1, v3

    .line 322
    :goto_2
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->e:Ljava/util/ArrayList;

    .line 324
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 327
    move-result v5

    .line 328
    move v6, v1

    .line 329
    :goto_3
    if-ge v6, v5, :cond_e

    .line 331
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 334
    move-result-object v7

    .line 335
    add-int/lit8 v6, v6, 0x1

    .line 337
    check-cast v7, Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 339
    iget-object v8, v7, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 341
    iget-object v9, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 343
    if-ne v8, v9, :cond_d

    .line 345
    iget-boolean v8, v7, Landroidx/constraintlayout/core/widgets/analyzer/p;->g:Z

    .line 347
    if-nez v8, :cond_d

    .line 349
    goto :goto_3

    .line 350
    :cond_d
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/analyzer/p;->e()V

    .line 353
    goto :goto_3

    .line 354
    :cond_e
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->e:Ljava/util/ArrayList;

    .line 356
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 359
    move-result v5

    .line 360
    move v6, v1

    .line 361
    :cond_f
    :goto_4
    if-ge v6, v5, :cond_13

    .line 363
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 366
    move-result-object v7

    .line 367
    add-int/lit8 v6, v6, 0x1

    .line 369
    check-cast v7, Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 371
    if-nez p1, :cond_10

    .line 373
    iget-object v8, v7, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 375
    iget-object v9, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 377
    if-ne v8, v9, :cond_10

    .line 379
    goto :goto_4

    .line 380
    :cond_10
    iget-object v8, v7, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 382
    iget-boolean v8, v8, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 384
    if-nez v8, :cond_11

    .line 386
    goto :goto_5

    .line 387
    :cond_11
    iget-object v8, v7, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 389
    iget-boolean v8, v8, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 391
    if-nez v8, :cond_12

    .line 393
    instance-of v8, v7, Landroidx/constraintlayout/core/widgets/analyzer/j;

    .line 395
    if-nez v8, :cond_12

    .line 397
    goto :goto_5

    .line 398
    :cond_12
    iget-object v8, v7, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 400
    iget-boolean v8, v8, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 402
    if-nez v8, :cond_f

    .line 404
    instance-of v8, v7, Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 406
    if-nez v8, :cond_f

    .line 408
    instance-of v7, v7, Landroidx/constraintlayout/core/widgets/analyzer/j;

    .line 410
    if-nez v7, :cond_f

    .line 412
    goto :goto_5

    .line 413
    :cond_13
    move v1, v3

    .line 414
    :goto_5
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 416
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/core/widgets/e;->E1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 419
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 421
    invoke-virtual {p1, v2}, Landroidx/constraintlayout/core/widgets/e;->Z1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 424
    return v1
.end method

.method public h(Z)Z
    .locals 6

    .prologue
    .line 1
    iget-boolean p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->b:Z

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_1

    .line 6
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 8
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 10
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 13
    move-result v1

    .line 14
    move v2, v0

    .line 15
    :goto_0
    if-ge v2, v1, :cond_0

    .line 17
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v3

    .line 21
    add-int/lit8 v2, v2, 0x1

    .line 23
    check-cast v3, Landroidx/constraintlayout/core/widgets/e;

    .line 25
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/e;->q()V

    .line 28
    iput-boolean v0, v3, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 30
    iget-object v4, v3, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 32
    iget-object v5, v4, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 34
    iput-boolean v0, v5, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 36
    iput-boolean v0, v4, Landroidx/constraintlayout/core/widgets/analyzer/p;->g:Z

    .line 38
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/analyzer/l;->n()V

    .line 41
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 43
    iget-object v4, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 45
    iput-boolean v0, v4, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 47
    iput-boolean v0, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->g:Z

    .line 49
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/analyzer/n;->n()V

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 55
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->q()V

    .line 58
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 60
    iput-boolean v0, p1, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 62
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 64
    iget-object v1, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 66
    iput-boolean v0, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 68
    iput-boolean v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->g:Z

    .line 70
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/analyzer/l;->n()V

    .line 73
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 75
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 77
    iget-object v1, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 79
    iput-boolean v0, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 81
    iput-boolean v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->g:Z

    .line 83
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/analyzer/n;->n()V

    .line 86
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/analyzer/e;->c()V

    .line 89
    :cond_1
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->d:Landroidx/constraintlayout/core/widgets/f;

    .line 91
    invoke-direct {p0, p1}, Landroidx/constraintlayout/core/widgets/analyzer/e;->b(Landroidx/constraintlayout/core/widgets/f;)Z

    .line 94
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 96
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/core/widgets/e;->g2(I)V

    .line 99
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 101
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/core/widgets/e;->h2(I)V

    .line 104
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 106
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 108
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 110
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/core/widgets/analyzer/f;->e(I)V

    .line 113
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 115
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 117
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 119
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/core/widgets/analyzer/f;->e(I)V

    .line 122
    const/4 p1, 0x1

    .line 123
    return p1
.end method

.method public i(ZI)Z
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/widgets/e;->z(I)Landroidx/constraintlayout/core/widgets/e$b;

    .line 7
    move-result-object v0

    .line 8
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 10
    const/4 v3, 0x1

    .line 11
    invoke-virtual {v2, v3}, Landroidx/constraintlayout/core/widgets/e;->z(I)Landroidx/constraintlayout/core/widgets/e$b;

    .line 14
    move-result-object v2

    .line 15
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 17
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->o0()I

    .line 20
    move-result v4

    .line 21
    iget-object v5, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 23
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->p0()I

    .line 26
    move-result v5

    .line 27
    if-eqz p1, :cond_4

    .line 29
    sget-object v6, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 31
    if-eq v0, v6, :cond_0

    .line 33
    if-ne v2, v6, :cond_4

    .line 35
    :cond_0
    iget-object v6, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->e:Ljava/util/ArrayList;

    .line 37
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 40
    move-result v7

    .line 41
    move v8, v1

    .line 42
    :cond_1
    if-ge v8, v7, :cond_2

    .line 44
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 47
    move-result-object v9

    .line 48
    add-int/lit8 v8, v8, 0x1

    .line 50
    check-cast v9, Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 52
    iget v10, v9, Landroidx/constraintlayout/core/widgets/analyzer/p;->f:I

    .line 54
    if-ne v10, p2, :cond_1

    .line 56
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/analyzer/p;->p()Z

    .line 59
    move-result v9

    .line 60
    if-nez v9, :cond_1

    .line 62
    move p1, v1

    .line 63
    :cond_2
    if-nez p2, :cond_3

    .line 65
    if-eqz p1, :cond_4

    .line 67
    sget-object p1, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 69
    if-ne v0, p1, :cond_4

    .line 71
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 73
    sget-object v6, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 75
    invoke-virtual {p1, v6}, Landroidx/constraintlayout/core/widgets/e;->E1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 78
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 80
    invoke-direct {p0, p1, v1}, Landroidx/constraintlayout/core/widgets/analyzer/e;->e(Landroidx/constraintlayout/core/widgets/f;I)I

    .line 83
    move-result v6

    .line 84
    invoke-virtual {p1, v6}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 87
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 89
    iget-object v6, p1, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 91
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 93
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 96
    move-result p1

    .line 97
    invoke-virtual {v6, p1}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 100
    goto :goto_0

    .line 101
    :cond_3
    if-eqz p1, :cond_4

    .line 103
    sget-object p1, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 105
    if-ne v2, p1, :cond_4

    .line 107
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 109
    sget-object v6, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 111
    invoke-virtual {p1, v6}, Landroidx/constraintlayout/core/widgets/e;->Z1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 114
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 116
    invoke-direct {p0, p1, v3}, Landroidx/constraintlayout/core/widgets/analyzer/e;->e(Landroidx/constraintlayout/core/widgets/f;I)I

    .line 119
    move-result v6

    .line 120
    invoke-virtual {p1, v6}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 123
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 125
    iget-object v6, p1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 127
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 129
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 132
    move-result p1

    .line 133
    invoke-virtual {v6, p1}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 136
    :cond_4
    :goto_0
    if-nez p2, :cond_6

    .line 138
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 140
    iget-object v5, p1, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 142
    aget-object v5, v5, v1

    .line 144
    sget-object v6, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 146
    if-eq v5, v6, :cond_5

    .line 148
    sget-object v6, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_PARENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 150
    if-ne v5, v6, :cond_7

    .line 152
    :cond_5
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 155
    move-result p1

    .line 156
    add-int/2addr p1, v4

    .line 157
    iget-object v5, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 159
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 161
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 163
    invoke-virtual {v5, p1}, Landroidx/constraintlayout/core/widgets/analyzer/f;->e(I)V

    .line 166
    iget-object v5, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 168
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 170
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 172
    sub-int/2addr p1, v4

    .line 173
    invoke-virtual {v5, p1}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 176
    :goto_1
    move p1, v3

    .line 177
    goto :goto_3

    .line 178
    :cond_6
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 180
    iget-object v4, p1, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 182
    aget-object v4, v4, v3

    .line 184
    sget-object v6, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 186
    if-eq v4, v6, :cond_8

    .line 188
    sget-object v6, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_PARENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 190
    if-ne v4, v6, :cond_7

    .line 192
    goto :goto_2

    .line 193
    :cond_7
    move p1, v1

    .line 194
    goto :goto_3

    .line 195
    :cond_8
    :goto_2
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 198
    move-result p1

    .line 199
    add-int/2addr p1, v5

    .line 200
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 202
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 204
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 206
    invoke-virtual {v4, p1}, Landroidx/constraintlayout/core/widgets/analyzer/f;->e(I)V

    .line 209
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 211
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 213
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 215
    sub-int/2addr p1, v5

    .line 216
    invoke-virtual {v4, p1}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 219
    goto :goto_1

    .line 220
    :goto_3
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/analyzer/e;->s()V

    .line 223
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->e:Ljava/util/ArrayList;

    .line 225
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 228
    move-result v5

    .line 229
    move v6, v1

    .line 230
    :goto_4
    if-ge v6, v5, :cond_b

    .line 232
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 235
    move-result-object v7

    .line 236
    add-int/lit8 v6, v6, 0x1

    .line 238
    check-cast v7, Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 240
    iget v8, v7, Landroidx/constraintlayout/core/widgets/analyzer/p;->f:I

    .line 242
    if-eq v8, p2, :cond_9

    .line 244
    goto :goto_4

    .line 245
    :cond_9
    iget-object v8, v7, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 247
    iget-object v9, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 249
    if-ne v8, v9, :cond_a

    .line 251
    iget-boolean v8, v7, Landroidx/constraintlayout/core/widgets/analyzer/p;->g:Z

    .line 253
    if-nez v8, :cond_a

    .line 255
    goto :goto_4

    .line 256
    :cond_a
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/analyzer/p;->e()V

    .line 259
    goto :goto_4

    .line 260
    :cond_b
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->e:Ljava/util/ArrayList;

    .line 262
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 265
    move-result v5

    .line 266
    move v6, v1

    .line 267
    :cond_c
    :goto_5
    if-ge v6, v5, :cond_11

    .line 269
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 272
    move-result-object v7

    .line 273
    add-int/lit8 v6, v6, 0x1

    .line 275
    check-cast v7, Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 277
    iget v8, v7, Landroidx/constraintlayout/core/widgets/analyzer/p;->f:I

    .line 279
    if-eq v8, p2, :cond_d

    .line 281
    goto :goto_5

    .line 282
    :cond_d
    if-nez p1, :cond_e

    .line 284
    iget-object v8, v7, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 286
    iget-object v9, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 288
    if-ne v8, v9, :cond_e

    .line 290
    goto :goto_5

    .line 291
    :cond_e
    iget-object v8, v7, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 293
    iget-boolean v8, v8, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 295
    if-nez v8, :cond_f

    .line 297
    goto :goto_6

    .line 298
    :cond_f
    iget-object v8, v7, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 300
    iget-boolean v8, v8, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 302
    if-nez v8, :cond_10

    .line 304
    goto :goto_6

    .line 305
    :cond_10
    instance-of v8, v7, Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 307
    if-nez v8, :cond_c

    .line 309
    iget-object v7, v7, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 311
    iget-boolean v7, v7, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 313
    if-nez v7, :cond_c

    .line 315
    goto :goto_6

    .line 316
    :cond_11
    move v1, v3

    .line 317
    :goto_6
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 319
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/core/widgets/e;->E1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 322
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 324
    invoke-virtual {p1, v2}, Landroidx/constraintlayout/core/widgets/e;->Z1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 327
    return v1
.end method

.method public o()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->b:Z

    .line 4
    return-void
.end method

.method public p()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->c:Z

    .line 4
    return-void
.end method

.method public s()V
    .locals 15

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->a:Landroidx/constraintlayout/core/widgets/f;

    .line 3
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    move v3, v2

    .line 11
    :cond_0
    :goto_0
    if-ge v3, v1, :cond_b

    .line 13
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v4

    .line 17
    add-int/lit8 v3, v3, 0x1

    .line 19
    move-object v6, v4

    .line 20
    check-cast v6, Landroidx/constraintlayout/core/widgets/e;

    .line 22
    iget-boolean v4, v6, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 24
    if-eqz v4, :cond_1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iget-object v4, v6, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 29
    aget-object v11, v4, v2

    .line 31
    const/4 v12, 0x1

    .line 32
    aget-object v4, v4, v12

    .line 34
    iget v5, v6, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 36
    iget v7, v6, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 38
    sget-object v9, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 40
    if-eq v11, v9, :cond_3

    .line 42
    sget-object v8, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 44
    if-ne v11, v8, :cond_2

    .line 46
    if-ne v5, v12, :cond_2

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    move v5, v2

    .line 50
    goto :goto_2

    .line 51
    :cond_3
    :goto_1
    move v5, v12

    .line 52
    :goto_2
    if-eq v4, v9, :cond_5

    .line 54
    sget-object v8, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 56
    if-ne v4, v8, :cond_4

    .line 58
    if-ne v7, v12, :cond_4

    .line 60
    goto :goto_3

    .line 61
    :cond_4
    move v7, v2

    .line 62
    goto :goto_4

    .line 63
    :cond_5
    :goto_3
    move v7, v12

    .line 64
    :goto_4
    iget-object v8, v6, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 66
    iget-object v8, v8, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 68
    iget-boolean v10, v8, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 70
    iget-object v13, v6, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 72
    iget-object v13, v13, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 74
    iget-boolean v14, v13, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 76
    if-eqz v10, :cond_6

    .line 78
    if-eqz v14, :cond_6

    .line 80
    sget-object v7, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 82
    iget v8, v8, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 84
    iget v10, v13, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 86
    move-object v9, v7

    .line 87
    move-object v5, p0

    .line 88
    invoke-direct/range {v5 .. v10}, Landroidx/constraintlayout/core/widgets/analyzer/e;->r(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/e$b;ILandroidx/constraintlayout/core/widgets/e$b;I)V

    .line 91
    iput-boolean v12, v6, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 93
    goto :goto_5

    .line 94
    :cond_6
    if-eqz v10, :cond_8

    .line 96
    if-eqz v7, :cond_8

    .line 98
    sget-object v7, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 100
    iget v8, v8, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 102
    iget v10, v13, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 104
    move-object v5, p0

    .line 105
    invoke-direct/range {v5 .. v10}, Landroidx/constraintlayout/core/widgets/analyzer/e;->r(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/e$b;ILandroidx/constraintlayout/core/widgets/e$b;I)V

    .line 108
    sget-object v5, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 110
    if-ne v4, v5, :cond_7

    .line 112
    iget-object v4, v6, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 114
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 116
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 119
    move-result v5

    .line 120
    iput v5, v4, Landroidx/constraintlayout/core/widgets/analyzer/g;->m:I

    .line 122
    goto :goto_5

    .line 123
    :cond_7
    iget-object v4, v6, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 125
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 127
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 130
    move-result v5

    .line 131
    invoke-virtual {v4, v5}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 134
    iput-boolean v12, v6, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 136
    goto :goto_5

    .line 137
    :cond_8
    move-object v7, v9

    .line 138
    if-eqz v14, :cond_a

    .line 140
    if-eqz v5, :cond_a

    .line 142
    iget v8, v8, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 144
    sget-object v9, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 146
    iget v10, v13, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 148
    move-object v5, p0

    .line 149
    invoke-direct/range {v5 .. v10}, Landroidx/constraintlayout/core/widgets/analyzer/e;->r(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/e$b;ILandroidx/constraintlayout/core/widgets/e$b;I)V

    .line 152
    sget-object v4, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 154
    if-ne v11, v4, :cond_9

    .line 156
    iget-object v4, v6, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 158
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 160
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 163
    move-result v5

    .line 164
    iput v5, v4, Landroidx/constraintlayout/core/widgets/analyzer/g;->m:I

    .line 166
    goto :goto_5

    .line 167
    :cond_9
    iget-object v4, v6, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 169
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 171
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 174
    move-result v5

    .line 175
    invoke-virtual {v4, v5}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 178
    iput-boolean v12, v6, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 180
    :cond_a
    :goto_5
    iget-boolean v4, v6, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 182
    if-eqz v4, :cond_0

    .line 184
    iget-object v4, v6, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 186
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/analyzer/n;->l:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 188
    if-eqz v4, :cond_0

    .line 190
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/e;->t()I

    .line 193
    move-result v5

    .line 194
    invoke-virtual {v4, v5}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 197
    goto/16 :goto_0

    .line 199
    :cond_b
    return-void
.end method

.method public u(Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/e;->g:Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 3
    return-void
.end method
