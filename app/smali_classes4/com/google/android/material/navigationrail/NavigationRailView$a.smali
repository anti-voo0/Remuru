.class Lcom/google/android/material/navigationrail/NavigationRailView$a;
.super Ljava/lang/Object;
.source "NavigationRailView.java"

# interfaces
.implements Lcom/google/android/material/internal/g0$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/navigationrail/NavigationRailView;->K0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/navigationrail/NavigationRailView;


# direct methods
.method constructor <init>(Lcom/google/android/material/navigationrail/NavigationRailView;)V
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
    iput-object p1, p0, Lcom/google/android/material/navigationrail/NavigationRailView$a;->a:Lcom/google/android/material/navigationrail/NavigationRailView;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Landroidx/core/view/o3;Lcom/google/android/material/internal/g0$f;)Landroidx/core/view/o3;
    .locals 4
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
    const/16 v0, 0x207

    .line 3
    invoke-virtual {p2, v0}, Landroidx/core/view/o3;->f(I)Landroidx/core/graphics/m;

    .line 6
    move-result-object v0

    .line 7
    const/16 v1, 0x80

    .line 9
    invoke-virtual {p2, v1}, Landroidx/core/view/o3;->f(I)Landroidx/core/graphics/m;

    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Lcom/google/android/material/navigationrail/NavigationRailView$a;->a:Lcom/google/android/material/navigationrail/NavigationRailView;

    .line 15
    invoke-static {v2}, Lcom/google/android/material/navigationrail/NavigationRailView;->D0(Lcom/google/android/material/navigationrail/NavigationRailView;)Ljava/lang/Boolean;

    .line 18
    move-result-object v3

    .line 19
    invoke-static {v2, v3}, Lcom/google/android/material/navigationrail/NavigationRailView;->E0(Lcom/google/android/material/navigationrail/NavigationRailView;Ljava/lang/Boolean;)Z

    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 25
    iget v2, p3, Lcom/google/android/material/internal/g0$f;->b:I

    .line 27
    iget v3, v0, Landroidx/core/graphics/m;->b:I

    .line 29
    add-int/2addr v2, v3

    .line 30
    iput v2, p3, Lcom/google/android/material/internal/g0$f;->b:I

    .line 32
    :cond_0
    iget-object v2, p0, Lcom/google/android/material/navigationrail/NavigationRailView$a;->a:Lcom/google/android/material/navigationrail/NavigationRailView;

    .line 34
    invoke-static {v2}, Lcom/google/android/material/navigationrail/NavigationRailView;->F0(Lcom/google/android/material/navigationrail/NavigationRailView;)Ljava/lang/Boolean;

    .line 37
    move-result-object v3

    .line 38
    invoke-static {v2, v3}, Lcom/google/android/material/navigationrail/NavigationRailView;->E0(Lcom/google/android/material/navigationrail/NavigationRailView;Ljava/lang/Boolean;)Z

    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_1

    .line 44
    iget v2, p3, Lcom/google/android/material/internal/g0$f;->d:I

    .line 46
    iget v3, v0, Landroidx/core/graphics/m;->d:I

    .line 48
    add-int/2addr v2, v3

    .line 49
    iput v2, p3, Lcom/google/android/material/internal/g0$f;->d:I

    .line 51
    :cond_1
    iget-object v2, p0, Lcom/google/android/material/navigationrail/NavigationRailView$a;->a:Lcom/google/android/material/navigationrail/NavigationRailView;

    .line 53
    invoke-static {v2}, Lcom/google/android/material/navigationrail/NavigationRailView;->G0(Lcom/google/android/material/navigationrail/NavigationRailView;)Ljava/lang/Boolean;

    .line 56
    move-result-object v3

    .line 57
    invoke-static {v2, v3}, Lcom/google/android/material/navigationrail/NavigationRailView;->E0(Lcom/google/android/material/navigationrail/NavigationRailView;Ljava/lang/Boolean;)Z

    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_3

    .line 63
    invoke-static {p1}, Lcom/google/android/material/internal/g0;->s(Landroid/view/View;)Z

    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_2

    .line 69
    iget v2, p3, Lcom/google/android/material/internal/g0$f;->a:I

    .line 71
    iget v0, v0, Landroidx/core/graphics/m;->c:I

    .line 73
    iget v1, v1, Landroidx/core/graphics/m;->c:I

    .line 75
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 78
    move-result v0

    .line 79
    add-int/2addr v0, v2

    .line 80
    iput v0, p3, Lcom/google/android/material/internal/g0$f;->a:I

    .line 82
    goto :goto_0

    .line 83
    :cond_2
    iget v2, p3, Lcom/google/android/material/internal/g0$f;->a:I

    .line 85
    iget v0, v0, Landroidx/core/graphics/m;->a:I

    .line 87
    iget v1, v1, Landroidx/core/graphics/m;->a:I

    .line 89
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 92
    move-result v0

    .line 93
    add-int/2addr v0, v2

    .line 94
    iput v0, p3, Lcom/google/android/material/internal/g0$f;->a:I

    .line 96
    :cond_3
    :goto_0
    invoke-virtual {p3, p1}, Lcom/google/android/material/internal/g0$f;->a(Landroid/view/View;)V

    .line 99
    return-object p2
.end method
