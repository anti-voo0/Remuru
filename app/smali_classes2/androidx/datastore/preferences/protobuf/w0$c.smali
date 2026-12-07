.class public final enum Landroidx/datastore/preferences/protobuf/w0$c;
.super Ljava/lang/Enum;
.source "Field.java"

# interfaces
.implements Landroidx/datastore/preferences/protobuf/p1$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/datastore/preferences/protobuf/w0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/datastore/preferences/protobuf/w0$c$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/datastore/preferences/protobuf/w0$c;",
        ">;",
        "Landroidx/datastore/preferences/protobuf/p1$c;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Landroidx/datastore/preferences/protobuf/w0$c;

.field public static final enum CARDINALITY_OPTIONAL:Landroidx/datastore/preferences/protobuf/w0$c;

.field public static final CARDINALITY_OPTIONAL_VALUE:I = 0x1

.field public static final enum CARDINALITY_REPEATED:Landroidx/datastore/preferences/protobuf/w0$c;

.field public static final CARDINALITY_REPEATED_VALUE:I = 0x3

.field public static final enum CARDINALITY_REQUIRED:Landroidx/datastore/preferences/protobuf/w0$c;

.field public static final CARDINALITY_REQUIRED_VALUE:I = 0x2

.field public static final enum CARDINALITY_UNKNOWN:Landroidx/datastore/preferences/protobuf/w0$c;

.field public static final CARDINALITY_UNKNOWN_VALUE:I

.field public static final enum UNRECOGNIZED:Landroidx/datastore/preferences/protobuf/w0$c;

