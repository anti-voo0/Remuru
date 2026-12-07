.class public final enum Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;
.super Ljava/lang/Enum;
.source "DescriptorProtos.java"

# interfaces
.implements Lcom/google/crypto/tink/shaded/protobuf/r1$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/shaded/protobuf/d0$u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "j"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/crypto/tink/shaded/protobuf/d0$u$j$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;",
        ">;",
        "Lcom/google/crypto/tink/shaded/protobuf/r1$c;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

.field public static final enum TARGET_TYPE_ENUM:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

.field public static final enum TARGET_TYPE_ENUM_ENTRY:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

.field public static final TARGET_TYPE_ENUM_ENTRY_VALUE:I = 0x7

.field public static final TARGET_TYPE_ENUM_VALUE:I = 0x6

.field public static final enum TARGET_TYPE_EXTENSION_RANGE:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

.field public static final TARGET_TYPE_EXTENSION_RANGE_VALUE:I = 0x2

.field public static final enum TARGET_TYPE_FIELD:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

.field public static final TARGET_TYPE_FIELD_VALUE:I = 0x4

.field public static final enum TARGET_TYPE_FILE:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

.field public static final TARGET_TYPE_FILE_VALUE:I = 0x1

.field public static final enum TARGET_TYPE_MESSAGE:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

.field public static final TARGET_TYPE_MESSAGE_VALUE:I = 0x3

.field public static final enum TARGET_TYPE_METHOD:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

.field public static final TARGET_TYPE_METHOD_VALUE:I = 0x9

.field public static final enum TARGET_TYPE_ONEOF:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

.field public static final TARGET_TYPE_ONEOF_VALUE:I = 0x5

.field public static final enum TARGET_TYPE_SERVICE:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

.field public static final TARGET_TYPE_SERVICE_VALUE:I = 0x8

.field public static final enum TARGET_TYPE_UNKNOWN:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

.field public static final TARGET_TYPE_UNKNOWN_VALUE:I

.field private static final internalValueMap:Lcom/google/crypto/tink/shaded/protobuf/r1$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/shaded/protobuf/r1$d<",
            "Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .prologue
    .line 1
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 3
    const-string v1, "TARGET_TYPE_UNKNOWN"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;-><init>(Ljava/lang/String;II)V

    .line 9
    sput-object v0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_UNKNOWN:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 11
    new-instance v1, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 13
    const-string v2, "TARGET_TYPE_FILE"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;-><init>(Ljava/lang/String;II)V

    .line 19
    sput-object v1, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_FILE:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 21
    new-instance v2, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 23
    const-string v3, "TARGET_TYPE_EXTENSION_RANGE"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;-><init>(Ljava/lang/String;II)V

    .line 29
    sput-object v2, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_EXTENSION_RANGE:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 31
    new-instance v3, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 33
    const-string v4, "TARGET_TYPE_MESSAGE"

    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5, v5}, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;-><init>(Ljava/lang/String;II)V

    .line 39
    sput-object v3, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_MESSAGE:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 41
    new-instance v4, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 43
    const-string v5, "TARGET_TYPE_FIELD"

    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6, v6}, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;-><init>(Ljava/lang/String;II)V

    .line 49
    sput-object v4, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_FIELD:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 51
    new-instance v5, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 53
    const-string v6, "TARGET_TYPE_ONEOF"

    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;-><init>(Ljava/lang/String;II)V

    .line 59
    sput-object v5, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_ONEOF:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 61
    new-instance v6, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 63
    const-string v7, "TARGET_TYPE_ENUM"

    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v6, v7, v8, v8}, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;-><init>(Ljava/lang/String;II)V

    .line 69
    sput-object v6, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_ENUM:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 71
    new-instance v7, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 73
    const-string v8, "TARGET_TYPE_ENUM_ENTRY"

    .line 75
    const/4 v9, 0x7

    .line 76
    invoke-direct {v7, v8, v9, v9}, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;-><init>(Ljava/lang/String;II)V

    .line 79
    sput-object v7, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_ENUM_ENTRY:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 81
    new-instance v8, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 83
    const-string v9, "TARGET_TYPE_SERVICE"

    .line 85
    const/16 v10, 0x8

    .line 87
    invoke-direct {v8, v9, v10, v10}, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;-><init>(Ljava/lang/String;II)V

    .line 90
    sput-object v8, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_SERVICE:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 92
    new-instance v9, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 94
    const-string v10, "TARGET_TYPE_METHOD"

    .line 96
    const/16 v11, 0x9

    .line 98
    invoke-direct {v9, v10, v11, v11}, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;-><init>(Ljava/lang/String;II)V

    .line 101
    sput-object v9, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_METHOD:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 103
    filled-new-array/range {v0 .. v9}, [Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 106
    move-result-object v0

    .line 107
    sput-object v0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->$VALUES:[Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 109
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j$a;

    .line 111
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 114
    sput-object v0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->internalValueMap:Lcom/google/crypto/tink/shaded/protobuf/r1$d;

    .line 116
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
    iput p3, p0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->value:I

    .line 6
    return-void
.end method

.method public static a(I)Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;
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
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_METHOD:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 8
    return-object p0

    .line 9
    :pswitch_1
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_SERVICE:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 11
    return-object p0

    .line 12
    :pswitch_2
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_ENUM_ENTRY:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 14
    return-object p0

    .line 15
    :pswitch_3
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_ENUM:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 17
    return-object p0

    .line 18
    :pswitch_4
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_ONEOF:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 20
    return-object p0

    .line 21
    :pswitch_5
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_FIELD:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 23
    return-object p0

    .line 24
    :pswitch_6
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_MESSAGE:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 26
    return-object p0

    .line 27
    :pswitch_7
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_EXTENSION_RANGE:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 29
    return-object p0

    .line 30
    :pswitch_8
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_FILE:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 32
    return-object p0

    .line 33
    :pswitch_9
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->TARGET_TYPE_UNKNOWN:Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 35
    return-object p0

    .line 1
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static b()Lcom/google/crypto/tink/shaded/protobuf/r1$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/crypto/tink/shaded/protobuf/r1$d<",
            "Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->internalValueMap:Lcom/google/crypto/tink/shaded/protobuf/r1$d;

    .line 3
    return-object v0
.end method

.method public static c()Lcom/google/crypto/tink/shaded/protobuf/r1$e;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j$b;->a:Lcom/google/crypto/tink/shaded/protobuf/r1$e;

    .line 3
    return-object v0
.end method

.method public static d(I)Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;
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
    invoke-static {p0}, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->a(I)Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;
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
    const-class v0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->$VALUES:[Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 3
    invoke-virtual {v0}, [Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/d0$u$j;->value:I

    .line 3
    return v0
.end method
