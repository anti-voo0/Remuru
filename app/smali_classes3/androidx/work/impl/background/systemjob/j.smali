.class Landroidx/work/impl/background/systemjob/j;
.super Ljava/lang/Object;
.source "SystemJobInfoConverter.java"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ClassVerificationFailure"
    }
.end annotation

.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation build Landroidx/annotation/x0;
    api = 0x17
.end annotation


# static fields
.field private static final d:Ljava/lang/String;

.field static final e:Ljava/lang/String;

.field static final f:Ljava/lang/String;

.field static final g:Ljava/lang/String;


# instance fields
.field private final a:Landroid/content/ComponentName;

.field private final b:Landroidx/work/b;

.field private final c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "EXTRA_WORK_SPEC_ID"

    sput-object v0, Landroidx/work/impl/background/systemjob/j;->e:Ljava/lang/String;

    const-string v0, "EXTRA_IS_PERIODIC"

    sput-object v0, Landroidx/work/impl/background/systemjob/j;->f:Ljava/lang/String;

    const-string v0, "EXTRA_WORK_SPEC_GENERATION"

    sput-object v0, Landroidx/work/impl/background/systemjob/j;->g:Ljava/lang/String;

    .line 1
    const-string v0, "SystemJobInfoConverter"

    .line 3
    invoke-static {v0}, Landroidx/work/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/work/impl/background/systemjob/j;->d:Ljava/lang/String;

    .line 9
    return-void
.end method

.method constructor <init>(Landroid/content/Context;Landroidx/work/b;Z)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "context",
            "clock",
            "markImportantWhileForeground"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p2, p0, Landroidx/work/impl/background/systemjob/j;->b:Landroidx/work/b;

    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 9
    move-result-object p1

    .line 10
    new-instance p2, Landroid/content/ComponentName;

    .line 12
    const-class v0, Landroidx/work/impl/background/systemjob/SystemJobService;

    .line 14
    invoke-direct {p2, p1, v0}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 17
    iput-object p2, p0, Landroidx/work/impl/background/systemjob/j;->a:Landroid/content/ComponentName;

    .line 19
    iput-boolean p3, p0, Landroidx/work/impl/background/systemjob/j;->c:Z

    .line 21
    return-void
.end method

.method private static b(Landroidx/work/e$c;)Landroid/app/job/JobInfo$TriggerContentUri;
    .locals 2
    .annotation build Landroidx/annotation/x0;
        value = 0x18
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "trigger"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/e$c;->b()Z

    .line 4
    move-result v0

    .line 5
    new-instance v1, Landroid/app/job/JobInfo$TriggerContentUri;

    .line 7
    invoke-virtual {p0}, Landroidx/work/e$c;->a()Landroid/net/Uri;

    .line 10
    move-result-object p0

    .line 11
    invoke-direct {v1, p0, v0}, Landroid/app/job/JobInfo$TriggerContentUri;-><init>(Landroid/net/Uri;I)V

    .line 14
    return-object v1
.end method

