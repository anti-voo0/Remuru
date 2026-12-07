.class public final enum Ly7/b;
.super Ljava/lang/Enum;
.source "SidePattern.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ly7/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0012\u0008\u0086\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006j\u0002\u0008\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Ly7/b;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "DEFAULT",
        "LEFT",
        "RIGHT",
        "TOP",
        "BOTTOM",
        "AUTO_HORIZONTAL",
        "AUTO_VERTICAL",
        "AUTO_SIDE",
        "RESULT_LEFT",
        "RESULT_RIGHT",
        "RESULT_TOP",
        "RESULT_BOTTOM",
        "RESULT_HORIZONTAL",
        "RESULT_VERTICAL",
        "RESULT_SIDE",
        "easyfloat_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x5,
        0x1
    }
    xi = 0x30
.end annotation


# static fields
.field private static final synthetic $VALUES:[Ly7/b;

.field public static final enum AUTO_HORIZONTAL:Ly7/b;

.field public static final enum AUTO_SIDE:Ly7/b;

.field public static final enum AUTO_VERTICAL:Ly7/b;

.field public static final enum BOTTOM:Ly7/b;

.field public static final enum DEFAULT:Ly7/b;

.field public static final enum LEFT:Ly7/b;

.field public static final enum RESULT_BOTTOM:Ly7/b;

.field public static final enum RESULT_HORIZONTAL:Ly7/b;

.field public static final enum RESULT_LEFT:Ly7/b;

.field public static final enum RESULT_RIGHT:Ly7/b;

.field public static final enum RESULT_SIDE:Ly7/b;

.field public static final enum RESULT_TOP:Ly7/b;

.field public static final enum RESULT_VERTICAL:Ly7/b;

.field public static final enum RIGHT:Ly7/b;

.field public static final enum TOP:Ly7/b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ly7/b;

    .line 3
    const-string v1, "DEFAULT"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Ly7/b;->DEFAULT:Ly7/b;

    .line 11
    new-instance v0, Ly7/b;

    .line 13
    const-string v1, "LEFT"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Ly7/b;->LEFT:Ly7/b;

    .line 21
    new-instance v0, Ly7/b;

    .line 23
    const-string v1, "RIGHT"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Ly7/b;->RIGHT:Ly7/b;

    .line 31
    new-instance v0, Ly7/b;

    .line 33
    const-string v1, "TOP"

    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v0, Ly7/b;->TOP:Ly7/b;

    .line 41
    new-instance v0, Ly7/b;

    .line 43
    const-string v1, "BOTTOM"

    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v0, Ly7/b;->BOTTOM:Ly7/b;

    .line 51
    new-instance v0, Ly7/b;

    .line 53
    const-string v1, "AUTO_HORIZONTAL"

    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 59
    sput-object v0, Ly7/b;->AUTO_HORIZONTAL:Ly7/b;

    .line 61
    new-instance v0, Ly7/b;

    .line 63
    const-string v1, "AUTO_VERTICAL"

    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 69
    sput-object v0, Ly7/b;->AUTO_VERTICAL:Ly7/b;

    .line 71
    new-instance v0, Ly7/b;

    .line 73
    const-string v1, "AUTO_SIDE"

    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 79
    sput-object v0, Ly7/b;->AUTO_SIDE:Ly7/b;

    .line 81
    new-instance v0, Ly7/b;

    .line 83
    const-string v1, "RESULT_LEFT"

    .line 85
    const/16 v2, 0x8

    .line 87
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 90
    sput-object v0, Ly7/b;->RESULT_LEFT:Ly7/b;

    .line 92
    new-instance v0, Ly7/b;

    .line 94
    const-string v1, "RESULT_RIGHT"

    .line 96
    const/16 v2, 0x9

    .line 98
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 101
    sput-object v0, Ly7/b;->RESULT_RIGHT:Ly7/b;

    .line 103
    new-instance v0, Ly7/b;

    .line 105
    const-string v1, "RESULT_TOP"

    .line 107
    const/16 v2, 0xa

    .line 109
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 112
    sput-object v0, Ly7/b;->RESULT_TOP:Ly7/b;

    .line 114
    new-instance v0, Ly7/b;

    .line 116
    const-string v1, "RESULT_BOTTOM"

    .line 118
    const/16 v2, 0xb

    .line 120
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 123
    sput-object v0, Ly7/b;->RESULT_BOTTOM:Ly7/b;

    .line 125
    new-instance v0, Ly7/b;

    .line 127
    const-string v1, "RESULT_HORIZONTAL"

    .line 129
    const/16 v2, 0xc

    .line 131
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 134
    sput-object v0, Ly7/b;->RESULT_HORIZONTAL:Ly7/b;

    .line 136
    new-instance v0, Ly7/b;

    .line 138
    const-string v1, "RESULT_VERTICAL"

    .line 140
    const/16 v2, 0xd

    .line 142
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 145
    sput-object v0, Ly7/b;->RESULT_VERTICAL:Ly7/b;

    .line 147
    new-instance v0, Ly7/b;

    .line 149
    const-string v1, "RESULT_SIDE"

    .line 151
    const/16 v2, 0xe

    .line 153
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 156
    sput-object v0, Ly7/b;->RESULT_SIDE:Ly7/b;

    .line 158
    invoke-static {}, Ly7/b;->a()[Ly7/b;

    .line 161
    move-result-object v0

    .line 162
    sput-object v0, Ly7/b;->$VALUES:[Ly7/b;

    .line 164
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

.method private static final synthetic a()[Ly7/b;
    .locals 15

    .prologue
    .line 1
    sget-object v0, Ly7/b;->DEFAULT:Ly7/b;

    .line 3
    sget-object v1, Ly7/b;->LEFT:Ly7/b;

    .line 5
    sget-object v2, Ly7/b;->RIGHT:Ly7/b;

    .line 7
    sget-object v3, Ly7/b;->TOP:Ly7/b;

    .line 9
    sget-object v4, Ly7/b;->BOTTOM:Ly7/b;

    .line 11
    sget-object v5, Ly7/b;->AUTO_HORIZONTAL:Ly7/b;

    .line 13
    sget-object v6, Ly7/b;->AUTO_VERTICAL:Ly7/b;

    .line 15
    sget-object v7, Ly7/b;->AUTO_SIDE:Ly7/b;

    .line 17
    sget-object v8, Ly7/b;->RESULT_LEFT:Ly7/b;

    .line 19
    sget-object v9, Ly7/b;->RESULT_RIGHT:Ly7/b;

    .line 21
    sget-object v10, Ly7/b;->RESULT_TOP:Ly7/b;

    .line 23
    sget-object v11, Ly7/b;->RESULT_BOTTOM:Ly7/b;

    .line 25
    sget-object v12, Ly7/b;->RESULT_HORIZONTAL:Ly7/b;

    .line 27
    sget-object v13, Ly7/b;->RESULT_VERTICAL:Ly7/b;

    .line 29
    sget-object v14, Ly7/b;->RESULT_SIDE:Ly7/b;

    .line 31
    filled-new-array/range {v0 .. v14}, [Ly7/b;

    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Ly7/b;
    .locals 1

    .prologue
    .line 1
    const-class v0, Ly7/b;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ly7/b;

    .line 9
    return-object p0
.end method

.method public static values()[Ly7/b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Ly7/b;->$VALUES:[Ly7/b;

    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ly7/b;

    .line 9
    return-object v0
.end method
