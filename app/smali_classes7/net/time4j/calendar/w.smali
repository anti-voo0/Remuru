.class public final enum Lnet/time4j/calendar/w;
.super Ljava/lang/Enum;
.source "HijriAlgorithm.java"

# interfaces
.implements Lnet/time4j/engine/q0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnet/time4j/calendar/w$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lnet/time4j/calendar/w;",
        ">;",
        "Lnet/time4j/engine/q0;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lnet/time4j/calendar/w;

.field private static final ASTRO_1600_12_29:J

.field private static final CIVIL_1600_12_29:J

.field public static final enum EAST_ISLAMIC_ASTRO:Lnet/time4j/calendar/w;

.field public static final enum EAST_ISLAMIC_CIVIL:Lnet/time4j/calendar/w;

.field public static final enum FATIMID_ASTRO:Lnet/time4j/calendar/w;

.field public static final enum FATIMID_CIVIL:Lnet/time4j/calendar/w;

.field public static final enum HABASH_AL_HASIB_ASTRO:Lnet/time4j/calendar/w;

.field public static final enum HABASH_AL_HASIB_CIVIL:Lnet/time4j/calendar/w;

.field private static final LENGTH_OF_30_YEAR_CYCLE:J

.field private static final MAX_YEAR:I

.field private static final START_622_07_15:J

.field private static final START_622_07_16:J

.field public static final enum WEST_ISLAMIC_ASTRO:Lnet/time4j/calendar/w;

.field public static final enum WEST_ISLAMIC_CIVIL:Lnet/time4j/calendar/w;


