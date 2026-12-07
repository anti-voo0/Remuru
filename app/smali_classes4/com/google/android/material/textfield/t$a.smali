.class Lcom/google/android/material/textfield/t$a;
.super Lcom/google/android/material/internal/b0;
.source "EndCompoundLayout.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/textfield/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/textfield/t;


# direct methods
.method constructor <init>(Lcom/google/android/material/textfield/t;)V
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
    iput-object p1, p0, Lcom/google/android/material/textfield/t$a;->a:Lcom/google/android/material/textfield/t;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/t$a;->a:Lcom/google/android/material/textfield/t;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/textfield/t;->q()Lcom/google/android/material/textfield/u;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/google/android/material/textfield/u;->a(Landroid/text/Editable;)V

    .line 10
    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/t$a;->a:Lcom/google/android/material/textfield/t;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/textfield/t;->q()Lcom/google/android/material/textfield/u;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/google/android/material/textfield/u;->b(Ljava/lang/CharSequence;III)V

    .line 10
    return-void
.end method
