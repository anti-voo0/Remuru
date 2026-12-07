.class public final enum Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
.super Ljava/lang/Enum;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Landroid/os/Parcelable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/libraries/places/api/model/FuelPrice;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "FuelType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;",
        ">;",
        "Landroid/os/Parcelable;"
    }
.end annotation


# static fields
.field public static final enum BIO_DIESEL:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;",
            ">;"
        }
    .end annotation
.end field

.field public static final enum DIESEL:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum E80:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum E85:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum FUEL_TYPE_UNSPECIFIED:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum LPG:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum METHANE:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum MIDGRADE:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum PREMIUM:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum REGULAR_UNLEADED:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum SP100:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum SP91:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum SP91_E10:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum SP92:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum SP95:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum SP95_E10:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum SP98:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum SP99:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field public static final enum TRUCK_DIESEL:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation
.end field

.field private static final synthetic zza:[Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;


# direct methods
.method static constructor <clinit>()V
    .locals 21

    .prologue
    .line 1
    new-instance v1, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 3
    const-string v0, "FUEL_TYPE_UNSPECIFIED"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v1, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->FUEL_TYPE_UNSPECIFIED:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 11
    new-instance v2, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 13
    const-string v0, "DIESEL"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v2, v0, v3}, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v2, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->DIESEL:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 21
    new-instance v3, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 23
    const-string v0, "REGULAR_UNLEADED"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v3, v0, v4}, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v3, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->REGULAR_UNLEADED:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 31
    new-instance v4, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 33
    const-string v0, "MIDGRADE"

    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v4, v0, v5}, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v4, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->MIDGRADE:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 41
    new-instance v5, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 43
    const-string v0, "PREMIUM"

    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v5, v0, v6}, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v5, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->PREMIUM:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 51
    new-instance v6, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 53
    const-string v0, "SP91"

    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v6, v0, v7}, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;-><init>(Ljava/lang/String;I)V

    .line 59
    sput-object v6, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->SP91:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 61
    new-instance v7, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 63
    const-string v0, "SP91_E10"

    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v7, v0, v8}, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;-><init>(Ljava/lang/String;I)V

    .line 69
    sput-object v7, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->SP91_E10:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 71
    new-instance v8, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 73
    const-string v0, "SP92"

    .line 75
    const/4 v9, 0x7

    .line 76
    invoke-direct {v8, v0, v9}, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;-><init>(Ljava/lang/String;I)V

    .line 79
    sput-object v8, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->SP92:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 81
    new-instance v9, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 83
    const-string v0, "SP95"

    .line 85
    const/16 v10, 0x8

    .line 87
    invoke-direct {v9, v0, v10}, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;-><init>(Ljava/lang/String;I)V

    .line 90
    sput-object v9, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->SP95:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 92
    new-instance v10, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 94
    const-string v0, "SP95_E10"

    .line 96
    const/16 v11, 0x9

    .line 98
    invoke-direct {v10, v0, v11}, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;-><init>(Ljava/lang/String;I)V

    .line 101
    sput-object v10, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->SP95_E10:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 103
    new-instance v11, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 105
    const-string v0, "SP98"

    .line 107
    const/16 v12, 0xa

    .line 109
    invoke-direct {v11, v0, v12}, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;-><init>(Ljava/lang/String;I)V

    .line 112
    sput-object v11, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->SP98:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 114
    new-instance v12, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 116
    const-string v0, "SP99"

    .line 118
    const/16 v13, 0xb

    .line 120
    invoke-direct {v12, v0, v13}, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;-><init>(Ljava/lang/String;I)V

    .line 123
    sput-object v12, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->SP99:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 125
    new-instance v13, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 127
    const-string v0, "SP100"

    .line 129
    const/16 v14, 0xc

    .line 131
    invoke-direct {v13, v0, v14}, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;-><init>(Ljava/lang/String;I)V

    .line 134
    sput-object v13, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->SP100:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 136
    new-instance v14, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 138
    const-string v0, "LPG"

    .line 140
    const/16 v15, 0xd

    .line 142
    invoke-direct {v14, v0, v15}, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;-><init>(Ljava/lang/String;I)V

    .line 145
    sput-object v14, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->LPG:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 147
    new-instance v15, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 149
    const-string v0, "E80"

    .line 151
    move-object/from16 v16, v1

    .line 153
    const/16 v1, 0xe

    .line 155
    invoke-direct {v15, v0, v1}, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;-><init>(Ljava/lang/String;I)V

    .line 158
    sput-object v15, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->E80:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 160
    new-instance v0, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 162
    const-string v1, "E85"

    .line 164
    move-object/from16 v17, v2

    .line 166
    const/16 v2, 0xf

    .line 168
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;-><init>(Ljava/lang/String;I)V

    .line 171
    sput-object v0, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->E85:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 173
    new-instance v1, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 175
    const-string v2, "METHANE"

    .line 177
    move-object/from16 v18, v0

    .line 179
    const/16 v0, 0x10

    .line 181
    invoke-direct {v1, v2, v0}, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;-><init>(Ljava/lang/String;I)V

    .line 184
    sput-object v1, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->METHANE:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 186
    new-instance v0, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 188
    const-string v2, "BIO_DIESEL"

    .line 190
    move-object/from16 v19, v1

    .line 192
    const/16 v1, 0x11

    .line 194
    invoke-direct {v0, v2, v1}, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;-><init>(Ljava/lang/String;I)V

    .line 197
    sput-object v0, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->BIO_DIESEL:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 199
    new-instance v1, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 201
    const-string v2, "TRUCK_DIESEL"

    .line 203
    move-object/from16 v20, v0

    .line 205
    const/16 v0, 0x12

    .line 207
    invoke-direct {v1, v2, v0}, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;-><init>(Ljava/lang/String;I)V

    .line 210
    sput-object v1, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->TRUCK_DIESEL:Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 212
    move-object/from16 v2, v17

    .line 214
    move-object/from16 v17, v19

    .line 216
    move-object/from16 v19, v1

    .line 218
    move-object/from16 v1, v16

    .line 220
    move-object/from16 v16, v18

    .line 222
    move-object/from16 v18, v20

    .line 224
    filled-new-array/range {v1 .. v19}, [Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 227
    move-result-object v0

    .line 228
    sput-object v0, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->zza:[Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 230
    new-instance v0, Lcom/google/android/libraries/places/api/model/zzfq;

    .line 232
    invoke-direct {v0}, Lcom/google/android/libraries/places/api/model/zzfq;-><init>()V

    .line 235
    sput-object v0, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 237
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .locals 1
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;
    .locals 1
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->zza:[Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 3
    invoke-virtual {v0}, [Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;

    .line 9
    return-object v0
.end method


# virtual methods
.method public describeContents()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0
    .param p1    # Landroid/os/Parcel;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 8
    return-void
.end method
