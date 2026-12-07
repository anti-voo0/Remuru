.class public final Landroidx/compose/runtime/m6;
.super Ljava/lang/Object;
.source "RecomposeScopeImpl.kt"

# interfaces
.implements Landroidx/compose/runtime/o7;
.implements Landroidx/compose/runtime/k6;
.implements Landroidx/compose/runtime/tooling/w;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/runtime/m6$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRecomposeScopeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 6 ObjectIntMap.kt\nandroidx/collection/MutableObjectIntMap\n*L\n1#1,450:1\n413#1:451\n417#1,8:452\n413#1:460\n417#1,8:461\n413#1:469\n417#1,8:470\n413#1:478\n417#1,8:479\n413#1:487\n417#1,8:488\n413#1:496\n417#1,8:497\n413#1:505\n417#1,8:506\n413#1:514\n417#1,8:515\n413#1:523\n417#1,8:524\n413#1:532\n417#1,8:533\n413#1:541\n417#1,8:542\n1#2:550\n256#3,2:551\n231#3,3:553\n200#3,7:556\n211#3,3:564\n214#3,9:568\n234#3:577\n258#3:578\n1399#4:563\n1270#4:567\n1399#4:589\n1270#4:593\n1399#4:615\n1270#4:619\n1399#4:638\n1270#4:642\n395#5,4:579\n367#5,6:583\n377#5,3:590\n380#5,9:594\n399#5:603\n423#5:604\n395#5,4:605\n367#5,6:609\n377#5,3:616\n380#5,9:620\n399#5:629\n424#5:630\n367#5,6:632\n377#5,3:639\n380#5,2:643\n383#5,6:649\n775#6:631\n777#6,4:645\n781#6:655\n*S KotlinDebug\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl\n*L\n122#1:451\n124#1:452,8\n132#1:460\n134#1:461,8\n142#1:469\n144#1:470,8\n149#1:478\n151#1:479,8\n156#1:487\n158#1:488,8\n168#1:496\n170#1:497,8\n178#1:505\n180#1:506,8\n189#1:514\n191#1:515,8\n256#1:523\n258#1:524,8\n267#1:532\n269#1:533,8\n274#1:541\n276#1:542,8\n347#1:551,2\n347#1:553,3\n347#1:556,7\n347#1:564,3\n347#1:568,9\n347#1:577\n347#1:578\n347#1:563\n347#1:567\n369#1:589\n369#1:593\n389#1:615\n389#1:619\n396#1:638\n396#1:642\n369#1:579,4\n369#1:583,6\n369#1:590,3\n369#1:594,9\n369#1:603\n389#1:604\n389#1:605,4\n389#1:609,6\n389#1:616,3\n389#1:620,9\n389#1:629\n389#1:630\n396#1:632,6\n396#1:639,3\n396#1:643,2\n396#1:649,6\n396#1:631\n396#1:645,4\n396#1:655\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u00081\u0008\u0001\u0018\u0000 w2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001$B\u0011\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J1\u0010\r\u001a\u00020\u000c*\u0006\u0012\u0002\u0008\u00030\u00082\u0018\u0010\u000b\u001a\u0014\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0008\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082\u0008\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J \u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000cH\u0082\u0008\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0008\u0010\u0013\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008 \u0010\u0007J\u000f\u0010!\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008!\u0010\u001fJ)\u0010$\u001a\u00020\u00142\u0018\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00140\"H\u0016\u00a2\u0006\u0004\u0008$\u0010%J\u0015\u0010\'\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\'\u0010(J\r\u0010)\u001a\u00020\u0014\u00a2\u0006\u0004\u0008)\u0010\u001fJ\u0015\u0010+\u001a\u00020\u000c2\u0006\u0010*\u001a\u00020\n\u00a2\u0006\u0004\u0008+\u0010,J#\u0010-\u001a\u00020\u00142\n\u0010*\u001a\u0006\u0012\u0002\u0008\u00030\u00082\u0008\u0010\u0013\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008-\u0010.J\u0017\u00100\u001a\u00020\u000c2\u0008\u0010/\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u00080\u0010,J\r\u00101\u001a\u00020\u0014\u00a2\u0006\u0004\u00081\u0010\u001fJ#\u00104\u001a\u0010\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u0014\u0018\u0001022\u0006\u0010&\u001a\u00020\u000f\u00a2\u0006\u0004\u00084\u00105R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008$\u00106\u001a\u0004\u00087\u00108\"\u0004\u00089\u0010\u0007R\u0016\u0010<\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R$\u0010D\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008>\u0010?\u001a\u0004\u0008@\u0010A\"\u0004\u0008B\u0010CR*\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\"8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008 \u0010ER\u0016\u0010F\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\r\u0010;R\u001e\u0010I\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010G8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010HR*\u0010K\u001a\u0016\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0008\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00084\u0010JR\u001c\u0010N\u001a\u0004\u0018\u00010\n8VX\u0097\u0004\u00a2\u0006\u000c\u0012\u0004\u0008M\u0010\u001f\u001a\u0004\u0008:\u0010LR$\u0010S\u001a\u00020\u000c2\u0006\u0010\u0013\u001a\u00020\u000c8B@BX\u0082\u000e\u00a2\u0006\u000c\u001a\u0004\u0008O\u0010P\"\u0004\u0008Q\u0010RR$\u0010V\u001a\u00020\u000c2\u0006\u0010\u0013\u001a\u00020\u000c8@@BX\u0080\u000e\u00a2\u0006\u000c\u001a\u0004\u0008T\u0010P\"\u0004\u0008U\u0010RR\u0011\u0010X\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008W\u0010PR\u0011\u0010Z\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008Y\u0010PR$\u0010]\u001a\u00020\u000c2\u0006\u0010\u0013\u001a\u00020\u000c8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008[\u0010P\"\u0004\u0008\\\u0010RR$\u0010`\u001a\u00020\u000c2\u0006\u0010\u0013\u001a\u00020\u000c8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008^\u0010P\"\u0004\u0008_\u0010RR$\u0010c\u001a\u00020\u000c2\u0006\u0010\u0013\u001a\u00020\u000c8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008a\u0010P\"\u0004\u0008b\u0010RR$\u0010f\u001a\u00020\u000c2\u0006\u0010\u0013\u001a\u00020\u000c8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008d\u0010P\"\u0004\u0008e\u0010RR$\u0010i\u001a\u00020\u000c2\u0006\u0010\u0013\u001a\u00020\u000c8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008g\u0010P\"\u0004\u0008h\u0010RR$\u0010k\u001a\u00020\u000c2\u0006\u0010\u0013\u001a\u00020\u000c8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008j\u0010P\"\u0004\u0008;\u0010RR$\u0010n\u001a\u00020\u000c2\u0006\u0010\u0013\u001a\u00020\u000c8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008l\u0010P\"\u0004\u0008m\u0010RR$\u0010q\u001a\u00020\u000c2\u0006\u0010\u0013\u001a\u00020\u000c8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008o\u0010P\"\u0004\u0008p\u0010RR$\u0010t\u001a\u00020\u000c2\u0006\u0010\u0013\u001a\u00020\u000c8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008r\u0010P\"\u0004\u0008s\u0010RR\u0011\u0010v\u001a\u00020\u000c8F\u00a2\u0006\u0006\u001a\u0004\u0008u\u0010P\u00a8\u0006x"
    }
    d2 = {
        "Landroidx/compose/runtime/m6;",
        "Landroidx/compose/runtime/o7;",
        "Landroidx/compose/runtime/k6;",
        "Landroidx/compose/runtime/tooling/w;",
        "Landroidx/compose/runtime/o6;",
        "owner",
        "<init>",
        "(Landroidx/compose/runtime/o6;)V",
        "Landroidx/compose/runtime/n1;",
        "Landroidx/collection/r2;",
        "",
        "dependencies",
        "",
        "e",
        "(Landroidx/compose/runtime/n1;Landroidx/collection/r2;)Z",
        "",
        "flag",
        "m",
        "(I)Z",
        "value",
        "",
        "K",
        "(IZ)V",
        "Landroidx/compose/runtime/h0;",
        "composer",
        "f",
        "(Landroidx/compose/runtime/h0;)V",
        "Landroidx/compose/runtime/g3;",
        "z",
        "(Ljava/lang/Object;)Landroidx/compose/runtime/g3;",
        "E",
        "()V",
        "d",
        "invalidate",
        "Lkotlin/Function2;",
        "block",
        "a",
        "(Lkotlin/jvm/functions/Function2;)V",
        "token",
        "V",
        "(I)V",
        "G",
        "instance",
        "D",
        "(Ljava/lang/Object;)Z",
        "C",
        "(Landroidx/compose/runtime/n1;Ljava/lang/Object;)V",
        "instances",
        "B",
        "F",
        "Lkotlin/Function1;",
        "Landroidx/compose/runtime/l0;",
        "g",
        "(I)Lkotlin/jvm/functions/Function1;",
        "Landroidx/compose/runtime/o6;",
        "p",
        "()Landroidx/compose/runtime/o6;",
        "M",
        "b",
        "I",
        "flags",
        "Landroidx/compose/runtime/g;",
        "c",
        "Landroidx/compose/runtime/g;",
        "i",
        "()Landroidx/compose/runtime/g;",
        "H",
        "(Landroidx/compose/runtime/g;)V",
        "anchor",
        "Lkotlin/jvm/functions/Function2;",
        "currentToken",
        "Landroidx/collection/m2;",
        "Landroidx/collection/m2;",
        "trackedInstances",
        "Landroidx/collection/r2;",
        "trackedDependencies",
        "()Ljava/lang/Object;",
        "o",
        "identity",
        "s",
        "()Z",
        "P",
        "(Z)V",
        "rereading",
        "w",
        "T",
        "skipped",
        "y",
        "valid",
        "j",
        "canRecompose",
        "x",
        "U",
        "used",
        "v",
        "S",
        "reusing",
        "t",
        "Q",
        "resetReusing",
        "q",
        "N",
        "paused",
        "u",
        "R",
        "resuming",
        "k",
        "defaultsInScope",
        "l",
        "J",
        "defaultsInvalid",
        "r",
        "O",
        "requiresRecompose",
        "n",
        "L",
        "forcedRecompose",
        "A",
        "isConditional",
        "h",
        "runtime"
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
        "SMAP\nRecomposeScopeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 6 ObjectIntMap.kt\nandroidx/collection/MutableObjectIntMap\n*L\n1#1,450:1\n413#1:451\n417#1,8:452\n413#1:460\n417#1,8:461\n413#1:469\n417#1,8:470\n413#1:478\n417#1,8:479\n413#1:487\n417#1,8:488\n413#1:496\n417#1,8:497\n413#1:505\n417#1,8:506\n413#1:514\n417#1,8:515\n413#1:523\n417#1,8:524\n413#1:532\n417#1,8:533\n413#1:541\n417#1,8:542\n1#2:550\n256#3,2:551\n231#3,3:553\n200#3,7:556\n211#3,3:564\n214#3,9:568\n234#3:577\n258#3:578\n1399#4:563\n1270#4:567\n1399#4:589\n1270#4:593\n1399#4:615\n1270#4:619\n1399#4:638\n1270#4:642\n395#5,4:579\n367#5,6:583\n377#5,3:590\n380#5,9:594\n399#5:603\n423#5:604\n395#5,4:605\n367#5,6:609\n377#5,3:616\n380#5,9:620\n399#5:629\n424#5:630\n367#5,6:632\n377#5,3:639\n380#5,2:643\n383#5,6:649\n775#6:631\n777#6,4:645\n781#6:655\n*S KotlinDebug\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl\n*L\n122#1:451\n124#1:452,8\n132#1:460\n134#1:461,8\n142#1:469\n144#1:470,8\n149#1:478\n151#1:479,8\n156#1:487\n158#1:488,8\n168#1:496\n170#1:497,8\n178#1:505\n180#1:506,8\n189#1:514\n191#1:515,8\n256#1:523\n258#1:524,8\n267#1:532\n269#1:533,8\n274#1:541\n276#1:542,8\n347#1:551,2\n347#1:553,3\n347#1:556,7\n347#1:564,3\n347#1:568,9\n347#1:577\n347#1:578\n347#1:563\n347#1:567\n369#1:589\n369#1:593\n389#1:615\n389#1:619\n396#1:638\n396#1:642\n369#1:579,4\n369#1:583,6\n369#1:590,3\n369#1:594,9\n369#1:603\n389#1:604\n389#1:605,4\n389#1:609,6\n389#1:616,3\n389#1:620,9\n389#1:629\n389#1:630\n396#1:632,6\n396#1:639,3\n396#1:643,2\n396#1:649,6\n396#1:631\n396#1:645,4\n396#1:655\n*E\n"
    }
