.class public final enum Lcom/google/android/libraries/places/internal/zzaxv;
.super Ljava/lang/Enum;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbdq;


# static fields
.field public static final enum zza:Lcom/google/android/libraries/places/internal/zzaxv;

.field public static final enum zzb:Lcom/google/android/libraries/places/internal/zzaxv;

.field public static final enum zzc:Lcom/google/android/libraries/places/internal/zzaxv;

.field public static final enum zzd:Lcom/google/android/libraries/places/internal/zzaxv;

.field public static final enum zze:Lcom/google/android/libraries/places/internal/zzaxv;

.field public static final enum zzf:Lcom/google/android/libraries/places/internal/zzaxv;

.field public static final enum zzg:Lcom/google/android/libraries/places/internal/zzaxv;

.field public static final enum zzh:Lcom/google/android/libraries/places/internal/zzaxv;

.field public static final enum zzi:Lcom/google/android/libraries/places/internal/zzaxv;

.field public static final enum zzj:Lcom/google/android/libraries/places/internal/zzaxv;

.field public static final enum zzk:Lcom/google/android/libraries/places/internal/zzaxv;

.field public static final enum zzl:Lcom/google/android/libraries/places/internal/zzaxv;

.field private static final synthetic zzn:[Lcom/google/android/libraries/places/internal/zzaxv;


# instance fields
.field private final zzm:I


# direct methods
.method static constructor <clinit>()V
    .locals 15

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzaxv;

    .line 3
    const-string v1, "EV_CONNECTOR_TYPE_UNSPECIFIED"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/google/android/libraries/places/internal/zzaxv;-><init>(Ljava/lang/String;II)V

    .line 9
    sput-object v0, Lcom/google/android/libraries/places/internal/zzaxv;->zza:Lcom/google/android/libraries/places/internal/zzaxv;

    .line 11
    new-instance v1, Lcom/google/android/libraries/places/internal/zzaxv;

    .line 13
    const-string v2, "EV_CONNECTOR_TYPE_OTHER"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Lcom/google/android/libraries/places/internal/zzaxv;-><init>(Ljava/lang/String;II)V

    .line 19
    sput-object v1, Lcom/google/android/libraries/places/internal/zzaxv;->zzb:Lcom/google/android/libraries/places/internal/zzaxv;

    .line 21
    new-instance v2, Lcom/google/android/libraries/places/internal/zzaxv;

    .line 23
    const-string v3, "EV_CONNECTOR_TYPE_J1772"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, Lcom/google/android/libraries/places/internal/zzaxv;-><init>(Ljava/lang/String;II)V

    .line 29
    sput-object v2, Lcom/google/android/libraries/places/internal/zzaxv;->zzc:Lcom/google/android/libraries/places/internal/zzaxv;

    .line 31
    new-instance v3, Lcom/google/android/libraries/places/internal/zzaxv;

    .line 33
    const-string v4, "EV_CONNECTOR_TYPE_TYPE_2"

    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5, v5}, Lcom/google/android/libraries/places/internal/zzaxv;-><init>(Ljava/lang/String;II)V

    .line 39
    sput-object v3, Lcom/google/android/libraries/places/internal/zzaxv;->zzd:Lcom/google/android/libraries/places/internal/zzaxv;

    .line 41
    new-instance v4, Lcom/google/android/libraries/places/internal/zzaxv;

    .line 43
    const-string v5, "EV_CONNECTOR_TYPE_CHADEMO"

    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6, v6}, Lcom/google/android/libraries/places/internal/zzaxv;-><init>(Ljava/lang/String;II)V

    .line 49
    sput-object v4, Lcom/google/android/libraries/places/internal/zzaxv;->zze:Lcom/google/android/libraries/places/internal/zzaxv;

    .line 51
    new-instance v5, Lcom/google/android/libraries/places/internal/zzaxv;

    .line 53
    const-string v6, "EV_CONNECTOR_TYPE_CCS_COMBO_1"

    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7, v7}, Lcom/google/android/libraries/places/internal/zzaxv;-><init>(Ljava/lang/String;II)V

    .line 59
    sput-object v5, Lcom/google/android/libraries/places/internal/zzaxv;->zzf:Lcom/google/android/libraries/places/internal/zzaxv;

    .line 61
    new-instance v6, Lcom/google/android/libraries/places/internal/zzaxv;

    .line 63
    const-string v7, "EV_CONNECTOR_TYPE_CCS_COMBO_2"

    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v6, v7, v8, v8}, Lcom/google/android/libraries/places/internal/zzaxv;-><init>(Ljava/lang/String;II)V

    .line 69
    sput-object v6, Lcom/google/android/libraries/places/internal/zzaxv;->zzg:Lcom/google/android/libraries/places/internal/zzaxv;

    .line 71
    new-instance v7, Lcom/google/android/libraries/places/internal/zzaxv;

    .line 73
    const-string v8, "EV_CONNECTOR_TYPE_TESLA"

    .line 75
    const/4 v9, 0x7

    .line 76
    invoke-direct {v7, v8, v9, v9}, Lcom/google/android/libraries/places/internal/zzaxv;-><init>(Ljava/lang/String;II)V

    .line 79
    sput-object v7, Lcom/google/android/libraries/places/internal/zzaxv;->zzh:Lcom/google/android/libraries/places/internal/zzaxv;

    .line 81
    new-instance v8, Lcom/google/android/libraries/places/internal/zzaxv;

    .line 83
    const-string v9, "EV_CONNECTOR_TYPE_UNSPECIFIED_GB_T"

    .line 85
    const/16 v10, 0x8

    .line 87
    invoke-direct {v8, v9, v10, v10}, Lcom/google/android/libraries/places/internal/zzaxv;-><init>(Ljava/lang/String;II)V

    .line 90
    sput-object v8, Lcom/google/android/libraries/places/internal/zzaxv;->zzi:Lcom/google/android/libraries/places/internal/zzaxv;

    .line 92
    new-instance v9, Lcom/google/android/libraries/places/internal/zzaxv;

    .line 94
    const-string v10, "EV_CONNECTOR_TYPE_UNSPECIFIED_WALL_OUTLET"

    .line 96
    const/16 v11, 0x9

    .line 98
    invoke-direct {v9, v10, v11, v11}, Lcom/google/android/libraries/places/internal/zzaxv;-><init>(Ljava/lang/String;II)V

    .line 101
    sput-object v9, Lcom/google/android/libraries/places/internal/zzaxv;->zzj:Lcom/google/android/libraries/places/internal/zzaxv;

    .line 103
    new-instance v10, Lcom/google/android/libraries/places/internal/zzaxv;

    .line 105
    const-string v11, "EV_CONNECTOR_TYPE_NACS"

    .line 107
    const/16 v12, 0xa

    .line 109
    invoke-direct {v10, v11, v12, v12}, Lcom/google/android/libraries/places/internal/zzaxv;-><init>(Ljava/lang/String;II)V

    .line 112
    sput-object v10, Lcom/google/android/libraries/places/internal/zzaxv;->zzk:Lcom/google/android/libraries/places/internal/zzaxv;

    .line 114
    new-instance v11, Lcom/google/android/libraries/places/internal/zzaxv;

    .line 116
    const/16 v12, 0xb

    .line 118
    const/4 v13, -0x1

    .line 119
    const-string v14, "UNRECOGNIZED"

    .line 121
    invoke-direct {v11, v14, v12, v13}, Lcom/google/android/libraries/places/internal/zzaxv;-><init>(Ljava/lang/String;II)V

    .line 124
    sput-object v11, Lcom/google/android/libraries/places/internal/zzaxv;->zzl:Lcom/google/android/libraries/places/internal/zzaxv;

    .line 126
    filled-new-array/range {v0 .. v11}, [Lcom/google/android/libraries/places/internal/zzaxv;

    .line 129
    move-result-object v0

    .line 130
    sput-object v0, Lcom/google/android/libraries/places/internal/zzaxv;->zzn:[Lcom/google/android/libraries/places/internal/zzaxv;

    .line 132
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput p3, p0, Lcom/google/android/libraries/places/internal/zzaxv;->zzm:I

    .line 6
    return-void
.end method

.method public static values()[Lcom/google/android/libraries/places/internal/zzaxv;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzaxv;->zzn:[Lcom/google/android/libraries/places/internal/zzaxv;

    .line 3
    invoke-virtual {v0}, [Lcom/google/android/libraries/places/internal/zzaxv;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/android/libraries/places/internal/zzaxv;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzaxv;->zzm:I

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final zza()I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzaxv;->zzl:Lcom/google/android/libraries/places/internal/zzaxv;

    .line 3
    if-eq p0, v0, :cond_0

    .line 5
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzaxv;->zzm:I

    .line 7
    return v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 10
    const-string v1, "Can\'t get the number of an unknown enum value."

    .line 12
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    throw v0
.end method
