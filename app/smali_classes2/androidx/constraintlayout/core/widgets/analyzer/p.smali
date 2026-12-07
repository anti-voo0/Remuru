.class public abstract Landroidx/constraintlayout/core/widgets/analyzer/p;
.super Ljava/lang/Object;
.source "WidgetRun.java"

# interfaces
.implements Landroidx/constraintlayout/core/widgets/analyzer/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/widgets/analyzer/p$b;
    }
.end annotation


# instance fields
.field public a:I

.field b:Landroidx/constraintlayout/core/widgets/e;

.field c:Landroidx/constraintlayout/core/widgets/analyzer/m;

.field protected d:Landroidx/constraintlayout/core/widgets/e$b;

.field e:Landroidx/constraintlayout/core/widgets/analyzer/g;

.field public f:I

.field g:Z

.field public h:Landroidx/constraintlayout/core/widgets/analyzer/f;

.field public i:Landroidx/constraintlayout/core/widgets/analyzer/f;

.field protected j:Landroidx/constraintlayout/core/widgets/analyzer/p$b;


# direct methods
.method public constructor <init>(Landroidx/constraintlayout/core/widgets/e;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 6
    invoke-direct {v0, p0}, Landroidx/constraintlayout/core/widgets/analyzer/g;-><init>(Landroidx/constraintlayout/core/widgets/analyzer/p;)V

    .line 9
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->f:I

    .line 14
    iput-boolean v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->g:Z

    .line 16
    new-instance v0, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 18
    invoke-direct {v0, p0}, Landroidx/constraintlayout/core/widgets/analyzer/f;-><init>(Landroidx/constraintlayout/core/widgets/analyzer/p;)V

    .line 21
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 23
    new-instance v0, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 25
    invoke-direct {v0, p0}, Landroidx/constraintlayout/core/widgets/analyzer/f;-><init>(Landroidx/constraintlayout/core/widgets/analyzer/p;)V

    .line 28
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 30
    sget-object v0, Landroidx/constraintlayout/core/widgets/analyzer/p$b;->NONE:Landroidx/constraintlayout/core/widgets/analyzer/p$b;

    .line 32
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->j:Landroidx/constraintlayout/core/widgets/analyzer/p$b;

    .line 34
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 36
    return-void
.end method

.method private o(II)V
    .locals 7

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->a:I

    .line 3
    if-eqz v0, :cond_9

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_8

    .line 8
    const/4 p2, 0x2

    .line 9
    const/high16 v2, 0x3f000000    # 0.5f

    .line 11
    if-eq v0, p2, :cond_4

    .line 13
    const/4 p2, 0x3

    .line 14
    if-eq v0, p2, :cond_0

    .line 16
    goto/16 :goto_3

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 20
    iget-object v3, v0, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 22
    iget-object v4, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->d:Landroidx/constraintlayout/core/widgets/e$b;

    .line 24
    sget-object v5, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 26
    if-ne v4, v5, :cond_1

    .line 28
    iget v4, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->a:I

    .line 30
    if-ne v4, p2, :cond_1

    .line 32
    iget-object v4, v0, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 34
    iget-object v6, v4, Landroidx/constraintlayout/core/widgets/analyzer/p;->d:Landroidx/constraintlayout/core/widgets/e$b;

    .line 36
    if-ne v6, v5, :cond_1

    .line 38
    iget v4, v4, Landroidx/constraintlayout/core/widgets/analyzer/p;->a:I

    .line 40
    if-ne v4, p2, :cond_1

    .line 42
    goto :goto_3

    .line 43
    :cond_1
    if-nez p1, :cond_2

    .line 45
    iget-object v3, v0, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 47
    :cond_2
    iget-object p2, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 49
    iget-boolean p2, p2, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 51
    if-eqz p2, :cond_7

    .line 53
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->A()F

    .line 56
    move-result p2

    .line 57
    if-ne p1, v1, :cond_3

    .line 59
    iget-object p1, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 61
    iget p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 63
    int-to-float p1, p1

    .line 64
    div-float/2addr p1, p2

    .line 65
    add-float/2addr p1, v2

    .line 66
    float-to-int p1, p1

    .line 67
    goto :goto_0

    .line 68
    :cond_3
    iget-object p1, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 70
    iget p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 72
    int-to-float p1, p1

    .line 73
    mul-float/2addr p2, p1

    .line 74
    add-float/2addr p2, v2

    .line 75
    float-to-int p1, p2

    .line 76
    :goto_0
    iget-object p2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 78
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 81
    return-void

    .line 82
    :cond_4
    iget-object p2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 84
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/e;->U()Landroidx/constraintlayout/core/widgets/e;

    .line 87
    move-result-object p2

    .line 88
    if-eqz p2, :cond_7

    .line 90
    if-nez p1, :cond_5

    .line 92
    iget-object p2, p2, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 94
    goto :goto_1

    .line 95
    :cond_5
    iget-object p2, p2, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 97
    :goto_1
    iget-object p2, p2, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 99
    iget-boolean v0, p2, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 101
    if-eqz v0, :cond_7

    .line 103
    if-nez p1, :cond_6

    .line 105
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 107
    iget v0, v0, Landroidx/constraintlayout/core/widgets/e;->B:F

    .line 109
    goto :goto_2

    .line 110
    :cond_6
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 112
    iget v0, v0, Landroidx/constraintlayout/core/widgets/e;->E:F

    .line 114
    :goto_2
    iget p2, p2, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 116
    int-to-float p2, p2

    .line 117
    mul-float/2addr p2, v0

    .line 118
    add-float/2addr p2, v2

    .line 119
    float-to-int p2, p2

    .line 120
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 122
    invoke-virtual {p0, p2, p1}, Landroidx/constraintlayout/core/widgets/analyzer/p;->g(II)I

    .line 125
    move-result p1

    .line 126
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 129
    :cond_7
    :goto_3
    return-void

    .line 130
    :cond_8
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 132
    iget v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/g;->m:I

    .line 134
    invoke-virtual {p0, v0, p1}, Landroidx/constraintlayout/core/widgets/analyzer/p;->g(II)I

    .line 137
    move-result p1

    .line 138
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 140
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 143
    move-result p1

    .line 144
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 147
    return-void

    .line 148
    :cond_9
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 150
    invoke-virtual {p0, p2, p1}, Landroidx/constraintlayout/core/widgets/analyzer/p;->g(II)I

    .line 153
    move-result p1

    .line 154
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 157
    return-void
.end method


# virtual methods
.method public a(Landroidx/constraintlayout/core/widgets/analyzer/d;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected final b(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 3
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    iput p3, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 8
    iget-object p2, p2, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 10
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    return-void
.end method

.method protected final c(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;ILandroidx/constraintlayout/core/widgets/analyzer/g;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 3
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 8
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 10
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    iput p3, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->h:I

    .line 15
    iput-object p4, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->i:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 17
    iget-object p2, p2, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 19
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 22
    iget-object p2, p4, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 24
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 27
    return-void
.end method

.method abstract d()V
.end method

.method abstract e()V
.end method

.method abstract f()V
.end method

.method protected final g(II)I
    .locals 1

    .prologue
    .line 1
    if-nez p2, :cond_1

    .line 3
    iget-object p2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 5
    iget v0, p2, Landroidx/constraintlayout/core/widgets/e;->A:I

    .line 7
    iget p2, p2, Landroidx/constraintlayout/core/widgets/e;->z:I

    .line 9
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 12
    move-result p2

    .line 13
    if-lez v0, :cond_0

    .line 15
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 18
    move-result p2

    .line 19
    :cond_0
    if-eq p2, p1, :cond_3

    .line 21
    return p2

    .line 22
    :cond_1
    iget-object p2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 24
    iget v0, p2, Landroidx/constraintlayout/core/widgets/e;->D:I

    .line 26
    iget p2, p2, Landroidx/constraintlayout/core/widgets/e;->C:I

    .line 28
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 31
    move-result p2

    .line 32
    if-lez v0, :cond_2

    .line 34
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 37
    move-result p2

    .line 38
    :cond_2
    if-eq p2, p1, :cond_3

    .line 40
    return p2

    .line 41
    :cond_3
    return p1
.end method

.method protected final h(Landroidx/constraintlayout/core/widgets/d;)Landroidx/constraintlayout/core/widgets/analyzer/f;
    .locals 3

    .prologue
    .line 1
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 6
    return-object v0

    .line 7
    :cond_0
    iget-object v1, p1, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 9
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/d;->e:Landroidx/constraintlayout/core/widgets/d$a;

    .line 11
    sget-object v2, Landroidx/constraintlayout/core/widgets/analyzer/p$a;->a:[I

    .line 13
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 16
    move-result p1

    .line 17
    aget p1, v2, p1

    .line 19
    const/4 v2, 0x1

    .line 20
    if-eq p1, v2, :cond_5

    .line 22
    const/4 v2, 0x2

    .line 23
    if-eq p1, v2, :cond_4

    .line 25
    const/4 v2, 0x3

    .line 26
    if-eq p1, v2, :cond_3

    .line 28
    const/4 v2, 0x4

    .line 29
    if-eq p1, v2, :cond_2

    .line 31
    const/4 v2, 0x5

    .line 32
    if-eq p1, v2, :cond_1

    .line 34
    return-object v0

    .line 35
    :cond_1
    iget-object p1, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 37
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 39
    return-object p1

    .line 40
    :cond_2
    iget-object p1, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 42
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/n;->k:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 44
    return-object p1

    .line 45
    :cond_3
    iget-object p1, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 47
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 49
    return-object p1

    .line 50
    :cond_4
    iget-object p1, v1, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 52
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 54
    return-object p1

    .line 55
    :cond_5
    iget-object p1, v1, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 57
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 59
    return-object p1
.end method

.method protected final i(Landroidx/constraintlayout/core/widgets/d;I)Landroidx/constraintlayout/core/widgets/analyzer/f;
    .locals 2

    .prologue
    .line 1
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 6
    return-object v0

    .line 7
    :cond_0
    iget-object v1, p1, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 9
    if-nez p2, :cond_1

    .line 11
    iget-object p2, v1, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    iget-object p2, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 16
    :goto_0
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/d;->e:Landroidx/constraintlayout/core/widgets/d$a;

    .line 18
    sget-object v1, Landroidx/constraintlayout/core/widgets/analyzer/p$a;->a:[I

    .line 20
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 23
    move-result p1

    .line 24
    aget p1, v1, p1

    .line 26
    const/4 v1, 0x1

    .line 27
    if-eq p1, v1, :cond_3

    .line 29
    const/4 v1, 0x2

    .line 30
    if-eq p1, v1, :cond_2

    .line 32
    const/4 v1, 0x3

    .line 33
    if-eq p1, v1, :cond_3

    .line 35
    const/4 v1, 0x5

    .line 36
    if-eq p1, v1, :cond_2

    .line 38
    return-object v0

    .line 39
    :cond_2
    iget-object p1, p2, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 41
    return-object p1

    .line 42
    :cond_3
    iget-object p1, p2, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 44
    return-object p1
.end method

.method public j()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 3
    iget-boolean v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 5
    if-eqz v1, :cond_0

    .line 7
    iget v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 9
    int-to-long v0, v0

    .line 10
    return-wide v0

    .line 11
    :cond_0
    const-wide/16 v0, 0x0

    .line 13
    return-wide v0
.end method

.method public k()Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 3
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    move v2, v1

    .line 11
    move v3, v2

    .line 12
    :goto_0
    if-ge v2, v0, :cond_1

    .line 14
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 16
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 18
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v4

    .line 22
    check-cast v4, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 24
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/analyzer/f;->d:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 26
    if-eq v4, p0, :cond_0

    .line 28
    add-int/lit8 v3, v3, 0x1

    .line 30
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 35
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 37
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 40
    move-result v0

    .line 41
    move v2, v1

    .line 42
    :goto_1
    if-ge v2, v0, :cond_3

    .line 44
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 46
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 48
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    move-result-object v4

    .line 52
    check-cast v4, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 54
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/analyzer/f;->d:Landroidx/constraintlayout/core/widgets/analyzer/p;

    .line 56
    if-eq v4, p0, :cond_2

    .line 58
    add-int/lit8 v3, v3, 0x1

    .line 60
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 62
    goto :goto_1

    .line 63
    :cond_3
    const/4 v0, 0x2

    .line 64
    if-lt v3, v0, :cond_4

    .line 66
    const/4 v0, 0x1

    .line 67
    return v0

    .line 68
    :cond_4
    return v1
.end method

.method public l()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 3
    iget-boolean v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 5
    return v0
.end method

.method public m()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->g:Z

    .line 3
    return v0
.end method

.method abstract n()V
.end method

.method abstract p()Z
.end method

.method protected q(Landroidx/constraintlayout/core/widgets/analyzer/d;Landroidx/constraintlayout/core/widgets/d;Landroidx/constraintlayout/core/widgets/d;I)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0, p2}, Landroidx/constraintlayout/core/widgets/analyzer/p;->h(Landroidx/constraintlayout/core/widgets/d;)Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p3}, Landroidx/constraintlayout/core/widgets/analyzer/p;->h(Landroidx/constraintlayout/core/widgets/d;)Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 8
    move-result-object v0

    .line 9
    iget-boolean v1, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 11
    if-eqz v1, :cond_6

    .line 13
    iget-boolean v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 15
    if-nez v1, :cond_0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    iget v1, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 20
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 23
    move-result p2

    .line 24
    add-int/2addr p2, v1

    .line 25
    iget v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 27
    invoke-virtual {p3}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 30
    move-result p3

    .line 31
    sub-int/2addr v1, p3

    .line 32
    sub-int p3, v1, p2

    .line 34
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 36
    iget-boolean v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 38
    if-nez v2, :cond_1

    .line 40
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->d:Landroidx/constraintlayout/core/widgets/e$b;

    .line 42
    sget-object v3, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 44
    if-ne v2, v3, :cond_1

    .line 46
    invoke-direct {p0, p4, p3}, Landroidx/constraintlayout/core/widgets/analyzer/p;->o(II)V

    .line 49
    :cond_1
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 51
    iget-boolean v3, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 53
    if-nez v3, :cond_2

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    iget v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 58
    if-ne v2, p3, :cond_3

    .line 60
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 62
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/widgets/analyzer/f;->e(I)V

    .line 65
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 67
    invoke-virtual {p1, v1}, Landroidx/constraintlayout/core/widgets/analyzer/f;->e(I)V

    .line 70
    return-void

    .line 71
    :cond_3
    if-nez p4, :cond_4

    .line 73
    iget-object p3, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 75
    invoke-virtual {p3}, Landroidx/constraintlayout/core/widgets/e;->E()F

    .line 78
    move-result p3

    .line 79
    goto :goto_0

    .line 80
    :cond_4
    iget-object p3, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 82
    invoke-virtual {p3}, Landroidx/constraintlayout/core/widgets/e;->g0()F

    .line 85
    move-result p3

    .line 86
    :goto_0
    const/high16 p4, 0x3f000000    # 0.5f

    .line 88
    if-ne p1, v0, :cond_5

    .line 90
    iget p2, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 92
    iget v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 94
    move p3, p4

    .line 95
    :cond_5
    sub-int/2addr v1, p2

    .line 96
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 98
    iget p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 100
    sub-int/2addr v1, p1

    .line 101
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 103
    int-to-float p2, p2

    .line 104
    add-float/2addr p2, p4

    .line 105
    int-to-float p4, v1

    .line 106
    mul-float/2addr p4, p3

    .line 107
    add-float/2addr p4, p2

    .line 108
    float-to-int p2, p4

    .line 109
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/widgets/analyzer/f;->e(I)V

    .line 112
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 114
    iget-object p2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 116
    iget p2, p2, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 118
    iget-object p3, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 120
    iget p3, p3, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 122
    add-int/2addr p2, p3

    .line 123
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/widgets/analyzer/f;->e(I)V

    .line 126
    :cond_6
    :goto_1
    return-void
.end method

.method protected r(Landroidx/constraintlayout/core/widgets/analyzer/d;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected s(Landroidx/constraintlayout/core/widgets/analyzer/d;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public t(I)J
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 3
    iget-boolean v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 5
    if-eqz v1, :cond_2

    .line 7
    iget v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 9
    int-to-long v0, v0

    .line 10
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/analyzer/p;->k()Z

    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 16
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 18
    iget p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 20
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 22
    iget v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 24
    sub-int/2addr p1, v2

    .line 25
    int-to-long v2, p1

    .line 26
    add-long/2addr v0, v2

    .line 27
    return-wide v0

    .line 28
    :cond_0
    if-nez p1, :cond_1

    .line 30
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 32
    iget p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 34
    int-to-long v2, p1

    .line 35
    add-long/2addr v0, v2

    .line 36
    return-wide v0

    .line 37
    :cond_1
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 39
    iget p1, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 41
    int-to-long v2, p1

    .line 42
    sub-long/2addr v0, v2

    .line 43
    return-wide v0

    .line 44
    :cond_2
    const-wide/16 v0, 0x0

    .line 46
    return-wide v0
.end method
