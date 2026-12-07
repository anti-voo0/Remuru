.class public final enum Lcom/loc/u$c;
.super Ljava/lang/Enum;
.source "Privacy.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/loc/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/loc/u$c;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum a:Lcom/loc/u$c;

.field public static final enum b:Lcom/loc/u$c;

.field public static final enum c:Lcom/loc/u$c;

.field public static final enum d:Lcom/loc/u$c;

.field public static final enum e:Lcom/loc/u$c;

.field public static final enum f:Lcom/loc/u$c;

.field public static final enum g:Lcom/loc/u$c;

.field public static final enum h:Lcom/loc/u$c;

.field public static final enum i:Lcom/loc/u$c;

.field private static final synthetic k:[Lcom/loc/u$c;


# instance fields
.field private final j:I


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .prologue
    .line 1
    new-instance v0, Lcom/loc/u$c;

    .line 3
    const-string v1, "SuccessCode"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/loc/u$c;-><init>(Ljava/lang/String;II)V

    .line 9
    sput-object v0, Lcom/loc/u$c;->a:Lcom/loc/u$c;

    .line 11
    new-instance v1, Lcom/loc/u$c;

    .line 13
    const/4 v2, 0x1

    .line 14
    const v3, 0x87a32

    .line 17
    const-string v4, "ShowUnknowCode"

    .line 19
    invoke-direct {v1, v4, v2, v3}, Lcom/loc/u$c;-><init>(Ljava/lang/String;II)V

    .line 22
    sput-object v1, Lcom/loc/u$c;->b:Lcom/loc/u$c;

    .line 24
    new-instance v2, Lcom/loc/u$c;

    .line 26
    const/4 v3, 0x2

    .line 27
    const v4, 0x87a33

    .line 30
    const-string v5, "ShowNoShowCode"

    .line 32
    invoke-direct {v2, v5, v3, v4}, Lcom/loc/u$c;-><init>(Ljava/lang/String;II)V

    .line 35
    sput-object v2, Lcom/loc/u$c;->c:Lcom/loc/u$c;

    .line 37
    new-instance v3, Lcom/loc/u$c;

    .line 39
    const/4 v4, 0x3

    .line 40
    const v5, 0x87a34

    .line 43
    const-string v6, "InfoUnknowCode"

    .line 45
    invoke-direct {v3, v6, v4, v5}, Lcom/loc/u$c;-><init>(Ljava/lang/String;II)V

    .line 48
    sput-object v3, Lcom/loc/u$c;->d:Lcom/loc/u$c;

    .line 50
    new-instance v4, Lcom/loc/u$c;

    .line 52
    const/4 v5, 0x4

    .line 53
    const v6, 0x87a35

    .line 56
    const-string v7, "InfoNotContainCode"

    .line 58
    invoke-direct {v4, v7, v5, v6}, Lcom/loc/u$c;-><init>(Ljava/lang/String;II)V

    .line 61
    sput-object v4, Lcom/loc/u$c;->e:Lcom/loc/u$c;

    .line 63
    new-instance v5, Lcom/loc/u$c;

    .line 65
    const/4 v6, 0x5

    .line 66
    const v7, 0x87a36

    .line 69
    const-string v8, "AgreeUnknowCode"

    .line 71
    invoke-direct {v5, v8, v6, v7}, Lcom/loc/u$c;-><init>(Ljava/lang/String;II)V

    .line 74
    sput-object v5, Lcom/loc/u$c;->f:Lcom/loc/u$c;

    .line 76
    new-instance v6, Lcom/loc/u$c;

    .line 78
    const/4 v7, 0x6

    .line 79
    const v8, 0x87a37

    .line 82
    const-string v9, "AgreeNotAgreeCode"

    .line 84
    invoke-direct {v6, v9, v7, v8}, Lcom/loc/u$c;-><init>(Ljava/lang/String;II)V

    .line 87
    sput-object v6, Lcom/loc/u$c;->g:Lcom/loc/u$c;

    .line 89
    new-instance v7, Lcom/loc/u$c;

    .line 91
    const/4 v8, 0x7

    .line 92
    const/16 v9, 0x2711

    .line 94
    const-string v10, "InvaildUserKeyCode"

    .line 96
    invoke-direct {v7, v10, v8, v9}, Lcom/loc/u$c;-><init>(Ljava/lang/String;II)V

    .line 99
    sput-object v7, Lcom/loc/u$c;->h:Lcom/loc/u$c;

    .line 101
    new-instance v8, Lcom/loc/u$c;

    .line 103
    const/16 v9, 0x8

    .line 105
    const/16 v10, 0x4e21

    .line 107
    const-string v11, "IllegalArgument"

    .line 109
    invoke-direct {v8, v11, v9, v10}, Lcom/loc/u$c;-><init>(Ljava/lang/String;II)V

    .line 112
    sput-object v8, Lcom/loc/u$c;->i:Lcom/loc/u$c;

    .line 114
    filled-new-array/range {v0 .. v8}, [Lcom/loc/u$c;

    .line 117
    move-result-object v0

    .line 118
    sput-object v0, Lcom/loc/u$c;->k:[Lcom/loc/u$c;

    .line 120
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
    iput p3, p0, Lcom/loc/u$c;->j:I

    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/loc/u$c;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/loc/u$c;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/loc/u$c;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/loc/u$c;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/loc/u$c;->k:[Lcom/loc/u$c;

    .line 3
    invoke-virtual {v0}, [Lcom/loc/u$c;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/loc/u$c;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/loc/u$c;->j:I

    .line 3
    return v0
.end method
