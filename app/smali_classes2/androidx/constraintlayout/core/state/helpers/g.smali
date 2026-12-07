.class public Landroidx/constraintlayout/core/state/helpers/g;
.super Landroidx/constraintlayout/core/state/f;
.source "GridReference.java"


# static fields
.field private static final F0:Ljava/lang/String;

.field private static final G0:Ljava/lang/String;


# instance fields
.field private A0:Ljava/lang/String;

.field private B0:Ljava/lang/String;

.field private C0:Ljava/lang/String;

.field private D0:Ljava/lang/String;

.field private E0:I

.field private q0:Landroidx/constraintlayout/core/utils/b;

.field private r0:I

.field private s0:I

.field private t0:I

.field private u0:I

.field private v0:I

.field private w0:I

.field private x0:I

.field private y0:F

.field private z0:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "subgridbycolrow"

    sput-object v0, Landroidx/constraintlayout/core/state/helpers/g;->G0:Ljava/lang/String;

    const-string v0, "spansrespectwidgetorder"

    sput-object v0, Landroidx/constraintlayout/core/state/helpers/g;->F0:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/state/k$d;)V
    .locals 1
    .param p1    # Landroidx/constraintlayout/core/state/k;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/constraintlayout/core/state/k$d;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/core/state/f;-><init>(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/state/k$d;)V

    .line 4
    const/4 p1, 0x0

    .line 5
    iput p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->r0:I

    .line 7
    iput p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->s0:I

    .line 9
    iput p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->t0:I

    .line 11
    iput p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->u0:I

    .line 13
    sget-object p1, Landroidx/constraintlayout/core/state/k$d;->ROW:Landroidx/constraintlayout/core/state/k$d;

    .line 15
    const/4 v0, 0x1

    .line 16
    if-ne p2, p1, :cond_0

    .line 18
    iput v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->w0:I

    .line 20
    return-void

    .line 21
    :cond_0
    sget-object p1, Landroidx/constraintlayout/core/state/k$d;->COLUMN:Landroidx/constraintlayout/core/state/k$d;

    .line 23
    if-ne p2, p1, :cond_1

    .line 25
    iput v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->x0:I

    .line 27
    :cond_1
    return-void
.end method


# virtual methods
.method public R0()Landroidx/constraintlayout/core/widgets/j;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->q0:Landroidx/constraintlayout/core/utils/b;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/constraintlayout/core/utils/b;

    .line 7
    invoke-direct {v0}, Landroidx/constraintlayout/core/utils/b;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->q0:Landroidx/constraintlayout/core/utils/b;

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->q0:Landroidx/constraintlayout/core/utils/b;

    .line 14
    return-object v0
.end method

.method public T0(Landroidx/constraintlayout/core/widgets/j;)V
    .locals 1
    .param p1    # Landroidx/constraintlayout/core/widgets/j;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/constraintlayout/core/utils/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/constraintlayout/core/utils/b;

    .line 7
    iput-object p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->q0:Landroidx/constraintlayout/core/utils/b;

    .line 9
    return-void

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    iput-object p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->q0:Landroidx/constraintlayout/core/utils/b;

    .line 13
    return-void
.end method

.method public U0()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->B0:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public V0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->x0:I

    .line 3
    return v0
.end method

.method public W0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->E0:I

    .line 3
    return v0
.end method

.method public X0()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->y0:F

    .line 3
    return v0
.end method

.method public Y0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->v0:I

    .line 3
    return v0
.end method

.method public Z0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->u0:I

    .line 3
    return v0
.end method

.method public a1()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->s0:I

    .line 3
    return v0
.end method

