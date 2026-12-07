.class public Landroidx/constraintlayout/core/state/helpers/a;
.super Landroidx/constraintlayout/core/state/f;
.source "AlignHorizontallyReference.java"


# instance fields
.field private q0:F


# direct methods
.method public constructor <init>(Landroidx/constraintlayout/core/state/k;)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$d;->ALIGN_VERTICALLY:Landroidx/constraintlayout/core/state/k$d;

    .line 3
    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/core/state/f;-><init>(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/state/k$d;)V

    .line 6
    const/high16 p1, 0x3f000000    # 0.5f

    .line 8
    iput p1, p0, Landroidx/constraintlayout/core/state/helpers/a;->q0:F

    .line 10
    return-void
.end method


# virtual methods
.method public apply()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/f;->o0:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :cond_0
    :goto_0
    if-ge v2, v1, :cond_5

    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 16
    iget-object v4, p0, Landroidx/constraintlayout/core/state/f;->m0:Landroidx/constraintlayout/core/state/k;

    .line 18
    invoke-virtual {v4, v3}, Landroidx/constraintlayout/core/state/k;->f(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/a;->x()Landroidx/constraintlayout/core/state/a;

    .line 25
    iget-object v4, p0, Landroidx/constraintlayout/core/state/a;->O:Ljava/lang/Object;

    .line 27
    if-eqz v4, :cond_1

    .line 29
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/core/state/a;->D0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    iget-object v4, p0, Landroidx/constraintlayout/core/state/a;->P:Ljava/lang/Object;

    .line 35
    if-eqz v4, :cond_2

    .line 37
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/core/state/a;->C0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    sget-object v4, Landroidx/constraintlayout/core/state/k;->o:Ljava/lang/Integer;

    .line 43
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/core/state/a;->D0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 46
    :goto_1
    iget-object v4, p0, Landroidx/constraintlayout/core/state/a;->Q:Ljava/lang/Object;

    .line 48
    if-eqz v4, :cond_3

    .line 50
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/core/state/a;->D(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 53
    goto :goto_2

    .line 54
    :cond_3
    iget-object v4, p0, Landroidx/constraintlayout/core/state/a;->R:Ljava/lang/Object;

    .line 56
    if-eqz v4, :cond_4

    .line 58
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/core/state/a;->C(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 61
    goto :goto_2

    .line 62
    :cond_4
    sget-object v4, Landroidx/constraintlayout/core/state/k;->o:Ljava/lang/Integer;

    .line 64
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/core/state/a;->C(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 67
    :goto_2
    iget v4, p0, Landroidx/constraintlayout/core/state/helpers/a;->q0:F

    .line 69
    const/high16 v5, 0x3f000000    # 0.5f

    .line 71
    cmpl-float v5, v4, v5

    .line 73
    if-eqz v5, :cond_0

    .line 75
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/core/state/a;->a0(F)Landroidx/constraintlayout/core/state/a;

    .line 78
    goto :goto_0

    .line 79
    :cond_5
    return-void
.end method
