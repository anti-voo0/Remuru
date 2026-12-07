.class Lcom/google/android/material/progressindicator/f$a;
.super Landroid/animation/AnimatorListenerAdapter;
.source "CircularIndeterminateRetreatAnimatorDelegate.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/progressindicator/f;->t()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/progressindicator/f;


# direct methods
.method constructor <init>(Lcom/google/android/material/progressindicator/f;)V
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
    iput-object p1, p0, Lcom/google/android/material/progressindicator/f$a;->a:Lcom/google/android/material/progressindicator/f;

    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onAnimationRepeat(Landroid/animation/Animator;)V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationRepeat(Landroid/animation/Animator;)V

    .line 4
    iget-object p1, p0, Lcom/google/android/material/progressindicator/f$a;->a:Lcom/google/android/material/progressindicator/f;

    .line 6
    invoke-static {p1}, Lcom/google/android/material/progressindicator/f;->k(Lcom/google/android/material/progressindicator/f;)I

    .line 9
    move-result v0

    .line 10
    invoke-static {}, Lcom/google/android/material/progressindicator/f;->m()[I

    .line 13
    move-result-object v1

    .line 14
    array-length v1, v1

    .line 15
    add-int/2addr v0, v1

    .line 16
    iget-object v1, p0, Lcom/google/android/material/progressindicator/f$a;->a:Lcom/google/android/material/progressindicator/f;

    .line 18
    invoke-static {v1}, Lcom/google/android/material/progressindicator/f;->n(Lcom/google/android/material/progressindicator/f;)Lcom/google/android/material/progressindicator/c;

    .line 21
    move-result-object v1

    .line 22
    iget-object v1, v1, Lcom/google/android/material/progressindicator/c;->e:[I

    .line 24
    array-length v1, v1

    .line 25
    rem-int/2addr v0, v1

    .line 26
    invoke-static {p1, v0}, Lcom/google/android/material/progressindicator/f;->l(Lcom/google/android/material/progressindicator/f;I)I

    .line 29
    return-void
.end method
