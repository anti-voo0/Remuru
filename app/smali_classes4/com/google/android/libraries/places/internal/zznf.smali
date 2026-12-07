.class final Lcom/google/android/libraries/places/internal/zznf;
.super Lcom/google/android/libraries/places/internal/zznl;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field private zza:Lcom/google/android/libraries/places/internal/zzos;

.field private zzb:Lcom/google/android/libraries/places/widget/model/AutocompleteActivityMode;

.field private zzc:Lcom/google/common/collect/k6;

.field private zzd:Lcom/google/android/libraries/places/internal/zzon;

.field private zze:Lcom/google/android/gms/maps/model/LatLng;

.field private zzf:Ljava/lang/String;

.field private zzg:Ljava/lang/String;

.field private zzh:Lcom/google/android/libraries/places/api/model/LocationBias;

.field private zzi:Lcom/google/android/libraries/places/api/model/LocationRestriction;

.field private zzj:Lcom/google/common/collect/k6;

.field private zzk:Lcom/google/common/collect/k6;

.field private zzl:I

.field private zzm:I

.field private zzn:Ljava/lang/String;

.field private zzo:Lcom/google/android/libraries/places/widget/model/AutocompleteUiCustomization;

.field private zzp:Z

.field private zzq:Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;

.field private zzr:B


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zznl;-><init>()V

    return-void
.end method

.method constructor <init>(Lcom/google/android/libraries/places/internal/zznm;)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zznl;-><init>()V

    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zznm;->zza()Lcom/google/android/libraries/places/internal/zzos;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zznf;->zza:Lcom/google/android/libraries/places/internal/zzos;

    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zznm;->zzb()Lcom/google/android/libraries/places/widget/model/AutocompleteActivityMode;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zznf;->zzb:Lcom/google/android/libraries/places/widget/model/AutocompleteActivityMode;

    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zznm;->zzc()Lcom/google/common/collect/k6;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zznf;->zzc:Lcom/google/common/collect/k6;

    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zznm;->zzd()Lcom/google/android/libraries/places/internal/zzon;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zznf;->zzd:Lcom/google/android/libraries/places/internal/zzon;

    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zznm;->zze()Lcom/google/android/gms/maps/model/LatLng;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zznf;->zze:Lcom/google/android/gms/maps/model/LatLng;

    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zznm;->zzf()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zznf;->zzf:Ljava/lang/String;

    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zznm;->zzg()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zznf;->zzg:Ljava/lang/String;

    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zznm;->zzh()Lcom/google/android/libraries/places/api/model/LocationBias;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zznf;->zzh:Lcom/google/android/libraries/places/api/model/LocationBias;

    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zznm;->zzi()Lcom/google/android/libraries/places/api/model/LocationRestriction;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zznf;->zzi:Lcom/google/android/libraries/places/api/model/LocationRestriction;

    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zznm;->zzj()Lcom/google/common/collect/k6;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zznf;->zzj:Lcom/google/common/collect/k6;

    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zznm;->zzk()Lcom/google/common/collect/k6;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zznf;->zzk:Lcom/google/common/collect/k6;

    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zznm;->zzl()I

    move-result v0

    iput v0, p0, Lcom/google/android/libraries/places/internal/zznf;->zzl:I

    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zznm;->zzm()I

    move-result v0

    iput v0, p0, Lcom/google/android/libraries/places/internal/zznf;->zzm:I

    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zznm;->zzn()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zznf;->zzn:Ljava/lang/String;

    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zznm;->zzo()Lcom/google/android/libraries/places/widget/model/AutocompleteUiCustomization;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zznf;->zzo:Lcom/google/android/libraries/places/widget/model/AutocompleteUiCustomization;

    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zznm;->zzp()Z

    move-result v0

    iput-boolean v0, p0, Lcom/google/android/libraries/places/internal/zznf;->zzp:Z

    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zznm;->zzq()Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzq:Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;

    const/4 p1, 0x7

    iput-byte p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzr:B

    return-void
