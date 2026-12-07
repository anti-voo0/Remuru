.class Lcom/google/android/material/datepicker/a0$a;
.super Ljava/lang/Object;
.source "YearGridAdapter.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/datepicker/a0;->b(I)Landroid/view/View$OnClickListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:I

.field final synthetic b:Lcom/google/android/material/datepicker/a0;


# direct methods
.method constructor <init>(Lcom/google/android/material/datepicker/a0;I)V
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
    iput-object p1, p0, Lcom/google/android/material/datepicker/a0$a;->b:Lcom/google/android/material/datepicker/a0;

    .line 3
    iput p2, p0, Lcom/google/android/material/datepicker/a0$a;->a:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .prologue
    .line 1
    iget p1, p0, Lcom/google/android/material/datepicker/a0$a;->a:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/datepicker/a0$a;->b:Lcom/google/android/material/datepicker/a0;

    .line 5
    invoke-static {v0}, Lcom/google/android/material/datepicker/a0;->a(Lcom/google/android/material/datepicker/a0;)Lcom/google/android/material/datepicker/j;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/j;->y()Lcom/google/android/material/datepicker/Month;

    .line 12
    move-result-object v0

    .line 13
    iget v0, v0, Lcom/google/android/material/datepicker/Month;->b:I

    .line 15
    invoke-static {p1, v0}, Lcom/google/android/material/datepicker/Month;->b(II)Lcom/google/android/material/datepicker/Month;

    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, Lcom/google/android/material/datepicker/a0$a;->b:Lcom/google/android/material/datepicker/a0;

    .line 21
    invoke-static {v0}, Lcom/google/android/material/datepicker/a0;->a(Lcom/google/android/material/datepicker/a0;)Lcom/google/android/material/datepicker/j;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/j;->w()Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0, p1}, Lcom/google/android/material/datepicker/CalendarConstraints;->f(Lcom/google/android/material/datepicker/Month;)Lcom/google/android/material/datepicker/Month;

    .line 32
    move-result-object p1

    .line 33
    iget-object v0, p0, Lcom/google/android/material/datepicker/a0$a;->b:Lcom/google/android/material/datepicker/a0;

    .line 35
    invoke-static {v0}, Lcom/google/android/material/datepicker/a0;->a(Lcom/google/android/material/datepicker/a0;)Lcom/google/android/material/datepicker/j;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0, p1}, Lcom/google/android/material/datepicker/j;->H(Lcom/google/android/material/datepicker/Month;)V

    .line 42
    iget-object p1, p0, Lcom/google/android/material/datepicker/a0$a;->b:Lcom/google/android/material/datepicker/a0;

    .line 44
    invoke-static {p1}, Lcom/google/android/material/datepicker/a0;->a(Lcom/google/android/material/datepicker/a0;)Lcom/google/android/material/datepicker/j;

    .line 47
    move-result-object p1

    .line 48
    sget-object v0, Lcom/google/android/material/datepicker/j$m;->DAY:Lcom/google/android/material/datepicker/j$m;

    .line 50
    invoke-virtual {p1, v0}, Lcom/google/android/material/datepicker/j;->I(Lcom/google/android/material/datepicker/j$m;)V

    .line 53
    iget-object p1, p0, Lcom/google/android/material/datepicker/a0$a;->b:Lcom/google/android/material/datepicker/a0;

    .line 55
    invoke-static {p1}, Lcom/google/android/material/datepicker/a0;->a(Lcom/google/android/material/datepicker/a0;)Lcom/google/android/material/datepicker/j;

    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Lcom/google/android/material/datepicker/j;->G()V

    .line 62
    return-void
.end method
