.class Lcom/google/android/material/listitem/ListItemLayout$c;
.super Landroid/view/View$AccessibilityDelegate;
.source "ListItemLayout.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/listitem/ListItemLayout;->u()Landroid/view/View$AccessibilityDelegate;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/listitem/ListItemLayout;


# direct methods
.method constructor <init>(Lcom/google/android/material/listitem/ListItemLayout;)V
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
    iput-object p1, p0, Lcom/google/android/material/listitem/ListItemLayout$c;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 3
    invoke-direct {p0}, Landroid/view/View$AccessibilityDelegate;-><init>()V

    .line 6
    return-void
.end method

.method private a(Landroid/view/View;Landroidx/core/view/accessibility/b0;)V
    .locals 4
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Landroid/view/ViewGroup;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    check-cast p1, Landroid/view/ViewGroup;

    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 11
    move-result v1

    .line 12
    if-ge v0, v1, :cond_1

    .line 14
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    move-result-object v1

    .line 18
    invoke-direct {p0, v1}, Lcom/google/android/material/listitem/ListItemLayout$c;->d(Landroid/view/View;)Z

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 24
    new-instance v2, Landroidx/core/view/accessibility/b0$a;

    .line 26
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 29
    move-result v3

    .line 30
    invoke-virtual {v1}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    .line 33
    move-result-object v1

    .line 34
    invoke-direct {v2, v3, v1}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    .line 37
    invoke-virtual {p2, v2}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 40
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    return-void
.end method

.method private b(Landroid/view/View;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method private c(Landroid/view/View;I)Z
    .locals 4
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Landroid/view/ViewGroup;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 6
    check-cast p1, Landroid/view/ViewGroup;

    .line 8
    move v0, v1

    .line 9
    :goto_0
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 12
    move-result v2

    .line 13
    if-ge v0, v2, :cond_1

    .line 15
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Landroid/view/View;->getId()I

    .line 22
    move-result v3

    .line 23
    if-ne v3, p2, :cond_0

    .line 25
    invoke-virtual {v2}, Landroid/view/View;->performClick()Z

    .line 28
    move-result p1

    .line 29
    return p1

    .line 30
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return v1
.end method

.method private d(Landroid/view/View;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->isClickable()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {p1}, Landroid/view/View;->isEnabled()Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_0

    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    return p1
.end method


# virtual methods
.method public onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 4
    invoke-static {p2}, Landroidx/core/view/accessibility/b0;->t2(Landroid/view/accessibility/AccessibilityNodeInfo;)Landroidx/core/view/accessibility/b0;

    .line 7
    move-result-object p1

    .line 8
    iget-object p2, p0, Lcom/google/android/material/listitem/ListItemLayout$c;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 10
    invoke-static {p2}, Lcom/google/android/material/listitem/ListItemLayout;->q(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 13
    move-result-object p2

    .line 14
    invoke-direct {p0, p2, p1}, Lcom/google/android/material/listitem/ListItemLayout$c;->a(Landroid/view/View;Landroidx/core/view/accessibility/b0;)V

    .line 17
    iget-object p2, p0, Lcom/google/android/material/listitem/ListItemLayout$c;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 19
    invoke-static {p2}, Lcom/google/android/material/listitem/ListItemLayout;->p(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 22
    move-result-object p2

    .line 23
    invoke-direct {p0, p2, p1}, Lcom/google/android/material/listitem/ListItemLayout$c;->a(Landroid/view/View;Landroidx/core/view/accessibility/b0;)V

    .line 26
    return-void
.end method

.method public performAccessibilityAction(Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout$c;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/listitem/ListItemLayout;->q(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0, p2}, Lcom/google/android/material/listitem/ListItemLayout$c;->c(Landroid/view/View;I)Z

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eqz v0, :cond_0

    .line 14
    return v1

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/listitem/ListItemLayout$c;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 17
    invoke-static {v0}, Lcom/google/android/material/listitem/ListItemLayout;->p(Lcom/google/android/material/listitem/ListItemLayout;)Landroid/view/View;

    .line 20
    move-result-object v0

    .line 21
    invoke-direct {p0, v0, p2}, Lcom/google/android/material/listitem/ListItemLayout$c;->c(Landroid/view/View;I)Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 27
    return v1

    .line 28
    :cond_1
    invoke-super {p0, p1, p2, p3}, Landroid/view/View$AccessibilityDelegate;->performAccessibilityAction(Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 31
    move-result p1

    .line 32
    return p1
.end method
