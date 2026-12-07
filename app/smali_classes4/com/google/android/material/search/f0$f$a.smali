.class Lcom/google/android/material/search/f0$f$a;
.super Landroidx/dynamicanimation/animation/j;
.source "SearchViewAnimationHelper.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/search/f0$f;->L()Landroidx/dynamicanimation/animation/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/dynamicanimation/animation/j<",
        "Landroid/view/View;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic b:Lcom/google/android/material/search/f0$f;


# direct methods
.method constructor <init>(Lcom/google/android/material/search/f0$f;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/search/f0$f$a;->b:Lcom/google/android/material/search/f0$f;

    .line 3
    invoke-direct {p0, p2}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic b(Ljava/lang/Object;)F
    .locals 0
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
    check-cast p1, Landroid/view/View;

    .line 3
    invoke-virtual {p0, p1}, Lcom/google/android/material/search/f0$f$a;->d(Landroid/view/View;)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;F)V
    .locals 0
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
    check-cast p1, Landroid/view/View;

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/search/f0$f$a;->e(Landroid/view/View;F)V

    .line 6
    return-void
.end method

.method public d(Landroid/view/View;)F
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 4
    move-result p1

    .line 5
    int-to-float p1, p1

    .line 6
    return p1
.end method

.method public e(Landroid/view/View;F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/f0$f$a;->b:Lcom/google/android/material/search/f0$f;

    .line 3
    float-to-int p2, p2

    .line 4
    invoke-static {v0, p1, p2}, Lcom/google/android/material/search/f0$f;->k(Lcom/google/android/material/search/f0$f;Landroid/view/View;I)V

    .line 7
    return-void
.end method
