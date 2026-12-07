.class public enum Lnet/time4j/format/j;
.super Ljava/lang/Enum;
.source "NumberSystem.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lnet/time4j/format/j;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lnet/time4j/format/j;

.field public static final enum ARABIC:Lnet/time4j/format/j;

.field public static final enum ARABIC_INDIC:Lnet/time4j/format/j;

.field public static final enum ARABIC_INDIC_EXT:Lnet/time4j/format/j;

.field public static final enum BENGALI:Lnet/time4j/format/j;

.field public static final enum DEVANAGARI:Lnet/time4j/format/j;

.field public static final enum DOZENAL:Lnet/time4j/format/j;

.field private static final D_FACTORS:[I

.field public static final enum ETHIOPIC:Lnet/time4j/format/j;

.field private static final ETHIOPIC_HUNDRED:C = '\u137b'

.field private static final ETHIOPIC_ONE:C = '\u1369'

.field private static final ETHIOPIC_TEN:C = '\u1372'

.field private static final ETHIOPIC_TEN_THOUSAND:C = '\u137c'

.field public static final enum GUJARATI:Lnet/time4j/format/j;

.field public static final enum JAPANESE:Lnet/time4j/format/j;

.field public static final enum KHMER:Lnet/time4j/format/j;

.field private static final LETTERS:[Ljava/lang/String;

.field public static final enum MYANMAR:Lnet/time4j/format/j;

.field private static final NUMBERS:[I

.field public static final enum ORYA:Lnet/time4j/format/j;

.field public static final enum ROMAN:Lnet/time4j/format/j;

.field public static final enum TELUGU:Lnet/time4j/format/j;

.field public static final enum THAI:Lnet/time4j/format/j;


# instance fields
.field private final code:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 33

    .prologue
    .line 1
    const/16 v2, 0xb

    .line 3
    const/16 v3, 0x8

    .line 5
    const/4 v4, 0x7

    .line 6
    const/4 v5, 0x6

    .line 7
    const/4 v6, 0x3

    .line 8
    const/4 v7, 0x2

    .line 9
    const/4 v8, 0x0

    .line 10
    const/16 v10, 0xa

    .line 12
    const/16 v11, 0x9

    .line 14
    const/4 v12, 0x5

    .line 15
    const/4 v13, 0x4

    .line 16
    const/4 v14, 0x1

    .line 17
    new-instance v15, Lnet/time4j/format/j$g;

    .line 19
    const-string v0, "ARABIC"

    .line 21
    const-string v9, "latn"

    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-direct {v15, v0, v8, v9, v1}, Lnet/time4j/format/j;-><init>(Ljava/lang/String;ILjava/lang/String;Lnet/time4j/format/j$g;)V

    .line 27
    sput-object v15, Lnet/time4j/format/j;->ARABIC:Lnet/time4j/format/j;

    .line 29
    new-instance v0, Lnet/time4j/format/j$h;

    .line 31
    const-string v9, "ARABIC_INDIC"

    .line 33
    move/from16 v18, v8

    .line 35
    const-string v8, "arab"

    .line 37
    invoke-direct {v0, v9, v14, v8, v1}, Lnet/time4j/format/j;-><init>(Ljava/lang/String;ILjava/lang/String;Lnet/time4j/format/j$g;)V

    .line 40
    sput-object v0, Lnet/time4j/format/j;->ARABIC_INDIC:Lnet/time4j/format/j;

    .line 42
    new-instance v8, Lnet/time4j/format/j$i;

    .line 44
    const-string v9, "ARABIC_INDIC_EXT"

    .line 46
    move/from16 v19, v14

    .line 48
    const-string v14, "arabext"

    .line 50
    invoke-direct {v8, v9, v7, v14, v1}, Lnet/time4j/format/j;-><init>(Ljava/lang/String;ILjava/lang/String;Lnet/time4j/format/j$g;)V

    .line 53
    sput-object v8, Lnet/time4j/format/j;->ARABIC_INDIC_EXT:Lnet/time4j/format/j;

    .line 55
    new-instance v9, Lnet/time4j/format/j$j;

    .line 57
    const-string v14, "BENGALI"

    .line 59
    move/from16 v20, v7

    .line 61
    const-string v7, "beng"

    .line 63
    invoke-direct {v9, v14, v6, v7, v1}, Lnet/time4j/format/j;-><init>(Ljava/lang/String;ILjava/lang/String;Lnet/time4j/format/j$g;)V

    .line 66
    sput-object v9, Lnet/time4j/format/j;->BENGALI:Lnet/time4j/format/j;

    .line 68
    new-instance v7, Lnet/time4j/format/j$k;

    .line 70
    const-string v14, "DEVANAGARI"

    .line 72
    move/from16 v21, v6

    .line 74
    const-string v6, "deva"

    .line 76
    invoke-direct {v7, v14, v13, v6, v1}, Lnet/time4j/format/j;-><init>(Ljava/lang/String;ILjava/lang/String;Lnet/time4j/format/j$g;)V

    .line 79
    sput-object v7, Lnet/time4j/format/j;->DEVANAGARI:Lnet/time4j/format/j;

    .line 81
    new-instance v6, Lnet/time4j/format/j$l;

    .line 83
    const-string v14, "DOZENAL"

    .line 85
    move/from16 v22, v13

    .line 87
    const-string v13, "dozenal"

    .line 89
    invoke-direct {v6, v14, v12, v13, v1}, Lnet/time4j/format/j;-><init>(Ljava/lang/String;ILjava/lang/String;Lnet/time4j/format/j$g;)V

    .line 92
    sput-object v6, Lnet/time4j/format/j;->DOZENAL:Lnet/time4j/format/j;

    .line 94
    new-instance v13, Lnet/time4j/format/j$m;

    .line 96
    const-string v14, "ETHIOPIC"

    .line 98
    move/from16 v23, v12

    .line 100
    const-string v12, "ethiopic"

    .line 102
    invoke-direct {v13, v14, v5, v12, v1}, Lnet/time4j/format/j;-><init>(Ljava/lang/String;ILjava/lang/String;Lnet/time4j/format/j$g;)V

    .line 105
    sput-object v13, Lnet/time4j/format/j;->ETHIOPIC:Lnet/time4j/format/j;

    .line 107
    new-instance v12, Lnet/time4j/format/j$n;

    .line 109
    const-string v14, "GUJARATI"

    .line 111
    move/from16 v24, v5

    .line 113
    const-string v5, "gujr"

    .line 115
    invoke-direct {v12, v14, v4, v5, v1}, Lnet/time4j/format/j;-><init>(Ljava/lang/String;ILjava/lang/String;Lnet/time4j/format/j$g;)V

    .line 118
    sput-object v12, Lnet/time4j/format/j;->GUJARATI:Lnet/time4j/format/j;

    .line 120
    new-instance v5, Lnet/time4j/format/j$o;

    .line 122
    const-string v14, "JAPANESE"

    .line 124
    move/from16 v25, v4

    .line 126
    const-string v4, "jpan"

    .line 128
    invoke-direct {v5, v14, v3, v4, v1}, Lnet/time4j/format/j;-><init>(Ljava/lang/String;ILjava/lang/String;Lnet/time4j/format/j$g;)V

    .line 131
    sput-object v5, Lnet/time4j/format/j;->JAPANESE:Lnet/time4j/format/j;

    .line 133
    new-instance v4, Lnet/time4j/format/j$a;

    .line 135
    const-string v14, "KHMER"

    .line 137
    move/from16 v26, v3

    .line 139
    const-string v3, "khmr"

    .line 141
    invoke-direct {v4, v14, v11, v3, v1}, Lnet/time4j/format/j;-><init>(Ljava/lang/String;ILjava/lang/String;Lnet/time4j/format/j$g;)V

    .line 144
    sput-object v4, Lnet/time4j/format/j;->KHMER:Lnet/time4j/format/j;

    .line 146
    new-instance v3, Lnet/time4j/format/j$b;

    .line 148
    const-string v14, "MYANMAR"

    .line 150
    move/from16 v27, v11

    .line 152
    const-string v11, "mymr"

    .line 154
    invoke-direct {v3, v14, v10, v11, v1}, Lnet/time4j/format/j;-><init>(Ljava/lang/String;ILjava/lang/String;Lnet/time4j/format/j$g;)V

    .line 157
    sput-object v3, Lnet/time4j/format/j;->MYANMAR:Lnet/time4j/format/j;

    .line 159
    new-instance v11, Lnet/time4j/format/j$c;

    .line 161
    const-string v14, "ORYA"

    .line 163
    move/from16 v28, v10

    .line 165
    const-string v10, "orya"

    .line 167
    invoke-direct {v11, v14, v2, v10, v1}, Lnet/time4j/format/j;-><init>(Ljava/lang/String;ILjava/lang/String;Lnet/time4j/format/j$g;)V

    .line 170
    sput-object v11, Lnet/time4j/format/j;->ORYA:Lnet/time4j/format/j;

    .line 172
    new-instance v10, Lnet/time4j/format/j$d;

    .line 174
    const-string v14, "ROMAN"

    .line 176
    move/from16 v29, v2

    .line 178
    const-string v2, "roman"

    .line 180
    move-object/from16 v30, v0

    .line 182
    const/16 v0, 0xc

    .line 184
    invoke-direct {v10, v14, v0, v2, v1}, Lnet/time4j/format/j;-><init>(Ljava/lang/String;ILjava/lang/String;Lnet/time4j/format/j$g;)V

    .line 187
    sput-object v10, Lnet/time4j/format/j;->ROMAN:Lnet/time4j/format/j;

    .line 189
    new-instance v0, Lnet/time4j/format/j$e;

    .line 191
    const-string v2, "TELUGU"

    .line 193
    const-string v14, "telu"

    .line 195
    move-object/from16 v31, v3

    .line 197
    const/16 v3, 0xd

    .line 199
    invoke-direct {v0, v2, v3, v14, v1}, Lnet/time4j/format/j;-><init>(Ljava/lang/String;ILjava/lang/String;Lnet/time4j/format/j$g;)V

    .line 202
    sput-object v0, Lnet/time4j/format/j;->TELUGU:Lnet/time4j/format/j;

    .line 204
    new-instance v2, Lnet/time4j/format/j$f;

    .line 206
    const-string v3, "THAI"

    .line 208
    const-string v14, "thai"

    .line 210
    move-object/from16 v32, v0

    .line 212
    const/16 v0, 0xe

    .line 214
    invoke-direct {v2, v3, v0, v14, v1}, Lnet/time4j/format/j;-><init>(Ljava/lang/String;ILjava/lang/String;Lnet/time4j/format/j$g;)V

    .line 217
    sput-object v2, Lnet/time4j/format/j;->THAI:Lnet/time4j/format/j;

    .line 219
    const/16 v0, 0xf

    .line 221
    new-array v0, v0, [Lnet/time4j/format/j;

    .line 223
    aput-object v15, v0, v18

    .line 225
    aput-object v30, v0, v19

    .line 227
    aput-object v8, v0, v20

    .line 229
    aput-object v9, v0, v21

    .line 231
    aput-object v7, v0, v22

    .line 233
    aput-object v6, v0, v23

    .line 235
    aput-object v13, v0, v24

    .line 237
    aput-object v12, v0, v25

    .line 239
    aput-object v5, v0, v26

    .line 241
    aput-object v4, v0, v27

    .line 243
    aput-object v31, v0, v28

    .line 245
    aput-object v11, v0, v29

    .line 247
    const/16 v17, 0xc

    .line 249
    aput-object v10, v0, v17

    .line 251
    const/16 v3, 0xd

    .line 253
    aput-object v32, v0, v3

    .line 255
    const/16 v16, 0xe

    .line 257
    aput-object v2, v0, v16

    .line 259
    sput-object v0, Lnet/time4j/format/j;->$VALUES:[Lnet/time4j/format/j;

    .line 261
    new-array v0, v3, [I

    .line 263
    fill-array-data v0, :array_0

    .line 266
    sput-object v0, Lnet/time4j/format/j;->NUMBERS:[I

    .line 268
    const-string v12, "IV"

    .line 270
    const-string v13, "I"

    .line 272
    const-string v1, "M"

    .line 274
    const-string v2, "CM"

    .line 276
    const-string v3, "D"

    .line 278
    const-string v4, "CD"

    .line 280
    const-string v5, "C"

    .line 282
    const-string v6, "XC"

    .line 284
    const-string v7, "L"

    .line 286
    const-string v8, "XL"

    .line 288
    const-string v9, "X"

    .line 290
    const-string v10, "IX"

    .line 292
    const-string v11, "V"

    .line 294
    filled-new-array/range {v1 .. v13}, [Ljava/lang/String;

    .line 297
    move-result-object v0

    .line 298
    sput-object v0, Lnet/time4j/format/j;->LETTERS:[Ljava/lang/String;

    .line 300
    const/16 v0, 0x6c0

    .line 302
    const/16 v1, 0x5100

    .line 304
    const/16 v2, 0x90

    .line 306
    move/from16 v3, v19

    .line 308
    const/16 v4, 0xc

    .line 310
    filled-new-array {v3, v4, v2, v0, v1}, [I

    .line 313
    move-result-object v0

    .line 314
    sput-object v0, Lnet/time4j/format/j;->D_FACTORS:[I

    .line 316
    return-void

    .line 263
    :array_0
    .array-data 4
        0x3e8
        0x384
        0x1f4
        0x190
        0x64
        0x5a
        0x32
        0x28
        0xa
        0x9
        0x5
        0x4
        0x1
    .end array-data
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 3
    iput-object p3, p0, Lnet/time4j/format/j;->code:Ljava/lang/String;

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;ILjava/lang/String;Lnet/time4j/format/j$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lnet/time4j/format/j;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    return-void
.end method

.method static synthetic a()[I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/j;->D_FACTORS:[I

    .line 3
    return-object v0
.end method

.method static synthetic b(III)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lnet/time4j/format/j;->g(III)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic c()[I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/j;->NUMBERS:[I

    .line 3
    return-object v0
.end method

.method static synthetic d()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/j;->LETTERS:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method static synthetic e(C)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lnet/time4j/format/j;->k(C)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic f(CC)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lnet/time4j/format/j;->m(CC)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static g(III)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Lnet/time4j/base/c;->h(II)I

    .line 4
    move-result p1

    .line 5
    invoke-static {p0, p1}, Lnet/time4j/base/c;->e(II)I

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private static k(C)I
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x43

    .line 3
    if-eq p0, v0, :cond_6

    .line 5
    const/16 v0, 0x44

    .line 7
    if-eq p0, v0, :cond_5

    .line 9
    const/16 v0, 0x49

    .line 11
    if-eq p0, v0, :cond_4

    .line 13
    const/16 v0, 0x56

    .line 15
    if-eq p0, v0, :cond_3

    .line 17
    const/16 v0, 0x58

    .line 19
    if-eq p0, v0, :cond_2

    .line 21
    const/16 v0, 0x4c

    .line 23
    if-eq p0, v0, :cond_1

    .line 25
    const/16 v0, 0x4d

    .line 27
    if-ne p0, v0, :cond_0

    .line 29
    const/16 p0, 0x3e8

    .line 31
    return p0

    .line 32
    :cond_0
    new-instance v0, Ljava/lang/NumberFormatException;

    .line 34
    const-string v1, "Invalid Roman digit: "

    .line 36
    invoke-static {v1, p0}, Landroidx/compose/runtime/tooling/f0;->a(Ljava/lang/String;C)Ljava/lang/String;

    .line 39
    move-result-object p0

    .line 40
    invoke-direct {v0, p0}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 43
    throw v0

    .line 44
    :cond_1
    const/16 p0, 0x32

    .line 46
    return p0

    .line 47
    :cond_2
    const/16 p0, 0xa

    .line 49
    return p0

    .line 50
    :cond_3
    const/4 p0, 0x5

    .line 51
    return p0

    .line 52
    :cond_4
    const/4 p0, 0x1

    .line 53
    return p0

    .line 54
    :cond_5
    const/16 p0, 0x1f4

    .line 56
    return p0

    .line 57
    :cond_6
    const/16 p0, 0x64

    .line 59
    return p0
.end method

.method private static m(CC)Z
    .locals 5

    .prologue
    .line 1
    const/16 v0, 0x43

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eq p0, v0, :cond_6

    .line 7
    const/16 v3, 0x49

    .line 9
    const/16 v4, 0x58

    .line 11
    if-eq p0, v3, :cond_3

    .line 13
    if-eq p0, v4, :cond_0

    .line 15
    return v2

    .line 16
    :cond_0
    if-eq p1, v0, :cond_2

    .line 18
    const/16 p0, 0x4c

    .line 20
    if-ne p1, p0, :cond_1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return v2

    .line 24
    :cond_2
    :goto_0
    return v1

    .line 25
    :cond_3
    if-eq p1, v4, :cond_5

    .line 27
    const/16 p0, 0x56

    .line 29
    if-ne p1, p0, :cond_4

    .line 31
    goto :goto_1

    .line 32
    :cond_4
    return v2

    .line 33
    :cond_5
    :goto_1
    return v1

    .line 34
    :cond_6
    const/16 p0, 0x4d

    .line 36
    if-eq p1, p0, :cond_8

    .line 38
    const/16 p0, 0x44

    .line 40
    if-ne p1, p0, :cond_7

    .line 42
    goto :goto_2

    .line 43
    :cond_7
    return v2

    .line 44
    :cond_8
    :goto_2
    return v1
.end method

.method public static valueOf(Ljava/lang/String;)Lnet/time4j/format/j;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnet/time4j/format/j;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lnet/time4j/format/j;

    .line 9
    return-object p0
.end method

.method public static values()[Lnet/time4j/format/j;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/j;->$VALUES:[Lnet/time4j/format/j;

    .line 3
    invoke-virtual {v0}, [Lnet/time4j/format/j;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnet/time4j/format/j;

    .line 9
    return-object v0
.end method


# virtual methods
.method public h(C)Z
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/format/j;->j()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    move v3, v2

    .line 11
    :goto_0
    if-ge v3, v1, :cond_1

    .line 13
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 16
    move-result v4

    .line 17
    if-ne v4, p1, :cond_0

    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    return v2
.end method

.method public i()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/format/j;->code:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public j()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/AbstractMethodError;

    .line 3
    invoke-direct {v0}, Ljava/lang/AbstractMethodError;-><init>()V

    .line 6
    throw v0
.end method

.method public l()Z
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/AbstractMethodError;

    .line 3
    invoke-direct {v0}, Ljava/lang/AbstractMethodError;-><init>()V

    .line 6
    throw v0
.end method

.method public final n(Ljava/lang/String;)I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    .line 3
    invoke-virtual {p0, p1, v0}, Lnet/time4j/format/j;->o(Ljava/lang/String;Lnet/time4j/format/g;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public o(Ljava/lang/String;Lnet/time4j/format/g;)I
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/format/j;->l()Z

    .line 4
    move-result p2

    .line 5
    if-eqz p2, :cond_2

    .line 7
    invoke-virtual {p0}, Lnet/time4j/format/j;->j()Ljava/lang/String;

    .line 10
    move-result-object p2

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p2, v0}, Ljava/lang/String;->charAt(I)C

    .line 15
    move-result p2

    .line 16
    add-int/lit8 p2, p2, -0x30

    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 26
    move-result v2

    .line 27
    :goto_0
    if-ge v0, v2, :cond_0

    .line 29
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 32
    move-result v3

    .line 33
    sub-int/2addr v3, p2

    .line 34
    int-to-char v3, v3

    .line 35
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 38
    add-int/lit8 v0, v0, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    move-result-object p2

    .line 45
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 48
    move-result p2

    .line 49
    if-ltz p2, :cond_1

    .line 51
    return p2

    .line 52
    :cond_1
    new-instance p2, Ljava/lang/NumberFormatException;

    .line 54
    const-string v0, "Cannot convert negative number: "

    .line 56
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    move-result-object p1

    .line 60
    invoke-direct {p2, p1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 63
    throw p2

    .line 64
    :cond_2
    new-instance p2, Ljava/lang/NumberFormatException;

    .line 66
    const-string v0, "Cannot convert: "

    .line 68
    invoke-static {v0, p1}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 71
    move-result-object p1

    .line 72
    invoke-direct {p2, p1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 75
    throw p2
.end method

.method public p(ILjava/lang/Appendable;)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lnet/time4j/format/j;->q(I)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p2, p1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 8
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public q(I)Ljava/lang/String;
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/format/j;->l()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    if-ltz p1, :cond_1

    .line 9
    invoke-virtual {p0}, Lnet/time4j/format/j;->j()Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 17
    move-result v0

    .line 18
    add-int/lit8 v0, v0, -0x30

    .line 20
    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 23
    move-result-object p1

    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 26
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 32
    move-result v3

    .line 33
    :goto_0
    if-ge v1, v3, :cond_0

    .line 35
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 38
    move-result v4

    .line 39
    add-int/2addr v4, v0

    .line 40
    int-to-char v4, v4

    .line 41
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 44
    add-int/lit8 v1, v1, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    move-result-object p1

    .line 51
    return-object p1

    .line 52
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 54
    const-string v1, "Cannot convert: "

    .line 56
    invoke-static {v1, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 59
    move-result-object p1

    .line 60
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 63
    throw v0
.end method
