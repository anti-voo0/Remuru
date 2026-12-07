.class final Lcom/google/android/material/timepicker/g$b;
.super Ljava/lang/Object;
.source "MaterialTimePicker.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/timepicker/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field final a:I
    .annotation build Landroidx/annotation/v;
    .end annotation
.end field

.field final b:I
    .annotation build Landroidx/annotation/g1;
    .end annotation
.end field

.field final c:I
    .annotation build Landroidx/annotation/g1;
    .end annotation
.end field


# direct methods
.method constructor <init>(III)V
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/v;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/g1;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/g1;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lcom/google/android/material/timepicker/g$b;->a:I

    .line 6
    iput p2, p0, Lcom/google/android/material/timepicker/g$b;->b:I

    .line 8
    iput p3, p0, Lcom/google/android/material/timepicker/g$b;->c:I

    .line 10
    return-void
.end method
