.class Lcom/google/android/material/datepicker/o$a;
.super Ljava/lang/Object;
.source "MaterialDatePicker.java"

# interfaces
.implements Landroidx/core/view/d1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/datepicker/o;->q(Landroid/view/Window;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:I

.field final synthetic b:Landroid/view/View;

.field final synthetic c:I

.field final synthetic d:I

.field final synthetic e:I

.field final synthetic f:Lcom/google/android/material/datepicker/o;


# direct methods
.method constructor <init>(Lcom/google/android/material/datepicker/o;ILandroid/view/View;III)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010,
            0x1010,
            0x1010,
            0x1010
        }
        names = {
            null,
            null,
            null,
            null,
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/datepicker/o$a;->f:Lcom/google/android/material/datepicker/o;

    .line 3
    iput p2, p0, Lcom/google/android/material/datepicker/o$a;->a:I

    .line 5
    iput-object p3, p0, Lcom/google/android/material/datepicker/o$a;->b:Landroid/view/View;

    .line 7
    iput p4, p0, Lcom/google/android/material/datepicker/o$a;->c:I

    .line 9
    iput p5, p0, Lcom/google/android/material/datepicker/o$a;->d:I

    .line 11
    iput p6, p0, Lcom/google/android/material/datepicker/o$a;->e:I

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    return-void
.end method


# virtual methods
.method public onApplyWindowInsets(Landroid/view/View;Landroidx/core/view/o3;)Landroidx/core/view/o3;
    .locals 4

    .prologue
    .line 1
    const/16 p1, 0x207

    .line 3
    invoke-virtual {p2, p1}, Landroidx/core/view/o3;->f(I)Landroidx/core/graphics/m;

    .line 6
    move-result-object p1

    .line 7
    iget v0, p0, Lcom/google/android/material/datepicker/o$a;->a:I

    .line 9
    if-ltz v0, :cond_0

    .line 11
    iget-object v0, p0, Lcom/google/android/material/datepicker/o$a;->b:Landroid/view/View;

    .line 13
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 16
    move-result-object v0

    .line 17
    iget v1, p0, Lcom/google/android/material/datepicker/o$a;->a:I

    .line 19
    iget v2, p1, Landroidx/core/graphics/m;->b:I

    .line 21
    add-int/2addr v1, v2

    .line 22
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 24
    iget-object v0, p0, Lcom/google/android/material/datepicker/o$a;->b:Landroid/view/View;

    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 33
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/datepicker/o$a;->b:Landroid/view/View;

    .line 35
    iget v1, p0, Lcom/google/android/material/datepicker/o$a;->c:I

    .line 37
    iget v2, p1, Landroidx/core/graphics/m;->a:I

    .line 39
    add-int/2addr v1, v2

    .line 40
    iget v2, p0, Lcom/google/android/material/datepicker/o$a;->d:I

    .line 42
    iget v3, p1, Landroidx/core/graphics/m;->b:I

    .line 44
    add-int/2addr v2, v3

    .line 45
    iget v3, p0, Lcom/google/android/material/datepicker/o$a;->e:I

    .line 47
    iget p1, p1, Landroidx/core/graphics/m;->c:I

    .line 49
    add-int/2addr v3, p1

    .line 50
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 53
    move-result p1

    .line 54
    invoke-virtual {v0, v1, v2, v3, p1}, Landroid/view/View;->setPadding(IIII)V

    .line 57
    return-object p2
.end method
