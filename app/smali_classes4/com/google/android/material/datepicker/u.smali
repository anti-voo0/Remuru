.class Lcom/google/android/material/datepicker/u;
.super Landroidx/recyclerview/widget/RecyclerView$h;
.source "MonthsPagerAdapter.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/datepicker/u$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$h<",
        "Lcom/google/android/material/datepicker/u$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final i:I


# instance fields
.field private final a:Lcom/google/android/material/datepicker/CalendarConstraints;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final b:Lcom/google/android/material/datepicker/DateSelector;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/material/datepicker/DateSelector<",
            "*>;"
        }
    .end annotation
.end field

.field private final c:Lcom/google/android/material/datepicker/DayViewDecorator;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final d:Lcom/google/android/material/datepicker/j$n;

.field private final e:Lcom/google/android/material/datepicker/j$o;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final f:I

.field private g:Lcom/google/android/material/datepicker/Month;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private h:I


# direct methods
.method constructor <init>(Landroid/content/Context;Lcom/google/android/material/datepicker/DateSelector;Lcom/google/android/material/datepicker/CalendarConstraints;Lcom/google/android/material/datepicker/DayViewDecorator;Lcom/google/android/material/datepicker/j$n;Lcom/google/android/material/datepicker/j$o;)V
    .locals 4
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/datepicker/CalendarConstraints;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Lcom/google/android/material/datepicker/DayViewDecorator;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Lcom/google/android/material/datepicker/j$o;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/google/android/material/datepicker/DateSelector<",
            "*>;",
            "Lcom/google/android/material/datepicker/CalendarConstraints;",
            "Lcom/google/android/material/datepicker/DayViewDecorator;",
            "Lcom/google/android/material/datepicker/j$n;",
            "Lcom/google/android/material/datepicker/j$o;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$h;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/android/material/datepicker/u;->h:I

    .line 7
    invoke-virtual {p3}, Lcom/google/android/material/datepicker/CalendarConstraints;->n()Lcom/google/android/material/datepicker/Month;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p3}, Lcom/google/android/material/datepicker/CalendarConstraints;->h()Lcom/google/android/material/datepicker/Month;

    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p3}, Lcom/google/android/material/datepicker/CalendarConstraints;->l()Lcom/google/android/material/datepicker/Month;

    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {v1, v3}, Lcom/google/android/material/datepicker/Month;->a(Lcom/google/android/material/datepicker/Month;)I

    .line 22
    move-result v1

    .line 23
    if-gtz v1, :cond_2

    .line 25
    invoke-virtual {v3, v2}, Lcom/google/android/material/datepicker/Month;->a(Lcom/google/android/material/datepicker/Month;)I

    .line 28
    move-result v1

    .line 29
    if-gtz v1, :cond_1

    .line 31
    sget v1, Lcom/google/android/material/datepicker/s;->g:I

    .line 33
    invoke-static {p1}, Lcom/google/android/material/datepicker/j;->z(Landroid/content/Context;)I

    .line 36
    move-result v2

    .line 37
    mul-int/2addr v1, v2

    .line 38
    const v2, 0x101020d

    .line 41
    invoke-static {p1, v2}, Lcom/google/android/material/datepicker/o;->G(Landroid/content/Context;I)Z

    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_0

    .line 47
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 50
    move-result-object p1

    .line 51
    sget v0, Lk5/a$f;->lf:I

    .line 53
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 56
    move-result v0

    .line 57
    :cond_0
    add-int/2addr v1, v0

    .line 58
    iput v1, p0, Lcom/google/android/material/datepicker/u;->f:I

    .line 60
    iput-object p3, p0, Lcom/google/android/material/datepicker/u;->a:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 62
    iput-object p2, p0, Lcom/google/android/material/datepicker/u;->b:Lcom/google/android/material/datepicker/DateSelector;

    .line 64
    iput-object p4, p0, Lcom/google/android/material/datepicker/u;->c:Lcom/google/android/material/datepicker/DayViewDecorator;

    .line 66
    iput-object p5, p0, Lcom/google/android/material/datepicker/u;->d:Lcom/google/android/material/datepicker/j$n;

    .line 68
    iput-object p6, p0, Lcom/google/android/material/datepicker/u;->e:Lcom/google/android/material/datepicker/j$o;

    .line 70
    iput-object v3, p0, Lcom/google/android/material/datepicker/u;->g:Lcom/google/android/material/datepicker/Month;

    .line 72
    const/4 p1, 0x1

    .line 73
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$h;->setHasStableIds(Z)V

    .line 76
    return-void

    .line 77
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 79
    const-string p2, "currentPage cannot be after lastPage"

    .line 81
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 84
    throw p1

    .line 85
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 87
    const-string p2, "firstPage cannot be after currentPage"

    .line 89
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 92
    throw p1
