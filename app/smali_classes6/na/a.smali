.class public final Lna/a;
.super Ljava/lang/Object;
.source "ServerCustomIniter.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lna/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000f\u0010\u0008R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\t8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R$\u0010\u001e\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0019\u0010\u001a\u001a\u0004\u0008\u0019\u0010\u001b\"\u0004\u0008\u001c\u0010\u001d\u00a8\u0006\u001f"
    }
    d2 = {
        "Lna/a;",
        "",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "g",
        "()V",
        "Lcom/sand/airdroidkid/common/configs/app/a;",
        "appConfig",
        "Lcom/sand/common/ServerCustom$LocalServerConfigQuery;",
        "localServerConfigQuery",
        "e",
        "(Lcom/sand/airdroidkid/common/configs/app/a;Lcom/sand/common/ServerCustom$LocalServerConfigQuery;)V",
        "f",
        "a",
        "Landroid/app/Application;",
        "b",
        "Lcom/sand/airdroidkid/common/configs/app/a;",
        "mAppConfig",
        "Lcom/sand/airdroidkid/common/base/h0;",
        "c",
        "Lcom/sand/airdroidkid/common/base/h0;",
        "mExternalStorage",
        "d",
        "Lcom/sand/common/ServerCustom$LocalServerConfigQuery;",
        "()Lcom/sand/common/ServerCustom$LocalServerConfigQuery;",
        "h",
        "(Lcom/sand/common/ServerCustom$LocalServerConfigQuery;)V",
        "mLocalServerConfigQuery",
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
.field public static final e:Lna/a$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final f:I = 0x8

.field private static final g:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroid/app/Application;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Lcom/sand/airdroidkid/common/configs/app/a;

.field private final c:Lcom/sand/airdroidkid/common/base/h0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Lcom/sand/common/ServerCustom$LocalServerConfigQuery;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lna/a$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lna/a;->e:Lna/a$a;

    .line 8
    new-instance v0, Ljava/lang/Object;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    sput-object v0, Lna/a;->g:Ljava/lang/Object;

    .line 15
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 1
    .param p1    # Landroid/app/Application;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "application"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lna/a;->a:Landroid/app/Application;

    .line 11
    new-instance v0, Lcom/sand/airdroidkid/common/base/h0;

    .line 13
    invoke-direct {v0, p1}, Lcom/sand/airdroidkid/common/base/h0;-><init>(Landroid/content/Context;)V

    .line 16
    iput-object v0, p0, Lna/a;->c:Lcom/sand/airdroidkid/common/base/h0;

    .line 18
    return-void
.end method

.method public static final synthetic a()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lna/a;->g:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public static final b(Landroid/app/Application;)V
    .locals 1
    .param p0    # Landroid/app/Application;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lna/a;->e:Lna/a$a;

    .line 3
    invoke-virtual {v0, p0}, Lna/a$a;->a(Landroid/app/Application;)V

    .line 6
    return-void
.end method

.method public static final c(Landroid/app/Application;)Lcom/sand/common/ServerCustom$EventCenterEventPusher;
    .locals 1
    .param p0    # Landroid/app/Application;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lna/a;->e:Lna/a$a;

    .line 3
    invoke-virtual {v0, p0}, Lna/a$a;->b(Landroid/app/Application;)Lcom/sand/common/ServerCustom$EventCenterEventPusher;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private final g()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lq9/d;

    .line 3
    invoke-direct {v0}, Lq9/d;-><init>()V

    .line 6
    sput-object v0, Lcom/sand/common/ServerCustom;->sServerCollectorFactory:Lcom/sand/server/d;

    .line 8
    iget-object v0, p0, Lna/a;->d:Lcom/sand/common/ServerCustom$LocalServerConfigQuery;

    .line 10
    sput-object v0, Lcom/sand/common/ServerCustom;->sLocalServerConfigQuery:Lcom/sand/common/ServerCustom$LocalServerConfigQuery;

    .line 12
    sget-object v0, Lna/a;->e:Lna/a$a;

    .line 14
    iget-object v1, p0, Lna/a;->a:Landroid/app/Application;

    .line 16
    invoke-virtual {v0, v1}, Lna/a$a;->a(Landroid/app/Application;)V

    .line 19
    new-instance v0, Lcom/sand/airdroidkid/common/servers/http/customs/a;

    .line 21
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 24
    sput-object v0, Lcom/sand/common/ServerCustom;->sAppPropertiesQuery:Lcom/sand/common/ServerCustom$AppPropertiesQuery;

    .line 26
    return-void
.end method


# virtual methods
.method public final d()Lcom/sand/common/ServerCustom$LocalServerConfigQuery;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lna/a;->d:Lcom/sand/common/ServerCustom$LocalServerConfigQuery;

    .line 3
    return-object v0
.end method

.method public e(Lcom/sand/airdroidkid/common/configs/app/a;Lcom/sand/common/ServerCustom$LocalServerConfigQuery;)V
    .locals 1
    .param p1    # Lcom/sand/airdroidkid/common/configs/app/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/sand/common/ServerCustom$LocalServerConfigQuery;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "appConfig"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "localServerConfigQuery"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iput-object p1, p0, Lna/a;->b:Lcom/sand/airdroidkid/common/configs/app/a;

    .line 13
    iput-object p2, p0, Lna/a;->d:Lcom/sand/common/ServerCustom$LocalServerConfigQuery;

    .line 15
    invoke-direct {p0}, Lna/a;->g()V

    .line 18
    const-string p1, "com.sand.airdroidkids.action.sms.message_sended"

    .line 20
    sput-object p1, Lcom/sand/common/ServerCustom;->SMS_SENDED_ACTION:Ljava/lang/String;

    .line 22
    const-string p1, "com.sand.airdroidkids.action.scan_result"

    .line 24
    sput-object p1, Lcom/sand/common/ServerCustom;->ACTION_QR_SCAN_RESULT:Ljava/lang/String;

    .line 26
    const-string p1, "com.sand.airdroidkids.action.auth"

    .line 28
    sput-object p1, Lcom/sand/common/ServerCustom;->ACTION_QR_SCAN_AUTH:Ljava/lang/String;

    .line 30
    iget-object p1, p0, Lna/a;->a:Landroid/app/Application;

    .line 32
    sput-object p1, Lcom/sand/common/ServerCustom;->sContext:Landroid/content/Context;

    .line 34
    const/4 p2, 0x0

    .line 35
    sput-boolean p2, Lcom/sand/common/ServerCustom;->IS_DEUBG:Z

    .line 37
    sget p2, Lcom/sand/airdroidkids/e1$r;->Cd:I

    .line 39
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 42
    move-result-object p1

    .line 43
    sput-object p1, Lcom/sand/common/ServerCustom;->APPLICATION_NAME:Ljava/lang/String;

    .line 45
    const-string p1, "com.sand.airdroidkids"

    .line 47
    sput-object p1, Lcom/sand/common/ServerCustom;->PACKAGE_NAME:Ljava/lang/String;

    .line 49
    const-string p2, "/data/data/"

    .line 51
    const-string v0, "/screenshot"

    .line 53
    invoke-static {p2, p1, v0}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    move-result-object p1

    .line 57
    sput-object p1, Lcom/sand/common/ServerCustom;->PATH_SCREEN_SHOT_EXEC:Ljava/lang/String;

    .line 59
    return-void
.end method

.method public final f()V
    .locals 1

    .prologue
    .line 1
    sget v0, Lcom/sand/airdroidkids/e1$r;->fa:I

    .line 3
    sput v0, Lcom/sand/common/ServerCustom$ResString;->df_today_template:I

    .line 5
    sget v0, Lcom/sand/airdroidkids/e1$r;->ga:I

    .line 7
    sput v0, Lcom/sand/common/ServerCustom$ResString;->df_yesterday_template:I

    .line 9
    sget v0, Lcom/sand/airdroidkids/e1$r;->Mq:I

    .line 11
    sput v0, Lcom/sand/common/ServerCustom$ResString;->ws_contacts_coworkers:I

    .line 13
    sget v0, Lcom/sand/airdroidkids/e1$r;->Nq:I

    .line 15
    sput v0, Lcom/sand/common/ServerCustom$ResString;->ws_contacts_family:I

    .line 17
    sget v0, Lcom/sand/airdroidkids/e1$r;->Pq:I

    .line 19
    sput v0, Lcom/sand/common/ServerCustom$ResString;->ws_contacts_friends:I

    .line 21
    sget v0, Lcom/sand/airdroidkids/e1$r;->Lq:I

    .line 23
    sput v0, Lcom/sand/common/ServerCustom$ResString;->ws_contacts_all:I

    .line 25
    sget v0, Lcom/sand/airdroidkids/e1$r;->Oq:I

    .line 27
    sput v0, Lcom/sand/common/ServerCustom$ResString;->ws_contacts_favorites:I

    .line 29
    sget v0, Lcom/sand/airdroidkids/e1$r;->Qq:I

    .line 31
    sput v0, Lcom/sand/common/ServerCustom$ResString;->ws_contacts_has_phone:I

    .line 33
    sget v0, Lcom/sand/airdroidkids/e1$r;->Rq:I

    .line 35
    sput v0, Lcom/sand/common/ServerCustom$ResString;->ws_contacts_un_group:I

    .line 37
    sget v0, Lcom/sand/airdroidkids/e1$r;->So:I

    .line 39
    sput v0, Lcom/sand/common/ServerCustom$ResString;->ps_screenshot_fname:I

    .line 41
    return-void
.end method

.method public final h(Lcom/sand/common/ServerCustom$LocalServerConfigQuery;)V
    .locals 0
    .param p1    # Lcom/sand/common/ServerCustom$LocalServerConfigQuery;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lna/a;->d:Lcom/sand/common/ServerCustom$LocalServerConfigQuery;

    .line 3
    return-void
.end method
