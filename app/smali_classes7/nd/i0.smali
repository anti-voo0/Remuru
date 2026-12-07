.class public final enum Lnd/i0;
.super Ljava/lang/Enum;
.source "TypeUseLocation.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lnd/i0;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lnd/i0;

.field public static final enum ALL:Lnd/i0;

.field public static final enum CONSTRUCTOR_RESULT:Lnd/i0;

.field public static final enum EXCEPTION_PARAMETER:Lnd/i0;

.field public static final enum EXPLICIT_LOWER_BOUND:Lnd/i0;

.field public static final enum EXPLICIT_UPPER_BOUND:Lnd/i0;

.field public static final enum FIELD:Lnd/i0;

.field public static final enum IMPLICIT_LOWER_BOUND:Lnd/i0;

.field public static final enum IMPLICIT_UPPER_BOUND:Lnd/i0;

.field public static final enum LOCAL_VARIABLE:Lnd/i0;

.field public static final enum LOWER_BOUND:Lnd/i0;

.field public static final enum OTHERWISE:Lnd/i0;

.field public static final enum PARAMETER:Lnd/i0;

.field public static final enum RECEIVER:Lnd/i0;

.field public static final enum RESOURCE_VARIABLE:Lnd/i0;

.field public static final enum RETURN:Lnd/i0;

