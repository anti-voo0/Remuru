.class Lcom/google/firebase/crashlytics/internal/settings/g;
.super Ljava/lang/Object;
.source "SettingsJsonConstants.java"


# static fields
.field static final a:Ljava/lang/String;

.field static final b:Ljava/lang/String;

.field static final c:Ljava/lang/String;

.field static final d:Ljava/lang/String;

.field static final e:Ljava/lang/String;

.field static final f:Ljava/lang/String;

.field static final g:Ljava/lang/String;

.field static final h:Ljava/lang/String;

.field static final i:I = 0x0

.field static final j:Ljava/lang/String;

.field static final k:Ljava/lang/String;

.field static final l:Ljava/lang/String;

.field static final m:Z = true

.field static final n:Z = false

.field static final o:Z = false

.field static final p:Ljava/lang/String;

.field static final q:Ljava/lang/String;

.field static final r:Ljava/lang/String;

.field static final s:I = 0xe10

.field static final t:I = 0x8

.field static final u:I = 0x4

.field static final v:D = 10.0

.field static final w:D = 1.2

.field static final x:I = 0x3c


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "expires_at"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/g;->a:Ljava/lang/String;

    const-string v0, "session"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/g;->b:Ljava/lang/String;

    const-string v0, "settings_version"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/g;->c:Ljava/lang/String;

    const-string v0, "features"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/g;->d:Ljava/lang/String;

    const-string v0, "cache_duration"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/g;->e:Ljava/lang/String;

    const-string v0, "on_demand_upload_rate_per_minute"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/g;->f:Ljava/lang/String;

    const-string v0, "on_demand_backoff_base"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/g;->g:Ljava/lang/String;

    const-string v0, "on_demand_backoff_step_duration_seconds"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/g;->h:Ljava/lang/String;

    const-string v0, "collect_reports"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/g;->j:Ljava/lang/String;

    const-string v0, "collect_anrs"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/g;->k:Ljava/lang/String;

    const-string v0, "collect_build_ids"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/g;->l:Ljava/lang/String;

    const-string v0, "status"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/g;->p:Ljava/lang/String;

    const-string v0, "max_custom_exception_events"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/g;->q:Ljava/lang/String;

    const-string v0, "max_complete_sessions_count"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/g;->r:Ljava/lang/String;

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