.end method


# virtual methods
.method public final zza(Lcom/google/android/libraries/places/internal/zzos;)Lcom/google/android/libraries/places/internal/zznl;
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zza:Lcom/google/android/libraries/places/internal/zzos;

    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 8
    const-string v0, "Null widgetBackend"

    .line 10
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 13
    throw p1
.end method

.method public final zzb(Lcom/google/android/libraries/places/widget/model/AutocompleteActivityMode;)Lcom/google/android/libraries/places/internal/zznl;
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzb:Lcom/google/android/libraries/places/widget/model/AutocompleteActivityMode;

    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 8
    const-string v0, "Null mode"

    .line 10
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 13
    throw p1
.end method

.method public final zzc(Ljava/util/List;)Lcom/google/android/libraries/places/internal/zznl;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzc:Lcom/google/common/collect/k6;

    .line 7
    return-object p0
.end method

.method public final zzd(Lcom/google/android/libraries/places/internal/zzon;)Lcom/google/android/libraries/places/internal/zznl;
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzd:Lcom/google/android/libraries/places/internal/zzon;

    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 8
    const-string v0, "Null activityOrigin"

    .line 10
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 13
    throw p1
.end method

.method public final zze(Lcom/google/android/gms/maps/model/LatLng;)Lcom/google/android/libraries/places/internal/zznl;
    .locals 0
    .param p1    # Lcom/google/android/gms/maps/model/LatLng;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zze:Lcom/google/android/gms/maps/model/LatLng;

    .line 3
    return-object p0
.end method

