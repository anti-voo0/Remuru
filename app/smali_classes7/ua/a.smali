.class public Lua/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lua/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lua/a$a;,
        Lua/a$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lua/b<",
        "Lua/a$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final d:Lorg/apache/log4j/Logger;

.field private static final e:Ljava/lang/String;

.field private static final f:Ljava/lang/String;


# instance fields
.field private a:Landroid/content/Context;

.field private b:Lcom/sand/control/network/d;

.field private c:Lcom/sand/control/security/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "https://test-server.airdroid.com/p20/casttv/CheckIdentifyCode"

    sput-object v0, Lua/a;->e:Ljava/lang/String;

    const-string v0, "https://biz-server.airdroid.com/p20/casttv/checkIdentifyCode"

    sput-object v0, Lua/a;->f:Ljava/lang/String;

    .line 1
    const-class v0, Lua/a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lua/a;->d:Lorg/apache/log4j/Logger;

    .line 13
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lua/a;->a:Landroid/content/Context;

    .line 6
    invoke-static {p1}, Lcom/sand/control/network/d;->j(Landroid/content/Context;)Lcom/sand/control/network/d;

    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lua/a;->b:Lcom/sand/control/network/d;

    .line 12
    new-instance p1, Lcom/sand/control/security/a;

    .line 14
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 17
    iput-object p1, p0, Lua/a;->c:Lcom/sand/control/security/a;

    .line 19
    return-void
.end method


# virtual methods
.method public bridge synthetic a()Lcom/sand/control/common/c;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lua/a;->b()Lua/a$b;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public b()Lua/a$b;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lua/a$a;

    .line 3
    invoke-direct {v0}, Lcom/sand/control/common/c;-><init>()V

    .line 6
    sget-object v1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 8
    iput-object v1, v0, Lua/a$a;->a:Ljava/lang/String;

    .line 10
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 12
    iput-object v1, v0, Lua/a$a;->b:Ljava/lang/String;

    .line 14
    const-string v1, "test"

    .line 16
    iput-object v1, v0, Lua/a$a;->c:Ljava/lang/String;

    .line 18
    sget-object v1, Lua/a;->d:Lorg/apache/log4j/Logger;

    .line 20
    new-instance v2, Ljava/lang/StringBuilder;

    .line 22
    const-string v3, "request "

    .line 24
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    invoke-virtual {v0}, Lcom/sand/control/common/c;->toJson()Ljava/lang/String;

    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 41
    new-instance v2, Ljava/lang/StringBuilder;

    .line 43
    const-string v3, "https://test-server.airdroid.com/p20/casttv/CheckIdentifyCode/?q="

    .line 45
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 48
    iget-object v3, p0, Lua/a;->c:Lcom/sand/control/security/a;

    .line 50
    invoke-virtual {v0}, Lcom/sand/control/common/c;->toJson()Ljava/lang/String;

    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v3, v0}, Lcom/sand/control/security/a;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    move-result-object v0

    .line 65
    const-string v2, "url "

    .line 67
    invoke-static {v2, v0, v1}, Lcom/codebutler/android_websockets/b;->a(Ljava/lang/String;Ljava/lang/String;Lorg/apache/log4j/Logger;)V

    .line 70
    iget-object v2, p0, Lua/a;->b:Lcom/sand/control/network/d;

    .line 72
    const-class v3, Lua/a;

    .line 74
    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v2, v0, v3}, Lcom/sand/control/network/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 81
    move-result-object v0

    .line 82
    const-string v2, "res "

    .line 84
    invoke-static {v2, v0, v1}, Lcom/codebutler/android_websockets/b;->a(Ljava/lang/String;Ljava/lang/String;Lorg/apache/log4j/Logger;)V

    .line 87
    iget-object v3, p0, Lua/a;->c:Lcom/sand/control/security/a;

    .line 89
    invoke-virtual {v3, v0}, Lcom/sand/control/security/a;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 100
    :try_start_0
    invoke-static {}, Lcom/sand/control/common/d;->c()Lcom/sand/control/common/d;

    .line 103
    move-result-object v1

    .line 104
    const-class v2, Lua/a$b;

    .line 106
    invoke-virtual {v1, v0, v2}, Lcom/sand/control/common/d;->b(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Lua/a$b;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 112
    return-object v0

    .line 113
    :catch_0
    move-exception v0

    .line 114
    sget-object v1, Lua/a;->d:Lorg/apache/log4j/Logger;

    .line 116
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {v1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 123
    const/4 v0, 0x0

    .line 124
    return-object v0
.end method
