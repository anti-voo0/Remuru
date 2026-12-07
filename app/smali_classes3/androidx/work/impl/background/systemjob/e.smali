.class public final Landroidx/work/impl/background/systemjob/e;
.super Ljava/lang/Object;
.source "JobSchedulerExt.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nJobSchedulerExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSchedulerExt.kt\nandroidx/work/impl/background/systemjob/JobSchedulerExtKt\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,127:1\n32#2:128\n*S KotlinDebug\n*F\n+ 1 JobSchedulerExt.kt\nandroidx/work/impl/background/systemjob/JobSchedulerExtKt\n*L\n70#1:128\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\"\u0014\u0010\n\u001a\u00020\u00068\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\t\"\u0014\u0010\u000c\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\t\"\u0018\u0010\u0010\u001a\u00020\r*\u00020\u00008AX\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u000f\"\u001d\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011*\u00020\r8G\u00a2\u0006\u0006\u001a\u0004\u0008\u000b\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Landroid/content/Context;",
        "context",
        "Landroidx/work/impl/WorkDatabase;",
        "workDatabase",
        "Landroidx/work/c;",
        "configuration",
        "",
        "a",
        "(Landroid/content/Context;Landroidx/work/impl/WorkDatabase;Landroidx/work/c;)Ljava/lang/String;",
        "Ljava/lang/String;",
        "WORKMANAGER_NAMESPACE",
        "b",
        "TAG",
        "Landroid/app/job/JobScheduler;",
        "c",
        "(Landroid/content/Context;)Landroid/app/job/JobScheduler;",
        "wmJobScheduler",
        "",
        "Landroid/app/job/JobInfo;",
        "(Landroid/app/job/JobScheduler;)Ljava/util/List;",
        "safePendingJobs",
        "work-runtime_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nJobSchedulerExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSchedulerExt.kt\nandroidx/work/impl/background/systemjob/JobSchedulerExtKt\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,127:1\n32#2:128\n*S KotlinDebug\n*F\n+ 1 JobSchedulerExt.kt\nandroidx/work/impl/background/systemjob/JobSchedulerExtKt\n*L\n70#1:128\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, "androidx.work.systemjobscheduler"

    sput-object v0, Landroidx/work/impl/background/systemjob/e;->a:Ljava/lang/String;

    .line 1
    const-string v0, "SystemJobScheduler"

    .line 3
    invoke-static {v0}, Landroidx/work/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "tagWithPrefix(\"SystemJobScheduler\")"

    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    sput-object v0, Landroidx/work/impl/background/systemjob/e;->b:Ljava/lang/String;

    .line 14
    return-void
.end method

