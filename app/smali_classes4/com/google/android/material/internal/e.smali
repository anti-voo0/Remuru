.class public Lcom/google/android/material/internal/e;
.super Ljava/lang/Object;
.source "EdgeToEdgeUtils.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# static fields
.field private static final a:I = 0x80


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Landroid/view/Window;Z)V
    .locals 1
    .param p0    # Landroid/view/Window;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, v0, v0}, Lcom/google/android/material/internal/e;->b(Landroid/view/Window;ZLjava/lang/Integer;Ljava/lang/Integer;)V

    .line 5
    return-void
.end method

.method public static b(Landroid/view/Window;ZLjava/lang/Integer;Ljava/lang/Integer;)V
    .locals 5
    .param p0    # Landroid/view/Window;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Integer;
        .annotation build Landroidx/annotation/l;
        .end annotation

        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Integer;
        .annotation build Landroidx/annotation/l;
        .end annotation

        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p2, :cond_1

    .line 5
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v2, v0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    move v2, v1

    .line 15
    :goto_1
    if-eqz p3, :cond_2

    .line 17
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_3

    .line 23
    :cond_2
    move v0, v1

    .line 24
    :cond_3
    if-nez v2, :cond_4

    .line 26
    if-eqz v0, :cond_6

    .line 28
    :cond_4
    invoke-virtual {p0}, Landroid/view/Window;->getContext()Landroid/content/Context;

    .line 31
    move-result-object v1

    .line 32
    const v3, 0x1010031

    .line 35
    const/high16 v4, -0x1000000

    .line 37
    invoke-static {v1, v3, v4}, Lcom/google/android/material/color/u;->b(Landroid/content/Context;II)I

    .line 40
    move-result v1

    .line 41
    if-eqz v2, :cond_5

    .line 43
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    move-result-object p2

    .line 47
    :cond_5
    if-eqz v0, :cond_6

    .line 49
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    move-result-object p3

    .line 53
    :cond_6
    xor-int/lit8 v0, p1, 0x1

    .line 55
    invoke-static {p0, v0}, Landroidx/core/view/q2;->c(Landroid/view/Window;Z)V

    .line 58
    invoke-virtual {p0}, Landroid/view/Window;->getContext()Landroid/content/Context;

    .line 61
    move-result-object v0

    .line 62
    invoke-static {v0, p1}, Lcom/google/android/material/internal/e;->e(Landroid/content/Context;Z)I

    .line 65
    move-result v0

    .line 66
    invoke-virtual {p0}, Landroid/view/Window;->getContext()Landroid/content/Context;

    .line 69
    move-result-object v1

    .line 70
    invoke-static {v1, p1}, Lcom/google/android/material/internal/e;->c(Landroid/content/Context;Z)I

    .line 73
    move-result p1

    .line 74
    invoke-static {p0, v0}, Lcom/google/android/material/internal/e;->j(Landroid/view/Window;I)V

    .line 77
    invoke-static {p0, p1}, Lcom/google/android/material/internal/e;->i(Landroid/view/Window;I)V

    .line 80
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 83
    move-result p2

    .line 84
    invoke-static {p2}, Lcom/google/android/material/color/u;->q(I)Z

    .line 87
    move-result p2

    .line 88
    invoke-static {v0, p2}, Lcom/google/android/material/internal/e;->f(IZ)Z

    .line 91
    move-result p2

    .line 92
    invoke-static {p0, p2}, Lcom/google/android/material/internal/e;->h(Landroid/view/Window;Z)V

    .line 95
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 98
    move-result p2

    .line 99
    invoke-static {p2}, Lcom/google/android/material/color/u;->q(I)Z

    .line 102
    move-result p2

    .line 103
    invoke-static {p1, p2}, Lcom/google/android/material/internal/e;->f(IZ)Z

    .line 106
    move-result p1

    .line 107
    invoke-static {p0, p1}, Lcom/google/android/material/internal/e;->g(Landroid/view/Window;Z)V

    .line 110
    return-void
.end method

.method private static c(Landroid/content/Context;Z)I
    .locals 4

    .prologue
    .line 1
    const/high16 v0, -0x1000000

    .line 3
    const v1, 0x1010452

    .line 6
    if-eqz p1, :cond_0

    .line 8
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    const/16 v3, 0x1b

    .line 12
    if-ge v2, v3, :cond_0

    .line 14
    invoke-static {p0, v1, v0}, Lcom/google/android/material/color/u;->b(Landroid/content/Context;II)I

    .line 17
    move-result p0

    .line 18
    const/16 p1, 0x80

    .line 20
    invoke-static {p0, p1}, Landroidx/core/graphics/h;->D(II)I

    .line 23
    move-result p0

    .line 24
    return p0

    .line 25
    :cond_0
    if-eqz p1, :cond_1

    .line 27
    const/4 p0, 0x0

    .line 28
    return p0

    .line 29
    :cond_1
    invoke-static {p0, v1, v0}, Lcom/google/android/material/color/u;->b(Landroid/content/Context;II)I

    .line 32
    move-result p0

    .line 33
    return p0
.end method

.method public static d(Landroid/view/Window;)I
    .locals 2
    .param p0    # Landroid/view/Window;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x23

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    invoke-virtual {p0}, Landroid/view/Window;->getNavigationBarColor()I

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method private static e(Landroid/content/Context;Z)I
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    const p1, 0x1010451

    .line 8
    const/high16 v0, -0x1000000

    .line 10
    invoke-static {p0, p1, v0}, Lcom/google/android/material/color/u;->b(Landroid/content/Context;II)I

    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method private static f(IZ)Z
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/material/color/u;->q(I)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    if-nez p0, :cond_0

    .line 9
    if-eqz p1, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 15
    return p0
.end method

.method public static g(Landroid/view/Window;Z)V
    .locals 2
    .param p0    # Landroid/view/Window;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/core/view/r4;

    .line 7
    invoke-direct {v1, p0, v0}, Landroidx/core/view/r4;-><init>(Landroid/view/Window;Landroid/view/View;)V

    .line 10
    invoke-virtual {v1, p1}, Landroidx/core/view/r4;->h(Z)V

    .line 13
    return-void
.end method

.method public static h(Landroid/view/Window;Z)V
    .locals 2
    .param p0    # Landroid/view/Window;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/core/view/r4;

    .line 7
    invoke-direct {v1, p0, v0}, Landroidx/core/view/r4;-><init>(Landroid/view/Window;Landroid/view/View;)V

    .line 10
    invoke-virtual {v1, p1}, Landroidx/core/view/r4;->i(Z)V

    .line 13
    return-void
.end method

.method public static i(Landroid/view/Window;I)V
    .locals 2
    .param p0    # Landroid/view/Window;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x23

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    invoke-virtual {p0, p1}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 10
    :cond_0
    return-void
.end method

.method public static j(Landroid/view/Window;I)V
    .locals 2
    .param p0    # Landroid/view/Window;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x23

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    invoke-virtual {p0, p1}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 10
    :cond_0
    return-void
.end method
