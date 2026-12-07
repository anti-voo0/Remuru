.class abstract enum Lcom/google/common/graph/t1$f;
.super Ljava/lang/Enum;
.source "Traverser.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/graph/t1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x440a
    name = "f"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/common/graph/t1$f;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/google/common/graph/t1$f;

.field public static final enum BACK:Lcom/google/common/graph/t1$f;

.field public static final enum FRONT:Lcom/google/common/graph/t1$f;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/graph/t1$f$a;

    .line 3
    const-string v1, "FRONT"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/google/common/graph/t1$f$a;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lcom/google/common/graph/t1$f;->FRONT:Lcom/google/common/graph/t1$f;

    .line 11
    new-instance v0, Lcom/google/common/graph/t1$f$b;

    .line 13
    const-string v1, "BACK"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/google/common/graph/t1$f$b;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Lcom/google/common/graph/t1$f;->BACK:Lcom/google/common/graph/t1$f;

    .line 21
    invoke-static {}, Lcom/google/common/graph/t1$f;->a()[Lcom/google/common/graph/t1$f;

    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/google/common/graph/t1$f;->$VALUES:[Lcom/google/common/graph/t1$f;

    .line 27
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

.method constructor <init>(Ljava/lang/String;ILcom/google/common/graph/t1$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method private static synthetic a()[Lcom/google/common/graph/t1$f;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/google/common/graph/t1$f;->FRONT:Lcom/google/common/graph/t1$f;

    .line 3
    sget-object v1, Lcom/google/common/graph/t1$f;->BACK:Lcom/google/common/graph/t1$f;

    .line 5
    filled-new-array {v0, v1}, [Lcom/google/common/graph/t1$f;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/common/graph/t1$f;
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
    const-class v0, Lcom/google/common/graph/t1$f;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/common/graph/t1$f;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/common/graph/t1$f;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/common/graph/t1$f;->$VALUES:[Lcom/google/common/graph/t1$f;

    .line 3
    invoke-virtual {v0}, [Lcom/google/common/graph/t1$f;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/common/graph/t1$f;

    .line 9
    return-object v0
.end method


# virtual methods
.method abstract b(Ljava/util/Deque;Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "deque",
            "value"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Deque<",
            "TT;>;TT;)V"
        }
    .end annotation
.end method
