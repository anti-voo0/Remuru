.class public final enum Landroidx/constraintlayout/core/state/k$b;
.super Ljava/lang/Enum;
.source "State.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/core/state/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/constraintlayout/core/state/k$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Landroidx/constraintlayout/core/state/k$b;

.field public static final enum BASELINE_TO_BASELINE:Landroidx/constraintlayout/core/state/k$b;

.field public static final enum BASELINE_TO_BOTTOM:Landroidx/constraintlayout/core/state/k$b;

.field public static final enum BASELINE_TO_TOP:Landroidx/constraintlayout/core/state/k$b;

.field public static final enum BOTTOM_TO_BASELINE:Landroidx/constraintlayout/core/state/k$b;

.field public static final enum BOTTOM_TO_BOTTOM:Landroidx/constraintlayout/core/state/k$b;

.field public static final enum BOTTOM_TO_TOP:Landroidx/constraintlayout/core/state/k$b;

.field public static final enum CENTER_HORIZONTALLY:Landroidx/constraintlayout/core/state/k$b;

.field public static final enum CENTER_VERTICALLY:Landroidx/constraintlayout/core/state/k$b;

.field public static final enum CIRCULAR_CONSTRAINT:Landroidx/constraintlayout/core/state/k$b;

.field public static final enum END_TO_END:Landroidx/constraintlayout/core/state/k$b;

.field public static final enum END_TO_START:Landroidx/constraintlayout/core/state/k$b;

.field public static final enum LEFT_TO_LEFT:Landroidx/constraintlayout/core/state/k$b;

.field public static final enum LEFT_TO_RIGHT:Landroidx/constraintlayout/core/state/k$b;

.field public static final enum RIGHT_TO_LEFT:Landroidx/constraintlayout/core/state/k$b;

.field public static final enum RIGHT_TO_RIGHT:Landroidx/constraintlayout/core/state/k$b;

.field public static final enum START_TO_END:Landroidx/constraintlayout/core/state/k$b;

.field public static final enum START_TO_START:Landroidx/constraintlayout/core/state/k$b;

.field public static final enum TOP_TO_BASELINE:Landroidx/constraintlayout/core/state/k$b;

.field public static final enum TOP_TO_BOTTOM:Landroidx/constraintlayout/core/state/k$b;