.method public static final a(Landroid/content/Context;Landroidx/work/impl/WorkDatabase;Landroidx/work/c;)Ljava/lang/String;
    .locals 11
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/work/impl/WorkDatabase;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/work/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x17
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "workDatabase"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "configuration"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    const/16 v1, 0x1f

    .line 20
    if-lt v0, v1, :cond_0

    .line 22
    const/16 v1, 0x96

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/16 v1, 0x64

    .line 27
    :goto_0
    invoke-virtual {p1}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p1}, Landroidx/work/impl/model/y;->E()Ljava/util/List;

    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Ljava/util/ArrayList;

    .line 37
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 40
    move-result p1

    .line 41
    const/16 v2, 0x22

    .line 43
    const-string v3, "<faulty JobScheduler failed to getPendingJobs>"

    .line 45
    if-lt v0, v2, :cond_5

    .line 47
    invoke-static {p0}, Landroidx/work/impl/background/systemjob/e;->c(Landroid/content/Context;)Landroid/app/job/JobScheduler;

    .line 50
    move-result-object v0

    .line 51
    invoke-static {v0}, Landroidx/work/impl/background/systemjob/e;->b(Landroid/app/job/JobScheduler;)Ljava/util/List;

    .line 54
    move-result-object v2

    .line 55
    if-eqz v2, :cond_7

    .line 57
    invoke-static {p0, v0}, Landroidx/work/impl/background/systemjob/l;->g(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/List;

    .line 60
    move-result-object v0

    .line 61
    const/4 v3, 0x0

    .line 62
    if-eqz v0, :cond_1

    .line 64
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 67
    move-result v4

    .line 68
    check-cast v0, Ljava/util/ArrayList;

    .line 70
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 73
    move-result v0

    .line 74
    sub-int/2addr v4, v0

    .line 75
    goto :goto_1

    .line 76
    :cond_1
    move v4, v3

    .line 77
    :goto_1
    const/4 v0, 0x0

    .line 78
    if-nez v4, :cond_2

    .line 80
    move-object v4, v0

    .line 81
    goto :goto_2

    .line 82
    :cond_2
    new-instance v5, Ljava/lang/StringBuilder;

    .line 84
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 90
    const-string v4, " of which are not owned by WorkManager"

    .line 92
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    move-result-object v4

    .line 99
    :goto_2
    const-string v5, "jobscheduler"

    .line 101
    invoke-virtual {p0, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 104
    move-result-object v5

    .line 105
    const-string v6, "null cannot be cast to non-null type android.app.job.JobScheduler"

    .line 107
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    check-cast v5, Landroid/app/job/JobScheduler;

    .line 112
    invoke-static {p0, v5}, Landroidx/work/impl/background/systemjob/l;->g(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/List;

    .line 115
    move-result-object p0

    .line 116
    if-eqz p0, :cond_3

    .line 118
    check-cast p0, Ljava/util/ArrayList;

    .line 120
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 123
    move-result v3

    .line 124
    :cond_3
    if-nez v3, :cond_4

    .line 126
    goto :goto_3

    .line 127
    :cond_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 129
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 132
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 135
    const-string v0, " from WorkManager in the default namespace"

    .line 137
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    move-result-object v0

    .line 144
    :goto_3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 146
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 149
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 152
    move-result v2

    .line 153
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 156
    const-string v2, " jobs in \"androidx.work.systemjobscheduler\" namespace"

    .line 158
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    move-result-object p0

    .line 165
    filled-new-array {p0, v4, v0}, [Ljava/lang/String;

    .line 168
    move-result-object p0

    .line 169
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->S([Ljava/lang/Object;)Ljava/util/List;

    .line 172
    move-result-object p0

    .line 173
    move-object v2, p0

    .line 174
    check-cast v2, Ljava/lang/Iterable;

    .line 176
    const/4 v7, 0x0

    .line 177
    const/4 v8, 0x0

    .line 178
    const-string v3, ",\n"

    .line 180
    const/4 v4, 0x0

    .line 181
    const/4 v5, 0x0

    .line 182
    const/4 v6, 0x0

    .line 183
    const/16 v9, 0x3e

    .line 185
    const/4 v10, 0x0

    .line 186
    invoke-static/range {v2 .. v10}, Lkotlin/collections/CollectionsKt;->r3(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 189
    move-result-object v3

    .line 190
    goto :goto_4

    .line 191
    :cond_5
    invoke-static {p0}, Landroidx/work/impl/background/systemjob/e;->c(Landroid/content/Context;)Landroid/app/job/JobScheduler;

    .line 194
    move-result-object v0

    .line 195
    invoke-static {p0, v0}, Landroidx/work/impl/background/systemjob/l;->g(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/List;

    .line 198
    move-result-object p0

    .line 199
    if-nez p0, :cond_6

    .line 201
    goto :goto_4

    .line 202
    :cond_6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 204
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 207
    check-cast p0, Ljava/util/ArrayList;

    .line 209
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 212
    move-result p0

    .line 213
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 216
    const-string p0, " jobs from WorkManager"

    .line 218
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 221
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 224
    move-result-object v3

    .line 225
    :cond_7
    :goto_4
    const-string p0, "JobScheduler "

    .line 227
    const-string v0, " job limit exceeded.\nIn JobScheduler there are "

    .line 229
    const-string v2, ".\nThere are "

    .line 231
    invoke-static {p0, v1, v0, v3, v2}, Landroidx/work/impl/background/systemjob/d;->a(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    move-result-object p0

    .line 235
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 238
    const-string p1, " jobs tracked by WorkManager\'s database;\nthe Configuration limit is "

    .line 240
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 243
    invoke-virtual {p2}, Landroidx/work/c;->h()I

    .line 246
    move-result p1

    .line 247
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 250
    const/16 p1, 0x2e

    .line 252
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 255
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 258
    move-result-object p0

    .line 259
    return-object p0
.end method

.method public static final b(Landroid/app/job/JobScheduler;)Ljava/util/List;
    .locals 1
    .param p0    # Landroid/app/job/JobScheduler;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x15
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/job/JobScheduler;",
            ")",
            "Ljava/util/List<",
            "Landroid/app/job/JobInfo;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    :try_start_0
    sget-object v0, Landroidx/work/impl/background/systemjob/a;->a:Landroidx/work/impl/background/systemjob/a;

    .line 8
    invoke-virtual {v0, p0}, Landroidx/work/impl/background/systemjob/a;->a(Landroid/app/job/JobScheduler;)Ljava/util/List;

    .line 11
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    return-object p0

    .line 13
    :catchall_0
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method

.method public static final c(Landroid/content/Context;)Landroid/app/job/JobScheduler;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x15
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "jobscheduler"

    .line 8
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    move-result-object p0

    .line 12
    const-string v0, "null cannot be cast to non-null type android.app.job.JobScheduler"

    .line 14
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    check-cast p0, Landroid/app/job/JobScheduler;

    .line 19
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 21
    const/16 v1, 0x22

    .line 23
    if-lt v0, v1, :cond_0

    .line 25
    sget-object v0, Landroidx/work/impl/background/systemjob/c;->a:Landroidx/work/impl/background/systemjob/c;

    .line 27
    invoke-virtual {v0, p0}, Landroidx/work/impl/background/systemjob/c;->a(Landroid/app/job/JobScheduler;)Landroid/app/job/JobScheduler;

    .line 30
    move-result-object p0

    .line 31
    :cond_0
    return-object p0
.end method
