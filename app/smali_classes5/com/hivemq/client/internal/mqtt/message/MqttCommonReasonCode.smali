.class public final enum Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;
.super Ljava/lang/Enum;
.source "MqttCommonReasonCode.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5ReasonCode;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;",
        ">;",
        "Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5ReasonCode;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum BAD_AUTHENTICATION_METHOD:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum CONNECTION_RATE_EXCEEDED:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum IMPLEMENTATION_SPECIFIC_ERROR:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum MALFORMED_PACKET:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum NOT_AUTHORIZED:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum NO_MATCHING_SUBSCRIBERS:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum PACKET_IDENTIFIER_IN_USE:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum PACKET_IDENTIFIER_NOT_FOUND:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum PACKET_TOO_LARGE:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum PAYLOAD_FORMAT_INVALID:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum PROTOCOL_ERROR:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum QOS_NOT_SUPPORTED:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum QUOTA_EXCEEDED:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum RETAIN_NOT_SUPPORTED:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum SERVER_BUSY:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum SERVER_MOVED:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum SHARED_SUBSCRIPTIONS_NOT_SUPPORTED:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum SUBSCRIPTION_IDENTIFIERS_NOT_SUPPORTED:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum SUCCESS:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum TOPIC_FILTER_INVALID:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum TOPIC_NAME_INVALID:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum UNSPECIFIED_ERROR:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum USE_ANOTHER_SERVER:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

.field public static final enum WILDCARD_SUBSCRIPTIONS_NOT_SUPPORTED:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;


# instance fields
.field private final code:I


