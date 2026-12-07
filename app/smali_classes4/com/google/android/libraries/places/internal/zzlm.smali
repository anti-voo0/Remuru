.class final Lcom/google/android/libraries/places/internal/zzlm;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field private static final zza:Lcom/google/common/collect/m6;

.field private static final zzb:Lcom/google/common/collect/m6;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/collect/m6$b;

    .line 3
    invoke-direct {v0}, Lcom/google/common/collect/m6$b;-><init>()V

    .line 6
    const-string v1, "OPERATIONAL"

    .line 8
    sget-object v2, Lcom/google/android/libraries/places/api/model/Place$BusinessStatus;->OPERATIONAL:Lcom/google/android/libraries/places/api/model/Place$BusinessStatus;

    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 13
    const-string v1, "CLOSED_TEMPORARILY"

    .line 15
    sget-object v2, Lcom/google/android/libraries/places/api/model/Place$BusinessStatus;->CLOSED_TEMPORARILY:Lcom/google/android/libraries/places/api/model/Place$BusinessStatus;

    .line 17
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 20
    const-string v1, "CLOSED_PERMANENTLY"

    .line 22
    sget-object v2, Lcom/google/android/libraries/places/api/model/Place$BusinessStatus;->CLOSED_PERMANENTLY:Lcom/google/android/libraries/places/api/model/Place$BusinessStatus;

    .line 24
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 27
    invoke-virtual {v0}, Lcom/google/common/collect/m6$b;->d()Lcom/google/common/collect/m6;

    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lcom/google/android/libraries/places/internal/zzlm;->zza:Lcom/google/common/collect/m6;

    .line 33
    new-instance v0, Lcom/google/common/collect/m6$b;

    .line 35
    invoke-direct {v0}, Lcom/google/common/collect/m6$b;-><init>()V

    .line 38
    const-string v1, "ACCESS"

    .line 40
    sget-object v2, Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;->ACCESS:Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;

    .line 42
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 45
    const-string v1, "BREAKFAST"

    .line 47
    sget-object v2, Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;->BREAKFAST:Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;

    .line 49
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 52
    const-string v1, "BRUNCH"

    .line 54
    sget-object v2, Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;->BRUNCH:Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;

    .line 56
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 59
    const-string v1, "DELIVERY"

    .line 61
    sget-object v2, Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;->DELIVERY:Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;

    .line 63
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 66
    const-string v1, "DINNER"

    .line 68
    sget-object v2, Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;->DINNER:Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;

    .line 70
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 73
    const-string v1, "DRIVE_THROUGH"

    .line 75
    sget-object v2, Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;->DRIVE_THROUGH:Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;

    .line 77
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 80
    const-string v1, "HAPPY_HOUR"

    .line 82
    sget-object v2, Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;->HAPPY_HOUR:Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;

    .line 84
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 87
    const-string v1, "KITCHEN"

    .line 89
    sget-object v2, Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;->KITCHEN:Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;

    .line 91
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 94
    const-string v1, "LUNCH"

    .line 96
    sget-object v2, Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;->LUNCH:Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;

    .line 98
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 101
    const-string v1, "ONLINE_SERVICE_HOURS"

    .line 103
    sget-object v2, Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;->ONLINE_SERVICE_HOURS:Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;

    .line 105
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 108
    const-string v1, "PICKUP"

    .line 110
    sget-object v2, Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;->PICKUP:Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;

    .line 112
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 115
    const-string v1, "SENIOR_HOURS"

    .line 117
    sget-object v2, Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;->SENIOR_HOURS:Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;

    .line 119
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 122
    const-string v1, "TAKEOUT"

    .line 124
    sget-object v2, Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;->TAKEOUT:Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;

    .line 126
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 129
    invoke-virtual {v0}, Lcom/google/common/collect/m6$b;->d()Lcom/google/common/collect/m6;

    .line 132
    move-result-object v0

    .line 133
    sput-object v0, Lcom/google/android/libraries/places/internal/zzlm;->zzb:Lcom/google/common/collect/m6;

    .line 135
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static zza(Lcom/google/android/libraries/places/internal/zzlp$zzd$zzc;)Lcom/google/android/libraries/places/api/model/TimeOfWeek;
    .locals 7
    .param p0    # Lcom/google/android/libraries/places/internal/zzlp$zzd$zzc;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_1

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp$zzd$zzc;->zza()Ljava/lang/Integer;

    .line 7
    move-result-object v1

    .line 8
    const-string v2, "Unable to convert Pablo response to TimeOfWeek: The \"day\" field is missing."

    .line 10
    invoke-static {v1, v2}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp$zzd$zzc;->zzb()Ljava/lang/String;

    .line 16
    move-result-object v2

    .line 17
    const-string v3, "Unable to convert Pablo response to TimeOfWeek: The \"time\" field is missing."

    .line 19
    invoke-static {v2, v3}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    const-string v3, "Unable to convert %s to LocalTime, must be of format \"hhmm\"."

    .line 24
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 27
    move-result-object v4

    .line 28
    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 35
    move-result v4

    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v6, 0x4

    .line 38
    if-ne v4, v6, :cond_0

    .line 40
    const/4 v4, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move v4, v5

    .line 43
    :goto_0
    invoke-static {v4, v3}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_2

    .line 46
    const/4 v4, 0x2

    .line 47
    :try_start_1
    invoke-virtual {v2, v5, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 50
    move-result-object v5

    .line 51
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 54
    move-result v5

    .line 55
    invoke-virtual {v2, v4, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 58
    move-result-object v2

    .line 59
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 62
    move-result v2

    .line 63
    invoke-static {v5, v2}, Lcom/google/android/libraries/places/api/model/LocalTime;->newInstance(II)Lcom/google/android/libraries/places/api/model/LocalTime;

    .line 66
    move-result-object v2
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_2

    .line 67
    :try_start_2
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_2
    .catch Ljava/lang/NullPointerException; {:try_start_2 .. :try_end_2} :catch_2

    .line 70
    :try_start_3
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp$zzd$zzc;->zzc()Ljava/lang/String;

    .line 73
    move-result-object v3

    .line 74
    invoke-static {v3}, Lcom/google/android/libraries/places/internal/zzlm;->zzb(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/LocalDate;

    .line 77
    move-result-object v0
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/lang/NullPointerException; {:try_start_3 .. :try_end_3} :catch_2

    .line 78
    :catch_0
    :try_start_4
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 81
    move-result v1

    .line 82
    packed-switch v1, :pswitch_data_0

    .line 85
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 87
    const-string v0, "pabloDayOfWeek can only be an integer between 0 and 6"

    .line 89
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 92
    throw p0

    .line 93
    :pswitch_0
    sget-object v1, Lcom/google/android/libraries/places/api/model/DayOfWeek;->SATURDAY:Lcom/google/android/libraries/places/api/model/DayOfWeek;

    .line 95
    goto :goto_1

    .line 96
    :pswitch_1
    sget-object v1, Lcom/google/android/libraries/places/api/model/DayOfWeek;->FRIDAY:Lcom/google/android/libraries/places/api/model/DayOfWeek;

    .line 98
    goto :goto_1

    .line 99
    :pswitch_2
    sget-object v1, Lcom/google/android/libraries/places/api/model/DayOfWeek;->THURSDAY:Lcom/google/android/libraries/places/api/model/DayOfWeek;

    .line 101
    goto :goto_1

    .line 102
    :pswitch_3
    sget-object v1, Lcom/google/android/libraries/places/api/model/DayOfWeek;->WEDNESDAY:Lcom/google/android/libraries/places/api/model/DayOfWeek;

    .line 104
    goto :goto_1

    .line 105
    :pswitch_4
    sget-object v1, Lcom/google/android/libraries/places/api/model/DayOfWeek;->TUESDAY:Lcom/google/android/libraries/places/api/model/DayOfWeek;

    .line 107
    goto :goto_1

    .line 108
    :pswitch_5
    sget-object v1, Lcom/google/android/libraries/places/api/model/DayOfWeek;->MONDAY:Lcom/google/android/libraries/places/api/model/DayOfWeek;

    .line 110
    goto :goto_1

    .line 111
    :pswitch_6
    sget-object v1, Lcom/google/android/libraries/places/api/model/DayOfWeek;->SUNDAY:Lcom/google/android/libraries/places/api/model/DayOfWeek;

    .line 113
    :goto_1
    invoke-static {v1, v2}, Lcom/google/android/libraries/places/api/model/TimeOfWeek;->builder(Lcom/google/android/libraries/places/api/model/DayOfWeek;Lcom/google/android/libraries/places/api/model/LocalTime;)Lcom/google/android/libraries/places/api/model/TimeOfWeek$Builder;

    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {v1, v0}, Lcom/google/android/libraries/places/api/model/TimeOfWeek$Builder;->setDate(Lcom/google/android/libraries/places/api/model/LocalDate;)Lcom/google/android/libraries/places/api/model/TimeOfWeek$Builder;

    .line 120
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp$zzd$zzc;->zzd()Ljava/lang/Boolean;

    .line 123
    move-result-object p0

    .line 124
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 126
    invoke-static {p0, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 129
    move-result p0

    .line 130
    invoke-virtual {v1, p0}, Lcom/google/android/libraries/places/api/model/TimeOfWeek$Builder;->setTruncated(Z)Lcom/google/android/libraries/places/api/model/TimeOfWeek$Builder;

    .line 133
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/TimeOfWeek$Builder;->build()Lcom/google/android/libraries/places/api/model/TimeOfWeek;

    .line 136
    move-result-object p0

    .line 137
    return-object p0

    .line 138
    :catch_1
    move-exception p0

    .line 139
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 141
    invoke-direct {v0, v3, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 144
    throw v0
    :try_end_4
    .catch Ljava/lang/NullPointerException; {:try_start_4 .. :try_end_4} :catch_2

    .line 145
    :catch_2
    move-exception p0

    .line 146
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 148
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 151
    move-result-object v1

    .line 152
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 155
    throw v0

    .line 156
    :cond_1
    return-object v0

    .line 82
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method static zzb(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/LocalDate;
    .locals 4
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x4

    .line 5
    :try_start_0
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x5

    .line 14
    const/4 v2, 0x7

    .line 15
    invoke-virtual {p0, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 18
    move-result-object v1

    .line 19
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 22
    move-result v1

    .line 23
    const/16 v2, 0x8

    .line 25
    const/16 v3, 0xa

    .line 27
    invoke-virtual {p0, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 30
    move-result-object v2

    .line 31
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 34
    move-result v2

    .line 35
    invoke-static {v0, v1, v2}, Lcom/google/android/libraries/places/api/model/LocalDate;->newInstance(III)Lcom/google/android/libraries/places/api/model/LocalDate;

    .line 38
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    return-object p0

    .line 40
    :catch_0
    move-exception v0

    .line 41
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 44
    move-result-object p0

    .line 45
    const-string v1, "Unable to convert %s to LocalDate; date should be in format YYYY-MM-DD."

    .line 47
    invoke-static {v1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    move-result-object p0

    .line 51
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 53
    invoke-direct {v1, p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 56
    throw v1

    .line 57
    :cond_0
    const/4 p0, 0x0

    .line 58
    return-object p0
.end method

.method static zzc(Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 p0, 0x0

    .line 8
    :cond_0
    return-object p0
.end method

.method static zzd(Ljava/lang/Boolean;)Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;
    .locals 0
    .param p0    # Ljava/lang/Boolean;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    sget-object p0, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;->UNKNOWN:Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 9
    move-result p0

    .line 10
    if-eqz p0, :cond_1

    .line 12
    sget-object p0, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;->TRUE:Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 14
    return-object p0

    .line 15
    :cond_1
    sget-object p0, Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;->FALSE:Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 17
    return-object p0
.end method

.method static zze(Ljava/util/List;)Ljava/util/List;
    .locals 0
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    return-object p0

    .line 4
    :cond_0
    new-instance p0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    return-object p0
.end method

.method static final zzf(Lcom/google/android/libraries/places/internal/zzlp;Ljava/util/List;)Lcom/google/android/libraries/places/api/model/Place;
    .locals 13
    .param p0    # Lcom/google/android/libraries/places/internal/zzlp;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/gms/common/api/ApiException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/android/libraries/places/api/model/Place;->builder()Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setAttributions(Ljava/util/List;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 8
    if-eqz p0, :cond_18

    .line 10
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zza()Lcom/google/common/collect/k6;

    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    if-eqz v1, :cond_0

    .line 22
    move-object p1, v3

    .line 23
    goto :goto_3

    .line 24
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 26
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 29
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    .line 32
    move-result v4

    .line 33
    move v5, v2

    .line 34
    :goto_0
    if-ge v5, v4, :cond_2

    .line 36
    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    move-result-object v6

    .line 40
    add-int/lit8 v5, v5, 0x1

    .line 42
    check-cast v6, Lcom/google/android/libraries/places/internal/zzlp$zza;

    .line 44
    if-nez v6, :cond_1

    .line 46
    move-object v6, v3

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    :try_start_0
    invoke-virtual {v6}, Lcom/google/android/libraries/places/internal/zzlp$zza;->zza()Ljava/lang/String;

    .line 51
    move-result-object v7
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_1

    .line 52
    :try_start_1
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_0

    .line 55
    :try_start_2
    invoke-virtual {v6}, Lcom/google/android/libraries/places/internal/zzlp$zza;->zzc()Lcom/google/common/collect/k6;

    .line 58
    move-result-object v8

    .line 59
    invoke-static {v7, v8}, Lcom/google/android/libraries/places/api/model/AddressComponent;->builder(Ljava/lang/String;Ljava/util/List;)Lcom/google/android/libraries/places/api/model/AddressComponent$Builder;

    .line 62
    move-result-object v7

    .line 63
    invoke-virtual {v6}, Lcom/google/android/libraries/places/internal/zzlp$zza;->zzb()Ljava/lang/String;

    .line 66
    move-result-object v6

    .line 67
    invoke-virtual {v7, v6}, Lcom/google/android/libraries/places/api/model/AddressComponent$Builder;->setShortName(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/AddressComponent$Builder;

    .line 70
    invoke-virtual {v7}, Lcom/google/android/libraries/places/api/model/AddressComponent$Builder;->build()Lcom/google/android/libraries/places/api/model/AddressComponent;

    .line 73
    move-result-object v6
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_2 .. :try_end_2} :catch_1

    .line 74
    :goto_1
    invoke-static {v1, v6}, Lcom/google/android/libraries/places/internal/zzlm;->zzj(Ljava/util/Collection;Ljava/lang/Object;)Z

    .line 77
    goto :goto_0

    .line 78
    :catch_0
    move-exception p0

    .line 79
    goto :goto_2

    .line 80
    :catch_1
    move-exception p0

    .line 81
    :goto_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 84
    move-result-object p0

    .line 85
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 88
    move-result-object p0

    .line 89
    const-string p1, "AddressComponent not properly defined (%s)."

    .line 91
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 94
    move-result-object p0

    .line 95
    invoke-static {p0}, Lcom/google/android/libraries/places/internal/zzlm;->zzi(Ljava/lang/String;)Lcom/google/android/gms/common/api/ApiException;

    .line 98
    move-result-object p0

    .line 99
    throw p0

    .line 100
    :cond_2
    invoke-static {v1}, Lcom/google/android/libraries/places/api/model/AddressComponents;->newInstance(Ljava/util/List;)Lcom/google/android/libraries/places/api/model/AddressComponents;

    .line 103
    move-result-object p1

    .line 104
    :goto_3
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzi()Lcom/google/android/libraries/places/internal/zzlp$zzc;

    .line 107
    move-result-object v1

    .line 108
    if-eqz v1, :cond_6

    .line 110
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzlp$zzc;->zza()Lcom/google/android/libraries/places/internal/zzlp$zzc$zza;

    .line 113
    move-result-object v4

    .line 114
    invoke-static {v4}, Lcom/google/android/libraries/places/internal/zzlm;->zzh(Lcom/google/android/libraries/places/internal/zzlp$zzc$zza;)Lcom/google/android/gms/maps/model/LatLng;

    .line 117
    move-result-object v4

    .line 118
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzlp$zzc;->zzb()Lcom/google/android/libraries/places/internal/zzlp$zzc$zzb;

    .line 121
    move-result-object v1

    .line 122
    if-nez v1, :cond_4

    .line 124
    :cond_3
    :goto_4
    move-object v6, v3

    .line 125
    goto :goto_5

    .line 126
    :cond_4
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzlp$zzc$zzb;->zzb()Lcom/google/android/libraries/places/internal/zzlp$zzc$zza;

    .line 129
    move-result-object v5

    .line 130
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzlm;->zzh(Lcom/google/android/libraries/places/internal/zzlp$zzc$zza;)Lcom/google/android/gms/maps/model/LatLng;

    .line 133
    move-result-object v5

    .line 134
    invoke-virtual {v1}, Lcom/google/android/libraries/places/internal/zzlp$zzc$zzb;->zza()Lcom/google/android/libraries/places/internal/zzlp$zzc$zza;

    .line 137
    move-result-object v1

    .line 138
    invoke-static {v1}, Lcom/google/android/libraries/places/internal/zzlm;->zzh(Lcom/google/android/libraries/places/internal/zzlp$zzc$zza;)Lcom/google/android/gms/maps/model/LatLng;

    .line 141
    move-result-object v1

    .line 142
    if-eqz v5, :cond_3

    .line 144
    if-nez v1, :cond_5

    .line 146
    goto :goto_4

    .line 147
    :cond_5
    new-instance v6, Lcom/google/android/gms/maps/model/LatLngBounds;

    .line 149
    invoke-direct {v6, v5, v1}, Lcom/google/android/gms/maps/model/LatLngBounds;-><init>(Lcom/google/android/gms/maps/model/LatLng;Lcom/google/android/gms/maps/model/LatLng;)V

    .line 152
    goto :goto_5

    .line 153
    :cond_6
    move-object v4, v3

    .line 154
    move-object v6, v4

    .line 155
    :goto_5
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzF()Ljava/lang/String;

    .line 158
    move-result-object v1

    .line 159
    if-eqz v1, :cond_7

    .line 161
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 164
    move-result-object v1

    .line 165
    goto :goto_6

    .line 166
    :cond_7
    move-object v1, v3

    .line 167
    :goto_6
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzk()Ljava/lang/String;

    .line 170
    move-result-object v5

    .line 171
    if-eqz v5, :cond_8

    .line 173
    const-string v7, ".png"

    .line 175
    invoke-virtual {v5, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 178
    move-result-object v5

    .line 179
    goto :goto_7

    .line 180
    :cond_8
    move-object v5, v3

    .line 181
    :goto_7
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzj()Ljava/lang/String;

    .line 184
    move-result-object v7

    .line 185
    if-eqz v7, :cond_9

    .line 187
    :try_start_3
    invoke-static {v7}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 190
    move-result v7

    .line 191
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 194
    move-result-object v7
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_2

    .line 195
    goto :goto_8

    .line 196
    :catch_2
    :cond_9
    move-object v7, v3

    .line 197
    :goto_8
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setAddressComponents(Lcom/google/android/libraries/places/api/model/AddressComponents;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 200
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzb()Ljava/lang/String;

    .line 203
    move-result-object p1

    .line 204
    sget-object v8, Lcom/google/android/libraries/places/internal/zzlm;->zza:Lcom/google/common/collect/m6;

    .line 206
    invoke-virtual {v8, p1}, Lcom/google/common/collect/m6;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 209
    move-result-object p1

    .line 210
    if-eqz p1, :cond_a

    .line 212
    goto :goto_9

    .line 213
    :cond_a
    move-object p1, v3

    .line 214
    :goto_9
    check-cast p1, Lcom/google/android/libraries/places/api/model/Place$BusinessStatus;

    .line 216
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setBusinessStatus(Lcom/google/android/libraries/places/api/model/Place$BusinessStatus;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 219
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzc()Ljava/lang/Boolean;

    .line 222
    move-result-object p1

    .line 223
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzlm;->zzd(Ljava/lang/Boolean;)Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 226
    move-result-object p1

    .line 227
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setCurbsidePickup(Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 230
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzd()Lcom/google/android/libraries/places/internal/zzlp$zzd;

    .line 233
    move-result-object p1

    .line 234
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzlm;->zzg(Lcom/google/android/libraries/places/internal/zzlp$zzd;)Lcom/google/android/libraries/places/api/model/OpeningHours;

    .line 237
    move-result-object p1

    .line 238
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setCurrentOpeningHours(Lcom/google/android/libraries/places/api/model/OpeningHours;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 241
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zze()Ljava/lang/Boolean;

    .line 244
    move-result-object p1

    .line 245
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzlm;->zzd(Ljava/lang/Boolean;)Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 248
    move-result-object p1

    .line 249
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setDelivery(Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 252
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzf()Ljava/lang/Boolean;

    .line 255
    move-result-object p1

    .line 256
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzlm;->zzd(Ljava/lang/Boolean;)Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 259
    move-result-object p1

    .line 260
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setDineIn(Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 263
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzm()Ljava/lang/String;

    .line 266
    move-result-object p1

    .line 267
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setDisplayName(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 270
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzg()Lcom/google/android/libraries/places/internal/zzlp$zzb;

    .line 273
    move-result-object p1

    .line 274
    if-nez p1, :cond_b

    .line 276
    move-object p1, v3

    .line 277
    goto :goto_a

    .line 278
    :cond_b
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzlp$zzb;->zzb()Ljava/lang/String;

    .line 281
    move-result-object p1

    .line 282
    :goto_a
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setEditorialSummary(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 285
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzg()Lcom/google/android/libraries/places/internal/zzlp$zzb;

    .line 288
    move-result-object p1

    .line 289
    if-nez p1, :cond_c

    .line 291
    move-object p1, v3

    .line 292
    goto :goto_b

    .line 293
    :cond_c
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzlp$zzb;->zza()Ljava/lang/String;

    .line 296
    move-result-object p1

    .line 297
    :goto_b
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setEditorialSummaryLanguageCode(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 300
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzh()Ljava/lang/String;

    .line 303
    move-result-object p1

    .line 304
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setFormattedAddress(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 307
    invoke-virtual {v0, v7}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setIconBackgroundColor(Ljava/lang/Integer;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 310
    invoke-virtual {v0, v5}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setIconMaskUrl(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 313
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzp()Ljava/lang/String;

    .line 316
    move-result-object p1

    .line 317
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setId(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 320
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzl()Ljava/lang/String;

    .line 323
    move-result-object p1

    .line 324
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setInternationalPhoneNumber(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 327
    invoke-virtual {v0, v4}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setLocation(Lcom/google/android/gms/maps/model/LatLng;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 330
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzn()Lcom/google/android/libraries/places/internal/zzlp$zzd;

    .line 333
    move-result-object p1

    .line 334
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzlm;->zzg(Lcom/google/android/libraries/places/internal/zzlp$zzd;)Lcom/google/android/libraries/places/api/model/OpeningHours;

    .line 337
    move-result-object p1

    .line 338
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setOpeningHours(Lcom/google/android/libraries/places/api/model/OpeningHours;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 341
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzo()Lcom/google/common/collect/k6;

    .line 344
    move-result-object p1

    .line 345
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 348
    move-result v4

    .line 349
    if-nez v4, :cond_12

    .line 351
    new-instance v4, Ljava/util/ArrayList;

    .line 353
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 356
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    .line 359
    move-result v5

    .line 360
    move v7, v2

    .line 361
    :goto_c
    if-ge v7, v5, :cond_13

    .line 363
    invoke-interface {p1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 366
    move-result-object v8

    .line 367
    add-int/lit8 v7, v7, 0x1

    .line 369
    check-cast v8, Lcom/google/android/libraries/places/internal/zzlp$zze;

    .line 371
    if-nez v8, :cond_d

    .line 373
    move-object v8, v3

    .line 374
    goto :goto_10

    .line 375
    :cond_d
    invoke-virtual {v8}, Lcom/google/android/libraries/places/internal/zzlp$zze;->zzc()Ljava/lang/String;

    .line 378
    move-result-object v9

    .line 379
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 382
    move-result v10

    .line 383
    if-nez v10, :cond_11

    .line 385
    invoke-virtual {v8}, Lcom/google/android/libraries/places/internal/zzlp$zze;->zza()Ljava/lang/Integer;

    .line 388
    move-result-object v10

    .line 389
    invoke-virtual {v8}, Lcom/google/android/libraries/places/internal/zzlp$zze;->zzb()Ljava/lang/Integer;

    .line 392
    move-result-object v11

    .line 393
    invoke-static {v9}, Lcom/google/android/libraries/places/api/model/PhotoMetadata;->builder(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/PhotoMetadata$Builder;

    .line 396
    move-result-object v9

    .line 397
    invoke-virtual {v8}, Lcom/google/android/libraries/places/internal/zzlp$zze;->zzd()Lcom/google/common/collect/k6;

    .line 400
    move-result-object v8

    .line 401
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    .line 404
    move-result v12

    .line 405
    if-eqz v12, :cond_e

    .line 407
    const-string v8, ""

    .line 409
    goto :goto_d

    .line 410
    :cond_e
    const-string v12, ", "

    .line 412
    invoke-static {v12}, Lcom/google/common/base/a0;->p(Ljava/lang/String;)Lcom/google/common/base/a0;

    .line 415
    move-result-object v12

    .line 416
    invoke-virtual {v12}, Lcom/google/common/base/a0;->q()Lcom/google/common/base/a0;

    .line 419
    move-result-object v12

    .line 420
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 423
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 426
    move-result-object v8

    .line 427
    invoke-virtual {v12, v8}, Lcom/google/common/base/a0;->m(Ljava/util/Iterator;)Ljava/lang/String;

    .line 430
    move-result-object v8

    .line 431
    :goto_d
    invoke-virtual {v9, v8}, Lcom/google/android/libraries/places/api/model/PhotoMetadata$Builder;->setAttributions(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/PhotoMetadata$Builder;

    .line 434
    if-nez v10, :cond_f

    .line 436
    move v8, v2

    .line 437
    goto :goto_e

    .line 438
    :cond_f
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 441
    move-result v8

    .line 442
    :goto_e
    invoke-virtual {v9, v8}, Lcom/google/android/libraries/places/api/model/PhotoMetadata$Builder;->setHeight(I)Lcom/google/android/libraries/places/api/model/PhotoMetadata$Builder;

    .line 445
    if-nez v11, :cond_10

    .line 447
    move v8, v2

    .line 448
    goto :goto_f

    .line 449
    :cond_10
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 452
    move-result v8

    .line 453
    :goto_f
    invoke-virtual {v9, v8}, Lcom/google/android/libraries/places/api/model/PhotoMetadata$Builder;->setWidth(I)Lcom/google/android/libraries/places/api/model/PhotoMetadata$Builder;

    .line 456
    invoke-virtual {v9}, Lcom/google/android/libraries/places/api/model/PhotoMetadata$Builder;->build()Lcom/google/android/libraries/places/api/model/PhotoMetadata;

    .line 459
    move-result-object v8

    .line 460
    :goto_10
    invoke-static {v4, v8}, Lcom/google/android/libraries/places/internal/zzlm;->zzj(Ljava/util/Collection;Ljava/lang/Object;)Z

    .line 463
    goto :goto_c

    .line 464
    :cond_11
    const-string p0, "Photo reference not provided for a PhotoMetadata result."

    .line 466
    invoke-static {p0}, Lcom/google/android/libraries/places/internal/zzlm;->zzi(Ljava/lang/String;)Lcom/google/android/gms/common/api/ApiException;

    .line 469
    move-result-object p0

    .line 470
    throw p0

    .line 471
    :cond_12
    move-object v4, v3

    .line 472
    :cond_13
    invoke-virtual {v0, v4}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setPhotoMetadatas(Ljava/util/List;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 475
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzC()Lcom/google/common/collect/k6;

    .line 478
    move-result-object p1

    .line 479
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzlm;->zzc(Ljava/util/List;)Ljava/util/List;

    .line 482
    move-result-object p1

    .line 483
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setPlaceTypes(Ljava/util/List;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 486
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzq()Lcom/google/android/libraries/places/internal/zzlp$zzf;

    .line 489
    move-result-object p1

    .line 490
    if-nez p1, :cond_14

    .line 492
    move-object p1, v3

    .line 493
    goto :goto_11

    .line 494
    :cond_14
    invoke-static {}, Lcom/google/android/libraries/places/api/model/PlusCode;->builder()Lcom/google/android/libraries/places/api/model/PlusCode$Builder;

    .line 497
    move-result-object v4

    .line 498
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzlp$zzf;->zza()Ljava/lang/String;

    .line 501
    move-result-object v5

    .line 502
    invoke-virtual {v4, v5}, Lcom/google/android/libraries/places/api/model/PlusCode$Builder;->setCompoundCode(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/PlusCode$Builder;

    .line 505
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzlp$zzf;->zzb()Ljava/lang/String;

    .line 508
    move-result-object p1

    .line 509
    invoke-virtual {v4, p1}, Lcom/google/android/libraries/places/api/model/PlusCode$Builder;->setGlobalCode(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/PlusCode$Builder;

    .line 512
    invoke-virtual {v4}, Lcom/google/android/libraries/places/api/model/PlusCode$Builder;->build()Lcom/google/android/libraries/places/api/model/PlusCode;

    .line 515
    move-result-object p1

    .line 516
    :goto_11
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setPlusCode(Lcom/google/android/libraries/places/api/model/PlusCode;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 519
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzr()Ljava/lang/Integer;

    .line 522
    move-result-object p1

    .line 523
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setPriceLevel(Ljava/lang/Integer;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 526
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzs()Ljava/lang/Double;

    .line 529
    move-result-object p1

    .line 530
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setRating(Ljava/lang/Double;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 533
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzt()Ljava/lang/Boolean;

    .line 536
    move-result-object p1

    .line 537
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzlm;->zzd(Ljava/lang/Boolean;)Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 540
    move-result-object p1

    .line 541
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setReservable(Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 544
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzu()Lcom/google/common/collect/k6;

    .line 547
    move-result-object p1

    .line 548
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 551
    move-result v4

    .line 552
    if-nez v4, :cond_17

    .line 554
    new-instance v4, Ljava/util/ArrayList;

    .line 556
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 559
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    .line 562
    move-result v5

    .line 563
    :goto_12
    if-ge v2, v5, :cond_15

    .line 565
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 568
    move-result-object v7

    .line 569
    add-int/lit8 v2, v2, 0x1

    .line 571
    check-cast v7, Lcom/google/android/libraries/places/internal/zzlp$zzd;

    .line 573
    invoke-static {v7}, Lcom/google/android/libraries/places/internal/zzlm;->zzg(Lcom/google/android/libraries/places/internal/zzlp$zzd;)Lcom/google/android/libraries/places/api/model/OpeningHours;

    .line 576
    move-result-object v7

    .line 577
    invoke-static {v4, v7}, Lcom/google/android/libraries/places/internal/zzlm;->zzj(Ljava/util/Collection;Ljava/lang/Object;)Z

    .line 580
    goto :goto_12

    .line 581
    :cond_15
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 584
    move-result p1

    .line 585
    if-eqz p1, :cond_16

    .line 587
    goto :goto_13

    .line 588
    :cond_16
    move-object v3, v4

    .line 589
    :cond_17
    :goto_13
    invoke-virtual {v0, v3}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setSecondaryOpeningHours(Ljava/util/List;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 592
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzv()Ljava/lang/Boolean;

    .line 595
    move-result-object p1

    .line 596
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzlm;->zzd(Ljava/lang/Boolean;)Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 599
    move-result-object p1

    .line 600
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setServesBeer(Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 603
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzw()Ljava/lang/Boolean;

    .line 606
    move-result-object p1

    .line 607
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzlm;->zzd(Ljava/lang/Boolean;)Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 610
    move-result-object p1

    .line 611
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setServesBreakfast(Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 614
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzw()Ljava/lang/Boolean;

    .line 617
    move-result-object p1

    .line 618
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzlm;->zzd(Ljava/lang/Boolean;)Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 621
    move-result-object p1

    .line 622
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setServesBrunch(Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 625
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzx()Ljava/lang/Boolean;

    .line 628
    move-result-object p1

    .line 629
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzlm;->zzd(Ljava/lang/Boolean;)Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 632
    move-result-object p1

    .line 633
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setServesDinner(Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 636
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzy()Ljava/lang/Boolean;

    .line 639
    move-result-object p1

    .line 640
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzlm;->zzd(Ljava/lang/Boolean;)Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 643
    move-result-object p1

    .line 644
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setServesLunch(Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 647
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzz()Ljava/lang/Boolean;

    .line 650
    move-result-object p1

    .line 651
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzlm;->zzd(Ljava/lang/Boolean;)Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 654
    move-result-object p1

    .line 655
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setServesVegetarianFood(Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 658
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzA()Ljava/lang/Boolean;

    .line 661
    move-result-object p1

    .line 662
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzlm;->zzd(Ljava/lang/Boolean;)Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 665
    move-result-object p1

    .line 666
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setServesWine(Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 669
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzB()Ljava/lang/Boolean;

    .line 672
    move-result-object p1

    .line 673
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzlm;->zzd(Ljava/lang/Boolean;)Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;

    .line 676
    move-result-object p1

    .line 677
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setTakeout(Lcom/google/android/libraries/places/api/model/Place$BooleanPlaceAttributeValue;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 680
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzD()Ljava/lang/Integer;

    .line 683
    move-result-object p1

    .line 684
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setUserRatingCount(Ljava/lang/Integer;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 687
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp;->zzE()Ljava/lang/Integer;

    .line 690
    move-result-object p0

    .line 691
    invoke-virtual {v0, p0}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setUtcOffsetMinutes(Ljava/lang/Integer;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 694
    invoke-virtual {v0, v6}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setViewport(Lcom/google/android/gms/maps/model/LatLngBounds;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 697
    invoke-virtual {v0, v1}, Lcom/google/android/libraries/places/api/model/Place$Builder;->setWebsiteUri(Landroid/net/Uri;)Lcom/google/android/libraries/places/api/model/Place$Builder;

    .line 700
    :cond_18
    invoke-virtual {v0}, Lcom/google/android/libraries/places/api/model/Place$Builder;->build()Lcom/google/android/libraries/places/api/model/Place;

    .line 703
    move-result-object p0

    .line 704
    return-object p0
.end method

.method private static zzg(Lcom/google/android/libraries/places/internal/zzlp$zzd;)Lcom/google/android/libraries/places/api/model/OpeningHours;
    .locals 10
    .param p0    # Lcom/google/android/libraries/places/internal/zzlp$zzd;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_6

    .line 4
    invoke-static {}, Lcom/google/android/libraries/places/api/model/OpeningHours;->builder()Lcom/google/android/libraries/places/api/model/OpeningHours$Builder;

    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp$zzd;->zza()Lcom/google/common/collect/k6;

    .line 11
    move-result-object v2

    .line 12
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 15
    move-result v3

    .line 16
    const/4 v4, 0x0

    .line 17
    if-nez v3, :cond_1

    .line 19
    new-instance v3, Ljava/util/ArrayList;

    .line 21
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 24
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->size()I

    .line 27
    move-result v5

    .line 28
    move v6, v4

    .line 29
    :goto_0
    if-ge v6, v5, :cond_2

    .line 31
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object v7

    .line 35
    add-int/lit8 v6, v6, 0x1

    .line 37
    check-cast v7, Lcom/google/android/libraries/places/internal/zzlp$zzd$zza;

    .line 39
    if-eqz v7, :cond_0

    .line 41
    invoke-static {}, Lcom/google/android/libraries/places/api/model/Period;->builder()Lcom/google/android/libraries/places/api/model/Period$Builder;

    .line 44
    move-result-object v8

    .line 45
    invoke-virtual {v7}, Lcom/google/android/libraries/places/internal/zzlp$zzd$zza;->zzb()Lcom/google/android/libraries/places/internal/zzlp$zzd$zzc;

    .line 48
    move-result-object v9

    .line 49
    invoke-static {v9}, Lcom/google/android/libraries/places/internal/zzlm;->zza(Lcom/google/android/libraries/places/internal/zzlp$zzd$zzc;)Lcom/google/android/libraries/places/api/model/TimeOfWeek;

    .line 52
    move-result-object v9

    .line 53
    invoke-virtual {v8, v9}, Lcom/google/android/libraries/places/api/model/Period$Builder;->setOpen(Lcom/google/android/libraries/places/api/model/TimeOfWeek;)Lcom/google/android/libraries/places/api/model/Period$Builder;

    .line 56
    invoke-virtual {v7}, Lcom/google/android/libraries/places/internal/zzlp$zzd$zza;->zza()Lcom/google/android/libraries/places/internal/zzlp$zzd$zzc;

    .line 59
    move-result-object v7

    .line 60
    invoke-static {v7}, Lcom/google/android/libraries/places/internal/zzlm;->zza(Lcom/google/android/libraries/places/internal/zzlp$zzd$zzc;)Lcom/google/android/libraries/places/api/model/TimeOfWeek;

    .line 63
    move-result-object v7

    .line 64
    invoke-virtual {v8, v7}, Lcom/google/android/libraries/places/api/model/Period$Builder;->setClose(Lcom/google/android/libraries/places/api/model/TimeOfWeek;)Lcom/google/android/libraries/places/api/model/Period$Builder;

    .line 67
    invoke-virtual {v8}, Lcom/google/android/libraries/places/api/model/Period$Builder;->build()Lcom/google/android/libraries/places/api/model/Period;

    .line 70
    move-result-object v7

    .line 71
    goto :goto_1

    .line 72
    :cond_0
    move-object v7, v0

    .line 73
    :goto_1
    invoke-static {v3, v7}, Lcom/google/android/libraries/places/internal/zzlm;->zzj(Ljava/util/Collection;Ljava/lang/Object;)Z

    .line 76
    goto :goto_0

    .line 77
    :cond_1
    move-object v3, v0

    .line 78
    :cond_2
    invoke-static {v3}, Lcom/google/android/libraries/places/internal/zzlm;->zze(Ljava/util/List;)Ljava/util/List;

    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v1, v2}, Lcom/google/android/libraries/places/api/model/OpeningHours$Builder;->setPeriods(Ljava/util/List;)Lcom/google/android/libraries/places/api/model/OpeningHours$Builder;

    .line 85
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp$zzd;->zzb()Lcom/google/common/collect/k6;

    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v1, v2}, Lcom/google/android/libraries/places/api/model/OpeningHours$Builder;->setWeekdayText(Ljava/util/List;)Lcom/google/android/libraries/places/api/model/OpeningHours$Builder;

    .line 92
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp$zzd;->zzc()Ljava/lang/String;

    .line 95
    move-result-object v2

    .line 96
    sget-object v3, Lcom/google/android/libraries/places/internal/zzlm;->zzb:Lcom/google/common/collect/m6;

    .line 98
    invoke-virtual {v3, v2}, Lcom/google/common/collect/m6;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    move-result-object v2

    .line 102
    if-eqz v2, :cond_3

    .line 104
    goto :goto_2

    .line 105
    :cond_3
    move-object v2, v0

    .line 106
    :goto_2
    check-cast v2, Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;

    .line 108
    invoke-virtual {v1, v2}, Lcom/google/android/libraries/places/api/model/OpeningHours$Builder;->setHoursType(Lcom/google/android/libraries/places/api/model/OpeningHours$HoursType;)Lcom/google/android/libraries/places/api/model/OpeningHours$Builder;

    .line 111
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp$zzd;->zzd()Lcom/google/common/collect/k6;

    .line 114
    move-result-object p0

    .line 115
    new-instance v2, Ljava/util/ArrayList;

    .line 117
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 120
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 123
    move-result v3

    .line 124
    if-nez v3, :cond_5

    .line 126
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 129
    move-result v3

    .line 130
    :goto_3
    if-ge v4, v3, :cond_5

    .line 132
    invoke-interface {p0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 135
    move-result-object v5

    .line 136
    add-int/lit8 v4, v4, 0x1

    .line 138
    check-cast v5, Lcom/google/android/libraries/places/internal/zzlp$zzd$zzb;

    .line 140
    if-nez v5, :cond_4

    .line 142
    :catch_0
    move-object v5, v0

    .line 143
    goto :goto_4

    .line 144
    :cond_4
    :try_start_0
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzlp$zzd$zzb;->zza()Ljava/lang/String;

    .line 147
    move-result-object v6

    .line 148
    invoke-static {v6}, Lcom/google/android/libraries/places/internal/zzlm;->zzb(Ljava/lang/String;)Lcom/google/android/libraries/places/api/model/LocalDate;

    .line 151
    move-result-object v6

    .line 152
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    invoke-static {v6}, Lcom/google/android/libraries/places/api/model/SpecialDay;->builder(Lcom/google/android/libraries/places/api/model/LocalDate;)Lcom/google/android/libraries/places/api/model/SpecialDay$Builder;

    .line 158
    move-result-object v6

    .line 159
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzlp$zzd$zzb;->zzb()Ljava/lang/Boolean;

    .line 162
    move-result-object v5

    .line 163
    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 165
    invoke-static {v5, v7}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 168
    move-result v5

    .line 169
    invoke-virtual {v6, v5}, Lcom/google/android/libraries/places/api/model/SpecialDay$Builder;->setExceptional(Z)Lcom/google/android/libraries/places/api/model/SpecialDay$Builder;

    .line 172
    invoke-virtual {v6}, Lcom/google/android/libraries/places/api/model/SpecialDay$Builder;->build()Lcom/google/android/libraries/places/api/model/SpecialDay;

    .line 175
    move-result-object v5
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 176
    :goto_4
    invoke-static {v2, v5}, Lcom/google/android/libraries/places/internal/zzlm;->zzj(Ljava/util/Collection;Ljava/lang/Object;)Z

    .line 179
    goto :goto_3

    .line 180
    :cond_5
    invoke-virtual {v1, v2}, Lcom/google/android/libraries/places/api/model/OpeningHours$Builder;->setSpecialDays(Ljava/util/List;)Lcom/google/android/libraries/places/api/model/OpeningHours$Builder;

    .line 183
    invoke-virtual {v1}, Lcom/google/android/libraries/places/api/model/OpeningHours$Builder;->build()Lcom/google/android/libraries/places/api/model/OpeningHours;

    .line 186
    move-result-object p0

    .line 187
    return-object p0

    .line 188
    :cond_6
    return-object v0
.end method

.method private static zzh(Lcom/google/android/libraries/places/internal/zzlp$zzc$zza;)Lcom/google/android/gms/maps/model/LatLng;
    .locals 6
    .param p0    # Lcom/google/android/libraries/places/internal/zzlp$zzc$zza;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp$zzc$zza;->zza()Ljava/lang/Double;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzlp$zzc$zza;->zzb()Ljava/lang/Double;

    .line 11
    move-result-object p0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    if-eqz p0, :cond_1

    .line 16
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    .line 18
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 21
    move-result-wide v2

    .line 22
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 25
    move-result-wide v4

    .line 26
    invoke-direct {v1, v2, v3, v4, v5}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    .line 29
    return-object v1

    .line 30
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 31
    return-object p0
.end method

.method private static zzi(Ljava/lang/String;)Lcom/google/android/gms/common/api/ApiException;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/gms/common/api/ApiException;

    .line 3
    new-instance v1, Lcom/google/android/gms/common/api/Status;

    .line 5
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    move-result-object p0

    .line 9
    const-string v2, "Unexpected server error: "

    .line 11
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    move-result-object p0

    .line 15
    const/16 v2, 0x8

    .line 17
    invoke-direct {v1, v2, p0}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;)V

    .line 20
    invoke-direct {v0, v1}, Lcom/google/android/gms/common/api/ApiException;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 23
    return-object v0
.end method

.method private static zzj(Ljava/util/Collection;Ljava/lang/Object;)Z
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 6
    move-result p0

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method
