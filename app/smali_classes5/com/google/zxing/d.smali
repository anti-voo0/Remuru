.class public final enum Lcom/google/zxing/d;
.super Ljava/lang/Enum;
.source "DecodeHintType.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/zxing/d;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/google/zxing/d;

.field public static final enum ALLOWED_EAN_EXTENSIONS:Lcom/google/zxing/d;

.field public static final enum ALLOWED_LENGTHS:Lcom/google/zxing/d;

.field public static final enum ASSUME_CODE_39_CHECK_DIGIT:Lcom/google/zxing/d;

.field public static final enum ASSUME_GS1:Lcom/google/zxing/d;

.field public static final enum CHARACTER_SET:Lcom/google/zxing/d;

.field public static final enum NEED_RESULT_POINT_CALLBACK:Lcom/google/zxing/d;

.field public static final enum OTHER:Lcom/google/zxing/d;

.field public static final enum POSSIBLE_FORMATS:Lcom/google/zxing/d;

.field public static final enum PURE_BARCODE:Lcom/google/zxing/d;

.field public static final enum RETURN_CODABAR_START_END:Lcom/google/zxing/d;

.field public static final enum TRY_HARDER:Lcom/google/zxing/d;


# instance fields
.field private final valueType:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .prologue
    .line 1
    new-instance v0, Lcom/google/zxing/d;

    .line 3
    const/4 v1, 0x0

    .line 4
    const-class v2, Ljava/lang/Object;

    .line 6
    const-string v3, "OTHER"

    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/google/zxing/d;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    .line 11
    sput-object v0, Lcom/google/zxing/d;->OTHER:Lcom/google/zxing/d;

    .line 13
    new-instance v1, Lcom/google/zxing/d;

    .line 15
    const-string v2, "PURE_BARCODE"

    .line 17
    const/4 v3, 0x1

    .line 18
    const-class v4, Ljava/lang/Void;

    .line 20
    invoke-direct {v1, v2, v3, v4}, Lcom/google/zxing/d;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    .line 23
    sput-object v1, Lcom/google/zxing/d;->PURE_BARCODE:Lcom/google/zxing/d;

    .line 25
    new-instance v2, Lcom/google/zxing/d;

    .line 27
    const/4 v3, 0x2

    .line 28
    const-class v5, Ljava/util/List;

    .line 30
    const-string v6, "POSSIBLE_FORMATS"

    .line 32
    invoke-direct {v2, v6, v3, v5}, Lcom/google/zxing/d;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    .line 35
    sput-object v2, Lcom/google/zxing/d;->POSSIBLE_FORMATS:Lcom/google/zxing/d;

    .line 37
    new-instance v3, Lcom/google/zxing/d;

    .line 39
    const-string v5, "TRY_HARDER"

    .line 41
    const/4 v6, 0x3

    .line 42
    invoke-direct {v3, v5, v6, v4}, Lcom/google/zxing/d;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    .line 45
    sput-object v3, Lcom/google/zxing/d;->TRY_HARDER:Lcom/google/zxing/d;

    .line 47
    move-object v5, v4

    .line 48
    new-instance v4, Lcom/google/zxing/d;

    .line 50
    const/4 v6, 0x4

    .line 51
    const-class v7, Ljava/lang/String;

    .line 53
    const-string v8, "CHARACTER_SET"

    .line 55
    invoke-direct {v4, v8, v6, v7}, Lcom/google/zxing/d;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    .line 58
    sput-object v4, Lcom/google/zxing/d;->CHARACTER_SET:Lcom/google/zxing/d;

    .line 60
    move-object v6, v5

    .line 61
    new-instance v5, Lcom/google/zxing/d;

    .line 63
    const-string v7, "ALLOWED_LENGTHS"

    .line 65
    const/4 v8, 0x5

    .line 66
    const-class v9, [I

    .line 68
    invoke-direct {v5, v7, v8, v9}, Lcom/google/zxing/d;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    .line 71
    sput-object v5, Lcom/google/zxing/d;->ALLOWED_LENGTHS:Lcom/google/zxing/d;

    .line 73
    move-object v7, v6

    .line 74
    new-instance v6, Lcom/google/zxing/d;

    .line 76
    const-string v8, "ASSUME_CODE_39_CHECK_DIGIT"

    .line 78
    const/4 v10, 0x6

    .line 79
    invoke-direct {v6, v8, v10, v7}, Lcom/google/zxing/d;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    .line 82
    sput-object v6, Lcom/google/zxing/d;->ASSUME_CODE_39_CHECK_DIGIT:Lcom/google/zxing/d;

    .line 84
    move-object v8, v7

    .line 85
    new-instance v7, Lcom/google/zxing/d;

    .line 87
    const-string v10, "ASSUME_GS1"

    .line 89
    const/4 v11, 0x7

    .line 90
    invoke-direct {v7, v10, v11, v8}, Lcom/google/zxing/d;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    .line 93
    sput-object v7, Lcom/google/zxing/d;->ASSUME_GS1:Lcom/google/zxing/d;

    .line 95
    move-object v10, v8

    .line 96
    new-instance v8, Lcom/google/zxing/d;

    .line 98
    const-string v11, "RETURN_CODABAR_START_END"

    .line 100
    const/16 v12, 0x8

    .line 102
    invoke-direct {v8, v11, v12, v10}, Lcom/google/zxing/d;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    .line 105
    sput-object v8, Lcom/google/zxing/d;->RETURN_CODABAR_START_END:Lcom/google/zxing/d;

    .line 107
    move-object v10, v9

    .line 108
    new-instance v9, Lcom/google/zxing/d;

    .line 110
    const/16 v11, 0x9

    .line 112
    const-class v12, Lcom/google/zxing/q;

    .line 114
    const-string v13, "NEED_RESULT_POINT_CALLBACK"

    .line 116
    invoke-direct {v9, v13, v11, v12}, Lcom/google/zxing/d;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    .line 119
    sput-object v9, Lcom/google/zxing/d;->NEED_RESULT_POINT_CALLBACK:Lcom/google/zxing/d;

    .line 121
    move-object v11, v10

    .line 122
    new-instance v10, Lcom/google/zxing/d;

    .line 124
    const-string v12, "ALLOWED_EAN_EXTENSIONS"

    .line 126
    const/16 v13, 0xa

    .line 128
    invoke-direct {v10, v12, v13, v11}, Lcom/google/zxing/d;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    .line 131
    sput-object v10, Lcom/google/zxing/d;->ALLOWED_EAN_EXTENSIONS:Lcom/google/zxing/d;

    .line 133
    filled-new-array/range {v0 .. v10}, [Lcom/google/zxing/d;

    .line 136
    move-result-object v0

    .line 137
    sput-object v0, Lcom/google/zxing/d;->$VALUES:[Lcom/google/zxing/d;

    .line 139
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput-object p3, p0, Lcom/google/zxing/d;->valueType:Ljava/lang/Class;

    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/zxing/d;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/google/zxing/d;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/zxing/d;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/zxing/d;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/zxing/d;->$VALUES:[Lcom/google/zxing/d;

    .line 3
    invoke-virtual {v0}, [Lcom/google/zxing/d;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/zxing/d;

    .line 9
    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/zxing/d;->valueType:Ljava/lang/Class;

    .line 3
    return-object v0
.end method
