.class Landroidx/appcompat/widget/h0;
.super Ljava/lang/Object;
.source "AppCompatTextHelper.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/appcompat/widget/h0$e;,
        Landroidx/appcompat/widget/h0$d;,
        Landroidx/appcompat/widget/h0$c;,
        Landroidx/appcompat/widget/h0$f;
    }
.end annotation


# static fields
.field private static final n:I = -0x1

.field private static final o:I = 0x1

.field private static final p:I = 0x2

.field private static final q:I = 0x3


# instance fields
.field private final a:Landroid/widget/TextView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private b:Landroidx/appcompat/widget/u1;

.field private c:Landroidx/appcompat/widget/u1;

.field private d:Landroidx/appcompat/widget/u1;

.field private e:Landroidx/appcompat/widget/u1;

.field private f:Landroidx/appcompat/widget/u1;

.field private g:Landroidx/appcompat/widget/u1;

.field private h:Landroidx/appcompat/widget/u1;

.field private final i:Landroidx/appcompat/widget/j0;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private j:I

.field private k:I

.field private l:Landroid/graphics/Typeface;

.field private m:Z


# direct methods
.method constructor <init>(Landroid/widget/TextView;)V
    .locals 1
    .param p1    # Landroid/widget/TextView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Landroidx/appcompat/widget/h0;->j:I

    .line 7
    const/4 v0, -0x1

    .line 8
    iput v0, p0, Landroidx/appcompat/widget/h0;->k:I

    .line 10
    iput-object p1, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 12
    new-instance v0, Landroidx/appcompat/widget/j0;

    .line 14
    invoke-direct {v0, p1}, Landroidx/appcompat/widget/j0;-><init>(Landroid/widget/TextView;)V

    .line 17
    iput-object v0, p0, Landroidx/appcompat/widget/h0;->i:Landroidx/appcompat/widget/j0;

    .line 19
    return-void
.end method

.method private B(IF)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->i:Landroidx/appcompat/widget/j0;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/appcompat/widget/j0;->t(IF)V

    .line 6
    return-void
.end method

