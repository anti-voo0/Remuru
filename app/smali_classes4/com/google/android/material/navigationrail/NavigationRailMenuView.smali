.class public Lcom/google/android/material/navigationrail/NavigationRailMenuView;
.super Lcom/google/android/material/navigation/NavigationBarMenuView;
.source "NavigationRailMenuView.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# instance fields
.field private H2:I
    .annotation build Landroidx/annotation/u0;
    .end annotation
.end field

.field private I2:I
    .annotation build Landroidx/annotation/u0;
    .end annotation
.end field

.field private final J2:Landroid/widget/FrameLayout$LayoutParams;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;-><init>(Landroid/content/Context;)V

    .line 4
    const/4 p1, -0x1

    .line 5
    iput p1, p0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->H2:I

    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->I2:I

    .line 10
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 12
    const/4 v1, -0x2

    .line 13
    invoke-direct {v0, p1, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 16
    iput-object v0, p0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->J2:Landroid/widget/FrameLayout$LayoutParams;

    .line 18
    const/16 p1, 0x31

    .line 20
    iput p1, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 22
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 25
    const/4 p1, 0x1

    .line 26
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->v0(Z)V

    .line 29
    return-void
.end method

.method private Y0(III)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p3}, Ljava/lang/Math;->max(II)I

    .line 5
    move-result p3

    .line 6
    div-int/2addr p2, p3

    .line 7
    iget p3, p0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->H2:I

    .line 9
    const/4 v0, -0x1

    .line 10
    if-eq p3, v0, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 16
    move-result p3

    .line 17
    :goto_0
    invoke-static {p3, p2}, Ljava/lang/Math;->min(II)I

    .line 20
    move-result p1

    .line 21
    const/4 p2, 0x0

    .line 22
    invoke-static {p1, p2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 25
    move-result p1

    .line 26
    return p1
.end method

.method private Z0(Landroid/view/View;II)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1, p2, p3}, Landroid/view/View;->measure(II)V

    .line 4
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 7
    move-result p2

    .line 8
    const/16 p3, 0x8

    .line 10
    if-eq p2, p3, :cond_0

    .line 12
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 15
    move-result p1

    .line 16
    return p1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return p1
.end method

