.class Landroidx/recyclerview/widget/y;
.super Ljava/lang/Object;
.source "OpReorderer.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/y$a;
    }
.end annotation


# instance fields
.field final a:Landroidx/recyclerview/widget/y$a;


# direct methods
.method constructor <init>(Landroidx/recyclerview/widget/y$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/recyclerview/widget/y;->a:Landroidx/recyclerview/widget/y$a;

    .line 6
    return-void
.end method

.method private a(Ljava/util/List;)I
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/recyclerview/widget/a$b;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    sub-int/2addr v0, v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ltz v0, :cond_2

    .line 10
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object v3

    .line 14
    check-cast v3, Landroidx/recyclerview/widget/a$b;

    .line 16
    iget v3, v3, Landroidx/recyclerview/widget/a$b;->a:I

    .line 18
    const/16 v4, 0x8

    .line 20
    if-ne v3, v4, :cond_0

    .line 22
    if-eqz v2, :cond_1

    .line 24
    return v0

    .line 25
    :cond_0
    move v2, v1

    .line 26
    :cond_1
    add-int/lit8 v0, v0, -0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_2
    const/4 p1, -0x1

    .line 30
    return p1
.end method

.method private c(Ljava/util/List;ILandroidx/recyclerview/widget/a$b;ILandroidx/recyclerview/widget/a$b;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/recyclerview/widget/a$b;",
            ">;I",
            "Landroidx/recyclerview/widget/a$b;",
            "I",
            "Landroidx/recyclerview/widget/a$b;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p3, Landroidx/recyclerview/widget/a$b;->d:I

    .line 3
    iget v1, p5, Landroidx/recyclerview/widget/a$b;->b:I

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    const/4 v2, -0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v2, 0x0

    .line 10
    :goto_0
    iget v3, p3, Landroidx/recyclerview/widget/a$b;->b:I

    .line 12
    if-ge v3, v1, :cond_1

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 16
    :cond_1
    if-gt v1, v3, :cond_2

    .line 18
    iget v1, p5, Landroidx/recyclerview/widget/a$b;->d:I

    .line 20
    add-int/2addr v3, v1

    .line 21
    iput v3, p3, Landroidx/recyclerview/widget/a$b;->b:I

    .line 23
    :cond_2
    iget v1, p5, Landroidx/recyclerview/widget/a$b;->b:I

    .line 25
    if-gt v1, v0, :cond_3

    .line 27
    iget v3, p5, Landroidx/recyclerview/widget/a$b;->d:I

    .line 29
    add-int/2addr v0, v3

    .line 30
    iput v0, p3, Landroidx/recyclerview/widget/a$b;->d:I

    .line 32
    :cond_3
    add-int/2addr v1, v2

    .line 33
    iput v1, p5, Landroidx/recyclerview/widget/a$b;->b:I

    .line 35
    invoke-interface {p1, p2, p5}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 38
    invoke-interface {p1, p4, p3}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 41
    return-void
.end method

.method private d(Ljava/util/List;II)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/recyclerview/widget/a$b;",
            ">;II)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    move-object v4, v0

    .line 6
    check-cast v4, Landroidx/recyclerview/widget/a$b;

    .line 8
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    move-object v6, v0

    .line 13
    check-cast v6, Landroidx/recyclerview/widget/a$b;

    .line 15
    iget v0, v6, Landroidx/recyclerview/widget/a$b;->a:I

    .line 17
    const/4 v1, 0x1

    .line 18
    if-eq v0, v1, :cond_2

    .line 20
    const/4 v1, 0x2

    .line 21
    if-eq v0, v1, :cond_1

    .line 23
    const/4 v1, 0x4

    .line 24
    if-eq v0, v1, :cond_0

    .line 26
    return-void

    .line 27
    :cond_0
    move-object v1, p0

    .line 28
    move-object v2, p1

    .line 29
    move v3, p2

    .line 30
    move v5, p3

    .line 31
    invoke-virtual/range {v1 .. v6}, Landroidx/recyclerview/widget/y;->f(Ljava/util/List;ILandroidx/recyclerview/widget/a$b;ILandroidx/recyclerview/widget/a$b;)V

    .line 34
    return-void

    .line 35
    :cond_1
    move-object v1, p0

    .line 36
    move-object v2, p1

    .line 37
    move v3, p2

    .line 38
    move v5, p3

    .line 39
    invoke-virtual/range {v1 .. v6}, Landroidx/recyclerview/widget/y;->e(Ljava/util/List;ILandroidx/recyclerview/widget/a$b;ILandroidx/recyclerview/widget/a$b;)V

    .line 42
    return-void

    .line 43
    :cond_2
    move-object v1, p0

    .line 44
    move-object v2, p1

    .line 45
    move v3, p2

    .line 46
    move v5, p3

    .line 47
    invoke-direct/range {v1 .. v6}, Landroidx/recyclerview/widget/y;->c(Ljava/util/List;ILandroidx/recyclerview/widget/a$b;ILandroidx/recyclerview/widget/a$b;)V

    .line 50
    return-void
.end method


# virtual methods
.method b(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/recyclerview/widget/a$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/y;->a(Ljava/util/List;)I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    add-int/lit8 v1, v0, 0x1

    .line 10
    invoke-direct {p0, p1, v0, v1}, Landroidx/recyclerview/widget/y;->d(Ljava/util/List;II)V

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void
.end method

.method e(Ljava/util/List;ILandroidx/recyclerview/widget/a$b;ILandroidx/recyclerview/widget/a$b;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/recyclerview/widget/a$b;",
            ">;I",
            "Landroidx/recyclerview/widget/a$b;",
            "I",
            "Landroidx/recyclerview/widget/a$b;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p3, Landroidx/recyclerview/widget/a$b;->b:I

    .line 3
    iget v1, p3, Landroidx/recyclerview/widget/a$b;->d:I

    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-ge v0, v1, :cond_1

    .line 9
    iget v4, p5, Landroidx/recyclerview/widget/a$b;->b:I

    .line 11
    if-ne v4, v0, :cond_0

    .line 13
    iget v4, p5, Landroidx/recyclerview/widget/a$b;->d:I

    .line 15
    sub-int v0, v1, v0

    .line 17
    if-ne v4, v0, :cond_0

    .line 19
    move v0, v3

    .line 20
    move v3, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move v0, v3

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget v4, p5, Landroidx/recyclerview/widget/a$b;->b:I

    .line 26
    add-int/lit8 v5, v1, 0x1

    .line 28
    if-ne v4, v5, :cond_2

    .line 30
    iget v4, p5, Landroidx/recyclerview/widget/a$b;->d:I

    .line 32
    sub-int/2addr v0, v1

    .line 33
    if-ne v4, v0, :cond_2

    .line 35
    move v0, v2

    .line 36
    move v3, v0

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    move v0, v2

    .line 39
    :goto_0
    iget v4, p5, Landroidx/recyclerview/widget/a$b;->b:I

    .line 41
    const/4 v5, 0x2

    .line 42
    if-ge v1, v4, :cond_3

    .line 44
    sub-int/2addr v4, v2

    .line 45
    iput v4, p5, Landroidx/recyclerview/widget/a$b;->b:I

    .line 47
    goto :goto_1

    .line 48
    :cond_3
    iget v6, p5, Landroidx/recyclerview/widget/a$b;->d:I

    .line 50
    add-int/2addr v4, v6

    .line 51
    if-ge v1, v4, :cond_4

    .line 53
    sub-int/2addr v6, v2

    .line 54
    iput v6, p5, Landroidx/recyclerview/widget/a$b;->d:I

    .line 56
    iput v5, p3, Landroidx/recyclerview/widget/a$b;->a:I

    .line 58
    iput v2, p3, Landroidx/recyclerview/widget/a$b;->d:I

    .line 60
    iget p2, p5, Landroidx/recyclerview/widget/a$b;->d:I

    .line 62
    if-nez p2, :cond_11

    .line 64
    invoke-interface {p1, p4}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 67
    iget-object p1, p0, Landroidx/recyclerview/widget/y;->a:Landroidx/recyclerview/widget/y$a;

    .line 69
    invoke-interface {p1, p5}, Landroidx/recyclerview/widget/y$a;->b(Landroidx/recyclerview/widget/a$b;)V

    .line 72
    return-void

    .line 73
    :cond_4
    :goto_1
    iget v1, p3, Landroidx/recyclerview/widget/a$b;->b:I

    .line 75
    iget v4, p5, Landroidx/recyclerview/widget/a$b;->b:I

    .line 77
    const/4 v6, 0x0

    .line 78
    if-gt v1, v4, :cond_5

    .line 80
    add-int/2addr v4, v2

    .line 81
    iput v4, p5, Landroidx/recyclerview/widget/a$b;->b:I

    .line 83
    goto :goto_2

    .line 84
    :cond_5
    iget v7, p5, Landroidx/recyclerview/widget/a$b;->d:I

    .line 86
    add-int/2addr v4, v7

    .line 87
    if-ge v1, v4, :cond_6

    .line 89
    sub-int/2addr v4, v1

    .line 90
    iget-object v7, p0, Landroidx/recyclerview/widget/y;->a:Landroidx/recyclerview/widget/y$a;

    .line 92
    add-int/2addr v1, v2

    .line 93
    invoke-interface {v7, v5, v1, v4, v6}, Landroidx/recyclerview/widget/y$a;->a(IIILjava/lang/Object;)Landroidx/recyclerview/widget/a$b;

    .line 96
    move-result-object v6

    .line 97
    iget v1, p3, Landroidx/recyclerview/widget/a$b;->b:I

    .line 99
    iget v2, p5, Landroidx/recyclerview/widget/a$b;->b:I

    .line 101
    sub-int/2addr v1, v2

    .line 102
    iput v1, p5, Landroidx/recyclerview/widget/a$b;->d:I

    .line 104
    :cond_6
    :goto_2
    if-eqz v3, :cond_7

    .line 106
    invoke-interface {p1, p2, p5}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 109
    invoke-interface {p1, p4}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 112
    iget-object p1, p0, Landroidx/recyclerview/widget/y;->a:Landroidx/recyclerview/widget/y$a;

    .line 114
    invoke-interface {p1, p3}, Landroidx/recyclerview/widget/y$a;->b(Landroidx/recyclerview/widget/a$b;)V

    .line 117
    return-void

    .line 118
    :cond_7
    if-eqz v0, :cond_b

    .line 120
    if-eqz v6, :cond_9

    .line 122
    iget v0, p3, Landroidx/recyclerview/widget/a$b;->b:I

    .line 124
    iget v1, v6, Landroidx/recyclerview/widget/a$b;->b:I

    .line 126
    if-le v0, v1, :cond_8

    .line 128
    iget v1, v6, Landroidx/recyclerview/widget/a$b;->d:I

    .line 130
    sub-int/2addr v0, v1

    .line 131
    iput v0, p3, Landroidx/recyclerview/widget/a$b;->b:I

    .line 133
    :cond_8
    iget v0, p3, Landroidx/recyclerview/widget/a$b;->d:I

    .line 135
    iget v1, v6, Landroidx/recyclerview/widget/a$b;->b:I

    .line 137
    if-le v0, v1, :cond_9

    .line 139
    iget v1, v6, Landroidx/recyclerview/widget/a$b;->d:I

    .line 141
    sub-int/2addr v0, v1

    .line 142
    iput v0, p3, Landroidx/recyclerview/widget/a$b;->d:I

    .line 144
    :cond_9
    iget v0, p3, Landroidx/recyclerview/widget/a$b;->b:I

    .line 146
    iget v1, p5, Landroidx/recyclerview/widget/a$b;->b:I

    .line 148
    if-le v0, v1, :cond_a

    .line 150
    iget v1, p5, Landroidx/recyclerview/widget/a$b;->d:I

    .line 152
    sub-int/2addr v0, v1

    .line 153
    iput v0, p3, Landroidx/recyclerview/widget/a$b;->b:I

    .line 155
    :cond_a
    iget v0, p3, Landroidx/recyclerview/widget/a$b;->d:I

    .line 157
    iget v1, p5, Landroidx/recyclerview/widget/a$b;->b:I

    .line 159
    if-le v0, v1, :cond_f

    .line 161
    iget v1, p5, Landroidx/recyclerview/widget/a$b;->d:I

    .line 163
    sub-int/2addr v0, v1

    .line 164
    iput v0, p3, Landroidx/recyclerview/widget/a$b;->d:I

    .line 166
    goto :goto_3

    .line 167
    :cond_b
    if-eqz v6, :cond_d

    .line 169
    iget v0, p3, Landroidx/recyclerview/widget/a$b;->b:I

    .line 171
    iget v1, v6, Landroidx/recyclerview/widget/a$b;->b:I

    .line 173
    if-lt v0, v1, :cond_c

    .line 175
    iget v1, v6, Landroidx/recyclerview/widget/a$b;->d:I

    .line 177
    sub-int/2addr v0, v1

    .line 178
    iput v0, p3, Landroidx/recyclerview/widget/a$b;->b:I

    .line 180
    :cond_c
    iget v0, p3, Landroidx/recyclerview/widget/a$b;->d:I

    .line 182
    iget v1, v6, Landroidx/recyclerview/widget/a$b;->b:I

    .line 184
    if-lt v0, v1, :cond_d

    .line 186
    iget v1, v6, Landroidx/recyclerview/widget/a$b;->d:I

    .line 188
    sub-int/2addr v0, v1

    .line 189
    iput v0, p3, Landroidx/recyclerview/widget/a$b;->d:I

    .line 191
    :cond_d
    iget v0, p3, Landroidx/recyclerview/widget/a$b;->b:I

    .line 193
    iget v1, p5, Landroidx/recyclerview/widget/a$b;->b:I

    .line 195
    if-lt v0, v1, :cond_e

    .line 197
    iget v1, p5, Landroidx/recyclerview/widget/a$b;->d:I

    .line 199
    sub-int/2addr v0, v1

    .line 200
    iput v0, p3, Landroidx/recyclerview/widget/a$b;->b:I

    .line 202
    :cond_e
    iget v0, p3, Landroidx/recyclerview/widget/a$b;->d:I

    .line 204
    iget v1, p5, Landroidx/recyclerview/widget/a$b;->b:I

    .line 206
    if-lt v0, v1, :cond_f

    .line 208
    iget v1, p5, Landroidx/recyclerview/widget/a$b;->d:I

    .line 210
    sub-int/2addr v0, v1

    .line 211
    iput v0, p3, Landroidx/recyclerview/widget/a$b;->d:I

    .line 213
    :cond_f
    :goto_3
    invoke-interface {p1, p2, p5}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 216
    iget p5, p3, Landroidx/recyclerview/widget/a$b;->b:I

    .line 218
    iget v0, p3, Landroidx/recyclerview/widget/a$b;->d:I

    .line 220
    if-eq p5, v0, :cond_10

    .line 222
    invoke-interface {p1, p4, p3}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 225
    goto :goto_4

    .line 226
    :cond_10
    invoke-interface {p1, p4}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 229
    :goto_4
    if-eqz v6, :cond_11

    .line 231
    invoke-interface {p1, p2, v6}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 234
    :cond_11
    return-void
.end method

.method f(Ljava/util/List;ILandroidx/recyclerview/widget/a$b;ILandroidx/recyclerview/widget/a$b;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/recyclerview/widget/a$b;",
            ">;I",
            "Landroidx/recyclerview/widget/a$b;",
            "I",
            "Landroidx/recyclerview/widget/a$b;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p3, Landroidx/recyclerview/widget/a$b;->d:I

    .line 3
    iget v1, p5, Landroidx/recyclerview/widget/a$b;->b:I

    .line 5
    const/4 v2, 0x4

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x0

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    sub-int/2addr v1, v3

    .line 11
    iput v1, p5, Landroidx/recyclerview/widget/a$b;->b:I

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget v5, p5, Landroidx/recyclerview/widget/a$b;->d:I

    .line 16
    add-int/2addr v1, v5

    .line 17
    if-ge v0, v1, :cond_1

    .line 19
    sub-int/2addr v5, v3

    .line 20
    iput v5, p5, Landroidx/recyclerview/widget/a$b;->d:I

    .line 22
    iget-object v0, p0, Landroidx/recyclerview/widget/y;->a:Landroidx/recyclerview/widget/y$a;

    .line 24
    iget v1, p3, Landroidx/recyclerview/widget/a$b;->b:I

    .line 26
    iget-object v5, p5, Landroidx/recyclerview/widget/a$b;->c:Ljava/lang/Object;

    .line 28
    invoke-interface {v0, v2, v1, v3, v5}, Landroidx/recyclerview/widget/y$a;->a(IIILjava/lang/Object;)Landroidx/recyclerview/widget/a$b;

    .line 31
    move-result-object v0

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    move-object v0, v4

    .line 34
    :goto_1
    iget v1, p3, Landroidx/recyclerview/widget/a$b;->b:I

    .line 36
    iget v5, p5, Landroidx/recyclerview/widget/a$b;->b:I

    .line 38
    if-gt v1, v5, :cond_2

    .line 40
    add-int/2addr v5, v3

    .line 41
    iput v5, p5, Landroidx/recyclerview/widget/a$b;->b:I

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    iget v6, p5, Landroidx/recyclerview/widget/a$b;->d:I

    .line 46
    add-int/2addr v5, v6

    .line 47
    if-ge v1, v5, :cond_3

    .line 49
    sub-int/2addr v5, v1

    .line 50
    iget-object v4, p0, Landroidx/recyclerview/widget/y;->a:Landroidx/recyclerview/widget/y$a;

    .line 52
    add-int/2addr v1, v3

    .line 53
    iget-object v3, p5, Landroidx/recyclerview/widget/a$b;->c:Ljava/lang/Object;

    .line 55
    invoke-interface {v4, v2, v1, v5, v3}, Landroidx/recyclerview/widget/y$a;->a(IIILjava/lang/Object;)Landroidx/recyclerview/widget/a$b;

    .line 58
    move-result-object v4

    .line 59
    iget v1, p5, Landroidx/recyclerview/widget/a$b;->d:I

    .line 61
    sub-int/2addr v1, v5

    .line 62
    iput v1, p5, Landroidx/recyclerview/widget/a$b;->d:I

    .line 64
    :cond_3
    :goto_2
    invoke-interface {p1, p4, p3}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 67
    iget p3, p5, Landroidx/recyclerview/widget/a$b;->d:I

    .line 69
    if-lez p3, :cond_4

    .line 71
    invoke-interface {p1, p2, p5}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 74
    goto :goto_3

    .line 75
    :cond_4
    invoke-interface {p1, p2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 78
    iget-object p3, p0, Landroidx/recyclerview/widget/y;->a:Landroidx/recyclerview/widget/y$a;

    .line 80
    invoke-interface {p3, p5}, Landroidx/recyclerview/widget/y$a;->b(Landroidx/recyclerview/widget/a$b;)V

    .line 83
    :goto_3
    if-eqz v0, :cond_5

    .line 85
    invoke-interface {p1, p2, v0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 88
    :cond_5
    if-eqz v4, :cond_6

    .line 90
    invoke-interface {p1, p2, v4}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 93
    :cond_6
    return-void
.end method
