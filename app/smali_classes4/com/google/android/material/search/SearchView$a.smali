.class Lcom/google/android/material/search/SearchView$a;
.super Ljava/lang/Object;
.source "SearchView.java"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/search/SearchView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/search/SearchView;


# direct methods
.method constructor <init>(Lcom/google/android/material/search/SearchView;)V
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
    iput-object p1, p0, Lcom/google/android/material/search/SearchView$a;->a:Lcom/google/android/material/search/SearchView;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onTouchModeChanged(Z)V
    .locals 1

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/google/android/material/search/SearchView$a;->a:Lcom/google/android/material/search/SearchView;

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->hasWindowFocus()Z

    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 11
    iget-object p1, p0, Lcom/google/android/material/search/SearchView$a;->a:Lcom/google/android/material/search/SearchView;

    .line 13
    invoke-virtual {p1}, Lcom/google/android/material/search/SearchView;->V()Z

    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 19
    iget-object p1, p0, Lcom/google/android/material/search/SearchView$a;->a:Lcom/google/android/material/search/SearchView;

    .line 21
    iget-object p1, p1, Lcom/google/android/material/search/SearchView;->l:Landroid/widget/EditText;

    .line 23
    if-eqz p1, :cond_0

    .line 25
    invoke-virtual {p1}, Landroid/view/View;->isFocused()Z

    .line 28
    move-result p1

    .line 29
    if-nez p1, :cond_0

    .line 31
    iget-object p1, p0, Lcom/google/android/material/search/SearchView$a;->a:Lcom/google/android/material/search/SearchView;

    .line 33
    iget-object p1, p1, Lcom/google/android/material/search/SearchView;->l:Landroid/widget/EditText;

    .line 35
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    new-instance v0, Lcom/google/android/material/search/y;

    .line 40
    invoke-direct {v0, p1}, Lcom/google/android/material/search/y;-><init>(Landroid/widget/EditText;)V

    .line 43
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 46
    :cond_0
    return-void
.end method
