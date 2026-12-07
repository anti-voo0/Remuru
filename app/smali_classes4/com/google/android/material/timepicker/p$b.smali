.class Lcom/google/android/material/timepicker/p$b;
.super Lcom/google/android/material/internal/b0;
.source "TimePickerTextInputPresenter.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/timepicker/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/timepicker/p;


# direct methods
.method constructor <init>(Lcom/google/android/material/timepicker/p;)V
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
    iput-object p1, p0, Lcom/google/android/material/timepicker/p$b;->a:Lcom/google/android/material/timepicker/p;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 2

    .prologue
    .line 1
    :try_start_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object p1, p0, Lcom/google/android/material/timepicker/p$b;->a:Lcom/google/android/material/timepicker/p;

    .line 9
    invoke-static {p1}, Lcom/google/android/material/timepicker/p;->g(Lcom/google/android/material/timepicker/p;)Lcom/google/android/material/timepicker/TimeModel;

    .line 12
    move-result-object p1

    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p1, v0}, Lcom/google/android/material/timepicker/TimeModel;->f(I)V

    .line 17
    iget-object p1, p0, Lcom/google/android/material/timepicker/p$b;->a:Lcom/google/android/material/timepicker/p;

    .line 19
    invoke-static {p1}, Lcom/google/android/material/timepicker/p;->k(Lcom/google/android/material/timepicker/p;)V

    .line 22
    return-void

    .line 23
    :cond_0
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 26
    move-result v0

    .line 27
    const/4 v1, 0x2

    .line 28
    if-le v0, v1, :cond_1

    .line 30
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 33
    move-result v0

    .line 34
    invoke-interface {p1, v1, v0}, Landroid/text/Editable;->delete(II)Landroid/text/Editable;

    .line 37
    iget-object p1, p0, Lcom/google/android/material/timepicker/p$b;->a:Lcom/google/android/material/timepicker/p;

    .line 39
    invoke-static {p1}, Lcom/google/android/material/timepicker/p;->l(Lcom/google/android/material/timepicker/p;)Landroid/widget/EditText;

    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p1, v0}, Lcom/google/android/material/timepicker/p;->G(Landroid/view/View;)V

    .line 46
    return-void

    .line 47
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 50
    move-result-object p1

    .line 51
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 54
    move-result p1

    .line 55
    iget-object v0, p0, Lcom/google/android/material/timepicker/p$b;->a:Lcom/google/android/material/timepicker/p;

    .line 57
    invoke-static {v0}, Lcom/google/android/material/timepicker/p;->g(Lcom/google/android/material/timepicker/p;)Lcom/google/android/material/timepicker/TimeModel;

    .line 60
    move-result-object v0

    .line 61
    iget v0, v0, Lcom/google/android/material/timepicker/TimeModel;->a:I

    .line 63
    if-nez v0, :cond_2

    .line 65
    const/16 v0, 0xc

    .line 67
    if-gt p1, v0, :cond_3

    .line 69
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/timepicker/p$b;->a:Lcom/google/android/material/timepicker/p;

    .line 71
    invoke-static {v0}, Lcom/google/android/material/timepicker/p;->g(Lcom/google/android/material/timepicker/p;)Lcom/google/android/material/timepicker/TimeModel;

    .line 74
    move-result-object v0

    .line 75
    iget v0, v0, Lcom/google/android/material/timepicker/TimeModel;->a:I

    .line 77
    const/4 v1, 0x1

    .line 78
    if-ne v0, v1, :cond_4

    .line 80
    const/16 v0, 0x17

    .line 82
    if-le p1, v0, :cond_4

    .line 84
    :cond_3
    iget-object v0, p0, Lcom/google/android/material/timepicker/p$b;->a:Lcom/google/android/material/timepicker/p;

    .line 86
    invoke-static {v0}, Lcom/google/android/material/timepicker/p;->m(Lcom/google/android/material/timepicker/p;)V

    .line 89
    goto :goto_0

    .line 90
    :cond_4
    iget-object v0, p0, Lcom/google/android/material/timepicker/p$b;->a:Lcom/google/android/material/timepicker/p;

    .line 92
    invoke-static {v0}, Lcom/google/android/material/timepicker/p;->k(Lcom/google/android/material/timepicker/p;)V

    .line 95
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/timepicker/p$b;->a:Lcom/google/android/material/timepicker/p;

    .line 97
    invoke-static {v0}, Lcom/google/android/material/timepicker/p;->g(Lcom/google/android/material/timepicker/p;)Lcom/google/android/material/timepicker/TimeModel;

    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v0, p1}, Lcom/google/android/material/timepicker/TimeModel;->f(I)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 104
    return-void

    .line 105
    :catch_0
    iget-object p1, p0, Lcom/google/android/material/timepicker/p$b;->a:Lcom/google/android/material/timepicker/p;

    .line 107
    invoke-static {p1}, Lcom/google/android/material/timepicker/p;->m(Lcom/google/android/material/timepicker/p;)V

    .line 110
    return-void
.end method
