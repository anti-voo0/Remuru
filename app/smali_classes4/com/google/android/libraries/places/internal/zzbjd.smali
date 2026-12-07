.class public final Lcom/google/android/libraries/places/internal/zzbjd;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzbje;


# static fields
.field public static final zza:Lcom/google/android/libraries/places/internal/zzbje;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbjd;

    .line 3
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzbjd;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzbjd;->zza:Lcom/google/android/libraries/places/internal/zzbje;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final zza()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "identity"

    .line 3
    return-object v0
.end method

.method public final zzb(Ljava/io/OutputStream;)Ljava/io/OutputStream;
    .locals 0

    .prologue
    .line 1
    return-object p1
.end method

.method public final zzc(Ljava/io/InputStream;)Ljava/io/InputStream;
    .locals 0

    .prologue
    .line 1
    return-object p1
.end method
