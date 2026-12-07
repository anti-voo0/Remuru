.class public final enum Landroidx/constraintlayout/core/dsl/s$e;
.super Ljava/lang/Enum;
.source "OnSwipe.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/core/dsl/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/constraintlayout/core/dsl/s$e;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Landroidx/constraintlayout/core/dsl/s$e;

.field public static final enum AUTOCOMPLETE:Landroidx/constraintlayout/core/dsl/s$e;

.field public static final enum DECELERATE:Landroidx/constraintlayout/core/dsl/s$e;

.field public static final enum DECELERATE_COMPLETE:Landroidx/constraintlayout/core/dsl/s$e;

.field public static final enum NEVER_COMPLETE_END:Landroidx/constraintlayout/core/dsl/s$e;

.field public static final enum NEVER_COMPLETE_START:Landroidx/constraintlayout/core/dsl/s$e;

.field public static final enum STOP:Landroidx/constraintlayout/core/dsl/s$e;

.field public static final enum TO_END:Landroidx/constraintlayout/core/dsl/s$e;

.field public static final enum TO_START:Landroidx/constraintlayout/core/dsl/s$e;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/dsl/s$e;

    .line 3
    const-string v1, "AUTOCOMPLETE"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Landroidx/constraintlayout/core/dsl/s$e;->AUTOCOMPLETE:Landroidx/constraintlayout/core/dsl/s$e;

    .line 11
    new-instance v0, Landroidx/constraintlayout/core/dsl/s$e;

    .line 13
    const-string v1, "TO_START"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Landroidx/constraintlayout/core/dsl/s$e;->TO_START:Landroidx/constraintlayout/core/dsl/s$e;

    .line 21
    new-instance v0, Landroidx/constraintlayout/core/dsl/s$e;

    .line 23
    const-string v1, "NEVER_COMPLETE_END"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Landroidx/constraintlayout/core/dsl/s$e;->NEVER_COMPLETE_END:Landroidx/constraintlayout/core/dsl/s$e;

    .line 31
    new-instance v0, Landroidx/constraintlayout/core/dsl/s$e;

    .line 33
    const-string v1, "TO_END"

    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v0, Landroidx/constraintlayout/core/dsl/s$e;->TO_END:Landroidx/constraintlayout/core/dsl/s$e;

    .line 41
    new-instance v0, Landroidx/constraintlayout/core/dsl/s$e;

    .line 43
    const-string v1, "STOP"

    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v0, Landroidx/constraintlayout/core/dsl/s$e;->STOP:Landroidx/constraintlayout/core/dsl/s$e;

    .line 51
    new-instance v0, Landroidx/constraintlayout/core/dsl/s$e;

    .line 53
    const-string v1, "DECELERATE"

    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 59
    sput-object v0, Landroidx/constraintlayout/core/dsl/s$e;->DECELERATE:Landroidx/constraintlayout/core/dsl/s$e;

    .line 61
    new-instance v0, Landroidx/constraintlayout/core/dsl/s$e;

    .line 63
    const-string v1, "DECELERATE_COMPLETE"

    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 69
    sput-object v0, Landroidx/constraintlayout/core/dsl/s$e;->DECELERATE_COMPLETE:Landroidx/constraintlayout/core/dsl/s$e;

    .line 71
    new-instance v0, Landroidx/constraintlayout/core/dsl/s$e;

    .line 73
    const-string v1, "NEVER_COMPLETE_START"

    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 79
    sput-object v0, Landroidx/constraintlayout/core/dsl/s$e;->NEVER_COMPLETE_START:Landroidx/constraintlayout/core/dsl/s$e;

    .line 81
    invoke-static {}, Landroidx/constraintlayout/core/dsl/s$e;->a()[Landroidx/constraintlayout/core/dsl/s$e;

    .line 84
    move-result-object v0

    .line 85
    sput-object v0, Landroidx/constraintlayout/core/dsl/s$e;->$VALUES:[Landroidx/constraintlayout/core/dsl/s$e;

    .line 87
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

.method private static synthetic a()[Landroidx/constraintlayout/core/dsl/s$e;
    .locals 8

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/dsl/s$e;->AUTOCOMPLETE:Landroidx/constraintlayout/core/dsl/s$e;

    .line 3
    sget-object v1, Landroidx/constraintlayout/core/dsl/s$e;->TO_START:Landroidx/constraintlayout/core/dsl/s$e;

    .line 5
    sget-object v2, Landroidx/constraintlayout/core/dsl/s$e;->NEVER_COMPLETE_END:Landroidx/constraintlayout/core/dsl/s$e;

    .line 7
    sget-object v3, Landroidx/constraintlayout/core/dsl/s$e;->TO_END:Landroidx/constraintlayout/core/dsl/s$e;

    .line 9
    sget-object v4, Landroidx/constraintlayout/core/dsl/s$e;->STOP:Landroidx/constraintlayout/core/dsl/s$e;

    .line 11
    sget-object v5, Landroidx/constraintlayout/core/dsl/s$e;->DECELERATE:Landroidx/constraintlayout/core/dsl/s$e;

    .line 13
    sget-object v6, Landroidx/constraintlayout/core/dsl/s$e;->DECELERATE_COMPLETE:Landroidx/constraintlayout/core/dsl/s$e;

    .line 15
    sget-object v7, Landroidx/constraintlayout/core/dsl/s$e;->NEVER_COMPLETE_START:Landroidx/constraintlayout/core/dsl/s$e;

    .line 17
    filled-new-array/range {v0 .. v7}, [Landroidx/constraintlayout/core/dsl/s$e;

    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/constraintlayout/core/dsl/s$e;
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
    const-class v0, Landroidx/constraintlayout/core/dsl/s$e;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/constraintlayout/core/dsl/s$e;

    .line 9
    return-object p0
.end method

.method public static values()[Landroidx/constraintlayout/core/dsl/s$e;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/dsl/s$e;->$VALUES:[Landroidx/constraintlayout/core/dsl/s$e;

    .line 3
    invoke-virtual {v0}, [Landroidx/constraintlayout/core/dsl/s$e;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Landroidx/constraintlayout/core/dsl/s$e;

    .line 9
    return-object v0
.end method