.method private C(Landroid/content/Context;Landroidx/appcompat/widget/w1;)V
    .locals 10

    .prologue
    .line 1
    sget v0, Ld/a$m;->f6:I

    .line 3
    iget v1, p0, Landroidx/appcompat/widget/h0;->j:I

    .line 5
    invoke-virtual {p2, v0, v1}, Landroidx/appcompat/widget/w1;->o(II)I

    .line 8
    move-result v0

    .line 9
    iput v0, p0, Landroidx/appcompat/widget/h0;->j:I

    .line 11
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 13
    const/4 v1, 0x2

    .line 14
    const/4 v2, -0x1

    .line 15
    const/16 v3, 0x1c

    .line 17
    if-lt v0, v3, :cond_0

    .line 19
    sget v4, Ld/a$m;->o6:I

    .line 21
    invoke-virtual {p2, v4, v2}, Landroidx/appcompat/widget/w1;->o(II)I

    .line 24
    move-result v4

    .line 25
    iput v4, p0, Landroidx/appcompat/widget/h0;->k:I

    .line 27
    if-eq v4, v2, :cond_0

    .line 29
    iget v4, p0, Landroidx/appcompat/widget/h0;->j:I

    .line 31
    and-int/2addr v4, v1

    .line 32
    iput v4, p0, Landroidx/appcompat/widget/h0;->j:I

    .line 34
    :cond_0
    sget v4, Ld/a$m;->n6:I

    .line 36
    invoke-virtual {p2, v4}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 39
    move-result v4

    .line 40
    const/4 v5, 0x1

    .line 41
    const/4 v6, 0x0

    .line 42
    if-nez v4, :cond_5

    .line 44
    sget v4, Ld/a$m;->p6:I

    .line 46
    invoke-virtual {p2, v4}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 49
    move-result v4

    .line 50
    if-eqz v4, :cond_1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    sget p1, Ld/a$m;->e6:I

    .line 55
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_e

    .line 61
    iput-boolean v6, p0, Landroidx/appcompat/widget/h0;->m:Z

    .line 63
    sget p1, Ld/a$m;->e6:I

    .line 65
    invoke-virtual {p2, p1, v5}, Landroidx/appcompat/widget/w1;->o(II)I

    .line 68
    move-result p1

    .line 69
    if-eq p1, v5, :cond_4

    .line 71
    if-eq p1, v1, :cond_3

    .line 73
    const/4 p2, 0x3

    .line 74
    if-eq p1, p2, :cond_2

    .line 76
    goto/16 :goto_6

    .line 78
    :cond_2
    sget-object p1, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    .line 80
    iput-object p1, p0, Landroidx/appcompat/widget/h0;->l:Landroid/graphics/Typeface;

    .line 82
    return-void

    .line 83
    :cond_3
    sget-object p1, Landroid/graphics/Typeface;->SERIF:Landroid/graphics/Typeface;

    .line 85
    iput-object p1, p0, Landroidx/appcompat/widget/h0;->l:Landroid/graphics/Typeface;

    .line 87
    return-void

    .line 88
    :cond_4
    sget-object p1, Landroid/graphics/Typeface;->SANS_SERIF:Landroid/graphics/Typeface;

    .line 90
    iput-object p1, p0, Landroidx/appcompat/widget/h0;->l:Landroid/graphics/Typeface;

    .line 92
    return-void

    .line 93
    :cond_5
    :goto_0
    const/4 v4, 0x0

    .line 94
    iput-object v4, p0, Landroidx/appcompat/widget/h0;->l:Landroid/graphics/Typeface;

    .line 96
    sget v4, Ld/a$m;->p6:I

    .line 98
    invoke-virtual {p2, v4}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 101
    move-result v4

    .line 102
    if-eqz v4, :cond_6

    .line 104
    sget v4, Ld/a$m;->p6:I

    .line 106
    goto :goto_1

    .line 107
    :cond_6
    sget v4, Ld/a$m;->n6:I

    .line 109
    :goto_1
    iget v7, p0, Landroidx/appcompat/widget/h0;->k:I

    .line 111
    iget v8, p0, Landroidx/appcompat/widget/h0;->j:I

    .line 113
    invoke-virtual {p1}, Landroid/content/Context;->isRestricted()Z

    .line 116
    move-result p1

    .line 117
    if-nez p1, :cond_b

    .line 119
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 121
    iget-object v9, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 123
    invoke-direct {p1, v9}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 126
    new-instance v9, Landroidx/appcompat/widget/h0$a;

    .line 128
    invoke-direct {v9, p0, v7, v8, p1}, Landroidx/appcompat/widget/h0$a;-><init>(Landroidx/appcompat/widget/h0;IILjava/lang/ref/WeakReference;)V

    .line 131
    :try_start_0
    iget p1, p0, Landroidx/appcompat/widget/h0;->j:I

    .line 133
    invoke-virtual {p2, v4, p1, v9}, Landroidx/appcompat/widget/w1;->k(IILandroidx/core/content/res/i$f;)Landroid/graphics/Typeface;

    .line 136
    move-result-object p1

    .line 137
    if-eqz p1, :cond_9

    .line 139
    if-lt v0, v3, :cond_8

    .line 141
    iget v0, p0, Landroidx/appcompat/widget/h0;->k:I

    .line 143
    if-eq v0, v2, :cond_8

    .line 145
    invoke-static {p1, v6}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 148
    move-result-object p1

    .line 149
    iget v0, p0, Landroidx/appcompat/widget/h0;->k:I

    .line 151
    iget v7, p0, Landroidx/appcompat/widget/h0;->j:I

    .line 153
    and-int/2addr v7, v1

    .line 154
    if-eqz v7, :cond_7

    .line 156
    move v7, v5

    .line 157
    goto :goto_2

    .line 158
    :cond_7
    move v7, v6

    .line 159
    :goto_2
    invoke-static {p1, v0, v7}, Landroidx/appcompat/widget/h0$f;->a(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    .line 162
    move-result-object p1

    .line 163
    iput-object p1, p0, Landroidx/appcompat/widget/h0;->l:Landroid/graphics/Typeface;

    .line 165
    goto :goto_3

    .line 166
    :cond_8
    iput-object p1, p0, Landroidx/appcompat/widget/h0;->l:Landroid/graphics/Typeface;

    .line 168
    :cond_9
    :goto_3
    iget-object p1, p0, Landroidx/appcompat/widget/h0;->l:Landroid/graphics/Typeface;

    .line 170
    if-nez p1, :cond_a

    .line 172
    move p1, v5

    .line 173
    goto :goto_4

    .line 174
    :cond_a
    move p1, v6

    .line 175
    :goto_4
    iput-boolean p1, p0, Landroidx/appcompat/widget/h0;->m:Z
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 177
    :catch_0
    :cond_b
    iget-object p1, p0, Landroidx/appcompat/widget/h0;->l:Landroid/graphics/Typeface;

    .line 179
    if-nez p1, :cond_e

    .line 181
    invoke-virtual {p2, v4}, Landroidx/appcompat/widget/w1;->w(I)Ljava/lang/String;

    .line 184
    move-result-object p1

    .line 185
    if-eqz p1, :cond_e

    .line 187
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 189
    if-lt p2, v3, :cond_d

    .line 191
    iget p2, p0, Landroidx/appcompat/widget/h0;->k:I

    .line 193
    if-eq p2, v2, :cond_d

    .line 195
    invoke-static {p1, v6}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 198
    move-result-object p1

    .line 199
    iget p2, p0, Landroidx/appcompat/widget/h0;->k:I

    .line 201
    iget v0, p0, Landroidx/appcompat/widget/h0;->j:I

    .line 203
    and-int/2addr v0, v1

    .line 204
    if-eqz v0, :cond_c

    .line 206
    goto :goto_5

    .line 207
    :cond_c
    move v5, v6

    .line 208
    :goto_5
    invoke-static {p1, p2, v5}, Landroidx/appcompat/widget/h0$f;->a(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    .line 211
    move-result-object p1

    .line 212
    iput-object p1, p0, Landroidx/appcompat/widget/h0;->l:Landroid/graphics/Typeface;

    .line 214
    goto :goto_6

    .line 215
    :cond_d
    iget p2, p0, Landroidx/appcompat/widget/h0;->j:I

    .line 217
    invoke-static {p1, p2}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 220
    move-result-object p1

    .line 221
    iput-object p1, p0, Landroidx/appcompat/widget/h0;->l:Landroid/graphics/Typeface;

    .line 223
    :cond_e
    :goto_6
    return-void
.end method

.method private a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/u1;)V
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    if-eqz p2, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getDrawableState()[I

    .line 10
    move-result-object v0

    .line 11
    invoke-static {p1, p2, v0}, Landroidx/appcompat/widget/s;->j(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/u1;[I)V

    .line 14
    :cond_0
    return-void
.end method

.method private static d(Landroid/content/Context;Landroidx/appcompat/widget/s;I)Landroidx/appcompat/widget/u1;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1, p0, p2}, Landroidx/appcompat/widget/s;->f(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    new-instance p1, Landroidx/appcompat/widget/u1;

    .line 9
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 12
    const/4 p2, 0x1

    .line 13
    iput-boolean p2, p1, Landroidx/appcompat/widget/u1;->d:Z

    .line 15
    iput-object p0, p1, Landroidx/appcompat/widget/u1;->a:Landroid/content/res/ColorStateList;

    .line 17
    return-object p1

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method private y(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x2

    .line 5
    if-nez p5, :cond_b

    .line 7
    if-eqz p6, :cond_0

    .line 9
    goto :goto_8

    .line 10
    :cond_0
    if-nez p1, :cond_2

    .line 12
    if-nez p2, :cond_2

    .line 14
    if-nez p3, :cond_2

    .line 16
    if-eqz p4, :cond_1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    return-void

    .line 20
    :cond_2
    :goto_0
    iget-object p5, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 22
    invoke-virtual {p5}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 25
    move-result-object p5

    .line 26
    aget-object p6, p5, v2

    .line 28
    if-nez p6, :cond_8

    .line 30
    aget-object v4, p5, v3

    .line 32
    if-eqz v4, :cond_3

    .line 34
    goto :goto_5

    .line 35
    :cond_3
    iget-object p5, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 37
    invoke-virtual {p5}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    .line 40
    move-result-object p5

    .line 41
    iget-object p6, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 43
    if-eqz p1, :cond_4

    .line 45
    goto :goto_1

    .line 46
    :cond_4
    aget-object p1, p5, v2

    .line 48
    :goto_1
    if-eqz p2, :cond_5

    .line 50
    goto :goto_2

    .line 51
    :cond_5
    aget-object p2, p5, v1

    .line 53
    :goto_2
    if-eqz p3, :cond_6

    .line 55
    goto :goto_3

    .line 56
    :cond_6
    aget-object p3, p5, v3

    .line 58
    :goto_3
    if-eqz p4, :cond_7

    .line 60
    goto :goto_4

    .line 61
    :cond_7
    aget-object p4, p5, v0

    .line 63
    :goto_4
    invoke-virtual {p6, p1, p2, p3, p4}, Landroid/widget/TextView;->setCompoundDrawablesWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 66
    return-void

    .line 67
    :cond_8
    :goto_5
    if-eqz p2, :cond_9

    .line 69
    goto :goto_6

    .line 70
    :cond_9
    aget-object p2, p5, v1

    .line 72
    :goto_6
    if-eqz p4, :cond_a

    .line 74
    goto :goto_7

    .line 75
    :cond_a
    aget-object p4, p5, v0

    .line 77
    :goto_7
    iget-object p1, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 79
    aget-object p3, p5, v3

    .line 81
    invoke-virtual {p1, p6, p2, p3, p4}, Landroid/widget/TextView;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 84
    return-void

    .line 85
    :cond_b
    :goto_8
    iget-object p1, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 87
    invoke-virtual {p1}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 90
    move-result-object p1

    .line 91
    if-eqz p5, :cond_c

    .line 93
    goto :goto_9

    .line 94
    :cond_c
    aget-object p5, p1, v2

    .line 96
    :goto_9
    if-eqz p2, :cond_d

    .line 98
    goto :goto_a

    .line 99
    :cond_d
    aget-object p2, p1, v1

    .line 101
    :goto_a
    if-eqz p6, :cond_e

    .line 103
    goto :goto_b

    .line 104
    :cond_e
    aget-object p6, p1, v3

    .line 106
    :goto_b
    iget-object p3, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 108
    if-eqz p4, :cond_f

    .line 110
    goto :goto_c

    .line 111
    :cond_f
    aget-object p4, p1, v0

    .line 113
    :goto_c
    invoke-virtual {p3, p5, p2, p6, p4}, Landroid/widget/TextView;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 116
    return-void
.end method

.method private z()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->h:Landroidx/appcompat/widget/u1;

    .line 3
    iput-object v0, p0, Landroidx/appcompat/widget/h0;->b:Landroidx/appcompat/widget/u1;

    .line 5
    iput-object v0, p0, Landroidx/appcompat/widget/h0;->c:Landroidx/appcompat/widget/u1;

    .line 7
    iput-object v0, p0, Landroidx/appcompat/widget/h0;->d:Landroidx/appcompat/widget/u1;

    .line 9
    iput-object v0, p0, Landroidx/appcompat/widget/h0;->e:Landroidx/appcompat/widget/u1;

    .line 11
    iput-object v0, p0, Landroidx/appcompat/widget/h0;->f:Landroidx/appcompat/widget/u1;

    .line 13
    iput-object v0, p0, Landroidx/appcompat/widget/h0;->g:Landroidx/appcompat/widget/u1;

    .line 15
    return-void
.end method


# virtual methods
.method A(IF)V
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    sget-boolean v0, Landroidx/appcompat/widget/k2;->d:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-virtual {p0}, Landroidx/appcompat/widget/h0;->l()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-direct {p0, p1, p2}, Landroidx/appcompat/widget/h0;->B(IF)V

    .line 14
    :cond_0
    return-void
.end method

.method b()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->b:Landroidx/appcompat/widget/u1;

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->c:Landroidx/appcompat/widget/u1;

    .line 9
    if-nez v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->d:Landroidx/appcompat/widget/u1;

    .line 13
    if-nez v0, :cond_0

    .line 15
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->e:Landroidx/appcompat/widget/u1;

    .line 17
    if-eqz v0, :cond_1

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 21
    invoke-virtual {v0}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    .line 24
    move-result-object v0

    .line 25
    aget-object v3, v0, v2

    .line 27
    iget-object v4, p0, Landroidx/appcompat/widget/h0;->b:Landroidx/appcompat/widget/u1;

    .line 29
    invoke-direct {p0, v3, v4}, Landroidx/appcompat/widget/h0;->a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/u1;)V

    .line 32
    const/4 v3, 0x1

    .line 33
    aget-object v3, v0, v3

    .line 35
    iget-object v4, p0, Landroidx/appcompat/widget/h0;->c:Landroidx/appcompat/widget/u1;

    .line 37
    invoke-direct {p0, v3, v4}, Landroidx/appcompat/widget/h0;->a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/u1;)V

    .line 40
    aget-object v3, v0, v1

    .line 42
    iget-object v4, p0, Landroidx/appcompat/widget/h0;->d:Landroidx/appcompat/widget/u1;

    .line 44
    invoke-direct {p0, v3, v4}, Landroidx/appcompat/widget/h0;->a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/u1;)V

    .line 47
    const/4 v3, 0x3

    .line 48
    aget-object v0, v0, v3

    .line 50
    iget-object v3, p0, Landroidx/appcompat/widget/h0;->e:Landroidx/appcompat/widget/u1;

    .line 52
    invoke-direct {p0, v0, v3}, Landroidx/appcompat/widget/h0;->a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/u1;)V

    .line 55
    :cond_1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->f:Landroidx/appcompat/widget/u1;

    .line 57
    if-nez v0, :cond_3

    .line 59
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->g:Landroidx/appcompat/widget/u1;

    .line 61
    if-eqz v0, :cond_2

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    return-void

    .line 65
    :cond_3
    :goto_0
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 67
    invoke-virtual {v0}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 70
    move-result-object v0

    .line 71
    aget-object v2, v0, v2

    .line 73
    iget-object v3, p0, Landroidx/appcompat/widget/h0;->f:Landroidx/appcompat/widget/u1;

    .line 75
    invoke-direct {p0, v2, v3}, Landroidx/appcompat/widget/h0;->a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/u1;)V

    .line 78
    aget-object v0, v0, v1

    .line 80
    iget-object v1, p0, Landroidx/appcompat/widget/h0;->g:Landroidx/appcompat/widget/u1;

    .line 82
    invoke-direct {p0, v0, v1}, Landroidx/appcompat/widget/h0;->a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/u1;)V

    .line 85
    return-void
