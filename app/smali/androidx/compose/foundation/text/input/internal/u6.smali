.class public final Landroidx/compose/foundation/text/input/internal/u6;
.super Ljava/lang/Object;
.source "TextFieldLayoutStateCache.kt"

# interfaces
.implements Landroidx/compose/runtime/d9;
.implements Landroidx/compose/runtime/snapshots/c1;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/input/internal/u6$a;,
        Landroidx/compose/foundation/text/input/internal/u6$b;,
        Landroidx/compose/foundation/text/input/internal/u6$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/compose/runtime/d9<",
        "Landroidx/compose/ui/text/m4;",
        ">;",
        "Landroidx/compose/runtime/snapshots/c1;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextFieldLayoutStateCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldLayoutStateCache.kt\nandroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 5 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,526:1\n251#1,4:539\n256#1:548\n85#2:527\n117#2,2:528\n85#2:530\n117#2,2:531\n72#3,5:533\n2529#4:538\n2405#4:543\n1941#4:544\n2406#4:546\n2405#4:549\n1941#4:550\n2406#4:552\n33#5:545\n33#5:551\n1#6:547\n1#6:553\n1#6:554\n*S KotlinDebug\n*F\n+ 1 TextFieldLayoutStateCache.kt\nandroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache\n*L\n228#1:539,4\n228#1:548\n70#1:527\n70#1:528,2\n72#1:530\n72#1:531,2\n146#1:533,5\n164#1:538\n228#1:543\n228#1:544\n228#1:546\n254#1:549\n254#1:550\n254#1:552\n228#1:545\n254#1:551\n228#1:547\n254#1:553\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u001f\u0008\u0001\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003:\u0003>6DB\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ)\u0010\u0011\u001a\u00020\u000e2\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u000c\u00a2\u0006\u0002\u0008\u000fH\u0082\u0008\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015JA\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0018\u0010\u001c\u001a\u0014\u0012\u000e\u0012\u000c\u0012\u0004\u0012\u00020\u001a0\u0019j\u0002`\u001b\u0018\u00010\u00182\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ5\u0010(\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010\'\u001a\u00020&\u00a2\u0006\u0004\u0008(\u0010)J-\u00102\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200\u00a2\u0006\u0004\u00082\u00103J\u0017\u00106\u001a\u00020\u000e2\u0006\u00105\u001a\u000204H\u0016\u00a2\u0006\u0004\u00086\u00107J\'\u0010;\u001a\u0002042\u0006\u00108\u001a\u0002042\u0006\u00109\u001a\u0002042\u0006\u0010:\u001a\u000204H\u0016\u00a2\u0006\u0004\u0008;\u0010<R/\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010=\u001a\u0004\u0018\u00010\u00068B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008>\u0010?\u001a\u0004\u0008@\u0010A\"\u0004\u0008B\u0010CR/\u0010\t\u001a\u0004\u0018\u00010\u00082\u0008\u0010=\u001a\u0004\u0018\u00010\u00088B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008D\u0010?\u001a\u0004\u0008E\u0010F\"\u0004\u0008G\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00086\u0010IR\u0016\u0010M\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008K\u0010LR\u0016\u00105\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008N\u0010OR\u0014\u0010R\u001a\u0002048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008P\u0010Q\u00a8\u0006S"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/u6;",
        "Landroidx/compose/runtime/d9;",
        "Landroidx/compose/ui/text/m4;",
        "Landroidx/compose/runtime/snapshots/c1;",
        "<init>",
        "()V",
        "Landroidx/compose/foundation/text/input/internal/u6$c;",
        "nonMeasureInputs",
        "Landroidx/compose/foundation/text/input/internal/u6$b;",
        "measureInputs",
        "Z",
        "(Landroidx/compose/foundation/text/input/internal/u6$c;Landroidx/compose/foundation/text/input/internal/u6$b;)Landroidx/compose/ui/text/m4;",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/text/input/internal/u6$a;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "f0",
        "(Lkotlin/jvm/functions/Function1;)V",
        "Landroidx/compose/ui/text/o4;",
        "c0",
        "(Landroidx/compose/foundation/text/input/internal/u6$b;)Landroidx/compose/ui/text/o4;",
        "Landroidx/compose/foundation/text/input/m;",
        "visualText",
        "",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/f$a;",
        "Landroidx/compose/foundation/text/input/PlacedAnnotation;",
        "annotations",
        "Q",
        "(Landroidx/compose/foundation/text/input/m;Ljava/util/List;Landroidx/compose/foundation/text/input/internal/u6$c;Landroidx/compose/foundation/text/input/internal/u6$b;)Landroidx/compose/ui/text/m4;",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "textFieldState",
        "Landroidx/compose/ui/text/v4;",
        "textStyle",
        "",
        "singleLine",
        "softWrap",
        "Landroidx/compose/foundation/text/m5;",
        "keyboardOptions",
        "g0",
        "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZZLandroidx/compose/foundation/text/m5;)V",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "b0",
        "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/y$b;J)Landroidx/compose/ui/text/m4;",
        "Landroidx/compose/runtime/snapshots/e1;",
        "value",
        "c",
        "(Landroidx/compose/runtime/snapshots/e1;)V",
        "previous",
        "current",
        "applied",
        "z",
        "(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/e1;)Landroidx/compose/runtime/snapshots/e1;",
        "<set-?>",
        "a",
        "Landroidx/compose/runtime/e5;",
        "Y",
        "()Landroidx/compose/foundation/text/input/internal/u6$c;",
        "e0",
        "(Landroidx/compose/foundation/text/input/internal/u6$c;)V",
        "b",
        "X",
        "()Landroidx/compose/foundation/text/input/internal/u6$b;",
        "d0",
        "(Landroidx/compose/foundation/text/input/internal/u6$b;)V",
        "Landroidx/compose/ui/text/o4;",
        "textMeasurer",
        "d",
        "Landroidx/compose/foundation/text/input/internal/u6$a;",
        "record",
        "a0",
        "()Landroidx/compose/ui/text/m4;",
        "M",
        "()Landroidx/compose/runtime/snapshots/e1;",
        "firstStateRecord",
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
        "SMAP\nTextFieldLayoutStateCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldLayoutStateCache.kt\nandroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 5 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,526:1\n251#1,4:539\n256#1:548\n85#2:527\n117#2,2:528\n85#2:530\n117#2,2:531\n72#3,5:533\n2529#4:538\n2405#4:543\n1941#4:544\n2406#4:546\n2405#4:549\n1941#4:550\n2406#4:552\n33#5:545\n33#5:551\n1#6:547\n1#6:553\n1#6:554\n*S KotlinDebug\n*F\n+ 1 TextFieldLayoutStateCache.kt\nandroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache\n*L\n228#1:539,4\n228#1:548\n70#1:527\n70#1:528,2\n72#1:530\n72#1:531,2\n146#1:533,5\n164#1:538\n228#1:543\n228#1:544\n228#1:546\n254#1:549\n254#1:550\n254#1:552\n228#1:545\n254#1:551\n228#1:547\n254#1:553\n*E\n"
    }
