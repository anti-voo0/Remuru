.class final Landroidx/fragment/app/i1$c;
.super Landroidx/fragment/app/i1$d;
.source "SpecialEffectsController.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/i1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0006\u0008\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\nH\u0010\u00a2\u0006\u0004\u0008\r\u0010\u000cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/fragment/app/i1$c;",
        "Landroidx/fragment/app/i1$d;",
        "Landroidx/fragment/app/i1$d$b;",
        "finalState",
        "Landroidx/fragment/app/i1$d$a;",
        "lifecycleImpact",
        "Landroidx/fragment/app/s0;",
        "fragmentStateManager",
        "<init>",
        "(Landroidx/fragment/app/i1$d$b;Landroidx/fragment/app/i1$d$a;Landroidx/fragment/app/s0;)V",
        "",
        "p",
        "()V",
        "d",
        "l",
        "Landroidx/fragment/app/s0;",
        "fragment_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final l:Landroidx/fragment/app/s0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/fragment/app/i1$d$b;Landroidx/fragment/app/i1$d$a;Landroidx/fragment/app/s0;)V
    .locals 2
    .param p1    # Landroidx/fragment/app/i1$d$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/fragment/app/i1$d$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/fragment/app/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "finalState"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "lifecycleImpact"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "fragmentStateManager"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-virtual {p3}, Landroidx/fragment/app/s0;->k()Landroidx/fragment/app/Fragment;

    .line 19
    move-result-object v0

    .line 20
    const-string v1, "fragmentStateManager.fragment"

    .line 22
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    invoke-direct {p0, p1, p2, v0}, Landroidx/fragment/app/i1$d;-><init>(Landroidx/fragment/app/i1$d$b;Landroidx/fragment/app/i1$d$a;Landroidx/fragment/app/Fragment;)V

    .line 28
    iput-object p3, p0, Landroidx/fragment/app/i1$c;->l:Landroidx/fragment/app/s0;

    .line 30
    return-void
.end method


# virtual methods
.method public d()V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/fragment/app/i1$d;->d()V

    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/i1$d;->h()Landroidx/fragment/app/Fragment;

    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    iput-boolean v1, v0, Landroidx/fragment/app/Fragment;->mTransitioning:Z

    .line 11
    iget-object v0, p0, Landroidx/fragment/app/i1$c;->l:Landroidx/fragment/app/s0;

    .line 13
    invoke-virtual {v0}, Landroidx/fragment/app/s0;->m()V

    .line 16
    return-void
.end method

.method public p()V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/i1$d;->n()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto/16 :goto_0

    .line 9
    :cond_0
    invoke-super {p0}, Landroidx/fragment/app/i1$d;->p()V

    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/i1$d;->i()Landroidx/fragment/app/i1$d$a;

    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Landroidx/fragment/app/i1$d$a;->ADDING:Landroidx/fragment/app/i1$d$a;

    .line 18
    const-string v2, "fragmentStateManager.fragment"

    .line 20
    const/4 v3, 0x2

    .line 21
    if-ne v0, v1, :cond_6

    .line 23
    iget-object v0, p0, Landroidx/fragment/app/i1$c;->l:Landroidx/fragment/app/s0;

    .line 25
    invoke-virtual {v0}, Landroidx/fragment/app/s0;->k()Landroidx/fragment/app/Fragment;

    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    iget-object v1, v0, Landroidx/fragment/app/Fragment;->mView:Landroid/view/View;

    .line 34
    invoke-virtual {v1}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_1

    .line 40
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->setFocusedView(Landroid/view/View;)V

    .line 43
    invoke-static {v3}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_1

    .line 49
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 52
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->toString()Ljava/lang/String;

    .line 55
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/i1$d;->h()Landroidx/fragment/app/Fragment;

    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->requireView()Landroid/view/View;

    .line 62
    move-result-object v1

    .line 63
    const-string v2, "this.fragment.requireView()"

    .line 65
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 71
    move-result-object v2

    .line 72
    const/4 v4, 0x0

    .line 73
    if-nez v2, :cond_3

    .line 75
    invoke-static {v3}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_2

    .line 81
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->toString()Ljava/lang/String;

    .line 84
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 87
    :cond_2
    iget-object v2, p0, Landroidx/fragment/app/i1$c;->l:Landroidx/fragment/app/s0;

    .line 89
    invoke-virtual {v2}, Landroidx/fragment/app/s0;->b()V

    .line 92
    invoke-virtual {v1, v4}, Landroid/view/View;->setAlpha(F)V

    .line 95
    :cond_3
    invoke-virtual {v1}, Landroid/view/View;->getAlpha()F

    .line 98
    move-result v2

    .line 99
    cmpg-float v2, v2, v4

    .line 101
    if-nez v2, :cond_5

    .line 103
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 106
    move-result v2

    .line 107
    if-nez v2, :cond_5

    .line 109
    invoke-static {v3}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_4

    .line 115
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 118
    :cond_4
    const/4 v2, 0x4

    .line 119
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 122
    :cond_5
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getPostOnViewCreatedAlpha()F

    .line 125
    move-result v2

    .line 126
    invoke-virtual {v1, v2}, Landroid/view/View;->setAlpha(F)V

    .line 129
    invoke-static {v3}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 132
    move-result v1

    .line 133
    if-eqz v1, :cond_8

    .line 135
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getPostOnViewCreatedAlpha()F

    .line 138
    return-void

    .line 139
    :cond_6
    invoke-virtual {p0}, Landroidx/fragment/app/i1$d;->i()Landroidx/fragment/app/i1$d$a;

    .line 142
    move-result-object v0

    .line 143
    sget-object v1, Landroidx/fragment/app/i1$d$a;->REMOVING:Landroidx/fragment/app/i1$d$a;

    .line 145
    if-ne v0, v1, :cond_8

    .line 147
    iget-object v0, p0, Landroidx/fragment/app/i1$c;->l:Landroidx/fragment/app/s0;

    .line 149
    invoke-virtual {v0}, Landroidx/fragment/app/s0;->k()Landroidx/fragment/app/Fragment;

    .line 152
    move-result-object v0

    .line 153
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireView()Landroid/view/View;

    .line 159
    move-result-object v1

    .line 160
    const-string v2, "fragment.requireView()"

    .line 162
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    invoke-static {v3}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 168
    move-result v2

    .line 169
    if-eqz v2, :cond_7

    .line 171
    invoke-virtual {v1}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 174
    move-result-object v2

    .line 175
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 178
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 181
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->toString()Ljava/lang/String;

    .line 184
    :cond_7
    invoke-virtual {v1}, Landroid/view/View;->clearFocus()V

    .line 187
    :cond_8
    :goto_0
    return-void
.end method
