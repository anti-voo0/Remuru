.class public final Lcom/google/firebase/analytics/connector/internal/d;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-measurement-api@@22.1.0"


# static fields
.field private static final a:Lcom/google/common/collect/y6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/y6<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final b:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final c:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final d:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final e:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final f:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .prologue
    .line 1
    const-string v7, "_exp_timeout"

    .line 3
    const-string v8, "_exp_expire"

    .line 5
    const-string v0, "_ac"

    .line 7
    const-string v1, "campaign_details"

    .line 9
    const-string v2, "_ug"

    .line 11
    const-string v3, "_iapx"

    .line 13
    const-string v4, "_exp_set"

    .line 15
    const-string v5, "_exp_clear"

    .line 17
    const-string v6, "_exp_activate"

    .line 19
    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    .line 22
    move-result-object v15

    .line 23
    const-string v9, "_in"

    .line 25
    const-string v10, "_xa"

    .line 27
    const-string v11, "_xu"

    .line 29
    const-string v12, "_aq"

    .line 31
    const-string v13, "_aa"

    .line 33
    const-string v14, "_ai"

    .line 35
    invoke-static/range {v9 .. v15}, Lcom/google/common/collect/y6;->U(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)Lcom/google/common/collect/y6;

    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Lcom/google/firebase/analytics/connector/internal/d;->a:Lcom/google/common/collect/y6;

    .line 41
    const-string v6, "_ui"

    .line 43
    const-string v7, "_cd"

    .line 45
    const-string v1, "_e"

    .line 47
    const-string v2, "_f"

    .line 49
    const-string v3, "_iap"

    .line 51
    const-string v4, "_s"

    .line 53
    const-string v5, "_au"

    .line 55
    invoke-static/range {v1 .. v7}, Lcom/google/common/collect/k6;->U(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Lcom/google/firebase/analytics/connector/internal/d;->b:Lcom/google/common/collect/k6;

    .line 61
    const-string v0, "app"

    .line 63
    const-string v1, "am"

    .line 65
    const-string v2, "auto"

    .line 67
    invoke-static {v2, v0, v1}, Lcom/google/common/collect/k6;->O(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 70
    move-result-object v0

    .line 71
    sput-object v0, Lcom/google/firebase/analytics/connector/internal/d;->c:Lcom/google/common/collect/k6;

    .line 73
    const-string v0, "_r"

    .line 75
    const-string v1, "_dbg"

    .line 77
    invoke-static {v0, v1}, Lcom/google/common/collect/k6;->M(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 80
    move-result-object v0

    .line 81
    sput-object v0, Lcom/google/firebase/analytics/connector/internal/d;->d:Lcom/google/common/collect/k6;

    .line 83
    new-instance v0, Lcom/google/common/collect/k6$a;

    .line 85
    invoke-direct {v0}, Lcom/google/common/collect/k6$a;-><init>()V

    .line 88
    sget-object v1, Lcom/google/android/gms/measurement/internal/zzjh;->zza:[Ljava/lang/String;

    .line 90
    invoke-virtual {v0, v1}, Lcom/google/common/collect/k6$a;->k([Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    .line 93
    sget-object v1, Lcom/google/android/gms/measurement/internal/zzjh;->zzb:[Ljava/lang/String;

    .line 95
    invoke-virtual {v0, v1}, Lcom/google/common/collect/k6$a;->k([Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    .line 98
    invoke-virtual {v0}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    .line 101
    move-result-object v0

    .line 102
    sput-object v0, Lcom/google/firebase/analytics/connector/internal/d;->e:Lcom/google/common/collect/k6;

    .line 104
    const-string v0, "^_ltv_[A-Z]{3}$"

    .line 106
    const-string v1, "^_cc[1-5]{1}$"

    .line 108
    invoke-static {v0, v1}, Lcom/google/common/collect/k6;->M(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 111
    move-result-object v0

    .line 112
    sput-object v0, Lcom/google/firebase/analytics/connector/internal/d;->f:Lcom/google/common/collect/k6;

    .line 114
    return-void
.end method

.method public static a(Lcom/google/firebase/analytics/connector/a$c;)Landroid/os/Bundle;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 6
    iget-object v1, p0, Lcom/google/firebase/analytics/connector/a$c;->a:Ljava/lang/String;

    .line 8
    if-eqz v1, :cond_0

    .line 10
    const-string v2, "origin"

    .line 12
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    :cond_0
    iget-object v1, p0, Lcom/google/firebase/analytics/connector/a$c;->b:Ljava/lang/String;

    .line 17
    if-eqz v1, :cond_1

    .line 19
    const-string v2, "name"

    .line 21
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    :cond_1
    iget-object v1, p0, Lcom/google/firebase/analytics/connector/a$c;->c:Ljava/lang/Object;

    .line 26
    if-eqz v1, :cond_2

    .line 28
    invoke-static {v0, v1}, Lcom/google/android/gms/measurement/internal/zziz;->zza(Landroid/os/Bundle;Ljava/lang/Object;)V

    .line 31
    :cond_2
    iget-object v1, p0, Lcom/google/firebase/analytics/connector/a$c;->d:Ljava/lang/String;

    .line 33
    if-eqz v1, :cond_3

    .line 35
    const-string v2, "trigger_event_name"

    .line 37
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    :cond_3
    const-string v1, "trigger_timeout"

    .line 42
    iget-wide v2, p0, Lcom/google/firebase/analytics/connector/a$c;->e:J

    .line 44
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 47
    iget-object v1, p0, Lcom/google/firebase/analytics/connector/a$c;->f:Ljava/lang/String;

    .line 49
    if-eqz v1, :cond_4

    .line 51
    const-string v2, "timed_out_event_name"

    .line 53
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    :cond_4
    iget-object v1, p0, Lcom/google/firebase/analytics/connector/a$c;->g:Landroid/os/Bundle;

    .line 58
    if-eqz v1, :cond_5

    .line 60
    const-string v2, "timed_out_event_params"

    .line 62
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 65
    :cond_5
    iget-object v1, p0, Lcom/google/firebase/analytics/connector/a$c;->h:Ljava/lang/String;

    .line 67
    if-eqz v1, :cond_6

    .line 69
    const-string v2, "triggered_event_name"

    .line 71
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    :cond_6
    iget-object v1, p0, Lcom/google/firebase/analytics/connector/a$c;->i:Landroid/os/Bundle;

    .line 76
    if-eqz v1, :cond_7

    .line 78
    const-string v2, "triggered_event_params"

    .line 80
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 83
    :cond_7
    const-string v1, "time_to_live"

    .line 85
    iget-wide v2, p0, Lcom/google/firebase/analytics/connector/a$c;->j:J

    .line 87
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 90
    iget-object v1, p0, Lcom/google/firebase/analytics/connector/a$c;->k:Ljava/lang/String;

    .line 92
    if-eqz v1, :cond_8

    .line 94
    const-string v2, "expired_event_name"

    .line 96
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 99
    :cond_8
    iget-object v1, p0, Lcom/google/firebase/analytics/connector/a$c;->l:Landroid/os/Bundle;

    .line 101
    if-eqz v1, :cond_9

    .line 103
    const-string v2, "expired_event_params"

    .line 105
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 108
    :cond_9
    const-string v1, "creation_timestamp"

    .line 110
    iget-wide v2, p0, Lcom/google/firebase/analytics/connector/a$c;->m:J

    .line 112
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 115
    const-string v1, "active"

    .line 117
    iget-boolean v2, p0, Lcom/google/firebase/analytics/connector/a$c;->n:Z

    .line 119
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 122
    const-string v1, "triggered_timestamp"

    .line 124
    iget-wide v2, p0, Lcom/google/firebase/analytics/connector/a$c;->o:J

    .line 126
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 129
    return-object v0
.end method

.method public static b(Landroid/os/Bundle;)Lcom/google/firebase/analytics/connector/a$c;
    .locals 10

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/gms/common/internal/Preconditions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    new-instance v0, Lcom/google/firebase/analytics/connector/a$c;

    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    const-string v1, "origin"

    .line 11
    const-class v2, Ljava/lang/String;

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static {p0, v1, v2, v3}, Lcom/google/android/gms/measurement/internal/zziz;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/lang/String;

    .line 20
    invoke-static {v1}, Lcom/google/android/gms/common/internal/Preconditions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/lang/String;

    .line 26
    iput-object v1, v0, Lcom/google/firebase/analytics/connector/a$c;->a:Ljava/lang/String;

    .line 28
    const-string v1, "name"

    .line 30
    invoke-static {p0, v1, v2, v3}, Lcom/google/android/gms/measurement/internal/zziz;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Ljava/lang/String;

    .line 36
    invoke-static {v1}, Lcom/google/android/gms/common/internal/Preconditions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Ljava/lang/String;

    .line 42
    iput-object v1, v0, Lcom/google/firebase/analytics/connector/a$c;->b:Ljava/lang/String;

    .line 44
    const-string v1, "value"

    .line 46
    const-class v4, Ljava/lang/Object;

    .line 48
    invoke-static {p0, v1, v4, v3}, Lcom/google/android/gms/measurement/internal/zziz;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    move-result-object v1

    .line 52
    iput-object v1, v0, Lcom/google/firebase/analytics/connector/a$c;->c:Ljava/lang/Object;

    .line 54
    const-string v1, "trigger_event_name"

    .line 56
    invoke-static {p0, v1, v2, v3}, Lcom/google/android/gms/measurement/internal/zziz;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Ljava/lang/String;

    .line 62
    iput-object v1, v0, Lcom/google/firebase/analytics/connector/a$c;->d:Ljava/lang/String;

    .line 64
    const-wide/16 v4, 0x0

    .line 66
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 69
    move-result-object v1

    .line 70
    const-string v6, "trigger_timeout"

    .line 72
    const-class v7, Ljava/lang/Long;

    .line 74
    invoke-static {p0, v6, v7, v1}, Lcom/google/android/gms/measurement/internal/zziz;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    move-result-object v1

    .line 78
    check-cast v1, Ljava/lang/Long;

    .line 80
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 83
    move-result-wide v8

    .line 84
    iput-wide v8, v0, Lcom/google/firebase/analytics/connector/a$c;->e:J

    .line 86
    const-string v1, "timed_out_event_name"

    .line 88
    invoke-static {p0, v1, v2, v3}, Lcom/google/android/gms/measurement/internal/zziz;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    move-result-object v1

    .line 92
    check-cast v1, Ljava/lang/String;

    .line 94
    iput-object v1, v0, Lcom/google/firebase/analytics/connector/a$c;->f:Ljava/lang/String;

    .line 96
    const-string v1, "timed_out_event_params"

    .line 98
    const-class v6, Landroid/os/Bundle;

    .line 100
    invoke-static {p0, v1, v6, v3}, Lcom/google/android/gms/measurement/internal/zziz;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    move-result-object v1

    .line 104
    check-cast v1, Landroid/os/Bundle;

    .line 106
    iput-object v1, v0, Lcom/google/firebase/analytics/connector/a$c;->g:Landroid/os/Bundle;

    .line 108
    const-string v1, "triggered_event_name"

    .line 110
    invoke-static {p0, v1, v2, v3}, Lcom/google/android/gms/measurement/internal/zziz;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    move-result-object v1

    .line 114
    check-cast v1, Ljava/lang/String;

    .line 116
    iput-object v1, v0, Lcom/google/firebase/analytics/connector/a$c;->h:Ljava/lang/String;

    .line 118
    const-string v1, "triggered_event_params"

    .line 120
    invoke-static {p0, v1, v6, v3}, Lcom/google/android/gms/measurement/internal/zziz;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    move-result-object v1

    .line 124
    check-cast v1, Landroid/os/Bundle;

    .line 126
    iput-object v1, v0, Lcom/google/firebase/analytics/connector/a$c;->i:Landroid/os/Bundle;

    .line 128
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 131
    move-result-object v1

    .line 132
    const-string v8, "time_to_live"

    .line 134
    invoke-static {p0, v8, v7, v1}, Lcom/google/android/gms/measurement/internal/zziz;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    move-result-object v1

    .line 138
    check-cast v1, Ljava/lang/Long;

    .line 140
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 143
    move-result-wide v8

    .line 144
    iput-wide v8, v0, Lcom/google/firebase/analytics/connector/a$c;->j:J

    .line 146
    const-string v1, "expired_event_name"

    .line 148
    invoke-static {p0, v1, v2, v3}, Lcom/google/android/gms/measurement/internal/zziz;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    move-result-object v1

    .line 152
    check-cast v1, Ljava/lang/String;

    .line 154
    iput-object v1, v0, Lcom/google/firebase/analytics/connector/a$c;->k:Ljava/lang/String;

    .line 156
    const-string v1, "expired_event_params"

    .line 158
    invoke-static {p0, v1, v6, v3}, Lcom/google/android/gms/measurement/internal/zziz;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    move-result-object v1

    .line 162
    check-cast v1, Landroid/os/Bundle;

    .line 164
    iput-object v1, v0, Lcom/google/firebase/analytics/connector/a$c;->l:Landroid/os/Bundle;

    .line 166
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 168
    const-string v2, "active"

    .line 170
    const-class v3, Ljava/lang/Boolean;

    .line 172
    invoke-static {p0, v2, v3, v1}, Lcom/google/android/gms/measurement/internal/zziz;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    move-result-object v1

    .line 176
    check-cast v1, Ljava/lang/Boolean;

    .line 178
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 181
    move-result v1

    .line 182
    iput-boolean v1, v0, Lcom/google/firebase/analytics/connector/a$c;->n:Z

    .line 184
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 187
    move-result-object v1

    .line 188
    const-string v2, "creation_timestamp"

    .line 190
    invoke-static {p0, v2, v7, v1}, Lcom/google/android/gms/measurement/internal/zziz;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 193
    move-result-object v1

    .line 194
    check-cast v1, Ljava/lang/Long;

    .line 196
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 199
    move-result-wide v1

    .line 200
    iput-wide v1, v0, Lcom/google/firebase/analytics/connector/a$c;->m:J

    .line 202
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 205
    move-result-object v1

    .line 206
    const-string v2, "triggered_timestamp"

    .line 208
    invoke-static {p0, v2, v7, v1}, Lcom/google/android/gms/measurement/internal/zziz;->zza(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 211
    move-result-object p0

    .line 212
    check-cast p0, Ljava/lang/Long;

    .line 214
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 217
    move-result-wide v1

    .line 218
    iput-wide v1, v0, Lcom/google/firebase/analytics/connector/a$c;->o:J

    .line 220
    return-object v0
.end method

.method public static c(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/gms/measurement/internal/zzjf;->zza(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-object v0

    .line 8
    :cond_0
    return-object p0
.end method

.method public static d(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 2

    .prologue
    .line 1
    const-string v0, "clx"

    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 9
    const-string p0, "_ae"

    .line 11
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 17
    const-string p0, "_r"

    .line 19
    const-wide/16 v0, 0x1

    .line 21
    invoke-virtual {p2, p0, v0, v1}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 24
    :cond_0
    return-void
.end method

.method public static e(Ljava/lang/String;Landroid/os/Bundle;)Z
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lcom/google/firebase/analytics/connector/internal/d;->b:Lcom/google/common/collect/k6;

    .line 3
    invoke-virtual {v0, p0}, Lcom/google/common/collect/k6;->contains(Ljava/lang/Object;)Z

    .line 6
    move-result p0

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p0, :cond_0

    .line 10
    return v0

    .line 11
    :cond_0
    if-eqz p1, :cond_2

    .line 13
    sget-object p0, Lcom/google/firebase/analytics/connector/internal/d;->d:Lcom/google/common/collect/k6;

    .line 15
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 18
    move-result v1

    .line 19
    move v2, v0

    .line 20
    :cond_1
    if-ge v2, v1, :cond_2

    .line 22
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v3

    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 28
    check-cast v3, Ljava/lang/String;

    .line 30
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_1

    .line 36
    return v0

    .line 37
    :cond_2
    const/4 p0, 0x1

    .line 38
    return p0
.end method

.method public static f(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 5

    .prologue
    .line 1
    const-string v0, "_ce1"

    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    const-string v1, "fcm"

    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, 0x0

    .line 11
    if-nez v0, :cond_7

    .line 13
    const-string v0, "_ce2"

    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    const-string v0, "_ln"

    .line 24
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_3

    .line 30
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_2

    .line 36
    const-string p1, "fiam"

    .line 38
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    move-result p0

    .line 42
    if-eqz p0, :cond_1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    return v3

    .line 46
    :cond_2
    :goto_0
    return v2

    .line 47
    :cond_3
    sget-object p0, Lcom/google/firebase/analytics/connector/internal/d;->e:Lcom/google/common/collect/k6;

    .line 49
    invoke-virtual {p0, p1}, Lcom/google/common/collect/k6;->contains(Ljava/lang/Object;)Z

    .line 52
    move-result p0

    .line 53
    if-eqz p0, :cond_4

    .line 55
    return v3

    .line 56
    :cond_4
    sget-object p0, Lcom/google/firebase/analytics/connector/internal/d;->f:Lcom/google/common/collect/k6;

    .line 58
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 61
    move-result v0

    .line 62
    move v1, v3

    .line 63
    :cond_5
    if-ge v1, v0, :cond_6

    .line 65
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 68
    move-result-object v4

    .line 69
    add-int/lit8 v1, v1, 0x1

    .line 71
    check-cast v4, Ljava/lang/String;

    .line 73
    invoke-virtual {p1, v4}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 76
    move-result v4

    .line 77
    if-eqz v4, :cond_5

    .line 79
    return v3

    .line 80
    :cond_6
    return v2

    .line 81
    :cond_7
    :goto_1
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    move-result p1

    .line 85
    if-nez p1, :cond_9

    .line 87
    const-string p1, "frc"

    .line 89
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    move-result p0

    .line 93
    if-eqz p0, :cond_8

    .line 95
    goto :goto_2

    .line 96
    :cond_8
    return v3

    .line 97
    :cond_9
    :goto_2
    return v2
.end method

.method public static g(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/gms/measurement/internal/zzjf;->zzb(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-object v0

    .line 8
    :cond_0
    return-object p0
.end method

.method public static h(Lcom/google/firebase/analytics/connector/a$c;)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    iget-object v1, p0, Lcom/google/firebase/analytics/connector/a$c;->a:Ljava/lang/String;

    .line 7
    if-eqz v1, :cond_b

    .line 9
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_1

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    iget-object v2, p0, Lcom/google/firebase/analytics/connector/a$c;->c:Ljava/lang/Object;

    .line 18
    if-eqz v2, :cond_2

    .line 20
    invoke-static {v2}, Lcom/google/android/gms/measurement/internal/zzle;->zza(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    move-result-object v2

    .line 24
    if-nez v2, :cond_2

    .line 26
    return v0

    .line 27
    :cond_2
    invoke-static {v1}, Lcom/google/firebase/analytics/connector/internal/d;->m(Ljava/lang/String;)Z

    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_3

    .line 33
    return v0

    .line 34
    :cond_3
    iget-object v2, p0, Lcom/google/firebase/analytics/connector/a$c;->b:Ljava/lang/String;

    .line 36
    invoke-static {v1, v2}, Lcom/google/firebase/analytics/connector/internal/d;->f(Ljava/lang/String;Ljava/lang/String;)Z

    .line 39
    move-result v2

    .line 40
    if-nez v2, :cond_4

    .line 42
    return v0

    .line 43
    :cond_4
    iget-object v2, p0, Lcom/google/firebase/analytics/connector/a$c;->k:Ljava/lang/String;

    .line 45
    if-eqz v2, :cond_6

    .line 47
    iget-object v3, p0, Lcom/google/firebase/analytics/connector/a$c;->l:Landroid/os/Bundle;

    .line 49
    invoke-static {v2, v3}, Lcom/google/firebase/analytics/connector/internal/d;->e(Ljava/lang/String;Landroid/os/Bundle;)Z

    .line 52
    move-result v2

    .line 53
    if-nez v2, :cond_5

    .line 55
    return v0

    .line 56
    :cond_5
    iget-object v2, p0, Lcom/google/firebase/analytics/connector/a$c;->k:Ljava/lang/String;

    .line 58
    iget-object v3, p0, Lcom/google/firebase/analytics/connector/a$c;->l:Landroid/os/Bundle;

    .line 60
    invoke-static {v1, v2, v3}, Lcom/google/firebase/analytics/connector/internal/d;->i(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Z

    .line 63
    move-result v2

    .line 64
    if-nez v2, :cond_6

    .line 66
    return v0

    .line 67
    :cond_6
    iget-object v2, p0, Lcom/google/firebase/analytics/connector/a$c;->h:Ljava/lang/String;

    .line 69
    if-eqz v2, :cond_8

    .line 71
    iget-object v3, p0, Lcom/google/firebase/analytics/connector/a$c;->i:Landroid/os/Bundle;

    .line 73
    invoke-static {v2, v3}, Lcom/google/firebase/analytics/connector/internal/d;->e(Ljava/lang/String;Landroid/os/Bundle;)Z

    .line 76
    move-result v2

    .line 77
    if-nez v2, :cond_7

    .line 79
    return v0

    .line 80
    :cond_7
    iget-object v2, p0, Lcom/google/firebase/analytics/connector/a$c;->h:Ljava/lang/String;

    .line 82
    iget-object v3, p0, Lcom/google/firebase/analytics/connector/a$c;->i:Landroid/os/Bundle;

    .line 84
    invoke-static {v1, v2, v3}, Lcom/google/firebase/analytics/connector/internal/d;->i(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Z

    .line 87
    move-result v2

    .line 88
    if-nez v2, :cond_8

    .line 90
    return v0

    .line 91
    :cond_8
    iget-object v2, p0, Lcom/google/firebase/analytics/connector/a$c;->f:Ljava/lang/String;

    .line 93
    if-eqz v2, :cond_a

    .line 95
    iget-object v3, p0, Lcom/google/firebase/analytics/connector/a$c;->g:Landroid/os/Bundle;

    .line 97
    invoke-static {v2, v3}, Lcom/google/firebase/analytics/connector/internal/d;->e(Ljava/lang/String;Landroid/os/Bundle;)Z

    .line 100
    move-result v2

    .line 101
    if-nez v2, :cond_9

    .line 103
    return v0

    .line 104
    :cond_9
    iget-object v2, p0, Lcom/google/firebase/analytics/connector/a$c;->f:Ljava/lang/String;

    .line 106
    iget-object p0, p0, Lcom/google/firebase/analytics/connector/a$c;->g:Landroid/os/Bundle;

    .line 108
    invoke-static {v1, v2, p0}, Lcom/google/firebase/analytics/connector/internal/d;->i(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Z

    .line 111
    move-result p0

    .line 112
    if-nez p0, :cond_a

    .line 114
    return v0

    .line 115
    :cond_a
    const/4 p0, 0x1

    .line 116
    return p0

    .line 117
    :cond_b
    :goto_0
    return v0
.end method

.method public static i(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Z
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "_cmp"

    .line 4
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 7
    move-result p1

    .line 8
    const/4 v1, 0x1

    .line 9
    if-nez p1, :cond_0

    .line 11
    return v1

    .line 12
    :cond_0
    invoke-static {p0}, Lcom/google/firebase/analytics/connector/internal/d;->m(Ljava/lang/String;)Z

    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_1

    .line 18
    return v0

    .line 19
    :cond_1
    if-nez p2, :cond_2

    .line 21
    return v0

    .line 22
    :cond_2
    sget-object p1, Lcom/google/firebase/analytics/connector/internal/d;->d:Lcom/google/common/collect/k6;

    .line 24
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    .line 27
    move-result v2

    .line 28
    move v3, v0

    .line 29
    :cond_3
    if-ge v3, v2, :cond_4

    .line 31
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object v4

    .line 35
    add-int/2addr v3, v1

    .line 36
    check-cast v4, Ljava/lang/String;

    .line 38
    invoke-virtual {p2, v4}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 41
    move-result v4

    .line 42
    if-eqz v4, :cond_3

    .line 44
    return v0

    .line 45
    :cond_4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    const-string p1, "_cis"

    .line 50
    const/4 v2, -0x1

    .line 51
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 54
    move-result v3

    .line 55
    sparse-switch v3, :sswitch_data_0

    .line 58
    goto :goto_0

    .line 59
    :sswitch_0
    const-string v3, "fiam"

    .line 61
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    move-result p0

    .line 65
    if-nez p0, :cond_5

    .line 67
    goto :goto_0

    .line 68
    :cond_5
    const/4 v2, 0x2

    .line 69
    goto :goto_0

    .line 70
    :sswitch_1
    const-string v3, "fdl"

    .line 72
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    move-result p0

    .line 76
    if-nez p0, :cond_6

    .line 78
    goto :goto_0

    .line 79
    :cond_6
    move v2, v1

    .line 80
    goto :goto_0

    .line 81
    :sswitch_2
    const-string v3, "fcm"

    .line 83
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    move-result p0

    .line 87
    if-nez p0, :cond_7

    .line 89
    goto :goto_0

    .line 90
    :cond_7
    move v2, v0

    .line 91
    :goto_0
    packed-switch v2, :pswitch_data_0

    .line 94
    return v0

    .line 95
    :pswitch_0
    const-string p0, "fiam_integration"

    .line 97
    invoke-virtual {p2, p1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 100
    return v1

    .line 101
    :pswitch_1
    const-string p0, "fdl_integration"

    .line 103
    invoke-virtual {p2, p1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    return v1

    .line 107
    :pswitch_2
    const-string p0, "fcm_integration"

    .line 109
    invoke-virtual {p2, p1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 112
    return v1

    .line 55
    :sswitch_data_0
    .sparse-switch
        0x18b50 -> :sswitch_2
        0x18b6e -> :sswitch_1
        0x2ff42f -> :sswitch_0
    .end sparse-switch

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static j(Ljava/lang/String;)Z
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_1

    .line 11
    return v0

    .line 12
    :cond_1
    invoke-virtual {p0, v0}, Ljava/lang/String;->codePointAt(I)I

    .line 15
    move-result v1

    .line 16
    invoke-static {v1}, Ljava/lang/Character;->isLetter(I)Z

    .line 19
    move-result v2

    .line 20
    const/16 v3, 0x5f

    .line 22
    if-nez v2, :cond_2

    .line 24
    if-eq v1, v3, :cond_2

    .line 26
    return v0

    .line 27
    :cond_2
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 30
    move-result v2

    .line 31
    invoke-static {v1}, Ljava/lang/Character;->charCount(I)I

    .line 34
    move-result v1

    .line 35
    :goto_0
    if-ge v1, v2, :cond_4

    .line 37
    invoke-virtual {p0, v1}, Ljava/lang/String;->codePointAt(I)I

    .line 40
    move-result v4

    .line 41
    if-eq v4, v3, :cond_3

    .line 43
    invoke-static {v4}, Ljava/lang/Character;->isLetterOrDigit(I)Z

    .line 46
    move-result v5

    .line 47
    if-nez v5, :cond_3

    .line 49
    return v0

    .line 50
    :cond_3
    invoke-static {v4}, Ljava/lang/Character;->charCount(I)I

    .line 53
    move-result v4

    .line 54
    add-int/2addr v1, v4

    .line 55
    goto :goto_0

    .line 56
    :cond_4
    const/4 p0, 0x1

    .line 57
    return p0
.end method

.method public static k(Ljava/lang/String;)Z
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_1

    .line 11
    return v0

    .line 12
    :cond_1
    invoke-virtual {p0, v0}, Ljava/lang/String;->codePointAt(I)I

    .line 15
    move-result v1

    .line 16
    invoke-static {v1}, Ljava/lang/Character;->isLetter(I)Z

    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_2

    .line 22
    return v0

    .line 23
    :cond_2
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 26
    move-result v2

    .line 27
    invoke-static {v1}, Ljava/lang/Character;->charCount(I)I

    .line 30
    move-result v1

    .line 31
    :goto_0
    if-ge v1, v2, :cond_4

    .line 33
    invoke-virtual {p0, v1}, Ljava/lang/String;->codePointAt(I)I

    .line 36
    move-result v3

    .line 37
    const/16 v4, 0x5f

    .line 39
    if-eq v3, v4, :cond_3

    .line 41
    invoke-static {v3}, Ljava/lang/Character;->isLetterOrDigit(I)Z

    .line 44
    move-result v4

    .line 45
    if-nez v4, :cond_3

    .line 47
    return v0

    .line 48
    :cond_3
    invoke-static {v3}, Ljava/lang/Character;->charCount(I)I

    .line 51
    move-result v3

    .line 52
    add-int/2addr v1, v3

    .line 53
    goto :goto_0

    .line 54
    :cond_4
    const/4 p0, 0x1

    .line 55
    return p0
.end method

.method public static l(Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/firebase/analytics/connector/internal/d;->a:Lcom/google/common/collect/y6;

    .line 3
    invoke-virtual {v0, p0}, Lcom/google/common/collect/g6;->contains(Ljava/lang/Object;)Z

    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_0

    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public static m(Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/firebase/analytics/connector/internal/d;->c:Lcom/google/common/collect/k6;

    .line 3
    invoke-virtual {v0, p0}, Lcom/google/common/collect/k6;->contains(Ljava/lang/Object;)Z

    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_0

    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method
