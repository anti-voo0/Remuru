.class public final enum Landroidx/constraintlayout/compose/b2;
.super Ljava/lang/Enum;
.source "MotionLayout.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/constraintlayout/compose/b2;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0006\u0008\u0086\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/b2;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "NONE",
        "SHOW_ALL",
        "UNKNOWN",
        "constraintlayout-compose_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final synthetic $VALUES:[Landroidx/constraintlayout/compose/b2;

.field public static final enum NONE:Landroidx/constraintlayout/compose/b2;

.field public static final enum SHOW_ALL:Landroidx/constraintlayout/compose/b2;

.field public static final enum UNKNOWN:Landroidx/constraintlayout/compose/b2;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/b2;

    .line 3
    const-string v1, "NONE"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Landroidx/constraintlayout/compose/b2;->NONE:Landroidx/constraintlayout/compose/b2;

    .line 11
    new-instance v0, Landroidx/constraintlayout/compose/b2;

    .line 13
    const-string v1, "SHOW_ALL"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Landroidx/constraintlayout/compose/b2;->SHOW_ALL:Landroidx/constraintlayout/compose/b2;

    .line 21
    new-instance v0, Landroidx/constraintlayout/compose/b2;

    .line 23
    const-string v1, "UNKNOWN"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Landroidx/constraintlayout/compose/b2;->UNKNOWN:Landroidx/constraintlayout/compose/b2;

    .line 31
    invoke-static {}, Landroidx/constraintlayout/compose/b2;->a()[Landroidx/constraintlayout/compose/b2;

    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Landroidx/constraintlayout/compose/b2;->$VALUES:[Landroidx/constraintlayout/compose/b2;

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

.method private static final synthetic a()[Landroidx/constraintlayout/compose/b2;
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/compose/b2;->NONE:Landroidx/constraintlayout/compose/b2;

    .line 3
    sget-object v1, Landroidx/constraintlayout/compose/b2;->SHOW_ALL:Landroidx/constraintlayout/compose/b2;

    .line 5
    sget-object v2, Landroidx/constraintlayout/compose/b2;->UNKNOWN:Landroidx/constraintlayout/compose/b2;

    .line 7
    filled-new-array {v0, v1, v2}, [Landroidx/constraintlayout/compose/b2;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/constraintlayout/compose/b2;
    .locals 1

    .prologue
    .line 1
    const-class v0, Landroidx/constraintlayout/compose/b2;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/constraintlayout/compose/b2;

    .line 9
    return-object p0
.end method

.method public static values()[Landroidx/constraintlayout/compose/b2;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/compose/b2;->$VALUES:[Landroidx/constraintlayout/compose/b2;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Landroidx/constraintlayout/compose/b2;

    .line 9
    return-object v0
.end method
