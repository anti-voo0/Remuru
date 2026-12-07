.class public final Landroidx/media3/exoplayer/trackselection/o$f;
.super Landroidx/media3/common/t4$c;
.source "DefaultTrackSelector.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/trackselection/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "f"
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field private final J:Landroidx/media3/exoplayer/trackselection/o$e$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/t4$c;-><init>()V

    .line 2
    new-instance v0, Landroidx/media3/exoplayer/trackselection/o$e$a;

    invoke-direct {v0}, Landroidx/media3/exoplayer/trackselection/o$e$a;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 3
    invoke-direct {p0}, Landroidx/media3/common/t4$c;-><init>()V

    .line 4
    new-instance p1, Landroidx/media3/exoplayer/trackselection/o$e$a;

    invoke-direct {p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    return-void
.end method


# virtual methods
.method public A0(I)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->i2(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public varargs A1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->X1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public B0(Z)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->j2(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public B1(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->Y1(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public C0(Z)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->l2(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public C1()Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->Z1()Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public D0(Z)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->m2(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public D1(Landroid/content/Context;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->r0()Landroidx/media3/common/t4$c;

    .line 6
    return-object p0
.end method

.method public E0(IZ)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/trackselection/o$e$a;->p2(IZ)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public varargs E1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->b2([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public F0(IIZ)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/exoplayer/trackselection/o$e$a;->r2(IIZ)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public F1(I)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->c2(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public G0(Landroid/content/Context;Z)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/trackselection/o$e$a;->H0(Z)Landroidx/media3/common/t4$c;

    .line 6
    return-object p0
.end method

.method public varargs G1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->d2([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public H0(Z)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->t2(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public H1(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->e2(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public I0(Landroidx/media3/common/r4;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->Z0(Landroidx/media3/common/r4;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public varargs I1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->f2([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public J(Landroidx/media3/common/r4;)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->Z0(Landroidx/media3/common/r4;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public J0()Landroidx/media3/exoplayer/trackselection/o$e;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->a1()Landroidx/media3/exoplayer/trackselection/o$e;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public J1(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->g2(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public K()Landroidx/media3/common/t4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->a1()Landroidx/media3/exoplayer/trackselection/o$e;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public K0(Landroidx/media3/common/q4;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->b1(Landroidx/media3/common/q4;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public varargs K1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->h2([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public L(Landroidx/media3/common/q4;)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->b1(Landroidx/media3/common/q4;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public L0()Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->c1()Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public L1(I)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->i2(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public M()Landroidx/media3/common/t4$c;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->c1()Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public M0(I)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->d1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public M1(Z)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->j2(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public N(I)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->d1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public N0(ILandroidx/media3/exoplayer/source/f2;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/trackselection/o$e$a;->e1(ILandroidx/media3/exoplayer/source/f2;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public N1(IZ)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/trackselection/o$e$a;->k2(IZ)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public O()Landroidx/media3/common/t4$c;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->h1()Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public O0()Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->f1()Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public O1(Z)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->l2(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public P()Landroidx/media3/common/t4$c;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->i1()Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public P0(I)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->g1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public P1(Z)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->m2(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public Q0()Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->h1()Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public Q1(ILandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/o$g;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .param p3    # Landroidx/media3/exoplayer/trackselection/o$g;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/exoplayer/trackselection/o$e$a;->n2(ILandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/o$g;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public R0()Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->i1()Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public R1(IZ)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/trackselection/o$e$a;->p2(IZ)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method protected S0(Landroidx/media3/common/t4;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->m1(Landroidx/media3/common/t4;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public S1(Z)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->q2(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method protected T(Landroidx/media3/common/t4;)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->m1(Landroidx/media3/common/t4;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public T0(Z)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->n1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public T1(IIZ)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/exoplayer/trackselection/o$e$a;->r2(IIZ)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public U(Landroidx/media3/common/t4$b;)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->x1(Landroidx/media3/common/t4$b;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public U0(Z)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->o1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public U1(Landroid/content/Context;Z)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/trackselection/o$e$a;->H0(Z)Landroidx/media3/common/t4$c;

    .line 6
    return-object p0
.end method

.method public V(Ljava/util/Set;)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->A1(Ljava/util/Set;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public V0(Z)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->p1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public V1(Z)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->t2(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public W(Z)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->E1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public W0(Z)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->q1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public X(Z)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->F1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public X0(Z)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->t1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public Y(I)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->G1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public Y0(Z)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->u1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public Z(I)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->H1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public Z0(Z)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->v1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public a0(I)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->I1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public a1(Z)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->w1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public b0(I)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->J1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public b1(Landroidx/media3/common/t4$b;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->x1(Landroidx/media3/common/t4$b;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public c0(I)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->K1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public c1(I)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->z1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public d0(II)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/trackselection/o$e$a;->L1(II)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public d1(Ljava/util/Set;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/media3/exoplayer/trackselection/o$f;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->A1(Ljava/util/Set;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public e0()Landroidx/media3/common/t4$c;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->M1()Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public e1(Z)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->B1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public f0(I)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->N1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public f1(Z)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->C1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public g0(I)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->O1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public g1(Z)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->D1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public h0(II)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/trackselection/o$e$a;->P1(II)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public h1(Z)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->E1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public i0(Landroidx/media3/common/r4;)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->Q1(Landroidx/media3/common/r4;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public i1(Z)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->F1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public j0([Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->R1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public j1(I)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->G1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public k0(Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 1
    .param p1    # Ljava/lang/String;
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

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->S1(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public k1(I)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->H1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public l0([Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->T1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public l1(I)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->I1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public m0(Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 1
    .param p1    # Ljava/lang/String;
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

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->U1(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public m1(I)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->J1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public n0([Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->V1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public n1(I)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->K1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public o0(I)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->W1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public o1(II)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/trackselection/o$e$a;->L1(II)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public p0([Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->X1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public p1()Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->M1()Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public q0(Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 1
    .param p1    # Ljava/lang/String;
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

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->Y1(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public q1(I)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->N1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public r0()Landroidx/media3/common/t4$c;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->Z1()Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public r1(I)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->O1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public s0(Landroid/content/Context;)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->r0()Landroidx/media3/common/t4$c;

    .line 6
    return-object p0
.end method

.method public s1(II)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/trackselection/o$e$a;->P1(II)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public t0([Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->b2([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public t1(Landroidx/media3/common/r4;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->Q1(Landroidx/media3/common/r4;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public u0(I)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->c2(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public varargs u1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->R1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public v0([Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->d2([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public v1(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->S1(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public w0(Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 1
    .param p1    # Ljava/lang/String;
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

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->e2(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public varargs w1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->T1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public x0([Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->f2([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public x1(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->U1(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public y0(Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 1
    .param p1    # Ljava/lang/String;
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

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->g2(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public varargs y1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->V1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public z0([Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->h2([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method

.method public z1(I)Landroidx/media3/exoplayer/trackselection/o$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$f;->J:Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->W1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 6
    return-object p0
.end method
