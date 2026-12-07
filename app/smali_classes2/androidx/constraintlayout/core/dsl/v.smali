.class public Landroidx/constraintlayout/core/dsl/v;
.super Landroidx/constraintlayout/core/dsl/b;
.source "VChain.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/dsl/v$a;
    }
.end annotation


# instance fields
.field private j:Landroidx/constraintlayout/core/dsl/v$a;

.field private k:Landroidx/constraintlayout/core/dsl/v$a;

.field private l:Landroidx/constraintlayout/core/dsl/v$a;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/core/dsl/b;-><init>(Ljava/lang/String;)V

    .line 2
    new-instance p1, Landroidx/constraintlayout/core/dsl/v$a;

    sget-object v0, Landroidx/constraintlayout/core/dsl/c$h;->TOP:Landroidx/constraintlayout/core/dsl/c$h;

    invoke-direct {p1, p0, v0}, Landroidx/constraintlayout/core/dsl/v$a;-><init>(Landroidx/constraintlayout/core/dsl/v;Landroidx/constraintlayout/core/dsl/c$h;)V

    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/v;->j:Landroidx/constraintlayout/core/dsl/v$a;

    .line 3
    new-instance p1, Landroidx/constraintlayout/core/dsl/v$a;

    sget-object v0, Landroidx/constraintlayout/core/dsl/c$h;->BOTTOM:Landroidx/constraintlayout/core/dsl/c$h;

    invoke-direct {p1, p0, v0}, Landroidx/constraintlayout/core/dsl/v$a;-><init>(Landroidx/constraintlayout/core/dsl/v;Landroidx/constraintlayout/core/dsl/c$h;)V

    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/v;->k:Landroidx/constraintlayout/core/dsl/v$a;

    .line 4
    new-instance p1, Landroidx/constraintlayout/core/dsl/v$a;

    sget-object v0, Landroidx/constraintlayout/core/dsl/c$h;->BASELINE:Landroidx/constraintlayout/core/dsl/c$h;

    invoke-direct {p1, p0, v0}, Landroidx/constraintlayout/core/dsl/v$a;-><init>(Landroidx/constraintlayout/core/dsl/v;Landroidx/constraintlayout/core/dsl/c$h;)V

    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/v;->l:Landroidx/constraintlayout/core/dsl/v$a;

    .line 5
    new-instance p1, Landroidx/constraintlayout/core/dsl/h$a;

    sget-object v0, Landroidx/constraintlayout/core/dsl/h;->f:Ljava/util/Map;

    sget-object v1, Landroidx/constraintlayout/core/dsl/h$b;->VERTICAL_CHAIN:Landroidx/constraintlayout/core/dsl/h$b;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-direct {p1, v0}, Landroidx/constraintlayout/core/dsl/h$a;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/h;->b:Landroidx/constraintlayout/core/dsl/h$a;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 6
    invoke-direct {p0, p1}, Landroidx/constraintlayout/core/dsl/b;-><init>(Ljava/lang/String;)V

    .line 7
    new-instance p1, Landroidx/constraintlayout/core/dsl/v$a;

    sget-object v0, Landroidx/constraintlayout/core/dsl/c$h;->TOP:Landroidx/constraintlayout/core/dsl/c$h;

    invoke-direct {p1, p0, v0}, Landroidx/constraintlayout/core/dsl/v$a;-><init>(Landroidx/constraintlayout/core/dsl/v;Landroidx/constraintlayout/core/dsl/c$h;)V

    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/v;->j:Landroidx/constraintlayout/core/dsl/v$a;

    .line 8
    new-instance p1, Landroidx/constraintlayout/core/dsl/v$a;

    sget-object v0, Landroidx/constraintlayout/core/dsl/c$h;->BOTTOM:Landroidx/constraintlayout/core/dsl/c$h;

    invoke-direct {p1, p0, v0}, Landroidx/constraintlayout/core/dsl/v$a;-><init>(Landroidx/constraintlayout/core/dsl/v;Landroidx/constraintlayout/core/dsl/c$h;)V

    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/v;->k:Landroidx/constraintlayout/core/dsl/v$a;

    .line 9
    new-instance p1, Landroidx/constraintlayout/core/dsl/v$a;

    sget-object v0, Landroidx/constraintlayout/core/dsl/c$h;->BASELINE:Landroidx/constraintlayout/core/dsl/c$h;

    invoke-direct {p1, p0, v0}, Landroidx/constraintlayout/core/dsl/v$a;-><init>(Landroidx/constraintlayout/core/dsl/v;Landroidx/constraintlayout/core/dsl/c$h;)V

    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/v;->l:Landroidx/constraintlayout/core/dsl/v$a;

    .line 10
    iput-object p2, p0, Landroidx/constraintlayout/core/dsl/h;->c:Ljava/lang/String;

    .line 11
    new-instance p1, Landroidx/constraintlayout/core/dsl/h$a;

    sget-object p2, Landroidx/constraintlayout/core/dsl/h;->f:Ljava/util/Map;

    sget-object v0, Landroidx/constraintlayout/core/dsl/h$b;->VERTICAL_CHAIN:Landroidx/constraintlayout/core/dsl/h$b;

    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-direct {p1, p2}, Landroidx/constraintlayout/core/dsl/h$a;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/h;->b:Landroidx/constraintlayout/core/dsl/h$a;

    .line 12
    invoke-virtual {p0}, Landroidx/constraintlayout/core/dsl/h;->b()Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/h;->d:Ljava/util/Map;

    .line 13
    check-cast p1, Ljava/util/HashMap;

    const-string p2, "contains"

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 14
    iget-object p1, p0, Landroidx/constraintlayout/core/dsl/h;->d:Ljava/util/Map;

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iget-object p2, p0, Landroidx/constraintlayout/core/dsl/b;->h:Ljava/util/ArrayList;

    invoke-static {p1, p2}, Landroidx/constraintlayout/core/dsl/t;->a(Ljava/lang/String;Ljava/util/ArrayList;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public l()Landroidx/constraintlayout/core/dsl/v$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/v;->l:Landroidx/constraintlayout/core/dsl/v$a;

    .line 3
    return-object v0
.end method

.method public m()Landroidx/constraintlayout/core/dsl/v$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/v;->k:Landroidx/constraintlayout/core/dsl/v$a;

    .line 3
    return-object v0
.end method

.method public n()Landroidx/constraintlayout/core/dsl/v$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/v;->j:Landroidx/constraintlayout/core/dsl/v$a;

    .line 3
    return-object v0
.end method

.method public o(Landroidx/constraintlayout/core/dsl/c$g;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/constraintlayout/core/dsl/v;->p(Landroidx/constraintlayout/core/dsl/c$g;I)V

    .line 5
    return-void
.end method

.method public p(Landroidx/constraintlayout/core/dsl/c$g;I)V
    .locals 1

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    invoke-virtual {p0, p1, p2, v0}, Landroidx/constraintlayout/core/dsl/v;->q(Landroidx/constraintlayout/core/dsl/c$g;II)V

    .line 6
    return-void
.end method

.method public q(Landroidx/constraintlayout/core/dsl/c$g;II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/v;->l:Landroidx/constraintlayout/core/dsl/v$a;

    .line 3
    iput-object p1, v0, Landroidx/constraintlayout/core/dsl/b$a;->b:Landroidx/constraintlayout/core/dsl/c$a;

    .line 5
    iput p2, v0, Landroidx/constraintlayout/core/dsl/b$a;->c:I

    .line 7
    iput p3, v0, Landroidx/constraintlayout/core/dsl/b$a;->d:I

    .line 9
    iget-object p1, p0, Landroidx/constraintlayout/core/dsl/h;->d:Ljava/util/Map;

    .line 11
    const-string p2, "baseline"

    .line 13
    invoke-virtual {v0}, Landroidx/constraintlayout/core/dsl/b$a;->toString()Ljava/lang/String;

    .line 16
    move-result-object p3

    .line 17
    invoke-interface {p1, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    return-void
.end method

.method public r(Landroidx/constraintlayout/core/dsl/c$g;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/constraintlayout/core/dsl/v;->s(Landroidx/constraintlayout/core/dsl/c$g;I)V

    .line 5
    return-void
.end method

.method public s(Landroidx/constraintlayout/core/dsl/c$g;I)V
    .locals 1

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    invoke-virtual {p0, p1, p2, v0}, Landroidx/constraintlayout/core/dsl/v;->t(Landroidx/constraintlayout/core/dsl/c$g;II)V

    .line 6
    return-void
.end method

.method public t(Landroidx/constraintlayout/core/dsl/c$g;II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/v;->k:Landroidx/constraintlayout/core/dsl/v$a;

    .line 3
    iput-object p1, v0, Landroidx/constraintlayout/core/dsl/b$a;->b:Landroidx/constraintlayout/core/dsl/c$a;

    .line 5
    iput p2, v0, Landroidx/constraintlayout/core/dsl/b$a;->c:I

    .line 7
    iput p3, v0, Landroidx/constraintlayout/core/dsl/b$a;->d:I

    .line 9
    iget-object p1, p0, Landroidx/constraintlayout/core/dsl/h;->d:Ljava/util/Map;

    .line 11
    const-string p2, "bottom"

    .line 13
    invoke-virtual {v0}, Landroidx/constraintlayout/core/dsl/b$a;->toString()Ljava/lang/String;

    .line 16
    move-result-object p3

    .line 17
    invoke-interface {p1, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    return-void
.end method

.method public u(Landroidx/constraintlayout/core/dsl/c$g;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/constraintlayout/core/dsl/v;->v(Landroidx/constraintlayout/core/dsl/c$g;I)V

    .line 5
    return-void
.end method

.method public v(Landroidx/constraintlayout/core/dsl/c$g;I)V
    .locals 1

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    invoke-virtual {p0, p1, p2, v0}, Landroidx/constraintlayout/core/dsl/v;->w(Landroidx/constraintlayout/core/dsl/c$g;II)V

    .line 6
    return-void
.end method

.method public w(Landroidx/constraintlayout/core/dsl/c$g;II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/v;->j:Landroidx/constraintlayout/core/dsl/v$a;

    .line 3
    iput-object p1, v0, Landroidx/constraintlayout/core/dsl/b$a;->b:Landroidx/constraintlayout/core/dsl/c$a;

    .line 5
    iput p2, v0, Landroidx/constraintlayout/core/dsl/b$a;->c:I

    .line 7
    iput p3, v0, Landroidx/constraintlayout/core/dsl/b$a;->d:I

    .line 9
    iget-object p1, p0, Landroidx/constraintlayout/core/dsl/h;->d:Ljava/util/Map;

    .line 11
    const-string p2, "top"

    .line 13
    invoke-virtual {v0}, Landroidx/constraintlayout/core/dsl/b$a;->toString()Ljava/lang/String;

    .line 16
    move-result-object p3

    .line 17
    invoke-interface {p1, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    return-void
.end method
