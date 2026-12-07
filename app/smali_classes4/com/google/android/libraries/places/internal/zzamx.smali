.class public final enum Lcom/google/android/libraries/places/internal/zzamx;
.super Ljava/lang/Enum;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbdq;


# static fields
.field public static final enum zza:Lcom/google/android/libraries/places/internal/zzamx;

.field public static final enum zzb:Lcom/google/android/libraries/places/internal/zzamx;

.field public static final enum zzc:Lcom/google/android/libraries/places/internal/zzamx;

.field public static final enum zzd:Lcom/google/android/libraries/places/internal/zzamx;

.field public static final enum zze:Lcom/google/android/libraries/places/internal/zzamx;

.field public static final enum zzf:Lcom/google/android/libraries/places/internal/zzamx;

.field public static final enum zzg:Lcom/google/android/libraries/places/internal/zzamx;

.field public static final enum zzh:Lcom/google/android/libraries/places/internal/zzamx;

.field private static final synthetic zzj:[Lcom/google/android/libraries/places/internal/zzamx;


# instance fields
.field private final zzi:I


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzamx;

    .line 3
    const-string v1, "CONTENT_UNDEFINED"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/google/android/libraries/places/internal/zzamx;-><init>(Ljava/lang/String;II)V

    .line 9
    sput-object v0, Lcom/google/android/libraries/places/internal/zzamx;->zza:Lcom/google/android/libraries/places/internal/zzamx;

    .line 11
    new-instance v1, Lcom/google/android/libraries/places/internal/zzamx;

    .line 13
    const-string v2, "PHOTO"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Lcom/google/android/libraries/places/internal/zzamx;-><init>(Ljava/lang/String;II)V

    .line 19
    sput-object v1, Lcom/google/android/libraries/places/internal/zzamx;->zzb:Lcom/google/android/libraries/places/internal/zzamx;

    .line 21
    new-instance v2, Lcom/google/android/libraries/places/internal/zzamx;

    .line 23
    const-string v3, "ADDRESS"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, Lcom/google/android/libraries/places/internal/zzamx;-><init>(Ljava/lang/String;II)V

    .line 29
    sput-object v2, Lcom/google/android/libraries/places/internal/zzamx;->zzc:Lcom/google/android/libraries/places/internal/zzamx;

    .line 31
    new-instance v3, Lcom/google/android/libraries/places/internal/zzamx;

    .line 33
    const-string v4, "RATING"

    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5, v5}, Lcom/google/android/libraries/places/internal/zzamx;-><init>(Ljava/lang/String;II)V

    .line 39
    sput-object v3, Lcom/google/android/libraries/places/internal/zzamx;->zzd:Lcom/google/android/libraries/places/internal/zzamx;

    .line 41
    new-instance v4, Lcom/google/android/libraries/places/internal/zzamx;

    .line 43
    const-string v5, "TYPE"

    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6, v6}, Lcom/google/android/libraries/places/internal/zzamx;-><init>(Ljava/lang/String;II)V

    .line 49
    sput-object v4, Lcom/google/android/libraries/places/internal/zzamx;->zze:Lcom/google/android/libraries/places/internal/zzamx;

    .line 51
    new-instance v5, Lcom/google/android/libraries/places/internal/zzamx;

    .line 53
    const-string v6, "PRICE"

    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7, v7}, Lcom/google/android/libraries/places/internal/zzamx;-><init>(Ljava/lang/String;II)V

    .line 59
    sput-object v5, Lcom/google/android/libraries/places/internal/zzamx;->zzf:Lcom/google/android/libraries/places/internal/zzamx;

    .line 61
    new-instance v6, Lcom/google/android/libraries/places/internal/zzamx;

    .line 63
    const-string v7, "ACCESSIBILITY"

    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v6, v7, v8, v8}, Lcom/google/android/libraries/places/internal/zzamx;-><init>(Ljava/lang/String;II)V

    .line 69
    sput-object v6, Lcom/google/android/libraries/places/internal/zzamx;->zzg:Lcom/google/android/libraries/places/internal/zzamx;

    .line 71
    new-instance v7, Lcom/google/android/libraries/places/internal/zzamx;

    .line 73
    const-string v8, "OPEN_NOW_STATUS"

    .line 75
    const/4 v9, 0x7

    .line 76
    invoke-direct {v7, v8, v9, v9}, Lcom/google/android/libraries/places/internal/zzamx;-><init>(Ljava/lang/String;II)V

    .line 79
    sput-object v7, Lcom/google/android/libraries/places/internal/zzamx;->zzh:Lcom/google/android/libraries/places/internal/zzamx;

    .line 81
    filled-new-array/range {v0 .. v7}, [Lcom/google/android/libraries/places/internal/zzamx;

    .line 84
    move-result-object v0

    .line 85
    sput-object v0, Lcom/google/android/libraries/places/internal/zzamx;->zzj:[Lcom/google/android/libraries/places/internal/zzamx;

    .line 87
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput p3, p0, Lcom/google/android/libraries/places/internal/zzamx;->zzi:I

    .line 6
    return-void
.end method

.method public static values()[Lcom/google/android/libraries/places/internal/zzamx;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzamx;->zzj:[Lcom/google/android/libraries/places/internal/zzamx;

    .line 3
    invoke-virtual {v0}, [Lcom/google/android/libraries/places/internal/zzamx;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/android/libraries/places/internal/zzamx;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzamx;->zzi:I

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final zza()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzamx;->zzi:I

    .line 3
    return v0
.end method