# instance fields
.field private final transient calsys:Lnet/time4j/calendar/w$a;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/w;

    .line 3
    const/16 v6, 0xb

    .line 5
    new-array v4, v6, [I

    .line 7
    fill-array-data v4, :array_0

    .line 10
    const/4 v5, 0x1

    .line 11
    const-string v1, "EAST_ISLAMIC_CIVIL"

    .line 13
    const/4 v2, 0x0

    .line 14
    const-string v3, "islamic-eastc"

    .line 16
    invoke-direct/range {v0 .. v5}, Lnet/time4j/calendar/w;-><init>(Ljava/lang/String;ILjava/lang/String;[IZ)V

    .line 19
    sput-object v0, Lnet/time4j/calendar/w;->EAST_ISLAMIC_CIVIL:Lnet/time4j/calendar/w;

    .line 21
    new-instance v1, Lnet/time4j/calendar/w;

    .line 23
    new-array v11, v6, [I

    .line 25
    fill-array-data v11, :array_1

    .line 28
    const/4 v12, 0x0

    .line 29
    const-string v8, "EAST_ISLAMIC_ASTRO"

    .line 31
    const/4 v9, 0x1

    .line 32
    const-string v10, "islamic-easta"

    .line 34
    move-object v7, v1

    .line 35
    invoke-direct/range {v7 .. v12}, Lnet/time4j/calendar/w;-><init>(Ljava/lang/String;ILjava/lang/String;[IZ)V

    .line 38
    sput-object v1, Lnet/time4j/calendar/w;->EAST_ISLAMIC_ASTRO:Lnet/time4j/calendar/w;

    .line 40
    new-instance v2, Lnet/time4j/calendar/w;

    .line 42
    new-array v11, v6, [I

    .line 44
    fill-array-data v11, :array_2

    .line 47
    const/4 v12, 0x1

    .line 48
    const-string v8, "WEST_ISLAMIC_CIVIL"

    .line 50
    const/4 v9, 0x2

    .line 51
    const-string v10, "islamic-civil"

    .line 53
    move-object v7, v2

    .line 54
    invoke-direct/range {v7 .. v12}, Lnet/time4j/calendar/w;-><init>(Ljava/lang/String;ILjava/lang/String;[IZ)V

    .line 57
    sput-object v2, Lnet/time4j/calendar/w;->WEST_ISLAMIC_CIVIL:Lnet/time4j/calendar/w;

    .line 59
    new-instance v3, Lnet/time4j/calendar/w;

    .line 61
    new-array v11, v6, [I

    .line 63
    fill-array-data v11, :array_3

    .line 66
    const/4 v12, 0x0

    .line 67
    const-string v8, "WEST_ISLAMIC_ASTRO"

    .line 69
    const/4 v9, 0x3

    .line 70
    const-string v10, "islamic-tbla"

    .line 72
    move-object v7, v3

    .line 73
    invoke-direct/range {v7 .. v12}, Lnet/time4j/calendar/w;-><init>(Ljava/lang/String;ILjava/lang/String;[IZ)V

    .line 76
    sput-object v3, Lnet/time4j/calendar/w;->WEST_ISLAMIC_ASTRO:Lnet/time4j/calendar/w;

    .line 78
    new-instance v4, Lnet/time4j/calendar/w;

    .line 80
    new-array v11, v6, [I

    .line 82
    fill-array-data v11, :array_4

    .line 85
    const/4 v12, 0x1

    .line 86
    const-string v8, "FATIMID_CIVIL"

    .line 88
    const/4 v9, 0x4

    .line 89
    const-string v10, "islamic-fatimidc"

    .line 91
    move-object v7, v4

    .line 92
    invoke-direct/range {v7 .. v12}, Lnet/time4j/calendar/w;-><init>(Ljava/lang/String;ILjava/lang/String;[IZ)V

    .line 95
    sput-object v4, Lnet/time4j/calendar/w;->FATIMID_CIVIL:Lnet/time4j/calendar/w;

    .line 97
    new-instance v5, Lnet/time4j/calendar/w;

    .line 99
    new-array v11, v6, [I

    .line 101
    fill-array-data v11, :array_5

    .line 104
    const/4 v12, 0x0

    .line 105
    const-string v8, "FATIMID_ASTRO"

    .line 107
    const/4 v9, 0x5

    .line 108
    const-string v10, "islamic-fatimida"

    .line 110
    move-object v7, v5

    .line 111
    invoke-direct/range {v7 .. v12}, Lnet/time4j/calendar/w;-><init>(Ljava/lang/String;ILjava/lang/String;[IZ)V

    .line 114
    sput-object v5, Lnet/time4j/calendar/w;->FATIMID_ASTRO:Lnet/time4j/calendar/w;

    .line 116
    new-instance v7, Lnet/time4j/calendar/w;

    .line 118
    new-array v11, v6, [I

    .line 120
    fill-array-data v11, :array_6

    .line 123
    const/4 v12, 0x1

    .line 124
    const-string v8, "HABASH_AL_HASIB_CIVIL"

    .line 126
    const/4 v9, 0x6

    .line 127
    const-string v10, "islamic-habashalhasibc"

    .line 129
    invoke-direct/range {v7 .. v12}, Lnet/time4j/calendar/w;-><init>(Ljava/lang/String;ILjava/lang/String;[IZ)V

    .line 132
    sput-object v7, Lnet/time4j/calendar/w;->HABASH_AL_HASIB_CIVIL:Lnet/time4j/calendar/w;

    .line 134
    new-instance v8, Lnet/time4j/calendar/w;

    .line 136
    new-array v12, v6, [I

    .line 138
    fill-array-data v12, :array_7

    .line 141
    const/4 v13, 0x0

    .line 142
    const-string v9, "HABASH_AL_HASIB_ASTRO"

    .line 144
    const/4 v10, 0x7

    .line 145
    const-string v11, "islamic-habashalhasiba"

    .line 147
    invoke-direct/range {v8 .. v13}, Lnet/time4j/calendar/w;-><init>(Ljava/lang/String;ILjava/lang/String;[IZ)V

    .line 150
    sput-object v8, Lnet/time4j/calendar/w;->HABASH_AL_HASIB_ASTRO:Lnet/time4j/calendar/w;

    .line 152
    move-object v6, v7

    .line 153
    move-object v7, v8

    .line 154
    filled-new-array/range {v0 .. v7}, [Lnet/time4j/calendar/w;

    .line 157
    move-result-object v0

    .line 158
    sput-object v0, Lnet/time4j/calendar/w;->$VALUES:[Lnet/time4j/calendar/w;

    .line 160
    const-wide/16 v0, 0x2987

    .line 162
    sput-wide v0, Lnet/time4j/calendar/w;->LENGTH_OF_30_YEAR_CYCLE:J

    .line 164
    const-wide/32 v0, -0x7854f

    .line 167
    sput-wide v0, Lnet/time4j/calendar/w;->START_622_07_15:J

    .line 169
    const-wide/16 v2, 0x1

    .line 171
    add-long/2addr v0, v2

    .line 172
    sput-wide v0, Lnet/time4j/calendar/w;->START_622_07_16:J

    .line 174
    const/16 v0, 0x640

    .line 176
    sput v0, Lnet/time4j/calendar/w;->MAX_YEAR:I

    .line 178
    const-wide/32 v0, 0x1217a

    .line 181
    sput-wide v0, Lnet/time4j/calendar/w;->ASTRO_1600_12_29:J

    .line 183
    add-long/2addr v0, v2

    .line 184
    sput-wide v0, Lnet/time4j/calendar/w;->CIVIL_1600_12_29:J

    .line 186
    return-void

    .line 7
    :array_0
    .array-data 4
        0x2
        0x5
        0x7
        0xa
        0xd
        0xf
        0x12
        0x15
        0x18
        0x1a
        0x1d
    .end array-data

    .line 25
    :array_1
    .array-data 4
        0x2
        0x5
        0x7
        0xa
        0xd
        0xf
        0x12
        0x15
        0x18
        0x1a
        0x1d
    .end array-data

    .line 44
    :array_2
    .array-data 4
        0x2
        0x5
        0x7
        0xa
        0xd
        0x10
        0x12
        0x15
        0x18
        0x1a
        0x1d
    .end array-data

    .line 63
    :array_3
    .array-data 4
        0x2
        0x5
        0x7
        0xa
        0xd
        0x10
        0x12
        0x15
        0x18
        0x1a
        0x1d
    .end array-data

    .line 82
    :array_4
    .array-data 4
        0x2
        0x5
        0x8
        0xa
        0xd
        0x10
        0x13
        0x15
        0x18
        0x1b
        0x1d
    .end array-data

    .line 101
    :array_5
    .array-data 4
        0x2
        0x5
        0x8
        0xa
        0xd
        0x10
        0x13
        0x15
        0x18
        0x1b
        0x1d
    .end array-data

    .line 120
    :array_6
    .array-data 4
        0x2
        0x5
        0x8
        0xb
        0xd
        0x10
        0x13
        0x15
        0x18
        0x1b
        0x1e
    .end array-data

    .line 138
    :array_7
    .array-data 4
        0x2
        0x5
        0x8
        0xb
        0xd
        0x10
        0x13
        0x15
        0x18
        0x1b
        0x1e
    .end array-data
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;[IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[IZ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    new-instance p1, Lnet/time4j/calendar/w$a;

    .line 6
    const/4 p2, 0x0

    .line 7
    invoke-direct {p1, p3, p4, p5, p2}, Lnet/time4j/calendar/w$a;-><init>(Ljava/lang/String;[IZI)V

    .line 10
    iput-object p1, p0, Lnet/time4j/calendar/w;->calsys:Lnet/time4j/calendar/w$a;

    .line 12
    return-void
.end method

.method static synthetic a()I
    .locals 1

    .prologue
    .line 1
    sget v0, Lnet/time4j/calendar/w;->MAX_YEAR:I

    .line 3
    return v0
.end method

.method static synthetic b()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Lnet/time4j/calendar/w;->START_622_07_16:J

    .line 3
    return-wide v0
.end method

.method static synthetic c()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Lnet/time4j/calendar/w;->START_622_07_15:J

    .line 3
    return-wide v0
.end method

.method static synthetic d()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Lnet/time4j/calendar/w;->CIVIL_1600_12_29:J

    .line 3
    return-wide v0
.end method

.method static synthetic e()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Lnet/time4j/calendar/w;->ASTRO_1600_12_29:J

    .line 3
    return-wide v0
.end method

.method static synthetic f()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Lnet/time4j/calendar/w;->LENGTH_OF_30_YEAR_CYCLE:J

    .line 3
    return-wide v0
.end method

.method public static valueOf(Ljava/lang/String;)Lnet/time4j/calendar/w;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnet/time4j/calendar/w;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lnet/time4j/calendar/w;

    .line 9
    return-object p0
.end method

.method public static values()[Lnet/time4j/calendar/w;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/w;->$VALUES:[Lnet/time4j/calendar/w;

    .line 3
    invoke-virtual {v0}, [Lnet/time4j/calendar/w;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnet/time4j/calendar/w;

    .line 9
    return-object v0
.end method


# virtual methods
.method g(I)Lnet/time4j/calendar/o;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lnet/time4j/calendar/o<",
            "Lnet/time4j/calendar/HijriCalendar;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    iget-object p1, p0, Lnet/time4j/calendar/w;->calsys:Lnet/time4j/calendar/w$a;

    .line 5
    return-object p1

    .line 6
    :cond_0
    iget-object v0, p0, Lnet/time4j/calendar/w;->calsys:Lnet/time4j/calendar/w$a;

    .line 8
    invoke-static {v0}, Lnet/time4j/calendar/w$a;->i(Lnet/time4j/calendar/w$a;)Ljava/lang/String;

    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0, p1}, Lnet/time4j/calendar/v;->d(Ljava/lang/String;I)Lnet/time4j/calendar/v;

    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Lnet/time4j/calendar/w$a;

    .line 18
    invoke-virtual {v0}, Lnet/time4j/calendar/v;->t()Ljava/lang/String;

    .line 21
    move-result-object v0

    .line 22
    iget-object v2, p0, Lnet/time4j/calendar/w;->calsys:Lnet/time4j/calendar/w$a;

    .line 24
    invoke-static {v2}, Lnet/time4j/calendar/w$a;->j(Lnet/time4j/calendar/w$a;)[I

    .line 27
    move-result-object v2

    .line 28
    iget-object v3, p0, Lnet/time4j/calendar/w;->calsys:Lnet/time4j/calendar/w$a;

    .line 30
    invoke-static {v3}, Lnet/time4j/calendar/w$a;->k(Lnet/time4j/calendar/w$a;)Z

    .line 33
    move-result v3

    .line 34
    invoke-direct {v1, v0, v2, v3, p1}, Lnet/time4j/calendar/w$a;-><init>(Ljava/lang/String;[IZI)V

    .line 37
    return-object v1
.end method

.method public t()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/w;->calsys:Lnet/time4j/calendar/w$a;

    .line 3
    invoke-static {v0}, Lnet/time4j/calendar/w$a;->i(Lnet/time4j/calendar/w$a;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
