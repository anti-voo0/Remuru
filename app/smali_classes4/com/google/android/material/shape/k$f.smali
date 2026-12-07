.class Lcom/google/android/material/shape/k$f;
.super Landroidx/dynamicanimation/animation/j;
.source "MaterialShapeDrawable.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/shape/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "f"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/dynamicanimation/animation/j<",
        "Lcom/google/android/material/shape/k;",
        ">;"
    }
.end annotation


# instance fields
.field private final b:I


# direct methods
.method constructor <init>(I)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "cornerSizeAtIndex"

    .line 3
    invoke-static {v0, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 10
    iput p1, p0, Lcom/google/android/material/shape/k$f;->b:I

    .line 12
    return-void
.end method


# virtual methods
.method public bridge synthetic b(Ljava/lang/Object;)F
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/google/android/material/shape/k;

    .line 3
    invoke-virtual {p0, p1}, Lcom/google/android/material/shape/k$f;->d(Lcom/google/android/material/shape/k;)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;F)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/google/android/material/shape/k;

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/shape/k$f;->e(Lcom/google/android/material/shape/k;F)V

    .line 6
    return-void
.end method

.method public d(Lcom/google/android/material/shape/k;)F
    .locals 1
    .param p1    # Lcom/google/android/material/shape/k;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/android/material/shape/k;->g(Lcom/google/android/material/shape/k;)[F

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {p1}, Lcom/google/android/material/shape/k;->g(Lcom/google/android/material/shape/k;)[F

    .line 10
    move-result-object p1

    .line 11
    iget v0, p0, Lcom/google/android/material/shape/k$f;->b:I

    .line 13
    aget p1, p1, v0

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public e(Lcom/google/android/material/shape/k;F)V
    .locals 2
    .param p1    # Lcom/google/android/material/shape/k;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/android/material/shape/k;->g(Lcom/google/android/material/shape/k;)[F

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-static {p1}, Lcom/google/android/material/shape/k;->g(Lcom/google/android/material/shape/k;)[F

    .line 10
    move-result-object v0

    .line 11
    iget v1, p0, Lcom/google/android/material/shape/k$f;->b:I

    .line 13
    aget v0, v0, v1

    .line 15
    cmpl-float v0, v0, p2

    .line 17
    if-eqz v0, :cond_1

    .line 19
    invoke-static {p1}, Lcom/google/android/material/shape/k;->g(Lcom/google/android/material/shape/k;)[F

    .line 22
    move-result-object v0

    .line 23
    iget v1, p0, Lcom/google/android/material/shape/k$f;->b:I

    .line 25
    aput p2, v0, v1

    .line 27
    invoke-static {p1}, Lcom/google/android/material/shape/k;->h(Lcom/google/android/material/shape/k;)Lcom/google/android/material/shape/k$e;

    .line 30
    move-result-object p2

    .line 31
    if-eqz p2, :cond_0

    .line 33
    invoke-static {p1}, Lcom/google/android/material/shape/k;->h(Lcom/google/android/material/shape/k;)Lcom/google/android/material/shape/k$e;

    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p1}, Lcom/google/android/material/shape/k;->G()F

    .line 40
    move-result v0

    .line 41
    invoke-interface {p2, v0}, Lcom/google/android/material/shape/k$e;->a(F)V

    .line 44
    :cond_0
    invoke-virtual {p1}, Lcom/google/android/material/shape/k;->invalidateSelf()V

    .line 47
    :cond_1
    return-void
.end method
