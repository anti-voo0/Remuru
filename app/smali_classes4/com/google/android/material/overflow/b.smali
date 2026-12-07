.class public final synthetic Lcom/google/android/material/overflow/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/google/android/material/overflow/OverflowLinearLayout;

.field public final synthetic b:Landroidx/appcompat/widget/i1;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/overflow/OverflowLinearLayout;Landroidx/appcompat/widget/i1;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/overflow/b;->a:Lcom/google/android/material/overflow/OverflowLinearLayout;

    .line 6
    iput-object p2, p0, Lcom/google/android/material/overflow/b;->b:Landroidx/appcompat/widget/i1;

    .line 8
    iput p3, p0, Lcom/google/android/material/overflow/b;->c:I

    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/overflow/b;->a:Lcom/google/android/material/overflow/OverflowLinearLayout;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/overflow/b;->b:Landroidx/appcompat/widget/i1;

    .line 5
    iget v2, p0, Lcom/google/android/material/overflow/b;->c:I

    .line 7
    invoke-static {v0, v1, v2, p1}, Lcom/google/android/material/overflow/OverflowLinearLayout;->b(Lcom/google/android/material/overflow/OverflowLinearLayout;Landroidx/appcompat/widget/i1;ILandroid/view/View;)V

    .line 10
    return-void
.end method