.method public apply()V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/core/state/helpers/g;->R0()Landroidx/constraintlayout/core/widgets/j;

    .line 4
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->q0:Landroidx/constraintlayout/core/utils/b;

    .line 6
    iget v1, p0, Landroidx/constraintlayout/core/state/helpers/g;->v0:I

    .line 8
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/utils/b;->s3(I)V

    .line 11
    iget v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->w0:I

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-object v1, p0, Landroidx/constraintlayout/core/state/helpers/g;->q0:Landroidx/constraintlayout/core/utils/b;

    .line 17
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/utils/b;->u3(I)V

    .line 20
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->x0:I

    .line 22
    if-eqz v0, :cond_1

    .line 24
    iget-object v1, p0, Landroidx/constraintlayout/core/state/helpers/g;->q0:Landroidx/constraintlayout/core/utils/b;

    .line 26
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/utils/b;->o3(I)V

    .line 29
    :cond_1
    iget v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->y0:F

    .line 31
    const/4 v1, 0x0

    .line 32
    cmpl-float v2, v0, v1

    .line 34
    if-eqz v2, :cond_2

    .line 36
    iget-object v2, p0, Landroidx/constraintlayout/core/state/helpers/g;->q0:Landroidx/constraintlayout/core/utils/b;

    .line 38
    invoke-virtual {v2, v0}, Landroidx/constraintlayout/core/utils/b;->r3(F)V

    .line 41
    :cond_2
    iget v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->z0:F

    .line 43
    cmpl-float v1, v0, v1

    .line 45
    if-eqz v1, :cond_3

    .line 47
    iget-object v1, p0, Landroidx/constraintlayout/core/state/helpers/g;->q0:Landroidx/constraintlayout/core/utils/b;

    .line 49
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/utils/b;->x3(F)V

    .line 52
    :cond_3
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->A0:Ljava/lang/String;

    .line 54
    if-eqz v0, :cond_4

    .line 56
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_4

    .line 62
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->q0:Landroidx/constraintlayout/core/utils/b;

    .line 64
    iget-object v1, p0, Landroidx/constraintlayout/core/state/helpers/g;->A0:Ljava/lang/String;

    .line 66
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/utils/b;->t3(Ljava/lang/String;)V

    .line 69
    :cond_4
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->B0:Ljava/lang/String;

    .line 71
    if-eqz v0, :cond_5

    .line 73
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_5

    .line 79
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->q0:Landroidx/constraintlayout/core/utils/b;

    .line 81
    iget-object v1, p0, Landroidx/constraintlayout/core/state/helpers/g;->B0:Ljava/lang/String;

    .line 83
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/utils/b;->n3(Ljava/lang/String;)V

    .line 86
    :cond_5
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->C0:Ljava/lang/String;

    .line 88
    if-eqz v0, :cond_6

    .line 90
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 93
    move-result v0

    .line 94
    if-nez v0, :cond_6

    .line 96
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->q0:Landroidx/constraintlayout/core/utils/b;

    .line 98
    iget-object v1, p0, Landroidx/constraintlayout/core/state/helpers/g;->C0:Ljava/lang/String;

    .line 100
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/utils/b;->w3(Ljava/lang/CharSequence;)V

    .line 103
    :cond_6
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->D0:Ljava/lang/String;

    .line 105
    if-eqz v0, :cond_7

    .line 107
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 110
    move-result v0

    .line 111
    if-nez v0, :cond_7

    .line 113
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->q0:Landroidx/constraintlayout/core/utils/b;

    .line 115
    iget-object v1, p0, Landroidx/constraintlayout/core/state/helpers/g;->D0:Ljava/lang/String;

    .line 117
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/utils/b;->v3(Ljava/lang/String;)V

    .line 120
    :cond_7
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->q0:Landroidx/constraintlayout/core/utils/b;

    .line 122
    iget v1, p0, Landroidx/constraintlayout/core/state/helpers/g;->E0:I

    .line 124
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/utils/b;->q3(I)V

    .line 127
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->q0:Landroidx/constraintlayout/core/utils/b;

    .line 129
    iget v1, p0, Landroidx/constraintlayout/core/state/helpers/g;->r0:I

    .line 131
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/widgets/n;->H2(I)V

    .line 134
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->q0:Landroidx/constraintlayout/core/utils/b;

    .line 136
    iget v1, p0, Landroidx/constraintlayout/core/state/helpers/g;->s0:I

    .line 138
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/widgets/n;->E2(I)V

    .line 141
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->q0:Landroidx/constraintlayout/core/utils/b;

    .line 143
    iget v1, p0, Landroidx/constraintlayout/core/state/helpers/g;->t0:I

    .line 145
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/widgets/n;->I2(I)V

    .line 148
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->q0:Landroidx/constraintlayout/core/utils/b;

    .line 150
    iget v1, p0, Landroidx/constraintlayout/core/state/helpers/g;->u0:I

    .line 152
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/widgets/n;->D2(I)V

    .line 155
    invoke-virtual {p0}, Landroidx/constraintlayout/core/state/f;->Q0()V

    .line 158
    return-void
