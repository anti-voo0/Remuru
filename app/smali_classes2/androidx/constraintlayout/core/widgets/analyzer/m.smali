.class Landroidx/constraintlayout/core/widgets/analyzer/m;
.super Ljava/lang/Object;
.source "RunGroup.java"


# static fields
.field public static final h:I = 0x0

.field public static final i:I = 0x1

.field public static final j:I = 0x2

.field public static k:I


# instance fields
.field public a:I

.field public b:Z

.field c:Landroidx/constraintlayout/core/widgets/analyzer/p;

.field d:Landroidx/constraintlayout/core/widgets/analyzer/p;

.field e:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/widgets/analyzer/p;",
            ">;"
        }
    .end annotation
.end field

.field f:I

.field g:I


# direct methods
.method constructor <init>(Landroidx/constraintlayout/core/widgets/analyzer/p;I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->a:I

    .line 7
    iput-boolean v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->b:Z

    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->c:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 12
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->d:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 14
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->e:Ljava/util/ArrayList;

    .line 21
    sget v0, Landroidx/constraintlayout/core/widgets/analyzer/m;->k:I

    .line 23
    iput v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->f:I

    .line 25
    add-int/lit8 v0, v0, 0x1

    .line 27
    sput v0, Landroidx/constraintlayout/core/widgets/analyzer/m;->k:I

    .line 29
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->c:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 31
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->d:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 33
    iput p2, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->g:I

    .line 35
    return-void
.end method

.method private c(Landroidx/constraintlayout/core/widgets/analyzer/p;I)Z
    .locals 7

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 3
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->g:[Z

    .line 5
    aget-boolean v0, v0, p2

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 13
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 15
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 18
    move-result-object v0

    .line 19
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_5

    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Landroidx/constraintlayout/core/widgets/analyzer/d;

    .line 31
    instance-of v3, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 33
    if-eqz v3, :cond_1

    .line 35
    check-cast v2, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 37
    iget-object v3, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->d:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 39
    if-ne v3, p1, :cond_2

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 44
    if-ne v2, v3, :cond_1

    .line 46
    instance-of v3, p1, Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 48
    if-eqz v3, :cond_3

    .line 50
    move-object v3, p1

    .line 51
    check-cast v3, Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 53
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/c;->k:Ljava/util/ArrayList;

    .line 55
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 58
    move-result v4

    .line 59
    move v5, v1

    .line 60
    :goto_1
    if-ge v5, v4, :cond_4

    .line 62
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 65
    move-result-object v6

    .line 66
    add-int/lit8 v5, v5, 0x1

    .line 68
    check-cast v6, Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 70
    invoke-direct {p0, v6, p2}, Landroidx/constraintlayout/core/widgets/analyzer/m;->c(Landroidx/constraintlayout/core/widgets/analyzer/p;I)Z

    .line 73
    goto :goto_1

    .line 74
    :cond_3
    instance-of v3, p1, Landroidx/constraintlayout/core/widgets/analyzer/k;

    .line 76
    if-nez v3, :cond_4

    .line 78
    iget-object v3, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 80
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/e;->g:[Z

    .line 82
    aput-boolean v1, v3, p2

    .line 84
    :cond_4
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->d:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 86
    invoke-direct {p0, v2, p2}, Landroidx/constraintlayout/core/widgets/analyzer/m;->c(Landroidx/constraintlayout/core/widgets/analyzer/p;I)Z

    .line 89
    goto :goto_0

    .line 90
    :cond_5
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 92
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 94
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 97
    move-result-object v0

    .line 98
    :cond_6
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_a

    .line 104
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 107
    move-result-object v2

    .line 108
    check-cast v2, Landroidx/constraintlayout/core/widgets/analyzer/d;

    .line 110
    instance-of v3, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 112
    if-eqz v3, :cond_6

    .line 114
    check-cast v2, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 116
    iget-object v3, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->d:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 118
    if-ne v3, p1, :cond_7

    .line 120
    goto :goto_2

    .line 121
    :cond_7
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 123
    if-ne v2, v3, :cond_6

    .line 125
    instance-of v3, p1, Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 127
    if-eqz v3, :cond_8

    .line 129
    move-object v3, p1

    .line 130
    check-cast v3, Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 132
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/c;->k:Ljava/util/ArrayList;

    .line 134
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 137
    move-result v4

    .line 138
    move v5, v1

    .line 139
    :goto_3
    if-ge v5, v4, :cond_9

    .line 141
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 144
    move-result-object v6

    .line 145
    add-int/lit8 v5, v5, 0x1

    .line 147
    check-cast v6, Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 149
    invoke-direct {p0, v6, p2}, Landroidx/constraintlayout/core/widgets/analyzer/m;->c(Landroidx/constraintlayout/core/widgets/analyzer/p;I)Z

    .line 152
    goto :goto_3

    .line 153
    :cond_8
    instance-of v3, p1, Landroidx/constraintlayout/core/widgets/analyzer/k;

    .line 155
    if-nez v3, :cond_9

    .line 157
    iget-object v3, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 159
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/e;->g:[Z

    .line 161
    aput-boolean v1, v3, p2

    .line 163
    :cond_9
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->d:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 165
    invoke-direct {p0, v2, p2}, Landroidx/constraintlayout/core/widgets/analyzer/m;->c(Landroidx/constraintlayout/core/widgets/analyzer/p;I)Z

    .line 168
    goto :goto_2

    .line 169
    :cond_a
    return v1
.end method

.method private e(Landroidx/constraintlayout/core/widgets/analyzer/f;J)J
    .locals 8

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->d:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 3
    instance-of v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/k;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    return-wide p2

    .line 8
    :cond_0
    iget-object v1, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 10
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    move-wide v3, p2

    .line 16
    :goto_0
    if-ge v2, v1, :cond_3

    .line 18
    iget-object v5, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 20
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v5

    .line 24
    check-cast v5, Landroidx/constraintlayout/core/widgets/analyzer/d;

    .line 26
    instance-of v6, v5, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 28
    if-eqz v6, :cond_2

    .line 30
    check-cast v5, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 32
    iget-object v6, v5, Landroidx/constraintlayout/core/widgets/analyzer/f;->d:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 34
    if-ne v6, v0, :cond_1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    iget v6, v5, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 39
    int-to-long v6, v6

    .line 40
    add-long/2addr v6, p2

    .line 41
    invoke-direct {p0, v5, v6, v7}, Landroidx/constraintlayout/core/widgets/analyzer/m;->e(Landroidx/constraintlayout/core/widgets/analyzer/f;J)J

    .line 44
    move-result-wide v5

    .line 45
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->min(JJ)J

    .line 48
    move-result-wide v3

    .line 49
    :cond_2
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_3
    iget-object v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 54
    if-ne p1, v1, :cond_4

    .line 56
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/analyzer/p;->j()J

    .line 59
    move-result-wide v1

    .line 60
    iget-object p1, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 62
    sub-long/2addr p2, v1

    .line 63
    invoke-direct {p0, p1, p2, p3}, Landroidx/constraintlayout/core/widgets/analyzer/m;->e(Landroidx/constraintlayout/core/widgets/analyzer/f;J)J

    .line 66
    move-result-wide v1

    .line 67
    invoke-static {v3, v4, v1, v2}, Ljava/lang/Math;->min(JJ)J

    .line 70
    move-result-wide v1

    .line 71
    iget-object p1, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 73
    iget p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 75
    int-to-long v3, p1

    .line 76
    sub-long/2addr p2, v3

    .line 77
    invoke-static {v1, v2, p2, p3}, Ljava/lang/Math;->min(JJ)J

    .line 80
    move-result-wide p1

    .line 81
    return-wide p1

    .line 82
    :cond_4
    return-wide v3
.end method

.method private f(Landroidx/constraintlayout/core/widgets/analyzer/f;J)J
    .locals 8

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->d:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 3
    instance-of v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/k;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    return-wide p2

    .line 8
    :cond_0
    iget-object v1, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 10
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    move-wide v3, p2

    .line 16
    :goto_0
    if-ge v2, v1, :cond_3

    .line 18
    iget-object v5, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 20
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v5

    .line 24
    check-cast v5, Landroidx/constraintlayout/core/widgets/analyzer/d;

    .line 26
    instance-of v6, v5, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 28
    if-eqz v6, :cond_2

    .line 30
    check-cast v5, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 32
    iget-object v6, v5, Landroidx/constraintlayout/core/widgets/analyzer/f;->d:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 34
    if-ne v6, v0, :cond_1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    iget v6, v5, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 39
    int-to-long v6, v6

    .line 40
    add-long/2addr v6, p2

    .line 41
    invoke-direct {p0, v5, v6, v7}, Landroidx/constraintlayout/core/widgets/analyzer/m;->f(Landroidx/constraintlayout/core/widgets/analyzer/f;J)J

    .line 44
    move-result-wide v5

    .line 45
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->max(JJ)J

    .line 48
    move-result-wide v3

    .line 49
    :cond_2
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_3
    iget-object v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 54
    if-ne p1, v1, :cond_4

    .line 56
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/analyzer/p;->j()J

    .line 59
    move-result-wide v1

    .line 60
    iget-object p1, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 62
    add-long/2addr p2, v1

    .line 63
    invoke-direct {p0, p1, p2, p3}, Landroidx/constraintlayout/core/widgets/analyzer/m;->f(Landroidx/constraintlayout/core/widgets/analyzer/f;J)J

    .line 66
    move-result-wide v1

    .line 67
    invoke-static {v3, v4, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 70
    move-result-wide v1

    .line 71
    iget-object p1, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 73
    iget p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 75
    int-to-long v3, p1

    .line 76
    sub-long/2addr p2, v3

    .line 77
    invoke-static {v1, v2, p2, p3}, Ljava/lang/Math;->max(JJ)J

    .line 80
    move-result-wide p1

    .line 81
    return-wide p1

    .line 82
    :cond_4
    return-wide v3
.end method


# virtual methods
.method public a(Landroidx/constraintlayout/core/widgets/analyzer/p;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->e:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->d:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 8
    return-void
.end method

.method public b(Landroidx/constraintlayout/core/widgets/f;I)J
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->c:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 3
    instance-of v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    if-eqz v1, :cond_0

    .line 9
    move-object v1, v0

    .line 10
    check-cast v1, Landroidx/constraintlayout/core/widgets/analyzer/c;

    .line 12
    iget v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/p;->f:I

    .line 14
    if-eq v1, p2, :cond_2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    if-nez p2, :cond_1

    .line 19
    instance-of v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 21
    if-nez v1, :cond_2

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    instance-of v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 26
    if-nez v1, :cond_2

    .line 28
    :goto_0
    return-wide v2

    .line 29
    :cond_2
    if-nez p2, :cond_3

    .line 31
    iget-object v1, p1, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 33
    :goto_1
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 35
    goto :goto_2

    .line 36
    :cond_3
    iget-object v1, p1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 38
    goto :goto_1

    .line 39
    :goto_2
    if-nez p2, :cond_4

    .line 41
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 43
    :goto_3
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 45
    goto :goto_4

    .line 46
    :cond_4
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 48
    goto :goto_3

    .line 49
    :goto_4
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 51
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 53
    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 56
    move-result v0

    .line 57
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->c:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 59
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 61
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 63
    invoke-interface {v1, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 66
    move-result p1

    .line 67
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->c:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 69
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/analyzer/p;->j()J

    .line 72
    move-result-wide v4

    .line 73
    if-eqz v0, :cond_8

    .line 75
    if-eqz p1, :cond_8

    .line 77
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->c:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 79
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 81
    invoke-direct {p0, p1, v2, v3}, Landroidx/constraintlayout/core/widgets/analyzer/m;->f(Landroidx/constraintlayout/core/widgets/analyzer/f;J)J

    .line 84
    move-result-wide v0

    .line 85
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->c:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 87
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 89
    invoke-direct {p0, p1, v2, v3}, Landroidx/constraintlayout/core/widgets/analyzer/m;->e(Landroidx/constraintlayout/core/widgets/analyzer/f;J)J

    .line 92
    move-result-wide v6

    .line 93
    sub-long/2addr v0, v4

    .line 94
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->c:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 96
    iget-object v8, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 98
    iget v8, v8, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 100
    neg-int v9, v8

    .line 101
    int-to-long v9, v9

    .line 102
    cmp-long v9, v0, v9

    .line 104
    if-ltz v9, :cond_5

    .line 106
    int-to-long v8, v8

    .line 107
    add-long/2addr v0, v8

    .line 108
    :cond_5
    neg-long v6, v6

    .line 109
    sub-long/2addr v6, v4

    .line 110
    iget-object v8, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 112
    iget v8, v8, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 114
    int-to-long v8, v8

    .line 115
    sub-long/2addr v6, v8

    .line 116
    cmp-long v10, v6, v8

    .line 118
    if-ltz v10, :cond_6

    .line 120
    sub-long/2addr v6, v8

    .line 121
    :cond_6
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 123
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/widgets/e;->u(I)F

    .line 126
    move-result p1

    .line 127
    const/4 p2, 0x0

    .line 128
    cmpl-float p2, p1, p2

    .line 130
    const/high16 v8, 0x3f800000    # 1.0f

    .line 132
    if-lez p2, :cond_7

    .line 134
    long-to-float p2, v6

    .line 135
    div-float/2addr p2, p1

    .line 136
    long-to-float v0, v0

    .line 137
    sub-float v1, v8, p1

    .line 139
    div-float/2addr v0, v1

    .line 140
    add-float/2addr v0, p2

    .line 141
    float-to-long v2, v0

    .line 142
    :cond_7
    long-to-float p2, v2

    .line 143
    mul-float v0, p2, p1

    .line 145
    const/high16 v1, 0x3f000000    # 0.5f

    .line 147
    add-float/2addr v0, v1

    .line 148
    float-to-long v2, v0

    .line 149
    invoke-static {v8, p1, p2, v1}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 152
    move-result p1

    .line 153
    float-to-long p1, p1

    .line 154
    add-long/2addr v2, v4

    .line 155
    add-long/2addr v2, p1

    .line 156
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->c:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 158
    iget-object p2, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 160
    iget p2, p2, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 162
    int-to-long v0, p2

    .line 163
    add-long/2addr v0, v2

    .line 164
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 166
    iget p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 168
    int-to-long p1, p1

    .line 169
    sub-long/2addr v0, p1

    .line 170
    return-wide v0

    .line 171
    :cond_8
    if-eqz v0, :cond_9

    .line 173
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->c:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 175
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 177
    iget p2, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 179
    int-to-long v0, p2

    .line 180
    invoke-direct {p0, p1, v0, v1}, Landroidx/constraintlayout/core/widgets/analyzer/m;->f(Landroidx/constraintlayout/core/widgets/analyzer/f;J)J

    .line 183
    move-result-wide p1

    .line 184
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->c:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 186
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 188
    iget v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 190
    int-to-long v0, v0

    .line 191
    add-long/2addr v0, v4

    .line 192
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 195
    move-result-wide p1

    .line 196
    return-wide p1

    .line 197
    :cond_9
    if-eqz p1, :cond_a

    .line 199
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->c:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 201
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 203
    iget p2, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 205
    int-to-long v0, p2

    .line 206
    invoke-direct {p0, p1, v0, v1}, Landroidx/constraintlayout/core/widgets/analyzer/m;->e(Landroidx/constraintlayout/core/widgets/analyzer/f;J)J

    .line 209
    move-result-wide p1

    .line 210
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->c:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 212
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 214
    iget v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 216
    neg-int v0, v0

    .line 217
    int-to-long v0, v0

    .line 218
    add-long/2addr v0, v4

    .line 219
    neg-long p1, p1

    .line 220
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 223
    move-result-wide p1

    .line 224
    return-wide p1

    .line 225
    :cond_a
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->c:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 227
    iget-object p2, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 229
    iget p2, p2, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 231
    int-to-long v0, p2

    .line 232
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/analyzer/p;->j()J

    .line 235
    move-result-wide p1

    .line 236
    add-long/2addr p1, v0

    .line 237
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->c:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 239
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 241
    iget v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 243
    int-to-long v0, v0

    .line 244
    sub-long/2addr p1, v0

    .line 245
    return-wide p1
.end method

.method public d(ZZ)V
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->c:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 5
    instance-of v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/core/widgets/analyzer/m;->c(Landroidx/constraintlayout/core/widgets/analyzer/p;I)Z

    .line 13
    :cond_0
    if-eqz p2, :cond_1

    .line 15
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/m;->c:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 17
    instance-of p2, p1, Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 19
    if-eqz p2, :cond_1

    .line 21
    const/4 p2, 0x1

    .line 22
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/core/widgets/analyzer/m;->c(Landroidx/constraintlayout/core/widgets/analyzer/p;I)Z

    .line 25
    :cond_1
    return-void
.end method
