.class final Lcom/google/android/libraries/places/api/model/zzah;
.super Lcom/google/android/libraries/places/api/model/GenerativeSummary$Builder;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field private zza:Ljava/lang/String;

.field private zzb:Ljava/lang/String;

.field private zzc:Landroid/net/Uri;

.field private zzd:Ljava/lang/String;

.field private zze:Ljava/lang/String;


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/api/model/GenerativeSummary$Builder;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final build()Lcom/google/android/libraries/places/api/model/GenerativeSummary;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/api/model/zzdp;

    .line 3
    iget-object v1, p0, Lcom/google/android/libraries/places/api/model/zzah;->zza:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Lcom/google/android/libraries/places/api/model/zzah;->zzb:Ljava/lang/String;

    .line 7
    iget-object v3, p0, Lcom/google/android/libraries/places/api/model/zzah;->zzc:Landroid/net/Uri;

    .line 9
    iget-object v4, p0, Lcom/google/android/libraries/places/api/model/zzah;->zzd:Ljava/lang/String;

    .line 11
    iget-object v5, p0, Lcom/google/android/libraries/places/api/model/zzah;->zze:Ljava/lang/String;

    .line 13
    invoke-direct/range {v0 .. v5}, Lcom/google/android/libraries/places/api/model/zzdp;-><init>(Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    return-object v0
.end method

.method public final setDisclosureText(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/GenerativeSummary$Builder;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/api/model/zzah;->zzd:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public final setDisclosureTextLanguageCode(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/GenerativeSummary$Builder;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/api/model/zzah;->zze:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public final setFlagContentUri(Landroid/net/Uri;)Lcom/google/android/libraries/places/api/model/GenerativeSummary$Builder;
    .locals 0
    .param p1    # Landroid/net/Uri;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/api/model/zzah;->zzc:Landroid/net/Uri;

    .line 3
    return-object p0
.end method

.method public final setOverview(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/GenerativeSummary$Builder;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/api/model/zzah;->zza:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public final setOverviewLanguageCode(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/GenerativeSummary$Builder;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/api/model/zzah;->zzb:Ljava/lang/String;

    .line 3
    return-object p0
.end method
