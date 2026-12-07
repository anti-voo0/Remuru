.class Lcom/google/android/material/datepicker/j$j;
.super Landroidx/core/view/a;
.source "MaterialCalendar.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/datepicker/j;->u(Landroid/view/View;Lcom/google/android/material/datepicker/u;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/datepicker/j;


# direct methods
.method constructor <init>(Lcom/google/android/material/datepicker/j;)V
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
    iput-object p1, p0, Lcom/google/android/material/datepicker/j$j;->a:Lcom/google/android/material/datepicker/j;

    .line 3
    invoke-direct {p0}, Landroidx/core/view/a;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/b0;)V
    .locals 2
    .param p2    # Landroidx/core/view/accessibility/b0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/core/view/a;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/b0;)V

    .line 4
    iget-object p1, p0, Lcom/google/android/material/datepicker/j$j;->a:Lcom/google/android/material/datepicker/j;

    .line 6
    invoke-static {p1}, Lcom/google/android/material/datepicker/j;->q(Lcom/google/android/material/datepicker/j;)Landroid/view/View;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 16
    iget-object p1, p0, Lcom/google/android/material/datepicker/j$j;->a:Lcom/google/android/material/datepicker/j;

    .line 18
    sget v0, Lk5/a$m;->B1:I

    .line 20
    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 23
    move-result-object p1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/datepicker/j$j;->a:Lcom/google/android/material/datepicker/j;

    .line 27
    sget v0, Lk5/a$m;->y1:I

    .line 29
    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 32
    move-result-object p1

    .line 33
    :goto_0
    new-instance v0, Landroidx/core/view/accessibility/b0$a;

    .line 35
    const/16 v1, 0x10

    .line 37
    invoke-direct {v0, v1, p1}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    .line 40
    invoke-virtual {p2, v0}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 43
    return-void
.end method
