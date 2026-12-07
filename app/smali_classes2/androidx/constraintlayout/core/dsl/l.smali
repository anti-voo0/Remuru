.class public Landroidx/constraintlayout/core/dsl/l;
.super Landroidx/constraintlayout/core/dsl/j;
.source "KeyCycles.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/dsl/l$a;
    }
.end annotation


# instance fields
.field private s:Landroidx/constraintlayout/core/dsl/l$a;

.field private t:[F

.field private u:[F

.field private v:[F


# direct methods
.method varargs constructor <init>(I[Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/core/dsl/j;-><init>(I[Ljava/lang/String;)V

    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/l;->s:Landroidx/constraintlayout/core/dsl/l$a;

    .line 7
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/l;->t:[F

    .line 9
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/l;->u:[F

    .line 11
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/l;->v:[F

    .line 13
    const-string p1, "KeyCycle"

    .line 15
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/j;->a:Ljava/lang/String;

    .line 17
    return-void
.end method


# virtual methods
.method public N()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/l;->u:[F

    .line 3
    return-object v0
.end method

.method public O()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/l;->t:[F

    .line 3
    return-object v0
.end method

.method public P()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/l;->v:[F

    .line 3
    return-object v0
.end method

.method public Q()Landroidx/constraintlayout/core/dsl/l$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/l;->s:Landroidx/constraintlayout/core/dsl/l$a;

    .line 3
    return-object v0
.end method

.method public varargs R([F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/l;->u:[F

    .line 3
    return-void
.end method

.method public varargs S([F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/l;->t:[F

    .line 3
    return-void
.end method

.method public varargs T([F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/l;->v:[F

    .line 3
    return-void
.end method

.method public U(Landroidx/constraintlayout/core/dsl/l$a;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/l;->s:Landroidx/constraintlayout/core/dsl/l$a;

    .line 3
    return-void
.end method

.method protected g(Ljava/lang/StringBuilder;)V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/constraintlayout/core/dsl/j;->g(Ljava/lang/StringBuilder;)V

    .line 4
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/l;->s:Landroidx/constraintlayout/core/dsl/l$a;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    const-string v0, "shape:\'"

    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/l;->s:Landroidx/constraintlayout/core/dsl/l$a;

    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    const-string v0, "\',\n"

    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    :cond_0
    const-string v0, "period"

    .line 25
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/l;->t:[F

    .line 27
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/dsl/q;->d(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 30
    const-string v0, "offset"

    .line 32
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/l;->u:[F

    .line 34
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/dsl/q;->d(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 37
    const-string v0, "phase"

    .line 39
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/l;->v:[F

    .line 41
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/dsl/q;->d(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 44
    return-void
.end method