.end method

.method public b1()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->r0:I

    .line 3
    return v0
.end method

.method public c1()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->t0:I

    .line 3
    return v0
.end method

.method public d1()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->A0:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public e1()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->w0:I

    .line 3
    return v0
.end method

.method public f1()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->D0:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public g1()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->C0:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public h1()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->z0:F

    .line 3
    return v0
.end method

.method public i1(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->B0:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public j1(I)V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/constraintlayout/core/state/f;->S0()Landroidx/constraintlayout/core/state/k$d;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/constraintlayout/core/state/k$d;->ROW:Landroidx/constraintlayout/core/state/k$d;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->x0:I

    .line 12
    return-void
.end method

.method public k1(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->E0:I

    .line 3
    return-void
.end method

.method public l1(Ljava/lang/String;)V
    .locals 4
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto :goto_2

    .line 8
    :cond_0
    const-string v0, "\\|"

    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x0

    .line 15
    iput v0, p0, Landroidx/constraintlayout/core/state/helpers/g;->E0:I

    .line 17
    array-length v1, p1

    .line 18
    :goto_0
    if-ge v0, v1, :cond_3

    .line 20
    aget-object v2, p1, v0

    .line 22
    invoke-virtual {v2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    const-string v3, "subgridbycolrow"

    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    move-result v3

    .line 35
    if-nez v3, :cond_2

    .line 37
    const-string v3, "spansrespectwidgetorder"

    .line 39
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    move-result v2

    .line 43
    if-nez v2, :cond_1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    iget v2, p0, Landroidx/constraintlayout/core/state/helpers/g;->E0:I

    .line 48
    or-int/lit8 v2, v2, 0x2

    .line 50
    iput v2, p0, Landroidx/constraintlayout/core/state/helpers/g;->E0:I

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    iget v2, p0, Landroidx/constraintlayout/core/state/helpers/g;->E0:I

    .line 55
    or-int/lit8 v2, v2, 0x1

    .line 57
    iput v2, p0, Landroidx/constraintlayout/core/state/helpers/g;->E0:I

    .line 59
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_3
    :goto_2
    return-void
.end method

.method public m1(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->y0:F

    .line 3
    return-void
.end method

.method public n1(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->v0:I

    .line 3
    return-void
.end method

.method public o1(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->u0:I

    .line 3
    return-void
.end method

.method public p1(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->s0:I

    .line 3
    return-void
.end method

.method public q1(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->r0:I

    .line 3
    return-void
.end method

.method public r1(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->t0:I

    .line 3
    return-void
.end method

.method public s1(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->A0:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public t1(I)V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/constraintlayout/core/state/f;->S0()Landroidx/constraintlayout/core/state/k$d;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/constraintlayout/core/state/k$d;->COLUMN:Landroidx/constraintlayout/core/state/k$d;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->w0:I

    .line 12
    return-void
.end method

.method public u1(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->D0:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public v1(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->C0:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public w1(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/helpers/g;->z0:F

    .line 3
    return-void
.end method
