.class public final Landroidx/core/view/f2;
.super Ljava/lang/Object;
.source "ViewGroupCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/view/f2$a;
    }
.end annotation


# static fields
.field public static final a:I = 0x0

.field public static final b:I = 0x1

.field private static final c:Landroid/view/WindowInsets;

.field static d:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/core/view/o3;->c:Landroidx/core/view/o3;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3;->K()Landroid/view/WindowInsets;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/core/view/f2;->c:Landroid/view/WindowInsets;

    .line 9
    const/4 v0, 0x0

    .line 10
    sput-boolean v0, Landroidx/core/view/f2;->d:Z

    .line 12
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic a([Landroid/view/WindowInsets;Landroid/view/View$OnApplyWindowInsetsListener;Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 0

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p1, p2, p3}, Landroid/view/View$OnApplyWindowInsetsListener;->onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p2, p3}, Landroid/view/View;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 11
    move-result-object p1

    .line 12
    :goto_0
    const/4 p2, 0x0

    .line 13
    aput-object p1, p0, p2

    .line 15
    sget-object p0, Landroidx/core/view/f2;->c:Landroid/view/WindowInsets;

    .line 17
    return-object p0
.end method

.method public static synthetic b(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/core/view/f2;->c(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 4
    sget-object p0, Landroidx/core/view/f2;->c:Landroid/view/WindowInsets;

    .line 6
    return-object p0
.end method

.method static c(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 5

    .prologue
    .line 1
    sget v0, Lk1/a$e;->k0:I

    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    sget v1, Lk1/a$e;->t0:I

    .line 9
    invoke-virtual {p0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    instance-of v2, v0, Landroid/view/View$OnApplyWindowInsetsListener;

    .line 15
    if-eqz v2, :cond_0

    .line 17
    check-cast v0, Landroid/view/View$OnApplyWindowInsetsListener;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    instance-of v0, v1, Landroid/view/View$OnApplyWindowInsetsListener;

    .line 22
    if-eqz v0, :cond_1

    .line 24
    move-object v0, v1

    .line 25
    check-cast v0, Landroid/view/View$OnApplyWindowInsetsListener;

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v0, 0x0

    .line 29
    :goto_0
    const/4 v1, 0x1

    .line 30
    new-array v1, v1, [Landroid/view/WindowInsets;

    .line 32
    new-instance v2, Landroidx/core/view/d2;

    .line 34
    invoke-direct {v2, v1, v0}, Landroidx/core/view/d2;-><init>([Landroid/view/WindowInsets;Landroid/view/View$OnApplyWindowInsetsListener;)V

    .line 37
    invoke-virtual {p0, v2}, Landroid/view/View;->setOnApplyWindowInsetsListener(Landroid/view/View$OnApplyWindowInsetsListener;)V

    .line 40
    invoke-virtual {p0, p1}, Landroid/view/View;->dispatchApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 43
    sget p1, Lk1/a$e;->j0:I

    .line 45
    invoke-virtual {p0, p1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 48
    move-result-object p1

    .line 49
    instance-of v2, p1, Landroid/view/View$OnApplyWindowInsetsListener;

    .line 51
    if-eqz v2, :cond_2

    .line 53
    move-object v0, p1

    .line 54
    check-cast v0, Landroid/view/View$OnApplyWindowInsetsListener;

    .line 56
    :cond_2
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnApplyWindowInsetsListener(Landroid/view/View$OnApplyWindowInsetsListener;)V

    .line 59
    const/4 p1, 0x0

    .line 60
    aget-object v0, v1, p1

    .line 62
    if-eqz v0, :cond_3

    .line 64
    invoke-virtual {v0}, Landroid/view/WindowInsets;->isConsumed()Z

    .line 67
    move-result v0

    .line 68
    if-nez v0, :cond_3

    .line 70
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 72
    if-eqz v0, :cond_3

    .line 74
    check-cast p0, Landroid/view/ViewGroup;

    .line 76
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 79
    move-result v0

    .line 80
    move v2, p1

    .line 81
    :goto_1
    if-ge v2, v0, :cond_3

    .line 83
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 86
    move-result-object v3

    .line 87
    aget-object v4, v1, p1

    .line 89
    invoke-static {v3, v4}, Landroidx/core/view/f2;->c(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 92
    add-int/lit8 v2, v2, 0x1

    .line 94
    goto :goto_1

    .line 95
    :cond_3
    aget-object p0, v1, p1

    .line 97
    return-object p0
.end method

.method public static d(Landroid/view/ViewGroup;)I
    .locals 0
    .annotation runtime Landroidx/annotation/w0;
        expression = "group.getLayoutMode()"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getLayoutMode()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static e(Landroid/view/ViewGroup;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getNestedScrollAxes()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static f(Landroid/view/View;)V
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1e

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Landroidx/core/view/e2;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    sget v1, Lk1/a$e;->j0:I

    .line 15
    invoke-virtual {p0, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 18
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnApplyWindowInsetsListener(Landroid/view/View$OnApplyWindowInsetsListener;)V

    .line 21
    const/4 p0, 0x1

    .line 22
    sput-boolean p0, Landroidx/core/view/f2;->d:Z

    .line 24
    return-void
.end method

.method public static g(Landroid/view/ViewGroup;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->isTransitionGroup()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static h(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 0
    .annotation runtime Landroidx/annotation/w0;
        expression = "group.onRequestSendAccessibilityEvent(child, event)"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroid/view/ViewGroup;->onRequestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static i(Landroid/view/ViewGroup;I)V
    .locals 0
    .annotation runtime Landroidx/annotation/w0;
        expression = "group.setLayoutMode(mode)"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->setLayoutMode(I)V

    .line 4
    return-void
.end method

.method public static j(Landroid/view/ViewGroup;Z)V
    .locals 0
    .annotation runtime Landroidx/annotation/w0;
        expression = "group.setMotionEventSplittingEnabled(split)"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->setMotionEventSplittingEnabled(Z)V

    .line 4
    return-void
.end method

.method public static k(Landroid/view/ViewGroup;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->setTransitionGroup(Z)V

    .line 4
    return-void
.end method
