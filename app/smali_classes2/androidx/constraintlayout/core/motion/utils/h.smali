.class public abstract Landroidx/constraintlayout/core/motion/utils/h;
.super Ljava/lang/Object;
.source "KeyCycleOscillator.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/motion/utils/h$d;,
        Landroidx/constraintlayout/core/motion/utils/h$b;,
        Landroidx/constraintlayout/core/motion/utils/h$e;,
        Landroidx/constraintlayout/core/motion/utils/h$c;
    }
.end annotation


# static fields
.field private static final h:Ljava/lang/String;


# instance fields
.field private a:Landroidx/constraintlayout/core/motion/utils/b;

.field private b:Landroidx/constraintlayout/core/motion/utils/h$c;

.field private c:Ljava/lang/String;

.field private d:I

.field private e:Ljava/lang/String;

.field public f:I

.field g:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/motion/utils/h$e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "KeyCycleOscillator"

    sput-object v0, Landroidx/constraintlayout/core/motion/utils/h;->h:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Landroidx/constraintlayout/core/motion/utils/h;->d:I

    .line 7
    const/4 v1, 0x0

    .line 8
    iput-object v1, p0, Landroidx/constraintlayout/core/motion/utils/h;->e:Ljava/lang/String;

    .line 10
    iput v0, p0, Landroidx/constraintlayout/core/motion/utils/h;->f:I

    .line 12
    new-instance v0, Ljava/util/ArrayList;

    .line 14
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 17
    iput-object v0, p0, Landroidx/constraintlayout/core/motion/utils/h;->g:Ljava/util/ArrayList;

    .line 19
    return-void
.end method

