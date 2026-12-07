.class public abstract enum Lio/reactivex/observers/a$b;
.super Ljava/lang/Enum;
.source "BaseTestConsumer.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/observers/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4409
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lio/reactivex/observers/a$b;",
        ">;",
        "Ljava/lang/Runnable;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lio/reactivex/observers/a$b;

.field public static final enum SLEEP_1000MS:Lio/reactivex/observers/a$b;

.field public static final enum SLEEP_100MS:Lio/reactivex/observers/a$b;

.field public static final enum SLEEP_10MS:Lio/reactivex/observers/a$b;

.field public static final enum SLEEP_1MS:Lio/reactivex/observers/a$b;

.field public static final enum SPIN:Lio/reactivex/observers/a$b;

.field public static final enum YIELD:Lio/reactivex/observers/a$b;


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/observers/a$b$a;

    .line 3
    const-string v1, "SPIN"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lio/reactivex/observers/a$b$a;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lio/reactivex/observers/a$b;->SPIN:Lio/reactivex/observers/a$b;

    .line 11
    new-instance v1, Lio/reactivex/observers/a$b$b;

    .line 13
    const-string v3, "YIELD"

    .line 15
    const/4 v4, 0x1

    .line 16
    invoke-direct {v1, v3, v4}, Lio/reactivex/observers/a$b$b;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lio/reactivex/observers/a$b;->YIELD:Lio/reactivex/observers/a$b;

    .line 21
    new-instance v3, Lio/reactivex/observers/a$b$c;

    .line 23
    const-string v5, "SLEEP_1MS"

    .line 25
    const/4 v6, 0x2

    .line 26
    invoke-direct {v3, v5, v6}, Lio/reactivex/observers/a$b$c;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v3, Lio/reactivex/observers/a$b;->SLEEP_1MS:Lio/reactivex/observers/a$b;

    .line 31
    new-instance v5, Lio/reactivex/observers/a$b$d;

    .line 33
    const-string v7, "SLEEP_10MS"

    .line 35
    const/4 v8, 0x3

    .line 36
    invoke-direct {v5, v7, v8}, Lio/reactivex/observers/a$b$d;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v5, Lio/reactivex/observers/a$b;->SLEEP_10MS:Lio/reactivex/observers/a$b;

    .line 41
    new-instance v7, Lio/reactivex/observers/a$b$e;

    .line 43
    const-string v9, "SLEEP_100MS"

    .line 45
    const/4 v10, 0x4

    .line 46
    invoke-direct {v7, v9, v10}, Lio/reactivex/observers/a$b$e;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v7, Lio/reactivex/observers/a$b;->SLEEP_100MS:Lio/reactivex/observers/a$b;

    .line 51
    new-instance v9, Lio/reactivex/observers/a$b$f;

    .line 53
    const-string v11, "SLEEP_1000MS"

    .line 55
    const/4 v12, 0x5

    .line 56
    invoke-direct {v9, v11, v12}, Lio/reactivex/observers/a$b$f;-><init>(Ljava/lang/String;I)V

    .line 59
    sput-object v9, Lio/reactivex/observers/a$b;->SLEEP_1000MS:Lio/reactivex/observers/a$b;

    .line 61
    const/4 v11, 0x6

    .line 62
    new-array v11, v11, [Lio/reactivex/observers/a$b;

    .line 64
    aput-object v0, v11, v2

    .line 66
    aput-object v1, v11, v4

    .line 68
    aput-object v3, v11, v6

    .line 70
    aput-object v5, v11, v8

    .line 72
    aput-object v7, v11, v10

    .line 74
    aput-object v9, v11, v12

    .line 76
    sput-object v11, Lio/reactivex/observers/a$b;->$VALUES:[Lio/reactivex/observers/a$b;

    .line 78
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method constructor <init>(Ljava/lang/String;ILio/reactivex/observers/a$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method static a(I)V
    .locals 2

    .prologue
    .line 1
    int-to-long v0, p0

    .line 2
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-void

    .line 6
    :catch_0
    move-exception p0

    .line 7
    new-instance v0, Ljava/lang/RuntimeException;

    .line 9
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 12
    throw v0
.end method

.method public static valueOf(Ljava/lang/String;)Lio/reactivex/observers/a$b;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lio/reactivex/observers/a$b;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lio/reactivex/observers/a$b;

    .line 9
    return-object p0
.end method

.method public static values()[Lio/reactivex/observers/a$b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lio/reactivex/observers/a$b;->$VALUES:[Lio/reactivex/observers/a$b;

    .line 3
    invoke-virtual {v0}, [Lio/reactivex/observers/a$b;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lio/reactivex/observers/a$b;

    .line 9
    return-object v0
.end method


# virtual methods
.method public abstract run()V
.end method
