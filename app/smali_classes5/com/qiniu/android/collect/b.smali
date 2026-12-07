.class public Lcom/qiniu/android/collect/b;
.super Ljava/lang/Object;
.source "ReportItem.java"


# static fields
.field public static final A:Ljava/lang/String;

.field public static final A0:Ljava/lang/String;

.field public static final B:Ljava/lang/String;

.field public static final B0:Ljava/lang/String;

.field public static final C:Ljava/lang/String;

.field public static final C0:Ljava/lang/String;

.field public static final D:Ljava/lang/String;

.field public static final D0:Ljava/lang/String;

.field public static final E:Ljava/lang/String;

.field public static final E0:Ljava/lang/String;

.field public static final F:Ljava/lang/String;

.field public static final F0:Ljava/lang/String;

.field public static final G:Ljava/lang/String;

.field public static final G0:Ljava/lang/String;

.field public static final H:Ljava/lang/String;

.field public static final H0:Ljava/lang/String;

.field public static final I:Ljava/lang/String;

.field public static final I0:Ljava/lang/String;

.field public static final J:Ljava/lang/String;

.field public static final J0:Ljava/lang/String;

.field public static final K:Ljava/lang/String;

.field public static final K0:Ljava/lang/String;

.field public static final L:Ljava/lang/String;

.field public static final M:Ljava/lang/String;

.field public static final N:Ljava/lang/String;

.field public static final O:Ljava/lang/String;

.field public static final P:Ljava/lang/String;

.field public static final Q:Ljava/lang/String;

.field public static final R:Ljava/lang/String;

.field public static final S:Ljava/lang/String;

.field public static final T:Ljava/lang/String;

.field public static final U:Ljava/lang/String;

.field public static final V:Ljava/lang/String;

.field public static final W:Ljava/lang/String;

.field public static final X:Ljava/lang/String;

.field public static final Y:Ljava/lang/String;

.field public static final Z:Ljava/lang/String;

.field public static final a0:Ljava/lang/String;

.field public static final b:Ljava/lang/String;

.field public static final b0:Ljava/lang/String;

.field public static final c:Ljava/lang/String;

.field public static final c0:Ljava/lang/String;

.field public static final d:Ljava/lang/String;

.field public static final d0:Ljava/lang/String;

.field public static final e:Ljava/lang/String;

.field public static final e0:Ljava/lang/String;

.field public static final f:Ljava/lang/String;

.field public static final f0:Ljava/lang/String;

.field public static final g:Ljava/lang/String;

.field public static final g0:Ljava/lang/String;

.field public static final h:Ljava/lang/String;

.field public static final h0:Ljava/lang/String;

.field public static final i:Ljava/lang/String;

.field public static final i0:Ljava/lang/String;

.field public static final j:Ljava/lang/String;

.field public static final j0:Ljava/lang/String;

.field public static final k:Ljava/lang/String;

.field public static final k0:Ljava/lang/String;

.field public static final l:Ljava/lang/String;

.field public static final l0:Ljava/lang/String;

.field public static final m:Ljava/lang/String;

.field public static final m0:Ljava/lang/String;

.field public static final n:Ljava/lang/String;

.field public static final n0:Ljava/lang/String;

.field public static final o:Ljava/lang/String;

.field public static final o0:Ljava/lang/String;

.field public static final p:Ljava/lang/String;

.field public static final p0:Ljava/lang/String;

.field public static final q:Ljava/lang/String;

.field public static final q0:Ljava/lang/String;

.field public static final r:Ljava/lang/String;

.field public static final r0:Ljava/lang/String;

.field public static final s:Ljava/lang/String;

.field public static final s0:Ljava/lang/String;

.field public static final t:Ljava/lang/String;

.field public static final t0:Ljava/lang/String;

.field public static final u:Ljava/lang/String;

.field public static final u0:Ljava/lang/String;

.field public static final v:Ljava/lang/String;

.field public static final v0:Ljava/lang/String;

.field public static final w:Ljava/lang/String;

.field public static final w0:Ljava/lang/String;

