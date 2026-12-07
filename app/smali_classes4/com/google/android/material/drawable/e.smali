.class public Lcom/google/android/material/drawable/e;
.super Landroidx/appcompat/graphics/drawable/c;
.source "ScaledDrawableWrapper.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/drawable/e$a;
    }
.end annotation


# instance fields
.field private b:Lcom/google/android/material/drawable/e$a;

.field private c:Z


# direct methods
.method public constructor <init>(Landroid/graphics/drawable/Drawable;II)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/appcompat/graphics/drawable/c;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 4
    new-instance v0, Lcom/google/android/material/drawable/e$a;

    .line 6
    invoke-direct {p0, p1}, Lcom/google/android/material/drawable/e;->c(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable$ConstantState;

    .line 9
    move-result-object p1

    .line 10
    invoke-direct {v0, p1, p2, p3}, Lcom/google/android/material/drawable/e$a;-><init>(Landroid/graphics/drawable/Drawable$ConstantState;II)V

    .line 13
    iput-object v0, p0, Lcom/google/android/material/drawable/e;->b:Lcom/google/android/material/drawable/e$a;

    .line 15
    return-void
.end method

.method private c(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable$ConstantState;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return-object p1
.end method


# virtual methods
.method public b(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/graphics/drawable/c;->b(Landroid/graphics/drawable/Drawable;)V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/drawable/e;->b:Lcom/google/android/material/drawable/e$a;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-direct {p0, p1}, Lcom/google/android/material/drawable/e;->c(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable$ConstantState;

    .line 11
    move-result-object p1

    .line 12
    invoke-static {v0, p1}, Lcom/google/android/material/drawable/e$a;->c(Lcom/google/android/material/drawable/e$a;Landroid/graphics/drawable/Drawable$ConstantState;)Landroid/graphics/drawable/Drawable$ConstantState;

    .line 15
    const/4 p1, 0x0

    .line 16
    iput-boolean p1, p0, Lcom/google/android/material/drawable/e;->c:Z

    .line 18
    :cond_0
    return-void
.end method

.method public getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/drawable/e;->b:Lcom/google/android/material/drawable/e$a;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/drawable/e$a;->d()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/drawable/e;->b:Lcom/google/android/material/drawable/e$a;

    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public getIntrinsicHeight()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/drawable/e;->b:Lcom/google/android/material/drawable/e$a;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/drawable/e$a;->b(Lcom/google/android/material/drawable/e$a;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getIntrinsicWidth()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/drawable/e;->b:Lcom/google/android/material/drawable/e$a;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/drawable/e$a;->a(Lcom/google/android/material/drawable/e$a;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public mutate()Landroid/graphics/drawable/Drawable;
    .locals 4
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/drawable/e;->c:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 8
    move-result-object v0

    .line 9
    if-ne v0, p0, :cond_1

    .line 11
    invoke-virtual {p0}, Landroidx/appcompat/graphics/drawable/c;->a()Landroid/graphics/drawable/Drawable;

    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 20
    :cond_0
    new-instance v1, Lcom/google/android/material/drawable/e$a;

    .line 22
    invoke-direct {p0, v0}, Lcom/google/android/material/drawable/e;->c(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable$ConstantState;

    .line 25
    move-result-object v0

    .line 26
    iget-object v2, p0, Lcom/google/android/material/drawable/e;->b:Lcom/google/android/material/drawable/e$a;

    .line 28
    invoke-static {v2}, Lcom/google/android/material/drawable/e$a;->a(Lcom/google/android/material/drawable/e$a;)I

    .line 31
    move-result v2

    .line 32
    iget-object v3, p0, Lcom/google/android/material/drawable/e;->b:Lcom/google/android/material/drawable/e$a;

    .line 34
    invoke-static {v3}, Lcom/google/android/material/drawable/e$a;->b(Lcom/google/android/material/drawable/e$a;)I

    .line 37
    move-result v3

    .line 38
    invoke-direct {v1, v0, v2, v3}, Lcom/google/android/material/drawable/e$a;-><init>(Landroid/graphics/drawable/Drawable$ConstantState;II)V

    .line 41
    iput-object v1, p0, Lcom/google/android/material/drawable/e;->b:Lcom/google/android/material/drawable/e$a;

    .line 43
    const/4 v0, 0x1

    .line 44
    iput-boolean v0, p0, Lcom/google/android/material/drawable/e;->c:Z

    .line 46
    :cond_1
    return-object p0
.end method
