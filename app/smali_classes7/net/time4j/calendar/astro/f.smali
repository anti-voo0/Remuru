.class public final Lnet/time4j/calendar/astro/f;
.super Ljava/lang/Object;
.source "LunarTime.java"

# interfaces
.implements Lnet/time4j/calendar/astro/d;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnet/time4j/calendar/astro/f$c;,
        Lnet/time4j/calendar/astro/f$b;
    }
.end annotation


# static fields
.field private static final a:I = 0x3b9aca00

.field private static final serialVersionUID:J = -0x6f6fd5e2a9614cc8L


# instance fields
.field private final altitude:I

.field private final latitude:D

.field private final longitude:D

.field private final observerZoneID:Lnet/time4j/tz/k;


# direct methods
.method private constructor <init>(DDILnet/time4j/tz/k;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static/range {p1 .. p6}, Lnet/time4j/calendar/astro/f;->c(DDILnet/time4j/tz/k;)V

    .line 4
    iput-wide p1, p0, Lnet/time4j/calendar/astro/f;->latitude:D

    .line 5
    iput-wide p3, p0, Lnet/time4j/calendar/astro/f;->longitude:D

    .line 6
    iput p5, p0, Lnet/time4j/calendar/astro/f;->altitude:I

    .line 7
    iput-object p6, p0, Lnet/time4j/calendar/astro/f;->observerZoneID:Lnet/time4j/tz/k;

    return-void
.end method

.method synthetic constructor <init>(DDILnet/time4j/tz/k;Lnet/time4j/calendar/astro/f$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p6}, Lnet/time4j/calendar/astro/f;-><init>(DDILnet/time4j/tz/k;)V

    return-void
.end method

.method private static b(Lnet/time4j/d0;D)Lnet/time4j/d0;
    .locals 4

    .prologue
    .line 1
    const-wide v0, 0x40ac200000000000L    # 3600.0

    .line 6
    mul-double/2addr p1, v0

    .line 7
    invoke-static {p1, p2}, Ljava/lang/Math;->floor(D)D

    .line 10
    move-result-wide v0

    .line 11
    double-to-long v0, v0

    .line 12
    long-to-double v2, v0

    .line 13
    sub-double/2addr p1, v2

    .line 14
    const-wide v2, 0x41cdcd6500000000L    # 1.0E9

    .line 19
    mul-double/2addr p1, v2

    .line 20
    double-to-long p1, p1

    .line 21
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 23
    invoke-virtual {p0, v0, v1, v2}, Lnet/time4j/engine/m0;->S(JLjava/lang/Object;)Lnet/time4j/engine/m0;

    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lnet/time4j/d0;

    .line 29
    sget-object v0, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 31
    invoke-virtual {p0, p1, p2, v0}, Lnet/time4j/engine/m0;->S(JLjava/lang/Object;)Lnet/time4j/engine/m0;

    .line 34
    move-result-object p0

    .line 35
    check-cast p0, Lnet/time4j/d0;

    .line 37
    sget-object p1, Lnet/time4j/d0;->v:Lnet/time4j/engine/q;

    .line 39
    invoke-virtual {p0, p1, v2}, Lnet/time4j/engine/r;->J(Lnet/time4j/engine/q;Ljava/lang/Object;)Lnet/time4j/engine/r;

    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Lnet/time4j/d0;

    .line 45
    return-object p0
.end method

.method private static c(DDILnet/time4j/tz/k;)V
    .locals 2

    .prologue
    .line 1
    invoke-static {p0, p1}, Ljava/lang/Double;->isNaN(D)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_5

    .line 7
    invoke-static {p0, p1}, Ljava/lang/Double;->isInfinite(D)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_5

    .line 13
    invoke-static {p2, p3}, Ljava/lang/Double;->isNaN(D)Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_4

    .line 19
    invoke-static {p2, p3}, Ljava/lang/Double;->isInfinite(D)Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_4

    .line 25
    const-wide v0, 0x4056800000000000L    # 90.0

    .line 30
    invoke-static {p0, p1, v0, v1}, Ljava/lang/Double;->compare(DD)I

    .line 33
    move-result v0

    .line 34
    if-gtz v0, :cond_3

    .line 36
    const-wide v0, -0x3fa9800000000000L    # -90.0

    .line 41
    invoke-static {p0, p1, v0, v1}, Ljava/lang/Double;->compare(DD)I

    .line 44
    move-result v0

    .line 45
    if-ltz v0, :cond_3

    .line 47
    const-wide p0, 0x4066800000000000L    # 180.0

    .line 52
    invoke-static {p2, p3, p0, p1}, Ljava/lang/Double;->compare(DD)I

    .line 55
    move-result p0

    .line 56
    if-gez p0, :cond_2

    .line 58
    const-wide p0, -0x3f99800000000000L    # -180.0

    .line 63
    invoke-static {p2, p3, p0, p1}, Ljava/lang/Double;->compare(DD)I

    .line 66
    move-result p0

    .line 67
    if-ltz p0, :cond_2

    .line 69
    int-to-double p0, p4

    .line 70
    invoke-static {p0, p1}, Ljava/lang/Double;->isNaN(D)Z

    .line 73
    move-result p2

    .line 74
    if-nez p2, :cond_1

    .line 76
    invoke-static {p0, p1}, Ljava/lang/Double;->isInfinite(D)Z

    .line 79
    move-result p0

    .line 80
    if-nez p0, :cond_1

    .line 82
    if-ltz p4, :cond_0

    .line 84
    const/16 p0, 0x2af8

    .line 86
    if-ge p4, p0, :cond_0

    .line 88
    invoke-static {p5}, Lnet/time4j/tz/l;->c0(Lnet/time4j/tz/k;)Lnet/time4j/tz/l;

    .line 91
    return-void

    .line 92
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 94
    const-string p1, "Meters out of range 0 <= altitude < +11,000: "

    .line 96
    invoke-static {p1, p4}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 99
    move-result-object p1

    .line 100
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 103
    throw p0

    .line 104
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 106
    const-string p1, "Altitude must be finite: "

    .line 108
    invoke-static {p1, p4}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 111
    move-result-object p1

    .line 112
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 115
    throw p0

    .line 116
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 118
    const-string p1, "Degrees out of range -180.0 <= longitude < +180.0: "

    .line 120
    invoke-static {p1, p2, p3}, Landroidx/compose/ui/graphics/colorspace/k0;->a(Ljava/lang/String;D)Ljava/lang/String;

    .line 123
    move-result-object p1

    .line 124
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 127
    throw p0

    .line 128
    :cond_3
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 130
    const-string p3, "Degrees out of range -90.0 <= latitude <= +90.0: "

    .line 132
    invoke-static {p3, p0, p1}, Landroidx/compose/ui/graphics/colorspace/k0;->a(Ljava/lang/String;D)Ljava/lang/String;

    .line 135
    move-result-object p0

    .line 136
    invoke-direct {p2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 139
    throw p2

    .line 140
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 142
    const-string p1, "Longitude must be a finite value: "

    .line 144
    invoke-static {p1, p2, p3}, Landroidx/compose/ui/graphics/colorspace/k0;->a(Ljava/lang/String;D)Ljava/lang/String;

    .line 147
    move-result-object p1

    .line 148
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 151
    throw p0

    .line 152
    :cond_5
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 154
    const-string p3, "Latitude must be a finite value: "

    .line 156
    invoke-static {p3, p0, p1}, Landroidx/compose/ui/graphics/colorspace/k0;->a(Ljava/lang/String;D)Ljava/lang/String;

    .line 159
    move-result-object p0

    .line 160
    invoke-direct {p2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 163
    throw p2
.end method

.method private static d(D)D
    .locals 2

    .prologue
    .line 1
    const-wide v0, 0x40b8ea23d70a3d71L    # 6378.14

    .line 6
    div-double/2addr v0, p0

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Math;->asin(D)D

    .line 10
    move-result-wide p0

    .line 11
    invoke-static {p0, p1}, Ljava/lang/Math;->toDegrees(D)D

    .line 14
    move-result-wide p0

    .line 15
    return-wide p0
.end method

.method private static f(DDD[D)I
    .locals 19

    .prologue
    .line 1
    add-double v0, p4, p0

    .line 3
    const-wide/high16 v2, 0x3fe0000000000000L    # 0.5

    .line 5
    mul-double/2addr v0, v2

    .line 6
    sub-double v0, v0, p2

    .line 8
    sub-double v4, p4, p0

    .line 10
    mul-double/2addr v4, v2

    .line 11
    neg-double v6, v4

    .line 12
    const-wide/high16 v8, 0x4000000000000000L    # 2.0

    .line 14
    mul-double/2addr v8, v0

    .line 15
    div-double/2addr v6, v8

    .line 16
    mul-double v8, v0, v6

    .line 18
    add-double/2addr v8, v4

    .line 19
    mul-double/2addr v8, v6

    .line 20
    add-double v8, v8, p2

    .line 22
    mul-double/2addr v4, v4

    .line 23
    const-wide/high16 v10, 0x4010000000000000L    # 4.0

    .line 25
    mul-double/2addr v10, v0

    .line 26
    mul-double v10, v10, p2

    .line 28
    sub-double/2addr v4, v10

    .line 29
    const-wide/16 v10, 0x0

    .line 31
    cmpl-double v10, v4, v10

    .line 33
    const/4 v11, 0x1

    .line 34
    const-wide/high16 v12, 0x7ff8000000000000L    # Double.NaN

    .line 36
    const/4 v14, 0x0

    .line 37
    if-ltz v10, :cond_2

    .line 39
    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    .line 42
    move-result-wide v4

    .line 43
    mul-double/2addr v4, v2

    .line 44
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    .line 47
    move-result-wide v0

    .line 48
    div-double/2addr v4, v0

    .line 49
    sub-double v0, v6, v4

    .line 51
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    .line 54
    move-result-wide v2

    .line 55
    const-wide/high16 v15, 0x3ff0000000000000L    # 1.0

    .line 57
    cmpg-double v2, v2, v15

    .line 59
    if-gtz v2, :cond_0

    .line 61
    move v2, v11

    .line 62
    goto :goto_0

    .line 63
    :cond_0
    move-wide v0, v12

    .line 64
    move v2, v14

    .line 65
    :goto_0
    add-double/2addr v4, v6

    .line 66
    invoke-static {v4, v5}, Ljava/lang/Math;->abs(D)D

    .line 69
    move-result-wide v17

    .line 70
    cmpg-double v3, v17, v15

    .line 72
    if-gtz v3, :cond_1

    .line 74
    add-int/lit8 v2, v2, 0x1

    .line 76
    :goto_1
    move-wide v12, v0

    .line 77
    goto :goto_2

    .line 78
    :cond_1
    move-wide v4, v12

    .line 79
    goto :goto_1

    .line 80
    :cond_2
    move-wide v4, v12

    .line 81
    move v2, v14

    .line 82
    :goto_2
    aput-wide v6, p6, v14

    .line 84
    aput-wide v8, p6, v11

    .line 86
    const/4 v0, 0x2

    .line 87
    aput-wide v12, p6, v0

    .line 89
    const/4 v0, 0x3

    .line 90
    aput-wide v4, p6, v0

    .line 92
    return v2
.end method

.method public static g(Lnet/time4j/tz/k;)Lnet/time4j/calendar/astro/f$b;
    .locals 2

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    new-instance v0, Lnet/time4j/calendar/astro/f$b;

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v0, p0, v1}, Lnet/time4j/calendar/astro/f$b;-><init>(Lnet/time4j/tz/k;Lnet/time4j/calendar/astro/f$a;)V

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 12
    const-string v0, "Missing observer timezone."

    .line 14
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 17
    throw p0
.end method

.method public static h(Lnet/time4j/tz/k;DD)Lnet/time4j/calendar/astro/f;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/astro/f;

    .line 3
    const/4 v5, 0x0

    .line 4
    move-object v6, p0

    .line 5
    move-wide v1, p1

    .line 6
    move-wide v3, p3

    .line 7
    invoke-direct/range {v0 .. v6}, Lnet/time4j/calendar/astro/f;-><init>(DDILnet/time4j/tz/k;)V

    .line 10
    return-object v0
.end method

.method public static i(Lnet/time4j/tz/k;DDI)Lnet/time4j/calendar/astro/f;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/astro/f;

    .line 3
    move-object v6, p0

    .line 4
    move-wide v1, p1

    .line 5
    move-wide v3, p3

    .line 6
    move v5, p5

    .line 7
    invoke-direct/range {v0 .. v6}, Lnet/time4j/calendar/astro/f;-><init>(DDILnet/time4j/tz/k;)V

    .line 10
    return-object v0
.end method

.method private static k(DDDDDDDD)D
    .locals 4

    .prologue
    .line 1
    const-wide/high16 v0, 0x4038000000000000L    # 24.0

    .line 3
    div-double/2addr p2, v0

    .line 4
    add-double/2addr p2, p0

    .line 5
    const-wide p0, 0x40f5180000000000L    # 86400.0

    .line 10
    div-double p0, p14, p0

    .line 12
    add-double/2addr p0, p2

    .line 13
    invoke-static {p0, p1}, Lnet/time4j/calendar/astro/f;->l(D)D

    .line 16
    move-result-wide p0

    .line 17
    invoke-static {p0, p1}, Lnet/time4j/calendar/astro/h;->e(D)[D

    .line 20
    move-result-object p0

    .line 21
    const/4 p1, 0x0

    .line 22
    aget-wide v0, p0, p1

    .line 24
    const/4 p1, 0x1

    .line 25
    aget-wide v2, p0, p1

    .line 27
    invoke-static {v2, v3}, Ljava/lang/Math;->toRadians(D)D

    .line 30
    move-result-wide v2

    .line 31
    invoke-static {v2, v3}, Ljava/lang/Math;->cos(D)D

    .line 34
    move-result-wide v2

    .line 35
    mul-double/2addr v2, v0

    .line 36
    invoke-static {p2, p3}, Lnet/time4j/calendar/astro/a;->b(D)D

    .line 39
    move-result-wide p1

    .line 40
    invoke-static {v2, v3}, Ljava/lang/Math;->toRadians(D)D

    .line 43
    move-result-wide v0

    .line 44
    add-double/2addr v0, p1

    .line 45
    add-double/2addr v0, p4

    .line 46
    const/4 p1, 0x2

    .line 47
    aget-wide p1, p0, p1

    .line 49
    invoke-static {p1, p2}, Ljava/lang/Math;->toRadians(D)D

    .line 52
    move-result-wide p1

    .line 53
    sub-double/2addr v0, p1

    .line 54
    const/4 p1, 0x3

    .line 55
    aget-wide p1, p0, p1

    .line 57
    invoke-static {p1, p2}, Ljava/lang/Math;->toRadians(D)D

    .line 60
    move-result-wide p1

    .line 61
    invoke-static {p1, p2}, Ljava/lang/Math;->sin(D)D

    .line 64
    move-result-wide p3

    .line 65
    mul-double/2addr p3, p8

    .line 66
    invoke-static {p1, p2}, Ljava/lang/Math;->cos(D)D

    .line 69
    move-result-wide p1

    .line 70
    mul-double/2addr p1, p6

    .line 71
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 74
    move-result-wide p5

    .line 75
    mul-double/2addr p5, p1

    .line 76
    add-double/2addr p5, p3

    .line 77
    const/4 p1, 0x4

    .line 78
    aget-wide p1, p0, p1

    .line 80
    invoke-static {p1, p2}, Lnet/time4j/calendar/astro/f;->d(D)D

    .line 83
    move-result-wide p0

    .line 84
    const-wide p2, 0x3fe747ae147ae148L    # 0.7275

    .line 89
    mul-double/2addr p0, p2

    .line 90
    sub-double p0, p0, p12

    .line 92
    sub-double/2addr p0, p10

    .line 93
    invoke-static {p0, p1}, Ljava/lang/Math;->toRadians(D)D

    .line 96
    move-result-wide p0

    .line 97
    invoke-static {p0, p1}, Ljava/lang/Math;->sin(D)D

    .line 100
    move-result-wide p0

    .line 101
    sub-double/2addr p5, p0

    .line 102
    return-wide p5
.end method

.method private static l(D)D
    .locals 2

    .prologue
    .line 1
    const-wide v0, 0x40e92b1000000000L    # 51544.5

    .line 6
    sub-double/2addr p0, v0

    .line 7
    const-wide v0, 0x40e1d5a000000000L    # 36525.0

    .line 12
    div-double/2addr p0, v0

    .line 13
    return-wide p0
.end method

.method private readObject(Ljava/io/ObjectInputStream;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->defaultReadObject()V

    .line 4
    iget-wide v0, p0, Lnet/time4j/calendar/astro/f;->latitude:D

    .line 6
    iget-wide v2, p0, Lnet/time4j/calendar/astro/f;->longitude:D

    .line 8
    iget v4, p0, Lnet/time4j/calendar/astro/f;->altitude:I

    .line 10
    iget-object v5, p0, Lnet/time4j/calendar/astro/f;->observerZoneID:Lnet/time4j/tz/k;

    .line 12
    invoke-static/range {v0 .. v5}, Lnet/time4j/calendar/astro/f;->c(DDILnet/time4j/tz/k;)V

    .line 15
    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/astro/f;->altitude:I

    .line 3
    return v0
.end method

.method public e()Lnet/time4j/tz/k;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/astro/f;->observerZoneID:Lnet/time4j/tz/k;

    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lnet/time4j/calendar/astro/f;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 10
    check-cast p1, Lnet/time4j/calendar/astro/f;

    .line 12
    iget v1, p0, Lnet/time4j/calendar/astro/f;->altitude:I

    .line 14
    iget v3, p1, Lnet/time4j/calendar/astro/f;->altitude:I

    .line 16
    if-ne v1, v3, :cond_1

    .line 18
    iget-wide v3, p0, Lnet/time4j/calendar/astro/f;->latitude:D

    .line 20
    iget-wide v5, p1, Lnet/time4j/calendar/astro/f;->latitude:D

    .line 22
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_1

    .line 28
    iget-wide v3, p0, Lnet/time4j/calendar/astro/f;->longitude:D

    .line 30
    iget-wide v5, p1, Lnet/time4j/calendar/astro/f;->longitude:D

    .line 32
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_1

    .line 38
    iget-object v1, p0, Lnet/time4j/calendar/astro/f;->observerZoneID:Lnet/time4j/tz/k;

    .line 40
    invoke-interface {v1}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 43
    move-result-object v1

    .line 44
    iget-object p1, p1, Lnet/time4j/calendar/astro/f;->observerZoneID:Lnet/time4j/tz/k;

    .line 46
    invoke-interface {p1}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_1

    .line 56
    return v0

    .line 57
    :cond_1
    return v2
.end method

.method public getLatitude()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lnet/time4j/calendar/astro/f;->latitude:D

    .line 3
    return-wide v0
.end method

.method public getLongitude()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lnet/time4j/calendar/astro/f;->longitude:D

    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-wide v0, p0, Lnet/time4j/calendar/astro/f;->latitude:D

    .line 3
    invoke-static {v0, v1}, Lnet/time4j/calendar/astro/a;->c(D)I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x7

    .line 9
    iget-wide v1, p0, Lnet/time4j/calendar/astro/f;->longitude:D

    .line 11
    invoke-static {v1, v2}, Lnet/time4j/calendar/astro/a;->c(D)I

    .line 14
    move-result v1

    .line 15
    mul-int/lit8 v1, v1, 0x1f

    .line 17
    add-int/2addr v1, v0

    .line 18
    iget v0, p0, Lnet/time4j/calendar/astro/f;->altitude:I

    .line 20
    mul-int/lit8 v0, v0, 0x25

    .line 22
    add-int/2addr v0, v1

    .line 23
    return v0
.end method

.method public j(Lnet/time4j/engine/h;)Lnet/time4j/calendar/astro/f$c;
    .locals 42

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-static/range {p1 .. p1}, Lnet/time4j/calendar/astro/j;->S(Lnet/time4j/engine/h;)Lnet/time4j/l0;

    .line 6
    move-result-object v2

    .line 7
    iget-object v1, v0, Lnet/time4j/calendar/astro/f;->observerZoneID:Lnet/time4j/tz/k;

    .line 9
    invoke-static {v1}, Lnet/time4j/tz/l;->c0(Lnet/time4j/tz/k;)Lnet/time4j/tz/l;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lnet/time4j/tz/l;->F()Lnet/time4j/tz/m;

    .line 16
    move-result-object v3

    .line 17
    if-nez v3, :cond_0

    .line 19
    invoke-static {}, Lnet/time4j/m0;->d1()Lnet/time4j/m0;

    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {v2, v3}, Lnet/time4j/n0;->E0(Lnet/time4j/l0;Lnet/time4j/m0;)Lnet/time4j/n0;

    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v3, v1}, Lnet/time4j/n0;->q0(Lnet/time4j/tz/l;)Lnet/time4j/d0;

    .line 33
    move-result-object v1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object v1, v0, Lnet/time4j/calendar/astro/f;->observerZoneID:Lnet/time4j/tz/k;

    .line 37
    invoke-virtual {v2, v1}, Lnet/time4j/l0;->O0(Lnet/time4j/tz/k;)Lnet/time4j/d0;

    .line 40
    move-result-object v1

    .line 41
    :goto_0
    invoke-static {v1}, Lnet/time4j/calendar/astro/e;->n(Lnet/time4j/d0;)Lnet/time4j/calendar/astro/e;

    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Lnet/time4j/calendar/astro/e;->c()D

    .line 48
    move-result-wide v4

    .line 49
    iget-wide v6, v0, Lnet/time4j/calendar/astro/f;->longitude:D

    .line 51
    invoke-static {v6, v7}, Ljava/lang/Math;->toRadians(D)D

    .line 54
    move-result-wide v8

    .line 55
    iget-wide v6, v0, Lnet/time4j/calendar/astro/f;->latitude:D

    .line 57
    invoke-static {v6, v7}, Ljava/lang/Math;->toRadians(D)D

    .line 60
    move-result-wide v6

    .line 61
    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    .line 64
    move-result-wide v10

    .line 65
    iget-wide v6, v0, Lnet/time4j/calendar/astro/f;->latitude:D

    .line 67
    invoke-static {v6, v7}, Ljava/lang/Math;->toRadians(D)D

    .line 70
    move-result-wide v6

    .line 71
    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    .line 74
    move-result-wide v12

    .line 75
    sget-object v3, Lnet/time4j/calendar/astro/k;->TIME4J:Lnet/time4j/calendar/astro/k;

    .line 77
    iget-wide v6, v0, Lnet/time4j/calendar/astro/f;->latitude:D

    .line 79
    iget v14, v0, Lnet/time4j/calendar/astro/f;->altitude:I

    .line 81
    invoke-interface {v3, v6, v7, v14}, Lnet/time4j/calendar/astro/j$p;->b(DI)D

    .line 84
    move-result-wide v14

    .line 85
    iget v3, v0, Lnet/time4j/calendar/astro/f;->altitude:I

    .line 87
    invoke-static {v3}, Lnet/time4j/calendar/astro/a;->d(I)D

    .line 90
    move-result-wide v6

    .line 91
    const-wide/high16 v16, 0x4041000000000000L    # 34.0

    .line 93
    mul-double v6, v6, v16

    .line 95
    const-wide/high16 v16, 0x404e000000000000L    # 60.0

    .line 97
    div-double v16, v6, v16

    .line 99
    invoke-static {v2}, Lnet/time4j/scale/f;->c(Lnet/time4j/base/a;)D

    .line 102
    move-result-wide v18

    .line 103
    const-wide/16 v6, 0x0

    .line 105
    invoke-static/range {v4 .. v19}, Lnet/time4j/calendar/astro/f;->k(DDDDDDDD)D

    .line 108
    move-result-wide v6

    .line 109
    const/4 v3, 0x4

    .line 110
    new-array v3, v3, [D

    .line 112
    const-wide/16 v27, 0x0

    .line 114
    cmpl-double v20, v6, v27

    .line 116
    const/16 v21, 0x0

    .line 118
    move-object/from16 v26, v3

    .line 120
    const/4 v3, 0x1

    .line 121
    if-lez v20, :cond_1

    .line 123
    move/from16 v29, v3

    .line 125
    goto :goto_1

    .line 126
    :cond_1
    move/from16 v29, v21

    .line 128
    :goto_1
    const-wide/high16 v22, 0x7ff8000000000000L    # Double.NaN

    .line 130
    const-wide/high16 v30, 0x3ff0000000000000L    # 1.0

    .line 132
    move/from16 v32, v21

    .line 134
    move/from16 v33, v32

    .line 136
    move-wide/from16 v34, v22

    .line 138
    move-wide/from16 v36, v34

    .line 140
    move-wide/from16 v20, v6

    .line 142
    move-wide/from16 v6, v30

    .line 144
    :goto_2
    invoke-static/range {v4 .. v19}, Lnet/time4j/calendar/astro/f;->k(DDDDDDDD)D

    .line 147
    move-result-wide v22

    .line 148
    move-wide/from16 v38, v6

    .line 150
    add-double v6, v38, v30

    .line 152
    invoke-static/range {v4 .. v19}, Lnet/time4j/calendar/astro/f;->k(DDDDDDDD)D

    .line 155
    move-result-wide v24

    .line 156
    invoke-static/range {v20 .. v26}, Lnet/time4j/calendar/astro/f;->f(DDD[D)I

    .line 159
    move-result v6

    .line 160
    const/16 p1, 0x3

    .line 162
    const/4 v7, 0x2

    .line 163
    if-ne v6, v3, :cond_5

    .line 165
    aget-wide v6, v26, v7

    .line 167
    invoke-static {v6, v7}, Ljava/lang/Double;->isNaN(D)Z

    .line 170
    move-result v22

    .line 171
    if-eqz v22, :cond_2

    .line 173
    aget-wide v6, v26, p1

    .line 175
    :cond_2
    cmpg-double v20, v20, v27

    .line 177
    if-gez v20, :cond_3

    .line 179
    add-double v34, v38, v6

    .line 181
    move/from16 v32, v3

    .line 183
    goto :goto_3

    .line 184
    :cond_3
    add-double v36, v38, v6

    .line 186
    move/from16 v33, v3

    .line 188
    :cond_4
    :goto_3
    move-wide/from16 v20, v4

    .line 190
    move-wide/from16 v6, v34

    .line 192
    move-wide/from16 v3, v36

    .line 194
    goto :goto_6

    .line 195
    :cond_5
    if-ne v6, v7, :cond_4

    .line 197
    aget-wide v20, v26, v3

    .line 199
    cmpg-double v6, v20, v27

    .line 201
    if-gez v6, :cond_6

    .line 203
    aget-wide v20, v26, p1

    .line 205
    add-double v20, v38, v20

    .line 207
    aget-wide v6, v26, v7

    .line 209
    :goto_4
    add-double v6, v38, v6

    .line 211
    goto :goto_5

    .line 212
    :cond_6
    aget-wide v6, v26, v7

    .line 214
    add-double v20, v38, v6

    .line 216
    aget-wide v6, v26, p1

    .line 218
    goto :goto_4

    .line 219
    :goto_5
    move/from16 v32, v3

    .line 221
    move/from16 v33, v32

    .line 223
    move-wide/from16 v40, v20

    .line 225
    move-wide/from16 v20, v4

    .line 227
    move-wide v3, v6

    .line 228
    move-wide/from16 v6, v40

    .line 230
    :goto_6
    const-wide/high16 v22, 0x4000000000000000L    # 2.0

    .line 232
    add-double v22, v38, v22

    .line 234
    const-wide/high16 v34, 0x4039000000000000L    # 25.0

    .line 236
    cmpl-double v5, v22, v34

    .line 238
    if-gtz v5, :cond_8

    .line 240
    if-eqz v32, :cond_7

    .line 242
    if-eqz v33, :cond_7

    .line 244
    goto :goto_7

    .line 245
    :cond_7
    move-wide/from16 v36, v3

    .line 247
    move-wide/from16 v34, v6

    .line 249
    move-wide/from16 v4, v20

    .line 251
    move-wide/from16 v6, v22

    .line 253
    move-wide/from16 v20, v24

    .line 255
    const/4 v3, 0x1

    .line 256
    goto :goto_2

    .line 257
    :cond_8
    :goto_7
    const/4 v5, 0x0

    .line 258
    if-eqz v32, :cond_9

    .line 260
    invoke-static {v1, v6, v7}, Lnet/time4j/calendar/astro/f;->b(Lnet/time4j/d0;D)Lnet/time4j/d0;

    .line 263
    move-result-object v6

    .line 264
    iget-object v7, v0, Lnet/time4j/calendar/astro/f;->observerZoneID:Lnet/time4j/tz/k;

    .line 266
    invoke-virtual {v6, v7}, Lnet/time4j/d0;->o1(Lnet/time4j/tz/k;)Lnet/time4j/n0;

    .line 269
    move-result-object v7

    .line 270
    invoke-virtual {v7}, Lnet/time4j/n0;->i0()Lnet/time4j/l0;

    .line 273
    move-result-object v7

    .line 274
    invoke-virtual {v7, v2}, Lnet/time4j/l0;->equals(Ljava/lang/Object;)Z

    .line 277
    move-result v7

    .line 278
    if-nez v7, :cond_a

    .line 280
    :cond_9
    move-object v6, v5

    .line 281
    :cond_a
    if-eqz v33, :cond_c

    .line 283
    invoke-static {v1, v3, v4}, Lnet/time4j/calendar/astro/f;->b(Lnet/time4j/d0;D)Lnet/time4j/d0;

    .line 286
    move-result-object v1

    .line 287
    iget-object v3, v0, Lnet/time4j/calendar/astro/f;->observerZoneID:Lnet/time4j/tz/k;

    .line 289
    invoke-virtual {v1, v3}, Lnet/time4j/d0;->o1(Lnet/time4j/tz/k;)Lnet/time4j/n0;

    .line 292
    move-result-object v3

    .line 293
    invoke-virtual {v3}, Lnet/time4j/n0;->i0()Lnet/time4j/l0;

    .line 296
    move-result-object v3

    .line 297
    invoke-virtual {v3, v2}, Lnet/time4j/l0;->equals(Ljava/lang/Object;)Z

    .line 300
    move-result v3

    .line 301
    if-nez v3, :cond_b

    .line 303
    goto :goto_8

    .line 304
    :cond_b
    move-object v5, v1

    .line 305
    :cond_c
    :goto_8
    new-instance v1, Lnet/time4j/calendar/astro/f$c;

    .line 307
    iget-object v3, v0, Lnet/time4j/calendar/astro/f;->observerZoneID:Lnet/time4j/tz/k;

    .line 309
    const/4 v7, 0x0

    .line 310
    move-object v4, v6

    .line 311
    move/from16 v6, v29

    .line 313
    invoke-direct/range {v1 .. v7}, Lnet/time4j/calendar/astro/f$c;-><init>(Lnet/time4j/l0;Lnet/time4j/tz/k;Lnet/time4j/d0;Lnet/time4j/d0;ZLnet/time4j/calendar/astro/f$a;)V

    .line 316
    return-object v1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "LunarTime[,observer-tz="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Lnet/time4j/calendar/astro/f;->observerZoneID:Lnet/time4j/tz/k;

    .line 10
    invoke-interface {v1}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    const-string v1, ",latitude="

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    iget-wide v1, p0, Lnet/time4j/calendar/astro/f;->latitude:D

    .line 24
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 27
    const-string v1, ",longitude="

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    iget-wide v1, p0, Lnet/time4j/calendar/astro/f;->longitude:D

    .line 34
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 37
    iget v1, p0, Lnet/time4j/calendar/astro/f;->altitude:I

    .line 39
    if-eqz v1, :cond_0

    .line 41
    const-string v1, ",altitude="

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    iget v1, p0, Lnet/time4j/calendar/astro/f;->altitude:I

    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    :cond_0
    const/16 v1, 0x5d

    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 56
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    move-result-object v0

    .line 60
    return-object v0
.end method