.end method

.method c()V
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->i:Landroidx/appcompat/widget/j0;

    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/widget/j0;->a()V

    .line 6
    return-void
.end method

.method e()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->i:Landroidx/appcompat/widget/j0;

    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/widget/j0;->f()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method f()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->i:Landroidx/appcompat/widget/j0;

    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/widget/j0;->g()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method g()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->i:Landroidx/appcompat/widget/j0;

    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/widget/j0;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method h()[I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->i:Landroidx/appcompat/widget/j0;

    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/widget/j0;->i()[I

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method i()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->i:Landroidx/appcompat/widget/j0;

    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/widget/j0;->j()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method j()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->h:Landroidx/appcompat/widget/u1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, v0, Landroidx/appcompat/widget/u1;->a:Landroid/content/res/ColorStateList;

    .line 7
    return-object v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return-object v0
.end method

.method k()Landroid/graphics/PorterDuff$Mode;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->h:Landroidx/appcompat/widget/u1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, v0, Landroidx/appcompat/widget/u1;->b:Landroid/graphics/PorterDuff$Mode;

    .line 7
    return-object v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return-object v0
.end method

.method l()Z
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->i:Landroidx/appcompat/widget/j0;

    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/widget/j0;->n()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method m(Landroid/util/AttributeSet;I)V
    .locals 13
    .param p1    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Landroidx/appcompat/widget/s;->b()Landroidx/appcompat/widget/s;

    .line 10
    move-result-object v1

    .line 11
    sget-object v2, Ld/a$m;->n0:[I

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static {v0, p1, v2, p2, v3}, Landroidx/appcompat/widget/w1;->G(Landroid/content/Context;Landroid/util/AttributeSet;[III)Landroidx/appcompat/widget/w1;

    .line 17
    move-result-object v2

    .line 18
    iget-object v4, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 20
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 23
    move-result-object v5

    .line 24
    sget-object v6, Ld/a$m;->n0:[I

    .line 26
    invoke-virtual {v2}, Landroidx/appcompat/widget/w1;->B()Landroid/content/res/TypedArray;

    .line 29
    move-result-object v8

    .line 30
    const/4 v10, 0x0

    .line 31
    move-object v7, p1

    .line 32
    move v9, p2

    .line 33
    invoke-static/range {v4 .. v10}, Landroidx/core/view/y1;->G1(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;II)V

    .line 36
    sget p1, Ld/a$m;->o0:I

    .line 38
    const/4 p2, -0x1

    .line 39
    invoke-virtual {v2, p1, p2}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 42
    move-result p1

    .line 43
    sget v4, Ld/a$m;->r0:I

    .line 45
    invoke-virtual {v2, v4}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_0

    .line 51
    sget v4, Ld/a$m;->r0:I

    .line 53
    invoke-virtual {v2, v4, v3}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 56
    move-result v4

    .line 57
    invoke-static {v0, v1, v4}, Landroidx/appcompat/widget/h0;->d(Landroid/content/Context;Landroidx/appcompat/widget/s;I)Landroidx/appcompat/widget/u1;

    .line 60
    move-result-object v4

    .line 61
    iput-object v4, p0, Landroidx/appcompat/widget/h0;->b:Landroidx/appcompat/widget/u1;

    .line 63
    :cond_0
    sget v4, Ld/a$m;->p0:I

    .line 65
    invoke-virtual {v2, v4}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 68
    move-result v4

    .line 69
    if-eqz v4, :cond_1

    .line 71
    sget v4, Ld/a$m;->p0:I

    .line 73
    invoke-virtual {v2, v4, v3}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 76
    move-result v4

    .line 77
    invoke-static {v0, v1, v4}, Landroidx/appcompat/widget/h0;->d(Landroid/content/Context;Landroidx/appcompat/widget/s;I)Landroidx/appcompat/widget/u1;

    .line 80
    move-result-object v4

    .line 81
    iput-object v4, p0, Landroidx/appcompat/widget/h0;->c:Landroidx/appcompat/widget/u1;

    .line 83
    :cond_1
    sget v4, Ld/a$m;->s0:I

    .line 85
    invoke-virtual {v2, v4}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 88
    move-result v4

    .line 89
    if-eqz v4, :cond_2

    .line 91
    sget v4, Ld/a$m;->s0:I

    .line 93
    invoke-virtual {v2, v4, v3}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 96
    move-result v4

    .line 97
    invoke-static {v0, v1, v4}, Landroidx/appcompat/widget/h0;->d(Landroid/content/Context;Landroidx/appcompat/widget/s;I)Landroidx/appcompat/widget/u1;

    .line 100
    move-result-object v4

    .line 101
    iput-object v4, p0, Landroidx/appcompat/widget/h0;->d:Landroidx/appcompat/widget/u1;

    .line 103
    :cond_2
    sget v4, Ld/a$m;->q0:I

    .line 105
    invoke-virtual {v2, v4}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 108
    move-result v4

    .line 109
    if-eqz v4, :cond_3

    .line 111
    sget v4, Ld/a$m;->q0:I

    .line 113
    invoke-virtual {v2, v4, v3}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 116
    move-result v4

    .line 117
    invoke-static {v0, v1, v4}, Landroidx/appcompat/widget/h0;->d(Landroid/content/Context;Landroidx/appcompat/widget/s;I)Landroidx/appcompat/widget/u1;

    .line 120
    move-result-object v4

    .line 121
    iput-object v4, p0, Landroidx/appcompat/widget/h0;->e:Landroidx/appcompat/widget/u1;

    .line 123
    :cond_3
    sget v4, Ld/a$m;->t0:I

    .line 125
    invoke-virtual {v2, v4}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 128
    move-result v4

    .line 129
    if-eqz v4, :cond_4

    .line 131
    sget v4, Ld/a$m;->t0:I

    .line 133
    invoke-virtual {v2, v4, v3}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 136
    move-result v4

    .line 137
    invoke-static {v0, v1, v4}, Landroidx/appcompat/widget/h0;->d(Landroid/content/Context;Landroidx/appcompat/widget/s;I)Landroidx/appcompat/widget/u1;

    .line 140
    move-result-object v4

    .line 141
    iput-object v4, p0, Landroidx/appcompat/widget/h0;->f:Landroidx/appcompat/widget/u1;

    .line 143
    :cond_4
    sget v4, Ld/a$m;->u0:I

    .line 145
    invoke-virtual {v2, v4}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 148
    move-result v4

    .line 149
    if-eqz v4, :cond_5

    .line 151
    sget v4, Ld/a$m;->u0:I

    .line 153
    invoke-virtual {v2, v4, v3}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 156
    move-result v4

    .line 157
    invoke-static {v0, v1, v4}, Landroidx/appcompat/widget/h0;->d(Landroid/content/Context;Landroidx/appcompat/widget/s;I)Landroidx/appcompat/widget/u1;

    .line 160
    move-result-object v4

    .line 161
    iput-object v4, p0, Landroidx/appcompat/widget/h0;->g:Landroidx/appcompat/widget/u1;

    .line 163
    :cond_5
    invoke-virtual {v2}, Landroidx/appcompat/widget/w1;->I()V

    .line 166
    iget-object v2, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 168
    invoke-virtual {v2}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    .line 171
    move-result-object v2

    .line 172
    instance-of v2, v2, Landroid/text/method/PasswordTransformationMethod;

    .line 174
    const/4 v4, 0x1

    .line 175
    const/4 v5, 0x0

    .line 176
    if-eq p1, p2, :cond_9

    .line 178
    sget-object v6, Ld/a$m;->c6:[I

    .line 180
    invoke-static {v0, p1, v6}, Landroidx/appcompat/widget/w1;->E(Landroid/content/Context;I[I)Landroidx/appcompat/widget/w1;

    .line 183
    move-result-object p1

    .line 184
    if-nez v2, :cond_6

    .line 186
    sget v6, Ld/a$m;->r6:I

    .line 188
    invoke-virtual {p1, v6}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 191
    move-result v6

    .line 192
    if-eqz v6, :cond_6

    .line 194
    sget v6, Ld/a$m;->r6:I

    .line 196
    invoke-virtual {p1, v6, v3}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    .line 199
    move-result v6

    .line 200
    move v8, v4

    .line 201
    goto :goto_0

    .line 202
    :cond_6
    move v6, v3

    .line 203
    move v8, v6

    .line 204
    :goto_0
    invoke-direct {p0, v0, p1}, Landroidx/appcompat/widget/h0;->C(Landroid/content/Context;Landroidx/appcompat/widget/w1;)V

    .line 207
    sget v10, Ld/a$m;->s6:I

    .line 209
    invoke-virtual {p1, v10}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 212
    move-result v10

    .line 213
    if-eqz v10, :cond_7

    .line 215
    sget v10, Ld/a$m;->s6:I

    .line 217
    invoke-virtual {p1, v10}, Landroidx/appcompat/widget/w1;->w(I)Ljava/lang/String;

    .line 220
    move-result-object v10

    .line 221
    goto :goto_1

    .line 222
    :cond_7
    move-object v10, v5

    .line 223
    :goto_1
    sget v11, Ld/a$m;->q6:I

    .line 225
    invoke-virtual {p1, v11}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 228
    move-result v11

    .line 229
    if-eqz v11, :cond_8

    .line 231
    sget v11, Ld/a$m;->q6:I

    .line 233
    invoke-virtual {p1, v11}, Landroidx/appcompat/widget/w1;->w(I)Ljava/lang/String;

    .line 236
    move-result-object v11

    .line 237
    goto :goto_2

    .line 238
    :cond_8
    move-object v11, v5

    .line 239
    :goto_2
    invoke-virtual {p1}, Landroidx/appcompat/widget/w1;->I()V

    .line 242
    goto :goto_3

    .line 243
    :cond_9
    move v6, v3

    .line 244
    move v8, v6

    .line 245
    move-object v10, v5

    .line 246
    move-object v11, v10

    .line 247
    :goto_3
    sget-object p1, Ld/a$m;->c6:[I

    .line 249
    invoke-static {v0, v7, p1, v9, v3}, Landroidx/appcompat/widget/w1;->G(Landroid/content/Context;Landroid/util/AttributeSet;[III)Landroidx/appcompat/widget/w1;

    .line 252
    move-result-object p1

    .line 253
    if-nez v2, :cond_a

    .line 255
    sget v12, Ld/a$m;->r6:I

    .line 257
    invoke-virtual {p1, v12}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 260
    move-result v12

    .line 261
    if-eqz v12, :cond_a

    .line 263
    sget v6, Ld/a$m;->r6:I

    .line 265
    invoke-virtual {p1, v6, v3}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    .line 268
    move-result v6

    .line 269
    goto :goto_4

    .line 270
    :cond_a
    move v4, v8

    .line 271
    :goto_4
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 273
    sget v12, Ld/a$m;->s6:I

    .line 275
    invoke-virtual {p1, v12}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 278
    move-result v12

    .line 279
    if-eqz v12, :cond_b

    .line 281
    sget v10, Ld/a$m;->s6:I

    .line 283
    invoke-virtual {p1, v10}, Landroidx/appcompat/widget/w1;->w(I)Ljava/lang/String;

    .line 286
    move-result-object v10

    .line 287
    :cond_b
    sget v12, Ld/a$m;->q6:I

    .line 289
    invoke-virtual {p1, v12}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 292
    move-result v12

    .line 293
    if-eqz v12, :cond_c

    .line 295
    sget v11, Ld/a$m;->q6:I

    .line 297
    invoke-virtual {p1, v11}, Landroidx/appcompat/widget/w1;->w(I)Ljava/lang/String;

    .line 300
    move-result-object v11

    .line 301
    :cond_c
    const/16 v12, 0x1c

    .line 303
    if-lt v8, v12, :cond_d

    .line 305
    sget v8, Ld/a$m;->d6:I

    .line 307
    invoke-virtual {p1, v8}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 310
    move-result v8

    .line 311
    if-eqz v8, :cond_d

    .line 313
    sget v8, Ld/a$m;->d6:I

    .line 315
    invoke-virtual {p1, v8, p2}, Landroidx/appcompat/widget/w1;->g(II)I

    .line 318
    move-result v8

    .line 319
    if-nez v8, :cond_d

    .line 321
    iget-object v8, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 323
    const/4 v12, 0x0

    .line 324
    invoke-virtual {v8, v3, v12}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 327
    :cond_d
    invoke-direct {p0, v0, p1}, Landroidx/appcompat/widget/h0;->C(Landroid/content/Context;Landroidx/appcompat/widget/w1;)V

    .line 330
    invoke-virtual {p1}, Landroidx/appcompat/widget/w1;->I()V

    .line 333
    if-nez v2, :cond_e

    .line 335
    if-eqz v4, :cond_e

    .line 337
    invoke-virtual {p0, v6}, Landroidx/appcompat/widget/h0;->s(Z)V

    .line 340
    :cond_e
    iget-object p1, p0, Landroidx/appcompat/widget/h0;->l:Landroid/graphics/Typeface;

    .line 342
    if-eqz p1, :cond_10

    .line 344
    iget v2, p0, Landroidx/appcompat/widget/h0;->k:I

    .line 346
    if-ne v2, p2, :cond_f

    .line 348
    iget-object v2, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 350
    iget v4, p0, Landroidx/appcompat/widget/h0;->j:I

    .line 352
    invoke-virtual {v2, p1, v4}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 355
    goto :goto_5

    .line 356
    :cond_f
    iget-object v2, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 358
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 361
    :cond_10
    :goto_5
    if-eqz v11, :cond_11

    .line 363
    iget-object p1, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 365
    invoke-static {p1, v11}, Landroidx/appcompat/widget/h0$e;->d(Landroid/widget/TextView;Ljava/lang/String;)Z

    .line 368
    :cond_11
    if-eqz v10, :cond_12

    .line 370
    iget-object p1, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 372
    invoke-static {v10}, Landroidx/appcompat/widget/h0$d;->a(Ljava/lang/String;)Landroid/os/LocaleList;

    .line 375
    move-result-object v2

    .line 376
    invoke-static {p1, v2}, Landroidx/appcompat/widget/h0$d;->b(Landroid/widget/TextView;Landroid/os/LocaleList;)V

    .line 379
    :cond_12
    iget-object p1, p0, Landroidx/appcompat/widget/h0;->i:Landroidx/appcompat/widget/j0;

    .line 381
    invoke-virtual {p1, v7, v9}, Landroidx/appcompat/widget/j0;->o(Landroid/util/AttributeSet;I)V

    .line 384
    sget-boolean p1, Landroidx/appcompat/widget/k2;->d:Z

    .line 386
    const/high16 v2, -0x40800000    # -1.0f

    .line 388
    if-eqz p1, :cond_14

    .line 390
    iget-object p1, p0, Landroidx/appcompat/widget/h0;->i:Landroidx/appcompat/widget/j0;

    .line 392
    invoke-virtual {p1}, Landroidx/appcompat/widget/j0;->j()I

    .line 395
    move-result p1

    .line 396
    if-eqz p1, :cond_14

    .line 398
    iget-object p1, p0, Landroidx/appcompat/widget/h0;->i:Landroidx/appcompat/widget/j0;

    .line 400
    invoke-virtual {p1}, Landroidx/appcompat/widget/j0;->i()[I

    .line 403
    move-result-object p1

    .line 404
    array-length v4, p1

    .line 405
    if-lez v4, :cond_14

    .line 407
    iget-object v4, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 409
    invoke-static {v4}, Landroidx/appcompat/widget/h0$e;->a(Landroid/widget/TextView;)I

    .line 412
    move-result v4

    .line 413
    int-to-float v4, v4

    .line 414
    cmpl-float v4, v4, v2

    .line 416
    if-eqz v4, :cond_13

    .line 418
    iget-object p1, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 420
    iget-object v4, p0, Landroidx/appcompat/widget/h0;->i:Landroidx/appcompat/widget/j0;

    .line 422
    invoke-virtual {v4}, Landroidx/appcompat/widget/j0;->g()I

    .line 425
    move-result v4

    .line 426
    iget-object v6, p0, Landroidx/appcompat/widget/h0;->i:Landroidx/appcompat/widget/j0;

    .line 428
    invoke-virtual {v6}, Landroidx/appcompat/widget/j0;->f()I

    .line 431
    move-result v6

    .line 432
    iget-object v8, p0, Landroidx/appcompat/widget/h0;->i:Landroidx/appcompat/widget/j0;

    .line 434
    invoke-virtual {v8}, Landroidx/appcompat/widget/j0;->h()I

    .line 437
    move-result v8

    .line 438
    invoke-static {p1, v4, v6, v8, v3}, Landroidx/appcompat/widget/h0$e;->b(Landroid/widget/TextView;IIII)V

    .line 441
    goto :goto_6

    .line 442
    :cond_13
    iget-object v4, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 444
    invoke-static {v4, p1, v3}, Landroidx/appcompat/widget/h0$e;->c(Landroid/widget/TextView;[II)V

    .line 447
    :cond_14
    :goto_6
    sget-object p1, Ld/a$m;->v0:[I

    .line 449
    invoke-static {v0, v7, p1}, Landroidx/appcompat/widget/w1;->F(Landroid/content/Context;Landroid/util/AttributeSet;[I)Landroidx/appcompat/widget/w1;

    .line 452
    move-result-object p1

    .line 453
    sget v3, Ld/a$m;->E0:I

    .line 455
    invoke-virtual {p1, v3, p2}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 458
    move-result v3

    .line 459
    if-eq v3, p2, :cond_15

    .line 461
    invoke-virtual {v1, v0, v3}, Landroidx/appcompat/widget/s;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 464
    move-result-object v3

    .line 465
    move-object v7, v3

    .line 466
    goto :goto_7

    .line 467
    :cond_15
    move-object v7, v5

    .line 468
    :goto_7
    sget v3, Ld/a$m;->J0:I

    .line 470
    invoke-virtual {p1, v3, p2}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 473
    move-result v3

    .line 474
    if-eq v3, p2, :cond_16

    .line 476
    invoke-virtual {v1, v0, v3}, Landroidx/appcompat/widget/s;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 479
    move-result-object v3

    .line 480
    move-object v8, v3

    .line 481
    goto :goto_8

    .line 482
    :cond_16
    move-object v8, v5

    .line 483
    :goto_8
    sget v3, Ld/a$m;->F0:I

    .line 485
    invoke-virtual {p1, v3, p2}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 488
    move-result v3

    .line 489
    if-eq v3, p2, :cond_17

    .line 491
    invoke-virtual {v1, v0, v3}, Landroidx/appcompat/widget/s;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 494
    move-result-object v3

    .line 495
    move-object v9, v3

    .line 496
    goto :goto_9

    .line 497
    :cond_17
    move-object v9, v5

    .line 498
    :goto_9
    sget v3, Ld/a$m;->C0:I

    .line 500
    invoke-virtual {p1, v3, p2}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 503
    move-result v3

    .line 504
    if-eq v3, p2, :cond_18

    .line 506
    invoke-virtual {v1, v0, v3}, Landroidx/appcompat/widget/s;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 509
    move-result-object v3

    .line 510
    move-object v10, v3

    .line 511
    goto :goto_a

    .line 512
    :cond_18
    move-object v10, v5

    .line 513
    :goto_a
    sget v3, Ld/a$m;->G0:I

    .line 515
    invoke-virtual {p1, v3, p2}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 518
    move-result v3

    .line 519
    if-eq v3, p2, :cond_19

    .line 521
    invoke-virtual {v1, v0, v3}, Landroidx/appcompat/widget/s;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 524
    move-result-object v3

    .line 525
    move-object v11, v3

    .line 526
    goto :goto_b

    .line 527
    :cond_19
    move-object v11, v5

    .line 528
    :goto_b
    sget v3, Ld/a$m;->D0:I

    .line 530
    invoke-virtual {p1, v3, p2}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 533
    move-result v3

    .line 534
    if-eq v3, p2, :cond_1a

    .line 536
    invoke-virtual {v1, v0, v3}, Landroidx/appcompat/widget/s;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 539
    move-result-object v0

    .line 540
    move-object v12, v0

    .line 541
    :goto_c
    move-object v6, p0

    .line 542
    goto :goto_d

    .line 543
    :cond_1a
    move-object v12, v5

    .line 544
    goto :goto_c

    .line 545
    :goto_d
    invoke-direct/range {v6 .. v12}, Landroidx/appcompat/widget/h0;->y(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 548
    sget v0, Ld/a$m;->H0:I

    .line 550
    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 553
    move-result v0

    .line 554
    if-eqz v0, :cond_1b

    .line 556
    sget v0, Ld/a$m;->H0:I

    .line 558
    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/w1;->d(I)Landroid/content/res/ColorStateList;

    .line 561
    move-result-object v0

    .line 562
    iget-object v1, v6, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 564
    invoke-static {v1, v0}, Landroidx/core/widget/q;->s(Landroid/widget/TextView;Landroid/content/res/ColorStateList;)V

    .line 567
    :cond_1b
    sget v0, Ld/a$m;->I0:I

    .line 569
    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 572
    move-result v0

    .line 573
    if-eqz v0, :cond_1c

    .line 575
    sget v0, Ld/a$m;->I0:I

    .line 577
    invoke-virtual {p1, v0, p2}, Landroidx/appcompat/widget/w1;->o(II)I

    .line 580
    move-result v0

    .line 581
    invoke-static {v0, v5}, Landroidx/appcompat/widget/t0;->e(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 584
    move-result-object v0

    .line 585
    iget-object v1, v6, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 587
    invoke-static {v1, v0}, Landroidx/core/widget/q;->t(Landroid/widget/TextView;Landroid/graphics/PorterDuff$Mode;)V

    .line 590
    :cond_1c
    sget v0, Ld/a$m;->L0:I

    .line 592
    invoke-virtual {p1, v0, p2}, Landroidx/appcompat/widget/w1;->g(II)I

    .line 595
    move-result v0

    .line 596
    sget v1, Ld/a$m;->O0:I

    .line 598
    invoke-virtual {p1, v1, p2}, Landroidx/appcompat/widget/w1;->g(II)I

    .line 601
    move-result v1

    .line 602
    sget v3, Ld/a$m;->P0:I

    .line 604
    invoke-virtual {p1, v3}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 607
    move-result v3

    .line 608
    if-eqz v3, :cond_1e

    .line 610
    sget v3, Ld/a$m;->P0:I

    .line 612
    invoke-virtual {p1, v3}, Landroidx/appcompat/widget/w1;->H(I)Landroid/util/TypedValue;

    .line 615
    move-result-object v3

    .line 616
    if-eqz v3, :cond_1d

    .line 618
    iget v4, v3, Landroid/util/TypedValue;->type:I

    .line 620
    const/4 v5, 0x5

    .line 621
    if-ne v4, v5, :cond_1d

    .line 623
    iget v3, v3, Landroid/util/TypedValue;->data:I

    .line 625
    and-int/lit8 v4, v3, 0xf

    .line 627
    invoke-static {v3}, Landroid/util/TypedValue;->complexToFloat(I)F

    .line 630
    move-result v3

    .line 631
    goto :goto_e

    .line 632
    :cond_1d
    sget v3, Ld/a$m;->P0:I

    .line 634
    invoke-virtual {p1, v3, p2}, Landroidx/appcompat/widget/w1;->g(II)I

    .line 637
    move-result v3

    .line 638
    int-to-float v3, v3

    .line 639
    move v4, p2

    .line 640
    goto :goto_e

    .line 641
    :cond_1e
    move v4, p2

    .line 642
    move v3, v2

    .line 643
    :goto_e
    invoke-virtual {p1}, Landroidx/appcompat/widget/w1;->I()V

    .line 646
    if-eq v0, p2, :cond_1f

    .line 648
    iget-object p1, v6, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 650
    invoke-static {p1, v0}, Landroidx/core/widget/q;->y(Landroid/widget/TextView;I)V

    .line 653
    :cond_1f
    if-eq v1, p2, :cond_20

    .line 655
    iget-object p1, v6, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 657
    invoke-static {p1, v1}, Landroidx/core/widget/q;->z(Landroid/widget/TextView;I)V

    .line 660
    :cond_20
    cmpl-float p1, v3, v2

    .line 662
    if-eqz p1, :cond_22

    .line 664
    if-ne v4, p2, :cond_21

    .line 666
    iget-object p1, v6, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 668
    float-to-int p2, v3

    .line 669
    invoke-static {p1, p2}, Landroidx/core/widget/q;->A(Landroid/widget/TextView;I)V

    .line 672
    return-void

    .line 673
    :cond_21
    iget-object p1, v6, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 675
    invoke-static {p1, v4, v3}, Landroidx/core/widget/q;->B(Landroid/widget/TextView;IF)V

    .line 678
    :cond_22
    return-void
.end method

.method n(Ljava/lang/ref/WeakReference;Landroid/graphics/Typeface;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/widget/TextView;",
            ">;",
            "Landroid/graphics/Typeface;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/appcompat/widget/h0;->m:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iput-object p2, p0, Landroidx/appcompat/widget/h0;->l:Landroid/graphics/Typeface;

    .line 7
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroid/widget/TextView;

    .line 13
    if-eqz p1, :cond_1

    .line 15
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    iget v0, p0, Landroidx/appcompat/widget/h0;->j:I

    .line 23
    new-instance v1, Landroidx/appcompat/widget/h0$b;

    .line 25
    invoke-direct {v1, p0, p1, p2, v0}, Landroidx/appcompat/widget/h0$b;-><init>(Landroidx/appcompat/widget/h0;Landroid/widget/TextView;Landroid/graphics/Typeface;I)V

    .line 28
    invoke-virtual {p1, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 31
    return-void

    .line 32
    :cond_0
    iget v0, p0, Landroidx/appcompat/widget/h0;->j:I

    .line 34
    invoke-virtual {p1, p2, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 37
    :cond_1
    return-void
.end method

.method o(ZIIII)V
    .locals 0
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    sget-boolean p1, Landroidx/appcompat/widget/k2;->d:Z

    .line 3
    if-nez p1, :cond_0

    .line 5
    invoke-virtual {p0}, Landroidx/appcompat/widget/h0;->c()V

    .line 8
    :cond_0
    return-void
.end method

.method p()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/widget/h0;->b()V

    .line 4
    return-void
.end method

.method q(Landroid/content/Context;I)V
    .locals 3

    .prologue
    .line 1
    sget-object v0, Ld/a$m;->c6:[I

    .line 3
    invoke-static {p1, p2, v0}, Landroidx/appcompat/widget/w1;->E(Landroid/content/Context;I[I)Landroidx/appcompat/widget/w1;

    .line 6
    move-result-object p2

    .line 7
    sget v0, Ld/a$m;->r6:I

    .line 9
    invoke-virtual {p2, v0}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    sget v0, Ld/a$m;->r6:I

    .line 18
    invoke-virtual {p2, v0, v1}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    .line 21
    move-result v0

    .line 22
    invoke-virtual {p0, v0}, Landroidx/appcompat/widget/h0;->s(Z)V

    .line 25
    :cond_0
    sget v0, Ld/a$m;->d6:I

    .line 27
    invoke-virtual {p2, v0}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    sget v0, Ld/a$m;->d6:I

    .line 35
    const/4 v2, -0x1

    .line 36
    invoke-virtual {p2, v0, v2}, Landroidx/appcompat/widget/w1;->g(II)I

    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_1

    .line 42
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 44
    const/4 v2, 0x0

    .line 45
    invoke-virtual {v0, v1, v2}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 48
    :cond_1
    invoke-direct {p0, p1, p2}, Landroidx/appcompat/widget/h0;->C(Landroid/content/Context;Landroidx/appcompat/widget/w1;)V

    .line 51
    sget p1, Ld/a$m;->q6:I

    .line 53
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 56
    move-result p1

    .line 57
    if-eqz p1, :cond_2

    .line 59
    sget p1, Ld/a$m;->q6:I

    .line 61
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/w1;->w(I)Ljava/lang/String;

    .line 64
    move-result-object p1

    .line 65
    if-eqz p1, :cond_2

    .line 67
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 69
    invoke-static {v0, p1}, Landroidx/appcompat/widget/h0$e;->d(Landroid/widget/TextView;Ljava/lang/String;)Z

    .line 72
    :cond_2
    invoke-virtual {p2}, Landroidx/appcompat/widget/w1;->I()V

    .line 75
    iget-object p1, p0, Landroidx/appcompat/widget/h0;->l:Landroid/graphics/Typeface;

    .line 77
    if-eqz p1, :cond_3

    .line 79
    iget-object p2, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 81
    iget v0, p0, Landroidx/appcompat/widget/h0;->j:I

    .line 83
    invoke-virtual {p2, p1, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 86
    :cond_3
    return-void
.end method

.method r(Landroid/widget/TextView;Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;)V
    .locals 2
    .param p1    # Landroid/widget/TextView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/view/inputmethod/InputConnection;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroid/view/inputmethod/EditorInfo;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1e

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    if-eqz p2, :cond_0

    .line 9
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 12
    move-result-object p1

    .line 13
    invoke-static {p3, p1}, Landroidx/core/view/inputmethod/a;->k(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;)V

    .line 16
    :cond_0
    return-void
.end method

.method s(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->a:Landroid/widget/TextView;

    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setAllCaps(Z)V

    .line 6
    return-void
.end method

.method t(IIII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->i:Landroidx/appcompat/widget/j0;

    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/appcompat/widget/j0;->p(IIII)V

    .line 6
    return-void
.end method

.method u([II)V
    .locals 1
    .param p1    # [I
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->i:Landroidx/appcompat/widget/j0;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/appcompat/widget/j0;->q([II)V

    .line 6
    return-void
.end method

.method v(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->i:Landroidx/appcompat/widget/j0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/j0;->r(I)V

    .line 6
    return-void
.end method

.method w(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->h:Landroidx/appcompat/widget/u1;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/appcompat/widget/u1;

    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/appcompat/widget/h0;->h:Landroidx/appcompat/widget/u1;

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->h:Landroidx/appcompat/widget/u1;

    .line 14
    iput-object p1, v0, Landroidx/appcompat/widget/u1;->a:Landroid/content/res/ColorStateList;

    .line 16
    if-eqz p1, :cond_1

    .line 18
    const/4 p1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 p1, 0x0

    .line 21
    :goto_0
    iput-boolean p1, v0, Landroidx/appcompat/widget/u1;->d:Z

    .line 23
    invoke-direct {p0}, Landroidx/appcompat/widget/h0;->z()V

    .line 26
    return-void
.end method

.method x(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1
    .param p1    # Landroid/graphics/PorterDuff$Mode;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->h:Landroidx/appcompat/widget/u1;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/appcompat/widget/u1;

    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/appcompat/widget/h0;->h:Landroidx/appcompat/widget/u1;

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/h0;->h:Landroidx/appcompat/widget/u1;

    .line 14
    iput-object p1, v0, Landroidx/appcompat/widget/u1;->b:Landroid/graphics/PorterDuff$Mode;

    .line 16
    if-eqz p1, :cond_1

    .line 18
    const/4 p1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 p1, 0x0

    .line 21
    :goto_0
    iput-boolean p1, v0, Landroidx/appcompat/widget/u1;->c:Z

    .line 23
    invoke-direct {p0}, Landroidx/appcompat/widget/h0;->z()V

    .line 26
    return-void
.end method
