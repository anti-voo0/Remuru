.class public final enum Landroidx/compose/foundation/text/input/internal/undo/a;
.super Ljava/lang/Enum;
.source "TextUndoOperation.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/compose/foundation/text/input/internal/undo/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0007\u0008\u0080\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006j\u0002\u0008\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/undo/a;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "Start",
        "End",
        "Inner",
        "NotByUser",
        "foundation"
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

.field private static final synthetic $VALUES:[Landroidx/compose/foundation/text/input/internal/undo/a;

.field public static final enum End:Landroidx/compose/foundation/text/input/internal/undo/a;

.field public static final enum Inner:Landroidx/compose/foundation/text/input/internal/undo/a;

.field public static final enum NotByUser:Landroidx/compose/foundation/text/input/internal/undo/a;

.field public static final enum Start:Landroidx/compose/foundation/text/input/internal/undo/a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/undo/a;

    .line 3
    const-string v1, "Start"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Landroidx/compose/foundation/text/input/internal/undo/a;->Start:Landroidx/compose/foundation/text/input/internal/undo/a;

    .line 11
    new-instance v0, Landroidx/compose/foundation/text/input/internal/undo/a;

    .line 13
    const-string v1, "End"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Landroidx/compose/foundation/text/input/internal/undo/a;->End:Landroidx/compose/foundation/text/input/internal/undo/a;

    .line 21
    new-instance v0, Landroidx/compose/foundation/text/input/internal/undo/a;

    .line 23
    const-string v1, "Inner"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Landroidx/compose/foundation/text/input/internal/undo/a;->Inner:Landroidx/compose/foundation/text/input/internal/undo/a;

    .line 31
    new-instance v0, Landroidx/compose/foundation/text/input/internal/undo/a;

    .line 33
    const-string v1, "NotByUser"

    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v0, Landroidx/compose/foundation/text/input/internal/undo/a;->NotByUser:Landroidx/compose/foundation/text/input/internal/undo/a;

    .line 41
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/undo/a;->a()[Landroidx/compose/foundation/text/input/internal/undo/a;

    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Landroidx/compose/foundation/text/input/internal/undo/a;->$VALUES:[Landroidx/compose/foundation/text/input/internal/undo/a;

    .line 47
    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->c([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Landroidx/compose/foundation/text/input/internal/undo/a;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 53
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

.method private static final synthetic a()[Landroidx/compose/foundation/text/input/internal/undo/a;
    .locals 4

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/input/internal/undo/a;->Start:Landroidx/compose/foundation/text/input/internal/undo/a;

    .line 3
    sget-object v1, Landroidx/compose/foundation/text/input/internal/undo/a;->End:Landroidx/compose/foundation/text/input/internal/undo/a;

    .line 5
    sget-object v2, Landroidx/compose/foundation/text/input/internal/undo/a;->Inner:Landroidx/compose/foundation/text/input/internal/undo/a;

    .line 7
    sget-object v3, Landroidx/compose/foundation/text/input/internal/undo/a;->NotByUser:Landroidx/compose/foundation/text/input/internal/undo/a;

    .line 9
    filled-new-array {v0, v1, v2, v3}, [Landroidx/compose/foundation/text/input/internal/undo/a;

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
            "Landroidx/compose/foundation/text/input/internal/undo/a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/input/internal/undo/a;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/compose/foundation/text/input/internal/undo/a;
    .locals 1

    .prologue
    .line 1
    const-class v0, Landroidx/compose/foundation/text/input/internal/undo/a;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/compose/foundation/text/input/internal/undo/a;

    .line 9
    return-object p0
.end method

.method public static values()[Landroidx/compose/foundation/text/input/internal/undo/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/input/internal/undo/a;->$VALUES:[Landroidx/compose/foundation/text/input/internal/undo/a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Landroidx/compose/foundation/text/input/internal/undo/a;

    .line 9
    return-object v0
.end method
