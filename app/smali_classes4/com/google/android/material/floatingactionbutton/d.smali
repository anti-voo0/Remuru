.class public final synthetic Lcom/google/android/material/floatingactionbutton/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:Lcom/google/android/material/floatingactionbutton/e;

.field public final synthetic b:F

.field public final synthetic c:F

.field public final synthetic d:F

.field public final synthetic e:F

.field public final synthetic f:F

.field public final synthetic g:F

.field public final synthetic h:F

.field public final synthetic i:Landroid/graphics/Matrix;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/floatingactionbutton/e;FFFFFFFLandroid/graphics/Matrix;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/floatingactionbutton/d;->a:Lcom/google/android/material/floatingactionbutton/e;

    .line 6
    iput p2, p0, Lcom/google/android/material/floatingactionbutton/d;->b:F

    .line 8
    iput p3, p0, Lcom/google/android/material/floatingactionbutton/d;->c:F

    .line 10
    iput p4, p0, Lcom/google/android/material/floatingactionbutton/d;->d:F

    .line 12
    iput p5, p0, Lcom/google/android/material/floatingactionbutton/d;->e:F

    .line 14
    iput p6, p0, Lcom/google/android/material/floatingactionbutton/d;->f:F

    .line 16
    iput p7, p0, Lcom/google/android/material/floatingactionbutton/d;->g:F

    .line 18
    iput p8, p0, Lcom/google/android/material/floatingactionbutton/d;->h:F

    .line 20
    iput-object p9, p0, Lcom/google/android/material/floatingactionbutton/d;->i:Landroid/graphics/Matrix;

    .line 22
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/d;->a:Lcom/google/android/material/floatingactionbutton/e;

    .line 3
    iget v1, p0, Lcom/google/android/material/floatingactionbutton/d;->b:F

    .line 5
    iget v2, p0, Lcom/google/android/material/floatingactionbutton/d;->c:F

    .line 7
    iget v3, p0, Lcom/google/android/material/floatingactionbutton/d;->d:F

    .line 9
    iget v4, p0, Lcom/google/android/material/floatingactionbutton/d;->e:F

    .line 11
    iget v5, p0, Lcom/google/android/material/floatingactionbutton/d;->f:F

    .line 13
    iget v6, p0, Lcom/google/android/material/floatingactionbutton/d;->g:F

    .line 15
    iget v7, p0, Lcom/google/android/material/floatingactionbutton/d;->h:F

    .line 17
    iget-object v8, p0, Lcom/google/android/material/floatingactionbutton/d;->i:Landroid/graphics/Matrix;

    .line 19
    move-object v9, p1

    .line 20
    invoke-static/range {v0 .. v9}, Lcom/google/android/material/floatingactionbutton/e;->a(Lcom/google/android/material/floatingactionbutton/e;FFFFFFFLandroid/graphics/Matrix;Landroid/animation/ValueAnimator;)V

    .line 23
    return-void
.end method
