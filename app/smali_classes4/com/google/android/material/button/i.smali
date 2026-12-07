.class public final synthetic Lcom/google/android/material/button/i;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic a:Lcom/google/android/material/button/MaterialButtonGroup;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/button/MaterialButtonGroup;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/button/i;->a:Lcom/google/android/material/button/MaterialButtonGroup;

    .line 6
    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/i;->a:Lcom/google/android/material/button/MaterialButtonGroup;

    .line 3
    check-cast p1, Lcom/google/android/material/button/MaterialButton;

    .line 5
    check-cast p2, Lcom/google/android/material/button/MaterialButton;

    .line 7
    invoke-static {v0, p1, p2}, Lcom/google/android/material/button/MaterialButtonGroup;->b(Lcom/google/android/material/button/MaterialButtonGroup;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;)I

    .line 10
    move-result p1

    .line 11
    return p1
.end method
