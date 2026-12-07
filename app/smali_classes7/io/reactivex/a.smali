.class public final enum Lio/reactivex/a;
.super Ljava/lang/Enum;
.source "BackpressureOverflowStrategy.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lio/reactivex/a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lio/reactivex/a;

.field public static final enum DROP_LATEST:Lio/reactivex/a;

.field public static final enum DROP_OLDEST:Lio/reactivex/a;

.field public static final enum ERROR:Lio/reactivex/a;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/a;

    .line 3
    const-string v1, "ERROR"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lio/reactivex/a;->ERROR:Lio/reactivex/a;

    .line 11
    new-instance v1, Lio/reactivex/a;

    .line 13
    const-string v2, "DROP_OLDEST"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lio/reactivex/a;->DROP_OLDEST:Lio/reactivex/a;

    .line 21
    new-instance v2, Lio/reactivex/a;

    .line 23
    const-string v3, "DROP_LATEST"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v2, Lio/reactivex/a;->DROP_LATEST:Lio/reactivex/a;

    .line 31
    filled-new-array {v0, v1, v2}, [Lio/reactivex/a;

    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lio/reactivex/a;->$VALUES:[Lio/reactivex/a;

    .line 37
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

    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lio/reactivex/a;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lio/reactivex/a;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lio/reactivex/a;

    .line 9
    return-object p0
.end method

.method public static values()[Lio/reactivex/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lio/reactivex/a;->$VALUES:[Lio/reactivex/a;

    .line 3
    invoke-virtual {v0}, [Lio/reactivex/a;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lio/reactivex/a;

    .line 9
    return-object v0
.end method
