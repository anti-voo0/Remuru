.class public final enum Lcom/google/zxing/qrcode/decoder/h;
.super Ljava/lang/Enum;
.source "Mode.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/zxing/qrcode/decoder/h;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/google/zxing/qrcode/decoder/h;

.field public static final enum ALPHANUMERIC:Lcom/google/zxing/qrcode/decoder/h;

.field public static final enum BYTE:Lcom/google/zxing/qrcode/decoder/h;

.field public static final enum ECI:Lcom/google/zxing/qrcode/decoder/h;

.field public static final enum FNC1_FIRST_POSITION:Lcom/google/zxing/qrcode/decoder/h;

.field public static final enum FNC1_SECOND_POSITION:Lcom/google/zxing/qrcode/decoder/h;

.field public static final enum HANZI:Lcom/google/zxing/qrcode/decoder/h;

.field public static final enum KANJI:Lcom/google/zxing/qrcode/decoder/h;

.field public static final enum NUMERIC:Lcom/google/zxing/qrcode/decoder/h;

.field public static final enum STRUCTURED_APPEND:Lcom/google/zxing/qrcode/decoder/h;

.field public static final enum TERMINATOR:Lcom/google/zxing/qrcode/decoder/h;


# instance fields
.field private final bits:I

.field private final characterCountBitsForVersions:[I


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .prologue
    .line 1
    new-instance v0, Lcom/google/zxing/qrcode/decoder/h;

    .line 3
    const/4 v1, 0x0

    .line 4
    filled-new-array {v1, v1, v1}, [I

    .line 7
    move-result-object v2

    .line 8
    const-string v3, "TERMINATOR"

    .line 10
    invoke-direct {v0, v3, v1, v2, v1}, Lcom/google/zxing/qrcode/decoder/h;-><init>(Ljava/lang/String;I[II)V

    .line 13
    sput-object v0, Lcom/google/zxing/qrcode/decoder/h;->TERMINATOR:Lcom/google/zxing/qrcode/decoder/h;

    .line 15
    new-instance v2, Lcom/google/zxing/qrcode/decoder/h;

    .line 17
    const/16 v3, 0xe

    .line 19
    const/16 v4, 0xa

    .line 21
    const/16 v5, 0xc

    .line 23
    filled-new-array {v4, v5, v3}, [I

    .line 26
    move-result-object v3

    .line 27
    const-string v6, "NUMERIC"

    .line 29
    const/4 v7, 0x1

    .line 30
    invoke-direct {v2, v6, v7, v3, v7}, Lcom/google/zxing/qrcode/decoder/h;-><init>(Ljava/lang/String;I[II)V

    .line 33
    sput-object v2, Lcom/google/zxing/qrcode/decoder/h;->NUMERIC:Lcom/google/zxing/qrcode/decoder/h;

    .line 35
    move-object v3, v2

    .line 36
    new-instance v2, Lcom/google/zxing/qrcode/decoder/h;

    .line 38
    const/16 v6, 0x9

    .line 40
    const/16 v7, 0xb

    .line 42
    const/16 v8, 0xd

    .line 44
    filled-new-array {v6, v7, v8}, [I

    .line 47
    move-result-object v7

    .line 48
    const-string v9, "ALPHANUMERIC"

    .line 50
    const/4 v10, 0x2

    .line 51
    invoke-direct {v2, v9, v10, v7, v10}, Lcom/google/zxing/qrcode/decoder/h;-><init>(Ljava/lang/String;I[II)V

    .line 54
    sput-object v2, Lcom/google/zxing/qrcode/decoder/h;->ALPHANUMERIC:Lcom/google/zxing/qrcode/decoder/h;

    .line 56
    move-object v7, v3

    .line 57
    new-instance v3, Lcom/google/zxing/qrcode/decoder/h;

    .line 59
    const/4 v9, 0x3

    .line 60
    filled-new-array {v1, v1, v1}, [I

    .line 63
    move-result-object v10

    .line 64
    const-string v11, "STRUCTURED_APPEND"

    .line 66
    invoke-direct {v3, v11, v9, v10, v9}, Lcom/google/zxing/qrcode/decoder/h;-><init>(Ljava/lang/String;I[II)V

    .line 69
    sput-object v3, Lcom/google/zxing/qrcode/decoder/h;->STRUCTURED_APPEND:Lcom/google/zxing/qrcode/decoder/h;

    .line 71
    new-instance v9, Lcom/google/zxing/qrcode/decoder/h;

    .line 73
    const/16 v10, 0x10

    .line 75
    const/16 v11, 0x8

    .line 77
    filled-new-array {v11, v10, v10}, [I

    .line 80
    move-result-object v10

    .line 81
    const-string v12, "BYTE"

    .line 83
    const/4 v13, 0x4

    .line 84
    invoke-direct {v9, v12, v13, v10, v13}, Lcom/google/zxing/qrcode/decoder/h;-><init>(Ljava/lang/String;I[II)V

    .line 87
    sput-object v9, Lcom/google/zxing/qrcode/decoder/h;->BYTE:Lcom/google/zxing/qrcode/decoder/h;

    .line 89
    new-instance v10, Lcom/google/zxing/qrcode/decoder/h;

    .line 91
    filled-new-array {v1, v1, v1}, [I

    .line 94
    move-result-object v12

    .line 95
    const-string v13, "ECI"

    .line 97
    const/4 v14, 0x5

    .line 98
    const/4 v15, 0x7

    .line 99
    invoke-direct {v10, v13, v14, v12, v15}, Lcom/google/zxing/qrcode/decoder/h;-><init>(Ljava/lang/String;I[II)V

    .line 102
    sput-object v10, Lcom/google/zxing/qrcode/decoder/h;->ECI:Lcom/google/zxing/qrcode/decoder/h;

    .line 104
    new-instance v12, Lcom/google/zxing/qrcode/decoder/h;

    .line 106
    const/4 v13, 0x6

    .line 107
    filled-new-array {v11, v4, v5}, [I

    .line 110
    move-result-object v8

    .line 111
    const-string v4, "KANJI"

    .line 113
    invoke-direct {v12, v4, v13, v8, v11}, Lcom/google/zxing/qrcode/decoder/h;-><init>(Ljava/lang/String;I[II)V

    .line 116
    sput-object v12, Lcom/google/zxing/qrcode/decoder/h;->KANJI:Lcom/google/zxing/qrcode/decoder/h;

    .line 118
    move-object v4, v7

    .line 119
    new-instance v7, Lcom/google/zxing/qrcode/decoder/h;

    .line 121
    const-string v8, "FNC1_FIRST_POSITION"

    .line 123
    filled-new-array {v1, v1, v1}, [I

    .line 126
    move-result-object v13

    .line 127
    invoke-direct {v7, v8, v15, v13, v14}, Lcom/google/zxing/qrcode/decoder/h;-><init>(Ljava/lang/String;I[II)V

    .line 130
    sput-object v7, Lcom/google/zxing/qrcode/decoder/h;->FNC1_FIRST_POSITION:Lcom/google/zxing/qrcode/decoder/h;

    .line 132
    new-instance v8, Lcom/google/zxing/qrcode/decoder/h;

    .line 134
    const-string v13, "FNC1_SECOND_POSITION"

    .line 136
    filled-new-array {v1, v1, v1}, [I

    .line 139
    move-result-object v1

    .line 140
    invoke-direct {v8, v13, v11, v1, v6}, Lcom/google/zxing/qrcode/decoder/h;-><init>(Ljava/lang/String;I[II)V

    .line 143
    sput-object v8, Lcom/google/zxing/qrcode/decoder/h;->FNC1_SECOND_POSITION:Lcom/google/zxing/qrcode/decoder/h;

    .line 145
    move-object v1, v4

    .line 146
    move-object v4, v9

    .line 147
    new-instance v9, Lcom/google/zxing/qrcode/decoder/h;

    .line 149
    const-string v13, "HANZI"

    .line 151
    const/16 v14, 0xa

    .line 153
    filled-new-array {v11, v14, v5}, [I

    .line 156
    move-result-object v5

    .line 157
    const/16 v11, 0xd

    .line 159
    invoke-direct {v9, v13, v6, v5, v11}, Lcom/google/zxing/qrcode/decoder/h;-><init>(Ljava/lang/String;I[II)V

    .line 162
    sput-object v9, Lcom/google/zxing/qrcode/decoder/h;->HANZI:Lcom/google/zxing/qrcode/decoder/h;

    .line 164
    move-object v5, v10

    .line 165
    move-object v6, v12

    .line 166
    filled-new-array/range {v0 .. v9}, [Lcom/google/zxing/qrcode/decoder/h;

    .line 169
    move-result-object v0

    .line 170
    sput-object v0, Lcom/google/zxing/qrcode/decoder/h;->$VALUES:[Lcom/google/zxing/qrcode/decoder/h;

    .line 172
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I[II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([II)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput-object p3, p0, Lcom/google/zxing/qrcode/decoder/h;->characterCountBitsForVersions:[I

    .line 6
    iput p4, p0, Lcom/google/zxing/qrcode/decoder/h;->bits:I

    .line 8
    return-void
.end method

.method public static a(I)Lcom/google/zxing/qrcode/decoder/h;
    .locals 1

    .prologue
    .line 1
    if-eqz p0, :cond_9

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_8

    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_7

    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p0, v0, :cond_6

    .line 12
    const/4 v0, 0x4

    .line 13
    if-eq p0, v0, :cond_5

    .line 15
    const/4 v0, 0x5

    .line 16
    if-eq p0, v0, :cond_4

    .line 18
    const/4 v0, 0x7

    .line 19
    if-eq p0, v0, :cond_3

    .line 21
    const/16 v0, 0x8

    .line 23
    if-eq p0, v0, :cond_2

    .line 25
    const/16 v0, 0x9

    .line 27
    if-eq p0, v0, :cond_1

    .line 29
    const/16 v0, 0xd

    .line 31
    if-ne p0, v0, :cond_0

    .line 33
    sget-object p0, Lcom/google/zxing/qrcode/decoder/h;->HANZI:Lcom/google/zxing/qrcode/decoder/h;

    .line 35
    return-object p0

    .line 36
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 38
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 41
    throw p0

    .line 42
    :cond_1
    sget-object p0, Lcom/google/zxing/qrcode/decoder/h;->FNC1_SECOND_POSITION:Lcom/google/zxing/qrcode/decoder/h;

    .line 44
    return-object p0

    .line 45
    :cond_2
    sget-object p0, Lcom/google/zxing/qrcode/decoder/h;->KANJI:Lcom/google/zxing/qrcode/decoder/h;

    .line 47
    return-object p0

    .line 48
    :cond_3
    sget-object p0, Lcom/google/zxing/qrcode/decoder/h;->ECI:Lcom/google/zxing/qrcode/decoder/h;

    .line 50
    return-object p0

    .line 51
    :cond_4
    sget-object p0, Lcom/google/zxing/qrcode/decoder/h;->FNC1_FIRST_POSITION:Lcom/google/zxing/qrcode/decoder/h;

    .line 53
    return-object p0

    .line 54
    :cond_5
    sget-object p0, Lcom/google/zxing/qrcode/decoder/h;->BYTE:Lcom/google/zxing/qrcode/decoder/h;

    .line 56
    return-object p0

    .line 57
    :cond_6
    sget-object p0, Lcom/google/zxing/qrcode/decoder/h;->STRUCTURED_APPEND:Lcom/google/zxing/qrcode/decoder/h;

    .line 59
    return-object p0

    .line 60
    :cond_7
    sget-object p0, Lcom/google/zxing/qrcode/decoder/h;->ALPHANUMERIC:Lcom/google/zxing/qrcode/decoder/h;

    .line 62
    return-object p0

    .line 63
    :cond_8
    sget-object p0, Lcom/google/zxing/qrcode/decoder/h;->NUMERIC:Lcom/google/zxing/qrcode/decoder/h;

    .line 65
    return-object p0

    .line 66
    :cond_9
    sget-object p0, Lcom/google/zxing/qrcode/decoder/h;->TERMINATOR:Lcom/google/zxing/qrcode/decoder/h;

    .line 68
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/zxing/qrcode/decoder/h;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/google/zxing/qrcode/decoder/h;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/zxing/qrcode/decoder/h;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/zxing/qrcode/decoder/h;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/zxing/qrcode/decoder/h;->$VALUES:[Lcom/google/zxing/qrcode/decoder/h;

    .line 3
    invoke-virtual {v0}, [Lcom/google/zxing/qrcode/decoder/h;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/zxing/qrcode/decoder/h;

    .line 9
    return-object v0
.end method


# virtual methods
.method public b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/zxing/qrcode/decoder/h;->bits:I

    .line 3
    return v0
.end method

.method public c(Lcom/google/zxing/qrcode/decoder/j;)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/google/zxing/qrcode/decoder/j;->j()I

    .line 4
    move-result p1

    .line 5
    const/16 v0, 0x9

    .line 7
    if-gt p1, v0, :cond_0

    .line 9
    const/4 p1, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/16 v0, 0x1a

    .line 13
    if-gt p1, v0, :cond_1

    .line 15
    const/4 p1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 p1, 0x2

    .line 18
    :goto_0
    iget-object v0, p0, Lcom/google/zxing/qrcode/decoder/h;->characterCountBitsForVersions:[I

    .line 20
    aget p1, v0, p1

    .line 22
    return p1
.end method
