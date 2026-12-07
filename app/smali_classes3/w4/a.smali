.class public Lw4/a;
.super Ljava/lang/Object;
.source "DatePickerBuilder.java"


# instance fields
.field private a:Landroid/content/Context;

.field private b:Lz4/f;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ly4/l;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lw4/a;->a:Landroid/content/Context;

    .line 6
    new-instance v0, Lz4/f;

    .line 8
    invoke-direct {v0, p1}, Lz4/f;-><init>(Landroid/content/Context;)V

    .line 11
    iput-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-virtual {v0, p1}, Lz4/f;->i0(I)V

    .line 17
    iget-object p1, p0, Lw4/a;->b:Lz4/f;

    .line 19
    invoke-virtual {p1, p2}, Lz4/f;->H0(Ly4/l;)V

    .line 22
    return-void
.end method


# virtual methods
.method public A(I)Lw4/a;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    iget-object v1, p0, Lw4/a;->a:Landroid/content/Context;

    .line 5
    invoke-static {v1, p1}, Landroidx/core/content/e;->getColor(Landroid/content/Context;I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lz4/f;->d0(I)V

    .line 12
    return-object p0
.end method

.method public B(I)Lw4/a;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    iget-object v1, p0, Lw4/a;->a:Landroid/content/Context;

    .line 5
    invoke-static {v1, p1}, Landroidx/core/content/e;->getColor(Landroid/content/Context;I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lz4/f;->f0(I)V

    .line 12
    return-object p0
.end method

.method public C(I)Lw4/a;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    iget-object v1, p0, Lw4/a;->a:Landroid/content/Context;

    .line 5
    invoke-static {v1, p1}, Landroidx/core/content/e;->getColor(Landroid/content/Context;I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lz4/f;->g0(I)V

    .line 12
    return-object p0
.end method

.method public D(Z)Lw4/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->j0(Z)V

    .line 6
    return-object p0
.end method

.method public E(Ljava/util/Calendar;)Lw4/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->h0(Ljava/util/Calendar;)V

    .line 6
    return-object p0
.end method

.method public F(I)Lw4/a;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    iget-object v1, p0, Lw4/a;->a:Landroid/content/Context;

    .line 5
    invoke-static {v1, p1}, Landroidx/core/content/e;->getColor(Landroid/content/Context;I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lz4/f;->l0(I)V

    .line 12
    return-object p0
.end method

.method public G(I)Lw4/a;
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->m0(I)V

    .line 6
    return-object p0
.end method

.method public H(Ljava/util/List;)Lw4/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/util/Calendar;",
            ">;)",
            "Lw4/a;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->n0(Ljava/util/List;)V

    .line 6
    return-object p0
.end method

.method public I(I)Lw4/a;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    iget-object v1, p0, Lw4/a;->a:Landroid/content/Context;

    .line 5
    invoke-static {v1, p1}, Landroidx/core/content/e;->getColor(Landroid/content/Context;I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lz4/f;->o0(I)V

    .line 12
    return-object p0
.end method

.method public J(Ljava/util/List;)Lw4/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/applandeo/materialcalendarview/m;",
            ">;)",
            "Lw4/a;"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Lz4/f;->q0(Z)V

    .line 9
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 11
    invoke-virtual {v0, p1}, Lz4/f;->p0(Ljava/util/List;)V

    .line 14
    :cond_0
    return-object p0
.end method

.method public K(I)Lw4/a;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/v;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    iget-object v1, p0, Lw4/a;->a:Landroid/content/Context;

    .line 5
    invoke-static {v1, p1}, Landroidx/core/content/e;->getDrawable(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p1}, Lz4/f;->r0(Landroid/graphics/drawable/Drawable;)V

    .line 12
    return-object p0
.end method

.method public L(Ly4/j;)Lw4/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->F0(Ly4/j;)V

    .line 6
    return-object p0
.end method

.method public M(I)Lw4/a;
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->s0(I)V

    .line 6
    return-object p0
.end method

.method public N(I)Lw4/a;
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->t0(I)V

    .line 6
    return-object p0
.end method

.method public O(I)Lw4/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->u0(I)V

    .line 6
    return-object p0
.end method

.method public P(Ljava/util/Calendar;)Lw4/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->y0(Ljava/util/Calendar;)V

    .line 6
    return-object p0
.end method

.method public Q(I)Lw4/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->z0(I)V

    .line 6
    return-object p0
.end method

.method public R(Ljava/util/Calendar;)Lw4/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->A0(Ljava/util/Calendar;)V

    .line 6
    return-object p0
.end method

.method public S(I)Lw4/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->B0(I)V

    .line 6
    return-object p0
.end method

.method public T(I)Lw4/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->C0(I)V

    .line 6
    return-object p0
.end method

.method public U(I)Lw4/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->D0(I)V

    .line 6
    return-object p0
.end method

.method public V(I)Lw4/a;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    iget-object v1, p0, Lw4/a;->a:Landroid/content/Context;

    .line 5
    invoke-static {v1, p1}, Landroidx/core/content/e;->getColor(Landroid/content/Context;I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lz4/f;->J0(I)V

    .line 12
    return-object p0
.end method

.method public W(I)Lw4/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->i0(I)V

    .line 6
    return-object p0
.end method

.method public X(I)Lw4/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->K0(I)V

    .line 6
    return-object p0
.end method

.method public Y(I)Lw4/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->L0(I)V

    .line 6
    return-object p0
.end method

.method public Z(I)Lw4/a;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/v;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    iget-object v1, p0, Lw4/a;->a:Landroid/content/Context;

    .line 5
    invoke-static {v1, p1}, Landroidx/core/content/e;->getDrawable(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p1}, Lz4/f;->M0(Landroid/graphics/drawable/Drawable;)V

    .line 12
    return-object p0
.end method

.method public a(I)Lw4/a;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->A(I)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public a0(Ly4/j;)Lw4/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->G0(Ly4/j;)V

    .line 6
    return-object p0
.end method

.method public b(I)Lw4/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->e0(I)V

    .line 6
    return-object p0
.end method

.method public b0(Z)Lw4/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->N0(Z)V

    .line 6
    return-object p0
.end method

.method public c(I)Lw4/a;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->B(I)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c0(I)Lw4/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->O0(I)V

    .line 6
    return-object p0
.end method

.method public d(I)Lw4/a;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->C(I)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public d0(Ljava/util/List;)Lw4/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/util/Calendar;",
            ">;)",
            "Lw4/a;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->R0(Ljava/util/List;)V

    .line 6
    return-object p0
.end method

.method public e()Lcom/applandeo/materialcalendarview/l;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/applandeo/materialcalendarview/l;

    .line 3
    iget-object v1, p0, Lw4/a;->a:Landroid/content/Context;

    .line 5
    iget-object v2, p0, Lw4/a;->b:Lz4/f;

    .line 7
    invoke-direct {v0, v1, v2}, Lcom/applandeo/materialcalendarview/l;-><init>(Landroid/content/Context;Lz4/f;)V

    .line 10
    return-object v0
.end method

.method public e0(I)Lw4/a;
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/v;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->S0(I)V

    .line 6
    return-object p0
.end method

.method public f(Ljava/util/Calendar;)Lw4/a;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->E(Ljava/util/Calendar;)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public f0(I)Lw4/a;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    iget-object v1, p0, Lw4/a;->a:Landroid/content/Context;

    .line 5
    invoke-static {v1, p1}, Landroidx/core/content/e;->getColor(Landroid/content/Context;I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lz4/f;->T0(I)V

    .line 12
    return-object p0
.end method

.method public g(I)Lw4/a;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->F(I)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public g0(I)Lw4/a;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    iget-object v1, p0, Lw4/a;->a:Landroid/content/Context;

    .line 5
    invoke-static {v1, p1}, Landroidx/core/content/e;->getColor(Landroid/content/Context;I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lz4/f;->U0(I)V

    .line 12
    return-object p0
.end method

.method public h(I)Lw4/a;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->G(I)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public h0(I)Lw4/a;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    iget-object v1, p0, Lw4/a;->a:Landroid/content/Context;

    .line 5
    invoke-static {v1, p1}, Landroidx/core/content/e;->getColor(Landroid/content/Context;I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lz4/f;->V0(I)V

    .line 12
    return-object p0
.end method

.method public i(Ljava/util/List;)Lw4/a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/util/Calendar;",
            ">;)",
            "Lw4/a;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->H(Ljava/util/List;)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public i0(I)Lw4/a;
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/v;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->X0(I)V

    .line 6
    return-object p0
.end method

.method public j(I)Lw4/a;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->I(I)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public j0(I)Lw4/a;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    iget-object v1, p0, Lw4/a;->a:Landroid/content/Context;

    .line 5
    invoke-static {v1, p1}, Landroidx/core/content/e;->getColor(Landroid/content/Context;I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lz4/f;->Y0(I)V

    .line 12
    return-object p0
.end method

.method public k(I)Lw4/a;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/v;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->K(I)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public k0(I)Lw4/a;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    iget-object v1, p0, Lw4/a;->a:Landroid/content/Context;

    .line 5
    invoke-static {v1, p1}, Landroidx/core/content/e;->getColor(Landroid/content/Context;I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lz4/f;->Z0(I)V

    .line 12
    return-object p0
.end method

.method public l(Ly4/j;)Lw4/a;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->L(Ly4/j;)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public l0(I)Lw4/a;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->k0(I)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public m(I)Lw4/a;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->M(I)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public n(I)Lw4/a;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->N(I)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o(I)Lw4/a;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->O(I)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public p(Ljava/util/List;)Lw4/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/util/Calendar;",
            ">;)",
            "Lw4/a;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    invoke-virtual {v0, p1}, Lz4/f;->v0(Ljava/util/List;)V

    .line 6
    return-object p0
.end method

.method public q(I)Lw4/a;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lw4/a;->b:Lz4/f;

    .line 3
    iget-object v1, p0, Lw4/a;->a:Landroid/content/Context;

    .line 5
    invoke-static {v1, p1}, Landroidx/core/content/e;->getColor(Landroid/content/Context;I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Lz4/f;->w0(I)V

    .line 12
    return-object p0
.end method

.method public r(Ljava/util/Calendar;)Lw4/a;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->P(Ljava/util/Calendar;)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public s(Ljava/util/Calendar;)Lw4/a;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->R(Ljava/util/Calendar;)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public t(I)Lw4/a;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->V(I)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public u(I)Lw4/a;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->W(I)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public v(I)Lw4/a;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/v;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->Z(I)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public w(Ly4/j;)Lw4/a;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->a0(Ly4/j;)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public x(Ljava/util/List;)Lw4/a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/util/Calendar;",
            ">;)",
            "Lw4/a;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->d0(Ljava/util/List;)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public y(I)Lw4/a;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->f0(I)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public z(I)Lw4/a;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/n;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lw4/a;->g0(I)Lw4/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
