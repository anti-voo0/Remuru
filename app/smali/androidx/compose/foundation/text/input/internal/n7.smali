.class public final Landroidx/compose/foundation/text/input/internal/n7;
.super Ljava/lang/Object;
.source "TransformedTextFieldState.kt"


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/input/internal/n7$a;,
        Landroidx/compose/foundation/text/input/internal/n7$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTransformedTextFieldState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,768:1\n85#2:769\n117#2,2:770\n280#3,16:772\n280#3,16:788\n280#3,16:804\n280#3,16:820\n280#3,16:836\n286#3,10:852\n286#3,10:862\n280#3,16:872\n280#3,16:888\n280#3,16:904\n1#4:920\n351#5,11:921\n*S KotlinDebug\n*F\n+ 1 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState\n*L\n192#1:769\n192#1:770,2\n216#1:772,16\n223#1:788,16\n230#1:804,16\n238#1:820,16\n242#1:836,16\n263#1:852,10\n282#1:862,10\n301#1:872,16\n308#1:888,16\n337#1:904,16\n474#1:921,11\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\r\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0011\u0008\u0001\u0018\u0000 v2\u00020\u0001:\u0002PNB3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020 \u00a2\u0006\u0004\u0008\"\u0010#J\r\u0010$\u001a\u00020\r\u00a2\u0006\u0004\u0008$\u0010%J\r\u0010&\u001a\u00020\r\u00a2\u0006\u0004\u0008&\u0010%J1\u0010,\u001a\u00020\r2\u0006\u0010!\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u00162\u0008\u0008\u0002\u0010)\u001a\u00020(2\u0008\u0008\u0002\u0010+\u001a\u00020*\u00a2\u0006\u0004\u0008,\u0010-J3\u0010/\u001a\u00020\r2\u0006\u0010!\u001a\u00020 2\u0008\u0008\u0002\u0010.\u001a\u00020*2\u0008\u0008\u0002\u0010)\u001a\u00020(2\u0008\u0008\u0002\u0010+\u001a\u00020*\u00a2\u0006\u0004\u0008/\u00100J\r\u00101\u001a\u00020\r\u00a2\u0006\u0004\u00081\u0010%J\r\u00102\u001a\u00020\r\u00a2\u0006\u0004\u00082\u0010%J\r\u00103\u001a\u00020\r\u00a2\u0006\u0004\u00083\u0010%J\r\u00104\u001a\u00020\r\u00a2\u0006\u0004\u00084\u0010%J3\u00108\u001a\u00020\r2\u0008\u0008\u0002\u0010+\u001a\u00020*2\u0017\u00107\u001a\u0013\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r05\u00a2\u0006\u0002\u00086H\u0086\u0008\u00a2\u0006\u0004\u00088\u00109J\u0015\u0010;\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\u0012\u00a2\u0006\u0004\u0008;\u0010<J\u0015\u0010=\u001a\u00020\u00162\u0006\u0010\'\u001a\u00020\u0016\u00a2\u0006\u0004\u0008=\u0010>J\u0015\u0010?\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\u0012\u00a2\u0006\u0004\u0008?\u0010<J\u0015\u0010@\u001a\u00020\u00162\u0006\u0010\'\u001a\u00020\u0016\u00a2\u0006\u0004\u0008@\u0010>J\u0018\u0010D\u001a\u00020C2\u0006\u0010B\u001a\u00020AH\u0086@\u00a2\u0006\u0004\u0008D\u0010EJ\u001a\u0010G\u001a\u00020*2\u0008\u0010F\u001a\u0004\u0018\u00010\u0001H\u0096\u0002\u00a2\u0006\u0004\u0008G\u0010HJ\u000f\u0010I\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008I\u0010JJ\u000f\u0010L\u001a\u00020KH\u0016\u00a2\u0006\u0004\u0008L\u0010MR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010OR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008R\u0010SR\u0016\u0010\t\u001a\u0004\u0018\u00010\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008T\u0010UR\u001e\u0010Z\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010W\u0018\u00010V8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008X\u0010YR\u001e\u0010\\\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010W\u0018\u00010V8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008[\u0010YR+\u0010e\u001a\u00020]2\u0006\u0010^\u001a\u00020]8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008_\u0010`\u001a\u0004\u0008a\u0010b\"\u0004\u0008c\u0010dR\u0011\u0010i\u001a\u00020f8F\u00a2\u0006\u0006\u001a\u0004\u0008g\u0010hR\u0013\u0010l\u001a\u0004\u0018\u00010\u00168F\u00a2\u0006\u0006\u001a\u0004\u0008j\u0010kR\u0011\u0010o\u001a\u00020*8F\u00a2\u0006\u0006\u001a\u0004\u0008m\u0010nR\u0011\u0010q\u001a\u00020f8F\u00a2\u0006\u0006\u001a\u0004\u0008p\u0010hR\u0011\u0010s\u001a\u00020f8F\u00a2\u0006\u0006\u001a\u0004\u0008r\u0010hR\u0011\u0010u\u001a\u00020*8F\u00a2\u0006\u0006\u001a\u0004\u0008t\u0010n\u00a8\u0006w"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "",
        "Landroidx/compose/foundation/text/input/q;",
        "textFieldState",
        "Landroidx/compose/foundation/text/input/c;",
        "inputTransformation",
        "Landroidx/compose/foundation/text/input/internal/s;",
        "codepointTransformation",
        "Landroidx/compose/foundation/text/input/h;",
        "outputTransformation",
        "<init>",
        "(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/internal/s;Landroidx/compose/foundation/text/input/h;)V",
        "Landroidx/compose/foundation/text/input/k;",
        "",
        "T",
        "(Landroidx/compose/foundation/text/input/k;)V",
        "S",
        "(Landroidx/compose/foundation/text/input/c;)V",
        "",
        "transformedOffset",
        "G",
        "(I)V",
        "Landroidx/compose/ui/text/t4;",
        "transformedRange",
        "O",
        "(J)V",
        "untransformedRange",
        "P",
        "Landroidx/compose/foundation/text/input/t;",
        "type",
        "x",
        "(IJ)V",
        "",
        "newText",
        "I",
        "(Ljava/lang/CharSequence;)V",
        "N",
        "()V",
        "o",
        "range",
        "Landroidx/compose/foundation/text/input/internal/undo/c;",
        "undoBehavior",
        "",
        "restartImeIfContentChanges",
        "L",
        "(Ljava/lang/CharSequence;JLandroidx/compose/foundation/text/input/internal/undo/c;Z)V",
        "clearComposition",
        "J",
        "(Ljava/lang/CharSequence;ZLandroidx/compose/foundation/text/input/internal/undo/c;Z)V",
        "l",
        "k",
        "R",
        "H",
        "Lkotlin/Function1;",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "p",
        "(ZLkotlin/jvm/functions/Function1;)V",
        "offset",
        "C",
        "(I)J",
        "D",
        "(J)J",
        "z",
        "A",
        "Landroidx/compose/foundation/text/input/q$a;",
        "notifyImeListener",
        "",
        "m",
        "(Landroidx/compose/foundation/text/input/q$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "Landroidx/compose/foundation/text/input/q;",
        "b",
        "Landroidx/compose/foundation/text/input/c;",
        "c",
        "Landroidx/compose/foundation/text/input/internal/s;",
        "d",
        "Landroidx/compose/foundation/text/input/h;",
        "Landroidx/compose/runtime/d9;",
        "Landroidx/compose/foundation/text/input/internal/n7$b;",
        "e",
        "Landroidx/compose/runtime/d9;",
        "outputTransformedText",
        "f",
        "codepointTransformedText",
        "Landroidx/compose/foundation/text/input/internal/u4;",
        "<set-?>",
        "g",
        "Landroidx/compose/runtime/e5;",
        "s",
        "()Landroidx/compose/foundation/text/input/internal/u4;",
        "Q",
        "(Landroidx/compose/foundation/text/input/internal/u4;)V",
        "selectionWedgeAffinity",
        "Landroidx/compose/foundation/text/input/m;",
        "u",
        "()Landroidx/compose/foundation/text/input/m;",
        "untransformedText",
        "t",
        "()Landroidx/compose/ui/text/t4;",
        "untransformedComposition",
        "v",
        "()Z",
        "userCommit",
        "r",
        "outputText",
        "w",
        "visualText",
        "y",
        "isTransformed",
        "h",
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
        "SMAP\nTransformedTextFieldState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,768:1\n85#2:769\n117#2,2:770\n280#3,16:772\n280#3,16:788\n280#3,16:804\n280#3,16:820\n280#3,16:836\n286#3,10:852\n286#3,10:862\n280#3,16:872\n280#3,16:888\n280#3,16:904\n1#4:920\n351#5,11:921\n*S KotlinDebug\n*F\n+ 1 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState\n*L\n192#1:769\n192#1:770,2\n216#1:772,16\n223#1:788,16\n230#1:804,16\n238#1:820,16\n242#1:836,16\n263#1:852,10\n282#1:862,10\n301#1:872,16\n308#1:888,16\n337#1:904,16\n474#1:921,11\n*E\n"
    }
