.class public Lcom/google/android/libraries/places/internal/zzqp;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field private final zza:Ljava/lang/String;


# direct methods
.method protected constructor <init>(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/e1;
            max = 0x1fL
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string p1, "tiktok_systrace"

    .line 6
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzqp;->zza:Ljava/lang/String;

    .line 8
    return-void
.end method


# virtual methods
.method protected final zza()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzqp;->zza:Ljava/lang/String;

    .line 3
    return-object v0
.end method
