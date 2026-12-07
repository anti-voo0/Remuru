.class public final Landroidx/compose/foundation/text/input/q;
.super Ljava/lang/Object;
.source "TextFieldState.kt"


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/input/q$a;,
        Landroidx/compose/foundation/text/input/q$b;,
        Landroidx/compose/foundation/text/input/q$c;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextFieldState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,794:1\n1107#2:795\n1085#2,2:796\n85#3:798\n117#3,2:799\n85#3:801\n117#3,2:802\n85#3:804\n117#3,2:805\n614#4,7:807\n614#4,7:814\n51#5,4:821\n1#6:825\n424#7,8:826\n*S KotlinDebug\n*F\n+ 1 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n*L\n622#1:795\n622#1:796,2\n98#1:798\n98#1:799,2\n112#1:801\n112#1:802,2\n121#1:804\n121#1:805,2\n190#1:807,7\n204#1:814,7\n205#1:821,4\n473#1:826,8\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008$\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\r\n\u0002\u0008\n\u0008\u0007\u0018\u00002\u00020\u0001:\u0002:?B!\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tB\u001d\u0008\u0017\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\nJ-\u0010\u0012\u001a\u00020\u00112\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\'\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J/\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ)\u0010#\u001a\u00020\u00112\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00110\u001f\u00a2\u0006\u0002\u0008!H\u0086\u0008\u00a2\u0006\u0004\u0008#\u0010$J\u000f\u0010%\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010\'\u001a\u00020 H\u0001\u00a2\u0006\u0004\u0008\'\u0010(J\u0017\u0010)\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020 H\u0001\u00a2\u0006\u0004\u0008)\u0010*J\u000f\u0010+\u001a\u00020\u0011H\u0001\u00a2\u0006\u0004\u0008+\u0010,JG\u0010-\u001a\u00020\u00112\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00110\u001f\u00a2\u0006\u0002\u0008!H\u0080\u0008\u00a2\u0006\u0004\u0008-\u0010.J)\u0010/\u001a\u00020\u00112\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00110\u001f\u00a2\u0006\u0002\u0008!H\u0080\u0008\u00a2\u0006\u0004\u0008/\u0010$J\u0017\u00102\u001a\u00020\u00112\u0006\u00101\u001a\u000200H\u0000\u00a2\u0006\u0004\u00082\u00103J\u0017\u00104\u001a\u00020\u00112\u0006\u00101\u001a\u000200H\u0000\u00a2\u0006\u0004\u00084\u00103J\'\u00108\u001a\u00020\u00112\u0006\u00105\u001a\u00020 2\u0006\u00106\u001a\u00020\r2\u0006\u00107\u001a\u00020\rH\u0001\u00a2\u0006\u0004\u00088\u00109R\u001a\u0010>\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008:\u0010;\u001a\u0004\u0008<\u0010=R(\u0010D\u001a\u00020 8\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0018\n\u0004\u0008?\u0010@\u0012\u0004\u0008C\u0010,\u001a\u0004\u0008A\u0010(\"\u0004\u0008B\u0010*R+\u0010L\u001a\u00020\r2\u0006\u0010E\u001a\u00020\r8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008F\u0010G\u001a\u0004\u0008H\u0010I\"\u0004\u0008J\u0010KR+\u0010Q\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u00148@@BX\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00082\u0010G\u001a\u0004\u0008M\u0010N\"\u0004\u0008O\u0010PR+\u0010T\u001a\u00020\r2\u0006\u0010E\u001a\u00020\r8@@BX\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008)\u0010G\u001a\u0004\u0008R\u0010I\"\u0004\u0008S\u0010KR \u0010Z\u001a\u00020U8\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010V\u0012\u0004\u0008Y\u0010,\u001a\u0004\u0008W\u0010XR\u001a\u0010^\u001a\u0008\u0012\u0004\u0012\u0002000[8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\\\u0010]R\u0011\u0010b\u001a\u00020_8F\u00a2\u0006\u0006\u001a\u0004\u0008`\u0010aR\u0011\u0010e\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\u0008c\u0010dR\u0013\u0010h\u001a\u0004\u0018\u00010\u00048F\u00a2\u0006\u0006\u001a\u0004\u0008f\u0010g\u00a8\u0006i"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/q;",
        "",
        "",
        "initialText",
        "Landroidx/compose/ui/text/t4;",
        "initialSelection",
        "Landroidx/compose/foundation/text/input/w;",
        "initialTextUndoManager",
        "<init>",
        "(Ljava/lang/String;JLandroidx/compose/foundation/text/input/w;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "(Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/foundation/text/input/c;",
        "inputTransformation",
        "",
        "restartImeIfContentChanges",
        "Landroidx/compose/foundation/text/input/internal/undo/c;",
        "undoBehavior",
        "",
        "f",
        "(Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V",
        "Landroidx/compose/foundation/text/input/m;",
        "oldValue",
        "newValue",
        "F",
        "(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V",
        "previousValue",
        "postValue",
        "Landroidx/compose/foundation/text/input/k$a;",
        "changes",
        "x",
        "(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/k$a;Landroidx/compose/foundation/text/input/internal/undo/c;)V",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/text/input/k;",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "h",
        "(Lkotlin/jvm/functions/Function1;)V",
        "toString",
        "()Ljava/lang/String;",
        "D",
        "()Landroidx/compose/foundation/text/input/k;",
        "e",
        "(Landroidx/compose/foundation/text/input/k;)V",
        "l",
        "()V",
        "i",
        "(Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;Lkotlin/jvm/functions/Function1;)V",
        "k",
        "Landroidx/compose/foundation/text/input/q$a;",
        "notifyImeListener",
        "d",
        "(Landroidx/compose/foundation/text/input/q$a;)V",
        "y",
        "temporaryBuffer",
        "textChanged",
        "selectionChanged",
        "E",
        "(Landroidx/compose/foundation/text/input/k;ZZ)V",
        "a",
        "Landroidx/compose/foundation/text/input/w;",
        "r",
        "()Landroidx/compose/foundation/text/input/w;",
        "textUndoManager",
        "b",
        "Landroidx/compose/foundation/text/input/k;",
        "n",
        "A",
        "o",
        "mainBuffer",
        "<set-?>",
        "c",
        "Landroidx/compose/runtime/e5;",
        "w",
        "()Z",
        "z",
        "(Z)V",
        "isEditing",
        "v",
        "()Landroidx/compose/foundation/text/input/m;",
        "C",
        "(Landroidx/compose/foundation/text/input/m;)V",
        "value",
        "u",
        "B",
        "userCommit",
        "Landroidx/compose/foundation/text/input/y;",
        "Landroidx/compose/foundation/text/input/y;",
        "s",
        "()Landroidx/compose/foundation/text/input/y;",
        "t",
        "undoState",
        "Landroidx/compose/runtime/collection/d;",
        "g",
        "Landroidx/compose/runtime/collection/d;",
        "notifyImeListeners",
        "",
        "q",
        "()Ljava/lang/CharSequence;",
        "text",
        "p",
        "()J",
        "selection",
        "m",
        "()Landroidx/compose/ui/text/t4;",
        "composition",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTextFieldState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,794:1\n1107#2:795\n1085#2,2:796\n85#3:798\n117#3,2:799\n85#3:801\n117#3,2:802\n85#3:804\n117#3,2:805\n614#4,7:807\n614#4,7:814\n51#5,4:821\n1#6:825\n424#7,8:826\n*S KotlinDebug\n*F\n+ 1 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n*L\n622#1:795\n622#1:796,2\n98#1:798\n98#1:799,2\n112#1:801\n112#1:802,2\n121#1:804\n121#1:805,2\n190#1:807,7\n204#1:814,7\n205#1:821,4\n473#1:826,8\n*E\n"
    }
