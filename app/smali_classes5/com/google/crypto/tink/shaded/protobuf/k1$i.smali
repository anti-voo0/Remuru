.class public final enum Lcom/google/crypto/tink/shaded/protobuf/k1$i;
.super Ljava/lang/Enum;
.source "GeneratedMessageLite.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/shaded/protobuf/k1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "i"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/crypto/tink/shaded/protobuf/k1$i;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/google/crypto/tink/shaded/protobuf/k1$i;

.field public static final enum BUILD_MESSAGE_INFO:Lcom/google/crypto/tink/shaded/protobuf/k1$i;

.field public static final enum GET_DEFAULT_INSTANCE:Lcom/google/crypto/tink/shaded/protobuf/k1$i;

.field public static final enum GET_MEMOIZED_IS_INITIALIZED:Lcom/google/crypto/tink/shaded/protobuf/k1$i;

.field public static final enum GET_PARSER:Lcom/google/crypto/tink/shaded/protobuf/k1$i;

.field public static final enum NEW_BUILDER:Lcom/google/crypto/tink/shaded/protobuf/k1$i;

.field public static final enum NEW_MUTABLE_INSTANCE:Lcom/google/crypto/tink/shaded/protobuf/k1$i;

.field public static final enum SET_MEMOIZED_IS_INITIALIZED:Lcom/google/crypto/tink/shaded/protobuf/k1$i;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .prologue
    .line 1
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 3
    const-string v1, "GET_MEMOIZED_IS_INITIALIZED"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lcom/google/crypto/tink/shaded/protobuf/k1$i;->GET_MEMOIZED_IS_INITIALIZED:Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 11
    new-instance v1, Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 13
    const-string v2, "SET_MEMOIZED_IS_INITIALIZED"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lcom/google/crypto/tink/shaded/protobuf/k1$i;->SET_MEMOIZED_IS_INITIALIZED:Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 21
    new-instance v2, Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 23
    const-string v3, "BUILD_MESSAGE_INFO"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v2, Lcom/google/crypto/tink/shaded/protobuf/k1$i;->BUILD_MESSAGE_INFO:Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 31
    new-instance v3, Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 33
    const-string v4, "NEW_MUTABLE_INSTANCE"

    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v3, Lcom/google/crypto/tink/shaded/protobuf/k1$i;->NEW_MUTABLE_INSTANCE:Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 41
    new-instance v4, Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 43
    const-string v5, "NEW_BUILDER"

    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v4, Lcom/google/crypto/tink/shaded/protobuf/k1$i;->NEW_BUILDER:Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 51
    new-instance v5, Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 53
    const-string v6, "GET_DEFAULT_INSTANCE"

    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 59
    sput-object v5, Lcom/google/crypto/tink/shaded/protobuf/k1$i;->GET_DEFAULT_INSTANCE:Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 61
    new-instance v6, Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 63
    const-string v7, "GET_PARSER"

    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v6, v7, v8}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 69
    sput-object v6, Lcom/google/crypto/tink/shaded/protobuf/k1$i;->GET_PARSER:Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 71
    filled-new-array/range {v0 .. v6}, [Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 74
    move-result-object v0

    .line 75
    sput-object v0, Lcom/google/crypto/tink/shaded/protobuf/k1$i;->$VALUES:[Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 77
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

    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/crypto/tink/shaded/protobuf/k1$i;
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
    const-class v0, Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/crypto/tink/shaded/protobuf/k1$i;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/k1$i;->$VALUES:[Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 3
    invoke-virtual {v0}, [Lcom/google/crypto/tink/shaded/protobuf/k1$i;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/crypto/tink/shaded/protobuf/k1$i;

    .line 9
    return-object v0
.end method
