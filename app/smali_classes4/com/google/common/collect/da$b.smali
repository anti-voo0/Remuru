.class abstract enum Lcom/google/common/collect/da$b;
.super Ljava/lang/Enum;
.source "SortedLists.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/collect/da;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4408
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/common/collect/da$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/google/common/collect/da$b;

.field public static final enum INVERTED_INSERTION_INDEX:Lcom/google/common/collect/da$b;

.field public static final enum NEXT_HIGHER:Lcom/google/common/collect/da$b;

.field public static final enum NEXT_LOWER:Lcom/google/common/collect/da$b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/collect/da$b$a;

    .line 3
    const-string v1, "NEXT_LOWER"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/google/common/collect/da$b$a;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lcom/google/common/collect/da$b;->NEXT_LOWER:Lcom/google/common/collect/da$b;

    .line 11
    new-instance v0, Lcom/google/common/collect/da$b$b;

    .line 13
    const-string v1, "NEXT_HIGHER"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/google/common/collect/da$b$b;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Lcom/google/common/collect/da$b;->NEXT_HIGHER:Lcom/google/common/collect/da$b;

    .line 21
    new-instance v0, Lcom/google/common/collect/da$b$c;

    .line 23
    const-string v1, "INVERTED_INSERTION_INDEX"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lcom/google/common/collect/da$b$c;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Lcom/google/common/collect/da$b;->INVERTED_INSERTION_INDEX:Lcom/google/common/collect/da$b;

    .line 31
    invoke-static {}, Lcom/google/common/collect/da$b;->a()[Lcom/google/common/collect/da$b;

    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/google/common/collect/da$b;->$VALUES:[Lcom/google/common/collect/da$b;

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

.method constructor <init>(Ljava/lang/String;ILcom/google/common/collect/da$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method private static synthetic a()[Lcom/google/common/collect/da$b;
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lcom/google/common/collect/da$b;->NEXT_LOWER:Lcom/google/common/collect/da$b;

    .line 3
    sget-object v1, Lcom/google/common/collect/da$b;->NEXT_HIGHER:Lcom/google/common/collect/da$b;

    .line 5
    sget-object v2, Lcom/google/common/collect/da$b;->INVERTED_INSERTION_INDEX:Lcom/google/common/collect/da$b;

    .line 7
    filled-new-array {v0, v1, v2}, [Lcom/google/common/collect/da$b;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/common/collect/da$b;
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
    const-class v0, Lcom/google/common/collect/da$b;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/common/collect/da$b;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/common/collect/da$b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/common/collect/da$b;->$VALUES:[Lcom/google/common/collect/da$b;

    .line 3
    invoke-virtual {v0}, [Lcom/google/common/collect/da$b;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/common/collect/da$b;

    .line 9
    return-object v0
.end method


# virtual methods
.method abstract b(I)I
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "higherIndex"
        }
    .end annotation
.end method
