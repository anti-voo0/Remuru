.class Lcom/google/android/material/button/MaterialButton$a;
.super Landroidx/dynamicanimation/animation/j;
.source "MaterialButton.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/button/MaterialButton;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/dynamicanimation/animation/j<",
        "Lcom/google/android/material/button/MaterialButton;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 4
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
    check-cast p1, Lcom/google/android/material/button/MaterialButton;

    .line 3
    invoke-virtual {p0, p1}, Lcom/google/android/material/button/MaterialButton$a;->d(Lcom/google/android/material/button/MaterialButton;)F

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
    check-cast p1, Lcom/google/android/material/button/MaterialButton;

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/button/MaterialButton$a;->e(Lcom/google/android/material/button/MaterialButton;F)V

    .line 6
    return-void
.end method

.method public d(Lcom/google/android/material/button/MaterialButton;)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/android/material/button/MaterialButton;->w(Lcom/google/android/material/button/MaterialButton;)F

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public e(Lcom/google/android/material/button/MaterialButton;F)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Lcom/google/android/material/button/MaterialButton;->x(Lcom/google/android/material/button/MaterialButton;F)V

    .line 4
    return-void
.end method
