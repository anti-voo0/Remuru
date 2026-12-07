.class Lcom/google/android/material/focus/FocusRingDrawable$b;
.super Landroid/animation/AnimatorListenerAdapter;
.source "FocusRingDrawable.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/focus/FocusRingDrawable;->j()Landroid/animation/ObjectAnimator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/focus/FocusRingDrawable;


# direct methods
.method constructor <init>(Lcom/google/android/material/focus/FocusRingDrawable;)V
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
    iput-object p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$b;->a:Lcom/google/android/material/focus/FocusRingDrawable;

    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationCancel(Landroid/animation/Animator;)V

    .line 4
    iget-object p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$b;->a:Lcom/google/android/material/focus/FocusRingDrawable;

    .line 6
    const/high16 v0, 0x3f800000    # 1.0f

    .line 8
    invoke-static {p1, v0}, Lcom/google/android/material/focus/FocusRingDrawable;->b(Lcom/google/android/material/focus/FocusRingDrawable;F)F

    .line 11
    iget-object p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$b;->a:Lcom/google/android/material/focus/FocusRingDrawable;

    .line 13
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 16
    return-void
.end method
