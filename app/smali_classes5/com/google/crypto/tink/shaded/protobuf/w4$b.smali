.class public enum Lcom/google/crypto/tink/shaded/protobuf/w4$b;
.super Ljava/lang/Enum;
.source "WireFormat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/shaded/protobuf/w4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4009
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/crypto/tink/shaded/protobuf/w4$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/google/crypto/tink/shaded/protobuf/w4$b;

.field public static final enum BOOL:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

.field public static final enum BYTES:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

.field public static final enum DOUBLE:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

.field public static final enum ENUM:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

.field public static final enum FIXED32:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

.field public static final enum FIXED64:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

.field public static final enum FLOAT:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

.field public static final enum GROUP:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

.field public static final enum INT32:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

.field public static final enum INT64:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

.field public static final enum MESSAGE:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

.field public static final enum SFIXED32:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

.field public static final enum SFIXED64:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

.field public static final enum SINT32:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

.field public static final enum SINT64:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

.field public static final enum STRING:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

.field public static final enum UINT32:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

.field public static final enum UINT64:Lcom/google/crypto/tink/shaded/protobuf/w4$b;


# instance fields
.field private final javaType:Lcom/google/crypto/tink/shaded/protobuf/w4$c;

.field private final wireType:I


# direct methods
.method static constructor <clinit>()V
    .locals 35

    .prologue
    .line 1
    const/16 v4, 0xd

    .line 3
    const/16 v5, 0xc

    .line 5
    new-instance v6, Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 7
    sget-object v7, Lcom/google/crypto/tink/shaded/protobuf/w4$c;->DOUBLE:Lcom/google/crypto/tink/shaded/protobuf/w4$c;

    .line 9
    const-string v8, "DOUBLE"

    .line 11
    const/4 v9, 0x0

    .line 12
    const/4 v10, 0x1

    .line 13
    invoke-direct {v6, v8, v9, v7, v10}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;-><init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;I)V

    .line 16
    sput-object v6, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->DOUBLE:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 18
    new-instance v7, Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 20
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/w4$c;->FLOAT:Lcom/google/crypto/tink/shaded/protobuf/w4$c;

    .line 22
    const-string v11, "FLOAT"

    .line 24
    const/4 v12, 0x5

    .line 25
    invoke-direct {v7, v11, v10, v8, v12}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;-><init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;I)V

    .line 28
    sput-object v7, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->FLOAT:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 30
    new-instance v8, Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 32
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/w4$c;->LONG:Lcom/google/crypto/tink/shaded/protobuf/w4$c;

    .line 34
    const-string v13, "INT64"

    .line 36
    const/4 v14, 0x2

    .line 37
    invoke-direct {v8, v13, v14, v11, v9}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;-><init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;I)V

    .line 40
    sput-object v8, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->INT64:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 42
    new-instance v13, Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 44
    const-string v15, "UINT64"

    .line 46
    move/from16 v16, v14

    .line 48
    const/4 v14, 0x3

    .line 49
    invoke-direct {v13, v15, v14, v11, v9}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;-><init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;I)V

    .line 52
    sput-object v13, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->UINT64:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 54
    new-instance v15, Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 56
    move/from16 v17, v14

    .line 58
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/w4$c;->INT:Lcom/google/crypto/tink/shaded/protobuf/w4$c;

    .line 60
    const-string v0, "INT32"

    .line 62
    const/4 v1, 0x4

    .line 63
    invoke-direct {v15, v0, v1, v14, v9}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;-><init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;I)V

    .line 66
    sput-object v15, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->INT32:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 68
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 70
    move/from16 v20, v1

    .line 72
    const-string v1, "FIXED64"

    .line 74
    invoke-direct {v0, v1, v12, v11, v10}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;-><init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;I)V

    .line 77
    sput-object v0, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->FIXED64:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 79
    new-instance v1, Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 81
    const-string v2, "FIXED32"

    .line 83
    const/4 v10, 0x6

    .line 84
    invoke-direct {v1, v2, v10, v14, v12}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;-><init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;I)V

    .line 87
    sput-object v1, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->FIXED32:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 89
    new-instance v2, Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 91
    move/from16 v23, v10

    .line 93
    const/4 v10, 0x7

    .line 94
    sget-object v3, Lcom/google/crypto/tink/shaded/protobuf/w4$c;->BOOLEAN:Lcom/google/crypto/tink/shaded/protobuf/w4$c;

    .line 96
    const-string v12, "BOOL"

    .line 98
    invoke-direct {v2, v12, v10, v3, v9}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;-><init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;I)V

    .line 101
    sput-object v2, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->BOOL:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 103
    new-instance v26, Lcom/google/crypto/tink/shaded/protobuf/w4$b$a;

    .line 105
    sget-object v29, Lcom/google/crypto/tink/shaded/protobuf/w4$c;->STRING:Lcom/google/crypto/tink/shaded/protobuf/w4$c;

    .line 107
    const/16 v31, 0x0

    .line 109
    const-string v27, "STRING"

    .line 111
    const/16 v28, 0x8

    .line 113
    const/16 v30, 0x2

    .line 115
    invoke-direct/range {v26 .. v31}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;-><init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;ILcom/google/crypto/tink/shaded/protobuf/w4$a;)V

    .line 118
    sput-object v26, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->STRING:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 120
    new-instance v27, Lcom/google/crypto/tink/shaded/protobuf/w4$b$b;

    .line 122
    sget-object v30, Lcom/google/crypto/tink/shaded/protobuf/w4$c;->MESSAGE:Lcom/google/crypto/tink/shaded/protobuf/w4$c;

    .line 124
    const/16 v32, 0x0

    .line 126
    const-string v28, "GROUP"

    .line 128
    const/16 v29, 0x9

    .line 130
    const/16 v31, 0x3

    .line 132
    invoke-direct/range {v27 .. v32}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;-><init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;ILcom/google/crypto/tink/shaded/protobuf/w4$a;)V

    .line 135
    sput-object v27, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->GROUP:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 137
    new-instance v28, Lcom/google/crypto/tink/shaded/protobuf/w4$b$c;

    .line 139
    const/16 v33, 0x0

    .line 141
    const-string v29, "MESSAGE"

    .line 143
    move-object/from16 v31, v30

    .line 145
    const/16 v30, 0xa

    .line 147
    const/16 v32, 0x2

    .line 149
    invoke-direct/range {v28 .. v33}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;-><init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;ILcom/google/crypto/tink/shaded/protobuf/w4$a;)V

    .line 152
    sput-object v28, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->MESSAGE:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 154
    new-instance v29, Lcom/google/crypto/tink/shaded/protobuf/w4$b$d;

    .line 156
    sget-object v32, Lcom/google/crypto/tink/shaded/protobuf/w4$c;->BYTE_STRING:Lcom/google/crypto/tink/shaded/protobuf/w4$c;

    .line 158
    const/16 v34, 0x0

    .line 160
    const-string v30, "BYTES"

    .line 162
    const/16 v31, 0xb

    .line 164
    const/16 v33, 0x2

    .line 166
    invoke-direct/range {v29 .. v34}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;-><init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;ILcom/google/crypto/tink/shaded/protobuf/w4$a;)V

    .line 169
    sput-object v29, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->BYTES:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 171
    new-instance v3, Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 173
    const-string v12, "UINT32"

    .line 175
    invoke-direct {v3, v12, v5, v14, v9}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;-><init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;I)V

    .line 178
    sput-object v3, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->UINT32:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 180
    new-instance v12, Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 182
    move/from16 v30, v5

    .line 184
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/w4$c;->ENUM:Lcom/google/crypto/tink/shaded/protobuf/w4$c;

    .line 186
    move/from16 v31, v10

    .line 188
    const-string v10, "ENUM"

    .line 190
    invoke-direct {v12, v10, v4, v5, v9}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;-><init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;I)V

    .line 193
    sput-object v12, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->ENUM:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 195
    new-instance v5, Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 197
    const-string v10, "SFIXED32"

    .line 199
    move/from16 v32, v4

    .line 201
    const/4 v4, 0x5

    .line 202
    const/16 v9, 0xe

    .line 204
    invoke-direct {v5, v10, v9, v14, v4}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;-><init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;I)V

    .line 207
    sput-object v5, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->SFIXED32:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 209
    new-instance v4, Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 211
    const-string v9, "SFIXED64"

    .line 213
    move-object/from16 v34, v0

    .line 215
    const/16 v0, 0xf

    .line 217
    const/4 v10, 0x1

    .line 218
    invoke-direct {v4, v9, v0, v11, v10}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;-><init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;I)V

    .line 221
    sput-object v4, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->SFIXED64:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 223
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 225
    const-string v9, "SINT32"

    .line 227
    move-object/from16 v33, v1

    .line 229
    const/16 v1, 0x10

    .line 231
    const/4 v10, 0x0

    .line 232
    invoke-direct {v0, v9, v1, v14, v10}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;-><init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;I)V

    .line 235
    sput-object v0, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->SINT32:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 237
    new-instance v1, Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 239
    const-string v9, "SINT64"

    .line 241
    const/16 v14, 0x11

    .line 243
    invoke-direct {v1, v9, v14, v11, v10}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;-><init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;I)V

    .line 246
    sput-object v1, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->SINT64:Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 248
    const/16 v9, 0x12

    .line 250
    new-array v9, v9, [Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 252
    aput-object v6, v9, v10

    .line 254
    const/16 v22, 0x1

    .line 256
    aput-object v7, v9, v22

    .line 258
    aput-object v8, v9, v16

    .line 260
    aput-object v13, v9, v17

    .line 262
    aput-object v15, v9, v20

    .line 264
    const/16 v25, 0x5

    .line 266
    aput-object v34, v9, v25

    .line 268
    aput-object v33, v9, v23

    .line 270
    aput-object v2, v9, v31

    .line 272
    const/16 v2, 0x8

    .line 274
    aput-object v26, v9, v2

    .line 276
    const/16 v2, 0x9

    .line 278
    aput-object v27, v9, v2

    .line 280
    const/16 v2, 0xa

    .line 282
    aput-object v28, v9, v2

    .line 284
    const/16 v2, 0xb

    .line 286
    aput-object v29, v9, v2

    .line 288
    aput-object v3, v9, v30

    .line 290
    aput-object v12, v9, v32

    .line 292
    const/16 v24, 0xe

    .line 294
    aput-object v5, v9, v24

    .line 296
    const/16 v21, 0xf

    .line 298
    aput-object v4, v9, v21

    .line 300
    const/16 v19, 0x10

    .line 302
    aput-object v0, v9, v19

    .line 304
    const/16 v18, 0x11

    .line 306
    aput-object v1, v9, v18

    .line 308
    sput-object v9, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->$VALUES:[Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 310
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x10,
            0x10
        }
        names = {
            "$enum$name",
            "$enum$ordinal",
            "javaType",
            "wireType"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/crypto/tink/shaded/protobuf/w4$c;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 3
    iput-object p3, p0, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->javaType:Lcom/google/crypto/tink/shaded/protobuf/w4$c;

    .line 4
    iput p4, p0, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->wireType:I

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;ILcom/google/crypto/tink/shaded/protobuf/w4$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/google/crypto/tink/shaded/protobuf/w4$b;-><init>(Ljava/lang/String;ILcom/google/crypto/tink/shaded/protobuf/w4$c;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/crypto/tink/shaded/protobuf/w4$b;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8000
        }
        names = {
            "name"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/crypto/tink/shaded/protobuf/w4$b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->$VALUES:[Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 3
    invoke-virtual {v0}, [Lcom/google/crypto/tink/shaded/protobuf/w4$b;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/crypto/tink/shaded/protobuf/w4$b;

    .line 9
    return-object v0
.end method


# virtual methods
.method public a()Lcom/google/crypto/tink/shaded/protobuf/w4$c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->javaType:Lcom/google/crypto/tink/shaded/protobuf/w4$c;

    .line 3
    return-object v0
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/w4$b;->wireType:I

    .line 3
    return v0
.end method

.method public c()Z
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lcom/google/crypto/tink/shaded/protobuf/w4$b$a;

    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 5
    return v0
.end method
