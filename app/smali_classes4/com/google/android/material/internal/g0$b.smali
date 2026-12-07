.class Lcom/google/android/material/internal/g0$b;
.super Ljava/lang/Object;
.source "ViewUtils.java"

# interfaces
.implements Landroidx/core/view/d1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/internal/g0;->h(Landroid/view/View;Lcom/google/android/material/internal/g0$e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/internal/g0$e;

.field final synthetic b:Lcom/google/android/material/internal/g0$f;


# direct methods
.method constructor <init>(Lcom/google/android/material/internal/g0$e;Lcom/google/android/material/internal/g0$f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/internal/g0$b;->a:Lcom/google/android/material/internal/g0$e;

    .line 3
    iput-object p2, p0, Lcom/google/android/material/internal/g0$b;->b:Lcom/google/android/material/internal/g0$f;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public onApplyWindowInsets(Landroid/view/View;Landroidx/core/view/o3;)Landroidx/core/view/o3;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/g0$b;->a:Lcom/google/android/material/internal/g0$e;

    .line 3
    new-instance v1, Lcom/google/android/material/internal/g0$f;

    .line 5
    iget-object v2, p0, Lcom/google/android/material/internal/g0$b;->b:Lcom/google/android/material/internal/g0$f;

    .line 7
    invoke-direct {v1, v2}, Lcom/google/android/material/internal/g0$f;-><init>(Lcom/google/android/material/internal/g0$f;)V

    .line 10
    invoke-interface {v0, p1, p2, v1}, Lcom/google/android/material/internal/g0$e;->a(Landroid/view/View;Landroidx/core/view/o3;Lcom/google/android/material/internal/g0$f;)Landroidx/core/view/o3;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method
