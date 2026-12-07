.class Lcom/google/android/material/bottomsheet/c$c;
.super Landroidx/core/view/a;
.source "BottomSheetDialog.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/bottomsheet/c;->I(ILandroid/view/View;Landroid/view/ViewGroup$LayoutParams;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/bottomsheet/c;


# direct methods
.method constructor <init>(Lcom/google/android/material/bottomsheet/c;)V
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
    iput-object p1, p0, Lcom/google/android/material/bottomsheet/c$c;->a:Lcom/google/android/material/bottomsheet/c;

    .line 3
    invoke-direct {p0}, Landroidx/core/view/a;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/b0;)V
    .locals 0
    .param p2    # Landroidx/core/view/accessibility/b0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/core/view/a;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/b0;)V

    .line 4
    iget-object p1, p0, Lcom/google/android/material/bottomsheet/c$c;->a:Lcom/google/android/material/bottomsheet/c;

    .line 6
    iget-boolean p1, p1, Lcom/google/android/material/bottomsheet/c;->m:Z

    .line 8
    if-eqz p1, :cond_0

    .line 10
    const/high16 p1, 0x100000

    .line 12
    invoke-virtual {p2, p1}, Landroidx/core/view/accessibility/b0;->a(I)V

    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-virtual {p2, p1}, Landroidx/core/view/accessibility/b0;->s1(Z)V

    .line 19
    return-void

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    invoke-virtual {p2, p1}, Landroidx/core/view/accessibility/b0;->s1(Z)V

    .line 24
    return-void
.end method

.method public performAccessibilityAction(Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 2

    .prologue
    .line 1
    const/high16 v0, 0x100000

    .line 3
    if-ne p2, v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/c$c;->a:Lcom/google/android/material/bottomsheet/c;

    .line 7
    iget-boolean v1, v0, Lcom/google/android/material/bottomsheet/c;->m:Z

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-virtual {v0}, Lcom/google/android/material/bottomsheet/c;->cancel()V

    .line 14
    const/4 p1, 0x1

    .line 15
    return p1

    .line 16
    :cond_0
    invoke-super {p0, p1, p2, p3}, Landroidx/core/view/a;->performAccessibilityAction(Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 19
    move-result p1

    .line 20
    return p1
.end method
