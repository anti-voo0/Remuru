.class public final Lea/a;
.super Ljava/lang/Object;
.source "StatHelper.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0004\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0013"
    }
    d2 = {
        "Lea/a;",
        "",
        "<init>",
        "()V",
        "Landroid/app/Activity;",
        "activity",
        "",
        "force",
        "",
        "a",
        "(Landroid/app/Activity;Z)V",
        "Lorg/apache/log4j/Logger;",
        "b",
        "Lorg/apache/log4j/Logger;",
        "logger",
        "",
        "c",
        "J",
        "PHONE_OPEN_INTERVAL",
        "AirDroid_Kids_1.8.7.0_intlRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Lea/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Lorg/apache/log4j/Logger;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:J = 0x5265c00L

.field public static final d:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lea/a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lea/a;->a:Lea/a;

    .line 8
    sget-object v0, Lcom/sand/airdroidkid/common/configs/log/e;->c:Lcom/sand/airdroidkid/common/configs/log/e$a;

    .line 10
    const-string v1, "StatHelper"

    .line 12
    invoke-virtual {v0, v1}, Lcom/sand/airdroidkid/common/configs/log/e$a;->f(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lea/a;->b:Lorg/apache/log4j/Logger;

    .line 18
    const/16 v0, 0x8

    .line 20
    sput v0, Lea/a;->d:I

    .line 22
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final a(Landroid/app/Activity;Z)V
    .locals 8
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "activity"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Lcom/sand/airdroidkid/common/components/g2;->m:Lcom/sand/airdroidkid/common/components/g2;

    .line 8
    invoke-virtual {v0}, Lcom/sand/airdroidkid/common/components/g2;->H0()J

    .line 11
    move-result-wide v0

    .line 12
    invoke-static {}, Lcom/sand/common/SandDateFormator;->getTodayCurrentTime()J

    .line 15
    move-result-wide v2

    .line 16
    sget-object v4, Lea/a;->b:Lorg/apache/log4j/Logger;

    .line 18
    new-instance v5, Ljava/lang/StringBuilder;

    .line 20
    const-string v6, "sendPhoneOpenStatEvent "

    .line 22
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 28
    const-string v7, ", update time "

    .line 30
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    invoke-virtual {v5, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    move-result-object v5

    .line 40
    invoke-virtual {v4, v5}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 43
    if-nez p2, :cond_0

    .line 45
    const-wide/16 v4, 0x0

    .line 47
    cmp-long p2, v0, v4

    .line 49
    if-ltz p2, :cond_0

    .line 51
    sub-long/2addr v2, v0

    .line 52
    const-wide/32 v0, 0x5265c00

    .line 55
    cmp-long p2, v2, v0

    .line 57
    if-ltz p2, :cond_1

    .line 59
    :cond_0
    :try_start_0
    new-instance p2, Landroid/content/Intent;

    .line 61
    const-class v0, Lcom/sand/airdroidkids/services/DataCollectionService;

    .line 63
    invoke-direct {p2, p1, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 66
    const-string v0, "com.sand.airdroidkids.action.stat.phone_open"

    .line 68
    invoke-virtual {p2, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 71
    invoke-virtual {p1, p2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 74
    return-void

    .line 75
    :catch_0
    move-exception p1

    .line 76
    sget-object p2, Lea/a;->b:Lorg/apache/log4j/Logger;

    .line 78
    invoke-static {v6, p1, p2}, Lcom/sand/airdroidkid/common/base/t1;->a(Ljava/lang/String;Ljava/lang/Exception;Lorg/apache/log4j/Logger;)V

    .line 81
    :cond_1
    return-void
.end method
