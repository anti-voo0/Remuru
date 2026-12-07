.class public final Lcoil3/util/r;
.super Ljava/lang/Object;
.source "hardwareBitmaps.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\u0008\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcoil3/util/w;",
        "logger",
        "Lcoil3/util/q;",
        "a",
        "(Lcoil3/util/w;)Lcoil3/util/q;",
        "",
        "Z",
        "IS_DEVICE_BLOCKED",
        "coil-core_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final a:Z


# direct methods
.method static constructor <clinit>()V
    .locals 58

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1a

    .line 5
    const/4 v2, 0x0

    .line 6
    if-eq v0, v1, :cond_2

    .line 8
    const/16 v1, 0x1b

    .line 10
    if-eq v0, v1, :cond_0

    .line 12
    goto/16 :goto_0

    .line 14
    :cond_0
    sget-object v0, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 16
    if-nez v0, :cond_1

    .line 18
    goto/16 :goto_0

    .line 20
    :cond_1
    const-string v56, "TECNO-CA8"

    .line 22
    const-string v57, "SHIFT6m"

    .line 24
    const-string v3, "mcv1s"

    .line 26
    const-string v4, "mcv3"

    .line 28
    const-string v5, "mcv5a"

    .line 30
    const-string v6, "mcv7a"

    .line 32
    const-string v7, "A30ATMO"

    .line 34
    const-string v8, "A70AXLTMO"

    .line 36
    const-string v9, "A3A_8_4G_TMO"

    .line 38
    const-string v10, "Edison_CKT"

    .line 40
    const-string v11, "EDISON_TF"

    .line 42
    const-string v12, "FERMI_TF"

    .line 44
    const-string v13, "U50A_ATT"

    .line 46
    const-string v14, "U50A_PLUS_ATT"

    .line 48
    const-string v15, "U50A_PLUS_TF"

    .line 50
    const-string v16, "U50APLUSTMO"

    .line 52
    const-string v17, "U5A_PLUS_4G"

    .line 54
    const-string v18, "RCT6513W87DK5e"

    .line 56
    const-string v19, "RCT6873W42BMF9A"

    .line 58
    const-string v20, "RCT6A03W13"

    .line 60
    const-string v21, "RCT6B03W12"

    .line 62
    const-string v22, "RCT6B03W13"

    .line 64
    const-string v23, "RCT6T06E13"

    .line 66
    const-string v24, "A3_Pro"

    .line 68
    const-string v25, "One"

    .line 70
    const-string v26, "One_Max"

    .line 72
    const-string v27, "One_Pro"

    .line 74
    const-string v28, "Z2"

    .line 76
    const-string v29, "Z2_PRO"

    .line 78
    const-string v30, "Armor_3"

    .line 80
    const-string v31, "Armor_6"

    .line 82
    const-string v32, "Blackview"

    .line 84
    const-string v33, "BV9500"

    .line 86
    const-string v34, "BV9500Pro"

    .line 88
    const-string v35, "A6L-C"

    .line 90
    const-string v36, "N5002LA"

    .line 92
    const-string v37, "N5501LA"

    .line 94
    const-string v38, "Power_2_Pro"

    .line 96
    const-string v39, "Power_5"

    .line 98
    const-string v40, "Z9"

    .line 100
    const-string v41, "V0310WW"

    .line 102
    const-string v42, "V0330WW"

    .line 104
    const-string v43, "A3"

    .line 106
    const-string v44, "ASUS_X018_4"

    .line 108
    const-string v45, "C210AE"

    .line 110
    const-string v46, "fireball"

    .line 112
    const-string v47, "ILA_X1"

    .line 114
    const-string v48, "Infinix-X605_sprout"

    .line 116
    const-string v49, "j7maxlte"

    .line 118
    const-string v50, "KING_KONG_3"

    .line 120
    const-string v51, "M10500"

    .line 122
    const-string v52, "S70"

    .line 124
    const-string v53, "S80Lite"

    .line 126
    const-string v54, "SGINO6"

    .line 128
    const-string v55, "st18c10bnn"

    .line 130
    filled-new-array/range {v3 .. v57}, [Ljava/lang/String;

    .line 133
    move-result-object v1

    .line 134
    invoke-static {v1, v0}, Lkotlin/collections/ArraysKt;->B8([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 137
    move-result v2

    .line 138
    goto :goto_0

    .line 139
    :cond_2
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 141
    if-nez v0, :cond_3

    .line 143
    goto :goto_0

    .line 144
    :cond_3
    const-string v1, "SAMSUNG-"

    .line 146
    invoke-static {v0, v1}, Lkotlin/text/StringsKt;->x4(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 149
    move-result-object v0

    .line 150
    const/4 v1, 0x2

    .line 151
    const/4 v3, 0x0

    .line 152
    const-string v4, "SM-"

    .line 154
    invoke-static {v0, v4, v2, v1, v3}, Lkotlin/text/StringsKt;->J2(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 157
    move-result v0

    .line 158
    if-eqz v0, :cond_4

    .line 160
    const/4 v2, 0x1

    .line 161
    goto :goto_0

    .line 162
    :cond_4
    sget-object v0, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 164
    if-nez v0, :cond_5

    .line 166
    goto :goto_0

    .line 167
    :cond_5
    const-string v38, "manning"

    .line 169
    const-string v39, "N5702L"

    .line 171
    const-string v3, "nora"

    .line 173
    const-string v4, "nora_8917"

    .line 175
    const-string v5, "nora_8917_n"

    .line 177
    const-string v6, "james"

    .line 179
    const-string v7, "rjames_f"

    .line 181
    const-string v8, "rjames_go"

    .line 183
    const-string v9, "pettyl"

    .line 185
    const-string v10, "hannah"

    .line 187
    const-string v11, "ahannah"

    .line 189
    const-string v12, "rhannah"

    .line 191
    const-string v13, "ali"

    .line 193
    const-string v14, "ali_n"

    .line 195
    const-string v15, "aljeter"

    .line 197
    const-string v16, "aljeter_n"

    .line 199
    const-string v17, "jeter"

    .line 201
    const-string v18, "evert"

    .line 203
    const-string v19, "evert_n"

    .line 205
    const-string v20, "evert_nt"

    .line 207
    const-string v21, "G3112"

    .line 209
    const-string v22, "G3116"

    .line 211
    const-string v23, "G3121"

    .line 213
    const-string v24, "G3123"

    .line 215
    const-string v25, "G3125"

    .line 217
    const-string v26, "G3412"

    .line 219
    const-string v27, "G3416"

    .line 221
    const-string v28, "G3421"

    .line 223
    const-string v29, "G3423"

    .line 225
    const-string v30, "G3426"

    .line 227
    const-string v31, "G3212"

    .line 229
    const-string v32, "G3221"

    .line 231
    const-string v33, "G3223"

    .line 233
    const-string v34, "G3226"

    .line 235
    const-string v35, "BV6800Pro"

    .line 237
    const-string v36, "CatS41"

    .line 239
    const-string v37, "Hi9Pro"

    .line 241
    filled-new-array/range {v3 .. v39}, [Ljava/lang/String;

    .line 244
    move-result-object v1

    .line 245
    invoke-static {v1, v0}, Lkotlin/collections/ArraysKt;->B8([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 248
    move-result v2

    .line 249
    :goto_0
    sput-boolean v2, Lcoil3/util/r;->a:Z

    .line 251
    return-void
.end method

.method public static final a(Lcoil3/util/w;)Lcoil3/util/q;
    .locals 2
    .param p0    # Lcoil3/util/w;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    sget-boolean v1, Lcoil3/util/r;->a:Z

    .line 5
    if-eqz v1, :cond_0

    .line 7
    new-instance p0, Lcoil3/util/s;

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {p0, v0}, Lcoil3/util/s;-><init>(Z)V

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/16 v1, 0x1a

    .line 16
    if-eq v0, v1, :cond_2

    .line 18
    const/16 v1, 0x1b

    .line 20
    if-ne v0, v1, :cond_1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    new-instance p0, Lcoil3/util/s;

    .line 25
    const/4 v0, 0x1

    .line 26
    invoke-direct {p0, v0}, Lcoil3/util/s;-><init>(Z)V

    .line 29
    return-object p0

    .line 30
    :cond_2
    :goto_0
    new-instance v0, Lcoil3/util/v;

    .line 32
    invoke-direct {v0, p0}, Lcoil3/util/v;-><init>(Lcoil3/util/w;)V

    .line 35
    return-object v0
.end method
