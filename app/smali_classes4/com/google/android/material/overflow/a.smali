.class public final synthetic Lcom/google/android/material/overflow/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/MenuItem$OnMenuItemClickListener;


# instance fields
.field public final synthetic a:Landroid/view/View;

.field public final synthetic b:Landroid/view/MenuItem;


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;Landroid/view/MenuItem;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/overflow/a;->a:Landroid/view/View;

    .line 6
    iput-object p2, p0, Lcom/google/android/material/overflow/a;->b:Landroid/view/MenuItem;

    .line 8
    return-void
.end method


# virtual methods
.method public final onMenuItemClick(Landroid/view/MenuItem;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/overflow/a;->a:Landroid/view/View;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/overflow/a;->b:Landroid/view/MenuItem;

    .line 5
    invoke-static {v0, v1, p1}, Lcom/google/android/material/overflow/OverflowLinearLayout;->a(Landroid/view/View;Landroid/view/MenuItem;Landroid/view/MenuItem;)Z

    .line 8
    const/4 p1, 0x1

    .line 9
    return p1
.end method
