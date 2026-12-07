.class public final enum Lnet/time4j/calendar/astro/g;
.super Ljava/lang/Enum;
.source "MoonPhase.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lnet/time4j/calendar/astro/g;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lnet/time4j/calendar/astro/g;

.field private static final FACTORS:[I

.field public static final enum FIRST_QUARTER:Lnet/time4j/calendar/astro/g;

.field public static final enum FULL_MOON:Lnet/time4j/calendar/astro/g;

.field public static final enum LAST_QUARTER:Lnet/time4j/calendar/astro/g;

.field private static final MEAN_SYNODIC_MONTH:D = 29.530588861

.field public static final enum NEW_MOON:Lnet/time4j/calendar/astro/g;

.field private static final V_FULL:[D

.field private static final V_NEW:[D

.field private static final V_QUARTER:[D

.field private static final W_NEW_FULL:[I

.field private static final W_QUARTER:[I

.field private static final X_NEW_FULL:[I

.field private static final X_QUARTER:[I

.field private static final Y_NEW_FULL:[I

.field private static final Y_QUARTER:[I

.field private static final ZERO_REF:Lnet/time4j/d0;

.field private static final Z_NEW_FULL:[I

.field private static final Z_QUARTER:[I


# instance fields
.field private final transient phase:I


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .prologue
    .line 1
    const/16 v0, 0x18

    .line 3
    new-instance v1, Lnet/time4j/calendar/astro/g;

    .line 5
    const-string v2, "NEW_MOON"

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v1, v2, v3, v3}, Lnet/time4j/calendar/astro/g;-><init>(Ljava/lang/String;II)V

    .line 11
    sput-object v1, Lnet/time4j/calendar/astro/g;->NEW_MOON:Lnet/time4j/calendar/astro/g;

    .line 13
    new-instance v2, Lnet/time4j/calendar/astro/g;

    .line 15
    const/4 v3, 0x1

    .line 16
    const/16 v4, 0x5a

    .line 18
    const-string v5, "FIRST_QUARTER"

    .line 20
    invoke-direct {v2, v5, v3, v4}, Lnet/time4j/calendar/astro/g;-><init>(Ljava/lang/String;II)V

    .line 23
    sput-object v2, Lnet/time4j/calendar/astro/g;->FIRST_QUARTER:Lnet/time4j/calendar/astro/g;

    .line 25
    new-instance v3, Lnet/time4j/calendar/astro/g;

    .line 27
    const/4 v4, 0x2

    .line 28
    const/16 v5, 0xb4

    .line 30
    const-string v6, "FULL_MOON"

    .line 32
    invoke-direct {v3, v6, v4, v5}, Lnet/time4j/calendar/astro/g;-><init>(Ljava/lang/String;II)V

    .line 35
    sput-object v3, Lnet/time4j/calendar/astro/g;->FULL_MOON:Lnet/time4j/calendar/astro/g;

    .line 37
    new-instance v4, Lnet/time4j/calendar/astro/g;

    .line 39
    const/4 v5, 0x3

    .line 40
    const/16 v6, 0x10e

    .line 42
    const-string v7, "LAST_QUARTER"

    .line 44
    invoke-direct {v4, v7, v5, v6}, Lnet/time4j/calendar/astro/g;-><init>(Ljava/lang/String;II)V

    .line 47
    sput-object v4, Lnet/time4j/calendar/astro/g;->LAST_QUARTER:Lnet/time4j/calendar/astro/g;

    .line 49
    filled-new-array {v1, v2, v3, v4}, [Lnet/time4j/calendar/astro/g;

    .line 52
    move-result-object v1

    .line 53
    sput-object v1, Lnet/time4j/calendar/astro/g;->$VALUES:[Lnet/time4j/calendar/astro/g;

    .line 55
    const/16 v1, 0x2710

    .line 57
    const v2, 0x186a0

    .line 60
    const/16 v3, 0x64

    .line 62
    const/16 v4, 0x3e8

    .line 64
    filled-new-array {v3, v4, v1, v2}, [I

    .line 67
    move-result-object v1

    .line 68
    sput-object v1, Lnet/time4j/calendar/astro/g;->FACTORS:[I

    .line 70
    const/16 v6, 0xd

    .line 72
    const/16 v7, 0x2a

    .line 74
    const/16 v2, 0x7d0

    .line 76
    const/4 v3, 0x1

    .line 77
    const/4 v4, 0x6

    .line 78
    const/16 v5, 0x12

    .line 80
    invoke-static/range {v2 .. v7}, Lnet/time4j/n0;->D0(IIIIII)Lnet/time4j/n0;

    .line 83
    move-result-object v1

    .line 84
    sget-object v2, Lnet/time4j/tz/p;->k:Lnet/time4j/tz/p;

    .line 86
    invoke-virtual {v1, v2}, Lnet/time4j/n0;->b0(Lnet/time4j/tz/p;)Lnet/time4j/d0;

    .line 89
    move-result-object v1

    .line 90
    sput-object v1, Lnet/time4j/calendar/astro/g;->ZERO_REF:Lnet/time4j/d0;

    .line 92
    new-array v1, v0, [I

    .line 94
    fill-array-data v1, :array_0

    .line 97
    sput-object v1, Lnet/time4j/calendar/astro/g;->W_NEW_FULL:[I

    .line 99
    new-array v1, v0, [I

    .line 101
    fill-array-data v1, :array_1

    .line 104
    sput-object v1, Lnet/time4j/calendar/astro/g;->W_QUARTER:[I

    .line 106
    new-array v1, v0, [I

    .line 108
    fill-array-data v1, :array_2

    .line 111
    sput-object v1, Lnet/time4j/calendar/astro/g;->X_NEW_FULL:[I

    .line 113
    new-array v1, v0, [I

    .line 115
    fill-array-data v1, :array_3

    .line 118
    sput-object v1, Lnet/time4j/calendar/astro/g;->X_QUARTER:[I

    .line 120
    new-array v1, v0, [I

    .line 122
    fill-array-data v1, :array_4

    .line 125
    sput-object v1, Lnet/time4j/calendar/astro/g;->Y_NEW_FULL:[I

    .line 127
    new-array v1, v0, [I

    .line 129
    fill-array-data v1, :array_5

    .line 132
    sput-object v1, Lnet/time4j/calendar/astro/g;->Y_QUARTER:[I

    .line 134
    new-array v1, v0, [I

    .line 136
    fill-array-data v1, :array_6

    .line 139
    sput-object v1, Lnet/time4j/calendar/astro/g;->Z_NEW_FULL:[I

    .line 141
    new-array v1, v0, [I

    .line 143
    fill-array-data v1, :array_7

    .line 146
    sput-object v1, Lnet/time4j/calendar/astro/g;->Z_QUARTER:[I

    .line 148
    new-array v1, v0, [D

    .line 150
    fill-array-data v1, :array_8

    .line 153
    sput-object v1, Lnet/time4j/calendar/astro/g;->V_NEW:[D

    .line 155
    new-array v1, v0, [D

    .line 157
    fill-array-data v1, :array_9

    .line 160
    sput-object v1, Lnet/time4j/calendar/astro/g;->V_FULL:[D

    .line 162
    new-array v0, v0, [D

    .line 164
    fill-array-data v0, :array_a

    .line 167
    sput-object v0, Lnet/time4j/calendar/astro/g;->V_QUARTER:[D

    .line 169
    return-void

    .line 94
    nop

    :array_0
    .array-data 4
        0x0
        0x1
        0x0
        0x0
        0x1
        0x1
        0x2
        0x0
        0x0
        0x1
        0x0
        0x1
        0x1
        0x1
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data

    .line 101
    :array_1
    .array-data 4
        0x0
        0x1
        0x1
        0x0
        0x0
        0x1
        0x2
        0x0
        0x0
        0x0
        0x1
        0x1
        0x1
        0x2
        0x1
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data

    .line 108
    :array_2
    .array-data 4
        0x0
        0x1
        0x0
        0x0
        -0x1
        0x1
        0x2
        0x0
        0x0
        0x1
        0x0
        0x1
        0x1
        -0x1
        0x2
        0x0
        0x3
        0x1
        0x0
        0x1
        -0x1
        -0x1
        0x1
        0x0
    .end array-data

    .line 115
    :array_3
    .array-data 4
        0x0
        0x1
        0x1
        0x0
        0x0
        -0x1
        0x2
        0x0
        0x0
        0x0
        -0x1
        0x1
        0x1
        0x2
        0x1
        -0x1
        0x0
        0x1
        -0x2
        0x1
        0x3
        0x0
        -0x1
        0x1
    .end array-data

    .line 122
    :array_4
    .array-data 4
        0x1
        0x0
        0x2
        0x0
        0x1
        0x1
        0x0
        0x1
        0x1
        0x2
        0x3
        0x0
        0x0
        0x2
        0x1
        0x2
        0x0
        0x1
        0x2
        0x1
        0x1
        0x1
        0x3
        0x4
    .end array-data

    .line 129
    :array_5
    .array-data 4
        0x1
        0x0
        0x1
        0x2
        0x0
        0x1
        0x0
        0x1
        0x1
        0x3
        0x2
        0x0
        0x0
        0x1
        0x2
        0x1
        0x2
        0x1
        0x1
        0x1
        0x0
        0x2
        0x1
        0x3
    .end array-data

    .line 136
    :array_6
    .array-data 4
        0x0
        0x0
        0x0
        0x2
        0x0
        0x0
        0x0
        -0x2
        0x2
        0x0
        0x0
        0x2
        -0x2
        0x0
        0x0
        -0x2
        0x0
        -0x2
        0x2
        0x2
        0x2
        -0x2
        0x0
        0x0
    .end array-data

    .line 143
    :array_7
    .array-data 4
        0x0
        0x0
        0x0
        0x0
        0x2
        0x0
        0x0
        -0x2
        0x2
        0x0
        0x0
        0x2
        -0x2
        0x0
        0x0
        -0x2
        0x2
        0x2
        0x0
        -0x2
        0x0
        -0x2
        0x2
        0x0
    .end array-data

    .line 150
    :array_8
    .array-data 8
        -0x4025f06f69446738L    # -0.4072
        0x3fc61187e7c06e1aL    # 0.17241
        0x3f907746887a8d65L    # 0.01608
        0x3f85475a31a4bdbaL    # 0.01039
        0x3f7e44fa05143bf7L    # 0.00739
        -0x408af251c193b3a7L    # -0.00514
        0x3f610a137f38c543L    # 0.00208
        -0x40add052934acaffL    # -0.00111
        -0x40bd527e5215768aL    # -5.7E-4
        0x3f42599ed7c6fbd2L    # 5.6E-4
        -0x40c47991bc558644L    # -4.2E-4
        0x3f3b866e43aa79bcL    # 4.2E-4
        0x3f38e757928e0c9eL    # 3.8E-4
        -0x40d08aefb2aae297L    # -2.4E-4
        -0x40eda6612839042eL    # -7.0E-5
        0x3f04f8b588e368f1L    # 4.0E-5
        0x3f04f8b588e368f1L    # 4.0E-5
        0x3eff75104d551d69L    # 3.0E-5
        0x3eff75104d551d69L    # 3.0E-5
        -0x41008aefb2aae297L    # -3.0E-5
        0x3eff75104d551d69L    # 3.0E-5
        -0x410b074a771c970fL    # -2.0E-5
        -0x410b074a771c970fL    # -2.0E-5
        0x3ef4f8b588e368f1L    # 2.0E-5
    .end array-data

    .line 157
    :array_9
    .array-data 8
        -0x402601cd5f99c38bL    # -0.40614
        0x3fc62584f4c6e6daL    # 0.17302
        0x3f90870110a137f4L    # 0.01614
        0x3f855c52e72da123L    # 0.01043
        0x3f7e108c3f3e0371L    # 0.00734
        -0x408ae7d566cf41f2L    # -0.00515
        0x3f611f0c34c1a8acL    # 0.00209
        -0x40add052934acaffL    # -0.00111
        -0x40bd527e5215768aL    # -5.7E-4
        0x3f42599ed7c6fbd2L    # 5.6E-4
        -0x40c47991bc558644L    # -4.2E-4
        0x3f3b866e43aa79bcL    # 4.2E-4
        0x3f38e757928e0c9eL    # 3.8E-4
        -0x40d08aefb2aae297L    # -2.4E-4
        -0x40eda6612839042eL    # -7.0E-5
        0x3f04f8b588e368f1L    # 4.0E-5
        0x3f04f8b588e368f1L    # 4.0E-5
        0x3eff75104d551d69L    # 3.0E-5
        0x3eff75104d551d69L    # 3.0E-5
        -0x41008aefb2aae297L    # -3.0E-5
        0x3eff75104d551d69L    # 3.0E-5
        -0x410b074a771c970fL    # -2.0E-5
        -0x410b074a771c970fL    # -2.0E-5
        0x3ef4f8b588e368f1L    # 2.0E-5
    .end array-data

    .line 164
    :array_a
    .array-data 8
        -0x401be757928e0c9eL    # -0.62801
        0x3fc5faebc408d8edL    # 0.17172
        -0x4077c5ac471b4784L    # -0.01183
        0x3f81a75cd0bb6ed6L    # 0.00862
        0x3f807746887a8d65L    # 0.00804
        0x3f729888f861a60dL    # 0.00454
        0x3f60b630a91537a0L    # 0.00204
        -0x40a28240b780346eL    # -0.0018
        -0x40b90ff972474539L    # -7.0E-4
        -0x40c5c91d14e3bcd3L    # -4.0E-4
        -0x40c9b7bf1e8e6080L    # -3.4E-4
        0x3f34f8b588e368f1L    # 3.2E-4
        0x3f34f8b588e368f1L    # 3.2E-4
        -0x40cda6612839042eL    # -2.8E-4
        0x3f31b1d92b7fe08bL    # 2.7E-4
        -0x40f5c91d14e3bcd3L    # -5.0E-5
        0x3f04f8b588e368f1L    # 4.0E-5
        -0x40fb074a771c970fL    # -4.0E-5
        0x3f04f8b588e368f1L    # 4.0E-5
        0x3eff75104d551d69L    # 3.0E-5
        0x3eff75104d551d69L    # 3.0E-5
        0x3ef4f8b588e368f1L    # 2.0E-5
        0x3ef4f8b588e368f1L    # 2.0E-5
        -0x410b074a771c970fL    # -2.0E-5
    .end array-data
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput p3, p0, Lnet/time4j/calendar/astro/g;->phase:I

    .line 6
    return-void
.end method

.method private static e(DDDD)D
    .locals 4

    .prologue
    .line 1
    const-wide v0, 0x3f38e757928e0c9eL    # 3.8E-4

    .line 6
    mul-double/2addr p0, v0

    .line 7
    invoke-static {p2, p3}, Lnet/time4j/calendar/astro/g;->f(D)D

    .line 10
    move-result-wide v0

    .line 11
    mul-double/2addr p0, v0

    .line 12
    const-wide v0, 0x3f691148fd9fd36fL    # 0.00306

    .line 17
    sub-double/2addr v0, p0

    .line 18
    const-wide p0, 0x3f310a137f38c543L    # 2.6E-4

    .line 23
    invoke-static {p4, p5}, Lnet/time4j/calendar/astro/g;->f(D)D

    .line 26
    move-result-wide v2

    .line 27
    mul-double/2addr v2, p0

    .line 28
    add-double/2addr v2, v0

    .line 29
    sub-double p0, p4, p2

    .line 31
    invoke-static {p0, p1}, Lnet/time4j/calendar/astro/g;->f(D)D

    .line 34
    move-result-wide p0

    .line 35
    const-wide v0, 0x3ef4f8b588e368f1L    # 2.0E-5

    .line 40
    mul-double/2addr p0, v0

    .line 41
    sub-double/2addr v2, p0

    .line 42
    add-double/2addr p4, p2

    .line 43
    invoke-static {p4, p5}, Lnet/time4j/calendar/astro/g;->f(D)D

    .line 46
    move-result-wide p0

    .line 47
    mul-double/2addr p0, v0

    .line 48
    add-double/2addr p0, v2

    .line 49
    const-wide/high16 p2, 0x4000000000000000L    # 2.0

    .line 51
    mul-double/2addr p6, p2

    .line 52
    invoke-static {p6, p7}, Lnet/time4j/calendar/astro/g;->f(D)D

    .line 55
    move-result-wide p2

    .line 56
    mul-double/2addr p2, v0

    .line 57
    add-double/2addr p2, p0

    .line 58
    return-wide p2
.end method

.method private static f(D)D
    .locals 2

    .prologue
    .line 1
    const-wide v0, 0x400921fb54442d18L    # Math.PI

    .line 6
    mul-double/2addr p0, v0

    .line 7
    const-wide v0, 0x4066800000000000L    # 180.0

    .line 12
    div-double/2addr p0, v0

    .line 13
    invoke-static {p0, p1}, Ljava/lang/Math;->cos(D)D

    .line 16
    move-result-wide p0

    .line 17
    return-wide p0
.end method

.method private g(Lnet/time4j/d0;)I
    .locals 6

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/astro/g;->ZERO_REF:Lnet/time4j/d0;

    .line 3
    sget-object v1, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 5
    invoke-virtual {v0, p1, v1}, Lnet/time4j/engine/m0;->U(Lnet/time4j/engine/m0;Ljava/lang/Object;)J

    .line 8
    move-result-wide v0

    .line 9
    long-to-double v0, v0

    .line 10
    const-wide v2, 0x403d87d4abed9decL    # 29.530588861

    .line 15
    div-double/2addr v0, v2

    .line 16
    iget p1, p0, Lnet/time4j/calendar/astro/g;->phase:I

    .line 18
    int-to-double v2, p1

    .line 19
    const-wide v4, 0x4076800000000000L    # 360.0

    .line 24
    div-double/2addr v2, v4

    .line 25
    sub-double/2addr v0, v2

    .line 26
    invoke-static {v0, v1}, Ljava/lang/Math;->round(D)J

    .line 29
    move-result-wide v0

    .line 30
    invoke-static {v0, v1}, Lnet/time4j/base/c;->g(J)I

    .line 33
    move-result p1

    .line 34
    return p1
.end method

.method public static h(Lnet/time4j/d0;)D
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Lnet/time4j/calendar/astro/g;->i(Lnet/time4j/d0;I)D

    .line 5
    move-result-wide v0

    .line 6
    return-wide v0
.end method

.method public static i(Lnet/time4j/d0;I)D
    .locals 14

    .prologue
    .line 1
    invoke-static {p0}, Lnet/time4j/calendar/astro/e;->k(Lnet/time4j/d0;)Lnet/time4j/calendar/astro/e;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lnet/time4j/calendar/astro/e;->b()D

    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, Lnet/time4j/calendar/astro/h;->m(D)D

    .line 12
    move-result-wide v2

    .line 13
    invoke-static {v0, v1}, Lnet/time4j/calendar/astro/h;->k(D)D

    .line 16
    move-result-wide v4

    .line 17
    invoke-static {v0, v1}, Lnet/time4j/calendar/astro/h;->j(D)D

    .line 20
    move-result-wide v0

    .line 21
    const-wide v6, 0x4066800000000000L    # 180.0

    .line 26
    sub-double/2addr v6, v2

    .line 27
    const-wide v8, 0x401927ef9db22d0eL    # 6.289

    .line 32
    invoke-static {v0, v1}, Lnet/time4j/calendar/astro/g;->m(D)D

    .line 35
    move-result-wide v10

    .line 36
    mul-double/2addr v10, v8

    .line 37
    sub-double/2addr v6, v10

    .line 38
    const-wide v8, 0x4000cccccccccccdL    # 2.1

    .line 43
    invoke-static {v4, v5}, Lnet/time4j/calendar/astro/g;->m(D)D

    .line 46
    move-result-wide v4

    .line 47
    mul-double/2addr v4, v8

    .line 48
    add-double/2addr v4, v6

    .line 49
    const-wide/high16 v6, 0x4000000000000000L    # 2.0

    .line 51
    mul-double v8, v2, v6

    .line 53
    sub-double v10, v8, v0

    .line 55
    invoke-static {v10, v11}, Lnet/time4j/calendar/astro/g;->m(D)D

    .line 58
    move-result-wide v10

    .line 59
    const-wide v12, 0x3ff4624dd2f1a9fcL    # 1.274

    .line 64
    mul-double/2addr v10, v12

    .line 65
    sub-double/2addr v4, v10

    .line 66
    const-wide v10, 0x3fe50e5604189375L    # 0.658

    .line 71
    invoke-static {v8, v9}, Lnet/time4j/calendar/astro/g;->m(D)D

    .line 74
    move-result-wide v8

    .line 75
    mul-double/2addr v8, v10

    .line 76
    sub-double/2addr v4, v8

    .line 77
    mul-double/2addr v0, v6

    .line 78
    invoke-static {v0, v1}, Lnet/time4j/calendar/astro/g;->m(D)D

    .line 81
    move-result-wide v0

    .line 82
    const-wide v8, 0x3fcb645a1cac0831L    # 0.214

    .line 87
    mul-double/2addr v0, v8

    .line 88
    sub-double/2addr v4, v0

    .line 89
    const-wide v0, 0x3fbc28f5c28f5c29L    # 0.11

    .line 94
    invoke-static {v2, v3}, Lnet/time4j/calendar/astro/g;->m(D)D

    .line 97
    move-result-wide v2

    .line 98
    mul-double/2addr v2, v0

    .line 99
    sub-double/2addr v4, v2

    .line 100
    invoke-static {v4, v5}, Lnet/time4j/calendar/astro/g;->f(D)D

    .line 103
    move-result-wide v0

    .line 104
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 106
    add-double/2addr v0, v2

    .line 107
    div-double/2addr v0, v6

    .line 108
    sget-object p0, Lnet/time4j/calendar/astro/g;->FACTORS:[I

    .line 110
    aget p0, p0, p1

    .line 112
    int-to-double p0, p0

    .line 113
    mul-double/2addr v0, p0

    .line 114
    sub-double v4, p0, v0

    .line 116
    const-wide/high16 v6, 0x3fe0000000000000L    # 0.5

    .line 118
    cmpg-double v4, v4, v6

    .line 120
    if-gtz v4, :cond_0

    .line 122
    return-wide v2

    .line 123
    :cond_0
    invoke-static {v0, v1}, Ljava/lang/Math;->floor(D)D

    .line 126
    move-result-wide v0

    .line 127
    div-double/2addr v0, p0

    .line 128
    return-wide v0
.end method

.method public static j()I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x305b

    .line 3
    return v0
.end method

.method public static k()I
    .locals 1

    .prologue
    .line 1
    const v0, -0xc141

    .line 4
    return v0
.end method

.method private l(DDDD)D
    .locals 14

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/astro/g;->NEW_MOON:Lnet/time4j/calendar/astro/g;

    .line 3
    if-ne p0, v0, :cond_0

    .line 5
    sget-object v1, Lnet/time4j/calendar/astro/g;->V_NEW:[D

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v1, Lnet/time4j/calendar/astro/g;->FULL_MOON:Lnet/time4j/calendar/astro/g;

    .line 10
    if-ne p0, v1, :cond_1

    .line 12
    sget-object v1, Lnet/time4j/calendar/astro/g;->V_FULL:[D

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    sget-object v1, Lnet/time4j/calendar/astro/g;->V_QUARTER:[D

    .line 17
    :goto_0
    if-eq p0, v0, :cond_3

    .line 19
    sget-object v2, Lnet/time4j/calendar/astro/g;->FULL_MOON:Lnet/time4j/calendar/astro/g;

    .line 21
    if-ne p0, v2, :cond_2

    .line 23
    goto :goto_1

    .line 24
    :cond_2
    sget-object v2, Lnet/time4j/calendar/astro/g;->W_QUARTER:[I

    .line 26
    goto :goto_2

    .line 27
    :cond_3
    :goto_1
    sget-object v2, Lnet/time4j/calendar/astro/g;->W_NEW_FULL:[I

    .line 29
    :goto_2
    if-eq p0, v0, :cond_5

    .line 31
    sget-object v3, Lnet/time4j/calendar/astro/g;->FULL_MOON:Lnet/time4j/calendar/astro/g;

    .line 33
    if-ne p0, v3, :cond_4

    .line 35
    goto :goto_3

    .line 36
    :cond_4
    sget-object v3, Lnet/time4j/calendar/astro/g;->X_QUARTER:[I

    .line 38
    goto :goto_4

    .line 39
    :cond_5
    :goto_3
    sget-object v3, Lnet/time4j/calendar/astro/g;->X_NEW_FULL:[I

    .line 41
    :goto_4
    if-eq p0, v0, :cond_7

    .line 43
    sget-object v4, Lnet/time4j/calendar/astro/g;->FULL_MOON:Lnet/time4j/calendar/astro/g;

    .line 45
    if-ne p0, v4, :cond_6

    .line 47
    goto :goto_5

    .line 48
    :cond_6
    sget-object v4, Lnet/time4j/calendar/astro/g;->Y_QUARTER:[I

    .line 50
    goto :goto_6

    .line 51
    :cond_7
    :goto_5
    sget-object v4, Lnet/time4j/calendar/astro/g;->Y_NEW_FULL:[I

    .line 53
    :goto_6
    if-eq p0, v0, :cond_9

    .line 55
    sget-object v0, Lnet/time4j/calendar/astro/g;->FULL_MOON:Lnet/time4j/calendar/astro/g;

    .line 57
    if-ne p0, v0, :cond_8

    .line 59
    goto :goto_7

    .line 60
    :cond_8
    sget-object v0, Lnet/time4j/calendar/astro/g;->Z_QUARTER:[I

    .line 62
    goto :goto_8

    .line 63
    :cond_9
    :goto_7
    sget-object v0, Lnet/time4j/calendar/astro/g;->Z_NEW_FULL:[I

    .line 65
    :goto_8
    const-wide/16 v5, 0x0

    .line 67
    const/16 v7, 0x17

    .line 69
    :goto_9
    if-ltz v7, :cond_c

    .line 71
    aget-wide v8, v1, v7

    .line 73
    aget v10, v2, v7

    .line 75
    const/4 v11, 0x1

    .line 76
    if-ne v10, v11, :cond_a

    .line 78
    :goto_a
    mul-double/2addr v8, p1

    .line 79
    goto :goto_b

    .line 80
    :cond_a
    const/4 v11, 0x2

    .line 81
    if-ne v10, v11, :cond_b

    .line 83
    mul-double/2addr v8, p1

    .line 84
    goto :goto_a

    .line 85
    :cond_b
    :goto_b
    aget v10, v3, v7

    .line 87
    int-to-double v10, v10

    .line 88
    mul-double v10, v10, p3

    .line 90
    aget v12, v4, v7

    .line 92
    int-to-double v12, v12

    .line 93
    mul-double v12, v12, p5

    .line 95
    add-double/2addr v12, v10

    .line 96
    aget v10, v0, v7

    .line 98
    int-to-double v10, v10

    .line 99
    mul-double v10, v10, p7

    .line 101
    add-double/2addr v10, v12

    .line 102
    invoke-static {v10, v11}, Lnet/time4j/calendar/astro/g;->m(D)D

    .line 105
    move-result-wide v10

    .line 106
    mul-double/2addr v8, v10

    .line 107
    add-double/2addr v5, v8

    .line 108
    add-int/lit8 v7, v7, -0x1

    .line 110
    goto :goto_9

    .line 111
    :cond_c
    return-wide v5
.end method

.method private static m(D)D
    .locals 2

    .prologue
    .line 1
    const-wide v0, 0x400921fb54442d18L    # Math.PI

    .line 6
    mul-double/2addr p0, v0

    .line 7
    const-wide v0, 0x4066800000000000L    # 180.0

    .line 12
    div-double/2addr p0, v0

    .line 13
    invoke-static {p0, p1}, Ljava/lang/Math;->sin(D)D

    .line 16
    move-result-wide p0

    .line 17
    return-wide p0
.end method

.method public static valueOf(Ljava/lang/String;)Lnet/time4j/calendar/astro/g;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnet/time4j/calendar/astro/g;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lnet/time4j/calendar/astro/g;

    .line 9
    return-object p0
.end method

.method public static values()[Lnet/time4j/calendar/astro/g;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/astro/g;->$VALUES:[Lnet/time4j/calendar/astro/g;

    .line 3
    invoke-virtual {v0}, [Lnet/time4j/calendar/astro/g;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnet/time4j/calendar/astro/g;

    .line 9
    return-object v0
.end method


# virtual methods
.method public a(Lnet/time4j/d0;)Lnet/time4j/d0;
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lnet/time4j/calendar/astro/g;->g(Lnet/time4j/d0;)I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Lnet/time4j/calendar/astro/g;->b(I)Lnet/time4j/d0;

    .line 8
    move-result-object v1

    .line 9
    move v2, v0

    .line 10
    :goto_0
    invoke-virtual {v1, p1}, Lnet/time4j/d0;->P0(Lnet/time4j/scale/g;)Z

    .line 13
    move-result v3

    .line 14
    if-nez v3, :cond_0

    .line 16
    add-int/lit8 v2, v2, 0x1

    .line 18
    invoke-virtual {p0, v2}, Lnet/time4j/calendar/astro/g;->b(I)Lnet/time4j/d0;

    .line 21
    move-result-object v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    if-gt v2, v0, :cond_1

    .line 25
    :goto_1
    add-int/lit8 v2, v2, -0x1

    .line 27
    invoke-virtual {p0, v2}, Lnet/time4j/calendar/astro/g;->b(I)Lnet/time4j/d0;

    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0, p1}, Lnet/time4j/d0;->P0(Lnet/time4j/scale/g;)Z

    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_1

    .line 37
    move-object v1, v0

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    return-object v1
.end method

.method public b(I)Lnet/time4j/d0;
    .locals 37

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const/4 v10, 0x1

    .line 4
    const/4 v11, 0x0

    .line 5
    const/16 v12, 0x1c

    .line 7
    move/from16 v1, p1

    .line 9
    int-to-double v1, v1

    .line 10
    iget v3, v0, Lnet/time4j/calendar/astro/g;->phase:I

    .line 12
    int-to-double v3, v3

    .line 13
    const-wide v5, 0x4076800000000000L    # 360.0

    .line 18
    div-double/2addr v3, v5

    .line 19
    add-double v13, v3, v1

    .line 21
    const-wide v1, 0x4093536666666666L    # 1236.85

    .line 26
    div-double v1, v13, v1

    .line 28
    mul-double v15, v1, v1

    .line 30
    const-wide v3, 0x403d87d4abed9decL    # 29.530588861

    .line 35
    mul-double/2addr v3, v13

    .line 36
    const-wide v5, 0x4142b42f0c801f75L    # 2451550.09766

    .line 41
    add-double/2addr v3, v5

    .line 42
    const-wide v5, 0x3e091525dd2e76baL    # 7.3E-10

    .line 47
    mul-double/2addr v5, v1

    .line 48
    const-wide v7, -0x417bde0a0bf27c8aL    # -1.5E-7

    .line 53
    add-double/2addr v5, v7

    .line 54
    mul-double/2addr v5, v1

    .line 55
    const-wide v7, 0x3f243bcc33f5a5dfL    # 1.5437E-4

    .line 60
    add-double/2addr v5, v7

    .line 61
    mul-double/2addr v5, v15

    .line 62
    add-double/2addr v5, v3

    .line 63
    const-wide v3, 0x3ff90524e2b87176L    # 1.56375588

    .line 68
    mul-double/2addr v3, v13

    .line 69
    const-wide v7, 0x405f31930be0ded3L    # 124.7746

    .line 74
    sub-double/2addr v7, v3

    .line 75
    const-wide v3, 0x3ec20916fff6c5c5L    # 2.15E-6

    .line 80
    mul-double/2addr v3, v1

    .line 81
    const-wide v17, 0x3f60ef3b8c9e0894L    # 0.0020672

    .line 86
    add-double v3, v3, v17

    .line 88
    mul-double/2addr v3, v15

    .line 89
    add-double/2addr v3, v7

    .line 90
    invoke-static {v3, v4}, Ljava/lang/Math;->toRadians(D)D

    .line 93
    move-result-wide v3

    .line 94
    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    .line 97
    move-result-wide v3

    .line 98
    const-wide v7, 0x3f264840e1719f80L    # 1.7E-4

    .line 103
    mul-double/2addr v3, v7

    .line 104
    sub-double v17, v5, v3

    .line 106
    const-wide v3, 0x3edf09b082ea2aacL    # 7.4E-6

    .line 111
    mul-double/2addr v3, v1

    .line 112
    const-wide v5, 0x3f649c6f36ef8056L    # 0.002516

    .line 117
    add-double/2addr v3, v5

    .line 118
    mul-double/2addr v3, v1

    .line 119
    const-wide/high16 v5, 0x3ff0000000000000L    # 1.0

    .line 121
    sub-double v19, v5, v3

    .line 123
    const-wide v3, 0x403d1af8a81cea1cL    # 29.1053567

    .line 128
    mul-double/2addr v3, v13

    .line 129
    const-wide v5, 0x40046d5cfaacd9e8L    # 2.5534

    .line 134
    add-double/2addr v3, v5

    .line 135
    const-wide v5, 0x3e7d87247702c0d0L    # 1.1E-7

    .line 140
    mul-double/2addr v5, v1

    .line 141
    const-wide v7, 0x3eb77cf44765195fL    # 1.4E-6

    .line 146
    add-double/2addr v5, v7

    .line 147
    mul-double/2addr v5, v15

    .line 148
    sub-double v21, v3, v5

    .line 150
    const-wide v3, 0x40781d122aba68c7L    # 385.81693528

    .line 155
    mul-double/2addr v3, v13

    .line 156
    const-wide v5, 0x4069320ebedfa440L    # 201.5643

    .line 161
    add-double/2addr v3, v5

    .line 162
    const-wide v5, 0x3e6f237594c664eeL    # 5.8E-8

    .line 167
    mul-double/2addr v5, v1

    .line 168
    const-wide v7, 0x3ee9f6763e75b188L    # 1.238E-5

    .line 173
    sub-double/2addr v7, v5

    .line 174
    mul-double/2addr v7, v1

    .line 175
    const-wide v5, 0x3f860865294f84a3L    # 0.0107582

    .line 180
    add-double/2addr v7, v5

    .line 181
    mul-double/2addr v7, v15

    .line 182
    add-double v23, v7, v3

    .line 184
    const-wide v3, 0x40786aba612f9acdL    # 390.67050284

    .line 189
    mul-double/2addr v3, v13

    .line 190
    const-wide v5, 0x406416bedfa43fe6L    # 160.7108

    .line 195
    add-double/2addr v3, v5

    .line 196
    const-wide v5, 0x3e479f505f35670cL    # 1.1E-8

    .line 201
    mul-double/2addr v5, v1

    .line 202
    const-wide v7, -0x413cf5364d6ef3a9L    # -2.27E-6

    .line 207
    add-double/2addr v5, v7

    .line 208
    mul-double/2addr v5, v1

    .line 209
    const-wide v1, -0x40a5979eed9670f0L    # -0.0016118

    .line 214
    add-double/2addr v5, v1

    .line 215
    mul-double/2addr v5, v15

    .line 216
    add-double v25, v5, v3

    .line 218
    move-wide/from16 v1, v19

    .line 220
    move-wide/from16 v3, v21

    .line 222
    move-wide/from16 v5, v23

    .line 224
    move-wide/from16 v7, v25

    .line 226
    invoke-direct/range {v0 .. v8}, Lnet/time4j/calendar/astro/g;->l(DDDD)D

    .line 229
    move-result-wide v19

    .line 230
    add-double v17, v17, v19

    .line 232
    sget-object v3, Lnet/time4j/calendar/astro/g;->FIRST_QUARTER:Lnet/time4j/calendar/astro/g;

    .line 234
    if-ne v0, v3, :cond_0

    .line 236
    move-wide/from16 v19, v1

    .line 238
    invoke-static/range {v19 .. v26}, Lnet/time4j/calendar/astro/g;->e(DDDD)D

    .line 241
    move-result-wide v1

    .line 242
    add-double v17, v17, v1

    .line 244
    goto :goto_0

    .line 245
    :cond_0
    sget-object v3, Lnet/time4j/calendar/astro/g;->LAST_QUARTER:Lnet/time4j/calendar/astro/g;

    .line 247
    if-ne v0, v3, :cond_1

    .line 249
    move-wide/from16 v19, v1

    .line 251
    invoke-static/range {v19 .. v26}, Lnet/time4j/calendar/astro/g;->e(DDDD)D

    .line 254
    move-result-wide v1

    .line 255
    sub-double v17, v17, v1

    .line 257
    :cond_1
    :goto_0
    const-wide v1, 0x3fbb7f1737542a24L    # 0.107408

    .line 262
    mul-double/2addr v1, v13

    .line 263
    const-wide v3, 0x4072bc51eb851eb8L    # 299.77

    .line 268
    add-double/2addr v1, v3

    .line 269
    const-wide v3, 0x3f82c94b380cb6c8L    # 0.009173

    .line 274
    mul-double/2addr v15, v3

    .line 275
    sub-double/2addr v1, v15

    .line 276
    const-wide v3, 0x3f90b673c4f3ba77L    # 0.016321

    .line 281
    mul-double/2addr v3, v13

    .line 282
    const-wide v5, 0x406f7c28f5c28f5cL    # 251.88

    .line 287
    add-double/2addr v3, v5

    .line 288
    const-wide v5, 0x403aa6e2003ab863L    # 26.651886

    .line 293
    mul-double/2addr v5, v13

    .line 294
    const-wide v7, 0x406f7a8f5c28f5c3L    # 251.83

    .line 299
    add-double/2addr v5, v7

    .line 300
    const-wide v7, 0x404234cc144028e5L    # 36.412478

    .line 305
    mul-double/2addr v7, v13

    .line 306
    const-wide v15, 0x4075d6b851eb851fL    # 349.42

    .line 311
    add-double/2addr v7, v15

    .line 312
    const-wide v15, 0x403234cc144028e5L    # 18.206239

    .line 317
    mul-double/2addr v15, v13

    .line 318
    const-wide v19, 0x40552a3d70a3d70aL    # 84.66

    .line 323
    add-double v15, v15, v19

    .line 325
    const-wide v19, 0x404aa6e1f7d73c92L    # 53.303771

    .line 330
    mul-double v19, v19, v13

    .line 332
    const-wide v21, 0x4061b7ae147ae148L    # 141.74

    .line 337
    add-double v19, v19, v21

    .line 339
    const-wide v21, 0x4003a13e3e29307bL    # 2.453732

    .line 344
    mul-double v21, v21, v13

    .line 346
    const-wide v23, 0x4069e47ae147ae14L    # 207.14

    .line 351
    add-double v21, v21, v23

    .line 353
    const-wide v23, 0x401d3a398201cd60L    # 7.30686

    .line 358
    mul-double v23, v23, v13

    .line 360
    const-wide v25, 0x40635ae147ae147bL    # 154.84

    .line 365
    add-double v23, v23, v25

    .line 367
    const-wide v25, 0x403b42e08f217093L    # 27.261239

    .line 372
    mul-double v25, v25, v13

    .line 374
    const-wide v27, 0x4041428f5c28f5c3L    # 34.52

    .line 379
    add-double v25, v25, v27

    .line 381
    const-wide v27, 0x3fbf2fdb8fde2ef5L    # 0.121824

    .line 386
    mul-double v27, v27, v13

    .line 388
    const-wide v29, 0x4069e6147ae147aeL    # 207.19

    .line 393
    add-double v27, v27, v29

    .line 395
    const-wide v29, 0x3ffd82938de6ddf0L    # 1.844379

    .line 400
    mul-double v29, v29, v13

    .line 402
    const-wide v31, 0x40723570a3d70a3dL    # 291.34

    .line 407
    add-double v29, v29, v31

    .line 409
    const-wide v31, 0x403832ba38759253L    # 24.198154

    .line 414
    mul-double v31, v31, v13

    .line 416
    const-wide v33, 0x4064370a3d70a3d7L    # 161.72

    .line 421
    add-double v31, v31, v33

    .line 423
    const-wide v33, 0x4039835a74c09c3dL    # 25.513099

    .line 428
    mul-double v33, v33, v13

    .line 430
    const-wide v35, 0x406df1eb851eb852L    # 239.56

    .line 435
    add-double v33, v33, v35

    .line 437
    const-wide v35, 0x400cbd7a13c254a4L    # 3.592518

    .line 442
    mul-double v13, v13, v35

    .line 444
    const-wide v35, 0x4074b8cccccccccdL    # 331.55

    .line 449
    add-double v13, v13, v35

    .line 451
    const/16 v35, 0x2

    .line 453
    new-array v9, v12, [D

    .line 455
    aput-wide v1, v9, v11

    .line 457
    const-wide v1, 0x3f354c985f06f694L    # 3.25E-4

    .line 462
    aput-wide v1, v9, v10

    .line 464
    aput-wide v3, v9, v35

    .line 466
    const-wide v1, 0x3f25a07b352a8438L    # 1.65E-4

    .line 471
    const/4 v3, 0x3

    .line 472
    aput-wide v1, v9, v3

    .line 474
    const/4 v1, 0x4

    .line 475
    aput-wide v5, v9, v1

    .line 477
    const-wide v1, 0x3f257eed45e9185dL    # 1.64E-4

    .line 482
    const/4 v3, 0x5

    .line 483
    aput-wide v1, v9, v3

    .line 485
    const/4 v1, 0x6

    .line 486
    aput-wide v7, v9, v1

    .line 488
    const-wide v1, 0x3f2083dbc23315d7L    # 1.26E-4

    .line 493
    const/4 v3, 0x7

    .line 494
    aput-wide v1, v9, v3

    .line 496
    const/16 v1, 0x8

    .line 498
    aput-wide v15, v9, v1

    .line 500
    const-wide v1, 0x3f1cd5f99c38b04bL    # 1.1E-4

    .line 505
    const/16 v3, 0x9

    .line 507
    aput-wide v1, v9, v3

    .line 509
    const/16 v1, 0xa

    .line 511
    aput-wide v19, v9, v1

    .line 513
    const-wide v1, 0x3f1040bfe3b03e21L    # 6.2E-5

    .line 518
    const/16 v3, 0xb

    .line 520
    aput-wide v1, v9, v3

    .line 522
    const/16 v1, 0xc

    .line 524
    aput-wide v21, v9, v1

    .line 526
    const-wide v1, 0x3f0f75104d551d69L    # 6.0E-5

    .line 531
    const/16 v3, 0xd

    .line 533
    aput-wide v1, v9, v3

    .line 535
    const/16 v1, 0xe

    .line 537
    aput-wide v23, v9, v1

    .line 539
    const-wide v1, 0x3f0d5c31593e5fb7L    # 5.6E-5

    .line 544
    const/16 v3, 0xf

    .line 546
    aput-wide v1, v9, v3

    .line 548
    const/16 v1, 0x10

    .line 550
    aput-wide v25, v9, v1

    .line 552
    const-wide v1, 0x3f08a43bb40b34e7L    # 4.7E-5

    .line 557
    const/16 v3, 0x11

    .line 559
    aput-wide v1, v9, v3

    .line 561
    const/16 v1, 0x12

    .line 563
    aput-wide v27, v9, v1

    .line 565
    const-wide v1, 0x3f06052502eec7c9L    # 4.2E-5

    .line 570
    const/16 v3, 0x13

    .line 572
    aput-wide v1, v9, v3

    .line 574
    const/16 v1, 0x14

    .line 576
    aput-wide v29, v9, v1

    .line 578
    const-wide v1, 0x3f04f8b588e368f1L    # 4.0E-5

    .line 583
    const/16 v3, 0x15

    .line 585
    aput-wide v1, v9, v3

    .line 587
    const/16 v1, 0x16

    .line 589
    aput-wide v31, v9, v1

    .line 591
    const-wide v1, 0x3f03660e51d25aabL    # 3.7E-5

    .line 596
    const/16 v3, 0x17

    .line 598
    aput-wide v1, v9, v3

    .line 600
    const/16 v1, 0x18

    .line 602
    aput-wide v33, v9, v1

    .line 604
    const-wide v1, 0x3f02599ed7c6fbd2L    # 3.5E-5

    .line 609
    const/16 v3, 0x19

    .line 611
    aput-wide v1, v9, v3

    .line 613
    const/16 v1, 0x1a

    .line 615
    aput-wide v13, v9, v1

    .line 617
    const-wide v1, 0x3ef81e03f705857bL    # 2.3E-5

    .line 622
    const/16 v3, 0x1b

    .line 624
    aput-wide v1, v9, v3

    .line 626
    :goto_1
    if-ge v11, v12, :cond_2

    .line 628
    add-int/lit8 v1, v11, 0x1

    .line 630
    aget-wide v1, v9, v1

    .line 632
    aget-wide v3, v9, v11

    .line 634
    invoke-static {v3, v4}, Ljava/lang/Math;->toRadians(D)D

    .line 637
    move-result-wide v3

    .line 638
    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    .line 641
    move-result-wide v3

    .line 642
    mul-double/2addr v3, v1

    .line 643
    add-double v17, v3, v17

    .line 645
    add-int/lit8 v11, v11, 0x2

    .line 647
    goto :goto_1

    .line 648
    :cond_2
    invoke-static/range {v17 .. v18}, Lnet/time4j/calendar/astro/e;->j(D)Lnet/time4j/calendar/astro/e;

    .line 651
    move-result-object v1

    .line 652
    invoke-virtual {v1}, Lnet/time4j/calendar/astro/e;->s()Lnet/time4j/d0;

    .line 655
    move-result-object v1

    .line 656
    sget-object v2, Lnet/time4j/d0;->v:Lnet/time4j/engine/q;

    .line 658
    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 660
    invoke-virtual {v1, v2, v3}, Lnet/time4j/engine/r;->J(Lnet/time4j/engine/q;Ljava/lang/Object;)Lnet/time4j/engine/r;

    .line 663
    move-result-object v1

    .line 664
    check-cast v1, Lnet/time4j/d0;

    .line 666
    return-object v1
.end method

.method public c(Lnet/time4j/d0;)Lnet/time4j/d0;
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lnet/time4j/calendar/astro/g;->g(Lnet/time4j/d0;)I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Lnet/time4j/calendar/astro/g;->b(I)Lnet/time4j/d0;

    .line 8
    move-result-object v1

    .line 9
    move v2, v0

    .line 10
    :goto_0
    invoke-virtual {v1, p1}, Lnet/time4j/d0;->Q0(Lnet/time4j/scale/g;)Z

    .line 13
    move-result v3

    .line 14
    if-eqz v3, :cond_0

    .line 16
    add-int/lit8 v2, v2, 0x1

    .line 18
    invoke-virtual {p0, v2}, Lnet/time4j/calendar/astro/g;->b(I)Lnet/time4j/d0;

    .line 21
    move-result-object v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    if-gt v2, v0, :cond_1

    .line 25
    :goto_1
    add-int/lit8 v2, v2, -0x1

    .line 27
    invoke-virtual {p0, v2}, Lnet/time4j/calendar/astro/g;->b(I)Lnet/time4j/d0;

    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0, p1}, Lnet/time4j/d0;->Q0(Lnet/time4j/scale/g;)Z

    .line 34
    move-result v3

    .line 35
    if-nez v3, :cond_1

    .line 37
    move-object v1, v0

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    return-object v1
.end method

.method public d(Lnet/time4j/d0;)Lnet/time4j/d0;
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lnet/time4j/calendar/astro/g;->g(Lnet/time4j/d0;)I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Lnet/time4j/calendar/astro/g;->b(I)Lnet/time4j/d0;

    .line 8
    move-result-object v1

    .line 9
    move v2, v0

    .line 10
    :goto_0
    invoke-virtual {v1, p1}, Lnet/time4j/d0;->Q0(Lnet/time4j/scale/g;)Z

    .line 13
    move-result v3

    .line 14
    if-nez v3, :cond_0

    .line 16
    add-int/lit8 v2, v2, -0x1

    .line 18
    invoke-virtual {p0, v2}, Lnet/time4j/calendar/astro/g;->b(I)Lnet/time4j/d0;

    .line 21
    move-result-object v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    if-lt v2, v0, :cond_1

    .line 25
    :goto_1
    const-wide/16 v3, 0x1d

    .line 27
    sget-object v0, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 29
    invoke-virtual {v1, v3, v4, v0}, Lnet/time4j/engine/m0;->S(JLjava/lang/Object;)Lnet/time4j/engine/m0;

    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lnet/time4j/d0;

    .line 35
    invoke-virtual {v0, p1}, Lnet/time4j/d0;->Q0(Lnet/time4j/scale/g;)Z

    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 41
    add-int/lit8 v2, v2, 0x1

    .line 43
    invoke-virtual {p0, v2}, Lnet/time4j/calendar/astro/g;->b(I)Lnet/time4j/d0;

    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0, p1}, Lnet/time4j/d0;->Q0(Lnet/time4j/scale/g;)Z

    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_1

    .line 53
    move-object v1, v0

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    return-object v1
.end method