# direct methods
.method static constructor <clinit>()V
    .locals 27

    .prologue
    .line 1
    new-instance v1, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 3
    const-string v0, "SUCCESS"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v0, v2, v2}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 9
    sput-object v1, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->SUCCESS:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 11
    new-instance v2, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 13
    const-string v0, "NO_MATCHING_SUBSCRIBERS"

    .line 15
    const/4 v3, 0x1

    .line 16
    const/16 v4, 0x10

    .line 18
    invoke-direct {v2, v0, v3, v4}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 21
    sput-object v2, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->NO_MATCHING_SUBSCRIBERS:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 23
    new-instance v3, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 25
    const/4 v0, 0x2

    .line 26
    const/16 v5, 0x80

    .line 28
    const-string v6, "UNSPECIFIED_ERROR"

    .line 30
    invoke-direct {v3, v6, v0, v5}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 33
    sput-object v3, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->UNSPECIFIED_ERROR:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 35
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 37
    const/4 v5, 0x3

    .line 38
    const/16 v6, 0x81

    .line 40
    const-string v7, "MALFORMED_PACKET"

    .line 42
    invoke-direct {v0, v7, v5, v6}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 45
    sput-object v0, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->MALFORMED_PACKET:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 47
    new-instance v5, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 49
    const/4 v6, 0x4

    .line 50
    const/16 v7, 0x82

    .line 52
    const-string v8, "PROTOCOL_ERROR"

    .line 54
    invoke-direct {v5, v8, v6, v7}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 57
    sput-object v5, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->PROTOCOL_ERROR:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 59
    new-instance v6, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 61
    const/4 v7, 0x5

    .line 62
    const/16 v8, 0x83

    .line 64
    const-string v9, "IMPLEMENTATION_SPECIFIC_ERROR"

    .line 66
    invoke-direct {v6, v9, v7, v8}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 69
    sput-object v6, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->IMPLEMENTATION_SPECIFIC_ERROR:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 71
    new-instance v7, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 73
    const/4 v8, 0x6

    .line 74
    const/16 v9, 0x87

    .line 76
    const-string v10, "NOT_AUTHORIZED"

    .line 78
    invoke-direct {v7, v10, v8, v9}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 81
    sput-object v7, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->NOT_AUTHORIZED:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 83
    new-instance v8, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 85
    const/4 v9, 0x7

    .line 86
    const/16 v10, 0x89

    .line 88
    const-string v11, "SERVER_BUSY"

    .line 90
    invoke-direct {v8, v11, v9, v10}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 93
    sput-object v8, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->SERVER_BUSY:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 95
    new-instance v9, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 97
    const/16 v10, 0x8

    .line 99
    const/16 v11, 0x8c

    .line 101
    const-string v12, "BAD_AUTHENTICATION_METHOD"

    .line 103
    invoke-direct {v9, v12, v10, v11}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 106
    sput-object v9, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->BAD_AUTHENTICATION_METHOD:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 108
    new-instance v10, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 110
    const/16 v11, 0x9

    .line 112
    const/16 v12, 0x8f

    .line 114
    const-string v13, "TOPIC_FILTER_INVALID"

    .line 116
    invoke-direct {v10, v13, v11, v12}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 119
    sput-object v10, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->TOPIC_FILTER_INVALID:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 121
    new-instance v11, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 123
    const/16 v12, 0xa

    .line 125
    const/16 v13, 0x90

    .line 127
    const-string v14, "TOPIC_NAME_INVALID"

    .line 129
    invoke-direct {v11, v14, v12, v13}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 132
    sput-object v11, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->TOPIC_NAME_INVALID:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 134
    new-instance v12, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 136
    const/16 v13, 0xb

    .line 138
    const/16 v14, 0x91

    .line 140
    const-string v15, "PACKET_IDENTIFIER_IN_USE"

    .line 142
    invoke-direct {v12, v15, v13, v14}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 145
    sput-object v12, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->PACKET_IDENTIFIER_IN_USE:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 147
    new-instance v13, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 149
    const/16 v14, 0xc

    .line 151
    const/16 v15, 0x92

    .line 153
    const-string v4, "PACKET_IDENTIFIER_NOT_FOUND"

    .line 155
    invoke-direct {v13, v4, v14, v15}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 158
    sput-object v13, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->PACKET_IDENTIFIER_NOT_FOUND:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 160
    new-instance v14, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 162
    const/16 v4, 0xd

    .line 164
    const/16 v15, 0x95

    .line 166
    move-object/from16 v17, v0

    .line 168
    const-string v0, "PACKET_TOO_LARGE"

    .line 170
    invoke-direct {v14, v0, v4, v15}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 173
    sput-object v14, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->PACKET_TOO_LARGE:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 175
    new-instance v15, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 177
    const/16 v0, 0xe

    .line 179
    const/16 v4, 0x97

    .line 181
    move-object/from16 v18, v1

    .line 183
    const-string v1, "QUOTA_EXCEEDED"

    .line 185
    invoke-direct {v15, v1, v0, v4}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 188
    sput-object v15, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->QUOTA_EXCEEDED:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 190
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 192
    const/16 v1, 0xf

    .line 194
    const/16 v4, 0x99

    .line 196
    move-object/from16 v19, v2

    .line 198
    const-string v2, "PAYLOAD_FORMAT_INVALID"

    .line 200
    invoke-direct {v0, v2, v1, v4}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 203
    sput-object v0, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->PAYLOAD_FORMAT_INVALID:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 205
    new-instance v1, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 207
    const-string v2, "RETAIN_NOT_SUPPORTED"

    .line 209
    const/16 v4, 0x9a

    .line 211
    move-object/from16 v20, v0

    .line 213
    const/16 v0, 0x10

    .line 215
    invoke-direct {v1, v2, v0, v4}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 218
    sput-object v1, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->RETAIN_NOT_SUPPORTED:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 220
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 222
    const/16 v2, 0x11

    .line 224
    const/16 v4, 0x9b

    .line 226
    move-object/from16 v16, v1

    .line 228
    const-string v1, "QOS_NOT_SUPPORTED"

    .line 230
    invoke-direct {v0, v1, v2, v4}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 233
    sput-object v0, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->QOS_NOT_SUPPORTED:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 235
    new-instance v1, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 237
    const/16 v2, 0x12

    .line 239
    const/16 v4, 0x9c

    .line 241
    move-object/from16 v21, v0

    .line 243
    const-string v0, "USE_ANOTHER_SERVER"

    .line 245
    invoke-direct {v1, v0, v2, v4}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 248
    sput-object v1, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->USE_ANOTHER_SERVER:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 250
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 252
    const/16 v2, 0x13

    .line 254
    const/16 v4, 0x9d

    .line 256
    move-object/from16 v22, v1

    .line 258
    const-string v1, "SERVER_MOVED"

    .line 260
    invoke-direct {v0, v1, v2, v4}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 263
    sput-object v0, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->SERVER_MOVED:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 265
    new-instance v1, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 267
    const/16 v2, 0x14

    .line 269
    const/16 v4, 0x9e

    .line 271
    move-object/from16 v23, v0

    .line 273
    const-string v0, "SHARED_SUBSCRIPTIONS_NOT_SUPPORTED"

    .line 275
    invoke-direct {v1, v0, v2, v4}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 278
    sput-object v1, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->SHARED_SUBSCRIPTIONS_NOT_SUPPORTED:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 280
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 282
    const/16 v2, 0x15

    .line 284
    const/16 v4, 0x9f

    .line 286
    move-object/from16 v24, v1

    .line 288
    const-string v1, "CONNECTION_RATE_EXCEEDED"

    .line 290
    invoke-direct {v0, v1, v2, v4}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 293
    sput-object v0, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->CONNECTION_RATE_EXCEEDED:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 295
    new-instance v1, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 297
    const/16 v2, 0x16

    .line 299
    const/16 v4, 0xa1

    .line 301
    move-object/from16 v25, v0

    .line 303
    const-string v0, "SUBSCRIPTION_IDENTIFIERS_NOT_SUPPORTED"

    .line 305
    invoke-direct {v1, v0, v2, v4}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 308
    sput-object v1, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->SUBSCRIPTION_IDENTIFIERS_NOT_SUPPORTED:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 310
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 312
    const/16 v2, 0x17

    .line 314
    const/16 v4, 0xa2

    .line 316
    move-object/from16 v26, v1

    .line 318
    const-string v1, "WILDCARD_SUBSCRIPTIONS_NOT_SUPPORTED"

    .line 320
    invoke-direct {v0, v1, v2, v4}, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;-><init>(Ljava/lang/String;II)V

    .line 323
    sput-object v0, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->WILDCARD_SUBSCRIPTIONS_NOT_SUPPORTED:Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 325
    move-object/from16 v4, v17

    .line 327
    move-object/from16 v1, v18

    .line 329
    move-object/from16 v2, v19

    .line 331
    move-object/from16 v18, v21

    .line 333
    move-object/from16 v19, v22

    .line 335
    move-object/from16 v21, v24

    .line 337
    move-object/from16 v22, v25

    .line 339
    move-object/from16 v24, v0

    .line 341
    move-object/from16 v17, v16

    .line 343
    move-object/from16 v16, v20

    .line 345
    move-object/from16 v20, v23

    .line 347
    move-object/from16 v23, v26

    .line 349
    filled-new-array/range {v1 .. v24}, [Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 352
    move-result-object v0

    .line 353
    sput-object v0, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->$VALUES:[Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 355
    return-void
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
    iput p3, p0, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->code:I

    .line 6
    return-void
.end method

.method public static allErrors(Lcom/hivemq/client/internal/util/collections/ImmutableList;)Z
    .locals 3
    .param p0    # Lcom/hivemq/client/internal/util/collections/ImmutableList;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/util/collections/ImmutableList<",
            "+",
            "Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5ReasonCode;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 6
    move-result v2

    .line 7
    if-ge v1, v2, :cond_1

    .line 9
    invoke-interface {p0, v1}, Lcom/hivemq/client/internal/util/collections/ImmutableList;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5ReasonCode;

    .line 15
    invoke-interface {v2}, Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5ReasonCode;->isError()Z

    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 21
    return v0

    .line 22
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 p0, 0x1

    .line 26
    return p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->$VALUES:[Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 3
    invoke-virtual {v0}, [Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;

    .line 9
    return-object v0
.end method


# virtual methods
.method public getCode()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/message/MqttCommonReasonCode;->code:I

    .line 3
    return v0
.end method
