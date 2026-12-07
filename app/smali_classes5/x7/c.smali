.class public Lx7/c;
.super Ljava/lang/Object;
.source "DefaultAnimator.kt"

# interfaces
.implements Lcom/lzf/easyfloat/interfaces/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx7/c$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0008\u0008\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010JA\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000c0\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J1\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J1\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0018\u00a8\u0006\u001a"
    }
    d2 = {
        "Lx7/c;",
        "Lcom/lzf/easyfloat/interfaces/c;",
        "<init>",
        "()V",
        "Landroid/view/View;",
        "view",
        "Landroid/view/WindowManager$LayoutParams;",
        "params",
        "Landroid/view/WindowManager;",
        "windowManager",
        "Ly7/b;",
        "sidePattern",
        "",
        "isExit",
        "Landroid/animation/Animator;",
        "d",
        "(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Ly7/b;Z)Landroid/animation/Animator;",
        "Lkotlin/Triple;",
        "",
        "g",
        "(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Ly7/b;)Lkotlin/Triple;",
        "f",
        "(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;)I",
        "b",
        "(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Ly7/b;)Landroid/animation/Animator;",
        "a",
        "easyfloat_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x5,
        0x1
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic c(Lkotlin/Triple;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Landroid/view/View;Landroid/animation/ValueAnimator;Landroid/animation/ValueAnimator;)V
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Lx7/c;->e(Lkotlin/Triple;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Landroid/view/View;Landroid/animation/ValueAnimator;Landroid/animation/ValueAnimator;)V

    .line 4
    return-void
.end method

.method private final d(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Ly7/b;Z)Landroid/animation/Animator;
    .locals 6

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lx7/c;->g(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Ly7/b;)Lkotlin/Triple;

    .line 4
    move-result-object v1

    .line 5
    if-eqz p5, :cond_0

    .line 7
    invoke-virtual {v1}, Lkotlin/Triple;->g()Ljava/lang/Object;

    .line 10
    move-result-object p4

    .line 11
    :goto_0
    check-cast p4, Ljava/lang/Number;

    .line 13
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 16
    move-result p4

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-virtual {v1}, Lkotlin/Triple;->f()Ljava/lang/Object;

    .line 21
    move-result-object p4

    .line 22
    goto :goto_0

    .line 23
    :goto_1
    if-eqz p5, :cond_1

    .line 25
    invoke-virtual {v1}, Lkotlin/Triple;->f()Ljava/lang/Object;

    .line 28
    move-result-object p5

    .line 29
    :goto_2
    check-cast p5, Ljava/lang/Number;

    .line 31
    invoke-virtual {p5}, Ljava/lang/Number;->intValue()I

    .line 34
    move-result p5

    .line 35
    goto :goto_3

    .line 36
    :cond_1
    invoke-virtual {v1}, Lkotlin/Triple;->g()Ljava/lang/Object;

    .line 39
    move-result-object p5

    .line 40
    goto :goto_2

    .line 41
    :goto_3
    filled-new-array {p4, p5}, [I

    .line 44
    move-result-object p4

    .line 45
    invoke-static {p4}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    .line 48
    move-result-object v5

    .line 49
    new-instance v0, Lx7/b;

    .line 51
    move-object v4, p1

    .line 52
    move-object v2, p2

    .line 53
    move-object v3, p3

    .line 54
    invoke-direct/range {v0 .. v5}, Lx7/b;-><init>(Lkotlin/Triple;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Landroid/view/View;Landroid/animation/ValueAnimator;)V

    .line 57
    invoke-virtual {v5, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 60
    return-object v5
.end method

.method private static final e(Lkotlin/Triple;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Landroid/view/View;Landroid/animation/ValueAnimator;Landroid/animation/ValueAnimator;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "$triple"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "$params"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "$windowManager"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "$view"

    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    :try_start_0
    invoke-virtual {p5}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 24
    move-result-object p5

    .line 25
    if-eqz p5, :cond_1

    .line 27
    check-cast p5, Ljava/lang/Integer;

    .line 29
    invoke-virtual {p5}, Ljava/lang/Integer;->intValue()I

    .line 32
    move-result p5

    .line 33
    invoke-virtual {p0}, Lkotlin/Triple;->h()Ljava/lang/Object;

    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Ljava/lang/Boolean;

    .line 39
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 42
    move-result p0

    .line 43
    if-eqz p0, :cond_0

    .line 45
    iput p5, p1, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    iput p5, p1, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 50
    :goto_0
    invoke-interface {p2, p3, p1}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 53
    return-void

    .line 54
    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    .line 56
    const-string p1, "null cannot be cast to non-null type kotlin.Int"

    .line 58
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 61
    throw p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    :catch_0
    invoke-virtual {p4}, Landroid/animation/ValueAnimator;->cancel()V

    .line 65
    return-void
.end method

.method private final f(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;)I
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [I

    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 7
    const/4 v1, 0x1

    .line 8
    aget v0, v0, v1

    .line 10
    iget p2, p2, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 12
    if-ne v0, p2, :cond_0

    .line 14
    sget-object p2, Lcom/lzf/easyfloat/utils/b;->a:Lcom/lzf/easyfloat/utils/b;

    .line 16
    invoke-virtual {p2, p1}, Lcom/lzf/easyfloat/utils/b;->q(Landroid/view/View;)I

    .line 19
    move-result p1

    .line 20
    return p1

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    return p1
.end method

.method private final g(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Ly7/b;)Lkotlin/Triple;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Landroid/view/WindowManager$LayoutParams;",
            "Landroid/view/WindowManager;",
            "Ly7/b;",
            ")",
            "Lkotlin/Triple<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 3
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 6
    invoke-interface {p3}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 9
    move-result-object p3

    .line 10
    invoke-virtual {p3, v0}, Landroid/view/Display;->getRectSize(Landroid/graphics/Rect;)V

    .line 13
    iget p3, p2, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 15
    iget v1, v0, Landroid/graphics/Rect;->right:I

    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    .line 20
    move-result v2

    .line 21
    add-int/2addr v2, p3

    .line 22
    sub-int/2addr v1, v2

    .line 23
    iget v2, p2, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 25
    iget v3, v0, Landroid/graphics/Rect;->bottom:I

    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    .line 30
    move-result v4

    .line 31
    add-int/2addr v4, v2

    .line 32
    sub-int/2addr v3, v4

    .line 33
    invoke-static {p3, v1}, Ljava/lang/Math;->min(II)I

    .line 36
    move-result v4

    .line 37
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 40
    move-result v5

    .line 41
    sget-object v6, Lx7/c$a;->a:[I

    .line 43
    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    .line 46
    move-result p4

    .line 47
    aget p4, v6, p4

    .line 49
    const/4 v6, 0x0

    .line 50
    const/4 v7, 0x1

    .line 51
    packed-switch p4, :pswitch_data_0

    .line 54
    if-gt v4, v5, :cond_1

    .line 56
    iget p2, p2, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 58
    if-ge p3, v1, :cond_0

    .line 60
    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    .line 63
    move-result p1

    .line 64
    :goto_0
    neg-int p1, p1

    .line 65
    :goto_1
    move v6, v7

    .line 66
    goto :goto_5

    .line 67
    :cond_0
    iget p1, v0, Landroid/graphics/Rect;->right:I

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    iget p3, p2, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 72
    if-ge v2, v3, :cond_2

    .line 74
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    .line 77
    move-result p1

    .line 78
    :goto_2
    neg-int p1, p1

    .line 79
    :goto_3
    move p2, p3

    .line 80
    goto :goto_5

    .line 81
    :cond_2
    iget p4, v0, Landroid/graphics/Rect;->bottom:I

    .line 83
    invoke-direct {p0, p1, p2}, Lx7/c;->f(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;)I

    .line 86
    move-result p1

    .line 87
    :goto_4
    add-int/2addr p1, p4

    .line 88
    goto :goto_3

    .line 89
    :pswitch_0
    iget p3, p2, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 91
    if-ge v2, v3, :cond_3

    .line 93
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    .line 96
    move-result p1

    .line 97
    goto :goto_2

    .line 98
    :cond_3
    iget p4, v0, Landroid/graphics/Rect;->bottom:I

    .line 100
    invoke-direct {p0, p1, p2}, Lx7/c;->f(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;)I

    .line 103
    move-result p1

    .line 104
    goto :goto_4

    .line 105
    :pswitch_1
    iget p2, p2, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 107
    if-ge p3, v1, :cond_4

    .line 109
    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    .line 112
    move-result p1

    .line 113
    goto :goto_0

    .line 114
    :cond_4
    iget p1, v0, Landroid/graphics/Rect;->right:I

    .line 116
    goto :goto_1

    .line 117
    :pswitch_2
    iget p3, p2, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 119
    iget p4, v0, Landroid/graphics/Rect;->bottom:I

    .line 121
    invoke-direct {p0, p1, p2}, Lx7/c;->f(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;)I

    .line 124
    move-result p1

    .line 125
    goto :goto_4

    .line 126
    :pswitch_3
    iget p2, p2, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 128
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    .line 131
    move-result p1

    .line 132
    neg-int p1, p1

    .line 133
    goto :goto_5

    .line 134
    :pswitch_4
    iget p2, p2, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 136
    iget p1, v0, Landroid/graphics/Rect;->right:I

    .line 138
    goto :goto_1

    .line 139
    :pswitch_5
    iget p2, p2, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 141
    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    .line 144
    move-result p1

    .line 145
    goto :goto_0

    .line 146
    :goto_5
    new-instance p3, Lkotlin/Triple;

    .line 148
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 151
    move-result-object p1

    .line 152
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 155
    move-result-object p2

    .line 156
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 159
    move-result-object p4

    .line 160
    invoke-direct {p3, p1, p2, p4}, Lkotlin/Triple;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 163
    return-object p3

    .line 51
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public a(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Ly7/b;)Landroid/animation/Animator;
    .locals 7
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/view/WindowManager$LayoutParams;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroid/view/WindowManager;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ly7/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "view"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "params"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "windowManager"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "sidePattern"

    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    const/4 v6, 0x1

    .line 22
    move-object v1, p0

    .line 23
    move-object v2, p1

    .line 24
    move-object v3, p2

    .line 25
    move-object v4, p3

    .line 26
    move-object v5, p4

    .line 27
    invoke-direct/range {v1 .. v6}, Lx7/c;->d(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Ly7/b;Z)Landroid/animation/Animator;

    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public b(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Ly7/b;)Landroid/animation/Animator;
    .locals 7
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/view/WindowManager$LayoutParams;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroid/view/WindowManager;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ly7/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "view"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "params"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "windowManager"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "sidePattern"

    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    const/4 v6, 0x0

    .line 22
    move-object v1, p0

    .line 23
    move-object v2, p1

    .line 24
    move-object v3, p2

    .line 25
    move-object v4, p3

    .line 26
    move-object v5, p4

    .line 27
    invoke-direct/range {v1 .. v6}, Lx7/c;->d(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Ly7/b;Z)Landroid/animation/Animator;

    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method
