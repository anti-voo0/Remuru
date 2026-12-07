.class public Landroidx/constraintlayout/helper/widget/Grid;
.super Landroidx/constraintlayout/widget/VirtualLayout;
.source "Grid.java"


# static fields
.field private static final H:Ljava/lang/String;

.field public static final I:I = 0x1

.field public static final L:I

.field private static final M:Z


# instance fields
.field private A:I

.field private B:I

.field private C:Z

.field private D:Z

.field private E:[[Z

.field F:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private G:[I

.field private final m:I

.field private final n:I

.field private o:[Landroid/view/View;

.field p:Landroidx/constraintlayout/widget/ConstraintLayout;

.field private q:I

.field private r:I

.field private s:I

.field private t:I

.field private u:Ljava/lang/String;

.field private v:Ljava/lang/String;

.field private w:Ljava/lang/String;

.field private x:Ljava/lang/String;

.field private y:F

.field private z:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "Grid"

    sput-object v0, Landroidx/constraintlayout/helper/widget/Grid;->H:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/widget/ConstraintHelper;-><init>(Landroid/content/Context;)V

    const/16 p1, 0x32

    .line 2
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->m:I

    .line 3
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->n:I

    const/4 p1, 0x0

    .line 4
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->B:I

    .line 5
    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->F:Ljava/util/Set;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .prologue
    .line 6
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/widget/VirtualLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/16 p1, 0x32

    .line 7
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->m:I

    .line 8
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->n:I

    const/4 p1, 0x0

    .line 9
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->B:I

    .line 10
    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->F:Ljava/util/Set;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .prologue
    .line 11
    invoke-direct {p0, p1, p2, p3}, Landroidx/constraintlayout/widget/VirtualLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/16 p1, 0x32

    .line 12
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->m:I

    .line 13
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->n:I

    const/4 p1, 0x0

    .line 14
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->B:I

    .line 15
    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->F:Ljava/util/Set;

    return-void
.end method

.method private F0()V
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->r:I

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget v1, p0, Landroidx/constraintlayout/helper/widget/Grid;->t:I

    .line 7
    if-nez v1, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->q:I

    .line 12
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Grid;->s:I

    .line 14
    return-void

    .line 15
    :cond_1
    :goto_0
    iget v1, p0, Landroidx/constraintlayout/helper/widget/Grid;->t:I

    .line 17
    const/4 v2, 0x1

    .line 18
    if-lez v1, :cond_2

    .line 20
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Grid;->s:I

    .line 22
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintHelper;->b:I

    .line 24
    invoke-static {v0, v1, v2, v1}, Landroidx/compose/foundation/layout/o9;->a(IIII)I

    .line 27
    move-result v0

    .line 28
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->q:I

    .line 30
    return-void

    .line 31
    :cond_2
    if-lez v0, :cond_3

    .line 33
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->q:I

    .line 35
    iget v1, p0, Landroidx/constraintlayout/widget/ConstraintHelper;->b:I

    .line 37
    invoke-static {v1, v0, v2, v0}, Landroidx/compose/foundation/layout/o9;->a(IIII)I

    .line 40
    move-result v0

    .line 41
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->s:I

    .line 43
    return-void

    .line 44
    :cond_3
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintHelper;->b:I

    .line 46
    int-to-double v0, v0

    .line 47
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 50
    move-result-wide v0

    .line 51
    const-wide/high16 v3, 0x3ff8000000000000L    # 1.5

    .line 53
    add-double/2addr v0, v3

    .line 54
    double-to-int v0, v0

    .line 55
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->q:I

    .line 57
    iget v1, p0, Landroidx/constraintlayout/widget/ConstraintHelper;->b:I

    .line 59
    invoke-static {v1, v0, v2, v0}, Landroidx/compose/foundation/layout/o9;->a(IIII)I

    .line 62
    move-result v0

    .line 63
    iput v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->s:I

    .line 65
    return-void
.end method

.method private S()Z
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->p:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 3
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/widget/ConstraintHelper;->A(Landroidx/constraintlayout/widget/ConstraintLayout;)[Landroid/view/View;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    iget v3, p0, Landroidx/constraintlayout/widget/ConstraintHelper;->b:I

    .line 11
    if-ge v2, v3, :cond_2

    .line 13
    iget-object v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->F:Ljava/util/Set;

    .line 15
    iget-object v4, p0, Landroidx/constraintlayout/widget/ConstraintHelper;->a:[I

    .line 17
    aget v4, v4, v2

    .line 19
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    move-result-object v4

    .line 23
    invoke-interface {v3, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Grid;->c0()I

    .line 33
    move-result v3

    .line 34
    invoke-direct {p0, v3}, Landroidx/constraintlayout/helper/widget/Grid;->e0(I)I

    .line 37
    move-result v6

    .line 38
    invoke-direct {p0, v3}, Landroidx/constraintlayout/helper/widget/Grid;->Y(I)I

    .line 41
    move-result v7

    .line 42
    const/4 v4, -0x1

    .line 43
    if-ne v3, v4, :cond_1

    .line 45
    return v1

    .line 46
    :cond_1
    aget-object v5, v0, v2

    .line 48
    const/4 v8, 0x1

    .line 49
    const/4 v9, 0x1

    .line 50
    move-object v4, p0

    .line 51
    invoke-direct/range {v4 .. v9}, Landroidx/constraintlayout/helper/widget/Grid;->W(Landroid/view/View;IIII)V

    .line 54
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    const/4 v0, 0x1

    .line 58
    return v0
.end method

.method private T()V
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->q:I

    .line 3
    iget v1, p0, Landroidx/constraintlayout/helper/widget/Grid;->s:I

    .line 5
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_0

    .line 14
    new-array v1, v0, [Landroid/view/View;

    .line 16
    iput-object v1, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 18
    move v1, v2

    .line 19
    :goto_0
    iget-object v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 21
    array-length v4, v3

    .line 22
    if-ge v1, v4, :cond_4

    .line 24
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Grid;->q0()Landroid/view/View;

    .line 27
    move-result-object v4

    .line 28
    aput-object v4, v3, v1

    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    array-length v1, v1

    .line 34
    if-eq v0, v1, :cond_4

    .line 36
    new-array v1, v0, [Landroid/view/View;

    .line 38
    move v3, v2

    .line 39
    :goto_1
    if-ge v3, v0, :cond_2

    .line 41
    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 43
    array-length v5, v4

    .line 44
    if-ge v3, v5, :cond_1

    .line 46
    aget-object v4, v4, v3

    .line 48
    aput-object v4, v1, v3

    .line 50
    goto :goto_2

    .line 51
    :cond_1
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Grid;->q0()Landroid/view/View;

    .line 54
    move-result-object v4

    .line 55
    aput-object v4, v1, v3

    .line 57
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    move v3, v0

    .line 61
    :goto_3
    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 63
    array-length v5, v4

    .line 64
    if-ge v3, v5, :cond_3

    .line 66
    aget-object v4, v4, v3

    .line 68
    iget-object v5, p0, Landroidx/constraintlayout/helper/widget/Grid;->p:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 70
    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 73
    add-int/lit8 v3, v3, 0x1

    .line 75
    goto :goto_3

    .line 76
    :cond_3
    iput-object v1, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 78
    :cond_4
    new-array v0, v0, [I

    .line 80
    iput-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->G:[I

    .line 82
    :goto_4
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 84
    array-length v1, v0

    .line 85
    if-ge v2, v1, :cond_5

    .line 87
    iget-object v1, p0, Landroidx/constraintlayout/helper/widget/Grid;->G:[I

    .line 89
    aget-object v0, v0, v2

    .line 91
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 94
    move-result v0

    .line 95
    aput v0, v1, v2

    .line 97
    add-int/lit8 v2, v2, 0x1

    .line 99
    goto :goto_4

    .line 100
    :cond_5
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Grid;->v0()V

    .line 103
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Grid;->u0()V

    .line 106
    return-void
.end method

.method private U(Landroid/view/View;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 7
    const/high16 v1, -0x40800000    # -1.0f

    .line 9
    iput v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->L:F

    .line 11
    const/4 v1, -0x1

    .line 12
    iput v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->f:I

    .line 14
    iput v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->e:I

    .line 16
    iput v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->g:I

    .line 18
    iput v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->h:I

    .line 20
    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 22
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 25
    return-void
.end method

.method private V(Landroid/view/View;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 7
    const/high16 v1, -0x40800000    # -1.0f

    .line 9
    iput v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->M:F

    .line 11
    const/4 v1, -0x1

    .line 12
    iput v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->j:I

    .line 14
    iput v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->i:I

    .line 16
    iput v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->k:I

    .line 18
    iput v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->l:I

    .line 20
    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 22
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 25
    return-void
.end method

.method private W(Landroid/view/View;IIII)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 7
    iget-object v1, p0, Landroidx/constraintlayout/helper/widget/Grid;->G:[I

    .line 9
    aget v2, v1, p3

    .line 11
    iput v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->e:I

    .line 13
    aget v2, v1, p2

    .line 15
    iput v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->i:I

    .line 17
    add-int/2addr p3, p5

    .line 18
    add-int/lit8 p3, p3, -0x1

    .line 20
    aget p3, v1, p3

    .line 22
    iput p3, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->h:I

    .line 24
    add-int/2addr p2, p4

    .line 25
    add-int/lit8 p2, p2, -0x1

    .line 27
    aget p2, v1, p2

    .line 29
    iput p2, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->l:I

    .line 31
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 34
    return-void
.end method

.method private X(Z)Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->p:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_8

    .line 6
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->q:I

    .line 8
    const/4 v2, 0x1

    .line 9
    if-lt v0, v2, :cond_8

    .line 11
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->s:I

    .line 13
    if-ge v0, v2, :cond_0

    .line 15
    goto/16 :goto_4

    .line 17
    :cond_0
    if-eqz p1, :cond_3

    .line 19
    move p1, v1

    .line 20
    :goto_0
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->E:[[Z

    .line 22
    array-length v0, v0

    .line 23
    if-ge p1, v0, :cond_2

    .line 25
    move v0, v1

    .line 26
    :goto_1
    iget-object v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->E:[[Z

    .line 28
    aget-object v4, v3, v1

    .line 30
    array-length v4, v4

    .line 31
    if-ge v0, v4, :cond_1

    .line 33
    aget-object v3, v3, p1

    .line 35
    aput-boolean v2, v3, v0

    .line 37
    add-int/lit8 v0, v0, 0x1

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    iget-object p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->F:Ljava/util/Set;

    .line 45
    invoke-interface {p1}, Ljava/util/Set;->clear()V

    .line 48
    :cond_3
    iput v1, p0, Landroidx/constraintlayout/helper/widget/Grid;->B:I

    .line 50
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Grid;->T()V

    .line 53
    iget-object p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->v:Ljava/lang/String;

    .line 55
    if-eqz p1, :cond_4

    .line 57
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 64
    move-result p1

    .line 65
    if-nez p1, :cond_4

    .line 67
    iget-object p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->v:Ljava/lang/String;

    .line 69
    invoke-direct {p0, p1}, Landroidx/constraintlayout/helper/widget/Grid;->s0(Ljava/lang/String;)[[I

    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_4

    .line 75
    invoke-direct {p0, p1}, Landroidx/constraintlayout/helper/widget/Grid;->k0([[I)Z

    .line 78
    move-result p1

    .line 79
    goto :goto_2

    .line 80
    :cond_4
    move p1, v2

    .line 81
    :goto_2
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->u:Ljava/lang/String;

    .line 83
    if-eqz v0, :cond_5

    .line 85
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 92
    move-result v0

    .line 93
    if-nez v0, :cond_5

    .line 95
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->u:Ljava/lang/String;

    .line 97
    invoke-direct {p0, v0}, Landroidx/constraintlayout/helper/widget/Grid;->s0(Ljava/lang/String;)[[I

    .line 100
    move-result-object v0

    .line 101
    if-eqz v0, :cond_5

    .line 103
    iget-object v3, p0, Landroidx/constraintlayout/widget/ConstraintHelper;->a:[I

    .line 105
    invoke-direct {p0, v3, v0}, Landroidx/constraintlayout/helper/widget/Grid;->l0([I[[I)Z

    .line 108
    move-result v0

    .line 109
    and-int/2addr p1, v0

    .line 110
    :cond_5
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Grid;->S()Z

    .line 113
    move-result v0

    .line 114
    and-int/2addr p1, v0

    .line 115
    if-nez p1, :cond_7

    .line 117
    iget-boolean p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->C:Z

    .line 119
    if-nez p1, :cond_6

    .line 121
    goto :goto_3

    .line 122
    :cond_6
    return v1

    .line 123
    :cond_7
    :goto_3
    return v2

    .line 124
    :cond_8
    :goto_4
    return v1
.end method

.method private Y(I)I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->A:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->q:I

    .line 8
    div-int/2addr p1, v0

    .line 9
    return p1

    .line 10
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->s:I

    .line 12
    rem-int/2addr p1, v0

    .line 13
    return p1
.end method

.method private c0()I
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    if-nez v1, :cond_2

    .line 6
    iget v2, p0, Landroidx/constraintlayout/helper/widget/Grid;->B:I

    .line 8
    iget v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->q:I

    .line 10
    iget v4, p0, Landroidx/constraintlayout/helper/widget/Grid;->s:I

    .line 12
    mul-int/2addr v3, v4

    .line 13
    if-lt v2, v3, :cond_0

    .line 15
    const/4 v0, -0x1

    .line 16
    return v0

    .line 17
    :cond_0
    invoke-direct {p0, v2}, Landroidx/constraintlayout/helper/widget/Grid;->e0(I)I

    .line 20
    move-result v3

    .line 21
    iget v4, p0, Landroidx/constraintlayout/helper/widget/Grid;->B:I

    .line 23
    invoke-direct {p0, v4}, Landroidx/constraintlayout/helper/widget/Grid;->Y(I)I

    .line 26
    move-result v4

    .line 27
    iget-object v5, p0, Landroidx/constraintlayout/helper/widget/Grid;->E:[[Z

    .line 29
    aget-object v3, v5, v3

    .line 31
    aget-boolean v5, v3, v4

    .line 33
    const/4 v6, 0x1

    .line 34
    if-eqz v5, :cond_1

    .line 36
    aput-boolean v0, v3, v4

    .line 38
    move v1, v6

    .line 39
    :cond_1
    iget v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->B:I

    .line 41
    add-int/2addr v3, v6

    .line 42
    iput v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->B:I

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    return v2
.end method

.method private e0(I)I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->A:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->q:I

    .line 8
    rem-int/2addr p1, v0

    .line 9
    return p1

    .line 10
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->s:I

    .line 12
    div-int/2addr p1, v0

    .line 13
    return p1
.end method

.method private k0([[I)Z
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    array-length v2, p1

    .line 4
    const/4 v3, 0x1

    .line 5
    if-ge v1, v2, :cond_1

    .line 7
    aget-object v2, p1, v1

    .line 9
    aget v2, v2, v0

    .line 11
    invoke-direct {p0, v2}, Landroidx/constraintlayout/helper/widget/Grid;->e0(I)I

    .line 14
    move-result v2

    .line 15
    aget-object v4, p1, v1

    .line 17
    aget v4, v4, v0

    .line 19
    invoke-direct {p0, v4}, Landroidx/constraintlayout/helper/widget/Grid;->Y(I)I

    .line 22
    move-result v4

    .line 23
    aget-object v5, p1, v1

    .line 25
    aget v3, v5, v3

    .line 27
    const/4 v6, 0x2

    .line 28
    aget v5, v5, v6

    .line 30
    invoke-direct {p0, v2, v4, v3, v5}, Landroidx/constraintlayout/helper/widget/Grid;->n0(IIII)Z

    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_0

    .line 36
    return v0

    .line 37
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    return v3
.end method

.method private l0([I[[I)Z
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->p:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 3
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/widget/ConstraintHelper;->A(Landroidx/constraintlayout/widget/ConstraintLayout;)[Landroid/view/View;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    array-length v3, p2

    .line 10
    const/4 v4, 0x1

    .line 11
    if-ge v2, v3, :cond_1

    .line 13
    aget-object v3, p2, v2

    .line 15
    aget v3, v3, v1

    .line 17
    invoke-direct {p0, v3}, Landroidx/constraintlayout/helper/widget/Grid;->e0(I)I

    .line 20
    move-result v7

    .line 21
    aget-object v3, p2, v2

    .line 23
    aget v3, v3, v1

    .line 25
    invoke-direct {p0, v3}, Landroidx/constraintlayout/helper/widget/Grid;->Y(I)I

    .line 28
    move-result v8

    .line 29
    aget-object v3, p2, v2

    .line 31
    aget v5, v3, v4

    .line 33
    const/4 v6, 0x2

    .line 34
    aget v3, v3, v6

    .line 36
    invoke-direct {p0, v7, v8, v5, v3}, Landroidx/constraintlayout/helper/widget/Grid;->n0(IIII)Z

    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_0

    .line 42
    return v1

    .line 43
    :cond_0
    move v3, v6

    .line 44
    aget-object v6, v0, v2

    .line 46
    aget-object v5, p2, v2

    .line 48
    aget v9, v5, v4

    .line 50
    aget v10, v5, v3

    .line 52
    move-object v5, p0

    .line 53
    invoke-direct/range {v5 .. v10}, Landroidx/constraintlayout/helper/widget/Grid;->W(Landroid/view/View;IIII)V

    .line 56
    iget-object v3, v5, Landroidx/constraintlayout/helper/widget/Grid;->F:Ljava/util/Set;

    .line 58
    aget v4, p1, v2

    .line 60
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    move-result-object v4

    .line 64
    invoke-interface {v3, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 67
    add-int/lit8 v2, v2, 0x1

    .line 69
    goto :goto_0

    .line 70
    :cond_1
    move-object v5, p0

    .line 71
    return v4
.end method

.method private m0()V
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->q:I

    .line 3
    iget v1, p0, Landroidx/constraintlayout/helper/widget/Grid;->s:I

    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [I

    .line 8
    const/4 v3, 0x1

    .line 9
    aput v1, v2, v3

    .line 11
    const/4 v1, 0x0

    .line 12
    aput v0, v2, v1

    .line 14
    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 16
    invoke-static {v0, v2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    check-cast v0, [[Z

    .line 22
    iput-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->E:[[Z

    .line 24
    array-length v2, v0

    .line 25
    :goto_0
    if-ge v1, v2, :cond_0

    .line 27
    aget-object v4, v0, v1

    .line 29
    invoke-static {v4, v3}, Ljava/util/Arrays;->fill([ZZ)V

    .line 32
    add-int/lit8 v1, v1, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-void
.end method

.method private n0(IIII)Z
    .locals 5

    .prologue
    .line 1
    move v0, p1

    .line 2
    :goto_0
    add-int v1, p1, p3

    .line 4
    if-ge v0, v1, :cond_3

    .line 6
    move v1, p2

    .line 7
    :goto_1
    add-int v2, p2, p4

    .line 9
    if-ge v1, v2, :cond_2

    .line 11
    iget-object v2, p0, Landroidx/constraintlayout/helper/widget/Grid;->E:[[Z

    .line 13
    array-length v3, v2

    .line 14
    const/4 v4, 0x0

    .line 15
    if-ge v0, v3, :cond_1

    .line 17
    aget-object v3, v2, v4

    .line 19
    array-length v3, v3

    .line 20
    if-ge v1, v3, :cond_1

    .line 22
    aget-object v2, v2, v0

    .line 24
    aget-boolean v3, v2, v1

    .line 26
    if-nez v3, :cond_0

    .line 28
    goto :goto_2

    .line 29
    :cond_0
    aput-boolean v4, v2, v1

    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_2
    return v4

    .line 35
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_3
    const/4 p1, 0x1

    .line 39
    return p1
.end method

.method private o0(Ljava/lang/CharSequence;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method private p0(Ljava/lang/String;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method private q0()Landroid/view/View;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroid/view/View;

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 10
    invoke-static {}, Landroid/view/View;->generateViewId()I

    .line 13
    move-result v1

    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->setId(I)V

    .line 17
    const/4 v1, 0x4

    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 21
    new-instance v1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-direct {v1, v2, v2}, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;-><init>(II)V

    .line 27
    iget-object v2, p0, Landroidx/constraintlayout/helper/widget/Grid;->p:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 29
    invoke-virtual {v2, v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 32
    return-object v0
.end method

.method private r0(Landroid/view/View;)Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 7
    return-object p1
.end method

.method private s0(Ljava/lang/String;)[[I
    .locals 8

    .prologue
    .line 1
    const-string v0, ","

    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 6
    move-result-object p1

    .line 7
    array-length v0, p1

    .line 8
    const/4 v1, 0x2

    .line 9
    new-array v2, v1, [I

    .line 11
    const/4 v3, 0x1

    .line 12
    const/4 v4, 0x3

    .line 13
    aput v4, v2, v3

    .line 15
    const/4 v4, 0x0

    .line 16
    aput v0, v2, v4

    .line 18
    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 20
    invoke-static {v0, v2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, [[I

    .line 26
    move v2, v4

    .line 27
    :goto_0
    array-length v5, p1

    .line 28
    if-ge v2, v5, :cond_0

    .line 30
    aget-object v5, p1, v2

    .line 32
    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 35
    move-result-object v5

    .line 36
    const-string v6, ":"

    .line 38
    invoke-virtual {v5, v6}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 41
    move-result-object v5

    .line 42
    aget-object v6, v5, v3

    .line 44
    const-string v7, "x"

    .line 46
    invoke-virtual {v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 49
    move-result-object v6

    .line 50
    aget-object v7, v0, v2

    .line 52
    aget-object v5, v5, v4

    .line 54
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 57
    move-result v5

    .line 58
    aput v5, v7, v4

    .line 60
    aget-object v5, v0, v2

    .line 62
    aget-object v7, v6, v4

    .line 64
    invoke-static {v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 67
    move-result v7

    .line 68
    aput v7, v5, v3

    .line 70
    aget-object v5, v0, v2

    .line 72
    aget-object v6, v6, v3

    .line 74
    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 77
    move-result v6

    .line 78
    aput v6, v5, v1

    .line 80
    add-int/lit8 v2, v2, 0x1

    .line 82
    goto :goto_0

    .line 83
    :cond_0
    return-object v0
.end method

.method private t0(ILjava/lang/String;)[F
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_2

    .line 4
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const-string v1, ","

    .line 17
    invoke-virtual {p2, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 20
    move-result-object p2

    .line 21
    array-length v1, p2

    .line 22
    if-eq v1, p1, :cond_1

    .line 24
    return-object v0

    .line 25
    :cond_1
    new-array v0, p1, [F

    .line 27
    const/4 v1, 0x0

    .line 28
    :goto_0
    if-ge v1, p1, :cond_2

    .line 30
    aget-object v2, p2, v1

    .line 32
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 35
    move-result-object v2

    .line 36
    invoke-static {v2}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 39
    move-result v2

    .line 40
    aput v2, v0, v1

    .line 42
    add-int/lit8 v1, v1, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    :goto_1
    return-object v0
.end method

.method private u0()V
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 4
    move-result v0

    .line 5
    iget v1, p0, Landroidx/constraintlayout/helper/widget/Grid;->q:I

    .line 7
    iget v2, p0, Landroidx/constraintlayout/helper/widget/Grid;->s:I

    .line 9
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 12
    move-result v1

    .line 13
    iget v2, p0, Landroidx/constraintlayout/helper/widget/Grid;->s:I

    .line 15
    iget-object v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->x:Ljava/lang/String;

    .line 17
    invoke-direct {p0, v2, v3}, Landroidx/constraintlayout/helper/widget/Grid;->t0(ILjava/lang/String;)[F

    .line 20
    move-result-object v2

    .line 21
    iget-object v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 23
    const/4 v4, 0x0

    .line 24
    aget-object v3, v3, v4

    .line 26
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 32
    iget v5, p0, Landroidx/constraintlayout/helper/widget/Grid;->s:I

    .line 34
    const/4 v6, 0x1

    .line 35
    if-ne v5, v6, :cond_0

    .line 37
    iget-object v1, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 39
    aget-object v1, v1, v4

    .line 41
    invoke-direct {p0, v1}, Landroidx/constraintlayout/helper/widget/Grid;->U(Landroid/view/View;)V

    .line 44
    iput v0, v3, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->e:I

    .line 46
    iput v0, v3, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->h:I

    .line 48
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 50
    aget-object v0, v0, v4

    .line 52
    invoke-virtual {v0, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 55
    return-void

    .line 56
    :cond_0
    :goto_0
    iget v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->s:I

    .line 58
    if-ge v4, v3, :cond_5

    .line 60
    iget-object v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 62
    aget-object v3, v3, v4

    .line 64
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 67
    move-result-object v3

    .line 68
    check-cast v3, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 70
    iget-object v5, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 72
    aget-object v5, v5, v4

    .line 74
    invoke-direct {p0, v5}, Landroidx/constraintlayout/helper/widget/Grid;->U(Landroid/view/View;)V

    .line 77
    if-eqz v2, :cond_1

    .line 79
    aget v5, v2, v4

    .line 81
    iput v5, v3, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->L:F

    .line 83
    :cond_1
    if-lez v4, :cond_2

    .line 85
    iget-object v5, p0, Landroidx/constraintlayout/helper/widget/Grid;->G:[I

    .line 87
    add-int/lit8 v7, v4, -0x1

    .line 89
    aget v5, v5, v7

    .line 91
    iput v5, v3, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->f:I

    .line 93
    goto :goto_1

    .line 94
    :cond_2
    iput v0, v3, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->e:I

    .line 96
    :goto_1
    iget v5, p0, Landroidx/constraintlayout/helper/widget/Grid;->s:I

    .line 98
    sub-int/2addr v5, v6

    .line 99
    if-ge v4, v5, :cond_3

    .line 101
    iget-object v5, p0, Landroidx/constraintlayout/helper/widget/Grid;->G:[I

    .line 103
    add-int/lit8 v7, v4, 0x1

    .line 105
    aget v5, v5, v7

    .line 107
    iput v5, v3, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->g:I

    .line 109
    goto :goto_2

    .line 110
    :cond_3
    iput v0, v3, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->h:I

    .line 112
    :goto_2
    if-lez v4, :cond_4

    .line 114
    iget v5, p0, Landroidx/constraintlayout/helper/widget/Grid;->y:F

    .line 116
    float-to-int v5, v5

    .line 117
    iput v5, v3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 119
    :cond_4
    iget-object v5, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 121
    aget-object v5, v5, v4

    .line 123
    invoke-virtual {v5, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 126
    add-int/lit8 v4, v4, 0x1

    .line 128
    goto :goto_0

    .line 129
    :cond_5
    :goto_3
    if-ge v3, v1, :cond_6

    .line 131
    iget-object v2, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 133
    aget-object v2, v2, v3

    .line 135
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 138
    move-result-object v2

    .line 139
    check-cast v2, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 141
    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 143
    aget-object v4, v4, v3

    .line 145
    invoke-direct {p0, v4}, Landroidx/constraintlayout/helper/widget/Grid;->U(Landroid/view/View;)V

    .line 148
    iput v0, v2, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->e:I

    .line 150
    iput v0, v2, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->h:I

    .line 152
    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 154
    aget-object v4, v4, v3

    .line 156
    invoke-virtual {v4, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 159
    add-int/lit8 v3, v3, 0x1

    .line 161
    goto :goto_3

    .line 162
    :cond_6
    return-void
.end method

.method private v0()V
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 4
    move-result v0

    .line 5
    iget v1, p0, Landroidx/constraintlayout/helper/widget/Grid;->q:I

    .line 7
    iget v2, p0, Landroidx/constraintlayout/helper/widget/Grid;->s:I

    .line 9
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 12
    move-result v1

    .line 13
    iget v2, p0, Landroidx/constraintlayout/helper/widget/Grid;->q:I

    .line 15
    iget-object v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->w:Ljava/lang/String;

    .line 17
    invoke-direct {p0, v2, v3}, Landroidx/constraintlayout/helper/widget/Grid;->t0(ILjava/lang/String;)[F

    .line 20
    move-result-object v2

    .line 21
    iget v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->q:I

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x1

    .line 25
    if-ne v3, v5, :cond_0

    .line 27
    iget-object v1, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 29
    aget-object v1, v1, v4

    .line 31
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 37
    iget-object v2, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 39
    aget-object v2, v2, v4

    .line 41
    invoke-direct {p0, v2}, Landroidx/constraintlayout/helper/widget/Grid;->V(Landroid/view/View;)V

    .line 44
    iput v0, v1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->i:I

    .line 46
    iput v0, v1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->l:I

    .line 48
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 50
    aget-object v0, v0, v4

    .line 52
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 55
    return-void

    .line 56
    :cond_0
    :goto_0
    iget v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->q:I

    .line 58
    if-ge v4, v3, :cond_5

    .line 60
    iget-object v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 62
    aget-object v3, v3, v4

    .line 64
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 67
    move-result-object v3

    .line 68
    check-cast v3, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 70
    iget-object v6, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 72
    aget-object v6, v6, v4

    .line 74
    invoke-direct {p0, v6}, Landroidx/constraintlayout/helper/widget/Grid;->V(Landroid/view/View;)V

    .line 77
    if-eqz v2, :cond_1

    .line 79
    aget v6, v2, v4

    .line 81
    iput v6, v3, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->M:F

    .line 83
    :cond_1
    if-lez v4, :cond_2

    .line 85
    iget-object v6, p0, Landroidx/constraintlayout/helper/widget/Grid;->G:[I

    .line 87
    add-int/lit8 v7, v4, -0x1

    .line 89
    aget v6, v6, v7

    .line 91
    iput v6, v3, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->j:I

    .line 93
    goto :goto_1

    .line 94
    :cond_2
    iput v0, v3, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->i:I

    .line 96
    :goto_1
    iget v6, p0, Landroidx/constraintlayout/helper/widget/Grid;->q:I

    .line 98
    sub-int/2addr v6, v5

    .line 99
    if-ge v4, v6, :cond_3

    .line 101
    iget-object v6, p0, Landroidx/constraintlayout/helper/widget/Grid;->G:[I

    .line 103
    add-int/lit8 v7, v4, 0x1

    .line 105
    aget v6, v6, v7

    .line 107
    iput v6, v3, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->k:I

    .line 109
    goto :goto_2

    .line 110
    :cond_3
    iput v0, v3, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->l:I

    .line 112
    :goto_2
    if-lez v4, :cond_4

    .line 114
    iget v6, p0, Landroidx/constraintlayout/helper/widget/Grid;->y:F

    .line 116
    float-to-int v6, v6

    .line 117
    iput v6, v3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 119
    :cond_4
    iget-object v6, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 121
    aget-object v6, v6, v4

    .line 123
    invoke-virtual {v6, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 126
    add-int/lit8 v4, v4, 0x1

    .line 128
    goto :goto_0

    .line 129
    :cond_5
    :goto_3
    if-ge v3, v1, :cond_6

    .line 131
    iget-object v2, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 133
    aget-object v2, v2, v3

    .line 135
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 138
    move-result-object v2

    .line 139
    check-cast v2, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 141
    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 143
    aget-object v4, v4, v3

    .line 145
    invoke-direct {p0, v4}, Landroidx/constraintlayout/helper/widget/Grid;->V(Landroid/view/View;)V

    .line 148
    iput v0, v2, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->i:I

    .line 150
    iput v0, v2, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->l:I

    .line 152
    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 154
    aget-object v4, v4, v3

    .line 156
    invoke-virtual {v4, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 159
    add-int/lit8 v3, v3, 0x1

    .line 161
    goto :goto_3

    .line 162
    :cond_6
    return-void
.end method


# virtual methods
.method public A0(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->w:Ljava/lang/String;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    iput-object p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->w:Ljava/lang/String;

    .line 14
    const/4 p1, 0x1

    .line 15
    invoke-direct {p0, p1}, Landroidx/constraintlayout/helper/widget/Grid;->X(Z)Z

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 21
    return-void
.end method

.method public B0(I)V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x32

    .line 3
    if-le p1, v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->r:I

    .line 8
    if-ne v0, p1, :cond_1

    .line 10
    :goto_0
    return-void

    .line 11
    :cond_1
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->r:I

    .line 13
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Grid;->F0()V

    .line 16
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Grid;->m0()V

    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-direct {p0, p1}, Landroidx/constraintlayout/helper/widget/Grid;->X(Z)Z

    .line 23
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 26
    return-void
.end method

.method protected C(Landroid/util/AttributeSet;)V
    .locals 6

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/constraintlayout/widget/VirtualLayout;->C(Landroid/util/AttributeSet;)V

    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintHelper;->e:Z

    .line 7
    if-eqz p1, :cond_c

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Landroidx/constraintlayout/widget/h$c;->M8:[I

    .line 15
    invoke-virtual {v0, p1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x0

    .line 24
    move v2, v1

    .line 25
    :goto_0
    if-ge v2, v0, :cond_b

    .line 27
    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 30
    move-result v3

    .line 31
    sget v4, Landroidx/constraintlayout/widget/h$c;->S8:I

    .line 33
    if-ne v3, v4, :cond_0

    .line 35
    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 38
    move-result v3

    .line 39
    iput v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->r:I

    .line 41
    goto/16 :goto_1

    .line 43
    :cond_0
    sget v4, Landroidx/constraintlayout/widget/h$c;->O8:I

    .line 45
    if-ne v3, v4, :cond_1

    .line 47
    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 50
    move-result v3

    .line 51
    iput v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->t:I

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    sget v4, Landroidx/constraintlayout/widget/h$c;->U8:I

    .line 56
    if-ne v3, v4, :cond_2

    .line 58
    invoke-virtual {p1, v3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 61
    move-result-object v3

    .line 62
    iput-object v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->u:Ljava/lang/String;

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    sget v4, Landroidx/constraintlayout/widget/h$c;->T8:I

    .line 67
    if-ne v3, v4, :cond_3

    .line 69
    invoke-virtual {p1, v3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 72
    move-result-object v3

    .line 73
    iput-object v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->v:Ljava/lang/String;

    .line 75
    goto :goto_1

    .line 76
    :cond_3
    sget v4, Landroidx/constraintlayout/widget/h$c;->R8:I

    .line 78
    if-ne v3, v4, :cond_4

    .line 80
    invoke-virtual {p1, v3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 83
    move-result-object v3

    .line 84
    iput-object v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->w:Ljava/lang/String;

    .line 86
    goto :goto_1

    .line 87
    :cond_4
    sget v4, Landroidx/constraintlayout/widget/h$c;->N8:I

    .line 89
    if-ne v3, v4, :cond_5

    .line 91
    invoke-virtual {p1, v3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 94
    move-result-object v3

    .line 95
    iput-object v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->x:Ljava/lang/String;

    .line 97
    goto :goto_1

    .line 98
    :cond_5
    sget v4, Landroidx/constraintlayout/widget/h$c;->Q8:I

    .line 100
    if-ne v3, v4, :cond_6

    .line 102
    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 105
    move-result v3

    .line 106
    iput v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->A:I

    .line 108
    goto :goto_1

    .line 109
    :cond_6
    sget v4, Landroidx/constraintlayout/widget/h$c;->P8:I

    .line 111
    const/4 v5, 0x0

    .line 112
    if-ne v3, v4, :cond_7

    .line 114
    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 117
    move-result v3

    .line 118
    iput v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->y:F

    .line 120
    goto :goto_1

    .line 121
    :cond_7
    sget v4, Landroidx/constraintlayout/widget/h$c;->X8:I

    .line 123
    if-ne v3, v4, :cond_8

    .line 125
    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 128
    move-result v3

    .line 129
    iput v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->z:F

    .line 131
    goto :goto_1

    .line 132
    :cond_8
    sget v4, Landroidx/constraintlayout/widget/h$c;->W8:I

    .line 134
    if-ne v3, v4, :cond_9

    .line 136
    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 139
    move-result v3

    .line 140
    iput-boolean v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->C:Z

    .line 142
    goto :goto_1

    .line 143
    :cond_9
    sget v4, Landroidx/constraintlayout/widget/h$c;->V8:I

    .line 145
    if-ne v3, v4, :cond_a

    .line 147
    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 150
    move-result v3

    .line 151
    iput-boolean v3, p0, Landroidx/constraintlayout/helper/widget/Grid;->D:Z

    .line 153
    :cond_a
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 155
    goto/16 :goto_0

    .line 157
    :cond_b
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Grid;->F0()V

    .line 160
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Grid;->m0()V

    .line 163
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 166
    :cond_c
    return-void
.end method

.method public C0(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->v:Ljava/lang/String;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    iput-object p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->v:Ljava/lang/String;

    .line 14
    const/4 p1, 0x1

    .line 15
    invoke-direct {p0, p1}, Landroidx/constraintlayout/helper/widget/Grid;->X(Z)Z

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 21
    return-void
.end method

.method public D0(Ljava/lang/CharSequence;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->u:Ljava/lang/String;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->u:Ljava/lang/String;

    .line 18
    const/4 p1, 0x1

    .line 19
    invoke-direct {p0, p1}, Landroidx/constraintlayout/helper/widget/Grid;->X(Z)Z

    .line 22
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 25
    return-void
.end method

.method public E0(F)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p1, v0

    .line 4
    if-gez v0, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->z:F

    .line 9
    cmpl-float v0, v0, p1

    .line 11
    if-nez v0, :cond_1

    .line 13
    :goto_0
    return-void

    .line 14
    :cond_1
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->z:F

    .line 16
    const/4 p1, 0x1

    .line 17
    invoke-direct {p0, p1}, Landroidx/constraintlayout/helper/widget/Grid;->X(Z)Z

    .line 20
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 23
    return-void
.end method

.method public Z()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->x:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public a0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->t:I

    .line 3
    return v0
.end method

.method public b0()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->y:F

    .line 3
    return v0
.end method

.method public d0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->A:I

    .line 3
    return v0
.end method

.method public f0()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->w:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public g0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->r:I

    .line 3
    return v0
.end method

.method public h0()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->v:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public i0()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->u:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public j0()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->z:F

    .line 3
    return v0
.end method

.method public onAttachedToWindow()V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/constraintlayout/widget/VirtualLayout;->onAttachedToWindow()V

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 10
    iput-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->p:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-direct {p0, v0}, Landroidx/constraintlayout/helper/widget/Grid;->X(Z)Z

    .line 16
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 16
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->isInEditMode()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    move-object/from16 v10, p0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    new-instance v6, Landroid/graphics/Paint;

    .line 12
    invoke-direct {v6}, Landroid/graphics/Paint;-><init>()V

    .line 15
    const/high16 v0, -0x10000

    .line 17
    invoke-virtual {v6, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 20
    sget-object v0, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 22
    invoke-virtual {v6, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 25
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getTop()I

    .line 28
    move-result v0

    .line 29
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getLeft()I

    .line 32
    move-result v7

    .line 33
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getBottom()I

    .line 36
    move-result v8

    .line 37
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getRight()I

    .line 40
    move-result v9

    .line 41
    move-object/from16 v10, p0

    .line 43
    iget-object v11, v10, Landroidx/constraintlayout/helper/widget/Grid;->o:[Landroid/view/View;

    .line 45
    array-length v12, v11

    .line 46
    const/4 v1, 0x0

    .line 47
    move v13, v1

    .line 48
    :goto_0
    if-ge v13, v12, :cond_1

    .line 50
    aget-object v1, v11, v13

    .line 52
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 55
    move-result v2

    .line 56
    sub-int/2addr v2, v7

    .line 57
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 60
    move-result v3

    .line 61
    sub-int v14, v3, v0

    .line 63
    invoke-virtual {v1}, Landroid/view/View;->getRight()I

    .line 66
    move-result v3

    .line 67
    sub-int/2addr v3, v7

    .line 68
    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    .line 71
    move-result v1

    .line 72
    sub-int v15, v1, v0

    .line 74
    int-to-float v2, v2

    .line 75
    int-to-float v4, v3

    .line 76
    sub-int v1, v8, v0

    .line 78
    int-to-float v5, v1

    .line 79
    const/4 v3, 0x0

    .line 80
    move-object/from16 v1, p1

    .line 82
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 85
    int-to-float v3, v14

    .line 86
    sub-int v1, v9, v7

    .line 88
    int-to-float v4, v1

    .line 89
    int-to-float v5, v15

    .line 90
    const/4 v2, 0x0

    .line 91
    move-object/from16 v1, p1

    .line 93
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 96
    add-int/lit8 v13, v13, 0x1

    .line 98
    goto :goto_0

    .line 99
    :cond_1
    :goto_1
    return-void
.end method

.method public w0(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->x:Ljava/lang/String;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    iput-object p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->x:Ljava/lang/String;

    .line 14
    const/4 p1, 0x1

    .line 15
    invoke-direct {p0, p1}, Landroidx/constraintlayout/helper/widget/Grid;->X(Z)Z

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 21
    return-void
.end method

.method public x0(I)V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x32

    .line 3
    if-le p1, v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->t:I

    .line 8
    if-ne v0, p1, :cond_1

    .line 10
    :goto_0
    return-void

    .line 11
    :cond_1
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->t:I

    .line 13
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Grid;->F0()V

    .line 16
    invoke-direct {p0}, Landroidx/constraintlayout/helper/widget/Grid;->m0()V

    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-direct {p0, p1}, Landroidx/constraintlayout/helper/widget/Grid;->X(Z)Z

    .line 23
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 26
    return-void
.end method

.method public y0(F)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p1, v0

    .line 4
    if-gez v0, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/helper/widget/Grid;->y:F

    .line 9
    cmpl-float v0, v0, p1

    .line 11
    if-nez v0, :cond_1

    .line 13
    :goto_0
    return-void

    .line 14
    :cond_1
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->y:F

    .line 16
    const/4 p1, 0x1

    .line 17
    invoke-direct {p0, p1}, Landroidx/constraintlayout/helper/widget/Grid;->X(Z)Z

    .line 20
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 23
    return-void
.end method

.method public z0(I)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_0

    .line 4
    if-eq p1, v0, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget v1, p0, Landroidx/constraintlayout/helper/widget/Grid;->A:I

    .line 9
    if-ne v1, p1, :cond_1

    .line 11
    :goto_0
    return-void

    .line 12
    :cond_1
    iput p1, p0, Landroidx/constraintlayout/helper/widget/Grid;->A:I

    .line 14
    invoke-direct {p0, v0}, Landroidx/constraintlayout/helper/widget/Grid;->X(Z)Z

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 20
    return-void
.end method
