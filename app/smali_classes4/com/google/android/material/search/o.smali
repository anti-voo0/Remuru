.class public final synthetic Lcom/google/android/material/search/o;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/material/search/f0;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/search/f0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/search/o;->a:Lcom/google/android/material/search/f0;

    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/o;->a:Lcom/google/android/material/search/f0;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/search/f0;->Z()Landroid/animation/AnimatorSet;

    .line 6
    return-void
.end method
