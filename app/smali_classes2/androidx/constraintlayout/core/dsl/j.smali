.class public Landroidx/constraintlayout/core/dsl/j;
.super Landroidx/constraintlayout/core/dsl/q;
.source "KeyAttributes.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/dsl/j$a;,
        Landroidx/constraintlayout/core/dsl/j$b;
    }
.end annotation


# instance fields
.field protected a:Ljava/lang/String;

.field private b:[Ljava/lang/String;

.field private c:Ljava/lang/String;

.field private d:Landroidx/constraintlayout/core/dsl/j$a;

.field private e:[I

.field private f:[Landroidx/constraintlayout/core/dsl/j$b;

.field private g:[F

.field private h:[F

.field private i:[F

.field private j:[F

.field private k:[F

.field private l:[F

.field private m:[F

.field private n:[F

.field private o:[F

.field private p:[F

.field private q:[F

.field private r:[F


# direct methods
.method varargs constructor <init>(I[Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/constraintlayout/core/dsl/q;-><init>()V

    .line 4
    const-string v0, "KeyAttributes"

    .line 6
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->a:Ljava/lang/String;

    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->d:Landroidx/constraintlayout/core/dsl/j$a;

    .line 11
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->e:[I

    .line 13
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->f:[Landroidx/constraintlayout/core/dsl/j$b;

    .line 15
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->g:[F

    .line 17
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->h:[F

    .line 19
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->i:[F

    .line 21
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->j:[F

    .line 23
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->k:[F

    .line 25
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->l:[F

    .line 27
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->m:[F

    .line 29
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->n:[F

    .line 31
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->o:[F

    .line 33
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->p:[F

    .line 35
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->q:[F

    .line 37
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->r:[F

    .line 39
    iput-object p2, p0, Landroidx/constraintlayout/core/dsl/j;->b:[Ljava/lang/String;

    .line 41
    new-array p1, p1, [I

    .line 43
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/j;->e:[I

    .line 45
    array-length p1, p1

    .line 46
    add-int/lit8 p1, p1, 0x1

    .line 48
    int-to-float p1, p1

    .line 49
    const/high16 p2, 0x42c80000    # 100.0f

    .line 51
    div-float/2addr p2, p1

    .line 52
    const/4 p1, 0x0

    .line 53
    :goto_0
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->e:[I

    .line 55
    array-length v1, v0

    .line 56
    if-ge p1, v1, :cond_0

    .line 58
    int-to-float v1, p1

    .line 59
    mul-float/2addr v1, p2

    .line 60
    add-float/2addr v1, p2

    .line 61
    float-to-int v1, v1

    .line 62
    aput v1, v0, p1

    .line 64
    add-int/lit8 p1, p1, 0x1

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    return-void
.end method


# virtual methods
.method public varargs A([F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/j;->l:[F

    .line 3
    return-void
.end method

.method public varargs B([F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/j;->h:[F

    .line 3
    return-void
.end method

.method public varargs C([F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/j;->i:[F

    .line 3
    return-void
.end method

.method public varargs D([F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/j;->j:[F

    .line 3
    return-void
.end method

.method public E([F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/j;->n:[F

    .line 3
    return-void
.end method

.method public F([F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/j;->o:[F

    .line 3
    return-void
.end method

.method public G([Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/j;->b:[Ljava/lang/String;

    .line 3
    return-void
.end method

.method public H(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/j;->c:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public varargs I([F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/j;->m:[F

    .line 3
    return-void
.end method

.method public J([F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/j;->p:[F

    .line 3
    return-void
.end method

.method public K([F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/j;->q:[F

    .line 3
    return-void
.end method

.method public L([F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/j;->r:[F

    .line 3
    return-void
.end method

.method public varargs M([Landroidx/constraintlayout/core/dsl/j$b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/j;->f:[Landroidx/constraintlayout/core/dsl/j$b;

    .line 3
    return-void
.end method

.method protected g(Ljava/lang/StringBuilder;)V
    .locals 2

    .prologue
    .line 1
    const-string v0, "target"

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/j;->b:[Ljava/lang/String;

    .line 5
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/dsl/q;->e(Ljava/lang/StringBuilder;Ljava/lang/String;[Ljava/lang/String;)V

    .line 8
    const-string v0, "frame:"

    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->e:[I

    .line 15
    invoke-static {v0}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    const-string v0, ",\n"

    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    const-string v0, "easing"

    .line 29
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/j;->c:Ljava/lang/String;

    .line 31
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/dsl/q;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->d:Landroidx/constraintlayout/core/dsl/j$a;

    .line 36
    const-string v1, "\',\n"

    .line 38
    if-eqz v0, :cond_0

    .line 40
    const-string v0, "fit:\'"

    .line 42
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->d:Landroidx/constraintlayout/core/dsl/j$a;

    .line 47
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 50
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->f:[Landroidx/constraintlayout/core/dsl/j$b;

    .line 55
    if-eqz v0, :cond_1

    .line 57
    const-string v0, "visibility:\'"

    .line 59
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->f:[Landroidx/constraintlayout/core/dsl/j$b;

    .line 64
    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    :cond_1
    const-string v0, "alpha"

    .line 76
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/j;->g:[F

    .line 78
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/dsl/q;->d(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 81
    const-string v0, "rotationX"

    .line 83
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/j;->i:[F

    .line 85
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/dsl/q;->d(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 88
    const-string v0, "rotationY"

    .line 90
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/j;->j:[F

    .line 92
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/dsl/q;->d(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 95
    const-string v0, "rotationZ"

    .line 97
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/j;->h:[F

    .line 99
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/dsl/q;->d(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 102
    const-string v0, "pivotX"

    .line 104
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/j;->k:[F

    .line 106
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/dsl/q;->d(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 109
    const-string v0, "pivotY"

    .line 111
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/j;->l:[F

    .line 113
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/dsl/q;->d(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 116
    const-string v0, "pathRotate"

    .line 118
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/j;->m:[F

    .line 120
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/dsl/q;->d(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 123
    const-string v0, "scaleX"

    .line 125
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/j;->n:[F

    .line 127
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/dsl/q;->d(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 130
    const-string v0, "scaleY"

    .line 132
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/j;->o:[F

    .line 134
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/dsl/q;->d(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 137
    const-string v0, "translationX"

    .line 139
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/j;->p:[F

    .line 141
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/dsl/q;->d(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 144
    const-string v0, "translationY"

    .line 146
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/j;->q:[F

    .line 148
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/dsl/q;->d(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 151
    const-string v0, "translationZ"

    .line 153
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/j;->r:[F

    .line 155
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/dsl/q;->d(Ljava/lang/StringBuilder;Ljava/lang/String;[F)V

    .line 158
    return-void
.end method

.method public h()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->g:[F

    .line 3
    return-object v0
.end method

.method public i()Landroidx/constraintlayout/core/dsl/j$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->d:Landroidx/constraintlayout/core/dsl/j$a;

    .line 3
    return-object v0
.end method

.method public j()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->k:[F

    .line 3
    return-object v0
.end method

.method public k()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->l:[F

    .line 3
    return-object v0
.end method

.method public l()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->h:[F

    .line 3
    return-object v0
.end method

.method public m()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->i:[F

    .line 3
    return-object v0
.end method

.method public n()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->j:[F

    .line 3
    return-object v0
.end method

.method public o()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->n:[F

    .line 3
    return-object v0
.end method

.method public p()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->o:[F

    .line 3
    return-object v0
.end method

.method public q()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->b:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public r()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->c:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public s()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->m:[F

    .line 3
    return-object v0
.end method

.method public t()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->p:[F

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/j;->a:Ljava/lang/String;

    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    const-string v1, ":{\n"

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/dsl/j;->g(Ljava/lang/StringBuilder;)V

    .line 19
    const-string v1, "},\n"

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    move-result-object v0

    .line 28
    return-object v0
.end method

.method public u()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->q:[F

    .line 3
    return-object v0
.end method

.method public v()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->r:[F

    .line 3
    return-object v0
.end method

.method public w()[Landroidx/constraintlayout/core/dsl/j$b;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/j;->f:[Landroidx/constraintlayout/core/dsl/j$b;

    .line 3
    return-object v0
.end method

.method public varargs x([F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/j;->g:[F

    .line 3
    return-void
.end method

.method public y(Landroidx/constraintlayout/core/dsl/j$a;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/j;->d:Landroidx/constraintlayout/core/dsl/j$a;

    .line 3
    return-void
.end method

.method public varargs z([F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/j;->k:[F

    .line 3
    return-void
.end method