.end annotation


# static fields
.field public static final h:Landroidx/compose/runtime/m6$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final i:I = 0x8


# instance fields
.field private a:Landroidx/compose/runtime/o6;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:I

.field private c:Landroidx/compose/runtime/g;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:I

.field private f:Landroidx/collection/m2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/m2<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:Landroidx/collection/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/r2<",
            "Landroidx/compose/runtime/n1<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/m6$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/runtime/m6;->h:Landroidx/compose/runtime/m6$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/compose/runtime/o6;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/o6;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/m6;->a:Landroidx/compose/runtime/o6;

    .line 6
    return-void
.end method

.method private final K(IZ)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    if-eqz p2, :cond_0

    .line 5
    or-int/2addr p1, v0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    not-int p1, p1

    .line 8
    and-int/2addr p1, v0

    .line 9
    :goto_0
    iput p1, p0, Landroidx/compose/runtime/m6;->b:I

    .line 11
    return-void
.end method

.method private final P(Z)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    if-eqz p1, :cond_0

    .line 5
    or-int/lit8 p1, v0, 0x20

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    and-int/lit8 p1, v0, -0x21

    .line 10
    :goto_0
    iput p1, p0, Landroidx/compose/runtime/m6;->b:I

    .line 12
    return-void
.end method

.method private final T(Z)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    if-eqz p1, :cond_0

    .line 5
    or-int/lit8 p1, v0, 0x10

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    and-int/lit8 p1, v0, -0x11

    .line 10
    :goto_0
    iput p1, p0, Landroidx/compose/runtime/m6;->b:I

    .line 12
    return-void
