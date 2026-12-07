.class public final enum Lnet/time4j/tz/olson/PACIFIC;
.super Ljava/lang/Enum;
.source "PACIFIC.java"

# interfaces
.implements Lfc/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lnet/time4j/tz/olson/PACIFIC;",
        ">;",
        "Lfc/a;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum APIA:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum AUCKLAND:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum CHATHAM:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum CHUUK:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum EASTER:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum EFATE:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum ENDERBURY:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum FAKAOFO:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum FIJI:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum FUNAFUTI:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum GALAPAGOS:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum GAMBIER:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum GUADALCANAL:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum GUAM:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum HONOLULU:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum JOHNSTON:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum KIRITIMATI:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum KOSRAE:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum KWAJALEIN:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum MAJURO:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum MARQUESAS:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum MIDWAY:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum NAURU:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum NIUE:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum NORFOLK:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum NOUMEA:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum PAGO_PAGO:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum PALAU:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum PITCAIRN:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum POHNPEI:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum PORT_MORESBY:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum RAROTONGA:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum SAIPAN:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum TAHITI:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum TARAWA:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum TONGATAPU:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum WAKE:Lnet/time4j/tz/olson/PACIFIC;

.field public static final enum WALLIS:Lnet/time4j/tz/olson/PACIFIC;


# instance fields
.field private final city:Ljava/lang/String;

.field private final country:Ljava/lang/String;

