.class public final enum Landroidx/sqlite/db/framework/h$c$b;
.super Ljava/lang/Enum;
.source "FrameworkSQLiteOpenHelper.android.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/sqlite/db/framework/h$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/sqlite/db/framework/h$c$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0008\u0008\u0080\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006j\u0002\u0008\u0007j\u0002\u0008\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/sqlite/db/framework/h$c$b;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "ON_CONFIGURE",
        "ON_CREATE",
        "ON_UPGRADE",
        "ON_DOWNGRADE",
        "ON_OPEN",
        "sqlite-framework"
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

.field private static final synthetic $VALUES:[Landroidx/sqlite/db/framework/h$c$b;

.field public static final enum ON_CONFIGURE:Landroidx/sqlite/db/framework/h$c$b;

.field public static final enum ON_CREATE:Landroidx/sqlite/db/framework/h$c$b;

.field public static final enum ON_DOWNGRADE:Landroidx/sqlite/db/framework/h$c$b;

.field public static final enum ON_OPEN:Landroidx/sqlite/db/framework/h$c$b;

.field public static final enum ON_UPGRADE:Landroidx/sqlite/db/framework/h$c$b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/sqlite/db/framework/h$c$b;

    .line 3
    const-string v1, "ON_CONFIGURE"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Landroidx/sqlite/db/framework/h$c$b;->ON_CONFIGURE:Landroidx/sqlite/db/framework/h$c$b;

    .line 11
    new-instance v0, Landroidx/sqlite/db/framework/h$c$b;

    .line 13
    const-string v1, "ON_CREATE"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Landroidx/sqlite/db/framework/h$c$b;->ON_CREATE:Landroidx/sqlite/db/framework/h$c$b;

    .line 21
    new-instance v0, Landroidx/sqlite/db/framework/h$c$b;

    .line 23
    const-string v1, "ON_UPGRADE"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Landroidx/sqlite/db/framework/h$c$b;->ON_UPGRADE:Landroidx/sqlite/db/framework/h$c$b;

    .line 31
    new-instance v0, Landroidx/sqlite/db/framework/h$c$b;

    .line 33
    const-string v1, "ON_DOWNGRADE"

    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v0, Landroidx/sqlite/db/framework/h$c$b;->ON_DOWNGRADE:Landroidx/sqlite/db/framework/h$c$b;

    .line 41
    new-instance v0, Landroidx/sqlite/db/framework/h$c$b;

    .line 43
    const-string v1, "ON_OPEN"

    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v0, Landroidx/sqlite/db/framework/h$c$b;->ON_OPEN:Landroidx/sqlite/db/framework/h$c$b;

    .line 51
    invoke-static {}, Landroidx/sqlite/db/framework/h$c$b;->a()[Landroidx/sqlite/db/framework/h$c$b;

    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Landroidx/sqlite/db/framework/h$c$b;->$VALUES:[Landroidx/sqlite/db/framework/h$c$b;

    .line 57
    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->c([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 60
    move-result-object v0

    .line 61
    sput-object v0, Landroidx/sqlite/db/framework/h$c$b;->$ENTRIES:Lkotlin/enums/EnumEntries;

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

.method private static final synthetic a()[Landroidx/sqlite/db/framework/h$c$b;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Landroidx/sqlite/db/framework/h$c$b;->ON_CONFIGURE:Landroidx/sqlite/db/framework/h$c$b;

    .line 3
    sget-object v1, Landroidx/sqlite/db/framework/h$c$b;->ON_CREATE:Landroidx/sqlite/db/framework/h$c$b;

    .line 5
    sget-object v2, Landroidx/sqlite/db/framework/h$c$b;->ON_UPGRADE:Landroidx/sqlite/db/framework/h$c$b;

    .line 7
    sget-object v3, Landroidx/sqlite/db/framework/h$c$b;->ON_DOWNGRADE:Landroidx/sqlite/db/framework/h$c$b;

    .line 9
    sget-object v4, Landroidx/sqlite/db/framework/h$c$b;->ON_OPEN:Landroidx/sqlite/db/framework/h$c$b;

    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Landroidx/sqlite/db/framework/h$c$b;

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
            "Landroidx/sqlite/db/framework/h$c$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/sqlite/db/framework/h$c$b;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/sqlite/db/framework/h$c$b;
    .locals 1

    .prologue
    .line 1
    const-class v0, Landroidx/sqlite/db/framework/h$c$b;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/sqlite/db/framework/h$c$b;

    .line 9
    return-object p0
.end method

.method public static values()[Landroidx/sqlite/db/framework/h$c$b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/sqlite/db/framework/h$c$b;->$VALUES:[Landroidx/sqlite/db/framework/h$c$b;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Landroidx/sqlite/db/framework/h$c$b;

    .line 9
    return-object v0
.end method
