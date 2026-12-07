.class public Lcom/google/android/material/datepicker/a0$b;
.super Landroidx/recyclerview/widget/RecyclerView$e0;
.source "YearGridAdapter.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/datepicker/a0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field final a:Landroid/widget/TextView;


# direct methods
.method constructor <init>(Landroid/widget/TextView;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$e0;-><init>(Landroid/view/View;)V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/datepicker/a0$b;->a:Landroid/widget/TextView;

    .line 6
    return-void
.end method
