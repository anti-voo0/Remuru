.class public final enum La9/i$a;
.super Ljava/lang/Enum;
.source "VoipMessage.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = La9/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La9/i$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "La9/i$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\u0008\u0013\u0008\u0086\u0081\u0002\u0018\u0000 \t2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012j\u0002\u0008\u0013j\u0002\u0008\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "La9/i$a;",
        "",
        "",
        "value",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "Ljava/lang/String;",
        "c",
        "()Ljava/lang/String;",
        "Companion",
        "a",
        "WAITING",
        "NO_ANSWERED",
        "CANCELLED",
        "DECLINED",
        "ANSWERED",
        "ENDED",
        "ABNORMAL_ENDED",
        "PEER_ANSWERING",
        "NETWORK_ERROR",
        "NETWORK_ERROR_BY_PEER",
        "common_release"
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

.field private static final synthetic $VALUES:[La9/i$a;

.field public static final enum ABNORMAL_ENDED:La9/i$a;

.field public static final enum ANSWERED:La9/i$a;

.field public static final enum CANCELLED:La9/i$a;

.field public static final Companion:La9/i$a$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final enum DECLINED:La9/i$a;

.field public static final enum ENDED:La9/i$a;

.field public static final enum NETWORK_ERROR:La9/i$a;

.field public static final enum NETWORK_ERROR_BY_PEER:La9/i$a;

.field public static final enum NO_ANSWERED:La9/i$a;

.field public static final enum PEER_ANSWERING:La9/i$a;

.field public static final enum WAITING:La9/i$a;


# instance fields
.field private final value:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, La9/i$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "Waiting"

    .line 6
    const-string v3, "WAITING"

    .line 8
    invoke-direct {v0, v3, v1, v2}, La9/i$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 11
    sput-object v0, La9/i$a;->WAITING:La9/i$a;

    .line 13
    new-instance v0, La9/i$a;

    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "NoAnswered"

    .line 18
    const-string v3, "NO_ANSWERED"

    .line 20
    invoke-direct {v0, v3, v1, v2}, La9/i$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 23
    sput-object v0, La9/i$a;->NO_ANSWERED:La9/i$a;

    .line 25
    new-instance v0, La9/i$a;

    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "Cancelled"

    .line 30
    const-string v3, "CANCELLED"

    .line 32
    invoke-direct {v0, v3, v1, v2}, La9/i$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 35
    sput-object v0, La9/i$a;->CANCELLED:La9/i$a;

    .line 37
    new-instance v0, La9/i$a;

    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "Declined"

    .line 42
    const-string v3, "DECLINED"

    .line 44
    invoke-direct {v0, v3, v1, v2}, La9/i$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 47
    sput-object v0, La9/i$a;->DECLINED:La9/i$a;

    .line 49
    new-instance v0, La9/i$a;

    .line 51
    const/4 v1, 0x4

    .line 52
    const-string v2, "Answered"

    .line 54
    const-string v3, "ANSWERED"

    .line 56
    invoke-direct {v0, v3, v1, v2}, La9/i$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 59
    sput-object v0, La9/i$a;->ANSWERED:La9/i$a;

    .line 61
    new-instance v0, La9/i$a;

    .line 63
    const/4 v1, 0x5

    .line 64
    const-string v2, "Ended"

    .line 66
    const-string v3, "ENDED"

    .line 68
    invoke-direct {v0, v3, v1, v2}, La9/i$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 71
    sput-object v0, La9/i$a;->ENDED:La9/i$a;

    .line 73
    new-instance v0, La9/i$a;

    .line 75
    const/4 v1, 0x6

    .line 76
    const-string v2, "AbnormalEnded"

    .line 78
    const-string v3, "ABNORMAL_ENDED"

    .line 80
    invoke-direct {v0, v3, v1, v2}, La9/i$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 83
    sput-object v0, La9/i$a;->ABNORMAL_ENDED:La9/i$a;

    .line 85
    new-instance v0, La9/i$a;

    .line 87
    const/4 v1, 0x7

    .line 88
    const-string v2, "PeerAnswering"

    .line 90
    const-string v3, "PEER_ANSWERING"

    .line 92
    invoke-direct {v0, v3, v1, v2}, La9/i$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 95
    sput-object v0, La9/i$a;->PEER_ANSWERING:La9/i$a;

    .line 97
    new-instance v0, La9/i$a;

    .line 99
    const/16 v1, 0x8

    .line 101
    const-string v2, "NetworkError"

    .line 103
    const-string v3, "NETWORK_ERROR"

    .line 105
    invoke-direct {v0, v3, v1, v2}, La9/i$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 108
    sput-object v0, La9/i$a;->NETWORK_ERROR:La9/i$a;

    .line 110
    new-instance v0, La9/i$a;

    .line 112
    const/16 v1, 0x9

    .line 114
    const-string v2, "NetworkErrorByPeer"

    .line 116
    const-string v3, "NETWORK_ERROR_BY_PEER"

    .line 118
    invoke-direct {v0, v3, v1, v2}, La9/i$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 121
    sput-object v0, La9/i$a;->NETWORK_ERROR_BY_PEER:La9/i$a;

    .line 123
    invoke-static {}, La9/i$a;->a()[La9/i$a;

    .line 126
    move-result-object v0

    .line 127
    sput-object v0, La9/i$a;->$VALUES:[La9/i$a;

    .line 129
    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->c([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 132
    move-result-object v0

    .line 133
    sput-object v0, La9/i$a;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 135
    new-instance v0, La9/i$a$a;

    .line 137
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 140
    sput-object v0, La9/i$a;->Companion:La9/i$a$a;

    .line 142
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput-object p3, p0, La9/i$a;->value:Ljava/lang/String;

    .line 6
    return-void
.end method

.method private static final synthetic a()[La9/i$a;
    .locals 10

    .prologue
    .line 1
    sget-object v0, La9/i$a;->WAITING:La9/i$a;

    .line 3
    sget-object v1, La9/i$a;->NO_ANSWERED:La9/i$a;

    .line 5
    sget-object v2, La9/i$a;->CANCELLED:La9/i$a;

    .line 7
    sget-object v3, La9/i$a;->DECLINED:La9/i$a;

    .line 9
    sget-object v4, La9/i$a;->ANSWERED:La9/i$a;

    .line 11
    sget-object v5, La9/i$a;->ENDED:La9/i$a;

    .line 13
    sget-object v6, La9/i$a;->ABNORMAL_ENDED:La9/i$a;

    .line 15
    sget-object v7, La9/i$a;->PEER_ANSWERING:La9/i$a;

    .line 17
    sget-object v8, La9/i$a;->NETWORK_ERROR:La9/i$a;

    .line 19
    sget-object v9, La9/i$a;->NETWORK_ERROR_BY_PEER:La9/i$a;

    .line 21
    filled-new-array/range {v0 .. v9}, [La9/i$a;

    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method public static b()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries<",
            "La9/i$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, La9/i$a;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)La9/i$a;
    .locals 1

    .prologue
    .line 1
    const-class v0, La9/i$a;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, La9/i$a;

    .line 9
    return-object p0
.end method

.method public static values()[La9/i$a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, La9/i$a;->$VALUES:[La9/i$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [La9/i$a;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final c()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, La9/i$a;->value:Ljava/lang/String;

    .line 3
    return-object v0
.end method
