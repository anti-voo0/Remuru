.class public final synthetic Lcom/google/android/material/search/m0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:Lcom/google/android/material/search/f0$g;

.field public final synthetic b:Landroid/graphics/Rect;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/search/f0$g;Landroid/graphics/Rect;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/search/m0;->a:Lcom/google/android/material/search/f0$g;

    .line 6
    iput-object p2, p0, Lcom/google/android/material/search/m0;->b:Landroid/graphics/Rect;

    .line 8
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/m0;->a:Lcom/google/android/material/search/f0$g;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/search/m0;->b:Landroid/graphics/Rect;

    .line 5
    invoke-static {v0, v1, p1}, Lcom/google/android/material/search/f0$g;->h(Lcom/google/android/material/search/f0$g;Landroid/graphics/Rect;Landroid/animation/ValueAnimator;)V

    .line 8
    return-void
.end method
