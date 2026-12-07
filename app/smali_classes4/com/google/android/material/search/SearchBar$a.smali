.class Lcom/google/android/material/search/SearchBar$a;
.super Lcom/google/android/material/appbar/AppBarLayout$f;
.source "SearchBar.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/search/SearchBar;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/search/SearchBar;


# direct methods
.method constructor <init>(Lcom/google/android/material/search/SearchBar;)V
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
    iput-object p1, p0, Lcom/google/android/material/search/SearchBar$a;->a:Lcom/google/android/material/search/SearchBar;

    .line 3
    invoke-direct {p0}, Lcom/google/android/material/appbar/AppBarLayout$f;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(FIF)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/search/SearchBar$a;->a:Lcom/google/android/material/search/SearchBar;

    .line 3
    invoke-static {p1}, Lcom/google/android/material/search/SearchBar;->k1(Lcom/google/android/material/search/SearchBar;)Landroid/content/res/ColorStateList;

    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    iget-object p1, p0, Lcom/google/android/material/search/SearchBar$a;->a:Lcom/google/android/material/search/SearchBar;

    .line 11
    invoke-static {p1}, Lcom/google/android/material/search/SearchBar;->l1(Lcom/google/android/material/search/SearchBar;)I

    .line 14
    move-result p1

    .line 15
    iget-object p2, p0, Lcom/google/android/material/search/SearchBar$a;->a:Lcom/google/android/material/search/SearchBar;

    .line 17
    invoke-static {p2}, Lcom/google/android/material/search/SearchBar;->k1(Lcom/google/android/material/search/SearchBar;)Landroid/content/res/ColorStateList;

    .line 20
    move-result-object p2

    .line 21
    invoke-virtual {p2}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 24
    move-result p2

    .line 25
    invoke-static {p1, p2, p3}, Lcom/google/android/material/color/u;->t(IIF)I

    .line 28
    move-result p1

    .line 29
    iget-object p2, p0, Lcom/google/android/material/search/SearchBar$a;->a:Lcom/google/android/material/search/SearchBar;

    .line 31
    invoke-static {p2}, Lcom/google/android/material/search/SearchBar;->m1(Lcom/google/android/material/search/SearchBar;)Lcom/google/android/material/shape/k;

    .line 34
    move-result-object p2

    .line 35
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p2, p1}, Lcom/google/android/material/shape/k;->D0(Landroid/content/res/ColorStateList;)V

    .line 42
    :cond_0
    return-void
.end method
