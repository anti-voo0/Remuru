.class public final Landroidx/core/view/j2;
.super Ljava/lang/Object;
.source "ViewParentCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/view/j2$a;
    }
.end annotation


# static fields
.field private static final a:Ljava/lang/String;

.field private static b:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "ViewParentCompat"

    sput-object v0, Landroidx/core/view/j2;->a:Ljava/lang/String;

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

.method private static a()[I
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/core/view/j2;->b:[I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x2

    .line 6
    new-array v0, v0, [I

    .line 8
    sput-object v0, Landroidx/core/view/j2;->b:[I

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    aput v1, v0, v1

    .line 14
    const/4 v2, 0x1

    .line 15
    aput v1, v0, v2

    .line 17
    :goto_0
    sget-object v0, Landroidx/core/view/j2;->b:[I

    .line 19
    return-object v0
.end method

.method public static b(Landroid/view/ViewParent;Landroid/view/View;Landroid/view/View;I)V
    .locals 0
    .annotation runtime Landroidx/annotation/w0;
        expression = "parent.notifySubtreeAccessibilityStateChanged(child, source, changeType)"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1, p2, p3}, Landroid/view/ViewParent;->notifySubtreeAccessibilityStateChanged(Landroid/view/View;Landroid/view/View;I)V

    .line 4
    return-void
.end method

.method public static c(Landroid/view/ViewParent;Landroid/view/View;FFZ)Z
    .locals 0

    .prologue
    .line 1
    :try_start_0
    invoke-interface {p0, p1, p2, p3, p4}, Landroid/view/ViewParent;->onNestedFling(Landroid/view/View;FFZ)Z

    .line 4
    move-result p0
    :try_end_0
    .catch Ljava/lang/AbstractMethodError; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return p0

    .line 6
    :catch_0
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public static d(Landroid/view/ViewParent;Landroid/view/View;FF)Z
    .locals 0

    .prologue
    .line 1
    :try_start_0
    invoke-interface {p0, p1, p2, p3}, Landroid/view/ViewParent;->onNestedPreFling(Landroid/view/View;FF)Z

    .line 4
    move-result p0
    :try_end_0
    .catch Ljava/lang/AbstractMethodError; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return p0

    .line 6
    :catch_0
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public static e(Landroid/view/ViewParent;Landroid/view/View;II[I)V
    .locals 6

    .prologue
    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move-object v4, p4

    .line 7
    invoke-static/range {v0 .. v5}, Landroidx/core/view/j2;->f(Landroid/view/ViewParent;Landroid/view/View;II[II)V

    .line 10
    return-void
.end method

.method public static f(Landroid/view/ViewParent;Landroid/view/View;II[II)V
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Landroidx/core/view/z0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Landroidx/core/view/z0;

    .line 7
    invoke-interface/range {p0 .. p5}, Landroidx/core/view/z0;->u(Landroid/view/View;II[II)V

    .line 10
    return-void

    .line 11
    :cond_0
    if-nez p5, :cond_1

    .line 13
    :try_start_0
    invoke-interface {p0, p1, p2, p3, p4}, Landroid/view/ViewParent;->onNestedPreScroll(Landroid/view/View;II[I)V
    :try_end_0
    .catch Ljava/lang/AbstractMethodError; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    return-void

    .line 17
    :catch_0
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    :cond_1
    return-void
.end method

.method public static g(Landroid/view/ViewParent;Landroid/view/View;IIII)V
    .locals 8

    .prologue
    .line 1
    const/4 v6, 0x0

    .line 2
    invoke-static {}, Landroidx/core/view/j2;->a()[I

    .line 5
    move-result-object v7

    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move v2, p2

    .line 9
    move v3, p3

    .line 10
    move v4, p4

    .line 11
    move v5, p5

    .line 12
    invoke-static/range {v0 .. v7}, Landroidx/core/view/j2;->i(Landroid/view/ViewParent;Landroid/view/View;IIIII[I)V

    .line 15
    return-void
.end method

.method public static h(Landroid/view/ViewParent;Landroid/view/View;IIIII)V
    .locals 8

    .prologue
    .line 1
    invoke-static {}, Landroidx/core/view/j2;->a()[I

    .line 4
    move-result-object v7

    .line 5
    move-object v0, p0

    .line 6
    move-object v1, p1

    .line 7
    move v2, p2

    .line 8
    move v3, p3

    .line 9
    move v4, p4

    .line 10
    move v5, p5

    .line 11
    move v6, p6

    .line 12
    invoke-static/range {v0 .. v7}, Landroidx/core/view/j2;->i(Landroid/view/ViewParent;Landroid/view/View;IIIII[I)V

    .line 15
    return-void
.end method

.method public static i(Landroid/view/ViewParent;Landroid/view/View;IIIII[I)V
    .locals 3

    .prologue
    .line 1
    instance-of v0, p0, Landroidx/core/view/a1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Landroidx/core/view/a1;

    .line 7
    invoke-interface/range {p0 .. p7}, Landroidx/core/view/a1;->w(Landroid/view/View;IIIII[I)V

    .line 10
    return-void

    .line 11
    :cond_0
    move v2, p2

    .line 12
    move-object p2, p1

    .line 13
    move-object p1, p7

    .line 14
    move p7, p6

    .line 15
    move p6, p5

    .line 16
    move p5, p4

    .line 17
    move p4, p3

    .line 18
    move p3, v2

    .line 19
    const/4 v0, 0x0

    .line 20
    aget v1, p1, v0

    .line 22
    add-int/2addr v1, p5

    .line 23
    aput v1, p1, v0

    .line 25
    const/4 v0, 0x1

    .line 26
    aget v1, p1, v0

    .line 28
    add-int/2addr v1, p6

    .line 29
    aput v1, p1, v0

    .line 31
    instance-of p1, p0, Landroidx/core/view/z0;

    .line 33
    if-eqz p1, :cond_1

    .line 35
    move-object p1, p0

    .line 36
    check-cast p1, Landroidx/core/view/z0;

    .line 38
    invoke-interface/range {p1 .. p7}, Landroidx/core/view/z0;->s(Landroid/view/View;IIIII)V

    .line 41
    return-void

    .line 42
    :cond_1
    if-nez p7, :cond_2

    .line 44
    move-object p1, p0

    .line 45
    :try_start_0
    invoke-interface/range {p1 .. p6}, Landroid/view/ViewParent;->onNestedScroll(Landroid/view/View;IIII)V
    :try_end_0
    .catch Ljava/lang/AbstractMethodError; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    return-void

    .line 49
    :catch_0
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 52
    :cond_2
    return-void
.end method

.method public static j(Landroid/view/ViewParent;Landroid/view/View;Landroid/view/View;I)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, p2, p3, v0}, Landroidx/core/view/j2;->k(Landroid/view/ViewParent;Landroid/view/View;Landroid/view/View;II)V

    .line 5
    return-void
.end method

.method public static k(Landroid/view/ViewParent;Landroid/view/View;Landroid/view/View;II)V
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Landroidx/core/view/z0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Landroidx/core/view/z0;

    .line 7
    invoke-interface {p0, p1, p2, p3, p4}, Landroidx/core/view/z0;->o(Landroid/view/View;Landroid/view/View;II)V

    .line 10
    return-void

    .line 11
    :cond_0
    if-nez p4, :cond_1

    .line 13
    :try_start_0
    invoke-interface {p0, p1, p2, p3}, Landroid/view/ViewParent;->onNestedScrollAccepted(Landroid/view/View;Landroid/view/View;I)V
    :try_end_0
    .catch Ljava/lang/AbstractMethodError; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    return-void

    .line 17
    :catch_0
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    :cond_1
    return-void
.end method

.method public static l(Landroid/view/ViewParent;Landroid/view/View;Landroid/view/View;I)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, p2, p3, v0}, Landroidx/core/view/j2;->m(Landroid/view/ViewParent;Landroid/view/View;Landroid/view/View;II)Z

    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static m(Landroid/view/ViewParent;Landroid/view/View;Landroid/view/View;II)Z
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Landroidx/core/view/z0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Landroidx/core/view/z0;

    .line 7
    invoke-interface {p0, p1, p2, p3, p4}, Landroidx/core/view/z0;->x(Landroid/view/View;Landroid/view/View;II)Z

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    if-nez p4, :cond_1

    .line 14
    :try_start_0
    invoke-interface {p0, p1, p2, p3}, Landroid/view/ViewParent;->onStartNestedScroll(Landroid/view/View;Landroid/view/View;I)Z

    .line 17
    move-result p0
    :try_end_0
    .catch Ljava/lang/AbstractMethodError; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    return p0

    .line 19
    :catch_0
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    :cond_1
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public static n(Landroid/view/ViewParent;Landroid/view/View;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, v0}, Landroidx/core/view/j2;->o(Landroid/view/ViewParent;Landroid/view/View;I)V

    .line 5
    return-void
.end method

.method public static o(Landroid/view/ViewParent;Landroid/view/View;I)V
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Landroidx/core/view/z0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Landroidx/core/view/z0;

    .line 7
    invoke-interface {p0, p1, p2}, Landroidx/core/view/z0;->p(Landroid/view/View;I)V

    .line 10
    return-void

    .line 11
    :cond_0
    if-nez p2, :cond_1

    .line 13
    :try_start_0
    invoke-interface {p0, p1}, Landroid/view/ViewParent;->onStopNestedScroll(Landroid/view/View;)V
    :try_end_0
    .catch Ljava/lang/AbstractMethodError; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    return-void

    .line 17
    :catch_0
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    :cond_1
    return-void
.end method

.method public static p(Landroid/view/ViewParent;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 0
    .annotation runtime Landroidx/annotation/w0;
        expression = "parent.requestSendAccessibilityEvent(child, event)"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1, p2}, Landroid/view/ViewParent;->requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method
