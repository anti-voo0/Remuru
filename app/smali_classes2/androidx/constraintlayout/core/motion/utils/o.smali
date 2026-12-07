.class public abstract Landroidx/constraintlayout/core/motion/utils/o;
.super Ljava/lang/Object;
.source "SplineSet.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/motion/utils/o$d;,
        Landroidx/constraintlayout/core/motion/utils/o$b;,
        Landroidx/constraintlayout/core/motion/utils/o$c;,
        Landroidx/constraintlayout/core/motion/utils/o$a;
    }
.end annotation


# static fields
.field private static final f:Ljava/lang/String;


# instance fields
.field protected a:Landroidx/constraintlayout/core/motion/utils/b;

.field protected b:[I

.field protected c:[F

.field private d:I

.field private e:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "SplineSet"

    sput-object v0, Landroidx/constraintlayout/core/motion/utils/o;->f:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/16 v0, 0xa

    .line 6
    new-array v1, v0, [I

    .line 8
    iput-object v1, p0, Landroidx/constraintlayout/core/motion/utils/o;->b:[I

    .line 10
    new-array v0, v0, [F

    .line 12
    iput-object v0, p0, Landroidx/constraintlayout/core/motion/utils/o;->c:[F

    .line 14
    return-void
.end method

.method public static d(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/i$a;)Landroidx/constraintlayout/core/motion/utils/o;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/motion/utils/o$b;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/constraintlayout/core/motion/utils/o$b;-><init>(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/i$a;)V

    .line 6
    return-object v0
.end method

.method public static e(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/i$b;)Landroidx/constraintlayout/core/motion/utils/o;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/motion/utils/o$c;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/constraintlayout/core/motion/utils/o$c;-><init>(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/i$b;)V

    .line 6
    return-object v0
.end method

.method public static f(Ljava/lang/String;J)Landroidx/constraintlayout/core/motion/utils/o;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/motion/utils/o$a;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/constraintlayout/core/motion/utils/o$a;-><init>(Ljava/lang/String;J)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public a(F)F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/utils/o;->a:Landroidx/constraintlayout/core/motion/utils/b;

    .line 3
    float-to-double v1, p1

    .line 4
    const/4 p1, 0x0

    .line 5
    invoke-virtual {v0, v1, v2, p1}, Landroidx/constraintlayout/core/motion/utils/b;->c(DI)D

    .line 8
    move-result-wide v0

    .line 9
    double-to-float p1, v0

    .line 10
    return p1
.end method

.method public b()Landroidx/constraintlayout/core/motion/utils/b;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/utils/o;->a:Landroidx/constraintlayout/core/motion/utils/b;

    .line 3
    return-object v0
.end method

.method public c(F)F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/utils/o;->a:Landroidx/constraintlayout/core/motion/utils/b;

    .line 3
    float-to-double v1, p1

    .line 4
    const/4 p1, 0x0

    .line 5
    invoke-virtual {v0, v1, v2, p1}, Landroidx/constraintlayout/core/motion/utils/b;->f(DI)D

    .line 8
    move-result-wide v0

    .line 9
    double-to-float p1, v0

    .line 10
    return p1
.end method

.method public g(IF)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/utils/o;->b:[I

    .line 3
    array-length v1, v0

    .line 4
    iget v2, p0, Landroidx/constraintlayout/core/motion/utils/o;->d:I

    .line 6
    add-int/lit8 v2, v2, 0x1

    .line 8
    if-ge v1, v2, :cond_0

    .line 10
    array-length v1, v0

    .line 11
    mul-int/lit8 v1, v1, 0x2

    .line 13
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([II)[I

    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Landroidx/constraintlayout/core/motion/utils/o;->b:[I

    .line 19
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/utils/o;->c:[F

    .line 21
    array-length v1, v0

    .line 22
    mul-int/lit8 v1, v1, 0x2

    .line 24
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([FI)[F

    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Landroidx/constraintlayout/core/motion/utils/o;->c:[F

    .line 30
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/utils/o;->b:[I

    .line 32
    iget v1, p0, Landroidx/constraintlayout/core/motion/utils/o;->d:I

    .line 34
    aput p1, v0, v1

    .line 36
    iget-object p1, p0, Landroidx/constraintlayout/core/motion/utils/o;->c:[F

    .line 38
    aput p2, p1, v1

    .line 40
    add-int/lit8 v1, v1, 0x1

    .line 42
    iput v1, p0, Landroidx/constraintlayout/core/motion/utils/o;->d:I

    .line 44
    return-void
.end method

.method public h(Landroidx/constraintlayout/core/motion/utils/v;F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/utils/o;->e:Ljava/lang/String;

    .line 3
    invoke-static {v0}, Landroidx/constraintlayout/core/motion/utils/v$a;->a(Ljava/lang/String;)I

    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, p2}, Landroidx/constraintlayout/core/motion/utils/o;->a(F)F

    .line 10
    move-result p2

    .line 11
    invoke-interface {p1, v0, p2}, Landroidx/constraintlayout/core/motion/utils/v;->c(IF)Z

    .line 14
    return-void
.end method

.method public i(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/motion/utils/o;->e:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public j(I)V
    .locals 9

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/motion/utils/o;->d:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/utils/o;->b:[I

    .line 8
    iget-object v2, p0, Landroidx/constraintlayout/core/motion/utils/o;->c:[F

    .line 10
    const/4 v3, 0x1

    .line 11
    sub-int/2addr v0, v3

    .line 12
    const/4 v4, 0x0

    .line 13
    invoke-static {v1, v2, v4, v0}, Landroidx/constraintlayout/core/motion/utils/o$d;->a([I[FII)V

    .line 16
    move v0, v3

    .line 17
    move v1, v0

    .line 18
    :goto_0
    iget v2, p0, Landroidx/constraintlayout/core/motion/utils/o;->d:I

    .line 20
    if-ge v0, v2, :cond_2

    .line 22
    iget-object v2, p0, Landroidx/constraintlayout/core/motion/utils/o;->b:[I

    .line 24
    add-int/lit8 v5, v0, -0x1

    .line 26
    aget v5, v2, v5

    .line 28
    aget v2, v2, v0

    .line 30
    if-eq v5, v2, :cond_1

    .line 32
    add-int/lit8 v1, v1, 0x1

    .line 34
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    new-array v0, v1, [D

    .line 39
    const/4 v2, 0x2

    .line 40
    new-array v2, v2, [I

    .line 42
    aput v3, v2, v3

    .line 44
    aput v1, v2, v4

    .line 46
    sget-object v1, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 48
    invoke-static {v1, v2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 51
    move-result-object v1

    .line 52
    check-cast v1, [[D

    .line 54
    move v2, v4

    .line 55
    move v3, v2

    .line 56
    :goto_1
    iget v5, p0, Landroidx/constraintlayout/core/motion/utils/o;->d:I

    .line 58
    if-ge v2, v5, :cond_4

    .line 60
    if-lez v2, :cond_3

    .line 62
    iget-object v5, p0, Landroidx/constraintlayout/core/motion/utils/o;->b:[I

    .line 64
    aget v6, v5, v2

    .line 66
    add-int/lit8 v7, v2, -0x1

    .line 68
    aget v5, v5, v7

    .line 70
    if-ne v6, v5, :cond_3

    .line 72
    goto :goto_2

    .line 73
    :cond_3
    iget-object v5, p0, Landroidx/constraintlayout/core/motion/utils/o;->b:[I

    .line 75
    aget v5, v5, v2

    .line 77
    int-to-double v5, v5

    .line 78
    const-wide v7, 0x3f847ae147ae147bL    # 0.01

    .line 83
    mul-double/2addr v5, v7

    .line 84
    aput-wide v5, v0, v3

    .line 86
    aget-object v5, v1, v3

    .line 88
    iget-object v6, p0, Landroidx/constraintlayout/core/motion/utils/o;->c:[F

    .line 90
    aget v6, v6, v2

    .line 92
    float-to-double v6, v6

    .line 93
    aput-wide v6, v5, v4

    .line 95
    add-int/lit8 v3, v3, 0x1

    .line 97
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 99
    goto :goto_1

    .line 100
    :cond_4
    invoke-static {p1, v0, v1}, Landroidx/constraintlayout/core/motion/utils/b;->a(I[D[[D)Landroidx/constraintlayout/core/motion/utils/b;

    .line 103
    move-result-object p1

    .line 104
    iput-object p1, p0, Landroidx/constraintlayout/core/motion/utils/o;->a:Landroidx/constraintlayout/core/motion/utils/b;

    .line 106
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/utils/o;->e:Ljava/lang/String;

    .line 3
    new-instance v1, Ljava/text/DecimalFormat;

    .line 5
    const-string v2, "##.##"

    .line 7
    invoke-direct {v1, v2}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    iget v3, p0, Landroidx/constraintlayout/core/motion/utils/o;->d:I

    .line 13
    if-ge v2, v3, :cond_0

    .line 15
    const-string v3, "["

    .line 17
    invoke-static {v0, v3}, Landroidx/camera/core/processing/util/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    move-result-object v0

    .line 21
    iget-object v3, p0, Landroidx/constraintlayout/core/motion/utils/o;->b:[I

    .line 23
    aget v3, v3, v2

    .line 25
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    const-string v3, " , "

    .line 30
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    iget-object v3, p0, Landroidx/constraintlayout/core/motion/utils/o;->c:[F

    .line 35
    aget v3, v3, v2

    .line 37
    float-to-double v3, v3

    .line 38
    invoke-virtual {v1, v3, v4}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    const-string v3, "] "

    .line 47
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    move-result-object v0

    .line 54
    add-int/lit8 v2, v2, 0x1

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    return-object v0
.end method