.field public static final x:Ljava/lang/String;

.field public static final x0:Ljava/lang/String;

.field public static final y:Ljava/lang/String;

.field public static final y0:Ljava/lang/String;

.field public static final z:Ljava/lang/String;

.field public static final z0:Ljava/lang/String;


# instance fields
.field private a:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "sdk_version"

    sput-object v0, Lcom/qiniu/android/collect/b;->n0:Ljava/lang/String;

    const-string v0, "client_time"

    sput-object v0, Lcom/qiniu/android/collect/b;->j0:Ljava/lang/String;

    const-string v0, "sdk_version"

    sput-object v0, Lcom/qiniu/android/collect/b;->I0:Ljava/lang/String;

    const-string v0, "file_size"

    sput-object v0, Lcom/qiniu/android/collect/b;->f0:Ljava/lang/String;

    const-string v0, "error_description"

    sput-object v0, Lcom/qiniu/android/collect/b;->E0:Ljava/lang/String;

    const-string v0, "current_region_id"

    sput-object v0, Lcom/qiniu/android/collect/b;->b0:Ljava/lang/String;

    const-string v0, "file_size"

    sput-object v0, Lcom/qiniu/android/collect/b;->A0:Ljava/lang/String;

    const-string v0, "total_elapsed_time"

    sput-object v0, Lcom/qiniu/android/collect/b;->w0:Ljava/lang/String;

    const-string v0, "up_time"

    sput-object v0, Lcom/qiniu/android/collect/b;->s0:Ljava/lang/String;

    const-string v0, "perceptive_speed"

    sput-object v0, Lcom/qiniu/android/collect/b;->o0:Ljava/lang/String;

    const-string v0, "os_name"

    sput-object v0, Lcom/qiniu/android/collect/b;->k0:Ljava/lang/String;

    const-string v0, "perceptive_speed"

    sput-object v0, Lcom/qiniu/android/collect/b;->J0:Ljava/lang/String;

    const-string v0, "pid"

    sput-object v0, Lcom/qiniu/android/collect/b;->g0:Ljava/lang/String;

    const-string v0, "os_name"

    sput-object v0, Lcom/qiniu/android/collect/b;->F0:Ljava/lang/String;

    const-string v0, "total_elapsed_time"

    sput-object v0, Lcom/qiniu/android/collect/b;->c0:Ljava/lang/String;

    const-string v0, "bytes_sent"

    sput-object v0, Lcom/qiniu/android/collect/b;->B0:Ljava/lang/String;

    const-string v0, "uc_query_elapsed_time"

    sput-object v0, Lcom/qiniu/android/collect/b;->x0:Ljava/lang/String;

    const-string v0, "result"

    sput-object v0, Lcom/qiniu/android/collect/b;->t0:Ljava/lang/String;

    const-string v0, "hijacking"

    sput-object v0, Lcom/qiniu/android/collect/b;->p0:Ljava/lang/String;

    const-string v0, "target_region_id"

    sput-object v0, Lcom/qiniu/android/collect/b;->A:Ljava/lang/String;

    const-string v0, "current_region_id"

    sput-object v0, Lcom/qiniu/android/collect/b;->B:Ljava/lang/String;

    const-string v0, "error_type"

    sput-object v0, Lcom/qiniu/android/collect/b;->C:Ljava/lang/String;

    const-string v0, "error_description"

    sput-object v0, Lcom/qiniu/android/collect/b;->D:Ljava/lang/String;

    const-string v0, "os_version"

    sput-object v0, Lcom/qiniu/android/collect/b;->l0:Ljava/lang/String;

    const-string v0, "up_type"

    sput-object v0, Lcom/qiniu/android/collect/b;->E:Ljava/lang/String;

    const-string v0, "hijacking"

    sput-object v0, Lcom/qiniu/android/collect/b;->K0:Ljava/lang/String;

    const-string v0, "os_name"

    sput-object v0, Lcom/qiniu/android/collect/b;->F:Ljava/lang/String;

    const-string v0, "os_version"

    sput-object v0, Lcom/qiniu/android/collect/b;->G:Ljava/lang/String;

    const-string v0, "sdk_name"

    sput-object v0, Lcom/qiniu/android/collect/b;->H:Ljava/lang/String;

    const-string v0, "tid"

    sput-object v0, Lcom/qiniu/android/collect/b;->h0:Ljava/lang/String;

    const-string v0, "os_version"

    sput-object v0, Lcom/qiniu/android/collect/b;->G0:Ljava/lang/String;

    const-string v0, "sdk_version"

    sput-object v0, Lcom/qiniu/android/collect/b;->I:Ljava/lang/String;

    const-string v0, "client_time"

    sput-object v0, Lcom/qiniu/android/collect/b;->J:Ljava/lang/String;

    const-string v0, "http_client"

    sput-object v0, Lcom/qiniu/android/collect/b;->K:Ljava/lang/String;

    const-string v0, "http_client_version"

    sput-object v0, Lcom/qiniu/android/collect/b;->L:Ljava/lang/String;

    const-string v0, "bytes_sent"

    sput-object v0, Lcom/qiniu/android/collect/b;->d0:Ljava/lang/String;

    const-string v0, "cloud_type"

    sput-object v0, Lcom/qiniu/android/collect/b;->C0:Ljava/lang/String;

    const-string v0, "network_type"

    sput-object v0, Lcom/qiniu/android/collect/b;->M:Ljava/lang/String;

    const-string v0, "signal_strength"

    sput-object v0, Lcom/qiniu/android/collect/b;->N:Ljava/lang/String;

    const-string v0, "prefetched_dns_source"

    sput-object v0, Lcom/qiniu/android/collect/b;->O:Ljava/lang/String;

    const-string v0, "dns_source"

    sput-object v0, Lcom/qiniu/android/collect/b;->P:Ljava/lang/String;

    const-string v0, "dns_error_message"

    sput-object v0, Lcom/qiniu/android/collect/b;->Q:Ljava/lang/String;

    const-string v0, "hijacking"

    sput-object v0, Lcom/qiniu/android/collect/b;->R:Ljava/lang/String;

    const-string v0, "prefetched_before"

    sput-object v0, Lcom/qiniu/android/collect/b;->S:Ljava/lang/String;

    const-string v0, "prefetched_error_message"

    sput-object v0, Lcom/qiniu/android/collect/b;->T:Ljava/lang/String;

    const-string v0, "network_measuring"

    sput-object v0, Lcom/qiniu/android/collect/b;->U:Ljava/lang/String;

    const-string v0, "perceptive_speed"

    sput-object v0, Lcom/qiniu/android/collect/b;->V:Ljava/lang/String;

    const-string v0, "log_type"

    sput-object v0, Lcom/qiniu/android/collect/b;->W:Ljava/lang/String;

    const-string v0, "requests_count"

    sput-object v0, Lcom/qiniu/android/collect/b;->y0:Ljava/lang/String;

    const-string v0, "up_time"

    sput-object v0, Lcom/qiniu/android/collect/b;->X:Ljava/lang/String;

    const-string v0, "target_bucket"

    sput-object v0, Lcom/qiniu/android/collect/b;->Y:Ljava/lang/String;

    const-string v0, "target_key"

    sput-object v0, Lcom/qiniu/android/collect/b;->Z:Ljava/lang/String;

    const-string v0, "target_bucket"

    sput-object v0, Lcom/qiniu/android/collect/b;->u0:Ljava/lang/String;

    const-string v0, "log_type"

    sput-object v0, Lcom/qiniu/android/collect/b;->q0:Ljava/lang/String;

    const-string v0, "request"

    sput-object v0, Lcom/qiniu/android/collect/b;->b:Ljava/lang/String;

    const-string v0, "block"

    sput-object v0, Lcom/qiniu/android/collect/b;->c:Ljava/lang/String;

    const-string v0, "sdk_name"

    sput-object v0, Lcom/qiniu/android/collect/b;->m0:Ljava/lang/String;

    const-string v0, "quality"

    sput-object v0, Lcom/qiniu/android/collect/b;->d:Ljava/lang/String;

    const-string v0, "log_type"

    sput-object v0, Lcom/qiniu/android/collect/b;->e:Ljava/lang/String;

    const-string v0, "up_time"

    sput-object v0, Lcom/qiniu/android/collect/b;->f:Ljava/lang/String;

    const-string v0, "status_code"

    sput-object v0, Lcom/qiniu/android/collect/b;->g:Ljava/lang/String;

    const-string v0, "up_api_version"

    sput-object v0, Lcom/qiniu/android/collect/b;->i0:Ljava/lang/String;

    const-string v0, "sdk_name"

    sput-object v0, Lcom/qiniu/android/collect/b;->H0:Ljava/lang/String;

    const-string v0, "req_id"

    sput-object v0, Lcom/qiniu/android/collect/b;->h:Ljava/lang/String;

    const-string v0, "host"

    sput-object v0, Lcom/qiniu/android/collect/b;->i:Ljava/lang/String;

    const-string v0, "http_version"

    sput-object v0, Lcom/qiniu/android/collect/b;->j:Ljava/lang/String;

    const-string v0, "recovered_from"

    sput-object v0, Lcom/qiniu/android/collect/b;->e0:Ljava/lang/String;

    const-string v0, "remote_ip"

    sput-object v0, Lcom/qiniu/android/collect/b;->k:Ljava/lang/String;

    const-string v0, "error_type"

    sput-object v0, Lcom/qiniu/android/collect/b;->D0:Ljava/lang/String;

    const-string v0, "port"

    sput-object v0, Lcom/qiniu/android/collect/b;->l:Ljava/lang/String;

    const-string v0, "target_bucket"

    sput-object v0, Lcom/qiniu/android/collect/b;->m:Ljava/lang/String;

    const-string v0, "target_key"

    sput-object v0, Lcom/qiniu/android/collect/b;->n:Ljava/lang/String;

    const-string v0, "target_region_id"

    sput-object v0, Lcom/qiniu/android/collect/b;->a0:Ljava/lang/String;

    const-string v0, "total_elapsed_time"

    sput-object v0, Lcom/qiniu/android/collect/b;->o:Ljava/lang/String;

    const-string v0, "dns_elapsed_time"

    sput-object v0, Lcom/qiniu/android/collect/b;->p:Ljava/lang/String;

    const-string v0, "connect_elapsed_time"

    sput-object v0, Lcom/qiniu/android/collect/b;->q:Ljava/lang/String;

    const-string v0, "tls_connect_elapsed_time"

    sput-object v0, Lcom/qiniu/android/collect/b;->r:Ljava/lang/String;

    const-string v0, "request_elapsed_time"

    sput-object v0, Lcom/qiniu/android/collect/b;->s:Ljava/lang/String;

    const-string v0, "wait_elapsed_time"

    sput-object v0, Lcom/qiniu/android/collect/b;->t:Ljava/lang/String;

    const-string v0, "response_elapsed_time"

    sput-object v0, Lcom/qiniu/android/collect/b;->u:Ljava/lang/String;

    const-string v0, "file_offset"

    sput-object v0, Lcom/qiniu/android/collect/b;->v:Ljava/lang/String;

    const-string v0, "regions_count"

    sput-object v0, Lcom/qiniu/android/collect/b;->z0:Ljava/lang/String;

    const-string v0, "bytes_sent"

    sput-object v0, Lcom/qiniu/android/collect/b;->w:Ljava/lang/String;

    const-string v0, "bytes_total"

    sput-object v0, Lcom/qiniu/android/collect/b;->x:Ljava/lang/String;

    const-string v0, "pid"

    sput-object v0, Lcom/qiniu/android/collect/b;->y:Ljava/lang/String;

    const-string v0, "target_key"

    sput-object v0, Lcom/qiniu/android/collect/b;->v0:Ljava/lang/String;

    const-string v0, "tid"

    sput-object v0, Lcom/qiniu/android/collect/b;->z:Ljava/lang/String;

    const-string v0, "up_type"

    sput-object v0, Lcom/qiniu/android/collect/b;->r0:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/qiniu/android/collect/b;->a:Ljava/util/HashMap;

    .line 11
    return-void
