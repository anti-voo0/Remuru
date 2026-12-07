.class public final enum Lcom/airbnb/lottie/parser/moshi/c$b;
.super Ljava/lang/Enum;
.source "JsonReader.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/airbnb/lottie/parser/moshi/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/airbnb/lottie/parser/moshi/c$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/airbnb/lottie/parser/moshi/c$b;

.field public static final enum BEGIN_ARRAY:Lcom/airbnb/lottie/parser/moshi/c$b;

.field public static final enum BEGIN_OBJECT:Lcom/airbnb/lottie/parser/moshi/c$b;

.field public static final enum BOOLEAN:Lcom/airbnb/lottie/parser/moshi/c$b;

.field public static final enum END_ARRAY:Lcom/airbnb/lottie/parser/moshi/c$b;

.field public static final enum END_DOCUMENT:Lcom/airbnb/lottie/parser/moshi/c$b;

.field public static final enum END_OBJECT:Lcom/airbnb/lottie/parser/moshi/c$b;

.field public static final enum NAME:Lcom/airbnb/lottie/parser/moshi/c$b;

.field public static final enum NULL:Lcom/airbnb/lottie/parser/moshi/c$b;

.field public static final enum NUMBER:Lcom/airbnb/lottie/parser/moshi/c$b;

.field public static final enum STRING:Lcom/airbnb/lottie/parser/moshi/c$b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 3
    const-string v1, "BEGIN_ARRAY"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->BEGIN_ARRAY:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 11
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 13
    const-string v1, "END_ARRAY"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->END_ARRAY:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 21
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 23
    const-string v1, "BEGIN_OBJECT"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->BEGIN_OBJECT:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 31
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 33
    const-string v1, "END_OBJECT"

    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->END_OBJECT:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 41
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 43
    const-string v1, "NAME"

    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->NAME:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 51
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 53
    const-string v1, "STRING"

    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 59
    sput-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->STRING:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 61
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 63
    const-string v1, "NUMBER"

    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 69
    sput-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->NUMBER:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 71
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 73
    const-string v1, "BOOLEAN"

    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 79
    sput-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->BOOLEAN:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 81
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 83
    const-string v1, "NULL"

    .line 85
    const/16 v2, 0x8

    .line 87
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 90
    sput-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->NULL:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 92
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 94
    const-string v1, "END_DOCUMENT"

    .line 96
    const/16 v2, 0x9

    .line 98
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 101
    sput-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->END_DOCUMENT:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 103
    invoke-static {}, Lcom/airbnb/lottie/parser/moshi/c$b;->a()[Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 106
    move-result-object v0

    .line 107
    sput-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->$VALUES:[Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 109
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

.method private static synthetic a()[Lcom/airbnb/lottie/parser/moshi/c$b;
    .locals 10

    .prologue
    .line 1
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->BEGIN_ARRAY:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 3
    sget-object v1, Lcom/airbnb/lottie/parser/moshi/c$b;->END_ARRAY:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 5
    sget-object v2, Lcom/airbnb/lottie/parser/moshi/c$b;->BEGIN_OBJECT:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 7
    sget-object v3, Lcom/airbnb/lottie/parser/moshi/c$b;->END_OBJECT:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 9
    sget-object v4, Lcom/airbnb/lottie/parser/moshi/c$b;->NAME:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 11
    sget-object v5, Lcom/airbnb/lottie/parser/moshi/c$b;->STRING:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 13
    sget-object v6, Lcom/airbnb/lottie/parser/moshi/c$b;->NUMBER:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 15
    sget-object v7, Lcom/airbnb/lottie/parser/moshi/c$b;->BOOLEAN:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 17
    sget-object v8, Lcom/airbnb/lottie/parser/moshi/c$b;->NULL:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 19
    sget-object v9, Lcom/airbnb/lottie/parser/moshi/c$b;->END_DOCUMENT:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 21
    filled-new-array/range {v0 .. v9}, [Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/c$b;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/airbnb/lottie/parser/moshi/c$b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->$VALUES:[Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 3
    invoke-virtual {v0}, [Lcom/airbnb/lottie/parser/moshi/c$b;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 9
    return-object v0
.end method
