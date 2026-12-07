.class Lcom/google/android/material/textfield/g;
.super Lcom/google/android/material/textfield/u;
.source "CustomEndIconDelegate.java"


# direct methods
.method constructor <init>(Lcom/google/android/material/textfield/t;)V
    .locals 0
    .param p1    # Lcom/google/android/material/textfield/t;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/textfield/u;-><init>(Lcom/google/android/material/textfield/t;)V

    .line 4
    return-void
.end method


# virtual methods
.method s()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/u;->b:Lcom/google/android/material/textfield/t;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/google/android/material/textfield/t;->d0(Landroid/view/View$OnLongClickListener;)V

    .line 7
    return-void
.end method