.method static c(Landroidx/work/f0;)I
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "networkType"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/work/impl/background/systemjob/j$a;->a:[I

    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_4

    .line 12
    const/4 v2, 0x2

    .line 13
    if-eq v0, v2, :cond_3

    .line 15
    const/4 v3, 0x3

    .line 16
    if-eq v0, v3, :cond_2

    .line 18
    const/4 v2, 0x4

    .line 19
    if-eq v0, v2, :cond_1

    .line 21
    const/4 v3, 0x5

    .line 22
    if-eq v0, v3, :cond_0

    .line 24
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    return v1

    .line 35
    :cond_0
    return v2

    .line 36
    :cond_1
    return v3

    .line 37
    :cond_2
    return v2

    .line 38
    :cond_3
    return v1

    .line 39
    :cond_4
    const/4 p0, 0x0

    .line 40
    return p0
.end method

.method static d(Landroid/app/job/JobInfo$Builder;Landroidx/work/f0;)V
    .locals 2
    .param p0    # Landroid/app/job/JobInfo$Builder;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroidx/work/f0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "builder",
            "networkType"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1e

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    sget-object v0, Landroidx/work/f0;->TEMPORARILY_UNMETERED:Landroidx/work/f0;

    .line 9
    if-ne p1, v0, :cond_0

    .line 11
    new-instance p1, Landroid/net/NetworkRequest$Builder;

    .line 13
    invoke-direct {p1}, Landroid/net/NetworkRequest$Builder;-><init>()V

    .line 16
    const/16 v0, 0x19

    .line 18
    invoke-virtual {p1, v0}, Landroid/net/NetworkRequest$Builder;->addCapability(I)Landroid/net/NetworkRequest$Builder;

    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    .line 25
    move-result-object p1

    .line 26
    invoke-static {p0, p1}, Landroidx/work/impl/background/systemjob/f;->a(Landroid/app/job/JobInfo$Builder;Landroid/net/NetworkRequest;)Landroid/app/job/JobInfo$Builder;

    .line 29
    return-void

    .line 30
    :cond_0
    invoke-static {p1}, Landroidx/work/impl/background/systemjob/j;->c(Landroidx/work/f0;)I

    .line 33
    move-result p1

    .line 34
    invoke-virtual {p0, p1}, Landroid/app/job/JobInfo$Builder;->setRequiredNetworkType(I)Landroid/app/job/JobInfo$Builder;

    .line 37
    return-void
.end method


# virtual methods
.method a(Landroidx/work/impl/model/x;I)Landroid/app/job/JobInfo;
    .locals 10
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "workSpec",
            "jobId"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/work/impl/model/x;->j:Landroidx/work/e;

    .line 3
    new-instance v1, Landroid/os/PersistableBundle;

    .line 5
    invoke-direct {v1}, Landroid/os/PersistableBundle;-><init>()V

    .line 8
    const-string v2, "EXTRA_WORK_SPEC_ID"

    .line 10
    iget-object v3, p1, Landroidx/work/impl/model/x;->a:Ljava/lang/String;

    .line 12
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    const-string v2, "EXTRA_WORK_SPEC_GENERATION"

    .line 17
    invoke-virtual {p1}, Landroidx/work/impl/model/x;->D()I

    .line 20
    move-result v3

    .line 21
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 24
    const-string v2, "EXTRA_IS_PERIODIC"

    .line 26
    invoke-virtual {p1}, Landroidx/work/impl/model/x;->L()Z

    .line 29
    move-result v3

    .line 30
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 33
    new-instance v2, Landroid/app/job/JobInfo$Builder;

    .line 35
    iget-object v3, p0, Landroidx/work/impl/background/systemjob/j;->a:Landroid/content/ComponentName;

    .line 37
    invoke-direct {v2, p2, v3}, Landroid/app/job/JobInfo$Builder;-><init>(ILandroid/content/ComponentName;)V

    .line 40
    invoke-virtual {v0}, Landroidx/work/e;->i()Z

    .line 43
    move-result p2

    .line 44
    invoke-virtual {v2, p2}, Landroid/app/job/JobInfo$Builder;->setRequiresCharging(Z)Landroid/app/job/JobInfo$Builder;

    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {v0}, Landroidx/work/e;->j()Z

    .line 51
    move-result v2

    .line 52
    invoke-virtual {p2, v2}, Landroid/app/job/JobInfo$Builder;->setRequiresDeviceIdle(Z)Landroid/app/job/JobInfo$Builder;

    .line 55
    move-result-object p2

    .line 56
    invoke-virtual {p2, v1}, Landroid/app/job/JobInfo$Builder;->setExtras(Landroid/os/PersistableBundle;)Landroid/app/job/JobInfo$Builder;

    .line 59
    move-result-object p2

    .line 60
    invoke-virtual {v0}, Landroidx/work/e;->d()Landroid/net/NetworkRequest;

    .line 63
    move-result-object v1

    .line 64
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 66
    const/16 v3, 0x1c

    .line 68
    if-lt v2, v3, :cond_0

    .line 70
    if-eqz v1, :cond_0

    .line 72
    invoke-static {p2, v1}, Landroidx/work/impl/background/systemjob/k;->a(Landroid/app/job/JobInfo$Builder;Landroid/net/NetworkRequest;)V

    .line 75
    goto :goto_0

    .line 76
    :cond_0
    invoke-virtual {v0}, Landroidx/work/e;->f()Landroidx/work/f0;

    .line 79
    move-result-object v1

    .line 80
    invoke-static {p2, v1}, Landroidx/work/impl/background/systemjob/j;->d(Landroid/app/job/JobInfo$Builder;Landroidx/work/f0;)V

    .line 83
    :goto_0
    invoke-virtual {v0}, Landroidx/work/e;->j()Z

    .line 86
    move-result v1

    .line 87
    const/4 v4, 0x0

    .line 88
    const/4 v5, 0x1

    .line 89
    if-nez v1, :cond_2

    .line 91
    iget-object v1, p1, Landroidx/work/impl/model/x;->l:Landroidx/work/a;

    .line 93
    sget-object v6, Landroidx/work/a;->LINEAR:Landroidx/work/a;

    .line 95
    if-ne v1, v6, :cond_1

    .line 97
    move v1, v4

    .line 98
    goto :goto_1

    .line 99
    :cond_1
    move v1, v5

    .line 100
    :goto_1
    iget-wide v6, p1, Landroidx/work/impl/model/x;->m:J

    .line 102
    invoke-virtual {p2, v6, v7, v1}, Landroid/app/job/JobInfo$Builder;->setBackoffCriteria(JI)Landroid/app/job/JobInfo$Builder;

    .line 105
    :cond_2
    invoke-virtual {p1}, Landroidx/work/impl/model/x;->c()J

    .line 108
    move-result-wide v6

    .line 109
    iget-object v1, p0, Landroidx/work/impl/background/systemjob/j;->b:Landroidx/work/b;

    .line 111
    invoke-interface {v1}, Landroidx/work/b;->currentTimeMillis()J

    .line 114
    move-result-wide v8

    .line 115
    sub-long/2addr v6, v8

    .line 116
    const-wide/16 v8, 0x0

    .line 118
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->max(JJ)J

    .line 121
    move-result-wide v6

    .line 122
    if-gt v2, v3, :cond_3

    .line 124
    invoke-virtual {p2, v6, v7}, Landroid/app/job/JobInfo$Builder;->setMinimumLatency(J)Landroid/app/job/JobInfo$Builder;

    .line 127
    goto :goto_2

    .line 128
    :cond_3
    cmp-long v1, v6, v8

    .line 130
    if-lez v1, :cond_4

    .line 132
    invoke-virtual {p2, v6, v7}, Landroid/app/job/JobInfo$Builder;->setMinimumLatency(J)Landroid/app/job/JobInfo$Builder;

    .line 135
    goto :goto_2

    .line 136
    :cond_4
    iget-boolean v1, p1, Landroidx/work/impl/model/x;->q:Z

    .line 138
    if-nez v1, :cond_5

    .line 140
    iget-boolean v1, p0, Landroidx/work/impl/background/systemjob/j;->c:Z

    .line 142
    if-eqz v1, :cond_5

    .line 144
    invoke-static {p2, v5}, Landroidx/work/impl/background/systemjob/g;->a(Landroid/app/job/JobInfo$Builder;Z)Landroid/app/job/JobInfo$Builder;

    .line 147
    :cond_5
    :goto_2
    invoke-virtual {v0}, Landroidx/work/e;->g()Z

    .line 150
    move-result v1

    .line 151
    if-eqz v1, :cond_7

    .line 153
    invoke-virtual {v0}, Landroidx/work/e;->c()Ljava/util/Set;

    .line 156
    move-result-object v1

    .line 157
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 160
    move-result-object v1

    .line 161
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 164
    move-result v2

    .line 165
    if-eqz v2, :cond_6

    .line 167
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 170
    move-result-object v2

    .line 171
    check-cast v2, Landroidx/work/e$c;

    .line 173
    invoke-static {v2}, Landroidx/work/impl/background/systemjob/j;->b(Landroidx/work/e$c;)Landroid/app/job/JobInfo$TriggerContentUri;

    .line 176
    move-result-object v2

    .line 177
    invoke-virtual {p2, v2}, Landroid/app/job/JobInfo$Builder;->addTriggerContentUri(Landroid/app/job/JobInfo$TriggerContentUri;)Landroid/app/job/JobInfo$Builder;

    .line 180
    goto :goto_3

    .line 181
    :cond_6
    invoke-virtual {v0}, Landroidx/work/e;->b()J

    .line 184
    move-result-wide v1

    .line 185
    invoke-virtual {p2, v1, v2}, Landroid/app/job/JobInfo$Builder;->setTriggerContentUpdateDelay(J)Landroid/app/job/JobInfo$Builder;

    .line 188
    invoke-virtual {v0}, Landroidx/work/e;->a()J

    .line 191
    move-result-wide v1

    .line 192
    invoke-virtual {p2, v1, v2}, Landroid/app/job/JobInfo$Builder;->setTriggerContentMaxDelay(J)Landroid/app/job/JobInfo$Builder;

    .line 195
    :cond_7
    invoke-virtual {p2, v4}, Landroid/app/job/JobInfo$Builder;->setPersisted(Z)Landroid/app/job/JobInfo$Builder;

    .line 198
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 200
    invoke-virtual {v0}, Landroidx/work/e;->h()Z

    .line 203
    move-result v2

    .line 204
    invoke-virtual {p2, v2}, Landroid/app/job/JobInfo$Builder;->setRequiresBatteryNotLow(Z)Landroid/app/job/JobInfo$Builder;

    .line 207
    invoke-virtual {v0}, Landroidx/work/e;->k()Z

    .line 210
    move-result v0

    .line 211
    invoke-virtual {p2, v0}, Landroid/app/job/JobInfo$Builder;->setRequiresStorageNotLow(Z)Landroid/app/job/JobInfo$Builder;

    .line 214
    iget v0, p1, Landroidx/work/impl/model/x;->k:I

    .line 216
    if-lez v0, :cond_8

    .line 218
    move v0, v5

    .line 219
    goto :goto_4

    .line 220
    :cond_8
    move v0, v4

    .line 221
    :goto_4
    cmp-long v2, v6, v8

    .line 223
    if-lez v2, :cond_9

    .line 225
    move v4, v5

    .line 226
    :cond_9
    const/16 v2, 0x1f

    .line 228
    if-lt v1, v2, :cond_a

    .line 230
    iget-boolean v2, p1, Landroidx/work/impl/model/x;->q:Z

    .line 232
    if-eqz v2, :cond_a

    .line 234
    if-nez v0, :cond_a

    .line 236
    if-nez v4, :cond_a

    .line 238
    invoke-static {p2, v5}, Landroidx/work/impl/background/systemjob/h;->a(Landroid/app/job/JobInfo$Builder;Z)Landroid/app/job/JobInfo$Builder;

    .line 241
    :cond_a
    const/16 v0, 0x23

    .line 243
    if-lt v1, v0, :cond_b

    .line 245
    invoke-virtual {p1}, Landroidx/work/impl/model/x;->I()Ljava/lang/String;

    .line 248
    move-result-object p1

    .line 249
    if-eqz p1, :cond_b

    .line 251
    invoke-static {p2, p1}, Landroidx/work/impl/background/systemjob/i;->a(Landroid/app/job/JobInfo$Builder;Ljava/lang/String;)Landroid/app/job/JobInfo$Builder;

    .line 254
    :cond_b
    invoke-virtual {p2}, Landroid/app/job/JobInfo$Builder;->build()Landroid/app/job/JobInfo;

    .line 257
    move-result-object p1

    .line 258
    return-object p1
.end method
