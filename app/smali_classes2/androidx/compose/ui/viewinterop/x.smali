.class final Landroidx/compose/ui/viewinterop/x;
.super Landroidx/compose/ui/g0$d;
.source "FocusGroupNode.android.kt"

# interfaces
.implements Landroidx/compose/ui/focus/g0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "Landroidx/compose/ui/viewinterop/x;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/focus/g0;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/focus/c0;",
        "focusProperties",
        "",
        "u9",
        "(Landroidx/compose/ui/focus/c0;)V",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public u9(Landroidx/compose/ui/focus/c0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/focus/c0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/viewinterop/r;->c(Landroidx/compose/ui/g0$d;)Landroid/view/View;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    invoke-static {p0}, Landroidx/compose/ui/viewinterop/r;->c(Landroidx/compose/ui/g0$d;)Landroid/view/View;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Landroid/view/View;->hasFocusable()Z

    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 25
    const/4 v1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v1, 0x0

    .line 28
    :goto_0
    invoke-interface {p1, v1}, Landroidx/compose/ui/focus/c0;->M(Z)V

    .line 31
    invoke-virtual {v0}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 34
    move-result-object v1

    .line 35
    if-eqz v1, :cond_1

    .line 37
    invoke-static {v1, v0}, Landroidx/compose/ui/focus/p;->a(Landroid/view/View;Landroid/view/View;)Lo0/j;

    .line 40
    move-result-object v0

    .line 41
    invoke-interface {p1, v0}, Landroidx/compose/ui/focus/c0;->O(Lo0/j;)V

    .line 44
    :cond_1
    return-void
.end method
