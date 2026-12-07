.class public final enum Lorg/tensorflow/lite/f$a$a;
.super Ljava/lang/Enum;
.source "InterpreterApi.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/tensorflow/lite/f$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lorg/tensorflow/lite/f$a$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lorg/tensorflow/lite/f$a$a;

.field public static final enum FROM_APPLICATION_ONLY:Lorg/tensorflow/lite/f$a$a;

.field public static final enum FROM_SYSTEM_ONLY:Lorg/tensorflow/lite/f$a$a;

.field public static final enum PREFER_SYSTEM_OVER_APPLICATION:Lorg/tensorflow/lite/f$a$a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lorg/tensorflow/lite/f$a$a;

    .line 3
    const-string v1, "FROM_APPLICATION_ONLY"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lorg/tensorflow/lite/f$a$a;->FROM_APPLICATION_ONLY:Lorg/tensorflow/lite/f$a$a;

    .line 11
    new-instance v0, Lorg/tensorflow/lite/f$a$a;

    .line 13
    const-string v1, "FROM_SYSTEM_ONLY"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Lorg/tensorflow/lite/f$a$a;->FROM_SYSTEM_ONLY:Lorg/tensorflow/lite/f$a$a;

    .line 21
    new-instance v0, Lorg/tensorflow/lite/f$a$a;

    .line 23
    const-string v1, "PREFER_SYSTEM_OVER_APPLICATION"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Lorg/tensorflow/lite/f$a$a;->PREFER_SYSTEM_OVER_APPLICATION:Lorg/tensorflow/lite/f$a$a;

    .line 31
    invoke-static {}, Lorg/tensorflow/lite/f$a$a;->a()[Lorg/tensorflow/lite/f$a$a;

    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lorg/tensorflow/lite/f$a$a;->$VALUES:[Lorg/tensorflow/lite/f$a$a;

    .line 37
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

.method private static synthetic a()[Lorg/tensorflow/lite/f$a$a;
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lorg/tensorflow/lite/f$a$a;->FROM_APPLICATION_ONLY:Lorg/tensorflow/lite/f$a$a;

    .line 3
    sget-object v1, Lorg/tensorflow/lite/f$a$a;->FROM_SYSTEM_ONLY:Lorg/tensorflow/lite/f$a$a;

    .line 5
    sget-object v2, Lorg/tensorflow/lite/f$a$a;->PREFER_SYSTEM_OVER_APPLICATION:Lorg/tensorflow/lite/f$a$a;

    .line 7
    filled-new-array {v0, v1, v2}, [Lorg/tensorflow/lite/f$a$a;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lorg/tensorflow/lite/f$a$a;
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
    const-class v0, Lorg/tensorflow/lite/f$a$a;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lorg/tensorflow/lite/f$a$a;

    .line 9
    return-object p0
.end method

.method public static values()[Lorg/tensorflow/lite/f$a$a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lorg/tensorflow/lite/f$a$a;->$VALUES:[Lorg/tensorflow/lite/f$a$a;

    .line 3
    invoke-virtual {v0}, [Lorg/tensorflow/lite/f$a$a;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lorg/tensorflow/lite/f$a$a;

    .line 9
    return-object v0
.end method
