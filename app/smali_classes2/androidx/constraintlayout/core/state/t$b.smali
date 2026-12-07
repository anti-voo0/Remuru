.class Landroidx/constraintlayout/core/state/t$b;
.super Ljava/lang/Object;
.source "Transition.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/core/state/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "b"
.end annotation


# static fields
.field public static final A:I = 0x6

.field public static final B:[Ljava/lang/String;

.field private static final C:[[F

.field public static final D:I = 0x0

.field public static final E:I = 0x1

.field public static final F:I = 0x2

.field public static final G:I = 0x3

.field public static final H:I = 0x4

.field public static final I:I = 0x5

.field public static final J:I = 0x6

.field public static final K:I = 0x7

.field public static final L:[Ljava/lang/String;

.field public static final M:I = 0x0

.field public static final N:I = 0x1

.field public static final O:[Ljava/lang/String;

.field public static final P:I = 0x0

.field public static final Q:I = 0x1

.field public static final R:I = 0x2

.field public static final S:I = 0x3

.field public static final T:I = 0x4

.field public static final U:I = 0x5

.field public static final V:I = 0x6

.field public static final W:I = 0x7

.field public static final X:[Ljava/lang/String;

.field public static final Y:I = 0x0

.field public static final Z:I = 0x1

.field public static final a0:I = 0x2

.field public static final b0:I = 0x3

.field public static final c0:[Ljava/lang/String;

.field private static final d0:[[F

.field public static final u:I = 0x0

.field public static final v:I = 0x1

.field public static final w:I = 0x2

.field public static final x:I = 0x3

.field public static final y:I = 0x4

.field public static final z:I = 0x5


# instance fields
.field a:Ljava/lang/String;

.field private b:I

.field private c:Landroidx/constraintlayout/core/motion/utils/r;

.field private d:Ljava/lang/String;

.field e:Ljava/lang/String;

.field private f:Z

.field private g:I

.field private h:F

.field private i:F

.field private j:I

.field private k:F

.field private l:F

.field private m:I

.field private n:F

.field private o:F

.field private p:F

.field private q:F

.field private r:F

.field private s:I

.field private t:J


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .prologue
    .line 1
    const-string v5, "start"

    .line 3
    const-string v6, "end"

    .line 5
    const-string v0, "top"

    .line 7
    const-string v1, "left"

    .line 9
    const-string v2, "right"

    .line 11
    const-string v3, "bottom"

    .line 13
    const-string v4, "middle"

    .line 15
    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Landroidx/constraintlayout/core/state/t$b;->B:[Ljava/lang/String;

    .line 21
    const/4 v0, 0x2

    .line 22
    new-array v1, v0, [F

    .line 24
    fill-array-data v1, :array_0

    .line 27
    new-array v2, v0, [F

    .line 29
    fill-array-data v2, :array_1

    .line 32
    new-array v3, v0, [F

    .line 34
    fill-array-data v3, :array_2

    .line 37
    new-array v4, v0, [F

    .line 39
    fill-array-data v4, :array_3

    .line 42
    new-array v5, v0, [F

    .line 44
    fill-array-data v5, :array_4

    .line 47
    new-array v6, v0, [F

    .line 49
    fill-array-data v6, :array_5

    .line 52
    new-array v7, v0, [F

    .line 54
    fill-array-data v7, :array_6

    .line 57
    filled-new-array/range {v1 .. v7}, [[F

    .line 60
    move-result-object v1

    .line 61
    sput-object v1, Landroidx/constraintlayout/core/state/t$b;->C:[[F

    .line 63
    const-string v8, "clockwise"

    .line 65
    const-string v9, "anticlockwise"

    .line 67
    const-string v2, "up"

    .line 69
    const-string v3, "down"

    .line 71
    const-string v4, "left"

    .line 73
    const-string v5, "right"

    .line 75
    const-string v6, "start"

    .line 77
    const-string v7, "end"

    .line 79
    filled-new-array/range {v2 .. v9}, [Ljava/lang/String;

    .line 82
    move-result-object v1

    .line 83
    sput-object v1, Landroidx/constraintlayout/core/state/t$b;->L:[Ljava/lang/String;

    .line 85
    const-string v1, "velocity"

    .line 87
    const-string v2, "spring"

    .line 89
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 92
    move-result-object v1

    .line 93
    sput-object v1, Landroidx/constraintlayout/core/state/t$b;->O:[Ljava/lang/String;

    .line 95
    const-string v8, "neverCompleteStart"

    .line 97
    const-string v9, "neverCompleteEnd"

    .line 99
    const-string v2, "autocomplete"

    .line 101
    const-string v3, "toStart"

    .line 103
    const-string v4, "toEnd"

    .line 105
    const-string v5, "stop"

    .line 107
    const-string v6, "decelerate"

    .line 109
    const-string v7, "decelerateComplete"

    .line 111
    filled-new-array/range {v2 .. v9}, [Ljava/lang/String;

    .line 114
    move-result-object v1

    .line 115
    sput-object v1, Landroidx/constraintlayout/core/state/t$b;->X:[Ljava/lang/String;

    .line 117
    const-string v1, "bounceEnd"

    .line 119
    const-string v2, "bounceBoth"

    .line 121
    const-string v3, "overshoot"

    .line 123
    const-string v4, "bounceStart"

    .line 125
    filled-new-array {v3, v4, v1, v2}, [Ljava/lang/String;

    .line 128
    move-result-object v1

    .line 129
    sput-object v1, Landroidx/constraintlayout/core/state/t$b;->c0:[Ljava/lang/String;

    .line 131
    new-array v2, v0, [F

    .line 133
    fill-array-data v2, :array_7

    .line 136
    new-array v3, v0, [F

    .line 138
    fill-array-data v3, :array_8

    .line 141
    new-array v4, v0, [F

    .line 143
    fill-array-data v4, :array_9

    .line 146
    new-array v5, v0, [F

    .line 148
    fill-array-data v5, :array_a

    .line 151
    new-array v6, v0, [F

    .line 153
    fill-array-data v6, :array_b

    .line 156
    new-array v7, v0, [F

    .line 158
    fill-array-data v7, :array_c

    .line 161
    filled-new-array/range {v2 .. v7}, [[F

    .line 164
    move-result-object v0

    .line 165
    sput-object v0, Landroidx/constraintlayout/core/state/t$b;->d0:[[F

    .line 167
    return-void

    .line 24
    nop

    :array_0
    .array-data 4
        0x3f000000    # 0.5f
        0x0
    .end array-data

    .line 29
    :array_1
    .array-data 4
        0x0
        0x3f000000    # 0.5f
    .end array-data

    .line 34
    :array_2
    .array-data 4
        0x3f800000    # 1.0f
        0x3f000000    # 0.5f
    .end array-data

    .line 39
    :array_3
    .array-data 4
        0x3f000000    # 0.5f
        0x3f800000    # 1.0f
    .end array-data

    .line 44
    :array_4
    .array-data 4
        0x3f000000    # 0.5f
        0x3f000000    # 0.5f
    .end array-data

    .line 49
    :array_5
    .array-data 4
        0x0
        0x3f000000    # 0.5f
    .end array-data

    .line 54
    :array_6
    .array-data 4
        0x3f800000    # 1.0f
        0x3f000000    # 0.5f
    .end array-data

    .line 133
    :array_7
    .array-data 4
        0x0
        -0x40800000    # -1.0f
    .end array-data

    .line 138
    :array_8
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 143
    :array_9
    .array-data 4
        -0x40800000    # -1.0f
        0x0
    .end array-data

    .line 148
    :array_a
    .array-data 4
        0x3f800000    # 1.0f
        0x0
    .end array-data

    .line 153
    :array_b
    .array-data 4
        -0x40800000    # -1.0f
        0x0
    .end array-data

    .line 158
    :array_c
    .array-data 4
        0x3f800000    # 1.0f
        0x0
    .end array-data
.end method

.method constructor <init>()V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Landroidx/constraintlayout/core/state/t$b;->f:Z

    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Landroidx/constraintlayout/core/state/t$b;->g:I

    .line 10
    const/high16 v1, 0x3f800000    # 1.0f

    .line 12
    iput v1, p0, Landroidx/constraintlayout/core/state/t$b;->h:F

    .line 14
    const/high16 v2, 0x41200000    # 10.0f

    .line 16
    iput v2, p0, Landroidx/constraintlayout/core/state/t$b;->i:F

    .line 18
    iput v0, p0, Landroidx/constraintlayout/core/state/t$b;->j:I

    .line 20
    const/high16 v3, 0x40800000    # 4.0f

    .line 22
    iput v3, p0, Landroidx/constraintlayout/core/state/t$b;->k:F

    .line 24
    const v3, 0x3f99999a    # 1.2f

    .line 27
    iput v3, p0, Landroidx/constraintlayout/core/state/t$b;->l:F

    .line 29
    iput v0, p0, Landroidx/constraintlayout/core/state/t$b;->m:I

    .line 31
    iput v1, p0, Landroidx/constraintlayout/core/state/t$b;->n:F

    .line 33
    const/high16 v1, 0x43c80000    # 400.0f

    .line 35
    iput v1, p0, Landroidx/constraintlayout/core/state/t$b;->o:F

    .line 37
    iput v2, p0, Landroidx/constraintlayout/core/state/t$b;->p:F

    .line 39
    const v1, 0x3c23d70a    # 0.01f

    .line 42
    iput v1, p0, Landroidx/constraintlayout/core/state/t$b;->q:F

    .line 44
    const/4 v1, 0x0

    .line 45
    iput v1, p0, Landroidx/constraintlayout/core/state/t$b;->r:F

    .line 47
    iput v0, p0, Landroidx/constraintlayout/core/state/t$b;->s:I

    .line 49
    return-void
.end method


# virtual methods
.method a(FFJF)V
    .locals 9

    .prologue
    .line 1
    iput-wide p3, p0, Landroidx/constraintlayout/core/state/t$b;->t:J

    .line 3
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 6
    move-result p3

    .line 7
    iget p4, p0, Landroidx/constraintlayout/core/state/t$b;->k:F

    .line 9
    cmpl-float p3, p3, p4

    .line 11
    if-lez p3, :cond_0

    .line 13
    invoke-static {p2}, Ljava/lang/Math;->signum(F)F

    .line 16
    move-result p2

    .line 17
    mul-float/2addr p2, p4

    .line 18
    :cond_0
    move v3, p2

    .line 19
    invoke-virtual {p0, p1, v3, p5}, Landroidx/constraintlayout/core/state/t$b;->b(FFF)F

    .line 22
    move-result p2

    .line 23
    iput p2, p0, Landroidx/constraintlayout/core/state/t$b;->r:F

    .line 25
    cmpl-float p2, p2, p1

    .line 27
    if-nez p2, :cond_1

    .line 29
    const/4 p1, 0x0

    .line 30
    iput-object p1, p0, Landroidx/constraintlayout/core/state/t$b;->c:Landroidx/constraintlayout/core/motion/utils/r;

    .line 32
    return-void

    .line 33
    :cond_1
    iget p2, p0, Landroidx/constraintlayout/core/state/t$b;->m:I

    .line 35
    const/4 p3, 0x4

    .line 36
    if-ne p2, p3, :cond_3

    .line 38
    iget p2, p0, Landroidx/constraintlayout/core/state/t$b;->j:I

    .line 40
    if-nez p2, :cond_3

    .line 42
    iget-object p2, p0, Landroidx/constraintlayout/core/state/t$b;->c:Landroidx/constraintlayout/core/motion/utils/r;

    .line 44
    instance-of p3, p2, Landroidx/constraintlayout/core/motion/utils/s$a;

    .line 46
    if-eqz p3, :cond_2

    .line 48
    check-cast p2, Landroidx/constraintlayout/core/motion/utils/s$a;

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    new-instance p2, Landroidx/constraintlayout/core/motion/utils/s$a;

    .line 53
    invoke-direct {p2}, Landroidx/constraintlayout/core/motion/utils/s$a;-><init>()V

    .line 56
    iput-object p2, p0, Landroidx/constraintlayout/core/state/t$b;->c:Landroidx/constraintlayout/core/motion/utils/r;

    .line 58
    :goto_0
    iget p3, p0, Landroidx/constraintlayout/core/state/t$b;->r:F

    .line 60
    invoke-virtual {p2, p1, p3, v3}, Landroidx/constraintlayout/core/motion/utils/s$a;->b(FFF)V

    .line 63
    return-void

    .line 64
    :cond_3
    iget p2, p0, Landroidx/constraintlayout/core/state/t$b;->j:I

    .line 66
    if-nez p2, :cond_5

    .line 68
    iget-object p2, p0, Landroidx/constraintlayout/core/state/t$b;->c:Landroidx/constraintlayout/core/motion/utils/r;

    .line 70
    instance-of p3, p2, Landroidx/constraintlayout/core/motion/utils/s;

    .line 72
    if-eqz p3, :cond_4

    .line 74
    check-cast p2, Landroidx/constraintlayout/core/motion/utils/s;

    .line 76
    :goto_1
    move-object v0, p2

    .line 77
    goto :goto_2

    .line 78
    :cond_4
    new-instance p2, Landroidx/constraintlayout/core/motion/utils/s;

    .line 80
    invoke-direct {p2}, Landroidx/constraintlayout/core/motion/utils/s;-><init>()V

    .line 83
    iput-object p2, p0, Landroidx/constraintlayout/core/state/t$b;->c:Landroidx/constraintlayout/core/motion/utils/r;

    .line 85
    goto :goto_1

    .line 86
    :goto_2
    iget v2, p0, Landroidx/constraintlayout/core/state/t$b;->r:F

    .line 88
    iget v5, p0, Landroidx/constraintlayout/core/state/t$b;->l:F

    .line 90
    iget v6, p0, Landroidx/constraintlayout/core/state/t$b;->k:F

    .line 92
    move v1, p1

    .line 93
    move v4, p5

    .line 94
    invoke-virtual/range {v0 .. v6}, Landroidx/constraintlayout/core/motion/utils/s;->c(FFFFFF)V

    .line 97
    return-void

    .line 98
    :cond_5
    move v1, p1

    .line 99
    iget-object p1, p0, Landroidx/constraintlayout/core/state/t$b;->c:Landroidx/constraintlayout/core/motion/utils/r;

    .line 101
    instance-of p2, p1, Landroidx/constraintlayout/core/motion/utils/p;

    .line 103
    if-eqz p2, :cond_6

    .line 105
    check-cast p1, Landroidx/constraintlayout/core/motion/utils/p;

    .line 107
    :goto_3
    move-object v0, p1

    .line 108
    goto :goto_4

    .line 109
    :cond_6
    new-instance p1, Landroidx/constraintlayout/core/motion/utils/p;

    .line 111
    invoke-direct {p1}, Landroidx/constraintlayout/core/motion/utils/p;-><init>()V

    .line 114
    iput-object p1, p0, Landroidx/constraintlayout/core/state/t$b;->c:Landroidx/constraintlayout/core/motion/utils/r;

    .line 116
    goto :goto_3

    .line 117
    :goto_4
    iget v2, p0, Landroidx/constraintlayout/core/state/t$b;->r:F

    .line 119
    iget v4, p0, Landroidx/constraintlayout/core/state/t$b;->n:F

    .line 121
    iget v5, p0, Landroidx/constraintlayout/core/state/t$b;->o:F

    .line 123
    iget v6, p0, Landroidx/constraintlayout/core/state/t$b;->p:F

    .line 125
    iget v7, p0, Landroidx/constraintlayout/core/state/t$b;->q:F

    .line 127
    iget v8, p0, Landroidx/constraintlayout/core/state/t$b;->s:I

    .line 129
    invoke-virtual/range {v0 .. v8}, Landroidx/constraintlayout/core/motion/utils/p;->e(FFFFFFFI)V

    .line 132
    return-void
.end method

.method b(FFF)F
    .locals 5

    .prologue
    .line 1
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 4
    move-result p3

    .line 5
    const/high16 v0, 0x3f000000    # 0.5f

    .line 7
    mul-float/2addr p3, v0

    .line 8
    mul-float/2addr p3, p2

    .line 9
    iget p2, p0, Landroidx/constraintlayout/core/state/t$b;->l:F

    .line 11
    div-float/2addr p3, p2

    .line 12
    add-float/2addr p3, p1

    .line 13
    iget p2, p0, Landroidx/constraintlayout/core/state/t$b;->m:I

    .line 15
    const/4 v1, 0x0

    .line 16
    const/high16 v2, 0x3f800000    # 1.0f

    .line 18
    packed-switch p2, :pswitch_data_0

    .line 21
    float-to-double p1, p3

    .line 22
    const-wide/high16 v3, 0x3fe0000000000000L    # 0.5

    .line 24
    cmpl-double p1, p1, v3

    .line 26
    if-lez p1, :cond_0

    .line 28
    return v2

    .line 29
    :cond_0
    :pswitch_0
    return v1

    .line 30
    :pswitch_1
    return v2

    .line 31
    :pswitch_2
    const p1, 0x3e4ccccd    # 0.2f

    .line 34
    cmpl-float p1, p3, p1

    .line 36
    if-lez p1, :cond_1

    .line 38
    const p1, 0x3f4ccccd    # 0.8f

    .line 41
    cmpg-float p1, p3, p1

    .line 43
    if-gez p1, :cond_1

    .line 45
    return p3

    .line 46
    :cond_1
    cmpl-float p1, p3, v0

    .line 48
    if-lez p1, :cond_2

    .line 50
    return v2

    .line 51
    :cond_2
    return v1

    .line 52
    :pswitch_3
    invoke-static {v2, p3}, Ljava/lang/Math;->min(FF)F

    .line 55
    move-result p1

    .line 56
    invoke-static {v1, p1}, Ljava/lang/Math;->max(FF)F

    .line 59
    move-result p1

    .line 60
    return p1

    .line 61
    :pswitch_4
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 63
    return p1

    .line 64
    :pswitch_5
    cmpg-float p1, p1, v1

    .line 66
    if-gtz p1, :cond_3

    .line 68
    return v1

    .line 69
    :cond_3
    return v2

    .line 70
    :pswitch_6
    cmpl-float p1, p1, v2

    .line 72
    if-ltz p1, :cond_4

    .line 74
    return v2

    .line 75
    :cond_4
    return v1

    .line 18
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method c()[F
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/t$b;->d0:[[F

    .line 3
    iget v1, p0, Landroidx/constraintlayout/core/state/t$b;->g:I

    .line 5
    aget-object v0, v0, v1

    .line 7
    return-object v0
.end method

.method d()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/t$b;->h:F

    .line 3
    return v0
.end method

.method e()[F
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/t$b;->C:[[F

    .line 3
    iget v1, p0, Landroidx/constraintlayout/core/state/t$b;->b:I

    .line 5
    aget-object v0, v0, v1

    .line 7
    return-object v0
.end method

.method public f(J)F
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/constraintlayout/core/state/t$b;->t:J

    .line 3
    sub-long/2addr p1, v0

    .line 4
    long-to-float p1, p1

    .line 5
    const p2, 0x3089705f    # 1.0E-9f

    .line 8
    mul-float/2addr p1, p2

    .line 9
    iget-object p2, p0, Landroidx/constraintlayout/core/state/t$b;->c:Landroidx/constraintlayout/core/motion/utils/r;

    .line 11
    invoke-interface {p2, p1}, Landroidx/constraintlayout/core/motion/utils/r;->getInterpolation(F)F

    .line 14
    move-result p1

    .line 15
    iget-object p2, p0, Landroidx/constraintlayout/core/state/t$b;->c:Landroidx/constraintlayout/core/motion/utils/r;

    .line 17
    invoke-interface {p2}, Landroidx/constraintlayout/core/motion/utils/r;->y()Z

    .line 20
    move-result p2

    .line 21
    if-eqz p2, :cond_0

    .line 23
    iget p1, p0, Landroidx/constraintlayout/core/state/t$b;->r:F

    .line 25
    :cond_0
    return p1
.end method

.method public g(F)Z
    .locals 2

    .prologue
    .line 1
    iget p1, p0, Landroidx/constraintlayout/core/state/t$b;->m:I

    .line 3
    const/4 v0, 0x3

    .line 4
    const/4 v1, 0x0

    .line 5
    if-ne p1, v0, :cond_0

    .line 7
    return v1

    .line 8
    :cond_0
    iget-object p1, p0, Landroidx/constraintlayout/core/state/t$b;->c:Landroidx/constraintlayout/core/motion/utils/r;

    .line 10
    if-eqz p1, :cond_1

    .line 12
    invoke-interface {p1}, Landroidx/constraintlayout/core/motion/utils/r;->y()Z

    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_1

    .line 18
    const/4 p1, 0x1

    .line 19
    return p1

    .line 20
    :cond_1
    return v1
.end method

.method public h()V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/t$b;->j:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    const-string v2, "velocity = "

    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    iget-object v2, p0, Landroidx/constraintlayout/core/state/t$b;->c:Landroidx/constraintlayout/core/motion/utils/r;

    .line 16
    invoke-interface {v2}, Landroidx/constraintlayout/core/motion/utils/r;->a()F

    .line 19
    move-result v2

    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 30
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 32
    new-instance v1, Ljava/lang/StringBuilder;

    .line 34
    const-string v2, "mMaxAcceleration = "

    .line 36
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    iget v2, p0, Landroidx/constraintlayout/core/state/t$b;->l:F

    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 51
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 53
    new-instance v1, Ljava/lang/StringBuilder;

    .line 55
    const-string v2, "mMaxVelocity = "

    .line 57
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    iget v2, p0, Landroidx/constraintlayout/core/state/t$b;->k:F

    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 65
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 72
    return-void

    .line 73
    :cond_0
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 75
    new-instance v1, Ljava/lang/StringBuilder;

    .line 77
    const-string v2, "mSpringMass          = "

    .line 79
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 82
    iget v2, p0, Landroidx/constraintlayout/core/state/t$b;->n:F

    .line 84
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 87
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 94
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 96
    new-instance v1, Ljava/lang/StringBuilder;

    .line 98
    const-string v2, "mSpringStiffness     = "

    .line 100
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    iget v2, p0, Landroidx/constraintlayout/core/state/t$b;->o:F

    .line 105
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 108
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 115
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 117
    new-instance v1, Ljava/lang/StringBuilder;

    .line 119
    const-string v2, "mSpringDamping       = "

    .line 121
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 124
    iget v2, p0, Landroidx/constraintlayout/core/state/t$b;->p:F

    .line 126
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 129
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 136
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 138
    new-instance v1, Ljava/lang/StringBuilder;

    .line 140
    const-string v2, "mSpringStopThreshold = "

    .line 142
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 145
    iget v2, p0, Landroidx/constraintlayout/core/state/t$b;->q:F

    .line 147
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 150
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    move-result-object v1

    .line 154
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 157
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 159
    new-instance v1, Ljava/lang/StringBuilder;

    .line 161
    const-string v2, "mSpringBoundary      = "

    .line 163
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 166
    iget v2, p0, Landroidx/constraintlayout/core/state/t$b;->s:I

    .line 168
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 171
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 174
    move-result-object v1

    .line 175
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 178
    return-void
.end method

.method i(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/state/t$b;->a:Ljava/lang/String;

    .line 3
    return-void
.end method

.method j(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/t$b;->b:I

    .line 3
    return-void
.end method

.method k(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/t$b;->j:I

    .line 3
    return-void
.end method

.method l(I)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/t$b;->g:I

    .line 3
    const/4 v0, 0x2

    .line 4
    if-ge p1, v0, :cond_0

    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    iput-boolean p1, p0, Landroidx/constraintlayout/core/state/t$b;->f:Z

    .line 11
    return-void
.end method

.method m(F)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/core/state/t$b;->h:F

    .line 10
    return-void
.end method

.method n(F)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/core/state/t$b;->i:F

    .line 10
    return-void
.end method

.method o(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/state/t$b;->e:Ljava/lang/String;

    .line 3
    return-void
.end method

.method p(F)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/core/state/t$b;->l:F

    .line 10
    return-void
.end method

.method q(F)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/core/state/t$b;->k:F

    .line 10
    return-void
.end method

.method r(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/t$b;->m:I

    .line 3
    return-void
.end method

.method s(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/state/t$b;->d:Ljava/lang/String;

    .line 3
    return-void
.end method

.method t(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/t$b;->s:I

    .line 3
    return-void
.end method

.method u(F)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/core/state/t$b;->p:F

    .line 10
    return-void
.end method

.method v(F)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/core/state/t$b;->n:F

    .line 10
    return-void
.end method

.method w(F)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/core/state/t$b;->o:F

    .line 10
    return-void
.end method

.method x(F)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/core/state/t$b;->q:F

    .line 10
    return-void
.end method
