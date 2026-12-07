.class final Lcom/google/android/material/datepicker/MaterialCalendarGridView;
.super Landroid/widget/GridView;
.source "MaterialCalendarGridView.java"


# instance fields
.field private final a:Ljava/util/Calendar;

.field private final b:Z

.field private c:Lcom/google/android/material/datepicker/j$o;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .prologue
    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/GridView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    invoke-static {}, Lcom/google/android/material/datepicker/z;->x()Ljava/util/Calendar;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->a:Ljava/util/Calendar;

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const p2, 0x101020d

    .line 6
    invoke-static {p1, p2}, Lcom/google/android/material/datepicker/o;->G(Landroid/content/Context;I)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 7
    sget p1, Lk5/a$h;->o:I

    invoke-virtual {p0, p1}, Landroid/view/View;->setNextFocusLeftId(I)V

    .line 8
    sget p1, Lk5/a$h;->x:I

    invoke-virtual {p0, p1}, Landroid/view/View;->setNextFocusRightId(I)V

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    .line 10
    sget p2, Lk5/a$c;->ra:I

    invoke-static {p1, p2}, Lcom/google/android/material/datepicker/o;->G(Landroid/content/Context;I)Z

    move-result p1

    .line 11
    iput-boolean p1, p0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->b:Z

    .line 12
    new-instance p1, Lcom/google/android/material/datepicker/MaterialCalendarGridView$a;

    invoke-direct {p1, p0}, Lcom/google/android/material/datepicker/MaterialCalendarGridView$a;-><init>(Lcom/google/android/material/datepicker/MaterialCalendarGridView;)V

    invoke-static {p0, p1}, Landroidx/core/view/y1;->I1(Landroid/view/View;Landroidx/core/view/a;)V

    return-void
.end method

.method public static a(Lcom/google/android/material/datepicker/MaterialCalendarGridView;)V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/google/android/material/datepicker/s;

    .line 7
    invoke-direct {p0, v0}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->b(Lcom/google/android/material/datepicker/s;)V

    .line 10
    return-void
.end method

