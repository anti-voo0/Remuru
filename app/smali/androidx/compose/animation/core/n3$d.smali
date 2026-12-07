.class public final Landroidx/compose/animation/core/n3$d;
.super Ljava/lang/Object;
.source "Transition.kt"

# interfaces
.implements Landroidx/compose/runtime/d9;


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/animation/core/n3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "V:",
        "Landroidx/compose/animation/core/v;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/compose/runtime/d9<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition$TransitionAnimationState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotLongStateKt__SnapshotLongStateKt\n*L\n1#1,2188:1\n85#2:2189\n117#2,2:2190\n85#2:2192\n117#2,2:2193\n85#2:2195\n117#2,2:2196\n85#2:2198\n117#2,2:2199\n85#2:2204\n117#2,2:2205\n80#3:2201\n113#3,2:2202\n79#4:2207\n112#4,2:2208\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition$TransitionAnimationState\n*L\n1330#1:2189\n1330#1:2190,2\n1338#1:2192\n1338#1:2193,2\n1346#1:2195\n1346#1:2196,2\n1360#1:2198\n1360#1:2199,2\n1373#1:2204\n1373#1:2205,2\n1361#1:2201\n1361#1:2202,2\n1377#1:2207\n1377#1:2208,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\t\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u00080\u0008\u0087\u0004\u0018\u0000*\u0004\u0008\u0001\u0010\u0001*\u0008\u0008\u0002\u0010\u0003*\u00020\u00022\u0008\u0012\u0004\u0012\u00028\u00010\u0004B5\u0008\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00028\u0002\u0012\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ#\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0005\u001a\u00028\u00012\u0008\u0008\u0002\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\rH\u0000\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0000\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0000\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008$\u0010\u001aJ\u000f\u0010%\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008%\u0010&J%\u0010*\u001a\u00020\u000f2\u0006\u0010\'\u001a\u00028\u00012\u000c\u0010)\u001a\u0008\u0012\u0004\u0012\u00028\u00010(H\u0000\u00a2\u0006\u0004\u0008*\u0010+J-\u0010,\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00028\u00012\u0006\u0010\'\u001a\u00028\u00012\u000c\u0010)\u001a\u0008\u0012\u0004\u0012\u00028\u00010(H\u0000\u00a2\u0006\u0004\u0008,\u0010-R#\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008.\u0010/\u001a\u0004\u00080\u00101R\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u00082\u00103\u001a\u0004\u00084\u0010&R+\u0010\'\u001a\u00028\u00012\u0006\u00105\u001a\u00028\u00018B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008$\u00106\u001a\u0004\u00087\u00108\"\u0004\u00089\u0010:R\u001a\u0010>\u001a\u0008\u0012\u0004\u0012\u00028\u00010;8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008<\u0010=R7\u0010)\u001a\u0008\u0012\u0004\u0012\u00028\u00010(2\u000c\u00105\u001a\u0008\u0012\u0004\u0012\u00028\u00010(8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008?\u00106\u001a\u0004\u0008@\u0010A\"\u0004\u0008B\u0010CRC\u0010J\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020D2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020D8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008E\u00106\u001a\u0004\u0008F\u0010G\"\u0004\u0008H\u0010IR$\u0010P\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008K\u0010L\u001a\u0004\u0008M\u0010N\"\u0004\u0008O\u0010#R$\u0010S\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010D8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR+\u0010Y\u001a\u00020\r2\u0006\u00105\u001a\u00020\r8@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008T\u00106\u001a\u0004\u0008U\u0010V\"\u0004\u0008W\u0010XR+\u0010_\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\u001c8@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008Z\u0010[\u001a\u0004\u0008\\\u0010]\"\u0004\u0008^\u0010\u001fR\u0016\u0010a\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008`\u00107R+\u0010e\u001a\u00028\u00012\u0006\u00105\u001a\u00028\u00018V@PX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008b\u00106\u001a\u0004\u0008c\u00108\"\u0004\u0008d\u0010:R\u0016\u0010h\u001a\u00028\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008f\u0010gR+\u0010n\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u00128@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008i\u0010j\u001a\u0004\u0008k\u0010l\"\u0004\u0008m\u0010\u0018R\u0016\u0010p\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008o\u00107R\u001a\u0010s\u001a\u0008\u0012\u0004\u0012\u00028\u00010(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008q\u0010r\u00a8\u0006t"
    }
    d2 = {
        "Landroidx/compose/animation/core/n3$d;",
        "T",
        "Landroidx/compose/animation/core/v;",
        "V",
        "Landroidx/compose/runtime/d9;",
        "initialValue",
        "initialVelocityVector",
        "Landroidx/compose/animation/core/b4;",
        "typeConverter",
        "",
        "label",
        "<init>",
        "(Landroidx/compose/animation/core/n3;Ljava/lang/Object;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/b4;Ljava/lang/String;)V",
        "",
        "isInterrupted",
        "",
        "s0",
        "(Ljava/lang/Object;Z)V",
        "",
        "playTimeNanos",
        "scaleToEnd",
        "c0",
        "(JZ)V",
        "f0",
        "(J)V",
        "v0",
        "()V",
        "d0",
        "",
        "fraction",
        "e0",
        "(F)V",
        "Landroidx/compose/animation/core/l2$b;",
        "animationState",
        "k0",
        "(Landroidx/compose/animation/core/l2$b;)V",
        "c",
        "toString",
        "()Ljava/lang/String;",
        "targetValue",
        "Landroidx/compose/animation/core/z0;",
        "animationSpec",
        "w0",
        "(Ljava/lang/Object;Landroidx/compose/animation/core/z0;)V",
        "u0",
        "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/z0;)V",
        "a",
        "Landroidx/compose/animation/core/b4;",
        "a0",
        "()Landroidx/compose/animation/core/b4;",
        "b",
        "Ljava/lang/String;",
        "X",
        "<set-?>",
        "Landroidx/compose/runtime/e5;",
        "Z",
        "()Ljava/lang/Object;",
        "n0",
        "(Ljava/lang/Object;)V",
        "Landroidx/compose/animation/core/s2;",
        "d",
        "Landroidx/compose/animation/core/s2;",
        "defaultSpring",
        "e",
        "z",
        "()Landroidx/compose/animation/core/z0;",
        "h0",
        "(Landroidx/compose/animation/core/z0;)V",
        "Landroidx/compose/animation/core/i3;",
        "f",
        "w",
        "()Landroidx/compose/animation/core/i3;",
        "g0",
        "(Landroidx/compose/animation/core/i3;)V",
        "animation",
        "g",
        "Landroidx/compose/animation/core/l2$b;",
        "Q",
        "()Landroidx/compose/animation/core/l2$b;",
        "l0",
        "initialValueState",
        "h",
        "Landroidx/compose/animation/core/i3;",
        "initialValueAnimation",
        "i",
        "b0",
        "()Z",
        "j0",
        "(Z)V",
        "isFinished",
        "j",
        "Landroidx/compose/runtime/b5;",
        "Y",
        "()F",
        "m0",
        "resetSnapValue",
        "k",
        "useOnlyInitialValue",
        "l",
        "getValue",
        "o0",
        "value",
        "m",
        "Landroidx/compose/animation/core/v;",
        "velocityVector",
        "n",
        "Landroidx/compose/runtime/d5;",
        "M",
        "()J",
        "i0",
        "durationNanos",
        "o",
        "isSeeking",
        "p",
        "Landroidx/compose/animation/core/z0;",
        "interruptionSpec",
        "animation-core"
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
        "SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition$TransitionAnimationState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotLongStateKt__SnapshotLongStateKt\n*L\n1#1,2188:1\n85#2:2189\n117#2,2:2190\n85#2:2192\n117#2,2:2193\n85#2:2195\n117#2,2:2196\n85#2:2198\n117#2,2:2199\n85#2:2204\n117#2,2:2205\n80#3:2201\n113#3,2:2202\n79#4:2207\n112#4,2:2208\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition$TransitionAnimationState\n*L\n1330#1:2189\n1330#1:2190,2\n1338#1:2192\n1338#1:2193,2\n1346#1:2195\n1346#1:2196,2\n1360#1:2198\n1360#1:2199,2\n1373#1:2204\n1373#1:2205,2\n1361#1:2201\n1361#1:2202,2\n1377#1:2207\n1377#1:2208,2\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/compose/animation/core/b4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/b4<",
            "TT;TV;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/animation/core/s2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/s2<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private g:Landroidx/compose/animation/core/l2$b;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private h:Landroidx/compose/animation/core/i3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/i3<",
            "TT;TV;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final i:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private k:Z

.field private final l:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private m:Landroidx/compose/animation/core/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final n:Landroidx/compose/runtime/d5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private o:Z

.field private final p:Landroidx/compose/animation/core/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/z0<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field final synthetic q:Landroidx/compose/animation/core/n3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n3<",
            "TS;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/animation/core/n3;Ljava/lang/Object;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/b4;Ljava/lang/String;)V
    .locals 9
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/core/b4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TV;",
            "Landroidx/compose/animation/core/b4<",
            "TT;TV;>;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/core/n3$d;->q:Landroidx/compose/animation/core/n3;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p4, p0, Landroidx/compose/animation/core/n3$d;->a:Landroidx/compose/animation/core/b4;

    .line 8
    iput-object p5, p0, Landroidx/compose/animation/core/n3$d;->b:Ljava/lang/String;

    .line 10
    const/4 p1, 0x0

    .line 11
    const/4 p5, 0x2

    .line 12
    invoke-static {p2, p1, p5, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Landroidx/compose/animation/core/n3$d;->c:Landroidx/compose/runtime/e5;

    .line 18
    const/4 v1, 0x0

    .line 19
    const/4 v2, 0x7

    .line 20
    invoke-static {v1, v1, p1, v2, p1}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 23
    move-result-object v2

    .line 24
    iput-object v2, p0, Landroidx/compose/animation/core/n3$d;->d:Landroidx/compose/animation/core/s2;

    .line 26
    invoke-static {v2, p1, p5, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 29
    move-result-object v2

    .line 30
    iput-object v2, p0, Landroidx/compose/animation/core/n3$d;->e:Landroidx/compose/runtime/e5;

    .line 32
    new-instance v3, Landroidx/compose/animation/core/i3;

    .line 34
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->z()Landroidx/compose/animation/core/z0;

    .line 37
    move-result-object v4

    .line 38
    check-cast v0, Landroidx/compose/runtime/q8;

    .line 40
    invoke-virtual {v0}, Landroidx/compose/runtime/q8;->getValue()Ljava/lang/Object;

    .line 43
    move-result-object v7

    .line 44
    move-object v6, p2

    .line 45
    move-object v8, p3

    .line 46
    move-object v5, p4

    .line 47
    invoke-direct/range {v3 .. v8}, Landroidx/compose/animation/core/i3;-><init>(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/v;)V

    .line 50
    invoke-static {v3, p1, p5, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 53
    move-result-object p2

    .line 54
    iput-object p2, p0, Landroidx/compose/animation/core/n3$d;->f:Landroidx/compose/runtime/e5;

    .line 56
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 58
    invoke-static {p2, p1, p5, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 61
    move-result-object p2

    .line 62
    iput-object p2, p0, Landroidx/compose/animation/core/n3$d;->i:Landroidx/compose/runtime/e5;

    .line 64
    const/high16 p2, -0x40800000    # -1.0f

    .line 66
    invoke-static {p2}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    .line 69
    move-result-object p2

    .line 70
    iput-object p2, p0, Landroidx/compose/animation/core/n3$d;->j:Landroidx/compose/runtime/b5;

    .line 72
    invoke-static {v6, p1, p5, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 75
    move-result-object p2

    .line 76
    iput-object p2, p0, Landroidx/compose/animation/core/n3$d;->l:Landroidx/compose/runtime/e5;

    .line 78
    iput-object v8, p0, Landroidx/compose/animation/core/n3$d;->m:Landroidx/compose/animation/core/v;

    .line 80
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 83
    move-result-object p2

    .line 84
    invoke-virtual {p2}, Landroidx/compose/animation/core/i3;->e()J

    .line 87
    move-result-wide p2

    .line 88
    invoke-static {p2, p3}, Landroidx/compose/runtime/e8;->b(J)Landroidx/compose/runtime/d5;

    .line 91
    move-result-object p2

    .line 92
    iput-object p2, p0, Landroidx/compose/animation/core/n3$d;->n:Landroidx/compose/runtime/d5;

    .line 94
    invoke-static {}, Landroidx/compose/animation/core/l5;->i()Ljava/util/Map;

    .line 97
    move-result-object p2

    .line 98
    invoke-interface {p2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    move-result-object p2

    .line 102
    check-cast p2, Ljava/lang/Float;

    .line 104
    if-eqz p2, :cond_1

    .line 106
    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    .line 109
    move-result p2

    .line 110
    invoke-interface {v5}, Landroidx/compose/animation/core/b4;->a()Lkotlin/jvm/functions/Function1;

    .line 113
    move-result-object p3

    .line 114
    invoke-interface {p3, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    move-result-object p3

    .line 118
    check-cast p3, Landroidx/compose/animation/core/v;

    .line 120
    invoke-virtual {p3}, Landroidx/compose/animation/core/v;->b()I

    .line 123
    move-result p4

    .line 124
    const/4 p5, 0x0

    .line 125
    :goto_0
    if-ge p5, p4, :cond_0

    .line 127
    invoke-virtual {p3, p5, p2}, Landroidx/compose/animation/core/v;->e(IF)V

    .line 130
    add-int/lit8 p5, p5, 0x1

    .line 132
    goto :goto_0

    .line 133
    :cond_0
    iget-object p2, p0, Landroidx/compose/animation/core/n3$d;->a:Landroidx/compose/animation/core/b4;

    .line 135
    invoke-interface {p2}, Landroidx/compose/animation/core/b4;->b()Lkotlin/jvm/functions/Function1;

    .line 138
    move-result-object p2

    .line 139
    invoke-interface {p2, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    move-result-object p2

    .line 143
    goto :goto_1

    .line 144
    :cond_1
    move-object p2, p1

    .line 145
    :goto_1
    const/4 p3, 0x3

    .line 146
    invoke-static {v1, v1, p2, p3, p1}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 149
    move-result-object p1

    .line 150
    iput-object p1, p0, Landroidx/compose/animation/core/n3$d;->p:Landroidx/compose/animation/core/z0;

    .line 152
    return-void
.end method

.method private final Z()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private final g0(Landroidx/compose/animation/core/i3;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/i3<",
            "TT;TV;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->f:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final h0(Landroidx/compose/animation/core/z0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final n0(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final s0(Ljava/lang/Object;Z)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->h:Landroidx/compose/animation/core/i3;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/animation/core/i3;->c()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v1, p0, Landroidx/compose/animation/core/n3$d;->c:Landroidx/compose/runtime/e5;

    .line 13
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    new-instance v1, Landroidx/compose/animation/core/i3;

    .line 25
    iget-object v2, p0, Landroidx/compose/animation/core/n3$d;->p:Landroidx/compose/animation/core/z0;

    .line 27
    iget-object v3, p0, Landroidx/compose/animation/core/n3$d;->a:Landroidx/compose/animation/core/b4;

    .line 29
    iget-object p2, p0, Landroidx/compose/animation/core/n3$d;->m:Landroidx/compose/animation/core/v;

    .line 31
    invoke-virtual {p2}, Landroidx/compose/animation/core/v;->c()Landroidx/compose/animation/core/v;

    .line 34
    move-result-object v6

    .line 35
    move-object v5, p1

    .line 36
    move-object v4, p1

    .line 37
    invoke-direct/range {v1 .. v6}, Landroidx/compose/animation/core/i3;-><init>(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/v;)V

    .line 40
    invoke-direct {p0, v1}, Landroidx/compose/animation/core/n3$d;->g0(Landroidx/compose/animation/core/i3;)V

    .line 43
    const/4 p1, 0x1

    .line 44
    iput-boolean p1, p0, Landroidx/compose/animation/core/n3$d;->k:Z

    .line 46
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Landroidx/compose/animation/core/i3;->e()J

    .line 53
    move-result-wide p1

    .line 54
    invoke-virtual {p0, p1, p2}, Landroidx/compose/animation/core/n3$d;->i0(J)V

    .line 57
    return-void

    .line 58
    :cond_1
    move-object v3, p1

    .line 59
    if-eqz p2, :cond_3

    .line 61
    iget-boolean p1, p0, Landroidx/compose/animation/core/n3$d;->o:Z

    .line 63
    if-nez p1, :cond_3

    .line 65
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->z()Landroidx/compose/animation/core/z0;

    .line 68
    move-result-object p1

    .line 69
    instance-of p1, p1, Landroidx/compose/animation/core/s2;

    .line 71
    if-eqz p1, :cond_2

    .line 73
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->z()Landroidx/compose/animation/core/z0;

    .line 76
    move-result-object p1

    .line 77
    goto :goto_1

    .line 78
    :cond_2
    iget-object p1, p0, Landroidx/compose/animation/core/n3$d;->p:Landroidx/compose/animation/core/z0;

    .line 80
    goto :goto_1

    .line 81
    :cond_3
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->z()Landroidx/compose/animation/core/z0;

    .line 84
    move-result-object p1

    .line 85
    :goto_1
    iget-object p2, p0, Landroidx/compose/animation/core/n3$d;->q:Landroidx/compose/animation/core/n3;

    .line 87
    invoke-virtual {p2}, Landroidx/compose/animation/core/n3;->v()J

    .line 90
    move-result-wide v0

    .line 91
    const-wide/16 v4, 0x0

    .line 93
    cmp-long p2, v0, v4

    .line 95
    if-gtz p2, :cond_4

    .line 97
    move-object v1, p1

    .line 98
    goto :goto_2

    .line 99
    :cond_4
    iget-object p2, p0, Landroidx/compose/animation/core/n3$d;->q:Landroidx/compose/animation/core/n3;

    .line 101
    invoke-virtual {p2}, Landroidx/compose/animation/core/n3;->v()J

    .line 104
    move-result-wide v0

    .line 105
    new-instance p2, Landroidx/compose/animation/core/t2;

    .line 107
    invoke-direct {p2, p1, v0, v1}, Landroidx/compose/animation/core/t2;-><init>(Landroidx/compose/animation/core/n;J)V

    .line 110
    move-object v1, p2

    .line 111
    :goto_2
    new-instance v0, Landroidx/compose/animation/core/i3;

    .line 113
    iget-object v2, p0, Landroidx/compose/animation/core/n3$d;->a:Landroidx/compose/animation/core/b4;

    .line 115
    iget-object p1, p0, Landroidx/compose/animation/core/n3$d;->c:Landroidx/compose/runtime/e5;

    .line 117
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 120
    move-result-object v4

    .line 121
    iget-object v5, p0, Landroidx/compose/animation/core/n3$d;->m:Landroidx/compose/animation/core/v;

    .line 123
    invoke-direct/range {v0 .. v5}, Landroidx/compose/animation/core/i3;-><init>(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/v;)V

    .line 126
    invoke-direct {p0, v0}, Landroidx/compose/animation/core/n3$d;->g0(Landroidx/compose/animation/core/i3;)V

    .line 129
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 132
    move-result-object p1

    .line 133
    invoke-virtual {p1}, Landroidx/compose/animation/core/i3;->e()J

    .line 136
    move-result-wide p1

    .line 137
    invoke-virtual {p0, p1, p2}, Landroidx/compose/animation/core/n3$d;->i0(J)V

    .line 140
    const/4 p1, 0x0

    .line 141
    iput-boolean p1, p0, Landroidx/compose/animation/core/n3$d;->k:Z

    .line 143
    iget-object p1, p0, Landroidx/compose/animation/core/n3$d;->q:Landroidx/compose/animation/core/n3;

    .line 145
    invoke-static {p1}, Landroidx/compose/animation/core/n3;->e(Landroidx/compose/animation/core/n3;)V

    .line 148
    return-void
.end method

.method static t0(Landroidx/compose/animation/core/n3$d;Ljava/lang/Object;ZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/compose/animation/core/n3$d;->l:Landroidx/compose/runtime/e5;

    .line 7
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 13
    if-eqz p3, :cond_1

    .line 15
    const/4 p2, 0x0

    .line 16
    :cond_1
    invoke-direct {p0, p1, p2}, Landroidx/compose/animation/core/n3$d;->s0(Ljava/lang/Object;Z)V

    .line 19
    return-void
.end method


# virtual methods
.method public final M()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->n:Landroidx/compose/runtime/d5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/z3;->j()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final Q()Landroidx/compose/animation/core/l2$b;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->g:Landroidx/compose/animation/core/l2$b;

    .line 3
    return-object v0
.end method

.method public final X()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final Y()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->j:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final a0()Landroidx/compose/animation/core/b4;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/b4<",
            "TT;TV;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->a:Landroidx/compose/animation/core/b4;

    .line 3
    return-object v0
.end method

.method public final b0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->i:Landroidx/compose/runtime/e5;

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

.method public final c()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/compose/animation/core/n3$d;->h:Landroidx/compose/animation/core/i3;

    .line 4
    iput-object v0, p0, Landroidx/compose/animation/core/n3$d;->g:Landroidx/compose/animation/core/l2$b;

    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Landroidx/compose/animation/core/n3$d;->k:Z

    .line 9
    return-void
.end method

.method public final c0(JZ)V
    .locals 0

    .prologue
    .line 1
    if-eqz p3, :cond_0

    .line 3
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroidx/compose/animation/core/i3;->e()J

    .line 10
    move-result-wide p1

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 14
    move-result-object p3

    .line 15
    invoke-virtual {p3, p1, p2}, Landroidx/compose/animation/core/i3;->g(J)Ljava/lang/Object;

    .line 18
    move-result-object p3

    .line 19
    invoke-virtual {p0, p3}, Landroidx/compose/animation/core/n3$d;->o0(Ljava/lang/Object;)V

    .line 22
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 25
    move-result-object p3

    .line 26
    invoke-virtual {p3, p1, p2}, Landroidx/compose/animation/core/i3;->i(J)Landroidx/compose/animation/core/v;

    .line 29
    move-result-object p3

    .line 30
    iput-object p3, p0, Landroidx/compose/animation/core/n3$d;->m:Landroidx/compose/animation/core/v;

    .line 32
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 35
    move-result-object p3

    .line 36
    invoke-interface {p3, p1, p2}, Landroidx/compose/animation/core/g;->d(J)Z

    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_1

    .line 42
    const/4 p1, 0x1

    .line 43
    invoke-virtual {p0, p1}, Landroidx/compose/animation/core/n3$d;->j0(Z)V

    .line 46
    :cond_1
    return-void
.end method

.method public final d0()V
    .locals 1

    .prologue
    .line 1
    const/high16 v0, -0x40000000    # -2.0f

    .line 3
    invoke-virtual {p0, v0}, Landroidx/compose/animation/core/n3$d;->m0(F)V

    .line 6
    return-void
.end method

.method public final e0(F)V
    .locals 2

    .prologue
    .line 1
    const/high16 v0, -0x3f800000    # -4.0f

    .line 3
    cmpg-float v0, p1, v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/high16 v1, -0x3f600000    # -5.0f

    .line 10
    cmpg-float v1, p1, v1

    .line 12
    if-nez v1, :cond_3

    .line 14
    :goto_0
    iget-object p1, p0, Landroidx/compose/animation/core/n3$d;->h:Landroidx/compose/animation/core/i3;

    .line 16
    if-eqz p1, :cond_1

    .line 18
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p1}, Landroidx/compose/animation/core/i3;->c()Ljava/lang/Object;

    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v1, p1}, Landroidx/compose/animation/core/i3;->n(Ljava/lang/Object;)V

    .line 29
    const/4 p1, 0x0

    .line 30
    iput-object p1, p0, Landroidx/compose/animation/core/n3$d;->g:Landroidx/compose/animation/core/l2$b;

    .line 32
    iput-object p1, p0, Landroidx/compose/animation/core/n3$d;->h:Landroidx/compose/animation/core/i3;

    .line 34
    :cond_1
    if-nez v0, :cond_2

    .line 36
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Landroidx/compose/animation/core/i3;->k()Ljava/lang/Object;

    .line 43
    move-result-object p1

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Landroidx/compose/animation/core/i3;->c()Ljava/lang/Object;

    .line 52
    move-result-object p1

    .line 53
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0, p1}, Landroidx/compose/animation/core/i3;->n(Ljava/lang/Object;)V

    .line 60
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0, p1}, Landroidx/compose/animation/core/i3;->o(Ljava/lang/Object;)V

    .line 67
    invoke-virtual {p0, p1}, Landroidx/compose/animation/core/n3$d;->o0(Ljava/lang/Object;)V

    .line 70
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1}, Landroidx/compose/animation/core/i3;->e()J

    .line 77
    move-result-wide v0

    .line 78
    invoke-virtual {p0, v0, v1}, Landroidx/compose/animation/core/n3$d;->i0(J)V

    .line 81
    return-void

    .line 82
    :cond_3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/core/n3$d;->m0(F)V

    .line 85
    return-void
.end method

.method public final f0(J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->j:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    const/high16 v1, -0x40800000    # -1.0f

    .line 9
    cmpg-float v0, v0, v1

    .line 11
    if-nez v0, :cond_1

    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Landroidx/compose/animation/core/n3$d;->o:Z

    .line 16
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroidx/compose/animation/core/i3;->c()Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Landroidx/compose/animation/core/i3;->k()Ljava/lang/Object;

    .line 31
    move-result-object v1

    .line 32
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_0

    .line 38
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Landroidx/compose/animation/core/i3;->c()Ljava/lang/Object;

    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p0, p1}, Landroidx/compose/animation/core/n3$d;->o0(Ljava/lang/Object;)V

    .line 49
    return-void

    .line 50
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0, p1, p2}, Landroidx/compose/animation/core/i3;->g(J)Ljava/lang/Object;

    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p0, v0}, Landroidx/compose/animation/core/n3$d;->o0(Ljava/lang/Object;)V

    .line 61
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0, p1, p2}, Landroidx/compose/animation/core/i3;->i(J)Landroidx/compose/animation/core/v;

    .line 68
    move-result-object p1

    .line 69
    iput-object p1, p0, Landroidx/compose/animation/core/n3$d;->m:Landroidx/compose/animation/core/v;

    .line 71
    :cond_1
    return-void
.end method

.method public getValue()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->l:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final i0(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->n:Landroidx/compose/runtime/d5;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/runtime/d5;->U(J)V

    .line 6
    return-void
.end method

.method public final j0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->i:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final k0(Landroidx/compose/animation/core/l2$b;)V
    .locals 7
    .param p1    # Landroidx/compose/animation/core/l2$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/animation/core/i3;->c()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroidx/compose/animation/core/i3;->k()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Landroidx/compose/animation/core/n3$d;->h:Landroidx/compose/animation/core/i3;

    .line 29
    iput-object p1, p0, Landroidx/compose/animation/core/n3$d;->g:Landroidx/compose/animation/core/l2$b;

    .line 31
    :cond_0
    new-instance v1, Landroidx/compose/animation/core/i3;

    .line 33
    iget-object v2, p0, Landroidx/compose/animation/core/n3$d;->p:Landroidx/compose/animation/core/z0;

    .line 35
    iget-object v3, p0, Landroidx/compose/animation/core/n3$d;->a:Landroidx/compose/animation/core/b4;

    .line 37
    iget-object p1, p0, Landroidx/compose/animation/core/n3$d;->l:Landroidx/compose/runtime/e5;

    .line 39
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 42
    move-result-object v4

    .line 43
    iget-object p1, p0, Landroidx/compose/animation/core/n3$d;->l:Landroidx/compose/runtime/e5;

    .line 45
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 48
    move-result-object v5

    .line 49
    iget-object p1, p0, Landroidx/compose/animation/core/n3$d;->m:Landroidx/compose/animation/core/v;

    .line 51
    invoke-virtual {p1}, Landroidx/compose/animation/core/v;->c()Landroidx/compose/animation/core/v;

    .line 54
    move-result-object v6

    .line 55
    invoke-direct/range {v1 .. v6}, Landroidx/compose/animation/core/i3;-><init>(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/v;)V

    .line 58
    invoke-direct {p0, v1}, Landroidx/compose/animation/core/n3$d;->g0(Landroidx/compose/animation/core/i3;)V

    .line 61
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Landroidx/compose/animation/core/i3;->e()J

    .line 68
    move-result-wide v0

    .line 69
    invoke-virtual {p0, v0, v1}, Landroidx/compose/animation/core/n3$d;->i0(J)V

    .line 72
    const/4 p1, 0x1

    .line 73
    iput-boolean p1, p0, Landroidx/compose/animation/core/n3$d;->k:Z

    .line 75
    return-void
.end method

.method public final l0(Landroidx/compose/animation/core/l2$b;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/l2$b;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/core/n3$d;->g:Landroidx/compose/animation/core/l2$b;

    .line 3
    return-void
.end method

.method public final m0(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->j:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method public o0(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->l:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "current value: "

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/compose/animation/core/n3$d;->l:Landroidx/compose/runtime/e5;

    .line 10
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    const-string v1, ", target: "

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    iget-object v1, p0, Landroidx/compose/animation/core/n3$d;->c:Landroidx/compose/runtime/e5;

    .line 24
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    const-string v1, ", spec: "

    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->z()Landroidx/compose/animation/core/z0;

    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    move-result-object v0

    .line 47
    return-object v0
.end method

.method public final u0(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/z0;)V
    .locals 1
    .param p3    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;",
            "Landroidx/compose/animation/core/z0<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/compose/animation/core/n3$d;->n0(Ljava/lang/Object;)V

    .line 4
    invoke-direct {p0, p3}, Landroidx/compose/animation/core/n3$d;->h0(Landroidx/compose/animation/core/z0;)V

    .line 7
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 10
    move-result-object p3

    .line 11
    invoke-virtual {p3}, Landroidx/compose/animation/core/i3;->k()Ljava/lang/Object;

    .line 14
    move-result-object p3

    .line 15
    invoke-static {p3, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    move-result p3

    .line 19
    if-eqz p3, :cond_0

    .line 21
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 24
    move-result-object p3

    .line 25
    invoke-virtual {p3}, Landroidx/compose/animation/core/i3;->c()Ljava/lang/Object;

    .line 28
    move-result-object p3

    .line 29
    invoke-static {p3, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    move-result p2

    .line 33
    if-eqz p2, :cond_0

    .line 35
    return-void

    .line 36
    :cond_0
    const/4 p2, 0x2

    .line 37
    const/4 p3, 0x0

    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-static {p0, p1, v0, p2, p3}, Landroidx/compose/animation/core/n3$d;->t0(Landroidx/compose/animation/core/n3$d;Ljava/lang/Object;ZILjava/lang/Object;)V

    .line 42
    return-void
.end method

.method public final v0()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->g:Landroidx/compose/animation/core/l2$b;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v1, p0, Landroidx/compose/animation/core/n3$d;->h:Landroidx/compose/animation/core/i3;

    .line 8
    if-nez v1, :cond_1

    .line 10
    :goto_0
    return-void

    .line 11
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/animation/core/l2$b;->c()J

    .line 14
    move-result-wide v2

    .line 15
    long-to-double v2, v2

    .line 16
    invoke-virtual {v0}, Landroidx/compose/animation/core/l2$b;->g()F

    .line 19
    move-result v4

    .line 20
    float-to-double v4, v4

    .line 21
    mul-double/2addr v2, v4

    .line 22
    invoke-static {v2, v3}, Lkotlin/math/MathKt;->M0(D)J

    .line 25
    move-result-wide v2

    .line 26
    invoke-virtual {v1, v2, v3}, Landroidx/compose/animation/core/i3;->g(J)Ljava/lang/Object;

    .line 29
    move-result-object v1

    .line 30
    iget-boolean v4, p0, Landroidx/compose/animation/core/n3$d;->k:Z

    .line 32
    if-eqz v4, :cond_2

    .line 34
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {v4, v1}, Landroidx/compose/animation/core/i3;->o(Ljava/lang/Object;)V

    .line 41
    :cond_2
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 44
    move-result-object v4

    .line 45
    invoke-virtual {v4, v1}, Landroidx/compose/animation/core/i3;->n(Ljava/lang/Object;)V

    .line 48
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 51
    move-result-object v4

    .line 52
    invoke-virtual {v4}, Landroidx/compose/animation/core/i3;->e()J

    .line 55
    move-result-wide v4

    .line 56
    invoke-virtual {p0, v4, v5}, Landroidx/compose/animation/core/n3$d;->i0(J)V

    .line 59
    iget-object v4, p0, Landroidx/compose/animation/core/n3$d;->j:Landroidx/compose/runtime/b5;

    .line 61
    invoke-interface {v4}, Landroidx/compose/runtime/d2;->d()F

    .line 64
    move-result v4

    .line 65
    const/high16 v5, -0x40000000    # -2.0f

    .line 67
    cmpg-float v4, v4, v5

    .line 69
    if-nez v4, :cond_3

    .line 71
    goto :goto_1

    .line 72
    :cond_3
    iget-boolean v4, p0, Landroidx/compose/animation/core/n3$d;->k:Z

    .line 74
    if-eqz v4, :cond_4

    .line 76
    :goto_1
    invoke-virtual {p0, v1}, Landroidx/compose/animation/core/n3$d;->o0(Ljava/lang/Object;)V

    .line 79
    goto :goto_2

    .line 80
    :cond_4
    iget-object v1, p0, Landroidx/compose/animation/core/n3$d;->q:Landroidx/compose/animation/core/n3;

    .line 82
    invoke-virtual {v1}, Landroidx/compose/animation/core/n3;->v()J

    .line 85
    move-result-wide v4

    .line 86
    invoke-virtual {p0, v4, v5}, Landroidx/compose/animation/core/n3$d;->f0(J)V

    .line 89
    :goto_2
    invoke-virtual {v0}, Landroidx/compose/animation/core/l2$b;->c()J

    .line 92
    move-result-wide v4

    .line 93
    cmp-long v1, v2, v4

    .line 95
    if-ltz v1, :cond_5

    .line 97
    const/4 v0, 0x0

    .line 98
    iput-object v0, p0, Landroidx/compose/animation/core/n3$d;->g:Landroidx/compose/animation/core/l2$b;

    .line 100
    iput-object v0, p0, Landroidx/compose/animation/core/n3$d;->h:Landroidx/compose/animation/core/i3;

    .line 102
    return-void

    .line 103
    :cond_5
    const/4 v1, 0x0

    .line 104
    invoke-virtual {v0, v1}, Landroidx/compose/animation/core/l2$b;->k(Z)V

    .line 107
    return-void
.end method

.method public final w()Landroidx/compose/animation/core/i3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/i3<",
            "TT;TV;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->f:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/animation/core/i3;

    .line 9
    return-object v0
.end method

.method public final w0(Ljava/lang/Object;Landroidx/compose/animation/core/z0;)V
    .locals 4
    .param p2    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroidx/compose/animation/core/z0<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/animation/core/n3$d;->k:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->h:Landroidx/compose/animation/core/i3;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/animation/core/i3;->c()Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->c:Landroidx/compose/runtime/e5;

    .line 24
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    move-result v0

    .line 32
    const/high16 v1, -0x40800000    # -1.0f

    .line 34
    if-eqz v0, :cond_2

    .line 36
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->j:Landroidx/compose/runtime/b5;

    .line 38
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 41
    move-result v0

    .line 42
    cmpg-float v0, v0, v1

    .line 44
    if-nez v0, :cond_2

    .line 46
    :goto_1
    return-void

    .line 47
    :cond_2
    invoke-direct {p0, p1}, Landroidx/compose/animation/core/n3$d;->n0(Ljava/lang/Object;)V

    .line 50
    invoke-direct {p0, p2}, Landroidx/compose/animation/core/n3$d;->h0(Landroidx/compose/animation/core/z0;)V

    .line 53
    iget-object p2, p0, Landroidx/compose/animation/core/n3$d;->j:Landroidx/compose/runtime/b5;

    .line 55
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 58
    move-result p2

    .line 59
    const/high16 v0, -0x3fc00000    # -3.0f

    .line 61
    cmpg-float p2, p2, v0

    .line 63
    if-nez p2, :cond_3

    .line 65
    move-object p2, p1

    .line 66
    goto :goto_2

    .line 67
    :cond_3
    iget-object p2, p0, Landroidx/compose/animation/core/n3$d;->l:Landroidx/compose/runtime/e5;

    .line 69
    invoke-interface {p2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 72
    move-result-object p2

    .line 73
    :goto_2
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->b0()Z

    .line 76
    move-result v2

    .line 77
    const/4 v3, 0x1

    .line 78
    xor-int/2addr v2, v3

    .line 79
    invoke-direct {p0, p2, v2}, Landroidx/compose/animation/core/n3$d;->s0(Ljava/lang/Object;Z)V

    .line 82
    iget-object p2, p0, Landroidx/compose/animation/core/n3$d;->j:Landroidx/compose/runtime/b5;

    .line 84
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 87
    move-result p2

    .line 88
    cmpg-float p2, p2, v0

    .line 90
    const/4 v2, 0x0

    .line 91
    if-nez p2, :cond_4

    .line 93
    goto :goto_3

    .line 94
    :cond_4
    move v3, v2

    .line 95
    :goto_3
    invoke-virtual {p0, v3}, Landroidx/compose/animation/core/n3$d;->j0(Z)V

    .line 98
    iget-object p2, p0, Landroidx/compose/animation/core/n3$d;->j:Landroidx/compose/runtime/b5;

    .line 100
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 103
    move-result p2

    .line 104
    const/4 v3, 0x0

    .line 105
    cmpl-float p2, p2, v3

    .line 107
    if-ltz p2, :cond_5

    .line 109
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p1}, Landroidx/compose/animation/core/i3;->e()J

    .line 116
    move-result-wide p1

    .line 117
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3$d;->w()Landroidx/compose/animation/core/i3;

    .line 120
    move-result-object v0

    .line 121
    long-to-float p1, p1

    .line 122
    iget-object p2, p0, Landroidx/compose/animation/core/n3$d;->j:Landroidx/compose/runtime/b5;

    .line 124
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 127
    move-result p2

    .line 128
    mul-float/2addr p2, p1

    .line 129
    float-to-long p1, p2

    .line 130
    invoke-virtual {v0, p1, p2}, Landroidx/compose/animation/core/i3;->g(J)Ljava/lang/Object;

    .line 133
    move-result-object p1

    .line 134
    invoke-virtual {p0, p1}, Landroidx/compose/animation/core/n3$d;->o0(Ljava/lang/Object;)V

    .line 137
    goto :goto_4

    .line 138
    :cond_5
    iget-object p2, p0, Landroidx/compose/animation/core/n3$d;->j:Landroidx/compose/runtime/b5;

    .line 140
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 143
    move-result p2

    .line 144
    cmpg-float p2, p2, v0

    .line 146
    if-nez p2, :cond_6

    .line 148
    invoke-virtual {p0, p1}, Landroidx/compose/animation/core/n3$d;->o0(Ljava/lang/Object;)V

    .line 151
    :cond_6
    :goto_4
    iput-boolean v2, p0, Landroidx/compose/animation/core/n3$d;->k:Z

    .line 153
    invoke-virtual {p0, v1}, Landroidx/compose/animation/core/n3$d;->m0(F)V

    .line 156
    return-void
.end method

.method public final z()Landroidx/compose/animation/core/z0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/z0<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/n3$d;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/animation/core/z0;

    .line 9
    return-object v0
.end method
