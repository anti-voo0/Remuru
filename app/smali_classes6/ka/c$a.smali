.class public final Lka/c$a;
.super Ljava/lang/Object;
.source "KidInitEvent.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lka/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lka/c$a;",
        "",
        "<init>",
        "()V",
        "",
        "state",
        "",
        "a",
        "(I)Ljava/lang/String;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(I)Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lka/c$b;->SUCCESS:Lka/c$b;

    .line 3
    invoke-virtual {v0}, Lka/c$b;->c()I

    .line 6
    move-result v0

    .line 7
    if-ne p1, v0, :cond_0

    .line 9
    const-string p1, "SUCCESS"

    .line 11
    return-object p1

    .line 12
    :cond_0
    sget-object v0, Lka/c$b;->INIT_DEVICE_ERROR:Lka/c$b;

    .line 14
    invoke-virtual {v0}, Lka/c$b;->c()I

    .line 17
    move-result v0

    .line 18
    if-ne p1, v0, :cond_1

    .line 20
    const-string p1, "INIT_DEVICE_ERROR"

    .line 22
    return-object p1

    .line 23
    :cond_1
    sget-object v0, Lka/c$b;->GET_TOKEN_ERROR:Lka/c$b;

    .line 25
    invoke-virtual {v0}, Lka/c$b;->c()I

    .line 28
    move-result v0

    .line 29
    if-ne p1, v0, :cond_2

    .line 31
    const-string p1, "GET_TOKEN_ERROR"

    .line 33
    return-object p1

    .line 34
    :cond_2
    sget-object v0, Lka/c$b;->NETWORK_ERROR:Lka/c$b;

    .line 36
    invoke-virtual {v0}, Lka/c$b;->c()I

    .line 39
    move-result v0

    .line 40
    if-ne p1, v0, :cond_3

    .line 42
    const-string p1, "NETWORK_ERROR"

    .line 44
    return-object p1

    .line 45
    :cond_3
    const-string p1, "Unknown state"

    .line 47
    return-object p1
.end method