.end method

.method public static synthetic a(Lcom/google/android/material/datepicker/u;Lcom/google/android/material/datepicker/MaterialCalendarGridView;I)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p1}, Landroid/view/View;->hasFocus()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    if-eqz p2, :cond_0

    .line 12
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->d()Lcom/google/android/material/datepicker/s;

    .line 15
    move-result-object v0

    .line 16
    invoke-direct {p0, v0, p2}, Lcom/google/android/material/datepicker/u;->c(Lcom/google/android/material/datepicker/s;I)I

    .line 19
    move-result p0

    .line 20
    invoke-virtual {p1, p0}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->setSelection(I)V

    .line 23
    :cond_0
    return-void
.end method

.method static synthetic b(Lcom/google/android/material/datepicker/u;)Lcom/google/android/material/datepicker/j$n;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/datepicker/u;->d:Lcom/google/android/material/datepicker/j$n;

    .line 3
    return-object p0
.end method

.method private c(Lcom/google/android/material/datepicker/s;I)I
    .locals 2
    .param p1    # Lcom/google/android/material/datepicker/s;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, -0x1

    .line 3
    if-ne p2, v0, :cond_1

    .line 5
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/s;->c()I

    .line 8
    move-result p2

    .line 9
    if-ne p2, v1, :cond_0

    .line 11
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/s;->s()I

    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    return p2

    .line 17
    :cond_1
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/s;->b()I

    .line 20
    move-result p2

    .line 21
    if-ne p2, v1, :cond_2

    .line 23
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/s;->g()I

    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :cond_2
    return p2
.end method

