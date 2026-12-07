.class final Lcom/google/android/material/focus/FocusRingDrawable$c;
.super Landroid/graphics/drawable/Drawable$ConstantState;
.source "FocusRingDrawable.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/focus/FocusRingDrawable;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# instance fields
.field a:Landroid/graphics/drawable/Drawable$ConstantState;

.field b:I

.field private c:Z

.field private d:I

.field private e:Z

.field private f:I

.field private g:I

.field private h:I

.field private i:I

.field private j:F

.field private k:I

.field private l:F

.field private m:I

.field private n:F

.field private o:I

.field private p:F

.field private q:I

.field private r:F

.field private s:I

.field private t:Lcom/google/android/material/shape/q;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private u:I

.field private v:I

.field private w:Landroid/graphics/Rect;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private x:[I
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/google/android/material/focus/FocusRingDrawable$c;)V
    .locals 2
    .param p1    # Lcom/google/android/material/focus/FocusRingDrawable$c;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->b:I

    .line 7
    iput-boolean v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->c:Z

    .line 9
    const/high16 v1, -0x80000000

    .line 11
    iput v1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->d:I

    .line 13
    iput-boolean v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->e:Z

    .line 15
    iput v1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->f:I

    .line 17
    iput v1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->g:I

    .line 19
    iput v1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->h:I

    .line 21
    iput v1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->i:I

    .line 23
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 25
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->j:F

    .line 27
    iput v1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->k:I

    .line 29
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->l:F

    .line 31
    iput v1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->m:I

    .line 33
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->n:F

    .line 35
    iput v1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->o:I

    .line 37
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->p:F

    .line 39
    iput v1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->q:I

    .line 41
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->r:F

    .line 43
    iput v1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->s:I

    .line 45
    const/4 v0, 0x0

    .line 46
    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->t:Lcom/google/android/material/shape/q;

    .line 48
    iput v1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->u:I

    .line 50
    iput v1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->v:I

    .line 52
    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->w:Landroid/graphics/Rect;

    .line 54
    invoke-static {}, Lcom/google/android/material/focus/FocusRingDrawable;->c()[I

    .line 57
    move-result-object v0

    .line 58
    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->x:[I

    .line 60
    if-eqz p1, :cond_3

    .line 62
    iget-object v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->a:Landroid/graphics/drawable/Drawable$ConstantState;

    .line 64
    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->a:Landroid/graphics/drawable/Drawable$ConstantState;

    .line 66
    iget v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->b:I

    .line 68
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->b:I

    .line 70
    iget-boolean v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->c:Z

    .line 72
    iput-boolean v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->c:Z

    .line 74
    iget v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->d:I

    .line 76
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->d:I

    .line 78
    iget-boolean v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->e:Z

    .line 80
    iput-boolean v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->e:Z

    .line 82
    iget v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->f:I

    .line 84
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->f:I

    .line 86
    iget v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->g:I

    .line 88
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->g:I

    .line 90
    iget v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->h:I

    .line 92
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->h:I

    .line 94
    iget v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->i:I

    .line 96
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->i:I

    .line 98
    iget v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->j:F

    .line 100
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->j:F

    .line 102
    iget v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->k:I

    .line 104
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->k:I

    .line 106
    iget v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->l:F

    .line 108
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->l:F

    .line 110
    iget v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->m:I

    .line 112
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->m:I

    .line 114
    iget v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->n:F

    .line 116
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->n:F

    .line 118
    iget v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->o:I

    .line 120
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->o:I

    .line 122
    iget v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->p:F

    .line 124
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->p:F

    .line 126
    iget v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->q:I

    .line 128
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->q:I

    .line 130
    iget v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->r:F

    .line 132
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->r:F

    .line 134
    iget v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->s:I

    .line 136
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->s:I

    .line 138
    iget v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->u:I

    .line 140
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->u:I

    .line 142
    iget v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->v:I

    .line 144
    iput v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->v:I

    .line 146
    iget-object v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->t:Lcom/google/android/material/shape/q;

    .line 148
    instance-of v1, v0, Lcom/google/android/material/shape/r;

    .line 150
    if-eqz v1, :cond_0

    .line 152
    check-cast v0, Lcom/google/android/material/shape/r;

    .line 154
    invoke-virtual {v0}, Lcom/google/android/material/shape/r;->F()Lcom/google/android/material/shape/r$b;

    .line 157
    move-result-object v0

    .line 158
    invoke-virtual {v0}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 161
    move-result-object v0

    .line 162
    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->t:Lcom/google/android/material/shape/q;

    .line 164
    goto :goto_0

    .line 165
    :cond_0
    instance-of v1, v0, Lcom/google/android/material/shape/b0;

    .line 167
    if-eqz v1, :cond_1

    .line 169
    check-cast v0, Lcom/google/android/material/shape/b0;

    .line 171
    invoke-virtual {v0}, Lcom/google/android/material/shape/b0;->n()Lcom/google/android/material/shape/b0$b;

    .line 174
    move-result-object v0

    .line 175
    invoke-virtual {v0}, Lcom/google/android/material/shape/b0$b;->j()Lcom/google/android/material/shape/b0;

    .line 178
    move-result-object v0

    .line 179
    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->t:Lcom/google/android/material/shape/q;

    .line 181
    goto :goto_0

    .line 182
    :cond_1
    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->t:Lcom/google/android/material/shape/q;

    .line 184
    :goto_0
    iget-object v0, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->w:Landroid/graphics/Rect;

    .line 186
    if-eqz v0, :cond_2

    .line 188
    new-instance v0, Landroid/graphics/Rect;

    .line 190
    iget-object v1, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->w:Landroid/graphics/Rect;

    .line 192
    invoke-direct {v0, v1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 195
    iput-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->w:Landroid/graphics/Rect;

    .line 197
    :cond_2
    iget-object p1, p1, Lcom/google/android/material/focus/FocusRingDrawable$c;->x:[I

    .line 199
    array-length v0, p1

    .line 200
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([II)[I

    .line 203
    move-result-object p1

    .line 204
    iput-object p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->x:[I

    .line 206
    :cond_3
    return-void
.end method

.method static synthetic A(Lcom/google/android/material/focus/FocusRingDrawable$c;)[I
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->x:[I

    .line 3
    return-object p0
.end method

.method static synthetic B(Lcom/google/android/material/focus/FocusRingDrawable$c;[I)[I
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->x:[I

    .line 3
    return-object p1
.end method

.method static synthetic C(Lcom/google/android/material/focus/FocusRingDrawable$c;)Landroid/graphics/Rect;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->w:Landroid/graphics/Rect;

    .line 3
    return-object p0
.end method

.method static synthetic D(Lcom/google/android/material/focus/FocusRingDrawable$c;Landroid/graphics/Rect;)Landroid/graphics/Rect;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->w:Landroid/graphics/Rect;

    .line 3
    return-object p1
.end method

.method static synthetic E(Lcom/google/android/material/focus/FocusRingDrawable$c;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->e:Z

    .line 3
    return p0
.end method

.method static synthetic F(Lcom/google/android/material/focus/FocusRingDrawable$c;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->e:Z

    .line 3
    return p1
.end method

.method static synthetic G(Lcom/google/android/material/focus/FocusRingDrawable$c;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->g:I

    .line 3
    return p0
.end method

.method static synthetic H(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->g:I

    .line 3
    return p1
.end method

.method static synthetic I(Lcom/google/android/material/focus/FocusRingDrawable$c;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->f:I

    .line 3
    return p0
.end method

.method static synthetic J(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->f:I

    .line 3
    return p1
.end method

.method static synthetic K(Lcom/google/android/material/focus/FocusRingDrawable$c;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->i:I

    .line 3
    return p0
.end method

.method static synthetic L(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->i:I

    .line 3
    return p1
.end method

.method static synthetic M(Lcom/google/android/material/focus/FocusRingDrawable$c;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->h:I

    .line 3
    return p0
.end method

.method static synthetic N(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->h:I

    .line 3
    return p1
.end method

.method static synthetic O(Lcom/google/android/material/focus/FocusRingDrawable$c;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->k:I

    .line 3
    return p0
.end method

.method static synthetic P(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->k:I

    .line 3
    return p1
.end method

.method static synthetic Q(Lcom/google/android/material/focus/FocusRingDrawable$c;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->j:F

    .line 3
    return p0
.end method

.method static synthetic R(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->j:F

    .line 3
    return p1
.end method

.method static synthetic a(Lcom/google/android/material/focus/FocusRingDrawable$c;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->d:I

    .line 3
    return p0
.end method

.method static synthetic b(Lcom/google/android/material/focus/FocusRingDrawable$c;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->m:I

    .line 3
    return p0
.end method

.method static synthetic c(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->m:I

    .line 3
    return p1
.end method

.method static synthetic d(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->d:I

    .line 3
    return p1
.end method

.method static synthetic e(Lcom/google/android/material/focus/FocusRingDrawable$c;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->l:F

    .line 3
    return p0
.end method

.method static synthetic f(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->l:F

    .line 3
    return p1
.end method

.method static synthetic g(Lcom/google/android/material/focus/FocusRingDrawable$c;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->o:I

    .line 3
    return p0
.end method

.method static synthetic h(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->o:I

    .line 3
    return p1
.end method

.method static synthetic i(Lcom/google/android/material/focus/FocusRingDrawable$c;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->n:F

    .line 3
    return p0
.end method

.method static synthetic j(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->n:F

    .line 3
    return p1
.end method

.method static synthetic k(Lcom/google/android/material/focus/FocusRingDrawable$c;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->q:I

    .line 3
    return p0
.end method

.method static synthetic l(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->q:I

    .line 3
    return p1
.end method

.method static synthetic m(Lcom/google/android/material/focus/FocusRingDrawable$c;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->p:F

    .line 3
    return p0
.end method

.method static synthetic n(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->p:F

    .line 3
    return p1
.end method

.method static synthetic o(Lcom/google/android/material/focus/FocusRingDrawable$c;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->s:I

    .line 3
    return p0
.end method

.method static synthetic p(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->s:I

    .line 3
    return p1
.end method

.method static synthetic q(Lcom/google/android/material/focus/FocusRingDrawable$c;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->r:F

    .line 3
    return p0
.end method

.method static synthetic r(Lcom/google/android/material/focus/FocusRingDrawable$c;F)F
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->r:F

    .line 3
    return p1
.end method

.method static synthetic s(Lcom/google/android/material/focus/FocusRingDrawable$c;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->v:I

    .line 3
    return p0
.end method

.method static synthetic t(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->v:I

    .line 3
    return p1
.end method

.method static synthetic u(Lcom/google/android/material/focus/FocusRingDrawable$c;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->u:I

    .line 3
    return p0
.end method

.method static synthetic v(Lcom/google/android/material/focus/FocusRingDrawable$c;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->u:I

    .line 3
    return p1
.end method

.method static synthetic w(Lcom/google/android/material/focus/FocusRingDrawable$c;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->c:Z

    .line 3
    return p0
.end method

.method static synthetic x(Lcom/google/android/material/focus/FocusRingDrawable$c;)Lcom/google/android/material/shape/q;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->t:Lcom/google/android/material/shape/q;

    .line 3
    return-object p0
.end method

.method static synthetic y(Lcom/google/android/material/focus/FocusRingDrawable$c;Lcom/google/android/material/shape/q;)Lcom/google/android/material/shape/q;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->t:Lcom/google/android/material/shape/q;

    .line 3
    return-object p1
.end method

.method static synthetic z(Lcom/google/android/material/focus/FocusRingDrawable$c;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->c:Z

    .line 3
    return p1
.end method


# virtual methods
.method S()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->a:Landroid/graphics/drawable/Drawable$ConstantState;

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
    iget-object v0, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->a:Landroid/graphics/drawable/Drawable$ConstantState;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable$ConstantState;->getChangingConfigurations()I

    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget v1, p0, Lcom/google/android/material/focus/FocusRingDrawable$c;->b:I

    .line 13
    or-int/2addr v0, v1

    .line 14
    return v0
.end method

.method public newDrawable()Landroid/graphics/drawable/Drawable;
    .locals 2
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/focus/FocusRingDrawable;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1, v1}, Lcom/google/android/material/focus/FocusRingDrawable;-><init>(Lcom/google/android/material/focus/FocusRingDrawable$c;Landroid/content/res/Resources;Lcom/google/android/material/focus/FocusRingDrawable$a;)V

    return-object v0
.end method

.method public newDrawable(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;
    .locals 2
    .param p1    # Landroid/content/res/Resources;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/google/android/material/focus/FocusRingDrawable;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Lcom/google/android/material/focus/FocusRingDrawable;-><init>(Lcom/google/android/material/focus/FocusRingDrawable$c;Landroid/content/res/Resources;Lcom/google/android/material/focus/FocusRingDrawable$a;)V

    return-object v0
.end method
