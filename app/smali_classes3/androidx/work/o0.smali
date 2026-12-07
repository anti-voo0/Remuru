.class public final enum Landroidx/work/o0;
.super Ljava/lang/Enum;
.source "OutOfQuotaPolicy.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/work/o0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0005\u0008\u0086\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Landroidx/work/o0;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "RUN_AS_NON_EXPEDITED_WORK_REQUEST",
        "DROP_WORK_REQUEST",
        "work-runtime_release"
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
.field private static final synthetic $VALUES:[Landroidx/work/o0;

.field public static final enum DROP_WORK_REQUEST:Landroidx/work/o0;

.field public static final enum RUN_AS_NON_EXPEDITED_WORK_REQUEST:Landroidx/work/o0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/work/o0;

    .line 3
    const-string v1, "RUN_AS_NON_EXPEDITED_WORK_REQUEST"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Landroidx/work/o0;->RUN_AS_NON_EXPEDITED_WORK_REQUEST:Landroidx/work/o0;

    .line 11
    new-instance v0, Landroidx/work/o0;

    .line 13
    const-string v1, "DROP_WORK_REQUEST"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Landroidx/work/o0;->DROP_WORK_REQUEST:Landroidx/work/o0;

    .line 21
    invoke-static {}, Landroidx/work/o0;->a()[Landroidx/work/o0;

    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Landroidx/work/o0;->$VALUES:[Landroidx/work/o0;

    .line 27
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

.method private static final synthetic a()[Landroidx/work/o0;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/work/o0;->RUN_AS_NON_EXPEDITED_WORK_REQUEST:Landroidx/work/o0;

    .line 3
    sget-object v1, Landroidx/work/o0;->DROP_WORK_REQUEST:Landroidx/work/o0;

    .line 5
    filled-new-array {v0, v1}, [Landroidx/work/o0;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/work/o0;
    .locals 1

    .prologue
    .line 1
    const-class v0, Landroidx/work/o0;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/work/o0;

    .line 9
    return-object p0
.end method

.method public static values()[Landroidx/work/o0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/work/o0;->$VALUES:[Landroidx/work/o0;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Landroidx/work/o0;

    .line 9
    return-object v0
.end method