.field private final id:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 42

    .prologue
    .line 1
    new-instance v1, Lnet/time4j/tz/olson/PACIFIC;

    .line 3
    const-string v0, "Apia"

    .line 5
    const-string v2, "WS"

    .line 7
    const-string v3, "APIA"

    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v1, v3, v4, v0, v2}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 13
    sput-object v1, Lnet/time4j/tz/olson/PACIFIC;->APIA:Lnet/time4j/tz/olson/PACIFIC;

    .line 15
    new-instance v2, Lnet/time4j/tz/olson/PACIFIC;

    .line 17
    const-string v0, "AUCKLAND"

    .line 19
    const/4 v3, 0x1

    .line 20
    const-string v4, "Auckland"

    .line 22
    const-string v5, "NZ"

    .line 24
    invoke-direct {v2, v0, v3, v4, v5}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 27
    sput-object v2, Lnet/time4j/tz/olson/PACIFIC;->AUCKLAND:Lnet/time4j/tz/olson/PACIFIC;

    .line 29
    new-instance v3, Lnet/time4j/tz/olson/PACIFIC;

    .line 31
    const/4 v0, 0x2

    .line 32
    const-string v4, "Chatham"

    .line 34
    const-string v6, "CHATHAM"

    .line 36
    invoke-direct {v3, v6, v0, v4, v5}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 39
    sput-object v3, Lnet/time4j/tz/olson/PACIFIC;->CHATHAM:Lnet/time4j/tz/olson/PACIFIC;

    .line 41
    new-instance v4, Lnet/time4j/tz/olson/PACIFIC;

    .line 43
    const-string v0, "CHUUK"

    .line 45
    const/4 v5, 0x3

    .line 46
    const-string v6, "Chuuk"

    .line 48
    const-string v7, "FM"

    .line 50
    invoke-direct {v4, v0, v5, v6, v7}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 53
    sput-object v4, Lnet/time4j/tz/olson/PACIFIC;->CHUUK:Lnet/time4j/tz/olson/PACIFIC;

    .line 55
    new-instance v5, Lnet/time4j/tz/olson/PACIFIC;

    .line 57
    const-string v0, "Easter"

    .line 59
    const-string v6, "CL"

    .line 61
    const-string v8, "EASTER"

    .line 63
    const/4 v9, 0x4

    .line 64
    invoke-direct {v5, v8, v9, v0, v6}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 67
    sput-object v5, Lnet/time4j/tz/olson/PACIFIC;->EASTER:Lnet/time4j/tz/olson/PACIFIC;

    .line 69
    new-instance v6, Lnet/time4j/tz/olson/PACIFIC;

    .line 71
    const-string v0, "Efate"

    .line 73
    const-string v8, "VU"

    .line 75
    const-string v9, "EFATE"

    .line 77
    const/4 v10, 0x5

    .line 78
    invoke-direct {v6, v9, v10, v0, v8}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 81
    sput-object v6, Lnet/time4j/tz/olson/PACIFIC;->EFATE:Lnet/time4j/tz/olson/PACIFIC;

    .line 83
    new-instance v0, Lnet/time4j/tz/olson/PACIFIC;

    .line 85
    const-string v8, "ENDERBURY"

    .line 87
    const/4 v9, 0x6

    .line 88
    const-string v10, "Enderbury"

    .line 90
    const-string v11, "KI"

    .line 92
    invoke-direct {v0, v8, v9, v10, v11}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 95
    sput-object v0, Lnet/time4j/tz/olson/PACIFIC;->ENDERBURY:Lnet/time4j/tz/olson/PACIFIC;

    .line 97
    new-instance v8, Lnet/time4j/tz/olson/PACIFIC;

    .line 99
    const-string v9, "Fakaofo"

    .line 101
    const-string v10, "TK"

    .line 103
    const-string v12, "FAKAOFO"

    .line 105
    const/4 v13, 0x7

    .line 106
    invoke-direct {v8, v12, v13, v9, v10}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 109
    sput-object v8, Lnet/time4j/tz/olson/PACIFIC;->FAKAOFO:Lnet/time4j/tz/olson/PACIFIC;

    .line 111
    new-instance v9, Lnet/time4j/tz/olson/PACIFIC;

    .line 113
    const-string v10, "Fiji"

    .line 115
    const-string v12, "FJ"

    .line 117
    const-string v13, "FIJI"

    .line 119
    const/16 v14, 0x8

    .line 121
    invoke-direct {v9, v13, v14, v10, v12}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 124
    sput-object v9, Lnet/time4j/tz/olson/PACIFIC;->FIJI:Lnet/time4j/tz/olson/PACIFIC;

    .line 126
    new-instance v10, Lnet/time4j/tz/olson/PACIFIC;

    .line 128
    const-string v12, "Funafuti"

    .line 130
    const-string v13, "TV"

    .line 132
    const-string v14, "FUNAFUTI"

    .line 134
    const/16 v15, 0x9

    .line 136
    invoke-direct {v10, v14, v15, v12, v13}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 139
    sput-object v10, Lnet/time4j/tz/olson/PACIFIC;->FUNAFUTI:Lnet/time4j/tz/olson/PACIFIC;

    .line 141
    new-instance v12, Lnet/time4j/tz/olson/PACIFIC;

    .line 143
    const-string v13, "Galapagos"

    .line 145
    const-string v14, "EC"

    .line 147
    const-string v15, "GALAPAGOS"

    .line 149
    move-object/from16 v16, v0

    .line 151
    const/16 v0, 0xa

    .line 153
    invoke-direct {v12, v15, v0, v13, v14}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 156
    sput-object v12, Lnet/time4j/tz/olson/PACIFIC;->GALAPAGOS:Lnet/time4j/tz/olson/PACIFIC;

    .line 158
    move-object v0, v12

    .line 159
    new-instance v12, Lnet/time4j/tz/olson/PACIFIC;

    .line 161
    const-string v13, "GAMBIER"

    .line 163
    const/16 v14, 0xb

    .line 165
    const-string v15, "Gambier"

    .line 167
    move-object/from16 v17, v0

    .line 169
    const-string v0, "PF"

    .line 171
    invoke-direct {v12, v13, v14, v15, v0}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 174
    sput-object v12, Lnet/time4j/tz/olson/PACIFIC;->GAMBIER:Lnet/time4j/tz/olson/PACIFIC;

    .line 176
    new-instance v13, Lnet/time4j/tz/olson/PACIFIC;

    .line 178
    const-string v14, "Guadalcanal"

    .line 180
    const-string v15, "SB"

    .line 182
    move-object/from16 v18, v1

    .line 184
    const-string v1, "GUADALCANAL"

    .line 186
    move-object/from16 v19, v2

    .line 188
    const/16 v2, 0xc

    .line 190
    invoke-direct {v13, v1, v2, v14, v15}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 193
    sput-object v13, Lnet/time4j/tz/olson/PACIFIC;->GUADALCANAL:Lnet/time4j/tz/olson/PACIFIC;

    .line 195
    new-instance v14, Lnet/time4j/tz/olson/PACIFIC;

    .line 197
    const-string v1, "Guam"

    .line 199
    const-string v2, "GU"

    .line 201
    const-string v15, "GUAM"

    .line 203
    move-object/from16 v20, v3

    .line 205
    const/16 v3, 0xd

    .line 207
    invoke-direct {v14, v15, v3, v1, v2}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 210
    sput-object v14, Lnet/time4j/tz/olson/PACIFIC;->GUAM:Lnet/time4j/tz/olson/PACIFIC;

    .line 212
    new-instance v15, Lnet/time4j/tz/olson/PACIFIC;

    .line 214
    const-string v1, "Honolulu"

    .line 216
    const-string v2, "US"

    .line 218
    const-string v3, "HONOLULU"

    .line 220
    move-object/from16 v21, v4

    .line 222
    const/16 v4, 0xe

    .line 224
    invoke-direct {v15, v3, v4, v1, v2}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 227
    sput-object v15, Lnet/time4j/tz/olson/PACIFIC;->HONOLULU:Lnet/time4j/tz/olson/PACIFIC;

    .line 229
    new-instance v1, Lnet/time4j/tz/olson/PACIFIC;

    .line 231
    const-string v2, "JOHNSTON"

    .line 233
    const/16 v3, 0xf

    .line 235
    const-string v4, "Johnston"

    .line 237
    move-object/from16 v22, v5

    .line 239
    const-string v5, "UM"

    .line 241
    invoke-direct {v1, v2, v3, v4, v5}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 244
    sput-object v1, Lnet/time4j/tz/olson/PACIFIC;->JOHNSTON:Lnet/time4j/tz/olson/PACIFIC;

    .line 246
    new-instance v2, Lnet/time4j/tz/olson/PACIFIC;

    .line 248
    const/16 v3, 0x10

    .line 250
    const-string v4, "Kiritimati"

    .line 252
    move-object/from16 v23, v1

    .line 254
    const-string v1, "KIRITIMATI"

    .line 256
    invoke-direct {v2, v1, v3, v4, v11}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 259
    sput-object v2, Lnet/time4j/tz/olson/PACIFIC;->KIRITIMATI:Lnet/time4j/tz/olson/PACIFIC;

    .line 261
    new-instance v1, Lnet/time4j/tz/olson/PACIFIC;

    .line 263
    const/16 v3, 0x11

    .line 265
    const-string v4, "Kosrae"

    .line 267
    move-object/from16 v24, v2

    .line 269
    const-string v2, "KOSRAE"

    .line 271
    invoke-direct {v1, v2, v3, v4, v7}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 274
    sput-object v1, Lnet/time4j/tz/olson/PACIFIC;->KOSRAE:Lnet/time4j/tz/olson/PACIFIC;

    .line 276
    new-instance v2, Lnet/time4j/tz/olson/PACIFIC;

    .line 278
    const-string v3, "KWAJALEIN"

    .line 280
    const/16 v4, 0x12

    .line 282
    move-object/from16 v25, v1

    .line 284
    const-string v1, "Kwajalein"

    .line 286
    move-object/from16 v26, v6

    .line 288
    const-string v6, "MH"

    .line 290
    invoke-direct {v2, v3, v4, v1, v6}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 293
    sput-object v2, Lnet/time4j/tz/olson/PACIFIC;->KWAJALEIN:Lnet/time4j/tz/olson/PACIFIC;

    .line 295
    new-instance v1, Lnet/time4j/tz/olson/PACIFIC;

    .line 297
    const/16 v3, 0x13

    .line 299
    const-string v4, "Majuro"

    .line 301
    move-object/from16 v27, v2

    .line 303
    const-string v2, "MAJURO"

    .line 305
    invoke-direct {v1, v2, v3, v4, v6}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 308
    sput-object v1, Lnet/time4j/tz/olson/PACIFIC;->MAJURO:Lnet/time4j/tz/olson/PACIFIC;

    .line 310
    new-instance v2, Lnet/time4j/tz/olson/PACIFIC;

    .line 312
    const/16 v3, 0x14

    .line 314
    const-string v4, "Marquesas"

    .line 316
    const-string v6, "MARQUESAS"

    .line 318
    invoke-direct {v2, v6, v3, v4, v0}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 321
    sput-object v2, Lnet/time4j/tz/olson/PACIFIC;->MARQUESAS:Lnet/time4j/tz/olson/PACIFIC;

    .line 323
    new-instance v3, Lnet/time4j/tz/olson/PACIFIC;

    .line 325
    const/16 v4, 0x15

    .line 327
    const-string v6, "Midway"

    .line 329
    move-object/from16 v28, v1

    .line 331
    const-string v1, "MIDWAY"

    .line 333
    invoke-direct {v3, v1, v4, v6, v5}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 336
    sput-object v3, Lnet/time4j/tz/olson/PACIFIC;->MIDWAY:Lnet/time4j/tz/olson/PACIFIC;

    .line 338
    new-instance v1, Lnet/time4j/tz/olson/PACIFIC;

    .line 340
    const-string v4, "Nauru"

    .line 342
    const-string v6, "NR"

    .line 344
    move-object/from16 v29, v2

    .line 346
    const-string v2, "NAURU"

    .line 348
    move-object/from16 v30, v3

    .line 350
    const/16 v3, 0x16

    .line 352
    invoke-direct {v1, v2, v3, v4, v6}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 355
    sput-object v1, Lnet/time4j/tz/olson/PACIFIC;->NAURU:Lnet/time4j/tz/olson/PACIFIC;

    .line 357
    new-instance v2, Lnet/time4j/tz/olson/PACIFIC;

    .line 359
    const-string v3, "Niue"

    .line 361
    const-string v4, "NU"

    .line 363
    const-string v6, "NIUE"

    .line 365
    move-object/from16 v31, v1

    .line 367
    const/16 v1, 0x17

    .line 369
    invoke-direct {v2, v6, v1, v3, v4}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 372
    sput-object v2, Lnet/time4j/tz/olson/PACIFIC;->NIUE:Lnet/time4j/tz/olson/PACIFIC;

    .line 374
    new-instance v1, Lnet/time4j/tz/olson/PACIFIC;

    .line 376
    const-string v3, "Norfolk"

    .line 378
    const-string v4, "NF"

    .line 380
    const-string v6, "NORFOLK"

    .line 382
    move-object/from16 v32, v2

    .line 384
    const/16 v2, 0x18

    .line 386
    invoke-direct {v1, v6, v2, v3, v4}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 389
    sput-object v1, Lnet/time4j/tz/olson/PACIFIC;->NORFOLK:Lnet/time4j/tz/olson/PACIFIC;

    .line 391
    new-instance v2, Lnet/time4j/tz/olson/PACIFIC;

    .line 393
    const-string v3, "Noumea"

    .line 395
    const-string v4, "NC"

    .line 397
    const-string v6, "NOUMEA"

    .line 399
    move-object/from16 v33, v1

    .line 401
    const/16 v1, 0x19

    .line 403
    invoke-direct {v2, v6, v1, v3, v4}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 406
    sput-object v2, Lnet/time4j/tz/olson/PACIFIC;->NOUMEA:Lnet/time4j/tz/olson/PACIFIC;

    .line 408
    new-instance v1, Lnet/time4j/tz/olson/PACIFIC;

    .line 410
    const-string v3, "Pago_Pago"

    .line 412
    const-string v4, "AS"

    .line 414
    const-string v6, "PAGO_PAGO"

    .line 416
    move-object/from16 v34, v2

    .line 418
    const/16 v2, 0x1a

    .line 420
    invoke-direct {v1, v6, v2, v3, v4}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 423
    sput-object v1, Lnet/time4j/tz/olson/PACIFIC;->PAGO_PAGO:Lnet/time4j/tz/olson/PACIFIC;

    .line 425
    new-instance v2, Lnet/time4j/tz/olson/PACIFIC;

    .line 427
    const-string v3, "Palau"

    .line 429
    const-string v4, "PW"

    .line 431
    const-string v6, "PALAU"

    .line 433
    move-object/from16 v35, v1

    .line 435
    const/16 v1, 0x1b

    .line 437
    invoke-direct {v2, v6, v1, v3, v4}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 440
    sput-object v2, Lnet/time4j/tz/olson/PACIFIC;->PALAU:Lnet/time4j/tz/olson/PACIFIC;

    .line 442
    new-instance v1, Lnet/time4j/tz/olson/PACIFIC;

    .line 444
    const-string v3, "Pitcairn"

    .line 446
    const-string v4, "PN"

    .line 448
    const-string v6, "PITCAIRN"

    .line 450
    move-object/from16 v36, v2

    .line 452
    const/16 v2, 0x1c

    .line 454
    invoke-direct {v1, v6, v2, v3, v4}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 457
    sput-object v1, Lnet/time4j/tz/olson/PACIFIC;->PITCAIRN:Lnet/time4j/tz/olson/PACIFIC;

    .line 459
    new-instance v2, Lnet/time4j/tz/olson/PACIFIC;

    .line 461
    const/16 v3, 0x1d

    .line 463
    const-string v4, "Pohnpei"

    .line 465
    const-string v6, "POHNPEI"

    .line 467
    invoke-direct {v2, v6, v3, v4, v7}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 470
    sput-object v2, Lnet/time4j/tz/olson/PACIFIC;->POHNPEI:Lnet/time4j/tz/olson/PACIFIC;

    .line 472
    new-instance v3, Lnet/time4j/tz/olson/PACIFIC;

    .line 474
    const-string v4, "Port_Moresby"

    .line 476
    const-string v6, "PG"

    .line 478
    const-string v7, "PORT_MORESBY"

    .line 480
    move-object/from16 v37, v1

    .line 482
    const/16 v1, 0x1e

    .line 484
    invoke-direct {v3, v7, v1, v4, v6}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 487
    sput-object v3, Lnet/time4j/tz/olson/PACIFIC;->PORT_MORESBY:Lnet/time4j/tz/olson/PACIFIC;

    .line 489
    new-instance v1, Lnet/time4j/tz/olson/PACIFIC;

    .line 491
    const-string v4, "Rarotonga"

    .line 493
    const-string v6, "CK"

    .line 495
    const-string v7, "RAROTONGA"

    .line 497
    move-object/from16 v38, v2

    .line 499
    const/16 v2, 0x1f

    .line 501
    invoke-direct {v1, v7, v2, v4, v6}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 504
    sput-object v1, Lnet/time4j/tz/olson/PACIFIC;->RAROTONGA:Lnet/time4j/tz/olson/PACIFIC;

    .line 506
    new-instance v2, Lnet/time4j/tz/olson/PACIFIC;

    .line 508
    const-string v4, "Saipan"

    .line 510
    const-string v6, "MP"

    .line 512
    const-string v7, "SAIPAN"

    .line 514
    move-object/from16 v39, v1

    .line 516
    const/16 v1, 0x20

    .line 518
    invoke-direct {v2, v7, v1, v4, v6}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 521
    sput-object v2, Lnet/time4j/tz/olson/PACIFIC;->SAIPAN:Lnet/time4j/tz/olson/PACIFIC;

    .line 523
    new-instance v1, Lnet/time4j/tz/olson/PACIFIC;

    .line 525
    const/16 v4, 0x21

    .line 527
    const-string v6, "Tahiti"

    .line 529
    const-string v7, "TAHITI"

    .line 531
    invoke-direct {v1, v7, v4, v6, v0}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 534
    sput-object v1, Lnet/time4j/tz/olson/PACIFIC;->TAHITI:Lnet/time4j/tz/olson/PACIFIC;

    .line 536
    new-instance v0, Lnet/time4j/tz/olson/PACIFIC;

    .line 538
    const/16 v4, 0x22

    .line 540
    const-string v6, "Tarawa"

    .line 542
    const-string v7, "TARAWA"

    .line 544
    invoke-direct {v0, v7, v4, v6, v11}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 547
    sput-object v0, Lnet/time4j/tz/olson/PACIFIC;->TARAWA:Lnet/time4j/tz/olson/PACIFIC;

    .line 549
    new-instance v4, Lnet/time4j/tz/olson/PACIFIC;

    .line 551
    const-string v6, "Tongatapu"

    .line 553
    const-string v7, "TO"

    .line 555
    const-string v11, "TONGATAPU"

    .line 557
    move-object/from16 v40, v0

    .line 559
    const/16 v0, 0x23

    .line 561
    invoke-direct {v4, v11, v0, v6, v7}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 564
    sput-object v4, Lnet/time4j/tz/olson/PACIFIC;->TONGATAPU:Lnet/time4j/tz/olson/PACIFIC;

    .line 566
    new-instance v0, Lnet/time4j/tz/olson/PACIFIC;

    .line 568
    const/16 v6, 0x24

    .line 570
    const-string v7, "Wake"

    .line 572
    const-string v11, "WAKE"

    .line 574
    invoke-direct {v0, v11, v6, v7, v5}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 577
    sput-object v0, Lnet/time4j/tz/olson/PACIFIC;->WAKE:Lnet/time4j/tz/olson/PACIFIC;

    .line 579
    new-instance v5, Lnet/time4j/tz/olson/PACIFIC;

    .line 581
    const-string v6, "Wallis"

    .line 583
    const-string v7, "WF"

    .line 585
    const-string v11, "WALLIS"

    .line 587
    move-object/from16 v41, v0

    .line 589
    const/16 v0, 0x25

    .line 591
    invoke-direct {v5, v11, v0, v6, v7}, Lnet/time4j/tz/olson/PACIFIC;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 594
    sput-object v5, Lnet/time4j/tz/olson/PACIFIC;->WALLIS:Lnet/time4j/tz/olson/PACIFIC;

    .line 596
    move-object/from16 v6, v38

    .line 598
    move-object/from16 v38, v5

    .line 600
    move-object/from16 v5, v22

    .line 602
    move-object/from16 v22, v30

    .line 604
    move-object/from16 v30, v6

    .line 606
    move-object/from16 v7, v16

    .line 608
    move-object/from16 v11, v17

    .line 610
    move-object/from16 v16, v23

    .line 612
    move-object/from16 v17, v24

    .line 614
    move-object/from16 v6, v26

    .line 616
    move-object/from16 v23, v31

    .line 618
    move-object/from16 v24, v32

    .line 620
    move-object/from16 v26, v34

    .line 622
    move-object/from16 v32, v39

    .line 624
    move-object/from16 v34, v1

    .line 626
    move-object/from16 v31, v3

    .line 628
    move-object/from16 v1, v18

    .line 630
    move-object/from16 v3, v20

    .line 632
    move-object/from16 v18, v25

    .line 634
    move-object/from16 v20, v28

    .line 636
    move-object/from16 v25, v33

    .line 638
    move-object/from16 v28, v36

    .line 640
    move-object/from16 v33, v2

    .line 642
    move-object/from16 v36, v4

    .line 644
    move-object/from16 v2, v19

    .line 646
    move-object/from16 v4, v21

    .line 648
    move-object/from16 v19, v27

    .line 650
    move-object/from16 v21, v29

    .line 652
    move-object/from16 v27, v35

    .line 654
    move-object/from16 v29, v37

    .line 656
    move-object/from16 v35, v40

    .line 658
    move-object/from16 v37, v41

    .line 660
    filled-new-array/range {v1 .. v38}, [Lnet/time4j/tz/olson/PACIFIC;

    .line 663
    move-result-object v0

    .line 664
    sput-object v0, Lnet/time4j/tz/olson/PACIFIC;->$VALUES:[Lnet/time4j/tz/olson/PACIFIC;

    .line 666
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    const-string p1, "Pacific/"

    .line 6
    invoke-static {p1, p3}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lnet/time4j/tz/olson/PACIFIC;->id:Ljava/lang/String;

    .line 12
    iput-object p3, p0, Lnet/time4j/tz/olson/PACIFIC;->city:Ljava/lang/String;

    .line 14
    iput-object p4, p0, Lnet/time4j/tz/olson/PACIFIC;->country:Ljava/lang/String;

    .line 16
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lnet/time4j/tz/olson/PACIFIC;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnet/time4j/tz/olson/PACIFIC;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lnet/time4j/tz/olson/PACIFIC;

    .line 9
    return-object p0
.end method

.method public static values()[Lnet/time4j/tz/olson/PACIFIC;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/tz/olson/PACIFIC;->$VALUES:[Lnet/time4j/tz/olson/PACIFIC;

    .line 3
    invoke-virtual {v0}, [Lnet/time4j/tz/olson/PACIFIC;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnet/time4j/tz/olson/PACIFIC;

    .line 9
    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/tz/olson/PACIFIC;->city:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public b()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/tz/olson/PACIFIC;->id:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/tz/olson/PACIFIC;->country:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "Pacific"

    .line 3
    return-object v0
.end method
