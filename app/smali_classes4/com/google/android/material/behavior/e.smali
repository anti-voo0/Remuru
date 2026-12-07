.class public final synthetic Lcom/google/android/material/behavior/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;


# instance fields
.field public final synthetic a:Lcom/google/android/material/behavior/HideViewOnScrollBehavior;

.field public final synthetic b:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/behavior/HideViewOnScrollBehavior;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/behavior/e;->a:Lcom/google/android/material/behavior/HideViewOnScrollBehavior;

    .line 6
    iput-object p2, p0, Lcom/google/android/material/behavior/e;->b:Landroid/view/View;

    .line 8
    return-void
.end method


# virtual methods
.method public final onTouchExplorationStateChanged(Z)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/behavior/e;->a:Lcom/google/android/material/behavior/HideViewOnScrollBehavior;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/behavior/e;->b:Landroid/view/View;

    .line 5
    invoke-static {v0, v1, p1}, Lcom/google/android/material/behavior/HideViewOnScrollBehavior;->N(Lcom/google/android/material/behavior/HideViewOnScrollBehavior;Landroid/view/View;Z)V

    .line 8
    return-void
.end method
