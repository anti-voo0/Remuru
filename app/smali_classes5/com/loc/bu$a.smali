.class public final enum Lcom/loc/bu$a;
.super Ljava/lang/Enum;
.source "Request.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/loc/bu;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/loc/bu$a;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum a:Lcom/loc/bu$a;

.field public static final enum b:Lcom/loc/bu$a;

.field public static final enum c:Lcom/loc/bu$a;

.field public static final enum d:Lcom/loc/bu$a;

.field public static final enum e:Lcom/loc/bu$a;

.field private static final synthetic g:[Lcom/loc/bu$a;


# instance fields
.field private f:I


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    .line 1
    new-instance v0, Lcom/loc/bu$a;

    .line 3
    const-string v1, "NORMAL"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/loc/bu$a;-><init>(Ljava/lang/String;II)V

    .line 9
    sput-object v0, Lcom/loc/bu$a;->a:Lcom/loc/bu$a;

    .line 11
    new-instance v1, Lcom/loc/bu$a;

    .line 13
    const-string v2, "INTERRUPT_IO"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Lcom/loc/bu$a;-><init>(Ljava/lang/String;II)V

    .line 19
    sput-object v1, Lcom/loc/bu$a;->b:Lcom/loc/bu$a;

    .line 21
    new-instance v2, Lcom/loc/bu$a;

    .line 23
    const-string v3, "NEVER"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, Lcom/loc/bu$a;-><init>(Ljava/lang/String;II)V

    .line 29
    sput-object v2, Lcom/loc/bu$a;->c:Lcom/loc/bu$a;

    .line 31
    new-instance v3, Lcom/loc/bu$a;

    .line 33
    const-string v4, "FIX"

    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5, v5}, Lcom/loc/bu$a;-><init>(Ljava/lang/String;II)V

    .line 39
    sput-object v3, Lcom/loc/bu$a;->d:Lcom/loc/bu$a;

    .line 41
    new-instance v4, Lcom/loc/bu$a;

    .line 43
    const-string v5, "SINGLE"

    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6, v6}, Lcom/loc/bu$a;-><init>(Ljava/lang/String;II)V

    .line 49
    sput-object v4, Lcom/loc/bu$a;->e:Lcom/loc/bu$a;

    .line 51
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/loc/bu$a;

    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lcom/loc/bu$a;->g:[Lcom/loc/bu$a;

    .line 57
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
    iput p3, p0, Lcom/loc/bu$a;->f:I

    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/loc/bu$a;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/loc/bu$a;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/loc/bu$a;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/loc/bu$a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/loc/bu$a;->g:[Lcom/loc/bu$a;

    .line 3
    invoke-virtual {v0}, [Lcom/loc/bu$a;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/loc/bu$a;

    .line 9
    return-object v0
.end method
