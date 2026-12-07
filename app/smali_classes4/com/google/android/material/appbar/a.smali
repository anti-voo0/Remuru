.class public final synthetic Lcom/google/android/material/appbar/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:Lcom/google/android/material/appbar/AppBarLayout;

.field public final synthetic b:Landroid/content/res/ColorStateList;

.field public final synthetic c:Lcom/google/android/material/shape/k;

.field public final synthetic d:Ljava/lang/Integer;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/appbar/AppBarLayout;Landroid/content/res/ColorStateList;Lcom/google/android/material/shape/k;Ljava/lang/Integer;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/appbar/a;->a:Lcom/google/android/material/appbar/AppBarLayout;

    .line 6
    iput-object p2, p0, Lcom/google/android/material/appbar/a;->b:Landroid/content/res/ColorStateList;

    .line 8
    iput-object p3, p0, Lcom/google/android/material/appbar/a;->c:Lcom/google/android/material/shape/k;

    .line 10
    iput-object p4, p0, Lcom/google/android/material/appbar/a;->d:Ljava/lang/Integer;

    .line 12
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/appbar/a;->a:Lcom/google/android/material/appbar/AppBarLayout;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/appbar/a;->b:Landroid/content/res/ColorStateList;

    .line 5
    iget-object v2, p0, Lcom/google/android/material/appbar/a;->c:Lcom/google/android/material/shape/k;

    .line 7
    iget-object v3, p0, Lcom/google/android/material/appbar/a;->d:Ljava/lang/Integer;

    .line 9
    invoke-static {v0, v1, v2, v3, p1}, Lcom/google/android/material/appbar/AppBarLayout;->b(Lcom/google/android/material/appbar/AppBarLayout;Landroid/content/res/ColorStateList;Lcom/google/android/material/shape/k;Ljava/lang/Integer;Landroid/animation/ValueAnimator;)V

    .line 12
    return-void
.end method
