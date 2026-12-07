.class public Lz4/k;
.super Ljava/lang/Object;
.source "DayColorsUtils.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic a(Landroid/widget/TextView;Lcom/applandeo/materialcalendarview/m;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/applandeo/materialcalendarview/m;->c()I

    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    sget v1, Lcom/applandeo/materialcalendarview/n$g;->v0:I

    .line 8
    invoke-static {p0, p1, v0, v1}, Lz4/k;->d(Landroid/widget/TextView;III)V

    .line 11
    return-void
.end method

.method public static b(Ljava/util/Calendar;Ljava/util/Calendar;Landroid/widget/TextView;Lz4/f;)V
    .locals 0

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p1, p0}, Ljava/util/Calendar;->equals(Ljava/lang/Object;)Z

    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_1

    .line 10
    invoke-static {p2, p3}, Lz4/k;->l(Landroid/widget/TextView;Lz4/f;)V

    .line 13
    return-void

    .line 14
    :cond_1
    invoke-static {p0, p3}, Lz4/n;->d(Ljava/util/Calendar;Lz4/f;)Z

    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_2

    .line 20
    invoke-static {p0, p2, p3}, Lz4/k;->f(Ljava/util/Calendar;Landroid/widget/TextView;Lz4/f;)V

    .line 23
    return-void

    .line 24
    :cond_2
    invoke-virtual {p3}, Lz4/f;->x()Ljava/util/List;

    .line 27
    move-result-object p1

    .line 28
    invoke-interface {p1, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 31
    move-result p0

    .line 32
    if-eqz p0, :cond_3

    .line 34
    invoke-static {p2, p3}, Lz4/k;->g(Landroid/widget/TextView;Lz4/f;)V

    .line 37
    return-void

    .line 38
    :cond_3
    invoke-static {p2, p3}, Lz4/k;->h(Landroid/widget/TextView;Lz4/f;)V

    .line 41
    return-void
.end method

.method private static c(Landroid/widget/TextView;I)V
    .locals 1

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 7
    move-result-object v0

    .line 8
    if-nez v0, :cond_1

    .line 10
    :goto_0
    return-void

    .line 11
    :cond_1
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 18
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->MULTIPLY:Landroid/graphics/PorterDuff$Mode;

    .line 20
    invoke-virtual {v0, p1, p0}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 23
    return-void
.end method

.method public static d(Landroid/widget/TextView;III)V
    .locals 1

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0, p2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 8
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 11
    invoke-virtual {p0, p3}, Landroid/view/View;->setBackgroundResource(I)V

    .line 14
    return-void
.end method

.method public static e(Landroid/widget/TextView;ILandroid/graphics/Typeface;I)V
    .locals 0

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p0, p2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 7
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 10
    invoke-virtual {p0, p3}, Landroid/view/View;->setBackgroundResource(I)V

    .line 13
    return-void
.end method

.method private static f(Ljava/util/Calendar;Landroid/widget/TextView;Lz4/f;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p2}, Lz4/n;->c(Ljava/util/Calendar;Lz4/f;)Lcom/annimon/stream/j;

    .line 4
    move-result-object p0

    .line 5
    new-instance p2, Lz4/j;

    .line 7
    invoke-direct {p2, p1}, Lz4/j;-><init>(Landroid/widget/TextView;)V

    .line 10
    invoke-virtual {p0, p2}, Lcom/annimon/stream/j;->d(Lcom/annimon/stream/function/h;)Lcom/annimon/stream/j;

    .line 13
    return-void
.end method

.method private static g(Landroid/widget/TextView;Lz4/f;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Lz4/f;->y()I

    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    sget v1, Lcom/applandeo/materialcalendarview/n$g;->v0:I

    .line 8
    invoke-static {p0, p1, v0, v1}, Lz4/k;->d(Landroid/widget/TextView;III)V

    .line 11
    return-void
.end method

.method private static h(Landroid/widget/TextView;Lz4/f;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Lz4/f;->m()I

    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    sget v1, Lcom/applandeo/materialcalendarview/n$g;->v0:I

    .line 8
    invoke-static {p0, p1, v0, v1}, Lz4/k;->d(Landroid/widget/TextView;III)V

    .line 11
    return-void
.end method

.method public static i(Landroid/widget/TextView;Lz4/f;)V
    .locals 3

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p1}, Lz4/f;->U()I

    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p1}, Lz4/f;->S()I

    .line 12
    move-result v2

    .line 13
    invoke-static {p0, v0, v1, v2}, Lz4/k;->d(Landroid/widget/TextView;III)V

    .line 16
    invoke-virtual {p1}, Lz4/f;->T()I

    .line 19
    move-result p1

    .line 20
    invoke-static {p0, p1}, Lz4/k;->c(Landroid/widget/TextView;I)V

    .line 23
    return-void
.end method

.method public static j(Landroid/widget/TextView;Lz4/f;Landroid/graphics/Typeface;)V
    .locals 2

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p1}, Lz4/f;->U()I

    .line 7
    move-result v0

    .line 8
    invoke-virtual {p1}, Lz4/f;->S()I

    .line 11
    move-result v1

    .line 12
    invoke-static {p0, v0, p2, v1}, Lz4/k;->e(Landroid/widget/TextView;ILandroid/graphics/Typeface;I)V

    .line 15
    invoke-virtual {p1}, Lz4/f;->T()I

    .line 18
    move-result p1

    .line 19
    invoke-static {p0, p1}, Lz4/k;->c(Landroid/widget/TextView;I)V

    .line 22
    return-void
.end method

.method public static k(Landroid/widget/TextView;Lz4/f;Landroid/graphics/Typeface;)V
    .locals 2

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p1}, Lz4/f;->U()I

    .line 7
    move-result v0

    .line 8
    invoke-virtual {p1}, Lz4/f;->S()I

    .line 11
    move-result v1

    .line 12
    invoke-static {p0, v0, p2, v1}, Lz4/k;->e(Landroid/widget/TextView;ILandroid/graphics/Typeface;I)V

    .line 15
    invoke-virtual {p1}, Lz4/f;->V()I

    .line 18
    move-result p1

    .line 19
    invoke-static {p0, p1}, Lz4/k;->c(Landroid/widget/TextView;I)V

    .line 22
    return-void
.end method

.method private static l(Landroid/widget/TextView;Lz4/f;)V
    .locals 3

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1}, Lz4/f;->Z()I

    .line 7
    move-result v0

    .line 8
    sget v1, Lcom/applandeo/materialcalendarview/n$g;->v0:I

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-static {p0, v0, v2, v1}, Lz4/k;->d(Landroid/widget/TextView;III)V

    .line 14
    invoke-virtual {p1}, Lz4/f;->Y()I

    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_2

    .line 20
    invoke-virtual {p1}, Lz4/f;->X()I

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    :goto_0
    return-void

    .line 28
    :cond_2
    :goto_1
    invoke-virtual {p1}, Lz4/f;->Z()I

    .line 31
    move-result v0

    .line 32
    invoke-virtual {p1}, Lz4/f;->X()I

    .line 35
    move-result v1

    .line 36
    invoke-static {p0, v0, v2, v1}, Lz4/k;->d(Landroid/widget/TextView;III)V

    .line 39
    invoke-virtual {p1}, Lz4/f;->Y()I

    .line 42
    move-result p1

    .line 43
    invoke-static {p0, p1}, Lz4/k;->c(Landroid/widget/TextView;I)V

    .line 46
    return-void
.end method
