.class public Lcom/google/android/material/color/utilities/k;
.super Ljava/lang/Object;
.source "DynamicScheme.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:Lcom/google/android/material/color/utilities/l;

.field public final c:Lcom/google/android/material/color/utilities/u6;

.field public final d:Z

.field public final e:D

.field public final f:Lcom/google/android/material/color/utilities/r6;

.field public final g:Lcom/google/android/material/color/utilities/r6;

.field public final h:Lcom/google/android/material/color/utilities/r6;

.field public final i:Lcom/google/android/material/color/utilities/r6;

.field public final j:Lcom/google/android/material/color/utilities/r6;

.field public final k:Lcom/google/android/material/color/utilities/r6;


# direct methods
.method public constructor <init>(Lcom/google/android/material/color/utilities/l;Lcom/google/android/material/color/utilities/u6;ZDLcom/google/android/material/color/utilities/r6;Lcom/google/android/material/color/utilities/r6;Lcom/google/android/material/color/utilities/r6;Lcom/google/android/material/color/utilities/r6;Lcom/google/android/material/color/utilities/r6;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Lcom/google/android/material/color/utilities/l;->k()I

    .line 7
    move-result v0

    .line 8
    iput v0, p0, Lcom/google/android/material/color/utilities/k;->a:I

    .line 10
    iput-object p1, p0, Lcom/google/android/material/color/utilities/k;->b:Lcom/google/android/material/color/utilities/l;

    .line 12
    iput-object p2, p0, Lcom/google/android/material/color/utilities/k;->c:Lcom/google/android/material/color/utilities/u6;

    .line 14
    iput-boolean p3, p0, Lcom/google/android/material/color/utilities/k;->d:Z

    .line 16
    iput-wide p4, p0, Lcom/google/android/material/color/utilities/k;->e:D

    .line 18
    iput-object p6, p0, Lcom/google/android/material/color/utilities/k;->f:Lcom/google/android/material/color/utilities/r6;

    .line 20
    iput-object p7, p0, Lcom/google/android/material/color/utilities/k;->g:Lcom/google/android/material/color/utilities/r6;

    .line 22
    iput-object p8, p0, Lcom/google/android/material/color/utilities/k;->h:Lcom/google/android/material/color/utilities/r6;

    .line 24
    iput-object p9, p0, Lcom/google/android/material/color/utilities/k;->i:Lcom/google/android/material/color/utilities/r6;

    .line 26
    iput-object p10, p0, Lcom/google/android/material/color/utilities/k;->j:Lcom/google/android/material/color/utilities/r6;

    .line 28
    const-wide/high16 p1, 0x4039000000000000L    # 25.0

    .line 30
    const-wide/high16 p3, 0x4055000000000000L    # 84.0

    .line 32
    invoke-static {p1, p2, p3, p4}, Lcom/google/android/material/color/utilities/r6;->b(DD)Lcom/google/android/material/color/utilities/r6;

    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, Lcom/google/android/material/color/utilities/k;->k:Lcom/google/android/material/color/utilities/r6;

    .line 38
    return-void
.end method

.method public static L(Lcom/google/android/material/color/utilities/l;[D[D)D
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/color/utilities/l;->d()D

    .line 4
    move-result-wide v0

    .line 5
    array-length p0, p2

    .line 6
    const/4 v2, 0x1

    .line 7
    const/4 v3, 0x0

    .line 8
    if-ne p0, v2, :cond_0

    .line 10
    aget-wide p0, p2, v3

    .line 12
    add-double/2addr v0, p0

    .line 13
    invoke-static {v0, v1}, Lcom/google/android/material/color/utilities/u5;->g(D)D

    .line 16
    move-result-wide p0

    .line 17
    return-wide p0

    .line 18
    :cond_0
    array-length p0, p1

    .line 19
    :goto_0
    add-int/lit8 v2, p0, -0x2

    .line 21
    if-gt v3, v2, :cond_2

    .line 23
    aget-wide v4, p1, v3

    .line 25
    add-int/lit8 v2, v3, 0x1

    .line 27
    aget-wide v6, p1, v2

    .line 29
    cmpg-double v4, v4, v0

    .line 31
    if-gez v4, :cond_1

    .line 33
    cmpg-double v4, v0, v6

    .line 35
    if-gez v4, :cond_1

    .line 37
    aget-wide p0, p2, v3

    .line 39
    add-double/2addr v0, p0

    .line 40
    invoke-static {v0, v1}, Lcom/google/android/material/color/utilities/u5;->g(D)D

    .line 43
    move-result-wide p0

    .line 44
    return-wide p0

    .line 45
    :cond_1
    move v3, v2

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    return-wide v0
.end method


# virtual methods
.method public A()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->L2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public B()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->M2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public C()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->N2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public D()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->O2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public E()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->P2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public F()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->Q2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public G()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->R2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public H()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->S2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public I()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->T2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public J()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->U2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public K()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->V2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public M()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->W2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public N()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->X2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public O()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->Y2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public P()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->Z2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public Q()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->a3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public R()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->b3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public S()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->c3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public T()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->d3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public U()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->e3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public V()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->f3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public W()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->g3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public X()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->h3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public Y()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->i3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public Z()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->j3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public a(Lcom/google/android/material/color/utilities/j;)I
    .locals 0
    .param p1    # Lcom/google/android/material/color/utilities/j;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1, p0}, Lcom/google/android/material/color/utilities/j;->h(Lcom/google/android/material/color/utilities/k;)I

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public a0()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->k3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->g2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public b0()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->l3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public c()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->h2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public c0()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->m3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->i2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public d0()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->n3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->j2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public e0()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->o3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public f()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->k2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public f0()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->p3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public g()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->l2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public g0()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->q3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public h(Lcom/google/android/material/color/utilities/j;)Lcom/google/android/material/color/utilities/l;
    .locals 0
    .param p1    # Lcom/google/android/material/color/utilities/j;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p0}, Lcom/google/android/material/color/utilities/j;->i(Lcom/google/android/material/color/utilities/k;)Lcom/google/android/material/color/utilities/l;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public h0()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->r3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public i()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->o2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public i0()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->s3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public j()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->p2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public j0()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->t3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public k()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->q2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public k0()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->u3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public l()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->w2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public l0()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->v3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public m()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->x2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public m0()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->w3()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public n()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->y2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public o()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->z2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public p()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->A2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public q()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->B2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public r()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->C2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public s()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->D2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public t()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->E2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public u()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->F2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public v()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->G2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public w()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->H2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public x()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->I2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public y()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->J2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public z()I
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/t5;

    .line 3
    invoke-direct {v0}, Lcom/google/android/material/color/utilities/t5;-><init>()V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/t5;->K2()Lcom/google/android/material/color/utilities/j;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/k;->a(Lcom/google/android/material/color/utilities/j;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method