.end method

.method public static a(Lcom/qiniu/android/http/e;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const-string p0, "unknown_error"

    .line 5
    return-object p0

    .line 6
    :cond_0
    iget v0, p0, Lcom/qiniu/android/http/e;->a:I

    .line 8
    const/16 v1, 0xc7

    .line 10
    if-le v0, v1, :cond_1

    .line 12
    const/16 v1, 0x12c

    .line 14
    if-ge v0, v1, :cond_1

    .line 16
    const-string v0, "ok"

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    const/16 v1, 0x18f

    .line 21
    if-le v0, v1, :cond_3

    .line 23
    const/16 v1, 0x1f4

    .line 25
    if-lt v0, v1, :cond_2

    .line 27
    const/16 v1, 0x23d

    .line 29
    if-eq v0, v1, :cond_2

    .line 31
    const/16 v1, 0x243

    .line 33
    if-eq v0, v1, :cond_2

    .line 35
    const/16 v1, 0x260

    .line 37
    if-eq v0, v1, :cond_2

    .line 39
    const/16 v1, 0x264

    .line 41
    if-eq v0, v1, :cond_2

    .line 43
    const/16 v1, 0x266

    .line 45
    if-eq v0, v1, :cond_2

    .line 47
    const/16 v1, 0x276

    .line 49
    if-eq v0, v1, :cond_2

    .line 51
    const/16 v1, 0x277

    .line 53
    if-eq v0, v1, :cond_2

    .line 55
    const/16 v1, 0x2bd

    .line 57
    if-ne v0, v1, :cond_3

    .line 59
    :cond_2
    const-string v0, "bad_request"

    .line 61
    goto :goto_1

    .line 62
    :cond_3
    const/4 v1, -0x6

    .line 63
    if-ne v0, v1, :cond_4

    .line 65
    const-string v0, "zero_size_file"

    .line 67
    goto :goto_1

    .line 68
    :cond_4
    const/4 v1, -0x3

    .line 69
    if-ne v0, v1, :cond_5

    .line 71
    const-string v0, "invalid_file"

    .line 73
    goto :goto_1

    .line 74
    :cond_5
    const/4 v1, -0x5

    .line 75
    if-eq v0, v1, :cond_7

    .line 77
    const/4 v1, -0x4

    .line 78
    if-ne v0, v1, :cond_6

    .line 80
    goto :goto_0

    .line 81
    :cond_6
    const/4 v0, 0x0

    .line 82
    goto :goto_1

    .line 83
    :cond_7
    :goto_0
    const-string v0, "invalid_args"

    .line 85
    :goto_1
    if-nez v0, :cond_8

    .line 87
    invoke-static {p0}, Lcom/qiniu/android/collect/b;->c(Lcom/qiniu/android/http/e;)Ljava/lang/String;

    .line 90
    move-result-object p0

    .line 91
    return-object p0

    .line 92
    :cond_8
    return-object v0
.end method

.method public static c(Lcom/qiniu/android/http/e;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    const-string v0, "unknown_error"

    .line 3
    if-nez p0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    iget p0, p0, Lcom/qiniu/android/http/e;->a:I

    .line 8
    const/16 v1, 0xc7

    .line 10
    if-le p0, v1, :cond_1

    .line 12
    const/16 v1, 0x12c

    .line 14
    if-ge p0, v1, :cond_1

    .line 16
    const/4 p0, 0x0

    .line 17
    return-object p0

    .line 18
    :cond_1
    const/16 v1, 0x12b

    .line 20
    if-le p0, v1, :cond_2

    .line 22
    const-string p0, "response_error"

    .line 24
    return-object p0

    .line 25
    :cond_2
    const/4 v1, -0x1

    .line 26
    if-ne p0, v1, :cond_3

    .line 28
    const-string p0, "network_error"

    .line 30
    return-object p0

    .line 31
    :cond_3
    const/16 v1, -0x3e9

    .line 33
    if-ne p0, v1, :cond_4

    .line 35
    const-string p0, "timeout"

    .line 37
    return-object p0

    .line 38
    :cond_4
    const/16 v1, -0x3eb

    .line 40
    if-ne p0, v1, :cond_5

    .line 42
    const-string p0, "unknown_host"

    .line 44
    return-object p0

    .line 45
    :cond_5
    const/16 v1, -0x3ec

    .line 47
    if-ne p0, v1, :cond_6

    .line 49
    const-string p0, "cannot_connect_to_host"

    .line 51
    return-object p0

    .line 52
    :cond_6
    const/16 v1, -0x3ed

    .line 54
    if-ne p0, v1, :cond_7

    .line 56
    const-string p0, "transmission_error"

    .line 58
    return-object p0

    .line 59
    :cond_7
    const/16 v1, -0x4b0

    .line 61
    if-ne p0, v1, :cond_8

    .line 63
    const-string p0, "ssl_error"

    .line 65
    return-object p0

    .line 66
    :cond_8
    const/16 v1, -0x3f7

    .line 68
    if-ne p0, v1, :cond_9

    .line 70
    const-string p0, "parse_error"

    .line 72
    return-object p0

    .line 73
    :cond_9
    const/4 v1, -0x8

    .line 74
    if-ne p0, v1, :cond_a

    .line 76
    const-string p0, "malicious_response"

    .line 78
    return-object p0

    .line 79
    :cond_a
    const/4 v1, -0x2

    .line 80
    if-ne p0, v1, :cond_b

    .line 82
    const-string p0, "user_canceled"

    .line 84
    return-object p0

    .line 85
    :cond_b
    const/4 v1, -0x7

    .line 86
    if-ne p0, v1, :cond_c

    .line 88
    const-string p0, "local_io_error"

    .line 90
    return-object p0

    .line 91
    :cond_c
    const/16 v1, 0x64

    .line 93
    if-ne p0, v1, :cond_d

    .line 95
    const-string p0, "protocol_error"

    .line 97
    return-object p0

    .line 98
    :cond_d
    const/16 v1, -0x3f1

    .line 100
    if-ne p0, v1, :cond_e

    .line 102
    const-string p0, "network_slow"

    .line 104
    return-object p0

    .line 105
    :cond_e
    return-object v0
.end method

.method public static d(Lcom/qiniu/android/http/e;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    iget p0, p0, Lcom/qiniu/android/http/e;->a:I

    .line 12
    const-string v1, ""

    .line 14
    invoke-static {v0, p0, v1}, Landroid/support/v4/media/b;->a(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method


# virtual methods
.method public b(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/qiniu/android/collect/b;->a:Ljava/util/HashMap;

    .line 6
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    return-void
.end method

.method public e(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 3

    .prologue
    .line 1
    if-eqz p2, :cond_2

    .line 3
    if-nez p1, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    instance-of v0, p1, Ljava/lang/String;

    .line 8
    if-eqz v0, :cond_1

    .line 10
    move-object v0, p1

    .line 11
    check-cast v0, Ljava/lang/String;

    .line 13
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 16
    move-result v1

    .line 17
    const/16 v2, 0x400

    .line 19
    if-le v1, v2, :cond_1

    .line 21
    const/4 p1, 0x0

    .line 22
    invoke-virtual {v0, p1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    :cond_1
    iget-object v0, p0, Lcom/qiniu/android/collect/b;->a:Ljava/util/HashMap;

    .line 28
    invoke-virtual {v0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    :cond_2
    :goto_0
    return-void
.end method

.method public f()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/collect/b;->a:Ljava/util/HashMap;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v0, Lorg/json/JSONObject;

    .line 14
    iget-object v1, p0, Lcom/qiniu/android/collect/b;->a:Ljava/util/HashMap;

    .line 16
    invoke-direct {v0, v1}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 19
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :cond_1
    :goto_0
    const-string v0, "{}"

    .line 26
    return-object v0
.end method