.method public static d(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/h;
    .locals 1

    .prologue
    .line 1
    const-string v0, "pathRotate"

    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    new-instance v0, Landroidx/constraintlayout/core/motion/utils/h$d;

    .line 11
    invoke-direct {v0, p0}, Landroidx/constraintlayout/core/motion/utils/h$d;-><init>(Ljava/lang/String;)V

    .line 14
    return-object v0

    .line 15
    :cond_0
    new-instance v0, Landroidx/constraintlayout/core/motion/utils/h$b;

    .line 17
    invoke-direct {v0, p0}, Landroidx/constraintlayout/core/motion/utils/h$b;-><init>(Ljava/lang/String;)V

    .line 20
    return-object v0
.end method


# virtual methods
.method public a(F)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/utils/h;->b:Landroidx/constraintlayout/core/motion/utils/h$c;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/motion/utils/h$c;->c(F)D

    .line 6
    move-result-wide v0

    .line 7
    double-to-float p1, v0

    .line 8
    return p1
.end method

.method public b()Landroidx/constraintlayout/core/motion/utils/b;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/utils/h;->a:Landroidx/constraintlayout/core/motion/utils/b;

    .line 3
    return-object v0
.end method

.method public c(F)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/utils/h;->b:Landroidx/constraintlayout/core/motion/utils/h$c;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/motion/utils/h$c;->b(F)D

    .line 6
    move-result-wide v0

    .line 7
    double-to-float p1, v0

    .line 8
    return p1
.end method

.method protected e(Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public f(IILjava/lang/String;IFFFF)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/utils/h;->g:Ljava/util/ArrayList;

    .line 3
    new-instance v1, Landroidx/constraintlayout/core/motion/utils/h$e;

    .line 5
    move v2, p1

    .line 6
    move v3, p5

    .line 7
    move v4, p6

    .line 8
    move v5, p7

    .line 9
    move v6, p8

    .line 10
    invoke-direct/range {v1 .. v6}, Landroidx/constraintlayout/core/motion/utils/h$e;-><init>(IFFFF)V

    .line 13
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    const/4 p1, -0x1

    .line 17
    if-eq p4, p1, :cond_0

    .line 19
    iput p4, p0, Landroidx/constraintlayout/core/motion/utils/h;->f:I

    .line 21
    :cond_0
    iput p2, p0, Landroidx/constraintlayout/core/motion/utils/h;->d:I

    .line 23
    iput-object p3, p0, Landroidx/constraintlayout/core/motion/utils/h;->e:Ljava/lang/String;

    .line 25
    return-void
.end method

.method public g(IILjava/lang/String;IFFFFLjava/lang/Object;)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/utils/h;->g:Ljava/util/ArrayList;

    .line 3
    new-instance v1, Landroidx/constraintlayout/core/motion/utils/h$e;

    .line 5
    move v2, p1

    .line 6
    move v3, p5

    .line 7
    move v4, p6

    .line 8
    move v5, p7

    .line 9
    move v6, p8

    .line 10
    invoke-direct/range {v1 .. v6}, Landroidx/constraintlayout/core/motion/utils/h$e;-><init>(IFFFF)V

    .line 13
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    const/4 p1, -0x1

    .line 17
    if-eq p4, p1, :cond_0

    .line 19
    iput p4, p0, Landroidx/constraintlayout/core/motion/utils/h;->f:I

    .line 21
    :cond_0
    iput p2, p0, Landroidx/constraintlayout/core/motion/utils/h;->d:I

    .line 23
    move-object/from16 p1, p9

    .line 25
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/motion/utils/h;->e(Ljava/lang/Object;)V

    .line 28
    iput-object p3, p0, Landroidx/constraintlayout/core/motion/utils/h;->e:Ljava/lang/String;

    .line 30
    return-void
.end method

.method public h(Landroidx/constraintlayout/core/motion/f;F)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public i(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/motion/utils/h;->c:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public j(F)V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/utils/h;->g:Ljava/util/ArrayList;

    .line 5
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v2, v0, Landroidx/constraintlayout/core/motion/utils/h;->g:Ljava/util/ArrayList;

    .line 14
    new-instance v3, Landroidx/constraintlayout/core/motion/utils/h$a;

    .line 16
    invoke-direct {v3, v0}, Landroidx/constraintlayout/core/motion/utils/h$a;-><init>(Landroidx/constraintlayout/core/motion/utils/h;)V

    .line 19
    invoke-static {v2, v3}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 22
    new-array v2, v1, [D

    .line 24
    const/4 v3, 0x2

    .line 25
    new-array v4, v3, [I

    .line 27
    const/4 v5, 0x1

    .line 28
    const/4 v6, 0x3

    .line 29
    aput v6, v4, v5

    .line 31
    const/4 v6, 0x0

    .line 32
    aput v1, v4, v6

    .line 34
    sget-object v7, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 36
    invoke-static {v7, v4}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 39
    move-result-object v4

    .line 40
    check-cast v4, [[D

    .line 42
    new-instance v7, Landroidx/constraintlayout/core/motion/utils/h$c;

    .line 44
    iget v8, v0, Landroidx/constraintlayout/core/motion/utils/h;->d:I

    .line 46
    iget-object v9, v0, Landroidx/constraintlayout/core/motion/utils/h;->e:Ljava/lang/String;

    .line 48
    iget v10, v0, Landroidx/constraintlayout/core/motion/utils/h;->f:I

    .line 50
    invoke-direct {v7, v8, v9, v10, v1}, Landroidx/constraintlayout/core/motion/utils/h$c;-><init>(ILjava/lang/String;II)V

    .line 53
    iput-object v7, v0, Landroidx/constraintlayout/core/motion/utils/h;->b:Landroidx/constraintlayout/core/motion/utils/h$c;

    .line 55
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/utils/h;->g:Ljava/util/ArrayList;

    .line 57
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 60
    move-result v7

    .line 61
    move v8, v6

    .line 62
    move v9, v8

    .line 63
    :goto_0
    if-ge v8, v7, :cond_1

    .line 65
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 68
    move-result-object v10

    .line 69
    add-int/lit8 v15, v8, 0x1

    .line 71
    check-cast v10, Landroidx/constraintlayout/core/motion/utils/h$e;

    .line 73
    iget v11, v10, Landroidx/constraintlayout/core/motion/utils/h$e;->d:F

    .line 75
    float-to-double v12, v11

    .line 76
    const-wide v16, 0x3f847ae147ae147bL    # 0.01

    .line 81
    mul-double v12, v12, v16

    .line 83
    aput-wide v12, v2, v9

    .line 85
    aget-object v8, v4, v9

    .line 87
    iget v14, v10, Landroidx/constraintlayout/core/motion/utils/h$e;->b:F

    .line 89
    float-to-double v12, v14

    .line 90
    aput-wide v12, v8, v6

    .line 92
    iget v12, v10, Landroidx/constraintlayout/core/motion/utils/h$e;->c:F

    .line 94
    move/from16 v16, v3

    .line 96
    move-object/from16 v17, v4

    .line 98
    float-to-double v3, v12

    .line 99
    aput-wide v3, v8, v5

    .line 101
    iget v13, v10, Landroidx/constraintlayout/core/motion/utils/h$e;->e:F

    .line 103
    float-to-double v3, v13

    .line 104
    aput-wide v3, v8, v16

    .line 106
    iget-object v8, v0, Landroidx/constraintlayout/core/motion/utils/h;->b:Landroidx/constraintlayout/core/motion/utils/h$c;

    .line 108
    iget v10, v10, Landroidx/constraintlayout/core/motion/utils/h$e;->a:I

    .line 110
    invoke-virtual/range {v8 .. v14}, Landroidx/constraintlayout/core/motion/utils/h$c;->d(IIFFFF)V

    .line 113
    add-int/2addr v9, v5

    .line 114
    move v8, v15

    .line 115
    move/from16 v3, v16

    .line 117
    move-object/from16 v4, v17

    .line 119
    goto :goto_0

    .line 120
    :cond_1
    move-object/from16 v17, v4

    .line 122
    iget-object v1, v0, Landroidx/constraintlayout/core/motion/utils/h;->b:Landroidx/constraintlayout/core/motion/utils/h$c;

    .line 124
    move/from16 v3, p1

    .line 126
    invoke-virtual {v1, v3}, Landroidx/constraintlayout/core/motion/utils/h$c;->e(F)V

    .line 129
    invoke-static {v6, v2, v4}, Landroidx/constraintlayout/core/motion/utils/b;->a(I[D[[D)Landroidx/constraintlayout/core/motion/utils/b;

    .line 132
    move-result-object v1

    .line 133
    iput-object v1, v0, Landroidx/constraintlayout/core/motion/utils/h;->a:Landroidx/constraintlayout/core/motion/utils/b;

    .line 135
    return-void
.end method

.method public k()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/motion/utils/h;->f:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/utils/h;->c:Ljava/lang/String;

    .line 3
    new-instance v1, Ljava/text/DecimalFormat;

    .line 5
    const-string v2, "##.##"

    .line 7
    invoke-direct {v1, v2}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 10
    iget-object v2, p0, Landroidx/constraintlayout/core/motion/utils/h;->g:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 15
    move-result v3

    .line 16
    const/4 v4, 0x0

    .line 17
    :goto_0
    if-ge v4, v3, :cond_0

    .line 19
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    move-result-object v5

    .line 23
    add-int/lit8 v4, v4, 0x1

    .line 25
    check-cast v5, Landroidx/constraintlayout/core/motion/utils/h$e;

    .line 27
    const-string v6, "["

    .line 29
    invoke-static {v0, v6}, Landroidx/camera/core/processing/util/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    move-result-object v0

    .line 33
    iget v6, v5, Landroidx/constraintlayout/core/motion/utils/h$e;->a:I

    .line 35
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    const-string v6, " , "

    .line 40
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    iget v5, v5, Landroidx/constraintlayout/core/motion/utils/h$e;->b:F

    .line 45
    float-to-double v5, v5

    .line 46
    invoke-virtual {v1, v5, v6}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 49
    move-result-object v5

    .line 50
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    const-string v5, "] "

    .line 55
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    move-result-object v0

    .line 62
    goto :goto_0

    .line 63
    :cond_0
    return-object v0
.end method
