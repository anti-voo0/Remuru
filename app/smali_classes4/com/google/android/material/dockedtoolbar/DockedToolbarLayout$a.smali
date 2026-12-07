.class Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout$a;
.super Ljava/lang/Object;
.source "DockedToolbarLayout.java"

# interfaces
.implements Lcom/google/android/material/internal/g0$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;


# direct methods
.method constructor <init>(Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout$a;->a:Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Landroidx/core/view/o3;Lcom/google/android/material/internal/g0$f;)Landroidx/core/view/o3;
    .locals 7
    .param p2    # Landroidx/core/view/o3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/internal/g0$f;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout$a;->a:Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;->a(Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;)Ljava/lang/Boolean;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout$a;->a:Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;

    .line 11
    invoke-static {v0}, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;->b(Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;)Ljava/lang/Boolean;

    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p0, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout$a;->a:Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;

    .line 19
    invoke-static {v0}, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;->a(Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;)Ljava/lang/Boolean;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_0

    .line 29
    iget-object v0, p0, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout$a;->a:Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;

    .line 31
    invoke-static {v0}, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;->b(Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;)Ljava/lang/Boolean;

    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_0

    .line 41
    return-object p2

    .line 42
    :cond_0
    const/16 v0, 0x28f

    .line 44
    invoke-virtual {p2, v0}, Landroidx/core/view/o3;->f(I)Landroidx/core/graphics/m;

    .line 47
    move-result-object v0

    .line 48
    iget v1, v0, Landroidx/core/graphics/m;->d:I

    .line 50
    iget v0, v0, Landroidx/core/graphics/m;->b:I

    .line 52
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 55
    move-result-object v2

    .line 56
    iget-object v3, p0, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout$a;->a:Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;

    .line 58
    const/16 v4, 0x30

    .line 60
    invoke-static {v3, v2, v4}, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;->c(Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;Landroid/view/ViewGroup$LayoutParams;I)Z

    .line 63
    move-result v3

    .line 64
    const/4 v4, 0x0

    .line 65
    if-eqz v3, :cond_1

    .line 67
    iget-object v3, p0, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout$a;->a:Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;

    .line 69
    invoke-static {v3}, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;->a(Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;)Ljava/lang/Boolean;

    .line 72
    move-result-object v3

    .line 73
    if-nez v3, :cond_1

    .line 75
    iget-object v3, p0, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout$a;->a:Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;

    .line 77
    invoke-virtual {v3}, Landroid/view/View;->getFitsSystemWindows()Z

    .line 80
    move-result v3

    .line 81
    if-eqz v3, :cond_1

    .line 83
    move v3, v0

    .line 84
    goto :goto_0

    .line 85
    :cond_1
    move v3, v4

    .line 86
    :goto_0
    iget-object v5, p0, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout$a;->a:Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;

    .line 88
    const/16 v6, 0x50

    .line 90
    invoke-static {v5, v2, v6}, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;->c(Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;Landroid/view/ViewGroup$LayoutParams;I)Z

    .line 93
    move-result v2

    .line 94
    if-eqz v2, :cond_2

    .line 96
    iget-object v2, p0, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout$a;->a:Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;

    .line 98
    invoke-static {v2}, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;->b(Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;)Ljava/lang/Boolean;

    .line 101
    move-result-object v2

    .line 102
    if-nez v2, :cond_2

    .line 104
    iget-object v2, p0, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout$a;->a:Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;

    .line 106
    invoke-virtual {v2}, Landroid/view/View;->getFitsSystemWindows()Z

    .line 109
    move-result v2

    .line 110
    if-eqz v2, :cond_2

    .line 112
    move v2, v1

    .line 113
    goto :goto_1

    .line 114
    :cond_2
    move v2, v4

    .line 115
    :goto_1
    iget-object v5, p0, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout$a;->a:Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;

    .line 117
    invoke-static {v5}, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;->b(Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;)Ljava/lang/Boolean;

    .line 120
    move-result-object v5

    .line 121
    if-eqz v5, :cond_4

    .line 123
    iget-object v2, p0, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout$a;->a:Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;

    .line 125
    invoke-static {v2}, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;->b(Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;)Ljava/lang/Boolean;

    .line 128
    move-result-object v2

    .line 129
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 132
    move-result v2

    .line 133
    if-eqz v2, :cond_3

    .line 135
    goto :goto_2

    .line 136
    :cond_3
    move v1, v4

    .line 137
    :goto_2
    move v2, v1

    .line 138
    :cond_4
    iget-object v1, p0, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout$a;->a:Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;

    .line 140
    invoke-static {v1}, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;->a(Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;)Ljava/lang/Boolean;

    .line 143
    move-result-object v1

    .line 144
    if-eqz v1, :cond_6

    .line 146
    iget-object v1, p0, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout$a;->a:Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;

    .line 148
    invoke-static {v1}, Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;->a(Lcom/google/android/material/dockedtoolbar/DockedToolbarLayout;)Ljava/lang/Boolean;

    .line 151
    move-result-object v1

    .line 152
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 155
    move-result v1

    .line 156
    if-eqz v1, :cond_5

    .line 158
    goto :goto_3

    .line 159
    :cond_5
    move v0, v4

    .line 160
    :goto_3
    move v3, v0

    .line 161
    :cond_6
    iget v0, p3, Lcom/google/android/material/internal/g0$f;->b:I

    .line 163
    add-int/2addr v0, v3

    .line 164
    iput v0, p3, Lcom/google/android/material/internal/g0$f;->b:I

    .line 166
    iget v0, p3, Lcom/google/android/material/internal/g0$f;->d:I

    .line 168
    add-int/2addr v0, v2

    .line 169
    iput v0, p3, Lcom/google/android/material/internal/g0$f;->d:I

    .line 171
    invoke-virtual {p3, p1}, Lcom/google/android/material/internal/g0$f;->a(Landroid/view/View;)V

    .line 174
    return-object p2
.end method
