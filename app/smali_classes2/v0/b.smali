.class public final enum Lv0/b;
.super Ljava/lang/Enum;
.source "TextActionModeCallback.android.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv0/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lv0/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0008\n\u0002\u0008\u0010\u0008\u0080\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0007\u001a\u0004\u0008\u0008\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0007\u001a\u0004\u0008\n\u0010\tR\u0011\u0010\u000c\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008\u000b\u0010\tj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lv0/b;",
        "",
        "",
        "id",
        "order",
        "<init>",
        "(Ljava/lang/String;III)V",
        "I",
        "c",
        "()I",
        "d",
        "e",
        "titleResource",
        "Copy",
        "Paste",
        "Cut",
        "SelectAll",
        "Autofill",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Lv0/b;

.field public static final enum Autofill:Lv0/b;

.field public static final enum Copy:Lv0/b;

.field public static final enum Cut:Lv0/b;

.field public static final enum Paste:Lv0/b;

.field public static final enum SelectAll:Lv0/b;


# instance fields
.field private final id:I

.field private final order:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lv0/b;

    .line 3
    const/4 v1, 0x0

    .line 4
    const v2, 0x1020021

    .line 7
    const-string v3, "Copy"

    .line 9
    invoke-direct {v0, v3, v1, v2, v1}, Lv0/b;-><init>(Ljava/lang/String;III)V

    .line 12
    sput-object v0, Lv0/b;->Copy:Lv0/b;

    .line 14
    new-instance v0, Lv0/b;

    .line 16
    const/4 v1, 0x1

    .line 17
    const v2, 0x1020022

    .line 20
    const-string v3, "Paste"

    .line 22
    invoke-direct {v0, v3, v1, v2, v1}, Lv0/b;-><init>(Ljava/lang/String;III)V

    .line 25
    sput-object v0, Lv0/b;->Paste:Lv0/b;

    .line 27
    new-instance v0, Lv0/b;

    .line 29
    const/4 v1, 0x2

    .line 30
    const v2, 0x1020020

    .line 33
    const-string v3, "Cut"

    .line 35
    invoke-direct {v0, v3, v1, v2, v1}, Lv0/b;-><init>(Ljava/lang/String;III)V

    .line 38
    sput-object v0, Lv0/b;->Cut:Lv0/b;

    .line 40
    new-instance v0, Lv0/b;

    .line 42
    const/4 v1, 0x3

    .line 43
    const v2, 0x102001f

    .line 46
    const-string v3, "SelectAll"

    .line 48
    invoke-direct {v0, v3, v1, v2, v1}, Lv0/b;-><init>(Ljava/lang/String;III)V

    .line 51
    sput-object v0, Lv0/b;->SelectAll:Lv0/b;

    .line 53
    new-instance v0, Lv0/b;

    .line 55
    const/4 v1, 0x4

    .line 56
    const v2, 0x1020043

    .line 59
    const-string v3, "Autofill"

    .line 61
    invoke-direct {v0, v3, v1, v2, v1}, Lv0/b;-><init>(Ljava/lang/String;III)V

    .line 64
    sput-object v0, Lv0/b;->Autofill:Lv0/b;

    .line 66
    invoke-static {}, Lv0/b;->a()[Lv0/b;

    .line 69
    move-result-object v0

    .line 70
    sput-object v0, Lv0/b;->$VALUES:[Lv0/b;

    .line 72
    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->c([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 75
    move-result-object v0

    .line 76
    sput-object v0, Lv0/b;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 78
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;III)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput p3, p0, Lv0/b;->id:I

    .line 6
    iput p4, p0, Lv0/b;->order:I

    .line 8
    return-void
.end method

.method private static final synthetic a()[Lv0/b;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lv0/b;->Copy:Lv0/b;

    .line 3
    sget-object v1, Lv0/b;->Paste:Lv0/b;

    .line 5
    sget-object v2, Lv0/b;->Cut:Lv0/b;

    .line 7
    sget-object v3, Lv0/b;->SelectAll:Lv0/b;

    .line 9
    sget-object v4, Lv0/b;->Autofill:Lv0/b;

    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Lv0/b;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public static b()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries<",
            "Lv0/b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lv0/b;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lv0/b;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lv0/b;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lv0/b;

    .line 9
    return-object p0
.end method

.method public static values()[Lv0/b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lv0/b;->$VALUES:[Lv0/b;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lv0/b;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lv0/b;->id:I

    .line 3
    return v0
.end method

.method public final d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lv0/b;->order:I

    .line 3
    return v0
.end method

.method public final e()I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lv0/b$a;->a:[I

    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_5

    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq v0, v1, :cond_4

    .line 15
    const/4 v1, 0x3

    .line 16
    if-eq v0, v1, :cond_3

    .line 18
    const/4 v1, 0x4

    .line 19
    if-eq v0, v1, :cond_2

    .line 21
    const/4 v1, 0x5

    .line 22
    if-ne v0, v1, :cond_1

    .line 24
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 26
    const/16 v1, 0x1a

    .line 28
    if-gt v0, v1, :cond_0

    .line 30
    sget v0, Landroidx/compose/ui/i0$c;->a:I

    .line 32
    return v0

    .line 33
    :cond_0
    const v0, 0x104001a

    .line 36
    return v0

    .line 37
    :cond_1
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 39
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 42
    throw v0

    .line 43
    :cond_2
    const v0, 0x104000d

    .line 46
    return v0

    .line 47
    :cond_3
    const v0, 0x1040003

    .line 50
    return v0

    .line 51
    :cond_4
    const v0, 0x104000b

    .line 54
    return v0

    .line 55
    :cond_5
    const v0, 0x1040001

    .line 58
    return v0
.end method
