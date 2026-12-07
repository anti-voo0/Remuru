.class Lcom/google/android/material/datepicker/a0;
.super Landroidx/recyclerview/widget/RecyclerView$h;
.source "YearGridAdapter.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/datepicker/a0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$h<",
        "Lcom/google/android/material/datepicker/a0$b;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Lcom/google/android/material/datepicker/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/material/datepicker/j<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/google/android/material/datepicker/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/material/datepicker/j<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$h;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/datepicker/a0;->a:Lcom/google/android/material/datepicker/j;

    .line 6
    return-void
.end method

.method static synthetic a(Lcom/google/android/material/datepicker/a0;)Lcom/google/android/material/datepicker/j;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/datepicker/a0;->a:Lcom/google/android/material/datepicker/j;

    .line 3
    return-object p0
.end method

.method private b(I)Landroid/view/View$OnClickListener;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/datepicker/a0$a;

    .line 3
    invoke-direct {v0, p0, p1}, Lcom/google/android/material/datepicker/a0$a;-><init>(Lcom/google/android/material/datepicker/a0;I)V

    .line 6
    return-object v0
.end method

.method private c(Landroid/widget/TextView;Lcom/google/android/material/datepicker/a;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getForeground()Landroid/graphics/drawable/Drawable;

    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Lcom/google/android/material/focus/FocusRingDrawable;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1}, Landroid/view/View;->getForeground()Landroid/graphics/drawable/Drawable;

    .line 17
    move-result-object v1

    .line 18
    invoke-static {v0, v1}, Lcom/google/android/material/focus/FocusRingDrawable;->i0(Landroid/content/Context;Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 21
    move-result-object v0

    .line 22
    instance-of v1, v0, Lcom/google/android/material/focus/FocusRingDrawable;

    .line 24
    if-eqz v1, :cond_1

    .line 26
    check-cast v0, Lcom/google/android/material/focus/FocusRingDrawable;

    .line 28
    invoke-virtual {p2}, Lcom/google/android/material/datepicker/a;->c()Lcom/google/android/material/shape/r;

    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Lcom/google/android/material/focus/FocusRingDrawable;->X(Lcom/google/android/material/shape/q;)V

    .line 35
    invoke-virtual {p2}, Lcom/google/android/material/datepicker/a;->f()I

    .line 38
    move-result p2

    .line 39
    int-to-float p2, p2

    .line 40
    invoke-virtual {v0, p2}, Lcom/google/android/material/focus/FocusRingDrawable;->S(F)V

    .line 43
    invoke-virtual {p1, v0}, Landroid/view/View;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 46
    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method d(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/a0;->a:Lcom/google/android/material/datepicker/j;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/j;->w()Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/CalendarConstraints;->n()Lcom/google/android/material/datepicker/Month;

    .line 10
    move-result-object v0

    .line 11
    iget v0, v0, Lcom/google/android/material/datepicker/Month;->c:I

    .line 13
    sub-int/2addr p1, v0

    .line 14
    return p1
.end method

.method e(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/a0;->a:Lcom/google/android/material/datepicker/j;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/j;->w()Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/CalendarConstraints;->n()Lcom/google/android/material/datepicker/Month;

    .line 10
    move-result-object v0

    .line 11
    iget v0, v0, Lcom/google/android/material/datepicker/Month;->c:I

    .line 13
    add-int/2addr v0, p1

    .line 14
    return v0
.end method

.method public f(Lcom/google/android/material/datepicker/a0$b;I)V
    .locals 10
    .param p1    # Lcom/google/android/material/datepicker/a0$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p2}, Lcom/google/android/material/datepicker/a0;->e(I)I

    .line 4
    move-result p2

    .line 5
    iget-object v0, p1, Lcom/google/android/material/datepicker/a0$b;->a:Landroid/widget/TextView;

    .line 7
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 10
    move-result-object v1

    .line 11
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    move-result-object v2

    .line 15
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 18
    move-result-object v2

    .line 19
    const-string v3, "%d"

    .line 21
    invoke-static {v1, v3, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    iget-object v0, p1, Lcom/google/android/material/datepicker/a0$b;->a:Landroid/widget/TextView;

    .line 30
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 33
    move-result-object v1

    .line 34
    invoke-static {v1, p2}, Lcom/google/android/material/datepicker/h;->k(Landroid/content/Context;I)Ljava/lang/String;

    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 41
    iget-object v0, p0, Lcom/google/android/material/datepicker/a0;->a:Lcom/google/android/material/datepicker/j;

    .line 43
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/j;->x()Lcom/google/android/material/datepicker/b;

    .line 46
    move-result-object v0

    .line 47
    invoke-static {}, Lcom/google/android/material/datepicker/z;->v()Ljava/util/Calendar;

    .line 50
    move-result-object v1

    .line 51
    const/4 v2, 0x1

    .line 52
    invoke-virtual {v1, v2}, Ljava/util/Calendar;->get(I)I

    .line 55
    move-result v3

    .line 56
    if-ne v3, p2, :cond_0

    .line 58
    iget-object v3, v0, Lcom/google/android/material/datepicker/b;->f:Lcom/google/android/material/datepicker/a;

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    iget-object v3, v0, Lcom/google/android/material/datepicker/b;->d:Lcom/google/android/material/datepicker/a;

    .line 63
    :goto_0
    iget-object v4, p0, Lcom/google/android/material/datepicker/a0;->a:Lcom/google/android/material/datepicker/j;

    .line 65
    invoke-virtual {v4}, Lcom/google/android/material/datepicker/j;->g()Lcom/google/android/material/datepicker/DateSelector;

    .line 68
    move-result-object v4

    .line 69
    invoke-interface {v4}, Lcom/google/android/material/datepicker/DateSelector;->N1()Ljava/util/Collection;

    .line 72
    move-result-object v4

    .line 73
    check-cast v4, Ljava/util/ArrayList;

    .line 75
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 78
    move-result v5

    .line 79
    const/4 v6, 0x0

    .line 80
    move v7, v6

    .line 81
    :cond_1
    :goto_1
    if-ge v7, v5, :cond_2

    .line 83
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 86
    move-result-object v8

    .line 87
    add-int/lit8 v7, v7, 0x1

    .line 89
    check-cast v8, Ljava/lang/Long;

    .line 91
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 94
    move-result-wide v8

    .line 95
    invoke-virtual {v1, v8, v9}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 98
    invoke-virtual {v1, v2}, Ljava/util/Calendar;->get(I)I

    .line 101
    move-result v8

    .line 102
    if-ne v8, p2, :cond_1

    .line 104
    iget-object v3, v0, Lcom/google/android/material/datepicker/b;->e:Lcom/google/android/material/datepicker/a;

    .line 106
    goto :goto_1

    .line 107
    :cond_2
    iget-object v1, p1, Lcom/google/android/material/datepicker/a0$b;->a:Landroid/widget/TextView;

    .line 109
    const/4 v4, 0x0

    .line 110
    invoke-virtual {v3, v1, v4, v4}, Lcom/google/android/material/datepicker/a;->h(Landroid/widget/TextView;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;)V

    .line 113
    iget-object v1, p1, Lcom/google/android/material/datepicker/a0$b;->a:Landroid/widget/TextView;

    .line 115
    invoke-direct {p0, v1, v3}, Lcom/google/android/material/datepicker/a0;->c(Landroid/widget/TextView;Lcom/google/android/material/datepicker/a;)V

    .line 118
    iget-object v1, p1, Lcom/google/android/material/datepicker/a0$b;->a:Landroid/widget/TextView;

    .line 120
    iget-object v0, v0, Lcom/google/android/material/datepicker/b;->e:Lcom/google/android/material/datepicker/a;

    .line 122
    if-ne v3, v0, :cond_3

    .line 124
    goto :goto_2

    .line 125
    :cond_3
    move v2, v6

    .line 126
    :goto_2
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setSelected(Z)V

    .line 129
    iget-object p1, p1, Lcom/google/android/material/datepicker/a0$b;->a:Landroid/widget/TextView;

    .line 131
    new-instance v0, Lcom/google/android/material/datepicker/a0$a;

    .line 133
    invoke-direct {v0, p0, p2}, Lcom/google/android/material/datepicker/a0$a;-><init>(Lcom/google/android/material/datepicker/a0;I)V

    .line 136
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 139
    return-void
.end method

.method public g(Landroid/view/ViewGroup;I)Lcom/google/android/material/datepicker/a0$b;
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
    sget v0, Lk5/a$k;->e0:I

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Landroid/widget/TextView;

    .line 18
    new-instance p2, Lcom/google/android/material/datepicker/a0$b;

    .line 20
    invoke-direct {p2, p1}, Lcom/google/android/material/datepicker/a0$b;-><init>(Landroid/widget/TextView;)V

    .line 23
    return-object p2
.end method

.method public getItemCount()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/a0;->a:Lcom/google/android/material/datepicker/j;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/j;->w()Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/CalendarConstraints;->p()I

    .line 10
    move-result v0

    .line 11
    return v0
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
    check-cast p1, Lcom/google/android/material/datepicker/a0$b;

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/datepicker/a0;->f(Lcom/google/android/material/datepicker/a0$b;I)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/datepicker/a0;->g(Landroid/view/ViewGroup;I)Lcom/google/android/material/datepicker/a0$b;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
