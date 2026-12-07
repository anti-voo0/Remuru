.class public final enum Lcom/google/android/libraries/places/internal/zzatm;
.super Ljava/lang/Enum;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field public static final enum zza:Lcom/google/android/libraries/places/internal/zzatm;

.field public static final enum zzb:Lcom/google/android/libraries/places/internal/zzatm;

.field public static final enum zzc:Lcom/google/android/libraries/places/internal/zzatm;

.field public static final enum zzd:Lcom/google/android/libraries/places/internal/zzatm;

.field public static final enum zze:Lcom/google/android/libraries/places/internal/zzatm;

.field private static final synthetic zzf:[Lcom/google/android/libraries/places/internal/zzatm;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzatm;

    .line 3
    const-string v1, "PROCEED"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzatm;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lcom/google/android/libraries/places/internal/zzatm;->zza:Lcom/google/android/libraries/places/internal/zzatm;

    .line 11
    new-instance v1, Lcom/google/android/libraries/places/internal/zzatm;

    .line 13
    const-string v2, "ABORT_WITH_EXCEPTION"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Lcom/google/android/libraries/places/internal/zzatm;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lcom/google/android/libraries/places/internal/zzatm;->zzb:Lcom/google/android/libraries/places/internal/zzatm;

    .line 21
    new-instance v2, Lcom/google/android/libraries/places/internal/zzatm;

    .line 23
    const-string v3, "ABORT_WITH_RESPONSE"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzatm;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v2, Lcom/google/android/libraries/places/internal/zzatm;->zzc:Lcom/google/android/libraries/places/internal/zzatm;

    .line 31
    new-instance v3, Lcom/google/android/libraries/places/internal/zzatm;

    .line 33
    const-string v4, "CONTINUE_AFTER"

    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Lcom/google/android/libraries/places/internal/zzatm;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v3, Lcom/google/android/libraries/places/internal/zzatm;->zzd:Lcom/google/android/libraries/places/internal/zzatm;

    .line 41
    new-instance v4, Lcom/google/android/libraries/places/internal/zzatm;

    .line 43
    const-string v5, "DELAY_START"

    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6}, Lcom/google/android/libraries/places/internal/zzatm;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v4, Lcom/google/android/libraries/places/internal/zzatm;->zze:Lcom/google/android/libraries/places/internal/zzatm;

    .line 51
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/google/android/libraries/places/internal/zzatm;

    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lcom/google/android/libraries/places/internal/zzatm;->zzf:[Lcom/google/android/libraries/places/internal/zzatm;

    .line 57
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

.method public static values()[Lcom/google/android/libraries/places/internal/zzatm;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzatm;->zzf:[Lcom/google/android/libraries/places/internal/zzatm;

    .line 3
    invoke-virtual {v0}, [Lcom/google/android/libraries/places/internal/zzatm;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/android/libraries/places/internal/zzatm;

    .line 9
    return-object v0
.end method
