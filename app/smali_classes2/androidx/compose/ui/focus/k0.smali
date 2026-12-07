.class public final Landroidx/compose/ui/focus/k0;
.super Ljava/lang/Object;
.source "FocusRequester.kt"


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/focus/k0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFocusRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusRequester.kt\nandroidx/compose/ui/focus/FocusRequester\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 9 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,280:1\n262#1:284\n263#1,2:286\n265#1,5:289\n270#1:299\n271#1,5:337\n276#1:394\n277#1:398\n1107#2:281\n1085#2,2:282\n1107#2:312\n1085#2,2:313\n1107#2:454\n1085#2,2:455\n1#3:285\n1#3:435\n516#4:288\n424#4,5:294\n519#4:318\n44#4:320\n429#4,3:395\n516#4:399\n424#4,8:400\n516#4:408\n424#4,8:409\n516#4:417\n424#4,8:418\n516#4:426\n424#4,8:427\n516#4:436\n424#4,5:437\n519#4:460\n44#4:462\n429#4,3:525\n119#5:300\n119#5:442\n321#6,5:301\n159#6:306\n160#6:311\n161#6,3:315\n164#6:319\n165#6,9:321\n573#6:330\n586#6,6:331\n592#6,3:342\n589#6,9:345\n602#6,2:355\n604#6,17:360\n621#6,8:380\n174#6,6:388\n321#6,5:443\n159#6:448\n160#6:453\n161#6,3:457\n164#6:461\n165#6,9:463\n573#6:472\n586#6,12:473\n602#6,2:486\n604#6,17:491\n621#6,8:511\n174#6,6:519\n57#7,4:307\n57#7,4:449\n247#8:354\n247#8:485\n240#9,3:357\n243#9,3:377\n240#9,3:488\n243#9,3:508\n*S KotlinDebug\n*F\n+ 1 FocusRequester.kt\nandroidx/compose/ui/focus/FocusRequester\n*L\n84#1:284\n84#1:286,2\n84#1:289,5\n84#1:299\n84#1:337,5\n84#1:394\n84#1:398\n54#1:281\n54#1:282,2\n84#1:312\n84#1:313,2\n270#1:454\n270#1:455,2\n84#1:285\n84#1:288\n84#1:294,5\n84#1:318\n84#1:320\n84#1:395,3\n102#1:399\n106#1:400,8\n128#1:408\n132#1:409,8\n157#1:417\n161#1:418,8\n175#1:426\n180#1:427,8\n264#1:436\n269#1:437,5\n270#1:460\n270#1:462\n269#1:525,3\n84#1:300\n270#1:442\n84#1:301,5\n84#1:306\n84#1:311\n84#1:315,3\n84#1:319\n84#1:321,9\n84#1:330\n84#1:331,6\n84#1:342,3\n84#1:345,9\n84#1:355,2\n84#1:360,17\n84#1:380,8\n84#1:388,6\n270#1:443,5\n270#1:448\n270#1:453\n270#1:457,3\n270#1:461\n270#1:463,9\n270#1:472\n270#1:473,12\n270#1:486,2\n270#1:491,17\n270#1:511,8\n270#1:519,6\n84#1:307,4\n270#1:449,4\n84#1:354\n270#1:485\n84#1:357,3\n84#1:377,3\n270#1:488,3\n270#1:508,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0017B\t\u0008\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\r\u0010\r\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\r\u0010\u000cJ\r\u0010\u000e\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000e\u0010\u000cJ\r\u0010\u000f\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000f\u0010\u000cJ$\u0010\u0013\u001a\u00020\u00082\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00080\u0010H\u0080\u0008\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R \u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00158\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001d"
    }
    d2 = {
        "Landroidx/compose/ui/focus/k0;",
        "",
        "<init>",
        "()V",
        "",
        "h",
        "Landroidx/compose/ui/focus/h;",
        "focusDirection",
        "",
        "i",
        "(I)Z",
        "d",
        "()Z",
        "f",
        "l",
        "k",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/focus/z0;",
        "onFound",
        "e",
        "(Lkotlin/jvm/functions/Function1;)Z",
        "Landroidx/compose/runtime/collection/d;",
        "Landroidx/compose/ui/focus/p0;",
        "a",
        "Landroidx/compose/runtime/collection/d;",
        "g",
        "()Landroidx/compose/runtime/collection/d;",
        "focusRequesterNodes",
        "b",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nFocusRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusRequester.kt\nandroidx/compose/ui/focus/FocusRequester\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 9 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,280:1\n262#1:284\n263#1,2:286\n265#1,5:289\n270#1:299\n271#1,5:337\n276#1:394\n277#1:398\n1107#2:281\n1085#2,2:282\n1107#2:312\n1085#2,2:313\n1107#2:454\n1085#2,2:455\n1#3:285\n1#3:435\n516#4:288\n424#4,5:294\n519#4:318\n44#4:320\n429#4,3:395\n516#4:399\n424#4,8:400\n516#4:408\n424#4,8:409\n516#4:417\n424#4,8:418\n516#4:426\n424#4,8:427\n516#4:436\n424#4,5:437\n519#4:460\n44#4:462\n429#4,3:525\n119#5:300\n119#5:442\n321#6,5:301\n159#6:306\n160#6:311\n161#6,3:315\n164#6:319\n165#6,9:321\n573#6:330\n586#6,6:331\n592#6,3:342\n589#6,9:345\n602#6,2:355\n604#6,17:360\n621#6,8:380\n174#6,6:388\n321#6,5:443\n159#6:448\n160#6:453\n161#6,3:457\n164#6:461\n165#6,9:463\n573#6:472\n586#6,12:473\n602#6,2:486\n604#6,17:491\n621#6,8:511\n174#6,6:519\n57#7,4:307\n57#7,4:449\n247#8:354\n247#8:485\n240#9,3:357\n243#9,3:377\n240#9,3:488\n243#9,3:508\n*S KotlinDebug\n*F\n+ 1 FocusRequester.kt\nandroidx/compose/ui/focus/FocusRequester\n*L\n84#1:284\n84#1:286,2\n84#1:289,5\n84#1:299\n84#1:337,5\n84#1:394\n84#1:398\n54#1:281\n54#1:282,2\n84#1:312\n84#1:313,2\n270#1:454\n270#1:455,2\n84#1:285\n84#1:288\n84#1:294,5\n84#1:318\n84#1:320\n84#1:395,3\n102#1:399\n106#1:400,8\n128#1:408\n132#1:409,8\n157#1:417\n161#1:418,8\n175#1:426\n180#1:427,8\n264#1:436\n269#1:437,5\n270#1:460\n270#1:462\n269#1:525,3\n84#1:300\n270#1:442\n84#1:301,5\n84#1:306\n84#1:311\n84#1:315,3\n84#1:319\n84#1:321,9\n84#1:330\n84#1:331,6\n84#1:342,3\n84#1:345,9\n84#1:355,2\n84#1:360,17\n84#1:380,8\n84#1:388,6\n270#1:443,5\n270#1:448\n270#1:453\n270#1:457,3\n270#1:461\n270#1:463,9\n270#1:472\n270#1:473,12\n270#1:486,2\n270#1:491,17\n270#1:511,8\n270#1:519,6\n84#1:307,4\n270#1:449,4\n84#1:354\n270#1:485\n84#1:357,3\n84#1:377,3\n270#1:488,3\n270#1:508,3\n*E\n"
    }
