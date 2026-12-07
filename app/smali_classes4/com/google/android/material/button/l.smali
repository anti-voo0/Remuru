.class public final synthetic Lcom/google/android/material/button/l;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/android/material/button/MaterialButton$c;


# instance fields
.field public final synthetic a:Lcom/google/android/material/button/MaterialSplitButton;

.field public final synthetic b:Lcom/google/android/material/button/MaterialButton;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/button/MaterialSplitButton;Lcom/google/android/material/button/MaterialButton;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/button/l;->a:Lcom/google/android/material/button/MaterialSplitButton;

    .line 6
    iput-object p2, p0, Lcom/google/android/material/button/l;->b:Lcom/google/android/material/button/MaterialButton;

    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/material/button/MaterialButton;Z)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/l;->a:Lcom/google/android/material/button/MaterialSplitButton;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/button/l;->b:Lcom/google/android/material/button/MaterialButton;

    .line 5
    invoke-static {v0, v1, p1, p2}, Lcom/google/android/material/button/MaterialSplitButton;->a0(Lcom/google/android/material/button/MaterialSplitButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Z)V

    .line 8
    return-void
.end method
