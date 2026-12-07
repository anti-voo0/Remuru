.class public abstract Landroidx/constraintlayout/core/dsl/e;
.super Landroidx/constraintlayout/core/dsl/h;
.source "Guideline.java"


# instance fields
.field private g:I

.field private h:I

.field private i:F


# direct methods
.method constructor <init>(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/dsl/h$a;

    .line 3
    const-string v1, ""

    .line 5
    invoke-direct {v0, v1}, Landroidx/constraintlayout/core/dsl/h$a;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/core/dsl/h;-><init>(Ljava/lang/String;Landroidx/constraintlayout/core/dsl/h$a;)V

    .line 11
    const/high16 p1, -0x80000000

    .line 13
    iput p1, p0, Landroidx/constraintlayout/core/dsl/e;->g:I

    .line 15
    iput p1, p0, Landroidx/constraintlayout/core/dsl/e;->h:I

    .line 17
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 19
    iput p1, p0, Landroidx/constraintlayout/core/dsl/e;->i:F

    .line 21
    return-void
.end method


# virtual methods
.method public g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/e;->h:I

    .line 3
    return v0
.end method

.method public h()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/e;->i:F

    .line 3
    return v0
.end method

.method public i()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/e;->g:I

    .line 3
    return v0
.end method

.method public j(I)V
    .locals 2

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/e;->h:I

    .line 3
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/h;->d:Ljava/util/Map;

    .line 5
    const-string v1, "end"

    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 10
    move-result-object p1

    .line 11
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    return-void
.end method

.method public k(F)V
    .locals 2

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/e;->i:F

    .line 3
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/h;->d:Ljava/util/Map;

    .line 5
    const-string v1, "percent"

    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 10
    move-result-object p1

    .line 11
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    return-void
.end method

.method public l(I)V
    .locals 2

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/e;->g:I

    .line 3
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/h;->d:Ljava/util/Map;

    .line 5
    const-string v1, "start"

    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 10
    move-result-object p1

    .line 11
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    return-void
.end method
