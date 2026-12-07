.class public final enum Lorg/tensorflow/lite/a;
.super Ljava/lang/Enum;
.source "DataType.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lorg/tensorflow/lite/a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lorg/tensorflow/lite/a;

.field public static final enum BOOL:Lorg/tensorflow/lite/a;

.field public static final enum FLOAT32:Lorg/tensorflow/lite/a;

.field public static final enum INT16:Lorg/tensorflow/lite/a;

.field public static final enum INT32:Lorg/tensorflow/lite/a;

.field public static final enum INT64:Lorg/tensorflow/lite/a;

.field public static final enum INT8:Lorg/tensorflow/lite/a;

.field public static final enum STRING:Lorg/tensorflow/lite/a;

.field public static final enum UINT8:Lorg/tensorflow/lite/a;


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lorg/tensorflow/lite/a;

    .line 3
    const-string v1, "FLOAT32"

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lorg/tensorflow/lite/a;-><init>(Ljava/lang/String;II)V

    .line 10
    sput-object v0, Lorg/tensorflow/lite/a;->FLOAT32:Lorg/tensorflow/lite/a;

    .line 12
    new-instance v0, Lorg/tensorflow/lite/a;

    .line 14
    const-string v1, "INT32"

    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v2}, Lorg/tensorflow/lite/a;-><init>(Ljava/lang/String;II)V

    .line 20
    sput-object v0, Lorg/tensorflow/lite/a;->INT32:Lorg/tensorflow/lite/a;

    .line 22
    new-instance v0, Lorg/tensorflow/lite/a;

    .line 24
    const-string v1, "UINT8"

    .line 26
    const/4 v3, 0x3

    .line 27
    invoke-direct {v0, v1, v2, v3}, Lorg/tensorflow/lite/a;-><init>(Ljava/lang/String;II)V

    .line 30
    sput-object v0, Lorg/tensorflow/lite/a;->UINT8:Lorg/tensorflow/lite/a;

    .line 32
    new-instance v0, Lorg/tensorflow/lite/a;

    .line 34
    const-string v1, "INT64"

    .line 36
    const/4 v2, 0x4

    .line 37
    invoke-direct {v0, v1, v3, v2}, Lorg/tensorflow/lite/a;-><init>(Ljava/lang/String;II)V

    .line 40
    sput-object v0, Lorg/tensorflow/lite/a;->INT64:Lorg/tensorflow/lite/a;

    .line 42
    new-instance v0, Lorg/tensorflow/lite/a;

    .line 44
    const-string v1, "STRING"

    .line 46
    const/4 v3, 0x5

    .line 47
    invoke-direct {v0, v1, v2, v3}, Lorg/tensorflow/lite/a;-><init>(Ljava/lang/String;II)V

    .line 50
    sput-object v0, Lorg/tensorflow/lite/a;->STRING:Lorg/tensorflow/lite/a;

    .line 52
    new-instance v0, Lorg/tensorflow/lite/a;

    .line 54
    const-string v1, "BOOL"

    .line 56
    const/4 v2, 0x6

    .line 57
    invoke-direct {v0, v1, v3, v2}, Lorg/tensorflow/lite/a;-><init>(Ljava/lang/String;II)V

    .line 60
    sput-object v0, Lorg/tensorflow/lite/a;->BOOL:Lorg/tensorflow/lite/a;

    .line 62
    new-instance v0, Lorg/tensorflow/lite/a;

    .line 64
    const-string v1, "INT16"

    .line 66
    const/4 v3, 0x7

    .line 67
    invoke-direct {v0, v1, v2, v3}, Lorg/tensorflow/lite/a;-><init>(Ljava/lang/String;II)V

    .line 70
    sput-object v0, Lorg/tensorflow/lite/a;->INT16:Lorg/tensorflow/lite/a;

    .line 72
    new-instance v0, Lorg/tensorflow/lite/a;

    .line 74
    const-string v1, "INT8"

    .line 76
    const/16 v2, 0x9

    .line 78
    invoke-direct {v0, v1, v3, v2}, Lorg/tensorflow/lite/a;-><init>(Ljava/lang/String;II)V

    .line 81
    sput-object v0, Lorg/tensorflow/lite/a;->INT8:Lorg/tensorflow/lite/a;

    .line 83
    invoke-static {}, Lorg/tensorflow/lite/a;->a()[Lorg/tensorflow/lite/a;

    .line 86
    move-result-object v0

    .line 87
    sput-object v0, Lorg/tensorflow/lite/a;->$VALUES:[Lorg/tensorflow/lite/a;

    .line 89
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x0
        }
        names = {
            "$enum$name",
            "$enum$ordinal",
            "value"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput p3, p0, Lorg/tensorflow/lite/a;->value:I

    .line 6
    return-void
.end method

.method private static synthetic a()[Lorg/tensorflow/lite/a;
    .locals 8

    .prologue
    .line 1
    sget-object v0, Lorg/tensorflow/lite/a;->FLOAT32:Lorg/tensorflow/lite/a;

    .line 3
    sget-object v1, Lorg/tensorflow/lite/a;->INT32:Lorg/tensorflow/lite/a;

    .line 5
    sget-object v2, Lorg/tensorflow/lite/a;->UINT8:Lorg/tensorflow/lite/a;

    .line 7
    sget-object v3, Lorg/tensorflow/lite/a;->INT64:Lorg/tensorflow/lite/a;

    .line 9
    sget-object v4, Lorg/tensorflow/lite/a;->STRING:Lorg/tensorflow/lite/a;

    .line 11
    sget-object v5, Lorg/tensorflow/lite/a;->BOOL:Lorg/tensorflow/lite/a;

    .line 13
    sget-object v6, Lorg/tensorflow/lite/a;->INT16:Lorg/tensorflow/lite/a;

    .line 15
    sget-object v7, Lorg/tensorflow/lite/a;->INT8:Lorg/tensorflow/lite/a;

    .line 17
    filled-new-array/range {v0 .. v7}, [Lorg/tensorflow/lite/a;

    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lorg/tensorflow/lite/a;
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
    const-class v0, Lorg/tensorflow/lite/a;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lorg/tensorflow/lite/a;

    .line 9
    return-object p0
.end method

.method public static values()[Lorg/tensorflow/lite/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lorg/tensorflow/lite/a;->$VALUES:[Lorg/tensorflow/lite/a;

    .line 3
    invoke-virtual {v0}, [Lorg/tensorflow/lite/a;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lorg/tensorflow/lite/a;

    .line 9
    return-object v0
.end method


# virtual methods
.method public b()I
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    packed-switch v0, :pswitch_data_0

    .line 9
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    const-string v2, "DataType error: DataType "

    .line 15
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    const-string v2, " is not supported yet"

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    move-result-object v1

    .line 30
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 33
    throw v0

    .line 34
    :pswitch_0
    const/4 v0, 0x2

    .line 35
    return v0

    .line 36
    :pswitch_1
    return v1

    .line 37
    :pswitch_2
    const/16 v0, 0x8

    .line 39
    return v0

    .line 40
    :pswitch_3
    const/4 v0, 0x1

    .line 41
    return v0

    .line 42
    :pswitch_4
    const/4 v0, 0x4

    .line 43
    return v0

    .line 6
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_3
    .end packed-switch
.end method

.method c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lorg/tensorflow/lite/a;->value:I

    .line 3
    return v0
.end method
