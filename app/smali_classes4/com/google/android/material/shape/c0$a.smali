.class public Lcom/google/android/material/shape/c0$a;
.super Ljava/lang/Object;
.source "StateListSizeChange.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/shape/c0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:Lcom/google/android/material/shape/c0$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/google/android/material/shape/c0$a;)V
    .locals 2
    .param p1    # Lcom/google/android/material/shape/c0$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Lcom/google/android/material/shape/c0$b;

    iget-object p1, p1, Lcom/google/android/material/shape/c0$a;->a:Lcom/google/android/material/shape/c0$b;

    iget-object v1, p1, Lcom/google/android/material/shape/c0$b;->a:Lcom/google/android/material/shape/c0$c;

    iget p1, p1, Lcom/google/android/material/shape/c0$b;->b:F

    invoke-direct {v0, v1, p1}, Lcom/google/android/material/shape/c0$b;-><init>(Lcom/google/android/material/shape/c0$c;F)V

    iput-object v0, p0, Lcom/google/android/material/shape/c0$a;->a:Lcom/google/android/material/shape/c0$b;

    return-void
.end method

.method constructor <init>(Lcom/google/android/material/shape/c0$b;)V
    .locals 0
    .param p1    # Lcom/google/android/material/shape/c0$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/google/android/material/shape/c0$a;->a:Lcom/google/android/material/shape/c0$b;

    return-void
.end method