.end annotation


# static fields
.field public static final e:I


# instance fields
.field private final a:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Landroidx/compose/ui/text/o4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:Landroidx/compose/foundation/text/input/internal/u6$a;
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

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Landroidx/compose/foundation/text/input/internal/u6$c;->f:Landroidx/compose/foundation/text/input/internal/u6$c$b;

    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/u6$c;->a()Landroidx/compose/runtime/r8;

    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {v1, v0}, Landroidx/compose/runtime/t8;->k(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/e5;

    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/u6;->a:Landroidx/compose/runtime/e5;

    .line 20
    sget-object v0, Landroidx/compose/foundation/text/input/internal/u6$b;->g:Landroidx/compose/foundation/text/input/internal/u6$b$b;

    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/u6$b;->a()Landroidx/compose/runtime/r8;

    .line 28
    move-result-object v0

    .line 29
    invoke-static {v1, v0}, Landroidx/compose/runtime/t8;->k(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/e5;

    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/u6;->b:Landroidx/compose/runtime/e5;

    .line 35
    new-instance v0, Landroidx/compose/foundation/text/input/internal/u6$a;

    .line 37
    invoke-direct {v0}, Landroidx/compose/foundation/text/input/internal/u6$a;-><init>()V

    .line 40
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/u6;->d:Landroidx/compose/foundation/text/input/internal/u6$a;

    .line 42
    return-void
.end method

.method private final Q(Landroidx/compose/foundation/text/input/m;Ljava/util/List;Landroidx/compose/foundation/text/input/internal/u6$c;Landroidx/compose/foundation/text/input/internal/u6$b;)Landroidx/compose/ui/text/m4;
    .locals 36
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/m;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;",
            "Landroidx/compose/foundation/text/input/internal/u6$c;",
            "Landroidx/compose/foundation/text/input/internal/u6$b;",
            ")",
            "Landroidx/compose/ui/text/m4;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p4

    .line 5
    invoke-direct {v0, v1}, Landroidx/compose/foundation/text/input/internal/u6;->c0(Landroidx/compose/foundation/text/input/internal/u6$b;)Landroidx/compose/ui/text/o4;

    .line 8
    move-result-object v2

    .line 9
    invoke-virtual/range {p3 .. p3}, Landroidx/compose/foundation/text/input/internal/u6$c;->f()Z

    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_2

    .line 15
    invoke-virtual/range {p3 .. p3}, Landroidx/compose/foundation/text/input/internal/u6$c;->e()Landroidx/compose/ui/text/v4;

    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {v3}, Landroidx/compose/ui/text/v4;->K()La1/e;

    .line 22
    move-result-object v3

    .line 23
    if-eqz v3, :cond_0

    .line 25
    const/4 v4, 0x0

    .line 26
    invoke-virtual {v3, v4}, La1/e;->i(I)La1/d;

    .line 29
    move-result-object v3

    .line 30
    if-nez v3, :cond_1

    .line 32
    :cond_0
    sget-object v3, La1/d;->b:La1/d$a;

    .line 34
    invoke-virtual {v3}, La1/d$a;->a()La1/d;

    .line 37
    move-result-object v3

    .line 38
    :cond_1
    invoke-static {v3}, Landroidx/compose/foundation/text/input/internal/w6;->a(La1/d;)I

    .line 41
    move-result v25

    .line 42
    invoke-virtual/range {p3 .. p3}, Landroidx/compose/foundation/text/input/internal/u6$c;->e()Landroidx/compose/ui/text/v4;

    .line 45
    move-result-object v3

    .line 46
    new-instance v4, Landroidx/compose/ui/text/v4;

    .line 48
    const v34, 0xfeffff

    .line 51
    const/16 v35, 0x0

    .line 53
    const-wide/16 v5, 0x0

    .line 55
    const-wide/16 v7, 0x0

    .line 57
    const/4 v9, 0x0

    .line 58
    const/4 v10, 0x0

    .line 59
    const/4 v11, 0x0

    .line 60
    const/4 v12, 0x0

    .line 61
    const/4 v13, 0x0

    .line 62
    const-wide/16 v14, 0x0

    .line 64
    const/16 v16, 0x0

    .line 66
    const/16 v17, 0x0

    .line 68
    const/16 v18, 0x0

    .line 70
    const-wide/16 v19, 0x0

    .line 72
    const/16 v21, 0x0

    .line 74
    const/16 v22, 0x0

    .line 76
    const/16 v23, 0x0

    .line 78
    const/16 v24, 0x0

    .line 80
    const-wide/16 v26, 0x0

    .line 82
    const/16 v28, 0x0

    .line 84
    const/16 v29, 0x0

    .line 86
    const/16 v30, 0x0

    .line 88
    const/16 v31, 0x0

    .line 90
    const/16 v32, 0x0

    .line 92
    const/16 v33, 0x0

    .line 94
    invoke-direct/range {v4 .. v35}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 97
    invoke-virtual {v3, v4}, Landroidx/compose/ui/text/v4;->e0(Landroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/v4;

    .line 100
    move-result-object v3

    .line 101
    :goto_0
    move-object v1, v2

    .line 102
    goto :goto_1

    .line 103
    :cond_2
    invoke-virtual/range {p3 .. p3}, Landroidx/compose/foundation/text/input/internal/u6$c;->e()Landroidx/compose/ui/text/v4;

    .line 106
    move-result-object v3

    .line 107
    goto :goto_0

    .line 108
    :goto_1
    new-instance v2, Landroidx/compose/ui/text/f;

    .line 110
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/foundation/text/input/m;->toString()Ljava/lang/String;

    .line 113
    move-result-object v4

    .line 114
    if-nez p2, :cond_3

    .line 116
    sget-object v5, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 118
    goto :goto_2

    .line 119
    :cond_3
    move-object/from16 v5, p2

    .line 121
    :goto_2
    invoke-direct {v2, v4, v5}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 124
    invoke-virtual/range {p3 .. p3}, Landroidx/compose/foundation/text/input/internal/u6$c;->c()Z

    .line 127
    move-result v5

    .line 128
    invoke-virtual/range {p3 .. p3}, Landroidx/compose/foundation/text/input/internal/u6$c;->b()Z

    .line 131
    move-result v4

    .line 132
    if-eqz v4, :cond_4

    .line 134
    const/4 v4, 0x1

    .line 135
    :goto_3
    move v6, v4

    .line 136
    goto :goto_4

    .line 137
    :cond_4
    const v4, 0x7fffffff

    .line 140
    goto :goto_3

    .line 141
    :goto_4
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/foundation/text/input/internal/u6$b;->b()J

    .line 144
    move-result-wide v8

    .line 145
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/foundation/text/input/internal/u6$b;->g()Landroidx/compose/ui/unit/x;

    .line 148
    move-result-object v10

    .line 149
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/foundation/text/input/internal/u6$b;->c()Landroidx/compose/ui/unit/e;

    .line 152
    move-result-object v11

    .line 153
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/foundation/text/input/internal/u6$b;->e()Landroidx/compose/ui/text/font/y$b;

    .line 156
    move-result-object v12

    .line 157
    const/16 v14, 0x424

    .line 159
    const/4 v15, 0x0

    .line 160
    const/4 v4, 0x0

    .line 161
    const/4 v7, 0x0

    .line 162
    const/4 v13, 0x0

    .line 163
    invoke-static/range {v1 .. v15}, Landroidx/compose/ui/text/o4;->d(Landroidx/compose/ui/text/o4;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;IZILjava/util/List;JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;ZILjava/lang/Object;)Landroidx/compose/ui/text/m4;

    .line 166
    move-result-object v1

    .line 167
    return-object v1
.end method

.method private final X()Landroidx/compose/foundation/text/input/internal/u6$b;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/u6;->b:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/text/input/internal/u6$b;

    .line 9
    return-object v0
.end method

.method private final Y()Landroidx/compose/foundation/text/input/internal/u6$c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/u6;->a:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/text/input/internal/u6$c;

    .line 9
    return-object v0
.end method

.method private final Z(Landroidx/compose/foundation/text/input/internal/u6$c;Landroidx/compose/foundation/text/input/internal/u6$b;)Landroidx/compose/ui/text/m4;
    .locals 20

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/foundation/text/input/internal/u6$c;->d()Landroidx/compose/foundation/text/input/internal/n7;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->c()Ljava/util/List;

    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->g()Ljava/util/List;

    .line 18
    move-result-object v3

    .line 19
    invoke-static {v2, v3}, Landroidx/compose/foundation/text/input/internal/v6;->a(Ljava/util/List;Ljava/util/List;)Ljava/util/List;

    .line 22
    move-result-object v2

    .line 23
    iget-object v3, v1, Landroidx/compose/foundation/text/input/internal/u6;->d:Landroidx/compose/foundation/text/input/internal/u6$a;

    .line 25
    invoke-static {v3}, Landroidx/compose/runtime/snapshots/a0;->J(Landroidx/compose/runtime/snapshots/e1;)Landroidx/compose/runtime/snapshots/e1;

    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Landroidx/compose/foundation/text/input/internal/u6$a;

    .line 31
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/u6$a;->r()Landroidx/compose/ui/text/m4;

    .line 34
    move-result-object v4

    .line 35
    if-eqz v4, :cond_3

    .line 37
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/u6$a;->v()Ljava/lang/CharSequence;

    .line 40
    move-result-object v5

    .line 41
    if-eqz v5, :cond_3

    .line 43
    invoke-static {v5, v0}, Lkotlin/text/StringsKt;->O1(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 46
    move-result v5

    .line 47
    const/4 v6, 0x1

    .line 48
    if-ne v5, v6, :cond_3

    .line 50
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/u6$a;->k()Ljava/util/List;

    .line 53
    move-result-object v5

    .line 54
    invoke-static {v5, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_3

    .line 60
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/u6$a;->l()Landroidx/compose/ui/text/t4;

    .line 63
    move-result-object v5

    .line 64
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->d()Landroidx/compose/ui/text/t4;

    .line 67
    move-result-object v6

    .line 68
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    move-result v5

    .line 72
    if-eqz v5, :cond_3

    .line 74
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/u6$a;->s()Z

    .line 77
    move-result v5

    .line 78
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/foundation/text/input/internal/u6$c;->b()Z

    .line 81
    move-result v6

    .line 82
    if-ne v5, v6, :cond_3

    .line 84
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/u6$a;->t()Z

    .line 87
    move-result v5

    .line 88
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/foundation/text/input/internal/u6$c;->c()Z

    .line 91
    move-result v6

    .line 92
    if-ne v5, v6, :cond_3

    .line 94
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/u6$a;->q()Landroidx/compose/ui/unit/x;

    .line 97
    move-result-object v5

    .line 98
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/foundation/text/input/internal/u6$b;->g()Landroidx/compose/ui/unit/x;

    .line 101
    move-result-object v6

    .line 102
    if-ne v5, v6, :cond_3

    .line 104
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/u6$a;->n()F

    .line 107
    move-result v5

    .line 108
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/foundation/text/input/internal/u6$b;->c()Landroidx/compose/ui/unit/e;

    .line 111
    move-result-object v6

    .line 112
    invoke-interface {v6}, Landroidx/compose/ui/unit/e;->a()F

    .line 115
    move-result v6

    .line 116
    cmpg-float v5, v5, v6

    .line 118
    if-nez v5, :cond_3

    .line 120
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/u6$a;->p()F

    .line 123
    move-result v5

    .line 124
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/foundation/text/input/internal/u6$b;->c()Landroidx/compose/ui/unit/e;

    .line 127
    move-result-object v6

    .line 128
    invoke-interface {v6}, Landroidx/compose/ui/unit/o;->s0()F

    .line 131
    move-result v6

    .line 132
    cmpg-float v5, v5, v6

    .line 134
    if-nez v5, :cond_3

    .line 136
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/u6$a;->m()J

    .line 139
    move-result-wide v5

    .line 140
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/foundation/text/input/internal/u6$b;->b()J

    .line 143
    move-result-wide v7

    .line 144
    invoke-static {v5, v6, v7, v8}, Landroidx/compose/ui/unit/c;->g(JJ)Z

    .line 147
    move-result v5

    .line 148
    if-eqz v5, :cond_3

    .line 150
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/u6$a;->o()Landroidx/compose/ui/text/font/y$b;

    .line 153
    move-result-object v5

    .line 154
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/foundation/text/input/internal/u6$b;->e()Landroidx/compose/ui/text/font/y$b;

    .line 157
    move-result-object v6

    .line 158
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 161
    move-result v5

    .line 162
    if-eqz v5, :cond_3

    .line 164
    invoke-virtual {v4}, Landroidx/compose/ui/text/m4;->x()Landroidx/compose/ui/text/g0;

    .line 167
    move-result-object v5

    .line 168
    invoke-virtual {v5}, Landroidx/compose/ui/text/g0;->m()Landroidx/compose/ui/text/j0;

    .line 171
    move-result-object v5

    .line 172
    invoke-virtual {v5}, Landroidx/compose/ui/text/j0;->a()Z

    .line 175
    move-result v5

    .line 176
    if-nez v5, :cond_3

    .line 178
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/u6$a;->u()Landroidx/compose/ui/text/v4;

    .line 181
    move-result-object v5

    .line 182
    const/4 v6, 0x0

    .line 183
    if-eqz v5, :cond_0

    .line 185
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/foundation/text/input/internal/u6$c;->e()Landroidx/compose/ui/text/v4;

    .line 188
    move-result-object v7

    .line 189
    invoke-virtual {v5, v7}, Landroidx/compose/ui/text/v4;->a0(Landroidx/compose/ui/text/v4;)Z

    .line 192
    move-result v5

    .line 193
    goto :goto_0

    .line 194
    :cond_0
    move v5, v6

    .line 195
    :goto_0
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/u6$a;->u()Landroidx/compose/ui/text/v4;

    .line 198
    move-result-object v3

    .line 199
    if-eqz v3, :cond_1

    .line 201
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/foundation/text/input/internal/u6$c;->e()Landroidx/compose/ui/text/v4;

    .line 204
    move-result-object v6

    .line 205
    invoke-virtual {v3, v6}, Landroidx/compose/ui/text/v4;->Z(Landroidx/compose/ui/text/v4;)Z

    .line 208
    move-result v6

    .line 209
    :cond_1
    if-eqz v5, :cond_2

    .line 211
    if-eqz v6, :cond_2

    .line 213
    return-object v4

    .line 214
    :cond_2
    if-eqz v5, :cond_3

    .line 216
    new-instance v5, Landroidx/compose/ui/text/l4;

    .line 218
    invoke-virtual {v4}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 221
    move-result-object v0

    .line 222
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->n()Landroidx/compose/ui/text/f;

    .line 225
    move-result-object v8

    .line 226
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/foundation/text/input/internal/u6$c;->e()Landroidx/compose/ui/text/v4;

    .line 229
    move-result-object v9

    .line 230
    invoke-virtual {v4}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 233
    move-result-object v0

    .line 234
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->i()Ljava/util/List;

    .line 237
    move-result-object v10

    .line 238
    invoke-virtual {v4}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 241
    move-result-object v0

    .line 242
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->g()I

    .line 245
    move-result v11

    .line 246
    invoke-virtual {v4}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 249
    move-result-object v0

    .line 250
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->l()Z

    .line 253
    move-result v12

    .line 254
    invoke-virtual {v4}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 257
    move-result-object v0

    .line 258
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->h()I

    .line 261
    move-result v13

    .line 262
    invoke-virtual {v4}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 265
    move-result-object v0

    .line 266
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->d()Landroidx/compose/ui/unit/e;

    .line 269
    move-result-object v14

    .line 270
    invoke-virtual {v4}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 273
    move-result-object v0

    .line 274
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->f()Landroidx/compose/ui/unit/x;

    .line 277
    move-result-object v15

    .line 278
    invoke-virtual {v4}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 281
    move-result-object v0

    .line 282
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->e()Landroidx/compose/ui/text/font/y$b;

    .line 285
    move-result-object v16

    .line 286
    invoke-virtual {v4}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 289
    move-result-object v0

    .line 290
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->c()J

    .line 293
    move-result-wide v17

    .line 294
    const/16 v19, 0x0

    .line 296
    move-object v7, v5

    .line 297
    invoke-direct/range {v7 .. v19}, Landroidx/compose/ui/text/l4;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;IZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/y$b;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 300
    const/4 v8, 0x2

    .line 301
    const/4 v9, 0x0

    .line 302
    const-wide/16 v6, 0x0

    .line 304
    invoke-static/range {v4 .. v9}, Landroidx/compose/ui/text/m4;->b(Landroidx/compose/ui/text/m4;Landroidx/compose/ui/text/l4;JILjava/lang/Object;)Landroidx/compose/ui/text/m4;

    .line 307
    move-result-object v0

    .line 308
    return-object v0

    .line 309
    :cond_3
    move-object/from16 v3, p1

    .line 311
    move-object/from16 v5, p2

    .line 313
    invoke-direct {v1, v0, v2, v3, v5}, Landroidx/compose/foundation/text/input/internal/u6;->Q(Landroidx/compose/foundation/text/input/m;Ljava/util/List;Landroidx/compose/foundation/text/input/internal/u6$c;Landroidx/compose/foundation/text/input/internal/u6$b;)Landroidx/compose/ui/text/m4;

    .line 316
    move-result-object v6

    .line 317
    invoke-virtual {v6, v4}, Landroidx/compose/ui/text/m4;->equals(Ljava/lang/Object;)Z

    .line 320
    move-result v4

    .line 321
    if-nez v4, :cond_4

    .line 323
    sget-object v4, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 325
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 328
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->L()Landroidx/compose/runtime/snapshots/m;

    .line 331
    move-result-object v4

    .line 332
    invoke-virtual {v4}, Landroidx/compose/runtime/snapshots/m;->n()Z

    .line 335
    move-result v7

    .line 336
    if-nez v7, :cond_4

    .line 338
    iget-object v7, v1, Landroidx/compose/foundation/text/input/internal/u6;->d:Landroidx/compose/foundation/text/input/internal/u6$a;

    .line 340
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->O()Ljava/lang/Object;

    .line 343
    move-result-object v8

    .line 344
    monitor-enter v8

    .line 345
    :try_start_0
    invoke-static {v7, v1, v4}, Landroidx/compose/runtime/snapshots/a0;->y0(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/c1;Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/e1;

    .line 348
    move-result-object v7

    .line 349
    check-cast v7, Landroidx/compose/foundation/text/input/internal/u6$a;

    .line 351
    invoke-virtual {v7, v0}, Landroidx/compose/foundation/text/input/internal/u6$a;->H(Ljava/lang/CharSequence;)V

    .line 354
    invoke-virtual {v7, v2}, Landroidx/compose/foundation/text/input/internal/u6$a;->w(Ljava/util/List;)V

    .line 357
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->d()Landroidx/compose/ui/text/t4;

    .line 360
    move-result-object v0

    .line 361
    invoke-virtual {v7, v0}, Landroidx/compose/foundation/text/input/internal/u6$a;->x(Landroidx/compose/ui/text/t4;)V

    .line 364
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/u6$c;->b()Z

    .line 367
    move-result v0

    .line 368
    invoke-virtual {v7, v0}, Landroidx/compose/foundation/text/input/internal/u6$a;->E(Z)V

    .line 371
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/u6$c;->c()Z

    .line 374
    move-result v0

    .line 375
    invoke-virtual {v7, v0}, Landroidx/compose/foundation/text/input/internal/u6$a;->F(Z)V

    .line 378
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/u6$c;->e()Landroidx/compose/ui/text/v4;

    .line 381
    move-result-object v0

    .line 382
    invoke-virtual {v7, v0}, Landroidx/compose/foundation/text/input/internal/u6$a;->G(Landroidx/compose/ui/text/v4;)V

    .line 385
    invoke-virtual {v5}, Landroidx/compose/foundation/text/input/internal/u6$b;->g()Landroidx/compose/ui/unit/x;

    .line 388
    move-result-object v0

    .line 389
    invoke-virtual {v7, v0}, Landroidx/compose/foundation/text/input/internal/u6$a;->C(Landroidx/compose/ui/unit/x;)V

    .line 392
    invoke-virtual {v5}, Landroidx/compose/foundation/text/input/internal/u6$b;->d()F

    .line 395
    move-result v0

    .line 396
    invoke-virtual {v7, v0}, Landroidx/compose/foundation/text/input/internal/u6$a;->z(F)V

    .line 399
    invoke-virtual {v5}, Landroidx/compose/foundation/text/input/internal/u6$b;->f()F

    .line 402
    move-result v0

    .line 403
    invoke-virtual {v7, v0}, Landroidx/compose/foundation/text/input/internal/u6$a;->B(F)V

    .line 406
    invoke-virtual {v5}, Landroidx/compose/foundation/text/input/internal/u6$b;->b()J

    .line 409
    move-result-wide v2

    .line 410
    invoke-virtual {v7, v2, v3}, Landroidx/compose/foundation/text/input/internal/u6$a;->y(J)V

    .line 413
    invoke-virtual {v5}, Landroidx/compose/foundation/text/input/internal/u6$b;->e()Landroidx/compose/ui/text/font/y$b;

    .line 416
    move-result-object v0

    .line 417
    invoke-virtual {v7, v0}, Landroidx/compose/foundation/text/input/internal/u6$a;->A(Landroidx/compose/ui/text/font/y$b;)V

    .line 420
    invoke-virtual {v7, v6}, Landroidx/compose/foundation/text/input/internal/u6$a;->D(Landroidx/compose/ui/text/m4;)V

    .line 423
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 425
    monitor-exit v8

    .line 426
    invoke-static {v4, v1}, Landroidx/compose/runtime/snapshots/a0;->a0(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/c1;)V

    .line 429
    return-object v6

    .line 430
    :catchall_0
    move-exception v0

    .line 431
    monitor-exit v8

    .line 432
    throw v0

    .line 433
    :cond_4
    return-object v6
.end method

.method private final c0(Landroidx/compose/foundation/text/input/internal/u6$b;)Landroidx/compose/ui/text/o4;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/u6;->c:Landroidx/compose/ui/text/o4;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/ui/text/o4;

    .line 7
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/u6$b;->e()Landroidx/compose/ui/text/font/y$b;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/u6$b;->c()Landroidx/compose/ui/unit/e;

    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/u6$b;->g()Landroidx/compose/ui/unit/x;

    .line 18
    move-result-object p1

    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-direct {v0, v1, v2, p1, v3}, Landroidx/compose/ui/text/o4;-><init>(Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;I)V

    .line 23
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/u6;->c:Landroidx/compose/ui/text/o4;

    .line 25
    :cond_0
    return-object v0
.end method

.method private final d0(Landroidx/compose/foundation/text/input/internal/u6$b;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/u6;->b:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final e0(Landroidx/compose/foundation/text/input/internal/u6$c;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/u6;->a:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final f0(Lkotlin/jvm/functions/Function1;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/input/internal/u6$a;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->L()Landroidx/compose/runtime/snapshots/m;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/m;->n()Z

    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 16
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/u6;->d:Landroidx/compose/foundation/text/input/internal/u6$a;

    .line 18
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->O()Ljava/lang/Object;

    .line 21
    move-result-object v2

    .line 22
    monitor-enter v2

    .line 23
    :try_start_0
    invoke-static {v1, p0, v0}, Landroidx/compose/runtime/snapshots/a0;->y0(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/c1;Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/e1;

    .line 26
    move-result-object v1

    .line 27
    invoke-interface {p1, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    monitor-exit v2

    .line 31
    invoke-static {v0, p0}, Landroidx/compose/runtime/snapshots/a0;->a0(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/c1;)V

    .line 34
    return-void

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    monitor-exit v2

    .line 37
    throw p1

    .line 38
    :cond_0
    return-void
.end method


# virtual methods
.method public M()Landroidx/compose/runtime/snapshots/e1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/u6;->d:Landroidx/compose/foundation/text/input/internal/u6$a;

    .line 3
    return-object v0
.end method

.method public a0()Landroidx/compose/ui/text/m4;
    .locals 3
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/u6;->Y()Landroidx/compose/foundation/text/input/internal/u6$c;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/u6;->X()Landroidx/compose/foundation/text/input/internal/u6$b;

    .line 12
    move-result-object v2

    .line 13
    if-nez v2, :cond_1

    .line 15
    return-object v1

    .line 16
    :cond_1
    invoke-direct {p0, v0, v2}, Landroidx/compose/foundation/text/input/internal/u6;->Z(Landroidx/compose/foundation/text/input/internal/u6$c;Landroidx/compose/foundation/text/input/internal/u6$b;)Landroidx/compose/ui/text/m4;

    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public final b0(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/y$b;J)Landroidx/compose/ui/text/m4;
    .locals 7
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/text/font/y$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/u6$b;

    .line 3
    const/4 v6, 0x0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move-wide v4, p4

    .line 8
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/text/input/internal/u6$b;-><init>(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/y$b;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/input/internal/u6;->d0(Landroidx/compose/foundation/text/input/internal/u6$b;)V

    .line 14
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/u6;->Y()Landroidx/compose/foundation/text/input/internal/u6$c;

    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_0

    .line 20
    invoke-direct {p0, p1, v0}, Landroidx/compose/foundation/text/input/internal/u6;->Z(Landroidx/compose/foundation/text/input/internal/u6$c;Landroidx/compose/foundation/text/input/internal/u6$b;)Landroidx/compose/ui/text/m4;

    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_0
    const-string p1, "Called layoutWithNewMeasureInputs before updateNonMeasureInputs"

    .line 27
    invoke-static {p1}, Landroidx/compose/foundation/internal/g;->j(Ljava/lang/String;)Ljava/lang/Void;

    .line 30
    new-instance p1, Lkotlin/KotlinNothingValueException;

    .line 32
    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 35
    throw p1
.end method

.method public c(Landroidx/compose/runtime/snapshots/e1;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/snapshots/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p1, Landroidx/compose/foundation/text/input/internal/u6$a;

    .line 8
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/u6;->d:Landroidx/compose/foundation/text/input/internal/u6$a;

    .line 10
    return-void
.end method

.method public final g0(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZZLandroidx/compose/foundation/text/m5;)V
    .locals 6
    .param p1    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/text/m5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/u6$c;

    .line 3
    invoke-virtual {p5}, Landroidx/compose/foundation/text/m5;->v()I

    .line 6
    move-result p5

    .line 7
    sget-object v1, Landroidx/compose/ui/text/input/b0;->b:Landroidx/compose/ui/text/input/b0$a;

    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->g()I

    .line 15
    move-result v1

    .line 16
    if-ne p5, v1, :cond_0

    .line 18
    const/4 p5, 0x1

    .line 19
    :goto_0
    move-object v1, p1

    .line 20
    move-object v2, p2

    .line 21
    move v3, p3

    .line 22
    move v4, p4

    .line 23
    move v5, p5

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    const/4 p5, 0x0

    .line 26
    goto :goto_0

    .line 27
    :goto_1
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/input/internal/u6$c;-><init>(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZZZ)V

    .line 30
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/input/internal/u6;->e0(Landroidx/compose/foundation/text/input/internal/u6$c;)V

    .line 33
    return-void
.end method

.method public bridge synthetic getValue()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/u6;->a0()Landroidx/compose/ui/text/m4;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public z(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/e1;)Landroidx/compose/runtime/snapshots/e1;
    .locals 0
    .param p1    # Landroidx/compose/runtime/snapshots/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/snapshots/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/snapshots/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    return-object p3
.end method
