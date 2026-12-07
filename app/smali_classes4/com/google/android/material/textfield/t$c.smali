.class Lcom/google/android/material/textfield/t$c;
.super Ljava/lang/Object;
.source "EndCompoundLayout.java"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/textfield/t;-><init>(Lcom/google/android/material/textfield/TextInputLayout;Landroidx/appcompat/widget/w1;)V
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
    iput-object p1, p0, Lcom/google/android/material/textfield/t$c;->a:Lcom/google/android/material/textfield/t;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/textfield/t$c;->a:Lcom/google/android/material/textfield/t;

    .line 3
    invoke-static {p1}, Lcom/google/android/material/textfield/t;->g(Lcom/google/android/material/textfield/t;)V

    .line 6
    return-void
.end method

.method public onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/textfield/t$c;->a:Lcom/google/android/material/textfield/t;

    .line 3
    invoke-static {p1}, Lcom/google/android/material/textfield/t;->h(Lcom/google/android/material/textfield/t;)V

    .line 6
    return-void
.end method