.field public static final enum UPPER_BOUND:Lnd/i0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lnd/i0;

    .line 3
    const-string v1, "FIELD"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lnd/i0;->FIELD:Lnd/i0;

    .line 11
    new-instance v0, Lnd/i0;

    .line 13
    const-string v1, "LOCAL_VARIABLE"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Lnd/i0;->LOCAL_VARIABLE:Lnd/i0;

    .line 21
    new-instance v0, Lnd/i0;

    .line 23
    const-string v1, "RESOURCE_VARIABLE"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Lnd/i0;->RESOURCE_VARIABLE:Lnd/i0;

    .line 31
    new-instance v0, Lnd/i0;

    .line 33
    const-string v1, "EXCEPTION_PARAMETER"

    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v0, Lnd/i0;->EXCEPTION_PARAMETER:Lnd/i0;

    .line 41
    new-instance v0, Lnd/i0;

    .line 43
    const-string v1, "RECEIVER"

    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v0, Lnd/i0;->RECEIVER:Lnd/i0;

    .line 51
    new-instance v0, Lnd/i0;

    .line 53
    const-string v1, "PARAMETER"

    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 59
    sput-object v0, Lnd/i0;->PARAMETER:Lnd/i0;

    .line 61
    new-instance v0, Lnd/i0;

    .line 63
    const-string v1, "RETURN"

    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 69
    sput-object v0, Lnd/i0;->RETURN:Lnd/i0;

    .line 71
    new-instance v0, Lnd/i0;

    .line 73
    const-string v1, "CONSTRUCTOR_RESULT"

    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 79
    sput-object v0, Lnd/i0;->CONSTRUCTOR_RESULT:Lnd/i0;

    .line 81
    new-instance v0, Lnd/i0;

    .line 83
    const-string v1, "LOWER_BOUND"

    .line 85
    const/16 v2, 0x8

    .line 87
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 90
    sput-object v0, Lnd/i0;->LOWER_BOUND:Lnd/i0;

    .line 92
    new-instance v0, Lnd/i0;

    .line 94
    const-string v1, "EXPLICIT_LOWER_BOUND"

    .line 96
    const/16 v2, 0x9

    .line 98
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 101
    sput-object v0, Lnd/i0;->EXPLICIT_LOWER_BOUND:Lnd/i0;

    .line 103
    new-instance v0, Lnd/i0;

    .line 105
    const-string v1, "IMPLICIT_LOWER_BOUND"

    .line 107
    const/16 v2, 0xa

    .line 109
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 112
    sput-object v0, Lnd/i0;->IMPLICIT_LOWER_BOUND:Lnd/i0;

    .line 114
    new-instance v0, Lnd/i0;

    .line 116
    const-string v1, "UPPER_BOUND"

    .line 118
    const/16 v2, 0xb

    .line 120
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 123
    sput-object v0, Lnd/i0;->UPPER_BOUND:Lnd/i0;

    .line 125
    new-instance v0, Lnd/i0;

    .line 127
    const-string v1, "EXPLICIT_UPPER_BOUND"

    .line 129
    const/16 v2, 0xc

    .line 131
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 134
    sput-object v0, Lnd/i0;->EXPLICIT_UPPER_BOUND:Lnd/i0;

    .line 136
    new-instance v0, Lnd/i0;

    .line 138
    const-string v1, "IMPLICIT_UPPER_BOUND"

    .line 140
    const/16 v2, 0xd

    .line 142
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 145
    sput-object v0, Lnd/i0;->IMPLICIT_UPPER_BOUND:Lnd/i0;

    .line 147
    new-instance v0, Lnd/i0;

    .line 149
    const-string v1, "OTHERWISE"

    .line 151
    const/16 v2, 0xe

    .line 153
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 156
    sput-object v0, Lnd/i0;->OTHERWISE:Lnd/i0;

    .line 158
    new-instance v0, Lnd/i0;

    .line 160
    const-string v1, "ALL"

    .line 162
    const/16 v2, 0xf

    .line 164
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 167
    sput-object v0, Lnd/i0;->ALL:Lnd/i0;

    .line 169
    invoke-static {}, Lnd/i0;->a()[Lnd/i0;

    .line 172
    move-result-object v0

    .line 173
    sput-object v0, Lnd/i0;->$VALUES:[Lnd/i0;

    .line 175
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

.method private static synthetic a()[Lnd/i0;
    .locals 17

    .prologue
    .line 1
    sget-object v1, Lnd/i0;->FIELD:Lnd/i0;

    .line 3
    sget-object v2, Lnd/i0;->LOCAL_VARIABLE:Lnd/i0;

    .line 5
    sget-object v3, Lnd/i0;->RESOURCE_VARIABLE:Lnd/i0;

    .line 7
    sget-object v4, Lnd/i0;->EXCEPTION_PARAMETER:Lnd/i0;

    .line 9
    sget-object v5, Lnd/i0;->RECEIVER:Lnd/i0;

    .line 11
    sget-object v6, Lnd/i0;->PARAMETER:Lnd/i0;

    .line 13
    sget-object v7, Lnd/i0;->RETURN:Lnd/i0;

    .line 15
    sget-object v8, Lnd/i0;->CONSTRUCTOR_RESULT:Lnd/i0;

    .line 17
    sget-object v9, Lnd/i0;->LOWER_BOUND:Lnd/i0;

    .line 19
    sget-object v10, Lnd/i0;->EXPLICIT_LOWER_BOUND:Lnd/i0;

    .line 21
    sget-object v11, Lnd/i0;->IMPLICIT_LOWER_BOUND:Lnd/i0;

    .line 23
    sget-object v12, Lnd/i0;->UPPER_BOUND:Lnd/i0;

    .line 25
    sget-object v13, Lnd/i0;->EXPLICIT_UPPER_BOUND:Lnd/i0;

    .line 27
    sget-object v14, Lnd/i0;->IMPLICIT_UPPER_BOUND:Lnd/i0;

    .line 29
    sget-object v15, Lnd/i0;->OTHERWISE:Lnd/i0;

    .line 31
    sget-object v16, Lnd/i0;->ALL:Lnd/i0;

    .line 33
    filled-new-array/range {v1 .. v16}, [Lnd/i0;

    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lnd/i0;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnd/i0;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lnd/i0;

    .line 9
    return-object p0
.end method

.method public static values()[Lnd/i0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnd/i0;->$VALUES:[Lnd/i0;

    .line 3
    invoke-virtual {v0}, [Lnd/i0;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnd/i0;

    .line 9
    return-object v0
.end method
