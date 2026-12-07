.class public Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;
.super Landroid/widget/FrameLayout;
.source "NavigationRailFrameLayout.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# instance fields
.field a:I

.field b:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 4
    const/4 p1, 0x0

    .line 5
    iput p1, p0, Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;->a:I

    .line 7
    iput-boolean p1, p0, Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;->b:Z

    .line 9
    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;->a:I

    .line 3
    return-void
.end method

.method public b(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;->b:Z

    .line 3
    return-void
.end method

.method protected onLayout(ZIIII)V
    .locals 4

    .prologue
    .line 1
    invoke-super/range {p0 .. p5}, Landroid/widget/FrameLayout;->onLayout(ZIIII)V

    .line 4
    move-object p1, p0

    .line 5
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 8
    move-result p2

    .line 9
    iget p3, p1, Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;->a:I

    .line 11
    const/4 p4, 0x0

    .line 12
    :goto_0
    if-ge p4, p2, :cond_0

    .line 14
    invoke-virtual {p0, p4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    move-result-object p5

    .line 18
    invoke-virtual {p5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 24
    invoke-virtual {p5}, Landroid/view/View;->getTop()I

    .line 27
    move-result v1

    .line 28
    invoke-static {p3, v1}, Ljava/lang/Math;->max(II)I

    .line 31
    move-result p3

    .line 32
    iget v1, v0, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 34
    add-int/2addr p3, v1

    .line 35
    invoke-virtual {p5}, Landroid/view/View;->getLeft()I

    .line 38
    move-result v1

    .line 39
    invoke-virtual {p5}, Landroid/view/View;->getRight()I

    .line 42
    move-result v2

    .line 43
    invoke-virtual {p5}, Landroid/view/View;->getMeasuredHeight()I

    .line 46
    move-result v3

    .line 47
    add-int/2addr v3, p3

    .line 48
    invoke-virtual {p5, v1, p3, v2, v3}, Landroid/view/View;->layout(IIII)V

    .line 51
    invoke-virtual {p5}, Landroid/view/View;->getMeasuredHeight()I

    .line 54
    move-result p5

    .line 55
    iget v0, v0, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 57
    add-int/2addr p5, v0

    .line 58
    add-int/2addr p3, p5

    .line 59
    add-int/lit8 p4, p4, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    return-void
.end method

.method protected onMeasure(II)V
    .locals 5

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onMeasure(II)V

    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 12
    move-result-object v2

    .line 13
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 16
    move-result v3

    .line 17
    const/4 v4, 0x1

    .line 18
    if-le v0, v4, :cond_0

    .line 20
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p0, v0, p1, p2}, Landroid/view/ViewGroup;->measureChild(Landroid/view/View;II)V

    .line 27
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 33
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 36
    move-result v0

    .line 37
    iget v2, v1, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 39
    add-int/2addr v0, v2

    .line 40
    iget v1, v1, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 42
    add-int/2addr v1, v0

    .line 43
    sub-int v0, v3, v1

    .line 45
    iget v2, p0, Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;->a:I

    .line 47
    sub-int/2addr v0, v2

    .line 48
    invoke-virtual {p0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 51
    move-result-object v2

    .line 52
    iget-boolean v4, p0, Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;->b:Z

    .line 54
    if-nez v4, :cond_0

    .line 56
    const/high16 p2, -0x80000000

    .line 58
    invoke-static {v0, p2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 61
    move-result p2

    .line 62
    :cond_0
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 68
    invoke-virtual {p0, v2, p1, p2}, Landroid/view/ViewGroup;->measureChild(Landroid/view/View;II)V

    .line 71
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredHeight()I

    .line 74
    move-result p1

    .line 75
    iget p2, v0, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 77
    add-int/2addr p1, p2

    .line 78
    iget p2, v0, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 80
    add-int/2addr p1, p2

    .line 81
    iget p2, p0, Lcom/google/android/material/navigationrail/NavigationRailFrameLayout;->a:I

    .line 83
    add-int/2addr p2, v1

    .line 84
    add-int/2addr p2, p1

    .line 85
    invoke-static {v3, p2}, Ljava/lang/Math;->max(II)I

    .line 88
    move-result p1

    .line 89
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 92
    move-result p2

    .line 93
    invoke-virtual {p0, p2, p1}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 96
    return-void
.end method
