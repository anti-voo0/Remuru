.class public final Lcom/google/android/libraries/places/widget/internal/placedetails/zzu;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# direct methods
.method public static final zza(Ljava/util/List;Landroid/content/Context;Ljava/time/Instant;)Ljava/lang/String;
    .locals 7
    .param p0    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/time/Instant;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "context"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    if-nez p2, :cond_0

    .line 14
    return-object v0

    .line 15
    :cond_0
    check-cast p0, Ljava/lang/Iterable;

    .line 17
    new-instance v1, Ljava/util/ArrayList;

    .line 19
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 22
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 25
    move-result-object p0

    .line 26
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_2

    .line 32
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Lcom/google/android/libraries/places/api/model/ConnectorAggregation;

    .line 38
    invoke-virtual {v2}, Lcom/google/android/libraries/places/api/model/ConnectorAggregation;->getAvailabilityLastUpdateTime()Ljava/time/Instant;

    .line 41
    move-result-object v2

    .line 42
    if-eqz v2, :cond_1

    .line 44
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->U3(Ljava/lang/Iterable;)Ljava/lang/Comparable;

    .line 51
    move-result-object p0

    .line 52
    check-cast p0, Ljava/time/Instant;

    .line 54
    if-nez p0, :cond_3

    .line 56
    return-object v0

    .line 57
    :cond_3
    invoke-static {p0, p2}, Ljava/time/Duration;->between(Ljava/time/temporal/Temporal;Ljava/time/temporal/Temporal;)Ljava/time/Duration;

    .line 60
    move-result-object p0

    .line 61
    const-string p2, "between(...)"

    .line 63
    invoke-static {p0, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    invoke-virtual {p0}, Ljava/time/Duration;->toDays()J

    .line 69
    move-result-wide v1

    .line 70
    const-wide/16 v3, 0x0

    .line 72
    cmp-long p2, v1, v3

    .line 74
    if-lez p2, :cond_4

    .line 76
    sget p2, Lcom/google/android/libraries/places/R$string;->places_ev_charging_last_updated_days:I

    .line 78
    invoke-virtual {p0}, Ljava/time/Duration;->toDays()J

    .line 81
    move-result-wide v0

    .line 82
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 85
    move-result-object p0

    .line 86
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 89
    move-result-object p0

    .line 90
    invoke-virtual {p1, p2, p0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 93
    move-result-object p0

    .line 94
    return-object p0

    .line 95
    :cond_4
    invoke-virtual {p0}, Ljava/time/Duration;->toHours()J

    .line 98
    move-result-wide v1

    .line 99
    cmp-long p2, v1, v3

    .line 101
    if-lez p2, :cond_5

    .line 103
    sget p2, Lcom/google/android/libraries/places/R$string;->places_ev_charging_last_updated_hours:I

    .line 105
    invoke-virtual {p0}, Ljava/time/Duration;->toHours()J

    .line 108
    move-result-wide v0

    .line 109
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 112
    move-result-object p0

    .line 113
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 116
    move-result-object p0

    .line 117
    invoke-virtual {p1, p2, p0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 120
    move-result-object p0

    .line 121
    return-object p0

    .line 122
    :cond_5
    invoke-virtual {p0}, Ljava/time/Duration;->toMinutes()J

    .line 125
    move-result-wide v1

    .line 126
    cmp-long p2, v1, v3

    .line 128
    if-lez p2, :cond_6

    .line 130
    sget p2, Lcom/google/android/libraries/places/R$string;->places_ev_charging_last_updated_minutes:I

    .line 132
    invoke-virtual {p0}, Ljava/time/Duration;->toMinutes()J

    .line 135
    move-result-wide v0

    .line 136
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 139
    move-result-object p0

    .line 140
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 143
    move-result-object p0

    .line 144
    invoke-virtual {p1, p2, p0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 147
    move-result-object p0

    .line 148
    return-object p0

    .line 149
    :cond_6
    invoke-virtual {p0}, Ljava/time/Duration;->toMillis()J

    .line 152
    move-result-wide v1

    .line 153
    const-wide/16 v5, 0x3e8

    .line 155
    div-long/2addr v1, v5

    .line 156
    cmp-long p0, v1, v3

    .line 158
    if-gez p0, :cond_7

    .line 160
    return-object v0

    .line 161
    :cond_7
    sget p0, Lcom/google/android/libraries/places/R$string;->places_ev_charging_last_updated_now:I

    .line 163
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 166
    move-result-object p0

    .line 167
    return-object p0
.end method
