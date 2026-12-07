.class Lcom/google/android/material/badge/c$b;
.super Landroidx/core/view/a;
.source "BadgeUtils.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/badge/c;->c(Lcom/google/android/material/badge/a;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/view/View;

.field final synthetic b:Lcom/google/android/material/badge/a;


# direct methods
.method constructor <init>(Landroid/view/View$AccessibilityDelegate;Landroid/view/View;Lcom/google/android/material/badge/a;)V
    .locals 0

    .prologue
    .line 1
    iput-object p2, p0, Lcom/google/android/material/badge/c$b;->a:Landroid/view/View;

    .line 3
    iput-object p3, p0, Lcom/google/android/material/badge/c$b;->b:Lcom/google/android/material/badge/a;

    .line 5
    invoke-direct {p0, p1}, Landroidx/core/view/a;-><init>(Landroid/view/View$AccessibilityDelegate;)V

    .line 8
    return-void
.end method


# virtual methods
.method public onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/b0;)V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/core/view/a;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/b0;)V

    .line 4
    iget-object p1, p0, Lcom/google/android/material/badge/c$b;->a:Landroid/view/View;

    .line 6
    iget-object v0, p0, Lcom/google/android/material/badge/c$b;->b:Lcom/google/android/material/badge/a;

    .line 8
    invoke-static {p1, v0}, Lcom/google/android/material/badge/c;->b(Landroid/view/View;Lcom/google/android/material/badge/a;)Ljava/lang/CharSequence;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p2, p1}, Landroidx/core/view/accessibility/b0;->p1(Ljava/lang/CharSequence;)V

    .line 15
    return-void
.end method
