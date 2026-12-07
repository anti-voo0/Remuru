.class public final Lia/b;
.super Ljava/lang/Object;
.source "AndroidWifiBssidProvider.kt"

# interfaces
.implements Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidWifiBssidProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidWifiBssidProvider.kt\ncom/sand/airdroidkids/location/AndroidWifiBssidProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1#2:45\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u00002\u00020\u0001B\u0011\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0017\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\tR\u0014\u0010\u000c\u001a\u00020\u00068\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000bR\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\r\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Lia/b;",
        "Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(Landroid/content/Context;)V",
        "",
        "a",
        "()Ljava/lang/String;",
        "Landroid/content/Context;",
        "b",
        "Ljava/lang/String;",
        "unknownSsid",
        "c",
        "restrictedBssid",
        "Landroid/net/wifi/WifiManager;",
        "d",
        "Lkotlin/Lazy;",
        "()Landroid/net/wifi/WifiManager;",
        "wifiManager",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAndroidWifiBssidProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidWifiBssidProvider.kt\ncom/sand/airdroidkids/location/AndroidWifiBssidProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1#2:45\n*E\n"
    }
.end annotation

.annotation runtime Lwb/f;
.end annotation


# static fields
.field public static final e:I = 0x8


# instance fields
.field private final a:Landroid/content/Context;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Lkotlin/Lazy;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lwb/a;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lia/b;->a:Landroid/content/Context;

    .line 11
    const-string p1, "<unknown ssid>"

    .line 13
    iput-object p1, p0, Lia/b;->b:Ljava/lang/String;

    .line 15
    const-string p1, "02:00:00:00:00:00"

    .line 17
    iput-object p1, p0, Lia/b;->c:Ljava/lang/String;

    .line 19
    new-instance p1, Lia/a;

    .line 21
    invoke-direct {p1, p0}, Lia/a;-><init>(Lia/b;)V

    .line 24
    invoke-static {p1}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lia/b;->d:Lkotlin/Lazy;

    .line 30
    return-void
.end method

.method public static synthetic b(Lia/b;)Landroid/net/wifi/WifiManager;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lia/b;->d(Lia/b;)Landroid/net/wifi/WifiManager;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final c()Landroid/net/wifi/WifiManager;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lia/b;->d:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/net/wifi/WifiManager;

    .line 9
    return-object v0
.end method

.method private static final d(Lia/b;)Landroid/net/wifi/WifiManager;
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Lia/b;->a:Landroid/content/Context;

    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    move-result-object p0

    .line 7
    const-string v0, "wifi"

    .line 9
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    move-result-object p0

    .line 13
    instance-of v0, p0, Landroid/net/wifi/WifiManager;

    .line 15
    if-eqz v0, :cond_0

    .line 17
    check-cast p0, Landroid/net/wifi/WifiManager;

    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 4
    .annotation build Landroidx/annotation/n1;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Lkotlin/Result;->b:Lkotlin/Result$Companion;

    .line 4
    invoke-direct {p0}, Lia/b;->c()Landroid/net/wifi/WifiManager;

    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_0

    .line 10
    invoke-virtual {v1}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    .line 13
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    goto :goto_1

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v1, v0

    .line 18
    goto :goto_1

    .line 19
    :goto_0
    sget-object v2, Lkotlin/Result;->b:Lkotlin/Result$Companion;

    .line 21
    invoke-static {v1}, Lkotlin/ResultKt;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 24
    move-result-object v1

    .line 25
    :goto_1
    invoke-static {v1}, Lkotlin/Result;->i(Ljava/lang/Object;)Z

    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_1

    .line 31
    move-object v1, v0

    .line 32
    :cond_1
    check-cast v1, Landroid/net/wifi/WifiInfo;

    .line 34
    if-nez v1, :cond_2

    .line 36
    return-object v0

    .line 37
    :cond_2
    invoke-virtual {v1}, Landroid/net/wifi/WifiInfo;->getBSSID()Ljava/lang/String;

    .line 40
    move-result-object v2

    .line 41
    if-eqz v2, :cond_7

    .line 43
    invoke-static {v2}, Lkotlin/text/StringsKt;->O3(Ljava/lang/CharSequence;)Z

    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_3

    .line 49
    iget-object v3, p0, Lia/b;->c:Ljava/lang/String;

    .line 51
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 54
    move-result v3

    .line 55
    if-nez v3, :cond_3

    .line 57
    goto :goto_2

    .line 58
    :cond_3
    move-object v2, v0

    .line 59
    :goto_2
    if-nez v2, :cond_4

    .line 61
    goto :goto_3

    .line 62
    :cond_4
    invoke-virtual {v1}, Landroid/net/wifi/WifiInfo;->getSSID()Ljava/lang/String;

    .line 65
    move-result-object v1

    .line 66
    if-nez v1, :cond_5

    .line 68
    return-object v0

    .line 69
    :cond_5
    iget-object v3, p0, Lia/b;->b:Ljava/lang/String;

    .line 71
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_6

    .line 77
    return-object v0

    .line 78
    :cond_6
    const-string v0, "wifi_"

    .line 80
    invoke-static {v0, v1, v2}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 83
    move-result-object v0

    .line 84
    :cond_7
    :goto_3
    return-object v0
.end method