.method private i(Lcom/google/android/material/datepicker/MaterialCalendarGridView;)V
    .locals 2
    .param p1    # Lcom/google/android/material/datepicker/MaterialCalendarGridView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/datepicker/u;->h:I

    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, p0, Lcom/google/android/material/datepicker/u;->h:I

    .line 6
    new-instance v1, Lcom/google/android/material/datepicker/t;

    .line 8
    invoke-direct {v1, p0, p1, v0}, Lcom/google/android/material/datepicker/t;-><init>(Lcom/google/android/material/datepicker/u;Lcom/google/android/material/datepicker/MaterialCalendarGridView;I)V

    .line 11
    invoke-virtual {p1, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 14
    return-void
.end method


# virtual methods
.method d(I)Lcom/google/android/material/datepicker/Month;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/u;->a:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/CalendarConstraints;->n()Lcom/google/android/material/datepicker/Month;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/google/android/material/datepicker/Month;->j(I)Lcom/google/android/material/datepicker/Month;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method e(I)Ljava/lang/CharSequence;
    .locals 0
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/u;->d(I)Lcom/google/android/material/datepicker/Month;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/Month;->h()Ljava/lang/String;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method f(Lcom/google/android/material/datepicker/Month;)I
    .locals 1
    .param p1    # Lcom/google/android/material/datepicker/Month;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/u;->a:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/CalendarConstraints;->n()Lcom/google/android/material/datepicker/Month;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/google/android/material/datepicker/Month;->k(Lcom/google/android/material/datepicker/Month;)I

    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public g(Lcom/google/android/material/datepicker/u$b;I)V
    .locals 5
    .param p1    # Lcom/google/android/material/datepicker/u$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/u;->a:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/CalendarConstraints;->n()Lcom/google/android/material/datepicker/Month;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p2}, Lcom/google/android/material/datepicker/Month;->j(I)Lcom/google/android/material/datepicker/Month;

    .line 10
    move-result-object p2

    .line 11
    iget-object v0, p1, Lcom/google/android/material/datepicker/u$b;->a:Landroid/widget/TextView;

    .line 13
    invoke-virtual {p2}, Lcom/google/android/material/datepicker/Month;->h()Ljava/lang/String;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 20
    iget-object v0, p1, Lcom/google/android/material/datepicker/u$b;->b:Lcom/google/android/material/datepicker/MaterialCalendarGridView;

    .line 22
    sget v1, Lk5/a$h;->V0:I

    .line 24
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/google/android/material/datepicker/MaterialCalendarGridView;

    .line 30
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->d()Lcom/google/android/material/datepicker/s;

    .line 33
    move-result-object v1

    .line 34
    if-eqz v1, :cond_0

    .line 36
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->d()Lcom/google/android/material/datepicker/s;

    .line 39
    move-result-object v1

    .line 40
    iget-object v1, v1, Lcom/google/android/material/datepicker/s;->a:Lcom/google/android/material/datepicker/Month;

    .line 42
    invoke-virtual {p2, v1}, Lcom/google/android/material/datepicker/Month;->equals(Ljava/lang/Object;)Z

    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_0

    .line 48
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 51
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->d()Lcom/google/android/material/datepicker/s;

    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v1, v0}, Lcom/google/android/material/datepicker/s;->w(Lcom/google/android/material/datepicker/MaterialCalendarGridView;)V

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    new-instance v1, Lcom/google/android/material/datepicker/s;

    .line 61
    iget-object v2, p0, Lcom/google/android/material/datepicker/u;->b:Lcom/google/android/material/datepicker/DateSelector;

    .line 63
    iget-object v3, p0, Lcom/google/android/material/datepicker/u;->a:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 65
    iget-object v4, p0, Lcom/google/android/material/datepicker/u;->c:Lcom/google/android/material/datepicker/DayViewDecorator;

    .line 67
    invoke-direct {v1, p2, v2, v3, v4}, Lcom/google/android/material/datepicker/s;-><init>(Lcom/google/android/material/datepicker/Month;Lcom/google/android/material/datepicker/DateSelector;Lcom/google/android/material/datepicker/CalendarConstraints;Lcom/google/android/material/datepicker/DayViewDecorator;)V

    .line 70
    iget v2, p2, Lcom/google/android/material/datepicker/Month;->d:I

    .line 72
    invoke-virtual {v0, v2}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 75
    invoke-virtual {v0, v1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 78
    :goto_0
    new-instance v1, Lcom/google/android/material/datepicker/u$a;

    .line 80
    invoke-direct {v1, p0, v0}, Lcom/google/android/material/datepicker/u$a;-><init>(Lcom/google/android/material/datepicker/u;Lcom/google/android/material/datepicker/MaterialCalendarGridView;)V

    .line 83
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 86
    iget-object v1, p0, Lcom/google/android/material/datepicker/u;->e:Lcom/google/android/material/datepicker/j$o;

    .line 88
    invoke-virtual {v0, v1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->j(Lcom/google/android/material/datepicker/j$o;)V

    .line 91
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 93
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 96
    move-result-object p1

    .line 97
    const v1, 0x101020d

    .line 100
    invoke-static {p1, v1}, Lcom/google/android/material/datepicker/o;->G(Landroid/content/Context;I)Z

    .line 103
    move-result p1

    .line 104
    if-nez p1, :cond_2

    .line 106
    iget-object v1, p0, Lcom/google/android/material/datepicker/u;->g:Lcom/google/android/material/datepicker/Month;

    .line 108
    invoke-virtual {p2, v1}, Lcom/google/android/material/datepicker/Month;->equals(Ljava/lang/Object;)Z

    .line 111
    move-result v1

    .line 112
    if-eqz v1, :cond_1

    .line 114
    goto :goto_1

    .line 115
    :cond_1
    const/4 v1, 0x0

    .line 116
    invoke-virtual {v0, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 119
    const/high16 v1, 0x60000

    .line 121
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    .line 124
    goto :goto_2

    .line 125
    :cond_2
    :goto_1
    const/4 v1, 0x1

    .line 126
    invoke-virtual {v0, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 129
    const/high16 v1, 0x20000

    .line 131
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    .line 134
    :goto_2
    if-nez p1, :cond_3

    .line 136
    iget-object p1, p0, Lcom/google/android/material/datepicker/u;->g:Lcom/google/android/material/datepicker/Month;

    .line 138
    invoke-virtual {p2, p1}, Lcom/google/android/material/datepicker/Month;->equals(Ljava/lang/Object;)Z

    .line 141
    move-result p1

    .line 142
    if-eqz p1, :cond_3

    .line 144
    invoke-direct {p0, v0}, Lcom/google/android/material/datepicker/u;->i(Lcom/google/android/material/datepicker/MaterialCalendarGridView;)V

    .line 147
    :cond_3
    return-void
.end method

.method public getItemCount()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/u;->a:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/CalendarConstraints;->k()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItemId(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/u;->a:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/CalendarConstraints;->n()Lcom/google/android/material/datepicker/Month;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/google/android/material/datepicker/Month;->j(I)Lcom/google/android/material/datepicker/Month;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/Month;->i()J

    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method

.method public h(Landroid/view/ViewGroup;I)Lcom/google/android/material/datepicker/u$b;
    .locals 2
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    move-result-object p2

    .line 5
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 8
    move-result-object p2

    .line 9
    sget v0, Lk5/a$k;->a0:I

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 15
    move-result-object p2

    .line 16
    check-cast p2, Landroid/widget/LinearLayout;

    .line 18
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 21
    move-result-object p1

    .line 22
    const v0, 0x101020d

    .line 25
    invoke-static {p1, v0}, Lcom/google/android/material/datepicker/o;->G(Landroid/content/Context;I)Z

    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_0

    .line 31
    new-instance p1, Landroidx/recyclerview/widget/RecyclerView$LayoutParams;

    .line 33
    const/4 v0, -0x1

    .line 34
    iget v1, p0, Lcom/google/android/material/datepicker/u;->f:I

    .line 36
    invoke-direct {p1, v0, v1}, Landroidx/recyclerview/widget/RecyclerView$LayoutParams;-><init>(II)V

    .line 39
    invoke-virtual {p2, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 42
    new-instance p1, Lcom/google/android/material/datepicker/u$b;

    .line 44
    const/4 v0, 0x1

    .line 45
    invoke-direct {p1, p2, v0}, Lcom/google/android/material/datepicker/u$b;-><init>(Landroid/widget/LinearLayout;Z)V

    .line 48
    return-object p1

    .line 49
    :cond_0
    new-instance p1, Lcom/google/android/material/datepicker/u$b;

    .line 51
    invoke-direct {p1, p2, v1}, Lcom/google/android/material/datepicker/u$b;-><init>(Landroid/widget/LinearLayout;Z)V

    .line 54
    return-object p1
.end method

.method j(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/datepicker/u;->h:I

    .line 3
    return-void
.end method

.method k(Lcom/google/android/material/datepicker/Month;)V
    .locals 1
    .param p1    # Lcom/google/android/material/datepicker/Month;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object v0, p0, Lcom/google/android/material/datepicker/u;->g:Lcom/google/android/material/datepicker/Month;

    .line 5
    invoke-virtual {p1, v0}, Lcom/google/android/material/datepicker/Month;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    iget-object v0, p0, Lcom/google/android/material/datepicker/u;->g:Lcom/google/android/material/datepicker/Month;

    .line 13
    invoke-virtual {p0, v0}, Lcom/google/android/material/datepicker/u;->f(Lcom/google/android/material/datepicker/Month;)I

    .line 16
    move-result v0

    .line 17
    iput-object p1, p0, Lcom/google/android/material/datepicker/u;->g:Lcom/google/android/material/datepicker/Month;

    .line 19
    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/u;->f(Lcom/google/android/material/datepicker/Month;)I

    .line 22
    move-result p1

    .line 23
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$h;->notifyItemChanged(I)V

    .line 26
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$h;->notifyItemChanged(I)V

    .line 29
    :cond_0
    return-void
.end method

.method public bridge synthetic onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$e0;I)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$e0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/google/android/material/datepicker/u$b;

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/datepicker/u;->g(Lcom/google/android/material/datepicker/u$b;I)V

    .line 6
    return-void
.end method

.method public bridge synthetic onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$e0;
    .locals 0
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/datepicker/u;->h(Landroid/view/ViewGroup;I)Lcom/google/android/material/datepicker/u$b;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
