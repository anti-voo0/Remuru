.class Lcom/google/android/material/animation/b$b;
.super Landroid/animation/AnimatorListenerAdapter;
.source "AnimationCoordinator.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/animation/b;->i()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/animation/b;


# direct methods
.method constructor <init>(Lcom/google/android/material/animation/b;)V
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
    iput-object p1, p0, Lcom/google/android/material/animation/b$b;->a:Lcom/google/android/material/animation/b;

    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/animation/b$b;->a:Lcom/google/android/material/animation/b;

    .line 3
    invoke-static {p1}, Lcom/google/android/material/animation/b;->a(Lcom/google/android/material/animation/b;)V

    .line 6
    return-void
.end method
