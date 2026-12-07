.class public final enum Landroidx/compose/foundation/text/o6;
.super Ljava/lang/Enum;
.source "CommonContextMenuArea.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/compose/foundation/text/o6;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u000f\u0008\u0080\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B!\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0010\u001a\u0004\u0008\u0013\u0010\u0012j\u0002\u0008\u0014j\u0002\u0008\u0015j\u0002\u0008\u0016j\u0002\u0008\u0017j\u0002\u0008\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Landroidx/compose/foundation/text/o6;",
        "",
        "",
        "key",
        "Landroidx/compose/foundation/text/c3;",
        "stringId",
        "Landroidx/compose/foundation/text/b3;",
        "drawableId",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/Object;II)V",
        "",
        "f",
        "(Landroidx/compose/runtime/h0;I)Ljava/lang/String;",
        "Ljava/lang/Object;",
        "d",
        "()Ljava/lang/Object;",
        "I",
        "e",
        "()I",
        "b",
        "Cut",
        "Copy",
        "Paste",
        "SelectAll",
        "Autofill",
        "foundation"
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

.field private static final synthetic $VALUES:[Landroidx/compose/foundation/text/o6;

.field public static final enum Autofill:Landroidx/compose/foundation/text/o6;

.field public static final enum Copy:Landroidx/compose/foundation/text/o6;

.field public static final enum Cut:Landroidx/compose/foundation/text/o6;

.field public static final enum Paste:Landroidx/compose/foundation/text/o6;

.field public static final enum SelectAll:Landroidx/compose/foundation/text/o6;


# instance fields
.field private final drawableId:I

.field private final key:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final stringId:I


# direct methods
.method static constructor <clinit>()V
    .locals 15

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/o6;

    .line 3
    sget-object v6, La0/f;->a:La0/f;

    .line 5
    invoke-virtual {v6}, La0/f;->c()Ljava/lang/Object;

    .line 8
    move-result-object v3

    .line 9
    sget-object v7, Landroidx/compose/foundation/text/c3;->b:Landroidx/compose/foundation/text/c3$a;

    .line 11
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    sget-object v8, Landroidx/compose/foundation/text/b3;->b:Landroidx/compose/foundation/text/b3$a;

    .line 16
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    const v5, 0x1010311

    .line 22
    const-string v1, "Cut"

    .line 24
    const/4 v2, 0x0

    .line 25
    const v4, 0x1040003

    .line 28
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/o6;-><init>(Ljava/lang/String;ILjava/lang/Object;II)V

    .line 31
    sput-object v0, Landroidx/compose/foundation/text/o6;->Cut:Landroidx/compose/foundation/text/o6;

    .line 33
    new-instance v9, Landroidx/compose/foundation/text/o6;

    .line 35
    invoke-virtual {v6}, La0/f;->b()Ljava/lang/Object;

    .line 38
    move-result-object v12

    .line 39
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    const v14, 0x1010312

    .line 48
    const-string v10, "Copy"

    .line 50
    const/4 v11, 0x1

    .line 51
    const v13, 0x1040001

    .line 54
    invoke-direct/range {v9 .. v14}, Landroidx/compose/foundation/text/o6;-><init>(Ljava/lang/String;ILjava/lang/Object;II)V

    .line 57
    sput-object v9, Landroidx/compose/foundation/text/o6;->Copy:Landroidx/compose/foundation/text/o6;

    .line 59
    new-instance v0, Landroidx/compose/foundation/text/o6;

    .line 61
    invoke-virtual {v6}, La0/f;->d()Ljava/lang/Object;

    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    const v5, 0x1010313

    .line 74
    const-string v1, "Paste"

    .line 76
    const/4 v2, 0x2

    .line 77
    const v4, 0x104000b

    .line 80
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/o6;-><init>(Ljava/lang/String;ILjava/lang/Object;II)V

    .line 83
    sput-object v0, Landroidx/compose/foundation/text/o6;->Paste:Landroidx/compose/foundation/text/o6;

    .line 85
    new-instance v9, Landroidx/compose/foundation/text/o6;

    .line 87
    invoke-virtual {v6}, La0/f;->e()Ljava/lang/Object;

    .line 90
    move-result-object v12

    .line 91
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    const v14, 0x101037e

    .line 100
    const-string v10, "SelectAll"

    .line 102
    const/4 v11, 0x3

    .line 103
    const v13, 0x104000d

    .line 106
    invoke-direct/range {v9 .. v14}, Landroidx/compose/foundation/text/o6;-><init>(Ljava/lang/String;ILjava/lang/Object;II)V

    .line 109
    sput-object v9, Landroidx/compose/foundation/text/o6;->SelectAll:Landroidx/compose/foundation/text/o6;

    .line 111
    new-instance v0, Landroidx/compose/foundation/text/o6;

    .line 113
    invoke-virtual {v6}, La0/f;->a()Ljava/lang/Object;

    .line 116
    move-result-object v3

    .line 117
    invoke-virtual {v7}, Landroidx/compose/foundation/text/c3$a;->a()I

    .line 120
    move-result v4

    .line 121
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 124
    const/4 v5, 0x0

    .line 125
    const-string v1, "Autofill"

    .line 127
    const/4 v2, 0x4

    .line 128
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/o6;-><init>(Ljava/lang/String;ILjava/lang/Object;II)V

    .line 131
    sput-object v0, Landroidx/compose/foundation/text/o6;->Autofill:Landroidx/compose/foundation/text/o6;

    .line 133
    invoke-static {}, Landroidx/compose/foundation/text/o6;->a()[Landroidx/compose/foundation/text/o6;

    .line 136
    move-result-object v0

    .line 137
    sput-object v0, Landroidx/compose/foundation/text/o6;->$VALUES:[Landroidx/compose/foundation/text/o6;

    .line 139
    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->c([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 142
    move-result-object v0

    .line 143
    sput-object v0, Landroidx/compose/foundation/text/o6;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 145
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/Object;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput-object p3, p0, Landroidx/compose/foundation/text/o6;->key:Ljava/lang/Object;

    .line 6
    iput p4, p0, Landroidx/compose/foundation/text/o6;->stringId:I

    .line 8
    iput p5, p0, Landroidx/compose/foundation/text/o6;->drawableId:I

    .line 10
    return-void
.end method

.method private static final synthetic a()[Landroidx/compose/foundation/text/o6;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/o6;->Cut:Landroidx/compose/foundation/text/o6;

    .line 3
    sget-object v1, Landroidx/compose/foundation/text/o6;->Copy:Landroidx/compose/foundation/text/o6;

    .line 5
    sget-object v2, Landroidx/compose/foundation/text/o6;->Paste:Landroidx/compose/foundation/text/o6;

    .line 7
    sget-object v3, Landroidx/compose/foundation/text/o6;->SelectAll:Landroidx/compose/foundation/text/o6;

    .line 9
    sget-object v4, Landroidx/compose/foundation/text/o6;->Autofill:Landroidx/compose/foundation/text/o6;

    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Landroidx/compose/foundation/text/o6;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public static c()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries<",
            "Landroidx/compose/foundation/text/o6;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/o6;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/compose/foundation/text/o6;
    .locals 1

    .prologue
    .line 1
    const-class v0, Landroidx/compose/foundation/text/o6;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/compose/foundation/text/o6;

    .line 9
    return-object p0
.end method

.method public static values()[Landroidx/compose/foundation/text/o6;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/o6;->$VALUES:[Landroidx/compose/foundation/text/o6;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Landroidx/compose/foundation/text/o6;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/o6;->drawableId:I

    .line 3
    return v0
.end method

.method public final d()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/o6;->key:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public final e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/o6;->stringId:I

    .line 3
    return v0
.end method

.method public final f(Landroidx/compose/runtime/h0;I)Ljava/lang/String;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1ce3
        key = 0x1c937666
        startOffset = 0x1cb1
    .end annotation

    .annotation build Landroidx/compose/runtime/j6;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.foundation.text.TextContextMenuItems.resolvedString (CommonContextMenuArea.kt:178)"

    .line 10
    const v2, 0x1c937666

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    iget p2, p0, Landroidx/compose/foundation/text/o6;->stringId:I

    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-static {p2, p1, v0}, Landroidx/compose/foundation/text/d3;->a(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 22
    move-result-object p1

    .line 23
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 26
    move-result p2

    .line 27
    if-eqz p2, :cond_1

    .line 29
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 32
    :cond_1
    return-object p1
.end method
