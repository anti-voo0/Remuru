.class public Lcom/google/android/material/shape/i;
.super Ljava/lang/Object;
.source "InterpolateOnScrollPositionChangeHelper.java"


# instance fields
.field private a:Landroid/view/View;

.field private b:Lcom/google/android/material/shape/k;

.field private c:Landroid/widget/ScrollView;

.field private final d:[I

.field private final e:[I

.field private final f:Landroid/view/ViewTreeObserver$OnScrollChangedListener;


# direct methods
.method public constructor <init>(Landroid/view/View;Lcom/google/android/material/shape/k;Landroid/widget/ScrollView;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x2

    .line 5
    new-array v1, v0, [I

    .line 7
    iput-object v1, p0, Lcom/google/android/material/shape/i;->d:[I

    .line 9
    new-array v0, v0, [I

    .line 11
    iput-object v0, p0, Lcom/google/android/material/shape/i;->e:[I

    .line 13
    new-instance v0, Lcom/google/android/material/shape/i$a;

    .line 15
    invoke-direct {v0, p0}, Lcom/google/android/material/shape/i$a;-><init>(Lcom/google/android/material/shape/i;)V

    .line 18
    iput-object v0, p0, Lcom/google/android/material/shape/i;->f:Landroid/view/ViewTreeObserver$OnScrollChangedListener;

    .line 20
    iput-object p1, p0, Lcom/google/android/material/shape/i;->a:Landroid/view/View;

    .line 22
    iput-object p2, p0, Lcom/google/android/material/shape/i;->b:Lcom/google/android/material/shape/k;

    .line 24
    iput-object p3, p0, Lcom/google/android/material/shape/i;->c:Landroid/widget/ScrollView;

    .line 26
    return-void
.end method


# virtual methods
.method public a(Landroid/widget/ScrollView;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/shape/i;->c:Landroid/widget/ScrollView;

    .line 3
    return-void
.end method

.method public b(Lcom/google/android/material/shape/k;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/shape/i;->b:Lcom/google/android/material/shape/k;

    .line 3
    return-void
.end method

.method public c(Landroid/view/ViewTreeObserver;)V
    .locals 1
    .param p1    # Landroid/view/ViewTreeObserver;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/i;->f:Landroid/view/ViewTreeObserver$OnScrollChangedListener;

    .line 3
    invoke-virtual {p1, v0}, Landroid/view/ViewTreeObserver;->addOnScrollChangedListener(Landroid/view/ViewTreeObserver$OnScrollChangedListener;)V

    .line 6
    return-void
.end method

.method public d(Landroid/view/ViewTreeObserver;)V
    .locals 1
    .param p1    # Landroid/view/ViewTreeObserver;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/i;->f:Landroid/view/ViewTreeObserver$OnScrollChangedListener;

    .line 3
    invoke-virtual {p1, v0}, Landroid/view/ViewTreeObserver;->removeOnScrollChangedListener(Landroid/view/ViewTreeObserver$OnScrollChangedListener;)V

    .line 6
    return-void
.end method

.method public e()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/i;->c:Landroid/widget/ScrollView;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto/16 :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_4

    .line 13
    iget-object v0, p0, Lcom/google/android/material/shape/i;->c:Landroid/widget/ScrollView;

    .line 15
    iget-object v1, p0, Lcom/google/android/material/shape/i;->d:[I

    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->getLocationInWindow([I)V

    .line 20
    iget-object v0, p0, Lcom/google/android/material/shape/i;->c:Landroid/widget/ScrollView;

    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Lcom/google/android/material/shape/i;->e:[I

    .line 29
    invoke-virtual {v0, v1}, Landroid/view/View;->getLocationInWindow([I)V

    .line 32
    iget-object v0, p0, Lcom/google/android/material/shape/i;->a:Landroid/view/View;

    .line 34
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 37
    move-result v0

    .line 38
    iget-object v1, p0, Lcom/google/android/material/shape/i;->d:[I

    .line 40
    const/4 v2, 0x1

    .line 41
    aget v1, v1, v2

    .line 43
    sub-int/2addr v0, v1

    .line 44
    iget-object v1, p0, Lcom/google/android/material/shape/i;->e:[I

    .line 46
    aget v1, v1, v2

    .line 48
    add-int/2addr v0, v1

    .line 49
    iget-object v1, p0, Lcom/google/android/material/shape/i;->a:Landroid/view/View;

    .line 51
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 54
    move-result v1

    .line 55
    iget-object v2, p0, Lcom/google/android/material/shape/i;->c:Landroid/widget/ScrollView;

    .line 57
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 60
    move-result v2

    .line 61
    const/4 v3, 0x0

    .line 62
    const/high16 v4, 0x3f800000    # 1.0f

    .line 64
    if-gez v0, :cond_1

    .line 66
    iget-object v2, p0, Lcom/google/android/material/shape/i;->b:Lcom/google/android/material/shape/k;

    .line 68
    int-to-float v0, v0

    .line 69
    int-to-float v1, v1

    .line 70
    div-float/2addr v0, v1

    .line 71
    add-float/2addr v0, v4

    .line 72
    invoke-static {v4, v0}, Ljava/lang/Math;->min(FF)F

    .line 75
    move-result v0

    .line 76
    invoke-static {v3, v0}, Ljava/lang/Math;->max(FF)F

    .line 79
    move-result v0

    .line 80
    invoke-virtual {v2, v0}, Lcom/google/android/material/shape/k;->E0(F)V

    .line 83
    iget-object v0, p0, Lcom/google/android/material/shape/i;->a:Landroid/view/View;

    .line 85
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 88
    return-void

    .line 89
    :cond_1
    add-int/2addr v0, v1

    .line 90
    if-le v0, v2, :cond_2

    .line 92
    sub-int/2addr v0, v2

    .line 93
    iget-object v2, p0, Lcom/google/android/material/shape/i;->b:Lcom/google/android/material/shape/k;

    .line 95
    int-to-float v0, v0

    .line 96
    int-to-float v1, v1

    .line 97
    div-float/2addr v0, v1

    .line 98
    sub-float v0, v4, v0

    .line 100
    invoke-static {v4, v0}, Ljava/lang/Math;->min(FF)F

    .line 103
    move-result v0

    .line 104
    invoke-static {v3, v0}, Ljava/lang/Math;->max(FF)F

    .line 107
    move-result v0

    .line 108
    invoke-virtual {v2, v0}, Lcom/google/android/material/shape/k;->E0(F)V

    .line 111
    iget-object v0, p0, Lcom/google/android/material/shape/i;->a:Landroid/view/View;

    .line 113
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 116
    return-void

    .line 117
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/shape/i;->b:Lcom/google/android/material/shape/k;

    .line 119
    invoke-virtual {v0}, Lcom/google/android/material/shape/k;->K()F

    .line 122
    move-result v0

    .line 123
    cmpl-float v0, v0, v4

    .line 125
    if-eqz v0, :cond_3

    .line 127
    iget-object v0, p0, Lcom/google/android/material/shape/i;->b:Lcom/google/android/material/shape/k;

    .line 129
    invoke-virtual {v0, v4}, Lcom/google/android/material/shape/k;->E0(F)V

    .line 132
    iget-object v0, p0, Lcom/google/android/material/shape/i;->a:Landroid/view/View;

    .line 134
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 137
    :cond_3
    :goto_0
    return-void

    .line 138
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 140
    const-string v1, "Scroll bar must contain a child to calculate interpolation."

    .line 142
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 145
    throw v0
.end method
