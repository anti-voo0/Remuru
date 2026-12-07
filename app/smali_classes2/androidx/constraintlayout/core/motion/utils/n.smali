.class public Landroidx/constraintlayout/core/motion/utils/n;
.super Landroidx/constraintlayout/core/motion/utils/d;
.source "Schlick.java"


# static fields
.field private static final s:Z


# instance fields
.field p:D

.field q:D

.field r:D


# direct methods
.method constructor <init>(Ljava/lang/String;)V
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/constraintlayout/core/motion/utils/d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/constraintlayout/core/motion/utils/d;->a:Ljava/lang/String;

    .line 6
    const/16 v0, 0x28

    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(I)I

    .line 11
    move-result v0

    .line 12
    const/16 v1, 0x2c

    .line 14
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->indexOf(II)I

    .line 17
    move-result v2

    .line 18
    add-int/lit8 v0, v0, 0x1

    .line 20
    invoke-virtual {p1, v0, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 31
    move-result-wide v3

    .line 32
    iput-wide v3, p0, Landroidx/constraintlayout/core/motion/utils/n;->p:D

    .line 34
    add-int/lit8 v2, v2, 0x1

    .line 36
    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->indexOf(II)I

    .line 39
    move-result v0

    .line 40
    invoke-virtual {p1, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 47
    move-result-object p1

    .line 48
    invoke-static {p1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 51
    move-result-wide v0

    .line 52
    iput-wide v0, p0, Landroidx/constraintlayout/core/motion/utils/n;->q:D

    .line 54
    return-void
.end method

.method private d(D)D
    .locals 12

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/constraintlayout/core/motion/utils/n;->q:D

    .line 3
    cmpg-double v2, p1, v0

    .line 5
    if-gez v2, :cond_0

    .line 7
    iget-wide v4, p0, Landroidx/constraintlayout/core/motion/utils/n;->p:D

    .line 9
    mul-double v2, v4, v0

    .line 11
    mul-double v8, v2, v0

    .line 13
    move-wide v6, p1

    .line 14
    move-wide v2, p1

    .line 15
    invoke-static/range {v0 .. v7}, Lb0/f;->a(DDDD)D

    .line 18
    move-result-wide p1

    .line 19
    sub-double/2addr v0, v2

    .line 20
    mul-double/2addr v0, v4

    .line 21
    add-double/2addr v0, v2

    .line 22
    mul-double/2addr v0, p1

    .line 23
    :goto_0
    div-double/2addr v8, v0

    .line 24
    return-wide v8

    .line 25
    :cond_0
    move-wide v2, p1

    .line 26
    iget-wide p1, p0, Landroidx/constraintlayout/core/motion/utils/n;->p:D

    .line 28
    const-wide/high16 v4, 0x3ff0000000000000L    # 1.0

    .line 30
    sub-double v6, v0, v4

    .line 32
    mul-double/2addr v6, p1

    .line 33
    sub-double v8, v0, v4

    .line 35
    mul-double/2addr v8, v6

    .line 36
    neg-double v6, p1

    .line 37
    sub-double v10, v0, v2

    .line 39
    mul-double/2addr v10, v6

    .line 40
    sub-double/2addr v10, v2

    .line 41
    add-double/2addr v10, v4

    .line 42
    neg-double p1, p1

    .line 43
    sub-double/2addr v0, v2

    .line 44
    mul-double/2addr v0, p1

    .line 45
    sub-double/2addr v0, v2

    .line 46
    add-double/2addr v0, v4

    .line 47
    mul-double/2addr v0, v10

    .line 48
    goto :goto_0
.end method

.method private e(D)D
    .locals 8

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/constraintlayout/core/motion/utils/n;->q:D

    .line 3
    cmpg-double v2, p1, v0

    .line 5
    if-gez v2, :cond_0

    .line 7
    mul-double v2, v0, p1

    .line 9
    iget-wide v4, p0, Landroidx/constraintlayout/core/motion/utils/n;->p:D

    .line 11
    sub-double/2addr v0, p1

    .line 12
    mul-double/2addr v0, v4

    .line 13
    add-double/2addr v0, p1

    .line 14
    div-double/2addr v2, v0

    .line 15
    return-wide v2

    .line 16
    :cond_0
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 18
    sub-double v4, v2, v0

    .line 20
    sub-double v6, p1, v2

    .line 22
    mul-double/2addr v6, v4

    .line 23
    sub-double/2addr v2, p1

    .line 24
    iget-wide v4, p0, Landroidx/constraintlayout/core/motion/utils/n;->p:D

    .line 26
    sub-double/2addr v0, p1

    .line 27
    mul-double/2addr v0, v4

    .line 28
    sub-double/2addr v2, v0

    .line 29
    div-double/2addr v6, v2

    .line 30
    return-wide v6
.end method


# virtual methods
.method public a(D)D
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/core/motion/utils/n;->e(D)D

    .line 4
    move-result-wide p1

    .line 5
    return-wide p1
.end method

.method public b(D)D
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/core/motion/utils/n;->d(D)D

    .line 4
    move-result-wide p1

    .line 5
    return-wide p1
.end method