.field public static final enum TOP_TO_TOP:Landroidx/constraintlayout/core/state/k$b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 3
    const-string v1, "LEFT_TO_LEFT"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->LEFT_TO_LEFT:Landroidx/constraintlayout/core/state/k$b;

    .line 11
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 13
    const-string v1, "LEFT_TO_RIGHT"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->LEFT_TO_RIGHT:Landroidx/constraintlayout/core/state/k$b;

    .line 21
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 23
    const-string v1, "RIGHT_TO_LEFT"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->RIGHT_TO_LEFT:Landroidx/constraintlayout/core/state/k$b;

    .line 31
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 33
    const-string v1, "RIGHT_TO_RIGHT"

    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->RIGHT_TO_RIGHT:Landroidx/constraintlayout/core/state/k$b;

    .line 41
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 43
    const-string v1, "START_TO_START"

    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->START_TO_START:Landroidx/constraintlayout/core/state/k$b;

    .line 51
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 53
    const-string v1, "START_TO_END"

    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 59
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->START_TO_END:Landroidx/constraintlayout/core/state/k$b;

    .line 61
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 63
    const-string v1, "END_TO_START"

    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 69
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->END_TO_START:Landroidx/constraintlayout/core/state/k$b;

    .line 71
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 73
    const-string v1, "END_TO_END"

    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 79
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->END_TO_END:Landroidx/constraintlayout/core/state/k$b;

    .line 81
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 83
    const-string v1, "TOP_TO_TOP"

    .line 85
    const/16 v2, 0x8

    .line 87
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 90
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->TOP_TO_TOP:Landroidx/constraintlayout/core/state/k$b;

    .line 92
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 94
    const-string v1, "TOP_TO_BOTTOM"

    .line 96
    const/16 v2, 0x9

    .line 98
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 101
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->TOP_TO_BOTTOM:Landroidx/constraintlayout/core/state/k$b;

    .line 103
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 105
    const-string v1, "TOP_TO_BASELINE"

    .line 107
    const/16 v2, 0xa

    .line 109
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 112
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->TOP_TO_BASELINE:Landroidx/constraintlayout/core/state/k$b;

    .line 114
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 116
    const-string v1, "BOTTOM_TO_TOP"

    .line 118
    const/16 v2, 0xb

    .line 120
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 123
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->BOTTOM_TO_TOP:Landroidx/constraintlayout/core/state/k$b;

    .line 125
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 127
    const-string v1, "BOTTOM_TO_BOTTOM"

    .line 129
    const/16 v2, 0xc

    .line 131
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 134
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->BOTTOM_TO_BOTTOM:Landroidx/constraintlayout/core/state/k$b;

    .line 136
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 138
    const-string v1, "BOTTOM_TO_BASELINE"

    .line 140
    const/16 v2, 0xd

    .line 142
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 145
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->BOTTOM_TO_BASELINE:Landroidx/constraintlayout/core/state/k$b;

    .line 147
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 149
    const-string v1, "BASELINE_TO_BASELINE"

    .line 151
    const/16 v2, 0xe

    .line 153
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 156
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->BASELINE_TO_BASELINE:Landroidx/constraintlayout/core/state/k$b;

    .line 158
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 160
    const-string v1, "BASELINE_TO_TOP"

    .line 162
    const/16 v2, 0xf

    .line 164
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 167
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->BASELINE_TO_TOP:Landroidx/constraintlayout/core/state/k$b;

    .line 169
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 171
    const-string v1, "BASELINE_TO_BOTTOM"

    .line 173
    const/16 v2, 0x10

    .line 175
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 178
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->BASELINE_TO_BOTTOM:Landroidx/constraintlayout/core/state/k$b;

    .line 180
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 182
    const-string v1, "CENTER_HORIZONTALLY"

    .line 184
    const/16 v2, 0x11

    .line 186
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 189
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->CENTER_HORIZONTALLY:Landroidx/constraintlayout/core/state/k$b;

    .line 191
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 193
    const-string v1, "CENTER_VERTICALLY"

    .line 195
    const/16 v2, 0x12

    .line 197
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 200
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->CENTER_VERTICALLY:Landroidx/constraintlayout/core/state/k$b;

    .line 202
    new-instance v0, Landroidx/constraintlayout/core/state/k$b;

    .line 204
    const-string v1, "CIRCULAR_CONSTRAINT"

    .line 206
    const/16 v2, 0x13

    .line 208
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 211
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->CIRCULAR_CONSTRAINT:Landroidx/constraintlayout/core/state/k$b;

    .line 213
    invoke-static {}, Landroidx/constraintlayout/core/state/k$b;->a()[Landroidx/constraintlayout/core/state/k$b;

    .line 216
    move-result-object v0

    .line 217
    sput-object v0, Landroidx/constraintlayout/core/state/k$b;->$VALUES:[Landroidx/constraintlayout/core/state/k$b;

    .line 219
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

.method private static synthetic a()[Landroidx/constraintlayout/core/state/k$b;
    .locals 21

    .prologue
    .line 1
    sget-object v1, Landroidx/constraintlayout/core/state/k$b;->LEFT_TO_LEFT:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    sget-object v2, Landroidx/constraintlayout/core/state/k$b;->LEFT_TO_RIGHT:Landroidx/constraintlayout/core/state/k$b;

    .line 5
    sget-object v3, Landroidx/constraintlayout/core/state/k$b;->RIGHT_TO_LEFT:Landroidx/constraintlayout/core/state/k$b;

    .line 7
    sget-object v4, Landroidx/constraintlayout/core/state/k$b;->RIGHT_TO_RIGHT:Landroidx/constraintlayout/core/state/k$b;

    .line 9
    sget-object v5, Landroidx/constraintlayout/core/state/k$b;->START_TO_START:Landroidx/constraintlayout/core/state/k$b;

    .line 11
    sget-object v6, Landroidx/constraintlayout/core/state/k$b;->START_TO_END:Landroidx/constraintlayout/core/state/k$b;

    .line 13
    sget-object v7, Landroidx/constraintlayout/core/state/k$b;->END_TO_START:Landroidx/constraintlayout/core/state/k$b;

    .line 15
    sget-object v8, Landroidx/constraintlayout/core/state/k$b;->END_TO_END:Landroidx/constraintlayout/core/state/k$b;

    .line 17
    sget-object v9, Landroidx/constraintlayout/core/state/k$b;->TOP_TO_TOP:Landroidx/constraintlayout/core/state/k$b;

    .line 19
    sget-object v10, Landroidx/constraintlayout/core/state/k$b;->TOP_TO_BOTTOM:Landroidx/constraintlayout/core/state/k$b;

    .line 21
    sget-object v11, Landroidx/constraintlayout/core/state/k$b;->TOP_TO_BASELINE:Landroidx/constraintlayout/core/state/k$b;

    .line 23
    sget-object v12, Landroidx/constraintlayout/core/state/k$b;->BOTTOM_TO_TOP:Landroidx/constraintlayout/core/state/k$b;

    .line 25
    sget-object v13, Landroidx/constraintlayout/core/state/k$b;->BOTTOM_TO_BOTTOM:Landroidx/constraintlayout/core/state/k$b;

    .line 27
    sget-object v14, Landroidx/constraintlayout/core/state/k$b;->BOTTOM_TO_BASELINE:Landroidx/constraintlayout/core/state/k$b;

    .line 29
    sget-object v15, Landroidx/constraintlayout/core/state/k$b;->BASELINE_TO_BASELINE:Landroidx/constraintlayout/core/state/k$b;

    .line 31
    sget-object v16, Landroidx/constraintlayout/core/state/k$b;->BASELINE_TO_TOP:Landroidx/constraintlayout/core/state/k$b;

    .line 33
    sget-object v17, Landroidx/constraintlayout/core/state/k$b;->BASELINE_TO_BOTTOM:Landroidx/constraintlayout/core/state/k$b;

    .line 35
    sget-object v18, Landroidx/constraintlayout/core/state/k$b;->CENTER_HORIZONTALLY:Landroidx/constraintlayout/core/state/k$b;

    .line 37
    sget-object v19, Landroidx/constraintlayout/core/state/k$b;->CENTER_VERTICALLY:Landroidx/constraintlayout/core/state/k$b;

    .line 39
    sget-object v20, Landroidx/constraintlayout/core/state/k$b;->CIRCULAR_CONSTRAINT:Landroidx/constraintlayout/core/state/k$b;

    .line 41
    filled-new-array/range {v1 .. v20}, [Landroidx/constraintlayout/core/state/k$b;

    .line 44
    move-result-object v0

    .line 45
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/constraintlayout/core/state/k$b;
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
    const-class v0, Landroidx/constraintlayout/core/state/k$b;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/constraintlayout/core/state/k$b;

    .line 9
    return-object p0
.end method

.method public static values()[Landroidx/constraintlayout/core/state/k$b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->$VALUES:[Landroidx/constraintlayout/core/state/k$b;

    .line 3
    invoke-virtual {v0}, [Landroidx/constraintlayout/core/state/k$b;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Landroidx/constraintlayout/core/state/k$b;

    .line 9
    return-object v0
.end method
