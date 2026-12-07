.class public final enum Landroidx/compose/runtime/x5;
.super Ljava/lang/Enum;
.source "PausableComposition.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/compose/runtime/x5;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\n\u0008\u0080\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006j\u0002\u0008\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/runtime/x5;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "Invalid",
        "Cancelled",
        "InitialPending",
        "RecomposePending",
        "Recomposing",
        "ApplyPending",
        "Applied",
        "runtime"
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

.field private static final synthetic $VALUES:[Landroidx/compose/runtime/x5;

.field public static final enum Applied:Landroidx/compose/runtime/x5;

.field public static final enum ApplyPending:Landroidx/compose/runtime/x5;

.field public static final enum Cancelled:Landroidx/compose/runtime/x5;

.field public static final enum InitialPending:Landroidx/compose/runtime/x5;

.field public static final enum Invalid:Landroidx/compose/runtime/x5;

.field public static final enum RecomposePending:Landroidx/compose/runtime/x5;

.field public static final enum Recomposing:Landroidx/compose/runtime/x5;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/x5;

    .line 3
    const-string v1, "Invalid"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Landroidx/compose/runtime/x5;->Invalid:Landroidx/compose/runtime/x5;

    .line 11
    new-instance v0, Landroidx/compose/runtime/x5;

    .line 13
    const-string v1, "Cancelled"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Landroidx/compose/runtime/x5;->Cancelled:Landroidx/compose/runtime/x5;

    .line 21
    new-instance v0, Landroidx/compose/runtime/x5;

    .line 23
    const-string v1, "InitialPending"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Landroidx/compose/runtime/x5;->InitialPending:Landroidx/compose/runtime/x5;

    .line 31
    new-instance v0, Landroidx/compose/runtime/x5;

    .line 33
    const-string v1, "RecomposePending"

    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v0, Landroidx/compose/runtime/x5;->RecomposePending:Landroidx/compose/runtime/x5;

    .line 41
    new-instance v0, Landroidx/compose/runtime/x5;

    .line 43
    const-string v1, "Recomposing"

    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v0, Landroidx/compose/runtime/x5;->Recomposing:Landroidx/compose/runtime/x5;

    .line 51
    new-instance v0, Landroidx/compose/runtime/x5;

    .line 53
    const-string v1, "ApplyPending"

    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 59
    sput-object v0, Landroidx/compose/runtime/x5;->ApplyPending:Landroidx/compose/runtime/x5;

    .line 61
    new-instance v0, Landroidx/compose/runtime/x5;

    .line 63
    const-string v1, "Applied"

    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 69
    sput-object v0, Landroidx/compose/runtime/x5;->Applied:Landroidx/compose/runtime/x5;

    .line 71
    invoke-static {}, Landroidx/compose/runtime/x5;->a()[Landroidx/compose/runtime/x5;

    .line 74
    move-result-object v0

    .line 75
    sput-object v0, Landroidx/compose/runtime/x5;->$VALUES:[Landroidx/compose/runtime/x5;

    .line 77
    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->c([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 80
    move-result-object v0

    .line 81
    sput-object v0, Landroidx/compose/runtime/x5;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 83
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

.method private static final synthetic a()[Landroidx/compose/runtime/x5;
    .locals 7

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/x5;->Invalid:Landroidx/compose/runtime/x5;

    .line 3
    sget-object v1, Landroidx/compose/runtime/x5;->Cancelled:Landroidx/compose/runtime/x5;

    .line 5
    sget-object v2, Landroidx/compose/runtime/x5;->InitialPending:Landroidx/compose/runtime/x5;

    .line 7
    sget-object v3, Landroidx/compose/runtime/x5;->RecomposePending:Landroidx/compose/runtime/x5;

    .line 9
    sget-object v4, Landroidx/compose/runtime/x5;->Recomposing:Landroidx/compose/runtime/x5;

    .line 11
    sget-object v5, Landroidx/compose/runtime/x5;->ApplyPending:Landroidx/compose/runtime/x5;

    .line 13
    sget-object v6, Landroidx/compose/runtime/x5;->Applied:Landroidx/compose/runtime/x5;

    .line 15
    filled-new-array/range {v0 .. v6}, [Landroidx/compose/runtime/x5;

    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public static b()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries<",
            "Landroidx/compose/runtime/x5;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/x5;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/compose/runtime/x5;
    .locals 1

    .prologue
    .line 1
    const-class v0, Landroidx/compose/runtime/x5;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/compose/runtime/x5;

    .line 9
    return-object p0
.end method

.method public static values()[Landroidx/compose/runtime/x5;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/x5;->$VALUES:[Landroidx/compose/runtime/x5;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Landroidx/compose/runtime/x5;

    .line 9
    return-object v0
.end method
