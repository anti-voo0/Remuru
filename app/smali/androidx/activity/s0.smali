.class final Landroidx/activity/s0;
.super Landroidx/activity/r0;
.source "EdgeToEdge.kt"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x23
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J?\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0017\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Landroidx/activity/s0;",
        "Landroidx/activity/r0;",
        "<init>",
        "()V",
        "Landroidx/activity/u1;",
        "statusBarStyle",
        "navigationBarStyle",
        "Landroid/view/Window;",
        "window",
        "Landroid/view/View;",
        "view",
        "",
        "statusBarIsDark",
        "navigationBarIsDark",
        "",
        "b",
        "(Landroidx/activity/u1;Landroidx/activity/u1;Landroid/view/Window;Landroid/view/View;ZZ)V",
        "activity"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/activity/t0;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public b(Landroidx/activity/u1;Landroidx/activity/u1;Landroid/view/Window;Landroid/view/View;ZZ)V
    .locals 16
    .param p1    # Landroidx/activity/u1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/activity/u1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroid/view/Window;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/u;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move-object/from16 v1, p2

    .line 5
    move-object/from16 v2, p3

    .line 7
    move-object/from16 v3, p4

    .line 9
    move/from16 v4, p5

    .line 11
    move/from16 v5, p6

    .line 13
    const-string v6, "statusBarStyle"

    .line 15
    invoke-static {v0, v6}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    const-string v6, "navigationBarStyle"

    .line 20
    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    const-string v6, "window"

    .line 25
    invoke-static {v2, v6}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    const-string v6, "view"

    .line 30
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    const/4 v6, 0x0

    .line 34
    invoke-static {v2, v6}, Landroidx/core/view/q2;->c(Landroid/view/Window;Z)V

    .line 37
    invoke-virtual {v2}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 40
    move-result-object v7

    .line 41
    iget v8, v7, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 43
    and-int/lit16 v8, v8, 0x100

    .line 45
    const/4 v9, 0x1

    .line 46
    if-nez v8, :cond_0

    .line 48
    iget v8, v7, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 50
    const/4 v10, -0x2

    .line 51
    if-ne v8, v10, :cond_0

    .line 53
    iget v7, v7, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 55
    if-eq v7, v10, :cond_1

    .line 57
    :cond_0
    invoke-virtual {v2, v6}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 60
    invoke-virtual {v2, v6}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 63
    invoke-virtual {v0, v4}, Landroidx/activity/u1;->h(Z)I

    .line 66
    move-result v0

    .line 67
    invoke-virtual {v1, v5}, Landroidx/activity/u1;->h(Z)I

    .line 70
    move-result v7

    .line 71
    move-object v8, v3

    .line 72
    check-cast v8, Landroid/view/ViewGroup;

    .line 74
    new-instance v10, Landroidx/core/view/insets/ProtectionLayout;

    .line 76
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 79
    move-result-object v11

    .line 80
    new-instance v12, Landroidx/core/view/insets/a;

    .line 82
    const/4 v13, 0x2

    .line 83
    invoke-direct {v12, v13, v0}, Landroidx/core/view/insets/a;-><init>(II)V

    .line 86
    new-instance v0, Landroidx/core/view/insets/a;

    .line 88
    invoke-direct {v0, v9, v7}, Landroidx/core/view/insets/a;-><init>(II)V

    .line 91
    new-instance v13, Landroidx/core/view/insets/a;

    .line 93
    const/4 v14, 0x4

    .line 94
    invoke-direct {v13, v14, v7}, Landroidx/core/view/insets/a;-><init>(II)V

    .line 97
    new-instance v14, Landroidx/core/view/insets/a;

    .line 99
    const/16 v15, 0x8

    .line 101
    invoke-direct {v14, v15, v7}, Landroidx/core/view/insets/a;-><init>(II)V

    .line 104
    filled-new-array {v12, v0, v13, v14}, [Landroidx/core/view/insets/a;

    .line 107
    move-result-object v0

    .line 108
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 111
    move-result-object v0

    .line 112
    invoke-direct {v10, v11, v0}, Landroidx/core/view/insets/ProtectionLayout;-><init>(Landroid/content/Context;Ljava/util/List;)V

    .line 115
    invoke-virtual {v8, v10}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 118
    :cond_1
    invoke-virtual {v1}, Landroidx/activity/u1;->f()I

    .line 121
    move-result v0

    .line 122
    if-nez v0, :cond_2

    .line 124
    move v6, v9

    .line 125
    :cond_2
    invoke-static {v2, v6}, Landroidx/activity/p0;->a(Landroid/view/Window;Z)V

    .line 128
    new-instance v0, Landroidx/core/view/r4;

    .line 130
    invoke-direct {v0, v2, v3}, Landroidx/core/view/r4;-><init>(Landroid/view/Window;Landroid/view/View;)V

    .line 133
    xor-int/lit8 v1, v4, 0x1

    .line 135
    invoke-virtual {v0, v1}, Landroidx/core/view/r4;->i(Z)V

    .line 138
    xor-int/lit8 v1, v5, 0x1

    .line 140
    invoke-virtual {v0, v1}, Landroidx/core/view/r4;->h(Z)V

    .line 143
    return-void
.end method