.method private b(Lcom/google/android/material/datepicker/s;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/widget/AbsListView;->getSelector()Landroid/graphics/drawable/Drawable;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/google/android/material/focus/FocusRingDrawable;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    move-result-object v1

    .line 14
    invoke-static {v1, v0}, Lcom/google/android/material/focus/FocusRingDrawable;->i0(Landroid/content/Context;Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 17
    move-result-object v0

    .line 18
    instance-of v1, v0, Lcom/google/android/material/focus/FocusRingDrawable;

    .line 20
    if-eqz v1, :cond_2

    .line 22
    check-cast v0, Lcom/google/android/material/focus/FocusRingDrawable;

    .line 24
    iget-object p1, p1, Lcom/google/android/material/datepicker/s;->d:Lcom/google/android/material/datepicker/b;

    .line 26
    if-eqz p1, :cond_1

    .line 28
    iget-object p1, p1, Lcom/google/android/material/datepicker/b;->a:Lcom/google/android/material/datepicker/a;

    .line 30
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/a;->c()Lcom/google/android/material/shape/r;

    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v0, p1}, Lcom/google/android/material/focus/FocusRingDrawable;->X(Lcom/google/android/material/shape/q;)V

    .line 37
    :cond_1
    const/4 p1, 0x1

    .line 38
    invoke-virtual {p0, p1}, Landroid/widget/AbsListView;->setDrawSelectorOnTop(Z)V

    .line 41
    invoke-virtual {p0, v0}, Landroid/widget/AbsListView;->setSelector(Landroid/graphics/drawable/Drawable;)V

    .line 44
    :cond_2
    :goto_0
    return-void
.end method

.method private c(ILandroid/graphics/Rect;)V
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0x21

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, -0x1

    .line 5
    if-eq p1, v0, :cond_3

    .line 7
    if-ne p1, v1, :cond_0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    const/16 v0, 0x82

    .line 12
    if-eq p1, v0, :cond_2

    .line 14
    const/4 v0, 0x2

    .line 15
    if-ne p1, v0, :cond_1

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    move v0, v2

    .line 19
    goto :goto_2

    .line 20
    :cond_2
    :goto_0
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/google/android/material/datepicker/s;

    .line 26
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/s;->b()I

    .line 29
    move-result v0

    .line 30
    goto :goto_2

    .line 31
    :cond_3
    :goto_1
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lcom/google/android/material/datepicker/s;

    .line 37
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/s;->c()I

    .line 40
    move-result v0

    .line 41
    :goto_2
    if-eq v0, v2, :cond_4

    .line 43
    invoke-virtual {p0, v0}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->setSelection(I)V

    .line 46
    return-void

    .line 47
    :cond_4
    invoke-super {p0, v1, p1, p2}, Landroid/widget/GridView;->onFocusChanged(ZILandroid/graphics/Rect;)V

    .line 50
    return-void
.end method

.method private e(I)Landroid/view/View;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 4
    move-result v0

    .line 5
    sub-int/2addr p1, v0

    .line 6
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method private f(IZ)Z
    .locals 2

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/material/datepicker/s;

    .line 9
    invoke-virtual {v0, p1}, Lcom/google/android/material/datepicker/s;->e(I)I

    .line 12
    move-result p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/google/android/material/datepicker/s;

    .line 20
    invoke-virtual {v0, p1}, Lcom/google/android/material/datepicker/s;->f(I)I

    .line 23
    move-result p1

    .line 24
    :goto_0
    const/4 v0, -0x1

    .line 25
    const/4 v1, 0x1

    .line 26
    if-eq p1, v0, :cond_1

    .line 28
    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->setSelection(I)V

    .line 31
    return v1

    .line 32
    :cond_1
    if-nez p2, :cond_2

    .line 34
    iget-object p1, p0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->c:Lcom/google/android/material/datepicker/j$o;

    .line 36
    if-eqz p1, :cond_2

    .line 38
    invoke-interface {p1}, Lcom/google/android/material/datepicker/j$o;->b()Z

    .line 41
    move-result p1

    .line 42
    return p1

    .line 43
    :cond_2
    if-eqz p2, :cond_3

    .line 45
    iget-object p1, p0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->c:Lcom/google/android/material/datepicker/j$o;

    .line 47
    if-eqz p1, :cond_3

    .line 49
    invoke-interface {p1}, Lcom/google/android/material/datepicker/j$o;->a()Z

    .line 52
    move-result p1

    .line 53
    return p1

    .line 54
    :cond_3
    return v1
.end method

.method private g(ILandroid/view/KeyEvent;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p2}, Landroid/view/KeyEvent;->isShiftPressed()Z

    .line 4
    move-result p2

    .line 5
    if-eqz p2, :cond_0

    .line 7
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 10
    move-result-object p2

    .line 11
    check-cast p2, Lcom/google/android/material/datepicker/s;

    .line 13
    invoke-virtual {p2, p1}, Lcom/google/android/material/datepicker/s;->f(I)I

    .line 16
    move-result p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 21
    move-result-object p2

    .line 22
    check-cast p2, Lcom/google/android/material/datepicker/s;

    .line 24
    invoke-virtual {p2, p1}, Lcom/google/android/material/datepicker/s;->e(I)I

    .line 27
    move-result p1

    .line 28
    :goto_0
    const/4 p2, -0x1

    .line 29
    if-ne p1, p2, :cond_1

    .line 31
    const/4 p1, 0x0

    .line 32
    return p1

    .line 33
    :cond_1
    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->setSelection(I)V

    .line 36
    const/4 p1, 0x1

    .line 37
    return p1
.end method

.method private static i(Landroid/view/View;)I
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getLeft()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 8
    move-result p0

    .line 9
    div-int/lit8 p0, p0, 0x2

    .line 11
    add-int/2addr p0, v0

    .line 12
    return p0
.end method

.method private static k(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Z
    .locals 3
    .param p0    # Ljava/lang/Long;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Long;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Long;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Long;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p0, :cond_2

    .line 4
    if-eqz p1, :cond_2

    .line 6
    if-eqz p2, :cond_2

    .line 8
    if-nez p3, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 14
    move-result-wide v1

    .line 15
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 18
    move-result-wide p1

    .line 19
    cmp-long p1, v1, p1

    .line 21
    if-gtz p1, :cond_2

    .line 23
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 26
    move-result-wide p1

    .line 27
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 30
    move-result-wide v1

    .line 31
    cmp-long p0, p1, v1

    .line 33
    if-gez p0, :cond_1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 p0, 0x0

    .line 37
    return p0

    .line 38
    :cond_2
    :goto_0
    return v0
.end method

.method private l(I)Z
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/google/android/material/datepicker/s;

    .line 7
    invoke-virtual {v0, p1}, Lcom/google/android/material/datepicker/s;->d(I)I

    .line 10
    move-result p1

    .line 11
    const/4 v0, -0x1

    .line 12
    if-eq p1, v0, :cond_0

    .line 14
    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->setSelection(I)V

    .line 17
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1
.end method


# virtual methods
.method public d()Lcom/google/android/material/datepicker/s;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/google/android/material/datepicker/s;

    .line 7
    return-object v0
.end method

.method public getAdapter()Landroid/widget/Adapter;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object v0

    check-cast v0, Lcom/google/android/material/datepicker/s;

    return-object v0
.end method

.method public getAdapter()Landroid/widget/ListAdapter;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 2
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object v0

    check-cast v0, Lcom/google/android/material/datepicker/s;

    return-object v0
.end method

.method h(II)Z
    .locals 3
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/google/android/material/datepicker/s;

    .line 7
    invoke-direct {p0, p2}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->l(I)Z

    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    return v2

    .line 15
    :cond_0
    const/16 v1, 0x13

    .line 17
    if-ne v1, p1, :cond_2

    .line 19
    invoke-virtual {p0}, Landroid/widget/GridView;->getNumColumns()I

    .line 22
    move-result p1

    .line 23
    :goto_0
    sub-int/2addr p2, p1

    .line 24
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/s;->g()I

    .line 27
    move-result p1

    .line 28
    if-lt p2, p1, :cond_4

    .line 30
    invoke-direct {p0, p2}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->l(I)Z

    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_1

    .line 36
    return v2

    .line 37
    :cond_1
    invoke-virtual {p0}, Landroid/widget/GridView;->getNumColumns()I

    .line 40
    move-result p1

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const/16 v1, 0x14

    .line 44
    if-ne p1, v1, :cond_4

    .line 46
    invoke-virtual {p0}, Landroid/widget/GridView;->getNumColumns()I

    .line 49
    move-result p1

    .line 50
    add-int/2addr p1, p2

    .line 51
    :goto_1
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/s;->s()I

    .line 54
    move-result p2

    .line 55
    if-gt p1, p2, :cond_4

    .line 57
    invoke-direct {p0, p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->l(I)Z

    .line 60
    move-result p2

    .line 61
    if-eqz p2, :cond_3

    .line 63
    return v2

    .line 64
    :cond_3
    invoke-virtual {p0}, Landroid/widget/GridView;->getNumColumns()I

    .line 67
    move-result p2

    .line 68
    add-int/2addr p1, p2

    .line 69
    goto :goto_1

    .line 70
    :cond_4
    const/4 p1, 0x0

    .line 71
    return p1
.end method

.method j(Lcom/google/android/material/datepicker/j$o;)V
    .locals 0
    .param p1    # Lcom/google/android/material/datepicker/j$o;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->c:Lcom/google/android/material/datepicker/j$o;

    .line 3
    return-void
.end method

.method protected onAttachedToWindow()V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 4
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/google/android/material/datepicker/s;

    .line 10
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 13
    new-instance v0, Lcom/google/android/material/datepicker/k;

    .line 15
    invoke-direct {v0, p0}, Lcom/google/android/material/datepicker/k;-><init>(Lcom/google/android/material/datepicker/MaterialCalendarGridView;)V

    .line 18
    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 21
    return-void
.end method

.method protected final onDraw(Landroid/graphics/Canvas;)V
    .locals 30
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-super/range {p0 .. p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 6
    invoke-super {v0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Lcom/google/android/material/datepicker/s;

    .line 12
    iget-object v2, v1, Lcom/google/android/material/datepicker/s;->b:Lcom/google/android/material/datepicker/DateSelector;

    .line 14
    iget-object v3, v1, Lcom/google/android/material/datepicker/s;->d:Lcom/google/android/material/datepicker/b;

    .line 16
    invoke-virtual {v1}, Lcom/google/android/material/datepicker/s;->g()I

    .line 19
    move-result v4

    .line 20
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 23
    move-result v5

    .line 24
    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    .line 27
    move-result v4

    .line 28
    invoke-virtual {v1}, Lcom/google/android/material/datepicker/s;->s()I

    .line 31
    move-result v5

    .line 32
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 35
    move-result v6

    .line 36
    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    .line 39
    move-result v5

    .line 40
    invoke-virtual {v1, v4}, Lcom/google/android/material/datepicker/s;->i(I)Ljava/lang/Long;

    .line 43
    move-result-object v6

    .line 44
    invoke-virtual {v1, v5}, Lcom/google/android/material/datepicker/s;->i(I)Ljava/lang/Long;

    .line 47
    move-result-object v7

    .line 48
    invoke-interface {v2}, Lcom/google/android/material/datepicker/DateSelector;->A3()Ljava/util/Collection;

    .line 51
    move-result-object v2

    .line 52
    check-cast v2, Ljava/util/ArrayList;

    .line 54
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 57
    move-result v8

    .line 58
    const/4 v10, 0x0

    .line 59
    :goto_0
    if-ge v10, v8, :cond_10

    .line 61
    invoke-virtual {v2, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 64
    move-result-object v11

    .line 65
    add-int/lit8 v10, v10, 0x1

    .line 67
    check-cast v11, Landroidx/core/util/p;

    .line 69
    iget-object v12, v11, Landroidx/core/util/p;->a:Ljava/lang/Object;

    .line 71
    if-eqz v12, :cond_f

    .line 73
    iget-object v13, v11, Landroidx/core/util/p;->b:Ljava/lang/Object;

    .line 75
    if-nez v13, :cond_0

    .line 77
    goto :goto_0

    .line 78
    :cond_0
    check-cast v12, Ljava/lang/Long;

    .line 80
    invoke-virtual {v12}, Ljava/lang/Long;->longValue()J

    .line 83
    move-result-wide v13

    .line 84
    iget-object v11, v11, Landroidx/core/util/p;->b:Ljava/lang/Object;

    .line 86
    check-cast v11, Ljava/lang/Long;

    .line 88
    move/from16 v16, v10

    .line 90
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    .line 93
    move-result-wide v9

    .line 94
    invoke-static {v6, v7, v12, v11}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->k(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Z

    .line 97
    move-result v11

    .line 98
    if-eqz v11, :cond_1

    .line 100
    :goto_1
    move/from16 v10, v16

    .line 102
    goto :goto_0

    .line 103
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    .line 106
    move-result v11

    .line 107
    const/4 v12, 0x1

    .line 108
    if-ne v11, v12, :cond_2

    .line 110
    move v11, v12

    .line 111
    goto :goto_2

    .line 112
    :cond_2
    const/4 v11, 0x0

    .line 113
    :goto_2
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 116
    move-result-wide v17

    .line 117
    cmp-long v17, v13, v17

    .line 119
    move/from16 v18, v12

    .line 121
    const/4 v12, 0x5

    .line 122
    if-gez v17, :cond_5

    .line 124
    invoke-virtual {v1, v4}, Lcom/google/android/material/datepicker/s;->n(I)Z

    .line 127
    move-result v13

    .line 128
    if-eqz v13, :cond_3

    .line 130
    const/4 v13, 0x0

    .line 131
    goto :goto_3

    .line 132
    :cond_3
    if-nez v11, :cond_4

    .line 134
    add-int/lit8 v13, v4, -0x1

    .line 136
    invoke-direct {v0, v13}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->e(I)Landroid/view/View;

    .line 139
    move-result-object v13

    .line 140
    invoke-virtual {v13}, Landroid/view/View;->getRight()I

    .line 143
    move-result v13

    .line 144
    goto :goto_3

    .line 145
    :cond_4
    add-int/lit8 v13, v4, -0x1

    .line 147
    invoke-direct {v0, v13}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->e(I)Landroid/view/View;

    .line 150
    move-result-object v13

    .line 151
    invoke-virtual {v13}, Landroid/view/View;->getLeft()I

    .line 154
    move-result v13

    .line 155
    :goto_3
    move v14, v13

    .line 156
    move v13, v4

    .line 157
    goto :goto_4

    .line 158
    :cond_5
    iget-object v15, v0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->a:Ljava/util/Calendar;

    .line 160
    invoke-virtual {v15, v13, v14}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 163
    iget-object v13, v0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->a:Ljava/util/Calendar;

    .line 165
    invoke-virtual {v13, v12}, Ljava/util/Calendar;->get(I)I

    .line 168
    move-result v13

    .line 169
    invoke-virtual {v1, v13}, Lcom/google/android/material/datepicker/s;->a(I)I

    .line 172
    move-result v13

    .line 173
    invoke-direct {v0, v13}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->e(I)Landroid/view/View;

    .line 176
    move-result-object v14

    .line 177
    invoke-static {v14}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->i(Landroid/view/View;)I

    .line 180
    move-result v14

    .line 181
    :goto_4
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 184
    move-result-wide v19

    .line 185
    cmp-long v15, v9, v19

    .line 187
    if-lez v15, :cond_8

    .line 189
    invoke-virtual {v1, v5}, Lcom/google/android/material/datepicker/s;->o(I)Z

    .line 192
    move-result v9

    .line 193
    if-eqz v9, :cond_6

    .line 195
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 198
    move-result v9

    .line 199
    goto :goto_5

    .line 200
    :cond_6
    if-nez v11, :cond_7

    .line 202
    invoke-direct {v0, v5}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->e(I)Landroid/view/View;

    .line 205
    move-result-object v9

    .line 206
    invoke-virtual {v9}, Landroid/view/View;->getRight()I

    .line 209
    move-result v9

    .line 210
    goto :goto_5

    .line 211
    :cond_7
    invoke-direct {v0, v5}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->e(I)Landroid/view/View;

    .line 214
    move-result-object v9

    .line 215
    invoke-virtual {v9}, Landroid/view/View;->getLeft()I

    .line 218
    move-result v9

    .line 219
    :goto_5
    move v15, v5

    .line 220
    move v10, v9

    .line 221
    move v9, v15

    .line 222
    :goto_6
    move v12, v4

    .line 223
    goto :goto_7

    .line 224
    :cond_8
    iget-object v15, v0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->a:Ljava/util/Calendar;

    .line 226
    invoke-virtual {v15, v9, v10}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 229
    iget-object v9, v0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->a:Ljava/util/Calendar;

    .line 231
    invoke-virtual {v9, v12}, Ljava/util/Calendar;->get(I)I

    .line 234
    move-result v9

    .line 235
    invoke-virtual {v1, v9}, Lcom/google/android/material/datepicker/s;->a(I)I

    .line 238
    move-result v9

    .line 239
    invoke-direct {v0, v9}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->e(I)Landroid/view/View;

    .line 242
    move-result-object v10

    .line 243
    invoke-static {v10}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->i(Landroid/view/View;)I

    .line 246
    move-result v10

    .line 247
    move v15, v5

    .line 248
    goto :goto_6

    .line 249
    :goto_7
    invoke-virtual {v1, v13}, Lcom/google/android/material/datepicker/s;->getItemId(I)J

    .line 252
    move-result-wide v4

    .line 253
    long-to-int v4, v4

    .line 254
    move/from16 v19, v4

    .line 256
    invoke-virtual {v1, v9}, Lcom/google/android/material/datepicker/s;->getItemId(I)J

    .line 259
    move-result-wide v4

    .line 260
    long-to-int v4, v4

    .line 261
    move/from16 v5, v19

    .line 263
    :goto_8
    if-gt v5, v4, :cond_e

    .line 265
    invoke-virtual {v0}, Landroid/widget/GridView;->getNumColumns()I

    .line 268
    move-result v19

    .line 269
    move-object/from16 v20, v1

    .line 271
    mul-int v1, v19, v5

    .line 273
    invoke-virtual {v0}, Landroid/widget/GridView;->getNumColumns()I

    .line 276
    move-result v19

    .line 277
    add-int v19, v19, v1

    .line 279
    move-object/from16 v21, v2

    .line 281
    add-int/lit8 v2, v19, -0x1

    .line 283
    invoke-direct {v0, v1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->e(I)Landroid/view/View;

    .line 286
    move-result-object v19

    .line 287
    invoke-virtual/range {v19 .. v19}, Landroid/view/View;->getTop()I

    .line 290
    move-result v22

    .line 291
    iget-object v0, v3, Lcom/google/android/material/datepicker/b;->a:Lcom/google/android/material/datepicker/a;

    .line 293
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/a;->f()I

    .line 296
    move-result v0

    .line 297
    add-int v0, v22, v0

    .line 299
    invoke-virtual/range {v19 .. v19}, Landroid/view/View;->getBottom()I

    .line 302
    move-result v19

    .line 303
    move/from16 v22, v4

    .line 305
    iget-object v4, v3, Lcom/google/android/material/datepicker/b;->a:Lcom/google/android/material/datepicker/a;

    .line 307
    invoke-virtual {v4}, Lcom/google/android/material/datepicker/a;->b()I

    .line 310
    move-result v4

    .line 311
    sub-int v4, v19, v4

    .line 313
    if-nez v11, :cond_b

    .line 315
    if-le v1, v13, :cond_9

    .line 317
    const/4 v1, 0x0

    .line 318
    goto :goto_9

    .line 319
    :cond_9
    move v1, v14

    .line 320
    :goto_9
    if-le v9, v2, :cond_a

    .line 322
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getWidth()I

    .line 325
    move-result v2

    .line 326
    goto :goto_c

    .line 327
    :cond_a
    move v2, v10

    .line 328
    goto :goto_c

    .line 329
    :cond_b
    if-le v9, v2, :cond_c

    .line 331
    const/4 v2, 0x0

    .line 332
    goto :goto_a

    .line 333
    :cond_c
    move v2, v10

    .line 334
    :goto_a
    if-le v1, v13, :cond_d

    .line 336
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getWidth()I

    .line 339
    move-result v1

    .line 340
    goto :goto_b

    .line 341
    :cond_d
    move v1, v14

    .line 342
    :goto_b
    move/from16 v29, v2

    .line 344
    move v2, v1

    .line 345
    move/from16 v1, v29

    .line 347
    :goto_c
    int-to-float v1, v1

    .line 348
    int-to-float v0, v0

    .line 349
    int-to-float v2, v2

    .line 350
    int-to-float v4, v4

    .line 351
    move/from16 v25, v0

    .line 353
    iget-object v0, v3, Lcom/google/android/material/datepicker/b;->h:Landroid/graphics/Paint;

    .line 355
    move-object/from16 v23, p1

    .line 357
    move-object/from16 v28, v0

    .line 359
    move/from16 v24, v1

    .line 361
    move/from16 v26, v2

    .line 363
    move/from16 v27, v4

    .line 365
    invoke-virtual/range {v23 .. v28}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 368
    add-int/lit8 v5, v5, 0x1

    .line 370
    move-object/from16 v0, p0

    .line 372
    move-object/from16 v1, v20

    .line 374
    move-object/from16 v2, v21

    .line 376
    move/from16 v4, v22

    .line 378
    goto :goto_8

    .line 379
    :cond_e
    move-object/from16 v0, p0

    .line 381
    move v4, v12

    .line 382
    move v5, v15

    .line 383
    goto/16 :goto_1

    .line 385
    :cond_f
    move/from16 v16, v10

    .line 387
    move-object/from16 v0, p0

    .line 389
    goto/16 :goto_0

    .line 391
    :cond_10
    return-void
.end method

.method protected onFocusChanged(ZILandroid/graphics/Rect;)V
    .locals 0

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-direct {p0, p2, p3}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->c(ILandroid/graphics/Rect;)V

    .line 6
    return-void

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    invoke-super {p0, p1, p2, p3}, Landroid/widget/GridView;->onFocusChanged(ZILandroid/graphics/Rect;)V

    .line 11
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 6
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getSelectedItemPosition()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    invoke-super {p0, p1, p2}, Landroid/widget/GridView;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 11
    move-result p1

    .line 12
    return p1

    .line 13
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x1

    .line 19
    if-ne v2, v4, :cond_1

    .line 21
    move v2, v4

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    move v2, v3

    .line 24
    :goto_0
    const/16 v5, 0x15

    .line 26
    if-eq p1, v5, :cond_6

    .line 28
    const/16 v5, 0x16

    .line 30
    if-eq p1, v5, :cond_5

    .line 32
    const/16 v2, 0x3d

    .line 34
    if-eq p1, v2, :cond_4

    .line 36
    invoke-super {p0, p1, p2}, Landroid/widget/GridView;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 39
    move-result p2

    .line 40
    if-nez p2, :cond_2

    .line 42
    return v3

    .line 43
    :cond_2
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 46
    move-result-object p2

    .line 47
    check-cast p2, Lcom/google/android/material/datepicker/s;

    .line 49
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getSelectedItemPosition()I

    .line 52
    move-result v0

    .line 53
    if-eq v0, v1, :cond_3

    .line 55
    invoke-virtual {p2, v0}, Lcom/google/android/material/datepicker/s;->l(I)Z

    .line 58
    move-result p2

    .line 59
    if-nez p2, :cond_3

    .line 61
    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->h(II)Z

    .line 64
    move-result p1

    .line 65
    return p1

    .line 66
    :cond_3
    return v4

    .line 67
    :cond_4
    invoke-direct {p0, v0, p2}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->g(ILandroid/view/KeyEvent;)Z

    .line 70
    move-result p1

    .line 71
    return p1

    .line 72
    :cond_5
    xor-int/lit8 p1, v2, 0x1

    .line 74
    invoke-direct {p0, v0, p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->f(IZ)Z

    .line 77
    move-result p1

    .line 78
    return p1

    .line 79
    :cond_6
    invoke-direct {p0, v0, v2}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->f(IZ)Z

    .line 82
    move-result p1

    .line 83
    return p1
.end method

.method public onMeasure(II)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const p2, 0xffffff

    .line 8
    const/high16 v0, -0x80000000

    .line 10
    invoke-static {p2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 13
    move-result p2

    .line 14
    invoke-super {p0, p1, p2}, Landroid/widget/GridView;->onMeasure(II)V

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 24
    move-result p2

    .line 25
    iput p2, p1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 27
    return-void

    .line 28
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/widget/GridView;->onMeasure(II)V

    .line 31
    return-void
.end method

.method public bridge synthetic setAdapter(Landroid/widget/Adapter;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroid/widget/ListAdapter;

    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->setAdapter(Landroid/widget/ListAdapter;)V

    return-void
.end method

.method public final setAdapter(Landroid/widget/ListAdapter;)V
    .locals 2

    .prologue
    .line 2
    instance-of v0, p1, Lcom/google/android/material/datepicker/s;

    if-eqz v0, :cond_0

    .line 3
    invoke-super {p0, p1}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-class v0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;

    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    const-class v1, Lcom/google/android/material/datepicker/s;

    .line 6
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v1

    filled-new-array {v0, v1}, [Ljava/lang/Object;

    move-result-object v0

    .line 7
    const-string v1, "%1$s must have its Adapter set to a %2$s"

    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setSelection(I)V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/google/android/material/datepicker/s;

    .line 7
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/s;->b()I

    .line 10
    move-result v0

    .line 11
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 14
    move-result p1

    .line 15
    invoke-super {p0, p1}, Landroid/widget/GridView;->setSelection(I)V

    .line 18
    return-void
.end method
