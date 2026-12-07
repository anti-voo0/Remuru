.class public abstract Lcom/google/android/material/navigation/NavigationBarItemView;
.super Landroid/widget/FrameLayout;
.source "NavigationBarItemView.java"

# interfaces
.implements Lcom/google/android/material/navigation/g;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/navigation/NavigationBarItemView$c;,
        Lcom/google/android/material/navigation/NavigationBarItemView$d;
    }
.end annotation


# static fields
.field private static final M2:I = -0x1

.field private static final N2:[I

.field private static final O2:Lcom/google/android/material/navigation/NavigationBarItemView$c;

.field private static final P2:Lcom/google/android/material/navigation/NavigationBarItemView$c;


# instance fields
.field private A:Lcom/google/android/material/internal/BaselineLayout;

.field private A2:Z

.field private B:I

.field private B2:I

.field private C:I
    .annotation build Landroidx/annotation/h1;
    .end annotation
.end field

.field private C2:I

.field private D:I
    .annotation build Landroidx/annotation/h1;
    .end annotation
.end field

.field private D2:Lcom/google/android/material/badge/a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private E:I
    .annotation build Landroidx/annotation/h1;
    .end annotation
.end field

.field private E2:I

.field private F:I
    .annotation build Landroidx/annotation/h1;
    .end annotation
.end field

.field private F2:I

.field private G:Landroid/content/res/ColorStateList;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private G2:I

.field private H:Z

.field private H2:Z

.field private I:Landroidx/appcompat/view/menu/k;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private I2:Z

.field private J2:Z

.field private K2:Z

.field private L:Landroid/content/res/ColorStateList;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private L2:Landroid/graphics/Rect;

.field private M:Landroid/graphics/drawable/Drawable;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private Q:Landroid/graphics/drawable/Drawable;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private Q1:F

.field private a:Z

.field private b:Landroid/content/res/ColorStateList;

.field c:Landroid/graphics/drawable/Drawable;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:I

.field private e:I

.field private f:I

.field private g:I

.field private h:F

.field private i:F

.field private j:F

.field private k:F

.field private l:F

.field private m:F

.field private n:I

.field private o:Z

.field private final p:Landroid/widget/LinearLayout;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private p0:Landroid/animation/ValueAnimator;

.field private p1:Lcom/google/android/material/navigation/NavigationBarItemView$c;

.field private p2:Z

.field private final q:Landroid/widget/LinearLayout;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final r:Landroid/view/View;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final s:Landroid/widget/FrameLayout;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final t:Landroid/widget/ImageView;

.field private final u:Lcom/google/android/material/internal/BaselineLayout;

.field private final v:Landroid/widget/TextView;

.field private final w:Landroid/widget/TextView;

.field private w2:I

.field private x:Lcom/google/android/material/internal/BaselineLayout;

.field private x2:I

.field private y:Landroid/widget/TextView;

.field private y2:I

.field private z:Landroid/widget/TextView;

.field private z2:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const v0, 0x10100a0

    .line 4
    filled-new-array {v0}, [I

    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Lcom/google/android/material/navigation/NavigationBarItemView;->N2:[I

    .line 10
    new-instance v0, Lcom/google/android/material/navigation/NavigationBarItemView$c;

    .line 12
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 15
    sput-object v0, Lcom/google/android/material/navigation/NavigationBarItemView;->O2:Lcom/google/android/material/navigation/NavigationBarItemView$c;

    .line 17
    new-instance v0, Lcom/google/android/material/navigation/NavigationBarItemView$d;

    .line 19
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 22
    sput-object v0, Lcom/google/android/material/navigation/NavigationBarItemView;->P2:Lcom/google/android/material/navigation/NavigationBarItemView$c;

    .line 24
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 7
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->a:Z

    .line 7
    const/4 v1, -0x1

    .line 8
    iput v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->B:I

    .line 10
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->C:I

    .line 12
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->D:I

    .line 14
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->E:I

    .line 16
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->F:I

    .line 18
    iput-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->H:Z

    .line 20
    sget-object v1, Lcom/google/android/material/navigation/NavigationBarItemView;->O2:Lcom/google/android/material/navigation/NavigationBarItemView$c;

    .line 22
    iput-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p1:Lcom/google/android/material/navigation/NavigationBarItemView$c;

    .line 24
    const/4 v1, 0x0

    .line 25
    iput v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->Q1:F

    .line 27
    iput-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p2:Z

    .line 29
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->w2:I

    .line 31
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->x2:I

    .line 33
    const/4 v1, -0x2

    .line 34
    iput v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y2:I

    .line 36
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z2:I

    .line 38
    iput-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->A2:Z

    .line 40
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->B2:I

    .line 42
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->C2:I

    .line 44
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->F2:I

    .line 46
    const/16 v1, 0x31

    .line 48
    iput v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->G2:I

    .line 50
    iput-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->H2:Z

    .line 52
    iput-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->I2:Z

    .line 54
    iput-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->J2:Z

    .line 56
    iput-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->K2:Z

    .line 58
    new-instance v1, Landroid/graphics/Rect;

    .line 60
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 63
    iput-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->L2:Landroid/graphics/Rect;

    .line 65
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->t()I

    .line 72
    move-result v1

    .line 73
    const/4 v2, 0x1

    .line 74
    invoke-virtual {p1, v1, p0, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 77
    sget p1, Lk5/a$h;->D1:I

    .line 79
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 82
    move-result-object p1

    .line 83
    check-cast p1, Landroid/widget/LinearLayout;

    .line 85
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p:Landroid/widget/LinearLayout;

    .line 87
    sget p1, Lk5/a$h;->G1:I

    .line 89
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Landroid/widget/LinearLayout;

    .line 95
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->q:Landroid/widget/LinearLayout;

    .line 97
    sget v1, Lk5/a$h;->C1:I

    .line 99
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 102
    move-result-object v1

    .line 103
    iput-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->r:Landroid/view/View;

    .line 105
    sget v1, Lk5/a$h;->E1:I

    .line 107
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 110
    move-result-object v1

    .line 111
    check-cast v1, Landroid/widget/FrameLayout;

    .line 113
    iput-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->s:Landroid/widget/FrameLayout;

    .line 115
    sget v1, Lk5/a$h;->F1:I

    .line 117
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 120
    move-result-object v1

    .line 121
    check-cast v1, Landroid/widget/ImageView;

    .line 123
    iput-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->t:Landroid/widget/ImageView;

    .line 125
    sget v1, Lk5/a$h;->H1:I

    .line 127
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 130
    move-result-object v1

    .line 131
    check-cast v1, Lcom/google/android/material/internal/BaselineLayout;

    .line 133
    iput-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->u:Lcom/google/android/material/internal/BaselineLayout;

    .line 135
    sget v3, Lk5/a$h;->J1:I

    .line 137
    invoke-virtual {p0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 140
    move-result-object v3

    .line 141
    check-cast v3, Landroid/widget/TextView;

    .line 143
    iput-object v3, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->v:Landroid/widget/TextView;

    .line 145
    sget v4, Lk5/a$h;->I1:I

    .line 147
    invoke-virtual {p0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 150
    move-result-object v4

    .line 151
    check-cast v4, Landroid/widget/TextView;

    .line 153
    iput-object v4, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->w:Landroid/widget/TextView;

    .line 155
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->A()V

    .line 158
    iput-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->A:Lcom/google/android/material/internal/BaselineLayout;

    .line 160
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->p()I

    .line 163
    move-result v5

    .line 164
    invoke-virtual {p0, v5}, Landroid/view/View;->setBackgroundResource(I)V

    .line 167
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 170
    move-result-object v5

    .line 171
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->s()I

    .line 174
    move-result v6

    .line 175
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 178
    move-result v5

    .line 179
    iput v5, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->d:I

    .line 181
    invoke-virtual {v1}, Landroid/view/View;->getPaddingBottom()I

    .line 184
    move-result v1

    .line 185
    iput v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->e:I

    .line 187
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->f:I

    .line 189
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->g:I

    .line 191
    const/4 v0, 0x2

    .line 192
    invoke-virtual {v3, v0}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 195
    invoke-virtual {v4, v0}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 198
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y:Landroid/widget/TextView;

    .line 200
    invoke-virtual {v1, v0}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 203
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z:Landroid/widget/TextView;

    .line 205
    invoke-virtual {v1, v0}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 208
    invoke-virtual {p0, v2}, Landroid/view/View;->setFocusable(Z)V

    .line 211
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->g()V

    .line 214
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 217
    move-result-object v0

    .line 218
    sget v1, Lk5/a$f;->xa:I

    .line 220
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 223
    move-result v0

    .line 224
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z2:I

    .line 226
    new-instance v0, Lcom/google/android/material/navigation/d;

    .line 228
    invoke-direct {v0, p0}, Lcom/google/android/material/navigation/d;-><init>(Lcom/google/android/material/navigation/NavigationBarItemView;)V

    .line 231
    invoke-virtual {p1, v0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 234
    return-void
.end method

.method private A()V
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 4
    move-result-object v0

    .line 5
    sget v1, Lk5/a$f;->d:I

    .line 7
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 14
    move-result-object v1

    .line 15
    sget v2, Lk5/a$f;->c:I

    .line 17
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 20
    move-result v1

    .line 21
    new-instance v2, Lcom/google/android/material/internal/BaselineLayout;

    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 26
    move-result-object v3

    .line 27
    invoke-direct {v2, v3}, Lcom/google/android/material/internal/BaselineLayout;-><init>(Landroid/content/Context;)V

    .line 30
    iput-object v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->x:Lcom/google/android/material/internal/BaselineLayout;

    .line 32
    const/16 v3, 0x8

    .line 34
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 37
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->x:Lcom/google/android/material/internal/BaselineLayout;

    .line 39
    const/4 v3, 0x1

    .line 40
    invoke-virtual {v2, v3}, Landroid/view/View;->setDuplicateParentStateEnabled(Z)V

    .line 43
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->x:Lcom/google/android/material/internal/BaselineLayout;

    .line 45
    iget-boolean v4, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->J2:Z

    .line 47
    invoke-virtual {v2, v4}, Lcom/google/android/material/internal/BaselineLayout;->a(Z)V

    .line 50
    new-instance v2, Landroid/widget/TextView;

    .line 52
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 55
    move-result-object v4

    .line 56
    invoke-direct {v2, v4}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 59
    iput-object v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y:Landroid/widget/TextView;

    .line 61
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 64
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y:Landroid/widget/TextView;

    .line 66
    sget-object v4, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    .line 68
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 71
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y:Landroid/widget/TextView;

    .line 73
    invoke-virtual {v2, v3}, Landroid/view/View;->setDuplicateParentStateEnabled(Z)V

    .line 76
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y:Landroid/widget/TextView;

    .line 78
    const/4 v5, 0x0

    .line 79
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 82
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y:Landroid/widget/TextView;

    .line 84
    const/16 v6, 0x10

    .line 86
    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setGravity(I)V

    .line 89
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y:Landroid/widget/TextView;

    .line 91
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 94
    new-instance v0, Landroid/widget/TextView;

    .line 96
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 99
    move-result-object v2

    .line 100
    invoke-direct {v0, v2}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 103
    iput-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z:Landroid/widget/TextView;

    .line 105
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 108
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z:Landroid/widget/TextView;

    .line 110
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 113
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z:Landroid/widget/TextView;

    .line 115
    invoke-virtual {v0, v3}, Landroid/view/View;->setDuplicateParentStateEnabled(Z)V

    .line 118
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z:Landroid/widget/TextView;

    .line 120
    const/4 v2, 0x4

    .line 121
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 124
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z:Landroid/widget/TextView;

    .line 126
    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 129
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z:Landroid/widget/TextView;

    .line 131
    invoke-virtual {v0, v6}, Landroid/widget/TextView;->setGravity(I)V

    .line 134
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z:Landroid/widget/TextView;

    .line 136
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 139
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->x:Lcom/google/android/material/internal/BaselineLayout;

    .line 141
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y:Landroid/widget/TextView;

    .line 143
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 146
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->x:Lcom/google/android/material/internal/BaselineLayout;

    .line 148
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z:Landroid/widget/TextView;

    .line 150
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 153
    return-void
.end method

.method private B()Z
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->A2:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->n:I

    .line 7
    const/4 v1, 0x2

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0
.end method

.method private B0()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->B()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object v0, Lcom/google/android/material/navigation/NavigationBarItemView;->P2:Lcom/google/android/material/navigation/NavigationBarItemView$c;

    .line 9
    iput-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p1:Lcom/google/android/material/navigation/NavigationBarItemView$c;

    .line 11
    return-void

    .line 12
    :cond_0
    sget-object v0, Lcom/google/android/material/navigation/NavigationBarItemView;->O2:Lcom/google/android/material/navigation/NavigationBarItemView$c;

    .line 14
    iput-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p1:Lcom/google/android/material/navigation/NavigationBarItemView$c;

    .line 16
    return-void
.end method

.method private C(F)V
    .locals 4
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p2:Z

    .line 3
    if-eqz v0, :cond_2

    .line 5
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->a:Z

    .line 7
    if-eqz v0, :cond_2

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p0:Landroid/animation/ValueAnimator;

    .line 18
    if-eqz v0, :cond_1

    .line 20
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 23
    const/4 v0, 0x0

    .line 24
    iput-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p0:Landroid/animation/ValueAnimator;

    .line 26
    :cond_1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->Q1:F

    .line 28
    const/4 v1, 0x2

    .line 29
    new-array v1, v1, [F

    .line 31
    const/4 v2, 0x0

    .line 32
    aput v0, v1, v2

    .line 34
    const/4 v0, 0x1

    .line 35
    aput p1, v1, v0

    .line 37
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 40
    move-result-object v0

    .line 41
    iput-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p0:Landroid/animation/ValueAnimator;

    .line 43
    new-instance v1, Lcom/google/android/material/navigation/NavigationBarItemView$b;

    .line 45
    invoke-direct {v1, p0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView$b;-><init>(Lcom/google/android/material/navigation/NavigationBarItemView;F)V

    .line 48
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 51
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p0:Landroid/animation/ValueAnimator;

    .line 53
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 56
    move-result-object v0

    .line 57
    sget v1, Lk5/a$c;->aa:I

    .line 59
    sget-object v2, Lcom/google/android/material/animation/c;->b:Landroid/animation/TimeInterpolator;

    .line 61
    invoke-static {v0, v1, v2}, Lcom/google/android/material/motion/k;->g(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 68
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p0:Landroid/animation/ValueAnimator;

    .line 70
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 73
    move-result-object v0

    .line 74
    sget v1, Lk5/a$c;->K9:I

    .line 76
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 79
    move-result-object v2

    .line 80
    sget v3, Lk5/a$i;->N:I

    .line 82
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 85
    move-result v2

    .line 86
    invoke-static {v0, v1, v2}, Lcom/google/android/material/resources/b;->h(Landroid/content/Context;II)I

    .line 89
    move-result v0

    .line 90
    int-to-long v0, v0

    .line 91
    invoke-virtual {p1, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 94
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p0:Landroid/animation/ValueAnimator;

    .line 96
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 99
    return-void

    .line 100
    :cond_2
    :goto_0
    invoke-direct {p0, p1, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->P(FF)V

    .line 103
    return-void
.end method

.method private C0()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->w:Landroid/widget/TextView;

    .line 3
    invoke-virtual {v0}, Landroid/widget/TextView;->getTypeface()Landroid/graphics/Typeface;

    .line 6
    move-result-object v1

    .line 7
    iget-boolean v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->H:Z

    .line 9
    invoke-virtual {v0, v1, v2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 12
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z:Landroid/widget/TextView;

    .line 14
    invoke-virtual {v0}, Landroid/widget/TextView;->getTypeface()Landroid/graphics/Typeface;

    .line 17
    move-result-object v1

    .line 18
    iget-boolean v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->H:Z

    .line 20
    invoke-virtual {v0, v1, v2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 23
    return-void
.end method

.method private D()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->I:Landroidx/appcompat/view/menu/k;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/k;->isChecked()Z

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0, v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->setChecked(Z)V

    .line 12
    :cond_0
    return-void
.end method

.method private D0(Landroid/widget/TextView;I)V
    .locals 2
    .param p1    # Landroid/widget/TextView;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/navigation/NavigationBarItemView;->r0(Landroid/widget/TextView;I)V

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->g()V

    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-static {v0, p2, v1}, Lcom/google/android/material/resources/c;->i(Landroid/content/Context;II)I

    .line 18
    move-result p2

    .line 19
    invoke-virtual {p1, p2}, Landroid/view/View;->setMinimumHeight(I)V

    .line 22
    iget-object p2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->G:Landroid/content/res/ColorStateList;

    .line 24
    if-eqz p2, :cond_1

    .line 26
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 29
    :cond_1
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->C0()V

    .line 32
    return-void
.end method

.method private E()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->c:Landroid/graphics/drawable/Drawable;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->b:Landroid/content/res/ColorStateList;

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_2

    .line 10
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->k()Landroid/graphics/drawable/Drawable;

    .line 13
    move-result-object v1

    .line 14
    iget-boolean v5, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p2:Z

    .line 16
    if-eqz v5, :cond_1

    .line 18
    if-eqz v1, :cond_1

    .line 20
    new-instance v4, Landroid/graphics/drawable/RippleDrawable;

    .line 22
    iget-object v5, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->b:Landroid/content/res/ColorStateList;

    .line 24
    invoke-static {v5}, Lcom/google/android/material/ripple/b;->e(Landroid/content/res/ColorStateList;)Landroid/content/res/ColorStateList;

    .line 27
    move-result-object v5

    .line 28
    invoke-direct {v4, v5, v3, v1}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 31
    instance-of v5, v1, Lcom/google/android/material/shape/k;

    .line 33
    if-eqz v5, :cond_0

    .line 35
    move-object v3, v1

    .line 36
    check-cast v3, Lcom/google/android/material/shape/k;

    .line 38
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 41
    move-result-object v1

    .line 42
    invoke-static {v1, v4, v3}, Lcom/google/android/material/focus/FocusRingDrawable;->I(Landroid/content/Context;Landroid/graphics/drawable/LayerDrawable;Lcom/google/android/material/shape/k;)Lcom/google/android/material/focus/FocusRingDrawable;

    .line 45
    move-object v3, v4

    .line 46
    move v4, v2

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    if-nez v0, :cond_2

    .line 50
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->b:Landroid/content/res/ColorStateList;

    .line 52
    invoke-direct {p0, v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->j(Landroid/content/res/ColorStateList;)Landroid/graphics/drawable/Drawable;

    .line 55
    move-result-object v0

    .line 56
    :cond_2
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->s:Landroid/widget/FrameLayout;

    .line 58
    invoke-virtual {v1, v2, v2, v2, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 61
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->s:Landroid/widget/FrameLayout;

    .line 63
    invoke-virtual {v1, v3}, Landroid/view/View;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 66
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 69
    invoke-virtual {p0, v4}, Landroid/view/View;->setDefaultFocusHighlightEnabled(Z)V

    .line 72
    return-void
.end method

.method private E0(Landroid/widget/TextView;I)V
    .locals 2
    .param p1    # Landroid/widget/TextView;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/navigation/NavigationBarItemView;->r0(Landroid/widget/TextView;I)V

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->g()V

    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-static {v0, p2, v1}, Lcom/google/android/material/resources/c;->i(Landroid/content/Context;II)I

    .line 18
    move-result p2

    .line 19
    invoke-virtual {p1, p2}, Landroid/view/View;->setMinimumHeight(I)V

    .line 22
    iget-object p2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->G:Landroid/content/res/ColorStateList;

    .line 24
    if-eqz p2, :cond_1

    .line 26
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 29
    :cond_1
    :goto_0
    return-void
.end method

.method private F0()V
    .locals 9

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->F2:I

    .line 4
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->u:Lcom/google/android/material/internal/BaselineLayout;

    .line 6
    iput-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->A:Lcom/google/android/material/internal/BaselineLayout;

    .line 8
    iget v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->E2:I

    .line 10
    const/16 v2, 0x8

    .line 12
    const/4 v3, 0x1

    .line 13
    if-ne v1, v3, :cond_1

    .line 15
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->x:Lcom/google/android/material/internal/BaselineLayout;

    .line 17
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 20
    move-result-object v1

    .line 21
    if-nez v1, :cond_0

    .line 23
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->e()V

    .line 26
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->L2:Landroid/graphics/Rect;

    .line 28
    iget v4, v1, Landroid/graphics/Rect;->left:I

    .line 30
    iget v5, v1, Landroid/graphics/Rect;->right:I

    .line 32
    iget v6, v1, Landroid/graphics/Rect;->top:I

    .line 34
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 36
    iput v3, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->F2:I

    .line 38
    iget v3, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->C2:I

    .line 40
    iget-object v7, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->x:Lcom/google/android/material/internal/BaselineLayout;

    .line 42
    iput-object v7, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->A:Lcom/google/android/material/internal/BaselineLayout;

    .line 44
    move v7, v6

    .line 45
    move v6, v5

    .line 46
    move v5, v4

    .line 47
    move v4, v3

    .line 48
    move v3, v0

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    move v1, v0

    .line 51
    move v4, v1

    .line 52
    move v5, v4

    .line 53
    move v6, v5

    .line 54
    move v7, v6

    .line 55
    move v3, v2

    .line 56
    move v2, v7

    .line 57
    :goto_0
    iget-object v8, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->u:Lcom/google/android/material/internal/BaselineLayout;

    .line 59
    invoke-virtual {v8, v2}, Landroid/view/View;->setVisibility(I)V

    .line 62
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->x:Lcom/google/android/material/internal/BaselineLayout;

    .line 64
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 67
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p:Landroid/widget/LinearLayout;

    .line 69
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 72
    move-result-object v2

    .line 73
    check-cast v2, Landroid/widget/FrameLayout$LayoutParams;

    .line 75
    iget v3, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->G2:I

    .line 77
    iput v3, v2, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 79
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->q:Landroid/widget/LinearLayout;

    .line 81
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Landroid/widget/FrameLayout$LayoutParams;

    .line 87
    iput v5, v2, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 89
    iput v6, v2, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 91
    iput v7, v2, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 93
    iput v1, v2, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 95
    invoke-virtual {p0, v4, v0, v4, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 98
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 101
    move-result v0

    .line 102
    invoke-virtual {p0, v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->A0(I)V

    .line 105
    return-void
.end method

.method private static G0(Landroid/view/View;I)V
    .locals 3
    .param p0    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 12
    move-result v2

    .line 13
    invoke-virtual {p0, v0, v1, v2, p1}, Landroid/view/View;->setPadding(IIII)V

    .line 16
    return-void
.end method

.method private H0()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->I:Landroidx/appcompat/view/menu/k;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/k;->isVisible()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->H2:Z

    .line 13
    if-nez v0, :cond_0

    .line 15
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->I2:Z

    .line 17
    if-nez v0, :cond_1

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/16 v0, 0x8

    .line 23
    :goto_0
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 26
    :cond_2
    return-void
.end method

.method private P(FF)V
    .locals 2
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p1:Lcom/google/android/material/navigation/NavigationBarItemView$c;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->r:Landroid/view/View;

    .line 5
    invoke-virtual {v0, p1, p2, v1}, Lcom/google/android/material/navigation/NavigationBarItemView$c;->d(FFLandroid/view/View;)V

    .line 8
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->Q1:F

    .line 10
    return-void
.end method

.method private T()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->t:Landroid/widget/ImageView;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 9
    const/4 v1, 0x0

    .line 10
    if-lez v0, :cond_0

    .line 12
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->g:I

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v1

    .line 16
    :goto_0
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->x:Lcom/google/android/material/internal/BaselineLayout;

    .line 18
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Landroid/widget/LinearLayout$LayoutParams;

    .line 24
    if-eqz v2, :cond_3

    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 29
    move-result v3

    .line 30
    const/4 v4, 0x1

    .line 31
    if-ne v3, v4, :cond_1

    .line 33
    move v3, v0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v3, v1

    .line 36
    :goto_1
    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 38
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 41
    move-result v3

    .line 42
    if-ne v3, v4, :cond_2

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    move v1, v0

    .line 46
    :goto_2
    iput v1, v2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 48
    :cond_3
    return-void
.end method

.method public static synthetic c(Lcom/google/android/material/navigation/NavigationBarItemView;Landroid/view/View;IIIIIIII)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->t:Landroid/widget/ImageView;

    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 9
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->t:Landroid/widget/ImageView;

    .line 11
    invoke-direct {p0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->z0(Landroid/view/View;)V

    .line 14
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->q:Landroid/widget/LinearLayout;

    .line 16
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Landroid/widget/FrameLayout$LayoutParams;

    .line 22
    sub-int/2addr p4, p2

    .line 23
    iget p2, p1, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 25
    add-int/2addr p4, p2

    .line 26
    iget p2, p1, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 28
    add-int/2addr p4, p2

    .line 29
    sub-int/2addr p5, p3

    .line 30
    iget p2, p1, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 32
    add-int/2addr p5, p2

    .line 33
    iget p1, p1, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 35
    add-int/2addr p5, p1

    .line 36
    iget p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->E2:I

    .line 38
    const/4 p2, 0x1

    .line 39
    if-ne p1, p2, :cond_3

    .line 41
    iget p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y2:I

    .line 43
    const/4 p3, -0x2

    .line 44
    if-ne p1, p3, :cond_3

    .line 46
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->r:Landroid/view/View;

    .line 48
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Landroid/widget/FrameLayout$LayoutParams;

    .line 54
    iget p6, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y2:I

    .line 56
    if-ne p6, p3, :cond_1

    .line 58
    iget-object p3, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->r:Landroid/view/View;

    .line 60
    invoke-virtual {p3}, Landroid/view/View;->getMeasuredWidth()I

    .line 63
    move-result p3

    .line 64
    if-eq p3, p4, :cond_1

    .line 66
    iget p3, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->w2:I

    .line 68
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 71
    move-result p6

    .line 72
    iget p7, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->B2:I

    .line 74
    mul-int/lit8 p7, p7, 0x2

    .line 76
    sub-int/2addr p6, p7

    .line 77
    invoke-static {p3, p6}, Ljava/lang/Math;->min(II)I

    .line 80
    move-result p3

    .line 81
    invoke-static {p4, p3}, Ljava/lang/Math;->max(II)I

    .line 84
    move-result p3

    .line 85
    iput p3, p1, Landroid/widget/FrameLayout$LayoutParams;->width:I

    .line 87
    move p3, p2

    .line 88
    goto :goto_0

    .line 89
    :cond_1
    const/4 p3, 0x0

    .line 90
    :goto_0
    iget-object p4, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->r:Landroid/view/View;

    .line 92
    invoke-virtual {p4}, Landroid/view/View;->getMeasuredHeight()I

    .line 95
    move-result p4

    .line 96
    if-ge p4, p5, :cond_2

    .line 98
    iput p5, p1, Landroid/widget/FrameLayout$LayoutParams;->height:I

    .line 100
    goto :goto_1

    .line 101
    :cond_2
    move p2, p3

    .line 102
    :goto_1
    if-eqz p2, :cond_3

    .line 104
    iget-object p0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->r:Landroid/view/View;

    .line 106
    invoke-virtual {p0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 109
    :cond_3
    return-void
.end method

.method static synthetic d(Lcom/google/android/material/navigation/NavigationBarItemView;FF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/navigation/NavigationBarItemView;->P(FF)V

    .line 4
    return-void
.end method

.method private e()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 3
    const/4 v1, -0x2

    .line 4
    invoke-direct {v0, v1, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 7
    const/16 v1, 0x11

    .line 9
    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 11
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->q:Landroid/widget/LinearLayout;

    .line 13
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->x:Lcom/google/android/material/internal/BaselineLayout;

    .line 15
    invoke-virtual {v1, v2, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 18
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->T()V

    .line 21
    return-void
.end method

.method private g()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->v:Landroid/widget/TextView;

    .line 3
    invoke-virtual {v0}, Landroid/widget/TextView;->getTextSize()F

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->w:Landroid/widget/TextView;

    .line 9
    invoke-virtual {v1}, Landroid/widget/TextView;->getTextSize()F

    .line 12
    move-result v1

    .line 13
    sub-float v2, v0, v1

    .line 15
    iput v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->h:F

    .line 17
    const/high16 v2, 0x3f800000    # 1.0f

    .line 19
    mul-float v3, v1, v2

    .line 21
    div-float/2addr v3, v0

    .line 22
    iput v3, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->i:F

    .line 24
    mul-float/2addr v0, v2

    .line 25
    div-float/2addr v0, v1

    .line 26
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->j:F

    .line 28
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y:Landroid/widget/TextView;

    .line 30
    invoke-virtual {v0}, Landroid/widget/TextView;->getTextSize()F

    .line 33
    move-result v0

    .line 34
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z:Landroid/widget/TextView;

    .line 36
    invoke-virtual {v1}, Landroid/widget/TextView;->getTextSize()F

    .line 39
    move-result v1

    .line 40
    sub-float v3, v0, v1

    .line 42
    iput v3, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->k:F

    .line 44
    mul-float v3, v1, v2

    .line 46
    div-float/2addr v3, v0

    .line 47
    iput v3, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->l:F

    .line 49
    mul-float/2addr v0, v2

    .line 50
    div-float/2addr v0, v1

    .line 51
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->m:F

    .line 53
    return-void
.end method

.method private j(Landroid/content/res/ColorStateList;)Landroid/graphics/drawable/Drawable;
    .locals 2
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/android/material/ripple/b;->a(Landroid/content/res/ColorStateList;)Landroid/content/res/ColorStateList;

    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Landroid/graphics/drawable/RippleDrawable;

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p1, v1, v1}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1, v0}, Lcom/google/android/material/focus/FocusRingDrawable;->i0(Landroid/content/Context;Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method private j0(Landroid/widget/TextView;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 4
    move-result v0

    .line 5
    div-int/lit8 v0, v0, 0x2

    .line 7
    int-to-float v0, v0

    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setPivotX(F)V

    .line 11
    invoke-virtual {p1}, Landroid/widget/TextView;->getBaseline()I

    .line 14
    move-result v0

    .line 15
    int-to-float v0, v0

    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->setPivotY(F)V

    .line 19
    return-void
.end method

.method private l0(Landroid/view/View;Landroid/view/View;FF)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p:Landroid/widget/LinearLayout;

    .line 3
    iget v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->E2:I

    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v1, :cond_0

    .line 8
    iget v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->d:I

    .line 10
    int-to-float v1, v1

    .line 11
    add-float/2addr v1, p4

    .line 12
    float-to-int p4, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move p4, v2

    .line 15
    :goto_0
    iget v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->G2:I

    .line 17
    invoke-static {v0, p4, v2, v1}, Lcom/google/android/material/navigation/NavigationBarItemView;->v0(Landroid/view/View;III)V

    .line 20
    iget-object p4, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->q:Landroid/widget/LinearLayout;

    .line 22
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->E2:I

    .line 24
    if-nez v0, :cond_1

    .line 26
    move v1, v2

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->L2:Landroid/graphics/Rect;

    .line 30
    iget v1, v1, Landroid/graphics/Rect;->top:I

    .line 32
    :goto_1
    if-nez v0, :cond_2

    .line 34
    move v3, v2

    .line 35
    goto :goto_2

    .line 36
    :cond_2
    iget-object v3, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->L2:Landroid/graphics/Rect;

    .line 38
    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    .line 40
    :goto_2
    if-nez v0, :cond_3

    .line 42
    const/16 v0, 0x11

    .line 44
    goto :goto_3

    .line 45
    :cond_3
    const v0, 0x800013

    .line 48
    :goto_3
    invoke-static {p4, v1, v3, v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->v0(Landroid/view/View;III)V

    .line 51
    iget-object p4, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->u:Lcom/google/android/material/internal/BaselineLayout;

    .line 53
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->e:I

    .line 55
    invoke-static {p4, v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->G0(Landroid/view/View;I)V

    .line 58
    iget-object p4, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->A:Lcom/google/android/material/internal/BaselineLayout;

    .line 60
    invoke-virtual {p4, v2}, Landroid/view/View;->setVisibility(I)V

    .line 63
    const/high16 p4, 0x3f800000    # 1.0f

    .line 65
    invoke-static {p1, p4, p4, v2}, Lcom/google/android/material/navigation/NavigationBarItemView;->w0(Landroid/view/View;FFI)V

    .line 68
    const/4 p1, 0x4

    .line 69
    invoke-static {p2, p3, p3, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->w0(Landroid/view/View;FFI)V

    .line 72
    return-void
.end method

.method private m0()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p:Landroid/widget/LinearLayout;

    .line 3
    iget v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->d:I

    .line 5
    iget v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->E2:I

    .line 7
    const/16 v3, 0x11

    .line 9
    if-nez v2, :cond_0

    .line 11
    move v2, v3

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->G2:I

    .line 15
    :goto_0
    invoke-static {v0, v1, v1, v2}, Lcom/google/android/material/navigation/NavigationBarItemView;->v0(Landroid/view/View;III)V

    .line 18
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->q:Landroid/widget/LinearLayout;

    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-static {v0, v1, v1, v3}, Lcom/google/android/material/navigation/NavigationBarItemView;->v0(Landroid/view/View;III)V

    .line 24
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->u:Lcom/google/android/material/internal/BaselineLayout;

    .line 26
    invoke-static {v0, v1}, Lcom/google/android/material/navigation/NavigationBarItemView;->G0(Landroid/view/View;I)V

    .line 29
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->A:Lcom/google/android/material/internal/BaselineLayout;

    .line 31
    const/16 v1, 0x8

    .line 33
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 36
    return-void
.end method

.method private r0(Landroid/widget/TextView;I)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->K2:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextAppearance(I)V

    .line 8
    return-void

    .line 9
    :cond_0
    invoke-static {p1, p2}, Lcom/google/android/material/navigation/NavigationBarItemView;->t0(Landroid/widget/TextView;I)V

    .line 12
    return-void
.end method

.method private static t0(Landroid/widget/TextView;I)V
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setTextAppearance(I)V

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v0, p1, v1}, Lcom/google/android/material/resources/c;->j(Landroid/content/Context;II)I

    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 15
    int-to-float p1, p1

    .line 16
    invoke-virtual {p0, v1, p1}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 19
    :cond_0
    return-void
.end method

.method private static v0(Landroid/view/View;III)V
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 7
    iput p1, v0, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 9
    iput p2, v0, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 11
    iput p3, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 13
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 16
    return-void
.end method

.method private w()I
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroid/view/ViewGroup;

    .line 7
    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    move v3, v2

    .line 13
    :goto_0
    if-ge v2, v1, :cond_1

    .line 15
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 18
    move-result-object v4

    .line 19
    instance-of v5, v4, Lcom/google/android/material/navigation/NavigationBarItemView;

    .line 21
    if-eqz v5, :cond_0

    .line 23
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 26
    move-result v4

    .line 27
    if-nez v4, :cond_0

    .line 29
    add-int/lit8 v3, v3, 0x1

    .line 31
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return v3
.end method

.method private static w0(Landroid/view/View;FFI)V
    .locals 0
    .param p0    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/view/View;->setScaleX(F)V

    .line 4
    invoke-virtual {p0, p2}, Landroid/view/View;->setScaleY(F)V

    .line 7
    invoke-virtual {p0, p3}, Landroid/view/View;->setVisibility(I)V

    .line 10
    return-void
.end method

.method private x0(Landroid/view/View;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->z()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    if-eqz p1, :cond_1

    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 14
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 17
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->D2:Lcom/google/android/material/badge/a;

    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-static {v0, p1, v1}, Lcom/google/android/material/badge/c;->e(Lcom/google/android/material/badge/a;Landroid/view/View;Landroid/widget/FrameLayout;)V

    .line 23
    :cond_1
    :goto_0
    return-void
.end method

.method private y()I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->D2:Lcom/google/android/material/badge/a;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getMinimumWidth()I

    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->D2:Lcom/google/android/material/badge/a;

    .line 13
    invoke-virtual {v1}, Lcom/google/android/material/badge/a;->v()I

    .line 16
    move-result v1

    .line 17
    sub-int/2addr v0, v1

    .line 18
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->s:Landroid/widget/FrameLayout;

    .line 20
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 26
    iget v2, v1, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 28
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 31
    move-result v2

    .line 32
    iget-object v3, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->t:Landroid/widget/ImageView;

    .line 34
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    .line 37
    move-result v3

    .line 38
    add-int/2addr v3, v2

    .line 39
    iget v1, v1, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 41
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 44
    move-result v0

    .line 45
    add-int/2addr v0, v3

    .line 46
    return v0
.end method

.method private y0(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->z()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    if-eqz p1, :cond_1

    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 14
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 17
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->D2:Lcom/google/android/material/badge/a;

    .line 19
    invoke-static {v0, p1}, Lcom/google/android/material/badge/c;->k(Lcom/google/android/material/badge/a;Landroid/view/View;)V

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->D2:Lcom/google/android/material/badge/a;

    .line 25
    return-void
.end method

.method private z()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->D2:Lcom/google/android/material/badge/a;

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

.method private z0(Landroid/view/View;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->z()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->D2:Lcom/google/android/material/badge/a;

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {v0, p1, v1}, Lcom/google/android/material/badge/c;->o(Lcom/google/android/material/badge/a;Landroid/view/View;Landroid/widget/FrameLayout;)V

    .line 14
    return-void
.end method


# virtual methods
.method public A0(I)V
    .locals 4

    .prologue
    .line 1
    if-gtz p1, :cond_0

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->w2:I

    .line 12
    iget v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->B2:I

    .line 14
    mul-int/lit8 v1, v1, 0x2

    .line 16
    sub-int v1, p1, v1

    .line 18
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 21
    move-result v0

    .line 22
    iget v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->x2:I

    .line 24
    iget v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->E2:I

    .line 26
    const/4 v3, 0x1

    .line 27
    if-ne v2, v3, :cond_3

    .line 29
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->C2:I

    .line 31
    mul-int/lit8 v0, v0, 0x2

    .line 33
    sub-int/2addr p1, v0

    .line 34
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y2:I

    .line 36
    const/4 v1, -0x1

    .line 37
    if-ne v0, v1, :cond_1

    .line 39
    :goto_0
    move v0, p1

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const/4 v1, -0x2

    .line 42
    if-ne v0, v1, :cond_2

    .line 44
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p:Landroid/widget/LinearLayout;

    .line 46
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 49
    move-result p1

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 54
    move-result p1

    .line 55
    goto :goto_0

    .line 56
    :goto_1
    iget p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z2:I

    .line 58
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->q:Landroid/widget/LinearLayout;

    .line 60
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 63
    move-result v1

    .line 64
    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    .line 67
    move-result v1

    .line 68
    :cond_3
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->r:Landroid/view/View;

    .line 70
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Landroid/widget/FrameLayout$LayoutParams;

    .line 76
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->B()Z

    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_4

    .line 82
    move v1, v0

    .line 83
    :cond_4
    iput v1, p1, Landroid/widget/FrameLayout$LayoutParams;->height:I

    .line 85
    const/4 v1, 0x0

    .line 86
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 89
    move-result v0

    .line 90
    iput v0, p1, Landroid/widget/FrameLayout$LayoutParams;->width:I

    .line 92
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->r:Landroid/view/View;

    .line 94
    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 97
    return-void
.end method

.method F()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->t:Landroid/widget/ImageView;

    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->y0(Landroid/view/View;)V

    .line 6
    return-void
.end method

.method public G(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->r:Landroid/view/View;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 6
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->E()V

    .line 9
    return-void
.end method

.method public H(Z)V
    .locals 1

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p2:Z

    .line 3
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->E()V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->r:Landroid/view/View;

    .line 8
    if-eqz p1, :cond_0

    .line 10
    const/4 p1, 0x0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/16 p1, 0x8

    .line 14
    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 20
    return-void
.end method

.method public I(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z2:I

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->A0(I)V

    .line 10
    return-void
.end method

.method public J(I)V
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->C2:I

    .line 3
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->E2:I

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, p1, v0, p1, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->A0(I)V

    .line 19
    return-void
.end method

.method public K(Landroid/graphics/Rect;)V
    .locals 0
    .param p1    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->L2:Landroid/graphics/Rect;

    .line 3
    return-void
.end method

.method public L(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y2:I

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->A0(I)V

    .line 10
    return-void
.end method

.method public M(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->x2:I

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->A0(I)V

    .line 10
    return-void
.end method

.method public N(I)V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->f:I

    .line 3
    if-eq v0, p1, :cond_2

    .line 5
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->f:I

    .line 7
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->u:Lcom/google/android/material/internal/BaselineLayout;

    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 15
    iput p1, v0, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 17
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->x:Lcom/google/android/material/internal/BaselineLayout;

    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_2

    .line 25
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->x:Lcom/google/android/material/internal/BaselineLayout;

    .line 27
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 36
    move-result v1

    .line 37
    const/4 v2, 0x0

    .line 38
    const/4 v3, 0x1

    .line 39
    if-ne v1, v3, :cond_0

    .line 41
    move v1, p1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move v1, v2

    .line 44
    :goto_0
    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 46
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 49
    move-result v1

    .line 50
    if-ne v1, v3, :cond_1

    .line 52
    move p1, v2

    .line 53
    :cond_1
    iput p1, v0, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 55
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 58
    :cond_2
    return-void
.end method

.method public O(I)V
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->B2:I

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->A0(I)V

    .line 10
    return-void
.end method

.method public Q(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->A2:Z

    .line 3
    return-void
.end method

.method public R(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->w2:I

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->A0(I)V

    .line 10
    return-void
.end method

.method S(Lcom/google/android/material/badge/a;)V
    .locals 1
    .param p1    # Lcom/google/android/material/badge/a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->D2:Lcom/google/android/material/badge/a;

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->z()Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->t:Landroid/widget/ImageView;

    .line 14
    if-eqz v0, :cond_1

    .line 16
    invoke-direct {p0, v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->y0(Landroid/view/View;)V

    .line 19
    :cond_1
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->D2:Lcom/google/android/material/badge/a;

    .line 21
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->F2:I

    .line 23
    invoke-virtual {p1, v0}, Lcom/google/android/material/badge/a;->l0(I)V

    .line 26
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->t:Landroid/widget/ImageView;

    .line 28
    if-eqz p1, :cond_2

    .line 30
    invoke-direct {p0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->x0(Landroid/view/View;)V

    .line 33
    :cond_2
    :goto_0
    return-void
.end method

.method public U(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->E:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z:Landroid/widget/TextView;

    .line 5
    if-eqz p1, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->C:I

    .line 10
    :goto_0
    invoke-direct {p0, v0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->D0(Landroid/widget/TextView;I)V

    .line 13
    return-void
.end method

.method public V(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->F:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y:Landroid/widget/TextView;

    .line 5
    if-eqz p1, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->D:I

    .line 10
    :goto_0
    invoke-direct {p0, v0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->E0(Landroid/widget/TextView;I)V

    .line 13
    return-void
.end method

.method public W(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->g:I

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->g:I

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->T()V

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 13
    :cond_0
    return-void
.end method

.method public X(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->t:Landroid/widget/ImageView;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 9
    iput p1, v0, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 11
    iput p1, v0, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 13
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->t:Landroid/widget/ImageView;

    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 18
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->T()V

    .line 21
    return-void
.end method

.method public Y(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->L:Landroid/content/res/ColorStateList;

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->I:Landroidx/appcompat/view/menu/k;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->Q:Landroid/graphics/drawable/Drawable;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 14
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->Q:Landroid/graphics/drawable/Drawable;

    .line 16
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 19
    :cond_0
    return-void
.end method

.method public Z(I)V
    .locals 1

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 12
    move-result-object p1

    .line 13
    :goto_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->a0(Landroid/graphics/drawable/Drawable;)V

    .line 16
    return-void
.end method

.method public a(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->H2:Z

    .line 3
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->H0()V

    .line 6
    return-void
.end method

.method public a0(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable()Landroid/graphics/drawable/Drawable;

    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 20
    move-result-object p1

    .line 21
    :cond_0
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->c:Landroid/graphics/drawable/Drawable;

    .line 23
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->E()V

    .line 26
    return-void
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->H2:Z

    .line 3
    return v0
.end method

.method public b0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->G2:I

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 6
    return-void
.end method

.method public c0(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->E2:I

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->E2:I

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->F0()V

    .line 10
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->E()V

    .line 13
    :cond_0
    return-void
.end method

.method public d0(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->e:I

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->e:I

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->D()V

    .line 10
    :cond_0
    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p2:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->s:Landroid/widget/FrameLayout;

    .line 7
    invoke-virtual {v0, p1}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 10
    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public e0(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->d:I

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->d:I

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->D()V

    .line 10
    :cond_0
    return-void
.end method

.method public f()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public f0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->B:I

    .line 3
    return-void
.end method

.method public g0(Landroid/content/res/ColorStateList;)V
    .locals 0
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->b:Landroid/content/res/ColorStateList;

    .line 3
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->E()V

    .line 6
    return-void
.end method

.method protected getSuggestedMinimumHeight()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p:Landroid/widget/LinearLayout;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 9
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->p:Landroid/widget/LinearLayout;

    .line 11
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 14
    move-result v1

    .line 15
    iget v2, v0, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 17
    add-int/2addr v1, v2

    .line 18
    iget v0, v0, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 20
    add-int/2addr v1, v0

    .line 21
    return v1
.end method

.method protected getSuggestedMinimumWidth()I
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->E2:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->q:Landroid/widget/LinearLayout;

    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 14
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->q:Landroid/widget/LinearLayout;

    .line 16
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 19
    move-result v1

    .line 20
    iget v2, v0, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 22
    add-int/2addr v1, v2

    .line 23
    iget v0, v0, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 25
    add-int/2addr v1, v0

    .line 26
    return v1

    .line 27
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->u:Lcom/google/android/material/internal/BaselineLayout;

    .line 29
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 35
    iget v1, v0, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 37
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->u:Lcom/google/android/material/internal/BaselineLayout;

    .line 39
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredWidth()I

    .line 42
    move-result v2

    .line 43
    add-int/2addr v2, v1

    .line 44
    iget v0, v0, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 46
    add-int/2addr v2, v0

    .line 47
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->y()I

    .line 50
    move-result v0

    .line 51
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 54
    move-result v0

    .line 55
    return v0
.end method

.method public h(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->I2:Z

    .line 3
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->H0()V

    .line 6
    return-void
.end method

.method public h0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->K2:Z

    .line 3
    iget p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->C:I

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->p0(I)V

    .line 8
    iget p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->D:I

    .line 10
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->s0(I)V

    .line 13
    iget p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->E:I

    .line 15
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->U(I)V

    .line 18
    iget p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->F:I

    .line 20
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->V(I)V

    .line 23
    return-void
.end method

.method i()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->F()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->I:Landroidx/appcompat/view/menu/k;

    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->Q1:F

    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->a:Z

    .line 13
    return-void
.end method

.method public i0(I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->v:Landroid/widget/TextView;

    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->w:Landroid/widget/TextView;

    .line 8
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 11
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y:Landroid/widget/TextView;

    .line 13
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 16
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z:Landroid/widget/TextView;

    .line 18
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 21
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    const/16 v1, 0x22

    .line 25
    const/16 v2, 0x11

    .line 27
    if-le v0, v1, :cond_0

    .line 29
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->v:Landroid/widget/TextView;

    .line 31
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setGravity(I)V

    .line 34
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->w:Landroid/widget/TextView;

    .line 36
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setGravity(I)V

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v0, 0x1

    .line 41
    if-le p1, v0, :cond_1

    .line 43
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->v:Landroid/widget/TextView;

    .line 45
    const/4 v0, 0x0

    .line 46
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 49
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->w:Landroid/widget/TextView;

    .line 51
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 54
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->v:Landroid/widget/TextView;

    .line 56
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setGravity(I)V

    .line 59
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->w:Landroid/widget/TextView;

    .line 61
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setGravity(I)V

    .line 64
    goto :goto_0

    .line 65
    :cond_1
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->v:Landroid/widget/TextView;

    .line 67
    const/16 v0, 0x10

    .line 69
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setGravity(I)V

    .line 72
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->w:Landroid/widget/TextView;

    .line 74
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setGravity(I)V

    .line 77
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 80
    return-void
.end method

.method public k()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->r:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public k0(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->n:I

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->n:I

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->B0()V

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 13
    move-result p1

    .line 14
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->A0(I)V

    .line 17
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->D()V

    .line 20
    :cond_0
    return-void
.end method

.method public l(ZC)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public m()Lcom/google/android/material/badge/a;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->D2:Lcom/google/android/material/badge/a;

    .line 3
    return-object v0
.end method

.method public n(Landroidx/appcompat/view/menu/k;I)V
    .locals 0
    .param p1    # Landroidx/appcompat/view/menu/k;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->I:Landroidx/appcompat/view/menu/k;

    .line 3
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/k;->isCheckable()Z

    .line 6
    move-result p2

    .line 7
    invoke-virtual {p0, p2}, Lcom/google/android/material/navigation/NavigationBarItemView;->setCheckable(Z)V

    .line 10
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/k;->isChecked()Z

    .line 13
    move-result p2

    .line 14
    invoke-virtual {p0, p2}, Lcom/google/android/material/navigation/NavigationBarItemView;->setChecked(Z)V

    .line 17
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/k;->isEnabled()Z

    .line 20
    move-result p2

    .line 21
    invoke-virtual {p0, p2}, Lcom/google/android/material/navigation/NavigationBarItemView;->setEnabled(Z)V

    .line 24
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/k;->getIcon()Landroid/graphics/drawable/Drawable;

    .line 27
    move-result-object p2

    .line 28
    invoke-virtual {p0, p2}, Lcom/google/android/material/navigation/NavigationBarItemView;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 31
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/k;->getTitle()Ljava/lang/CharSequence;

    .line 34
    move-result-object p2

    .line 35
    invoke-virtual {p0, p2}, Lcom/google/android/material/navigation/NavigationBarItemView;->setTitle(Ljava/lang/CharSequence;)V

    .line 38
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/k;->getItemId()I

    .line 41
    move-result p2

    .line 42
    invoke-virtual {p0, p2}, Landroid/view/View;->setId(I)V

    .line 45
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/k;->getContentDescription()Ljava/lang/CharSequence;

    .line 48
    move-result-object p2

    .line 49
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 52
    move-result p2

    .line 53
    if-nez p2, :cond_0

    .line 55
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/k;->getContentDescription()Ljava/lang/CharSequence;

    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p0, p2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 62
    :cond_0
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/k;->getTooltipText()Ljava/lang/CharSequence;

    .line 65
    move-result-object p2

    .line 66
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 69
    move-result p2

    .line 70
    if-nez p2, :cond_1

    .line 72
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/k;->getTooltipText()Ljava/lang/CharSequence;

    .line 75
    move-result-object p1

    .line 76
    goto :goto_0

    .line 77
    :cond_1
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/k;->getTitle()Ljava/lang/CharSequence;

    .line 80
    move-result-object p1

    .line 81
    :goto_0
    invoke-static {p0, p1}, Landroidx/appcompat/widget/e2;->a(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 84
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->H0()V

    .line 87
    const/4 p1, 0x1

    .line 88
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->a:Z

    .line 90
    return-void
.end method

.method public n0(Z)V
    .locals 1

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->J2:Z

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->u:Lcom/google/android/material/internal/BaselineLayout;

    .line 5
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/BaselineLayout;->a(Z)V

    .line 8
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->v:Landroid/widget/TextView;

    .line 10
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 13
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->w:Landroid/widget/TextView;

    .line 15
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 18
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->x:Lcom/google/android/material/internal/BaselineLayout;

    .line 20
    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/BaselineLayout;->a(Z)V

    .line 23
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y:Landroid/widget/TextView;

    .line 25
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 28
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z:Landroid/widget/TextView;

    .line 30
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 33
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 36
    return-void
.end method

.method public o()Lcom/google/android/material/internal/BaselineLayout;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->x:Lcom/google/android/material/internal/BaselineLayout;

    .line 3
    return-object v0
.end method

.method public o0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->o:Z

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->o:Z

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->D()V

    .line 10
    :cond_0
    return-void
.end method

.method public onCreateDrawableState(I)[I
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 3
    invoke-super {p0, p1}, Landroid/view/View;->onCreateDrawableState(I)[I

    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->I:Landroidx/appcompat/view/menu/k;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/k;->isCheckable()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->I:Landroidx/appcompat/view/menu/k;

    .line 19
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/k;->isChecked()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    sget-object v0, Lcom/google/android/material/navigation/NavigationBarItemView;->N2:[I

    .line 27
    invoke-static {p1, v0}, Landroid/view/View;->mergeDrawableStates([I[I)[I

    .line 30
    :cond_0
    return-object p1
.end method

.method public onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 6
    .param p1    # Landroid/view/accessibility/AccessibilityNodeInfo;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->D2:Lcom/google/android/material/badge/a;

    .line 6
    if-eqz v0, :cond_1

    .line 8
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->I:Landroidx/appcompat/view/menu/k;

    .line 16
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/k;->getTitle()Ljava/lang/CharSequence;

    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->I:Landroidx/appcompat/view/menu/k;

    .line 22
    invoke-virtual {v1}, Landroidx/appcompat/view/menu/k;->getContentDescription()Ljava/lang/CharSequence;

    .line 25
    move-result-object v1

    .line 26
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_0

    .line 32
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->I:Landroidx/appcompat/view/menu/k;

    .line 34
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/k;->getContentDescription()Ljava/lang/CharSequence;

    .line 37
    move-result-object v0

    .line 38
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    const-string v0, ", "

    .line 48
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->D2:Lcom/google/android/material/badge/a;

    .line 53
    invoke-virtual {v0}, Lcom/google/android/material/badge/a;->s()Ljava/lang/CharSequence;

    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 60
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 67
    :cond_1
    invoke-static {p1}, Landroidx/core/view/accessibility/b0;->t2(Landroid/view/accessibility/AccessibilityNodeInfo;)Landroidx/core/view/accessibility/b0;

    .line 70
    move-result-object p1

    .line 71
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->w()I

    .line 74
    move-result v2

    .line 75
    invoke-virtual {p0}, Landroid/view/View;->isSelected()Z

    .line 78
    move-result v5

    .line 79
    const/4 v1, 0x1

    .line 80
    const/4 v3, 0x1

    .line 81
    const/4 v0, 0x0

    .line 82
    const/4 v4, 0x0

    .line 83
    invoke-static/range {v0 .. v5}, Landroidx/core/view/accessibility/b0$g;->j(IIIIZZ)Landroidx/core/view/accessibility/b0$g;

    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {p1, v0}, Landroidx/core/view/accessibility/b0;->n1(Ljava/lang/Object;)V

    .line 90
    invoke-virtual {p0}, Landroid/view/View;->isSelected()Z

    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_2

    .line 96
    const/4 v0, 0x0

    .line 97
    invoke-virtual {p1, v0}, Landroidx/core/view/accessibility/b0;->l1(Z)V

    .line 100
    sget-object v0, Landroidx/core/view/accessibility/b0$a;->j:Landroidx/core/view/accessibility/b0$a;

    .line 102
    invoke-virtual {p1, v0}, Landroidx/core/view/accessibility/b0;->W0(Landroidx/core/view/accessibility/b0$a;)Z

    .line 105
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 108
    move-result-object v0

    .line 109
    sget v1, Lk5/a$m;->x:I

    .line 111
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {p1, v0}, Landroidx/core/view/accessibility/b0;->X1(Ljava/lang/CharSequence;)V

    .line 118
    return-void
.end method

.method protected onSizeChanged(IIII)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 4
    new-instance p2, Lcom/google/android/material/navigation/NavigationBarItemView$a;

    .line 6
    invoke-direct {p2, p0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView$a;-><init>(Lcom/google/android/material/navigation/NavigationBarItemView;I)V

    .line 9
    invoke-virtual {p0, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 12
    return-void
.end method

.method protected p()I
    .locals 1
    .annotation build Landroidx/annotation/v;
    .end annotation

    .prologue
    .line 1
    sget v0, Lk5/a$g;->u1:I

    .line 3
    return v0
.end method

.method public p0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->C:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->w:Landroid/widget/TextView;

    .line 5
    invoke-direct {p0, v0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->D0(Landroid/widget/TextView;I)V

    .line 8
    return-void
.end method

.method public q()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->I2:Z

    .line 3
    return v0
.end method

.method public q0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->H:Z

    .line 3
    iget p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->C:I

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->p0(I)V

    .line 8
    iget p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->E:I

    .line 10
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->U(I)V

    .line 13
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->C0()V

    .line 16
    return-void
.end method

.method public r()Landroidx/appcompat/view/menu/k;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->I:Landroidx/appcompat/view/menu/k;

    .line 3
    return-object v0
.end method

.method protected s()I
    .locals 1
    .annotation build Landroidx/annotation/q;
    .end annotation

    .prologue
    .line 1
    sget v0, Lk5/a$f;->Mg:I

    .line 3
    return v0
.end method

.method public s0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->D:I

    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->v:Landroid/widget/TextView;

    .line 5
    invoke-direct {p0, v0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;->E0(Landroid/widget/TextView;I)V

    .line 8
    return-void
.end method

.method public setCheckable(Z)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 4
    return-void
.end method

.method public setChecked(Z)V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->w:Landroid/widget/TextView;

    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->j0(Landroid/widget/TextView;)V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->v:Landroid/widget/TextView;

    .line 8
    invoke-direct {p0, v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->j0(Landroid/widget/TextView;)V

    .line 11
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z:Landroid/widget/TextView;

    .line 13
    invoke-direct {p0, v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->j0(Landroid/widget/TextView;)V

    .line 16
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y:Landroid/widget/TextView;

    .line 18
    invoke-direct {p0, v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->j0(Landroid/widget/TextView;)V

    .line 21
    const/4 v0, 0x0

    .line 22
    if-eqz p1, :cond_0

    .line 24
    const/high16 v1, 0x3f800000    # 1.0f

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v1, v0

    .line 28
    :goto_0
    invoke-direct {p0, v1}, Lcom/google/android/material/navigation/NavigationBarItemView;->C(F)V

    .line 31
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->w:Landroid/widget/TextView;

    .line 33
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->v:Landroid/widget/TextView;

    .line 35
    iget v3, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->h:F

    .line 37
    iget v4, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->i:F

    .line 39
    iget v5, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->j:F

    .line 41
    iget v6, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->E2:I

    .line 43
    const/4 v7, 0x1

    .line 44
    if-ne v6, v7, :cond_1

    .line 46
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z:Landroid/widget/TextView;

    .line 48
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y:Landroid/widget/TextView;

    .line 50
    iget v3, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->k:F

    .line 52
    iget v4, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->l:F

    .line 54
    iget v5, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->m:F

    .line 56
    :cond_1
    iget v6, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->n:I

    .line 58
    const/4 v8, -0x1

    .line 59
    if-eq v6, v8, :cond_7

    .line 61
    if-eqz v6, :cond_5

    .line 63
    if-eq v6, v7, :cond_3

    .line 65
    const/4 v0, 0x2

    .line 66
    if-eq v6, v0, :cond_2

    .line 68
    goto :goto_1

    .line 69
    :cond_2
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->m0()V

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    if-eqz p1, :cond_4

    .line 75
    invoke-direct {p0, v1, v2, v4, v3}, Lcom/google/android/material/navigation/NavigationBarItemView;->l0(Landroid/view/View;Landroid/view/View;FF)V

    .line 78
    goto :goto_1

    .line 79
    :cond_4
    invoke-direct {p0, v2, v1, v5, v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->l0(Landroid/view/View;Landroid/view/View;FF)V

    .line 82
    goto :goto_1

    .line 83
    :cond_5
    if-eqz p1, :cond_6

    .line 85
    invoke-direct {p0, v1, v2, v4, v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->l0(Landroid/view/View;Landroid/view/View;FF)V

    .line 88
    goto :goto_1

    .line 89
    :cond_6
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->m0()V

    .line 92
    goto :goto_1

    .line 93
    :cond_7
    iget-boolean v6, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->o:Z

    .line 95
    if-eqz v6, :cond_9

    .line 97
    if-eqz p1, :cond_8

    .line 99
    invoke-direct {p0, v1, v2, v4, v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->l0(Landroid/view/View;Landroid/view/View;FF)V

    .line 102
    goto :goto_1

    .line 103
    :cond_8
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarItemView;->m0()V

    .line 106
    goto :goto_1

    .line 107
    :cond_9
    if-eqz p1, :cond_a

    .line 109
    invoke-direct {p0, v1, v2, v4, v3}, Lcom/google/android/material/navigation/NavigationBarItemView;->l0(Landroid/view/View;Landroid/view/View;FF)V

    .line 112
    goto :goto_1

    .line 113
    :cond_a
    invoke-direct {p0, v2, v1, v5, v0}, Lcom/google/android/material/navigation/NavigationBarItemView;->l0(Landroid/view/View;Landroid/view/View;FF)V

    .line 116
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 119
    invoke-virtual {p0, p1}, Landroid/view/View;->setSelected(Z)V

    .line 122
    return-void
.end method

.method public setEnabled(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->v:Landroid/widget/TextView;

    .line 6
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 9
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->w:Landroid/widget/TextView;

    .line 11
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 14
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y:Landroid/widget/TextView;

    .line 16
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 19
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z:Landroid/widget/TextView;

    .line 21
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 24
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->t:Landroid/widget/ImageView;

    .line 26
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 29
    return-void
.end method

.method public setIcon(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->M:Landroid/graphics/drawable/Drawable;

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->M:Landroid/graphics/drawable/Drawable;

    .line 8
    if-eqz p1, :cond_2

    .line 10
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable()Landroid/graphics/drawable/Drawable;

    .line 20
    move-result-object p1

    .line 21
    :goto_0
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->Q:Landroid/graphics/drawable/Drawable;

    .line 27
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->L:Landroid/content/res/ColorStateList;

    .line 29
    if-eqz v0, :cond_2

    .line 31
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 34
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->t:Landroid/widget/ImageView;

    .line 36
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 39
    return-void
.end method

.method public setTitle(Ljava/lang/CharSequence;)V
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->v:Landroid/widget/TextView;

    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->w:Landroid/widget/TextView;

    .line 8
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 11
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y:Landroid/widget/TextView;

    .line 13
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 16
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z:Landroid/widget/TextView;

    .line 18
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->I:Landroidx/appcompat/view/menu/k;

    .line 23
    if-eqz v0, :cond_0

    .line 25
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/k;->getContentDescription()Ljava/lang/CharSequence;

    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 35
    :cond_0
    invoke-virtual {p0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 38
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->I:Landroidx/appcompat/view/menu/k;

    .line 40
    if-eqz v0, :cond_3

    .line 42
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/k;->getTooltipText()Ljava/lang/CharSequence;

    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_2

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->I:Landroidx/appcompat/view/menu/k;

    .line 55
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/k;->getTooltipText()Ljava/lang/CharSequence;

    .line 58
    move-result-object p1

    .line 59
    :cond_3
    :goto_0
    invoke-static {p0, p1}, Landroidx/appcompat/widget/e2;->a(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 62
    return-void
.end method

.method protected abstract t()I
    .annotation build Landroidx/annotation/j0;
    .end annotation
.end method

.method public u()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public u0(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->G:Landroid/content/res/ColorStateList;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->v:Landroid/widget/TextView;

    .line 7
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 10
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->w:Landroid/widget/TextView;

    .line 12
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 15
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->y:Landroid/widget/TextView;

    .line 17
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 20
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->z:Landroid/widget/TextView;

    .line 22
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 25
    :cond_0
    return-void
.end method

.method public v()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->B:I

    .line 3
    return v0
.end method

.method public x()Lcom/google/android/material/internal/BaselineLayout;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarItemView;->u:Lcom/google/android/material/internal/BaselineLayout;

    .line 3
    return-object v0
.end method
