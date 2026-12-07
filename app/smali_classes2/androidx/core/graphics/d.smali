.class public final enum Landroidx/core/graphics/d;
.super Ljava/lang/Enum;
.source "BlendModeCompat.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/core/graphics/d;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Landroidx/core/graphics/d;

.field public static final enum CLEAR:Landroidx/core/graphics/d;

.field public static final enum COLOR:Landroidx/core/graphics/d;
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation
.end field

.field public static final enum COLOR_BURN:Landroidx/core/graphics/d;
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation
.end field

.field public static final enum COLOR_DODGE:Landroidx/core/graphics/d;
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation
.end field

.field public static final enum DARKEN:Landroidx/core/graphics/d;

.field public static final enum DIFFERENCE:Landroidx/core/graphics/d;
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation
.end field

.field public static final enum DST:Landroidx/core/graphics/d;

.field public static final enum DST_ATOP:Landroidx/core/graphics/d;

.field public static final enum DST_IN:Landroidx/core/graphics/d;

.field public static final enum DST_OUT:Landroidx/core/graphics/d;

.field public static final enum DST_OVER:Landroidx/core/graphics/d;

.field public static final enum EXCLUSION:Landroidx/core/graphics/d;
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation
.end field

.field public static final enum HARD_LIGHT:Landroidx/core/graphics/d;
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation
.end field

.field public static final enum HUE:Landroidx/core/graphics/d;
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation
.end field

.field public static final enum LIGHTEN:Landroidx/core/graphics/d;

.field public static final enum LUMINOSITY:Landroidx/core/graphics/d;
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation
.end field

.field public static final enum MODULATE:Landroidx/core/graphics/d;

.field public static final enum MULTIPLY:Landroidx/core/graphics/d;
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation
.end field

.field public static final enum OVERLAY:Landroidx/core/graphics/d;

.field public static final enum PLUS:Landroidx/core/graphics/d;

.field public static final enum SATURATION:Landroidx/core/graphics/d;
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation
.end field

.field public static final enum SCREEN:Landroidx/core/graphics/d;

.field public static final enum SOFT_LIGHT:Landroidx/core/graphics/d;
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation
.end field

.field public static final enum SRC:Landroidx/core/graphics/d;

.field public static final enum SRC_ATOP:Landroidx/core/graphics/d;

.field public static final enum SRC_IN:Landroidx/core/graphics/d;

.field public static final enum SRC_OUT:Landroidx/core/graphics/d;

.field public static final enum SRC_OVER:Landroidx/core/graphics/d;