.method private a1(IIILandroid/view/View;)I
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 5
    move-result v1

    .line 6
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 9
    move-result v2

    .line 10
    move v3, v0

    .line 11
    move v4, v3

    .line 12
    :goto_0
    if-ge v3, v2, :cond_1

    .line 14
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    move-result-object v5

    .line 18
    instance-of v6, v5, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 20
    if-nez v6, :cond_0

    .line 22
    invoke-direct {p0, v5, p1, v1}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->Z0(Landroid/view/View;II)I

    .line 25
    move-result v5

    .line 26
    sub-int/2addr p2, v5

    .line 27
    add-int/2addr v4, v5

    .line 28
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    .line 34
    move-result p2

    .line 35
    if-nez p4, :cond_2

    .line 37
    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->Y0(III)I

    .line 40
    move-result p2

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    invoke-virtual {p4}, Landroid/view/View;->getMeasuredHeight()I

    .line 45
    move-result p2

    .line 46
    invoke-static {p2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 49
    move-result p2

    .line 50
    :goto_1
    move p3, v0

    .line 51
    move v1, p3

    .line 52
    :goto_2
    if-ge p3, v2, :cond_5

    .line 54
    invoke-virtual {p0, p3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 61
    move-result v5

    .line 62
    if-nez v5, :cond_3

    .line 64
    add-int/lit8 v1, v1, 0x1

    .line 66
    :cond_3
    instance-of v5, v3, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 68
    if-eqz v5, :cond_4

    .line 70
    if-eq v3, p4, :cond_4

    .line 72
    invoke-direct {p0, v3, p1, p2}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->Z0(Landroid/view/View;II)I

    .line 75
    move-result v3

    .line 76
    add-int/2addr v4, v3

    .line 77
    :cond_4
    add-int/lit8 p3, p3, 0x1

    .line 79
    goto :goto_2

    .line 80
    :cond_5
    add-int/lit8 v1, v1, -0x1

    .line 82
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 85
    move-result p1

    .line 86
    iget p2, p0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->I2:I

    .line 88
    mul-int/2addr p1, p2

    .line 89
    add-int/2addr p1, v4

    .line 90
    return p1
.end method

.method private b1(III)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->U()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->Y0(III)I

    .line 14
    move-result v1

    .line 15
    invoke-direct {p0, v0, p1, v1}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->Z0(Landroid/view/View;II)I

    .line 18
    move-result v1

    .line 19
    sub-int/2addr p2, v1

    .line 20
    add-int/lit8 p3, p3, -0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    :goto_0
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->a1(IIILandroid/view/View;)I

    .line 27
    move-result p1

    .line 28
    add-int/2addr v1, p1

    .line 29
    return v1
.end method


# virtual methods
.method public V0()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->H2:I

    .line 3
    return v0
.end method

.method public W0()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->I2:I

    .line 3
    return v0
.end method

.method X0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->J2:Landroid/widget/FrameLayout$LayoutParams;

    .line 3
    iget v0, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 5
    return v0
.end method

.method public c1(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->H2:I

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput p1, p0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->H2:I

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 10
    :cond_0
    return-void
.end method

.method public d1(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->I2:I

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput p1, p0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->I2:I

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 10
    :cond_0
    return-void
.end method

.method e1(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->J2:Landroid/widget/FrameLayout$LayoutParams;

    .line 3
    iget v1, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 5
    if-eq v1, p1, :cond_0

    .line 7
    iput p1, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 9
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 12
    :cond_0
    return-void
.end method

.method protected i(Landroid/content/Context;)Lcom/google/android/material/navigation/NavigationBarItemView;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/navigationrail/c;

    .line 3
    invoke-direct {v0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;-><init>(Landroid/content/Context;)V

    .line 6
    return-object v0
.end method

.method protected onLayout(ZIIII)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    move-result p1

    .line 5
    sub-int/2addr p4, p2

    .line 6
    const/4 p2, 0x0

    .line 7
    move p3, p2

    .line 8
    move p5, p3

    .line 9
    move v0, p5

    .line 10
    :goto_0
    const/16 v1, 0x8

    .line 12
    if-ge p3, p1, :cond_1

    .line 14
    invoke-virtual {p0, p3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 21
    move-result v3

    .line 22
    if-eq v3, v1, :cond_0

    .line 24
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredHeight()I

    .line 27
    move-result v1

    .line 28
    add-int/2addr v0, v1

    .line 29
    add-int/lit8 p5, p5, 0x1

    .line 31
    :cond_0
    add-int/lit8 p3, p3, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 p3, 0x1

    .line 35
    if-gt p5, p3, :cond_2

    .line 37
    move p3, p2

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 42
    move-result v2

    .line 43
    sub-int/2addr v2, v0

    .line 44
    sub-int/2addr p5, p3

    .line 45
    div-int/2addr v2, p5

    .line 46
    iget p3, p0, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->I2:I

    .line 48
    invoke-static {v2, p3}, Ljava/lang/Math;->min(II)I

    .line 51
    move-result p3

    .line 52
    invoke-static {p2, p3}, Ljava/lang/Math;->max(II)I

    .line 55
    move-result p3

    .line 56
    :goto_1
    move p5, p2

    .line 57
    move v0, p5

    .line 58
    :goto_2
    if-ge p5, p1, :cond_4

    .line 60
    invoke-virtual {p0, p5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 67
    move-result v3

    .line 68
    if-eq v3, v1, :cond_3

    .line 70
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredHeight()I

    .line 73
    move-result v3

    .line 74
    add-int v4, v3, v0

    .line 76
    invoke-virtual {v2, p2, v0, p4, v4}, Landroid/view/View;->layout(IIII)V

    .line 79
    add-int/2addr v3, p3

    .line 80
    add-int/2addr v0, v3

    .line 81
    :cond_3
    add-int/lit8 p5, p5, 0x1

    .line 83
    goto :goto_2

    .line 84
    :cond_4
    return-void
.end method

.method protected onMeasure(II)V
    .locals 3

    .prologue
    .line 1
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->o()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    if-le v1, v2, :cond_0

    .line 12
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->O()I

    .line 15
    move-result v2

    .line 16
    invoke-virtual {p0, v2, v1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->Y(II)Z

    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 22
    invoke-direct {p0, p1, v0, v1}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->b1(III)I

    .line 25
    move-result v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v2, 0x0

    .line 28
    invoke-direct {p0, p1, v0, v1, v2}, Lcom/google/android/material/navigationrail/NavigationRailMenuView;->a1(IIILandroid/view/View;)I

    .line 31
    move-result v0

    .line 32
    :goto_0
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 35
    move-result p1

    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-static {v0, p2, v1}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 40
    move-result p2

    .line 41
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 44
    return-void
.end method