.end method

.method public static synthetic c(Landroidx/compose/runtime/m6;ILandroidx/collection/m2;Landroidx/compose/runtime/l0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/runtime/m6;->h(Landroidx/compose/runtime/m6;ILandroidx/collection/m2;Landroidx/compose/runtime/l0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final e(Landroidx/compose/runtime/n1;Landroidx/collection/r2;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/n1<",
            "*>;",
            "Landroidx/collection/r2<",
            "Landroidx/compose/runtime/n1<",
            "*>;",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {p1}, Landroidx/compose/runtime/n1;->g()Landroidx/compose/runtime/r8;

    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    invoke-static {}, Landroidx/compose/runtime/x8;->c()Landroidx/compose/runtime/r8;

    .line 15
    move-result-object v0

    .line 16
    :cond_0
    invoke-interface {p1}, Landroidx/compose/runtime/n1;->W()Landroidx/compose/runtime/n1$a;

    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroidx/compose/runtime/m1$a;

    .line 22
    invoke-virtual {v1}, Landroidx/compose/runtime/m1$a;->d()Ljava/lang/Object;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {p2, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    move-result-object p1

    .line 30
    invoke-interface {v0, v1, p1}, Landroidx/compose/runtime/r8;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    move-result p1

    .line 34
    xor-int/lit8 p1, p1, 0x1

    .line 36
    return p1
.end method

.method private static final h(Landroidx/compose/runtime/m6;ILandroidx/collection/m2;Landroidx/compose/runtime/l0;)Lkotlin/Unit;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 9
    iget v4, v0, Landroidx/compose/runtime/m6;->e:I

    .line 11
    if-ne v4, v1, :cond_7

    .line 13
    iget-object v4, v0, Landroidx/compose/runtime/m6;->f:Landroidx/collection/m2;

    .line 15
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    move-result v4

    .line 19
    if-eqz v4, :cond_7

    .line 21
    instance-of v4, v3, Landroidx/compose/runtime/p0;

    .line 23
    if-eqz v4, :cond_7

    .line 25
    iget-object v4, v2, Landroidx/collection/x2;->a:[J

    .line 27
    array-length v5, v4

    .line 28
    add-int/lit8 v5, v5, -0x2

    .line 30
    if-ltz v5, :cond_7

    .line 32
    const/4 v7, 0x0

    .line 33
    :goto_0
    aget-wide v8, v4, v7

    .line 35
    not-long v10, v8

    .line 36
    const/4 v12, 0x7

    .line 37
    shl-long/2addr v10, v12

    .line 38
    and-long/2addr v10, v8

    .line 39
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 44
    and-long/2addr v10, v12

    .line 45
    cmp-long v10, v10, v12

    .line 47
    if-eqz v10, :cond_6

    .line 49
    sub-int v10, v7, v5

    .line 51
    not-int v10, v10

    .line 52
    ushr-int/lit8 v10, v10, 0x1f

    .line 54
    const/16 v11, 0x8

    .line 56
    rsub-int/lit8 v10, v10, 0x8

    .line 58
    const/4 v12, 0x0

    .line 59
    :goto_1
    if-ge v12, v10, :cond_5

    .line 61
    const-wide/16 v13, 0xff

    .line 63
    and-long/2addr v13, v8

    .line 64
    const-wide/16 v15, 0x80

    .line 66
    cmp-long v13, v13, v15

    .line 68
    if-gez v13, :cond_3

    .line 70
    shl-int/lit8 v13, v7, 0x3

    .line 72
    add-int/2addr v13, v12

    .line 73
    iget-object v14, v2, Landroidx/collection/x2;->b:[Ljava/lang/Object;

    .line 75
    aget-object v14, v14, v13

    .line 77
    iget-object v15, v2, Landroidx/collection/x2;->c:[I

    .line 79
    aget v15, v15, v13

    .line 81
    if-eq v15, v1, :cond_0

    .line 83
    const/4 v15, 0x1

    .line 84
    goto :goto_2

    .line 85
    :cond_0
    const/4 v15, 0x0

    .line 86
    :goto_2
    if-eqz v15, :cond_1

    .line 88
    move-object v6, v3

    .line 89
    check-cast v6, Landroidx/compose/runtime/p0;

    .line 91
    invoke-virtual {v6, v14, v0}, Landroidx/compose/runtime/p0;->b0(Ljava/lang/Object;Landroidx/compose/runtime/m6;)V

    .line 94
    move/from16 v17, v11

    .line 96
    instance-of v11, v14, Landroidx/compose/runtime/n1;

    .line 98
    if-eqz v11, :cond_2

    .line 100
    move-object v11, v14

    .line 101
    check-cast v11, Landroidx/compose/runtime/n1;

    .line 103
    invoke-virtual {v6, v11}, Landroidx/compose/runtime/p0;->a0(Landroidx/compose/runtime/n1;)V

    .line 106
    iget-object v6, v0, Landroidx/compose/runtime/m6;->g:Landroidx/collection/r2;

    .line 108
    if-eqz v6, :cond_2

    .line 110
    invoke-virtual {v6, v14}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    goto :goto_3

    .line 114
    :cond_1
    move/from16 v17, v11

    .line 116
    :cond_2
    :goto_3
    if-eqz v15, :cond_4

    .line 118
    invoke-virtual {v2, v13}, Landroidx/collection/m2;->j0(I)V

    .line 121
    goto :goto_4

    .line 122
    :cond_3
    move/from16 v17, v11

    .line 124
    :cond_4
    :goto_4
    shr-long v8, v8, v17

    .line 126
    add-int/lit8 v12, v12, 0x1

    .line 128
    move/from16 v11, v17

    .line 130
    goto :goto_1

    .line 131
    :cond_5
    move v6, v11

    .line 132
    if-ne v10, v6, :cond_7

    .line 134
    :cond_6
    if-eq v7, v5, :cond_7

    .line 136
    add-int/lit8 v7, v7, 0x1

    .line 138
    goto :goto_0

    .line 139
    :cond_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    return-object v0
.end method

.method private final m(I)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    and-int/2addr p1, v0

    .line 4
    if-eqz p1, :cond_0

    .line 6
    const/4 p1, 0x1

    .line 7
    return p1

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return p1
.end method

.method public static synthetic o()V
    .locals 0
    .annotation build Landroidx/compose/runtime/tooling/g;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final s()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    and-int/lit8 v0, v0, 0x20

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method


# virtual methods
.method public final A()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/m6;->g:Landroidx/collection/r2;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final B(Ljava/lang/Object;)Z
    .locals 17
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    const/4 v2, 0x1

    .line 6
    if-nez v1, :cond_0

    .line 8
    return v2

    .line 9
    :cond_0
    iget-object v3, v0, Landroidx/compose/runtime/m6;->g:Landroidx/collection/r2;

    .line 11
    if-nez v3, :cond_1

    .line 13
    return v2

    .line 14
    :cond_1
    instance-of v4, v1, Landroidx/compose/runtime/n1;

    .line 16
    if-eqz v4, :cond_2

    .line 18
    check-cast v1, Landroidx/compose/runtime/n1;

    .line 20
    invoke-direct {v0, v1, v3}, Landroidx/compose/runtime/m6;->e(Landroidx/compose/runtime/n1;Landroidx/collection/r2;)Z

    .line 23
    move-result v1

    .line 24
    return v1

    .line 25
    :cond_2
    instance-of v4, v1, Landroidx/collection/j3;

    .line 27
    if-eqz v4, :cond_8

    .line 29
    check-cast v1, Landroidx/collection/j3;

    .line 31
    invoke-virtual {v1}, Landroidx/collection/j3;->s()Z

    .line 34
    move-result v4

    .line 35
    const/4 v5, 0x0

    .line 36
    if-eqz v4, :cond_7

    .line 38
    iget-object v4, v1, Landroidx/collection/j3;->b:[Ljava/lang/Object;

    .line 40
    iget-object v1, v1, Landroidx/collection/j3;->a:[J

    .line 42
    array-length v6, v1

    .line 43
    add-int/lit8 v6, v6, -0x2

    .line 45
    if-ltz v6, :cond_7

    .line 47
    move v7, v5

    .line 48
    :goto_0
    aget-wide v8, v1, v7

    .line 50
    not-long v10, v8

    .line 51
    const/4 v12, 0x7

    .line 52
    shl-long/2addr v10, v12

    .line 53
    and-long/2addr v10, v8

    .line 54
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 59
    and-long/2addr v10, v12

    .line 60
    cmp-long v10, v10, v12

    .line 62
    if-eqz v10, :cond_6

    .line 64
    sub-int v10, v7, v6

    .line 66
    not-int v10, v10

    .line 67
    ushr-int/lit8 v10, v10, 0x1f

    .line 69
    const/16 v11, 0x8

    .line 71
    rsub-int/lit8 v10, v10, 0x8

    .line 73
    move v12, v5

    .line 74
    :goto_1
    if-ge v12, v10, :cond_5

    .line 76
    const-wide/16 v13, 0xff

    .line 78
    and-long/2addr v13, v8

    .line 79
    const-wide/16 v15, 0x80

    .line 81
    cmp-long v13, v13, v15

    .line 83
    if-gez v13, :cond_4

    .line 85
    shl-int/lit8 v13, v7, 0x3

    .line 87
    add-int/2addr v13, v12

    .line 88
    aget-object v13, v4, v13

    .line 90
    instance-of v14, v13, Landroidx/compose/runtime/n1;

    .line 92
    if-eqz v14, :cond_3

    .line 94
    check-cast v13, Landroidx/compose/runtime/n1;

    .line 96
    invoke-direct {v0, v13, v3}, Landroidx/compose/runtime/m6;->e(Landroidx/compose/runtime/n1;Landroidx/collection/r2;)Z

    .line 99
    move-result v13

    .line 100
    if-eqz v13, :cond_4

    .line 102
    :cond_3
    return v2

    .line 103
    :cond_4
    shr-long/2addr v8, v11

    .line 104
    add-int/lit8 v12, v12, 0x1

    .line 106
    goto :goto_1

    .line 107
    :cond_5
    if-ne v10, v11, :cond_7

    .line 109
    :cond_6
    if-eq v7, v6, :cond_7

    .line 111
    add-int/lit8 v7, v7, 0x1

    .line 113
    goto :goto_0

    .line 114
    :cond_7
    return v5

    .line 115
    :cond_8
    return v2
.end method

.method public final C(Landroidx/compose/runtime/n1;Ljava/lang/Object;)V
    .locals 4
    .param p1    # Landroidx/compose/runtime/n1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/n1<",
            "*>;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/m6;->g:Landroidx/collection/r2;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/collection/r2;

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v0, v3, v1, v2}, Landroidx/collection/r2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 13
    iput-object v0, p0, Landroidx/compose/runtime/m6;->g:Landroidx/collection/r2;

    .line 15
    :cond_0
    invoke-virtual {v0, p1, p2}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    return-void
.end method

.method public final D(Ljava/lang/Object;)Z
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/m6;->s()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/compose/runtime/m6;->f:Landroidx/collection/m2;

    .line 11
    const/4 v2, 0x1

    .line 12
    if-nez v0, :cond_1

    .line 14
    new-instance v0, Landroidx/collection/m2;

    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-direct {v0, v1, v2, v3}, Landroidx/collection/m2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 20
    iput-object v0, p0, Landroidx/compose/runtime/m6;->f:Landroidx/collection/m2;

    .line 22
    :cond_1
    iget v3, p0, Landroidx/compose/runtime/m6;->e:I

    .line 24
    const/4 v4, -0x1

    .line 25
    invoke-virtual {v0, p1, v3, v4}, Landroidx/collection/m2;->d0(Ljava/lang/Object;II)I

    .line 28
    move-result p1

    .line 29
    iget v0, p0, Landroidx/compose/runtime/m6;->e:I

    .line 31
    if-ne p1, v0, :cond_2

    .line 33
    return v2

    .line 34
    :cond_2
    return v1
.end method

.method public final E()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/m6;->a:Landroidx/compose/runtime/o6;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p0}, Landroidx/compose/runtime/o6;->d(Landroidx/compose/runtime/m6;)V

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Landroidx/compose/runtime/m6;->a:Landroidx/compose/runtime/o6;

    .line 11
    iput-object v0, p0, Landroidx/compose/runtime/m6;->f:Landroidx/collection/m2;

    .line 13
    iput-object v0, p0, Landroidx/compose/runtime/m6;->g:Landroidx/collection/r2;

    .line 15
    iput-object v0, p0, Landroidx/compose/runtime/m6;->d:Lkotlin/jvm/functions/Function2;

    .line 17
    return-void
.end method

.method public final F()V
    .locals 17

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget-object v0, v1, Landroidx/compose/runtime/m6;->a:Landroidx/compose/runtime/o6;

    .line 5
    if-eqz v0, :cond_4

    .line 7
    iget-object v2, v1, Landroidx/compose/runtime/m6;->f:Landroidx/collection/m2;

    .line 9
    if-eqz v2, :cond_4

    .line 11
    const/4 v3, 0x1

    .line 12
    invoke-direct {v1, v3}, Landroidx/compose/runtime/m6;->P(Z)V

    .line 15
    const/4 v3, 0x0

    .line 16
    :try_start_0
    iget-object v4, v2, Landroidx/collection/x2;->b:[Ljava/lang/Object;

    .line 18
    iget-object v5, v2, Landroidx/collection/x2;->c:[I

    .line 20
    iget-object v2, v2, Landroidx/collection/x2;->a:[J

    .line 22
    array-length v6, v2

    .line 23
    add-int/lit8 v6, v6, -0x2

    .line 25
    if-ltz v6, :cond_3

    .line 27
    move v7, v3

    .line 28
    :goto_0
    aget-wide v8, v2, v7

    .line 30
    not-long v10, v8

    .line 31
    const/4 v12, 0x7

    .line 32
    shl-long/2addr v10, v12

    .line 33
    and-long/2addr v10, v8

    .line 34
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 39
    and-long/2addr v10, v12

    .line 40
    cmp-long v10, v10, v12

    .line 42
    if-eqz v10, :cond_2

    .line 44
    sub-int v10, v7, v6

    .line 46
    not-int v10, v10

    .line 47
    ushr-int/lit8 v10, v10, 0x1f

    .line 49
    const/16 v11, 0x8

    .line 51
    rsub-int/lit8 v10, v10, 0x8

    .line 53
    move v12, v3

    .line 54
    :goto_1
    if-ge v12, v10, :cond_1

    .line 56
    const-wide/16 v13, 0xff

    .line 58
    and-long/2addr v13, v8

    .line 59
    const-wide/16 v15, 0x80

    .line 61
    cmp-long v13, v13, v15

    .line 63
    if-gez v13, :cond_0

    .line 65
    shl-int/lit8 v13, v7, 0x3

    .line 67
    add-int/2addr v13, v12

    .line 68
    aget-object v14, v4, v13

    .line 70
    aget v13, v5, v13

    .line 72
    invoke-interface {v0, v14}, Landroidx/compose/runtime/o6;->a(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    goto :goto_2

    .line 76
    :catchall_0
    move-exception v0

    .line 77
    goto :goto_3

    .line 78
    :cond_0
    :goto_2
    shr-long/2addr v8, v11

    .line 79
    add-int/lit8 v12, v12, 0x1

    .line 81
    goto :goto_1

    .line 82
    :cond_1
    if-ne v10, v11, :cond_3

    .line 84
    :cond_2
    if-eq v7, v6, :cond_3

    .line 86
    add-int/lit8 v7, v7, 0x1

    .line 88
    goto :goto_0

    .line 89
    :cond_3
    invoke-direct {v1, v3}, Landroidx/compose/runtime/m6;->P(Z)V

    .line 92
    return-void

    .line 93
    :goto_3
    invoke-direct {v1, v3}, Landroidx/compose/runtime/m6;->P(Z)V

    .line 96
    throw v0

    .line 97
    :cond_4
    return-void
.end method

.method public final G()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/m6;->v()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-direct {p0, v0}, Landroidx/compose/runtime/m6;->T(Z)V

    .line 11
    :cond_0
    return-void
.end method

.method public final H(Landroidx/compose/runtime/g;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/g;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/m6;->c:Landroidx/compose/runtime/g;

    .line 3
    return-void
.end method

.method public final I(Z)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    if-eqz p1, :cond_0

    .line 5
    or-int/lit8 p1, v0, 0x2

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    and-int/lit8 p1, v0, -0x3

    .line 10
    :goto_0
    iput p1, p0, Landroidx/compose/runtime/m6;->b:I

    .line 12
    return-void
.end method

.method public final J(Z)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    if-eqz p1, :cond_0

    .line 5
    or-int/lit8 p1, v0, 0x4

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    and-int/lit8 p1, v0, -0x5

    .line 10
    :goto_0
    iput p1, p0, Landroidx/compose/runtime/m6;->b:I

    .line 12
    return-void
.end method

.method public final L(Z)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    if-eqz p1, :cond_0

    .line 5
    or-int/lit8 p1, v0, 0x40

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    and-int/lit8 p1, v0, -0x41

    .line 10
    :goto_0
    iput p1, p0, Landroidx/compose/runtime/m6;->b:I

    .line 12
    return-void
.end method

.method public final M(Landroidx/compose/runtime/o6;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/o6;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/m6;->a:Landroidx/compose/runtime/o6;

    .line 3
    return-void
.end method

.method public final N(Z)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    if-eqz p1, :cond_0

    .line 5
    or-int/lit16 p1, v0, 0x100

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    and-int/lit16 p1, v0, -0x101

    .line 10
    :goto_0
    iput p1, p0, Landroidx/compose/runtime/m6;->b:I

    .line 12
    return-void
.end method

.method public final O(Z)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    if-eqz p1, :cond_0

    .line 5
    or-int/lit8 p1, v0, 0x8

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    and-int/lit8 p1, v0, -0x9

    .line 10
    :goto_0
    iput p1, p0, Landroidx/compose/runtime/m6;->b:I

    .line 12
    return-void
.end method

.method public final Q(Z)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    if-eqz p1, :cond_0

    .line 5
    or-int/lit16 p1, v0, 0x400

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    and-int/lit16 p1, v0, -0x401

    .line 10
    :goto_0
    iput p1, p0, Landroidx/compose/runtime/m6;->b:I

    .line 12
    return-void
.end method

.method public final R(Z)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    if-eqz p1, :cond_0

    .line 5
    or-int/lit16 p1, v0, 0x200

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    and-int/lit16 p1, v0, -0x201

    .line 10
    :goto_0
    iput p1, p0, Landroidx/compose/runtime/m6;->b:I

    .line 12
    return-void
.end method

.method public final S(Z)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    if-eqz p1, :cond_0

    .line 5
    or-int/lit16 p1, v0, 0x80

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    and-int/lit16 p1, v0, -0x81

    .line 10
    :goto_0
    iput p1, p0, Landroidx/compose/runtime/m6;->b:I

    .line 12
    return-void
.end method

.method public final U(Z)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    if-eqz p1, :cond_0

    .line 5
    or-int/lit8 p1, v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    and-int/lit8 p1, v0, -0x2

    .line 10
    :goto_0
    iput p1, p0, Landroidx/compose/runtime/m6;->b:I

    .line 12
    return-void
.end method

.method public final V(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/runtime/m6;->e:I

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Landroidx/compose/runtime/m6;->T(Z)V

    .line 7
    return-void
.end method

.method public a(Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/m6;->d:Lkotlin/jvm/functions/Function2;

    .line 3
    return-void
.end method

.method public b()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/m6;->c:Landroidx/compose/runtime/g;

    .line 3
    return-object v0
.end method

.method public final d(Landroidx/compose/runtime/o6;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/o6;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/m6;->a:Landroidx/compose/runtime/o6;

    .line 3
    return-void
.end method

.method public final f(Landroidx/compose/runtime/h0;)V
    .locals 2
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/m6;->d:Lkotlin/jvm/functions/Function2;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v0, p1, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    return-void

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    const-string v0, "Invalid restart scope"

    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p1
.end method

.method public final g(I)Lkotlin/jvm/functions/Function1;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/runtime/l0;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    iget-object v2, v0, Landroidx/compose/runtime/m6;->f:Landroidx/collection/m2;

    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v2, :cond_3

    .line 10
    invoke-virtual {v0}, Landroidx/compose/runtime/m6;->w()Z

    .line 13
    move-result v4

    .line 14
    if-nez v4, :cond_3

    .line 16
    iget-object v4, v2, Landroidx/collection/x2;->b:[Ljava/lang/Object;

    .line 18
    iget-object v5, v2, Landroidx/collection/x2;->c:[I

    .line 20
    iget-object v6, v2, Landroidx/collection/x2;->a:[J

    .line 22
    array-length v7, v6

    .line 23
    add-int/lit8 v7, v7, -0x2

    .line 25
    if-ltz v7, :cond_3

    .line 27
    const/4 v8, 0x0

    .line 28
    move v9, v8

    .line 29
    :goto_0
    aget-wide v10, v6, v9

    .line 31
    not-long v12, v10

    .line 32
    const/4 v14, 0x7

    .line 33
    shl-long/2addr v12, v14

    .line 34
    and-long/2addr v12, v10

    .line 35
    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 40
    and-long/2addr v12, v14

    .line 41
    cmp-long v12, v12, v14

    .line 43
    if-eqz v12, :cond_2

    .line 45
    sub-int v12, v9, v7

    .line 47
    not-int v12, v12

    .line 48
    ushr-int/lit8 v12, v12, 0x1f

    .line 50
    const/16 v13, 0x8

    .line 52
    rsub-int/lit8 v12, v12, 0x8

    .line 54
    move v14, v8

    .line 55
    :goto_1
    if-ge v14, v12, :cond_1

    .line 57
    const-wide/16 v15, 0xff

    .line 59
    and-long/2addr v15, v10

    .line 60
    const-wide/16 v17, 0x80

    .line 62
    cmp-long v15, v15, v17

    .line 64
    if-gez v15, :cond_0

    .line 66
    shl-int/lit8 v15, v9, 0x3

    .line 68
    add-int/2addr v15, v14

    .line 69
    aget-object v16, v4, v15

    .line 71
    aget v15, v5, v15

    .line 73
    if-eq v15, v1, :cond_0

    .line 75
    new-instance v3, Landroidx/compose/runtime/l6;

    .line 77
    invoke-direct {v3, v0, v1, v2}, Landroidx/compose/runtime/l6;-><init>(Landroidx/compose/runtime/m6;ILandroidx/collection/m2;)V

    .line 80
    return-object v3

    .line 81
    :cond_0
    shr-long/2addr v10, v13

    .line 82
    add-int/lit8 v14, v14, 0x1

    .line 84
    goto :goto_1

    .line 85
    :cond_1
    if-ne v12, v13, :cond_3

    .line 87
    :cond_2
    if-eq v9, v7, :cond_3

    .line 89
    add-int/lit8 v9, v9, 0x1

    .line 91
    goto :goto_0

    .line 92
    :cond_3
    return-object v3
.end method

.method public final i()Landroidx/compose/runtime/g;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/m6;->c:Landroidx/compose/runtime/g;

    .line 3
    return-object v0
.end method

.method public invalidate()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/m6;->a:Landroidx/compose/runtime/o6;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {v0, p0, v1}, Landroidx/compose/runtime/o6;->h(Landroidx/compose/runtime/m6;Ljava/lang/Object;)Landroidx/compose/runtime/g3;

    .line 9
    :cond_0
    return-void
.end method

.method public final j()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/m6;->d:Lkotlin/jvm/functions/Function2;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final k()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    and-int/lit8 v0, v0, 0x2

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final l()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    and-int/lit8 v0, v0, 0x4

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final n()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    and-int/lit8 v0, v0, 0x40

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final p()Landroidx/compose/runtime/o6;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/m6;->a:Landroidx/compose/runtime/o6;

    .line 3
    return-object v0
.end method

.method public final q()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    and-int/lit16 v0, v0, 0x100

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final r()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    and-int/lit8 v0, v0, 0x8

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final t()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    and-int/lit16 v0, v0, 0x400

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final u()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    and-int/lit16 v0, v0, 0x200

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final v()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    and-int/lit16 v0, v0, 0x80

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final w()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    and-int/lit8 v0, v0, 0x10

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final x()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/m6;->b:I

    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return v1

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public final y()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/m6;->a:Landroidx/compose/runtime/o6;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 6
    iget-object v0, p0, Landroidx/compose/runtime/m6;->c:Landroidx/compose/runtime/g;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-interface {v0}, Landroidx/compose/runtime/g;->a()Z

    .line 13
    move-result v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v1

    .line 16
    :goto_0
    if-eqz v0, :cond_1

    .line 18
    const/4 v0, 0x1

    .line 19
    return v0

    .line 20
    :cond_1
    return v1
.end method

.method public final z(Ljava/lang/Object;)Landroidx/compose/runtime/g3;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/m6;->a:Landroidx/compose/runtime/o6;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-interface {v0, p0, p1}, Landroidx/compose/runtime/o6;->h(Landroidx/compose/runtime/m6;Ljava/lang/Object;)Landroidx/compose/runtime/g3;

    .line 8
    move-result-object p1

    .line 9
    if-nez p1, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-object p1

    .line 13
    :cond_1
    :goto_0
    sget-object p1, Landroidx/compose/runtime/g3;->IGNORED:Landroidx/compose/runtime/g3;

    .line 15
    return-object p1
.end method
