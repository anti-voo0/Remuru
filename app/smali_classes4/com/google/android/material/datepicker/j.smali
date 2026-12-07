.class public final Lcom/google/android/material/datepicker/j;
.super Lcom/google/android/material/datepicker/w;
.source "MaterialCalendar.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/datepicker/j$n;,
        Lcom/google/android/material/datepicker/j$o;,
        Lcom/google/android/material/datepicker/j$m;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/google/android/material/datepicker/w<",
        "TS;>;"
    }
.end annotation


# static fields
.field static final A:Ljava/lang/Object;
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field static final B:Ljava/lang/Object;
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field private static final s:Ljava/lang/String;

.field private static final t:Ljava/lang/String;

.field private static final u:Ljava/lang/String;

.field private static final v:Ljava/lang/String;

.field private static final w:Ljava/lang/String;

.field private static final x:I = 0x3

.field static final y:Ljava/lang/Object;
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field static final z:Ljava/lang/Object;
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field


# instance fields
.field private b:I
    .annotation build Landroidx/annotation/h1;
    .end annotation
.end field

.field private c:Lcom/google/android/material/datepicker/DateSelector;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/material/datepicker/DateSelector<",
            "TS;>;"
        }
    .end annotation
.end field

.field private d:Lcom/google/android/material/datepicker/CalendarConstraints;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e:Lcom/google/android/material/datepicker/DayViewDecorator;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private f:Lcom/google/android/material/datepicker/Month;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private g:Lcom/google/android/material/datepicker/j$m;

.field private h:Lcom/google/android/material/datepicker/b;

.field private i:Landroidx/recyclerview/widget/RecyclerView;

.field private j:Landroidx/recyclerview/widget/RecyclerView;

.field private k:Landroid/view/View;

.field private l:Landroid/view/View;

.field private m:Landroid/view/View;

.field private n:Landroid/view/View;

.field private o:Lcom/google/android/material/button/MaterialButton;

.field private p:Landroid/view/accessibility/AccessibilityManager;

.field private q:Landroidx/recyclerview/widget/a0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private r:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "THEME_RES_ID_KEY"

    sput-object v0, Lcom/google/android/material/datepicker/j;->s:Ljava/lang/String;

    const-string v0, "GRID_SELECTOR_KEY"

    sput-object v0, Lcom/google/android/material/datepicker/j;->t:Ljava/lang/String;

    const-string v0, "CALENDAR_CONSTRAINTS_KEY"

    sput-object v0, Lcom/google/android/material/datepicker/j;->u:Ljava/lang/String;

    const-string v0, "DAY_VIEW_DECORATOR_KEY"

    sput-object v0, Lcom/google/android/material/datepicker/j;->v:Ljava/lang/String;

    const-string v0, "CURRENT_MONTH_KEY"

    sput-object v0, Lcom/google/android/material/datepicker/j;->w:Ljava/lang/String;

    .line 1
    const-string v0, "MONTHS_VIEW_GROUP_TAG"

    .line 3
    sput-object v0, Lcom/google/android/material/datepicker/j;->y:Ljava/lang/Object;

    .line 5
    const-string v0, "NAVIGATION_PREV_TAG"

    .line 7
    sput-object v0, Lcom/google/android/material/datepicker/j;->z:Ljava/lang/Object;

    .line 9
    const-string v0, "NAVIGATION_NEXT_TAG"

    .line 11
    sput-object v0, Lcom/google/android/material/datepicker/j;->A:Ljava/lang/Object;

    .line 13
    const-string v0, "SELECTOR_TOGGLE_TAG"

    .line 15
    sput-object v0, Lcom/google/android/material/datepicker/j;->B:Ljava/lang/Object;

    .line 17
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/datepicker/w;-><init>()V

    .line 4
    return-void
.end method

