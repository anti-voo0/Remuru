.class public final enum Landroidx/datastore/preferences/e$f$b;
.super Ljava/lang/Enum;
.source "PreferencesProto.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/datastore/preferences/e$f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/datastore/preferences/e$f$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Landroidx/datastore/preferences/e$f$b;

.field public static final enum BOOLEAN:Landroidx/datastore/preferences/e$f$b;

.field public static final enum DOUBLE:Landroidx/datastore/preferences/e$f$b;

.field public static final enum FLOAT:Landroidx/datastore/preferences/e$f$b;

.field public static final enum INTEGER:Landroidx/datastore/preferences/e$f$b;

.field public static final enum LONG:Landroidx/datastore/preferences/e$f$b;

.field public static final enum STRING:Landroidx/datastore/preferences/e$f$b;

.field public static final enum STRING_SET:Landroidx/datastore/preferences/e$f$b;

.field public static final enum VALUE_NOT_SET:Landroidx/datastore/preferences/e$f$b;


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .prologue
    .line 1
    new-instance v0, Landroidx/datastore/preferences/e$f$b;

    .line 3
    const-string v1, "BOOLEAN"

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Landroidx/datastore/preferences/e$f$b;-><init>(Ljava/lang/String;II)V

    .line 10
    sput-object v0, Landroidx/datastore/preferences/e$f$b;->BOOLEAN:Landroidx/datastore/preferences/e$f$b;

    .line 12
    new-instance v1, Landroidx/datastore/preferences/e$f$b;

    .line 14
    const-string v4, "FLOAT"

    .line 16
    const/4 v5, 0x2

    .line 17
    invoke-direct {v1, v4, v3, v5}, Landroidx/datastore/preferences/e$f$b;-><init>(Ljava/lang/String;II)V

    .line 20
    sput-object v1, Landroidx/datastore/preferences/e$f$b;->FLOAT:Landroidx/datastore/preferences/e$f$b;

    .line 22
    move v3, v2

    .line 23
    new-instance v2, Landroidx/datastore/preferences/e$f$b;

    .line 25
    const-string v4, "INTEGER"

    .line 27
    const/4 v6, 0x3

    .line 28
    invoke-direct {v2, v4, v5, v6}, Landroidx/datastore/preferences/e$f$b;-><init>(Ljava/lang/String;II)V

    .line 31
    sput-object v2, Landroidx/datastore/preferences/e$f$b;->INTEGER:Landroidx/datastore/preferences/e$f$b;

    .line 33
    move v4, v3

    .line 34
    new-instance v3, Landroidx/datastore/preferences/e$f$b;

    .line 36
    const-string v5, "LONG"

    .line 38
    const/4 v7, 0x4

    .line 39
    invoke-direct {v3, v5, v6, v7}, Landroidx/datastore/preferences/e$f$b;-><init>(Ljava/lang/String;II)V

    .line 42
    sput-object v3, Landroidx/datastore/preferences/e$f$b;->LONG:Landroidx/datastore/preferences/e$f$b;

    .line 44
    move v5, v4

    .line 45
    new-instance v4, Landroidx/datastore/preferences/e$f$b;

    .line 47
    const-string v6, "STRING"

    .line 49
    const/4 v8, 0x5

    .line 50
    invoke-direct {v4, v6, v7, v8}, Landroidx/datastore/preferences/e$f$b;-><init>(Ljava/lang/String;II)V

    .line 53
    sput-object v4, Landroidx/datastore/preferences/e$f$b;->STRING:Landroidx/datastore/preferences/e$f$b;

    .line 55
    move v6, v5

    .line 56
    new-instance v5, Landroidx/datastore/preferences/e$f$b;

    .line 58
    const-string v7, "STRING_SET"

    .line 60
    const/4 v9, 0x6

    .line 61
    invoke-direct {v5, v7, v8, v9}, Landroidx/datastore/preferences/e$f$b;-><init>(Ljava/lang/String;II)V

    .line 64
    sput-object v5, Landroidx/datastore/preferences/e$f$b;->STRING_SET:Landroidx/datastore/preferences/e$f$b;

    .line 66
    move v7, v6

    .line 67
    new-instance v6, Landroidx/datastore/preferences/e$f$b;

    .line 69
    const-string v8, "DOUBLE"

    .line 71
    const/4 v10, 0x7

    .line 72
    invoke-direct {v6, v8, v9, v10}, Landroidx/datastore/preferences/e$f$b;-><init>(Ljava/lang/String;II)V

    .line 75
    sput-object v6, Landroidx/datastore/preferences/e$f$b;->DOUBLE:Landroidx/datastore/preferences/e$f$b;

    .line 77
    move v8, v7

    .line 78
    new-instance v7, Landroidx/datastore/preferences/e$f$b;

    .line 80
    const-string v9, "VALUE_NOT_SET"

    .line 82
    invoke-direct {v7, v9, v10, v8}, Landroidx/datastore/preferences/e$f$b;-><init>(Ljava/lang/String;II)V

    .line 85
    sput-object v7, Landroidx/datastore/preferences/e$f$b;->VALUE_NOT_SET:Landroidx/datastore/preferences/e$f$b;

    .line 87
    filled-new-array/range {v0 .. v7}, [Landroidx/datastore/preferences/e$f$b;

    .line 90
    move-result-object v0

    .line 91
    sput-object v0, Landroidx/datastore/preferences/e$f$b;->$VALUES:[Landroidx/datastore/preferences/e$f$b;

    .line 93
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
    iput p3, p0, Landroidx/datastore/preferences/e$f$b;->value:I

    .line 6
    return-void
.end method

.method public static a(I)Landroidx/datastore/preferences/e$f$b;
    .locals 0

    .prologue
    .line 1
    packed-switch p0, :pswitch_data_0

    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0

    .line 6
    :pswitch_0
    sget-object p0, Landroidx/datastore/preferences/e$f$b;->DOUBLE:Landroidx/datastore/preferences/e$f$b;

    .line 8
    return-object p0

    .line 9
    :pswitch_1
    sget-object p0, Landroidx/datastore/preferences/e$f$b;->STRING_SET:Landroidx/datastore/preferences/e$f$b;

    .line 11
    return-object p0

    .line 12
    :pswitch_2
    sget-object p0, Landroidx/datastore/preferences/e$f$b;->STRING:Landroidx/datastore/preferences/e$f$b;

    .line 14
    return-object p0

    .line 15
    :pswitch_3
    sget-object p0, Landroidx/datastore/preferences/e$f$b;->LONG:Landroidx/datastore/preferences/e$f$b;

    .line 17
    return-object p0

    .line 18
    :pswitch_4
    sget-object p0, Landroidx/datastore/preferences/e$f$b;->INTEGER:Landroidx/datastore/preferences/e$f$b;

    .line 20
    return-object p0

    .line 21
    :pswitch_5
    sget-object p0, Landroidx/datastore/preferences/e$f$b;->FLOAT:Landroidx/datastore/preferences/e$f$b;

    .line 23
    return-object p0

    .line 24
    :pswitch_6
    sget-object p0, Landroidx/datastore/preferences/e$f$b;->BOOLEAN:Landroidx/datastore/preferences/e$f$b;

    .line 26
    return-object p0

    .line 27
    :pswitch_7
    sget-object p0, Landroidx/datastore/preferences/e$f$b;->VALUE_NOT_SET:Landroidx/datastore/preferences/e$f$b;

    .line 29
    return-object p0

    .line 1
    nop

    :pswitch_data_0
    .packed-switch 0x0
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

.method public static b(I)Landroidx/datastore/preferences/e$f$b;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/datastore/preferences/e$f$b;->a(I)Landroidx/datastore/preferences/e$f$b;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/datastore/preferences/e$f$b;
    .locals 1

    .prologue
    .line 1
    const-class v0, Landroidx/datastore/preferences/e$f$b;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/datastore/preferences/e$f$b;

    .line 9
    return-object p0
.end method

.method public static values()[Landroidx/datastore/preferences/e$f$b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/datastore/preferences/e$f$b;->$VALUES:[Landroidx/datastore/preferences/e$f$b;

    .line 3
    invoke-virtual {v0}, [Landroidx/datastore/preferences/e$f$b;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Landroidx/datastore/preferences/e$f$b;

    .line 9
    return-object v0
.end method


# virtual methods
.method public getNumber()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/datastore/preferences/e$f$b;->value:I

    .line 3
    return v0
.end method