.field private static final internalValueMap:Landroidx/datastore/preferences/protobuf/p1$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/datastore/preferences/protobuf/p1$d<",
            "Landroidx/datastore/preferences/protobuf/w0$c;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .prologue
    .line 1
    new-instance v0, Landroidx/datastore/preferences/protobuf/w0$c;

    .line 3
    const-string v1, "CARDINALITY_UNKNOWN"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Landroidx/datastore/preferences/protobuf/w0$c;-><init>(Ljava/lang/String;II)V

    .line 9
    sput-object v0, Landroidx/datastore/preferences/protobuf/w0$c;->CARDINALITY_UNKNOWN:Landroidx/datastore/preferences/protobuf/w0$c;

    .line 11
    new-instance v1, Landroidx/datastore/preferences/protobuf/w0$c;

    .line 13
    const-string v2, "CARDINALITY_OPTIONAL"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Landroidx/datastore/preferences/protobuf/w0$c;-><init>(Ljava/lang/String;II)V

    .line 19
    sput-object v1, Landroidx/datastore/preferences/protobuf/w0$c;->CARDINALITY_OPTIONAL:Landroidx/datastore/preferences/protobuf/w0$c;

    .line 21
    new-instance v2, Landroidx/datastore/preferences/protobuf/w0$c;

    .line 23
    const-string v3, "CARDINALITY_REQUIRED"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, Landroidx/datastore/preferences/protobuf/w0$c;-><init>(Ljava/lang/String;II)V

    .line 29
    sput-object v2, Landroidx/datastore/preferences/protobuf/w0$c;->CARDINALITY_REQUIRED:Landroidx/datastore/preferences/protobuf/w0$c;

    .line 31
    new-instance v3, Landroidx/datastore/preferences/protobuf/w0$c;

    .line 33
    const-string v4, "CARDINALITY_REPEATED"

    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5, v5}, Landroidx/datastore/preferences/protobuf/w0$c;-><init>(Ljava/lang/String;II)V

    .line 39
    sput-object v3, Landroidx/datastore/preferences/protobuf/w0$c;->CARDINALITY_REPEATED:Landroidx/datastore/preferences/protobuf/w0$c;

    .line 41
    new-instance v4, Landroidx/datastore/preferences/protobuf/w0$c;

    .line 43
    const/4 v5, 0x4

    .line 44
    const/4 v6, -0x1

    .line 45
    const-string v7, "UNRECOGNIZED"

    .line 47
    invoke-direct {v4, v7, v5, v6}, Landroidx/datastore/preferences/protobuf/w0$c;-><init>(Ljava/lang/String;II)V

    .line 50
    sput-object v4, Landroidx/datastore/preferences/protobuf/w0$c;->UNRECOGNIZED:Landroidx/datastore/preferences/protobuf/w0$c;

    .line 52
    filled-new-array {v0, v1, v2, v3, v4}, [Landroidx/datastore/preferences/protobuf/w0$c;

    .line 55
    move-result-object v0

    .line 56
    sput-object v0, Landroidx/datastore/preferences/protobuf/w0$c;->$VALUES:[Landroidx/datastore/preferences/protobuf/w0$c;

    .line 58
    new-instance v0, Landroidx/datastore/preferences/protobuf/w0$c$a;

    .line 60
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 63
    sput-object v0, Landroidx/datastore/preferences/protobuf/w0$c;->internalValueMap:Landroidx/datastore/preferences/protobuf/p1$d;

    .line 65
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput p3, p0, Landroidx/datastore/preferences/protobuf/w0$c;->value:I

    .line 6
    return-void
.end method

.method public static a(I)Landroidx/datastore/preferences/protobuf/w0$c;
    .locals 1

    .prologue
    .line 1
    if-eqz p0, :cond_3

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_2

    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_1

    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p0, v0, :cond_0

    .line 12
    const/4 p0, 0x0

    .line 13
    return-object p0

    .line 14
    :cond_0
    sget-object p0, Landroidx/datastore/preferences/protobuf/w0$c;->CARDINALITY_REPEATED:Landroidx/datastore/preferences/protobuf/w0$c;

    .line 16
    return-object p0

    .line 17
    :cond_1
    sget-object p0, Landroidx/datastore/preferences/protobuf/w0$c;->CARDINALITY_REQUIRED:Landroidx/datastore/preferences/protobuf/w0$c;

    .line 19
    return-object p0

    .line 20
    :cond_2
    sget-object p0, Landroidx/datastore/preferences/protobuf/w0$c;->CARDINALITY_OPTIONAL:Landroidx/datastore/preferences/protobuf/w0$c;

    .line 22
    return-object p0

    .line 23
    :cond_3
    sget-object p0, Landroidx/datastore/preferences/protobuf/w0$c;->CARDINALITY_UNKNOWN:Landroidx/datastore/preferences/protobuf/w0$c;

    .line 25
    return-object p0
.end method

.method public static b()Landroidx/datastore/preferences/protobuf/p1$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/datastore/preferences/protobuf/p1$d<",
            "Landroidx/datastore/preferences/protobuf/w0$c;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/datastore/preferences/protobuf/w0$c;->internalValueMap:Landroidx/datastore/preferences/protobuf/p1$d;

    .line 3
    return-object v0
.end method

.method public static c()Landroidx/datastore/preferences/protobuf/p1$e;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/datastore/preferences/protobuf/w0$c$b;->a:Landroidx/datastore/preferences/protobuf/p1$e;

    .line 3
    return-object v0
.end method

.method public static d(I)Landroidx/datastore/preferences/protobuf/w0$c;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/datastore/preferences/protobuf/w0$c;->a(I)Landroidx/datastore/preferences/protobuf/w0$c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/datastore/preferences/protobuf/w0$c;
    .locals 1

    .prologue
    .line 1
    const-class v0, Landroidx/datastore/preferences/protobuf/w0$c;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/datastore/preferences/protobuf/w0$c;

    .line 9
    return-object p0
.end method

.method public static values()[Landroidx/datastore/preferences/protobuf/w0$c;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/datastore/preferences/protobuf/w0$c;->$VALUES:[Landroidx/datastore/preferences/protobuf/w0$c;

    .line 3
    invoke-virtual {v0}, [Landroidx/datastore/preferences/protobuf/w0$c;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Landroidx/datastore/preferences/protobuf/w0$c;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/datastore/preferences/protobuf/w0$c;->UNRECOGNIZED:Landroidx/datastore/preferences/protobuf/w0$c;

    .line 3
    if-eq p0, v0, :cond_0

    .line 5
    iget v0, p0, Landroidx/datastore/preferences/protobuf/w0$c;->value:I

    .line 7
    return v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 10
    const-string v1, "Can\'t get the number of an unknown enum value."

    .line 12
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    throw v0
.end method
