.class Landroidx/appcompat/widget/q;
.super Ljava/lang/Object;
.source "AppCompatCheckedTextViewHelper.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
    }
.end annotation


# instance fields
.field private final a:Landroid/widget/CheckedTextView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private b:Landroid/content/res/ColorStateList;

.field private c:Landroid/graphics/PorterDuff$Mode;

.field private d:Z

.field private e:Z

.field private f:Z


# direct methods
.method constructor <init>(Landroid/widget/CheckedTextView;)V
    .locals 1
    .param p1    # Landroid/widget/CheckedTextView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/appcompat/widget/q;->b:Landroid/content/res/ColorStateList;

    .line 7
    iput-object v0, p0, Landroidx/appcompat/widget/q;->c:Landroid/graphics/PorterDuff$Mode;

    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Landroidx/appcompat/widget/q;->d:Z

    .line 12
    iput-boolean v0, p0, Landroidx/appcompat/widget/q;->e:Z

    .line 14
    iput-object p1, p0, Landroidx/appcompat/widget/q;->a:Landroid/widget/CheckedTextView;

    .line 16
    return-void
.end method


# virtual methods
.method a()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/q;->a:Landroid/widget/CheckedTextView;

    .line 3
    invoke-virtual {v0}, Landroid/widget/CheckedTextView;->getCheckMarkDrawable()Landroid/graphics/drawable/Drawable;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_4

    .line 9
    iget-boolean v1, p0, Landroidx/appcompat/widget/q;->d:Z

    .line 11
    if-nez v1, :cond_0

    .line 13
    iget-boolean v1, p0, Landroidx/appcompat/widget/q;->e:Z

    .line 15
    if-eqz v1, :cond_4

    .line 17
    :cond_0
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 20
    move-result-object v0

    .line 21
    iget-boolean v1, p0, Landroidx/appcompat/widget/q;->d:Z

    .line 23
    if-eqz v1, :cond_1

    .line 25
    iget-object v1, p0, Landroidx/appcompat/widget/q;->b:Landroid/content/res/ColorStateList;

    .line 27
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 30
    :cond_1
    iget-boolean v1, p0, Landroidx/appcompat/widget/q;->e:Z

    .line 32
    if-eqz v1, :cond_2

    .line 34
    iget-object v1, p0, Landroidx/appcompat/widget/q;->c:Landroid/graphics/PorterDuff$Mode;

    .line 36
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 39
    :cond_2
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_3

    .line 45
    iget-object v1, p0, Landroidx/appcompat/widget/q;->a:Landroid/widget/CheckedTextView;

    .line 47
    invoke-virtual {v1}, Landroid/view/View;->getDrawableState()[I

    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 54
    :cond_3
    iget-object v1, p0, Landroidx/appcompat/widget/q;->a:Landroid/widget/CheckedTextView;

    .line 56
    invoke-virtual {v1, v0}, Landroid/widget/CheckedTextView;->setCheckMarkDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 59
    :cond_4
    return-void
.end method

.method b()Landroid/content/res/ColorStateList;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/q;->b:Landroid/content/res/ColorStateList;

    .line 3
    return-object v0
.end method

.method c()Landroid/graphics/PorterDuff$Mode;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/q;->c:Landroid/graphics/PorterDuff$Mode;

    .line 3
    return-object v0
.end method

.method d(Landroid/util/AttributeSet;I)V
    .locals 10
    .param p1    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/q;->a:Landroid/widget/CheckedTextView;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Ld/a$m;->s3:[I

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-static {v0, p1, v1, p2, v2}, Landroidx/appcompat/widget/w1;->G(Landroid/content/Context;Landroid/util/AttributeSet;[III)Landroidx/appcompat/widget/w1;

    .line 13
    move-result-object v1

    .line 14
    iget-object v3, p0, Landroidx/appcompat/widget/q;->a:Landroid/widget/CheckedTextView;

    .line 16
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 19
    move-result-object v4

    .line 20
    sget-object v5, Ld/a$m;->s3:[I

    .line 22
    invoke-virtual {v1}, Landroidx/appcompat/widget/w1;->B()Landroid/content/res/TypedArray;

    .line 25
    move-result-object v7

    .line 26
    const/4 v9, 0x0

    .line 27
    move-object v6, p1

    .line 28
    move v8, p2

    .line 29
    invoke-static/range {v3 .. v9}, Landroidx/core/view/y1;->G1(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;II)V

    .line 32
    :try_start_0
    sget p1, Ld/a$m;->u3:I

    .line 34
    invoke-virtual {v1, p1}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_0

    .line 40
    sget p1, Ld/a$m;->u3:I

    .line 42
    invoke-virtual {v1, p1, v2}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 45
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    if-eqz p1, :cond_0

    .line 48
    :try_start_1
    iget-object p2, p0, Landroidx/appcompat/widget/q;->a:Landroid/widget/CheckedTextView;

    .line 50
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 53
    move-result-object v0

    .line 54
    invoke-static {v0, p1}, Le/a;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p2, p1}, Landroid/widget/CheckedTextView;->setCheckMarkDrawable(Landroid/graphics/drawable/Drawable;)V
    :try_end_1
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    goto :goto_0

    .line 62
    :catchall_0
    move-exception v0

    .line 63
    move-object p1, v0

    .line 64
    goto :goto_1

    .line 65
    :catch_0
    :cond_0
    :try_start_2
    sget p1, Ld/a$m;->t3:I

    .line 67
    invoke-virtual {v1, p1}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_1

    .line 73
    sget p1, Ld/a$m;->t3:I

    .line 75
    invoke-virtual {v1, p1, v2}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_1

    .line 81
    iget-object p2, p0, Landroidx/appcompat/widget/q;->a:Landroid/widget/CheckedTextView;

    .line 83
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 86
    move-result-object v0

    .line 87
    invoke-static {v0, p1}, Le/a;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p2, p1}, Landroid/widget/CheckedTextView;->setCheckMarkDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 94
    :cond_1
    :goto_0
    sget p1, Ld/a$m;->v3:I

    .line 96
    invoke-virtual {v1, p1}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 99
    move-result p1

    .line 100
    if-eqz p1, :cond_2

    .line 102
    iget-object p1, p0, Landroidx/appcompat/widget/q;->a:Landroid/widget/CheckedTextView;

    .line 104
    sget p2, Ld/a$m;->v3:I

    .line 106
    invoke-virtual {v1, p2}, Landroidx/appcompat/widget/w1;->d(I)Landroid/content/res/ColorStateList;

    .line 109
    move-result-object p2

    .line 110
    invoke-virtual {p1, p2}, Landroid/widget/CheckedTextView;->setCheckMarkTintList(Landroid/content/res/ColorStateList;)V

    .line 113
    :cond_2
    sget p1, Ld/a$m;->w3:I

    .line 115
    invoke-virtual {v1, p1}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 118
    move-result p1

    .line 119
    if-eqz p1, :cond_3

    .line 121
    iget-object p1, p0, Landroidx/appcompat/widget/q;->a:Landroid/widget/CheckedTextView;

    .line 123
    sget p2, Ld/a$m;->w3:I

    .line 125
    const/4 v0, -0x1

    .line 126
    invoke-virtual {v1, p2, v0}, Landroidx/appcompat/widget/w1;->o(II)I

    .line 129
    move-result p2

    .line 130
    const/4 v0, 0x0

    .line 131
    invoke-static {p2, v0}, Landroidx/appcompat/widget/t0;->e(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 134
    move-result-object p2

    .line 135
    invoke-virtual {p1, p2}, Landroid/widget/CheckedTextView;->setCheckMarkTintMode(Landroid/graphics/PorterDuff$Mode;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 138
    :cond_3
    invoke-virtual {v1}, Landroidx/appcompat/widget/w1;->I()V

    .line 141
    return-void

    .line 142
    :goto_1
    invoke-virtual {v1}, Landroidx/appcompat/widget/w1;->I()V

    .line 145
    throw p1
.end method

.method e()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/appcompat/widget/q;->f:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Landroidx/appcompat/widget/q;->f:Z

    .line 8
    return-void

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Landroidx/appcompat/widget/q;->f:Z

    .line 12
    invoke-virtual {p0}, Landroidx/appcompat/widget/q;->a()V

    .line 15
    return-void
.end method

.method f(Landroid/content/res/ColorStateList;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/appcompat/widget/q;->b:Landroid/content/res/ColorStateList;

    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Landroidx/appcompat/widget/q;->d:Z

    .line 6
    invoke-virtual {p0}, Landroidx/appcompat/widget/q;->a()V

    .line 9
    return-void
.end method

.method g(Landroid/graphics/PorterDuff$Mode;)V
    .locals 0
    .param p1    # Landroid/graphics/PorterDuff$Mode;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/appcompat/widget/q;->c:Landroid/graphics/PorterDuff$Mode;

    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Landroidx/appcompat/widget/q;->e:Z

    .line 6
    invoke-virtual {p0}, Landroidx/appcompat/widget/q;->a()V

    .line 9
    return-void
.end method
