.class public final Landroidx/media3/common/util/r1;
.super Ljava/lang/Object;
.source "Util.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/util/r1$c;,
        Landroidx/media3/common/util/r1$a;,
        Landroidx/media3/common/util/r1$b;
    }
.end annotation


# static fields
.field public static final a:I
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final b:Ljava/lang/String;
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final c:Ljava/lang/String;
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final d:Ljava/lang/String;
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final e:Ljava/lang/String;
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field public static final f:[B
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field public static final g:[J
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field private static final h:Ljava/lang/String;

.field private static final i:Ljava/util/regex/Pattern;

.field private static final j:Ljava/util/regex/Pattern;

.field private static final k:Ljava/util/regex/Pattern;

.field private static final l:Ljava/util/regex/Pattern;

.field private static final m:Ljava/lang/String;

.field private static final n:Ljava/lang/String;

.field private static final o:I = 0x78

.field private static p:Ljava/util/HashMap;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final q:[Ljava/lang/String;

.field private static final r:[Ljava/lang/String;

.field private static final s:[I

.field private static final t:[I

.field private static final u:[I


# direct methods
.method static constructor <clinit>()V
    .locals 89

    .prologue
    const-string v0, "Util"

    sput-object v0, Landroidx/media3/common/util/r1;->h:Ljava/lang/String;

    const-string v0, "format=m3u8-aapl"

    sput-object v0, Landroidx/media3/common/util/r1;->m:Ljava/lang/String;

    const-string v0, "format=mpd-time-csf"

    sput-object v0, Landroidx/media3/common/util/r1;->n:Ljava/lang/String;

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    sput v0, Landroidx/media3/common/util/r1;->a:I

    .line 5
    sget-object v1, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 7
    sput-object v1, Landroidx/media3/common/util/r1;->b:Ljava/lang/String;

    .line 9
    sget-object v2, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 11
    sput-object v2, Landroidx/media3/common/util/r1;->c:Ljava/lang/String;

    .line 13
    sget-object v3, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 15
    sput-object v3, Landroidx/media3/common/util/r1;->d:Ljava/lang/String;

    .line 17
    new-instance v4, Ljava/lang/StringBuilder;

    .line 19
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    const-string v1, ", "

    .line 27
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    invoke-static {v4, v1, v0}, Landroidx/media3/common/util/q1;->a(Ljava/lang/StringBuilder;Ljava/lang/String;I)Ljava/lang/String;

    .line 42
    move-result-object v0

    .line 43
    sput-object v0, Landroidx/media3/common/util/r1;->e:Ljava/lang/String;

    .line 45
    const/4 v0, 0x0

    .line 46
    new-array v1, v0, [B

    .line 48
    sput-object v1, Landroidx/media3/common/util/r1;->f:[B

    .line 50
    new-array v0, v0, [J

    .line 52
    sput-object v0, Landroidx/media3/common/util/r1;->g:[J

    .line 54
    const-string v0, "(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt ](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)?))?"

    .line 56
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 59
    move-result-object v0

    .line 60
    sput-object v0, Landroidx/media3/common/util/r1;->i:Ljava/util/regex/Pattern;

    .line 62
    const-string v0, "^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$"

    .line 64
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 67
    move-result-object v0

    .line 68
    sput-object v0, Landroidx/media3/common/util/r1;->j:Ljava/util/regex/Pattern;

    .line 70
    const-string v0, "%([A-Fa-f0-9]{2})"

    .line 72
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 75
    move-result-object v0

    .line 76
    sput-object v0, Landroidx/media3/common/util/r1;->k:Ljava/util/regex/Pattern;

    .line 78
    const-string v0, "(?:.*\\.)?isml?(?:/(manifest(.*))?)?"

    .line 80
    const/4 v1, 0x2

    .line 81
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 84
    move-result-object v0

    .line 85
    sput-object v0, Landroidx/media3/common/util/r1;->l:Ljava/util/regex/Pattern;

    .line 87
    const-string v87, "hsn"

    .line 89
    const-string v88, "zh-hsn"

    .line 91
    const-string v1, "alb"

    .line 93
    const-string v2, "sq"

    .line 95
    const-string v3, "arm"

    .line 97
    const-string v4, "hy"

    .line 99
    const-string v5, "baq"

    .line 101
    const-string v6, "eu"

    .line 103
    const-string v7, "bur"

    .line 105
    const-string v8, "my"

    .line 107
    const-string v9, "tib"

    .line 109
    const-string v10, "bo"

    .line 111
    const-string v11, "chi"

    .line 113
    const-string v12, "zh"

    .line 115
    const-string v13, "cze"

    .line 117
    const-string v14, "cs"

    .line 119
    const-string v15, "dut"

    .line 121
    const-string v16, "nl"

    .line 123
    const-string v17, "ger"

    .line 125
    const-string v18, "de"

    .line 127
    const-string v19, "gre"

    .line 129
    const-string v20, "el"

    .line 131
    const-string v21, "fre"

    .line 133
    const-string v22, "fr"

    .line 135
    const-string v23, "geo"

    .line 137
    const-string v24, "ka"

    .line 139
    const-string v25, "ice"

    .line 141
    const-string v26, "is"

    .line 143
    const-string v27, "mac"

    .line 145
    const-string v28, "mk"

    .line 147
    const-string v29, "mao"

    .line 149
    const-string v30, "mi"

    .line 151
    const-string v31, "may"

    .line 153
    const-string v32, "ms"

    .line 155
    const-string v33, "per"

    .line 157
    const-string v34, "fa"

    .line 159
    const-string v35, "rum"

    .line 161
    const-string v36, "ro"

    .line 163
    const-string v37, "scc"

    .line 165
    const-string v38, "hbs-srp"

    .line 167
    const-string v39, "slo"

    .line 169
    const-string v40, "sk"

    .line 171
    const-string v41, "wel"

    .line 173
    const-string v42, "cy"

    .line 175
    const-string v43, "id"

    .line 177
    const-string v44, "ms-ind"

    .line 179
    const-string v45, "iw"

    .line 181
    const-string v46, "he"

    .line 183
    const-string v47, "heb"

    .line 185
    const-string v48, "he"

    .line 187
    const-string v49, "ji"

    .line 189
    const-string v50, "yi"

    .line 191
    const-string v51, "arb"

    .line 193
    const-string v52, "ar-arb"

    .line 195
    const-string v53, "in"

    .line 197
    const-string v54, "ms-ind"

    .line 199
    const-string v55, "ind"

    .line 201
    const-string v56, "ms-ind"

    .line 203
    const-string v57, "nb"

    .line 205
    const-string v58, "no-nob"

    .line 207
    const-string v59, "nob"

    .line 209
    const-string v60, "no-nob"

    .line 211
    const-string v61, "nn"

    .line 213
    const-string v62, "no-nno"

    .line 215
    const-string v63, "nno"

    .line 217
    const-string v64, "no-nno"

    .line 219
    const-string v65, "tw"

    .line 221
    const-string v66, "ak-twi"

    .line 223
    const-string v67, "twi"

    .line 225
    const-string v68, "ak-twi"

    .line 227
    const-string v69, "bs"

    .line 229
    const-string v70, "hbs-bos"

    .line 231
    const-string v71, "bos"

    .line 233
    const-string v72, "hbs-bos"

    .line 235
    const-string v73, "hr"

    .line 237
    const-string v74, "hbs-hrv"

    .line 239
    const-string v75, "hrv"

    .line 241
    const-string v76, "hbs-hrv"

    .line 243
    const-string v77, "sr"

    .line 245
    const-string v78, "hbs-srp"

    .line 247
    const-string v79, "srp"

    .line 249
    const-string v80, "hbs-srp"

    .line 251
    const-string v81, "cmn"

    .line 253
    const-string v82, "zh-cmn"

    .line 255
    const-string v83, "hak"

    .line 257
    const-string v84, "zh-hak"

    .line 259
    const-string v85, "nan"

    .line 261
    const-string v86, "zh-nan"

    .line 263
    filled-new-array/range {v1 .. v88}, [Ljava/lang/String;

    .line 266
    move-result-object v0

    .line 267
    sput-object v0, Landroidx/media3/common/util/r1;->q:[Ljava/lang/String;

    .line 269
    const-string v17, "zh-xiang"

    .line 271
    const-string v18, "zh-hsn"

    .line 273
    const-string v1, "i-lux"

    .line 275
    const-string v2, "lb"

    .line 277
    const-string v3, "i-hak"

    .line 279
    const-string v4, "zh-hak"

    .line 281
    const-string v5, "i-navajo"

    .line 283
    const-string v6, "nv"

    .line 285
    const-string v7, "no-bok"

    .line 287
    const-string v8, "no-nob"

    .line 289
    const-string v9, "no-nyn"

    .line 291
    const-string v10, "no-nno"

    .line 293
    const-string v11, "zh-guoyu"

    .line 295
    const-string v12, "zh-cmn"

    .line 297
    const-string v13, "zh-hakka"

    .line 299
    const-string v14, "zh-hak"

    .line 301
    const-string v15, "zh-min-nan"

    .line 303
    const-string v16, "zh-nan"

    .line 305
    filled-new-array/range {v1 .. v18}, [Ljava/lang/String;

    .line 308
    move-result-object v0

    .line 309
    sput-object v0, Landroidx/media3/common/util/r1;->r:[Ljava/lang/String;

    .line 311
    const/16 v0, 0x100

    .line 313
    new-array v1, v0, [I

    .line 315
    fill-array-data v1, :array_0

    .line 318
    sput-object v1, Landroidx/media3/common/util/r1;->s:[I

    .line 320
    const/16 v1, 0x10

    .line 322
    new-array v1, v1, [I

    .line 324
    fill-array-data v1, :array_1

    .line 327
    sput-object v1, Landroidx/media3/common/util/r1;->t:[I

    .line 329
    new-array v0, v0, [I

    .line 331
    fill-array-data v0, :array_2

    .line 334
    sput-object v0, Landroidx/media3/common/util/r1;->u:[I

    .line 336
    return-void

    .line 315
    :array_0
    .array-data 4
        0x0
        0x4c11db7
        0x9823b6e
        0xd4326d9
        0x130476dc
        0x17c56b6b
        0x1a864db2
        0x1e475005
        0x2608edb8
        0x22c9f00f
        0x2f8ad6d6
        0x2b4bcb61
        0x350c9b64
        0x31cd86d3
        0x3c8ea00a
        0x384fbdbd
        0x4c11db70    # 3.8235584E7f
        0x48d0c6c7
        0x4593e01e
        0x4152fda9
        0x5f15adac
        0x5bd4b01b
        0x569796c2
        0x52568b75
        0x6a1936c8
        0x6ed82b7f
        0x639b0da6
        0x675a1011
        0x791d4014
        0x7ddc5da3
        0x709f7b7a
        0x745e66cd
        -0x67dc4920
        -0x631d54a9    # -1.4999716E-21f
        -0x6e5e7272
        -0x6a9f6fc7
        -0x74d83fc4
        -0x70192275
        -0x7d5a04ae
        -0x799b191b
        -0x41d4a4a8
        -0x4515b911
        -0x48569fca
        -0x4c97827f
        -0x52d0d27c
        -0x5611cfcd
        -0x5b52e916
        -0x5f93f4a3    # -1.9993737E-19f
        -0x2bcd9270
        -0x2f0c8fd9
        -0x224fa902
        -0x268eb4b7
        -0x38c9e4b4
        -0x3c08f905
        -0x314bdfde
        -0x358ac26b
        -0xdc57fd8
        -0x9046261
        -0x44744ba
        -0x86590f
        -0x1ec1090c
        -0x1a0014bd
        -0x17433266
        -0x13822fd3
        0x34867077
        0x30476dc0
        0x3d044b19
        0x39c556ae
        0x278206ab
        0x23431b1c
        0x2e003dc5
        0x2ac12072
        0x128e9dcf    # 9.000363E-28f
        0x164f8078
        0x1b0ca6a1
        0x1fcdbb16
        0x18aeb13
        0x54bf6a4
        0x808d07d
        0xcc9cdca
        0x7897ab07
        0x7c56b6b0
        0x71159069
        0x75d48dde
        0x6b93dddb
        0x6f52c06c
        0x6211e6b5
        0x66d0fb02
        0x5e9f46bf
        0x5a5e5b08
        0x571d7dd1
        0x53dc6066
        0x4d9b3063    # 3.2545494E8f
        0x495a2dd4    # 893661.25f
        0x44190b0d
        0x40d816ba
        -0x535a3969
        -0x579b24e0
        -0x5ad80207
        -0x5e191fb2
        -0x405e4fb5
        -0x449f5204
        -0x49dc74db
        -0x4d1d696e
        -0x7552d4d1
        -0x7193c968
        -0x7cd0efbf
        -0x7811f20a
        -0x6656a20d
        -0x6297bfbc
        -0x6fd49963
        -0x6b1584d6
        -0x1f4be219
        -0x1b8affb0
        -0x16c9d977
        -0x1208c4c2
        -0xc4f94c5
        -0x88e8974
        -0x5cdafab
        -0x10cb21e
        -0x39430fa1
        -0x3d821218
        -0x30c134cf
        -0x3400297a
        -0x2a47797d
        -0x2e8664cc
        -0x23c54213
        -0x27045fa6
        0x690ce0ee
        0x6dcdfd59
        0x608edb80
        0x644fc637
        0x7a089632
        0x7ec98b85
        0x738aad5c
        0x774bb0eb
        0x4f040d56
        0x4bc510e1    # 2.5829826E7f
        0x46863638
        0x42472b8f
        0x5c007b8a
        0x58c1663d
        0x558240e4
        0x51435d53
        0x251d3b9e
        0x21dc2629
        0x2c9f00f0
        0x285e1d47
        0x36194d42
        0x32d850f5
        0x3f9b762c
        0x3b5a6b9b
        0x315d626
        0x7d4cb91
        0xa97ed48
        0xe56f0ff
        0x1011a0fa
        0x14d0bd4d
        0x19939b94
        0x1d528623
        -0xed0a9f2
        -0xa11b447
        -0x75292a0
        -0x3938f29
        -0x1dd4df2e
        -0x1915c29b
        -0x1456e444
        -0x1097f9f5
        -0x28d8444a
        -0x2c1959ff
        -0x215a7f28
        -0x259b6291
        -0x3bdc3296
        -0x3f1d2f23
        -0x325e09fc
        -0x369f144d
        -0x42c17282
        -0x46006f37
        -0x4b4349f0
        -0x4f825459
        -0x51c5045e
        -0x550419eb
        -0x58473f34
        -0x5c862285
        -0x64c99f3a
        -0x6008828f
        -0x6d4ba458
        -0x698ab9e1
        -0x77cde9e6
        -0x730cf453
        -0x7e4fd28c
        -0x7a8ecf3d
        0x5d8a9099
        0x594b8d2e
        0x5408abf7
        0x50c9b640
        0x4e8ee645
        0x4a4ffbf2    # 3407612.5f
        0x470cdd2b
        0x43cdc09c
        0x7b827d21
        0x7f436096
        0x7200464f
        0x76c15bf8
        0x68860bfd
        0x6c47164a
        0x61043093
        0x65c52d24
        0x119b4be9
        0x155a565e
        0x18197087
        0x1cd86d30
        0x29f3d35
        0x65e2082
        0xb1d065b
        0xfdc1bec
        0x3793a651
        0x3352bbe6
        0x3e119d3f
        0x3ad08088
        0x2497d08d
        0x2056cd3a
        0x2d15ebe3
        0x29d4f654
        -0x3a56d987
        -0x3e97c432
        -0x33d4e2e9    # -4.4856412E7f
        -0x3715ff60    # -479237.0f
        -0x2952af5b
        -0x2d93b2ee
        -0x20d09435
        -0x24118984
        -0x1c5e343f
        -0x189f298a
        -0x15dc0f51
        -0x111d12e8
        -0xf5a42e3
        -0xb9b5f56
        -0x6d8798d
        -0x219643c
        -0x764702f7
        -0x72861f42    # -7.6999573E-31f
        -0x7fc53999
        -0x7b042430
        -0x6543742b
        -0x6182699e
        -0x6cc14f45
        -0x680052f4
        -0x504fef4f
        -0x548ef2fa
        -0x59cdd421
        -0x5d0cc998
        -0x434b9993
        -0x478a8426
        -0x4ac9a2fd
        -0x4e08bf4c
    .end array-data

    .line 324
    :array_1
    .array-data 4
        0x0
        0x1021
        0x2042
        0x3063
        0x4084
        0x50a5
        0x60c6
        0x70e7
        0x8108
        0x9129
        0xa14a
        0xb16b
        0xc18c
        0xd1ad
        0xe1ce
        0xf1ef
    .end array-data

    .line 331
    :array_2
    .array-data 4
        0x0
        0x7
        0xe
        0x9
        0x1c
        0x1b
        0x12
        0x15
        0x38
        0x3f
        0x36
        0x31
        0x24
        0x23
        0x2a
        0x2d
        0x70
        0x77
        0x7e
        0x79
        0x6c
        0x6b
        0x62
        0x65
        0x48
        0x4f
        0x46
        0x41
        0x54
        0x53
        0x5a
        0x5d
        0xe0
        0xe7
        0xee
        0xe9
        0xfc
        0xfb
        0xf2
        0xf5
        0xd8
        0xdf
        0xd6
        0xd1
        0xc4
        0xc3
        0xca
        0xcd
        0x90
        0x97
        0x9e
        0x99
        0x8c
        0x8b
        0x82
        0x85
        0xa8
        0xaf
        0xa6
        0xa1
        0xb4
        0xb3
        0xba
        0xbd
        0xc7
        0xc0
        0xc9
        0xce
        0xdb
        0xdc
        0xd5
        0xd2
        0xff
        0xf8
        0xf1
        0xf6
        0xe3
        0xe4
        0xed
        0xea
        0xb7
        0xb0
        0xb9
        0xbe
        0xab
        0xac
        0xa5
        0xa2
        0x8f
        0x88
        0x81
        0x86
        0x93
        0x94
        0x9d
        0x9a
        0x27
        0x20
        0x29
        0x2e
        0x3b
        0x3c
        0x35
        0x32
        0x1f
        0x18
        0x11
        0x16
        0x3
        0x4
        0xd
        0xa
        0x57
        0x50
        0x59
        0x5e
        0x4b
        0x4c
        0x45
        0x42
        0x6f
        0x68
        0x61
        0x66
        0x73
        0x74
        0x7d
        0x7a
        0x89
        0x8e
        0x87
        0x80
        0x95
        0x92
        0x9b
        0x9c
        0xb1
        0xb6
        0xbf
        0xb8
        0xad
        0xaa
        0xa3
        0xa4
        0xf9
        0xfe
        0xf7
        0xf0
        0xe5
        0xe2
        0xeb
        0xec
        0xc1
        0xc6
        0xcf
        0xc8
        0xdd
        0xda
        0xd3
        0xd4
        0x69
        0x6e
        0x67
        0x60
        0x75
        0x72
        0x7b
        0x7c
        0x51
        0x56
        0x5f
        0x58
        0x4d
        0x4a
        0x43
        0x44
        0x19
        0x1e
        0x17
        0x10
        0x5
        0x2
        0xb
        0xc
        0x21
        0x26
        0x2f
        0x28
        0x3d
        0x3a
        0x33
        0x34
        0x4e
        0x49
        0x40
        0x47
        0x52
        0x55
        0x5c
        0x5b
        0x76
        0x71
        0x78
        0x7f
        0x6a
        0x6d
        0x64
        0x63
        0x3e
        0x39
        0x30
        0x37
        0x22
        0x25
        0x2c
        0x2b
        0x6
        0x1
        0x8
        0xf
        0x1a
        0x1d
        0x14
        0x13
        0xae
        0xa9
        0xa0
        0xa7
        0xb2
        0xb5
        0xbc
        0xbb
        0x96
        0x91
        0x98
        0x9f
        0x8a
        0x8d
        0x84
        0x83
        0xde
        0xd9
        0xd0
        0xd7
        0xc2
        0xc5
        0xcc
        0xcb
        0xe6
        0xe1
        0xe8
        0xef
        0xfa
        0xfd
        0xf4
        0xf3
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static A([Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    if-ge v2, v0, :cond_1

    .line 6
    aget-object v3, p0, v2

    .line 8
    invoke-static {v3, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    move-result v3

    .line 12
    if-eqz v3, :cond_0

    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    return v1
.end method

.method public static A0(I)Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_4

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_3

    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_2

    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p0, v0, :cond_1

    .line 12
    const/4 v0, 0x4

    .line 13
    if-ne p0, v0, :cond_0

    .line 15
    const-string p0, "YES"

    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 23
    throw p0

    .line 24
    :cond_1
    const-string p0, "NO_EXCEEDS_CAPABILITIES"

    .line 26
    return-object p0

    .line 27
    :cond_2
    const-string p0, "NO_UNSUPPORTED_DRM"

    .line 29
    return-object p0

    .line 30
    :cond_3
    const-string p0, "NO_UNSUPPORTED_SUBTYPE"

    .line 32
    return-object p0

    .line 33
    :cond_4
    const-string p0, "NO"

    .line 35
    return-object p0
.end method

.method public static A1([II)I
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p0

    .line 3
    if-ge v0, v1, :cond_1

    .line 5
    aget v1, p0, v0

    .line 7
    if-ne v1, p1, :cond_0

    .line 9
    return v0

    .line 10
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_1
    const/4 p0, -0x1

    .line 14
    return p0
.end method

.method public static A2(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static B(Landroid/util/SparseArray;Landroid/util/SparseArray;)Z
    .locals 6
    .param p0    # Landroid/util/SparseArray;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p1    # Landroid/util/SparseArray;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/util/SparseArray<",
            "TT;>;",
            "Landroid/util/SparseArray<",
            "TT;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-nez p0, :cond_1

    .line 5
    if-nez p1, :cond_0

    .line 7
    return v0

    .line 8
    :cond_0
    return v1

    .line 9
    :cond_1
    if-nez p1, :cond_2

    .line 11
    return v1

    .line 12
    :cond_2
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 14
    const/16 v3, 0x1f

    .line 16
    if-lt v2, v3, :cond_3

    .line 18
    invoke-static {p0, p1}, Landroidx/media3/common/util/k1;->a(Landroid/util/SparseArray;Landroid/util/SparseArray;)Z

    .line 21
    move-result p0

    .line 22
    return p0

    .line 23
    :cond_3
    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    .line 26
    move-result v2

    .line 27
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 30
    move-result v3

    .line 31
    if-eq v2, v3, :cond_4

    .line 33
    return v1

    .line 34
    :cond_4
    move v3, v1

    .line 35
    :goto_0
    if-ge v3, v2, :cond_6

    .line 37
    invoke-virtual {p0, v3}, Landroid/util/SparseArray;->keyAt(I)I

    .line 40
    move-result v4

    .line 41
    invoke-virtual {p0, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 44
    move-result-object v5

    .line 45
    invoke-virtual {p1, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 48
    move-result-object v4

    .line 49
    invoke-static {v5, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    move-result v4

    .line 53
    if-nez v4, :cond_5

    .line 55
    return v1

    .line 56
    :cond_5
    add-int/lit8 v3, v3, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_6
    return v0
.end method

.method public static B0(Ljava/nio/ByteBuffer;I)I
    .locals 4
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->order()Ljava/nio/ByteOrder;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    move v0, p1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    add-int/lit8 v0, p1, 0x2

    .line 13
    :goto_0
    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 16
    move-result v0

    .line 17
    add-int/lit8 v2, p1, 0x1

    .line 19
    invoke-virtual {p0, v2}, Ljava/nio/ByteBuffer;->get(I)B

    .line 22
    move-result v2

    .line 23
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->order()Ljava/nio/ByteOrder;

    .line 26
    move-result-object v3

    .line 27
    if-ne v3, v1, :cond_1

    .line 29
    add-int/lit8 p1, p1, 0x2

    .line 31
    :cond_1
    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->get(I)B

    .line 34
    move-result p0

    .line 35
    shl-int/lit8 p1, v0, 0x18

    .line 37
    const/high16 v0, -0x1000000

    .line 39
    and-int/2addr p1, v0

    .line 40
    shl-int/lit8 v0, v2, 0x10

    .line 42
    const/high16 v1, 0xff0000

    .line 44
    and-int/2addr v0, v1

    .line 45
    or-int/2addr p1, v0

    .line 46
    shl-int/lit8 p0, p0, 0x8

    .line 48
    const v0, 0xff00

    .line 51
    and-int/2addr p0, v0

    .line 52
    or-int/2addr p0, p1

    .line 53
    shr-int/lit8 p0, p0, 0x8

    .line 55
    return p0
.end method

.method public static B1([JJ)I
    .locals 3
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p0

    .line 3
    if-ge v0, v1, :cond_1

    .line 5
    aget-wide v1, p0, v0

    .line 7
    cmp-long v1, v1, p1

    .line 9
    if-nez v1, :cond_0

    .line 11
    return v0

    .line 12
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 p0, -0x1

    .line 16
    return p0
.end method

.method public static B2(Ljava/lang/String;)[Ljava/lang/String;
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 p0, 0x0

    .line 8
    new-array p0, p0, [Ljava/lang/String;

    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    move-result-object p0

    .line 15
    const/4 v0, -0x1

    .line 16
    const-string v1, "(\\s*,\\s*)"

    .line 18
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static C(Landroid/util/SparseArray;)I
    .locals 4
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/util/SparseArray<",
            "TT;>;)I"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1f

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    invoke-static {p0}, Landroidx/media3/common/util/j1;->a(Landroid/util/SparseArray;)I

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/16 v0, 0x11

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    .line 18
    move-result v3

    .line 19
    if-ge v2, v3, :cond_1

    .line 21
    mul-int/lit8 v0, v0, 0x1f

    .line 23
    invoke-virtual {p0, v2}, Landroid/util/SparseArray;->keyAt(I)I

    .line 26
    move-result v3

    .line 27
    add-int/2addr v3, v0

    .line 28
    mul-int/2addr v3, v1

    .line 29
    invoke-virtual {p0, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, Ljava/util/Objects;->hashCode(Ljava/lang/Object;)I

    .line 36
    move-result v0

    .line 37
    add-int/2addr v0, v3

    .line 38
    add-int/lit8 v2, v2, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    return v0
.end method

.method public static C0(Ljava/lang/String;)I
    .locals 4
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x4

    .line 6
    const/4 v2, 0x0

    .line 7
    if-gt v0, v1, :cond_0

    .line 9
    const/4 v1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v1, v2

    .line 12
    :goto_0
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 15
    move v1, v2

    .line 16
    :goto_1
    if-ge v2, v0, :cond_1

    .line 18
    shl-int/lit8 v1, v1, 0x8

    .line 20
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 23
    move-result v3

    .line 24
    or-int/2addr v1, v3

    .line 25
    add-int/lit8 v2, v2, 0x1

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    return v1
.end method

.method public static C1(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 5
    move-result-object p0

    .line 6
    invoke-virtual {p0, p1}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Lcom/google/common/io/h;->u(Ljava/io/InputStream;)[B

    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Landroidx/media3/common/util/r1;->W([B)Ljava/lang/String;

    .line 17
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    invoke-static {v0}, Landroidx/media3/common/util/r1;->t(Ljava/io/Closeable;)V

    .line 21
    return-object p0

    .line 22
    :catchall_0
    move-exception p0

    .line 23
    invoke-static {v0}, Landroidx/media3/common/util/r1;->t(Ljava/io/Closeable;)V

    .line 26
    throw p0
.end method

.method public static C2(Landroid/content/Context;Landroid/content/Intent;)Landroid/content/ComponentName;
    .locals 0
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/content/Context;->startForegroundService(Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static D(Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 3
    .param p0    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ly5/b;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    return-object v0

    .line 5
    :cond_0
    const-class v1, Landroidx/media3/common/util/r1;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 17
    :try_start_0
    invoke-virtual {p0}, Landroid/os/BaseBundle;->isEmpty()Z
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    return-object p0

    .line 21
    :catch_0
    move-exception p0

    .line 22
    const-string v1, "Util"

    .line 24
    const-string v2, "Ignoring invalid bundle"

    .line 26
    invoke-static {v1, v2, p0}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 29
    return-object v0
.end method

.method public static D0(Ljava/util/Locale;)Ljava/lang/String;
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static D1(Landroid/content/Context;I)Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 5
    move-result-object p0

    .line 6
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Lcom/google/common/io/h;->u(Ljava/io/InputStream;)[B

    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Landroidx/media3/common/util/r1;->W([B)Ljava/lang/String;

    .line 17
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    invoke-static {v0}, Landroidx/media3/common/util/r1;->t(Ljava/io/Closeable;)V

    .line 21
    return-object p0

    .line 22
    :catchall_0
    move-exception p0

    .line 23
    invoke-static {v0}, Landroidx/media3/common/util/r1;->t(Ljava/io/Closeable;)V

    .line 26
    throw p0
.end method

.method public static D2(Landroid/app/Service;Z)V
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/common/util/r1$a;->a(Landroid/app/Service;Z)V

    .line 4
    return-void
.end method

.method public static E([BIII)I
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    :goto_0
    if-ge p1, p2, :cond_0

    .line 3
    aget-byte v0, p0, p1

    .line 5
    and-int/lit16 v1, v0, 0xff

    .line 7
    shr-int/lit8 v1, v1, 0x4

    .line 9
    invoke-static {v1, p3}, Landroidx/media3/common/util/r1;->F(II)I

    .line 12
    move-result p3

    .line 13
    and-int/lit8 v0, v0, 0xf

    .line 15
    invoke-static {v0, p3}, Landroidx/media3/common/util/r1;->F(II)I

    .line 18
    move-result p3

    .line 19
    add-int/lit8 p1, p1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return p3
.end method

.method public static E0(Landroid/content/Context;)I
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/util/r1;->q1(Landroid/content/Context;)Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x5

    .line 10
    return p0
.end method

.method public static E1(Landroid/util/SparseLongArray;)J
    .locals 5
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/util/SparseLongArray;->size()I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    const-wide/high16 v0, -0x8000000000000000L

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    invoke-virtual {p0}, Landroid/util/SparseLongArray;->size()I

    .line 13
    move-result v3

    .line 14
    if-ge v2, v3, :cond_0

    .line 16
    invoke-virtual {p0, v2}, Landroid/util/SparseLongArray;->valueAt(I)J

    .line 19
    move-result-wide v3

    .line 20
    invoke-static {v0, v1, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 23
    move-result-wide v0

    .line 24
    add-int/lit8 v2, v2, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-wide v0

    .line 28
    :cond_1
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 30
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 33
    throw p0
.end method

.method public static E2(JJJ)J
    .locals 6
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/google/common/math/h;->A(JJ)J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/high16 v2, -0x8000000000000000L

    .line 7
    cmp-long v4, v0, v2

    .line 9
    if-nez v4, :cond_0

    .line 11
    sub-long v4, p0, p2

    .line 13
    cmp-long v2, v4, v2

    .line 15
    if-nez v2, :cond_1

    .line 17
    :cond_0
    const-wide v2, 0x7fffffffffffffffL

    .line 22
    cmp-long v4, v0, v2

    .line 24
    if-nez v4, :cond_2

    .line 26
    sub-long/2addr p0, p2

    .line 27
    cmp-long p0, p0, v2

    .line 29
    if-eqz p0, :cond_2

    .line 31
    :cond_1
    return-wide p4

    .line 32
    :cond_2
    return-wide v0
.end method

.method private static F(II)I
    .locals 2

    .prologue
    .line 1
    shr-int/lit8 v0, p1, 0xc

    .line 3
    and-int/lit16 v0, v0, 0xff

    .line 5
    xor-int/2addr p0, v0

    .line 6
    and-int/lit16 p0, p0, 0xff

    .line 8
    shl-int/lit8 p1, p1, 0x4

    .line 10
    const v0, 0xffff

    .line 13
    and-int/2addr p1, v0

    .line 14
    sget-object v1, Landroidx/media3/common/util/r1;->t:[I

    .line 16
    aget p0, v1, p0

    .line 18
    xor-int/2addr p0, p1

    .line 19
    and-int/2addr p0, v0

    .line 20
    return p0
.end method

.method public static F0(JF)J
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    cmpl-float v0, p2, v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-wide p0

    .line 8
    :cond_0
    long-to-double p0, p0

    .line 9
    float-to-double v0, p2

    .line 10
    mul-double/2addr p0, v0

    .line 11
    invoke-static {p0, p1}, Ljava/lang/Math;->round(D)J

    .line 14
    move-result-wide p0

    .line 15
    return-wide p0
.end method

.method public static F1(Landroidx/media3/common/util/s0;Landroidx/media3/common/util/s0;Ljava/util/zip/Inflater;)Z
    .locals 2
    .param p2    # Ljava/util/zip/Inflater;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->r()I

    .line 10
    move-result v0

    .line 11
    const/16 v1, 0x78

    .line 13
    if-ne v0, v1, :cond_0

    .line 15
    invoke-static {p0, p1, p2}, Landroidx/media3/common/util/r1;->j1(Landroidx/media3/common/util/s0;Landroidx/media3/common/util/s0;Ljava/util/zip/Inflater;)Z

    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public static varargs F2([J)J
    .locals 6
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    const-wide/16 v1, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    :goto_0
    if-ge v3, v0, :cond_0

    .line 7
    aget-wide v4, p0, v3

    .line 9
    add-long/2addr v1, v4

    .line 10
    add-int/lit8 v3, v3, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-wide v1
.end method

.method public static G([BIII)I
    .locals 3
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    :goto_0
    if-ge p1, p2, :cond_0

    .line 3
    shl-int/lit8 v0, p3, 0x8

    .line 5
    sget-object v1, Landroidx/media3/common/util/r1;->s:[I

    .line 7
    ushr-int/lit8 p3, p3, 0x18

    .line 9
    aget-byte v2, p0, p1

    .line 11
    and-int/lit16 v2, v2, 0xff

    .line 13
    xor-int/2addr p3, v2

    .line 14
    and-int/lit16 p3, p3, 0xff

    .line 16
    aget p3, v1, p3

    .line 18
    xor-int/2addr p3, v0

    .line 19
    add-int/lit8 p1, p1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return p3
.end method

.method public static G0(J)J
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    cmp-long v0, p0, v0

    .line 8
    if-nez v0, :cond_0

    .line 10
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 13
    move-result-wide p0

    .line 14
    return-wide p0

    .line 15
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 18
    move-result-wide v0

    .line 19
    add-long/2addr v0, p0

    .line 20
    return-wide v0
.end method

.method private static G1(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    sget-object v1, Landroidx/media3/common/util/r1;->r:[Ljava/lang/String;

    .line 4
    array-length v2, v1

    .line 5
    if-ge v0, v2, :cond_1

    .line 7
    aget-object v2, v1, v0

    .line 9
    invoke-virtual {p0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 15
    new-instance v2, Ljava/lang/StringBuilder;

    .line 17
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    add-int/lit8 v3, v0, 0x1

    .line 22
    aget-object v3, v1, v3

    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    aget-object v0, v1, v0

    .line 29
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 32
    move-result v0

    .line 33
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_0
    add-int/lit8 v0, v0, 0x2

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    return-object p0
.end method

.method public static G2(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;)Z
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const-string v0, "tbl_name = ?"

    .line 3
    filled-new-array {p1}, [Ljava/lang/String;

    .line 6
    move-result-object p1

    .line 7
    const-string v1, "sqlite_master"

    .line 9
    invoke-static {p0, v1, v0, p1}, Landroid/database/DatabaseUtils;->queryNumEntries(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)J

    .line 12
    move-result-wide p0

    .line 13
    const-wide/16 v0, 0x0

    .line 15
    cmp-long p0, p0, v0

    .line 17
    if-lez p0, :cond_0

    .line 19
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method public static H([BIII)I
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    :goto_0
    if-ge p1, p2, :cond_0

    .line 3
    sget-object v0, Landroidx/media3/common/util/r1;->u:[I

    .line 5
    aget-byte v1, p0, p1

    .line 7
    and-int/lit16 v1, v1, 0xff

    .line 9
    xor-int/2addr p3, v1

    .line 10
    aget p3, v0, p3

    .line 12
    add-int/lit8 p1, p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return p3
.end method

.method public static H0(I)I
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 3
    invoke-static {p0, v0}, Landroidx/media3/common/util/r1;->I0(ILjava/nio/ByteOrder;)I

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static varargs H1(Landroid/app/Activity;[Landroid/net/Uri;)Z
    .locals 4
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    if-ge v2, v0, :cond_1

    .line 6
    aget-object v3, p1, v2

    .line 8
    invoke-static {p0, v3}, Landroidx/media3/common/util/r1;->J1(Landroid/app/Activity;Landroid/net/Uri;)Z

    .line 11
    move-result v3

    .line 12
    if-eqz v3, :cond_0

    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    return v1
.end method

.method public static H2(F)[B
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Lcom/google/common/primitives/l;->F(I)[B

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static I(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroid/os/Handler;
    .locals 1
    .param p1    # Landroid/os/Handler$Callback;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 3
    invoke-direct {v0, p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 6
    return-object v0
.end method

.method public static I0(ILjava/nio/ByteOrder;)I
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    if-eq p0, v0, :cond_6

    .line 5
    const/16 v0, 0x10

    .line 7
    if-eq p0, v0, :cond_4

    .line 9
    const/16 v0, 0x18

    .line 11
    if-eq p0, v0, :cond_2

    .line 13
    const/16 v0, 0x20

    .line 15
    if-eq p0, v0, :cond_0

    .line 17
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_0
    sget-object p0, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 21
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_1

    .line 27
    const/16 p0, 0x16

    .line 29
    return p0

    .line 30
    :cond_1
    const/high16 p0, 0x60000000

    .line 32
    return p0

    .line 33
    :cond_2
    sget-object p0, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 35
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_3

    .line 41
    const/16 p0, 0x15

    .line 43
    return p0

    .line 44
    :cond_3
    const/high16 p0, 0x50000000

    .line 46
    return p0

    .line 47
    :cond_4
    sget-object p0, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 49
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 52
    move-result p0

    .line 53
    if-eqz p0, :cond_5

    .line 55
    const/4 p0, 0x2

    .line 56
    return p0

    .line 57
    :cond_5
    const/high16 p0, 0x10000000

    .line 59
    return p0

    .line 60
    :cond_6
    const/4 p0, 0x3

    .line 61
    return p0
.end method

.method public static varargs I1(Landroid/app/Activity;[Landroidx/media3/common/z0;)Z
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/common/util/r1;->K1(Landroid/app/Activity;[Landroidx/media3/common/z0;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static I2(Ljava/io/InputStream;)[B
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/common/io/h;->u(Ljava/io/InputStream;)[B

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static J()Landroid/os/Handler;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Landroidx/media3/common/util/r1;->K(Landroid/os/Handler$Callback;)Landroid/os/Handler;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public static J0(III)Landroidx/media3/common/m0;
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/m0$b;

    .line 3
    invoke-direct {v0}, Landroidx/media3/common/m0$b;-><init>()V

    .line 6
    const-string v1, "audio/raw"

    .line 8
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 11
    invoke-virtual {v0, p1}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    .line 14
    invoke-virtual {v0, p2}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 17
    invoke-virtual {v0, p0}, Landroidx/media3/common/m0$b;->t0(I)Landroidx/media3/common/m0$b;

    .line 20
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method private static J1(Landroid/app/Activity;Landroid/net/Uri;)Z
    .locals 1

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/common/util/r1;->u1(Landroid/app/Activity;Landroid/net/Uri;)Z

    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    const/16 v0, 0x21

    .line 13
    if-ge p1, v0, :cond_1

    .line 15
    invoke-static {p0}, Landroidx/media3/common/util/r1;->i2(Landroid/app/Activity;)Z

    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_1
    invoke-static {p0}, Landroidx/media3/common/util/r1;->j2(Landroid/app/Activity;)Z

    .line 23
    move-result p0

    .line 24
    return p0
.end method

.method public static varargs J2([I)[B
    .locals 8
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    mul-int/lit8 v0, v0, 0x4

    .line 4
    new-array v0, v0, [B

    .line 6
    array-length v1, p0

    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    :goto_0
    if-ge v2, v1, :cond_0

    .line 11
    aget v4, p0, v2

    .line 13
    add-int/lit8 v5, v3, 0x1

    .line 15
    shr-int/lit8 v6, v4, 0x18

    .line 17
    int-to-byte v6, v6

    .line 18
    aput-byte v6, v0, v3

    .line 20
    add-int/lit8 v6, v3, 0x2

    .line 22
    shr-int/lit8 v7, v4, 0x10

    .line 24
    int-to-byte v7, v7

    .line 25
    aput-byte v7, v0, v5

    .line 27
    add-int/lit8 v5, v3, 0x3

    .line 29
    shr-int/lit8 v7, v4, 0x8

    .line 31
    int-to-byte v7, v7

    .line 32
    aput-byte v7, v0, v6

    .line 34
    add-int/lit8 v3, v3, 0x4

    .line 36
    int-to-byte v4, v4

    .line 37
    aput-byte v4, v0, v5

    .line 39
    add-int/lit8 v2, v2, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    return-object v0
.end method

.method public static K(Landroid/os/Handler$Callback;)Landroid/os/Handler;
    .locals 2
    .param p0    # Landroid/os/Handler$Callback;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    new-instance v1, Landroid/os/Handler;

    .line 10
    invoke-direct {v1, v0, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 13
    return-object v1
.end method

.method public static K0(Landroidx/media3/common/audio/AudioProcessor$a;)Landroidx/media3/common/m0;
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/audio/AudioProcessor$a;->c:I

    .line 3
    iget v1, p0, Landroidx/media3/common/audio/AudioProcessor$a;->b:I

    .line 5
    iget p0, p0, Landroidx/media3/common/audio/AudioProcessor$a;->a:I

    .line 7
    invoke-static {v0, v1, p0}, Landroidx/media3/common/util/r1;->J0(III)Landroidx/media3/common/m0;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static varargs K1(Landroid/app/Activity;[Landroidx/media3/common/z0;)Z
    .locals 7

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    if-ge v2, v0, :cond_4

    .line 6
    aget-object v3, p1, v2

    .line 8
    iget-object v4, v3, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 10
    if-nez v4, :cond_0

    .line 12
    goto :goto_2

    .line 13
    :cond_0
    iget-object v4, v4, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    .line 15
    invoke-static {p0, v4}, Landroidx/media3/common/util/r1;->J1(Landroid/app/Activity;Landroid/net/Uri;)Z

    .line 18
    move-result v4

    .line 19
    const/4 v5, 0x1

    .line 20
    if-eqz v4, :cond_1

    .line 22
    return v5

    .line 23
    :cond_1
    iget-object v3, v3, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 25
    iget-object v3, v3, Landroidx/media3/common/z0$h;->g:Lcom/google/common/collect/k6;

    .line 27
    move v4, v1

    .line 28
    :goto_1
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 31
    move-result v6

    .line 32
    if-ge v4, v6, :cond_3

    .line 34
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    move-result-object v6

    .line 38
    check-cast v6, Landroidx/media3/common/z0$k;

    .line 40
    iget-object v6, v6, Landroidx/media3/common/z0$k;->a:Landroid/net/Uri;

    .line 42
    invoke-static {p0, v6}, Landroidx/media3/common/util/r1;->J1(Landroid/app/Activity;Landroid/net/Uri;)Z

    .line 45
    move-result v6

    .line 46
    if-eqz v6, :cond_2

    .line 48
    return v5

    .line 49
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_4
    return v1
.end method

.method public static K2(I)Ljava/lang/String;
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/String;

    .line 3
    invoke-static {p0}, Lcom/google/common/primitives/l;->F(I)[B

    .line 6
    move-result-object p0

    .line 7
    sget-object v1, Ljava/nio/charset/StandardCharsets;->US_ASCII:Ljava/nio/charset/Charset;

    .line 9
    invoke-direct {v0, p0, v1}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 12
    return-object v0
.end method

.method public static L()Landroid/os/Handler;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Landroidx/media3/common/util/r1;->M(Landroid/os/Handler$Callback;)Landroid/os/Handler;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public static L0(II)I
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/util/r1;->j0(I)I

    .line 4
    move-result p0

    .line 5
    mul-int/2addr p0, p1

    .line 6
    return p0
.end method

.method public static L1(Landroid/util/SparseLongArray;)J
    .locals 5
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/util/SparseLongArray;->size()I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    const-wide v0, 0x7fffffffffffffffL

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    invoke-virtual {p0}, Landroid/util/SparseLongArray;->size()I

    .line 16
    move-result v3

    .line 17
    if-ge v2, v3, :cond_0

    .line 19
    invoke-virtual {p0, v2}, Landroid/util/SparseLongArray;->valueAt(I)J

    .line 22
    move-result-wide v3

    .line 23
    invoke-static {v0, v1, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 26
    move-result-wide v0

    .line 27
    add-int/lit8 v2, v2, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-wide v0

    .line 31
    :cond_1
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 33
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 36
    throw p0
.end method

.method public static L2([B)Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/io/BaseEncoding;->a()Lcom/google/common/io/BaseEncoding;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/common/io/BaseEncoding;->t()Lcom/google/common/io/BaseEncoding;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p0}, Lcom/google/common/io/BaseEncoding;->l([B)Ljava/lang/String;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static M(Landroid/os/Handler$Callback;)Landroid/os/Handler;
    .locals 2
    .param p0    # Landroid/os/Handler$Callback;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/media3/common/util/r1;->s0()Landroid/os/Looper;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroid/os/Handler;

    .line 7
    invoke-direct {v1, v0, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 10
    return-object v1
.end method

.method public static M0(JF)J
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    cmpl-float v0, p2, v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-wide p0

    .line 8
    :cond_0
    long-to-double p0, p0

    .line 9
    float-to-double v0, p2

    .line 10
    div-double/2addr p0, v0

    .line 11
    invoke-static {p0, p1}, Ljava/lang/Math;->round(D)J

    .line 14
    move-result-wide p0

    .line 15
    return-wide p0
.end method

.method public static M1(Ljava/util/List;III)V
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "TT;>;III)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayDeque;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    .line 6
    sub-int/2addr p2, p1

    .line 7
    add-int/lit8 p2, p2, -0x1

    .line 9
    :goto_0
    if-ltz p2, :cond_0

    .line 11
    add-int v1, p1, p2

    .line 13
    invoke-interface {p0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/util/ArrayDeque;->addFirst(Ljava/lang/Object;)V

    .line 20
    add-int/lit8 p2, p2, -0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 26
    move-result p1

    .line 27
    invoke-static {p3, p1}, Ljava/lang/Math;->min(II)I

    .line 30
    move-result p1

    .line 31
    invoke-interface {p0, p1, v0}, Ljava/util/List;->addAll(ILjava/util/Collection;)Z

    .line 34
    return-void
.end method

.method public static M2(II)J
    .locals 4
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    int-to-long v0, p0

    .line 2
    const-wide v2, 0xffffffffL

    .line 7
    and-long/2addr v0, v2

    .line 8
    const/16 p0, 0x20

    .line 10
    shl-long/2addr v0, p0

    .line 11
    int-to-long p0, p1

    .line 12
    and-long/2addr p0, v2

    .line 13
    or-long/2addr p0, v0

    .line 14
    return-wide p0
.end method

.method private static N()Ljava/util/HashMap;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Ljava/util/Locale;->getISOLanguages()[Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/util/HashMap;

    .line 7
    array-length v2, v0

    .line 8
    sget-object v3, Landroidx/media3/common/util/r1;->q:[Ljava/lang/String;

    .line 10
    array-length v3, v3

    .line 11
    add-int/2addr v2, v3

    .line 12
    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    .line 15
    array-length v2, v0

    .line 16
    const/4 v3, 0x0

    .line 17
    move v4, v3

    .line 18
    :goto_0
    if-ge v4, v2, :cond_1

    .line 20
    aget-object v5, v0, v4

    .line 22
    :try_start_0
    new-instance v6, Ljava/util/Locale;

    .line 24
    invoke-direct {v6, v5}, Ljava/util/Locale;-><init>(Ljava/lang/String;)V

    .line 27
    invoke-virtual {v6}, Ljava/util/Locale;->getISO3Language()Ljava/lang/String;

    .line 30
    move-result-object v6

    .line 31
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    move-result v7

    .line 35
    if-nez v7, :cond_0

    .line 37
    invoke-virtual {v1, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/util/MissingResourceException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    :catch_0
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    :goto_1
    sget-object v0, Landroidx/media3/common/util/r1;->q:[Ljava/lang/String;

    .line 45
    array-length v2, v0

    .line 46
    if-ge v3, v2, :cond_2

    .line 48
    aget-object v2, v0, v3

    .line 50
    add-int/lit8 v4, v3, 0x1

    .line 52
    aget-object v0, v0, v4

    .line 54
    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    add-int/lit8 v3, v3, 0x2

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    return-object v1
.end method

.method public static N0(I)Ljava/util/List;
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    and-int/lit8 v1, p0, 0x1

    .line 8
    if-eqz v1, :cond_0

    .line 10
    const-string v1, "main"

    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    :cond_0
    and-int/lit8 v1, p0, 0x2

    .line 17
    if-eqz v1, :cond_1

    .line 19
    const-string v1, "alt"

    .line 21
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 24
    :cond_1
    and-int/lit8 v1, p0, 0x4

    .line 26
    if-eqz v1, :cond_2

    .line 28
    const-string v1, "supplementary"

    .line 30
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    :cond_2
    and-int/lit8 v1, p0, 0x8

    .line 35
    if-eqz v1, :cond_3

    .line 37
    const-string v1, "commentary"

    .line 39
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    :cond_3
    and-int/lit8 v1, p0, 0x10

    .line 44
    if-eqz v1, :cond_4

    .line 46
    const-string v1, "dub"

    .line 48
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 51
    :cond_4
    and-int/lit8 v1, p0, 0x20

    .line 53
    if-eqz v1, :cond_5

    .line 55
    const-string v1, "emergency"

    .line 57
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    :cond_5
    and-int/lit8 v1, p0, 0x40

    .line 62
    if-eqz v1, :cond_6

    .line 64
    const-string v1, "caption"

    .line 66
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 69
    :cond_6
    and-int/lit16 v1, p0, 0x80

    .line 71
    if-eqz v1, :cond_7

    .line 73
    const-string v1, "subtitle"

    .line 75
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 78
    :cond_7
    and-int/lit16 v1, p0, 0x100

    .line 80
    if-eqz v1, :cond_8

    .line 82
    const-string v1, "sign"

    .line 84
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 87
    :cond_8
    and-int/lit16 v1, p0, 0x200

    .line 89
    if-eqz v1, :cond_9

    .line 91
    const-string v1, "describes-video"

    .line 93
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 96
    :cond_9
    and-int/lit16 v1, p0, 0x400

    .line 98
    if-eqz v1, :cond_a

    .line 100
    const-string v1, "describes-music"

    .line 102
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 105
    :cond_a
    and-int/lit16 v1, p0, 0x800

    .line 107
    if-eqz v1, :cond_b

    .line 109
    const-string v1, "enhanced-intelligibility"

    .line 111
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 114
    :cond_b
    and-int/lit16 v1, p0, 0x1000

    .line 116
    if-eqz v1, :cond_c

    .line 118
    const-string v1, "transcribes-dialog"

    .line 120
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 123
    :cond_c
    and-int/lit16 v1, p0, 0x2000

    .line 125
    if-eqz v1, :cond_d

    .line 127
    const-string v1, "easy-read"

    .line 129
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 132
    :cond_d
    and-int/lit16 v1, p0, 0x4000

    .line 134
    if-eqz v1, :cond_e

    .line 136
    const-string v1, "trick-play"

    .line 138
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 141
    :cond_e
    const v1, 0x8000

    .line 144
    and-int/2addr p0, v1

    .line 145
    if-eqz p0, :cond_f

    .line 147
    const-string p0, "auxiliary"

    .line 149
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 152
    :cond_f
    return-object v0
.end method

.method public static N1(J)J
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    cmp-long v0, p0, v0

    .line 8
    if-eqz v0, :cond_1

    .line 10
    const-wide/high16 v0, -0x8000000000000000L

    .line 12
    cmp-long v0, p0, v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-wide/16 v0, 0x3e8

    .line 19
    mul-long/2addr p0, v0

    .line 20
    :cond_1
    :goto_0
    return-wide p0
.end method

.method public static N2(I)J
    .locals 4
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    int-to-long v0, p0

    .line 2
    const-wide v2, 0xffffffffL

    .line 7
    and-long/2addr v0, v2

    .line 8
    return-wide v0
.end method

.method public static O(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->order()Ljava/nio/ByteOrder;

    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {v0, p0}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static O0(I)Ljava/util/List;
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    and-int/lit8 v1, p0, 0x4

    .line 8
    if-eqz v1, :cond_0

    .line 10
    const-string v1, "auto"

    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    :cond_0
    and-int/lit8 v1, p0, 0x1

    .line 17
    if-eqz v1, :cond_1

    .line 19
    const-string v1, "default"

    .line 21
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 24
    :cond_1
    and-int/lit8 p0, p0, 0x2

    .line 26
    if-eqz p0, :cond_2

    .line 28
    const-string p0, "forced"

    .line 30
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    :cond_2
    return-object v0
.end method

.method public static O1(Ljava/lang/String;)Ljava/util/concurrent/ExecutorService;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/util/n1;

    .line 3
    invoke-direct {v0, p0}, Landroidx/media3/common/util/n1;-><init>(Ljava/lang/String;)V

    .line 6
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static O2(Lcom/google/common/util/concurrent/t1;Lcom/google/common/util/concurrent/x;)Lcom/google/common/util/concurrent/t1;
    .locals 3
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "U:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/common/util/concurrent/t1<",
            "TU;>;",
            "Lcom/google/common/util/concurrent/x<",
            "TU;TT;>;)",
            "Lcom/google/common/util/concurrent/t1<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/util/concurrent/m2;->a()Lcom/google/common/util/concurrent/m2;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/media3/common/util/l1;

    .line 7
    invoke-direct {v1, v0, p0}, Landroidx/media3/common/util/l1;-><init>(Lcom/google/common/util/concurrent/m2;Lcom/google/common/util/concurrent/t1;)V

    .line 10
    invoke-static {}, Lcom/google/common/util/concurrent/a2;->c()Ljava/util/concurrent/Executor;

    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/google/common/util/concurrent/m2;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 17
    new-instance v1, Landroidx/media3/common/util/m1;

    .line 19
    invoke-direct {v1, p0, v0, p1}, Landroidx/media3/common/util/m1;-><init>(Lcom/google/common/util/concurrent/t1;Lcom/google/common/util/concurrent/m2;Lcom/google/common/util/concurrent/x;)V

    .line 22
    invoke-static {}, Lcom/google/common/util/concurrent/a2;->c()Ljava/util/concurrent/Executor;

    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p0, v1, p1}, Lcom/google/common/util/concurrent/t1;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 29
    return-object v0
.end method

.method public static P(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/common/util/r1;->Q(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/io/File;->delete()Z

    .line 8
    invoke-virtual {p0}, Ljava/io/File;->mkdir()Z

    .line 11
    return-object p0
.end method

.method public static P0(I)I
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    packed-switch p0, :pswitch_data_0

    .line 4
    :pswitch_0
    const/4 p0, 0x3

    .line 5
    return p0

    .line 6
    :pswitch_1
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :pswitch_2
    const/16 p0, 0xa

    .line 10
    return p0

    .line 11
    :pswitch_3
    const/4 p0, 0x2

    .line 12
    return p0

    .line 13
    :pswitch_4
    const/4 p0, 0x5

    .line 14
    return p0

    .line 15
    :pswitch_5
    const/4 p0, 0x4

    .line 16
    return p0

    .line 17
    :pswitch_6
    const/16 p0, 0x8

    .line 19
    return p0

    .line 20
    :pswitch_7
    const/4 p0, 0x0

    .line 21
    return p0

    .line 1
    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public static P1(Ljava/lang/String;)Ljava/util/concurrent/ScheduledExecutorService;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/util/p1;

    .line 3
    invoke-direct {v0, p0}, Landroidx/media3/common/util/p1;-><init>(Ljava/lang/String;)V

    .line 6
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ScheduledExecutorService;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static P2(Ljava/lang/String;)Ljava/lang/String;
    .locals 8
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    move v3, v2

    .line 8
    :goto_0
    if-ge v2, v0, :cond_1

    .line 10
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 13
    move-result v4

    .line 14
    const/16 v5, 0x25

    .line 16
    if-ne v4, v5, :cond_0

    .line 18
    add-int/lit8 v3, v3, 0x1

    .line 20
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    if-nez v3, :cond_2

    .line 25
    return-object p0

    .line 26
    :cond_2
    mul-int/lit8 v2, v3, 0x2

    .line 28
    sub-int v2, v0, v2

    .line 30
    new-instance v4, Ljava/lang/StringBuilder;

    .line 32
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 35
    sget-object v5, Landroidx/media3/common/util/r1;->k:Ljava/util/regex/Pattern;

    .line 37
    invoke-virtual {v5, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 40
    move-result-object v5

    .line 41
    :goto_1
    if-lez v3, :cond_3

    .line 43
    invoke-virtual {v5}, Ljava/util/regex/Matcher;->find()Z

    .line 46
    move-result v6

    .line 47
    if-eqz v6, :cond_3

    .line 49
    const/4 v6, 0x1

    .line 50
    invoke-virtual {v5, v6}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 53
    move-result-object v6

    .line 54
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    const/16 v7, 0x10

    .line 59
    invoke-static {v6, v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 62
    move-result v6

    .line 63
    int-to-char v6, v6

    .line 64
    invoke-virtual {v5}, Ljava/util/regex/Matcher;->start()I

    .line 67
    move-result v7

    .line 68
    invoke-virtual {v4, p0, v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 71
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 74
    invoke-virtual {v5}, Ljava/util/regex/Matcher;->end()I

    .line 77
    move-result v1

    .line 78
    add-int/lit8 v3, v3, -0x1

    .line 80
    goto :goto_1

    .line 81
    :cond_3
    if-ge v1, v0, :cond_4

    .line 83
    invoke-virtual {v4, p0, v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 86
    :cond_4
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    .line 89
    move-result p0

    .line 90
    if-eq p0, v2, :cond_5

    .line 92
    const/4 p0, 0x0

    .line 93
    return-object p0

    .line 94
    :cond_5
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    move-result-object p0

    .line 98
    return-object p0
.end method

.method public static Q(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {p1, v0, p0}, Ljava/io/File;->createTempFile(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)Ljava/io/File;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static Q0(J)Ljava/lang/String;
    .locals 3
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    new-instance v1, Ljava/util/Formatter;

    .line 8
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 11
    move-result-object v2

    .line 12
    invoke-direct {v1, v0, v2}, Ljava/util/Formatter;-><init>(Ljava/lang/Appendable;Ljava/util/Locale;)V

    .line 15
    invoke-static {v0, v1, p0, p1}, Landroidx/media3/common/util/r1;->R0(Ljava/lang/StringBuilder;Ljava/util/Formatter;J)Ljava/lang/String;

    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static Q1(Ljava/lang/String;)Ljava/lang/String;
    .locals 3
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    const/16 v0, 0x5f

    .line 7
    const/16 v1, 0x2d

    .line 9
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_2

    .line 19
    const-string v1, "und"

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move-object p0, v0

    .line 29
    :cond_2
    :goto_0
    invoke-static {p0}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    move-result-object p0

    .line 33
    const/4 v0, 0x2

    .line 34
    const-string v1, "-"

    .line 36
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 39
    move-result-object v0

    .line 40
    const/4 v1, 0x0

    .line 41
    aget-object v0, v0, v1

    .line 43
    sget-object v1, Landroidx/media3/common/util/r1;->p:Ljava/util/HashMap;

    .line 45
    if-nez v1, :cond_3

    .line 47
    invoke-static {}, Landroidx/media3/common/util/r1;->N()Ljava/util/HashMap;

    .line 50
    move-result-object v1

    .line 51
    sput-object v1, Landroidx/media3/common/util/r1;->p:Ljava/util/HashMap;

    .line 53
    :cond_3
    sget-object v1, Landroidx/media3/common/util/r1;->p:Ljava/util/HashMap;

    .line 55
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Ljava/lang/String;

    .line 61
    if-eqz v1, :cond_4

    .line 63
    invoke-static {v1}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 70
    move-result v0

    .line 71
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 74
    move-result-object p0

    .line 75
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    move-result-object p0

    .line 82
    move-object v0, v1

    .line 83
    :cond_4
    const-string v1, "no"

    .line 85
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    move-result v1

    .line 89
    if-nez v1, :cond_6

    .line 91
    const-string v1, "i"

    .line 93
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    move-result v1

    .line 97
    if-nez v1, :cond_6

    .line 99
    const-string v1, "zh"

    .line 101
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_5

    .line 107
    goto :goto_1

    .line 108
    :cond_5
    return-object p0

    .line 109
    :cond_6
    :goto_1
    invoke-static {p0}, Landroidx/media3/common/util/r1;->G1(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    move-result-object p0

    .line 113
    return-object p0
.end method

.method public static Q2(J)J
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    cmp-long v0, p0, v0

    .line 8
    if-eqz v0, :cond_1

    .line 10
    const-wide/high16 v0, -0x8000000000000000L

    .line 12
    cmp-long v0, p0, v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-wide/16 v0, 0x3e8

    .line 19
    div-long/2addr p0, v0

    .line 20
    :cond_1
    :goto_0
    return-wide p0
.end method

.method public static R(JI)J
    .locals 7
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    int-to-long v2, p2

    .line 2
    const-wide/32 v4, 0xf4240

    .line 5
    sget-object v6, Ljava/math/RoundingMode;->UP:Ljava/math/RoundingMode;

    .line 7
    move-wide v0, p0

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 11
    move-result-wide p0

    .line 12
    return-wide p0
.end method

.method public static R0(Ljava/lang/StringBuilder;Ljava/util/Formatter;J)Ljava/lang/String;
    .locals 9
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    cmp-long v0, p2, v0

    .line 8
    const-wide/16 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 12
    move-wide p2, v1

    .line 13
    :cond_0
    cmp-long v0, p2, v1

    .line 15
    if-gez v0, :cond_1

    .line 17
    const-string v0, "-"

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const-string v0, ""

    .line 22
    :goto_0
    invoke-static {p2, p3}, Ljava/lang/Math;->abs(J)J

    .line 25
    move-result-wide p2

    .line 26
    const-wide/16 v3, 0x1f4

    .line 28
    add-long/2addr p2, v3

    .line 29
    const-wide/16 v3, 0x3e8

    .line 31
    div-long/2addr p2, v3

    .line 32
    const-wide/16 v3, 0x3c

    .line 34
    rem-long v5, p2, v3

    .line 36
    div-long v7, p2, v3

    .line 38
    rem-long/2addr v7, v3

    .line 39
    const-wide/16 v3, 0xe10

    .line 41
    div-long/2addr p2, v3

    .line 42
    const/4 v3, 0x0

    .line 43
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 46
    cmp-long p0, p2, v1

    .line 48
    if-lez p0, :cond_2

    .line 50
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 53
    move-result-object p0

    .line 54
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 57
    move-result-object p2

    .line 58
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 61
    move-result-object p3

    .line 62
    filled-new-array {v0, p0, p2, p3}, [Ljava/lang/Object;

    .line 65
    move-result-object p0

    .line 66
    const-string p2, "%s%d:%02d:%02d"

    .line 68
    invoke-virtual {p1, p2, p0}, Ljava/util/Formatter;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/util/Formatter;

    .line 71
    move-result-object p0

    .line 72
    invoke-virtual {p0}, Ljava/util/Formatter;->toString()Ljava/lang/String;

    .line 75
    move-result-object p0

    .line 76
    return-object p0

    .line 77
    :cond_2
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 80
    move-result-object p0

    .line 81
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 84
    move-result-object p2

    .line 85
    filled-new-array {v0, p0, p2}, [Ljava/lang/Object;

    .line 88
    move-result-object p0

    .line 89
    const-string p2, "%s%02d:%02d"

    .line 91
    invoke-virtual {p1, p2, p0}, Ljava/util/Formatter;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/util/Formatter;

    .line 94
    move-result-object p0

    .line 95
    invoke-virtual {p0}, Ljava/util/Formatter;->toString()Ljava/lang/String;

    .line 98
    move-result-object p0

    .line 99
    return-object p0
.end method

.method public static R1([Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;TT;)[TT;"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    add-int/lit8 v0, v0, 0x1

    .line 4
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 7
    move-result-object v0

    .line 8
    array-length p0, p0

    .line 9
    aput-object p1, v0, p0

    .line 11
    return-object v0
.end method

.method public static R2(Landroid/os/Parcel;Z)V
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    return-void
.end method

.method public static S(Landroid/app/NotificationManager;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/app/NotificationManager;->getNotificationChannel(Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/media3/common/util/r1$b;->a(Landroid/app/NotificationManager;Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    return-void
.end method

.method public static S0()[Ljava/lang/String;
    .locals 3
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/media3/common/util/r1;->T0()[Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    array-length v2, v0

    .line 7
    if-ge v1, v2, :cond_0

    .line 9
    aget-object v2, v0, v1

    .line 11
    invoke-static {v2}, Landroidx/media3/common/util/r1;->Q1(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    move-result-object v2

    .line 15
    aput-object v2, v0, v1

    .line 17
    add-int/lit8 v1, v1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object v0
.end method

.method public static S1([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 3
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;[TT;)[TT;"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    array-length v1, p1

    .line 3
    add-int/2addr v0, v1

    .line 4
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 7
    move-result-object v0

    .line 8
    array-length p0, p0

    .line 9
    array-length v1, p1

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-static {p1, v2, v0, p0, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 14
    return-object v0
.end method

.method public static T(Ljava/lang/String;)Ljava/lang/String;
    .locals 6
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    move v3, v2

    .line 8
    :goto_0
    if-ge v2, v0, :cond_1

    .line 10
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 13
    move-result v4

    .line 14
    invoke-static {v4}, Landroidx/media3/common/util/r1;->u2(C)Z

    .line 17
    move-result v4

    .line 18
    if-eqz v4, :cond_0

    .line 20
    add-int/lit8 v3, v3, 0x1

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    if-nez v3, :cond_2

    .line 27
    return-object p0

    .line 28
    :cond_2
    new-instance v2, Ljava/lang/StringBuilder;

    .line 30
    mul-int/lit8 v4, v3, 0x2

    .line 32
    add-int/2addr v4, v0

    .line 33
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 36
    :goto_1
    if-lez v3, :cond_4

    .line 38
    add-int/lit8 v4, v1, 0x1

    .line 40
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 43
    move-result v1

    .line 44
    invoke-static {v1}, Landroidx/media3/common/util/r1;->u2(C)Z

    .line 47
    move-result v5

    .line 48
    if-eqz v5, :cond_3

    .line 50
    const/16 v5, 0x25

    .line 52
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 55
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    add-int/lit8 v3, v3, -0x1

    .line 64
    goto :goto_2

    .line 65
    :cond_3
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 68
    :goto_2
    move v1, v4

    .line 69
    goto :goto_1

    .line 70
    :cond_4
    if-ge v1, v0, :cond_5

    .line 72
    invoke-virtual {v2, p0, v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 75
    :cond_5
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    move-result-object p0

    .line 79
    return-object p0
.end method

.method private static T0()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Landroidx/media3/common/util/r1;->U0(Landroid/content/res/Configuration;)[Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public static T1([Ljava/lang/Object;I)[Ljava/lang/Object;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;I)[TT;"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    if-gt p1, v0, :cond_0

    .line 4
    const/4 v0, 0x1

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 10
    invoke-static {p0, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static U(Landroid/net/Uri;)Landroid/net/Uri;
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v1, Landroidx/media3/common/util/r1;->l:Ljava/util/regex/Pattern;

    .line 10
    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_1

    .line 27
    const-string v0, "Manifest"

    .line 29
    invoke-static {p0, v0}, Landroid/net/Uri;->withAppendedPath(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 32
    move-result-object p0

    .line 33
    :cond_1
    :goto_0
    return-object p0
.end method

.method private static U0(Landroid/content/res/Configuration;)[Ljava/lang/String;
    .locals 2
    .annotation build Landroidx/annotation/x0;
        value = 0x18
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/os/LocaleList;->toLanguageTags()Ljava/lang/String;

    .line 8
    move-result-object p0

    .line 9
    const/4 v0, -0x1

    .line 10
    const-string v1, ","

    .line 12
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static U1([Ljava/lang/Object;II)[Ljava/lang/Object;
    .locals 3
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;II)[TT;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ltz p1, :cond_0

    .line 5
    move v2, v1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v2, v0

    .line 8
    :goto_0
    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    .line 11
    array-length v2, p0

    .line 12
    if-gt p2, v2, :cond_1

    .line 14
    move v0, v1

    .line 15
    :cond_1
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 18
    invoke-static {p0, p1, p2}, Ljava/util/Arrays;->copyOfRange([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static varargs V(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 3
    invoke-static {v0, p0, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static V0(Ljava/lang/String;)Ljava/lang/String;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    :try_start_0
    const-string v0, "android.os.SystemProperties"

    .line 3
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "get"

    .line 9
    const-class v2, Ljava/lang/String;

    .line 11
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 18
    move-result-object v1

    .line 19
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    return-object v0

    .line 30
    :catch_0
    move-exception v0

    .line 31
    new-instance v1, Ljava/lang/StringBuilder;

    .line 33
    const-string v2, "Failed to read system property "

    .line 35
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 38
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    move-result-object p0

    .line 45
    const-string v1, "Util"

    .line 47
    invoke-static {v1, p0, v0}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 50
    const/4 p0, 0x0

    .line 51
    return-object p0
.end method

.method public static V1(Ljava/util/List;[Ljava/lang/Object;)V
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "TT;>;[TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    array-length v1, p1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 14
    invoke-interface {p0, p1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 17
    return-void
.end method

.method public static W([B)Ljava/lang/String;
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/String;

    .line 3
    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 5
    invoke-direct {v0, p0, v1}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 8
    return-object v0
.end method

.method public static W0(I)Ljava/lang/String;
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    packed-switch p0, :pswitch_data_0

    .line 4
    const/16 v0, 0x2710

    .line 6
    if-lt p0, v0, :cond_0

    .line 8
    const-string v0, "custom ("

    .line 10
    const-string v1, ")"

    .line 12
    invoke-static {v0, p0, v1}, Landroidx/camera/camera2/internal/y4;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    const-string p0, "?"

    .line 19
    return-object p0

    .line 20
    :pswitch_0
    const-string p0, "camera motion"

    .line 22
    return-object p0

    .line 23
    :pswitch_1
    const-string p0, "metadata"

    .line 25
    return-object p0

    .line 26
    :pswitch_2
    const-string p0, "image"

    .line 28
    return-object p0

    .line 29
    :pswitch_3
    const-string p0, "text"

    .line 31
    return-object p0

    .line 32
    :pswitch_4
    const-string p0, "video"

    .line 34
    return-object p0

    .line 35
    :pswitch_5
    const-string p0, "audio"

    .line 37
    return-object p0

    .line 38
    :pswitch_6
    const-string p0, "default"

    .line 40
    return-object p0

    .line 41
    :pswitch_7
    const-string p0, "unknown"

    .line 43
    return-object p0

    .line 44
    :pswitch_8
    const-string p0, "none"

    .line 46
    return-object p0

    .line 1
    :pswitch_data_0
    .packed-switch -0x2
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static W1(Ljava/lang/String;)J
    .locals 10
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/util/r1;->i:Ljava/util/regex/Pattern;

    .line 3
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_6

    .line 13
    const/16 p0, 0x9

    .line 15
    invoke-virtual {v0, p0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 18
    move-result-object v1

    .line 19
    const/4 v2, 0x0

    .line 20
    if-nez v1, :cond_0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    invoke-virtual {v0, p0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 26
    move-result-object p0

    .line 27
    const-string v1, "Z"

    .line 29
    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_1

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/16 p0, 0xc

    .line 38
    invoke-virtual {v0, p0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 41
    move-result-object p0

    .line 42
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 45
    move-result p0

    .line 46
    mul-int/lit8 p0, p0, 0x3c

    .line 48
    const/16 v1, 0xd

    .line 50
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 53
    move-result-object v1

    .line 54
    if-eqz v1, :cond_2

    .line 56
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 59
    move-result v1

    .line 60
    add-int/2addr v1, p0

    .line 61
    move v2, v1

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    move v2, p0

    .line 64
    :goto_0
    const/16 p0, 0xb

    .line 66
    invoke-virtual {v0, p0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 69
    move-result-object p0

    .line 70
    const-string v1, "-"

    .line 72
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    move-result p0

    .line 76
    if-eqz p0, :cond_3

    .line 78
    mul-int/lit8 v2, v2, -0x1

    .line 80
    :cond_3
    :goto_1
    new-instance v3, Ljava/util/GregorianCalendar;

    .line 82
    const-string p0, "GMT"

    .line 84
    invoke-static {p0}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 87
    move-result-object p0

    .line 88
    invoke-direct {v3, p0}, Ljava/util/GregorianCalendar;-><init>(Ljava/util/TimeZone;)V

    .line 91
    invoke-virtual {v3}, Ljava/util/Calendar;->clear()V

    .line 94
    const/4 p0, 0x1

    .line 95
    invoke-virtual {v0, p0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 98
    move-result-object v1

    .line 99
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 102
    move-result v4

    .line 103
    const/4 v1, 0x2

    .line 104
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 107
    move-result-object v1

    .line 108
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 111
    move-result v1

    .line 112
    add-int/lit8 v5, v1, -0x1

    .line 114
    const/4 p0, 0x3

    .line 115
    invoke-virtual {v0, p0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 118
    move-result-object v1

    .line 119
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 122
    move-result v6

    .line 123
    const/4 v1, 0x4

    .line 124
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 127
    move-result-object v1

    .line 128
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 131
    move-result v7

    .line 132
    const/4 v1, 0x5

    .line 133
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 136
    move-result-object v1

    .line 137
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 140
    move-result v8

    .line 141
    const/4 v1, 0x6

    .line 142
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 145
    move-result-object v1

    .line 146
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 149
    move-result v9

    .line 150
    invoke-virtual/range {v3 .. v9}, Ljava/util/Calendar;->set(IIIIII)V

    .line 153
    const/16 v1, 0x8

    .line 155
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 158
    move-result-object v4

    .line 159
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 162
    move-result v4

    .line 163
    if-nez v4, :cond_4

    .line 165
    new-instance v4, Ljava/math/BigDecimal;

    .line 167
    new-instance v5, Ljava/lang/StringBuilder;

    .line 169
    const-string v6, "0."

    .line 171
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 174
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 177
    move-result-object v0

    .line 178
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 184
    move-result-object v0

    .line 185
    invoke-direct {v4, v0}, Ljava/math/BigDecimal;-><init>(Ljava/lang/String;)V

    .line 188
    invoke-virtual {v4, p0}, Ljava/math/BigDecimal;->movePointRight(I)Ljava/math/BigDecimal;

    .line 191
    move-result-object p0

    .line 192
    invoke-virtual {p0}, Ljava/math/BigDecimal;->intValue()I

    .line 195
    move-result p0

    .line 196
    const/16 v0, 0xe

    .line 198
    invoke-virtual {v3, v0, p0}, Ljava/util/Calendar;->set(II)V

    .line 201
    :cond_4
    invoke-virtual {v3}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 204
    move-result-wide v0

    .line 205
    if-eqz v2, :cond_5

    .line 207
    int-to-long v2, v2

    .line 208
    const-wide/32 v4, 0xea60

    .line 211
    mul-long/2addr v2, v4

    .line 212
    sub-long/2addr v0, v2

    .line 213
    :cond_5
    return-wide v0

    .line 214
    :cond_6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 216
    const-string v1, "Invalid date/time format: "

    .line 218
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 221
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 227
    move-result-object p0

    .line 228
    const/4 v0, 0x0

    .line 229
    invoke-static {p0, v0}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 232
    move-result-object p0

    .line 233
    throw p0
.end method

.method public static X([BII)Ljava/lang/String;
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/String;

    .line 3
    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 5
    invoke-direct {v0, p0, p1, p2, v1}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 8
    return-object v0
.end method

.method public static X0(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 8
    move-result-object p0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0, v0, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 13
    move-result-object p0

    .line 14
    iget-object p0, p0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    goto :goto_0

    .line 17
    :catch_0
    const-string p0, "?"

    .line 19
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 21
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    const-string p1, "/"

    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    const-string p0, " (Linux;Android "

    .line 37
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    sget-object p0, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 42
    const-string p1, ") AndroidXMedia3/1.10.1"

    .line 44
    invoke-static {v0, p0, p1}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static X1(Ljava/lang/String;)J
    .locals 14
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/util/r1;->j:Ljava/util/regex/Pattern;

    .line 3
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 10
    move-result v1

    .line 11
    const-wide v2, 0x408f400000000000L    # 1000.0

    .line 16
    const-wide v4, 0x40ac200000000000L    # 3600.0

    .line 21
    if-eqz v1, :cond_7

    .line 23
    const/4 p0, 0x1

    .line 24
    invoke-virtual {v0, p0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 27
    move-result-object p0

    .line 28
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 31
    move-result p0

    .line 32
    const/4 v1, 0x3

    .line 33
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 36
    move-result-object v1

    .line 37
    const-wide/16 v6, 0x0

    .line 39
    if-eqz v1, :cond_0

    .line 41
    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 44
    move-result-wide v8

    .line 45
    const-wide v10, 0x417e1852c0000000L    # 3.1556908E7

    .line 50
    mul-double/2addr v8, v10

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    move-wide v8, v6

    .line 53
    :goto_0
    const/4 v1, 0x5

    .line 54
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 57
    move-result-object v1

    .line 58
    if-eqz v1, :cond_1

    .line 60
    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 63
    move-result-wide v10

    .line 64
    const-wide v12, 0x4144103580000000L    # 2629739.0

    .line 69
    mul-double/2addr v10, v12

    .line 70
    goto :goto_1

    .line 71
    :cond_1
    move-wide v10, v6

    .line 72
    :goto_1
    add-double/2addr v8, v10

    .line 73
    const/4 v1, 0x7

    .line 74
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 77
    move-result-object v1

    .line 78
    if-eqz v1, :cond_2

    .line 80
    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 83
    move-result-wide v10

    .line 84
    const-wide v12, 0x40f5180000000000L    # 86400.0

    .line 89
    mul-double/2addr v10, v12

    .line 90
    goto :goto_2

    .line 91
    :cond_2
    move-wide v10, v6

    .line 92
    :goto_2
    add-double/2addr v8, v10

    .line 93
    const/16 v1, 0xa

    .line 95
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 98
    move-result-object v1

    .line 99
    if-eqz v1, :cond_3

    .line 101
    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 104
    move-result-wide v10

    .line 105
    mul-double/2addr v10, v4

    .line 106
    goto :goto_3

    .line 107
    :cond_3
    move-wide v10, v6

    .line 108
    :goto_3
    add-double/2addr v8, v10

    .line 109
    const/16 v1, 0xc

    .line 111
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 114
    move-result-object v1

    .line 115
    if-eqz v1, :cond_4

    .line 117
    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 120
    move-result-wide v4

    .line 121
    const-wide/high16 v10, 0x404e000000000000L    # 60.0

    .line 123
    mul-double/2addr v4, v10

    .line 124
    goto :goto_4

    .line 125
    :cond_4
    move-wide v4, v6

    .line 126
    :goto_4
    add-double/2addr v8, v4

    .line 127
    const/16 v1, 0xe

    .line 129
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 132
    move-result-object v0

    .line 133
    if-eqz v0, :cond_5

    .line 135
    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 138
    move-result-wide v6

    .line 139
    :cond_5
    add-double/2addr v8, v6

    .line 140
    mul-double/2addr v8, v2

    .line 141
    double-to-long v0, v8

    .line 142
    if-nez p0, :cond_6

    .line 144
    neg-long v0, v0

    .line 145
    :cond_6
    return-wide v0

    .line 146
    :cond_7
    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 149
    move-result-wide v0

    .line 150
    mul-double/2addr v0, v4

    .line 151
    mul-double/2addr v0, v2

    .line 152
    double-to-long v0, v0

    .line 153
    return-wide v0
.end method

.method public static Y(Landroid/content/Context;)I
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/audio/m;->c(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/media/AudioManager;->generateAudioSessionId()I

    .line 8
    move-result p0

    .line 9
    const/4 v0, -0x1

    .line 10
    if-eq p0, v0, :cond_0

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public static Y0(Ljava/lang/String;)[B
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static Y1(JJ)F
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p2, v0

    .line 5
    const/high16 v1, 0x42c80000    # 100.0f

    .line 7
    if-eqz v0, :cond_0

    .line 9
    cmp-long v0, p0, p2

    .line 11
    if-nez v0, :cond_0

    .line 13
    return v1

    .line 14
    :cond_0
    long-to-float p0, p0

    .line 15
    long-to-float p1, p2

    .line 16
    div-float/2addr p0, p1

    .line 17
    mul-float/2addr p0, v1

    .line 18
    return p0
.end method

.method public static Z(I)Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_2

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_1

    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_0

    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    const-string p0, "application/x-mpegURL"

    .line 13
    return-object p0

    .line 14
    :cond_1
    const-string p0, "application/vnd.ms-sstr+xml"

    .line 16
    return-object p0

    .line 17
    :cond_2
    const-string p0, "application/dash+xml"

    .line 19
    return-object p0
.end method

.method public static Z0([B)[B
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 3
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 6
    :try_start_0
    new-instance v1, Ljava/util/zip/GZIPOutputStream;

    .line 8
    invoke-direct {v1, v0}, Ljava/util/zip/GZIPOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    :try_start_1
    invoke-virtual {v1, p0}, Ljava/io/OutputStream;->write([B)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    :try_start_2
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 17
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :catchall_0
    move-exception p0

    .line 23
    :try_start_3
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 26
    goto :goto_0

    .line 27
    :catchall_1
    move-exception v0

    .line 28
    :try_start_4
    invoke-virtual {p0, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 31
    :goto_0
    throw p0
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 32
    :catch_0
    move-exception p0

    .line 33
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 35
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 38
    throw v0
.end method

.method public static Z1(JJ)I
    .locals 6
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x64

    .line 3
    invoke-static {p0, p1, v0, v1}, Lcom/google/common/math/h;->y(JJ)J

    .line 6
    move-result-wide v2

    .line 7
    const-wide v4, 0x7fffffffffffffffL

    .line 12
    cmp-long v4, v2, v4

    .line 14
    if-eqz v4, :cond_0

    .line 16
    const-wide/high16 v4, -0x8000000000000000L

    .line 18
    cmp-long v4, v2, v4

    .line 20
    if-eqz v4, :cond_0

    .line 22
    div-long/2addr v2, p2

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    div-long/2addr p2, v0

    .line 25
    div-long v2, p0, p2

    .line 27
    :goto_0
    invoke-static {v2, v3}, Lcom/google/common/primitives/l;->A(J)I

    .line 30
    move-result p0

    .line 31
    return p0
.end method

.method public static synthetic a(Lcom/google/common/util/concurrent/m2;Ljava/lang/Runnable;Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/google/common/util/concurrent/m2;->isCancelled()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 11
    invoke-virtual {p0, p2}, Lcom/google/common/util/concurrent/m2;->set(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    invoke-virtual {p0, p1}, Lcom/google/common/util/concurrent/m2;->setException(Ljava/lang/Throwable;)Z

    .line 19
    :goto_0
    return-void
.end method

.method public static a0(I)I
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    packed-switch p0, :pswitch_data_0

    .line 4
    :pswitch_0
    const p0, 0x7fffffff

    .line 7
    return p0

    .line 8
    :pswitch_1
    const/16 p0, 0x22

    .line 10
    return p0

    .line 11
    :pswitch_2
    const/16 p0, 0x1f

    .line 13
    return p0

    .line 14
    :pswitch_3
    const/16 p0, 0x1e

    .line 16
    return p0

    .line 17
    :pswitch_4
    const/16 p0, 0x19

    .line 19
    return p0

    .line 20
    :pswitch_5
    const/16 p0, 0x1c

    .line 22
    return p0

    .line 23
    :pswitch_6
    const/16 p0, 0x17

    .line 25
    return p0

    .line 26
    :pswitch_7
    const/16 p0, 0x15

    .line 28
    return p0

    .line 29
    :pswitch_8
    const/4 p0, 0x3

    .line 30
    return p0

    .line 1
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_8
        :pswitch_8
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_0
        :pswitch_4
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method public static a1(Landroidx/media3/common/m1;)Z
    .locals 2
    .param p0    # Landroidx/media3/common/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-interface {p0, v0}, Landroidx/media3/common/m1;->b0(I)Z

    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 10
    invoke-interface {p0}, Landroidx/media3/common/m1;->pause()V

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public static a2(Landroid/os/Handler;Ljava/lang/Runnable;)Z
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Ljava/lang/Thread;->isAlive()Z

    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 15
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_0
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 20
    move-result-object v1

    .line 21
    if-ne v0, v1, :cond_1

    .line 23
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 26
    const/4 p0, 0x1

    .line 27
    return p0

    .line 28
    :cond_1
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 31
    move-result p0

    .line 32
    return p0
.end method

.method public static synthetic b(Lcom/google/common/util/concurrent/m2;Lcom/google/common/util/concurrent/t1;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/common/util/concurrent/m2;->isCancelled()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, 0x0

    .line 8
    invoke-interface {p1, p0}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 11
    :cond_0
    return-void
.end method

.method public static b0(I)I
    .locals 4
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p0, :cond_1

    .line 4
    const/4 v1, 0x4

    .line 5
    if-eq p0, v0, :cond_0

    .line 7
    const/4 v2, 0x2

    .line 8
    if-eq p0, v2, :cond_0

    .line 10
    if-eq p0, v1, :cond_0

    .line 12
    const/4 v3, 0x5

    .line 13
    if-eq p0, v3, :cond_0

    .line 15
    const/16 v3, 0x8

    .line 17
    if-eq p0, v3, :cond_0

    .line 19
    const/16 v1, 0xa

    .line 21
    if-eq p0, v1, :cond_1

    .line 23
    return v2

    .line 24
    :cond_0
    return v1

    .line 25
    :cond_1
    return v0
.end method

.method public static b1(Landroidx/media3/common/m1;)Z
    .locals 4
    .param p0    # Landroidx/media3/common/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    invoke-interface {p0}, Landroidx/media3/common/m1;->getPlaybackState()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v1, v2, :cond_1

    .line 12
    const/4 v3, 0x2

    .line 13
    invoke-interface {p0, v3}, Landroidx/media3/common/m1;->b0(I)Z

    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_1

    .line 19
    invoke-interface {p0}, Landroidx/media3/common/m1;->prepare()V

    .line 22
    :goto_0
    move v0, v2

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const/4 v3, 0x4

    .line 25
    if-ne v1, v3, :cond_2

    .line 27
    invoke-interface {p0, v3}, Landroidx/media3/common/m1;->b0(I)Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 33
    invoke-interface {p0}, Landroidx/media3/common/m1;->m1()V

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    :goto_1
    invoke-interface {p0, v2}, Landroidx/media3/common/m1;->b0(I)Z

    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_3

    .line 43
    invoke-interface {p0}, Landroidx/media3/common/m1;->play()V

    .line 46
    return v2

    .line 47
    :cond_3
    return v0
.end method

.method public static b2(Landroidx/media3/common/util/x;Ljava/lang/Runnable;)Z
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/util/x;->k()Landroid/os/Looper;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Ljava/lang/Thread;->isAlive()Z

    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 15
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_0
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 20
    move-result-object v1

    .line 21
    if-ne v0, v1, :cond_1

    .line 23
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 26
    const/4 p0, 0x1

    .line 27
    return p0

    .line 28
    :cond_1
    invoke-interface {p0, p1}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 31
    move-result p0

    .line 32
    return p0
.end method

.method public static synthetic c(Lcom/google/common/util/concurrent/t1;Lcom/google/common/util/concurrent/m2;Lcom/google/common/util/concurrent/x;)V
    .locals 0

    .prologue
    .line 1
    :try_start_0
    invoke-static {p0}, Lcom/google/common/util/concurrent/h1;->j(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    :try_start_1
    invoke-interface {p2, p0}, Lcom/google/common/util/concurrent/x;->apply(Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;

    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p1, p0}, Lcom/google/common/util/concurrent/m2;->setFuture(Lcom/google/common/util/concurrent/t1;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p0

    .line 14
    invoke-virtual {p1, p0}, Lcom/google/common/util/concurrent/m2;->setException(Ljava/lang/Throwable;)Z

    .line 17
    goto :goto_2

    .line 18
    :catch_0
    move-exception p0

    .line 19
    goto :goto_0

    .line 20
    :catch_1
    move-exception p0

    .line 21
    :goto_0
    invoke-virtual {p1, p0}, Lcom/google/common/util/concurrent/m2;->setException(Ljava/lang/Throwable;)Z

    .line 24
    goto :goto_2

    .line 25
    :catch_2
    move-exception p0

    .line 26
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 29
    move-result-object p2

    .line 30
    if-nez p2, :cond_0

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    move-object p0, p2

    .line 34
    :goto_1
    invoke-virtual {p1, p0}, Lcom/google/common/util/concurrent/m2;->setException(Ljava/lang/Throwable;)Z

    .line 37
    goto :goto_2

    .line 38
    :catch_3
    const/4 p0, 0x0

    .line 39
    invoke-virtual {p1, p0}, Lcom/google/common/util/concurrent/m2;->cancel(Z)Z

    .line 42
    :goto_2
    return-void
.end method

.method public static c0(III)Landroid/media/AudioFormat;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/media/AudioFormat$Builder;

    .line 3
    invoke-direct {v0}, Landroid/media/AudioFormat$Builder;-><init>()V

    .line 6
    invoke-virtual {v0, p0}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0, p2}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static c1(Landroidx/media3/common/m1;)Z
    .locals 1
    .param p0    # Landroidx/media3/common/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, v0}, Landroidx/media3/common/util/r1;->d1(Landroidx/media3/common/m1;Z)Z

    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static c2(Landroid/os/Handler;Ljava/lang/Runnable;Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/os/Handler;",
            "Ljava/lang/Runnable;",
            "TT;)",
            "Lcom/google/common/util/concurrent/t1<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/util/concurrent/m2;->a()Lcom/google/common/util/concurrent/m2;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/media3/common/util/o1;

    .line 7
    invoke-direct {v1, v0, p1, p2}, Landroidx/media3/common/util/o1;-><init>(Lcom/google/common/util/concurrent/m2;Ljava/lang/Runnable;Ljava/lang/Object;)V

    .line 10
    invoke-static {p0, v1}, Landroidx/media3/common/util/r1;->a2(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    .line 13
    return-object v0
.end method

.method public static synthetic d(Ljava/lang/String;Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 3
    invoke-direct {v0, p1, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 6
    return-object v0
.end method

.method public static d0(I)I
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0xa

    .line 3
    const/16 v1, 0x18fc

    .line 5
    const/16 v2, 0x20

    .line 7
    if-eq p0, v0, :cond_6

    .line 9
    const/16 v0, 0x10

    .line 11
    const/4 v3, 0x0

    .line 12
    if-eq p0, v0, :cond_4

    .line 14
    const/16 v0, 0x18

    .line 16
    if-eq p0, v0, :cond_2

    .line 18
    packed-switch p0, :pswitch_data_0

    .line 21
    packed-switch p0, :pswitch_data_1

    .line 24
    return v3

    .line 25
    :pswitch_0
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 27
    if-lt p0, v2, :cond_0

    .line 29
    const p0, 0xc0b58fc

    .line 32
    return p0

    .line 33
    :cond_0
    return v3

    .line 34
    :pswitch_1
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 36
    if-lt p0, v2, :cond_1

    .line 38
    const p0, 0x1cbd81c

    .line 41
    return p0

    .line 42
    :cond_1
    return v3

    .line 43
    :pswitch_2
    const p0, 0xb58fc

    .line 46
    return p0

    .line 47
    :pswitch_3
    return v1

    .line 48
    :pswitch_4
    const/16 p0, 0x4fc

    .line 50
    return p0

    .line 51
    :pswitch_5
    const/16 p0, 0xfc

    .line 53
    return p0

    .line 54
    :pswitch_6
    const/16 p0, 0xdc

    .line 56
    return p0

    .line 57
    :pswitch_7
    const/16 p0, 0xcc

    .line 59
    return p0

    .line 60
    :pswitch_8
    const/16 p0, 0x1c

    .line 62
    return p0

    .line 63
    :pswitch_9
    const/16 p0, 0xc

    .line 65
    return p0

    .line 66
    :pswitch_a
    const/4 p0, 0x4

    .line 67
    return p0

    .line 68
    :cond_2
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 70
    if-lt p0, v2, :cond_3

    .line 72
    const p0, 0x3fffffc

    .line 75
    return p0

    .line 76
    :cond_3
    return v3

    .line 77
    :cond_4
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 79
    if-lt p0, v2, :cond_5

    .line 81
    const p0, 0xc3b58fc

    .line 84
    return p0

    .line 85
    :cond_5
    return v3

    .line 86
    :cond_6
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 88
    if-lt p0, v2, :cond_7

    .line 90
    const p0, 0xb40fc

    .line 93
    return p0

    .line 94
    :cond_7
    return v1

    .line 18
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch

    .line 21
    :pswitch_data_1
    .packed-switch 0xc
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static d1(Landroidx/media3/common/m1;Z)Z
    .locals 0
    .param p0    # Landroidx/media3/common/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/common/util/r1;->w2(Landroidx/media3/common/m1;Z)Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-static {p0}, Landroidx/media3/common/util/r1;->b1(Landroidx/media3/common/m1;)Z

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    invoke-static {p0}, Landroidx/media3/common/util/r1;->a1(Landroidx/media3/common/m1;)Z

    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public static d2(Ljava/nio/ByteBuffer;I)V
    .locals 5
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/high16 v0, -0x1000000

    .line 3
    and-int/2addr v0, p1

    .line 4
    const/4 v1, 0x1

    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 8
    const/high16 v0, -0x800000    # Float.NEGATIVE_INFINITY

    .line 10
    and-int v3, p1, v0

    .line 12
    if-ne v3, v0, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v2

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    :goto_0
    move v0, v1

    .line 18
    :goto_1
    const-string v3, "Value out of range of 24-bit integer: %s"

    .line 20
    invoke-static {p1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 23
    move-result-object v4

    .line 24
    invoke-static {v0, v3, v4}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 27
    invoke-virtual {p0}, Ljava/nio/Buffer;->remaining()I

    .line 30
    move-result v0

    .line 31
    const/4 v3, 0x3

    .line 32
    if-lt v0, v3, :cond_2

    .line 34
    goto :goto_2

    .line 35
    :cond_2
    move v1, v2

    .line 36
    :goto_2
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 39
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->order()Ljava/nio/ByteOrder;

    .line 42
    move-result-object v0

    .line 43
    sget-object v1, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 45
    const/high16 v2, 0xff0000

    .line 47
    if-ne v0, v1, :cond_3

    .line 49
    and-int v0, p1, v2

    .line 51
    shr-int/lit8 v0, v0, 0x10

    .line 53
    :goto_3
    int-to-byte v0, v0

    .line 54
    goto :goto_4

    .line 55
    :cond_3
    and-int/lit16 v0, p1, 0xff

    .line 57
    goto :goto_3

    .line 58
    :goto_4
    const v3, 0xff00

    .line 61
    and-int/2addr v3, p1

    .line 62
    shr-int/lit8 v3, v3, 0x8

    .line 64
    int-to-byte v3, v3

    .line 65
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->order()Ljava/nio/ByteOrder;

    .line 68
    move-result-object v4

    .line 69
    if-ne v4, v1, :cond_4

    .line 71
    and-int/lit16 p1, p1, 0xff

    .line 73
    :goto_5
    int-to-byte p1, p1

    .line 74
    goto :goto_6

    .line 75
    :cond_4
    and-int/2addr p1, v2

    .line 76
    shr-int/lit8 p1, p1, 0x10

    .line 78
    goto :goto_5

    .line 79
    :goto_6
    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 82
    move-result-object p0

    .line 83
    invoke-virtual {p0, v3}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 86
    move-result-object p0

    .line 87
    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 90
    return-void
.end method

.method public static synthetic e(Ljava/lang/String;Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 3
    invoke-direct {v0, p1, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 6
    return-object v0
.end method

.method public static e0(I)I
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    if-eqz p0, :cond_5

    .line 4
    const/4 v1, 0x1

    .line 5
    if-eq p0, v1, :cond_4

    .line 7
    if-eq p0, v0, :cond_3

    .line 9
    const/4 v0, 0x4

    .line 10
    if-eq p0, v0, :cond_2

    .line 12
    const/4 v0, 0x5

    .line 13
    if-eq p0, v0, :cond_2

    .line 15
    const/16 v0, 0x8

    .line 17
    if-eq p0, v0, :cond_1

    .line 19
    const/16 v0, 0xa

    .line 21
    if-eq p0, v0, :cond_0

    .line 23
    return v1

    .line 24
    :cond_0
    const/16 p0, 0xb

    .line 26
    return p0

    .line 27
    :cond_1
    const/4 p0, 0x3

    .line 28
    return p0

    .line 29
    :cond_2
    return v0

    .line 30
    :cond_3
    const/4 p0, 0x6

    .line 31
    return p0

    .line 32
    :cond_4
    const/16 p0, 0xd

    .line 34
    return p0

    .line 35
    :cond_5
    return v0
.end method

.method public static e1(Landroid/net/Uri;)I
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    const-string v1, "rtsp"

    .line 9
    invoke-static {v1, v0}, Lcom/google/common/base/c;->a(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 15
    const-string v1, "rtspt"

    .line 17
    invoke-static {v1, v0}, Lcom/google/common/base/c;->a(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    :cond_0
    const/4 p0, 0x3

    .line 24
    return p0

    .line 25
    :cond_1
    invoke-virtual {p0}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x4

    .line 30
    if-nez v0, :cond_2

    .line 32
    return v1

    .line 33
    :cond_2
    const/16 v2, 0x2e

    .line 35
    invoke-virtual {v0, v2}, Ljava/lang/String;->lastIndexOf(I)I

    .line 38
    move-result v2

    .line 39
    const/4 v3, 0x1

    .line 40
    if-ltz v2, :cond_3

    .line 42
    add-int/2addr v2, v3

    .line 43
    invoke-virtual {v0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 46
    move-result-object v0

    .line 47
    invoke-static {v0}, Landroidx/media3/common/util/r1;->h1(Ljava/lang/String;)I

    .line 50
    move-result v0

    .line 51
    if-eq v0, v1, :cond_3

    .line 53
    return v0

    .line 54
    :cond_3
    sget-object v0, Landroidx/media3/common/util/r1;->l:Ljava/util/regex/Pattern;

    .line 56
    invoke-virtual {p0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 59
    move-result-object p0

    .line 60
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_6

    .line 73
    const/4 v0, 0x2

    .line 74
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 77
    move-result-object p0

    .line 78
    if-eqz p0, :cond_5

    .line 80
    const-string v1, "format=mpd-time-csf"

    .line 82
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_4

    .line 88
    const/4 p0, 0x0

    .line 89
    return p0

    .line 90
    :cond_4
    const-string v1, "format=m3u8-aapl"

    .line 92
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 95
    move-result p0

    .line 96
    if-eqz p0, :cond_5

    .line 98
    return v0

    .line 99
    :cond_5
    return v3

    .line 100
    :cond_6
    return v1
.end method

.method public static e2(Landroid/os/Parcel;)Z
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/os/Parcel;->readInt()I

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public static f(JJJ)J
    .locals 6
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/google/common/math/h;->x(JJ)J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/high16 v2, -0x8000000000000000L

    .line 7
    cmp-long v4, v0, v2

    .line 9
    if-nez v4, :cond_0

    .line 11
    add-long v4, p0, p2

    .line 13
    cmp-long v2, v4, v2

    .line 15
    if-nez v2, :cond_1

    .line 17
    :cond_0
    const-wide v2, 0x7fffffffffffffffL

    .line 22
    cmp-long v4, v0, v2

    .line 24
    if-nez v4, :cond_2

    .line 26
    add-long/2addr p0, p2

    .line 27
    cmp-long p0, p0, v2

    .line 29
    if-eqz p0, :cond_2

    .line 31
    :cond_1
    return-wide p4

    .line 32
    :cond_2
    return-wide v0
.end method

.method public static f0(I)Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_4

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_3

    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_2

    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p0, v0, :cond_1

    .line 12
    const/4 v0, 0x4

    .line 13
    if-ne p0, v0, :cond_0

    .line 15
    const-string p0, "depth metadata"

    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    const-string v0, "Unsupported auxiliary track type"

    .line 22
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    throw p0

    .line 26
    :cond_1
    const-string p0, "depth-inverse"

    .line 28
    return-object p0

    .line 29
    :cond_2
    const-string p0, "depth-linear"

    .line 31
    return-object p0

    .line 32
    :cond_3
    const-string p0, "original"

    .line 34
    return-object p0

    .line 35
    :cond_4
    const-string p0, "undefined"

    .line 37
    return-object p0
.end method

.method public static f1(Landroid/net/Uri;Ljava/lang/String;)I
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {p0}, Landroidx/media3/common/util/r1;->e1(Landroid/net/Uri;)I

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    invoke-static {p1}, Landroidx/media3/common/util/r1;->h1(Ljava/lang/String;)I

    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public static f2(Ljava/io/File;)V
    .locals 4
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_0

    .line 11
    aget-object v3, v0, v2

    .line 13
    invoke-static {v3}, Landroidx/media3/common/util/r1;->f2(Ljava/io/File;)V

    .line 16
    add-int/lit8 v2, v2, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0}, Ljava/io/File;->delete()Z

    .line 22
    return-void
.end method

.method public static g(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0
    .param p0    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/l;
        imports = {
            "java.util.Objects"
        }
        replacement = "Objects.equals(o1, o2)"
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static g0(Landroidx/media3/common/m1;Landroidx/media3/common/m1$c;)Landroidx/media3/common/m1$c;
    .locals 10
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->w()Z

    .line 4
    move-result v0

    .line 5
    invoke-interface {p0}, Landroidx/media3/common/m1;->J0()Z

    .line 8
    move-result v1

    .line 9
    invoke-interface {p0}, Landroidx/media3/common/m1;->d2()Z

    .line 12
    move-result v2

    .line 13
    invoke-interface {p0}, Landroidx/media3/common/m1;->Y()Z

    .line 16
    move-result v3

    .line 17
    invoke-interface {p0}, Landroidx/media3/common/m1;->c1()Z

    .line 20
    move-result v4

    .line 21
    invoke-interface {p0}, Landroidx/media3/common/m1;->K1()Z

    .line 24
    move-result v5

    .line 25
    invoke-interface {p0}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0}, Landroidx/media3/common/o4;->z()Z

    .line 32
    move-result p0

    .line 33
    new-instance v6, Landroidx/media3/common/m1$c$a;

    .line 35
    invoke-direct {v6}, Landroidx/media3/common/m1$c$a;-><init>()V

    .line 38
    invoke-virtual {v6, p1}, Landroidx/media3/common/m1$c$a;->b(Landroidx/media3/common/m1$c;)Landroidx/media3/common/m1$c$a;

    .line 41
    xor-int/lit8 p1, v0, 0x1

    .line 43
    const/4 v7, 0x4

    .line 44
    invoke-virtual {v6, v7, p1}, Landroidx/media3/common/m1$c$a;->e(IZ)Landroidx/media3/common/m1$c$a;

    .line 47
    const/4 p1, 0x0

    .line 48
    const/4 v7, 0x1

    .line 49
    if-eqz v1, :cond_0

    .line 51
    if-nez v0, :cond_0

    .line 53
    move v8, v7

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    move v8, p1

    .line 56
    :goto_0
    const/4 v9, 0x5

    .line 57
    invoke-virtual {v6, v9, v8}, Landroidx/media3/common/m1$c$a;->e(IZ)Landroidx/media3/common/m1$c$a;

    .line 60
    if-eqz v2, :cond_1

    .line 62
    if-nez v0, :cond_1

    .line 64
    move v8, v7

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    move v8, p1

    .line 67
    :goto_1
    const/4 v9, 0x6

    .line 68
    invoke-virtual {v6, v9, v8}, Landroidx/media3/common/m1$c$a;->e(IZ)Landroidx/media3/common/m1$c$a;

    .line 71
    if-nez p0, :cond_3

    .line 73
    if-nez v2, :cond_2

    .line 75
    if-eqz v4, :cond_2

    .line 77
    if-eqz v1, :cond_3

    .line 79
    :cond_2
    if-nez v0, :cond_3

    .line 81
    move v2, v7

    .line 82
    goto :goto_2

    .line 83
    :cond_3
    move v2, p1

    .line 84
    :goto_2
    const/4 v8, 0x7

    .line 85
    invoke-virtual {v6, v8, v2}, Landroidx/media3/common/m1$c$a;->e(IZ)Landroidx/media3/common/m1$c$a;

    .line 88
    if-eqz v3, :cond_4

    .line 90
    if-nez v0, :cond_4

    .line 92
    move v2, v7

    .line 93
    goto :goto_3

    .line 94
    :cond_4
    move v2, p1

    .line 95
    :goto_3
    const/16 v8, 0x8

    .line 97
    invoke-virtual {v6, v8, v2}, Landroidx/media3/common/m1$c$a;->e(IZ)Landroidx/media3/common/m1$c$a;

    .line 100
    if-nez p0, :cond_6

    .line 102
    if-nez v3, :cond_5

    .line 104
    if-eqz v4, :cond_6

    .line 106
    if-eqz v5, :cond_6

    .line 108
    :cond_5
    if-nez v0, :cond_6

    .line 110
    move p0, v7

    .line 111
    goto :goto_4

    .line 112
    :cond_6
    move p0, p1

    .line 113
    :goto_4
    const/16 v2, 0x9

    .line 115
    invoke-virtual {v6, v2, p0}, Landroidx/media3/common/m1$c$a;->e(IZ)Landroidx/media3/common/m1$c$a;

    .line 118
    xor-int/lit8 p0, v0, 0x1

    .line 120
    const/16 v2, 0xa

    .line 122
    invoke-virtual {v6, v2, p0}, Landroidx/media3/common/m1$c$a;->e(IZ)Landroidx/media3/common/m1$c$a;

    .line 125
    if-eqz v1, :cond_7

    .line 127
    if-nez v0, :cond_7

    .line 129
    move p0, v7

    .line 130
    goto :goto_5

    .line 131
    :cond_7
    move p0, p1

    .line 132
    :goto_5
    const/16 v2, 0xb

    .line 134
    invoke-virtual {v6, v2, p0}, Landroidx/media3/common/m1$c$a;->e(IZ)Landroidx/media3/common/m1$c$a;

    .line 137
    if-eqz v1, :cond_8

    .line 139
    if-nez v0, :cond_8

    .line 141
    move p1, v7

    .line 142
    :cond_8
    const/16 p0, 0xc

    .line 144
    invoke-virtual {v6, p0, p1}, Landroidx/media3/common/m1$c$a;->e(IZ)Landroidx/media3/common/m1$c$a;

    .line 147
    invoke-virtual {v6}, Landroidx/media3/common/m1$c$a;->f()Landroidx/media3/common/m1$c;

    .line 150
    move-result-object p0

    .line 151
    return-object p0
.end method

.method public static g1(Ljava/lang/String;)I
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "file:///"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Landroidx/media3/common/util/r1;->e1(Landroid/net/Uri;)I

    .line 22
    move-result p0

    .line 23
    return p0
.end method

.method public static g2(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;
    .locals 2
    .param p1    # Landroid/content/BroadcastReceiver;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x21

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    invoke-virtual {p0, p1, p2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 v0, 0x4

    .line 13
    invoke-virtual {p0, p1, p2, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static h(Ljava/util/List;Ljava/lang/Comparable;ZZ)I
    .locals 4
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/lang/Comparable<",
            "-TT;>;>(",
            "Ljava/util/List<",
            "+",
            "Ljava/lang/Comparable<",
            "-TT;>;>;TT;ZZ)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Ljava/util/Collections;->binarySearch(Ljava/util/List;Ljava/lang/Object;)I

    .line 4
    move-result v0

    .line 5
    if-gez v0, :cond_0

    .line 7
    not-int p1, v0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 12
    move-result v1

    .line 13
    :goto_0
    add-int/lit8 v2, v0, 0x1

    .line 15
    if-ge v2, v1, :cond_1

    .line 17
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v3

    .line 21
    check-cast v3, Ljava/lang/Comparable;

    .line 23
    invoke-interface {v3, p1}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 26
    move-result v3

    .line 27
    if-nez v3, :cond_1

    .line 29
    move v0, v2

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    if-eqz p2, :cond_2

    .line 33
    move p1, v0

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    move p1, v2

    .line 36
    :goto_1
    if-eqz p3, :cond_3

    .line 38
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 41
    move-result p0

    .line 42
    add-int/lit8 p0, p0, -0x1

    .line 44
    invoke-static {p0, p1}, Ljava/lang/Math;->min(II)I

    .line 47
    move-result p0

    .line 48
    return p0

    .line 49
    :cond_3
    return p1
.end method

.method public static h0(Ljava/nio/ByteBuffer;I)I
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->order()Ljava/nio/ByteOrder;

    .line 8
    move-result-object p0

    .line 9
    sget-object v0, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 11
    if-ne p0, v0, :cond_0

    .line 13
    return p1

    .line 14
    :cond_0
    invoke-static {p1}, Ljava/lang/Integer;->reverseBytes(I)I

    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public static h1(Ljava/lang/String;)I
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-static {p0}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    const/4 v3, -0x1

    .line 12
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 15
    move-result v4

    .line 16
    sparse-switch v4, :sswitch_data_0

    .line 19
    goto :goto_0

    .line 20
    :sswitch_0
    const-string v4, "m3u8"

    .line 22
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    move-result p0

    .line 26
    if-nez p0, :cond_0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v3, 0x3

    .line 30
    goto :goto_0

    .line 31
    :sswitch_1
    const-string v4, "isml"

    .line 33
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    move-result p0

    .line 37
    if-nez p0, :cond_1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move v3, v0

    .line 41
    goto :goto_0

    .line 42
    :sswitch_2
    const-string v4, "mpd"

    .line 44
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    move-result p0

    .line 48
    if-nez p0, :cond_2

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    move v3, v1

    .line 52
    goto :goto_0

    .line 53
    :sswitch_3
    const-string v4, "ism"

    .line 55
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    move-result p0

    .line 59
    if-nez p0, :cond_3

    .line 61
    goto :goto_0

    .line 62
    :cond_3
    move v3, v2

    .line 63
    :goto_0
    packed-switch v3, :pswitch_data_0

    .line 66
    const/4 p0, 0x4

    .line 67
    return p0

    .line 68
    :pswitch_0
    return v0

    .line 69
    :pswitch_1
    return v2

    .line 70
    :pswitch_2
    return v1

    .line 16
    :sswitch_data_0
    .sparse-switch
        0x19883 -> :sswitch_3
        0x1a721 -> :sswitch_2
        0x317849 -> :sswitch_1
        0x325a49 -> :sswitch_0
    .end sparse-switch

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_0
    .end packed-switch
.end method

.method public static h2(Ljava/util/List;II)V
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "TT;>;II)V"
        }
    .end annotation

    .prologue
    .line 1
    if-ltz p1, :cond_1

    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    if-gt p2, v0, :cond_1

    .line 9
    if-gt p1, p2, :cond_1

    .line 11
    if-eq p1, p2, :cond_0

    .line 13
    invoke-interface {p0, p1, p2}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p0}, Ljava/util/List;->clear()V

    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 23
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 26
    throw p0
.end method

.method public static i([IIZZ)I
    .locals 3
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Ljava/util/Arrays;->binarySearch([II)I

    .line 4
    move-result v0

    .line 5
    if-gez v0, :cond_0

    .line 7
    not-int p1, v0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    :goto_0
    add-int/lit8 v1, v0, 0x1

    .line 11
    array-length v2, p0

    .line 12
    if-ge v1, v2, :cond_1

    .line 14
    aget v2, p0, v1

    .line 16
    if-ne v2, p1, :cond_1

    .line 18
    move v0, v1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    if-eqz p2, :cond_2

    .line 22
    move p1, v0

    .line 23
    goto :goto_1

    .line 24
    :cond_2
    move p1, v1

    .line 25
    :goto_1
    if-eqz p3, :cond_3

    .line 27
    array-length p0, p0

    .line 28
    add-int/lit8 p0, p0, -0x1

    .line 30
    invoke-static {p0, p1}, Ljava/lang/Math;->min(II)I

    .line 33
    move-result p0

    .line 34
    return p0

    .line 35
    :cond_3
    return p1
.end method

.method public static i0(I)I
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p0, 0x1

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    const/4 v0, 0x4

    .line 9
    and-int/2addr p0, v0

    .line 10
    if-ne p0, v0, :cond_1

    .line 12
    or-int/lit8 p0, v1, 0x4

    .line 14
    return p0

    .line 15
    :cond_1
    return v1
.end method

.method public static i1(Landroid/net/Uri;Ljava/lang/String;)I
    .locals 5
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x1

    .line 4
    const/4 v3, 0x0

    .line 5
    if-nez p1, :cond_0

    .line 7
    invoke-static {p0}, Landroidx/media3/common/util/r1;->e1(Landroid/net/Uri;)I

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, -0x1

    .line 13
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 16
    move-result v4

    .line 17
    sparse-switch v4, :sswitch_data_0

    .line 20
    goto :goto_0

    .line 21
    :sswitch_0
    const-string v4, "application/x-rtsp"

    .line 23
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    move p0, v0

    .line 31
    goto :goto_0

    .line 32
    :sswitch_1
    const-string v4, "application/dash+xml"

    .line 34
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_2

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    move p0, v1

    .line 42
    goto :goto_0

    .line 43
    :sswitch_2
    const-string v4, "application/vnd.ms-sstr+xml"

    .line 45
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    move-result p1

    .line 49
    if-nez p1, :cond_3

    .line 51
    goto :goto_0

    .line 52
    :cond_3
    move p0, v2

    .line 53
    goto :goto_0

    .line 54
    :sswitch_3
    const-string v4, "application/x-mpegURL"

    .line 56
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_4

    .line 62
    goto :goto_0

    .line 63
    :cond_4
    move p0, v3

    .line 64
    :goto_0
    packed-switch p0, :pswitch_data_0

    .line 67
    const/4 p0, 0x4

    .line 68
    return p0

    .line 69
    :pswitch_0
    return v0

    .line 70
    :pswitch_1
    return v3

    .line 71
    :pswitch_2
    return v2

    .line 72
    :pswitch_3
    return v1

    .line 17
    :sswitch_data_0
    .sparse-switch
        -0x3a5c4caa -> :sswitch_3
        -0x957ced0 -> :sswitch_2
        0x3d3887d -> :sswitch_1
        0x44d481f3 -> :sswitch_0
    .end sparse-switch

    .line 64
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static i2(Landroid/app/Activity;)Z
    .locals 3

    .prologue
    .line 1
    const-string v0, "android.permission.READ_EXTERNAL_STORAGE"

    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 10
    filled-new-array {v0}, [Ljava/lang/String;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0, v0, v2}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    return v2
.end method

.method public static j([JJZZ)I
    .locals 4
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Ljava/util/Arrays;->binarySearch([JJ)I

    .line 4
    move-result v0

    .line 5
    if-gez v0, :cond_0

    .line 7
    not-int p1, v0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    :goto_0
    add-int/lit8 v1, v0, 0x1

    .line 11
    array-length v2, p0

    .line 12
    if-ge v1, v2, :cond_1

    .line 14
    aget-wide v2, p0, v1

    .line 16
    cmp-long v2, v2, p1

    .line 18
    if-nez v2, :cond_1

    .line 20
    move v0, v1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    if-eqz p3, :cond_2

    .line 24
    move p1, v0

    .line 25
    goto :goto_1

    .line 26
    :cond_2
    move p1, v1

    .line 27
    :goto_1
    if-eqz p4, :cond_3

    .line 29
    array-length p0, p0

    .line 30
    add-int/lit8 p0, p0, -0x1

    .line 32
    invoke-static {p0, p1}, Ljava/lang/Math;->min(II)I

    .line 35
    move-result p0

    .line 36
    return p0

    .line 37
    :cond_3
    return p1
.end method

.method public static j0(I)I
    .locals 4
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p0, v0, :cond_4

    .line 4
    const/4 v1, 0x3

    .line 5
    if-eq p0, v1, :cond_3

    .line 7
    const/4 v2, 0x4

    .line 8
    if-eq p0, v2, :cond_2

    .line 10
    const/16 v3, 0x15

    .line 12
    if-eq p0, v3, :cond_1

    .line 14
    const/16 v3, 0x16

    .line 16
    if-eq p0, v3, :cond_2

    .line 18
    const/high16 v3, 0x10000000

    .line 20
    if-eq p0, v3, :cond_4

    .line 22
    const/high16 v0, 0x50000000

    .line 24
    if-eq p0, v0, :cond_1

    .line 26
    const/high16 v0, 0x60000000

    .line 28
    if-eq p0, v0, :cond_2

    .line 30
    const/high16 v0, 0x70000000

    .line 32
    if-ne p0, v0, :cond_0

    .line 34
    const/16 p0, 0x8

    .line 36
    return p0

    .line 37
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 39
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 42
    throw p0

    .line 43
    :cond_1
    return v1

    .line 44
    :cond_2
    return v2

    .line 45
    :cond_3
    const/4 p0, 0x1

    .line 46
    return p0

    .line 47
    :cond_4
    return v0
.end method

.method public static j1(Landroidx/media3/common/util/s0;Landroidx/media3/common/util/s0;Ljava/util/zip/Inflater;)Z
    .locals 3
    .param p2    # Ljava/util/zip/Inflater;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->b()I

    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 16
    move-result v2

    .line 17
    if-ge v0, v2, :cond_1

    .line 19
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 22
    move-result v0

    .line 23
    mul-int/lit8 v0, v0, 0x2

    .line 25
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->d(I)V

    .line 28
    :cond_1
    if-nez p2, :cond_2

    .line 30
    new-instance p2, Ljava/util/zip/Inflater;

    .line 32
    invoke-direct {p2}, Ljava/util/zip/Inflater;-><init>()V

    .line 35
    :cond_2
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->f()[B

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 42
    move-result v2

    .line 43
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 46
    move-result p0

    .line 47
    invoke-virtual {p2, v0, v2, p0}, Ljava/util/zip/Inflater;->setInput([BII)V

    .line 50
    move p0, v1

    .line 51
    :cond_3
    :goto_0
    :try_start_0
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->b()I

    .line 58
    move-result v2

    .line 59
    sub-int/2addr v2, p0

    .line 60
    invoke-virtual {p2, v0, p0, v2}, Ljava/util/zip/Inflater;->inflate([BII)I

    .line 63
    move-result v0

    .line 64
    add-int/2addr p0, v0

    .line 65
    invoke-virtual {p2}, Ljava/util/zip/Inflater;->finished()Z

    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_4

    .line 71
    invoke-virtual {p1, p0}, Landroidx/media3/common/util/s0;->i0(I)V
    :try_end_0
    .catch Ljava/util/zip/DataFormatException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    invoke-virtual {p2}, Ljava/util/zip/Inflater;->reset()V

    .line 77
    const/4 p0, 0x1

    .line 78
    return p0

    .line 79
    :catchall_0
    move-exception p0

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    :try_start_1
    invoke-virtual {p2}, Ljava/util/zip/Inflater;->needsDictionary()Z

    .line 84
    move-result v0

    .line 85
    if-nez v0, :cond_6

    .line 87
    invoke-virtual {p2}, Ljava/util/zip/Inflater;->needsInput()Z

    .line 90
    move-result v0

    .line 91
    if-eqz v0, :cond_5

    .line 93
    goto :goto_1

    .line 94
    :cond_5
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->b()I

    .line 97
    move-result v0

    .line 98
    if-ne p0, v0, :cond_3

    .line 100
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->b()I

    .line 103
    move-result v0

    .line 104
    mul-int/lit8 v0, v0, 0x2

    .line 106
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->d(I)V
    :try_end_1
    .catch Ljava/util/zip/DataFormatException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 109
    goto :goto_0

    .line 110
    :cond_6
    :goto_1
    invoke-virtual {p2}, Ljava/util/zip/Inflater;->reset()V

    .line 113
    return v1

    .line 114
    :goto_2
    invoke-virtual {p2}, Ljava/util/zip/Inflater;->reset()V

    .line 117
    throw p0

    .line 118
    :catch_0
    invoke-virtual {p2}, Ljava/util/zip/Inflater;->reset()V

    .line 121
    return v1
.end method

.method private static j2(Landroid/app/Activity;)Z
    .locals 5
    .annotation build Landroidx/annotation/x0;
        api = 0x21
    .end annotation

    .prologue
    .line 1
    const-string v0, "android.permission.READ_MEDIA_AUDIO"

    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const-string v3, "android.permission.READ_MEDIA_IMAGES"

    .line 10
    const-string v4, "android.permission.READ_MEDIA_VIDEO"

    .line 12
    if-nez v1, :cond_1

    .line 14
    invoke-virtual {p0, v4}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_1

    .line 20
    invoke-virtual {p0, v3}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return v2

    .line 28
    :cond_1
    :goto_0
    filled-new-array {v0, v3, v4}, [Ljava/lang/String;

    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p0, v0, v2}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    .line 35
    const/4 p0, 0x1

    .line 36
    return p0
.end method

.method public static k(Landroidx/media3/common/util/d0;JZZ)I
    .locals 6
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/d0;->d()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    if-gt v2, v0, :cond_1

    .line 11
    add-int v3, v2, v0

    .line 13
    ushr-int/lit8 v3, v3, 0x1

    .line 15
    invoke-virtual {p0, v3}, Landroidx/media3/common/util/d0;->c(I)J

    .line 18
    move-result-wide v4

    .line 19
    cmp-long v4, v4, p1

    .line 21
    if-gez v4, :cond_0

    .line 23
    add-int/lit8 v2, v3, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    add-int/lit8 v3, v3, -0x1

    .line 28
    move v0, v3

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    if-eqz p3, :cond_2

    .line 32
    add-int/lit8 p3, v0, 0x1

    .line 34
    invoke-virtual {p0}, Landroidx/media3/common/util/d0;->d()I

    .line 37
    move-result v2

    .line 38
    if-ge p3, v2, :cond_2

    .line 40
    invoke-virtual {p0, p3}, Landroidx/media3/common/util/d0;->c(I)J

    .line 43
    move-result-wide v2

    .line 44
    cmp-long p0, v2, p1

    .line 46
    if-nez p0, :cond_2

    .line 48
    return p3

    .line 49
    :cond_2
    if-eqz p4, :cond_3

    .line 51
    const/4 p0, -0x1

    .line 52
    if-ne v0, p0, :cond_3

    .line 54
    return v1

    .line 55
    :cond_3
    return v0
.end method

.method public static k0(Ljava/lang/String;)[B
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/io/BaseEncoding;->a()Lcom/google/common/io/BaseEncoding;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/common/io/BaseEncoding;->r()Lcom/google/common/io/BaseEncoding;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p0}, Lcom/google/common/io/BaseEncoding;->g(Ljava/lang/CharSequence;)[B

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static k1(I)Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x24

    .line 3
    invoke-static {p0, v0}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static k2(JI)J
    .locals 7
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    int-to-long v4, p2

    .line 2
    sget-object v6, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 4
    const-wide/32 v2, 0xf4240

    .line 7
    move-wide v0, p0

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 11
    move-result-wide p0

    .line 12
    return-wide p0
.end method

.method public static l(Ljava/util/List;Ljava/lang/Comparable;ZZ)I
    .locals 3
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/lang/Comparable<",
            "-TT;>;>(",
            "Ljava/util/List<",
            "+",
            "Ljava/lang/Comparable<",
            "-TT;>;>;TT;ZZ)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Ljava/util/Collections;->binarySearch(Ljava/util/List;Ljava/lang/Object;)I

    .line 4
    move-result v0

    .line 5
    if-gez v0, :cond_0

    .line 7
    add-int/lit8 v0, v0, 0x2

    .line 9
    neg-int p0, v0

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    :goto_0
    add-int/lit8 v1, v0, -0x1

    .line 13
    if-ltz v1, :cond_1

    .line 15
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Ljava/lang/Comparable;

    .line 21
    invoke-interface {v2, p1}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_1

    .line 27
    move v0, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    if-eqz p2, :cond_2

    .line 31
    move p0, v0

    .line 32
    goto :goto_1

    .line 33
    :cond_2
    move p0, v1

    .line 34
    :goto_1
    if-eqz p3, :cond_3

    .line 36
    const/4 p1, 0x0

    .line 37
    invoke-static {p1, p0}, Ljava/lang/Math;->max(II)I

    .line 40
    move-result p0

    .line 41
    :cond_3
    return p0
.end method

.method public static l0(Ljava/lang/String;I)I
    .locals 4
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/util/r1;->B2(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    array-length v0, p0

    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    if-ge v1, v0, :cond_1

    .line 10
    aget-object v3, p0, v1

    .line 12
    invoke-static {v3}, Landroidx/media3/common/h1;->p(Ljava/lang/String;)I

    .line 15
    move-result v3

    .line 16
    if-ne p1, v3, :cond_0

    .line 18
    add-int/lit8 v2, v2, 0x1

    .line 20
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return v2
.end method

.method private static l1(Landroid/app/Activity;Landroid/net/Uri;)Z
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 5
    move-result-object p1

    .line 6
    if-nez p1, :cond_0

    .line 8
    return v0

    .line 9
    :cond_0
    new-instance v1, Ljava/io/File;

    .line 11
    invoke-direct {v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 14
    invoke-virtual {v1}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    .line 25
    move-result-object v1

    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-virtual {p0, v2}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 30
    move-result-object p0

    .line 31
    if-nez p0, :cond_1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {p0}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    .line 37
    move-result-object v2

    .line 38
    :goto_0
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 41
    move-result p0

    .line 42
    if-nez p0, :cond_3

    .line 44
    if-eqz v2, :cond_2

    .line 46
    invoke-virtual {p1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 49
    move-result p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    if-eqz p0, :cond_2

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    return v0

    .line 54
    :cond_3
    :goto_1
    const/4 p0, 0x1

    .line 55
    return p0

    .line 56
    :catch_0
    return v0
.end method

.method public static l2(JJJ)J
    .locals 7
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    sget-object v6, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 3
    move-wide v0, p0

    .line 4
    move-wide v2, p2

    .line 5
    move-wide v4, p4

    .line 6
    invoke-static/range {v0 .. v6}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 9
    move-result-wide p0

    .line 10
    return-wide p0
.end method

.method public static m([IIZZ)I
    .locals 3
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Ljava/util/Arrays;->binarySearch([II)I

    .line 4
    move-result v0

    .line 5
    if-gez v0, :cond_0

    .line 7
    add-int/lit8 v0, v0, 0x2

    .line 9
    neg-int p0, v0

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    :goto_0
    add-int/lit8 v1, v0, -0x1

    .line 13
    if-ltz v1, :cond_1

    .line 15
    aget v2, p0, v1

    .line 17
    if-ne v2, p1, :cond_1

    .line 19
    move v0, v1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    if-eqz p2, :cond_2

    .line 23
    move p0, v0

    .line 24
    goto :goto_1

    .line 25
    :cond_2
    move p0, v1

    .line 26
    :goto_1
    if-eqz p3, :cond_3

    .line 28
    const/4 p1, 0x0

    .line 29
    invoke-static {p1, p0}, Ljava/lang/Math;->max(II)I

    .line 32
    move-result p0

    .line 33
    :cond_3
    return p0
.end method

.method public static m0(Ljava/lang/String;I)Ljava/lang/String;
    .locals 6
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/util/r1;->B2(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    array-length v0, p0

    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_0

    .line 9
    return-object v1

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    array-length v2, p0

    .line 16
    const/4 v3, 0x0

    .line 17
    :goto_0
    if-ge v3, v2, :cond_3

    .line 19
    aget-object v4, p0, v3

    .line 21
    invoke-static {v4}, Landroidx/media3/common/h1;->p(Ljava/lang/String;)I

    .line 24
    move-result v5

    .line 25
    if-ne p1, v5, :cond_2

    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 30
    move-result v5

    .line 31
    if-lez v5, :cond_1

    .line 33
    const-string v5, ","

    .line 35
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    :cond_1
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 47
    move-result p0

    .line 48
    if-lez p0, :cond_4

    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :cond_4
    return-object v1
.end method

.method public static m1(Landroid/content/Context;)Z
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 4
    move-result-object p0

    .line 5
    const-string v0, "android.hardware.type.automotive"

    .line 7
    invoke-virtual {p0, v0}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static m2(Ljava/util/List;JJ)[J
    .locals 6
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;JJ)[J"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v5, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 3
    move-object v0, p0

    .line 4
    move-wide v1, p1

    .line 5
    move-wide v3, p3

    .line 6
    invoke-static/range {v0 .. v5}, Landroidx/media3/common/util/r1;->q2(Ljava/util/List;JJLjava/math/RoundingMode;)[J

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static n([JJZZ)I
    .locals 4
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Ljava/util/Arrays;->binarySearch([JJ)I

    .line 4
    move-result v0

    .line 5
    if-gez v0, :cond_0

    .line 7
    add-int/lit8 v0, v0, 0x2

    .line 9
    neg-int p0, v0

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    :goto_0
    add-int/lit8 v1, v0, -0x1

    .line 13
    if-ltz v1, :cond_1

    .line 15
    aget-wide v2, p0, v1

    .line 17
    cmp-long v2, v2, p1

    .line 19
    if-nez v2, :cond_1

    .line 21
    move v0, v1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    if-eqz p3, :cond_2

    .line 25
    move p0, v0

    .line 26
    goto :goto_1

    .line 27
    :cond_2
    move p0, v1

    .line 28
    :goto_1
    if-eqz p4, :cond_3

    .line 30
    const/4 p1, 0x0

    .line 31
    invoke-static {p1, p0}, Ljava/lang/Math;->max(II)I

    .line 34
    move-result p0

    .line 35
    :cond_3
    return p0
.end method

.method public static n0(Ljava/lang/String;I)Ljava/lang/String;
    .locals 6
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/util/r1;->B2(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    array-length v0, p0

    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_0

    .line 9
    return-object v1

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    array-length v2, p0

    .line 16
    const/4 v3, 0x0

    .line 17
    :goto_0
    if-ge v3, v2, :cond_3

    .line 19
    aget-object v4, p0, v3

    .line 21
    invoke-static {v4}, Landroidx/media3/common/h1;->p(Ljava/lang/String;)I

    .line 24
    move-result v5

    .line 25
    if-eq p1, v5, :cond_2

    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 30
    move-result v5

    .line 31
    if-lez v5, :cond_1

    .line 33
    const-string v5, ","

    .line 35
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    :cond_1
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 47
    move-result p0

    .line 48
    if-lez p0, :cond_4

    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :cond_4
    return-object v1
.end method

.method public static n1(Ljava/lang/String;)Z
    .locals 4
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, -0x1

    .line 7
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 10
    move-result v3

    .line 11
    sparse-switch v3, :sswitch_data_0

    .line 14
    goto :goto_0

    .line 15
    :sswitch_0
    const-string v3, "image/png"

    .line 17
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v2, 0x6

    .line 25
    goto :goto_0

    .line 26
    :sswitch_1
    const-string v3, "image/bmp"

    .line 28
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    move-result p0

    .line 32
    if-nez p0, :cond_1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v2, 0x5

    .line 36
    goto :goto_0

    .line 37
    :sswitch_2
    const-string v3, "image/webp"

    .line 39
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    move-result p0

    .line 43
    if-nez p0, :cond_2

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    const/4 v2, 0x4

    .line 47
    goto :goto_0

    .line 48
    :sswitch_3
    const-string v3, "image/jpeg"

    .line 50
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    move-result p0

    .line 54
    if-nez p0, :cond_3

    .line 56
    goto :goto_0

    .line 57
    :cond_3
    const/4 v2, 0x3

    .line 58
    goto :goto_0

    .line 59
    :sswitch_4
    const-string v3, "image/heif"

    .line 61
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    move-result p0

    .line 65
    if-nez p0, :cond_4

    .line 67
    goto :goto_0

    .line 68
    :cond_4
    const/4 v2, 0x2

    .line 69
    goto :goto_0

    .line 70
    :sswitch_5
    const-string v3, "image/heic"

    .line 72
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    move-result p0

    .line 76
    if-nez p0, :cond_5

    .line 78
    goto :goto_0

    .line 79
    :cond_5
    move v2, v1

    .line 80
    goto :goto_0

    .line 81
    :sswitch_6
    const-string v3, "image/avif"

    .line 83
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    move-result p0

    .line 87
    if-nez p0, :cond_6

    .line 89
    goto :goto_0

    .line 90
    :cond_6
    move v2, v0

    .line 91
    :goto_0
    packed-switch v2, :pswitch_data_0

    .line 94
    return v0

    .line 95
    :pswitch_0
    return v1

    .line 96
    :pswitch_1
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 98
    const/16 v2, 0x22

    .line 100
    if-lt p0, v2, :cond_7

    .line 102
    return v1

    .line 103
    :cond_7
    return v0

    .line 11
    nop

    :sswitch_data_0
    .sparse-switch
        -0x58abd7ba -> :sswitch_6
        -0x58a8e8f5 -> :sswitch_5
        -0x58a8e8f2 -> :sswitch_4
        -0x58a7d764 -> :sswitch_3
        -0x58a21830 -> :sswitch_2
        -0x3468a12f -> :sswitch_1
        -0x34686c8b -> :sswitch_0
    .end sparse-switch

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static n2([JJJ)V
    .locals 6
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    sget-object v5, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 3
    move-object v0, p0

    .line 4
    move-wide v1, p1

    .line 5
    move-wide v3, p3

    .line 6
    invoke-static/range {v0 .. v5}, Landroidx/media3/common/util/r1;->r2([JJJLjava/math/RoundingMode;)V

    .line 9
    return-void
.end method

.method public static o(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p0    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)TT;"
        }
    .end annotation

    .annotation runtime Lxc/d;
        value = {
            "#1"
        }
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public static o0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroidx/media3/common/a0;
    .locals 3
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-static {p0, p1}, Landroidx/media3/common/h1;->s(Ljava/lang/String;Ljava/lang/String;)Z

    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_1

    .line 11
    return-object v0

    .line 12
    :cond_1
    const-string p1, "dvhe"

    .line 14
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 17
    move-result p1

    .line 18
    const/4 v1, -0x1

    .line 19
    const/4 v2, 0x6

    .line 20
    if-nez p1, :cond_5

    .line 22
    const-string p1, "dvh1"

    .line 24
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_5

    .line 30
    const-string p1, "dav1"

    .line 32
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_2

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    if-eqz p2, :cond_4

    .line 41
    const-string p0, "db1p"

    .line 43
    invoke-virtual {p2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    move-result p0

    .line 47
    const/4 p1, 0x2

    .line 48
    if-eqz p0, :cond_3

    .line 50
    :goto_0
    move p0, v2

    .line 51
    goto :goto_2

    .line 52
    :cond_3
    const-string p0, "db4"

    .line 54
    invoke-virtual {p2, p0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 57
    move-result p0

    .line 58
    if-eqz p0, :cond_4

    .line 60
    const/4 p0, 0x7

    .line 61
    goto :goto_2

    .line 62
    :cond_4
    move p0, v1

    .line 63
    move p1, p0

    .line 64
    move v2, p1

    .line 65
    goto :goto_2

    .line 66
    :cond_5
    :goto_1
    const/4 p1, 0x1

    .line 67
    goto :goto_0

    .line 68
    :goto_2
    if-ne v2, v1, :cond_6

    .line 70
    return-object v0

    .line 71
    :cond_6
    new-instance p2, Landroidx/media3/common/a0$b;

    .line 73
    invoke-direct {p2}, Landroidx/media3/common/a0$b;-><init>()V

    .line 76
    invoke-virtual {p2, v2}, Landroidx/media3/common/a0$b;->d(I)Landroidx/media3/common/a0$b;

    .line 79
    invoke-virtual {p2, p1}, Landroidx/media3/common/a0$b;->c(I)Landroidx/media3/common/a0$b;

    .line 82
    invoke-virtual {p2, p0}, Landroidx/media3/common/a0$b;->e(I)Landroidx/media3/common/a0$b;

    .line 85
    invoke-virtual {p2}, Landroidx/media3/common/a0$b;->a()Landroidx/media3/common/a0;

    .line 88
    move-result-object p0

    .line 89
    return-object p0
.end method

.method public static o1(I)Z
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x15

    .line 3
    if-eq p0, v0, :cond_1

    .line 5
    const/high16 v0, 0x50000000

    .line 7
    if-eq p0, v0, :cond_1

    .line 9
    const/16 v0, 0x16

    .line 11
    if-eq p0, v0, :cond_1

    .line 13
    const/high16 v0, 0x60000000

    .line 15
    if-eq p0, v0, :cond_1

    .line 17
    const/4 v0, 0x4

    .line 18
    if-eq p0, v0, :cond_1

    .line 20
    const/high16 v0, 0x70000000

    .line 22
    if-ne p0, v0, :cond_0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    return p0

    .line 27
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 28
    return p0
.end method

.method public static o2(JJJLjava/math/RoundingMode;)J
    .locals 7
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v2, p0, v0

    .line 5
    if-eqz v2, :cond_5

    .line 7
    cmp-long v2, p2, v0

    .line 9
    if-nez v2, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    cmp-long v2, p4, p2

    .line 14
    if-ltz v2, :cond_1

    .line 16
    rem-long v3, p4, p2

    .line 18
    cmp-long v3, v3, v0

    .line 20
    if-nez v3, :cond_1

    .line 22
    sget-object v0, Ljava/math/RoundingMode;->UNNECESSARY:Ljava/math/RoundingMode;

    .line 24
    invoke-static {p4, p5, p2, p3, v0}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 27
    move-result-wide p2

    .line 28
    invoke-static {p0, p1, p2, p3, p6}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 31
    move-result-wide p0

    .line 32
    return-wide p0

    .line 33
    :cond_1
    if-gez v2, :cond_2

    .line 35
    rem-long v2, p2, p4

    .line 37
    cmp-long v2, v2, v0

    .line 39
    if-nez v2, :cond_2

    .line 41
    sget-object p6, Ljava/math/RoundingMode;->UNNECESSARY:Ljava/math/RoundingMode;

    .line 43
    invoke-static {p2, p3, p4, p5, p6}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 46
    move-result-wide p2

    .line 47
    invoke-static {p0, p1, p2, p3}, Lcom/google/common/math/h;->y(JJ)J

    .line 50
    move-result-wide p0

    .line 51
    return-wide p0

    .line 52
    :cond_2
    cmp-long v2, p4, p0

    .line 54
    if-ltz v2, :cond_3

    .line 56
    rem-long v3, p4, p0

    .line 58
    cmp-long v3, v3, v0

    .line 60
    if-nez v3, :cond_3

    .line 62
    sget-object v0, Ljava/math/RoundingMode;->UNNECESSARY:Ljava/math/RoundingMode;

    .line 64
    invoke-static {p4, p5, p0, p1, v0}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 67
    move-result-wide p0

    .line 68
    invoke-static {p2, p3, p0, p1, p6}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 71
    move-result-wide p0

    .line 72
    return-wide p0

    .line 73
    :cond_3
    if-gez v2, :cond_4

    .line 75
    rem-long v2, p0, p4

    .line 77
    cmp-long v0, v2, v0

    .line 79
    if-nez v0, :cond_4

    .line 81
    sget-object p6, Ljava/math/RoundingMode;->UNNECESSARY:Ljava/math/RoundingMode;

    .line 83
    invoke-static {p0, p1, p4, p5, p6}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 86
    move-result-wide p0

    .line 87
    invoke-static {p2, p3, p0, p1}, Lcom/google/common/math/h;->y(JJ)J

    .line 90
    move-result-wide p0

    .line 91
    return-wide p0

    .line 92
    :cond_4
    move-wide v0, p0

    .line 93
    move-wide v2, p2

    .line 94
    move-wide v4, p4

    .line 95
    move-object v6, p6

    .line 96
    invoke-static/range {v0 .. v6}, Landroidx/media3/common/util/r1;->p2(JJJLjava/math/RoundingMode;)J

    .line 99
    move-result-wide p0

    .line 100
    return-wide p0

    .line 101
    :cond_5
    :goto_0
    return-wide v0
.end method

.method public static p([Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;)[TT;"
        }
    .end annotation

    .annotation runtime Lxc/d;
        value = {
            "#1"
        }
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public static p0(Landroid/content/Context;)Ljava/lang/String;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    const-string v0, "phone"

    .line 5
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroid/telephony/TelephonyManager;

    .line 11
    if-eqz p0, :cond_0

    .line 13
    invoke-virtual {p0}, Landroid/telephony/TelephonyManager;->getNetworkCountryIso()Ljava/lang/String;

    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 23
    invoke-static {p0}, Lcom/google/common/base/c;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p0}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0}, Lcom/google/common/base/c;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static p1(I)Z
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    if-eq p0, v0, :cond_1

    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p0, v0, :cond_1

    .line 7
    const/high16 v0, 0x10000000

    .line 9
    if-eq p0, v0, :cond_1

    .line 11
    const/16 v0, 0x15

    .line 13
    if-eq p0, v0, :cond_1

    .line 15
    const/high16 v0, 0x50000000

    .line 17
    if-eq p0, v0, :cond_1

    .line 19
    const/16 v0, 0x16

    .line 21
    if-eq p0, v0, :cond_1

    .line 23
    const/high16 v0, 0x60000000

    .line 25
    if-eq p0, v0, :cond_1

    .line 27
    const/4 v0, 0x4

    .line 28
    if-eq p0, v0, :cond_1

    .line 30
    const/high16 v0, 0x70000000

    .line 32
    if-ne p0, v0, :cond_0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 p0, 0x0

    .line 36
    return p0

    .line 37
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 38
    return p0
.end method

.method private static p2(JJJLjava/math/RoundingMode;)J
    .locals 9

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/google/common/math/h;->y(JJ)J

    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0x7fffffffffffffffL

    .line 10
    cmp-long v4, v0, v2

    .line 12
    const-wide/high16 v5, -0x8000000000000000L

    .line 14
    if-eqz v4, :cond_0

    .line 16
    cmp-long v4, v0, v5

    .line 18
    if-eqz v4, :cond_0

    .line 20
    invoke-static {v0, v1, p4, p5, p6}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 23
    move-result-wide p0

    .line 24
    return-wide p0

    .line 25
    :cond_0
    invoke-static {p2, p3}, Ljava/lang/Math;->abs(J)J

    .line 28
    move-result-wide v0

    .line 29
    invoke-static {p4, p5}, Ljava/lang/Math;->abs(J)J

    .line 32
    move-result-wide v7

    .line 33
    invoke-static {v0, v1, v7, v8}, Lcom/google/common/math/h;->k(JJ)J

    .line 36
    move-result-wide v0

    .line 37
    sget-object v4, Ljava/math/RoundingMode;->UNNECESSARY:Ljava/math/RoundingMode;

    .line 39
    invoke-static {p2, p3, v0, v1, v4}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 42
    move-result-wide p2

    .line 43
    invoke-static {p4, p5, v0, v1, v4}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 46
    move-result-wide p4

    .line 47
    invoke-static {p0, p1}, Ljava/lang/Math;->abs(J)J

    .line 50
    move-result-wide v0

    .line 51
    invoke-static {p4, p5}, Ljava/lang/Math;->abs(J)J

    .line 54
    move-result-wide v7

    .line 55
    invoke-static {v0, v1, v7, v8}, Lcom/google/common/math/h;->k(JJ)J

    .line 58
    move-result-wide v0

    .line 59
    invoke-static {p0, p1, v0, v1, v4}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 62
    move-result-wide p0

    .line 63
    invoke-static {p4, p5, v0, v1, v4}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 66
    move-result-wide p4

    .line 67
    invoke-static {p0, p1, p2, p3}, Lcom/google/common/math/h;->y(JJ)J

    .line 70
    move-result-wide v0

    .line 71
    cmp-long v4, v0, v2

    .line 73
    if-eqz v4, :cond_1

    .line 75
    cmp-long v4, v0, v5

    .line 77
    if-eqz v4, :cond_1

    .line 79
    invoke-static {v0, v1, p4, p5, p6}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 82
    move-result-wide p0

    .line 83
    return-wide p0

    .line 84
    :cond_1
    long-to-double p2, p2

    .line 85
    long-to-double p4, p4

    .line 86
    div-double/2addr p2, p4

    .line 87
    long-to-double p0, p0

    .line 88
    mul-double/2addr p0, p2

    .line 89
    const-wide/high16 p2, 0x43e0000000000000L    # 9.223372036854776E18

    .line 91
    cmpl-double p2, p0, p2

    .line 93
    if-lez p2, :cond_2

    .line 95
    return-wide v2

    .line 96
    :cond_2
    const-wide/high16 p2, -0x3c20000000000000L    # -9.223372036854776E18

    .line 98
    cmpg-double p2, p0, p2

    .line 100
    if-gez p2, :cond_3

    .line 102
    return-wide v5

    .line 103
    :cond_3
    invoke-static {p0, p1, p6}, Lcom/google/common/math/c;->q(DLjava/math/RoundingMode;)J

    .line 106
    move-result-wide p0

    .line 107
    return-wide p0
.end method

.method public static q(II)I
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, p1, v0, p1}, Landroidx/compose/foundation/layout/o9;->a(IIII)I

    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static q0(Landroid/content/Context;)Landroid/graphics/Point;
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const-string v0, "display"

    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/hardware/display/DisplayManager;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Landroid/hardware/display/DisplayManager;->getDisplay(I)Landroid/view/Display;

    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    if-nez v0, :cond_1

    .line 20
    const-string v0, "window"

    .line 22
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Landroid/view/WindowManager;

    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 34
    move-result-object v0

    .line 35
    :cond_1
    invoke-static {p0, v0}, Landroidx/media3/common/util/r1;->r0(Landroid/content/Context;Landroid/view/Display;)Landroid/graphics/Point;

    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

.method public static q1(Landroid/content/Context;)Z
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-lt v0, v1, :cond_2

    .line 7
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 10
    move-result-object p0

    .line 11
    iget p0, p0, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    .line 13
    if-lt p0, v1, :cond_2

    .line 15
    const/16 p0, 0x1e

    .line 17
    if-ne v0, p0, :cond_0

    .line 19
    sget-object p0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 21
    const-string v1, "moto g(20)"

    .line 23
    invoke-static {p0, v1}, Lcom/google/common/base/c;->a(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_2

    .line 29
    const-string v1, "rmx3231"

    .line 31
    invoke-static {p0, v1}, Lcom/google/common/base/c;->a(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 34
    move-result p0

    .line 35
    if-nez p0, :cond_2

    .line 37
    :cond_0
    const/16 p0, 0x22

    .line 39
    if-ne v0, p0, :cond_1

    .line 41
    sget-object p0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 43
    const-string v0, "sm-x200"

    .line 45
    invoke-static {p0, v0}, Lcom/google/common/base/c;->a(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    const/4 p0, 0x0

    .line 53
    return p0

    .line 54
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 55
    return p0
.end method

.method public static q2(Ljava/util/List;JJLjava/math/RoundingMode;)[J
    .locals 16
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;JJ",
            "Ljava/math/RoundingMode;",
            ")[J"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-wide/from16 v3, p1

    .line 5
    move-wide/from16 v5, p3

    .line 7
    move-object/from16 v7, p5

    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 12
    move-result v8

    .line 13
    new-array v9, v8, [J

    .line 15
    const-wide/16 v10, 0x0

    .line 17
    cmp-long v1, v3, v10

    .line 19
    if-nez v1, :cond_0

    .line 21
    goto/16 :goto_4

    .line 23
    :cond_0
    cmp-long v1, v5, v3

    .line 25
    const/4 v2, 0x0

    .line 26
    if-ltz v1, :cond_1

    .line 28
    rem-long v12, v5, v3

    .line 30
    cmp-long v12, v12, v10

    .line 32
    if-nez v12, :cond_1

    .line 34
    sget-object v1, Ljava/math/RoundingMode;->UNNECESSARY:Ljava/math/RoundingMode;

    .line 36
    invoke-static {v5, v6, v3, v4, v1}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 39
    move-result-wide v3

    .line 40
    :goto_0
    if-ge v2, v8, :cond_6

    .line 42
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Ljava/lang/Long;

    .line 48
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 51
    move-result-wide v5

    .line 52
    invoke-static {v5, v6, v3, v4, v7}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 55
    move-result-wide v5

    .line 56
    aput-wide v5, v9, v2

    .line 58
    add-int/lit8 v2, v2, 0x1

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    if-gez v1, :cond_2

    .line 63
    rem-long v12, v3, v5

    .line 65
    cmp-long v1, v12, v10

    .line 67
    if-nez v1, :cond_2

    .line 69
    sget-object v1, Ljava/math/RoundingMode;->UNNECESSARY:Ljava/math/RoundingMode;

    .line 71
    invoke-static {v3, v4, v5, v6, v1}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 74
    move-result-wide v3

    .line 75
    :goto_1
    if-ge v2, v8, :cond_6

    .line 77
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    move-result-object v1

    .line 81
    check-cast v1, Ljava/lang/Long;

    .line 83
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 86
    move-result-wide v5

    .line 87
    invoke-static {v5, v6, v3, v4}, Lcom/google/common/math/h;->y(JJ)J

    .line 90
    move-result-wide v5

    .line 91
    aput-wide v5, v9, v2

    .line 93
    add-int/lit8 v2, v2, 0x1

    .line 95
    goto :goto_1

    .line 96
    :cond_2
    move v12, v2

    .line 97
    :goto_2
    if-ge v12, v8, :cond_6

    .line 99
    invoke-interface {v0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 102
    move-result-object v1

    .line 103
    check-cast v1, Ljava/lang/Long;

    .line 105
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 108
    move-result-wide v1

    .line 109
    cmp-long v13, v1, v10

    .line 111
    if-nez v13, :cond_3

    .line 113
    goto :goto_3

    .line 114
    :cond_3
    cmp-long v13, v5, v1

    .line 116
    if-ltz v13, :cond_4

    .line 118
    rem-long v14, v5, v1

    .line 120
    cmp-long v14, v14, v10

    .line 122
    if-nez v14, :cond_4

    .line 124
    sget-object v13, Ljava/math/RoundingMode;->UNNECESSARY:Ljava/math/RoundingMode;

    .line 126
    invoke-static {v5, v6, v1, v2, v13}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 129
    move-result-wide v1

    .line 130
    invoke-static {v3, v4, v1, v2, v7}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 133
    move-result-wide v1

    .line 134
    aput-wide v1, v9, v12

    .line 136
    goto :goto_3

    .line 137
    :cond_4
    if-gez v13, :cond_5

    .line 139
    rem-long v13, v1, v5

    .line 141
    cmp-long v13, v13, v10

    .line 143
    if-nez v13, :cond_5

    .line 145
    sget-object v13, Ljava/math/RoundingMode;->UNNECESSARY:Ljava/math/RoundingMode;

    .line 147
    invoke-static {v1, v2, v5, v6, v13}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 150
    move-result-wide v1

    .line 151
    invoke-static {v3, v4, v1, v2}, Lcom/google/common/math/h;->y(JJ)J

    .line 154
    move-result-wide v1

    .line 155
    aput-wide v1, v9, v12

    .line 157
    goto :goto_3

    .line 158
    :cond_5
    invoke-static/range {v1 .. v7}, Landroidx/media3/common/util/r1;->p2(JJJLjava/math/RoundingMode;)J

    .line 161
    move-result-wide v1

    .line 162
    aput-wide v1, v9, v12

    .line 164
    :goto_3
    add-int/lit8 v12, v12, 0x1

    .line 166
    move-wide/from16 v3, p1

    .line 168
    move-wide/from16 v5, p3

    .line 170
    move-object/from16 v7, p5

    .line 172
    goto :goto_2

    .line 173
    :cond_6
    :goto_4
    return-object v9
.end method

.method public static r(JJ)J
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    add-long/2addr p0, p2

    .line 2
    const-wide/16 v0, 0x1

    .line 4
    sub-long/2addr p0, v0

    .line 5
    div-long/2addr p0, p2

    .line 6
    return-wide p0
.end method

.method public static r0(Landroid/content/Context;Landroid/view/Display;)Landroid/graphics/Point;
    .locals 4
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/Display;->getDisplayId()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_3

    .line 7
    invoke-static {p0}, Landroidx/media3/common/util/r1;->y1(Landroid/content/Context;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_3

    .line 13
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 15
    const/16 v1, 0x1c

    .line 17
    if-ge v0, v1, :cond_0

    .line 19
    const-string v0, "sys.display-size"

    .line 21
    invoke-static {v0}, Landroidx/media3/common/util/r1;->V0(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const-string v0, "vendor.display-size"

    .line 28
    invoke-static {v0}, Landroidx/media3/common/util/r1;->V0(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    move-result-object v0

    .line 32
    :goto_0
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_2

    .line 38
    :try_start_0
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 41
    move-result-object v1

    .line 42
    const-string v2, "x"

    .line 44
    const/4 v3, -0x1

    .line 45
    invoke-virtual {v1, v2, v3}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 48
    move-result-object v1

    .line 49
    array-length v2, v1

    .line 50
    const/4 v3, 0x2

    .line 51
    if-ne v2, v3, :cond_1

    .line 53
    const/4 v2, 0x0

    .line 54
    aget-object v2, v1, v2

    .line 56
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 59
    move-result v2

    .line 60
    const/4 v3, 0x1

    .line 61
    aget-object v1, v1, v3

    .line 63
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 66
    move-result v1

    .line 67
    if-lez v2, :cond_1

    .line 69
    if-lez v1, :cond_1

    .line 71
    new-instance v3, Landroid/graphics/Point;

    .line 73
    invoke-direct {v3, v2, v1}, Landroid/graphics/Point;-><init>(II)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    return-object v3

    .line 77
    :catch_0
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 79
    const-string v2, "Invalid display size: "

    .line 81
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 84
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    move-result-object v0

    .line 91
    const-string v1, "Util"

    .line 93
    invoke-static {v1, v0}, Landroidx/media3/common/util/c0;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 96
    :cond_2
    const-string v0, "Sony"

    .line 98
    sget-object v1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_3

    .line 106
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 108
    const-string v1, "BRAVIA"

    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 113
    move-result v0

    .line 114
    if-eqz v0, :cond_3

    .line 116
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 119
    move-result-object p0

    .line 120
    const-string v0, "com.sony.dtv.hardware.panel.qfhd"

    .line 122
    invoke-virtual {p0, v0}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 125
    move-result p0

    .line 126
    if-eqz p0, :cond_3

    .line 128
    new-instance p0, Landroid/graphics/Point;

    .line 130
    const/16 p1, 0xf00

    .line 132
    const/16 v0, 0x870

    .line 134
    invoke-direct {p0, p1, v0}, Landroid/graphics/Point;-><init>(II)V

    .line 137
    return-object p0

    .line 138
    :cond_3
    new-instance p0, Landroid/graphics/Point;

    .line 140
    invoke-direct {p0}, Landroid/graphics/Point;-><init>()V

    .line 143
    invoke-static {p1, p0}, Landroidx/media3/common/util/r1;->v0(Landroid/view/Display;Landroid/graphics/Point;)V

    .line 146
    return-object p0
.end method

.method public static r1(I)Z
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0xa

    .line 3
    if-eq p0, v0, :cond_1

    .line 5
    const/16 v0, 0xd

    .line 7
    if-ne p0, v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 13
    return p0
.end method

.method public static r2([JJJLjava/math/RoundingMode;)V
    .locals 10
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const-wide/16 v7, 0x0

    .line 3
    cmp-long v0, p1, v7

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-static {p0, v7, v8}, Ljava/util/Arrays;->fill([JJ)V

    .line 10
    return-void

    .line 11
    :cond_0
    cmp-long v0, p3, p1

    .line 13
    const/4 v1, 0x0

    .line 14
    if-ltz v0, :cond_1

    .line 16
    rem-long v2, p3, p1

    .line 18
    cmp-long v2, v2, v7

    .line 20
    if-nez v2, :cond_1

    .line 22
    sget-object v0, Ljava/math/RoundingMode;->UNNECESSARY:Ljava/math/RoundingMode;

    .line 24
    invoke-static {p3, p4, p1, p2, v0}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 27
    move-result-wide p1

    .line 28
    :goto_0
    array-length v0, p0

    .line 29
    if-ge v1, v0, :cond_6

    .line 31
    aget-wide v2, p0, v1

    .line 33
    invoke-static {v2, v3, p1, p2, p5}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 36
    move-result-wide v2

    .line 37
    aput-wide v2, p0, v1

    .line 39
    add-int/lit8 v1, v1, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    if-gez v0, :cond_2

    .line 44
    rem-long v2, p1, p3

    .line 46
    cmp-long v0, v2, v7

    .line 48
    if-nez v0, :cond_2

    .line 50
    sget-object v0, Ljava/math/RoundingMode;->UNNECESSARY:Ljava/math/RoundingMode;

    .line 52
    invoke-static {p1, p2, p3, p4, v0}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 55
    move-result-wide p1

    .line 56
    :goto_1
    array-length v0, p0

    .line 57
    if-ge v1, v0, :cond_6

    .line 59
    aget-wide v2, p0, v1

    .line 61
    invoke-static {v2, v3, p1, p2}, Lcom/google/common/math/h;->y(JJ)J

    .line 64
    move-result-wide v2

    .line 65
    aput-wide v2, p0, v1

    .line 67
    add-int/lit8 v1, v1, 0x1

    .line 69
    goto :goto_1

    .line 70
    :cond_2
    move v9, v1

    .line 71
    :goto_2
    array-length v0, p0

    .line 72
    if-ge v9, v0, :cond_6

    .line 74
    aget-wide v0, p0, v9

    .line 76
    cmp-long v2, v0, v7

    .line 78
    if-nez v2, :cond_3

    .line 80
    goto :goto_3

    .line 81
    :cond_3
    cmp-long v2, p3, v0

    .line 83
    if-ltz v2, :cond_4

    .line 85
    rem-long v2, p3, v0

    .line 87
    cmp-long v2, v2, v7

    .line 89
    if-nez v2, :cond_4

    .line 91
    sget-object v2, Ljava/math/RoundingMode;->UNNECESSARY:Ljava/math/RoundingMode;

    .line 93
    invoke-static {p3, p4, v0, v1, v2}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 96
    move-result-wide v0

    .line 97
    invoke-static {p1, p2, v0, v1, p5}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 100
    move-result-wide v0

    .line 101
    aput-wide v0, p0, v9

    .line 103
    goto :goto_3

    .line 104
    :cond_4
    cmp-long v2, p3, v0

    .line 106
    if-gez v2, :cond_5

    .line 108
    rem-long v2, v0, p3

    .line 110
    cmp-long v2, v2, v7

    .line 112
    if-nez v2, :cond_5

    .line 114
    sget-object v2, Ljava/math/RoundingMode;->UNNECESSARY:Ljava/math/RoundingMode;

    .line 116
    invoke-static {v0, v1, p3, p4, v2}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 119
    move-result-wide v0

    .line 120
    invoke-static {p1, p2, v0, v1}, Lcom/google/common/math/h;->y(JJ)J

    .line 123
    move-result-wide v0

    .line 124
    aput-wide v0, p0, v9

    .line 126
    goto :goto_3

    .line 127
    :cond_5
    move-wide v2, p1

    .line 128
    move-wide v4, p3

    .line 129
    move-object v6, p5

    .line 130
    invoke-static/range {v0 .. v6}, Landroidx/media3/common/util/r1;->p2(JJJLjava/math/RoundingMode;)J

    .line 133
    move-result-wide v0

    .line 134
    aput-wide v0, p0, v9

    .line 136
    :goto_3
    add-int/lit8 v9, v9, 0x1

    .line 138
    goto :goto_2

    .line 139
    :cond_6
    return-void
.end method

.method public static varargs s([Landroidx/media3/common/z0;)Z
    .locals 6

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    if-ge v2, v0, :cond_4

    .line 6
    aget-object v3, p0, v2

    .line 8
    iget-object v4, v3, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 10
    if-nez v4, :cond_0

    .line 12
    goto :goto_2

    .line 13
    :cond_0
    iget-object v4, v4, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    .line 15
    invoke-static {v4}, Landroidx/media3/common/util/r1;->x1(Landroid/net/Uri;)Z

    .line 18
    move-result v4

    .line 19
    if-eqz v4, :cond_1

    .line 21
    return v1

    .line 22
    :cond_1
    move v4, v1

    .line 23
    :goto_1
    iget-object v5, v3, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 25
    iget-object v5, v5, Landroidx/media3/common/z0$h;->g:Lcom/google/common/collect/k6;

    .line 27
    invoke-virtual {v5}, Ljava/util/AbstractCollection;->size()I

    .line 30
    move-result v5

    .line 31
    if-ge v4, v5, :cond_3

    .line 33
    iget-object v5, v3, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 35
    iget-object v5, v5, Landroidx/media3/common/z0$h;->g:Lcom/google/common/collect/k6;

    .line 37
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    move-result-object v5

    .line 41
    check-cast v5, Landroidx/media3/common/z0$k;

    .line 43
    iget-object v5, v5, Landroidx/media3/common/z0$k;->a:Landroid/net/Uri;

    .line 45
    invoke-static {v5}, Landroidx/media3/common/util/r1;->x1(Landroid/net/Uri;)Z

    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_2

    .line 51
    return v1

    .line 52
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_4
    const/4 p0, 0x1

    .line 59
    return p0
.end method

.method public static s0()Landroid/os/Looper;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-object v0

    .line 8
    :cond_0
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public static s1(Landroid/net/Uri;)Z
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 11
    const-string v0, "file"

    .line 13
    invoke-static {p0, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0

    .line 22
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 23
    return p0
.end method

.method public static s2(Landroid/app/Service;ILandroid/app/Notification;ILjava/lang/String;)V
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/media3/common/util/r1$c;->a(Landroid/app/Service;ILandroid/app/Notification;ILjava/lang/String;)V

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V

    .line 14
    return-void
.end method

.method public static t(Ljava/io/Closeable;)V
    .locals 0
    .param p0    # Ljava/io/Closeable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    :try_start_0
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    :catch_0
    :cond_0
    return-void
.end method

.method public static t0(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const-string v0, "data:"

    .line 3
    const-string v1, ";base64,"

    .line 5
    invoke-static {v0, p0, v1}, Landroidx/appcompat/view/g;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    .line 12
    move-result-object p1

    .line 13
    const/4 v0, 0x2

    .line 14
    invoke-static {p1, v0}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    move-result-object p0

    .line 25
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method private static t1(Landroid/net/Uri;)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "content"

    .line 7
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_4

    .line 14
    invoke-virtual {p0}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 17
    move-result-object v0

    .line 18
    const-string v2, "media"

    .line 20
    invoke-static {v0, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    invoke-virtual {p0}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 30
    move-result-object p0

    .line 31
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 37
    return v1

    .line 38
    :cond_1
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Ljava/lang/String;

    .line 44
    const-string v0, "external"

    .line 46
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_3

    .line 52
    const-string v0, "external_primary"

    .line 54
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    move-result p0

    .line 58
    if-eqz p0, :cond_2

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    return v1

    .line 62
    :cond_3
    :goto_0
    const/4 p0, 0x1

    .line 63
    return p0

    .line 64
    :cond_4
    :goto_1
    return v1
.end method

.method public static t2(Landroidx/media3/common/m1;)Z
    .locals 7
    .param p0    # Landroidx/media3/common/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Lxc/e;
        expression = {
            "#1"
        }
        result = true
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    invoke-interface {p0}, Landroidx/media3/common/m1;->getPlaybackState()I

    .line 8
    move-result v1

    .line 9
    const/16 v2, 0x10

    .line 11
    invoke-interface {p0, v2}, Landroidx/media3/common/m1;->b0(I)Z

    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x1

    .line 16
    if-eqz v2, :cond_2

    .line 18
    invoke-interface {p0}, Landroidx/media3/common/m1;->h1()Landroidx/media3/common/z0;

    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    move v2, v0

    .line 26
    goto :goto_1

    .line 27
    :cond_2
    :goto_0
    move v2, v3

    .line 28
    :goto_1
    invoke-interface {p0, v3}, Landroidx/media3/common/m1;->b0(I)Z

    .line 31
    move-result v4

    .line 32
    if-ne v1, v3, :cond_3

    .line 34
    const/4 v5, 0x2

    .line 35
    invoke-interface {p0, v5}, Landroidx/media3/common/m1;->b0(I)Z

    .line 38
    move-result v5

    .line 39
    if-eqz v5, :cond_3

    .line 41
    move v5, v3

    .line 42
    goto :goto_2

    .line 43
    :cond_3
    move v5, v0

    .line 44
    :goto_2
    const/4 v6, 0x4

    .line 45
    if-ne v1, v6, :cond_4

    .line 47
    invoke-interface {p0, v6}, Landroidx/media3/common/m1;->b0(I)Z

    .line 50
    move-result p0

    .line 51
    if-eqz p0, :cond_4

    .line 53
    move p0, v3

    .line 54
    goto :goto_3

    .line 55
    :cond_4
    move p0, v0

    .line 56
    :goto_3
    if-eqz v2, :cond_6

    .line 58
    if-nez v4, :cond_5

    .line 60
    if-nez v5, :cond_5

    .line 62
    if-eqz p0, :cond_6

    .line 64
    :cond_5
    return v3

    .line 65
    :cond_6
    return v0
.end method

.method public static u(JJ)I
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/l;
        replacement = "Long.compare(left, right)"
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Ljava/lang/Long;->compare(JJ)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static u0()Ljava/util/Locale;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ljava/util/Locale$Category;->DISPLAY:Ljava/util/Locale$Category;

    .line 3
    invoke-static {v0}, Ljava/util/Locale;->getDefault(Ljava/util/Locale$Category;)Ljava/util/Locale;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private static u1(Landroid/app/Activity;Landroid/net/Uri;)Z
    .locals 2

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/common/util/r1;->s1(Landroid/net/Uri;)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-static {p0, p1}, Landroidx/media3/common/util/r1;->l1(Landroid/app/Activity;Landroid/net/Uri;)Z

    .line 11
    move-result p0

    .line 12
    xor-int/2addr p0, v1

    .line 13
    return p0

    .line 14
    :cond_0
    invoke-static {p1}, Landroidx/media3/common/util/r1;->t1(Landroid/net/Uri;)Z

    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_1

    .line 20
    return v1

    .line 21
    :cond_1
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method private static u2(C)Z
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x22

    .line 3
    if-eq p0, v0, :cond_0

    .line 5
    const/16 v0, 0x25

    .line 7
    if-eq p0, v0, :cond_0

    .line 9
    const/16 v0, 0x2a

    .line 11
    if-eq p0, v0, :cond_0

    .line 13
    const/16 v0, 0x2f

    .line 15
    if-eq p0, v0, :cond_0

    .line 17
    const/16 v0, 0x3a

    .line 19
    if-eq p0, v0, :cond_0

    .line 21
    const/16 v0, 0x3c

    .line 23
    if-eq p0, v0, :cond_0

    .line 25
    const/16 v0, 0x5c

    .line 27
    if-eq p0, v0, :cond_0

    .line 29
    const/16 v0, 0x7c

    .line 31
    if-eq p0, v0, :cond_0

    .line 33
    const/16 v0, 0x3e

    .line 35
    if-eq p0, v0, :cond_0

    .line 37
    const/16 v0, 0x3f

    .line 39
    if-eq p0, v0, :cond_0

    .line 41
    const/4 p0, 0x0

    .line 42
    return p0

    .line 43
    :cond_0
    const/4 p0, 0x1

    .line 44
    return p0
.end method

.method public static v(DDD)D
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p4, p5}, Ljava/lang/Math;->min(DD)D

    .line 4
    move-result-wide p0

    .line 5
    invoke-static {p2, p3, p0, p1}, Ljava/lang/Math;->max(DD)D

    .line 8
    move-result-wide p0

    .line 9
    return-wide p0
.end method

.method private static v0(Landroid/view/Display;Landroid/graphics/Point;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/Display;->getMode()Landroid/view/Display$Mode;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/view/Display$Mode;->getPhysicalWidth()I

    .line 8
    move-result v0

    .line 9
    iput v0, p1, Landroid/graphics/Point;->x:I

    .line 11
    invoke-virtual {p0}, Landroid/view/Display$Mode;->getPhysicalHeight()I

    .line 14
    move-result p0

    .line 15
    iput p0, p1, Landroid/graphics/Point;->y:I

    .line 17
    return-void
.end method

.method public static v1()Z
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 3
    invoke-static {v0}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "emulator"

    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_1

    .line 15
    const-string v1, "emu64a"

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_1

    .line 23
    const-string v1, "emu64x"

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_1

    .line 31
    const-string v1, "generic"

    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v0, 0x0

    .line 41
    return v0

    .line 42
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 43
    return v0
.end method

.method public static v2(Landroidx/media3/common/m1;)Z
    .locals 1
    .param p0    # Landroidx/media3/common/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Lxc/e;
        expression = {
            "#1"
        }
        result = false
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, v0}, Landroidx/media3/common/util/r1;->w2(Landroidx/media3/common/m1;Z)Z

    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static w(FFF)F
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p2}, Ljava/lang/Math;->min(FF)F

    .line 4
    move-result p0

    .line 5
    invoke-static {p1, p0}, Ljava/lang/Math;->max(FF)F

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static w0(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;
    .locals 0
    .param p2    # I
        .annotation build Landroidx/annotation/v;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1, p2, p0}, Landroid/content/res/Resources;->getDrawable(ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static w1([J)Z
    .locals 6
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :cond_0
    array-length v2, p0

    .line 4
    const/4 v3, 0x1

    .line 5
    sub-int/2addr v2, v3

    .line 6
    if-ge v1, v2, :cond_1

    .line 8
    aget-wide v2, p0, v1

    .line 10
    add-int/lit8 v1, v1, 0x1

    .line 12
    aget-wide v4, p0, v1

    .line 14
    cmp-long v2, v2, v4

    .line 16
    if-lez v2, :cond_0

    .line 18
    return v0

    .line 19
    :cond_1
    return v3
.end method

.method public static w2(Landroidx/media3/common/m1;Z)Z
    .locals 3
    .param p0    # Landroidx/media3/common/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Lxc/e;
        expression = {
            "#1"
        }
        result = false
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p0, :cond_1

    .line 4
    invoke-interface {p0}, Landroidx/media3/common/m1;->p0()Z

    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_1

    .line 10
    invoke-interface {p0}, Landroidx/media3/common/m1;->getPlaybackState()I

    .line 13
    move-result v1

    .line 14
    if-eq v1, v0, :cond_1

    .line 16
    invoke-interface {p0}, Landroidx/media3/common/m1;->getPlaybackState()I

    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x4

    .line 21
    if-eq v1, v2, :cond_1

    .line 23
    if-eqz p1, :cond_0

    .line 25
    invoke-interface {p0}, Landroidx/media3/common/m1;->M1()I

    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_0

    .line 31
    invoke-interface {p0}, Landroidx/media3/common/m1;->M1()I

    .line 34
    move-result p0

    .line 35
    if-eq p0, v2, :cond_0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p0, 0x0

    .line 39
    return p0

    .line 40
    :cond_1
    :goto_0
    return v0
.end method

.method public static x(III)I
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p2}, Ljava/lang/Math;->min(II)I

    .line 4
    move-result p0

    .line 5
    invoke-static {p1, p0}, Ljava/lang/Math;->max(II)I

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static x0(Ljava/lang/String;)Ljava/util/UUID;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    const/4 v1, -0x1

    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 12
    move-result v2

    .line 13
    sparse-switch v2, :sswitch_data_0

    .line 16
    goto :goto_0

    .line 17
    :sswitch_0
    const-string v2, "clearkey"

    .line 19
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v1, 0x2

    .line 27
    goto :goto_0

    .line 28
    :sswitch_1
    const-string v2, "widevine"

    .line 30
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v1, 0x1

    .line 38
    goto :goto_0

    .line 39
    :sswitch_2
    const-string v2, "playready"

    .line 41
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_2

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const/4 v1, 0x0

    .line 49
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 52
    :try_start_0
    invoke-static {p0}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 55
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    return-object p0

    .line 57
    :catch_0
    const/4 p0, 0x0

    .line 58
    return-object p0

    .line 59
    :pswitch_0
    sget-object p0, Landroidx/media3/common/z;->u2:Ljava/util/UUID;

    .line 61
    return-object p0

    .line 62
    :pswitch_1
    sget-object p0, Landroidx/media3/common/z;->v2:Ljava/util/UUID;

    .line 64
    return-object p0

    .line 65
    :pswitch_2
    sget-object p0, Landroidx/media3/common/z;->w2:Ljava/util/UUID;

    .line 67
    return-object p0

    .line 13
    nop

    :sswitch_data_0
    .sparse-switch
        -0x6ee3d111 -> :sswitch_2
        -0x537ab703 -> :sswitch_1
        0x2f1b28f2 -> :sswitch_0
    .end sparse-switch

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static x1(Landroid/net/Uri;)Z
    .locals 2
    .annotation build Landroidx/annotation/x0;
        api = 0x18
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "http"

    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-static {}, Landroid/security/NetworkSecurityPolicy;->getInstance()Landroid/security/NetworkSecurityPolicy;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-virtual {v0, p0}, Landroid/security/NetworkSecurityPolicy;->isCleartextTrafficPermitted(Ljava/lang/String;)Z

    .line 27
    move-result p0

    .line 28
    if-nez p0, :cond_0

    .line 30
    const/4 p0, 0x1

    .line 31
    return p0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return p0
.end method

.method public static x2(Ljava/lang/Throwable;)V
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    throw p0
.end method

.method public static y(JJJ)J
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p4, p5}, Ljava/lang/Math;->min(JJ)J

    .line 4
    move-result-wide p0

    .line 5
    invoke-static {p2, p3, p0, p1}, Ljava/lang/Math;->max(JJ)J

    .line 8
    move-result-wide p0

    .line 9
    return-wide p0
.end method

.method public static y0(I)I
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p0, v0, :cond_2

    .line 4
    const/4 v0, 0x4

    .line 5
    if-eq p0, v0, :cond_2

    .line 7
    const/16 v0, 0xa

    .line 9
    if-eq p0, v0, :cond_1

    .line 11
    const/4 v0, 0x7

    .line 12
    if-eq p0, v0, :cond_2

    .line 14
    const/16 v0, 0x8

    .line 16
    if-eq p0, v0, :cond_0

    .line 18
    packed-switch p0, :pswitch_data_0

    .line 21
    packed-switch p0, :pswitch_data_1

    .line 24
    const/16 p0, 0x1776

    .line 26
    return p0

    .line 27
    :pswitch_0
    const/16 p0, 0x1772

    .line 29
    return p0

    .line 30
    :cond_0
    :pswitch_1
    const/16 p0, 0x1773

    .line 32
    return p0

    .line 33
    :cond_1
    :pswitch_2
    const/16 p0, 0x1774

    .line 35
    return p0

    .line 36
    :cond_2
    :pswitch_3
    const/16 p0, 0x1775

    .line 38
    return p0

    .line 18
    :pswitch_data_0
    .packed-switch 0xf
        :pswitch_1
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch

    .line 21
    :pswitch_data_1
    .packed-switch 0x18
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static y1(Landroid/content/Context;)Z
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    move-result-object p0

    .line 5
    const-string v0, "uimode"

    .line 7
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Landroid/app/UiModeManager;

    .line 13
    if-eqz p0, :cond_0

    .line 15
    invoke-virtual {p0}, Landroid/app/UiModeManager;->getCurrentModeType()I

    .line 18
    move-result p0

    .line 19
    const/4 v0, 0x4

    .line 20
    if-ne p0, v0, :cond_0

    .line 22
    const/4 p0, 0x1

    .line 23
    return p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0
.end method

.method private static y2(Ljava/lang/Throwable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Throwable;",
            ">(",
            "Ljava/lang/Throwable;",
            ")V^TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .prologue
    .line 1
    throw p0
.end method

.method public static z(Landroid/util/SparseArray;I)Z
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/util/SparseArray<",
            "TT;>;I)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/util/SparseArray;->indexOfKey(I)I

    .line 4
    move-result p0

    .line 5
    if-ltz p0, :cond_0

    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public static z0(Ljava/lang/String;)I
    .locals 5
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, -0x1

    .line 6
    const-string v2, "_"

    .line 8
    invoke-virtual {p0, v2, v1}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 11
    move-result-object p0

    .line 12
    array-length v1, p0

    .line 13
    const/4 v2, 0x2

    .line 14
    if-ge v1, v2, :cond_1

    .line 16
    return v0

    .line 17
    :cond_1
    add-int/lit8 v3, v1, -0x1

    .line 19
    aget-object v3, p0, v3

    .line 21
    const/4 v4, 0x3

    .line 22
    if-lt v1, v4, :cond_2

    .line 24
    sub-int/2addr v1, v2

    .line 25
    aget-object p0, p0, v1

    .line 27
    const-string v1, "neg"

    .line 29
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_2

    .line 35
    const/4 p0, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    move p0, v0

    .line 38
    :goto_0
    :try_start_0
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 44
    move-result v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    if-eqz p0, :cond_3

    .line 47
    neg-int p0, v0

    .line 48
    return p0

    .line 49
    :catch_0
    :cond_3
    return v0
.end method

.method public static z1(Landroid/content/Context;)Z
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 4
    move-result-object p0

    .line 5
    const-string v0, "android.hardware.type.watch"

    .line 7
    invoke-virtual {p0, v0}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static z2(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method
