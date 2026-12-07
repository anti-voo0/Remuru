.class public abstract enum Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;
.super Ljava/lang/Enum;
.source "CycleDetectingLockFactory.java"

# interfaces
.implements Lcom/google/common/util/concurrent/CycleDetectingLockFactory$j;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/util/concurrent/CycleDetectingLockFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4409
    name = "i"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;",
        ">;",
        "Lcom/google/common/util/concurrent/CycleDetectingLockFactory$j;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;

.field public static final enum DISABLED:Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;

.field public static final enum THROW:Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;

.field public static final enum WARN:Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i$a;

    .line 3
    const-string v1, "THROW"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i$a;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;->THROW:Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;

    .line 11
    new-instance v0, Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i$b;

    .line 13
    const-string v1, "WARN"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i$b;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;->WARN:Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;

    .line 21
    new-instance v0, Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i$c;

    .line 23
    const-string v1, "DISABLED"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i$c;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;->DISABLED:Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;

    .line 31
    invoke-static {}, Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;->b()[Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;

    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;->$VALUES:[Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;

    .line 37
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            "$enum$name",
            "$enum$ordinal"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method constructor <init>(Ljava/lang/String;ILcom/google/common/util/concurrent/CycleDetectingLockFactory$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method private static synthetic b()[Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;->THROW:Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;

    .line 3
    sget-object v1, Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;->WARN:Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;

    .line 5
    sget-object v2, Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;->DISABLED:Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;

    .line 7
    filled-new-array {v0, v1, v2}, [Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8000
        }
        names = {
            "name"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;->$VALUES:[Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;

    .line 3
    invoke-virtual {v0}, [Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/common/util/concurrent/CycleDetectingLockFactory$i;

    .line 9
    return-object v0
.end method
