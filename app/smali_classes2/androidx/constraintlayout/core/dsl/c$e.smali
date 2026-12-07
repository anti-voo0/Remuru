.class public final enum Landroidx/constraintlayout/core/dsl/c$e;
.super Ljava/lang/Enum;
.source "Constraint.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/core/dsl/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/constraintlayout/core/dsl/c$e;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Landroidx/constraintlayout/core/dsl/c$e;

.field public static final enum END:Landroidx/constraintlayout/core/dsl/c$e;

.field public static final enum LEFT:Landroidx/constraintlayout/core/dsl/c$e;

.field public static final enum RIGHT:Landroidx/constraintlayout/core/dsl/c$e;

.field public static final enum START:Landroidx/constraintlayout/core/dsl/c$e;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/dsl/c$e;

    .line 3
    const-string v1, "LEFT"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Landroidx/constraintlayout/core/dsl/c$e;->LEFT:Landroidx/constraintlayout/core/dsl/c$e;

    .line 11
    new-instance v0, Landroidx/constraintlayout/core/dsl/c$e;

    .line 13
    const-string v1, "RIGHT"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Landroidx/constraintlayout/core/dsl/c$e;->RIGHT:Landroidx/constraintlayout/core/dsl/c$e;

    .line 21
    new-instance v0, Landroidx/constraintlayout/core/dsl/c$e;

    .line 23
    const-string v1, "START"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Landroidx/constraintlayout/core/dsl/c$e;->START:Landroidx/constraintlayout/core/dsl/c$e;

    .line 31
    new-instance v0, Landroidx/constraintlayout/core/dsl/c$e;

    .line 33
    const-string v1, "END"

    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v0, Landroidx/constraintlayout/core/dsl/c$e;->END:Landroidx/constraintlayout/core/dsl/c$e;

    .line 41
    invoke-static {}, Landroidx/constraintlayout/core/dsl/c$e;->a()[Landroidx/constraintlayout/core/dsl/c$e;

    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Landroidx/constraintlayout/core/dsl/c$e;->$VALUES:[Landroidx/constraintlayout/core/dsl/c$e;

    .line 47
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

.method private static synthetic a()[Landroidx/constraintlayout/core/dsl/c$e;
    .locals 4

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/dsl/c$e;->LEFT:Landroidx/constraintlayout/core/dsl/c$e;

    .line 3
    sget-object v1, Landroidx/constraintlayout/core/dsl/c$e;->RIGHT:Landroidx/constraintlayout/core/dsl/c$e;

    .line 5
    sget-object v2, Landroidx/constraintlayout/core/dsl/c$e;->START:Landroidx/constraintlayout/core/dsl/c$e;

    .line 7
    sget-object v3, Landroidx/constraintlayout/core/dsl/c$e;->END:Landroidx/constraintlayout/core/dsl/c$e;

    .line 9
    filled-new-array {v0, v1, v2, v3}, [Landroidx/constraintlayout/core/dsl/c$e;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/constraintlayout/core/dsl/c$e;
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
    const-class v0, Landroidx/constraintlayout/core/dsl/c$e;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/constraintlayout/core/dsl/c$e;

    .line 9
    return-object p0
.end method

.method public static values()[Landroidx/constraintlayout/core/dsl/c$e;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/dsl/c$e;->$VALUES:[Landroidx/constraintlayout/core/dsl/c$e;

    .line 3
    invoke-virtual {v0}, [Landroidx/constraintlayout/core/dsl/c$e;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Landroidx/constraintlayout/core/dsl/c$e;

    .line 9
    return-object v0
.end method