.method private static A(Landroid/content/Context;)I
    .locals 5
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    move-result-object p0

    .line 5
    sget v0, Lk5/a$f;->Gf:I

    .line 7
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 10
    move-result v0

    .line 11
    sget v1, Lk5/a$f;->Hf:I

    .line 13
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 16
    move-result v1

    .line 17
    add-int/2addr v1, v0

    .line 18
    sget v0, Lk5/a$f;->Ff:I

    .line 20
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v1

    .line 25
    sget v1, Lk5/a$f;->qf:I

    .line 27
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 30
    move-result v1

    .line 31
    sget v2, Lcom/google/android/material/datepicker/s;->g:I

    .line 33
    sget v3, Lk5/a$f;->lf:I

    .line 35
    invoke-virtual {p0, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 38
    move-result v3

    .line 39
    mul-int/2addr v3, v2

    .line 40
    add-int/lit8 v2, v2, -0x1

    .line 42
    sget v4, Lk5/a$f;->Ef:I

    .line 44
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 47
    move-result v4

    .line 48
    mul-int/2addr v4, v2

    .line 49
    add-int/2addr v4, v3

    .line 50
    sget v2, Lk5/a$f;->if:I

    .line 52
    invoke-virtual {p0, v2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 55
    move-result p0

    .line 56
    add-int/2addr v0, v1

    .line 57
    add-int/2addr v0, v4

    .line 58
    add-int/2addr v0, p0

    .line 59
    return v0
.end method

.method private C(Z)Z
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/datepicker/j;->r:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_2

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->T0()I

    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-eqz v0, :cond_1

    .line 15
    return v1

    .line 16
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 18
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->t0()Landroidx/recyclerview/widget/RecyclerView$h;

    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/google/android/material/datepicker/u;

    .line 24
    if-eqz v0, :cond_5

    .line 26
    iget-object v2, p0, Lcom/google/android/material/datepicker/j;->f:Lcom/google/android/material/datepicker/Month;

    .line 28
    if-nez v2, :cond_2

    .line 30
    goto :goto_2

    .line 31
    :cond_2
    invoke-virtual {v0, v2}, Lcom/google/android/material/datepicker/u;->f(Lcom/google/android/material/datepicker/Month;)I

    .line 34
    move-result v2

    .line 35
    if-eqz p1, :cond_3

    .line 37
    move v3, v1

    .line 38
    goto :goto_0

    .line 39
    :cond_3
    const/4 v3, -0x1

    .line 40
    :goto_0
    add-int/2addr v2, v3

    .line 41
    if-ltz v2, :cond_5

    .line 43
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/u;->getItemCount()I

    .line 46
    move-result v3

    .line 47
    if-ge v2, v3, :cond_5

    .line 49
    if-eqz p1, :cond_4

    .line 51
    const/4 p1, 0x2

    .line 52
    goto :goto_1

    .line 53
    :cond_4
    move p1, v1

    .line 54
    :goto_1
    invoke-virtual {v0, p1}, Lcom/google/android/material/datepicker/u;->j(I)V

    .line 57
    invoke-virtual {v0, v2}, Lcom/google/android/material/datepicker/u;->d(I)Lcom/google/android/material/datepicker/Month;

    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/j;->H(Lcom/google/android/material/datepicker/Month;)V

    .line 64
    return v1

    .line 65
    :cond_5
    :goto_2
    const/4 p1, 0x0

    .line 66
    return p1
.end method

.method public static D(Lcom/google/android/material/datepicker/DateSelector;ILcom/google/android/material/datepicker/CalendarConstraints;)Lcom/google/android/material/datepicker/j;
    .locals 1
    .param p0    # Lcom/google/android/material/datepicker/DateSelector;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/datepicker/CalendarConstraints;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/android/material/datepicker/DateSelector<",
            "TT;>;I",
            "Lcom/google/android/material/datepicker/CalendarConstraints;",
            ")",
            "Lcom/google/android/material/datepicker/j<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, p2, v0}, Lcom/google/android/material/datepicker/j;->E(Lcom/google/android/material/datepicker/DateSelector;ILcom/google/android/material/datepicker/CalendarConstraints;Lcom/google/android/material/datepicker/DayViewDecorator;)Lcom/google/android/material/datepicker/j;

    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static E(Lcom/google/android/material/datepicker/DateSelector;ILcom/google/android/material/datepicker/CalendarConstraints;Lcom/google/android/material/datepicker/DayViewDecorator;)Lcom/google/android/material/datepicker/j;
    .locals 3
    .param p0    # Lcom/google/android/material/datepicker/DateSelector;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/datepicker/CalendarConstraints;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/datepicker/DayViewDecorator;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/android/material/datepicker/DateSelector<",
            "TT;>;I",
            "Lcom/google/android/material/datepicker/CalendarConstraints;",
            "Lcom/google/android/material/datepicker/DayViewDecorator;",
            ")",
            "Lcom/google/android/material/datepicker/j<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/datepicker/j;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/datepicker/j;-><init>()V

    .line 6
    new-instance v1, Landroid/os/Bundle;

    .line 8
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 11
    const-string v2, "THEME_RES_ID_KEY"

    .line 13
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 16
    const-string p1, "GRID_SELECTOR_KEY"

    .line 18
    invoke-virtual {v1, p1, p0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 21
    const-string p0, "CALENDAR_CONSTRAINTS_KEY"

    .line 23
    invoke-virtual {v1, p0, p2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 26
    const-string p0, "DAY_VIEW_DECORATOR_KEY"

    .line 28
    invoke-virtual {v1, p0, p3}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 31
    const-string p0, "CURRENT_MONTH_KEY"

    .line 33
    invoke-virtual {p2}, Lcom/google/android/material/datepicker/CalendarConstraints;->l()Lcom/google/android/material/datepicker/Month;

    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {v1, p0, p1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 40
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    .line 43
    return-object v0
.end method

.method private F(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    new-instance v1, Lcom/google/android/material/datepicker/j$c;

    .line 5
    invoke-direct {v1, p0, p1}, Lcom/google/android/material/datepicker/j$c;-><init>(Lcom/google/android/material/datepicker/j;I)V

    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 11
    return-void
.end method

.method private J()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    new-instance v1, Lcom/google/android/material/datepicker/j$h;

    .line 5
    invoke-direct {v1, p0}, Lcom/google/android/material/datepicker/j$h;-><init>(Lcom/google/android/material/datepicker/j;)V

    .line 8
    invoke-static {v0, v1}, Landroidx/core/view/y1;->I1(Landroid/view/View;Landroidx/core/view/a;)V

    .line 11
    return-void
.end method

.method private L(Landroid/view/View;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->g:Lcom/google/android/material/datepicker/j$m;

    .line 6
    sget-object v1, Lcom/google/android/material/datepicker/j$m;->YEAR:Lcom/google/android/material/datepicker/j$m;

    .line 8
    if-ne v0, v1, :cond_1

    .line 10
    sget v0, Lk5/a$m;->g1:I

    .line 12
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    invoke-static {p1, v0}, Landroidx/core/view/y1;->L1(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 19
    return-void

    .line 20
    :cond_1
    sget-object v1, Lcom/google/android/material/datepicker/j$m;->DAY:Lcom/google/android/material/datepicker/j$m;

    .line 22
    if-ne v0, v1, :cond_2

    .line 24
    sget v0, Lk5/a$m;->f1:I

    .line 26
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 29
    move-result-object v0

    .line 30
    invoke-static {p1, v0}, Landroidx/core/view/y1;->L1(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 33
    :cond_2
    :goto_0
    return-void
.end method

.method private M()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->t0()Landroidx/recyclerview/widget/RecyclerView$h;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/material/datepicker/u;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-boolean v1, p0, Lcom/google/android/material/datepicker/j;->r:Z

    .line 13
    if-nez v1, :cond_0

    .line 15
    iget-object v1, p0, Lcom/google/android/material/datepicker/j;->f:Lcom/google/android/material/datepicker/Month;

    .line 17
    invoke-virtual {v0, v1}, Lcom/google/android/material/datepicker/u;->k(Lcom/google/android/material/datepicker/Month;)V

    .line 20
    :cond_0
    return-void
.end method

.method private N(I)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->l:Landroid/view/View;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_1

    .line 7
    add-int/lit8 v3, p1, 0x1

    .line 9
    iget-object v4, p0, Lcom/google/android/material/datepicker/j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    invoke-virtual {v4}, Landroidx/recyclerview/widget/RecyclerView;->t0()Landroidx/recyclerview/widget/RecyclerView$h;

    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {v4}, Landroidx/recyclerview/widget/RecyclerView$h;->getItemCount()I

    .line 18
    move-result v4

    .line 19
    if-ge v3, v4, :cond_0

    .line 21
    move v3, v2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v3, v1

    .line 24
    :goto_0
    invoke-virtual {v0, v3}, Landroid/view/View;->setEnabled(Z)V

    .line 27
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->k:Landroid/view/View;

    .line 29
    if-eqz v0, :cond_3

    .line 31
    sub-int/2addr p1, v2

    .line 32
    if-ltz p1, :cond_2

    .line 34
    move v1, v2

    .line 35
    :cond_2
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 38
    :cond_3
    return-void
.end method

.method static synthetic i(Lcom/google/android/material/datepicker/j;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/datepicker/j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    return-object p0
.end method

.method static synthetic j(Lcom/google/android/material/datepicker/j;)Lcom/google/android/material/datepicker/CalendarConstraints;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/datepicker/j;->d:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 3
    return-object p0
.end method

.method static synthetic k(Lcom/google/android/material/datepicker/j;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/datepicker/j;->N(I)V

    .line 4
    return-void
.end method

.method static synthetic l(Lcom/google/android/material/datepicker/j;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/datepicker/j;->M()V

    .line 4
    return-void
.end method

.method static synthetic m(Lcom/google/android/material/datepicker/j;)Lcom/google/android/material/datepicker/DateSelector;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/datepicker/j;->c:Lcom/google/android/material/datepicker/DateSelector;

    .line 3
    return-object p0
.end method

.method static synthetic n(Lcom/google/android/material/datepicker/j;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/datepicker/j;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    return-object p0
.end method

.method static synthetic o(Lcom/google/android/material/datepicker/j;Z)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/datepicker/j;->C(Z)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic p(Lcom/google/android/material/datepicker/j;)Lcom/google/android/material/datepicker/b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/datepicker/j;->h:Lcom/google/android/material/datepicker/b;

    .line 3
    return-object p0
.end method

.method static synthetic q(Lcom/google/android/material/datepicker/j;)Landroid/view/View;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/datepicker/j;->n:Landroid/view/View;

    .line 3
    return-object p0
.end method

.method static synthetic r(Lcom/google/android/material/datepicker/j;)Landroidx/recyclerview/widget/a0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/datepicker/j;->q:Landroidx/recyclerview/widget/a0;

    .line 3
    return-object p0
.end method

.method static synthetic s(Lcom/google/android/material/datepicker/j;Lcom/google/android/material/datepicker/Month;)Lcom/google/android/material/datepicker/Month;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/datepicker/j;->f:Lcom/google/android/material/datepicker/Month;

    .line 3
    return-object p1
.end method

.method static synthetic t(Lcom/google/android/material/datepicker/j;)Lcom/google/android/material/button/MaterialButton;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/datepicker/j;->o:Lcom/google/android/material/button/MaterialButton;

    .line 3
    return-object p0
.end method

.method private u(Landroid/view/View;Lcom/google/android/material/datepicker/u;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/material/datepicker/u;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Lk5/a$h;->X0:I

    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/material/button/MaterialButton;

    .line 9
    iput-object v0, p0, Lcom/google/android/material/datepicker/j;->o:Lcom/google/android/material/button/MaterialButton;

    .line 11
    sget-object v1, Lcom/google/android/material/datepicker/j;->B:Ljava/lang/Object;

    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 16
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->o:Lcom/google/android/material/button/MaterialButton;

    .line 18
    new-instance v1, Lcom/google/android/material/datepicker/j$j;

    .line 20
    invoke-direct {v1, p0}, Lcom/google/android/material/datepicker/j$j;-><init>(Lcom/google/android/material/datepicker/j;)V

    .line 23
    invoke-static {v0, v1}, Landroidx/core/view/y1;->I1(Landroid/view/View;Landroidx/core/view/a;)V

    .line 26
    sget v0, Lk5/a$h;->Z0:I

    .line 28
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lcom/google/android/material/datepicker/j;->k:Landroid/view/View;

    .line 34
    sget-object v1, Lcom/google/android/material/datepicker/j;->z:Ljava/lang/Object;

    .line 36
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 39
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->k:Landroid/view/View;

    .line 41
    sget v1, Lk5/a$m;->h1:I

    .line 43
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 46
    move-result-object v1

    .line 47
    invoke-static {v0, v1}, Landroidx/appcompat/widget/e2;->a(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 50
    sget v0, Lk5/a$h;->Y0:I

    .line 52
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 55
    move-result-object v0

    .line 56
    iput-object v0, p0, Lcom/google/android/material/datepicker/j;->l:Landroid/view/View;

    .line 58
    sget-object v1, Lcom/google/android/material/datepicker/j;->A:Ljava/lang/Object;

    .line 60
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 63
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->l:Landroid/view/View;

    .line 65
    sget v1, Lk5/a$m;->d1:I

    .line 67
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 70
    move-result-object v1

    .line 71
    invoke-static {v0, v1}, Landroidx/appcompat/widget/e2;->a(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 74
    sget v0, Lk5/a$h;->i1:I

    .line 76
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 79
    move-result-object v0

    .line 80
    iput-object v0, p0, Lcom/google/android/material/datepicker/j;->m:Landroid/view/View;

    .line 82
    sget v0, Lk5/a$h;->b1:I

    .line 84
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 87
    move-result-object p1

    .line 88
    iput-object p1, p0, Lcom/google/android/material/datepicker/j;->n:Landroid/view/View;

    .line 90
    sget-object p1, Lcom/google/android/material/datepicker/j$m;->DAY:Lcom/google/android/material/datepicker/j$m;

    .line 92
    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/j;->I(Lcom/google/android/material/datepicker/j$m;)V

    .line 95
    iget-object p1, p0, Lcom/google/android/material/datepicker/j;->o:Lcom/google/android/material/button/MaterialButton;

    .line 97
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->f:Lcom/google/android/material/datepicker/Month;

    .line 99
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/Month;->h()Ljava/lang/String;

    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 106
    iget-object p1, p0, Lcom/google/android/material/datepicker/j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 108
    new-instance v0, Lcom/google/android/material/datepicker/j$k;

    .line 110
    invoke-direct {v0, p0, p2}, Lcom/google/android/material/datepicker/j$k;-><init>(Lcom/google/android/material/datepicker/j;Lcom/google/android/material/datepicker/u;)V

    .line 113
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->u(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 116
    iget-object p1, p0, Lcom/google/android/material/datepicker/j;->o:Lcom/google/android/material/button/MaterialButton;

    .line 118
    new-instance v0, Lcom/google/android/material/datepicker/j$l;

    .line 120
    invoke-direct {v0, p0}, Lcom/google/android/material/datepicker/j$l;-><init>(Lcom/google/android/material/datepicker/j;)V

    .line 123
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 126
    iget-object p1, p0, Lcom/google/android/material/datepicker/j;->l:Landroid/view/View;

    .line 128
    new-instance v0, Lcom/google/android/material/datepicker/j$a;

    .line 130
    invoke-direct {v0, p0, p2}, Lcom/google/android/material/datepicker/j$a;-><init>(Lcom/google/android/material/datepicker/j;Lcom/google/android/material/datepicker/u;)V

    .line 133
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 136
    iget-object p1, p0, Lcom/google/android/material/datepicker/j;->k:Landroid/view/View;

    .line 138
    new-instance v0, Lcom/google/android/material/datepicker/j$b;

    .line 140
    invoke-direct {v0, p0, p2}, Lcom/google/android/material/datepicker/j$b;-><init>(Lcom/google/android/material/datepicker/j;Lcom/google/android/material/datepicker/u;)V

    .line 143
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 146
    iget-object p1, p0, Lcom/google/android/material/datepicker/j;->f:Lcom/google/android/material/datepicker/Month;

    .line 148
    invoke-virtual {p2, p1}, Lcom/google/android/material/datepicker/u;->f(Lcom/google/android/material/datepicker/Month;)I

    .line 151
    move-result p1

    .line 152
    invoke-direct {p0, p1}, Lcom/google/android/material/datepicker/j;->N(I)V

    .line 155
    return-void
.end method

.method private v()Landroidx/recyclerview/widget/RecyclerView$o;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/datepicker/j$i;

    .line 3
    invoke-direct {v0, p0}, Lcom/google/android/material/datepicker/j$i;-><init>(Lcom/google/android/material/datepicker/j;)V

    .line 6
    return-object v0
.end method

.method static z(Landroid/content/Context;)I
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    move-result-object p0

    .line 5
    sget v0, Lk5/a$f;->lf:I

    .line 7
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 10
    move-result p0

    .line 11
    return p0
.end method


# virtual methods
.method B()Landroidx/recyclerview/widget/LinearLayoutManager;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->M0()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 9
    return-object v0
.end method

.method G()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->o:Lcom/google/android/material/button/MaterialButton;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/16 v1, 0x8

    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->sendAccessibilityEvent(I)V

    .line 10
    :cond_0
    return-void
.end method

.method H(Lcom/google/android/material/datepicker/Month;)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->t0()Landroidx/recyclerview/widget/RecyclerView$h;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/material/datepicker/u;

    .line 9
    invoke-virtual {v0, p1}, Lcom/google/android/material/datepicker/u;->f(Lcom/google/android/material/datepicker/Month;)I

    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Lcom/google/android/material/datepicker/j;->p:Landroid/view/accessibility/AccessibilityManager;

    .line 15
    if-eqz v2, :cond_0

    .line 17
    invoke-virtual {v2}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 23
    iput-object p1, p0, Lcom/google/android/material/datepicker/j;->f:Lcom/google/android/material/datepicker/Month;

    .line 25
    iget-object p1, p0, Lcom/google/android/material/datepicker/j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 27
    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/RecyclerView;->d2(I)V

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    iget-object v2, p0, Lcom/google/android/material/datepicker/j;->f:Lcom/google/android/material/datepicker/Month;

    .line 33
    invoke-virtual {v0, v2}, Lcom/google/android/material/datepicker/u;->f(Lcom/google/android/material/datepicker/Month;)I

    .line 36
    move-result v0

    .line 37
    sub-int v0, v1, v0

    .line 39
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 42
    move-result v2

    .line 43
    const/4 v3, 0x3

    .line 44
    const/4 v4, 0x0

    .line 45
    const/4 v5, 0x1

    .line 46
    if-le v2, v3, :cond_1

    .line 48
    move v2, v5

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    move v2, v4

    .line 51
    :goto_0
    if-lez v0, :cond_2

    .line 53
    move v4, v5

    .line 54
    :cond_2
    iput-object p1, p0, Lcom/google/android/material/datepicker/j;->f:Lcom/google/android/material/datepicker/Month;

    .line 56
    if-eqz v2, :cond_3

    .line 58
    if-eqz v4, :cond_3

    .line 60
    iget-object p1, p0, Lcom/google/android/material/datepicker/j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 62
    add-int/lit8 v0, v1, -0x3

    .line 64
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->d2(I)V

    .line 67
    invoke-direct {p0, v1}, Lcom/google/android/material/datepicker/j;->F(I)V

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    if-eqz v2, :cond_4

    .line 73
    iget-object p1, p0, Lcom/google/android/material/datepicker/j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 75
    add-int/lit8 v0, v1, 0x3

    .line 77
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->d2(I)V

    .line 80
    invoke-direct {p0, v1}, Lcom/google/android/material/datepicker/j;->F(I)V

    .line 83
    goto :goto_1

    .line 84
    :cond_4
    invoke-direct {p0, v1}, Lcom/google/android/material/datepicker/j;->F(I)V

    .line 87
    :goto_1
    invoke-direct {p0}, Lcom/google/android/material/datepicker/j;->M()V

    .line 90
    invoke-direct {p0, v1}, Lcom/google/android/material/datepicker/j;->N(I)V

    .line 93
    return-void
.end method

.method I(Lcom/google/android/material/datepicker/j$m;)V
    .locals 4

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/datepicker/j;->g:Lcom/google/android/material/datepicker/j$m;

    .line 3
    sget-object v0, Lcom/google/android/material/datepicker/j$m;->YEAR:Lcom/google/android/material/datepicker/j$m;

    .line 5
    const/16 v1, 0x8

    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne p1, v0, :cond_0

    .line 10
    iget-object p1, p0, Lcom/google/android/material/datepicker/j;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 12
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->M0()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 15
    move-result-object p1

    .line 16
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 18
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->t0()Landroidx/recyclerview/widget/RecyclerView$h;

    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/google/android/material/datepicker/a0;

    .line 24
    iget-object v3, p0, Lcom/google/android/material/datepicker/j;->f:Lcom/google/android/material/datepicker/Month;

    .line 26
    iget v3, v3, Lcom/google/android/material/datepicker/Month;->c:I

    .line 28
    invoke-virtual {v0, v3}, Lcom/google/android/material/datepicker/a0;->d(I)I

    .line 31
    move-result v0

    .line 32
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->V1(I)V

    .line 35
    iget-object p1, p0, Lcom/google/android/material/datepicker/j;->m:Landroid/view/View;

    .line 37
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 40
    iget-object p1, p0, Lcom/google/android/material/datepicker/j;->n:Landroid/view/View;

    .line 42
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 45
    iget-object p1, p0, Lcom/google/android/material/datepicker/j;->k:Landroid/view/View;

    .line 47
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 50
    iget-object p1, p0, Lcom/google/android/material/datepicker/j;->l:Landroid/view/View;

    .line 52
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 55
    return-void

    .line 56
    :cond_0
    sget-object v0, Lcom/google/android/material/datepicker/j$m;->DAY:Lcom/google/android/material/datepicker/j$m;

    .line 58
    if-ne p1, v0, :cond_1

    .line 60
    iget-object p1, p0, Lcom/google/android/material/datepicker/j;->m:Landroid/view/View;

    .line 62
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 65
    iget-object p1, p0, Lcom/google/android/material/datepicker/j;->n:Landroid/view/View;

    .line 67
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 70
    iget-object p1, p0, Lcom/google/android/material/datepicker/j;->k:Landroid/view/View;

    .line 72
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 75
    iget-object p1, p0, Lcom/google/android/material/datepicker/j;->l:Landroid/view/View;

    .line 77
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 80
    iget-object p1, p0, Lcom/google/android/material/datepicker/j;->f:Lcom/google/android/material/datepicker/Month;

    .line 82
    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/j;->H(Lcom/google/android/material/datepicker/Month;)V

    .line 85
    :cond_1
    return-void
.end method

.method K()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->g:Lcom/google/android/material/datepicker/j$m;

    .line 3
    sget-object v1, Lcom/google/android/material/datepicker/j$m;->YEAR:Lcom/google/android/material/datepicker/j$m;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    sget-object v0, Lcom/google/android/material/datepicker/j$m;->DAY:Lcom/google/android/material/datepicker/j$m;

    .line 9
    invoke-virtual {p0, v0}, Lcom/google/android/material/datepicker/j;->I(Lcom/google/android/material/datepicker/j$m;)V

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object v2, Lcom/google/android/material/datepicker/j$m;->DAY:Lcom/google/android/material/datepicker/j$m;

    .line 15
    if-ne v0, v2, :cond_1

    .line 17
    invoke-virtual {p0, v1}, Lcom/google/android/material/datepicker/j;->I(Lcom/google/android/material/datepicker/j$m;)V

    .line 20
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 23
    move-result-object v0

    .line 24
    invoke-direct {p0, v0}, Lcom/google/android/material/datepicker/j;->L(Landroid/view/View;)V

    .line 27
    return-void
.end method

.method public e(Lcom/google/android/material/datepicker/v;)Z
    .locals 1
    .param p1    # Lcom/google/android/material/datepicker/v;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/material/datepicker/v<",
            "TS;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/w;->a:Ljava/util/LinkedHashSet;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public g()Lcom/google/android/material/datepicker/DateSelector;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/material/datepicker/DateSelector<",
            "TS;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->c:Lcom/google/android/material/datepicker/DateSelector;

    .line 3
    return-object v0
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 4
    if-nez p1, :cond_0

    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 9
    move-result-object p1

    .line 10
    :cond_0
    const-string v0, "THEME_RES_ID_KEY"

    .line 12
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 15
    move-result v0

    .line 16
    iput v0, p0, Lcom/google/android/material/datepicker/j;->b:I

    .line 18
    const-string v0, "GRID_SELECTOR_KEY"

    .line 20
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/google/android/material/datepicker/DateSelector;

    .line 26
    iput-object v0, p0, Lcom/google/android/material/datepicker/j;->c:Lcom/google/android/material/datepicker/DateSelector;

    .line 28
    const-string v0, "CALENDAR_CONSTRAINTS_KEY"

    .line 30
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 36
    iput-object v0, p0, Lcom/google/android/material/datepicker/j;->d:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 38
    const-string v0, "DAY_VIEW_DECORATOR_KEY"

    .line 40
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lcom/google/android/material/datepicker/DayViewDecorator;

    .line 46
    iput-object v0, p0, Lcom/google/android/material/datepicker/j;->e:Lcom/google/android/material/datepicker/DayViewDecorator;

    .line 48
    const-string v0, "CURRENT_MONTH_KEY"

    .line 50
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Lcom/google/android/material/datepicker/Month;

    .line 56
    iput-object p1, p0, Lcom/google/android/material/datepicker/j;->f:Lcom/google/android/material/datepicker/Month;

    .line 58
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 10
    .param p1    # Landroid/view/LayoutInflater;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v6, Landroid/view/ContextThemeWrapper;

    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 6
    move-result-object v0

    .line 7
    iget v2, p0, Lcom/google/android/material/datepicker/j;->b:I

    .line 9
    invoke-direct {v6, v0, v2}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 12
    new-instance v0, Lcom/google/android/material/datepicker/b;

    .line 14
    invoke-direct {v0, v6}, Lcom/google/android/material/datepicker/b;-><init>(Landroid/content/Context;)V

    .line 17
    iput-object v0, p0, Lcom/google/android/material/datepicker/j;->h:Lcom/google/android/material/datepicker/b;

    .line 19
    invoke-virtual {p1, v6}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 26
    move-result-object v2

    .line 27
    const-string v3, "accessibility"

    .line 29
    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Landroid/view/accessibility/AccessibilityManager;

    .line 35
    iput-object v2, p0, Lcom/google/android/material/datepicker/j;->p:Landroid/view/accessibility/AccessibilityManager;

    .line 37
    iget-object v2, p0, Lcom/google/android/material/datepicker/j;->d:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 39
    invoke-virtual {v2}, Lcom/google/android/material/datepicker/CalendarConstraints;->n()Lcom/google/android/material/datepicker/Month;

    .line 42
    move-result-object v2

    .line 43
    const v3, 0x101020d

    .line 46
    invoke-static {v6, v3}, Lcom/google/android/material/datepicker/o;->G(Landroid/content/Context;I)Z

    .line 49
    move-result v3

    .line 50
    iput-boolean v3, p0, Lcom/google/android/material/datepicker/j;->r:Z

    .line 52
    const/4 v7, 0x1

    .line 53
    const/4 v8, 0x0

    .line 54
    if-eqz v3, :cond_0

    .line 56
    sget v3, Lk5/a$k;->d0:I

    .line 58
    move v5, v7

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    sget v3, Lk5/a$k;->Y:I

    .line 62
    move v5, v8

    .line 63
    :goto_0
    invoke-virtual {v0, v3, p2, v8}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 66
    move-result-object v9

    .line 67
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 70
    move-result-object v0

    .line 71
    invoke-static {v0}, Lcom/google/android/material/datepicker/j;->A(Landroid/content/Context;)I

    .line 74
    move-result v0

    .line 75
    invoke-virtual {v9, v0}, Landroid/view/View;->setMinimumHeight(I)V

    .line 78
    sget v0, Lk5/a$h;->c1:I

    .line 80
    invoke-virtual {v9, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Landroid/widget/GridView;

    .line 86
    new-instance v3, Lcom/google/android/material/datepicker/j$d;

    .line 88
    invoke-direct {v3, p0}, Lcom/google/android/material/datepicker/j$d;-><init>(Lcom/google/android/material/datepicker/j;)V

    .line 91
    invoke-static {v0, v3}, Landroidx/core/view/y1;->I1(Landroid/view/View;Landroidx/core/view/a;)V

    .line 94
    iget-object v3, p0, Lcom/google/android/material/datepicker/j;->d:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 96
    invoke-virtual {v3}, Lcom/google/android/material/datepicker/CalendarConstraints;->j()I

    .line 99
    move-result v3

    .line 100
    new-instance v4, Lcom/google/android/material/datepicker/i;

    .line 102
    if-lez v3, :cond_1

    .line 104
    invoke-direct {v4, v3}, Lcom/google/android/material/datepicker/i;-><init>(I)V

    .line 107
    goto :goto_1

    .line 108
    :cond_1
    invoke-direct {v4}, Lcom/google/android/material/datepicker/i;-><init>()V

    .line 111
    :goto_1
    invoke-virtual {v0, v4}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 114
    iget v2, v2, Lcom/google/android/material/datepicker/Month;->d:I

    .line 116
    invoke-virtual {v0, v2}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 119
    invoke-virtual {v0, v8}, Landroid/view/View;->setEnabled(Z)V

    .line 122
    sget v0, Lk5/a$h;->f1:I

    .line 124
    invoke-virtual {v9, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 127
    move-result-object v0

    .line 128
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 130
    iput-object v0, p0, Lcom/google/android/material/datepicker/j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 132
    new-instance v0, Lcom/google/android/material/datepicker/j$e;

    .line 134
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 137
    move-result-object v2

    .line 138
    const/4 v4, 0x0

    .line 139
    move v3, v5

    .line 140
    move-object v1, p0

    .line 141
    invoke-direct/range {v0 .. v5}, Lcom/google/android/material/datepicker/j$e;-><init>(Lcom/google/android/material/datepicker/j;Landroid/content/Context;IZI)V

    .line 144
    iget-object v1, p0, Lcom/google/android/material/datepicker/j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 146
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->p2(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    .line 149
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 151
    sget-object v1, Lcom/google/android/material/datepicker/j;->y:Ljava/lang/Object;

    .line 153
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 156
    new-instance v0, Lcom/google/android/material/datepicker/u;

    .line 158
    iget-object v2, p0, Lcom/google/android/material/datepicker/j;->c:Lcom/google/android/material/datepicker/DateSelector;

    .line 160
    iget-object v3, p0, Lcom/google/android/material/datepicker/j;->d:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 162
    iget-object v4, p0, Lcom/google/android/material/datepicker/j;->e:Lcom/google/android/material/datepicker/DayViewDecorator;

    .line 164
    new-instance v5, Lcom/google/android/material/datepicker/j$f;

    .line 166
    invoke-direct {v5, p0}, Lcom/google/android/material/datepicker/j$f;-><init>(Lcom/google/android/material/datepicker/j;)V

    .line 169
    move-object v1, v6

    .line 170
    new-instance v6, Lcom/google/android/material/datepicker/j$g;

    .line 172
    invoke-direct {v6, p0}, Lcom/google/android/material/datepicker/j$g;-><init>(Lcom/google/android/material/datepicker/j;)V

    .line 175
    invoke-direct/range {v0 .. v6}, Lcom/google/android/material/datepicker/u;-><init>(Landroid/content/Context;Lcom/google/android/material/datepicker/DateSelector;Lcom/google/android/material/datepicker/CalendarConstraints;Lcom/google/android/material/datepicker/DayViewDecorator;Lcom/google/android/material/datepicker/j$n;Lcom/google/android/material/datepicker/j$o;)V

    .line 178
    iget-object v2, p0, Lcom/google/android/material/datepicker/j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 180
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->f2(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 183
    invoke-virtual {v1}, Landroid/view/ContextThemeWrapper;->getResources()Landroid/content/res/Resources;

    .line 186
    move-result-object v2

    .line 187
    sget v3, Lk5/a$i;->Z:I

    .line 189
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 192
    move-result v2

    .line 193
    sget v3, Lk5/a$h;->i1:I

    .line 195
    invoke-virtual {v9, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 198
    move-result-object v3

    .line 199
    check-cast v3, Landroidx/recyclerview/widget/RecyclerView;

    .line 201
    iput-object v3, p0, Lcom/google/android/material/datepicker/j;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 203
    if-eqz v3, :cond_2

    .line 205
    invoke-virtual {v3, v7}, Landroidx/recyclerview/widget/RecyclerView;->l2(Z)V

    .line 208
    iget-object v3, p0, Lcom/google/android/material/datepicker/j;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 210
    new-instance v4, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 212
    invoke-direct {v4, v1, v2, v7, v8}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;IIZ)V

    .line 215
    invoke-virtual {v3, v4}, Landroidx/recyclerview/widget/RecyclerView;->p2(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    .line 218
    iget-object v1, p0, Lcom/google/android/material/datepicker/j;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 220
    new-instance v2, Lcom/google/android/material/datepicker/a0;

    .line 222
    invoke-direct {v2, p0}, Lcom/google/android/material/datepicker/a0;-><init>(Lcom/google/android/material/datepicker/j;)V

    .line 225
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->f2(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 228
    iget-object v1, p0, Lcom/google/android/material/datepicker/j;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 230
    new-instance v2, Lcom/google/android/material/datepicker/j$i;

    .line 232
    invoke-direct {v2, p0}, Lcom/google/android/material/datepicker/j$i;-><init>(Lcom/google/android/material/datepicker/j;)V

    .line 235
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->q(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 238
    :cond_2
    iget-boolean v1, p0, Lcom/google/android/material/datepicker/j;->r:Z

    .line 240
    if-nez v1, :cond_3

    .line 242
    new-instance v1, Landroidx/recyclerview/widget/a0;

    .line 244
    invoke-direct {v1}, Landroidx/recyclerview/widget/e0;-><init>()V

    .line 247
    iput-object v1, p0, Lcom/google/android/material/datepicker/j;->q:Landroidx/recyclerview/widget/a0;

    .line 249
    iget-object v2, p0, Lcom/google/android/material/datepicker/j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 251
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/e0;->b(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 254
    :cond_3
    sget v1, Lk5/a$h;->X0:I

    .line 256
    invoke-virtual {v9, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 259
    move-result-object v1

    .line 260
    if-eqz v1, :cond_4

    .line 262
    invoke-direct {p0, v9, v0}, Lcom/google/android/material/datepicker/j;->u(Landroid/view/View;Lcom/google/android/material/datepicker/u;)V

    .line 265
    :cond_4
    iget-object v1, p0, Lcom/google/android/material/datepicker/j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 267
    iget-object v2, p0, Lcom/google/android/material/datepicker/j;->f:Lcom/google/android/material/datepicker/Month;

    .line 269
    invoke-virtual {v0, v2}, Lcom/google/android/material/datepicker/u;->f(Lcom/google/android/material/datepicker/Month;)I

    .line 272
    move-result v0

    .line 273
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->d2(I)V

    .line 276
    invoke-direct {p0}, Lcom/google/android/material/datepicker/j;->J()V

    .line 279
    invoke-direct {p0, v9}, Lcom/google/android/material/datepicker/j;->L(Landroid/view/View;)V

    .line 282
    return-object v9
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 4
    const-string v0, "THEME_RES_ID_KEY"

    .line 6
    iget v1, p0, Lcom/google/android/material/datepicker/j;->b:I

    .line 8
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 11
    const-string v0, "GRID_SELECTOR_KEY"

    .line 13
    iget-object v1, p0, Lcom/google/android/material/datepicker/j;->c:Lcom/google/android/material/datepicker/DateSelector;

    .line 15
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 18
    const-string v0, "CALENDAR_CONSTRAINTS_KEY"

    .line 20
    iget-object v1, p0, Lcom/google/android/material/datepicker/j;->d:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 22
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 25
    const-string v0, "DAY_VIEW_DECORATOR_KEY"

    .line 27
    iget-object v1, p0, Lcom/google/android/material/datepicker/j;->e:Lcom/google/android/material/datepicker/DayViewDecorator;

    .line 29
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 32
    const-string v0, "CURRENT_MONTH_KEY"

    .line 34
    iget-object v1, p0, Lcom/google/android/material/datepicker/j;->f:Lcom/google/android/material/datepicker/Month;

    .line 36
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 39
    return-void
.end method

.method w()Lcom/google/android/material/datepicker/CalendarConstraints;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->d:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 3
    return-object v0
.end method

.method x()Lcom/google/android/material/datepicker/b;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->h:Lcom/google/android/material/datepicker/b;

    .line 3
    return-object v0
.end method

.method y()Lcom/google/android/material/datepicker/Month;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/j;->f:Lcom/google/android/material/datepicker/Month;

    .line 3
    return-object v0
.end method
