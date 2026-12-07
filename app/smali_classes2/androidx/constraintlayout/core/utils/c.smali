.class public Landroidx/constraintlayout/core/utils/c;
.super Ljava/lang/Object;
.source "GridEngine.java"


# static fields
.field public static final l:I = 0x1

.field public static final m:I = 0x0

.field private static final n:I = 0x32

.field private static final o:I = 0x32

.field private static final p:I = 0x3


# instance fields
.field private a:I

.field private b:I

.field private c:I

.field private d:I

.field private e:I

.field private f:Ljava/lang/String;

.field private g:Ljava/lang/String;

.field private h:I

.field private i:I

.field private j:[[Z

.field private k:[[I


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/constraintlayout/core/utils/c;->i:I

    return-void
.end method

.method public constructor <init>(II)V
    .locals 2

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Landroidx/constraintlayout/core/utils/c;->i:I

    .line 5
    iput p1, p0, Landroidx/constraintlayout/core/utils/c;->b:I

    .line 6
    iput p2, p0, Landroidx/constraintlayout/core/utils/c;->e:I

    const/4 v0, 0x3

    const/16 v1, 0x32

    if-le p1, v1, :cond_0

    .line 7
    iput v0, p0, Landroidx/constraintlayout/core/utils/c;->b:I

    :cond_0
    if-le p2, v1, :cond_1

    .line 8
    iput v0, p0, Landroidx/constraintlayout/core/utils/c;->e:I

    .line 9
    :cond_1
    invoke-direct {p0}, Landroidx/constraintlayout/core/utils/c;->x()V

    .line 10
    invoke-direct {p0}, Landroidx/constraintlayout/core/utils/c;->j()V

    return-void
.end method

.method public constructor <init>(III)V
    .locals 3

    .prologue
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 12
    iput v0, p0, Landroidx/constraintlayout/core/utils/c;->i:I

    .line 13
    iput p1, p0, Landroidx/constraintlayout/core/utils/c;->b:I

    .line 14
    iput p2, p0, Landroidx/constraintlayout/core/utils/c;->e:I

    .line 15
    iput p3, p0, Landroidx/constraintlayout/core/utils/c;->c:I

    const/4 v1, 0x3

    const/16 v2, 0x32

    if-le p1, v2, :cond_0

    .line 16
    iput v1, p0, Landroidx/constraintlayout/core/utils/c;->b:I

    :cond_0
    if-le p2, v2, :cond_1

    .line 17
    iput v1, p0, Landroidx/constraintlayout/core/utils/c;->e:I

    .line 18
    :cond_1
    invoke-direct {p0}, Landroidx/constraintlayout/core/utils/c;->x()V

    .line 19
    iget p1, p0, Landroidx/constraintlayout/core/utils/c;->a:I

    iget p2, p0, Landroidx/constraintlayout/core/utils/c;->d:I

    mul-int v1, p1, p2

    if-gt p3, v1, :cond_2

    const/4 v1, 0x1

    if-ge p3, v1, :cond_3

    :cond_2
    mul-int/2addr p1, p2

    .line 20
    iput p1, p0, Landroidx/constraintlayout/core/utils/c;->c:I

    .line 21
    :cond_3
    invoke-direct {p0}, Landroidx/constraintlayout/core/utils/c;->j()V

    .line 22
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/utils/c;->d(Z)V

    return-void
.end method

.method private a()V
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v2, v0

    .line 3
    :goto_0
    iget v0, p0, Landroidx/constraintlayout/core/utils/c;->c:I

    .line 5
    if-ge v2, v0, :cond_2

    .line 7
    invoke-virtual {p0, v2}, Landroidx/constraintlayout/core/utils/c;->m(I)I

    .line 10
    move-result v0

    .line 11
    const/4 v1, -0x1

    .line 12
    if-eq v0, v1, :cond_0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-direct {p0}, Landroidx/constraintlayout/core/utils/c;->f()I

    .line 18
    move-result v0

    .line 19
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/utils/c;->g(I)I

    .line 22
    move-result v3

    .line 23
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/utils/c;->e(I)I

    .line 26
    move-result v4

    .line 27
    if-ne v0, v1, :cond_1

    .line 29
    goto :goto_2

    .line 30
    :cond_1
    const/4 v5, 0x1

    .line 31
    const/4 v6, 0x1

    .line 32
    move-object v1, p0

    .line 33
    invoke-direct/range {v1 .. v6}, Landroidx/constraintlayout/core/utils/c;->b(IIIII)V

    .line 36
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    :goto_2
    return-void
.end method

.method private b(IIIII)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/utils/c;->k:[[I

    .line 3
    aget-object p1, v0, p1

    .line 5
    const/4 v0, 0x0

    .line 6
    aput p3, p1, v0

    .line 8
    const/4 v0, 0x1

    .line 9
    aput p2, p1, v0

    .line 11
    add-int/2addr p3, p5

    .line 12
    sub-int/2addr p3, v0

    .line 13
    const/4 p5, 0x2

    .line 14
    aput p3, p1, p5

    .line 16
    add-int/2addr p2, p4

    .line 17
    sub-int/2addr p2, v0

    .line 18
    const/4 p3, 0x3

    .line 19
    aput p2, p1, p3

    .line 21
    return-void
.end method

.method private d(Z)V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_3

    .line 4
    move p1, v0

    .line 5
    :goto_0
    iget-object v1, p0, Landroidx/constraintlayout/core/utils/c;->j:[[Z

    .line 7
    array-length v1, v1

    .line 8
    if-ge p1, v1, :cond_1

    .line 10
    move v1, v0

    .line 11
    :goto_1
    iget-object v2, p0, Landroidx/constraintlayout/core/utils/c;->j:[[Z

    .line 13
    aget-object v3, v2, v0

    .line 15
    array-length v3, v3

    .line 16
    if-ge v1, v3, :cond_0

    .line 18
    aget-object v2, v2, p1

    .line 20
    const/4 v3, 0x1

    .line 21
    aput-boolean v3, v2, v1

    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move p1, v0

    .line 30
    :goto_2
    iget-object v1, p0, Landroidx/constraintlayout/core/utils/c;->k:[[I

    .line 32
    array-length v1, v1

    .line 33
    if-ge p1, v1, :cond_3

    .line 35
    move v1, v0

    .line 36
    :goto_3
    iget-object v2, p0, Landroidx/constraintlayout/core/utils/c;->k:[[I

    .line 38
    aget-object v3, v2, v0

    .line 40
    array-length v3, v3

    .line 41
    if-ge v1, v3, :cond_2

    .line 43
    aget-object v2, v2, p1

    .line 45
    const/4 v3, -0x1

    .line 46
    aput v3, v2, v1

    .line 48
    add-int/lit8 v1, v1, 0x1

    .line 50
    goto :goto_3

    .line 51
    :cond_2
    add-int/lit8 p1, p1, 0x1

    .line 53
    goto :goto_2

    .line 54
    :cond_3
    iput v0, p0, Landroidx/constraintlayout/core/utils/c;->i:I

    .line 56
    iget-object p1, p0, Landroidx/constraintlayout/core/utils/c;->g:Ljava/lang/String;

    .line 58
    if-eqz p1, :cond_4

    .line 60
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 67
    move-result p1

    .line 68
    if-nez p1, :cond_4

    .line 70
    iget-object p1, p0, Landroidx/constraintlayout/core/utils/c;->g:Ljava/lang/String;

    .line 72
    invoke-direct {p0, p1}, Landroidx/constraintlayout/core/utils/c;->n(Ljava/lang/String;)[[I

    .line 75
    move-result-object p1

    .line 76
    if-eqz p1, :cond_4

    .line 78
    invoke-direct {p0, p1}, Landroidx/constraintlayout/core/utils/c;->h([[I)V

    .line 81
    :cond_4
    iget-object p1, p0, Landroidx/constraintlayout/core/utils/c;->f:Ljava/lang/String;

    .line 83
    if-eqz p1, :cond_5

    .line 85
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 92
    move-result p1

    .line 93
    if-nez p1, :cond_5

    .line 95
    iget-object p1, p0, Landroidx/constraintlayout/core/utils/c;->f:Ljava/lang/String;

    .line 97
    invoke-direct {p0, p1}, Landroidx/constraintlayout/core/utils/c;->n(Ljava/lang/String;)[[I

    .line 100
    move-result-object p1

    .line 101
    if-eqz p1, :cond_5

    .line 103
    invoke-direct {p0, p1}, Landroidx/constraintlayout/core/utils/c;->i([[I)V

    .line 106
    :cond_5
    invoke-direct {p0}, Landroidx/constraintlayout/core/utils/c;->a()V

    .line 109
    return-void
.end method

.method private e(I)I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/utils/c;->h:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    iget v0, p0, Landroidx/constraintlayout/core/utils/c;->a:I

    .line 8
    div-int/2addr p1, v0

    .line 9
    return p1

    .line 10
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/core/utils/c;->d:I

    .line 12
    rem-int/2addr p1, v0

    .line 13
    return p1
.end method

.method private f()I
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    if-nez v1, :cond_2

    .line 6
    iget v2, p0, Landroidx/constraintlayout/core/utils/c;->i:I

    .line 8
    iget v3, p0, Landroidx/constraintlayout/core/utils/c;->a:I

    .line 10
    iget v4, p0, Landroidx/constraintlayout/core/utils/c;->d:I

    .line 12
    mul-int/2addr v3, v4

    .line 13
    if-lt v2, v3, :cond_0

    .line 15
    const/4 v0, -0x1

    .line 16
    return v0

    .line 17
    :cond_0
    invoke-direct {p0, v2}, Landroidx/constraintlayout/core/utils/c;->g(I)I

    .line 20
    move-result v3

    .line 21
    iget v4, p0, Landroidx/constraintlayout/core/utils/c;->i:I

    .line 23
    invoke-direct {p0, v4}, Landroidx/constraintlayout/core/utils/c;->e(I)I

    .line 26
    move-result v4

    .line 27
    iget-object v5, p0, Landroidx/constraintlayout/core/utils/c;->j:[[Z

    .line 29
    aget-object v3, v5, v3

    .line 31
    aget-boolean v5, v3, v4

    .line 33
    const/4 v6, 0x1

    .line 34
    if-eqz v5, :cond_1

    .line 36
    aput-boolean v0, v3, v4

    .line 38
    move v1, v6

    .line 39
    :cond_1
    iget v3, p0, Landroidx/constraintlayout/core/utils/c;->i:I

    .line 41
    add-int/2addr v3, v6

    .line 42
    iput v3, p0, Landroidx/constraintlayout/core/utils/c;->i:I

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    return v2
.end method

.method private g(I)I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/utils/c;->h:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    iget v0, p0, Landroidx/constraintlayout/core/utils/c;->a:I

    .line 8
    rem-int/2addr p1, v0

    .line 9
    return p1

    .line 10
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/core/utils/c;->d:I

    .line 12
    div-int/2addr p1, v0

    .line 13
    return p1
.end method

.method private h([[I)V
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    array-length v2, p1

    .line 4
    if-ge v1, v2, :cond_1

    .line 6
    aget-object v2, p1, v1

    .line 8
    aget v2, v2, v0

    .line 10
    invoke-direct {p0, v2}, Landroidx/constraintlayout/core/utils/c;->g(I)I

    .line 13
    move-result v2

    .line 14
    aget-object v3, p1, v1

    .line 16
    aget v3, v3, v0

    .line 18
    invoke-direct {p0, v3}, Landroidx/constraintlayout/core/utils/c;->e(I)I

    .line 21
    move-result v3

    .line 22
    aget-object v4, p1, v1

    .line 24
    const/4 v5, 0x1

    .line 25
    aget v5, v4, v5

    .line 27
    const/4 v6, 0x2

    .line 28
    aget v4, v4, v6

    .line 30
    invoke-direct {p0, v2, v3, v5, v4}, Landroidx/constraintlayout/core/utils/c;->k(IIII)Z

    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_0

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    :goto_1
    return-void
.end method

.method private i([[I)V
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v2, v0

    .line 3
    :goto_0
    array-length v1, p1

    .line 4
    if-ge v2, v1, :cond_1

    .line 6
    aget-object v1, p1, v2

    .line 8
    aget v1, v1, v0

    .line 10
    invoke-direct {p0, v1}, Landroidx/constraintlayout/core/utils/c;->g(I)I

    .line 13
    move-result v3

    .line 14
    aget-object v1, p1, v2

    .line 16
    aget v1, v1, v0

    .line 18
    invoke-direct {p0, v1}, Landroidx/constraintlayout/core/utils/c;->e(I)I

    .line 21
    move-result v4

    .line 22
    aget-object v1, p1, v2

    .line 24
    const/4 v5, 0x1

    .line 25
    aget v6, v1, v5

    .line 27
    const/4 v7, 0x2

    .line 28
    aget v1, v1, v7

    .line 30
    invoke-direct {p0, v3, v4, v6, v1}, Landroidx/constraintlayout/core/utils/c;->k(IIII)Z

    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    aget-object v1, p1, v2

    .line 39
    aget v5, v1, v5

    .line 41
    aget v6, v1, v7

    .line 43
    move-object v1, p0

    .line 44
    invoke-direct/range {v1 .. v6}, Landroidx/constraintlayout/core/utils/c;->b(IIIII)V

    .line 47
    add-int/lit8 v2, v2, 0x1

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    :goto_1
    return-void
.end method

.method private j()V
    .locals 7

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/utils/c;->a:I

    .line 3
    iget v1, p0, Landroidx/constraintlayout/core/utils/c;->d:I

    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v3, v2, [I

    .line 8
    const/4 v4, 0x1

    .line 9
    aput v1, v3, v4

    .line 11
    const/4 v1, 0x0

    .line 12
    aput v0, v3, v1

    .line 14
    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 16
    invoke-static {v0, v3}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    check-cast v0, [[Z

    .line 22
    iput-object v0, p0, Landroidx/constraintlayout/core/utils/c;->j:[[Z

    .line 24
    array-length v3, v0

    .line 25
    move v5, v1

    .line 26
    :goto_0
    if-ge v5, v3, :cond_0

    .line 28
    aget-object v6, v0, v5

    .line 30
    invoke-static {v6, v4}, Ljava/util/Arrays;->fill([ZZ)V

    .line 33
    add-int/lit8 v5, v5, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/core/utils/c;->c:I

    .line 38
    if-lez v0, :cond_1

    .line 40
    new-array v2, v2, [I

    .line 42
    const/4 v3, 0x4

    .line 43
    aput v3, v2, v4

    .line 45
    aput v0, v2, v1

    .line 47
    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 49
    invoke-static {v0, v2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 52
    move-result-object v0

    .line 53
    check-cast v0, [[I

    .line 55
    iput-object v0, p0, Landroidx/constraintlayout/core/utils/c;->k:[[I

    .line 57
    array-length v2, v0

    .line 58
    :goto_1
    if-ge v1, v2, :cond_1

    .line 60
    aget-object v3, v0, v1

    .line 62
    const/4 v4, -0x1

    .line 63
    invoke-static {v3, v4}, Ljava/util/Arrays;->fill([II)V

    .line 66
    add-int/lit8 v1, v1, 0x1

    .line 68
    goto :goto_1

    .line 69
    :cond_1
    return-void
.end method

.method private k(IIII)Z
    .locals 5

    .prologue
    .line 1
    move v0, p1

    .line 2
    :goto_0
    add-int v1, p1, p3

    .line 4
    if-ge v0, v1, :cond_3

    .line 6
    move v1, p2

    .line 7
    :goto_1
    add-int v2, p2, p4

    .line 9
    if-ge v1, v2, :cond_2

    .line 11
    iget-object v2, p0, Landroidx/constraintlayout/core/utils/c;->j:[[Z

    .line 13
    array-length v3, v2

    .line 14
    const/4 v4, 0x0

    .line 15
    if-ge v0, v3, :cond_1

    .line 17
    aget-object v3, v2, v4

    .line 19
    array-length v3, v3

    .line 20
    if-ge v1, v3, :cond_1

    .line 22
    aget-object v2, v2, v0

    .line 24
    aget-boolean v3, v2, v1

    .line 26
    if-nez v3, :cond_0

    .line 28
    goto :goto_2

    .line 29
    :cond_0
    aput-boolean v4, v2, v1

    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_2
    return v4

    .line 35
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_3
    const/4 p1, 0x1

    .line 39
    return p1
.end method

.method private l(Ljava/lang/CharSequence;)Z
    .locals 0

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    const/4 p1, 0x1

    .line 6
    return p1
.end method

.method private n(Ljava/lang/String;)[[I
    .locals 8

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    const-string v0, ","

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 10
    move-result-object p1

    .line 11
    array-length v0, p1

    .line 12
    const/4 v1, 0x2

    .line 13
    new-array v2, v1, [I

    .line 15
    const/4 v3, 0x1

    .line 16
    const/4 v4, 0x3

    .line 17
    aput v4, v2, v3

    .line 19
    const/4 v4, 0x0

    .line 20
    aput v0, v2, v4

    .line 22
    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 24
    invoke-static {v0, v2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    check-cast v0, [[I

    .line 30
    move v2, v4

    .line 31
    :goto_0
    array-length v5, p1

    .line 32
    if-ge v2, v5, :cond_1

    .line 34
    aget-object v5, p1, v2

    .line 36
    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 39
    move-result-object v5

    .line 40
    const-string v6, ":"

    .line 42
    invoke-virtual {v5, v6}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 45
    move-result-object v5

    .line 46
    aget-object v6, v5, v3

    .line 48
    const-string v7, "x"

    .line 50
    invoke-virtual {v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 53
    move-result-object v6

    .line 54
    aget-object v7, v0, v2

    .line 56
    aget-object v5, v5, v4

    .line 58
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 61
    move-result v5

    .line 62
    aput v5, v7, v4

    .line 64
    aget-object v5, v0, v2

    .line 66
    aget-object v7, v6, v4

    .line 68
    invoke-static {v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 71
    move-result v7

    .line 72
    aput v7, v5, v3

    .line 74
    aget-object v5, v0, v2

    .line 76
    aget-object v6, v6, v3

    .line 78
    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 81
    move-result v6

    .line 82
    aput v6, v5, v1

    .line 84
    add-int/lit8 v2, v2, 0x1

    .line 86
    goto :goto_0

    .line 87
    :cond_1
    return-object v0
.end method

.method private x()V
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/utils/c;->b:I

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget v1, p0, Landroidx/constraintlayout/core/utils/c;->e:I

    .line 7
    if-nez v1, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iput v0, p0, Landroidx/constraintlayout/core/utils/c;->a:I

    .line 12
    iput v1, p0, Landroidx/constraintlayout/core/utils/c;->d:I

    .line 14
    return-void

    .line 15
    :cond_1
    :goto_0
    iget v1, p0, Landroidx/constraintlayout/core/utils/c;->e:I

    .line 17
    const/4 v2, 0x1

    .line 18
    if-lez v1, :cond_2

    .line 20
    iput v1, p0, Landroidx/constraintlayout/core/utils/c;->d:I

    .line 22
    iget v0, p0, Landroidx/constraintlayout/core/utils/c;->c:I

    .line 24
    invoke-static {v0, v1, v2, v1}, Landroidx/compose/foundation/layout/o9;->a(IIII)I

    .line 27
    move-result v0

    .line 28
    iput v0, p0, Landroidx/constraintlayout/core/utils/c;->a:I

    .line 30
    return-void

    .line 31
    :cond_2
    if-lez v0, :cond_3

    .line 33
    iput v0, p0, Landroidx/constraintlayout/core/utils/c;->a:I

    .line 35
    iget v1, p0, Landroidx/constraintlayout/core/utils/c;->c:I

    .line 37
    invoke-static {v1, v0, v2, v0}, Landroidx/compose/foundation/layout/o9;->a(IIII)I

    .line 40
    move-result v0

    .line 41
    iput v0, p0, Landroidx/constraintlayout/core/utils/c;->d:I

    .line 43
    return-void

    .line 44
    :cond_3
    iget v0, p0, Landroidx/constraintlayout/core/utils/c;->c:I

    .line 46
    int-to-double v0, v0

    .line 47
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 50
    move-result-wide v0

    .line 51
    const-wide/high16 v3, 0x3ff8000000000000L    # 1.5

    .line 53
    add-double/2addr v0, v3

    .line 54
    double-to-int v0, v0

    .line 55
    iput v0, p0, Landroidx/constraintlayout/core/utils/c;->a:I

    .line 57
    iget v1, p0, Landroidx/constraintlayout/core/utils/c;->c:I

    .line 59
    invoke-static {v1, v0, v2, v0}, Landroidx/compose/foundation/layout/o9;->a(IIII)I

    .line 62
    move-result v0

    .line 63
    iput v0, p0, Landroidx/constraintlayout/core/utils/c;->d:I

    .line 65
    return-void
.end method


# virtual methods
.method public c(I)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/utils/c;->k:[[I

    .line 3
    if-eqz v0, :cond_1

    .line 5
    array-length v1, v0

    .line 6
    if-lt p1, v1, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    aget-object p1, v0, p1

    .line 11
    const/4 v0, 0x3

    .line 12
    aget p1, p1, v0

    .line 14
    return p1

    .line 15
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method public m(I)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/utils/c;->k:[[I

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 6
    array-length v2, v0

    .line 7
    if-lt p1, v2, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    aget-object p1, v0, p1

    .line 12
    aget p1, p1, v1

    .line 14
    return p1

    .line 15
    :cond_1
    :goto_0
    return v1
.end method

.method public o(I)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/utils/c;->k:[[I

    .line 3
    if-eqz v0, :cond_1

    .line 5
    array-length v1, v0

    .line 6
    if-lt p1, v1, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    aget-object p1, v0, p1

    .line 11
    const/4 v0, 0x2

    .line 12
    aget p1, p1, v0

    .line 14
    return p1

    .line 15
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method public p(I)V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x32

    .line 3
    if-le p1, v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/core/utils/c;->e:I

    .line 8
    if-ne v0, p1, :cond_1

    .line 10
    :goto_0
    return-void

    .line 11
    :cond_1
    iput p1, p0, Landroidx/constraintlayout/core/utils/c;->e:I

    .line 13
    invoke-direct {p0}, Landroidx/constraintlayout/core/utils/c;->x()V

    .line 16
    return-void
.end method

.method public q(I)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/utils/c;->a:I

    .line 3
    iget v1, p0, Landroidx/constraintlayout/core/utils/c;->d:I

    .line 5
    mul-int/2addr v0, v1

    .line 6
    if-le p1, v0, :cond_0

    .line 8
    return-void

    .line 9
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/core/utils/c;->c:I

    .line 11
    return-void
.end method

.method public r(I)V
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/core/utils/c;->h:I

    .line 9
    if-ne v0, p1, :cond_1

    .line 11
    :goto_0
    return-void

    .line 12
    :cond_1
    iput p1, p0, Landroidx/constraintlayout/core/utils/c;->h:I

    .line 14
    return-void
.end method

.method public s(I)V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x32

    .line 3
    if-le p1, v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/core/utils/c;->b:I

    .line 8
    if-ne v0, p1, :cond_1

    .line 10
    :goto_0
    return-void

    .line 11
    :cond_1
    iput p1, p0, Landroidx/constraintlayout/core/utils/c;->b:I

    .line 13
    invoke-direct {p0}, Landroidx/constraintlayout/core/utils/c;->x()V

    .line 16
    return-void
.end method

.method public t(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/utils/c;->g:Ljava/lang/String;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    iput-object p1, p0, Landroidx/constraintlayout/core/utils/c;->g:Ljava/lang/String;

    .line 14
    return-void
.end method

.method public u(Ljava/lang/CharSequence;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/utils/c;->f:Ljava/lang/String;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    return-void

    .line 16
    :cond_0
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Landroidx/constraintlayout/core/utils/c;->f:Ljava/lang/String;

    .line 22
    return-void
.end method

.method public v()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/utils/c;->k:[[I

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 6
    array-length v0, v0

    .line 7
    iget v2, p0, Landroidx/constraintlayout/core/utils/c;->c:I

    .line 9
    if-ne v0, v2, :cond_1

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/core/utils/c;->j:[[Z

    .line 13
    if-eqz v0, :cond_1

    .line 15
    array-length v2, v0

    .line 16
    iget v3, p0, Landroidx/constraintlayout/core/utils/c;->a:I

    .line 18
    if-ne v2, v3, :cond_1

    .line 20
    aget-object v0, v0, v1

    .line 22
    array-length v0, v0

    .line 23
    iget v2, p0, Landroidx/constraintlayout/core/utils/c;->d:I

    .line 25
    if-eq v0, v2, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v1, 0x1

    .line 29
    :cond_1
    :goto_0
    if-nez v1, :cond_2

    .line 31
    invoke-direct {p0}, Landroidx/constraintlayout/core/utils/c;->j()V

    .line 34
    :cond_2
    invoke-direct {p0, v1}, Landroidx/constraintlayout/core/utils/c;->d(Z)V

    .line 37
    return-void
.end method

.method public w(I)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/utils/c;->k:[[I

    .line 3
    if-eqz v0, :cond_1

    .line 5
    array-length v1, v0

    .line 6
    if-lt p1, v1, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    aget-object p1, v0, p1

    .line 11
    const/4 v0, 0x1

    .line 12
    aget p1, p1, v0

    .line 14
    return p1

    .line 15
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method