.end annotation


# static fields
.field private static final h:Landroidx/compose/foundation/text/input/internal/n7$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final i:I


# instance fields
.field private final a:Landroidx/compose/foundation/text/input/q;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/foundation/text/input/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Landroidx/compose/foundation/text/input/internal/s;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final d:Landroidx/compose/foundation/text/input/h;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final e:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/foundation/text/input/internal/n7$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final f:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/foundation/text/input/internal/n7$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final g:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/n7$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/text/input/internal/n7;->h:Landroidx/compose/foundation/text/input/internal/n7$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/internal/s;Landroidx/compose/foundation/text/input/h;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/input/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/input/c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/input/internal/s;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/text/input/h;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/n7;->b:Landroidx/compose/foundation/text/input/c;

    .line 4
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/n7;->c:Landroidx/compose/foundation/text/input/internal/s;

    .line 5
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/n7;->d:Landroidx/compose/foundation/text/input/h;

    const/4 p1, 0x0

    if-eqz p4, :cond_0

    .line 6
    new-instance p2, Landroidx/compose/foundation/text/input/internal/l7;

    invoke-direct {p2, p0, p4}, Landroidx/compose/foundation/text/input/internal/l7;-><init>(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/h;)V

    invoke-static {p2}, Landroidx/compose/runtime/t8;->e(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    move-result-object p2

    goto :goto_0

    :cond_0
    move-object p2, p1

    .line 7
    :goto_0
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/n7;->e:Landroidx/compose/runtime/d9;

    if-eqz p3, :cond_1

    .line 8
    new-instance p2, Landroidx/compose/foundation/text/input/internal/m7;

    invoke-direct {p2, p0, p3}, Landroidx/compose/foundation/text/input/internal/m7;-><init>(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/s;)V

    invoke-static {p2}, Landroidx/compose/runtime/t8;->e(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    move-result-object p2

    goto :goto_1

    :cond_1
    move-object p2, p1

    .line 9
    :goto_1
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/n7;->f:Landroidx/compose/runtime/d9;

    .line 10
    new-instance p2, Landroidx/compose/foundation/text/input/internal/u4;

    sget-object p3, Landroidx/compose/foundation/text/input/internal/p7;->Start:Landroidx/compose/foundation/text/input/internal/p7;

    .line 11
    invoke-direct {p2, p3, p3}, Landroidx/compose/foundation/text/input/internal/u4;-><init>(Landroidx/compose/foundation/text/input/internal/p7;Landroidx/compose/foundation/text/input/internal/p7;)V

    const/4 p3, 0x2

    .line 12
    invoke-static {p2, p1, p3, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/n7;->g:Landroidx/compose/runtime/e5;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/internal/s;Landroidx/compose/foundation/text/input/h;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p6, p5, 0x2

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    move-object p2, v0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    move-object p3, v0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    move-object p4, v0

    .line 13
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/input/internal/n7;-><init>(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/internal/s;Landroidx/compose/foundation/text/input/h;)V

    return-void
.end method

.method private static final B(JLandroidx/compose/foundation/text/input/internal/n4;)J
    .locals 1
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/input/internal/n7;->h:Landroidx/compose/foundation/text/input/internal/n7$a;

    .line 3
    invoke-static {v0, p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/n7$a;->c(Landroidx/compose/foundation/text/input/internal/n7$a;JLandroidx/compose/foundation/text/input/internal/n4;)J

    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method private static final E(JLandroidx/compose/foundation/text/input/internal/n4;Landroidx/compose/foundation/text/input/internal/u4;)J
    .locals 1
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/input/internal/n7;->h:Landroidx/compose/foundation/text/input/internal/n7$a;

    .line 3
    invoke-static {v0, p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/n7$a;->d(Landroidx/compose/foundation/text/input/internal/n7$a;JLandroidx/compose/foundation/text/input/internal/n4;Landroidx/compose/foundation/text/input/internal/u4;)J

    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method private static final F(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/h;)Landroidx/compose/foundation/text/input/internal/n7$b;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/input/internal/n7;->h:Landroidx/compose/foundation/text/input/internal/n7$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 5
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/q;->v()Landroidx/compose/foundation/text/input/m;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/n7;->s()Landroidx/compose/foundation/text/input/internal/u4;

    .line 12
    move-result-object p0

    .line 13
    invoke-static {v0, v1, p1, p0}, Landroidx/compose/foundation/text/input/internal/n7$a;->a(Landroidx/compose/foundation/text/input/internal/n7$a;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/text/input/internal/u4;)Landroidx/compose/foundation/text/input/internal/n7$b;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static synthetic K(Landroidx/compose/foundation/text/input/internal/n7;Ljava/lang/CharSequence;ZLandroidx/compose/foundation/text/input/internal/undo/c;ZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 3
    if-eqz p6, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    and-int/lit8 p6, p5, 0x4

    .line 8
    if-eqz p6, :cond_1

    .line 10
    sget-object p3, Landroidx/compose/foundation/text/input/internal/undo/c;->MergeIfPossible:Landroidx/compose/foundation/text/input/internal/undo/c;

    .line 12
    :cond_1
    and-int/lit8 p5, p5, 0x8

    .line 14
    if-eqz p5, :cond_2

    .line 16
    const/4 p4, 0x1

    .line 17
    :cond_2
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/input/internal/n7;->J(Ljava/lang/CharSequence;ZLandroidx/compose/foundation/text/input/internal/undo/c;Z)V

    .line 20
    return-void
.end method

.method public static synthetic M(Landroidx/compose/foundation/text/input/internal/n7;Ljava/lang/CharSequence;JLandroidx/compose/foundation/text/input/internal/undo/c;ZILjava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x4

    .line 3
    if-eqz p7, :cond_0

    .line 5
    sget-object p4, Landroidx/compose/foundation/text/input/internal/undo/c;->MergeIfPossible:Landroidx/compose/foundation/text/input/internal/undo/c;

    .line 7
    :cond_0
    move-object v4, p4

    .line 8
    and-int/lit8 p4, p6, 0x8

    .line 10
    if-eqz p4, :cond_1

    .line 12
    const/4 p5, 0x1

    .line 13
    :cond_1
    move-object v0, p0

    .line 14
    move-object v1, p1

    .line 15
    move-wide v2, p2

    .line 16
    move v5, p5

    .line 17
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/foundation/text/input/internal/n7;->L(Ljava/lang/CharSequence;JLandroidx/compose/foundation/text/input/internal/undo/c;Z)V

    .line 20
    return-void
.end method

.method private final T(Landroidx/compose/foundation/text/input/k;)V
    .locals 2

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
    if-lez v0, :cond_0

    .line 11
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 14
    move-result-wide v0

    .line 15
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 21
    new-instance p1, Landroidx/compose/foundation/text/input/internal/u4;

    .line 23
    sget-object v0, Landroidx/compose/foundation/text/input/internal/p7;->Start:Landroidx/compose/foundation/text/input/internal/p7;

    .line 25
    invoke-direct {p1, v0, v0}, Landroidx/compose/foundation/text/input/internal/u4;-><init>(Landroidx/compose/foundation/text/input/internal/p7;Landroidx/compose/foundation/text/input/internal/p7;)V

    .line 28
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/n7;->Q(Landroidx/compose/foundation/text/input/internal/u4;)V

    .line 31
    :cond_0
    return-void
.end method

.method public static synthetic a(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/s;)Landroidx/compose/foundation/text/input/internal/n7$b;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/n7;->j(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/s;)Landroidx/compose/foundation/text/input/internal/n7$b;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/h;)Landroidx/compose/foundation/text/input/internal/n7$b;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/n7;->F(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/h;)Landroidx/compose/foundation/text/input/internal/n7$b;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/text/input/q$a;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/input/internal/n7;->n(Landroidx/compose/foundation/text/input/q$a;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V

    .line 4
    return-void
.end method

.method public static final synthetic d()Landroidx/compose/foundation/text/input/internal/n7$a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/input/internal/n7;->h:Landroidx/compose/foundation/text/input/internal/n7$a;

    .line 3
    return-object v0
.end method

.method public static final synthetic e(Landroidx/compose/foundation/text/input/internal/n7;)Landroidx/compose/foundation/text/input/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/n7;->b:Landroidx/compose/foundation/text/input/c;

    .line 3
    return-object p0
.end method

.method public static final synthetic f(Landroidx/compose/foundation/text/input/internal/n7;)Landroidx/compose/foundation/text/input/q;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 3
    return-object p0
.end method

.method public static final synthetic g(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/k;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/n7;->T(Landroidx/compose/foundation/text/input/k;)V

    .line 4
    return-void
.end method

.method private static final h(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/text/input/internal/u4;)Landroidx/compose/foundation/text/input/internal/n7$b;
    .locals 1
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/input/internal/n7;->h:Landroidx/compose/foundation/text/input/internal/n7$a;

    .line 3
    invoke-static {v0, p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/n7$a;->a(Landroidx/compose/foundation/text/input/internal/n7$a;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/text/input/internal/u4;)Landroidx/compose/foundation/text/input/internal/n7$b;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final i(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/s;Landroidx/compose/foundation/text/input/internal/u4;)Landroidx/compose/foundation/text/input/internal/n7$b;
    .locals 1
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/input/internal/n7;->h:Landroidx/compose/foundation/text/input/internal/n7$a;

    .line 3
    invoke-static {v0, p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/n7$a;->b(Landroidx/compose/foundation/text/input/internal/n7$a;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/s;Landroidx/compose/foundation/text/input/internal/u4;)Landroidx/compose/foundation/text/input/internal/n7$b;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final j(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/s;)Landroidx/compose/foundation/text/input/internal/n7$b;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/input/internal/n7;->h:Landroidx/compose/foundation/text/input/internal/n7$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->e:Landroidx/compose/runtime/d9;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Landroidx/compose/foundation/text/input/internal/n7$b;

    .line 13
    if-eqz v1, :cond_0

    .line 15
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/n7$b;->f()Landroidx/compose/foundation/text/input/m;

    .line 18
    move-result-object v1

    .line 19
    if-nez v1, :cond_1

    .line 21
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 23
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/q;->v()Landroidx/compose/foundation/text/input/m;

    .line 26
    move-result-object v1

    .line 27
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/n7;->s()Landroidx/compose/foundation/text/input/internal/u4;

    .line 30
    move-result-object p0

    .line 31
    invoke-static {v0, v1, p1, p0}, Landroidx/compose/foundation/text/input/internal/n7$a;->b(Landroidx/compose/foundation/text/input/internal/n7$a;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/s;Landroidx/compose/foundation/text/input/internal/u4;)Landroidx/compose/foundation/text/input/internal/n7$b;

    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method private static final n(Landroidx/compose/foundation/text/input/q$a;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V
    .locals 2

    .prologue
    .line 1
    sget-object p3, Landroidx/compose/foundation/text/input/internal/n7;->h:Landroidx/compose/foundation/text/input/internal/n7$a;

    .line 3
    iget-object v0, p1, Landroidx/compose/foundation/text/input/internal/n7;->d:Landroidx/compose/foundation/text/input/h;

    .line 5
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/n7;->s()Landroidx/compose/foundation/text/input/internal/u4;

    .line 8
    move-result-object v1

    .line 9
    invoke-static {p3, p2, v0, v1}, Landroidx/compose/foundation/text/input/internal/n7$a;->a(Landroidx/compose/foundation/text/input/internal/n7$a;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/text/input/internal/u4;)Landroidx/compose/foundation/text/input/internal/n7$b;

    .line 12
    move-result-object p3

    .line 13
    if-eqz p3, :cond_0

    .line 15
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/n7$b;->f()Landroidx/compose/foundation/text/input/m;

    .line 18
    move-result-object p3

    .line 19
    if-eqz p3, :cond_0

    .line 21
    move-object p2, p3

    .line 22
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p0, p2, p1, p4}, Landroidx/compose/foundation/text/input/q$a;->a(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V

    .line 29
    return-void
.end method

.method public static synthetic q(Landroidx/compose/foundation/text/input/internal/n7;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 3

    .prologue
    .line 1
    const/4 p4, 0x1

    .line 2
    and-int/2addr p3, p4

    .line 3
    if-eqz p3, :cond_0

    .line 5
    move p1, p4

    .line 6
    :cond_0
    iget-object p3, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 8
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->b:Landroidx/compose/foundation/text/input/c;

    .line 10
    sget-object v1, Landroidx/compose/foundation/text/input/internal/undo/c;->MergeIfPossible:Landroidx/compose/foundation/text/input/internal/undo/c;

    .line 12
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/p;->e()V

    .line 23
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 26
    move-result-object v2

    .line 27
    invoke-interface {p2, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    invoke-direct {p0, v2}, Landroidx/compose/foundation/text/input/internal/n7;->T(Landroidx/compose/foundation/text/input/k;)V

    .line 33
    invoke-static {p3, v0, p1, v1}, Landroidx/compose/foundation/text/input/q;->a(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V

    .line 36
    invoke-static {p3, p4}, Landroidx/compose/foundation/text/input/q;->b(Landroidx/compose/foundation/text/input/q;Z)V

    .line 39
    return-void
.end method


# virtual methods
.method public final A(J)J
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->e:Landroidx/compose/runtime/d9;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroidx/compose/foundation/text/input/internal/n7$b;

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7$b;->e()Landroidx/compose/foundation/text/input/internal/n4;

    .line 17
    move-result-object v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v0, v1

    .line 20
    :goto_0
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/n7;->f:Landroidx/compose/runtime/d9;

    .line 22
    if-eqz v2, :cond_1

    .line 24
    invoke-interface {v2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Landroidx/compose/foundation/text/input/internal/n7$b;

    .line 30
    if-eqz v2, :cond_1

    .line 32
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/n7$b;->e()Landroidx/compose/foundation/text/input/internal/n4;

    .line 35
    move-result-object v1

    .line 36
    :cond_1
    if-eqz v1, :cond_2

    .line 38
    sget-object v2, Landroidx/compose/foundation/text/input/internal/n7;->h:Landroidx/compose/foundation/text/input/internal/n7$a;

    .line 40
    invoke-static {v2, p1, p2, v1}, Landroidx/compose/foundation/text/input/internal/n7$a;->c(Landroidx/compose/foundation/text/input/internal/n7$a;JLandroidx/compose/foundation/text/input/internal/n4;)J

    .line 43
    move-result-wide p1

    .line 44
    :cond_2
    if-eqz v0, :cond_3

    .line 46
    sget-object v1, Landroidx/compose/foundation/text/input/internal/n7;->h:Landroidx/compose/foundation/text/input/internal/n7$a;

    .line 48
    invoke-static {v1, p1, p2, v0}, Landroidx/compose/foundation/text/input/internal/n7$a;->c(Landroidx/compose/foundation/text/input/internal/n7$a;JLandroidx/compose/foundation/text/input/internal/n4;)J

    .line 51
    move-result-wide p1

    .line 52
    :cond_3
    return-wide p1
.end method

.method public final C(I)J
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->e:Landroidx/compose/runtime/d9;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroidx/compose/foundation/text/input/internal/n7$b;

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7$b;->e()Landroidx/compose/foundation/text/input/internal/n4;

    .line 17
    move-result-object v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v0, v1

    .line 20
    :goto_0
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/n7;->f:Landroidx/compose/runtime/d9;

    .line 22
    if-eqz v2, :cond_1

    .line 24
    invoke-interface {v2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Landroidx/compose/foundation/text/input/internal/n7$b;

    .line 30
    if-eqz v2, :cond_1

    .line 32
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/n7$b;->e()Landroidx/compose/foundation/text/input/internal/n4;

    .line 35
    move-result-object v1

    .line 36
    :cond_1
    if-eqz v0, :cond_2

    .line 38
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/input/internal/n4;->c(I)J

    .line 41
    move-result-wide v2

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    invoke-static {p1, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 46
    move-result-wide v2

    .line 47
    :goto_1
    if-eqz v1, :cond_3

    .line 49
    sget-object p1, Landroidx/compose/foundation/text/input/internal/n7;->h:Landroidx/compose/foundation/text/input/internal/n7$a;

    .line 51
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/n7;->s()Landroidx/compose/foundation/text/input/internal/u4;

    .line 54
    move-result-object v0

    .line 55
    invoke-static {p1, v2, v3, v1, v0}, Landroidx/compose/foundation/text/input/internal/n7$a;->d(Landroidx/compose/foundation/text/input/internal/n7$a;JLandroidx/compose/foundation/text/input/internal/n4;Landroidx/compose/foundation/text/input/internal/u4;)J

    .line 58
    move-result-wide v0

    .line 59
    return-wide v0

    .line 60
    :cond_3
    return-wide v2
.end method

.method public final D(J)J
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->e:Landroidx/compose/runtime/d9;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroidx/compose/foundation/text/input/internal/n7$b;

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7$b;->e()Landroidx/compose/foundation/text/input/internal/n4;

    .line 17
    move-result-object v0

    .line 18
    move-object v5, v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v5, v1

    .line 21
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->f:Landroidx/compose/runtime/d9;

    .line 23
    if-eqz v0, :cond_1

    .line 25
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroidx/compose/foundation/text/input/internal/n7$b;

    .line 31
    if-eqz v0, :cond_1

    .line 33
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7$b;->e()Landroidx/compose/foundation/text/input/internal/n4;

    .line 36
    move-result-object v1

    .line 37
    :cond_1
    if-eqz v5, :cond_2

    .line 39
    sget-object v2, Landroidx/compose/foundation/text/input/internal/n7;->h:Landroidx/compose/foundation/text/input/internal/n7$a;

    .line 41
    const/4 v8, 0x0

    .line 42
    const/4 v6, 0x0

    .line 43
    const/4 v7, 0x4

    .line 44
    move-wide v3, p1

    .line 45
    invoke-static/range {v2 .. v8}, Landroidx/compose/foundation/text/input/internal/n7$a;->i(Landroidx/compose/foundation/text/input/internal/n7$a;JLandroidx/compose/foundation/text/input/internal/n4;Landroidx/compose/foundation/text/input/internal/u4;ILjava/lang/Object;)J

    .line 48
    move-result-wide p1

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    move-wide v3, p1

    .line 51
    :goto_1
    if-eqz v1, :cond_3

    .line 53
    sget-object v0, Landroidx/compose/foundation/text/input/internal/n7;->h:Landroidx/compose/foundation/text/input/internal/n7$a;

    .line 55
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/n7;->s()Landroidx/compose/foundation/text/input/internal/u4;

    .line 58
    move-result-object v2

    .line 59
    invoke-static {v0, p1, p2, v1, v2}, Landroidx/compose/foundation/text/input/internal/n7$a;->d(Landroidx/compose/foundation/text/input/internal/n7$a;JLandroidx/compose/foundation/text/input/internal/n4;Landroidx/compose/foundation/text/input/internal/u4;)J

    .line 62
    move-result-wide p1

    .line 63
    :cond_3
    return-wide p1
.end method

.method public final G(I)V
    .locals 2

    .prologue
    .line 1
    invoke-static {p1, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/text/input/internal/n7;->O(J)V

    .line 8
    return-void
.end method

.method public final H()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->s()Landroidx/compose/foundation/text/input/y;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/y;->f()V

    .line 10
    return-void
.end method

.method public final I(Ljava/lang/CharSequence;)V
    .locals 6
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->b:Landroidx/compose/foundation/text/input/c;

    .line 5
    sget-object v2, Landroidx/compose/foundation/text/input/internal/undo/c;->MergeIfPossible:Landroidx/compose/foundation/text/input/internal/undo/c;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 10
    move-result-object v3

    .line 11
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/p;->e()V

    .line 18
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/k;->r()I

    .line 25
    move-result v4

    .line 26
    const/4 v5, 0x0

    .line 27
    invoke-static {v3, v5, v4}, Landroidx/compose/foundation/text/input/l;->b(Landroidx/compose/foundation/text/input/k;II)V

    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v3, p1}, Landroidx/compose/foundation/text/input/k;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 37
    invoke-direct {p0, v3}, Landroidx/compose/foundation/text/input/internal/n7;->T(Landroidx/compose/foundation/text/input/k;)V

    .line 40
    const/4 p1, 0x1

    .line 41
    invoke-static {v0, v1, p1, v2}, Landroidx/compose/foundation/text/input/q;->a(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V

    .line 44
    invoke-static {v0, p1}, Landroidx/compose/foundation/text/input/q;->b(Landroidx/compose/foundation/text/input/q;Z)V

    .line 47
    return-void
.end method

.method public final J(Ljava/lang/CharSequence;ZLandroidx/compose/foundation/text/input/internal/undo/c;Z)V
    .locals 6
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/input/internal/undo/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->b:Landroidx/compose/foundation/text/input/c;

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/p;->e()V

    .line 16
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 19
    move-result-object v2

    .line 20
    if-eqz p2, :cond_0

    .line 22
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/k;->i()V

    .line 25
    :cond_0
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 28
    move-result-wide v3

    .line 29
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 32
    move-result p2

    .line 33
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 36
    move-result v5

    .line 37
    invoke-virtual {v2, p2, v5, p1}, Landroidx/compose/foundation/text/input/k;->C(IILjava/lang/CharSequence;)V

    .line 40
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 43
    move-result p2

    .line 44
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 47
    move-result p1

    .line 48
    add-int/2addr p1, p2

    .line 49
    const/4 p2, 0x2

    .line 50
    const/4 v3, 0x0

    .line 51
    const/4 v4, 0x0

    .line 52
    invoke-static {v2, p1, v4, p2, v3}, Landroidx/compose/foundation/text/input/l;->j(Landroidx/compose/foundation/text/input/k;IIILjava/lang/Object;)V

    .line 55
    invoke-direct {p0, v2}, Landroidx/compose/foundation/text/input/internal/n7;->T(Landroidx/compose/foundation/text/input/k;)V

    .line 58
    invoke-static {v0, v1, p4, p3}, Landroidx/compose/foundation/text/input/q;->a(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V

    .line 61
    const/4 p1, 0x1

    .line 62
    invoke-static {v0, p1}, Landroidx/compose/foundation/text/input/q;->b(Landroidx/compose/foundation/text/input/q;Z)V

    .line 65
    return-void
.end method

.method public final L(Ljava/lang/CharSequence;JLandroidx/compose/foundation/text/input/internal/undo/c;Z)V
    .locals 5
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/text/input/internal/undo/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->b:Landroidx/compose/foundation/text/input/c;

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/p;->e()V

    .line 16
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {p0, p2, p3}, Landroidx/compose/foundation/text/input/internal/n7;->A(J)J

    .line 23
    move-result-wide p2

    .line 24
    invoke-static {p2, p3}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 27
    move-result v3

    .line 28
    invoke-static {p2, p3}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 31
    move-result v4

    .line 32
    invoke-virtual {v2, v3, v4, p1}, Landroidx/compose/foundation/text/input/k;->C(IILjava/lang/CharSequence;)V

    .line 35
    invoke-static {p2, p3}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 38
    move-result p2

    .line 39
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 42
    move-result p1

    .line 43
    add-int/2addr p1, p2

    .line 44
    const/4 p2, 0x2

    .line 45
    const/4 p3, 0x0

    .line 46
    const/4 v3, 0x0

    .line 47
    invoke-static {v2, p1, v3, p2, p3}, Landroidx/compose/foundation/text/input/l;->j(Landroidx/compose/foundation/text/input/k;IIILjava/lang/Object;)V

    .line 50
    invoke-direct {p0, v2}, Landroidx/compose/foundation/text/input/internal/n7;->T(Landroidx/compose/foundation/text/input/k;)V

    .line 53
    invoke-static {v0, v1, p5, p4}, Landroidx/compose/foundation/text/input/q;->a(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V

    .line 56
    const/4 p1, 0x1

    .line 57
    invoke-static {v0, p1}, Landroidx/compose/foundation/text/input/q;->b(Landroidx/compose/foundation/text/input/q;Z)V

    .line 60
    return-void
.end method

.method public final N()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->b:Landroidx/compose/foundation/text/input/c;

    .line 5
    sget-object v2, Landroidx/compose/foundation/text/input/internal/undo/c;->MergeIfPossible:Landroidx/compose/foundation/text/input/internal/undo/c;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 10
    move-result-object v3

    .line 11
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/p;->e()V

    .line 18
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/k;->r()I

    .line 25
    move-result v4

    .line 26
    const/4 v5, 0x0

    .line 27
    invoke-static {v3, v5, v4}, Landroidx/compose/foundation/text/input/l;->i(Landroidx/compose/foundation/text/input/k;II)V

    .line 30
    const/4 v3, 0x1

    .line 31
    invoke-static {v0, v1, v3, v2}, Landroidx/compose/foundation/text/input/q;->a(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V

    .line 34
    invoke-static {v0, v3}, Landroidx/compose/foundation/text/input/q;->b(Landroidx/compose/foundation/text/input/q;Z)V

    .line 37
    return-void
.end method

.method public final O(J)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/n7;->A(J)J

    .line 4
    move-result-wide p1

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/n7;->P(J)V

    .line 8
    return-void
.end method

.method public final P(J)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->b:Landroidx/compose/foundation/text/input/c;

    .line 5
    sget-object v2, Landroidx/compose/foundation/text/input/internal/undo/c;->MergeIfPossible:Landroidx/compose/foundation/text/input/internal/undo/c;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 10
    move-result-object v3

    .line 11
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/p;->e()V

    .line 18
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 21
    move-result-object v3

    .line 22
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 25
    move-result v4

    .line 26
    const-wide v5, 0xffffffffL

    .line 31
    and-long/2addr p1, v5

    .line 32
    long-to-int p1, p1

    .line 33
    invoke-static {v3, v4, p1}, Landroidx/compose/foundation/text/input/l;->i(Landroidx/compose/foundation/text/input/k;II)V

    .line 36
    const/4 p1, 0x1

    .line 37
    invoke-static {v0, v1, p1, v2}, Landroidx/compose/foundation/text/input/q;->a(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V

    .line 40
    invoke-static {v0, p1}, Landroidx/compose/foundation/text/input/q;->b(Landroidx/compose/foundation/text/input/q;Z)V

    .line 43
    return-void
.end method

.method public final Q(Landroidx/compose/foundation/text/input/internal/u4;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/text/input/internal/u4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->g:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final R()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->s()Landroidx/compose/foundation/text/input/y;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/y;->g()V

    .line 10
    return-void
.end method

.method public final S(Landroidx/compose/foundation/text/input/c;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/input/c;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/n7;->b:Landroidx/compose/foundation/text/input/c;

    .line 3
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, Landroidx/compose/foundation/text/input/internal/n7;

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_1

    .line 10
    return v1

    .line 11
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 13
    check-cast p1, Landroidx/compose/foundation/text/input/internal/n7;

    .line 15
    iget-object v2, p1, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 17
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_2

    .line 23
    return v1

    .line 24
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->c:Landroidx/compose/foundation/text/input/internal/s;

    .line 26
    iget-object v2, p1, Landroidx/compose/foundation/text/input/internal/n7;->c:Landroidx/compose/foundation/text/input/internal/s;

    .line 28
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_3

    .line 34
    return v1

    .line 35
    :cond_3
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->d:Landroidx/compose/foundation/text/input/h;

    .line 37
    iget-object p1, p1, Landroidx/compose/foundation/text/input/internal/n7;->d:Landroidx/compose/foundation/text/input/h;

    .line 39
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    move-result p1

    .line 43
    return p1
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->c:Landroidx/compose/foundation/text/input/internal/s;

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 17
    move-result v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v1, v2

    .line 20
    :goto_0
    add-int/2addr v0, v1

    .line 21
    mul-int/lit8 v0, v0, 0x1f

    .line 23
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->d:Landroidx/compose/foundation/text/input/h;

    .line 25
    if-eqz v1, :cond_1

    .line 27
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 30
    move-result v2

    .line 31
    :cond_1
    add-int/2addr v0, v2

    .line 32
    return v0
.end method

.method public final k()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->b:Landroidx/compose/foundation/text/input/c;

    .line 5
    sget-object v2, Landroidx/compose/foundation/text/input/internal/undo/c;->MergeIfPossible:Landroidx/compose/foundation/text/input/internal/undo/c;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 10
    move-result-object v3

    .line 11
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/p;->e()V

    .line 18
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 25
    move-result-wide v4

    .line 26
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 29
    move-result v4

    .line 30
    const/4 v5, 0x2

    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v7, 0x0

    .line 33
    invoke-static {v3, v4, v7, v5, v6}, Landroidx/compose/foundation/text/input/l;->j(Landroidx/compose/foundation/text/input/k;IIILjava/lang/Object;)V

    .line 36
    const/4 v3, 0x1

    .line 37
    invoke-static {v0, v1, v3, v2}, Landroidx/compose/foundation/text/input/q;->a(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V

    .line 40
    invoke-static {v0, v3}, Landroidx/compose/foundation/text/input/q;->b(Landroidx/compose/foundation/text/input/q;Z)V

    .line 43
    return-void
.end method

.method public final l()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->b:Landroidx/compose/foundation/text/input/c;

    .line 5
    sget-object v2, Landroidx/compose/foundation/text/input/internal/undo/c;->MergeIfPossible:Landroidx/compose/foundation/text/input/internal/undo/c;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 10
    move-result-object v3

    .line 11
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/p;->e()V

    .line 18
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 25
    move-result-wide v4

    .line 26
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 29
    move-result v4

    .line 30
    const/4 v5, 0x2

    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v7, 0x0

    .line 33
    invoke-static {v3, v4, v7, v5, v6}, Landroidx/compose/foundation/text/input/l;->j(Landroidx/compose/foundation/text/input/k;IIILjava/lang/Object;)V

    .line 36
    const/4 v3, 0x1

    .line 37
    invoke-static {v0, v1, v3, v2}, Landroidx/compose/foundation/text/input/q;->a(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V

    .line 40
    invoke-static {v0, v3}, Landroidx/compose/foundation/text/input/q;->b(Landroidx/compose/foundation/text/input/q;Z)V

    .line 43
    return-void
.end method

.method public final m(Landroidx/compose/foundation/text/input/q$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .param p1    # Landroidx/compose/foundation/text/input/q$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/q$a;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/compose/foundation/text/input/internal/n7$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/compose/foundation/text/input/internal/n7$c;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/text/input/internal/n7$c;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/text/input/internal/n7$c;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/text/input/internal/n7$c;

    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/compose/foundation/text/input/internal/n7$c;-><init>(Landroidx/compose/foundation/text/input/internal/n7;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/compose/foundation/text/input/internal/n7$c;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/text/input/internal/n7$c;->d:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-eq v2, v3, :cond_1

    .line 36
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 38
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 40
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    throw p1

    .line 44
    :cond_1
    iget-object p1, v0, Landroidx/compose/foundation/text/input/internal/n7$c;->a:Ljava/lang/Object;

    .line 46
    check-cast p1, Landroidx/compose/foundation/text/input/q$a;

    .line 48
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 55
    iget-object p2, p0, Landroidx/compose/foundation/text/input/internal/n7;->d:Landroidx/compose/foundation/text/input/h;

    .line 57
    if-eqz p2, :cond_3

    .line 59
    new-instance p2, Landroidx/compose/foundation/text/input/internal/k7;

    .line 61
    invoke-direct {p2, p1, p0}, Landroidx/compose/foundation/text/input/internal/k7;-><init>(Landroidx/compose/foundation/text/input/q$a;Landroidx/compose/foundation/text/input/internal/n7;)V

    .line 64
    move-object p1, p2

    .line 65
    :cond_3
    iput-object p1, v0, Landroidx/compose/foundation/text/input/internal/n7$c;->a:Ljava/lang/Object;

    .line 67
    iput v3, v0, Landroidx/compose/foundation/text/input/internal/n7$c;->d:I

    .line 69
    new-instance p2, Lkotlinx/coroutines/p;

    .line 71
    invoke-static {v0}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->e(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 74
    move-result-object v0

    .line 75
    invoke-direct {p2, v0, v3}, Lkotlinx/coroutines/p;-><init>(Lkotlin/coroutines/Continuation;I)V

    .line 78
    invoke-virtual {p2}, Lkotlinx/coroutines/p;->j0()V

    .line 81
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 83
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/input/q;->d(Landroidx/compose/foundation/text/input/q$a;)V

    .line 86
    new-instance v0, Landroidx/compose/foundation/text/input/internal/n7$d;

    .line 88
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/text/input/internal/n7$d;-><init>(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/q$a;)V

    .line 91
    invoke-interface {p2, v0}, Lkotlinx/coroutines/n;->Y(Lkotlin/jvm/functions/Function1;)V

    .line 94
    invoke-virtual {p2}, Lkotlinx/coroutines/p;->x()Ljava/lang/Object;

    .line 97
    move-result-object p1

    .line 98
    if-ne p1, v1, :cond_4

    .line 100
    return-object v1

    .line 101
    :cond_4
    :goto_1
    new-instance p1, Lkotlin/KotlinNothingValueException;

    .line 103
    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 106
    throw p1
.end method

.method public final o()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->b:Landroidx/compose/foundation/text/input/c;

    .line 5
    sget-object v2, Landroidx/compose/foundation/text/input/internal/undo/c;->NeverMerge:Landroidx/compose/foundation/text/input/internal/undo/c;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 10
    move-result-object v3

    .line 11
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/p;->e()V

    .line 18
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 25
    move-result-wide v4

    .line 26
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 29
    move-result v4

    .line 30
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 33
    move-result-wide v5

    .line 34
    invoke-static {v5, v6}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 37
    move-result v5

    .line 38
    invoke-static {v3, v4, v5}, Landroidx/compose/foundation/text/input/l;->b(Landroidx/compose/foundation/text/input/k;II)V

    .line 41
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/k;->w()J

    .line 44
    move-result-wide v4

    .line 45
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 48
    move-result v4

    .line 49
    const/4 v5, 0x2

    .line 50
    const/4 v6, 0x0

    .line 51
    const/4 v7, 0x0

    .line 52
    invoke-static {v3, v4, v7, v5, v6}, Landroidx/compose/foundation/text/input/l;->j(Landroidx/compose/foundation/text/input/k;IIILjava/lang/Object;)V

    .line 55
    invoke-direct {p0, v3}, Landroidx/compose/foundation/text/input/internal/n7;->T(Landroidx/compose/foundation/text/input/k;)V

    .line 58
    const/4 v3, 0x1

    .line 59
    invoke-static {v0, v1, v3, v2}, Landroidx/compose/foundation/text/input/q;->a(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V

    .line 62
    invoke-static {v0, v3}, Landroidx/compose/foundation/text/input/q;->b(Landroidx/compose/foundation/text/input/q;Z)V

    .line 65
    return-void
.end method

.method public final p(ZLkotlin/jvm/functions/Function1;)V
    .locals 4
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/input/k;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->b:Landroidx/compose/foundation/text/input/c;

    .line 5
    sget-object v2, Landroidx/compose/foundation/text/input/internal/undo/c;->MergeIfPossible:Landroidx/compose/foundation/text/input/internal/undo/c;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 10
    move-result-object v3

    .line 11
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/p;->e()V

    .line 18
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 21
    move-result-object v3

    .line 22
    invoke-interface {p2, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    invoke-direct {p0, v3}, Landroidx/compose/foundation/text/input/internal/n7;->T(Landroidx/compose/foundation/text/input/k;)V

    .line 28
    invoke-static {v0, v1, p1, v2}, Landroidx/compose/foundation/text/input/q;->a(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V

    .line 31
    const/4 p1, 0x1

    .line 32
    invoke-static {v0, p1}, Landroidx/compose/foundation/text/input/q;->b(Landroidx/compose/foundation/text/input/q;Z)V

    .line 35
    return-void
.end method

.method public final r()Landroidx/compose/foundation/text/input/m;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->e:Landroidx/compose/runtime/d9;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/compose/foundation/text/input/internal/n7$b;

    .line 11
    if-eqz v0, :cond_1

    .line 13
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7$b;->f()Landroidx/compose/foundation/text/input/m;

    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object v0

    .line 21
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 23
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->v()Landroidx/compose/foundation/text/input/m;

    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method public final s()Landroidx/compose/foundation/text/input/internal/u4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->g:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/text/input/internal/u4;

    .line 9
    return-object v0
.end method

.method public final t()Landroidx/compose/ui/text/t4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->m()Landroidx/compose/ui/text/t4;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "TransformedTextFieldState(textFieldState="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", outputTransformation="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->d:Landroidx/compose/foundation/text/input/h;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", outputTransformedText="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->e:Landroidx/compose/runtime/d9;

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ", codepointTransformation="

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->c:Landroidx/compose/foundation/text/input/internal/s;

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    const-string v1, ", codepointTransformedText="

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->f:Landroidx/compose/runtime/d9;

    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 53
    const-string v1, ", outputText=\""

    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/n7;->r()Landroidx/compose/foundation/text/input/m;

    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    const-string v1, "\", visualText=\""

    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 77
    const-string v1, "\")"

    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    move-result-object v0

    .line 86
    return-object v0
.end method

.method public final u()Landroidx/compose/foundation/text/input/m;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->v()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final v()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->u()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final w()Landroidx/compose/foundation/text/input/m;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->f:Landroidx/compose/runtime/d9;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/compose/foundation/text/input/internal/n7$b;

    .line 11
    if-eqz v0, :cond_1

    .line 13
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7$b;->f()Landroidx/compose/foundation/text/input/m;

    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object v0

    .line 21
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/n7;->r()Landroidx/compose/foundation/text/input/m;

    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method public final x(IJ)V
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0, p2, p3}, Landroidx/compose/foundation/text/input/internal/n7;->A(J)J

    .line 4
    move-result-wide p2

    .line 5
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->a:Landroidx/compose/foundation/text/input/q;

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/n7;->b:Landroidx/compose/foundation/text/input/c;

    .line 9
    sget-object v2, Landroidx/compose/foundation/text/input/internal/undo/c;->MergeIfPossible:Landroidx/compose/foundation/text/input/internal/undo/c;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/p;->e()V

    .line 22
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 25
    move-result-object v3

    .line 26
    invoke-static {p2, p3}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 29
    move-result v4

    .line 30
    const-wide v5, 0xffffffffL

    .line 35
    and-long/2addr p2, v5

    .line 36
    long-to-int p2, p2

    .line 37
    invoke-virtual {v3, p1, v4, p2}, Landroidx/compose/foundation/text/input/k;->M(III)V

    .line 40
    const/4 p1, 0x1

    .line 41
    invoke-static {v0, v1, p1, v2}, Landroidx/compose/foundation/text/input/q;->a(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;ZLandroidx/compose/foundation/text/input/internal/undo/c;)V

    .line 44
    invoke-static {v0, p1}, Landroidx/compose/foundation/text/input/q;->b(Landroidx/compose/foundation/text/input/q;Z)V

    .line 47
    return-void
.end method

.method public final y()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->d:Landroidx/compose/foundation/text/input/h;

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->c:Landroidx/compose/foundation/text/input/internal/s;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0

    .line 12
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 13
    return v0
.end method

.method public final z(I)J
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/n7;->e:Landroidx/compose/runtime/d9;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroidx/compose/foundation/text/input/internal/n7$b;

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7$b;->e()Landroidx/compose/foundation/text/input/internal/n4;

    .line 17
    move-result-object v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v0, v1

    .line 20
    :goto_0
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/n7;->f:Landroidx/compose/runtime/d9;

    .line 22
    if-eqz v2, :cond_1

    .line 24
    invoke-interface {v2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Landroidx/compose/foundation/text/input/internal/n7$b;

    .line 30
    if-eqz v2, :cond_1

    .line 32
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/n7$b;->e()Landroidx/compose/foundation/text/input/internal/n4;

    .line 35
    move-result-object v1

    .line 36
    :cond_1
    if-eqz v1, :cond_2

    .line 38
    invoke-virtual {v1, p1}, Landroidx/compose/foundation/text/input/internal/n4;->b(I)J

    .line 41
    move-result-wide v1

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    invoke-static {p1, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 46
    move-result-wide v1

    .line 47
    :goto_1
    if-eqz v0, :cond_3

    .line 49
    sget-object p1, Landroidx/compose/foundation/text/input/internal/n7;->h:Landroidx/compose/foundation/text/input/internal/n7$a;

    .line 51
    invoke-static {p1, v1, v2, v0}, Landroidx/compose/foundation/text/input/internal/n7$a;->c(Landroidx/compose/foundation/text/input/internal/n7$a;JLandroidx/compose/foundation/text/input/internal/n4;)J

    .line 54
    move-result-wide v0

    .line 55
    return-wide v0

    .line 56
    :cond_3
    return-wide v1
.end method
