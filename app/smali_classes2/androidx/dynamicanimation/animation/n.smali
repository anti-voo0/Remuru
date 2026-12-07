.class public final Landroidx/dynamicanimation/animation/n;
.super Landroidx/dynamicanimation/animation/h;
.source "SpringAnimation.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/dynamicanimation/animation/h<",
        "Landroidx/dynamicanimation/animation/n;",
        ">;"
    }
.end annotation


# static fields
.field private static final K:F = 3.4028235E38f


# instance fields
.field private H:Landroidx/dynamicanimation/animation/o;

.field private I:F

.field private J:Z


# direct methods
.method public constructor <init>(Landroidx/dynamicanimation/animation/k;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/dynamicanimation/animation/h;-><init>(Landroidx/dynamicanimation/animation/k;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    const p1, 0x7f7fffff    # Float.MAX_VALUE

    .line 3
    iput p1, p0, Landroidx/dynamicanimation/animation/n;->I:F

    const/4 p1, 0x0

    .line 4
    iput-boolean p1, p0, Landroidx/dynamicanimation/animation/n;->J:Z

    return-void
.end method

.method public constructor <init>(Landroidx/dynamicanimation/animation/k;F)V
    .locals 0

    .prologue
    .line 5
    invoke-direct {p0, p1}, Landroidx/dynamicanimation/animation/h;-><init>(Landroidx/dynamicanimation/animation/k;)V

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    const p1, 0x7f7fffff    # Float.MAX_VALUE

    .line 7
    iput p1, p0, Landroidx/dynamicanimation/animation/n;->I:F

    const/4 p1, 0x0

    .line 8
    iput-boolean p1, p0, Landroidx/dynamicanimation/animation/n;->J:Z

    .line 9
    new-instance p1, Landroidx/dynamicanimation/animation/o;

    invoke-direct {p1, p2}, Landroidx/dynamicanimation/animation/o;-><init>(F)V

    iput-object p1, p0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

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
    .line 10
    invoke-direct {p0, p1, p2}, Landroidx/dynamicanimation/animation/h;-><init>(Ljava/lang/Object;Landroidx/dynamicanimation/animation/j;)V

    const/4 p1, 0x0

    .line 11
    iput-object p1, p0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    const p1, 0x7f7fffff    # Float.MAX_VALUE

    .line 12
    iput p1, p0, Landroidx/dynamicanimation/animation/n;->I:F

    const/4 p1, 0x0

    .line 13
    iput-boolean p1, p0, Landroidx/dynamicanimation/animation/n;->J:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Landroidx/dynamicanimation/animation/j;F)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(TK;",
            "Landroidx/dynamicanimation/animation/j<",
            "TK;>;F)V"
        }
    .end annotation

    .prologue
    .line 14
    invoke-direct {p0, p1, p2}, Landroidx/dynamicanimation/animation/h;-><init>(Ljava/lang/Object;Landroidx/dynamicanimation/animation/j;)V

    const/4 p1, 0x0

    .line 15
    iput-object p1, p0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    const p1, 0x7f7fffff    # Float.MAX_VALUE

    .line 16
    iput p1, p0, Landroidx/dynamicanimation/animation/n;->I:F

    const/4 p1, 0x0

    .line 17
    iput-boolean p1, p0, Landroidx/dynamicanimation/animation/n;->J:Z

    .line 18
    new-instance p1, Landroidx/dynamicanimation/animation/o;

    invoke-direct {p1, p3}, Landroidx/dynamicanimation/animation/o;-><init>(F)V

    iput-object p1, p0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    return-void
.end method

.method private F()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    invoke-virtual {v0}, Landroidx/dynamicanimation/animation/o;->d()F

    .line 8
    move-result v0

    .line 9
    float-to-double v0, v0

    .line 10
    iget v2, p0, Landroidx/dynamicanimation/animation/h;->g:F

    .line 12
    float-to-double v2, v2

    .line 13
    cmpl-double v2, v0, v2

    .line 15
    if-gtz v2, :cond_1

    .line 17
    iget v2, p0, Landroidx/dynamicanimation/animation/h;->h:F

    .line 19
    float-to-double v2, v2

    .line 20
    cmpg-double v0, v0, v2

    .line 22
    if-ltz v0, :cond_0

    .line 24
    return-void

    .line 25
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 27
    const-string v1, "Final position of the spring cannot be less than the min value."

    .line 29
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 32
    throw v0

    .line 33
    :cond_1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 35
    const-string v1, "Final position of the spring cannot be greater than the max value."

    .line 37
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 40
    throw v0

    .line 41
    :cond_2
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 43
    const-string v1, "Incomplete SpringAnimation: Either final position or a spring force needs to be set."

    .line 45
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 48
    throw v0
.end method


# virtual methods
.method B(J)Z
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-boolean v1, v0, Landroidx/dynamicanimation/animation/n;->J:Z

    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    const v5, 0x7f7fffff    # Float.MAX_VALUE

    .line 11
    if-eqz v1, :cond_1

    .line 13
    iget v1, v0, Landroidx/dynamicanimation/animation/n;->I:F

    .line 15
    cmpl-float v6, v1, v5

    .line 17
    if-eqz v6, :cond_0

    .line 19
    iget-object v6, v0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 21
    invoke-virtual {v6, v1}, Landroidx/dynamicanimation/animation/o;->h(F)Landroidx/dynamicanimation/animation/o;

    .line 24
    iput v5, v0, Landroidx/dynamicanimation/animation/n;->I:F

    .line 26
    :cond_0
    iget-object v1, v0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 28
    invoke-virtual {v1}, Landroidx/dynamicanimation/animation/o;->d()F

    .line 31
    move-result v1

    .line 32
    iput v1, v0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 34
    iput v4, v0, Landroidx/dynamicanimation/animation/h;->a:F

    .line 36
    iput-boolean v3, v0, Landroidx/dynamicanimation/animation/n;->J:Z

    .line 38
    return v2

    .line 39
    :cond_1
    iget v1, v0, Landroidx/dynamicanimation/animation/n;->I:F

    .line 41
    cmpl-float v1, v1, v5

    .line 43
    if-eqz v1, :cond_2

    .line 45
    iget-object v6, v0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 47
    iget v1, v0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 49
    float-to-double v7, v1

    .line 50
    iget v1, v0, Landroidx/dynamicanimation/animation/h;->a:F

    .line 52
    float-to-double v9, v1

    .line 53
    const-wide/16 v11, 0x2

    .line 55
    div-long v18, p1, v11

    .line 57
    move-wide/from16 v11, v18

    .line 59
    invoke-virtual/range {v6 .. v12}, Landroidx/dynamicanimation/animation/o;->k(DDJ)Landroidx/dynamicanimation/animation/h$p;

    .line 62
    move-result-object v1

    .line 63
    iget-object v6, v0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 65
    iget v7, v0, Landroidx/dynamicanimation/animation/n;->I:F

    .line 67
    invoke-virtual {v6, v7}, Landroidx/dynamicanimation/animation/o;->h(F)Landroidx/dynamicanimation/animation/o;

    .line 70
    iput v5, v0, Landroidx/dynamicanimation/animation/n;->I:F

    .line 72
    iget-object v13, v0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 74
    iget v5, v1, Landroidx/dynamicanimation/animation/h$p;->a:F

    .line 76
    float-to-double v14, v5

    .line 77
    iget v1, v1, Landroidx/dynamicanimation/animation/h$p;->b:F

    .line 79
    float-to-double v5, v1

    .line 80
    move-wide/from16 v16, v5

    .line 82
    invoke-virtual/range {v13 .. v19}, Landroidx/dynamicanimation/animation/o;->k(DDJ)Landroidx/dynamicanimation/animation/h$p;

    .line 85
    move-result-object v1

    .line 86
    iget v5, v1, Landroidx/dynamicanimation/animation/h$p;->a:F

    .line 88
    iput v5, v0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 90
    iget v1, v1, Landroidx/dynamicanimation/animation/h$p;->b:F

    .line 92
    iput v1, v0, Landroidx/dynamicanimation/animation/h;->a:F

    .line 94
    goto :goto_0

    .line 95
    :cond_2
    iget-object v5, v0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 97
    iget v1, v0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 99
    float-to-double v6, v1

    .line 100
    iget v1, v0, Landroidx/dynamicanimation/animation/h;->a:F

    .line 102
    float-to-double v8, v1

    .line 103
    move-wide/from16 v10, p1

    .line 105
    invoke-virtual/range {v5 .. v11}, Landroidx/dynamicanimation/animation/o;->k(DDJ)Landroidx/dynamicanimation/animation/h$p;

    .line 108
    move-result-object v1

    .line 109
    iget v5, v1, Landroidx/dynamicanimation/animation/h$p;->a:F

    .line 111
    iput v5, v0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 113
    iget v1, v1, Landroidx/dynamicanimation/animation/h$p;->b:F

    .line 115
    iput v1, v0, Landroidx/dynamicanimation/animation/h;->a:F

    .line 117
    :goto_0
    iget v1, v0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 119
    iget v5, v0, Landroidx/dynamicanimation/animation/h;->h:F

    .line 121
    invoke-static {v1, v5}, Ljava/lang/Math;->max(FF)F

    .line 124
    move-result v1

    .line 125
    iput v1, v0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 127
    iget v5, v0, Landroidx/dynamicanimation/animation/h;->g:F

    .line 129
    invoke-static {v1, v5}, Ljava/lang/Math;->min(FF)F

    .line 132
    move-result v1

    .line 133
    iput v1, v0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 135
    iget v5, v0, Landroidx/dynamicanimation/animation/h;->a:F

    .line 137
    iget-object v6, v0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 139
    invoke-virtual {v6, v1, v5}, Landroidx/dynamicanimation/animation/o;->b(FF)Z

    .line 142
    move-result v1

    .line 143
    if-eqz v1, :cond_3

    .line 145
    iget-object v1, v0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 147
    invoke-virtual {v1}, Landroidx/dynamicanimation/animation/o;->d()F

    .line 150
    move-result v1

    .line 151
    iput v1, v0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 153
    iput v4, v0, Landroidx/dynamicanimation/animation/h;->a:F

    .line 155
    return v2

    .line 156
    :cond_3
    return v3
.end method

.method public C(F)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/dynamicanimation/animation/h;->f:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iput p1, p0, Landroidx/dynamicanimation/animation/n;->I:F

    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 10
    if-nez v0, :cond_1

    .line 12
    new-instance v0, Landroidx/dynamicanimation/animation/o;

    .line 14
    invoke-direct {v0, p1}, Landroidx/dynamicanimation/animation/o;-><init>(F)V

    .line 17
    iput-object v0, p0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 19
    :cond_1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 21
    invoke-virtual {v0, p1}, Landroidx/dynamicanimation/animation/o;->h(F)Landroidx/dynamicanimation/animation/o;

    .line 24
    invoke-virtual {p0}, Landroidx/dynamicanimation/animation/n;->z()V

    .line 27
    return-void
.end method

.method public D()Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 3
    iget-wide v0, v0, Landroidx/dynamicanimation/animation/o;->b:D

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    cmpl-double v0, v0, v2

    .line 9
    if-lez v0, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public E()Landroidx/dynamicanimation/animation/o;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 3
    return-object v0
.end method

.method public G(Landroidx/dynamicanimation/animation/o;)Landroidx/dynamicanimation/animation/n;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 3
    return-object p0
.end method

.method public H()V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/dynamicanimation/animation/n;->D()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    invoke-virtual {p0}, Landroidx/dynamicanimation/animation/h;->g()Landroidx/dynamicanimation/animation/c;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/dynamicanimation/animation/c;->k()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 17
    iget-boolean v0, p0, Landroidx/dynamicanimation/animation/h;->f:Z

    .line 19
    if-eqz v0, :cond_0

    .line 21
    const/4 v0, 0x1

    .line 22
    iput-boolean v0, p0, Landroidx/dynamicanimation/animation/n;->J:Z

    .line 24
    :cond_0
    return-void

    .line 25
    :cond_1
    new-instance v0, Landroid/util/AndroidRuntimeException;

    .line 27
    const-string v1, "Animations may only be started on the same thread as the animation handler"

    .line 29
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 32
    throw v0

    .line 33
    :cond_2
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 35
    const-string v1, "Spring animations can only come to an end when there is damping"

    .line 37
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 40
    throw v0
.end method

.method public d()V
    .locals 3
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/dynamicanimation/animation/h;->d()V

    .line 4
    iget v0, p0, Landroidx/dynamicanimation/animation/n;->I:F

    .line 6
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 9
    cmpl-float v2, v0, v1

    .line 11
    if-eqz v2, :cond_1

    .line 13
    iget-object v2, p0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 15
    if-nez v2, :cond_0

    .line 17
    new-instance v2, Landroidx/dynamicanimation/animation/o;

    .line 19
    invoke-direct {v2, v0}, Landroidx/dynamicanimation/animation/o;-><init>(F)V

    .line 22
    iput-object v2, p0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {v2, v0}, Landroidx/dynamicanimation/animation/o;->h(F)Landroidx/dynamicanimation/animation/o;

    .line 28
    :goto_0
    iput v1, p0, Landroidx/dynamicanimation/animation/n;->I:F

    .line 30
    :cond_1
    return-void
.end method

.method f(FF)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/dynamicanimation/animation/o;->a(FF)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method l(FF)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/dynamicanimation/animation/o;->b(FF)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method y(F)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public z()V
    .locals 3
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/dynamicanimation/animation/n;->F()V

    .line 4
    iget-object v0, p0, Landroidx/dynamicanimation/animation/n;->H:Landroidx/dynamicanimation/animation/o;

    .line 6
    invoke-virtual {p0}, Landroidx/dynamicanimation/animation/h;->k()F

    .line 9
    move-result v1

    .line 10
    float-to-double v1, v1

    .line 11
    invoke-virtual {v0, v1, v2}, Landroidx/dynamicanimation/animation/o;->j(D)V

    .line 14
    invoke-super {p0}, Landroidx/dynamicanimation/animation/h;->z()V

    .line 17
    return-void
.end method