.field public static final enum XOR:Landroidx/core/graphics/d;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/core/graphics/d;

    .line 3
    const-string v1, "CLEAR"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Landroidx/core/graphics/d;->CLEAR:Landroidx/core/graphics/d;

    .line 11
    new-instance v0, Landroidx/core/graphics/d;

    .line 13
    const-string v1, "SRC"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Landroidx/core/graphics/d;->SRC:Landroidx/core/graphics/d;

    .line 21
    new-instance v0, Landroidx/core/graphics/d;

    .line 23
    const-string v1, "DST"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Landroidx/core/graphics/d;->DST:Landroidx/core/graphics/d;

    .line 31
    new-instance v0, Landroidx/core/graphics/d;

    .line 33
    const-string v1, "SRC_OVER"

    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v0, Landroidx/core/graphics/d;->SRC_OVER:Landroidx/core/graphics/d;

    .line 41
    new-instance v0, Landroidx/core/graphics/d;

    .line 43
    const-string v1, "DST_OVER"

    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v0, Landroidx/core/graphics/d;->DST_OVER:Landroidx/core/graphics/d;

    .line 51
    new-instance v0, Landroidx/core/graphics/d;

    .line 53
    const-string v1, "SRC_IN"

    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 59
    sput-object v0, Landroidx/core/graphics/d;->SRC_IN:Landroidx/core/graphics/d;

    .line 61
    new-instance v0, Landroidx/core/graphics/d;

    .line 63
    const-string v1, "DST_IN"

    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 69
    sput-object v0, Landroidx/core/graphics/d;->DST_IN:Landroidx/core/graphics/d;

    .line 71
    new-instance v0, Landroidx/core/graphics/d;

    .line 73
    const-string v1, "SRC_OUT"

    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 79
    sput-object v0, Landroidx/core/graphics/d;->SRC_OUT:Landroidx/core/graphics/d;

    .line 81
    new-instance v0, Landroidx/core/graphics/d;

    .line 83
    const-string v1, "DST_OUT"

    .line 85
    const/16 v2, 0x8

    .line 87
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 90
    sput-object v0, Landroidx/core/graphics/d;->DST_OUT:Landroidx/core/graphics/d;

    .line 92
    new-instance v0, Landroidx/core/graphics/d;

    .line 94
    const-string v1, "SRC_ATOP"

    .line 96
    const/16 v2, 0x9

    .line 98
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 101
    sput-object v0, Landroidx/core/graphics/d;->SRC_ATOP:Landroidx/core/graphics/d;

    .line 103
    new-instance v0, Landroidx/core/graphics/d;

    .line 105
    const-string v1, "DST_ATOP"

    .line 107
    const/16 v2, 0xa

    .line 109
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 112
    sput-object v0, Landroidx/core/graphics/d;->DST_ATOP:Landroidx/core/graphics/d;

    .line 114
    new-instance v0, Landroidx/core/graphics/d;

    .line 116
    const-string v1, "XOR"

    .line 118
    const/16 v2, 0xb

    .line 120
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 123
    sput-object v0, Landroidx/core/graphics/d;->XOR:Landroidx/core/graphics/d;

    .line 125
    new-instance v0, Landroidx/core/graphics/d;

    .line 127
    const-string v1, "PLUS"

    .line 129
    const/16 v2, 0xc

    .line 131
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 134
    sput-object v0, Landroidx/core/graphics/d;->PLUS:Landroidx/core/graphics/d;

    .line 136
    new-instance v0, Landroidx/core/graphics/d;

    .line 138
    const-string v1, "MODULATE"

    .line 140
    const/16 v2, 0xd

    .line 142
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 145
    sput-object v0, Landroidx/core/graphics/d;->MODULATE:Landroidx/core/graphics/d;

    .line 147
    new-instance v0, Landroidx/core/graphics/d;

    .line 149
    const-string v1, "SCREEN"

    .line 151
    const/16 v2, 0xe

    .line 153
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 156
    sput-object v0, Landroidx/core/graphics/d;->SCREEN:Landroidx/core/graphics/d;

    .line 158
    new-instance v0, Landroidx/core/graphics/d;

    .line 160
    const-string v1, "OVERLAY"

    .line 162
    const/16 v2, 0xf

    .line 164
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 167
    sput-object v0, Landroidx/core/graphics/d;->OVERLAY:Landroidx/core/graphics/d;

    .line 169
    new-instance v0, Landroidx/core/graphics/d;

    .line 171
    const-string v1, "DARKEN"

    .line 173
    const/16 v2, 0x10

    .line 175
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 178
    sput-object v0, Landroidx/core/graphics/d;->DARKEN:Landroidx/core/graphics/d;

    .line 180
    new-instance v0, Landroidx/core/graphics/d;

    .line 182
    const-string v1, "LIGHTEN"

    .line 184
    const/16 v2, 0x11

    .line 186
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 189
    sput-object v0, Landroidx/core/graphics/d;->LIGHTEN:Landroidx/core/graphics/d;

    .line 191
    new-instance v0, Landroidx/core/graphics/d;

    .line 193
    const-string v1, "COLOR_DODGE"

    .line 195
    const/16 v2, 0x12

    .line 197
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 200
    sput-object v0, Landroidx/core/graphics/d;->COLOR_DODGE:Landroidx/core/graphics/d;

    .line 202
    new-instance v0, Landroidx/core/graphics/d;

    .line 204
    const-string v1, "COLOR_BURN"

    .line 206
    const/16 v2, 0x13

    .line 208
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 211
    sput-object v0, Landroidx/core/graphics/d;->COLOR_BURN:Landroidx/core/graphics/d;

    .line 213
    new-instance v0, Landroidx/core/graphics/d;

    .line 215
    const-string v1, "HARD_LIGHT"

    .line 217
    const/16 v2, 0x14

    .line 219
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 222
    sput-object v0, Landroidx/core/graphics/d;->HARD_LIGHT:Landroidx/core/graphics/d;

    .line 224
    new-instance v0, Landroidx/core/graphics/d;

    .line 226
    const-string v1, "SOFT_LIGHT"

    .line 228
    const/16 v2, 0x15

    .line 230
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 233
    sput-object v0, Landroidx/core/graphics/d;->SOFT_LIGHT:Landroidx/core/graphics/d;

    .line 235
    new-instance v0, Landroidx/core/graphics/d;

    .line 237
    const-string v1, "DIFFERENCE"

    .line 239
    const/16 v2, 0x16

    .line 241
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 244
    sput-object v0, Landroidx/core/graphics/d;->DIFFERENCE:Landroidx/core/graphics/d;

    .line 246
    new-instance v0, Landroidx/core/graphics/d;

    .line 248
    const-string v1, "EXCLUSION"

    .line 250
    const/16 v2, 0x17

    .line 252
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 255
    sput-object v0, Landroidx/core/graphics/d;->EXCLUSION:Landroidx/core/graphics/d;

    .line 257
    new-instance v0, Landroidx/core/graphics/d;

    .line 259
    const-string v1, "MULTIPLY"

    .line 261
    const/16 v2, 0x18

    .line 263
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 266
    sput-object v0, Landroidx/core/graphics/d;->MULTIPLY:Landroidx/core/graphics/d;

    .line 268
    new-instance v0, Landroidx/core/graphics/d;

    .line 270
    const-string v1, "HUE"

    .line 272
    const/16 v2, 0x19

    .line 274
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 277
    sput-object v0, Landroidx/core/graphics/d;->HUE:Landroidx/core/graphics/d;

    .line 279
    new-instance v0, Landroidx/core/graphics/d;

    .line 281
    const-string v1, "SATURATION"

    .line 283
    const/16 v2, 0x1a

    .line 285
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 288
    sput-object v0, Landroidx/core/graphics/d;->SATURATION:Landroidx/core/graphics/d;

    .line 290
    new-instance v0, Landroidx/core/graphics/d;

    .line 292
    const-string v1, "COLOR"

    .line 294
    const/16 v2, 0x1b

    .line 296
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 299
    sput-object v0, Landroidx/core/graphics/d;->COLOR:Landroidx/core/graphics/d;

    .line 301
    new-instance v0, Landroidx/core/graphics/d;

    .line 303
    const-string v1, "LUMINOSITY"

    .line 305
    const/16 v2, 0x1c

    .line 307
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 310
    sput-object v0, Landroidx/core/graphics/d;->LUMINOSITY:Landroidx/core/graphics/d;

    .line 312
    invoke-static {}, Landroidx/core/graphics/d;->a()[Landroidx/core/graphics/d;

    .line 315
    move-result-object v0

    .line 316
    sput-object v0, Landroidx/core/graphics/d;->$VALUES:[Landroidx/core/graphics/d;

    .line 318
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    return-void
.end method

.method private static synthetic a()[Landroidx/core/graphics/d;
    .locals 30

    .prologue
    .line 1
    sget-object v1, Landroidx/core/graphics/d;->CLEAR:Landroidx/core/graphics/d;

    .line 3
    sget-object v2, Landroidx/core/graphics/d;->SRC:Landroidx/core/graphics/d;

    .line 5
    sget-object v3, Landroidx/core/graphics/d;->DST:Landroidx/core/graphics/d;

    .line 7
    sget-object v4, Landroidx/core/graphics/d;->SRC_OVER:Landroidx/core/graphics/d;

    .line 9
    sget-object v5, Landroidx/core/graphics/d;->DST_OVER:Landroidx/core/graphics/d;

    .line 11
    sget-object v6, Landroidx/core/graphics/d;->SRC_IN:Landroidx/core/graphics/d;

    .line 13
    sget-object v7, Landroidx/core/graphics/d;->DST_IN:Landroidx/core/graphics/d;

    .line 15
    sget-object v8, Landroidx/core/graphics/d;->SRC_OUT:Landroidx/core/graphics/d;

    .line 17
    sget-object v9, Landroidx/core/graphics/d;->DST_OUT:Landroidx/core/graphics/d;

    .line 19
    sget-object v10, Landroidx/core/graphics/d;->SRC_ATOP:Landroidx/core/graphics/d;

    .line 21
    sget-object v11, Landroidx/core/graphics/d;->DST_ATOP:Landroidx/core/graphics/d;

    .line 23
    sget-object v12, Landroidx/core/graphics/d;->XOR:Landroidx/core/graphics/d;

    .line 25
    sget-object v13, Landroidx/core/graphics/d;->PLUS:Landroidx/core/graphics/d;

    .line 27
    sget-object v14, Landroidx/core/graphics/d;->MODULATE:Landroidx/core/graphics/d;

    .line 29
    sget-object v15, Landroidx/core/graphics/d;->SCREEN:Landroidx/core/graphics/d;

    .line 31
    sget-object v16, Landroidx/core/graphics/d;->OVERLAY:Landroidx/core/graphics/d;

    .line 33
    sget-object v17, Landroidx/core/graphics/d;->DARKEN:Landroidx/core/graphics/d;

    .line 35
    sget-object v18, Landroidx/core/graphics/d;->LIGHTEN:Landroidx/core/graphics/d;

    .line 37
    sget-object v19, Landroidx/core/graphics/d;->COLOR_DODGE:Landroidx/core/graphics/d;

    .line 39
    sget-object v20, Landroidx/core/graphics/d;->COLOR_BURN:Landroidx/core/graphics/d;

    .line 41
    sget-object v21, Landroidx/core/graphics/d;->HARD_LIGHT:Landroidx/core/graphics/d;

    .line 43
    sget-object v22, Landroidx/core/graphics/d;->SOFT_LIGHT:Landroidx/core/graphics/d;

    .line 45
    sget-object v23, Landroidx/core/graphics/d;->DIFFERENCE:Landroidx/core/graphics/d;

    .line 47
    sget-object v24, Landroidx/core/graphics/d;->EXCLUSION:Landroidx/core/graphics/d;

    .line 49
    sget-object v25, Landroidx/core/graphics/d;->MULTIPLY:Landroidx/core/graphics/d;

    .line 51
    sget-object v26, Landroidx/core/graphics/d;->HUE:Landroidx/core/graphics/d;

    .line 53
    sget-object v27, Landroidx/core/graphics/d;->SATURATION:Landroidx/core/graphics/d;

    .line 55
    sget-object v28, Landroidx/core/graphics/d;->COLOR:Landroidx/core/graphics/d;

    .line 57
    sget-object v29, Landroidx/core/graphics/d;->LUMINOSITY:Landroidx/core/graphics/d;

    .line 59
    filled-new-array/range {v1 .. v29}, [Landroidx/core/graphics/d;

    .line 62
    move-result-object v0

    .line 63
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/core/graphics/d;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Landroidx/core/graphics/d;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/core/graphics/d;

    .line 9
    return-object p0
.end method

.method public static values()[Landroidx/core/graphics/d;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/core/graphics/d;->$VALUES:[Landroidx/core/graphics/d;

    .line 3
    invoke-virtual {v0}, [Landroidx/core/graphics/d;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Landroidx/core/graphics/d;

    .line 9
    return-object v0
.end method
