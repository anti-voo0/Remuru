.class public final synthetic Lcom/google/android/material/button/j;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/MenuItem$OnMenuItemClickListener;


# instance fields
.field public final synthetic a:Landroid/widget/Button;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/Button;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/button/j;->a:Landroid/widget/Button;

    .line 6
    return-void
.end method


# virtual methods
.method public final onMenuItemClick(Landroid/view/MenuItem;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/j;->a:Landroid/widget/Button;

    .line 3
    invoke-static {v0, p1}, Lcom/google/android/material/button/MaterialButtonGroup;->a(Landroid/widget/Button;Landroid/view/MenuItem;)Z

    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method
