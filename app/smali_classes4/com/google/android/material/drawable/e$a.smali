.class final Lcom/google/android/material/drawable/e$a;
.super Landroid/graphics/drawable/Drawable$ConstantState;
.source "ScaledDrawableWrapper.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/drawable/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private a:Landroid/graphics/drawable/Drawable$ConstantState;

.field private final b:I

.field private final c:I


# direct methods
.method constructor <init>(Landroid/graphics/drawable/Drawable$ConstantState;II)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable$ConstantState;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/drawable/e$a;->a:Landroid/graphics/drawable/Drawable$ConstantState;

    .line 6
    iput p2, p0, Lcom/google/android/material/drawable/e$a;->b:I

    .line 8
    iput p3, p0, Lcom/google/android/material/drawable/e$a;->c:I

    .line 10
    return-void
.end method

.method static synthetic a(Lcom/google/android/material/drawable/e$a;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/drawable/e$a;->b:I

    .line 3
    return p0
.end method

.method static synthetic b(Lcom/google/android/material/drawable/e$a;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/drawable/e$a;->c:I

    .line 3
    return p0
.end method

.method static synthetic c(Lcom/google/android/material/drawable/e$a;Landroid/graphics/drawable/Drawable$ConstantState;)Landroid/graphics/drawable/Drawable$ConstantState;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/drawable/e$a;->a:Landroid/graphics/drawable/Drawable$ConstantState;

    .line 3
    return-object p1
.end method


# virtual methods
.method d()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/drawable/e$a;->a:Landroid/graphics/drawable/Drawable$ConstantState;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public getChangingConfigurations()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/drawable/e$a;->a:Landroid/graphics/drawable/Drawable$ConstantState;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable$ConstantState;->getChangingConfigurations()I

    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public newDrawable()Landroid/graphics/drawable/Drawable;
    .locals 4
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/drawable/e$a;->a:Landroid/graphics/drawable/Drawable$ConstantState;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 2
    new-instance v1, Lcom/google/android/material/drawable/e;

    iget v2, p0, Lcom/google/android/material/drawable/e$a;->b:I

    iget v3, p0, Lcom/google/android/material/drawable/e$a;->c:I

    invoke-direct {v1, v0, v2, v3}, Lcom/google/android/material/drawable/e;-><init>(Landroid/graphics/drawable/Drawable;II)V

    return-object v1
.end method

.method public newDrawable(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;
    .locals 3
    .param p1    # Landroid/content/res/Resources;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 3
    iget-object v0, p0, Lcom/google/android/material/drawable/e$a;->a:Landroid/graphics/drawable/Drawable$ConstantState;

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    .line 4
    new-instance v0, Lcom/google/android/material/drawable/e;

    iget v1, p0, Lcom/google/android/material/drawable/e$a;->b:I

    iget v2, p0, Lcom/google/android/material/drawable/e$a;->c:I

    invoke-direct {v0, p1, v1, v2}, Lcom/google/android/material/drawable/e;-><init>(Landroid/graphics/drawable/Drawable;II)V

    return-object v0
.end method

.method public newDrawable(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;
    .locals 2
    .param p1    # Landroid/content/res/Resources;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # Landroid/content/res/Resources$Theme;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 5
    iget-object v0, p0, Lcom/google/android/material/drawable/e$a;->a:Landroid/graphics/drawable/Drawable$ConstantState;

    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    .line 6
    new-instance p2, Lcom/google/android/material/drawable/e;

    iget v0, p0, Lcom/google/android/material/drawable/e$a;->b:I

    iget v1, p0, Lcom/google/android/material/drawable/e$a;->c:I

    invoke-direct {p2, p1, v0, v1}, Lcom/google/android/material/drawable/e;-><init>(Landroid/graphics/drawable/Drawable;II)V

    return-object p2
.end method
