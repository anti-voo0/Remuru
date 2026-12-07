.class final enum Lcom/google/android/gms/measurement/internal/zzal;
.super Ljava/lang/Enum;
.source "com.google.android.gms:play-services-measurement@@22.1.0"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/android/gms/measurement/internal/zzal;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum zza:Lcom/google/android/gms/measurement/internal/zzal;

.field public static final enum zzb:Lcom/google/android/gms/measurement/internal/zzal;

.field public static final enum zzc:Lcom/google/android/gms/measurement/internal/zzal;

.field public static final enum zzd:Lcom/google/android/gms/measurement/internal/zzal;

.field public static final enum zze:Lcom/google/android/gms/measurement/internal/zzal;

.field public static final enum zzf:Lcom/google/android/gms/measurement/internal/zzal;

.field public static final enum zzg:Lcom/google/android/gms/measurement/internal/zzal;

.field public static final enum zzh:Lcom/google/android/gms/measurement/internal/zzal;

.field public static final enum zzi:Lcom/google/android/gms/measurement/internal/zzal;

.field public static final enum zzj:Lcom/google/android/gms/measurement/internal/zzal;

.field private static final synthetic zzk:[Lcom/google/android/gms/measurement/internal/zzal;


# instance fields
.field private final zzl:C


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/gms/measurement/internal/zzal;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/16 v2, 0x30

    .line 6
    const-string v3, "UNSET"

    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/google/android/gms/measurement/internal/zzal;-><init>(Ljava/lang/String;IC)V

    .line 11
    sput-object v0, Lcom/google/android/gms/measurement/internal/zzal;->zza:Lcom/google/android/gms/measurement/internal/zzal;

    .line 13
    new-instance v1, Lcom/google/android/gms/measurement/internal/zzal;

    .line 15
    const/4 v2, 0x1

    .line 16
    const/16 v3, 0x31

    .line 18
    const-string v4, "REMOTE_DEFAULT"

    .line 20
    invoke-direct {v1, v4, v2, v3}, Lcom/google/android/gms/measurement/internal/zzal;-><init>(Ljava/lang/String;IC)V

    .line 23
    sput-object v1, Lcom/google/android/gms/measurement/internal/zzal;->zzb:Lcom/google/android/gms/measurement/internal/zzal;

    .line 25
    new-instance v2, Lcom/google/android/gms/measurement/internal/zzal;

    .line 27
    const/4 v3, 0x2

    .line 28
    const/16 v4, 0x32

    .line 30
    const-string v5, "REMOTE_DELEGATION"

    .line 32
    invoke-direct {v2, v5, v3, v4}, Lcom/google/android/gms/measurement/internal/zzal;-><init>(Ljava/lang/String;IC)V

    .line 35
    sput-object v2, Lcom/google/android/gms/measurement/internal/zzal;->zzc:Lcom/google/android/gms/measurement/internal/zzal;

    .line 37
    new-instance v3, Lcom/google/android/gms/measurement/internal/zzal;

    .line 39
    const/4 v4, 0x3

    .line 40
    const/16 v5, 0x33

    .line 42
    const-string v6, "MANIFEST"

    .line 44
    invoke-direct {v3, v6, v4, v5}, Lcom/google/android/gms/measurement/internal/zzal;-><init>(Ljava/lang/String;IC)V

    .line 47
    sput-object v3, Lcom/google/android/gms/measurement/internal/zzal;->zzd:Lcom/google/android/gms/measurement/internal/zzal;

    .line 49
    new-instance v4, Lcom/google/android/gms/measurement/internal/zzal;

    .line 51
    const/4 v5, 0x4

    .line 52
    const/16 v6, 0x34

    .line 54
    const-string v7, "INITIALIZATION"

    .line 56
    invoke-direct {v4, v7, v5, v6}, Lcom/google/android/gms/measurement/internal/zzal;-><init>(Ljava/lang/String;IC)V

    .line 59
    sput-object v4, Lcom/google/android/gms/measurement/internal/zzal;->zze:Lcom/google/android/gms/measurement/internal/zzal;

    .line 61
    new-instance v5, Lcom/google/android/gms/measurement/internal/zzal;

    .line 63
    const/4 v6, 0x5

    .line 64
    const/16 v7, 0x35

    .line 66
    const-string v8, "API"

    .line 68
    invoke-direct {v5, v8, v6, v7}, Lcom/google/android/gms/measurement/internal/zzal;-><init>(Ljava/lang/String;IC)V

    .line 71
    sput-object v5, Lcom/google/android/gms/measurement/internal/zzal;->zzf:Lcom/google/android/gms/measurement/internal/zzal;

    .line 73
    new-instance v6, Lcom/google/android/gms/measurement/internal/zzal;

    .line 75
    const/4 v7, 0x6

    .line 76
    const/16 v8, 0x36

    .line 78
    const-string v9, "CHILD_ACCOUNT"

    .line 80
    invoke-direct {v6, v9, v7, v8}, Lcom/google/android/gms/measurement/internal/zzal;-><init>(Ljava/lang/String;IC)V

    .line 83
    sput-object v6, Lcom/google/android/gms/measurement/internal/zzal;->zzg:Lcom/google/android/gms/measurement/internal/zzal;

    .line 85
    new-instance v7, Lcom/google/android/gms/measurement/internal/zzal;

    .line 87
    const/4 v8, 0x7

    .line 88
    const/16 v9, 0x37

    .line 90
    const-string v10, "TCF"

    .line 92
    invoke-direct {v7, v10, v8, v9}, Lcom/google/android/gms/measurement/internal/zzal;-><init>(Ljava/lang/String;IC)V

    .line 95
    sput-object v7, Lcom/google/android/gms/measurement/internal/zzal;->zzh:Lcom/google/android/gms/measurement/internal/zzal;

    .line 97
    new-instance v8, Lcom/google/android/gms/measurement/internal/zzal;

    .line 99
    const/16 v9, 0x8

    .line 101
    const/16 v10, 0x38

    .line 103
    const-string v11, "REMOTE_ENFORCED_DEFAULT"

    .line 105
    invoke-direct {v8, v11, v9, v10}, Lcom/google/android/gms/measurement/internal/zzal;-><init>(Ljava/lang/String;IC)V

    .line 108
    sput-object v8, Lcom/google/android/gms/measurement/internal/zzal;->zzi:Lcom/google/android/gms/measurement/internal/zzal;

    .line 110
    new-instance v9, Lcom/google/android/gms/measurement/internal/zzal;

    .line 112
    const/16 v10, 0x9

    .line 114
    const/16 v11, 0x39

    .line 116
    const-string v12, "FAILSAFE"

    .line 118
    invoke-direct {v9, v12, v10, v11}, Lcom/google/android/gms/measurement/internal/zzal;-><init>(Ljava/lang/String;IC)V

    .line 121
    sput-object v9, Lcom/google/android/gms/measurement/internal/zzal;->zzj:Lcom/google/android/gms/measurement/internal/zzal;

    .line 123
    filled-new-array/range {v0 .. v9}, [Lcom/google/android/gms/measurement/internal/zzal;

    .line 126
    move-result-object v0

    .line 127
    sput-object v0, Lcom/google/android/gms/measurement/internal/zzal;->zzk:[Lcom/google/android/gms/measurement/internal/zzal;

    .line 129
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IC)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(C)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput-char p3, p0, Lcom/google/android/gms/measurement/internal/zzal;->zzl:C

    .line 6
    return-void
.end method

.method public static values()[Lcom/google/android/gms/measurement/internal/zzal;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/gms/measurement/internal/zzal;->zzk:[Lcom/google/android/gms/measurement/internal/zzal;

    .line 3
    invoke-virtual {v0}, [Lcom/google/android/gms/measurement/internal/zzal;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/android/gms/measurement/internal/zzal;

    .line 9
    return-object v0
.end method

.method static bridge synthetic zza(Lcom/google/android/gms/measurement/internal/zzal;)C
    .locals 0

    .prologue
    .line 1
    iget-char p0, p0, Lcom/google/android/gms/measurement/internal/zzal;->zzl:C

    return p0
.end method

.method public static zza(C)Lcom/google/android/gms/measurement/internal/zzal;
    .locals 5

    .prologue
    .line 2
    invoke-static {}, Lcom/google/android/gms/measurement/internal/zzal;->values()[Lcom/google/android/gms/measurement/internal/zzal;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    .line 3
    iget-char v4, v3, Lcom/google/android/gms/measurement/internal/zzal;->zzl:C

    if-ne v4, p0, :cond_0

    return-object v3

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 4
    :cond_1
    sget-object p0, Lcom/google/android/gms/measurement/internal/zzal;->zza:Lcom/google/android/gms/measurement/internal/zzal;

    return-object p0
.end method
