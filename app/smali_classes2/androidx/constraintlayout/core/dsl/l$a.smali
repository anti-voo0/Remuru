.class public final enum Landroidx/constraintlayout/core/dsl/l$a;
.super Ljava/lang/Enum;
.source "KeyCycles.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/core/dsl/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/constraintlayout/core/dsl/l$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Landroidx/constraintlayout/core/dsl/l$a;

.field public static final enum COS:Landroidx/constraintlayout/core/dsl/l$a;

.field public static final enum REVERSE_SAW:Landroidx/constraintlayout/core/dsl/l$a;

.field public static final enum SAW:Landroidx/constraintlayout/core/dsl/l$a;

.field public static final enum SIN:Landroidx/constraintlayout/core/dsl/l$a;

.field public static final enum SQUARE:Landroidx/constraintlayout/core/dsl/l$a;

.field public static final enum TRIANGLE:Landroidx/constraintlayout/core/dsl/l$a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/dsl/l$a;

    .line 3
    const-string v1, "SIN"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Landroidx/constraintlayout/core/dsl/l$a;->SIN:Landroidx/constraintlayout/core/dsl/l$a;

    .line 11
    new-instance v0, Landroidx/constraintlayout/core/dsl/l$a;

    .line 13
    const-string v1, "SQUARE"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Landroidx/constraintlayout/core/dsl/l$a;->SQUARE:Landroidx/constraintlayout/core/dsl/l$a;

    .line 21
    new-instance v0, Landroidx/constraintlayout/core/dsl/l$a;

    .line 23
    const-string v1, "TRIANGLE"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Landroidx/constraintlayout/core/dsl/l$a;->TRIANGLE:Landroidx/constraintlayout/core/dsl/l$a;

    .line 31
    new-instance v0, Landroidx/constraintlayout/core/dsl/l$a;

    .line 33
    const-string v1, "SAW"

    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v0, Landroidx/constraintlayout/core/dsl/l$a;->SAW:Landroidx/constraintlayout/core/dsl/l$a;

    .line 41
    new-instance v0, Landroidx/constraintlayout/core/dsl/l$a;

    .line 43
    const-string v1, "REVERSE_SAW"

    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v0, Landroidx/constraintlayout/core/dsl/l$a;->REVERSE_SAW:Landroidx/constraintlayout/core/dsl/l$a;

    .line 51
    new-instance v0, Landroidx/constraintlayout/core/dsl/l$a;

    .line 53
    const-string v1, "COS"

    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 59
    sput-object v0, Landroidx/constraintlayout/core/dsl/l$a;->COS:Landroidx/constraintlayout/core/dsl/l$a;

    .line 61
    invoke-static {}, Landroidx/constraintlayout/core/dsl/l$a;->a()[Landroidx/constraintlayout/core/dsl/l$a;

    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Landroidx/constraintlayout/core/dsl/l$a;->$VALUES:[Landroidx/constraintlayout/core/dsl/l$a;

    .line 67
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
            null,
            null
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

    .line 4
    return-void
.end method

.method private static synthetic a()[Landroidx/constraintlayout/core/dsl/l$a;
    .locals 6

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/dsl/l$a;->SIN:Landroidx/constraintlayout/core/dsl/l$a;

    .line 3
    sget-object v1, Landroidx/constraintlayout/core/dsl/l$a;->SQUARE:Landroidx/constraintlayout/core/dsl/l$a;

    .line 5
    sget-object v2, Landroidx/constraintlayout/core/dsl/l$a;->TRIANGLE:Landroidx/constraintlayout/core/dsl/l$a;

    .line 7
    sget-object v3, Landroidx/constraintlayout/core/dsl/l$a;->SAW:Landroidx/constraintlayout/core/dsl/l$a;

    .line 9
    sget-object v4, Landroidx/constraintlayout/core/dsl/l$a;->REVERSE_SAW:Landroidx/constraintlayout/core/dsl/l$a;

    .line 11
    sget-object v5, Landroidx/constraintlayout/core/dsl/l$a;->COS:Landroidx/constraintlayout/core/dsl/l$a;

    .line 13
    filled-new-array/range {v0 .. v5}, [Landroidx/constraintlayout/core/dsl/l$a;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/constraintlayout/core/dsl/l$a;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Landroidx/constraintlayout/core/dsl/l$a;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/constraintlayout/core/dsl/l$a;

    .line 9
    return-object p0
.end method

.method public static values()[Landroidx/constraintlayout/core/dsl/l$a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/dsl/l$a;->$VALUES:[Landroidx/constraintlayout/core/dsl/l$a;

    .line 3
    invoke-virtual {v0}, [Landroidx/constraintlayout/core/dsl/l$a;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Landroidx/constraintlayout/core/dsl/l$a;

    .line 9
    return-object v0
.end method
