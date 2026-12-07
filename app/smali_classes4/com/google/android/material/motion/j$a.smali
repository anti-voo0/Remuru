.class Lcom/google/android/material/motion/j$a;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MaterialSideContainerBackHelper.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/motion/j;->h(Landroidx/activity/m;ILandroid/animation/Animator$AnimatorListener;Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Z

.field final synthetic b:I

.field final synthetic c:Lcom/google/android/material/motion/j;


# direct methods
.method constructor <init>(Lcom/google/android/material/motion/j;ZI)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/motion/j$a;->c:Lcom/google/android/material/motion/j;

    .line 3
    iput-boolean p2, p0, Lcom/google/android/material/motion/j$a;->a:Z

    .line 5
    iput p3, p0, Lcom/google/android/material/motion/j$a;->b:I

    .line 7
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 3

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/motion/j$a;->c:Lcom/google/android/material/motion/j;

    .line 3
    iget-object p1, p1, Lcom/google/android/material/motion/a;->b:Landroid/view/View;

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationX(F)V

    .line 9
    iget-object p1, p0, Lcom/google/android/material/motion/j$a;->c:Lcom/google/android/material/motion/j;

    .line 11
    iget-boolean v1, p0, Lcom/google/android/material/motion/j$a;->a:Z

    .line 13
    iget v2, p0, Lcom/google/android/material/motion/j$a;->b:I

    .line 15
    invoke-virtual {p1, v0, v1, v2}, Lcom/google/android/material/motion/j;->k(FZI)V

    .line 18
    return-void
.end method
