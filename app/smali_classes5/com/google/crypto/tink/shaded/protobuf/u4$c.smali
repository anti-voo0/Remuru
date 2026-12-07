.class public final enum Lcom/google/crypto/tink/shaded/protobuf/u4$c;
.super Ljava/lang/Enum;
.source "Value.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/shaded/protobuf/u4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/crypto/tink/shaded/protobuf/u4$c;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/google/crypto/tink/shaded/protobuf/u4$c;

.field public static final enum BOOL_VALUE:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

.field public static final enum KIND_NOT_SET:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

.field public static final enum LIST_VALUE:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

.field public static final enum NULL_VALUE:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

.field public static final enum NUMBER_VALUE:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

.field public static final enum STRING_VALUE:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

.field public static final enum STRUCT_VALUE:Lcom/google/crypto/tink/shaded/protobuf/u4$c;


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .prologue
    .line 1
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 3
    const-string v1, "NULL_VALUE"

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/u4$c;-><init>(Ljava/lang/String;II)V

    .line 10
    sput-object v0, Lcom/google/crypto/tink/shaded/protobuf/u4$c;->NULL_VALUE:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 12
    new-instance v1, Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 14
    const-string v4, "NUMBER_VALUE"

    .line 16
    const/4 v5, 0x2

    .line 17
    invoke-direct {v1, v4, v3, v5}, Lcom/google/crypto/tink/shaded/protobuf/u4$c;-><init>(Ljava/lang/String;II)V

    .line 20
    sput-object v1, Lcom/google/crypto/tink/shaded/protobuf/u4$c;->NUMBER_VALUE:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 22
    move v3, v2

    .line 23
    new-instance v2, Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 25
    const-string v4, "STRING_VALUE"

    .line 27
    const/4 v6, 0x3

    .line 28
    invoke-direct {v2, v4, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/u4$c;-><init>(Ljava/lang/String;II)V

    .line 31
    sput-object v2, Lcom/google/crypto/tink/shaded/protobuf/u4$c;->STRING_VALUE:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 33
    move v4, v3

    .line 34
    new-instance v3, Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 36
    const-string v5, "BOOL_VALUE"

    .line 38
    const/4 v7, 0x4

    .line 39
    invoke-direct {v3, v5, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/u4$c;-><init>(Ljava/lang/String;II)V

    .line 42
    sput-object v3, Lcom/google/crypto/tink/shaded/protobuf/u4$c;->BOOL_VALUE:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 44
    move v5, v4

    .line 45
    new-instance v4, Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 47
    const-string v6, "STRUCT_VALUE"

    .line 49
    const/4 v8, 0x5

    .line 50
    invoke-direct {v4, v6, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/u4$c;-><init>(Ljava/lang/String;II)V

    .line 53
    sput-object v4, Lcom/google/crypto/tink/shaded/protobuf/u4$c;->STRUCT_VALUE:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 55
    move v6, v5

    .line 56
    new-instance v5, Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 58
    const-string v7, "LIST_VALUE"

    .line 60
    const/4 v9, 0x6

    .line 61
    invoke-direct {v5, v7, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/u4$c;-><init>(Ljava/lang/String;II)V

    .line 64
    sput-object v5, Lcom/google/crypto/tink/shaded/protobuf/u4$c;->LIST_VALUE:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 66
    move v7, v6

    .line 67
    new-instance v6, Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 69
    const-string v8, "KIND_NOT_SET"

    .line 71
    invoke-direct {v6, v8, v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/u4$c;-><init>(Ljava/lang/String;II)V

    .line 74
    sput-object v6, Lcom/google/crypto/tink/shaded/protobuf/u4$c;->KIND_NOT_SET:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 76
    filled-new-array/range {v0 .. v6}, [Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 79
    move-result-object v0

    .line 80
    sput-object v0, Lcom/google/crypto/tink/shaded/protobuf/u4$c;->$VALUES:[Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 82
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
    iput p3, p0, Lcom/google/crypto/tink/shaded/protobuf/u4$c;->value:I

    .line 6
    return-void
.end method

.method public static a(I)Lcom/google/crypto/tink/shaded/protobuf/u4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .prologue
    .line 1
    packed-switch p0, :pswitch_data_0

    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0

    .line 6
    :pswitch_0
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/u4$c;->LIST_VALUE:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 8
    return-object p0

    .line 9
    :pswitch_1
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/u4$c;->STRUCT_VALUE:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 11
    return-object p0

    .line 12
    :pswitch_2
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/u4$c;->BOOL_VALUE:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 14
    return-object p0

    .line 15
    :pswitch_3
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/u4$c;->STRING_VALUE:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 17
    return-object p0

    .line 18
    :pswitch_4
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/u4$c;->NUMBER_VALUE:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 20
    return-object p0

    .line 21
    :pswitch_5
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/u4$c;->NULL_VALUE:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 23
    return-object p0

    .line 24
    :pswitch_6
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/u4$c;->KIND_NOT_SET:Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 26
    return-object p0

    .line 1
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static b(I)Lcom/google/crypto/tink/shaded/protobuf/u4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/crypto/tink/shaded/protobuf/u4$c;->a(I)Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/crypto/tink/shaded/protobuf/u4$c;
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
    const-class v0, Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/crypto/tink/shaded/protobuf/u4$c;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/u4$c;->$VALUES:[Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 3
    invoke-virtual {v0}, [Lcom/google/crypto/tink/shaded/protobuf/u4$c;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/crypto/tink/shaded/protobuf/u4$c;

    .line 9
    return-object v0
.end method


# virtual methods
.method public getNumber()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/u4$c;->value:I

    .line 3
    return v0
.end method