.method public final zzf(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zznl;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzf:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public final zzg(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zznl;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzg:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public final zzh(Lcom/google/android/libraries/places/api/model/LocationBias;)Lcom/google/android/libraries/places/internal/zznl;
    .locals 0
    .param p1    # Lcom/google/android/libraries/places/api/model/LocationBias;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzh:Lcom/google/android/libraries/places/api/model/LocationBias;

    .line 3
    return-object p0
.end method

.method public final zzi(Lcom/google/android/libraries/places/api/model/LocationRestriction;)Lcom/google/android/libraries/places/internal/zznl;
    .locals 0
    .param p1    # Lcom/google/android/libraries/places/api/model/LocationRestriction;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzi:Lcom/google/android/libraries/places/api/model/LocationRestriction;

    .line 3
    return-object p0
.end method

.method public final zzj(Ljava/util/List;)Lcom/google/android/libraries/places/internal/zznl;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzj:Lcom/google/common/collect/k6;

    .line 7
    return-object p0
.end method

.method public final zzk(Ljava/util/List;)Lcom/google/android/libraries/places/internal/zznl;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzk:Lcom/google/common/collect/k6;

    .line 7
    return-object p0
.end method

.method public final zzl(I)Lcom/google/android/libraries/places/internal/zznl;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzl:I

    .line 3
    iget-byte p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzr:B

    .line 5
    or-int/lit8 p1, p1, 0x1

    .line 7
    int-to-byte p1, p1

    .line 8
    iput-byte p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzr:B

    .line 10
    return-object p0
.end method

.method public final zzm(I)Lcom/google/android/libraries/places/internal/zznl;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzm:I

    .line 3
    iget-byte p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzr:B

    .line 5
    or-int/lit8 p1, p1, 0x2

    .line 7
    int-to-byte p1, p1

    .line 8
    iput-byte p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzr:B

    .line 10
    return-object p0
.end method

.method public final zzn(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zznl;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzn:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public final zzo(Lcom/google/android/libraries/places/widget/model/AutocompleteUiCustomization;)Lcom/google/android/libraries/places/internal/zznl;
    .locals 0
    .param p1    # Lcom/google/android/libraries/places/widget/model/AutocompleteUiCustomization;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzo:Lcom/google/android/libraries/places/widget/model/AutocompleteUiCustomization;

    .line 3
    return-object p0
.end method

.method public final zzp(Z)Lcom/google/android/libraries/places/internal/zznl;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzp:Z

    .line 3
    iget-byte p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzr:B

    .line 5
    or-int/lit8 p1, p1, 0x4

    .line 7
    int-to-byte p1, p1

    .line 8
    iput-byte p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzr:B

    .line 10
    return-object p0
.end method

.method public final zzq(Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;)Lcom/google/android/libraries/places/internal/zznl;
    .locals 0
    .param p1    # Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zznf;->zzq:Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;

    .line 3
    return-object p0
.end method

.method public final zzr()Lcom/google/android/libraries/places/internal/zznm;
    .locals 21

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-byte v1, v0, Lcom/google/android/libraries/places/internal/zznf;->zzr:B

    .line 5
    const/4 v2, 0x7

    .line 6
    if-ne v1, v2, :cond_1

    .line 8
    iget-object v4, v0, Lcom/google/android/libraries/places/internal/zznf;->zza:Lcom/google/android/libraries/places/internal/zzos;

    .line 10
    if-eqz v4, :cond_1

    .line 12
    iget-object v5, v0, Lcom/google/android/libraries/places/internal/zznf;->zzb:Lcom/google/android/libraries/places/widget/model/AutocompleteActivityMode;

    .line 14
    if-eqz v5, :cond_1

    .line 16
    iget-object v6, v0, Lcom/google/android/libraries/places/internal/zznf;->zzc:Lcom/google/common/collect/k6;

    .line 18
    if-eqz v6, :cond_1

    .line 20
    iget-object v7, v0, Lcom/google/android/libraries/places/internal/zznf;->zzd:Lcom/google/android/libraries/places/internal/zzon;

    .line 22
    if-eqz v7, :cond_1

    .line 24
    iget-object v13, v0, Lcom/google/android/libraries/places/internal/zznf;->zzj:Lcom/google/common/collect/k6;

    .line 26
    if-eqz v13, :cond_1

    .line 28
    iget-object v14, v0, Lcom/google/android/libraries/places/internal/zznf;->zzk:Lcom/google/common/collect/k6;

    .line 30
    if-nez v14, :cond_0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance v3, Lcom/google/android/libraries/places/internal/zzni;

    .line 35
    iget-object v8, v0, Lcom/google/android/libraries/places/internal/zznf;->zze:Lcom/google/android/gms/maps/model/LatLng;

    .line 37
    iget-object v9, v0, Lcom/google/android/libraries/places/internal/zznf;->zzf:Ljava/lang/String;

    .line 39
    iget-object v10, v0, Lcom/google/android/libraries/places/internal/zznf;->zzg:Ljava/lang/String;

    .line 41
    iget-object v11, v0, Lcom/google/android/libraries/places/internal/zznf;->zzh:Lcom/google/android/libraries/places/api/model/LocationBias;

    .line 43
    iget-object v12, v0, Lcom/google/android/libraries/places/internal/zznf;->zzi:Lcom/google/android/libraries/places/api/model/LocationRestriction;

    .line 45
    iget v15, v0, Lcom/google/android/libraries/places/internal/zznf;->zzl:I

    .line 47
    iget v1, v0, Lcom/google/android/libraries/places/internal/zznf;->zzm:I

    .line 49
    iget-object v2, v0, Lcom/google/android/libraries/places/internal/zznf;->zzn:Ljava/lang/String;

    .line 51
    move/from16 v16, v1

    .line 53
    iget-object v1, v0, Lcom/google/android/libraries/places/internal/zznf;->zzo:Lcom/google/android/libraries/places/widget/model/AutocompleteUiCustomization;

    .line 55
    move-object/from16 v18, v1

    .line 57
    iget-boolean v1, v0, Lcom/google/android/libraries/places/internal/zznf;->zzp:Z

    .line 59
    move/from16 v19, v1

    .line 61
    iget-object v1, v0, Lcom/google/android/libraries/places/internal/zznf;->zzq:Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;

    .line 63
    move-object/from16 v20, v1

    .line 65
    move-object/from16 v17, v2

    .line 67
    invoke-direct/range {v3 .. v20}, Lcom/google/android/libraries/places/internal/zzni;-><init>(Lcom/google/android/libraries/places/internal/zzos;Lcom/google/android/libraries/places/widget/model/AutocompleteActivityMode;Lcom/google/common/collect/k6;Lcom/google/android/libraries/places/internal/zzon;Lcom/google/android/gms/maps/model/LatLng;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/libraries/places/api/model/LocationBias;Lcom/google/android/libraries/places/api/model/LocationRestriction;Lcom/google/common/collect/k6;Lcom/google/common/collect/k6;IILjava/lang/String;Lcom/google/android/libraries/places/widget/model/AutocompleteUiCustomization;ZLcom/google/android/libraries/places/api/model/AutocompleteSessionToken;)V

    .line 70
    return-object v3

    .line 71
    :cond_1
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 73
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    iget-object v2, v0, Lcom/google/android/libraries/places/internal/zznf;->zza:Lcom/google/android/libraries/places/internal/zzos;

    .line 78
    if-nez v2, :cond_2

    .line 80
    const-string v2, " widgetBackend"

    .line 82
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    :cond_2
    iget-object v2, v0, Lcom/google/android/libraries/places/internal/zznf;->zzb:Lcom/google/android/libraries/places/widget/model/AutocompleteActivityMode;

    .line 87
    if-nez v2, :cond_3

    .line 89
    const-string v2, " mode"

    .line 91
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    :cond_3
    iget-object v2, v0, Lcom/google/android/libraries/places/internal/zznf;->zzc:Lcom/google/common/collect/k6;

    .line 96
    if-nez v2, :cond_4

    .line 98
    const-string v2, " placeFields"

    .line 100
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    :cond_4
    iget-object v2, v0, Lcom/google/android/libraries/places/internal/zznf;->zzd:Lcom/google/android/libraries/places/internal/zzon;

    .line 105
    if-nez v2, :cond_5

    .line 107
    const-string v2, " activityOrigin"

    .line 109
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    :cond_5
    iget-object v2, v0, Lcom/google/android/libraries/places/internal/zznf;->zzj:Lcom/google/common/collect/k6;

    .line 114
    if-nez v2, :cond_6

    .line 116
    const-string v2, " countries"

    .line 118
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    :cond_6
    iget-object v2, v0, Lcom/google/android/libraries/places/internal/zznf;->zzk:Lcom/google/common/collect/k6;

    .line 123
    if-nez v2, :cond_7

    .line 125
    const-string v2, " typesFilter"

    .line 127
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    :cond_7
    iget-byte v2, v0, Lcom/google/android/libraries/places/internal/zznf;->zzr:B

    .line 132
    and-int/lit8 v2, v2, 0x1

    .line 134
    if-nez v2, :cond_8

    .line 136
    const-string v2, " primaryColor"

    .line 138
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    :cond_8
    iget-byte v2, v0, Lcom/google/android/libraries/places/internal/zznf;->zzr:B

    .line 143
    and-int/lit8 v2, v2, 0x2

    .line 145
    if-nez v2, :cond_9

    .line 147
    const-string v2, " primaryColorDark"

    .line 149
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    :cond_9
    iget-byte v2, v0, Lcom/google/android/libraries/places/internal/zznf;->zzr:B

    .line 154
    and-int/lit8 v2, v2, 0x4

    .line 156
    if-nez v2, :cond_a

    .line 158
    const-string v2, " pureServiceAreaBusinessesIncluded"

    .line 160
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    :cond_a
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 165
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 168
    move-result-object v1

    .line 169
    const-string v3, "Missing required properties:"

    .line 171
    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 174
    move-result-object v1

    .line 175
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 178
    throw v2
.end method
