.class final enum Lcom/google/android/libraries/places/internal/zzcbg;
.super Ljava/lang/Enum;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field public static final enum zza:Lcom/google/android/libraries/places/internal/zzcbg;

.field public static final enum zzb:Lcom/google/android/libraries/places/internal/zzcbg;

.field public static final enum zzc:Lcom/google/android/libraries/places/internal/zzcbg;

.field public static final enum zzd:Lcom/google/android/libraries/places/internal/zzcbg;

.field public static final enum zze:Lcom/google/android/libraries/places/internal/zzcbg;

.field public static final enum zzf:Lcom/google/android/libraries/places/internal/zzcbg;

.field private static final synthetic zzh:[Lcom/google/android/libraries/places/internal/zzcbg;


# instance fields
.field private final zzg:I


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcbg;

    .line 3
    const-string v1, "HEADER_TABLE_SIZE"

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/google/android/libraries/places/internal/zzcbg;-><init>(Ljava/lang/String;II)V

    .line 10
    sput-object v0, Lcom/google/android/libraries/places/internal/zzcbg;->zza:Lcom/google/android/libraries/places/internal/zzcbg;

    .line 12
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcbg;

    .line 14
    const-string v2, "ENABLE_PUSH"

    .line 16
    const/4 v4, 0x2

    .line 17
    invoke-direct {v1, v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzcbg;-><init>(Ljava/lang/String;II)V

    .line 20
    sput-object v1, Lcom/google/android/libraries/places/internal/zzcbg;->zzb:Lcom/google/android/libraries/places/internal/zzcbg;

    .line 22
    new-instance v2, Lcom/google/android/libraries/places/internal/zzcbg;

    .line 24
    const-string v3, "MAX_CONCURRENT_STREAMS"

    .line 26
    const/4 v5, 0x4

    .line 27
    invoke-direct {v2, v3, v4, v5}, Lcom/google/android/libraries/places/internal/zzcbg;-><init>(Ljava/lang/String;II)V

    .line 30
    sput-object v2, Lcom/google/android/libraries/places/internal/zzcbg;->zzc:Lcom/google/android/libraries/places/internal/zzcbg;

    .line 32
    new-instance v3, Lcom/google/android/libraries/places/internal/zzcbg;

    .line 34
    const-string v4, "MAX_FRAME_SIZE"

    .line 36
    const/4 v6, 0x3

    .line 37
    const/4 v7, 0x5

    .line 38
    invoke-direct {v3, v4, v6, v7}, Lcom/google/android/libraries/places/internal/zzcbg;-><init>(Ljava/lang/String;II)V

    .line 41
    sput-object v3, Lcom/google/android/libraries/places/internal/zzcbg;->zzd:Lcom/google/android/libraries/places/internal/zzcbg;

    .line 43
    new-instance v4, Lcom/google/android/libraries/places/internal/zzcbg;

    .line 45
    const-string v6, "MAX_HEADER_LIST_SIZE"

    .line 47
    const/4 v8, 0x6

    .line 48
    invoke-direct {v4, v6, v5, v8}, Lcom/google/android/libraries/places/internal/zzcbg;-><init>(Ljava/lang/String;II)V

    .line 51
    sput-object v4, Lcom/google/android/libraries/places/internal/zzcbg;->zze:Lcom/google/android/libraries/places/internal/zzcbg;

    .line 53
    new-instance v5, Lcom/google/android/libraries/places/internal/zzcbg;

    .line 55
    const-string v6, "INITIAL_WINDOW_SIZE"

    .line 57
    const/4 v8, 0x7

    .line 58
    invoke-direct {v5, v6, v7, v8}, Lcom/google/android/libraries/places/internal/zzcbg;-><init>(Ljava/lang/String;II)V

    .line 61
    sput-object v5, Lcom/google/android/libraries/places/internal/zzcbg;->zzf:Lcom/google/android/libraries/places/internal/zzcbg;

    .line 63
    filled-new-array/range {v0 .. v5}, [Lcom/google/android/libraries/places/internal/zzcbg;

    .line 66
    move-result-object v0

    .line 67
    sput-object v0, Lcom/google/android/libraries/places/internal/zzcbg;->zzh:[Lcom/google/android/libraries/places/internal/zzcbg;

    .line 69
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput p3, p0, Lcom/google/android/libraries/places/internal/zzcbg;->zzg:I

    .line 6
    return-void
.end method

.method public static values()[Lcom/google/android/libraries/places/internal/zzcbg;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzcbg;->zzh:[Lcom/google/android/libraries/places/internal/zzcbg;

    .line 3
    invoke-virtual {v0}, [Lcom/google/android/libraries/places/internal/zzcbg;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/android/libraries/places/internal/zzcbg;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final zza()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzcbg;->zzg:I

    .line 3
    return v0
.end method
