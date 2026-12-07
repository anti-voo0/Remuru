.class public final Landroidx/compose/ui/focus/j1;
.super Ljava/lang/Object;
.source "TwoDimensionalFocusSearch.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/focus/j1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTwoDimensionalFocusSearch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TwoDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/TwoDimensionalFocusSearchKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 9 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 10 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 11 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,430:1\n1085#2,2:431\n1085#2,2:437\n1107#2:451\n1085#2,2:452\n1107#2:535\n1085#2,2:536\n340#3:433\n516#3:434\n472#3:435\n519#3:457\n44#3:459\n519#3:522\n519#3:541\n44#3:543\n424#3,8:610\n1#4:436\n119#5:439\n119#5:523\n321#6,5:440\n159#6:445\n160#6:450\n161#6,3:454\n164#6:458\n165#6,9:460\n573#6:469\n586#6,12:470\n602#6,2:483\n604#6,17:488\n621#6,8:508\n174#6,6:516\n321#6,5:524\n159#6:529\n160#6:534\n161#6,3:538\n164#6:542\n165#6,9:544\n573#6:553\n586#6,12:554\n602#6,2:567\n604#6,17:572\n621#6,8:592\n174#6,6:600\n57#7,4:446\n57#7,4:530\n247#8:482\n247#8:566\n240#9,3:485\n243#9,3:505\n240#9,3:569\n243#9,3:589\n57#10:606\n57#10:607\n62#10:608\n62#10:609\n62#10:619\n57#10:620\n69#11:618\n69#11:621\n69#11:622\n*S KotlinDebug\n*F\n+ 1 TwoDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/TwoDimensionalFocusSearchKt\n*L\n125#1:431,2\n192#1:437,2\n193#1:451\n193#1:452,2\n222#1:535\n222#1:536,2\n130#1:433\n130#1:434\n130#1:435\n193#1:457\n193#1:459\n199#1:522\n222#1:541\n222#1:543\n254#1:610,8\n193#1:439\n222#1:523\n193#1:440,5\n193#1:445\n193#1:450\n193#1:454,3\n193#1:458\n193#1:460,9\n193#1:469\n193#1:470,12\n193#1:483,2\n193#1:488,17\n193#1:508,8\n193#1:516,6\n222#1:524,5\n222#1:529\n222#1:534\n222#1:538,3\n222#1:542\n222#1:544,9\n222#1:553\n222#1:554,12\n222#1:567,2\n222#1:572,17\n222#1:592,8\n222#1:600,6\n193#1:446,4\n222#1:530,4\n193#1:482\n222#1:566\n193#1:485,3\n193#1:505,3\n222#1:569,3\n222#1:589,3\n246#1:606\n247#1:607\n248#1:608\n249#1:609\n313#1:619\n316#1:620\n304#1:618\n383#1:621\n398#1:622\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0013\n\u0002\u0010\u000e\n\u0002\u0008\u0005\u001a;\u0010\u0008\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a/\u0010\n\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a7\u0010\r\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u000c\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a7\u0010\u000f\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u000c\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u000e\u001a!\u0010\u0014\u001a\u00020\u0013*\u00020\u00102\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u0011H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001a+\u0010\u0017\u001a\u0004\u0018\u00010\u0000*\u0008\u0012\u0004\u0012\u00020\u00000\u00112\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001a/\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u001a/\u0010!\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008!\u0010\u001d\u001a\u0013\u0010\"\u001a\u00020\u0003*\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\"\u0010#\u001a\u0013\u0010$\u001a\u00020\u0003*\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008$\u0010#\u001a\u0013\u0010%\u001a\u00020\u0000*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008%\u0010&\"\u0014\u0010*\u001a\u00020\'8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008(\u0010)\"\u0014\u0010+\u001a\u00020\'8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008%\u0010)\u00a8\u0006,"
    }
    d2 = {
        "Landroidx/compose/ui/focus/z0;",
        "Landroidx/compose/ui/focus/h;",
        "direction",
        "Lo0/j;",
        "previouslyFocusedRect",
        "Lkotlin/Function1;",
        "",
        "onFound",
        "t",
        "(Landroidx/compose/ui/focus/z0;ILo0/j;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;",
        "k",
        "(Landroidx/compose/ui/focus/z0;ILkotlin/jvm/functions/Function1;)Z",
        "focusedItem",
        "l",
        "(Landroidx/compose/ui/focus/z0;Lo0/j;ILkotlin/jvm/functions/Function1;)Z",
        "r",
        "Landroidx/compose/ui/node/j;",
        "Landroidx/compose/runtime/collection/d;",
        "accessibleChildren",
        "",
        "i",
        "(Landroidx/compose/ui/node/j;Landroidx/compose/runtime/collection/d;)V",
        "focusRect",
        "j",
        "(Landroidx/compose/runtime/collection/d;Lo0/j;I)Landroidx/compose/ui/focus/z0;",
        "proposedCandidate",
        "currentCandidate",
        "focusedRect",
        "m",
        "(Lo0/j;Lo0/j;Lo0/j;I)Z",
        "source",
        "rect1",
        "rect2",
        "c",
        "s",
        "(Lo0/j;)Lo0/j;",
        "h",
        "b",
        "(Landroidx/compose/ui/focus/z0;)Landroidx/compose/ui/focus/z0;",
        "",
        "a",
        "Ljava/lang/String;",
        "InvalidFocusDirection",
        "NoActiveChild",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTwoDimensionalFocusSearch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TwoDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/TwoDimensionalFocusSearchKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 9 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 10 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 11 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,430:1\n1085#2,2:431\n1085#2,2:437\n1107#2:451\n1085#2,2:452\n1107#2:535\n1085#2,2:536\n340#3:433\n516#3:434\n472#3:435\n519#3:457\n44#3:459\n519#3:522\n519#3:541\n44#3:543\n424#3,8:610\n1#4:436\n119#5:439\n119#5:523\n321#6,5:440\n159#6:445\n160#6:450\n161#6,3:454\n164#6:458\n165#6,9:460\n573#6:469\n586#6,12:470\n602#6,2:483\n604#6,17:488\n621#6,8:508\n174#6,6:516\n321#6,5:524\n159#6:529\n160#6:534\n161#6,3:538\n164#6:542\n165#6,9:544\n573#6:553\n586#6,12:554\n602#6,2:567\n604#6,17:572\n621#6,8:592\n174#6,6:600\n57#7,4:446\n57#7,4:530\n247#8:482\n247#8:566\n240#9,3:485\n243#9,3:505\n240#9,3:569\n243#9,3:589\n57#10:606\n57#10:607\n62#10:608\n62#10:609\n62#10:619\n57#10:620\n69#11:618\n69#11:621\n69#11:622\n*S KotlinDebug\n*F\n+ 1 TwoDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/TwoDimensionalFocusSearchKt\n*L\n125#1:431,2\n192#1:437,2\n193#1:451\n193#1:452,2\n222#1:535\n222#1:536,2\n130#1:433\n130#1:434\n130#1:435\n193#1:457\n193#1:459\n199#1:522\n222#1:541\n222#1:543\n254#1:610,8\n193#1:439\n222#1:523\n193#1:440,5\n193#1:445\n193#1:450\n193#1:454,3\n193#1:458\n193#1:460,9\n193#1:469\n193#1:470,12\n193#1:483,2\n193#1:488,17\n193#1:508,8\n193#1:516,6\n222#1:524,5\n222#1:529\n222#1:534\n222#1:538,3\n222#1:542\n222#1:544,9\n222#1:553\n222#1:554,12\n222#1:567,2\n222#1:572,17\n222#1:592,8\n222#1:600,6\n193#1:446,4\n222#1:530,4\n193#1:482\n222#1:566\n193#1:485,3\n193#1:505,3\n222#1:569,3\n222#1:589,3\n246#1:606\n247#1:607\n248#1:608\n249#1:609\n313#1:619\n316#1:620\n304#1:618\n383#1:621\n398#1:622\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "This function should only be used for 2-D focus search"

    sput-object v0, Landroidx/compose/ui/focus/j1;->a:Ljava/lang/String;

    const-string v0, "ActiveParent must have a focusedChild"

    sput-object v0, Landroidx/compose/ui/focus/j1;->b:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic a(Landroidx/compose/ui/focus/z0;Lo0/j;ILkotlin/jvm/functions/Function1;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/ui/focus/j1;->r(Landroidx/compose/ui/focus/z0;Lo0/j;ILkotlin/jvm/functions/Function1;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final b(Landroidx/compose/ui/focus/z0;)Landroidx/compose/ui/focus/z0;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/focus/z0;->uc()Landroidx/compose/ui/focus/w0;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/focus/w0;->ActiveParent:Landroidx/compose/ui/focus/w0;

    .line 7
    if-ne v0, v1, :cond_1

    .line 9
    invoke-static {p0}, Landroidx/compose/ui/focus/c1;->b(Landroidx/compose/ui/focus/z0;)Landroidx/compose/ui/focus/z0;

    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    const-string v0, "ActiveParent must have a focusedChild"

    .line 20
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    throw p0

    .line 24
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    const-string v0, "Searching for active node in inactive hierarchy"

    .line 28
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    throw p0
.end method

.method private static final c(Lo0/j;Lo0/j;Lo0/j;I)Z
    .locals 4

    .prologue
    .line 1
    invoke-static {p2, p3, p0}, Landroidx/compose/ui/focus/j1;->d(Lo0/j;ILo0/j;)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_4

    .line 8
    invoke-static {p1, p3, p0}, Landroidx/compose/ui/focus/j1;->d(Lo0/j;ILo0/j;)Z

    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-static {p2, p3, p0}, Landroidx/compose/ui/focus/j1;->e(Lo0/j;ILo0/j;)Z

    .line 18
    move-result v0

    .line 19
    const/4 v2, 0x1

    .line 20
    if-nez v0, :cond_1

    .line 22
    return v2

    .line 23
    :cond_1
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Landroidx/compose/ui/focus/h;->d()I

    .line 31
    move-result v3

    .line 32
    if-ne p3, v3, :cond_2

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Landroidx/compose/ui/focus/h;->g()I

    .line 41
    move-result v0

    .line 42
    if-ne p3, v0, :cond_3

    .line 44
    :goto_0
    return v2

    .line 45
    :cond_3
    invoke-static {p1, p3, p0}, Landroidx/compose/ui/focus/j1;->f(Lo0/j;ILo0/j;)F

    .line 48
    move-result p1

    .line 49
    invoke-static {p2, p3, p0}, Landroidx/compose/ui/focus/j1;->g(Lo0/j;ILo0/j;)F

    .line 52
    move-result p0

    .line 53
    cmpg-float p0, p1, p0

    .line 55
    if-gez p0, :cond_4

    .line 57
    return v2

    .line 58
    :cond_4
    :goto_1
    return v1
.end method

.method private static final d(Lo0/j;ILo0/j;)Z
    .locals 4

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/h;->d()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x1

    .line 12
    if-ne p1, v1, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/focus/h;->g()I

    .line 21
    move-result v1

    .line 22
    if-ne p1, v1, :cond_2

    .line 24
    :goto_0
    invoke-virtual {p0}, Lo0/j;->j()F

    .line 27
    move-result p1

    .line 28
    invoke-virtual {p2}, Lo0/j;->B()F

    .line 31
    move-result v0

    .line 32
    cmpl-float p1, p1, v0

    .line 34
    if-lez p1, :cond_1

    .line 36
    invoke-virtual {p0}, Lo0/j;->B()F

    .line 39
    move-result p0

    .line 40
    invoke-virtual {p2}, Lo0/j;->j()F

    .line 43
    move-result p1

    .line 44
    cmpg-float p0, p0, p1

    .line 46
    if-gez p0, :cond_1

    .line 48
    return v3

    .line 49
    :cond_1
    return v2

    .line 50
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    invoke-static {}, Landroidx/compose/ui/focus/h;->h()I

    .line 56
    move-result v1

    .line 57
    if-ne p1, v1, :cond_3

    .line 59
    goto :goto_1

    .line 60
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    invoke-static {}, Landroidx/compose/ui/focus/h;->a()I

    .line 66
    move-result v0

    .line 67
    if-ne p1, v0, :cond_5

    .line 69
    :goto_1
    invoke-virtual {p0}, Lo0/j;->x()F

    .line 72
    move-result p1

    .line 73
    invoke-virtual {p2}, Lo0/j;->t()F

    .line 76
    move-result v0

    .line 77
    cmpl-float p1, p1, v0

    .line 79
    if-lez p1, :cond_4

    .line 81
    invoke-virtual {p0}, Lo0/j;->t()F

    .line 84
    move-result p0

    .line 85
    invoke-virtual {p2}, Lo0/j;->x()F

    .line 88
    move-result p1

    .line 89
    cmpg-float p0, p0, p1

    .line 91
    if-gez p0, :cond_4

    .line 93
    return v3

    .line 94
    :cond_4
    return v2

    .line 95
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 97
    const-string p1, "This function should only be used for 2-D focus search"

    .line 99
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 102
    throw p0
.end method

.method private static final e(Lo0/j;ILo0/j;)Z
    .locals 4

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/h;->d()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x1

    .line 12
    if-ne p1, v1, :cond_1

    .line 14
    invoke-virtual {p2}, Lo0/j;->t()F

    .line 17
    move-result p1

    .line 18
    invoke-virtual {p0}, Lo0/j;->x()F

    .line 21
    move-result p0

    .line 22
    cmpl-float p0, p1, p0

    .line 24
    if-ltz p0, :cond_0

    .line 26
    return v3

    .line 27
    :cond_0
    return v2

    .line 28
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    invoke-static {}, Landroidx/compose/ui/focus/h;->g()I

    .line 34
    move-result v1

    .line 35
    if-ne p1, v1, :cond_3

    .line 37
    invoke-virtual {p2}, Lo0/j;->x()F

    .line 40
    move-result p1

    .line 41
    invoke-virtual {p0}, Lo0/j;->t()F

    .line 44
    move-result p0

    .line 45
    cmpg-float p0, p1, p0

    .line 47
    if-gtz p0, :cond_2

    .line 49
    return v3

    .line 50
    :cond_2
    return v2

    .line 51
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    invoke-static {}, Landroidx/compose/ui/focus/h;->h()I

    .line 57
    move-result v1

    .line 58
    if-ne p1, v1, :cond_5

    .line 60
    invoke-virtual {p2}, Lo0/j;->B()F

    .line 63
    move-result p1

    .line 64
    invoke-virtual {p0}, Lo0/j;->j()F

    .line 67
    move-result p0

    .line 68
    cmpl-float p0, p1, p0

    .line 70
    if-ltz p0, :cond_4

    .line 72
    return v3

    .line 73
    :cond_4
    return v2

    .line 74
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    invoke-static {}, Landroidx/compose/ui/focus/h;->a()I

    .line 80
    move-result v0

    .line 81
    if-ne p1, v0, :cond_7

    .line 83
    invoke-virtual {p2}, Lo0/j;->j()F

    .line 86
    move-result p1

    .line 87
    invoke-virtual {p0}, Lo0/j;->B()F

    .line 90
    move-result p0

    .line 91
    cmpg-float p0, p1, p0

    .line 93
    if-gtz p0, :cond_6

    .line 95
    return v3

    .line 96
    :cond_6
    return v2

    .line 97
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 99
    const-string p1, "This function should only be used for 2-D focus search"

    .line 101
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 104
    throw p0
.end method

.method private static final f(Lo0/j;ILo0/j;)F
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/h;->d()I

    .line 9
    move-result v1

    .line 10
    if-ne p1, v1, :cond_0

    .line 12
    invoke-virtual {p2}, Lo0/j;->t()F

    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0}, Lo0/j;->x()F

    .line 19
    move-result p0

    .line 20
    :goto_0
    sub-float/2addr p1, p0

    .line 21
    goto :goto_2

    .line 22
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    invoke-static {}, Landroidx/compose/ui/focus/h;->g()I

    .line 28
    move-result v1

    .line 29
    if-ne p1, v1, :cond_1

    .line 31
    invoke-virtual {p0}, Lo0/j;->t()F

    .line 34
    move-result p0

    .line 35
    invoke-virtual {p2}, Lo0/j;->x()F

    .line 38
    move-result p1

    .line 39
    :goto_1
    sub-float p1, p0, p1

    .line 41
    goto :goto_2

    .line 42
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    invoke-static {}, Landroidx/compose/ui/focus/h;->h()I

    .line 48
    move-result v1

    .line 49
    if-ne p1, v1, :cond_2

    .line 51
    invoke-virtual {p2}, Lo0/j;->B()F

    .line 54
    move-result p1

    .line 55
    invoke-virtual {p0}, Lo0/j;->j()F

    .line 58
    move-result p0

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    invoke-static {}, Landroidx/compose/ui/focus/h;->a()I

    .line 66
    move-result v0

    .line 67
    if-ne p1, v0, :cond_4

    .line 69
    invoke-virtual {p0}, Lo0/j;->B()F

    .line 72
    move-result p0

    .line 73
    invoke-virtual {p2}, Lo0/j;->j()F

    .line 76
    move-result p1

    .line 77
    goto :goto_1

    .line 78
    :goto_2
    const/4 p0, 0x0

    .line 79
    cmpg-float p2, p1, p0

    .line 81
    if-gez p2, :cond_3

    .line 83
    return p0

    .line 84
    :cond_3
    return p1

    .line 85
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 87
    const-string p1, "This function should only be used for 2-D focus search"

    .line 89
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 92
    throw p0
.end method

.method private static final g(Lo0/j;ILo0/j;)F
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/h;->d()I

    .line 9
    move-result v1

    .line 10
    if-ne p1, v1, :cond_0

    .line 12
    invoke-virtual {p2}, Lo0/j;->t()F

    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0}, Lo0/j;->t()F

    .line 19
    move-result p0

    .line 20
    :goto_0
    sub-float/2addr p1, p0

    .line 21
    goto :goto_2

    .line 22
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    invoke-static {}, Landroidx/compose/ui/focus/h;->g()I

    .line 28
    move-result v1

    .line 29
    if-ne p1, v1, :cond_1

    .line 31
    invoke-virtual {p0}, Lo0/j;->x()F

    .line 34
    move-result p0

    .line 35
    invoke-virtual {p2}, Lo0/j;->x()F

    .line 38
    move-result p1

    .line 39
    :goto_1
    sub-float p1, p0, p1

    .line 41
    goto :goto_2

    .line 42
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    invoke-static {}, Landroidx/compose/ui/focus/h;->h()I

    .line 48
    move-result v1

    .line 49
    if-ne p1, v1, :cond_2

    .line 51
    invoke-virtual {p2}, Lo0/j;->B()F

    .line 54
    move-result p1

    .line 55
    invoke-virtual {p0}, Lo0/j;->B()F

    .line 58
    move-result p0

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    invoke-static {}, Landroidx/compose/ui/focus/h;->a()I

    .line 66
    move-result v0

    .line 67
    if-ne p1, v0, :cond_4

    .line 69
    invoke-virtual {p0}, Lo0/j;->j()F

    .line 72
    move-result p0

    .line 73
    invoke-virtual {p2}, Lo0/j;->j()F

    .line 76
    move-result p1

    .line 77
    goto :goto_1

    .line 78
    :goto_2
    const/high16 p0, 0x3f800000    # 1.0f

    .line 80
    cmpg-float p2, p1, p0

    .line 82
    if-gez p2, :cond_3

    .line 84
    return p0

    .line 85
    :cond_3
    return p1

    .line 86
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 88
    const-string p1, "This function should only be used for 2-D focus search"

    .line 90
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 93
    throw p0
.end method

.method private static final h(Lo0/j;)Lo0/j;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lo0/j;

    .line 3
    invoke-virtual {p0}, Lo0/j;->x()F

    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0}, Lo0/j;->j()F

    .line 10
    move-result v2

    .line 11
    invoke-virtual {p0}, Lo0/j;->x()F

    .line 14
    move-result v3

    .line 15
    invoke-virtual {p0}, Lo0/j;->j()F

    .line 18
    move-result p0

    .line 19
    invoke-direct {v0, v1, v2, v3, p0}, Lo0/j;-><init>(FFFF)V

    .line 22
    return-object v0
