.class public Landroidx/constraintlayout/core/dsl/o;
.super Landroidx/constraintlayout/core/dsl/q;
.source "KeyPositions.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/dsl/o$a;
    }
.end annotation


# instance fields
.field private a:[Ljava/lang/String;

.field private b:Ljava/lang/String;

.field private c:Landroidx/constraintlayout/core/dsl/o$a;

.field private d:[I

.field private e:[F

.field private f:[F

.field private g:[F

.field private h:[F


# direct methods
.method public varargs constructor <init>(I[Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/constraintlayout/core/dsl/q;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/o;->b:Ljava/lang/String;

    .line 7
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/o;->c:Landroidx/constraintlayout/core/dsl/o$a;

    .line 9
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/o;->d:[I

    .line 11
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/o;->e:[F

    .line 13
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/o;->f:[F

    .line 15
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/o;->g:[F

    .line 17
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/o;->h:[F

    .line 19
    iput-object p2, p0, Landroidx/constraintlayout/core/dsl/o;->a:[Ljava/lang/String;

    .line 21
    new-array p1, p1, [I

    .line 23
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/o;->d:[I

    .line 25
    array-length p1, p1

    .line 26
    add-int/lit8 p1, p1, 0x1

    .line 28
    int-to-float p1, p1

    .line 29
    const/high16 p2, 0x42c80000    # 100.0f

    .line 31
    div-float/2addr p2, p1

    .line 32
    const/4 p1, 0x0

    .line 33
    :goto_0
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/o;->d:[I

    .line 35
    array-length v1, v0

    .line 36
    if-ge p1, v1, :cond_0

    .line 38
    int-to-float v1, p1

    .line 39
    mul-float/2addr v1, p2

    .line 40
    add-float/2addr v1, p2

    .line 41
    float-to-int v1, v1

    .line 42
    aput v1, v0, p1

    .line 44
    add-int/lit8 p1, p1, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    return-void
.end method


# virtual methods
.method public g()[I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/o;->d:[I

    .line 3
    return-object v0
.end method

.method public h()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/o;->f:[F

    .line 3
    return-object v0
.end method

.method public i()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/o;->e:[F

    .line 3
    return-object v0
.end method

.method public j()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/o;->g:[F

    .line 3
    return-object v0
.end method

.method public k()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/o;->h:[F

    .line 3
    return-object v0
.end method

.method public l()Landroidx/constraintlayout/core/dsl/o$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/o;->c:Landroidx/constraintlayout/core/dsl/o$a;

    .line 3
    return-object v0
.end method

.method public m()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/o;->a:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public n()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/o;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public varargs o([I)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/o;->d:[I

    .line 3
    return-void
.end method

.method public varargs p([F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/o;->f:[F

    .line 3
    return-void
.end method

.method public varargs q([F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/o;->e:[F

    .line 3
    return-void
.end method

.method public varargs r([F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/o;->g:[F

    .line 3
    return-void
.end method

.method public varargs s([F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/o;->h:[F

    .line 3
    return-void
.end method

.method public t(Landroidx/constraintlayout/core/dsl/o$a;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/o;->c:Landroidx/constraintlayout/core/dsl/o$a;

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
    iget-object v2, p0, Landroidx/constraintlayout/core/dsl/o;->a:[Ljava/lang/String;

    .line 11
    invoke-virtual {p0, v0, v1, v2}, Landroidx/constraintlayout/core/dsl/q;->e(Ljava/lang/StringBuilder;Ljava/lang/String;[Ljava/lang/String;)V

    .line 14
    const-string v1, "frame:"

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/o;->d:[I

    .line 21
    invoke-static {v1}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    const-string v1, ",\n"

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/o;->c:Landroidx/constraintlayout/core/dsl/o$a;

    .line 35
    if-eqz v1, :cond_0

    .line 37
    const-string v1, "type:\'"

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/o;->c:Landroidx/constraintlayout/core/dsl/o$a;

    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    const-string v1, "\',\n"

    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    :cond_0
    const-string v1, "easing"

    .line 54
    iget-object v2, p0, Landroidx/constraintlayout/core/dsl/o;->b:Ljava/lang/String;

    .line 56
    invoke-virtual {p0, v0, v1, v2}, Landroidx/constraintlayout/core/dsl/q;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/o;->g:[F

    .line 61
    const-string v2, "percentX"

    .line 63
    invoke-virtual {p0, v0, v2, v1}, Landroidx/constraintlayout/core/dsl/q;->d(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 66
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/o;->h:[F

    .line 68
    invoke-virtual {p0, v0, v2, v1}, Landroidx/constraintlayout/core/dsl/q;->d(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 71
    const-string v1, "percentWidth"

    .line 73
    iget-object v2, p0, Landroidx/constraintlayout/core/dsl/o;->e:[F

    .line 75
    invoke-virtual {p0, v0, v1, v2}, Landroidx/constraintlayout/core/dsl/q;->d(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 78
    const-string v1, "percentHeight"

    .line 80
    iget-object v2, p0, Landroidx/constraintlayout/core/dsl/o;->f:[F

    .line 82
    invoke-virtual {p0, v0, v1, v2}, Landroidx/constraintlayout/core/dsl/q;->d(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 85
    const-string v1, "},\n"

    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    move-result-object v0

    .line 94
    return-object v0
.end method

.method public u(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/o;->b:Ljava/lang/String;

    .line 3
    return-void
.end method
