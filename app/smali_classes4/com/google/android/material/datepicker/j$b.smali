.class Lcom/google/android/material/datepicker/j$b;
.super Ljava/lang/Object;
.source "MaterialCalendar.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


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

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/datepicker/j$b;->b:Lcom/google/android/material/datepicker/j;

    .line 3
    iput-object p2, p0, Lcom/google/android/material/datepicker/j$b;->a:Lcom/google/android/material/datepicker/u;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/datepicker/j$b;->b:Lcom/google/android/material/datepicker/j;

    .line 3
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/j;->B()Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->E2()I

    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lcom/google/android/material/datepicker/j$b;->a:Lcom/google/android/material/datepicker/u;

    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, Lcom/google/android/material/datepicker/u;->j(I)V

    .line 17
    iget-object v0, p0, Lcom/google/android/material/datepicker/j$b;->b:Lcom/google/android/material/datepicker/j;

    .line 19
    iget-object v2, p0, Lcom/google/android/material/datepicker/j$b;->a:Lcom/google/android/material/datepicker/u;

    .line 21
    sub-int/2addr p1, v1

    .line 22
    invoke-virtual {v2, p1}, Lcom/google/android/material/datepicker/u;->d(I)Lcom/google/android/material/datepicker/Month;

    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v0, p1}, Lcom/google/android/material/datepicker/j;->H(Lcom/google/android/material/datepicker/Month;)V

    .line 29
    return-void
.end method
