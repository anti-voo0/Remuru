.class final Landroidx/core/graphics/drawable/m;
.super Landroid/graphics/drawable/Drawable$ConstantState;
.source "WrappedDrawableState.java"


# instance fields
.field a:I

.field b:Landroid/graphics/drawable/Drawable$ConstantState;

.field c:Landroid/content/res/ColorStateList;

.field d:Landroid/graphics/PorterDuff$Mode;


# direct methods
.method constructor <init>(Landroidx/core/graphics/drawable/m;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/core/graphics/drawable/m;->c:Landroid/content/res/ColorStateList;

    .line 7
    sget-object v0, Landroidx/core/graphics/drawable/k;->g:Landroid/graphics/PorterDuff$Mode;

    .line 9
    iput-object v0, p0, Landroidx/core/graphics/drawable/m;->d:Landroid/graphics/PorterDuff$Mode;

    .line 11
    if-eqz p1, :cond_0

    .line 13
    iget v0, p1, Landroidx/core/graphics/drawable/m;->a:I

    .line 15
    iput v0, p0, Landroidx/core/graphics/drawable/m;->a:I

    .line 17
    iget-object v0, p1, Landroidx/core/graphics/drawable/m;->b:Landroid/graphics/drawable/Drawable$ConstantState;

    .line 19
    iput-object v0, p0, Landroidx/core/graphics/drawable/m;->b:Landroid/graphics/drawable/Drawable$ConstantState;

    .line 21
    iget-object v0, p1, Landroidx/core/graphics/drawable/m;->c:Landroid/content/res/ColorStateList;

    .line 23
    iput-object v0, p0, Landroidx/core/graphics/drawable/m;->c:Landroid/content/res/ColorStateList;

    .line 25
    iget-object p1, p1, Landroidx/core/graphics/drawable/m;->d:Landroid/graphics/PorterDuff$Mode;

    .line 27
    iput-object p1, p0, Landroidx/core/graphics/drawable/m;->d:Landroid/graphics/PorterDuff$Mode;

    .line 29
    :cond_0
    return-void
.end method


# virtual methods
.method a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/graphics/drawable/m;->b:Landroid/graphics/drawable/Drawable$ConstantState;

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
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/graphics/drawable/m;->a:I

    .line 3
    iget-object v1, p0, Landroidx/core/graphics/drawable/m;->b:Landroid/graphics/drawable/Drawable$ConstantState;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable$ConstantState;->getChangingConfigurations()I

    .line 10
    move-result v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_0
    or-int/2addr v0, v1

    .line 14
    return v0
.end method

.method public newDrawable()Landroid/graphics/drawable/Drawable;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/core/graphics/drawable/l;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Landroidx/core/graphics/drawable/l;-><init>(Landroidx/core/graphics/drawable/m;Landroid/content/res/Resources;)V

    return-object v0
.end method

.method public newDrawable(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;
    .locals 1

    .prologue
    .line 2
    new-instance v0, Landroidx/core/graphics/drawable/l;

    invoke-direct {v0, p0, p1}, Landroidx/core/graphics/drawable/l;-><init>(Landroidx/core/graphics/drawable/m;Landroid/content/res/Resources;)V

    return-object v0
.end method
