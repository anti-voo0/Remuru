.class public final Landroidx/compose/ui/focus/p;
.super Ljava/lang/Object;
.source "FocusInteropUtils.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0015\n\u0002\u0008\u0005\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0000*\u00020\u0002H\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\u0015\u0010\u0008\u001a\u0004\u0018\u00010\u0002*\u00020\u0007H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a\u0019\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a\u001b\u0010\u0011\u001a\u00020\u0010*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a\'\u0010\u0017\u001a\u00020\u0016*\u00020\u000e2\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00002\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0000\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u001a\"\u0014\u0010\u001d\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "",
        "androidDirection",
        "Landroidx/compose/ui/focus/h;",
        "d",
        "(I)Landroidx/compose/ui/focus/h;",
        "c",
        "(I)Ljava/lang/Integer;",
        "Landroidx/compose/ui/input/key/c;",
        "e",
        "(Landroid/view/KeyEvent;)Landroidx/compose/ui/focus/h;",
        "androidLayoutDirection",
        "Landroidx/compose/ui/unit/x;",
        "f",
        "(I)Landroidx/compose/ui/unit/x;",
        "Landroid/view/View;",
        "view",
        "Lo0/j;",
        "a",
        "(Landroid/view/View;Landroid/view/View;)Lo0/j;",
        "direction",
        "Landroid/graphics/Rect;",
        "rect",
        "",
        "b",
        "(Landroid/view/View;Ljava/lang/Integer;Landroid/graphics/Rect;)Z",
        "",
        "[I",
        "tempCoordinates",
        "Landroid/graphics/Rect;",
        "tempRect",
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
.field private static final a:[I
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroid/graphics/Rect;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [I

    .line 4
    sput-object v0, Landroidx/compose/ui/focus/p;->a:[I

    .line 6
    new-instance v0, Landroid/graphics/Rect;

    .line 8
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 11
    sput-object v0, Landroidx/compose/ui/focus/p;->b:Landroid/graphics/Rect;

    .line 13
    return-void
.end method

.method public static final a(Landroid/view/View;Landroid/view/View;)Lo0/j;
    .locals 5
    .param p0    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/p;->a:[I

    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->getLocationInWindow([I)V

    .line 6
    const/4 v1, 0x0

    .line 7
    aget v2, v0, v1

    .line 9
    const/4 v3, 0x1

    .line 10
    aget v4, v0, v3

    .line 12
    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationInWindow([I)V

    .line 15
    aget p1, v0, v1

    .line 17
    aget v0, v0, v3

    .line 19
    sub-int/2addr v2, p1

    .line 20
    int-to-float p1, v2

    .line 21
    sub-int/2addr v4, v0

    .line 22
    int-to-float v0, v4

    .line 23
    sget-object v1, Landroidx/compose/ui/focus/p;->b:Landroid/graphics/Rect;

    .line 25
    invoke-virtual {p0, v1}, Landroid/view/View;->getFocusedRect(Landroid/graphics/Rect;)V

    .line 28
    new-instance p0, Lo0/j;

    .line 30
    iget v2, v1, Landroid/graphics/Rect;->left:I

    .line 32
    int-to-float v3, v2

    .line 33
    add-float/2addr v3, p1

    .line 34
    iget v4, v1, Landroid/graphics/Rect;->top:I

    .line 36
    int-to-float v4, v4

    .line 37
    add-float/2addr v4, v0

    .line 38
    int-to-float v2, v2

    .line 39
    add-float/2addr p1, v2

    .line 40
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    .line 43
    move-result v2

    .line 44
    int-to-float v2, v2

    .line 45
    add-float/2addr p1, v2

    .line 46
    iget v2, v1, Landroid/graphics/Rect;->top:I

    .line 48
    int-to-float v2, v2

    .line 49
    add-float/2addr v0, v2

    .line 50
    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    .line 53
    move-result v1

    .line 54
    int-to-float v1, v1

    .line 55
    add-float/2addr v0, v1

    .line 56
    invoke-direct {p0, v3, v4, p1, v0}, Lo0/j;-><init>(FFFF)V

    .line 59
    return-object p0
.end method

.method public static final b(Landroid/view/View;Ljava/lang/Integer;Landroid/graphics/Rect;)Z
    .locals 3
    .param p0    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Integer;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Rect;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->requestFocus()Z

    .line 6
    move-result p0

    .line 7
    return p0

    .line 8
    :cond_0
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 10
    if-nez v0, :cond_1

    .line 12
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->requestFocus(ILandroid/graphics/Rect;)Z

    .line 19
    move-result p0

    .line 20
    return p0

    .line 21
    :cond_1
    move-object v0, p0

    .line 22
    check-cast v0, Landroid/view/ViewGroup;

    .line 24
    invoke-virtual {v0}, Landroid/view/View;->isFocused()Z

    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_2

    .line 30
    const/4 p0, 0x1

    .line 31
    return p0

    .line 32
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->isFocusable()Z

    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_3

    .line 38
    invoke-virtual {v0}, Landroid/view/ViewGroup;->hasFocus()Z

    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_3

    .line 44
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 47
    move-result p0

    .line 48
    invoke-virtual {v0, p0, p2}, Landroid/view/ViewGroup;->requestFocus(ILandroid/graphics/Rect;)Z

    .line 51
    move-result p0

    .line 52
    return p0

    .line 53
    :cond_3
    instance-of v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;

    .line 55
    if-eqz v1, :cond_4

    .line 57
    check-cast p0, Landroidx/compose/ui/platform/AndroidComposeView;

    .line 59
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 62
    move-result p1

    .line 63
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/platform/AndroidComposeView;->requestFocus(ILandroid/graphics/Rect;)Z

    .line 66
    move-result p0

    .line 67
    return p0

    .line 68
    :cond_4
    if-eqz p2, :cond_6

    .line 70
    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    .line 73
    move-result-object p0

    .line 74
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 77
    move-result v1

    .line 78
    invoke-virtual {p0, v0, p2, v1}, Landroid/view/FocusFinder;->findNextFocusFromRect(Landroid/view/ViewGroup;Landroid/graphics/Rect;I)Landroid/view/View;

    .line 81
    move-result-object p0

    .line 82
    if-eqz p0, :cond_5

    .line 84
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 87
    move-result p1

    .line 88
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->requestFocus(ILandroid/graphics/Rect;)Z

    .line 91
    move-result p0

    .line 92
    return p0

    .line 93
    :cond_5
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 96
    move-result p0

    .line 97
    invoke-virtual {v0, p0, p2}, Landroid/view/ViewGroup;->requestFocus(ILandroid/graphics/Rect;)Z

    .line 100
    move-result p0

    .line 101
    return p0

    .line 102
    :cond_6
    invoke-virtual {v0}, Landroid/view/ViewGroup;->hasFocus()Z

    .line 105
    move-result p2

    .line 106
    if-eqz p2, :cond_7

    .line 108
    invoke-virtual {v0}, Landroid/view/ViewGroup;->findFocus()Landroid/view/View;

    .line 111
    move-result-object p2

    .line 112
    goto :goto_0

    .line 113
    :cond_7
    const/4 p2, 0x0

    .line 114
    :goto_0
    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 121
    move-result v2

    .line 122
    invoke-virtual {v1, v0, p2, v2}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    .line 125
    move-result-object p2

    .line 126
    if-eqz p2, :cond_8

    .line 128
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 131
    move-result p0

    .line 132
    invoke-virtual {p2, p0}, Landroid/view/View;->requestFocus(I)Z

    .line 135
    move-result p0

    .line 136
    return p0

    .line 137
    :cond_8
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 140
    move-result p1

    .line 141
    invoke-virtual {p0, p1}, Landroid/view/View;->requestFocus(I)Z

    .line 144
    move-result p0

    .line 145
    return p0
.end method

.method public static final c(I)Ljava/lang/Integer;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/h;->h()I

    .line 9
    move-result v1

    .line 10
    if-ne p0, v1, :cond_0

    .line 12
    const/16 p0, 0x21

    .line 14
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-static {}, Landroidx/compose/ui/focus/h;->a()I

    .line 25
    move-result v1

    .line 26
    if-ne p0, v1, :cond_1

    .line 28
    const/16 p0, 0x82

    .line 30
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Landroidx/compose/ui/focus/h;->d()I

    .line 41
    move-result v1

    .line 42
    if-ne p0, v1, :cond_2

    .line 44
    const/16 p0, 0x11

    .line 46
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    invoke-static {}, Landroidx/compose/ui/focus/h;->g()I

    .line 57
    move-result v1

    .line 58
    if-ne p0, v1, :cond_3

    .line 60
    const/16 p0, 0x42

    .line 62
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    invoke-static {}, Landroidx/compose/ui/focus/h;->e()I

    .line 73
    move-result v1

    .line 74
    if-ne p0, v1, :cond_4

    .line 76
    const/4 p0, 0x2

    .line 77
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    move-result-object p0

    .line 81
    return-object p0

    .line 82
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    invoke-static {}, Landroidx/compose/ui/focus/h;->f()I

    .line 88
    move-result v0

    .line 89
    if-ne p0, v0, :cond_5

    .line 91
    const/4 p0, 0x1

    .line 92
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    move-result-object p0

    .line 96
    return-object p0

    .line 97
    :cond_5
    const/4 p0, 0x0

    .line 98
    return-object p0
.end method

.method public static final d(I)Landroidx/compose/ui/focus/h;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_5

    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p0, v0, :cond_4

    .line 7
    const/16 v0, 0x11

    .line 9
    if-eq p0, v0, :cond_3

    .line 11
    const/16 v0, 0x21

    .line 13
    if-eq p0, v0, :cond_2

    .line 15
    const/16 v0, 0x42

    .line 17
    if-eq p0, v0, :cond_1

    .line 19
    const/16 v0, 0x82

    .line 21
    if-eq p0, v0, :cond_0

    .line 23
    const/4 p0, 0x0

    .line 24
    return-object p0

    .line 25
    :cond_0
    sget-object p0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 27
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/ui/focus/h;->a()I

    .line 33
    move-result p0

    .line 34
    invoke-static {p0}, Landroidx/compose/ui/focus/h;->i(I)Landroidx/compose/ui/focus/h;

    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_1
    sget-object p0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 41
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-static {}, Landroidx/compose/ui/focus/h;->g()I

    .line 47
    move-result p0

    .line 48
    invoke-static {p0}, Landroidx/compose/ui/focus/h;->i(I)Landroidx/compose/ui/focus/h;

    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :cond_2
    sget-object p0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 55
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    invoke-static {}, Landroidx/compose/ui/focus/h;->h()I

    .line 61
    move-result p0

    .line 62
    invoke-static {p0}, Landroidx/compose/ui/focus/h;->i(I)Landroidx/compose/ui/focus/h;

    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :cond_3
    sget-object p0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 69
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    invoke-static {}, Landroidx/compose/ui/focus/h;->d()I

    .line 75
    move-result p0

    .line 76
    invoke-static {p0}, Landroidx/compose/ui/focus/h;->i(I)Landroidx/compose/ui/focus/h;

    .line 79
    move-result-object p0

    .line 80
    return-object p0

    .line 81
    :cond_4
    sget-object p0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 83
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    invoke-static {}, Landroidx/compose/ui/focus/h;->e()I

    .line 89
    move-result p0

    .line 90
    invoke-static {p0}, Landroidx/compose/ui/focus/h;->i(I)Landroidx/compose/ui/focus/h;

    .line 93
    move-result-object p0

    .line 94
    return-object p0

    .line 95
    :cond_5
    sget-object p0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 97
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    invoke-static {}, Landroidx/compose/ui/focus/h;->f()I

    .line 103
    move-result p0

    .line 104
    invoke-static {p0}, Landroidx/compose/ui/focus/h;->i(I)Landroidx/compose/ui/focus/h;

    .line 107
    move-result-object p0

    .line 108
    return-object p0
.end method

.method public static final e(Landroid/view/KeyEvent;)Landroidx/compose/ui/focus/h;
    .locals 5
    .param p0    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/input/key/e;->a(Landroid/view/KeyEvent;)J

    .line 4
    move-result-wide v0

    .line 5
    sget-object v2, Landroidx/compose/ui/input/key/b;->b:Landroidx/compose/ui/input/key/b$a;

    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/input/key/b;->a2()J

    .line 13
    move-result-wide v3

    .line 14
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_0

    .line 20
    sget-object p0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 22
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    invoke-static {}, Landroidx/compose/ui/focus/h;->f()I

    .line 28
    move-result p0

    .line 29
    invoke-static {p0}, Landroidx/compose/ui/focus/h;->i(I)Landroidx/compose/ui/focus/h;

    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    invoke-static {}, Landroidx/compose/ui/input/key/b;->Y1()J

    .line 40
    move-result-wide v3

    .line 41
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_1

    .line 47
    sget-object p0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 49
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    invoke-static {}, Landroidx/compose/ui/focus/h;->e()I

    .line 55
    move-result p0

    .line 56
    invoke-static {p0}, Landroidx/compose/ui/focus/h;->i(I)Landroidx/compose/ui/focus/h;

    .line 59
    move-result-object p0

    .line 60
    return-object p0

    .line 61
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    invoke-static {}, Landroidx/compose/ui/input/key/b;->J3()J

    .line 67
    move-result-wide v3

    .line 68
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 71
    move-result v3

    .line 72
    if-eqz v3, :cond_3

    .line 74
    invoke-virtual {p0}, Landroid/view/KeyEvent;->isShiftPressed()Z

    .line 77
    move-result p0

    .line 78
    if-eqz p0, :cond_2

    .line 80
    sget-object p0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 82
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    invoke-static {}, Landroidx/compose/ui/focus/h;->f()I

    .line 88
    move-result p0

    .line 89
    goto :goto_0

    .line 90
    :cond_2
    sget-object p0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 92
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    invoke-static {}, Landroidx/compose/ui/focus/h;->e()I

    .line 98
    move-result p0

    .line 99
    :goto_0
    invoke-static {p0}, Landroidx/compose/ui/focus/h;->i(I)Landroidx/compose/ui/focus/h;

    .line 102
    move-result-object p0

    .line 103
    return-object p0

    .line 104
    :cond_3
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    invoke-static {}, Landroidx/compose/ui/input/key/b;->v0()J

    .line 110
    move-result-wide v3

    .line 111
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 114
    move-result p0

    .line 115
    if-eqz p0, :cond_4

    .line 117
    sget-object p0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 119
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    invoke-static {}, Landroidx/compose/ui/focus/h;->g()I

    .line 125
    move-result p0

    .line 126
    invoke-static {p0}, Landroidx/compose/ui/focus/h;->i(I)Landroidx/compose/ui/focus/h;

    .line 129
    move-result-object p0

    .line 130
    return-object p0

    .line 131
    :cond_4
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    invoke-static {}, Landroidx/compose/ui/input/key/b;->u0()J

    .line 137
    move-result-wide v3

    .line 138
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 141
    move-result p0

    .line 142
    if-eqz p0, :cond_5

    .line 144
    sget-object p0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 146
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    invoke-static {}, Landroidx/compose/ui/focus/h;->d()I

    .line 152
    move-result p0

    .line 153
    invoke-static {p0}, Landroidx/compose/ui/focus/h;->i(I)Landroidx/compose/ui/focus/h;

    .line 156
    move-result-object p0

    .line 157
    return-object p0

    .line 158
    :cond_5
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 161
    invoke-static {}, Landroidx/compose/ui/input/key/b;->w0()J

    .line 164
    move-result-wide v3

    .line 165
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 168
    move-result p0

    .line 169
    if-nez p0, :cond_d

    .line 171
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 174
    invoke-static {}, Landroidx/compose/ui/input/key/b;->N2()J

    .line 177
    move-result-wide v3

    .line 178
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 181
    move-result p0

    .line 182
    if-eqz p0, :cond_6

    .line 184
    goto/16 :goto_4

    .line 186
    :cond_6
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 189
    invoke-static {}, Landroidx/compose/ui/input/key/b;->r0()J

    .line 192
    move-result-wide v3

    .line 193
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 196
    move-result p0

    .line 197
    if-nez p0, :cond_c

    .line 199
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 202
    invoke-static {}, Landroidx/compose/ui/input/key/b;->M2()J

    .line 205
    move-result-wide v3

    .line 206
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 209
    move-result p0

    .line 210
    if-eqz p0, :cond_7

    .line 212
    goto :goto_3

    .line 213
    :cond_7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 216
    invoke-static {}, Landroidx/compose/ui/input/key/b;->q0()J

    .line 219
    move-result-wide v3

    .line 220
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 223
    move-result p0

    .line 224
    if-nez p0, :cond_b

    .line 226
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 229
    invoke-static {}, Landroidx/compose/ui/input/key/b;->E0()J

    .line 232
    move-result-wide v3

    .line 233
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 236
    move-result p0

    .line 237
    if-nez p0, :cond_b

    .line 239
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 242
    invoke-static {}, Landroidx/compose/ui/input/key/b;->x2()J

    .line 245
    move-result-wide v3

    .line 246
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 249
    move-result p0

    .line 250
    if-eqz p0, :cond_8

    .line 252
    goto :goto_2

    .line 253
    :cond_8
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 256
    invoke-static {}, Landroidx/compose/ui/input/key/b;->l()J

    .line 259
    move-result-wide v3

    .line 260
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 263
    move-result p0

    .line 264
    if-nez p0, :cond_a

    .line 266
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 269
    invoke-static {}, Landroidx/compose/ui/input/key/b;->H0()J

    .line 272
    move-result-wide v2

    .line 273
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 276
    move-result p0

    .line 277
    if-eqz p0, :cond_9

    .line 279
    goto :goto_1

    .line 280
    :cond_9
    const/4 p0, 0x0

    .line 281
    return-object p0

    .line 282
    :cond_a
    :goto_1
    sget-object p0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 284
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 287
    invoke-static {}, Landroidx/compose/ui/focus/h;->c()I

    .line 290
    move-result p0

    .line 291
    invoke-static {p0}, Landroidx/compose/ui/focus/h;->i(I)Landroidx/compose/ui/focus/h;

    .line 294
    move-result-object p0

    .line 295
    return-object p0

    .line 296
    :cond_b
    :goto_2
    sget-object p0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 298
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 301
    invoke-static {}, Landroidx/compose/ui/focus/h;->b()I

    .line 304
    move-result p0

    .line 305
    invoke-static {p0}, Landroidx/compose/ui/focus/h;->i(I)Landroidx/compose/ui/focus/h;

    .line 308
    move-result-object p0

    .line 309
    return-object p0

    .line 310
    :cond_c
    :goto_3
    sget-object p0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 312
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 315
    invoke-static {}, Landroidx/compose/ui/focus/h;->a()I

    .line 318
    move-result p0

    .line 319
    invoke-static {p0}, Landroidx/compose/ui/focus/h;->i(I)Landroidx/compose/ui/focus/h;

    .line 322
    move-result-object p0

    .line 323
    return-object p0

    .line 324
    :cond_d
    :goto_4
    sget-object p0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 326
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 329
    invoke-static {}, Landroidx/compose/ui/focus/h;->h()I

    .line 332
    move-result p0

    .line 333
    invoke-static {p0}, Landroidx/compose/ui/focus/h;->i(I)Landroidx/compose/ui/focus/h;

    .line 336
    move-result-object p0

    .line 337
    return-object p0
.end method

.method public static final f(I)Landroidx/compose/ui/unit/x;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_0

    .line 6
    const/4 p0, 0x0

    .line 7
    return-object p0

    .line 8
    :cond_0
    sget-object p0, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 10
    return-object p0

    .line 11
    :cond_1
    sget-object p0, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 13
    return-object p0
.end method
