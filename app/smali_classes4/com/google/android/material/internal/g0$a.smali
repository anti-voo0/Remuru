.class Lcom/google/android/material/internal/g0$a;
.super Ljava/lang/Object;
.source "ViewUtils.java"

# interfaces
.implements Lcom/google/android/material/internal/g0$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/internal/g0;->g(Landroid/view/View;Landroid/util/AttributeSet;IILcom/google/android/material/internal/g0$e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Z

.field final synthetic b:Z

.field final synthetic c:Z

.field final synthetic d:Lcom/google/android/material/internal/g0$e;


# direct methods
.method constructor <init>(ZZZLcom/google/android/material/internal/g0$e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/internal/g0$a;->a:Z

    .line 3
    iput-boolean p2, p0, Lcom/google/android/material/internal/g0$a;->b:Z

    .line 5
    iput-boolean p3, p0, Lcom/google/android/material/internal/g0$a;->c:Z

    .line 7
    iput-object p4, p0, Lcom/google/android/material/internal/g0$a;->d:Lcom/google/android/material/internal/g0$e;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Landroidx/core/view/o3;Lcom/google/android/material/internal/g0$f;)Landroidx/core/view/o3;
    .locals 3
    .param p2    # Landroidx/core/view/o3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/internal/g0$f;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/internal/g0$a;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget v0, p3, Lcom/google/android/material/internal/g0$f;->d:I

    .line 7
    invoke-virtual {p2}, Landroidx/core/view/o3;->o()I

    .line 10
    move-result v1

    .line 11
    add-int/2addr v1, v0

    .line 12
    iput v1, p3, Lcom/google/android/material/internal/g0$f;->d:I

    .line 14
    :cond_0
    invoke-static {p1}, Lcom/google/android/material/internal/g0;->s(Landroid/view/View;)Z

    .line 17
    move-result v0

    .line 18
    iget-boolean v1, p0, Lcom/google/android/material/internal/g0$a;->b:Z

    .line 20
    if-eqz v1, :cond_2

    .line 22
    if-eqz v0, :cond_1

    .line 24
    iget v1, p3, Lcom/google/android/material/internal/g0$f;->c:I

    .line 26
    invoke-virtual {p2}, Landroidx/core/view/o3;->p()I

    .line 29
    move-result v2

    .line 30
    add-int/2addr v2, v1

    .line 31
    iput v2, p3, Lcom/google/android/material/internal/g0$f;->c:I

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget v1, p3, Lcom/google/android/material/internal/g0$f;->a:I

    .line 36
    invoke-virtual {p2}, Landroidx/core/view/o3;->p()I

    .line 39
    move-result v2

    .line 40
    add-int/2addr v2, v1

    .line 41
    iput v2, p3, Lcom/google/android/material/internal/g0$f;->a:I

    .line 43
    :cond_2
    :goto_0
    iget-boolean v1, p0, Lcom/google/android/material/internal/g0$a;->c:Z

    .line 45
    if-eqz v1, :cond_4

    .line 47
    if-eqz v0, :cond_3

    .line 49
    iget v0, p3, Lcom/google/android/material/internal/g0$f;->a:I

    .line 51
    invoke-virtual {p2}, Landroidx/core/view/o3;->q()I

    .line 54
    move-result v1

    .line 55
    add-int/2addr v1, v0

    .line 56
    iput v1, p3, Lcom/google/android/material/internal/g0$f;->a:I

    .line 58
    goto :goto_1

    .line 59
    :cond_3
    iget v0, p3, Lcom/google/android/material/internal/g0$f;->c:I

    .line 61
    invoke-virtual {p2}, Landroidx/core/view/o3;->q()I

    .line 64
    move-result v1

    .line 65
    add-int/2addr v1, v0

    .line 66
    iput v1, p3, Lcom/google/android/material/internal/g0$f;->c:I

    .line 68
    :cond_4
    :goto_1
    invoke-virtual {p3, p1}, Lcom/google/android/material/internal/g0$f;->a(Landroid/view/View;)V

    .line 71
    iget-object v0, p0, Lcom/google/android/material/internal/g0$a;->d:Lcom/google/android/material/internal/g0$e;

    .line 73
    if-eqz v0, :cond_5

    .line 75
    invoke-interface {v0, p1, p2, p3}, Lcom/google/android/material/internal/g0$e;->a(Landroid/view/View;Landroidx/core/view/o3;Lcom/google/android/material/internal/g0$f;)Landroidx/core/view/o3;

    .line 78
    move-result-object p1

    .line 79
    return-object p1

    .line 80
    :cond_5
    return-object p2
.end method
