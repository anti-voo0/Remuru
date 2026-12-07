.class public final synthetic Lcom/google/android/material/search/k0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:Lcom/google/android/material/search/f0$g;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/search/f0$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/search/k0;->a:Lcom/google/android/material/search/f0$g;

    .line 6
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/k0;->a:Lcom/google/android/material/search/f0$g;

    .line 3
    invoke-static {v0, p1}, Lcom/google/android/material/search/f0$g;->g(Lcom/google/android/material/search/f0$g;Landroid/animation/ValueAnimator;)V

    .line 6
    return-void
.end method