.end method

.method private static final i(Landroidx/compose/ui/node/j;Landroidx/compose/runtime/collection/d;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/node/j;",
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/ui/focus/z0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    const-string v0, "visitChildren called on an unattached node"

    .line 13
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 16
    :cond_0
    new-instance v0, Landroidx/compose/runtime/collection/d;

    .line 18
    const/16 v1, 0x10

    .line 20
    new-array v2, v1, [Landroidx/compose/ui/g0$d;

    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-direct {v0, v2, v3}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 26
    invoke-interface {p0}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 33
    move-result-object v2

    .line 34
    if-nez v2, :cond_1

    .line 36
    invoke-interface {p0}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 39
    move-result-object p0

    .line 40
    invoke-static {v0, p0, v3}, Landroidx/compose/ui/node/k;->a(Landroidx/compose/runtime/collection/d;Landroidx/compose/ui/g0$d;Z)V

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-virtual {v0, v2}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 47
    :cond_2
    :goto_0
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 50
    move-result p0

    .line 51
    if-eqz p0, :cond_e

    .line 53
    const/4 p0, 0x1

    .line 54
    invoke-static {v0, p0}, Landroidx/compose/foundation/gestures/i0;->a(Landroidx/compose/runtime/collection/d;I)Ljava/lang/Object;

    .line 57
    move-result-object v2

    .line 58
    check-cast v2, Landroidx/compose/ui/g0$d;

    .line 60
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->yb()I

    .line 63
    move-result v4

    .line 64
    and-int/lit16 v4, v4, 0x400

    .line 66
    if-nez v4, :cond_3

    .line 68
    invoke-static {v0, v2, v3}, Landroidx/compose/ui/node/k;->a(Landroidx/compose/runtime/collection/d;Landroidx/compose/ui/g0$d;Z)V

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    :goto_1
    if-eqz v2, :cond_2

    .line 74
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 77
    move-result v4

    .line 78
    and-int/lit16 v4, v4, 0x400

    .line 80
    if-eqz v4, :cond_d

    .line 82
    const/4 v4, 0x0

    .line 83
    move-object v5, v4

    .line 84
    :goto_2
    if-eqz v2, :cond_2

    .line 86
    instance-of v6, v2, Landroidx/compose/ui/focus/z0;

    .line 88
    if-eqz v6, :cond_6

    .line 90
    check-cast v2, Landroidx/compose/ui/focus/z0;

    .line 92
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 95
    move-result v6

    .line 96
    if-eqz v6, :cond_c

    .line 98
    invoke-static {v2}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 101
    move-result-object v6

    .line 102
    invoke-virtual {v6}, Landroidx/compose/ui/node/l0;->c0()Z

    .line 105
    move-result v6

    .line 106
    if-eqz v6, :cond_4

    .line 108
    goto :goto_5

    .line 109
    :cond_4
    invoke-virtual {v2}, Landroidx/compose/ui/focus/z0;->qc()Landroidx/compose/ui/focus/c0;

    .line 112
    move-result-object v6

    .line 113
    check-cast v6, Landroidx/compose/ui/focus/e0;

    .line 115
    invoke-virtual {v6}, Landroidx/compose/ui/focus/e0;->Z()Z

    .line 118
    move-result v6

    .line 119
    if-eqz v6, :cond_5

    .line 121
    invoke-virtual {p1, v2}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 124
    goto :goto_5

    .line 125
    :cond_5
    invoke-static {v2, p1}, Landroidx/compose/ui/focus/j1;->i(Landroidx/compose/ui/node/j;Landroidx/compose/runtime/collection/d;)V

    .line 128
    goto :goto_5

    .line 129
    :cond_6
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 132
    move-result v6

    .line 133
    and-int/lit16 v6, v6, 0x400

    .line 135
    if-eqz v6, :cond_c

    .line 137
    instance-of v6, v2, Landroidx/compose/ui/node/m;

    .line 139
    if-eqz v6, :cond_c

    .line 141
    move-object v6, v2

    .line 142
    check-cast v6, Landroidx/compose/ui/node/m;

    .line 144
    invoke-virtual {v6}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 147
    move-result-object v6

    .line 148
    move v7, v3

    .line 149
    :goto_3
    if-eqz v6, :cond_b

    .line 151
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 154
    move-result v8

    .line 155
    and-int/lit16 v8, v8, 0x400

    .line 157
    if-eqz v8, :cond_a

    .line 159
    add-int/lit8 v7, v7, 0x1

    .line 161
    if-ne v7, p0, :cond_7

    .line 163
    move-object v2, v6

    .line 164
    goto :goto_4

    .line 165
    :cond_7
    if-nez v5, :cond_8

    .line 167
    new-instance v5, Landroidx/compose/runtime/collection/d;

    .line 169
    new-array v8, v1, [Landroidx/compose/ui/g0$d;

    .line 171
    invoke-direct {v5, v8, v3}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 174
    :cond_8
    if-eqz v2, :cond_9

    .line 176
    invoke-virtual {v5, v2}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 179
    move-object v2, v4

    .line 180
    :cond_9
    invoke-virtual {v5, v6}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 183
    :cond_a
    :goto_4
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 186
    move-result-object v6

    .line 187
    goto :goto_3

    .line 188
    :cond_b
    if-ne v7, p0, :cond_c

    .line 190
    goto :goto_2

    .line 191
    :cond_c
    :goto_5
    invoke-static {v5}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 194
    move-result-object v2

    .line 195
    goto :goto_2

    .line 196
    :cond_d
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 199
    move-result-object v2

    .line 200
    goto/16 :goto_1

    .line 202
    :cond_e
    return-void
.end method

.method private static final j(Landroidx/compose/runtime/collection/d;Lo0/j;I)Landroidx/compose/ui/focus/z0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/ui/focus/z0;",
            ">;",
            "Lo0/j;",
            "I)",
            "Landroidx/compose/ui/focus/z0;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/h;->d()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x1

    .line 12
    if-ne p2, v1, :cond_0

    .line 14
    invoke-virtual {p1}, Lo0/j;->x()F

    .line 17
    move-result v0

    .line 18
    invoke-virtual {p1}, Lo0/j;->t()F

    .line 21
    move-result v1

    .line 22
    sub-float/2addr v0, v1

    .line 23
    int-to-float v1, v3

    .line 24
    add-float/2addr v0, v1

    .line 25
    invoke-virtual {p1, v0, v2}, Lo0/j;->S(FF)Lo0/j;

    .line 28
    move-result-object v0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/ui/focus/h;->g()I

    .line 36
    move-result v1

    .line 37
    if-ne p2, v1, :cond_1

    .line 39
    invoke-virtual {p1}, Lo0/j;->x()F

    .line 42
    move-result v0

    .line 43
    invoke-virtual {p1}, Lo0/j;->t()F

    .line 46
    move-result v1

    .line 47
    sub-float/2addr v0, v1

    .line 48
    int-to-float v1, v3

    .line 49
    add-float/2addr v0, v1

    .line 50
    neg-float v0, v0

    .line 51
    invoke-virtual {p1, v0, v2}, Lo0/j;->S(FF)Lo0/j;

    .line 54
    move-result-object v0

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    invoke-static {}, Landroidx/compose/ui/focus/h;->h()I

    .line 62
    move-result v1

    .line 63
    if-ne p2, v1, :cond_2

    .line 65
    invoke-virtual {p1}, Lo0/j;->j()F

    .line 68
    move-result v0

    .line 69
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 72
    move-result v1

    .line 73
    sub-float/2addr v0, v1

    .line 74
    int-to-float v1, v3

    .line 75
    add-float/2addr v0, v1

    .line 76
    invoke-virtual {p1, v2, v0}, Lo0/j;->S(FF)Lo0/j;

    .line 79
    move-result-object v0

    .line 80
    goto :goto_0

    .line 81
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    invoke-static {}, Landroidx/compose/ui/focus/h;->a()I

    .line 87
    move-result v0

    .line 88
    if-ne p2, v0, :cond_5

    .line 90
    invoke-virtual {p1}, Lo0/j;->j()F

    .line 93
    move-result v0

    .line 94
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 97
    move-result v1

    .line 98
    sub-float/2addr v0, v1

    .line 99
    int-to-float v1, v3

    .line 100
    add-float/2addr v0, v1

    .line 101
    neg-float v0, v0

    .line 102
    invoke-virtual {p1, v2, v0}, Lo0/j;->S(FF)Lo0/j;

    .line 105
    move-result-object v0

    .line 106
    :goto_0
    iget-object v1, p0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 108
    invoke-virtual {p0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 111
    move-result p0

    .line 112
    const/4 v2, 0x0

    .line 113
    const/4 v3, 0x0

    .line 114
    :goto_1
    if-ge v3, p0, :cond_4

    .line 116
    aget-object v4, v1, v3

    .line 118
    check-cast v4, Landroidx/compose/ui/focus/z0;

    .line 120
    invoke-static {v4}, Landroidx/compose/ui/focus/c1;->g(Landroidx/compose/ui/focus/z0;)Z

    .line 123
    move-result v5

    .line 124
    if-eqz v5, :cond_3

    .line 126
    invoke-static {v4}, Landroidx/compose/ui/focus/c1;->d(Landroidx/compose/ui/focus/z0;)Lo0/j;

    .line 129
    move-result-object v5

    .line 130
    invoke-static {v5, v0, p1, p2}, Landroidx/compose/ui/focus/j1;->m(Lo0/j;Lo0/j;Lo0/j;I)Z

    .line 133
    move-result v6

    .line 134
    if-eqz v6, :cond_3

    .line 136
    move-object v2, v4

    .line 137
    move-object v0, v5

    .line 138
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 140
    goto :goto_1

    .line 141
    :cond_4
    return-object v2

    .line 142
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 144
    const-string p1, "This function should only be used for 2-D focus search"

    .line 146
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 149
    throw p0
.end method

.method public static final k(Landroidx/compose/ui/focus/z0;ILkotlin/jvm/functions/Function1;)Z
    .locals 4
    .param p0    # Landroidx/compose/ui/focus/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/focus/z0;",
            "I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/focus/z0;",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/collection/d;

    .line 3
    const/16 v1, 0x10

    .line 5
    new-array v1, v1, [Landroidx/compose/ui/focus/z0;

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v0, v1, v2}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 11
    invoke-static {p0, v0}, Landroidx/compose/ui/focus/j1;->i(Landroidx/compose/ui/node/j;Landroidx/compose/runtime/collection/d;)V

    .line 14
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 17
    move-result v1

    .line 18
    const/4 v3, 0x1

    .line 19
    if-gt v1, v3, :cond_2

    .line 21
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 24
    move-result p0

    .line 25
    if-nez p0, :cond_0

    .line 27
    const/4 p0, 0x0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object p0, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 31
    aget-object p0, p0, v2

    .line 33
    :goto_0
    check-cast p0, Landroidx/compose/ui/focus/z0;

    .line 35
    if-eqz p0, :cond_1

    .line 37
    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Ljava/lang/Boolean;

    .line 43
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 46
    move-result p0

    .line 47
    return p0

    .line 48
    :cond_1
    return v2

    .line 49
    :cond_2
    sget-object v1, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 51
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    invoke-static {}, Landroidx/compose/ui/focus/h;->b()I

    .line 57
    move-result v3

    .line 58
    if-ne p1, v3, :cond_3

    .line 60
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    invoke-static {}, Landroidx/compose/ui/focus/h;->g()I

    .line 66
    move-result p1

    .line 67
    :cond_3
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    invoke-static {}, Landroidx/compose/ui/focus/h;->g()I

    .line 73
    move-result v3

    .line 74
    if-ne p1, v3, :cond_4

    .line 76
    goto :goto_1

    .line 77
    :cond_4
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    invoke-static {}, Landroidx/compose/ui/focus/h;->a()I

    .line 83
    move-result v3

    .line 84
    if-ne p1, v3, :cond_5

    .line 86
    :goto_1
    invoke-static {p0}, Landroidx/compose/ui/focus/c1;->d(Landroidx/compose/ui/focus/z0;)Lo0/j;

    .line 89
    move-result-object p0

    .line 90
    invoke-static {p0}, Landroidx/compose/ui/focus/j1;->s(Lo0/j;)Lo0/j;

    .line 93
    move-result-object p0

    .line 94
    goto :goto_3

    .line 95
    :cond_5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    invoke-static {}, Landroidx/compose/ui/focus/h;->d()I

    .line 101
    move-result v3

    .line 102
    if-ne p1, v3, :cond_6

    .line 104
    goto :goto_2

    .line 105
    :cond_6
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    invoke-static {}, Landroidx/compose/ui/focus/h;->h()I

    .line 111
    move-result v1

    .line 112
    if-ne p1, v1, :cond_8

    .line 114
    :goto_2
    invoke-static {p0}, Landroidx/compose/ui/focus/c1;->d(Landroidx/compose/ui/focus/z0;)Lo0/j;

    .line 117
    move-result-object p0

    .line 118
    invoke-static {p0}, Landroidx/compose/ui/focus/j1;->h(Lo0/j;)Lo0/j;

    .line 121
    move-result-object p0

    .line 122
    :goto_3
    invoke-static {v0, p0, p1}, Landroidx/compose/ui/focus/j1;->j(Landroidx/compose/runtime/collection/d;Lo0/j;I)Landroidx/compose/ui/focus/z0;

    .line 125
    move-result-object p0

    .line 126
    if-eqz p0, :cond_7

    .line 128
    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    move-result-object p0

    .line 132
    check-cast p0, Ljava/lang/Boolean;

    .line 134
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 137
    move-result p0

    .line 138
    return p0

    .line 139
    :cond_7
    return v2

    .line 140
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 142
    const-string p1, "This function should only be used for 2-D focus search"

    .line 144
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 147
    throw p0
.end method

.method private static final l(Landroidx/compose/ui/focus/z0;Lo0/j;ILkotlin/jvm/functions/Function1;)Z
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/focus/z0;",
            "Lo0/j;",
            "I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/focus/z0;",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/ui/focus/j1;->r(Landroidx/compose/ui/focus/z0;Lo0/j;ILkotlin/jvm/functions/Function1;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 20
    move-result-object v2

    .line 21
    new-instance v1, Landroidx/compose/ui/focus/j1$b;

    .line 23
    move-object v3, p0

    .line 24
    move-object v4, p1

    .line 25
    move v5, p2

    .line 26
    move-object v6, p3

    .line 27
    invoke-direct/range {v1 .. v6}, Landroidx/compose/ui/focus/j1$b;-><init>(Landroidx/compose/ui/focus/z0;Landroidx/compose/ui/focus/z0;Lo0/j;ILkotlin/jvm/functions/Function1;)V

    .line 30
    invoke-static {v3, v5, v1}, Landroidx/compose/ui/focus/b;->a(Landroidx/compose/ui/focus/z0;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Ljava/lang/Boolean;

    .line 36
    if-eqz p0, :cond_1

    .line 38
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 41
    move-result p0

    .line 42
    return p0

    .line 43
    :cond_1
    const/4 p0, 0x0

    .line 44
    return p0
.end method

.method public static final m(Lo0/j;Lo0/j;Lo0/j;I)Z
    .locals 5
    .param p0    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0, p3, p2}, Landroidx/compose/ui/focus/j1;->n(Lo0/j;ILo0/j;)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-static {p1, p3, p2}, Landroidx/compose/ui/focus/j1;->n(Lo0/j;ILo0/j;)Z

    .line 12
    move-result v0

    .line 13
    const/4 v2, 0x1

    .line 14
    if-nez v0, :cond_1

    .line 16
    return v2

    .line 17
    :cond_1
    invoke-static {p2, p0, p1, p3}, Landroidx/compose/ui/focus/j1;->c(Lo0/j;Lo0/j;Lo0/j;I)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    invoke-static {p2, p1, p0, p3}, Landroidx/compose/ui/focus/j1;->c(Lo0/j;Lo0/j;Lo0/j;I)Z

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_3

    .line 30
    return v1

    .line 31
    :cond_3
    invoke-static {p3, p2, p0}, Landroidx/compose/ui/focus/j1;->q(ILo0/j;Lo0/j;)J

    .line 34
    move-result-wide v3

    .line 35
    invoke-static {p3, p2, p1}, Landroidx/compose/ui/focus/j1;->q(ILo0/j;Lo0/j;)J

    .line 38
    move-result-wide p0

    .line 39
    cmp-long p0, v3, p0

    .line 41
    if-gez p0, :cond_4

    .line 43
    return v2

    .line 44
    :cond_4
    return v1
.end method

.method private static final n(Lo0/j;ILo0/j;)Z
    .locals 4

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/h;->d()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x1

    .line 12
    if-ne p1, v1, :cond_2

    .line 14
    invoke-virtual {p2}, Lo0/j;->x()F

    .line 17
    move-result p1

    .line 18
    invoke-virtual {p0}, Lo0/j;->x()F

    .line 21
    move-result v0

    .line 22
    cmpl-float p1, p1, v0

    .line 24
    if-gtz p1, :cond_0

    .line 26
    invoke-virtual {p2}, Lo0/j;->t()F

    .line 29
    move-result p1

    .line 30
    invoke-virtual {p0}, Lo0/j;->x()F

    .line 33
    move-result v0

    .line 34
    cmpl-float p1, p1, v0

    .line 36
    if-ltz p1, :cond_1

    .line 38
    :cond_0
    invoke-virtual {p2}, Lo0/j;->t()F

    .line 41
    move-result p1

    .line 42
    invoke-virtual {p0}, Lo0/j;->t()F

    .line 45
    move-result p0

    .line 46
    cmpl-float p0, p1, p0

    .line 48
    if-lez p0, :cond_1

    .line 50
    return v3

    .line 51
    :cond_1
    return v2

    .line 52
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    invoke-static {}, Landroidx/compose/ui/focus/h;->g()I

    .line 58
    move-result v1

    .line 59
    if-ne p1, v1, :cond_5

    .line 61
    invoke-virtual {p2}, Lo0/j;->t()F

    .line 64
    move-result p1

    .line 65
    invoke-virtual {p0}, Lo0/j;->t()F

    .line 68
    move-result v0

    .line 69
    cmpg-float p1, p1, v0

    .line 71
    if-ltz p1, :cond_3

    .line 73
    invoke-virtual {p2}, Lo0/j;->x()F

    .line 76
    move-result p1

    .line 77
    invoke-virtual {p0}, Lo0/j;->t()F

    .line 80
    move-result v0

    .line 81
    cmpg-float p1, p1, v0

    .line 83
    if-gtz p1, :cond_4

    .line 85
    :cond_3
    invoke-virtual {p2}, Lo0/j;->x()F

    .line 88
    move-result p1

    .line 89
    invoke-virtual {p0}, Lo0/j;->x()F

    .line 92
    move-result p0

    .line 93
    cmpg-float p0, p1, p0

    .line 95
    if-gez p0, :cond_4

    .line 97
    return v3

    .line 98
    :cond_4
    return v2

    .line 99
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    invoke-static {}, Landroidx/compose/ui/focus/h;->h()I

    .line 105
    move-result v1

    .line 106
    if-ne p1, v1, :cond_8

    .line 108
    invoke-virtual {p2}, Lo0/j;->j()F

    .line 111
    move-result p1

    .line 112
    invoke-virtual {p0}, Lo0/j;->j()F

    .line 115
    move-result v0

    .line 116
    cmpl-float p1, p1, v0

    .line 118
    if-gtz p1, :cond_6

    .line 120
    invoke-virtual {p2}, Lo0/j;->B()F

    .line 123
    move-result p1

    .line 124
    invoke-virtual {p0}, Lo0/j;->j()F

    .line 127
    move-result v0

    .line 128
    cmpl-float p1, p1, v0

    .line 130
    if-ltz p1, :cond_7

    .line 132
    :cond_6
    invoke-virtual {p2}, Lo0/j;->B()F

    .line 135
    move-result p1

    .line 136
    invoke-virtual {p0}, Lo0/j;->B()F

    .line 139
    move-result p0

    .line 140
    cmpl-float p0, p1, p0

    .line 142
    if-lez p0, :cond_7

    .line 144
    return v3

    .line 145
    :cond_7
    return v2

    .line 146
    :cond_8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    invoke-static {}, Landroidx/compose/ui/focus/h;->a()I

    .line 152
    move-result v0

    .line 153
    if-ne p1, v0, :cond_b

    .line 155
    invoke-virtual {p2}, Lo0/j;->B()F

    .line 158
    move-result p1

    .line 159
    invoke-virtual {p0}, Lo0/j;->B()F

    .line 162
    move-result v0

    .line 163
    cmpg-float p1, p1, v0

    .line 165
    if-ltz p1, :cond_9

    .line 167
    invoke-virtual {p2}, Lo0/j;->j()F

    .line 170
    move-result p1

    .line 171
    invoke-virtual {p0}, Lo0/j;->B()F

    .line 174
    move-result v0

    .line 175
    cmpg-float p1, p1, v0

    .line 177
    if-gtz p1, :cond_a

    .line 179
    :cond_9
    invoke-virtual {p2}, Lo0/j;->j()F

    .line 182
    move-result p1

    .line 183
    invoke-virtual {p0}, Lo0/j;->j()F

    .line 186
    move-result p0

    .line 187
    cmpg-float p0, p1, p0

    .line 189
    if-gez p0, :cond_a

    .line 191
    return v3

    .line 192
    :cond_a
    return v2

    .line 193
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 195
    const-string p1, "This function should only be used for 2-D focus search"

    .line 197
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 200
    throw p0
.end method

.method private static final o(Lo0/j;ILo0/j;)F
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/h;->d()I

    .line 9
    move-result v1

    .line 10
    if-ne p1, v1, :cond_0

    .line 12
    invoke-virtual {p2}, Lo0/j;->t()F

    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0}, Lo0/j;->x()F

    .line 19
    move-result p0

    .line 20
    :goto_0
    sub-float/2addr p1, p0

    .line 21
    goto :goto_2

    .line 22
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    invoke-static {}, Landroidx/compose/ui/focus/h;->g()I

    .line 28
    move-result v1

    .line 29
    if-ne p1, v1, :cond_1

    .line 31
    invoke-virtual {p0}, Lo0/j;->t()F

    .line 34
    move-result p0

    .line 35
    invoke-virtual {p2}, Lo0/j;->x()F

    .line 38
    move-result p1

    .line 39
    :goto_1
    sub-float p1, p0, p1

    .line 41
    goto :goto_2

    .line 42
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    invoke-static {}, Landroidx/compose/ui/focus/h;->h()I

    .line 48
    move-result v1

    .line 49
    if-ne p1, v1, :cond_2

    .line 51
    invoke-virtual {p2}, Lo0/j;->B()F

    .line 54
    move-result p1

    .line 55
    invoke-virtual {p0}, Lo0/j;->j()F

    .line 58
    move-result p0

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    invoke-static {}, Landroidx/compose/ui/focus/h;->a()I

    .line 66
    move-result v0

    .line 67
    if-ne p1, v0, :cond_4

    .line 69
    invoke-virtual {p0}, Lo0/j;->B()F

    .line 72
    move-result p0

    .line 73
    invoke-virtual {p2}, Lo0/j;->j()F

    .line 76
    move-result p1

    .line 77
    goto :goto_1

    .line 78
    :goto_2
    const/4 p0, 0x0

    .line 79
    cmpg-float p2, p1, p0

    .line 81
    if-gez p2, :cond_3

    .line 83
    return p0

    .line 84
    :cond_3
    return p1

    .line 85
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 87
    const-string p1, "This function should only be used for 2-D focus search"

    .line 89
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 92
    throw p0
.end method

.method private static final p(Lo0/j;ILo0/j;)F
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/h;->d()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x2

    .line 11
    if-ne p1, v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, Landroidx/compose/ui/focus/h;->g()I

    .line 20
    move-result v1

    .line 21
    if-ne p1, v1, :cond_1

    .line 23
    :goto_0
    invoke-virtual {p2}, Lo0/j;->B()F

    .line 26
    move-result p1

    .line 27
    invoke-virtual {p2}, Lo0/j;->j()F

    .line 30
    move-result v0

    .line 31
    invoke-virtual {p2}, Lo0/j;->B()F

    .line 34
    move-result p2

    .line 35
    sub-float/2addr v0, p2

    .line 36
    int-to-float p2, v2

    .line 37
    div-float/2addr v0, p2

    .line 38
    add-float/2addr v0, p1

    .line 39
    invoke-virtual {p0}, Lo0/j;->B()F

    .line 42
    move-result p1

    .line 43
    invoke-virtual {p0}, Lo0/j;->j()F

    .line 46
    move-result v1

    .line 47
    invoke-virtual {p0}, Lo0/j;->B()F

    .line 50
    move-result p0

    .line 51
    :goto_1
    sub-float/2addr v1, p0

    .line 52
    div-float/2addr v1, p2

    .line 53
    add-float/2addr v1, p1

    .line 54
    sub-float/2addr v0, v1

    .line 55
    return v0

    .line 56
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    invoke-static {}, Landroidx/compose/ui/focus/h;->h()I

    .line 62
    move-result v1

    .line 63
    if-ne p1, v1, :cond_2

    .line 65
    goto :goto_2

    .line 66
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    invoke-static {}, Landroidx/compose/ui/focus/h;->a()I

    .line 72
    move-result v0

    .line 73
    if-ne p1, v0, :cond_3

    .line 75
    :goto_2
    invoke-virtual {p2}, Lo0/j;->t()F

    .line 78
    move-result p1

    .line 79
    invoke-virtual {p2}, Lo0/j;->x()F

    .line 82
    move-result v0

    .line 83
    invoke-virtual {p2}, Lo0/j;->t()F

    .line 86
    move-result p2

    .line 87
    sub-float/2addr v0, p2

    .line 88
    int-to-float p2, v2

    .line 89
    div-float/2addr v0, p2

    .line 90
    add-float/2addr v0, p1

    .line 91
    invoke-virtual {p0}, Lo0/j;->t()F

    .line 94
    move-result p1

    .line 95
    invoke-virtual {p0}, Lo0/j;->x()F

    .line 98
    move-result v1

    .line 99
    invoke-virtual {p0}, Lo0/j;->t()F

    .line 102
    move-result p0

    .line 103
    goto :goto_1

    .line 104
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 106
    const-string p1, "This function should only be used for 2-D focus search"

    .line 108
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 111
    throw p0
.end method

.method private static final q(ILo0/j;Lo0/j;)J
    .locals 4

    .prologue
    .line 1
    invoke-static {p2, p0, p1}, Landroidx/compose/ui/focus/j1;->o(Lo0/j;ILo0/j;)F

    .line 4
    move-result v0

    .line 5
    float-to-long v0, v0

    .line 6
    invoke-static {p2, p0, p1}, Landroidx/compose/ui/focus/j1;->p(Lo0/j;ILo0/j;)F

    .line 9
    move-result p0

    .line 10
    float-to-long p0, p0

    .line 11
    const/16 p2, 0xd

    .line 13
    int-to-long v2, p2

    .line 14
    mul-long/2addr v2, v0

    .line 15
    mul-long/2addr v2, v0

    .line 16
    mul-long/2addr p0, p0

    .line 17
    add-long/2addr p0, v2

    .line 18
    return-wide p0
.end method

.method private static final r(Landroidx/compose/ui/focus/z0;Lo0/j;ILkotlin/jvm/functions/Function1;)Z
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/focus/z0;",
            "Lo0/j;",
            "I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/focus/z0;",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/collection/d;

    .line 3
    const/16 v1, 0x10

    .line 5
    new-array v2, v1, [Landroidx/compose/ui/focus/z0;

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 11
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 21
    const-string v2, "visitChildren called on an unattached node"

    .line 23
    invoke-static {v2}, Lu0/a;->i(Ljava/lang/String;)V

    .line 26
    :cond_0
    new-instance v2, Landroidx/compose/runtime/collection/d;

    .line 28
    new-array v4, v1, [Landroidx/compose/ui/g0$d;

    .line 30
    invoke-direct {v2, v4, v3}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 33
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v4}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 40
    move-result-object v4

    .line 41
    if-nez v4, :cond_1

    .line 43
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 46
    move-result-object p0

    .line 47
    invoke-static {v2, p0, v3}, Landroidx/compose/ui/node/k;->a(Landroidx/compose/runtime/collection/d;Landroidx/compose/ui/g0$d;Z)V

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-virtual {v2, v4}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 54
    :cond_2
    :goto_0
    invoke-virtual {v2}, Landroidx/compose/runtime/collection/d;->J()I

    .line 57
    move-result p0

    .line 58
    const/4 v4, 0x1

    .line 59
    if-eqz p0, :cond_c

    .line 61
    invoke-static {v2, v4}, Landroidx/compose/foundation/gestures/i0;->a(Landroidx/compose/runtime/collection/d;I)Ljava/lang/Object;

    .line 64
    move-result-object p0

    .line 65
    check-cast p0, Landroidx/compose/ui/g0$d;

    .line 67
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->yb()I

    .line 70
    move-result v5

    .line 71
    and-int/lit16 v5, v5, 0x400

    .line 73
    if-nez v5, :cond_3

    .line 75
    invoke-static {v2, p0, v3}, Landroidx/compose/ui/node/k;->a(Landroidx/compose/runtime/collection/d;Landroidx/compose/ui/g0$d;Z)V

    .line 78
    goto :goto_0

    .line 79
    :cond_3
    :goto_1
    if-eqz p0, :cond_2

    .line 81
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 84
    move-result v5

    .line 85
    and-int/lit16 v5, v5, 0x400

    .line 87
    if-eqz v5, :cond_b

    .line 89
    const/4 v5, 0x0

    .line 90
    move-object v6, v5

    .line 91
    :goto_2
    if-eqz p0, :cond_2

    .line 93
    instance-of v7, p0, Landroidx/compose/ui/focus/z0;

    .line 95
    if-eqz v7, :cond_4

    .line 97
    check-cast p0, Landroidx/compose/ui/focus/z0;

    .line 99
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 102
    move-result v7

    .line 103
    if-eqz v7, :cond_a

    .line 105
    invoke-virtual {v0, p0}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 108
    goto :goto_5

    .line 109
    :cond_4
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 112
    move-result v7

    .line 113
    and-int/lit16 v7, v7, 0x400

    .line 115
    if-eqz v7, :cond_a

    .line 117
    instance-of v7, p0, Landroidx/compose/ui/node/m;

    .line 119
    if-eqz v7, :cond_a

    .line 121
    move-object v7, p0

    .line 122
    check-cast v7, Landroidx/compose/ui/node/m;

    .line 124
    invoke-virtual {v7}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 127
    move-result-object v7

    .line 128
    move v8, v3

    .line 129
    :goto_3
    if-eqz v7, :cond_9

    .line 131
    invoke-virtual {v7}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 134
    move-result v9

    .line 135
    and-int/lit16 v9, v9, 0x400

    .line 137
    if-eqz v9, :cond_8

    .line 139
    add-int/lit8 v8, v8, 0x1

    .line 141
    if-ne v8, v4, :cond_5

    .line 143
    move-object p0, v7

    .line 144
    goto :goto_4

    .line 145
    :cond_5
    if-nez v6, :cond_6

    .line 147
    new-instance v6, Landroidx/compose/runtime/collection/d;

    .line 149
    new-array v9, v1, [Landroidx/compose/ui/g0$d;

    .line 151
    invoke-direct {v6, v9, v3}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 154
    :cond_6
    if-eqz p0, :cond_7

    .line 156
    invoke-virtual {v6, p0}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 159
    move-object p0, v5

    .line 160
    :cond_7
    invoke-virtual {v6, v7}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 163
    :cond_8
    :goto_4
    invoke-virtual {v7}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 166
    move-result-object v7

    .line 167
    goto :goto_3

    .line 168
    :cond_9
    if-ne v8, v4, :cond_a

    .line 170
    goto :goto_2

    .line 171
    :cond_a
    :goto_5
    invoke-static {v6}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 174
    move-result-object p0

    .line 175
    goto :goto_2

    .line 176
    :cond_b
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 179
    move-result-object p0

    .line 180
    goto :goto_1

    .line 181
    :cond_c
    :goto_6
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 184
    move-result p0

    .line 185
    if-eqz p0, :cond_10

    .line 187
    invoke-static {v0, p1, p2}, Landroidx/compose/ui/focus/j1;->j(Landroidx/compose/runtime/collection/d;Lo0/j;I)Landroidx/compose/ui/focus/z0;

    .line 190
    move-result-object p0

    .line 191
    if-nez p0, :cond_d

    .line 193
    goto :goto_7

    .line 194
    :cond_d
    invoke-virtual {p0}, Landroidx/compose/ui/focus/z0;->qc()Landroidx/compose/ui/focus/c0;

    .line 197
    move-result-object v1

    .line 198
    check-cast v1, Landroidx/compose/ui/focus/e0;

    .line 200
    invoke-virtual {v1}, Landroidx/compose/ui/focus/e0;->Z()Z

    .line 203
    move-result v1

    .line 204
    if-eqz v1, :cond_e

    .line 206
    invoke-interface {p3, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 209
    move-result-object p0

    .line 210
    check-cast p0, Ljava/lang/Boolean;

    .line 212
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 215
    move-result p0

    .line 216
    return p0

    .line 217
    :cond_e
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/ui/focus/j1;->l(Landroidx/compose/ui/focus/z0;Lo0/j;ILkotlin/jvm/functions/Function1;)Z

    .line 220
    move-result v1

    .line 221
    if-eqz v1, :cond_f

    .line 223
    return v4

    .line 224
    :cond_f
    invoke-virtual {v0, p0}, Landroidx/compose/runtime/collection/d;->remove(Ljava/lang/Object;)Z

    .line 227
    goto :goto_6

    .line 228
    :cond_10
    :goto_7
    return v3
.end method

.method private static final s(Lo0/j;)Lo0/j;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lo0/j;

    .line 3
    invoke-virtual {p0}, Lo0/j;->t()F

    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0}, Lo0/j;->B()F

    .line 10
    move-result v2

    .line 11
    invoke-virtual {p0}, Lo0/j;->t()F

    .line 14
    move-result v3

    .line 15
    invoke-virtual {p0}, Lo0/j;->B()F

    .line 18
    move-result p0

    .line 19
    invoke-direct {v0, v1, v2, v3, p0}, Lo0/j;-><init>(FFFF)V

    .line 22
    return-object v0
.end method

.method public static final t(Landroidx/compose/ui/focus/z0;ILo0/j;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;
    .locals 8
    .param p0    # Landroidx/compose/ui/focus/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lo0/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/focus/z0;",
            "I",
            "Lo0/j;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/focus/z0;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Boolean;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/focus/z0;->uc()Landroidx/compose/ui/focus/w0;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/focus/j1$a;->a:[I

    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 13
    const/4 v2, 0x4

    .line 14
    const/4 v3, 0x3

    .line 15
    const/4 v4, 0x2

    .line 16
    const/4 v5, 0x1

    .line 17
    if-eq v0, v5, :cond_4

    .line 19
    if-eq v0, v4, :cond_3

    .line 21
    if-eq v0, v3, :cond_3

    .line 23
    if-ne v0, v2, :cond_2

    .line 25
    invoke-virtual {p0}, Landroidx/compose/ui/focus/z0;->qc()Landroidx/compose/ui/focus/c0;

    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroidx/compose/ui/focus/e0;

    .line 31
    invoke-virtual {v0}, Landroidx/compose/ui/focus/e0;->Z()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 37
    invoke-interface {p3, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Ljava/lang/Boolean;

    .line 43
    return-object p0

    .line 44
    :cond_0
    if-nez p2, :cond_1

    .line 46
    invoke-static {p0, p1, p3}, Landroidx/compose/ui/focus/j1;->k(Landroidx/compose/ui/focus/z0;ILkotlin/jvm/functions/Function1;)Z

    .line 49
    move-result p0

    .line 50
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :cond_1
    invoke-static {p0, p2, p1, p3}, Landroidx/compose/ui/focus/j1;->r(Landroidx/compose/ui/focus/z0;Lo0/j;ILkotlin/jvm/functions/Function1;)Z

    .line 58
    move-result p0

    .line 59
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 62
    move-result-object p0

    .line 63
    return-object p0

    .line 64
    :cond_2
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 66
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 69
    throw p0

    .line 70
    :cond_3
    invoke-static {p0, p1, p3}, Landroidx/compose/ui/focus/j1;->k(Landroidx/compose/ui/focus/z0;ILkotlin/jvm/functions/Function1;)Z

    .line 73
    move-result p0

    .line 74
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 77
    move-result-object p0

    .line 78
    return-object p0

    .line 79
    :cond_4
    invoke-static {p0}, Landroidx/compose/ui/focus/c1;->f(Landroidx/compose/ui/focus/z0;)Landroidx/compose/ui/focus/z0;

    .line 82
    move-result-object v0

    .line 83
    const-string v6, "ActiveParent must have a focusedChild"

    .line 85
    if-eqz v0, :cond_b

    .line 87
    invoke-virtual {v0}, Landroidx/compose/ui/focus/z0;->uc()Landroidx/compose/ui/focus/w0;

    .line 90
    move-result-object v7

    .line 91
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 94
    move-result v7

    .line 95
    aget v1, v1, v7

    .line 97
    if-eq v1, v5, :cond_8

    .line 99
    if-eq v1, v4, :cond_6

    .line 101
    if-eq v1, v3, :cond_6

    .line 103
    if-eq v1, v2, :cond_5

    .line 105
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 107
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 110
    throw p0

    .line 111
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 113
    invoke-direct {p0, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 116
    throw p0

    .line 117
    :cond_6
    if-nez p2, :cond_7

    .line 119
    invoke-static {v0}, Landroidx/compose/ui/focus/c1;->d(Landroidx/compose/ui/focus/z0;)Lo0/j;

    .line 122
    move-result-object p2

    .line 123
    :cond_7
    invoke-static {p0, p2, p1, p3}, Landroidx/compose/ui/focus/j1;->l(Landroidx/compose/ui/focus/z0;Lo0/j;ILkotlin/jvm/functions/Function1;)Z

    .line 126
    move-result p0

    .line 127
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 130
    move-result-object p0

    .line 131
    return-object p0

    .line 132
    :cond_8
    invoke-static {v0, p1, p2, p3}, Landroidx/compose/ui/focus/j1;->t(Landroidx/compose/ui/focus/z0;ILo0/j;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;

    .line 135
    move-result-object v1

    .line 136
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 138
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 141
    move-result v2

    .line 142
    if-nez v2, :cond_9

    .line 144
    return-object v1

    .line 145
    :cond_9
    if-nez p2, :cond_a

    .line 147
    invoke-static {v0}, Landroidx/compose/ui/focus/j1;->b(Landroidx/compose/ui/focus/z0;)Landroidx/compose/ui/focus/z0;

    .line 150
    move-result-object p2

    .line 151
    invoke-static {p2}, Landroidx/compose/ui/focus/c1;->d(Landroidx/compose/ui/focus/z0;)Lo0/j;

    .line 154
    move-result-object p2

    .line 155
    :cond_a
    invoke-static {p0, p2, p1, p3}, Landroidx/compose/ui/focus/j1;->l(Landroidx/compose/ui/focus/z0;Lo0/j;ILkotlin/jvm/functions/Function1;)Z

    .line 158
    move-result p0

    .line 159
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 162
    move-result-object p0

    .line 163
    return-object p0

    .line 164
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 166
    invoke-direct {p0, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 169
    throw p0
.end method
