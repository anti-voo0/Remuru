.class public final Landroidx/compose/ui/platform/n1;
.super Ljava/lang/Object;
.source "ComposeView.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u000f\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\t\u0010\n\u001a\u0015\u0010\u000c\u001a\u0004\u0018\u00010\u000b*\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\r\"\"\u0010\u0015\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012\"\u0004\u0008\u0013\u0010\u0014\"2\u0010\u001c\u001a\u0004\u0018\u00010\u000b*\u00020\u00042\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u000b8@@@X\u0080\u000e\u00a2\u0006\u0012\u0012\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u0017\u0010\r\"\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001d"
    }
    d2 = {
        "Landroidx/compose/ui/platform/ComposeView$a;",
        "",
        "b",
        "(Landroidx/compose/ui/platform/ComposeView$a;)V",
        "Landroid/view/View;",
        "e",
        "(Landroid/view/View;)Landroid/view/View;",
        "",
        "tag",
        "c",
        "(Landroid/view/View;I)I",
        "Landroidx/compose/ui/platform/l1;",
        "d",
        "(Landroid/view/View;)Landroidx/compose/ui/platform/l1;",
        "",
        "a",
        "Z",
        "f",
        "()Z",
        "i",
        "(Z)V",
        "areWindowInsetsRulersEnabled",
        "value",
        "g",
        "j",
        "(Landroid/view/View;Landroidx/compose/ui/platform/l1;)V",
        "h",
        "(Landroid/view/View;)V",
        "composeViewContext",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static a:Z = true


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static final synthetic a(Landroid/view/View;)Landroid/view/View;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/n1;->e(Landroid/view/View;)Landroid/view/View;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final b(Landroidx/compose/ui/platform/ComposeView$a;)V
    .locals 0
    .param p0    # Landroidx/compose/ui/platform/ComposeView$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/ui/q;
    .end annotation

    .prologue
    .line 1
    const/4 p0, 0x0

    .line 2
    sput-boolean p0, Landroidx/compose/ui/platform/n1;->a:Z

    .line 4
    return-void
.end method

.method private static final c(Landroid/view/View;I)I
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const v2, 0x7fffffff

    .line 6
    move-object v3, v0

    .line 7
    :goto_0
    if-eqz p0, :cond_4

    .line 9
    invoke-virtual {p0, p1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 12
    move-result-object v4

    .line 13
    if-eqz v4, :cond_2

    .line 15
    if-nez v3, :cond_0

    .line 17
    move-object v3, v4

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 22
    move-result v4

    .line 23
    if-nez v4, :cond_1

    .line 25
    goto :goto_2

    .line 26
    :cond_1
    :goto_1
    move v2, v1

    .line 27
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 29
    invoke-static {p0}, Lr1/b;->a(Landroid/view/View;)Landroid/view/ViewParent;

    .line 32
    move-result-object p0

    .line 33
    instance-of v4, p0, Landroid/view/View;

    .line 35
    if-eqz v4, :cond_3

    .line 37
    check-cast p0, Landroid/view/View;

    .line 39
    goto :goto_0

    .line 40
    :cond_3
    move-object p0, v0

    .line 41
    goto :goto_0

    .line 42
    :cond_4
    :goto_2
    return v2
.end method

.method public static final d(Landroid/view/View;)Landroidx/compose/ui/platform/l1;
    .locals 0
    .param p0    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/ui/platform/a2;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/n1;->e(Landroid/view/View;)Landroid/view/View;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Landroidx/compose/ui/platform/n1;->g(Landroid/view/View;)Landroidx/compose/ui/platform/l1;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static final e(Landroid/view/View;)Landroid/view/View;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_6

    .line 7
    sget-boolean v0, Landroidx/compose/ui/f;->b:Z

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_2

    .line 12
    :cond_0
    sget v0, Lu2/a$a;->a:I

    .line 14
    invoke-static {p0, v0}, Landroidx/compose/ui/platform/n1;->c(Landroid/view/View;I)I

    .line 17
    move-result v0

    .line 18
    sget v1, Landroidx/savedstate/a$a;->a:I

    .line 20
    invoke-static {p0, v1}, Landroidx/compose/ui/platform/n1;->c(Landroid/view/View;I)I

    .line 23
    move-result v1

    .line 24
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 27
    move-result v0

    .line 28
    const/4 v1, 0x0

    .line 29
    move-object v2, p0

    .line 30
    move v3, v1

    .line 31
    move-object v1, v2

    .line 32
    :goto_0
    if-eqz p0, :cond_5

    .line 34
    if-ne v3, v0, :cond_1

    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 39
    move-result-object v0

    .line 40
    instance-of v0, v0, Landroid/view/ViewGroup;

    .line 42
    if-nez v0, :cond_2

    .line 44
    return-object v2

    .line 45
    :cond_1
    invoke-static {p0}, Landroidx/compose/ui/platform/n1;->g(Landroid/view/View;)Landroidx/compose/ui/platform/l1;

    .line 48
    move-result-object v1

    .line 49
    if-eqz v1, :cond_3

    .line 51
    :cond_2
    return-object p0

    .line 52
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 54
    invoke-static {p0}, Lr1/b;->a(Landroid/view/View;)Landroid/view/ViewParent;

    .line 57
    move-result-object v1

    .line 58
    instance-of v4, v1, Landroid/view/View;

    .line 60
    if-eqz v4, :cond_4

    .line 62
    check-cast v1, Landroid/view/View;

    .line 64
    goto :goto_1

    .line 65
    :cond_4
    const/4 v1, 0x0

    .line 66
    :goto_1
    move-object v5, v2

    .line 67
    move-object v2, p0

    .line 68
    move-object p0, v1

    .line 69
    move-object v1, v5

    .line 70
    goto :goto_0

    .line 71
    :cond_5
    return-object v1

    .line 72
    :cond_6
    :goto_2
    return-object p0
.end method

.method public static final f()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/ui/platform/n1;->a:Z

    .line 3
    return v0
.end method

.method public static final g(Landroid/view/View;)Landroidx/compose/ui/platform/l1;
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/i0$b;->G:I

    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    instance-of v0, p0, Ljava/lang/ref/WeakReference;

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    check-cast p0, Ljava/lang/ref/WeakReference;

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object p0, v1

    .line 16
    :goto_0
    if-eqz p0, :cond_1

    .line 18
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Landroidx/compose/ui/platform/l1;

    .line 24
    return-object p0

    .line 25
    :cond_1
    return-object v1
.end method

.method public static synthetic h(Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static final i(Z)V
    .locals 0

    .prologue
    .line 1
    sput-boolean p0, Landroidx/compose/ui/platform/n1;->a:Z

    .line 3
    return-void
.end method

.method public static final j(Landroid/view/View;Landroidx/compose/ui/platform/l1;)V
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/platform/l1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Landroidx/compose/ui/i0$b;->G:I

    .line 3
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 5
    invoke-direct {v1, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 8
    invoke-virtual {p0, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 11
    return-void
.end method
