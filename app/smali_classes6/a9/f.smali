.class public final enum La9/f;
.super Ljava/lang/Enum;
.source "MessageEntity.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "La9/f;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\u0008\u000b\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000c\u00a8\u0006\r"
    }
    d2 = {
        "La9/f;",
        "",
        "",
        "value",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "Ljava/lang/String;",
        "c",
        "()Ljava/lang/String;",
        "TEXT",
        "VOIP",
        "GROUP_TIP",
        "CUSTOM",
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

.field private static final synthetic $VALUES:[La9/f;

.field public static final enum CUSTOM:La9/f;

.field public static final enum GROUP_TIP:La9/f;

.field public static final enum TEXT:La9/f;

.field public static final enum VOIP:La9/f;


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
    new-instance v0, La9/f;

    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "text"

    .line 6
    const-string v3, "TEXT"

    .line 8
    invoke-direct {v0, v3, v1, v2}, La9/f;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 11
    sput-object v0, La9/f;->TEXT:La9/f;

    .line 13
    new-instance v0, La9/f;

    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "rsvoip"

    .line 18
    const-string v3, "VOIP"

    .line 20
    invoke-direct {v0, v3, v1, v2}, La9/f;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 23
    sput-object v0, La9/f;->VOIP:La9/f;

    .line 25
    new-instance v0, La9/f;

    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "grouptip"

    .line 30
    const-string v3, "GROUP_TIP"

    .line 32
    invoke-direct {v0, v3, v1, v2}, La9/f;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 35
    sput-object v0, La9/f;->GROUP_TIP:La9/f;

    .line 37
    new-instance v0, La9/f;

    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "custom"

    .line 42
    const-string v3, "CUSTOM"

    .line 44
    invoke-direct {v0, v3, v1, v2}, La9/f;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 47
    sput-object v0, La9/f;->CUSTOM:La9/f;

    .line 49
    invoke-static {}, La9/f;->a()[La9/f;

    .line 52
    move-result-object v0

    .line 53
    sput-object v0, La9/f;->$VALUES:[La9/f;

    .line 55
    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->c([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 58
    move-result-object v0

    .line 59
    sput-object v0, La9/f;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 61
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
    iput-object p3, p0, La9/f;->value:Ljava/lang/String;

    .line 6
    return-void
.end method

.method private static final synthetic a()[La9/f;
    .locals 4

    .prologue
    .line 1
    sget-object v0, La9/f;->TEXT:La9/f;

    .line 3
    sget-object v1, La9/f;->VOIP:La9/f;

    .line 5
    sget-object v2, La9/f;->GROUP_TIP:La9/f;

    .line 7
    sget-object v3, La9/f;->CUSTOM:La9/f;

    .line 9
    filled-new-array {v0, v1, v2, v3}, [La9/f;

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
            "La9/f;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, La9/f;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)La9/f;
    .locals 1

    .prologue
    .line 1
    const-class v0, La9/f;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, La9/f;

    .line 9
    return-object p0
.end method

.method public static values()[La9/f;
    .locals 1

    .prologue
    .line 1
    sget-object v0, La9/f;->$VALUES:[La9/f;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [La9/f;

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
    iget-object v0, p0, La9/f;->value:Ljava/lang/String;

    .line 3
    return-object v0
.end method
