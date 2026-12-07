.class public final Landroidx/dynamicanimation/animation/i;
.super Landroidx/dynamicanimation/animation/h;
.source "FlingAnimation.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/dynamicanimation/animation/i$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/dynamicanimation/animation/h<",
        "Landroidx/dynamicanimation/animation/i;",
        ">;"
    }
.end annotation


# instance fields
.field private final H:Landroidx/dynamicanimation/animation/i$a;


# direct methods
.method public constructor <init>(Landroidx/dynamicanimation/animation/k;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/dynamicanimation/animation/h;-><init>(Landroidx/dynamicanimation/animation/k;)V

    .line 2
    new-instance p1, Landroidx/dynamicanimation/animation/i$a;

    invoke-direct {p1}, Landroidx/dynamicanimation/animation/i$a;-><init>()V

    iput-object p1, p0, Landroidx/dynamicanimation/animation/i;->H:Landroidx/dynamicanimation/animation/i$a;

    .line 3
    invoke-virtual {p0}, Landroidx/dynamicanimation/animation/h;->k()F

    move-result v0

    invoke-virtual {p1, v0}, Landroidx/dynamicanimation/animation/i$a;->e(F)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Landroidx/dynamicanimation/animation/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(TK;",
            "Landroidx/dynamicanimation/animation/j<",
            "TK;>;)V"
        }
    .end annotation

    .prologue
    .line 4
    invoke-direct {p0, p1, p2}, Landroidx/dynamicanimation/animation/h;-><init>(Ljava/lang/Object;Landroidx/dynamicanimation/animation/j;)V

    .line 5
    new-instance p1, Landroidx/dynamicanimation/animation/i$a;

    invoke-direct {p1}, Landroidx/dynamicanimation/animation/i$a;-><init>()V

    iput-object p1, p0, Landroidx/dynamicanimation/animation/i;->H:Landroidx/dynamicanimation/animation/i$a;

    .line 6
    invoke-virtual {p0}, Landroidx/dynamicanimation/animation/h;->k()F

    move-result p2

    invoke-virtual {p1, p2}, Landroidx/dynamicanimation/animation/i$a;->e(F)V

    return-void
.end method


# virtual methods
.method B(J)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/i;->H:Landroidx/dynamicanimation/animation/i$a;

    .line 3
    iget v1, p0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 5
    iget v2, p0, Landroidx/dynamicanimation/animation/h;->a:F

    .line 7
    invoke-virtual {v0, v1, v2, p1, p2}, Landroidx/dynamicanimation/animation/i$a;->f(FFJ)Landroidx/dynamicanimation/animation/h$p;

    .line 10
    move-result-object p1

    .line 11
    iget p2, p1, Landroidx/dynamicanimation/animation/h$p;->a:F

    .line 13
    iput p2, p0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 15
    iget p1, p1, Landroidx/dynamicanimation/animation/h$p;->b:F

    .line 17
    iput p1, p0, Landroidx/dynamicanimation/animation/h;->a:F

    .line 19
    iget v0, p0, Landroidx/dynamicanimation/animation/h;->h:F

    .line 21
    cmpg-float v1, p2, v0

    .line 23
    const/4 v2, 0x1

    .line 24
    if-gez v1, :cond_0

    .line 26
    iput v0, p0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 28
    return v2

    .line 29
    :cond_0
    iget v0, p0, Landroidx/dynamicanimation/animation/h;->g:F

    .line 31
    cmpl-float v1, p2, v0

    .line 33
    if-lez v1, :cond_1

    .line 35
    iput v0, p0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 37
    return v2

    .line 38
    :cond_1
    invoke-virtual {p0, p2, p1}, Landroidx/dynamicanimation/animation/i;->l(FF)Z

    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_2

    .line 44
    return v2

    .line 45
    :cond_2
    const/4 p1, 0x0

    .line 46
    return p1
.end method

.method public C()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/i;->H:Landroidx/dynamicanimation/animation/i$a;

    .line 3
    invoke-virtual {v0}, Landroidx/dynamicanimation/animation/i$a;->c()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public D(F)Landroidx/dynamicanimation/animation/i;
    .locals 1
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            fromInclusive = false
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p1, v0

    .line 4
    if-lez v0, :cond_0

    .line 6
    iget-object v0, p0, Landroidx/dynamicanimation/animation/i;->H:Landroidx/dynamicanimation/animation/i$a;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/dynamicanimation/animation/i$a;->d(F)V

    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 14
    const-string v0, "Friction must be positive"

    .line 16
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p1
.end method

.method public E(F)Landroidx/dynamicanimation/animation/i;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/dynamicanimation/animation/h;->g:F

    .line 3
    return-object p0
.end method

.method public F(F)Landroidx/dynamicanimation/animation/i;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/dynamicanimation/animation/h;->h:F

    .line 3
    return-object p0
.end method

.method public G(F)Landroidx/dynamicanimation/animation/i;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/dynamicanimation/animation/h;->a:F

    .line 3
    return-object p0
.end method

.method f(FF)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/i;->H:Landroidx/dynamicanimation/animation/i$a;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/dynamicanimation/animation/i$a;->a(FF)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method l(FF)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/dynamicanimation/animation/h;->g:F

    .line 3
    cmpl-float v0, p1, v0

    .line 5
    if-gez v0, :cond_1

    .line 7
    iget v0, p0, Landroidx/dynamicanimation/animation/h;->h:F

    .line 9
    cmpg-float v0, p1, v0

    .line 11
    if-lez v0, :cond_1

    .line 13
    iget-object v0, p0, Landroidx/dynamicanimation/animation/i;->H:Landroidx/dynamicanimation/animation/i$a;

    .line 15
    invoke-virtual {v0, p1, p2}, Landroidx/dynamicanimation/animation/i$a;->b(FF)Z

    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1

    .line 24
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 25
    return p1
.end method

.method public r(F)Landroidx/dynamicanimation/animation/h;
    .locals 0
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
    iput p1, p0, Landroidx/dynamicanimation/animation/h;->g:F

    .line 3
    return-object p0
.end method

.method public s(F)Landroidx/dynamicanimation/animation/h;
    .locals 0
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
    iput p1, p0, Landroidx/dynamicanimation/animation/h;->h:F

    .line 3
    return-object p0
.end method

.method public x(F)Landroidx/dynamicanimation/animation/h;
    .locals 0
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
    iput p1, p0, Landroidx/dynamicanimation/animation/h;->a:F

    .line 3
    return-object p0
.end method

.method y(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/i;->H:Landroidx/dynamicanimation/animation/i$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/dynamicanimation/animation/i$a;->e(F)V

    .line 6
    return-void
.end method
