.class public Landroidx/constraintlayout/core/dsl/n;
.super Landroidx/constraintlayout/core/dsl/q;
.source "KeyPosition.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/dsl/n$a;
    }
.end annotation


# instance fields
.field private a:Ljava/lang/String;

.field private b:Ljava/lang/String;

.field private c:I

.field private d:F

.field private e:F

.field private f:F

.field private g:F

.field private h:Landroidx/constraintlayout/core/dsl/n$a;


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/constraintlayout/core/dsl/q;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/n;->a:Ljava/lang/String;

    .line 7
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/n;->b:Ljava/lang/String;

    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Landroidx/constraintlayout/core/dsl/n;->c:I

    .line 12
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 14
    iput v0, p0, Landroidx/constraintlayout/core/dsl/n;->d:F

    .line 16
    iput v0, p0, Landroidx/constraintlayout/core/dsl/n;->e:F

    .line 18
    iput v0, p0, Landroidx/constraintlayout/core/dsl/n;->f:F

    .line 20
    iput v0, p0, Landroidx/constraintlayout/core/dsl/n;->g:F

    .line 22
    sget-object v0, Landroidx/constraintlayout/core/dsl/n$a;->CARTESIAN:Landroidx/constraintlayout/core/dsl/n$a;

    .line 24
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/n;->h:Landroidx/constraintlayout/core/dsl/n$a;

    .line 26
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/n;->a:Ljava/lang/String;

    .line 28
    iput p2, p0, Landroidx/constraintlayout/core/dsl/n;->c:I

    .line 30
    return-void
.end method


# virtual methods
.method public g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/n;->c:I

    .line 3
    return v0
.end method

.method public h()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/n;->e:F

    .line 3
    return v0
.end method

.method public i()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/n;->d:F

    .line 3
    return v0
.end method

.method public j()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/n;->f:F

    .line 3
    return v0
.end method

.method public k()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/n;->g:F

    .line 3
    return v0
.end method

.method public l()Landroidx/constraintlayout/core/dsl/n$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/n;->h:Landroidx/constraintlayout/core/dsl/n$a;

    .line 3
    return-object v0
.end method

.method public m()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/n;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public n()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/n;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public o(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/n;->c:I

    .line 3
    return-void
.end method

.method public p(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/n;->e:F

    .line 3
    return-void
.end method

.method public q(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/n;->d:F

    .line 3
    return-void
.end method

.method public r(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/n;->f:F

    .line 3
    return-void
.end method

.method public s(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/n;->g:F

    .line 3
    return-void
.end method

.method public t(Landroidx/constraintlayout/core/dsl/n$a;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/n;->h:Landroidx/constraintlayout/core/dsl/n$a;

    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    const-string v0, "KeyPositions:{\n"

    .line 3
    invoke-static {v0}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "target"

    .line 9
    iget-object v2, p0, Landroidx/constraintlayout/core/dsl/n;->a:Ljava/lang/String;

    .line 11
    invoke-virtual {p0, v0, v1, v2}, Landroidx/constraintlayout/core/dsl/q;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    const-string v1, "frame:"

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    iget v1, p0, Landroidx/constraintlayout/core/dsl/n;->c:I

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    const-string v1, ",\n"

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/n;->h:Landroidx/constraintlayout/core/dsl/n$a;

    .line 31
    if-eqz v1, :cond_0

    .line 33
    const-string v1, "type:\'"

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/n;->h:Landroidx/constraintlayout/core/dsl/n$a;

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    const-string v1, "\',\n"

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    :cond_0
    const-string v1, "easing"

    .line 50
    iget-object v2, p0, Landroidx/constraintlayout/core/dsl/n;->b:Ljava/lang/String;

    .line 52
    invoke-virtual {p0, v0, v1, v2}, Landroidx/constraintlayout/core/dsl/q;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    const-string v1, "percentX"

    .line 57
    iget v2, p0, Landroidx/constraintlayout/core/dsl/n;->f:F

    .line 59
    invoke-virtual {p0, v0, v1, v2}, Landroidx/constraintlayout/core/dsl/q;->a(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 62
    const-string v1, "percentY"

    .line 64
    iget v2, p0, Landroidx/constraintlayout/core/dsl/n;->g:F

    .line 66
    invoke-virtual {p0, v0, v1, v2}, Landroidx/constraintlayout/core/dsl/q;->a(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 69
    const-string v1, "percentWidth"

    .line 71
    iget v2, p0, Landroidx/constraintlayout/core/dsl/n;->d:F

    .line 73
    invoke-virtual {p0, v0, v1, v2}, Landroidx/constraintlayout/core/dsl/q;->a(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 76
    const-string v1, "percentHeight"

    .line 78
    iget v2, p0, Landroidx/constraintlayout/core/dsl/n;->e:F

    .line 80
    invoke-virtual {p0, v0, v1, v2}, Landroidx/constraintlayout/core/dsl/q;->a(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 83
    const-string v1, "},\n"

    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    move-result-object v0

    .line 92
    return-object v0
.end method

.method public u(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/n;->a:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public v(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/n;->b:Ljava/lang/String;

    .line 3
    return-void
.end method
