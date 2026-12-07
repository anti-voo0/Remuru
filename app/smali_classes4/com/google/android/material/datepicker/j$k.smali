.class Lcom/google/android/material/datepicker/j$k;
.super Landroidx/recyclerview/widget/RecyclerView$s;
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
.field final synthetic a:Lcom/google/android/material/datepicker/u;

.field final synthetic b:Lcom/google/android/material/datepicker/j;


# direct methods
.method constructor <init>(Lcom/google/android/material/datepicker/j;Lcom/google/android/material/datepicker/u;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/datepicker/j$k;->b:Lcom/google/android/material/datepicker/j;

    .line 3
    iput-object p2, p0, Lcom/google/android/material/datepicker/j$k;->a:Lcom/google/android/material/datepicker/u;

    .line 5
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$s;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p2, :cond_2

    .line 3
    iget-object p2, p0, Lcom/google/android/material/datepicker/j$k;->b:Lcom/google/android/material/datepicker/j;

    .line 5
    invoke-static {p2}, Lcom/google/android/material/datepicker/j;->r(Lcom/google/android/material/datepicker/j;)Landroidx/recyclerview/widget/a0;

    .line 8
    move-result-object p2

    .line 9
    if-nez p2, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p2, p0, Lcom/google/android/material/datepicker/j$k;->b:Lcom/google/android/material/datepicker/j;

    .line 14
    invoke-static {p2}, Lcom/google/android/material/datepicker/j;->r(Lcom/google/android/material/datepicker/j;)Landroidx/recyclerview/widget/a0;

    .line 17
    move-result-object p2

    .line 18
    iget-object v0, p0, Lcom/google/android/material/datepicker/j$k;->b:Lcom/google/android/material/datepicker/j;

    .line 20
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/j;->B()Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/a0;->h(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroid/view/View;

    .line 27
    move-result-object p2

    .line 28
    if-eqz p2, :cond_1

    .line 30
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->w0(Landroid/view/View;)I

    .line 33
    move-result p1

    .line 34
    const/4 p2, -0x1

    .line 35
    if-eq p1, p2, :cond_1

    .line 37
    iget-object p2, p0, Lcom/google/android/material/datepicker/j$k;->b:Lcom/google/android/material/datepicker/j;

    .line 39
    iget-object v0, p0, Lcom/google/android/material/datepicker/j$k;->a:Lcom/google/android/material/datepicker/u;

    .line 41
    invoke-virtual {v0, p1}, Lcom/google/android/material/datepicker/u;->d(I)Lcom/google/android/material/datepicker/Month;

    .line 44
    move-result-object v0

    .line 45
    invoke-static {p2, v0}, Lcom/google/android/material/datepicker/j;->s(Lcom/google/android/material/datepicker/j;Lcom/google/android/material/datepicker/Month;)Lcom/google/android/material/datepicker/Month;

    .line 48
    iget-object p2, p0, Lcom/google/android/material/datepicker/j$k;->b:Lcom/google/android/material/datepicker/j;

    .line 50
    invoke-static {p2}, Lcom/google/android/material/datepicker/j;->t(Lcom/google/android/material/datepicker/j;)Lcom/google/android/material/button/MaterialButton;

    .line 53
    move-result-object p2

    .line 54
    iget-object v0, p0, Lcom/google/android/material/datepicker/j$k;->a:Lcom/google/android/material/datepicker/u;

    .line 56
    invoke-virtual {v0, p1}, Lcom/google/android/material/datepicker/u;->e(I)Ljava/lang/CharSequence;

    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 63
    iget-object p2, p0, Lcom/google/android/material/datepicker/j$k;->b:Lcom/google/android/material/datepicker/j;

    .line 65
    invoke-static {p2, p1}, Lcom/google/android/material/datepicker/j;->k(Lcom/google/android/material/datepicker/j;I)V

    .line 68
    :cond_1
    iget-object p1, p0, Lcom/google/android/material/datepicker/j$k;->b:Lcom/google/android/material/datepicker/j;

    .line 70
    invoke-static {p1}, Lcom/google/android/material/datepicker/j;->l(Lcom/google/android/material/datepicker/j;)V

    .line 73
    :cond_2
    :goto_0
    return-void
.end method

.method public onScrolled(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-gez p2, :cond_0

    .line 3
    iget-object p1, p0, Lcom/google/android/material/datepicker/j$k;->b:Lcom/google/android/material/datepicker/j;

    .line 5
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/j;->B()Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->B2()I

    .line 12
    move-result p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/datepicker/j$k;->b:Lcom/google/android/material/datepicker/j;

    .line 16
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/j;->B()Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->E2()I

    .line 23
    move-result p1

    .line 24
    :goto_0
    iget-object p2, p0, Lcom/google/android/material/datepicker/j$k;->b:Lcom/google/android/material/datepicker/j;

    .line 26
    invoke-static {p2}, Lcom/google/android/material/datepicker/j;->r(Lcom/google/android/material/datepicker/j;)Landroidx/recyclerview/widget/a0;

    .line 29
    move-result-object p2

    .line 30
    if-nez p2, :cond_1

    .line 32
    iget-object p2, p0, Lcom/google/android/material/datepicker/j$k;->b:Lcom/google/android/material/datepicker/j;

    .line 34
    iget-object p3, p0, Lcom/google/android/material/datepicker/j$k;->a:Lcom/google/android/material/datepicker/u;

    .line 36
    invoke-virtual {p3, p1}, Lcom/google/android/material/datepicker/u;->d(I)Lcom/google/android/material/datepicker/Month;

    .line 39
    move-result-object p3

    .line 40
    invoke-static {p2, p3}, Lcom/google/android/material/datepicker/j;->s(Lcom/google/android/material/datepicker/j;Lcom/google/android/material/datepicker/Month;)Lcom/google/android/material/datepicker/Month;

    .line 43
    :cond_1
    iget-object p2, p0, Lcom/google/android/material/datepicker/j$k;->b:Lcom/google/android/material/datepicker/j;

    .line 45
    invoke-static {p2}, Lcom/google/android/material/datepicker/j;->t(Lcom/google/android/material/datepicker/j;)Lcom/google/android/material/button/MaterialButton;

    .line 48
    move-result-object p2

    .line 49
    iget-object p3, p0, Lcom/google/android/material/datepicker/j$k;->a:Lcom/google/android/material/datepicker/u;

    .line 51
    invoke-virtual {p3, p1}, Lcom/google/android/material/datepicker/u;->e(I)Ljava/lang/CharSequence;

    .line 54
    move-result-object p3

    .line 55
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 58
    iget-object p2, p0, Lcom/google/android/material/datepicker/j$k;->b:Lcom/google/android/material/datepicker/j;

    .line 60
    invoke-static {p2, p1}, Lcom/google/android/material/datepicker/j;->k(Lcom/google/android/material/datepicker/j;I)V

    .line 63
    return-void
.end method
