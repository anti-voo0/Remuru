.class public final enum Lka/c$b;
.super Ljava/lang/Enum;
.source "KidInitEvent.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lka/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lka/c$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0008\n\u0002\u0008\u000b\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lka/c$b;",
        "",
        "",
        "state",
        "<init>",
        "(Ljava/lang/String;II)V",
        "I",
        "c",
        "()I",
        "SUCCESS",
        "INIT_DEVICE_ERROR",
        "GET_TOKEN_ERROR",
        "NETWORK_ERROR",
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
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Lka/c$b;

.field public static final enum GET_TOKEN_ERROR:Lka/c$b;

.field public static final enum INIT_DEVICE_ERROR:Lka/c$b;

.field public static final enum NETWORK_ERROR:Lka/c$b;

.field public static final enum SUCCESS:Lka/c$b;


# instance fields
.field private final state:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lka/c$b;

    .line 3
    const-string v1, "SUCCESS"

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lka/c$b;-><init>(Ljava/lang/String;II)V

    .line 10
    sput-object v0, Lka/c$b;->SUCCESS:Lka/c$b;

    .line 12
    new-instance v0, Lka/c$b;

    .line 14
    const-string v1, "INIT_DEVICE_ERROR"

    .line 16
    const/4 v2, -0x1

    .line 17
    invoke-direct {v0, v1, v3, v2}, Lka/c$b;-><init>(Ljava/lang/String;II)V

    .line 20
    sput-object v0, Lka/c$b;->INIT_DEVICE_ERROR:Lka/c$b;

    .line 22
    new-instance v0, Lka/c$b;

    .line 24
    const/4 v1, 0x2

    .line 25
    const/4 v2, -0x2

    .line 26
    const-string v3, "GET_TOKEN_ERROR"

    .line 28
    invoke-direct {v0, v3, v1, v2}, Lka/c$b;-><init>(Ljava/lang/String;II)V

    .line 31
    sput-object v0, Lka/c$b;->GET_TOKEN_ERROR:Lka/c$b;

    .line 33
    new-instance v0, Lka/c$b;

    .line 35
    const/4 v1, 0x3

    .line 36
    const/4 v2, -0x3

    .line 37
    const-string v3, "NETWORK_ERROR"

    .line 39
    invoke-direct {v0, v3, v1, v2}, Lka/c$b;-><init>(Ljava/lang/String;II)V

    .line 42
    sput-object v0, Lka/c$b;->NETWORK_ERROR:Lka/c$b;

    .line 44
    invoke-static {}, Lka/c$b;->a()[Lka/c$b;

    .line 47
    move-result-object v0

    .line 48
    sput-object v0, Lka/c$b;->$VALUES:[Lka/c$b;

    .line 50
    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->c([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 53
    move-result-object v0

    .line 54
    sput-object v0, Lka/c$b;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 56
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput p3, p0, Lka/c$b;->state:I

    .line 6
    return-void
.end method

.method private static final synthetic a()[Lka/c$b;
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lka/c$b;->SUCCESS:Lka/c$b;

    .line 3
    sget-object v1, Lka/c$b;->INIT_DEVICE_ERROR:Lka/c$b;

    .line 5
    sget-object v2, Lka/c$b;->GET_TOKEN_ERROR:Lka/c$b;

    .line 7
    sget-object v3, Lka/c$b;->NETWORK_ERROR:Lka/c$b;

    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lka/c$b;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public static b()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries<",
            "Lka/c$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lka/c$b;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lka/c$b;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lka/c$b;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lka/c$b;

    .line 9
    return-object p0
.end method

.method public static values()[Lka/c$b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lka/c$b;->$VALUES:[Lka/c$b;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lka/c$b;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lka/c$b;->state:I

    .line 3
    return v0
.end method