.end annotation


# static fields
.field public static final b:Landroidx/compose/ui/focus/k0$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final c:I

.field private static final d:Landroidx/compose/ui/focus/k0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:Landroidx/compose/ui/focus/k0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final f:Landroidx/compose/ui/focus/k0;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/compose/runtime/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/ui/focus/p0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/focus/k0$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 8
    new-instance v0, Landroidx/compose/ui/focus/k0;

    .line 10
    invoke-direct {v0}, Landroidx/compose/ui/focus/k0;-><init>()V

    .line 13
    sput-object v0, Landroidx/compose/ui/focus/k0;->d:Landroidx/compose/ui/focus/k0;

    .line 15
    new-instance v0, Landroidx/compose/ui/focus/k0;

    .line 17
    invoke-direct {v0}, Landroidx/compose/ui/focus/k0;-><init>()V

    .line 20
    sput-object v0, Landroidx/compose/ui/focus/k0;->e:Landroidx/compose/ui/focus/k0;

    .line 22
    new-instance v0, Landroidx/compose/ui/focus/k0;

    .line 24
    invoke-direct {v0}, Landroidx/compose/ui/focus/k0;-><init>()V

    .line 27
    sput-object v0, Landroidx/compose/ui/focus/k0;->f:Landroidx/compose/ui/focus/k0;

    .line 29
    return-void
