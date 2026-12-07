.class public final Lcom/google/android/material/transition/n;
.super Lcom/google/android/material/transition/q;
.source "MaterialFade.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/android/material/transition/q<",
        "Lcom/google/android/material/transition/d;",
        ">;"
    }
.end annotation


# static fields
.field private static final P2:F = 0.8f

.field private static final Q2:F = 0.3f

.field private static final R2:I
    .annotation build Landroidx/annotation/f;
    .end annotation
.end field

.field private static final S2:I
    .annotation build Landroidx/annotation/f;
    .end annotation
.end field

.field private static final T2:I
    .annotation build Landroidx/annotation/f;
    .end annotation
.end field

.field private static final U2:I
    .annotation build Landroidx/annotation/f;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget v0, Lk5/a$c;->Q9:I

    .line 3
    sput v0, Lcom/google/android/material/transition/n;->R2:I

    .line 5
    sget v0, Lk5/a$c;->T9:I

    .line 7
    sput v0, Lcom/google/android/material/transition/n;->S2:I

    .line 9
    sget v0, Lk5/a$c;->Z9:I

    .line 11
    sput v0, Lcom/google/android/material/transition/n;->T2:I

    .line 13
    sget v0, Lk5/a$c;->Y9:I

    .line 15
    sput v0, Lcom/google/android/material/transition/n;->U2:I

    .line 17
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/google/android/material/transition/n;->l1()Lcom/google/android/material/transition/d;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/google/android/material/transition/n;->m1()Lcom/google/android/material/transition/w;

    .line 8
    move-result-object v1

    .line 9
    invoke-direct {p0, v0, v1}, Lcom/google/android/material/transition/q;-><init>(Lcom/google/android/material/transition/w;Lcom/google/android/material/transition/w;)V

    .line 12
    return-void
.end method

.method private static l1()Lcom/google/android/material/transition/d;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/transition/d;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/transition/d;-><init>()V

    .line 6
    const v1, 0x3e99999a    # 0.3f

    .line 9
    invoke-virtual {v0, v1}, Lcom/google/android/material/transition/d;->e(F)V

    .line 12
    return-object v0
.end method

.method private static m1()Lcom/google/android/material/transition/w;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/transition/r;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lcom/google/android/material/transition/r;-><init>(Z)V

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Lcom/google/android/material/transition/r;->o(Z)V

    .line 11
    const v1, 0x3f4ccccd    # 0.8f

    .line 14
    invoke-virtual {v0, v1}, Lcom/google/android/material/transition/r;->l(F)V

    .line 17
    return-object v0
.end method


# virtual methods
.method public bridge synthetic S0(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/g0;Landroidx/transition/g0;)Landroid/animation/Animator;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/google/android/material/transition/q;->S0(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/g0;Landroidx/transition/g0;)Landroid/animation/Animator;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic U0(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/g0;Landroidx/transition/g0;)Landroid/animation/Animator;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/google/android/material/transition/q;->U0(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/g0;Landroidx/transition/g0;)Landroid/animation/Animator;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Y0(Lcom/google/android/material/transition/w;)V
    .locals 0
    .param p1    # Lcom/google/android/material/transition/w;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/google/android/material/transition/q;->Y0(Lcom/google/android/material/transition/w;)V

    .line 4
    return-void
.end method

.method public bridge synthetic a1()V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/transition/q;->a1()V

    .line 4
    return-void
.end method

.method c1(Z)Landroid/animation/TimeInterpolator;
    .locals 0
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    sget-object p1, Lcom/google/android/material/animation/c;->a:Landroid/animation/TimeInterpolator;

    .line 3
    return-object p1
.end method

.method d1(Z)I
    .locals 0
    .annotation build Landroidx/annotation/f;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    sget p1, Lcom/google/android/material/transition/n;->R2:I

    .line 5
    return p1

    .line 6
    :cond_0
    sget p1, Lcom/google/android/material/transition/n;->S2:I

    .line 8
    return p1
.end method

.method public bridge synthetic e0()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method e1(Z)I
    .locals 0
    .annotation build Landroidx/annotation/f;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    sget p1, Lcom/google/android/material/transition/n;->T2:I

    .line 5
    return p1

    .line 6
    :cond_0
    sget p1, Lcom/google/android/material/transition/n;->U2:I

    .line 8
    return p1
.end method

.method public bridge synthetic f1()Lcom/google/android/material/transition/w;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/transition/q;->f1()Lcom/google/android/material/transition/w;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic h1()Lcom/google/android/material/transition/w;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Lcom/google/android/material/transition/q;->h1()Lcom/google/android/material/transition/w;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic j1(Lcom/google/android/material/transition/w;)Z
    .locals 0
    .param p1    # Lcom/google/android/material/transition/w;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/google/android/material/transition/q;->j1(Lcom/google/android/material/transition/w;)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic k1(Lcom/google/android/material/transition/w;)V
    .locals 0
    .param p1    # Lcom/google/android/material/transition/w;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/google/android/material/transition/q;->k1(Lcom/google/android/material/transition/w;)V

    .line 4
    return-void
.end method