.end annotation


# static fields
.field public static final h:I


# instance fields
.field private final a:Landroidx/compose/foundation/text/input/w;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/foundation/text/input/k;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/foundation/text/input/y;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/runtime/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/foundation/text/input/q$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;J)V
    .locals 3

    .prologue
    .line 20
    new-instance v0, Landroidx/compose/foundation/text/input/w;

    const/4 v1, 0x0

    const/4 v2, 0x3

    invoke-direct {v0, v1, v1, v2, v1}, Landroidx/compose/foundation/text/input/w;-><init>(Landroidx/compose/foundation/text/input/internal/undo/d;Landroidx/compose/foundation/text/input/internal/undo/f;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 21
    invoke-direct {p0, p1, p2, p3, v0}, Landroidx/compose/foundation/text/input/q;-><init>(Ljava/lang/String;JLandroidx/compose/foundation/text/input/w;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    .line 16
    const-string p1, ""

    :cond_0
    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_1

    .line 17
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p2

    .line 18
    invoke-static {p2, p2}, Landroidx/compose/ui/text/u4;->b(II)J

    move-result-wide p2

    .line 19
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/q;-><init>(Ljava/lang/String;J)V

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;JLandroidx/compose/foundation/text/input/w;)V
    .locals 23

    .prologue
    move-object/from16 v0, p0

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v1, p4

    .line 4
    iput-object v1, v0, Landroidx/compose/foundation/text/input/q;->a:Landroidx/compose/foundation/text/input/w;

    .line 5
    new-instance v1, Landroidx/compose/foundation/text/input/k;

    .line 6
    new-instance v2, Landroidx/compose/foundation/text/input/m;

    .line 7
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v3

    const/4 v12, 0x0

    move-wide/from16 v13, p2

    invoke-static {v13, v14, v12, v3}, Landroidx/compose/ui/text/u4;->c(JII)J

    move-result-wide v4

    const/16 v10, 0x3c

    const/4 v11, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object/from16 v3, p1

    .line 8
    invoke-direct/range {v2 .. v11}, Landroidx/compose/foundation/text/input/m;-><init>(Ljava/lang/CharSequence;JLandroidx/compose/ui/text/t4;Lkotlin/Pair;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v6, 0xe

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    .line 9
    invoke-direct/range {v1 .. v7}, Landroidx/compose/foundation/text/input/k;-><init>(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/p;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/n4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v1, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 10
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v2, 0x0

    const/4 v3, 0x2

    invoke-static {v1, v2, v3, v2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v4

    iput-object v4, v0, Landroidx/compose/foundation/text/input/q;->c:Landroidx/compose/runtime/e5;

    .line 11
    new-instance v13, Landroidx/compose/foundation/text/input/m;

    const/16 v21, 0x3c

    const/16 v22, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object/from16 v14, p1

    move-wide/from16 v15, p2

    invoke-direct/range {v13 .. v22}, Landroidx/compose/foundation/text/input/m;-><init>(Ljava/lang/CharSequence;JLandroidx/compose/ui/text/t4;Lkotlin/Pair;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-static {v13, v2, v3, v2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v4

    iput-object v4, v0, Landroidx/compose/foundation/text/input/q;->d:Landroidx/compose/runtime/e5;

    .line 12
    invoke-static {v1, v2, v3, v2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v1

    iput-object v1, v0, Landroidx/compose/foundation/text/input/q;->e:Landroidx/compose/runtime/e5;

    .line 13
    new-instance v1, Landroidx/compose/foundation/text/input/y;

    invoke-direct {v1, v0}, Landroidx/compose/foundation/text/input/y;-><init>(Landroidx/compose/foundation/text/input/q;)V

    iput-object v1, v0, Landroidx/compose/foundation/text/input/q;->f:Landroidx/compose/foundation/text/input/y;

    .line 14
    new-instance v1, Landroidx/compose/runtime/collection/d;

    const/16 v2, 0x10

    new-array v2, v2, [Landroidx/compose/foundation/text/input/q$a;

    invoke-direct {v1, v2, v12}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 15
    iput-object v1, v0, Landroidx/compose/foundation/text/input/q;->g:Landroidx/compose/runtime/collection/d;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;JLandroidx/compose/foundation/text/input/w;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/input/q;-><init>(Ljava/lang/String;JLandroidx/compose/foundation/text/input/w;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0
    .annotation build Ld0/d;
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/q;-><init>(Ljava/lang/String;J)V

    return-void
.end method

.method private final B(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/q;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method private final C(Landroidx/compose/foundation/text/input/m;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/q;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final F(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V
    .locals 6

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/compose/foundation/text/input/q;->C(Landroidx/compose/foundation/text/input/m;)V

    .line 4
    iget-object v0, p0, Landroidx/compose/foundation/text/input/q;->g:Landroidx/compose/runtime/collection/d;

    .line 6
    iget-object v1, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 8
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 11
    move-result v0

    .line 12
    const/4 v2, 0x0

    .line 13
    move v3, v2

    .line 14
    :goto_0
    if-ge v3, v0, :cond_1

    .line 16
    aget-object v4, v1, v3

    .line 18
    check-cast v4, Landroidx/compose/foundation/text/input/q$a;

    .line 20
    if-eqz p3, :cond_0

    .line 22
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/input/m;->a(Ljava/lang/CharSequence;)Z

    .line 25
    move-result v5

    .line 26
    if-nez v5, :cond_0

    .line 28
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/m;->d()Landroidx/compose/ui/text/t4;

    .line 31
    move-result-object v5

    .line 32
    if-eqz v5, :cond_0

    .line 34
    const/4 v5, 0x1

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    move v5, v2

    .line 37
    :goto_1
    invoke-interface {v4, p1, p2, v5}, Landroidx/compose/foundation/text/input/q$a;->a(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V

    .line 40
    add-int/lit8 v3, v3, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-direct {p0, v2}, Landroidx/compose/foundation/text/input/q;->B(Z)V

    .line 46
    return-void
.end method

.method public static final synthetic a(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/q;->f(Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V

    .line 4
    return-void
.end method

.method public static final synthetic b(Landroidx/compose/foundation/text/input/q;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/q;->B(Z)V

    .line 4
    return-void
.end method

.method public static final synthetic c(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/q;->F(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V

    .line 4
    return-void
.end method

.method private final f(Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move/from16 v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 9
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->v()Landroidx/compose/foundation/text/input/m;

    .line 12
    move-result-object v7

    .line 13
    iget-object v4, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 15
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 18
    move-result-object v4

    .line 19
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/internal/p;->a()I

    .line 22
    move-result v4

    .line 23
    if-nez v4, :cond_2

    .line 25
    invoke-virtual {v7}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 28
    move-result-wide v4

    .line 29
    iget-object v6, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 31
    invoke-virtual {v6}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 34
    move-result-wide v8

    .line 35
    invoke-static {v4, v5, v8, v9}, Landroidx/compose/ui/text/t4;->g(JJ)Z

    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_2

    .line 41
    invoke-virtual {v7}, Landroidx/compose/foundation/text/input/m;->d()Landroidx/compose/ui/text/t4;

    .line 44
    move-result-object v1

    .line 45
    iget-object v3, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 47
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/k;->p()Landroidx/compose/ui/text/t4;

    .line 50
    move-result-object v3

    .line 51
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_1

    .line 57
    invoke-virtual {v7}, Landroidx/compose/foundation/text/input/m;->e()Lkotlin/Pair;

    .line 60
    move-result-object v1

    .line 61
    iget-object v3, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 63
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/k;->q()Lkotlin/Pair;

    .line 66
    move-result-object v3

    .line 67
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_1

    .line 73
    invoke-virtual {v7}, Landroidx/compose/foundation/text/input/m;->c()Ljava/util/List;

    .line 76
    move-result-object v1

    .line 77
    iget-object v3, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 79
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/k;->o()Landroidx/compose/runtime/collection/d;

    .line 82
    move-result-object v3

    .line 83
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 86
    move-result v1

    .line 87
    if-nez v1, :cond_0

    .line 89
    goto :goto_0

    .line 90
    :cond_0
    return-void

    .line 91
    :cond_1
    :goto_0
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->v()Landroidx/compose/foundation/text/input/m;

    .line 94
    move-result-object v1

    .line 95
    new-instance v3, Landroidx/compose/foundation/text/input/m;

    .line 97
    iget-object v4, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 99
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/k;->toString()Ljava/lang/String;

    .line 102
    move-result-object v4

    .line 103
    iget-object v5, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 105
    invoke-virtual {v5}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 108
    move-result-wide v5

    .line 109
    iget-object v7, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 111
    invoke-virtual {v7}, Landroidx/compose/foundation/text/input/k;->p()Landroidx/compose/ui/text/t4;

    .line 114
    move-result-object v7

    .line 115
    iget-object v8, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 117
    invoke-virtual {v8}, Landroidx/compose/foundation/text/input/k;->q()Lkotlin/Pair;

    .line 120
    move-result-object v8

    .line 121
    iget-object v9, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 123
    invoke-virtual {v9}, Landroidx/compose/foundation/text/input/k;->p()Landroidx/compose/ui/text/t4;

    .line 126
    move-result-object v9

    .line 127
    iget-object v10, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 129
    invoke-virtual {v10}, Landroidx/compose/foundation/text/input/k;->o()Landroidx/compose/runtime/collection/d;

    .line 132
    move-result-object v10

    .line 133
    invoke-static {v9, v10}, Landroidx/compose/foundation/text/input/s;->b(Landroidx/compose/ui/text/t4;Landroidx/compose/runtime/collection/d;)Ljava/util/List;

    .line 136
    move-result-object v9

    .line 137
    const/16 v11, 0x20

    .line 139
    const/4 v12, 0x0

    .line 140
    const/4 v10, 0x0

    .line 141
    invoke-direct/range {v3 .. v12}, Landroidx/compose/foundation/text/input/m;-><init>(Ljava/lang/CharSequence;JLandroidx/compose/ui/text/t4;Lkotlin/Pair;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 144
    invoke-direct {v0, v1, v3, v2}, Landroidx/compose/foundation/text/input/q;->F(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V

    .line 147
    return-void

    .line 148
    :cond_2
    iget-object v4, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 150
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 153
    move-result-object v4

    .line 154
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/internal/p;->a()I

    .line 157
    move-result v4

    .line 158
    const/4 v5, 0x0

    .line 159
    const/4 v6, 0x1

    .line 160
    if-eqz v4, :cond_3

    .line 162
    move v4, v6

    .line 163
    goto :goto_1

    .line 164
    :cond_3
    move v4, v5

    .line 165
    :goto_1
    new-instance v8, Landroidx/compose/foundation/text/input/m;

    .line 167
    iget-object v9, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 169
    invoke-virtual {v9}, Landroidx/compose/foundation/text/input/k;->toString()Ljava/lang/String;

    .line 172
    move-result-object v9

    .line 173
    iget-object v10, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 175
    invoke-virtual {v10}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 178
    move-result-wide v10

    .line 179
    iget-object v12, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 181
    invoke-virtual {v12}, Landroidx/compose/foundation/text/input/k;->p()Landroidx/compose/ui/text/t4;

    .line 184
    move-result-object v12

    .line 185
    iget-object v13, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 187
    invoke-virtual {v13}, Landroidx/compose/foundation/text/input/k;->q()Lkotlin/Pair;

    .line 190
    move-result-object v13

    .line 191
    iget-object v14, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 193
    invoke-virtual {v14}, Landroidx/compose/foundation/text/input/k;->p()Landroidx/compose/ui/text/t4;

    .line 196
    move-result-object v14

    .line 197
    iget-object v15, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 199
    invoke-virtual {v15}, Landroidx/compose/foundation/text/input/k;->o()Landroidx/compose/runtime/collection/d;

    .line 202
    move-result-object v15

    .line 203
    invoke-static {v14, v15}, Landroidx/compose/foundation/text/input/s;->b(Landroidx/compose/ui/text/t4;Landroidx/compose/runtime/collection/d;)Ljava/util/List;

    .line 206
    move-result-object v14

    .line 207
    const/16 v16, 0x20

    .line 209
    const/16 v17, 0x0

    .line 211
    const/4 v15, 0x0

    .line 212
    invoke-direct/range {v8 .. v17}, Landroidx/compose/foundation/text/input/m;-><init>(Ljava/lang/CharSequence;JLandroidx/compose/ui/text/t4;Lkotlin/Pair;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 215
    if-nez v1, :cond_5

    .line 217
    if-eqz v4, :cond_4

    .line 219
    if-eqz v2, :cond_4

    .line 221
    move v5, v6

    .line 222
    :cond_4
    invoke-direct {v0, v7, v8, v5}, Landroidx/compose/foundation/text/input/q;->F(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V

    .line 225
    iget-object v1, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 227
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 230
    move-result-object v1

    .line 231
    invoke-direct {v0, v7, v8, v1, v3}, Landroidx/compose/foundation/text/input/q;->x(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/k$a;Landroidx/compose/foundation/text/input/internal/undo/c;)V

    .line 234
    return-void

    .line 235
    :cond_5
    iget-object v4, v0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 237
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 240
    move-result-object v6

    .line 241
    new-instance v4, Landroidx/compose/foundation/text/input/k;

    .line 243
    const/16 v9, 0x8

    .line 245
    const/4 v10, 0x0

    .line 246
    move-object v5, v8

    .line 247
    const/4 v8, 0x0

    .line 248
    invoke-direct/range {v4 .. v10}, Landroidx/compose/foundation/text/input/k;-><init>(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/p;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/n4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 251
    invoke-interface {v1, v4}, Landroidx/compose/foundation/text/input/c;->x0(Landroidx/compose/foundation/text/input/k;)V

    .line 254
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/k;->e()Ljava/lang/CharSequence;

    .line 257
    move-result-object v1

    .line 258
    invoke-static {v1, v5}, Lkotlin/text/StringsKt;->O1(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 261
    move-result v1

    .line 262
    xor-int/lit8 v6, v1, 0x1

    .line 264
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 267
    move-result-wide v8

    .line 268
    invoke-virtual {v5}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 271
    move-result-wide v10

    .line 272
    invoke-static {v8, v9, v10, v11}, Landroidx/compose/ui/text/t4;->g(JJ)Z

    .line 275
    move-result v8

    .line 276
    xor-int/lit8 v9, v8, 0x1

    .line 278
    if-eqz v1, :cond_7

    .line 280
    if-nez v8, :cond_6

    .line 282
    goto :goto_2

    .line 283
    :cond_6
    invoke-virtual {v5}, Landroidx/compose/foundation/text/input/m;->d()Landroidx/compose/ui/text/t4;

    .line 286
    move-result-object v12

    .line 287
    const/16 v15, 0xd

    .line 289
    const/16 v16, 0x0

    .line 291
    const-wide/16 v10, 0x0

    .line 293
    const/4 v13, 0x0

    .line 294
    const/4 v14, 0x0

    .line 295
    move-object v9, v4

    .line 296
    invoke-static/range {v9 .. v16}, Landroidx/compose/foundation/text/input/k;->R(Landroidx/compose/foundation/text/input/k;JLandroidx/compose/ui/text/t4;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Landroidx/compose/foundation/text/input/m;

    .line 299
    move-result-object v1

    .line 300
    invoke-direct {v0, v7, v1, v2}, Landroidx/compose/foundation/text/input/q;->F(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V

    .line 303
    goto :goto_3

    .line 304
    :cond_7
    :goto_2
    invoke-virtual {v0, v4, v6, v9}, Landroidx/compose/foundation/text/input/q;->E(Landroidx/compose/foundation/text/input/k;ZZ)V

    .line 307
    :goto_3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->v()Landroidx/compose/foundation/text/input/m;

    .line 310
    move-result-object v1

    .line 311
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 314
    move-result-object v2

    .line 315
    invoke-direct {v0, v7, v1, v2, v3}, Landroidx/compose/foundation/text/input/q;->x(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/k$a;Landroidx/compose/foundation/text/input/internal/undo/c;)V

    .line 318
    return-void
.end method

.method static synthetic g(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/4 p2, 0x1

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 8
    if-eqz p4, :cond_1

    .line 10
    sget-object p3, Landroidx/compose/foundation/text/input/internal/undo/c;->MergeIfPossible:Landroidx/compose/foundation/text/input/internal/undo/c;

    .line 12
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/q;->f(Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V

    .line 15
    return-void
.end method

.method public static j(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p6, :cond_0

    .line 6
    move p2, v0

    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x4

    .line 9
    if-eqz p5, :cond_1

    .line 11
    sget-object p3, Landroidx/compose/foundation/text/input/internal/undo/c;->MergeIfPossible:Landroidx/compose/foundation/text/input/internal/undo/c;

    .line 13
    :cond_1
    iget-object p5, p0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 15
    invoke-virtual {p5}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 18
    move-result-object p5

    .line 19
    invoke-virtual {p5}, Landroidx/compose/foundation/text/input/internal/p;->e()V

    .line 22
    iget-object p5, p0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 24
    invoke-interface {p4, p5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/q;->f(Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V

    .line 30
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/input/q;->B(Z)V

    .line 33
    return-void
.end method

.method public static synthetic o()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic t()V
    .locals 0
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final w()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/q;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method private final x(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/k$a;Landroidx/compose/foundation/text/input/internal/undo/c;)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/input/q$c;->a:[I

    .line 3
    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p4

    .line 7
    aget p4, v0, p4

    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p4, v0, :cond_2

    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq p4, v1, :cond_1

    .line 15
    const/4 v0, 0x3

    .line 16
    if-ne p4, v0, :cond_0

    .line 18
    iget-object p4, p0, Landroidx/compose/foundation/text/input/q;->a:Landroidx/compose/foundation/text/input/w;

    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-static {p4, p1, p2, p3, v0}, Landroidx/compose/foundation/text/input/x;->c(Landroidx/compose/foundation/text/input/w;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/k$a;Z)V

    .line 24
    return-void

    .line 25
    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 27
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 30
    throw p1

    .line 31
    :cond_1
    iget-object p4, p0, Landroidx/compose/foundation/text/input/q;->a:Landroidx/compose/foundation/text/input/w;

    .line 33
    invoke-static {p4, p1, p2, p3, v0}, Landroidx/compose/foundation/text/input/x;->c(Landroidx/compose/foundation/text/input/w;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/k$a;Z)V

    .line 36
    return-void

    .line 37
    :cond_2
    iget-object p1, p0, Landroidx/compose/foundation/text/input/q;->a:Landroidx/compose/foundation/text/input/w;

    .line 39
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/w;->c()V

    .line 42
    return-void
.end method

.method private final z(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/q;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method


# virtual methods
.method public final A(Landroidx/compose/foundation/text/input/k;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/input/k;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 3
    return-void
.end method

.method public final D()Landroidx/compose/foundation/text/input/k;
    .locals 8
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v1, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 3
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/m$a;->g()Landroidx/compose/runtime/snapshots/m;

    .line 6
    move-result-object v2

    .line 7
    if-eqz v2, :cond_0

    .line 9
    invoke-virtual {v2}, Landroidx/compose/runtime/snapshots/m;->l()Lkotlin/jvm/functions/Function1;

    .line 12
    move-result-object v0

    .line 13
    :goto_0
    move-object v3, v0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    goto :goto_0

    .line 17
    :goto_1
    invoke-virtual {v1, v2}, Landroidx/compose/runtime/snapshots/m$a;->m(Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/m;

    .line 20
    move-result-object v4

    .line 21
    :try_start_0
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/q;->w()Z

    .line 24
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    invoke-virtual {v1, v2, v4, v3}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 28
    if-eqz v0, :cond_1

    .line 30
    const-string v0, "TextFieldState does not support concurrent or nested editing."

    .line 32
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->i(Ljava/lang/String;)V

    .line 35
    :cond_1
    const/4 v0, 0x1

    .line 36
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/input/q;->z(Z)V

    .line 39
    new-instance v1, Landroidx/compose/foundation/text/input/k;

    .line 41
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->v()Landroidx/compose/foundation/text/input/m;

    .line 44
    move-result-object v2

    .line 45
    const/4 v4, 0x0

    .line 46
    const/4 v5, 0x0

    .line 47
    const/4 v3, 0x0

    .line 48
    const/16 v6, 0xe

    .line 50
    const/4 v7, 0x0

    .line 51
    invoke-direct/range {v1 .. v7}, Landroidx/compose/foundation/text/input/k;-><init>(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/p;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/n4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 54
    return-object v1

    .line 55
    :catchall_0
    move-exception v0

    .line 56
    invoke-virtual {v1, v2, v4, v3}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 59
    throw v0
.end method

.method public final E(Landroidx/compose/foundation/text/input/k;ZZ)V
    .locals 12
    .param p1    # Landroidx/compose/foundation/text/input/k;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 3
    const/16 v6, 0xf

    .line 5
    const/4 v7, 0x0

    .line 6
    const-wide/16 v1, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/text/input/k;->R(Landroidx/compose/foundation/text/input/k;JLandroidx/compose/ui/text/t4;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Landroidx/compose/foundation/text/input/m;

    .line 14
    move-result-object v0

    .line 15
    if-eqz p2, :cond_0

    .line 17
    new-instance v1, Landroidx/compose/foundation/text/input/k;

    .line 19
    new-instance v2, Landroidx/compose/foundation/text/input/m;

    .line 21
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/k;->toString()Ljava/lang/String;

    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 28
    move-result-wide v4

    .line 29
    const/16 v10, 0x3c

    .line 31
    const/4 v11, 0x0

    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    const/4 v8, 0x0

    .line 35
    const/4 v9, 0x0

    .line 36
    invoke-direct/range {v2 .. v11}, Landroidx/compose/foundation/text/input/m;-><init>(Ljava/lang/CharSequence;JLandroidx/compose/ui/text/t4;Lkotlin/Pair;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 39
    const/16 v6, 0xe

    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v4, 0x0

    .line 43
    const/4 v5, 0x0

    .line 44
    invoke-direct/range {v1 .. v7}, Landroidx/compose/foundation/text/input/k;-><init>(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/p;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/n4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 47
    iput-object v1, p0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    if-eqz p3, :cond_1

    .line 52
    iget-object v1, p0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 54
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 57
    move-result-wide v2

    .line 58
    const/16 v4, 0x20

    .line 60
    shr-long/2addr v2, v4

    .line 61
    long-to-int v2, v2

    .line 62
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 65
    move-result-wide v3

    .line 66
    const-wide v5, 0xffffffffL

    .line 71
    and-long/2addr v3, v5

    .line 72
    long-to-int v3, v3

    .line 73
    invoke-static {v2, v3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 76
    move-result-wide v2

    .line 77
    invoke-virtual {v1, v2, v3}, Landroidx/compose/foundation/text/input/k;->O(J)V

    .line 80
    :cond_1
    :goto_0
    if-nez p2, :cond_2

    .line 82
    if-nez p3, :cond_2

    .line 84
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->d()Landroidx/compose/ui/text/t4;

    .line 87
    move-result-object p2

    .line 88
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/k;->p()Landroidx/compose/ui/text/t4;

    .line 91
    move-result-object p1

    .line 92
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 95
    move-result p1

    .line 96
    if-nez p1, :cond_3

    .line 98
    :cond_2
    iget-object p1, p0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 100
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/k;->i()V

    .line 103
    :cond_3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 105
    const/16 v7, 0xf

    .line 107
    const/4 v8, 0x0

    .line 108
    const-wide/16 v2, 0x0

    .line 110
    const/4 v4, 0x0

    .line 111
    const/4 v5, 0x0

    .line 112
    const/4 v6, 0x0

    .line 113
    invoke-static/range {v1 .. v8}, Landroidx/compose/foundation/text/input/k;->R(Landroidx/compose/foundation/text/input/k;JLandroidx/compose/ui/text/t4;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Landroidx/compose/foundation/text/input/m;

    .line 116
    move-result-object p1

    .line 117
    const/4 p2, 0x1

    .line 118
    invoke-direct {p0, v0, p1, p2}, Landroidx/compose/foundation/text/input/q;->F(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V

    .line 121
    return-void
.end method

.method public final d(Landroidx/compose/foundation/text/input/q$a;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/text/input/q$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/q;->g:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method public final e(Landroidx/compose/foundation/text/input/k;)V
    .locals 12
    .param p1    # Landroidx/compose/foundation/text/input/k;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/p;->a()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-lez v0, :cond_0

    .line 12
    move v0, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 18
    move-result-wide v2

    .line 19
    iget-object v4, p0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 21
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 24
    move-result-wide v4

    .line 25
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/text/t4;->g(JJ)Z

    .line 28
    move-result v2

    .line 29
    xor-int/lit8 v3, v2, 0x1

    .line 31
    if-nez v0, :cond_1

    .line 33
    if-eqz v2, :cond_1

    .line 35
    invoke-virtual {p1, v1}, Landroidx/compose/foundation/text/input/k;->I(Z)V

    .line 38
    :cond_1
    if-eqz v0, :cond_2

    .line 40
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->v()Landroidx/compose/foundation/text/input/m;

    .line 43
    move-result-object v1

    .line 44
    const/16 v10, 0xf

    .line 46
    const/4 v11, 0x0

    .line 47
    const-wide/16 v5, 0x0

    .line 49
    const/4 v7, 0x0

    .line 50
    const/4 v8, 0x0

    .line 51
    const/4 v9, 0x0

    .line 52
    move-object v4, p1

    .line 53
    invoke-static/range {v4 .. v11}, Landroidx/compose/foundation/text/input/k;->R(Landroidx/compose/foundation/text/input/k;JLandroidx/compose/ui/text/t4;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Landroidx/compose/foundation/text/input/m;

    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 60
    move-result-object v2

    .line 61
    sget-object v5, Landroidx/compose/foundation/text/input/internal/undo/c;->NeverMerge:Landroidx/compose/foundation/text/input/internal/undo/c;

    .line 63
    invoke-direct {p0, v1, p1, v2, v5}, Landroidx/compose/foundation/text/input/q;->x(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/k$a;Landroidx/compose/foundation/text/input/internal/undo/c;)V

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    move-object v4, p1

    .line 68
    :goto_1
    invoke-virtual {p0, v4, v0, v3}, Landroidx/compose/foundation/text/input/q;->E(Landroidx/compose/foundation/text/input/k;ZZ)V

    .line 71
    return-void
.end method

.method public final h(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/input/k;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->D()Landroidx/compose/foundation/text/input/k;

    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/q;->e(Landroidx/compose/foundation/text/input/k;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->l()V

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->l()V

    .line 19
    throw p1
.end method

.method public final i(Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/text/input/c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/input/internal/undo/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/c;",
            "Z",
            "Landroidx/compose/foundation/text/input/internal/undo/c;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/input/k;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/p;->e()V

    .line 10
    iget-object v0, p0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 12
    invoke-interface {p4, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/q;->f(Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V

    .line 18
    const/4 p1, 0x1

    .line 19
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/q;->B(Z)V

    .line 22
    return-void
.end method

.method public final k(Lkotlin/jvm/functions/Function1;)V
    .locals 9
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/input/k;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/p;->e()V

    .line 10
    iget-object v0, p0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 12
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    iget-object v1, p0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 17
    const/16 v7, 0xf

    .line 19
    const/4 v8, 0x0

    .line 20
    const-wide/16 v2, 0x0

    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v5, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    invoke-static/range {v1 .. v8}, Landroidx/compose/foundation/text/input/k;->R(Landroidx/compose/foundation/text/input/k;JLandroidx/compose/ui/text/t4;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Landroidx/compose/foundation/text/input/m;

    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->v()Landroidx/compose/foundation/text/input/m;

    .line 32
    move-result-object v0

    .line 33
    const/4 v1, 0x1

    .line 34
    invoke-direct {p0, v0, p1, v1}, Landroidx/compose/foundation/text/input/q;->F(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V

    .line 37
    return-void
.end method

.method public final l()V
    .locals 1
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/input/q;->z(Z)V

    .line 5
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/input/q;->B(Z)V

    .line 8
    return-void
.end method

.method public final m()Landroidx/compose/ui/text/t4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->v()Landroidx/compose/foundation/text/input/m;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->d()Landroidx/compose/ui/text/t4;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final n()Landroidx/compose/foundation/text/input/k;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/q;->b:Landroidx/compose/foundation/text/input/k;

    .line 3
    return-object v0
.end method

.method public final p()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->v()Landroidx/compose/foundation/text/input/m;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public final q()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->v()Landroidx/compose/foundation/text/input/m;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->i()Ljava/lang/CharSequence;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final r()Landroidx/compose/foundation/text/input/w;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/q;->a:Landroidx/compose/foundation/text/input/w;

    .line 3
    return-object v0
.end method

.method public final s()Landroidx/compose/foundation/text/input/y;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/q;->f:Landroidx/compose/foundation/text/input/y;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 8
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "TextFieldState(selection="

    .line 3
    sget-object v1, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 5
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/m$a;->g()Landroidx/compose/runtime/snapshots/m;

    .line 8
    move-result-object v2

    .line 9
    if-eqz v2, :cond_0

    .line 11
    invoke-virtual {v2}, Landroidx/compose/runtime/snapshots/m;->l()Lkotlin/jvm/functions/Function1;

    .line 14
    move-result-object v3

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v3, 0x0

    .line 17
    :goto_0
    invoke-virtual {v1, v2}, Landroidx/compose/runtime/snapshots/m$a;->m(Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/m;

    .line 20
    move-result-object v4

    .line 21
    :try_start_0
    new-instance v5, Ljava/lang/StringBuilder;

    .line 23
    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->p()J

    .line 29
    move-result-wide v6

    .line 30
    invoke-static {v6, v7}, Landroidx/compose/ui/text/t4;->q(J)Ljava/lang/String;

    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    const-string v0, ", text=\""

    .line 39
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->q()Ljava/lang/CharSequence;

    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 49
    const-string v0, "\")"

    .line 51
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    invoke-virtual {v1, v2, v4, v3}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 61
    return-object v0

    .line 62
    :catchall_0
    move-exception v0

    .line 63
    invoke-virtual {v1, v2, v4, v3}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 66
    throw v0
.end method

.method public final u()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/q;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final v()Landroidx/compose/foundation/text/input/m;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/q;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/text/input/m;

    .line 9
    return-object v0
.end method

.method public final y(Landroidx/compose/foundation/text/input/q$a;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/text/input/q$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/q;->g:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/collection/d;->remove(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method