.end method

.method public constructor <init>()V
    .locals 3
    .annotation build Ld0/d;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/compose/runtime/collection/d;

    .line 6
    const/16 v1, 0x10

    .line 8
    new-array v1, v1, [Landroidx/compose/ui/focus/p0;

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v0, v1, v2}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 14
    iput-object v0, p0, Landroidx/compose/ui/focus/k0;->a:Landroidx/compose/runtime/collection/d;

    .line 16
    return-void
.end method

.method public static final synthetic a()Landroidx/compose/ui/focus/k0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/k0;->e:Landroidx/compose/ui/focus/k0;

    .line 3
    return-object v0
.end method

.method public static final synthetic b()Landroidx/compose/ui/focus/k0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/k0;->d:Landroidx/compose/ui/focus/k0;

    .line 3
    return-object v0
.end method

.method public static final synthetic c()Landroidx/compose/ui/focus/k0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/k0;->f:Landroidx/compose/ui/focus/k0;

    .line 3
    return-object v0
.end method

.method public static j(Landroidx/compose/ui/focus/k0;IILjava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/focus/h;->b()I

    .line 13
    move-result p1

    .line 14
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/ui/focus/k0;->i(I)Z

    .line 17
    move-result p0

    .line 18
    return p0
.end method


# virtual methods
.method public final d()Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/k0;->a:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 10
    const-string v0, "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"

    .line 12
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 14
    invoke-virtual {v2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 17
    return v1

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/focus/k0;->a:Landroidx/compose/runtime/collection/d;

    .line 20
    iget-object v2, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 22
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 25
    move-result v0

    .line 26
    move v3, v1

    .line 27
    :goto_0
    if-ge v3, v0, :cond_2

    .line 29
    aget-object v4, v2, v3

    .line 31
    check-cast v4, Landroidx/compose/ui/focus/p0;

    .line 33
    invoke-static {v4}, Landroidx/compose/ui/focus/q0;->a(Landroidx/compose/ui/focus/p0;)Z

    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_1

    .line 39
    const/4 v0, 0x1

    .line 40
    return v0

    .line 41
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    return v1
.end method

.method public final e(Lkotlin/jvm/functions/Function1;)Z
    .locals 14
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/focus/z0;",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    sget-object v0, Landroidx/compose/ui/focus/k0;->d:Landroidx/compose/ui/focus/k0;

    .line 8
    const-string v1, "\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n"

    .line 10
    if-eq p0, v0, :cond_10

    .line 12
    sget-object v0, Landroidx/compose/ui/focus/k0;->e:Landroidx/compose/ui/focus/k0;

    .line 14
    if-eq p0, v0, :cond_f

    .line 16
    iget-object v0, p0, Landroidx/compose/ui/focus/k0;->a:Landroidx/compose/runtime/collection/d;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x0

    .line 23
    if-nez v0, :cond_0

    .line 25
    const-string p1, "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"

    .line 27
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 29
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 32
    return v1

    .line 33
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/focus/k0;->a:Landroidx/compose/runtime/collection/d;

    .line 35
    iget-object v2, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 37
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 40
    move-result v0

    .line 41
    move v3, v1

    .line 42
    move v4, v3

    .line 43
    :goto_0
    if-ge v3, v0, :cond_e

    .line 45
    aget-object v5, v2, v3

    .line 47
    check-cast v5, Landroidx/compose/ui/focus/p0;

    .line 49
    invoke-interface {v5}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 52
    move-result-object v6

    .line 53
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 56
    move-result v6

    .line 57
    if-nez v6, :cond_1

    .line 59
    const-string v6, "visitChildren called on an unattached node"

    .line 61
    invoke-static {v6}, Lu0/a;->i(Ljava/lang/String;)V

    .line 64
    :cond_1
    new-instance v6, Landroidx/compose/runtime/collection/d;

    .line 66
    const/16 v7, 0x10

    .line 68
    new-array v8, v7, [Landroidx/compose/ui/g0$d;

    .line 70
    invoke-direct {v6, v8, v1}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 73
    invoke-interface {v5}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 76
    move-result-object v8

    .line 77
    invoke-virtual {v8}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 80
    move-result-object v8

    .line 81
    if-nez v8, :cond_2

    .line 83
    invoke-interface {v5}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 86
    move-result-object v5

    .line 87
    invoke-static {v6, v5, v1}, Landroidx/compose/ui/node/k;->a(Landroidx/compose/runtime/collection/d;Landroidx/compose/ui/g0$d;Z)V

    .line 90
    goto :goto_1

    .line 91
    :cond_2
    invoke-virtual {v6, v8}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 94
    :cond_3
    :goto_1
    invoke-virtual {v6}, Landroidx/compose/runtime/collection/d;->J()I

    .line 97
    move-result v5

    .line 98
    if-eqz v5, :cond_d

    .line 100
    const/4 v5, 0x1

    .line 101
    invoke-static {v6, v5}, Landroidx/compose/foundation/gestures/i0;->a(Landroidx/compose/runtime/collection/d;I)Ljava/lang/Object;

    .line 104
    move-result-object v8

    .line 105
    check-cast v8, Landroidx/compose/ui/g0$d;

    .line 107
    invoke-virtual {v8}, Landroidx/compose/ui/g0$d;->yb()I

    .line 110
    move-result v9

    .line 111
    and-int/lit16 v9, v9, 0x400

    .line 113
    if-nez v9, :cond_4

    .line 115
    invoke-static {v6, v8, v1}, Landroidx/compose/ui/node/k;->a(Landroidx/compose/runtime/collection/d;Landroidx/compose/ui/g0$d;Z)V

    .line 118
    goto :goto_1

    .line 119
    :cond_4
    :goto_2
    if-eqz v8, :cond_3

    .line 121
    invoke-virtual {v8}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 124
    move-result v9

    .line 125
    and-int/lit16 v9, v9, 0x400

    .line 127
    if-eqz v9, :cond_c

    .line 129
    const/4 v9, 0x0

    .line 130
    move-object v10, v9

    .line 131
    :goto_3
    if-eqz v8, :cond_3

    .line 133
    instance-of v11, v8, Landroidx/compose/ui/focus/z0;

    .line 135
    if-eqz v11, :cond_5

    .line 137
    check-cast v8, Landroidx/compose/ui/focus/z0;

    .line 139
    invoke-interface {p1, v8}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    move-result-object v8

    .line 143
    check-cast v8, Ljava/lang/Boolean;

    .line 145
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 148
    move-result v8

    .line 149
    if-eqz v8, :cond_b

    .line 151
    move v4, v5

    .line 152
    goto :goto_6

    .line 153
    :cond_5
    invoke-virtual {v8}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 156
    move-result v11

    .line 157
    and-int/lit16 v11, v11, 0x400

    .line 159
    if-eqz v11, :cond_b

    .line 161
    instance-of v11, v8, Landroidx/compose/ui/node/m;

    .line 163
    if-eqz v11, :cond_b

    .line 165
    move-object v11, v8

    .line 166
    check-cast v11, Landroidx/compose/ui/node/m;

    .line 168
    invoke-virtual {v11}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 171
    move-result-object v11

    .line 172
    move v12, v1

    .line 173
    :goto_4
    if-eqz v11, :cond_a

    .line 175
    invoke-virtual {v11}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 178
    move-result v13

    .line 179
    and-int/lit16 v13, v13, 0x400

    .line 181
    if-eqz v13, :cond_9

    .line 183
    add-int/lit8 v12, v12, 0x1

    .line 185
    if-ne v12, v5, :cond_6

    .line 187
    move-object v8, v11

    .line 188
    goto :goto_5

    .line 189
    :cond_6
    if-nez v10, :cond_7

    .line 191
    new-instance v10, Landroidx/compose/runtime/collection/d;

    .line 193
    new-array v13, v7, [Landroidx/compose/ui/g0$d;

    .line 195
    invoke-direct {v10, v13, v1}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 198
    :cond_7
    if-eqz v8, :cond_8

    .line 200
    invoke-virtual {v10, v8}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 203
    move-object v8, v9

    .line 204
    :cond_8
    invoke-virtual {v10, v11}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 207
    :cond_9
    :goto_5
    invoke-virtual {v11}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 210
    move-result-object v11

    .line 211
    goto :goto_4

    .line 212
    :cond_a
    if-ne v12, v5, :cond_b

    .line 214
    goto :goto_3

    .line 215
    :cond_b
    invoke-static {v10}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 218
    move-result-object v8

    .line 219
    goto :goto_3

    .line 220
    :cond_c
    invoke-virtual {v8}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 223
    move-result-object v8

    .line 224
    goto :goto_2

    .line 225
    :cond_d
    :goto_6
    add-int/lit8 v3, v3, 0x1

    .line 227
    goto/16 :goto_0

    .line 229
    :cond_e
    return v4

    .line 230
    :cond_f
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 232
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 235
    throw p1

    .line 236
    :cond_10
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 238
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 241
    throw p1
.end method

.method public final f()Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/k0;->a:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 10
    const-string v0, "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"

    .line 12
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 14
    invoke-virtual {v2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 17
    return v1

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/focus/k0;->a:Landroidx/compose/runtime/collection/d;

    .line 20
    iget-object v2, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 22
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 25
    move-result v0

    .line 26
    move v3, v1

    .line 27
    :goto_0
    if-ge v3, v0, :cond_2

    .line 29
    aget-object v4, v2, v3

    .line 31
    check-cast v4, Landroidx/compose/ui/focus/p0;

    .line 33
    invoke-static {v4}, Landroidx/compose/ui/focus/q0;->b(Landroidx/compose/ui/focus/p0;)Z

    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_1

    .line 39
    const/4 v0, 0x1

    .line 40
    return v0

    .line 41
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    return v1
.end method

.method public final g()Landroidx/compose/runtime/collection/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/ui/focus/p0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/k0;->a:Landroidx/compose/runtime/collection/d;

    .line 3
    return-object v0
.end method

.method public final h()V
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "use the version the has a FocusDirection"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "this.requestFocus()"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/h;->b()I

    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0, v0}, Landroidx/compose/ui/focus/k0;->i(I)Z

    .line 13
    return-void
.end method

.method public final i(I)Z
    .locals 14

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    sget-object v0, Landroidx/compose/ui/focus/k0;->d:Landroidx/compose/ui/focus/k0;

    .line 8
    const-string v1, "\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n"

    .line 10
    if-eq p0, v0, :cond_10

    .line 12
    sget-object v0, Landroidx/compose/ui/focus/k0;->e:Landroidx/compose/ui/focus/k0;

    .line 14
    if-eq p0, v0, :cond_f

    .line 16
    iget-object v0, p0, Landroidx/compose/ui/focus/k0;->a:Landroidx/compose/runtime/collection/d;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x0

    .line 23
    if-nez v0, :cond_0

    .line 25
    const-string p1, "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"

    .line 27
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 29
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 32
    return v1

    .line 33
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/focus/k0;->a:Landroidx/compose/runtime/collection/d;

    .line 35
    iget-object v2, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 37
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 40
    move-result v0

    .line 41
    move v3, v1

    .line 42
    move v4, v3

    .line 43
    :goto_0
    if-ge v3, v0, :cond_e

    .line 45
    aget-object v5, v2, v3

    .line 47
    check-cast v5, Landroidx/compose/ui/focus/p0;

    .line 49
    invoke-interface {v5}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 52
    move-result-object v6

    .line 53
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 56
    move-result v6

    .line 57
    if-nez v6, :cond_1

    .line 59
    const-string v6, "visitChildren called on an unattached node"

    .line 61
    invoke-static {v6}, Lu0/a;->i(Ljava/lang/String;)V

    .line 64
    :cond_1
    new-instance v6, Landroidx/compose/runtime/collection/d;

    .line 66
    const/16 v7, 0x10

    .line 68
    new-array v8, v7, [Landroidx/compose/ui/g0$d;

    .line 70
    invoke-direct {v6, v8, v1}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 73
    invoke-interface {v5}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 76
    move-result-object v8

    .line 77
    invoke-virtual {v8}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 80
    move-result-object v8

    .line 81
    if-nez v8, :cond_2

    .line 83
    invoke-interface {v5}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 86
    move-result-object v5

    .line 87
    invoke-static {v6, v5, v1}, Landroidx/compose/ui/node/k;->a(Landroidx/compose/runtime/collection/d;Landroidx/compose/ui/g0$d;Z)V

    .line 90
    goto :goto_1

    .line 91
    :cond_2
    invoke-virtual {v6, v8}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 94
    :cond_3
    :goto_1
    invoke-virtual {v6}, Landroidx/compose/runtime/collection/d;->J()I

    .line 97
    move-result v5

    .line 98
    if-eqz v5, :cond_d

    .line 100
    const/4 v5, 0x1

    .line 101
    invoke-static {v6, v5}, Landroidx/compose/foundation/gestures/i0;->a(Landroidx/compose/runtime/collection/d;I)Ljava/lang/Object;

    .line 104
    move-result-object v8

    .line 105
    check-cast v8, Landroidx/compose/ui/g0$d;

    .line 107
    invoke-virtual {v8}, Landroidx/compose/ui/g0$d;->yb()I

    .line 110
    move-result v9

    .line 111
    and-int/lit16 v9, v9, 0x400

    .line 113
    if-nez v9, :cond_4

    .line 115
    invoke-static {v6, v8, v1}, Landroidx/compose/ui/node/k;->a(Landroidx/compose/runtime/collection/d;Landroidx/compose/ui/g0$d;Z)V

    .line 118
    goto :goto_1

    .line 119
    :cond_4
    :goto_2
    if-eqz v8, :cond_3

    .line 121
    invoke-virtual {v8}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 124
    move-result v9

    .line 125
    and-int/lit16 v9, v9, 0x400

    .line 127
    if-eqz v9, :cond_c

    .line 129
    const/4 v9, 0x0

    .line 130
    move-object v10, v9

    .line 131
    :goto_3
    if-eqz v8, :cond_3

    .line 133
    instance-of v11, v8, Landroidx/compose/ui/focus/z0;

    .line 135
    if-eqz v11, :cond_5

    .line 137
    check-cast v8, Landroidx/compose/ui/focus/z0;

    .line 139
    invoke-virtual {v8, p1}, Landroidx/compose/ui/focus/z0;->n6(I)Z

    .line 142
    move-result v8

    .line 143
    if-eqz v8, :cond_b

    .line 145
    move v4, v5

    .line 146
    goto :goto_6

    .line 147
    :cond_5
    invoke-virtual {v8}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 150
    move-result v11

    .line 151
    and-int/lit16 v11, v11, 0x400

    .line 153
    if-eqz v11, :cond_b

    .line 155
    instance-of v11, v8, Landroidx/compose/ui/node/m;

    .line 157
    if-eqz v11, :cond_b

    .line 159
    move-object v11, v8

    .line 160
    check-cast v11, Landroidx/compose/ui/node/m;

    .line 162
    invoke-virtual {v11}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 165
    move-result-object v11

    .line 166
    move v12, v1

    .line 167
    :goto_4
    if-eqz v11, :cond_a

    .line 169
    invoke-virtual {v11}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 172
    move-result v13

    .line 173
    and-int/lit16 v13, v13, 0x400

    .line 175
    if-eqz v13, :cond_9

    .line 177
    add-int/lit8 v12, v12, 0x1

    .line 179
    if-ne v12, v5, :cond_6

    .line 181
    move-object v8, v11

    .line 182
    goto :goto_5

    .line 183
    :cond_6
    if-nez v10, :cond_7

    .line 185
    new-instance v10, Landroidx/compose/runtime/collection/d;

    .line 187
    new-array v13, v7, [Landroidx/compose/ui/g0$d;

    .line 189
    invoke-direct {v10, v13, v1}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 192
    :cond_7
    if-eqz v8, :cond_8

    .line 194
    invoke-virtual {v10, v8}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 197
    move-object v8, v9

    .line 198
    :cond_8
    invoke-virtual {v10, v11}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 201
    :cond_9
    :goto_5
    invoke-virtual {v11}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 204
    move-result-object v11

    .line 205
    goto :goto_4

    .line 206
    :cond_a
    if-ne v12, v5, :cond_b

    .line 208
    goto :goto_3

    .line 209
    :cond_b
    invoke-static {v10}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 212
    move-result-object v8

    .line 213
    goto :goto_3

    .line 214
    :cond_c
    invoke-virtual {v8}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 217
    move-result-object v8

    .line 218
    goto :goto_2

    .line 219
    :cond_d
    :goto_6
    add-int/lit8 v3, v3, 0x1

    .line 221
    goto/16 :goto_0

    .line 223
    :cond_e
    return v4

    .line 224
    :cond_f
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 226
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 229
    throw p1

    .line 230
    :cond_10
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 232
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 235
    throw p1
.end method

.method public final k()Z
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/k0;->a:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 10
    const-string v0, "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"

    .line 12
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 14
    invoke-virtual {v2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 17
    return v1

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/focus/k0;->a:Landroidx/compose/runtime/collection/d;

    .line 20
    iget-object v2, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 22
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 25
    move-result v0

    .line 26
    move v3, v1

    .line 27
    move v4, v3

    .line 28
    :goto_0
    if-ge v3, v0, :cond_3

    .line 30
    aget-object v5, v2, v3

    .line 32
    check-cast v5, Landroidx/compose/ui/focus/p0;

    .line 34
    invoke-static {v5}, Landroidx/compose/ui/focus/q0;->e(Landroidx/compose/ui/focus/p0;)Z

    .line 37
    move-result v5

    .line 38
    if-nez v5, :cond_2

    .line 40
    if-eqz v4, :cond_1

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move v4, v1

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    :goto_1
    const/4 v4, 0x1

    .line 46
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_3
    return v4
.end method

.method public final l()Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/k0;->a:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 10
    const-string v0, "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"

    .line 12
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 14
    invoke-virtual {v2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 17
    return v1

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/focus/k0;->a:Landroidx/compose/runtime/collection/d;

    .line 20
    iget-object v2, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 22
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 25
    move-result v0

    .line 26
    move v3, v1

    .line 27
    :goto_0
    if-ge v3, v0, :cond_2

    .line 29
    aget-object v4, v2, v3

    .line 31
    check-cast v4, Landroidx/compose/ui/focus/p0;

    .line 33
    invoke-static {v4}, Landroidx/compose/ui/focus/q0;->f(Landroidx/compose/ui/focus/p0;)Z

    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_1

    .line 39
    const/4 v0, 0x1

    .line 40
    return v0

    .line 41
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    return v1
.end method
