.class public final enum Landroidx/compose/ui/node/l0$e;
.super Ljava/lang/Enum;
.source "LayoutNode.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/node/l0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/compose/ui/node/l0$e;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0008\u0008\u0080\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006j\u0002\u0008\u0007j\u0002\u0008\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/compose/ui/node/l0$e;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "Measuring",
        "LookaheadMeasuring",
        "LayingOut",
        "LookaheadLayingOut",
        "Idle",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Landroidx/compose/ui/node/l0$e;

.field public static final enum Idle:Landroidx/compose/ui/node/l0$e;

.field public static final enum LayingOut:Landroidx/compose/ui/node/l0$e;

.field public static final enum LookaheadLayingOut:Landroidx/compose/ui/node/l0$e;

.field public static final enum LookaheadMeasuring:Landroidx/compose/ui/node/l0$e;

.field public static final enum Measuring:Landroidx/compose/ui/node/l0$e;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/node/l0$e;

    .line 3
    const-string v1, "Measuring"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Landroidx/compose/ui/node/l0$e;->Measuring:Landroidx/compose/ui/node/l0$e;

    .line 11
    new-instance v0, Landroidx/compose/ui/node/l0$e;

    .line 13
    const-string v1, "LookaheadMeasuring"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Landroidx/compose/ui/node/l0$e;->LookaheadMeasuring:Landroidx/compose/ui/node/l0$e;

    .line 21
    new-instance v0, Landroidx/compose/ui/node/l0$e;

    .line 23
    const-string v1, "LayingOut"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Landroidx/compose/ui/node/l0$e;->LayingOut:Landroidx/compose/ui/node/l0$e;

    .line 31
    new-instance v0, Landroidx/compose/ui/node/l0$e;

    .line 33
    const-string v1, "LookaheadLayingOut"

    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v0, Landroidx/compose/ui/node/l0$e;->LookaheadLayingOut:Landroidx/compose/ui/node/l0$e;

    .line 41
    new-instance v0, Landroidx/compose/ui/node/l0$e;

    .line 43
    const-string v1, "Idle"

    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v0, Landroidx/compose/ui/node/l0$e;->Idle:Landroidx/compose/ui/node/l0$e;

    .line 51
    invoke-static {}, Landroidx/compose/ui/node/l0$e;->a()[Landroidx/compose/ui/node/l0$e;

    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Landroidx/compose/ui/node/l0$e;->$VALUES:[Landroidx/compose/ui/node/l0$e;

    .line 57
    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->c([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 60
    move-result-object v0

    .line 61
    sput-object v0, Landroidx/compose/ui/node/l0$e;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 63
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

.method private static final synthetic a()[Landroidx/compose/ui/node/l0$e;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/l0$e;->Measuring:Landroidx/compose/ui/node/l0$e;

    .line 3
    sget-object v1, Landroidx/compose/ui/node/l0$e;->LookaheadMeasuring:Landroidx/compose/ui/node/l0$e;

    .line 5
    sget-object v2, Landroidx/compose/ui/node/l0$e;->LayingOut:Landroidx/compose/ui/node/l0$e;

    .line 7
    sget-object v3, Landroidx/compose/ui/node/l0$e;->LookaheadLayingOut:Landroidx/compose/ui/node/l0$e;

    .line 9
    sget-object v4, Landroidx/compose/ui/node/l0$e;->Idle:Landroidx/compose/ui/node/l0$e;

    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Landroidx/compose/ui/node/l0$e;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public static b()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries<",
            "Landroidx/compose/ui/node/l0$e;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/l0$e;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/compose/ui/node/l0$e;
    .locals 1

    .prologue
    .line 1
    const-class v0, Landroidx/compose/ui/node/l0$e;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/compose/ui/node/l0$e;

    .line 9
    return-object p0
.end method

.method public static values()[Landroidx/compose/ui/node/l0$e;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/l0$e;->$VALUES:[Landroidx/compose/ui/node/l0$e;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Landroidx/compose/ui/node/l0$e;

    .line 9
    return-object v0
.end method
